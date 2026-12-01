SELECT DISTINCT orig.email FROM Person orig
JOIN Person dupl
ON orig.email = dupl.email
WHERE orig.id <> dupl.id;