package org.bouncycastle.jce.provider;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import org.bouncycastle.jcajce.PKIXCertStore;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.x509.ExtendedPKIXBuilderParameters;
import org.bouncycastle.x509.ExtendedPKIXParameters;

/* loaded from: classes41.dex */
public class PKIXCertPathBuilderSpi_8 extends CertPathBuilderSpi {
    public Exception certPathException;
    public final JcaJceHelper helper;
    public final boolean isForCRLCheck;

    public PKIXCertPathBuilderSpi_8() {
        this(false);
    }

    public PKIXCertPathBuilderSpi_8(boolean z) {
        this.helper = new BCJcaJceHelper();
        this.isForCRLCheck = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.security.cert.CertPathBuilderResult build(java.security.cert.X509Certificate r7, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters r8, java.util.List r9) throws org.bouncycastle.jce.provider.AnnotatedException {
        /*
            r6 = this;
            boolean r0 = r9.contains(r7)
            r5 = 0
            if (r0 == 0) goto L8
            return r5
        L8:
            java.util.Set r0 = r8.getExcludedCerts()
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto L13
            return r5
        L13:
            int r1 = r8.getMaxPathLength()
            r0 = -1
            if (r1 == r0) goto L27
            int r0 = r9.size()
            int r1 = r0 + (-1)
            int r0 = r8.getMaxPathLength()
            if (r1 <= r0) goto L27
            return r5
        L27:
            r9.add(r7)
            org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory r3 = new org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory     // Catch: java.lang.Exception -> Lee
            r3.<init>()     // Catch: java.lang.Exception -> Lee
            org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8 r2 = new org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8     // Catch: java.lang.Exception -> Lee
            boolean r0 = r6.isForCRLCheck     // Catch: java.lang.Exception -> Lee
            r2.<init>(r0)     // Catch: java.lang.Exception -> Lee
            org.bouncycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.util.Set r1 = r0.getTrustAnchors()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            org.bouncycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = r0.getSigProvider()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            boolean r0 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.isIssuerTrustAnchor(r7, r1, r0)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            if (r0 == 0) goto L7a
            java.security.cert.CertPath r4 = r3.engineGenerateCertPath(r9)     // Catch: java.lang.Exception -> L71
            java.security.cert.CertPathValidatorResult r0 = r2.engineValidate(r4, r8)     // Catch: java.lang.Exception -> L68
            java.security.cert.PKIXCertPathValidatorResult r0 = (java.security.cert.PKIXCertPathValidatorResult) r0     // Catch: java.lang.Exception -> L68
            java.security.cert.PKIXCertPathBuilderResult r3 = new java.security.cert.PKIXCertPathBuilderResult     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.security.cert.TrustAnchor r2 = r0.getTrustAnchor()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.security.cert.PolicyNode r1 = r0.getPolicyTree()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.security.PublicKey r0 = r0.getPublicKey()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            r3.<init>(r4, r2, r1, r0)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            return r3
        L68:
            r2 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = "Certification path could not be validated."
            r1.<init>(r0, r2)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            throw r1     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
        L71:
            r2 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = "Certification path could not be constructed from certificate list."
            r1.<init>(r0, r2)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            throw r1     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
        L7a:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            r2.<init>()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            org.bouncycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.util.List r0 = r0.getCertificateStores()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            r2.addAll(r0)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = org.bouncycastle.asn1.x509.Extension.issuerAlternativeName     // Catch: java.security.cert.CertificateParsingException -> Le5 org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = r0.getId()     // Catch: java.security.cert.CertificateParsingException -> Le5 org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            byte[] r1 = r7.getExtensionValue(r0)     // Catch: java.security.cert.CertificateParsingException -> Le5 org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            org.bouncycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: java.security.cert.CertificateParsingException -> Le5 org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.util.Map r0 = r0.getNamedCertificateStoreMap()     // Catch: java.security.cert.CertificateParsingException -> Le5 org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.util.List r0 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.getAdditionalStoresFromAltNames(r1, r0)     // Catch: java.security.cert.CertificateParsingException -> Le5 org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            r2.addAll(r0)     // Catch: java.security.cert.CertificateParsingException -> Le5 org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.util.HashSet r1 = new java.util.HashSet     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            r1.<init>()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            org.bouncycastle.jcajce.PKIXExtendedParameters r0 = r8.getBaseParameters()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Ldc
            java.util.List r0 = r0.getCertStores()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Ldc
            java.util.Collection r0 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.findIssuerCerts(r7, r0, r2)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Ldc
            r1.addAll(r0)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Ldc
            boolean r0 = r1.isEmpty()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            if (r0 != 0) goto Ld4
            java.util.Iterator r1 = r1.iterator()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
        Lc1:
            boolean r0 = r1.hasNext()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            if (r0 == 0) goto Lf9
            if (r5 != 0) goto Lf9
            java.lang.Object r0 = r1.next()     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.security.cert.CertPathBuilderResult r5 = r6.build(r0, r8, r9)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            goto Lc1
        Ld4:
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = "No issuer certificate for certificate in certification path found."
            r1.<init>(r0)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            throw r1     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
        Ldc:
            r2 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = "Cannot find issuer certificate for certificate in certification path."
            r1.<init>(r0, r2)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            throw r1     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
        Le5:
            r2 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = "No additional X.509 stores can be added from certificate locations."
            r1.<init>(r0, r2)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            throw r1     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
        Lee:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            java.lang.String r0 = "Exception creating support classes."
            r1.<init>(r0)     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
            throw r1     // Catch: org.bouncycastle.jce.provider.AnnotatedException -> Lf6
        Lf6:
            r0 = move-exception
            r6.certPathException = r0
        Lf9:
            if (r5 != 0) goto Lfe
            r9.remove(r7)
        Lfe:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8.build(java.security.cert.X509Certificate, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters, java.util.List):java.security.cert.CertPathBuilderResult");
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, AnnotatedException, InvalidAlgorithmParameterException {
        PKIXExtendedBuilderParameters pKIXExtendedBuilderParametersBuild;
        PKIXExtendedBuilderParameters.Builder builder;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            PKIXExtendedParameters.Builder builder2 = new PKIXExtendedParameters.Builder(pKIXBuilderParameters);
            if (certPathParameters instanceof ExtendedPKIXParameters) {
                ExtendedPKIXBuilderParameters extendedPKIXBuilderParameters = (ExtendedPKIXBuilderParameters) certPathParameters;
                Iterator it = extendedPKIXBuilderParameters.getAdditionalStores().iterator();
                while (it.hasNext()) {
                    builder2.addCertificateStore((PKIXCertStore) it.next());
                }
                builder = new PKIXExtendedBuilderParameters.Builder(builder2.build());
                builder.addExcludedCerts(extendedPKIXBuilderParameters.getExcludedCerts());
                builder.setMaxPathLength(extendedPKIXBuilderParameters.getMaxPathLength());
            } else {
                builder = new PKIXExtendedBuilderParameters.Builder(pKIXBuilderParameters);
            }
            pKIXExtendedBuilderParametersBuild = builder.build();
        } else {
            if (!(certPathParameters instanceof PKIXExtendedBuilderParameters)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Parameters must be an instance of ");
                sb.append(PKIXBuilderParameters.class.getName());
                sb.append(" or ");
                sb.append(PKIXExtendedBuilderParameters.class.getName());
                sb.append(".");
                throw new InvalidAlgorithmParameterException(StringBuilderCache.release(sb));
            }
            pKIXExtendedBuilderParametersBuild = (PKIXExtendedBuilderParameters) certPathParameters;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = CertPathValidatorUtilities.findTargets(pKIXExtendedBuilderParametersBuild).iterator();
        CertPathBuilderResult certPathBuilderResultBuild = null;
        while (true) {
            if (it2.hasNext()) {
                if (certPathBuilderResultBuild != null) {
                    break;
                }
                certPathBuilderResultBuild = build((X509Certificate) it2.next(), pKIXExtendedBuilderParametersBuild, arrayList);
            } else if (certPathBuilderResultBuild == null) {
                Exception exc = this.certPathException;
                if (exc != null) {
                    if (exc instanceof AnnotatedException) {
                        throw new CertPathBuilderException(this.certPathException.getMessage(), this.certPathException.getCause());
                    }
                    throw new CertPathBuilderException("Possible certificate chain could not be validated.", this.certPathException);
                }
                if (this.certPathException == null) {
                    throw new CertPathBuilderException("Unable to find certificate chain.");
                }
            }
        }
        return certPathBuilderResultBuild;
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.helper);
    }
}
