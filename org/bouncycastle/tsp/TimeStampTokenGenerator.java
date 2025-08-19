package org.bouncycastle.tsp;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.ess.ESSCertID;
import org.bouncycastle.asn1.ess.ESSCertIDv2;
import org.bouncycastle.asn1.ess.SigningCertificate;
import org.bouncycastle.asn1.ess.SigningCertificateV2;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.IssuerSerial;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.bouncycastle.cms.SignerInfoGenerator;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.util.Store;

/* loaded from: classes41.dex */
public class TimeStampTokenGenerator {
    public int accuracyMicros;
    public int accuracyMillis;
    public int accuracySeconds;
    public List attrCerts;
    public List certs;
    public List crls;
    public Locale locale;
    public boolean ordering;
    public Map otherRevoc;
    public int resolution;
    public SignerInfoGenerator signerInfoGen;
    public GeneralName tsa;
    public ASN1ObjectIdentifier tsaPolicyOID;

    public TimeStampTokenGenerator(SignerInfoGenerator signerInfoGenerator, DigestCalculator digestCalculator, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this(signerInfoGenerator, digestCalculator, aSN1ObjectIdentifier, false);
    }

    public TimeStampTokenGenerator(final SignerInfoGenerator signerInfoGenerator, DigestCalculator digestCalculator, ASN1ObjectIdentifier aSN1ObjectIdentifier, boolean z) throws TSPException, IOException {
        SignerInfoGenerator signerInfoGenerator2;
        this.accuracySeconds = -1;
        this.accuracyMillis = -1;
        this.accuracyMicros = -1;
        this.certs = new ArrayList();
        this.crls = new ArrayList();
        this.attrCerts = new ArrayList();
        this.otherRevoc = new HashMap();
        this.signerInfoGen = signerInfoGenerator;
        this.tsaPolicyOID = aSN1ObjectIdentifier;
        if (!signerInfoGenerator.hasAssociatedCertificate()) {
            throw new IllegalArgumentException("SignerInfoGenerator must have an associated certificate");
        }
        X509CertificateHolder associatedCertificate = signerInfoGenerator.getAssociatedCertificate();
        TSPUtil.validateCertificate(associatedCertificate);
        try {
            OutputStream outputStream = digestCalculator.getOutputStream();
            outputStream.write(associatedCertificate.getEncoded());
            outputStream.close();
            if (digestCalculator.getAlgorithmIdentifier().getAlgorithm().equals((ASN1Primitive) OIWObjectIdentifiers.idSHA1)) {
                final ESSCertID eSSCertID = new ESSCertID(digestCalculator.getDigest(), z ? new IssuerSerial(new GeneralNames(new GeneralName(associatedCertificate.getIssuer())), associatedCertificate.getSerialNumber()) : null);
                signerInfoGenerator2 = new SignerInfoGenerator(signerInfoGenerator, new CMSAttributeTableGenerator() { // from class: org.bouncycastle.tsp.TimeStampTokenGenerator.1
                    @Override // org.bouncycastle.cms.CMSAttributeTableGenerator
                    public AttributeTable getAttributes(Map map) {
                        AttributeTable attributes = signerInfoGenerator.getSignedAttributeTableGenerator().getAttributes(map);
                        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = PKCSObjectIdentifiers.id_aa_signingCertificate;
                        return attributes.get(aSN1ObjectIdentifier2) == null ? attributes.add(aSN1ObjectIdentifier2, new SigningCertificate(eSSCertID)) : attributes;
                    }
                }, signerInfoGenerator.getUnsignedAttributeTableGenerator());
            } else {
                final ESSCertIDv2 eSSCertIDv2 = new ESSCertIDv2(new AlgorithmIdentifier(digestCalculator.getAlgorithmIdentifier().getAlgorithm()), digestCalculator.getDigest(), z ? new IssuerSerial(new GeneralNames(new GeneralName(associatedCertificate.getIssuer())), new ASN1Integer(associatedCertificate.getSerialNumber())) : null);
                signerInfoGenerator2 = new SignerInfoGenerator(signerInfoGenerator, new CMSAttributeTableGenerator() { // from class: org.bouncycastle.tsp.TimeStampTokenGenerator.2
                    @Override // org.bouncycastle.cms.CMSAttributeTableGenerator
                    public AttributeTable getAttributes(Map map) {
                        AttributeTable attributes = signerInfoGenerator.getSignedAttributeTableGenerator().getAttributes(map);
                        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = PKCSObjectIdentifiers.id_aa_signingCertificateV2;
                        return attributes.get(aSN1ObjectIdentifier2) == null ? attributes.add(aSN1ObjectIdentifier2, new SigningCertificateV2(eSSCertIDv2)) : attributes;
                    }
                }, signerInfoGenerator.getUnsignedAttributeTableGenerator());
            }
            this.signerInfoGen = signerInfoGenerator2;
        } catch (IOException e) {
            throw new TSPException("Exception processing certificate.", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070 A[PHI: r1
      0x0070: PHI (r1v4 int) = (r1v3 int), (r1v7 int) binds: [B:22:0x006e, B:19:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.bouncycastle.asn1.ASN1GeneralizedTime createGeneralizedTime(java.util.Date r7) throws org.bouncycastle.tsp.TSPException {
        /*
            r6 = this;
            java.util.Locale r0 = r6.locale
            java.lang.String r1 = "yyyyMMddHHmmss.SSS"
            if (r0 != 0) goto L34
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            r4.<init>(r1)
        Lb:
            java.util.SimpleTimeZone r1 = new java.util.SimpleTimeZone
            r0 = 0
            java.lang.String r3 = "Z"
            r1.<init>(r0, r3)
            r4.setTimeZone(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = r4.format(r7)
            r2.<init>(r0)
            java.lang.String r0 = "."
            int r5 = r2.indexOf(r0)
            if (r5 >= 0) goto L3c
            r2.append(r3)
            org.bouncycastle.asn1.ASN1GeneralizedTime r1 = new org.bouncycastle.asn1.ASN1GeneralizedTime
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            return r1
        L34:
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.util.Locale r0 = r6.locale
            r4.<init>(r1, r0)
            goto Lb
        L3c:
            int r1 = r6.resolution
            r4 = 1
            if (r1 == r4) goto L68
            r0 = 2
            if (r1 == r0) goto L5f
            r0 = 3
            if (r1 == r0) goto L77
            org.bouncycastle.tsp.TSPException r2 = new org.bouncycastle.tsp.TSPException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unknown time-stamp resolution: "
            r1.append(r0)
            int r0 = r6.resolution
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L5f:
            int r0 = r2.length()
            int r1 = r5 + 3
            if (r0 <= r1) goto L77
            goto L70
        L68:
            int r0 = r2.length()
            int r1 = r5 + 2
            if (r0 <= r1) goto L77
        L70:
            int r0 = r2.length()
            r2.delete(r1, r0)
        L77:
            int r0 = r2.length()
            int r0 = r0 - r4
            char r1 = r2.charAt(r0)
            r0 = 48
            if (r1 != r0) goto L8d
            int r0 = r2.length()
            int r0 = r0 - r4
            r2.deleteCharAt(r0)
            goto L77
        L8d:
            int r0 = r2.length()
            int r0 = r0 - r4
            if (r0 != r5) goto L9c
            int r0 = r2.length()
            int r0 = r0 - r4
            r2.deleteCharAt(r0)
        L9c:
            r2.append(r3)
            org.bouncycastle.asn1.ASN1GeneralizedTime r1 = new org.bouncycastle.asn1.ASN1GeneralizedTime
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.tsp.TimeStampTokenGenerator.createGeneralizedTime(java.util.Date):org.bouncycastle.asn1.ASN1GeneralizedTime");
    }

    public void addAttributeCertificates(Store store) {
        this.attrCerts.addAll(store.getMatches(null));
    }

    public void addCRLs(Store store) {
        this.crls.addAll(store.getMatches(null));
    }

    public void addCertificates(Store store) {
        this.certs.addAll(store.getMatches(null));
    }

    public void addOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier, Store store) {
        this.otherRevoc.put(aSN1ObjectIdentifier, store.getMatches(null));
    }

    public TimeStampToken generate(TimeStampRequest timeStampRequest, BigInteger bigInteger, Date date) {
        return generate(timeStampRequest, bigInteger, date, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e8 A[Catch: IOException -> 0x0152, CMSException -> 0x015b, TryCatch #2 {IOException -> 0x0152, CMSException -> 0x015b, blocks: (B:51:0x00dd, B:53:0x00e8, B:54:0x00fc, B:56:0x010e, B:57:0x0118, B:59:0x011e, B:60:0x0135), top: B:68:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010e A[Catch: IOException -> 0x0152, CMSException -> 0x015b, TryCatch #2 {IOException -> 0x0152, CMSException -> 0x015b, blocks: (B:51:0x00dd, B:53:0x00e8, B:54:0x00fc, B:56:0x010e, B:57:0x0118, B:59:0x011e, B:60:0x0135), top: B:68:0x00dd }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.bouncycastle.tsp.TimeStampToken generate(org.bouncycastle.tsp.TimeStampRequest r16, java.math.BigInteger r17, java.util.Date r18, org.bouncycastle.asn1.x509.Extensions r19) throws org.bouncycastle.tsp.TSPException {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.tsp.TimeStampTokenGenerator.generate(org.bouncycastle.tsp.TimeStampRequest, java.math.BigInteger, java.util.Date, org.bouncycastle.asn1.x509.Extensions):org.bouncycastle.tsp.TimeStampToken");
    }

    public void setAccuracyMicros(int i) {
        this.accuracyMicros = i;
    }

    public void setAccuracyMillis(int i) {
        this.accuracyMillis = i;
    }

    public void setAccuracySeconds(int i) {
        this.accuracySeconds = i;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    public void setOrdering(boolean z) {
        this.ordering = z;
    }

    public void setResolution(int i) {
        this.resolution = i;
    }

    public void setTSA(GeneralName generalName) {
        this.tsa = generalName;
    }
}
