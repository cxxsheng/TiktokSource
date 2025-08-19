package org.bouncycastle.jce.provider;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.util.Selector;
import org.bouncycastle.x509.ExtendedPKIXParameters;
import org.bouncycastle.x509.X509AttributeCertStoreSelector;
import org.bouncycastle.x509.X509AttributeCertificate;

/* loaded from: classes41.dex */
public class PKIXAttrCertPathValidatorSpi extends CertPathValidatorSpi {
    public final JcaJceHelper helper = new BCJcaJceHelper();

    @Override // java.security.cert.CertPathValidatorSpi
    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathBuilderException, NoSuchAlgorithmException, SignatureException, AnnotatedException, IOException, InvalidKeyException, CertPathValidatorException, CRLException, NoSuchProviderException, InvalidAlgorithmParameterException {
        PKIXExtendedParameters pKIXExtendedParametersBuild;
        boolean z = certPathParameters instanceof ExtendedPKIXParameters;
        if (!z && !(certPathParameters instanceof PKIXExtendedParameters)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Parameters must be a ");
            sb.append(ExtendedPKIXParameters.class.getName());
            sb.append(" instance.");
            throw new InvalidAlgorithmParameterException(StringBuilderCache.release(sb));
        }
        Set hashSet = new HashSet();
        Set hashSet2 = new HashSet();
        Set hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        if (certPathParameters instanceof PKIXParameters) {
            PKIXExtendedParameters.Builder builder = new PKIXExtendedParameters.Builder((PKIXParameters) certPathParameters);
            if (z) {
                ExtendedPKIXParameters extendedPKIXParameters = (ExtendedPKIXParameters) certPathParameters;
                builder.setUseDeltasEnabled(extendedPKIXParameters.isUseDeltasEnabled());
                builder.setValidityModel(extendedPKIXParameters.getValidityModel());
                hashSet = extendedPKIXParameters.getAttrCertCheckers();
                hashSet2 = extendedPKIXParameters.getProhibitedACAttributes();
                hashSet3 = extendedPKIXParameters.getNecessaryACAttributes();
            }
            pKIXExtendedParametersBuild = builder.build();
        } else {
            pKIXExtendedParametersBuild = (PKIXExtendedParameters) certPathParameters;
        }
        Date date = new Date();
        Date validityDate = CertPathValidatorUtilities.getValidityDate(pKIXExtendedParametersBuild, date);
        Selector targetConstraints = pKIXExtendedParametersBuild.getTargetConstraints();
        if (!(targetConstraints instanceof X509AttributeCertStoreSelector)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TargetConstraints must be an instance of ");
            sb2.append(X509AttributeCertStoreSelector.class.getName());
            sb2.append(" for ");
            sb2.append(getClass().getName());
            sb2.append(" class.");
            throw new InvalidAlgorithmParameterException(StringBuilderCache.release(sb2));
        }
        X509AttributeCertificate attributeCert = ((X509AttributeCertStoreSelector) targetConstraints).getAttributeCert();
        CertPath certPathProcessAttrCert1 = RFC3281CertPathUtilities.processAttrCert1(attributeCert, pKIXExtendedParametersBuild);
        CertPathValidatorResult certPathValidatorResultProcessAttrCert2 = RFC3281CertPathUtilities.processAttrCert2(certPath, pKIXExtendedParametersBuild);
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(0);
        RFC3281CertPathUtilities.processAttrCert3(x509Certificate, pKIXExtendedParametersBuild);
        RFC3281CertPathUtilities.processAttrCert4(x509Certificate, hashSet4);
        RFC3281CertPathUtilities.processAttrCert5(attributeCert, validityDate);
        RFC3281CertPathUtilities.processAttrCert7(attributeCert, certPath, certPathProcessAttrCert1, pKIXExtendedParametersBuild, hashSet);
        RFC3281CertPathUtilities.additionalChecks(attributeCert, hashSet2, hashSet3);
        RFC3281CertPathUtilities.checkCRLs(attributeCert, pKIXExtendedParametersBuild, date, validityDate, x509Certificate, certPath.getCertificates(), this.helper);
        return certPathValidatorResultProcessAttrCert2;
    }
}
