package org.bouncycastle.jce.provider;

import java.security.Permission;
import java.security.spec.DSAParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;
import org.bouncycastle.jcajce.spec.DHDomainParameterSpec;
import org.bouncycastle.jce.spec.ECParameterSpec;

/* loaded from: classes41.dex */
public class BouncyCastleProviderConfiguration implements ProviderConfiguration {
    public volatile Object dhDefaultParams;
    public volatile ECParameterSpec ecImplicitCaParams;
    public static Permission BC_EC_LOCAL_PERMISSION = new ProviderConfigurationPermission("BC", "threadLocalEcImplicitlyCa");
    public static Permission BC_EC_PERMISSION = new ProviderConfigurationPermission("BC", "ecImplicitlyCa");
    public static Permission BC_DH_LOCAL_PERMISSION = new ProviderConfigurationPermission("BC", "threadLocalDhDefaultParams");
    public static Permission BC_DH_PERMISSION = new ProviderConfigurationPermission("BC", "DhDefaultParams");
    public static Permission BC_EC_CURVE_PERMISSION = new ProviderConfigurationPermission("BC", "acceptableEcCurves");
    public static Permission BC_ADDITIONAL_EC_CURVE_PERMISSION = new ProviderConfigurationPermission("BC", "additionalEcParameters");
    public ThreadLocal ecThreadSpec = new ThreadLocal();
    public ThreadLocal dhThreadSpec = new ThreadLocal();
    public volatile Set acceptableNamedCurves = new HashSet();
    public volatile Map additionalECParameters = new HashMap();

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public Set getAcceptableNamedCurves() {
        return Collections.unmodifiableSet(this.acceptableNamedCurves);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public Map getAdditionalECParameters() {
        return Collections.unmodifiableMap(this.additionalECParameters);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public DHParameterSpec getDHDefaultParameters(int i) {
        Object obj = this.dhThreadSpec.get();
        if (obj == null) {
            obj = this.dhDefaultParams;
        }
        if (obj instanceof DHParameterSpec) {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) obj;
            if (dHParameterSpec.getP().bitLength() == i) {
                return dHParameterSpec;
            }
        } else if (obj instanceof DHParameterSpec[]) {
            DHParameterSpec[] dHParameterSpecArr = (DHParameterSpec[]) obj;
            for (int i2 = 0; i2 != dHParameterSpecArr.length; i2++) {
                if (dHParameterSpecArr[i2].getP().bitLength() == i) {
                    return dHParameterSpecArr[i2];
                }
            }
        }
        DHParameters dHParameters = (DHParameters) CryptoServicesRegistrar.getSizedProperty(CryptoServicesRegistrar.Property.DH_DEFAULT_PARAMS, i);
        if (dHParameters != null) {
            return new DHDomainParameterSpec(dHParameters);
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public DSAParameterSpec getDSADefaultParameters(int i) {
        DSAParameters dSAParameters = (DSAParameters) CryptoServicesRegistrar.getSizedProperty(CryptoServicesRegistrar.Property.DSA_DEFAULT_PARAMS, i);
        if (dSAParameters != null) {
            return new DSAParameterSpec(dSAParameters.getP(), dSAParameters.getQ(), dSAParameters.getG());
        }
        return null;
    }

    @Override // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public ECParameterSpec getEcImplicitlyCa() {
        ECParameterSpec eCParameterSpec = (ECParameterSpec) this.ecThreadSpec.get();
        return eCParameterSpec != null ? eCParameterSpec : this.ecImplicitCaParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setParameter(java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.SecurityManager r1 = java.lang.System.getSecurityManager()
            java.lang.String r0 = "threadLocalEcImplicitlyCa"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            if (r1 == 0) goto L13
            java.security.Permission r0 = org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration.BC_EC_LOCAL_PERMISSION
            r1.checkPermission(r0)
        L13:
            boolean r0 = r4 instanceof org.bouncycastle.jce.spec.ECParameterSpec
            if (r0 != 0) goto L1f
            if (r4 == 0) goto Lbc
            java.security.spec.ECParameterSpec r4 = (java.security.spec.ECParameterSpec) r4
            org.bouncycastle.jce.spec.ECParameterSpec r4 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertSpec(r4)
        L1f:
            if (r4 == 0) goto Lbc
            java.lang.ThreadLocal r0 = r2.ecThreadSpec
            r0.set(r4)
        L26:
            return
        L27:
            java.lang.String r0 = "ecImplicitlyCa"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L45
            if (r1 == 0) goto L36
            java.security.Permission r0 = org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration.BC_EC_PERMISSION
            r1.checkPermission(r0)
        L36:
            boolean r0 = r4 instanceof org.bouncycastle.jce.spec.ECParameterSpec
            if (r0 != 0) goto Laf
            if (r4 == 0) goto Laf
            java.security.spec.ECParameterSpec r4 = (java.security.spec.ECParameterSpec) r4
            org.bouncycastle.jce.spec.ECParameterSpec r0 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertSpec(r4)
            r2.ecImplicitCaParams = r0
            return
        L45:
            java.lang.String r0 = "threadLocalDhDefaultParams"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L66
            if (r1 == 0) goto L54
            java.security.Permission r0 = org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration.BC_DH_LOCAL_PERMISSION
            r1.checkPermission(r0)
        L54:
            boolean r0 = r4 instanceof javax.crypto.spec.DHParameterSpec
            if (r0 != 0) goto Lb4
            boolean r0 = r4 instanceof javax.crypto.spec.DHParameterSpec[]
            if (r0 != 0) goto Lb4
            if (r4 == 0) goto Lb4
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "not a valid DHParameterSpec"
            r1.<init>(r0)
            throw r1
        L66:
            java.lang.String r0 = "DhDefaultParams"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L87
            if (r1 == 0) goto L75
            java.security.Permission r0 = org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration.BC_DH_PERMISSION
            r1.checkPermission(r0)
        L75:
            boolean r0 = r4 instanceof javax.crypto.spec.DHParameterSpec
            if (r0 != 0) goto Lc2
            boolean r0 = r4 instanceof javax.crypto.spec.DHParameterSpec[]
            if (r0 != 0) goto Lc2
            if (r4 == 0) goto Lc2
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "not a valid DHParameterSpec or DHParameterSpec[]"
            r1.<init>(r0)
            throw r1
        L87:
            java.lang.String r0 = "acceptableEcCurves"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9b
            if (r1 == 0) goto L96
            java.security.Permission r0 = org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration.BC_EC_CURVE_PERMISSION
            r1.checkPermission(r0)
        L96:
            java.util.Set r4 = (java.util.Set) r4
            r2.acceptableNamedCurves = r4
            return
        L9b:
            java.lang.String r0 = "additionalEcParameters"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L26
            if (r1 == 0) goto Laa
            java.security.Permission r0 = org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration.BC_ADDITIONAL_EC_CURVE_PERMISSION
            r1.checkPermission(r0)
        Laa:
            java.util.Map r4 = (java.util.Map) r4
            r2.additionalECParameters = r4
            return
        Laf:
            org.bouncycastle.jce.spec.ECParameterSpec r4 = (org.bouncycastle.jce.spec.ECParameterSpec) r4
            r2.ecImplicitCaParams = r4
            return
        Lb4:
            java.lang.ThreadLocal r0 = r2.dhThreadSpec
            if (r4 == 0) goto Lbe
            r0.set(r4)
            return
        Lbc:
            java.lang.ThreadLocal r0 = r2.ecThreadSpec
        Lbe:
            r0.remove()
            return
        Lc2:
            r2.dhDefaultParams = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.BouncyCastleProviderConfiguration.setParameter(java.lang.String, java.lang.Object):void");
    }
}
