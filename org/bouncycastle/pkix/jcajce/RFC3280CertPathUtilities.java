package org.bouncycastle.pkix.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.asn1.x509.DistributionPointName;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.IssuingDistributionPoint;
import org.bouncycastle.jcajce.PKIXCRLStoreSelector;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.util.Arrays;

/* loaded from: classes41.dex */
public class RFC3280CertPathUtilities {
    public static final String ISSUING_DISTRIBUTION_POINT = Extension.issuingDistributionPoint.getId();
    public static final String FRESHEST_CRL = Extension.freshestCRL.getId();
    public static final String DELTA_CRL_INDICATOR = Extension.deltaCRLIndicator.getId();
    public static final String BASIC_CONSTRAINTS = Extension.basicConstraints.getId();
    public static final String AUTHORITY_KEY_IDENTIFIER = Extension.authorityKeyIdentifier.getId();

    public static void checkCRL(DistributionPoint distributionPoint, PKIXExtendedParameters pKIXExtendedParameters, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, CertStatus certStatus, ReasonsMask reasonsMask, List list, JcaJceHelper jcaJceHelper) throws AnnotatedException {
        Set<String> criticalExtensionOIDs;
        if (date2.getTime() > date.getTime()) {
            throw new AnnotatedException("Validation time is in future.");
        }
        Iterator it = RevocationUtilities.getCompleteCRLs(distributionPoint, x509Certificate, date2, pKIXExtendedParameters.getCertStores(), pKIXExtendedParameters.getCRLStores()).iterator();
        boolean z = false;
        AnnotatedException e = null;
        while (it.hasNext() && certStatus.getCertStatus() == 11 && !reasonsMask.isAllReasons()) {
            try {
                X509CRL x509crl = (X509CRL) it.next();
                ReasonsMask reasonsMaskProcessCRLD = processCRLD(x509crl, distributionPoint);
                if (reasonsMaskProcessCRLD.hasNewReasons(reasonsMask)) {
                    try {
                        X509CRL x509crlProcessCRLH = pKIXExtendedParameters.isUseDeltasEnabled() ? processCRLH(RevocationUtilities.getDeltaCRLs(date2, x509crl, pKIXExtendedParameters.getCertStores(), pKIXExtendedParameters.getCRLStores()), processCRLG(x509crl, processCRLF(x509crl, x509Certificate, x509Certificate2, publicKey, pKIXExtendedParameters, list, jcaJceHelper))) : null;
                        if (pKIXExtendedParameters.getValidityModel() != 1 && x509Certificate.getNotAfter().getTime() < x509crl.getThisUpdate().getTime()) {
                            throw new AnnotatedException("No valid CRL for current time found.");
                        }
                        processCRLB1(distributionPoint, x509Certificate, x509crl);
                        processCRLB2(distributionPoint, x509Certificate, x509crl);
                        processCRLC(x509crlProcessCRLH, x509crl, pKIXExtendedParameters);
                        processCRLI(date2, x509crlProcessCRLH, x509Certificate, certStatus, pKIXExtendedParameters);
                        processCRLJ(date2, x509crl, x509Certificate, certStatus);
                        if (certStatus.getCertStatus() == 8) {
                            certStatus.setCertStatus(11);
                        }
                        reasonsMask.addReasons(reasonsMaskProcessCRLD);
                        Set<String> criticalExtensionOIDs2 = x509crl.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs2 != null) {
                            HashSet hashSet = new HashSet(criticalExtensionOIDs2);
                            hashSet.remove(Extension.issuingDistributionPoint.getId());
                            hashSet.remove(Extension.deltaCRLIndicator.getId());
                            if (!hashSet.isEmpty()) {
                                throw new AnnotatedException("CRL contains unsupported critical extensions.");
                            }
                        }
                        if (x509crlProcessCRLH != null && (criticalExtensionOIDs = x509crlProcessCRLH.getCriticalExtensionOIDs()) != null) {
                            HashSet hashSet2 = new HashSet(criticalExtensionOIDs);
                            hashSet2.remove(Extension.issuingDistributionPoint.getId());
                            hashSet2.remove(Extension.deltaCRLIndicator.getId());
                            if (!hashSet2.isEmpty()) {
                                throw new AnnotatedException("Delta CRL contains unsupported critical extension.");
                            }
                        }
                        z = true;
                    } catch (AnnotatedException e2) {
                        e = e2;
                    }
                } else {
                    continue;
                }
            } catch (AnnotatedException e3) {
                e = e3;
            }
        }
        if (!z) {
            throw e;
        }
    }

    public static Set processCRLA1i(PKIXExtendedParameters pKIXExtendedParameters, Date date, X509Certificate x509Certificate, X509CRL x509crl) throws AnnotatedException {
        HashSet hashSet = new HashSet();
        if (pKIXExtendedParameters.isUseDeltasEnabled()) {
            try {
                ASN1ObjectIdentifier aSN1ObjectIdentifier = Extension.freshestCRL;
                CRLDistPoint cRLDistPoint = CRLDistPoint.getInstance(RevocationUtilities.getExtensionValue(x509Certificate, aSN1ObjectIdentifier));
                if (cRLDistPoint == null) {
                    try {
                        cRLDistPoint = CRLDistPoint.getInstance(RevocationUtilities.getExtensionValue(x509crl, aSN1ObjectIdentifier));
                    } catch (AnnotatedException e) {
                        throw new AnnotatedException("Freshest CRL extension could not be decoded from CRL.", e);
                    }
                }
                if (cRLDistPoint != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(pKIXExtendedParameters.getCRLStores());
                    try {
                        arrayList.addAll(RevocationUtilities.getAdditionalStoresFromCRLDistributionPoint(cRLDistPoint, pKIXExtendedParameters.getNamedCRLStoreMap()));
                        try {
                            hashSet.addAll(RevocationUtilities.getDeltaCRLs(date, x509crl, pKIXExtendedParameters.getCertStores(), arrayList));
                            return hashSet;
                        } catch (AnnotatedException e2) {
                            throw new AnnotatedException("Exception obtaining delta CRLs.", e2);
                        }
                    } catch (AnnotatedException e3) {
                        throw new AnnotatedException("No new delta CRL locations could be added from Freshest CRL extension.", e3);
                    }
                }
            } catch (AnnotatedException e4) {
                throw new AnnotatedException("Freshest CRL extension could not be decoded from certificate.", e4);
            }
        }
        return hashSet;
    }

    public static Set[] processCRLA1ii(PKIXExtendedParameters pKIXExtendedParameters, Date date, Date date2, X509Certificate x509Certificate, X509CRL x509crl) throws AnnotatedException, IOException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        x509CRLSelector.setCertificateChecking(x509Certificate);
        try {
            x509CRLSelector.addIssuerName(x509crl.getIssuerX500Principal().getEncoded());
            PKIXCRLStoreSelector.Builder builder = new PKIXCRLStoreSelector.Builder(x509CRLSelector);
            builder.setCompleteCRLEnabled(true);
            Set setFindCRLs = PKIXCRLUtil.findCRLs(builder.build(), date2, pKIXExtendedParameters.getCertStores(), pKIXExtendedParameters.getCRLStores());
            HashSet hashSet = new HashSet();
            if (pKIXExtendedParameters.isUseDeltasEnabled()) {
                try {
                    hashSet.addAll(RevocationUtilities.getDeltaCRLs(date2, x509crl, pKIXExtendedParameters.getCertStores(), pKIXExtendedParameters.getCRLStores()));
                } catch (AnnotatedException e) {
                    throw new AnnotatedException("Exception obtaining delta CRLs.", e);
                }
            }
            return new Set[]{setFindCRLs, hashSet};
        } catch (IOException e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot extract issuer from CRL.");
            sb.append(e2);
            throw new AnnotatedException(StringBuilderCache.release(sb), e2);
        }
    }

    public static void processCRLB1(DistributionPoint distributionPoint, Object obj, X509CRL x509crl) throws AnnotatedException {
        ASN1Primitive extensionValue = RevocationUtilities.getExtensionValue(x509crl, Extension.issuingDistributionPoint);
        boolean z = extensionValue != null && IssuingDistributionPoint.getInstance(extensionValue).isIndirectCRL();
        byte[] encoded = x509crl.getIssuerX500Principal().getEncoded();
        if (distributionPoint.getCRLIssuer() == null) {
            if (!x509crl.getIssuerX500Principal().equals(((X509Certificate) obj).getIssuerX500Principal())) {
                throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
            }
            return;
        }
        GeneralName[] names = distributionPoint.getCRLIssuer().getNames();
        boolean z2 = false;
        for (int i = 0; i < names.length; i++) {
            if (names[i].getTagNo() == 4) {
                try {
                    if (Arrays.areEqual(names[i].getName().toASN1Primitive().getEncoded(), encoded)) {
                        z2 = true;
                    }
                } catch (IOException e) {
                    throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e);
                }
            }
        }
        if (!z2) {
            throw new AnnotatedException("CRL issuer of CRL does not match CRL issuer of distribution point.");
        }
        if (!z) {
            throw new AnnotatedException("Distribution point contains cRLIssuer field but CRL is not indirect.");
        }
    }

    public static void processCRLB2(DistributionPoint distributionPoint, Object obj, X509CRL x509crl) throws AnnotatedException {
        int i;
        int i2;
        try {
            IssuingDistributionPoint issuingDistributionPoint = IssuingDistributionPoint.getInstance(RevocationUtilities.getExtensionValue(x509crl, Extension.issuingDistributionPoint));
            if (issuingDistributionPoint != null) {
                if (issuingDistributionPoint.getDistributionPoint() != null) {
                    DistributionPointName distributionPoint2 = IssuingDistributionPoint.getInstance(issuingDistributionPoint).getDistributionPoint();
                    ArrayList arrayList = new ArrayList();
                    if (distributionPoint2.getType() == 0) {
                        for (GeneralName generalName : GeneralNames.getInstance(distributionPoint2.getName()).getNames()) {
                            arrayList.add(generalName);
                        }
                    }
                    if (distributionPoint2.getType() == 1) {
                        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
                        try {
                            Enumeration objects = ASN1Sequence.getInstance(x509crl.getIssuerX500Principal().getEncoded()).getObjects();
                            while (objects.hasMoreElements()) {
                                aSN1EncodableVector.add((ASN1Encodable) objects.nextElement());
                            }
                            aSN1EncodableVector.add(distributionPoint2.getName());
                            arrayList.add(new GeneralName(X500Name.getInstance(new DERSequence(aSN1EncodableVector))));
                        } catch (Exception e) {
                            throw new AnnotatedException("Could not read CRL issuer.", e);
                        }
                    }
                    if (distributionPoint.getDistributionPoint() == null) {
                        if (distributionPoint.getCRLIssuer() == null) {
                            throw new AnnotatedException("Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                        }
                        GeneralName[] names = distributionPoint.getCRLIssuer().getNames();
                        while (i < names.length) {
                            i = arrayList.contains(names[i]) ? 0 : i + 1;
                        }
                        throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                    }
                    DistributionPointName distributionPoint3 = distributionPoint.getDistributionPoint();
                    GeneralName[] names2 = distributionPoint3.getType() == 0 ? GeneralNames.getInstance(distributionPoint3.getName()).getNames() : null;
                    if (distributionPoint3.getType() != 1) {
                        if (names2 != null) {
                        }
                        throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                    }
                    if (distributionPoint.getCRLIssuer() != null) {
                        names2 = distributionPoint.getCRLIssuer().getNames();
                    } else {
                        names2 = new GeneralName[1];
                        try {
                            names2[0] = new GeneralName(X500Name.getInstance(((X509Certificate) obj).getIssuerX500Principal().getEncoded()));
                        } catch (Exception e2) {
                            throw new AnnotatedException("Could not read certificate issuer.", e2);
                        }
                    }
                    for (int i3 = 0; i3 < names2.length; i3++) {
                        Enumeration objects2 = ASN1Sequence.getInstance(names2[i3].getName().toASN1Primitive()).getObjects();
                        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                        while (objects2.hasMoreElements()) {
                            aSN1EncodableVector2.add((ASN1Encodable) objects2.nextElement());
                        }
                        aSN1EncodableVector2.add(distributionPoint3.getName());
                        names2[i3] = new GeneralName(X500Name.getInstance(new DERSequence(aSN1EncodableVector2)));
                    }
                    while (i2 < names2.length) {
                        i2 = arrayList.contains(names2[i2]) ? 0 : i2 + 1;
                    }
                    throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                }
                try {
                    BasicConstraints basicConstraints = BasicConstraints.getInstance(RevocationUtilities.getExtensionValue((X509Extension) obj, Extension.basicConstraints));
                    if (obj instanceof X509Certificate) {
                        if (issuingDistributionPoint.onlyContainsUserCerts() && basicConstraints != null && basicConstraints.isCA()) {
                            throw new AnnotatedException("CA Cert CRL only contains user certificates.");
                        }
                        if (issuingDistributionPoint.onlyContainsCACerts() && (basicConstraints == null || !basicConstraints.isCA())) {
                            throw new AnnotatedException("End CRL only contains CA certificates.");
                        }
                    }
                    if (issuingDistributionPoint.onlyContainsAttributeCerts()) {
                        throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted.");
                    }
                } catch (Exception e3) {
                    throw new AnnotatedException("Basic constraints extension could not be decoded.", e3);
                }
            }
        } catch (Exception e4) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r2.equals(r0) != false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void processCRLC(java.security.cert.X509CRL r4, java.security.cert.X509CRL r5, org.bouncycastle.jcajce.PKIXExtendedParameters r6) throws org.bouncycastle.pkix.jcajce.AnnotatedException {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = org.bouncycastle.asn1.x509.Extension.issuingDistributionPoint     // Catch: java.lang.Exception -> L8c
            org.bouncycastle.asn1.ASN1Primitive r0 = org.bouncycastle.pkix.jcajce.RevocationUtilities.getExtensionValue(r5, r3)     // Catch: java.lang.Exception -> L8c
            org.bouncycastle.asn1.x509.IssuingDistributionPoint r2 = org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r0)     // Catch: java.lang.Exception -> L8c
            boolean r0 = r6.isUseDeltasEnabled()
            if (r0 == 0) goto L8b
            javax.security.auth.x500.X500Principal r1 = r4.getIssuerX500Principal()
            javax.security.auth.x500.X500Principal r0 = r5.getIssuerX500Principal()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L83
            org.bouncycastle.asn1.ASN1Primitive r0 = org.bouncycastle.pkix.jcajce.RevocationUtilities.getExtensionValue(r4, r3)     // Catch: java.lang.Exception -> L7a
            org.bouncycastle.asn1.x509.IssuingDistributionPoint r0 = org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r0)     // Catch: java.lang.Exception -> L7a
            if (r2 != 0) goto L2e
            if (r0 != 0) goto L72
            goto L34
        L2e:
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L72
        L34:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = org.bouncycastle.asn1.x509.Extension.authorityKeyIdentifier     // Catch: org.bouncycastle.pkix.jcajce.AnnotatedException -> L69
            org.bouncycastle.asn1.ASN1Primitive r1 = org.bouncycastle.pkix.jcajce.RevocationUtilities.getExtensionValue(r5, r0)     // Catch: org.bouncycastle.pkix.jcajce.AnnotatedException -> L69
            org.bouncycastle.asn1.ASN1Primitive r0 = org.bouncycastle.pkix.jcajce.RevocationUtilities.getExtensionValue(r4, r0)     // Catch: org.bouncycastle.pkix.jcajce.AnnotatedException -> L60
            if (r1 == 0) goto L58
            if (r0 == 0) goto L50
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8b
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "Delta CRL authority key identifier does not match complete CRL authority key identifier."
            r1.<init>(r0)
            throw r1
        L50:
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "Delta CRL authority key identifier is null."
            r1.<init>(r0)
            throw r1
        L58:
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "CRL authority key identifier is null."
            r1.<init>(r0)
            throw r1
        L60:
            r2 = move-exception
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "Authority key identifier extension could not be extracted from delta CRL."
            r1.<init>(r0, r2)
            throw r1
        L69:
            r2 = move-exception
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "Authority key identifier extension could not be extracted from complete CRL."
            r1.<init>(r0, r2)
            throw r1
        L72:
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "Issuing distribution point extension from delta CRL and complete CRL does not match."
            r1.<init>(r0)
            throw r1
        L7a:
            r2 = move-exception
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "Issuing distribution point extension from delta CRL could not be decoded."
            r1.<init>(r0, r2)
            throw r1
        L83:
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "complete CRL issuer does not match delta CRL issuer"
            r1.<init>(r0)
            throw r1
        L8b:
            return
        L8c:
            r2 = move-exception
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "issuing distribution point extension could not be decoded."
            r1.<init>(r0, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pkix.jcajce.RFC3280CertPathUtilities.processCRLC(java.security.cert.X509CRL, java.security.cert.X509CRL, org.bouncycastle.jcajce.PKIXExtendedParameters):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.bouncycastle.pkix.jcajce.ReasonsMask processCRLD(java.security.cert.X509CRL r3, org.bouncycastle.asn1.x509.DistributionPoint r4) throws org.bouncycastle.pkix.jcajce.AnnotatedException {
        /*
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = org.bouncycastle.asn1.x509.Extension.issuingDistributionPoint     // Catch: java.lang.Exception -> L63
            org.bouncycastle.asn1.ASN1Primitive r0 = org.bouncycastle.pkix.jcajce.RevocationUtilities.getExtensionValue(r3, r0)     // Catch: java.lang.Exception -> L63
            org.bouncycastle.asn1.x509.IssuingDistributionPoint r3 = org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r0)     // Catch: java.lang.Exception -> L63
            if (r3 == 0) goto L35
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r3.getOnlySomeReasons()
            if (r0 == 0) goto L2f
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r4.getReasons()
            if (r0 == 0) goto L2f
            org.bouncycastle.pkix.jcajce.ReasonsMask r2 = new org.bouncycastle.pkix.jcajce.ReasonsMask
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r4.getReasons()
            r2.<init>(r0)
            org.bouncycastle.pkix.jcajce.ReasonsMask r1 = new org.bouncycastle.pkix.jcajce.ReasonsMask
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r3.getOnlySomeReasons()
            r1.<init>(r0)
            org.bouncycastle.pkix.jcajce.ReasonsMask r0 = r2.intersect(r1)
            return r0
        L2f:
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r3.getOnlySomeReasons()
            if (r0 != 0) goto L3e
        L35:
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r4.getReasons()
            if (r0 != 0) goto L3e
            org.bouncycastle.pkix.jcajce.ReasonsMask r0 = org.bouncycastle.pkix.jcajce.ReasonsMask.allReasons
            return r0
        L3e:
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r4.getReasons()
            if (r0 != 0) goto L59
            org.bouncycastle.pkix.jcajce.ReasonsMask r1 = org.bouncycastle.pkix.jcajce.ReasonsMask.allReasons
        L46:
            if (r3 != 0) goto L4f
            org.bouncycastle.pkix.jcajce.ReasonsMask r2 = org.bouncycastle.pkix.jcajce.ReasonsMask.allReasons
        L4a:
            org.bouncycastle.pkix.jcajce.ReasonsMask r0 = r1.intersect(r2)
            return r0
        L4f:
            org.bouncycastle.pkix.jcajce.ReasonsMask r2 = new org.bouncycastle.pkix.jcajce.ReasonsMask
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r3.getOnlySomeReasons()
            r2.<init>(r0)
            goto L4a
        L59:
            org.bouncycastle.pkix.jcajce.ReasonsMask r1 = new org.bouncycastle.pkix.jcajce.ReasonsMask
            org.bouncycastle.asn1.x509.ReasonFlags r0 = r4.getReasons()
            r1.<init>(r0)
            goto L46
        L63:
            r2 = move-exception
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r0 = "Issuing distribution point extension could not be decoded."
            r1.<init>(r0, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pkix.jcajce.RFC3280CertPathUtilities.processCRLD(java.security.cert.X509CRL, org.bouncycastle.asn1.x509.DistributionPoint):org.bouncycastle.pkix.jcajce.ReasonsMask");
    }

    public static Set processCRLF(X509CRL x509crl, Object obj, X509Certificate x509Certificate, PublicKey publicKey, PKIXExtendedParameters pKIXExtendedParameters, List list, JcaJceHelper jcaJceHelper) throws AnnotatedException, IOException {
        int i;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(x509crl.getIssuerX500Principal().getEncoded());
            PKIXCertStoreSelector<? extends Certificate> pKIXCertStoreSelectorBuild = new PKIXCertStoreSelector.Builder(x509CertSelector).build();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                RevocationUtilities.findCertificates(linkedHashSet, pKIXCertStoreSelectorBuild, pKIXExtendedParameters.getCertificateStores());
                RevocationUtilities.findCertificates(linkedHashSet, pKIXCertStoreSelectorBuild, pKIXExtendedParameters.getCertStores());
                linkedHashSet.add(x509Certificate);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = linkedHashSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (x509Certificate2.equals(x509Certificate)) {
                        arrayList.add(x509Certificate2);
                        arrayList2.add(publicKey);
                    } else {
                        try {
                            CertPathBuilder certPathBuilderCreateCertPathBuilder = jcaJceHelper.createCertPathBuilder("PKIX");
                            X509CertSelector x509CertSelector2 = new X509CertSelector();
                            x509CertSelector2.setCertificate(x509Certificate2);
                            PKIXExtendedParameters.Builder builder = new PKIXExtendedParameters.Builder(pKIXExtendedParameters);
                            builder.setTargetConstraints(new PKIXCertStoreSelector.Builder(x509CertSelector2).build());
                            if (list.contains(x509Certificate2)) {
                                builder.setRevocationEnabled(false);
                            } else {
                                builder.setRevocationEnabled(true);
                            }
                            List<? extends Certificate> certificates = certPathBuilderCreateCertPathBuilder.build(new PKIXExtendedBuilderParameters.Builder(builder.build()).build()).getCertPath().getCertificates();
                            arrayList.add(x509Certificate2);
                            arrayList2.add(RevocationUtilities.getNextWorkingKey(certificates, 0, jcaJceHelper));
                        } catch (CertPathBuilderException e) {
                            throw new AnnotatedException("CertPath for CRL signer failed to validate.", e);
                        } catch (CertPathValidatorException e2) {
                            throw new AnnotatedException("Public key of issuer certificate of CRL could not be retrieved.", e2);
                        } catch (Exception e3) {
                            throw new AnnotatedException(e3.getMessage());
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                AnnotatedException annotatedException = null;
                for (i = 0; i < arrayList.size(); i++) {
                    boolean[] keyUsage = ((X509Certificate) arrayList.get(i)).getKeyUsage();
                    if (keyUsage == null || (keyUsage.length > 6 && keyUsage[6])) {
                        hashSet.add(arrayList2.get(i));
                    } else {
                        annotatedException = new AnnotatedException("Issuer certificate key usage extension does not permit CRL signing.");
                    }
                }
                if (hashSet.isEmpty() && annotatedException == null) {
                    throw new AnnotatedException("Cannot find a valid issuer certificate.");
                }
                if (!hashSet.isEmpty() || annotatedException == null) {
                    return hashSet;
                }
                throw annotatedException;
            } catch (AnnotatedException e4) {
                throw new AnnotatedException("Issuer certificate for CRL cannot be searched.", e4);
            }
        } catch (IOException e5) {
            throw new AnnotatedException("subject criteria for certificate selector to find issuer certificate for CRL could not be set", e5);
        }
    }

    public static PublicKey processCRLG(X509CRL x509crl, Set set) throws NoSuchAlgorithmException, SignatureException, AnnotatedException, InvalidKeyException, CRLException, NoSuchProviderException {
        Iterator it = set.iterator();
        Exception e = null;
        while (it.hasNext()) {
            PublicKey publicKey = (PublicKey) it.next();
            try {
                x509crl.verify(publicKey);
                return publicKey;
            } catch (Exception e2) {
                e = e2;
            }
        }
        throw new AnnotatedException("Cannot verify CRL.", e);
    }

    public static X509CRL processCRLH(Set set, PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, AnnotatedException, InvalidKeyException, CRLException, NoSuchProviderException {
        Iterator it = set.iterator();
        Exception e = null;
        while (it.hasNext()) {
            X509CRL x509crl = (X509CRL) it.next();
            try {
                x509crl.verify(publicKey);
                return x509crl;
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        throw new AnnotatedException("Cannot verify delta CRL.", e);
    }

    public static void processCRLI(Date date, X509CRL x509crl, Object obj, CertStatus certStatus, PKIXExtendedParameters pKIXExtendedParameters) {
        if (!pKIXExtendedParameters.isUseDeltasEnabled() || x509crl == null) {
            return;
        }
        RevocationUtilities.getCertStatus(date, x509crl, obj, certStatus);
    }

    public static void processCRLJ(Date date, X509CRL x509crl, Object obj, CertStatus certStatus) {
        if (certStatus.getCertStatus() == 11) {
            RevocationUtilities.getCertStatus(date, x509crl, obj, certStatus);
        }
    }
}
