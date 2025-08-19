package com.bytedance.bdp.appbase.base.launchcache.meta;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.change.DdlTimeType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BizCustomXconfig {
    public static final Companion Companion = new Companion();
    public static final Lazy<Application> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(179));
    public final JSONObject LIZ;
    public TrustExtra LIZIZ;
    public final Lazy LIZJ;

    public final JSONObject getJsonValue() {
        return (JSONObject) this.LIZJ.getValue();
    }

    public final TrustExtra getTrustExtra() {
        TrustExtra trustExtra = this.LIZIZ;
        if (trustExtra != null) {
            Intrinsics.checkNotNull(trustExtra);
            return trustExtra;
        }
        TrustExtra trustExtraCreate = TrustExtra.Companion.create(this.LIZ.optString("trust", null));
        this.LIZIZ = trustExtraCreate;
        Intrinsics.checkNotNull(trustExtraCreate);
        return trustExtraCreate;
    }

    public static final class Companion {
        public static SharedPreferences LIZ(Context context) {
            SharedPreferences processSafeSp = ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getProcessSafeSp(context, "biz_custom_xconfig");
            Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInst().getService(Bdp…    SP_NAME\n            )");
            return processSafeSp;
        }

        public final void clearAllRecord(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            LIZ(context).edit().clear().apply();
        }

        @JvmStatic
        public static void LIZIZ(Context context, BizCustomXconfigRecord entity) throws JSONException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entity, "entity");
            if (!TextUtils.isEmpty(entity.LIZ) && !TextUtils.isEmpty(entity.mpName)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mpName", entity.mpName);
                jSONObject.put("industry", entity.industry);
                jSONObject.put("trustLevel", entity.trustLevel);
                jSONObject.put(DdlTimeType.versionCode, entity.versionCode);
                jSONObject.put("interceptTaskId", entity.interceptTaskId);
                jSONObject.put("version", entity.version);
                jSONObject.put("timeStamp", entity.timeStamp);
                LIZ(context).edit().putString(entity.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
            }
        }

        public final BizCustomXconfigRecord getRecord(Context context, String appId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appId, "appId");
            if (TextUtils.isEmpty(appId)) {
                return null;
            }
            String string = LIZ(context).getString(appId, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("mpName");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"mpName\")");
                String strOptString2 = jSONObject.optString("industry");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"industry\")");
                return new BizCustomXconfigRecord(jSONObject.optInt("trustLevel"), appId, strOptString, strOptString2, jSONObject.optString("interceptTaskId", null), jSONObject.optLong(DdlTimeType.versionCode), jSONObject.optLong("timeStamp"), jSONObject.optString("version"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.lau2.met3.biz4", "grec", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("BizCustomXconfig", th);
                return null;
            }
        }

        @JvmStatic
        public final void recordBizCustomXConfigInfo(Context context, MetaInfo metaInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            if (metaInfo.trustExtra().isEmpty()) {
                String appId = metaInfo.appId;
                Intrinsics.checkNotNullParameter(appId, "appId");
                LIZ(context).edit().remove(appId).apply();
                return;
            }
            try {
                String str = metaInfo.appId;
                String str2 = metaInfo.appName;
                String industry = metaInfo.trustExtra().getIndustry();
                Intrinsics.checkNotNullExpressionValue(industry, "metaInfo.trustExtra().industry");
                LIZIZ(context, new BizCustomXconfigRecord(metaInfo.trustExtra().getLevel(), str, str2, industry, metaInfo.trustExtra().getIntercept_task_id(), metaInfo.versionCode, System.currentTimeMillis(), metaInfo.trustExtra().getVersion()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.biz4", "recbizcusxconi", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BizCustomXconfig", e);
            }
        }

        public static final class BizCustomXconfigRecord {
            public final String LIZ;
            public final String industry;
            public final String interceptTaskId;
            public final String mpName;
            public final long timeStamp;
            public final int trustLevel;
            public final String version;
            public final long versionCode;

            public BizCustomXconfigRecord(int i, String mpId, String mpName, String industry, String str, long j, long j2, String str2) {
                Intrinsics.checkNotNullParameter(mpId, "mpId");
                Intrinsics.checkNotNullParameter(mpName, "mpName");
                Intrinsics.checkNotNullParameter(industry, "industry");
                this.LIZ = mpId;
                this.mpName = mpName;
                this.industry = industry;
                this.trustLevel = i;
                this.versionCode = j;
                this.interceptTaskId = str;
                this.version = str2;
                this.timeStamp = j2;
            }
        }
    }

    public BizCustomXconfig(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 229));
    }
}
