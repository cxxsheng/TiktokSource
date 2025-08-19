package com.bytedance.bpea.basics;

import X.C1250460iXJ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PrivacyCert extends BaseCert {
    public static final C1250460iXJ Companion = new Object() { // from class: X.0iXJ
    };
    public final PrivacyPoint privacyPoint;
    public final PrivacyPolicy[] privacyPolicies;
    public final String usage;

    public final PrivacyCert copy(PrivacyPoint privacyPoint, String str, PrivacyPolicy[] privacyPolicyArr) {
        return new PrivacyCert(privacyPoint, str, privacyPolicyArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyCert)) {
            return false;
        }
        PrivacyCert privacyCert = (PrivacyCert) obj;
        return Intrinsics.areEqual(this.privacyPoint, privacyCert.privacyPoint) && Intrinsics.areEqual(this.usage, privacyCert.usage) && Intrinsics.areEqual(this.privacyPolicies, privacyCert.privacyPolicies);
    }

    public int hashCode() {
        PrivacyPoint privacyPoint = this.privacyPoint;
        int iHashCode = (privacyPoint != null ? privacyPoint.hashCode() : 0) * 31;
        String str = this.usage;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        PrivacyPolicy[] privacyPolicyArr = this.privacyPolicies;
        return iHashCode2 + (privacyPolicyArr != null ? Arrays.hashCode(privacyPolicyArr) : 0);
    }

    @Override // com.bytedance.bpea.basics.BaseCert
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyCert(privacyPoint=");
        sb.append(this.privacyPoint);
        sb.append(", usage=");
        sb.append(this.usage);
        sb.append(", privacyPolicies=");
        sb.append(Arrays.toString(this.privacyPolicies));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static final class Builder {
        public static final Companion Companion = new Companion();
        public String privacyCertId;
        public PrivacyPolicy[] privacyPolicies;
        public String tag;
        public String usage;

        @JvmStatic
        public static final Builder with(String str) {
            return Companion.with(str);
        }

        public final String getPrivacyCertId() {
            return this.privacyCertId;
        }

        public final PrivacyPolicy[] getPrivacyPolicies() {
            return this.privacyPolicies;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getUsage() {
            return this.usage;
        }

        public final PrivacyCert build() {
            PrivacyPoint privacyPoint = new PrivacyPoint(this.privacyCertId);
            privacyPoint.setTag(this.tag);
            return new PrivacyCert(privacyPoint, this.usage, this.privacyPolicies);
        }

        public final Builder tag(String str) {
            this.tag = str;
            return this;
        }

        public final Builder usage(String str) {
            this.usage = str;
            return this;
        }

        public static final class Companion {
            @JvmStatic
            public final Builder with(String str) {
                Builder builder = new Builder();
                builder.privacyCertId = str;
                return builder;
            }
        }

        public final Builder policies(PrivacyPolicy... privacyPolicyArr) {
            int length = privacyPolicyArr.length;
            PrivacyPolicy[] privacyPolicyArr2 = new PrivacyPolicy[length];
            for (int i = 0; i < length; i++) {
                privacyPolicyArr2[i] = privacyPolicyArr[i];
            }
            this.privacyPolicies = privacyPolicyArr2;
            return this;
        }
    }

    public final PrivacyPoint getPrivacyPoint() {
        return this.privacyPoint;
    }

    public final PrivacyPolicy[] getPrivacyPolicies() {
        return this.privacyPolicies;
    }

    public final String getUsage() {
        return this.usage;
    }

    @Override // com.bytedance.bpea.basics.BaseCert, com.bytedance.bpea.basics.Cert
    public JSONObject toJSON() {
        String tag;
        JSONObject json = super.toJSON();
        try {
            json.put("usage", this.usage);
            PrivacyPoint privacyPoint = this.privacyPoint;
            if (privacyPoint != null) {
                tag = privacyPoint.getTag();
            } else {
                tag = null;
            }
            json.put("tag", tag);
            JSONArray jSONArray = new JSONArray();
            PrivacyPolicy[] privacyPolicyArr = this.privacyPolicies;
            if (privacyPolicyArr != null) {
                for (PrivacyPolicy privacyPolicy : privacyPolicyArr) {
                    jSONArray.put(privacyPolicy.getDataType());
                }
            }
            json.put("dataType", jSONArray.toString());
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.basics.PrivacyCert", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return json;
        }
    }

    @Override // com.bytedance.bpea.basics.BaseCert, com.bytedance.bpea.basics.Cert
    public void validate(CertContext certContext) throws BPEAException {
        String id;
        super.validate(certContext);
        PrivacyPoint privacyPoint = this.privacyPoint;
        if (privacyPoint != null && (id = privacyPoint.getId()) != null && !StringsKt__StringsKt.isBlank(id)) {
            PrivacyPolicy[] privacyPolicyArr = this.privacyPolicies;
            if (privacyPolicyArr != null && privacyPolicyArr.length != 0) {
                String[] entryDataTypes = certContext.getEntryDataTypes();
                if (entryDataTypes != null && entryDataTypes.length != 0) {
                    String[] entryDataTypes2 = certContext.getEntryDataTypes();
                    if (entryDataTypes2 != null) {
                        for (String str : entryDataTypes2) {
                            boolean z = false;
                            for (PrivacyPolicy privacyPolicy : this.privacyPolicies) {
                                String dataType = privacyPolicy.getDataType();
                                if (dataType != null && dataType.equals(str)) {
                                    z = true;
                                }
                            }
                            if (!z) {
                                throw new BPEAException(-1, "dataType do not match");
                            }
                        }
                        return;
                    }
                    return;
                }
                throw new BPEAException(-1, "check dataType is empty");
            }
            throw new BPEAException(-1, "policy is empty");
        }
        throw new BPEAException(-1, "certId is empty");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PrivacyCert(PrivacyPoint privacyPoint, String str, PrivacyPolicy[] privacyPolicyArr) {
        String id;
        if (privacyPoint != null) {
            id = privacyPoint.getId();
        } else {
            id = null;
        }
        super(id, "PrivacyCert");
        this.privacyPoint = privacyPoint;
        this.usage = str;
        this.privacyPolicies = privacyPolicyArr;
    }
}
