package org.bouncycastle.openssl;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.asn1.pkcs.RSAPublicKey;
import org.bouncycastle.asn1.sec.ECPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import org.bouncycastle.pkcs.PKCS8EncryptedPrivateKeyInfo;
import org.bouncycastle.util.encoders.Hex;
import org.bouncycastle.util.io.pem.PemHeader;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemObjectParser;
import org.bouncycastle.util.io.pem.PemReader;

/* loaded from: classes41.dex */
public class PEMParser extends PemReader {
    public final Map parsers;

    public class DSAKeyPairParser implements PEMKeyPairParser {
        public DSAKeyPairParser() {
        }

        @Override // org.bouncycastle.openssl.PEMKeyPairParser
        public PEMKeyPair parse(byte[] bArr) throws IOException {
            try {
                ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(bArr);
                if (aSN1Sequence.size() != 6) {
                    throw new PEMException("malformed sequence in DSA private key");
                }
                ASN1Integer aSN1Integer = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(1));
                ASN1Integer aSN1Integer2 = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(2));
                ASN1Integer aSN1Integer3 = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(3));
                ASN1Integer aSN1Integer4 = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(4));
                ASN1Integer aSN1Integer5 = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(5));
                ASN1ObjectIdentifier aSN1ObjectIdentifier = X9ObjectIdentifiers.id_dsa;
                return new PEMKeyPair(new SubjectPublicKeyInfo(new AlgorithmIdentifier(aSN1ObjectIdentifier, new DSAParameter(aSN1Integer.getValue(), aSN1Integer2.getValue(), aSN1Integer3.getValue())), aSN1Integer4), new PrivateKeyInfo(new AlgorithmIdentifier(aSN1ObjectIdentifier, new DSAParameter(aSN1Integer.getValue(), aSN1Integer2.getValue(), aSN1Integer3.getValue())), aSN1Integer5));
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem creating DSA private key: ");
                sb.append(e2.toString());
                throw new PEMException(StringBuilderCache.release(sb), e2);
            }
        }
    }

    public class ECCurveParamsParser implements PemObjectParser {
        public ECCurveParamsParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws IOException {
            try {
                ASN1Primitive aSN1PrimitiveFromByteArray = ASN1Primitive.fromByteArray(pemObject.getContent());
                if (aSN1PrimitiveFromByteArray instanceof ASN1ObjectIdentifier) {
                    return ASN1Primitive.fromByteArray(pemObject.getContent());
                }
                if (aSN1PrimitiveFromByteArray instanceof ASN1Sequence) {
                    return X9ECParameters.getInstance(aSN1PrimitiveFromByteArray);
                }
                return null;
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception extracting EC named curve: ");
                sb.append(e2.toString());
                throw new PEMException(StringBuilderCache.release(sb));
            }
        }
    }

    public class ECDSAKeyPairParser implements PEMKeyPairParser {
        public ECDSAKeyPairParser() {
        }

        @Override // org.bouncycastle.openssl.PEMKeyPairParser
        public PEMKeyPair parse(byte[] bArr) throws IOException {
            try {
                ECPrivateKey eCPrivateKey = ECPrivateKey.getInstance(ASN1Sequence.getInstance(bArr));
                AlgorithmIdentifier algorithmIdentifier = new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, eCPrivateKey.getParameters());
                PrivateKeyInfo privateKeyInfo = new PrivateKeyInfo(algorithmIdentifier, eCPrivateKey);
                return eCPrivateKey.getPublicKey() != null ? new PEMKeyPair(new SubjectPublicKeyInfo(algorithmIdentifier, eCPrivateKey.getPublicKey().getBytes()), privateKeyInfo) : new PEMKeyPair(null, privateKeyInfo);
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem creating EC private key: ");
                sb.append(e2.toString());
                throw new PEMException(StringBuilderCache.release(sb), e2);
            }
        }
    }

    public class EncryptedPrivateKeyParser implements PemObjectParser {
        public EncryptedPrivateKeyParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            try {
                return new PKCS8EncryptedPrivateKeyInfo(EncryptedPrivateKeyInfo.getInstance(pemObject.getContent()));
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem parsing ENCRYPTED PRIVATE KEY: ");
                sb.append(e.toString());
                throw new PEMException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public class KeyPairParser implements PemObjectParser {
        public final PEMKeyPairParser pemKeyPairParser;

        public KeyPairParser(PEMKeyPairParser pEMKeyPairParser) {
            this.pemKeyPairParser = pEMKeyPairParser;
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            boolean z = false;
            String value = null;
            for (PemHeader pemHeader : pemObject.getHeaders()) {
                if (pemHeader.getName().equals("Proc-Type") && pemHeader.getValue().equals("4,ENCRYPTED")) {
                    z = true;
                } else if (pemHeader.getName().equals("DEK-Info")) {
                    value = pemHeader.getValue();
                }
            }
            byte[] content = pemObject.getContent();
            try {
                if (!z) {
                    return this.pemKeyPairParser.parse(content);
                }
                StringTokenizer stringTokenizer = new StringTokenizer(value, Constants.ACCEPT_TIME_SEPARATOR_SP);
                return new PEMEncryptedKeyPair(stringTokenizer.nextToken(), Hex.decode(stringTokenizer.nextToken()), content, this.pemKeyPairParser);
            } catch (IOException e) {
                if (z) {
                    throw new PEMException("exception decoding - please check password and data.", e);
                }
                throw new PEMException(e.getMessage(), e);
            } catch (IllegalArgumentException e2) {
                if (z) {
                    throw new PEMException("exception decoding - please check password and data.", e2);
                }
                throw new PEMException(e2.getMessage(), e2);
            }
        }
    }

    public class PKCS10CertificationRequestParser implements PemObjectParser {
        public PKCS10CertificationRequestParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            try {
                return new PKCS10CertificationRequest(pemObject.getContent());
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem parsing certrequest: ");
                sb.append(e.toString());
                throw new PEMException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public class PKCS7Parser implements PemObjectParser {
        public PKCS7Parser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            try {
                return ContentInfo.getInstance(new ASN1InputStream(pemObject.getContent()).readObject());
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem parsing PKCS7 object: ");
                sb.append(e.toString());
                throw new PEMException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public class PrivateKeyParser implements PemObjectParser {
        public PrivateKeyParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            try {
                return PrivateKeyInfo.getInstance(pemObject.getContent());
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem parsing PRIVATE KEY: ");
                sb.append(e.toString());
                throw new PEMException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public class PublicKeyParser implements PemObjectParser {
        public PublicKeyParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) {
            return SubjectPublicKeyInfo.getInstance(pemObject.getContent());
        }
    }

    public class RSAKeyPairParser implements PEMKeyPairParser {
        public RSAKeyPairParser() {
        }

        @Override // org.bouncycastle.openssl.PEMKeyPairParser
        public PEMKeyPair parse(byte[] bArr) throws IOException {
            try {
                ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(bArr);
                if (aSN1Sequence.size() != 9) {
                    throw new PEMException("malformed sequence in RSA private key");
                }
                RSAPrivateKey rSAPrivateKey = RSAPrivateKey.getInstance(aSN1Sequence);
                RSAPublicKey rSAPublicKey = new RSAPublicKey(rSAPrivateKey.getModulus(), rSAPrivateKey.getPublicExponent());
                AlgorithmIdentifier algorithmIdentifier = new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE);
                return new PEMKeyPair(new SubjectPublicKeyInfo(algorithmIdentifier, rSAPublicKey), new PrivateKeyInfo(algorithmIdentifier, rSAPrivateKey));
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem creating RSA private key: ");
                sb.append(e2.toString());
                throw new PEMException(StringBuilderCache.release(sb), e2);
            }
        }
    }

    public class RSAPublicKeyParser implements PemObjectParser {
        public RSAPublicKeyParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws IOException {
            try {
                return new SubjectPublicKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE), RSAPublicKey.getInstance(pemObject.getContent()));
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem extracting key: ");
                sb.append(e2.toString());
                throw new PEMException(StringBuilderCache.release(sb), e2);
            }
        }
    }

    public class X509AttributeCertificateParser implements PemObjectParser {
        public X509AttributeCertificateParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) {
            return new X509AttributeCertificateHolder(pemObject.getContent());
        }
    }

    public class X509CRLParser implements PemObjectParser {
        public X509CRLParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            try {
                return new X509CRLHolder(pemObject.getContent());
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem parsing cert: ");
                sb.append(e.toString());
                throw new PEMException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public class X509CertificateParser implements PemObjectParser {
        public X509CertificateParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            try {
                return new X509CertificateHolder(pemObject.getContent());
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem parsing cert: ");
                sb.append(e.toString());
                throw new PEMException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public class X509TrustedCertificateParser implements PemObjectParser {
        public X509TrustedCertificateParser() {
        }

        @Override // org.bouncycastle.util.io.pem.PemObjectParser
        public Object parseObject(PemObject pemObject) throws PEMException {
            try {
                return new X509TrustedCertificateBlock(pemObject.getContent());
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("problem parsing cert: ");
                sb.append(e.toString());
                throw new PEMException(StringBuilderCache.release(sb), e);
            }
        }
    }

    public PEMParser(Reader reader) {
        super(reader);
        HashMap map = new HashMap();
        this.parsers = map;
        map.put("CERTIFICATE REQUEST", new PKCS10CertificationRequestParser());
        map.put("NEW CERTIFICATE REQUEST", new PKCS10CertificationRequestParser());
        map.put("CERTIFICATE", new X509CertificateParser());
        map.put("TRUSTED CERTIFICATE", new X509TrustedCertificateParser());
        map.put("X509 CERTIFICATE", new X509CertificateParser());
        map.put("X509 CRL", new X509CRLParser());
        map.put("PKCS7", new PKCS7Parser());
        map.put("CMS", new PKCS7Parser());
        map.put("ATTRIBUTE CERTIFICATE", new X509AttributeCertificateParser());
        map.put("EC PARAMETERS", new ECCurveParamsParser());
        map.put("PUBLIC KEY", new PublicKeyParser());
        map.put("RSA PUBLIC KEY", new RSAPublicKeyParser());
        map.put("RSA PRIVATE KEY", new KeyPairParser(new RSAKeyPairParser()));
        map.put("DSA PRIVATE KEY", new KeyPairParser(new DSAKeyPairParser()));
        map.put("EC PRIVATE KEY", new KeyPairParser(new ECDSAKeyPairParser()));
        map.put("ENCRYPTED PRIVATE KEY", new EncryptedPrivateKeyParser());
        map.put("PRIVATE KEY", new PrivateKeyParser());
    }

    public Object readObject() throws IOException {
        PemObject pemObject = readPemObject();
        if (pemObject == null) {
            return null;
        }
        String type = pemObject.getType();
        if (this.parsers.containsKey(type)) {
            return ((PemObjectParser) this.parsers.get(type)).parseObject(pemObject);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unrecognised object: ");
        sb.append(type);
        throw new IOException(StringBuilderCache.release(sb));
    }
}
