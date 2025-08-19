package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.api.fo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AdSlot implements TTAdSlot {
    public String a;
    public boolean aq;
    public float b;
    public int c;
    public String d;
    public int dz;
    public int fo;
    public String i;
    public int jd;
    public String li;
    public TTAdLoadType nl;
    public String o;
    public int[] pj;
    public boolean q;
    public boolean qp;
    public int qu;
    public float rh;
    public int rr;
    public String rw;
    public String s;
    public String sm;

    /* renamed from: t, reason: collision with root package name */
    public int f8113t;
    public String xj;
    public String xu;
    public int yb;
    public String yv;
    public int z;

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getAdCount() {
        return this.dz;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getAdId() {
        return this.s;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public TTAdLoadType getAdLoadType() {
        return this.nl;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getAdType() {
        return this.qu;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getAdloadSeq() {
        return this.jd;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getBidAdm() {
        return this.d;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getCodeId() {
        return this.yv;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getCreativeId() {
        return this.a;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getDurationSlotType() {
        return this.yb;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public float getExpressViewAcceptedHeight() {
        return this.rh;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public float getExpressViewAcceptedWidth() {
        return this.b;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getExt() {
        return this.rw;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int[] getExternalABVid() {
        return this.pj;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getExtraSmartLookParam() {
        return this.sm;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getImgAcceptedHeight() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getImgAcceptedWidth() {
        return this.fo;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getMediaExtra() {
        return this.i;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getNativeAdType() {
        return this.f8113t;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getOrientation() {
        return this.rr;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public int getRewardAmount() {
        return this.c;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getRewardName() {
        return this.xu;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getUserData() {
        return this.li;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getUserID() {
        return this.o;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public boolean isAutoPlay() {
        return this.qp;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public boolean isSupportDeepLink() {
        return this.q;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public boolean isSupportRenderConrol() {
        return this.aq;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public String getPrimeRit() {
        String str = this.xj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public AdSlot() {
        this.rr = 2;
        this.qp = true;
    }

    public static class Builder {
        public String a;
        public String d;
        public String i;
        public String jd;
        public String li;
        public int o;
        public String pj;
        public String q;
        public int qp;
        public float qu;
        public boolean rh;
        public float rr;
        public String rw;
        public String sm;
        public int xj;
        public int xu;
        public int[] yb;
        public String yv;
        public int fo = 640;
        public int z = 320;
        public boolean b = true;
        public int dz = 1;
        public String aq = "defaultUser";
        public int c = 2;

        /* renamed from: t, reason: collision with root package name */
        public boolean f8114t = true;
        public TTAdLoadType s = TTAdLoadType.UNKNOWN;

        public Builder supportRenderControl() {
            this.rh = true;
            return this;
        }

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.yv = this.yv;
            adSlot.dz = this.dz;
            adSlot.q = this.b;
            adSlot.aq = this.rh;
            adSlot.fo = this.fo;
            adSlot.z = this.z;
            float f = this.rr;
            if (f <= 0.0f) {
                adSlot.b = this.fo;
                adSlot.rh = this.z;
            } else {
                adSlot.b = f;
                adSlot.rh = this.qu;
            }
            adSlot.i = this.q;
            adSlot.o = this.aq;
            adSlot.rr = this.c;
            adSlot.f8113t = this.xu;
            adSlot.qp = this.f8114t;
            adSlot.pj = this.yb;
            adSlot.jd = this.qp;
            adSlot.xj = this.pj;
            adSlot.sm = this.i;
            adSlot.s = this.a;
            adSlot.a = this.rw;
            adSlot.rw = this.li;
            adSlot.qu = this.o;
            adSlot.d = this.sm;
            adSlot.li = this.jd;
            adSlot.nl = this.s;
            adSlot.c = this.xj;
            adSlot.xu = this.d;
            return adSlot;
        }

        public Builder setAdId(String str) {
            this.a = str;
            return this;
        }

        public Builder setAdLoadType(TTAdLoadType tTAdLoadType) {
            this.s = tTAdLoadType;
            return this;
        }

        public Builder setAdType(int i) {
            this.o = i;
            return this;
        }

        public Builder setAdloadSeq(int i) {
            this.qp = i;
            return this;
        }

        public Builder setCodeId(String str) {
            this.yv = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.rw = str;
            return this;
        }

        public Builder setExt(String str) {
            this.li = str;
            return this;
        }

        public Builder setExternalABVid(int... iArr) {
            this.yb = iArr;
            return this;
        }

        public Builder setExtraParam(String str) {
            this.i = str;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.f8114t = z;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.q = str;
            return this;
        }

        public Builder setNativeAdType(int i) {
            this.xu = i;
            return this;
        }

        public Builder setOrientation(int i) {
            this.c = i;
            return this;
        }

        public Builder setPrimeRit(String str) {
            this.pj = str;
            return this;
        }

        public Builder setRewardAmount(int i) {
            this.xj = i;
            return this;
        }

        public Builder setRewardName(String str) {
            this.d = str;
            return this;
        }

        public Builder setSupportDeepLink(boolean z) {
            this.b = z;
            return this;
        }

        public Builder setUserData(String str) {
            this.jd = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.aq = str;
            return this;
        }

        public Builder withBid(String str) {
            if (str == null) {
                return this;
            }
            this.sm = str;
            return this;
        }

        public Builder setAdCount(int i) {
            if (i <= 0) {
                fo.z("TT_AD_SDK", "setAdCount: adCount must greater than 0 ");
                i = 1;
            } else if (i > 20) {
                fo.z("TT_AD_SDK", "setAdCount: adCount must less than or equal to 20 ");
                i = 20;
            }
            this.dz = i;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.rr = f;
            this.qu = f2;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.fo = i;
            this.z = i2;
            return this;
        }
    }

    public JSONObject toJsonObj() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.yv);
            jSONObject.put("mIsAutoPlay", this.qp);
            jSONObject.put("mImgAcceptedWidth", this.fo);
            jSONObject.put("mImgAcceptedHeight", this.z);
            jSONObject.put("mExpressViewAcceptedWidth", this.b);
            jSONObject.put("mExpressViewAcceptedHeight", this.rh);
            jSONObject.put("mAdCount", this.dz);
            jSONObject.put("mSupportDeepLink", this.q);
            jSONObject.put("mSupportRenderControl", this.aq);
            jSONObject.put("mMediaExtra", this.i);
            jSONObject.put("mUserID", this.o);
            jSONObject.put("mOrientation", this.rr);
            jSONObject.put("mNativeAdType", this.f8113t);
            jSONObject.put("mAdloadSeq", this.jd);
            jSONObject.put("mPrimeRit", this.xj);
            jSONObject.put("mExtraSmartLookParam", this.sm);
            jSONObject.put("mAdId", this.s);
            jSONObject.put("mCreativeId", this.a);
            jSONObject.put("mExt", this.rw);
            jSONObject.put("mBidAdm", this.d);
            jSONObject.put("mUserData", this.li);
            jSONObject.put("mAdLoadType", this.nl);
            jSONObject.put("mRewardName", this.xu);
            jSONObject.put("mRewardAmount", this.c);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.AdSlot", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdSlot{mCodeId='");
        sb.append(this.yv);
        sb.append('\'');
        sb.append(", mImgAcceptedWidth=");
        sb.append(this.fo);
        sb.append(", mImgAcceptedHeight=");
        sb.append(this.z);
        sb.append(", mExpressViewAcceptedWidth=");
        sb.append(this.b);
        sb.append(", mExpressViewAcceptedHeight=");
        sb.append(this.rh);
        sb.append(", mAdCount=");
        sb.append(this.dz);
        sb.append(", mSupportDeepLink=");
        sb.append(this.q);
        sb.append(", mSupportRenderControl=");
        sb.append(this.aq);
        sb.append(", mMediaExtra='");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", mUserID='");
        sb.append(this.o);
        sb.append('\'');
        sb.append(", mOrientation=");
        sb.append(this.rr);
        sb.append(", mNativeAdType=");
        sb.append(this.f8113t);
        sb.append(", mIsAutoPlay=");
        sb.append(this.qp);
        sb.append(", mPrimeRit");
        sb.append(this.xj);
        sb.append(", mAdloadSeq");
        sb.append(this.jd);
        sb.append(", mAdId");
        sb.append(this.s);
        sb.append(", mCreativeId");
        sb.append(this.a);
        sb.append(", mExt");
        sb.append(this.rw);
        sb.append(", mUserData");
        sb.append(this.li);
        sb.append(", mAdLoadType");
        sb.append(this.nl);
        sb.append(", mRewardName");
        sb.append(this.xu);
        sb.append(", mRewardAmount");
        sb.append(this.c);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public void setAdCount(int i) {
        this.dz = i;
    }

    public void setAdLoadType(TTAdLoadType tTAdLoadType) {
        this.nl = tTAdLoadType;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public void setDurationSlotType(int i) {
        this.yb = i;
    }

    public void setExternalABVid(int... iArr) {
        this.pj = iArr;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdSlot
    public void setNativeAdType(int i) {
        this.f8113t = i;
    }

    public void setUserData(String str) {
        this.li = str;
    }

    public void setGroupLoadMore(int i) {
        this.i = yv(this.i, i);
    }

    private String yv(String str, int i) throws JSONException {
        JSONObject jSONObject;
        if (i < 1) {
            return str;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str);
            }
            jSONObject.put("_tt_group_load_more", i);
            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return str;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.AdSlot", "yv", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }
}
