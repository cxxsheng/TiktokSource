package com.ss.android.ugc.aweme.account.saas.api.bean;

import X.C01H9;
import X.C0UZM;
import X.C0UZT;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IntegratedLoginParams implements C01H9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final C0UZT LJ;
    public final String LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntegratedLoginParams)) {
            return false;
        }
        IntegratedLoginParams integratedLoginParams = (IntegratedLoginParams) obj;
        return Intrinsics.areEqual(this.LIZ, integratedLoginParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, integratedLoginParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, integratedLoginParams.LIZJ) && this.LIZLLL == integratedLoginParams.LIZLLL && Intrinsics.areEqual(this.LJ, integratedLoginParams.LJ) && Intrinsics.areEqual(this.LJFF, integratedLoginParams.LJFF) && this.LJI == integratedLoginParams.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C0UZT c0uzt = this.LJ;
        int iHashCode4 = (iHashCode3 + (c0uzt == null ? 0 : c0uzt.hashCode())) * 31;
        String str3 = this.LJFF;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntegratedLoginParams(secUid=");
        sb.append(this.LIZ);
        sb.append(", mobile=");
        sb.append(this.LIZIZ);
        sb.append(", mobileCard=");
        sb.append(this.LIZJ);
        sb.append(", fromRelation=");
        sb.append(this.LIZLLL);
        sb.append(", phoneOneKeyParam=");
        sb.append(this.LJ);
        sb.append(", accountShareInfoDTicket=");
        sb.append(this.LJFF);
        sb.append(", needLiteUser=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class OneLoginPhoneBean implements Serializable {
        public static final C0UZM Companion = new Object() { // from class: X.0UZM
        };
        public final String accessCode;
        public final String from;
        public final String fromMobLabel;
        public final String mobile;

        public final OneLoginPhoneBean copy(String mobile, String from, String fromMobLabel, String str) {
            Intrinsics.checkNotNullParameter(mobile, "mobile");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(fromMobLabel, "fromMobLabel");
            return new OneLoginPhoneBean(mobile, from, fromMobLabel, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OneLoginPhoneBean)) {
                return false;
            }
            OneLoginPhoneBean oneLoginPhoneBean = (OneLoginPhoneBean) obj;
            return Intrinsics.areEqual(this.mobile, oneLoginPhoneBean.mobile) && Intrinsics.areEqual(this.from, oneLoginPhoneBean.from) && Intrinsics.areEqual(this.fromMobLabel, oneLoginPhoneBean.fromMobLabel) && Intrinsics.areEqual(this.accessCode, oneLoginPhoneBean.accessCode);
        }

        public int hashCode() {
            int iHashCode = ((((this.mobile.hashCode() * 31) + this.from.hashCode()) * 31) + this.fromMobLabel.hashCode()) * 31;
            String str = this.accessCode;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OneLoginPhoneBean(mobile=");
            sb.append(this.mobile);
            sb.append(", from=");
            sb.append(this.from);
            sb.append(", fromMobLabel=");
            sb.append(this.fromMobLabel);
            sb.append(", accessCode=");
            sb.append(this.accessCode);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAccessCode() {
            return this.accessCode;
        }

        public final String getFrom() {
            return this.from;
        }

        public final String getFromMobLabel() {
            return this.fromMobLabel;
        }

        public final String getMobile() {
            return this.mobile;
        }

        public final boolean isValidate() {
            return !TextUtils.isEmpty(this.mobile);
        }

        public OneLoginPhoneBean(String mobile, String from, String fromMobLabel, String str) {
            Intrinsics.checkNotNullParameter(mobile, "mobile");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(fromMobLabel, "fromMobLabel");
            this.mobile = mobile;
            this.from = from;
            this.fromMobLabel = fromMobLabel;
            this.accessCode = str;
        }
    }

    @Override // X.C01H9
    public final Map<String, String> toMap() throws UnsupportedEncodingException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = ProfileManager.VERSION;
        linkedHashMap.put("mix_mode", ProfileManager.VERSION);
        linkedHashMap.put("sec_user_id", this.LIZ);
        linkedHashMap.put("sec_uid", this.LIZ);
        String str2 = this.LIZIZ;
        if (str2 != null) {
            String strEncryptWithXor = StringUtils.encryptWithXor(str2);
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor, "encryptWithXor(...)");
            linkedHashMap.put("mobile", strEncryptWithXor);
        }
        String str3 = this.LIZJ;
        if (str3 != null) {
            linkedHashMap.put("mobile_card", str3);
        }
        linkedHashMap.put("from_relation", String.valueOf(this.LIZLLL));
        C0UZT c0uzt = this.LJ;
        if (c0uzt != null) {
            String str4 = c0uzt.LIZ;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put("mask_mobile", str4);
            String str6 = c0uzt.LIZIZ;
            if (str6 == null) {
                str6 = "";
            }
            linkedHashMap.put("token", str6);
            String str7 = c0uzt.LIZJ;
            if (str7 == null) {
                str7 = "";
            }
            linkedHashMap.put("validate_token", str7);
            String str8 = c0uzt.LIZLLL;
            if (str8 == null) {
                str8 = "";
            }
            linkedHashMap.put("from", str8);
            String str9 = c0uzt.LJ;
            if (str9 != null) {
                str5 = str9;
            }
            linkedHashMap.put("provider_app_id", str5);
        }
        String str10 = this.LJFF;
        if (str10 != null && str10.length() != 0) {
            String strEncryptWithXor2 = StringUtils.encryptWithXor(str10);
            Intrinsics.checkNotNullExpressionValue(strEncryptWithXor2, "encryptWithXor(...)");
            linkedHashMap.put("d_ticket", strEncryptWithXor2);
        }
        if (!this.LJI) {
            str = "0";
        }
        linkedHashMap.put("user_api_need_combine", str);
        return linkedHashMap;
    }

    public IntegratedLoginParams(String secUid, String str, String str2, boolean z, C0UZT c0uzt, String str3) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = secUid;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = c0uzt;
        this.LJFF = str3;
        this.LJI = true;
    }
}
