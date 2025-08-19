package com.ss.android.ugc.aweme.commercialize.log;

import X.C1288530jWi;
import X.C12YP;
import X.C1544500qBZ;
import X.C19818112Zc;
import X.C19818412Zf;
import X.C709802j7;
import X.C711102jK;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdLogBasicService implements IAdLogBasicService {
    public static volatile AdLogBasicService LIZ;

    public static AdLogBasicService LIZLLL() {
        if (LIZ == null) {
            synchronized (AdLogBasicService.class) {
                if (LIZ == null) {
                    LIZ = new AdLogBasicService();
                }
            }
        }
        return LIZ;
    }

    public static IAdLogBasicService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLogBasicService.class, false);
        if (serviceFromMap != null) {
            return (IAdLogBasicService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogBasicService
    public final Aweme LIZ(String creativeId) {
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        try {
            return AwemeService.LJIJI().LJIIJJI(creativeId);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.adl7", "gaw", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogBasicService
    public final void LIZIZ(String creativeId, C19818112Zc innerAdLog) {
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
        try {
            C12YP.LIZ(AwemeService.LJIJI().LJIIJJI(creativeId), innerAdLog);
            Result.m1866constructorimpl(innerAdLog);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.adl7", "exelint5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogBasicService
    public void onAdEvent(Context context, String tag, String str, String str2, String str3, long j, JSONObject jSONObject) throws JSONException {
        long j2;
        IMonitorDepend iMonitorDepend;
        String string;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        JSONObject jSONObject2 = jSONObject;
        String str4 = str3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        String str5 = "0";
        if (TextUtils.isEmpty(str4)) {
            str4 = "0";
        }
        String str6 = "";
        if (str2 != null) {
            str6 = str2;
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        Long lValueOf = Long.valueOf(j);
        if (str4 == null) {
            CrashlyticsWrapper.log("AdLogSwitchHelper.doAdEvent() receive null creativeId");
        } else {
            str5 = str4;
        }
        String str7 = "umeng";
        if (TextUtils.equals("click", str6)) {
            C19818412Zf c19818412Zf = C19818412Zf.LIZ;
            if (!TextUtils.isEmpty(str)) {
                Intrinsics.checkNotNull(str);
                str7 = str;
            }
            if (lValueOf != null) {
                jLongValue3 = lValueOf.longValue();
            } else {
                jLongValue3 = 0;
            }
            c19818412Zf.onEvent(str7, tag, str6, str4, jLongValue3, jSONObject2);
            return;
        }
        if (!TextUtils.isEmpty(tag)) {
            jSONObject2.put("tag", tag);
        }
        if (!TextUtils.isEmpty(str5)) {
            try {
                j2 = Long.parseLong(str5);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.adl14", "senonlv3l", "java/lang/Throwable", ProfileManager.VERSION);
                j2 = 0;
            }
            if (j2 <= 0) {
                if (jSONObject2.has("value") && (iMonitorDepend = C1544500qBZ.LIZJ) != null) {
                    jSONObject2.put("ad_staging_name", "ad_error_creative_id");
                    jSONObject2.put("tag", tag);
                    jSONObject2.put("label", str6);
                    jSONObject2.put("ad_event_version", "3");
                    iMonitorDepend.monitorStatusRate("ad_staging_format_error", 0, jSONObject2);
                }
            } else {
                jSONObject2.put("value", str5);
            }
        }
        if (lValueOf != null) {
            string = lValueOf.toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            jSONObject2.put("ext_value", String.valueOf(lValueOf));
        }
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            str7 = str;
        }
        jSONObject2.put("category", str7);
        int i = C711102jK.LIZ;
        if (C709802j7.LIZIZ()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str6, jSONObject2, "com.ss.android.ugc.aweme.commercialize.utils.AdAsyncLogHelper", "com.ss.android.ugc.aweme.commercialize.utils.AdAsyncLogHelper", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            C1288530jWi c1288530jWi = C1288530jWi.LIZ;
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str5);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            if (lValueOf != null) {
                jLongValue2 = lValueOf.longValue();
            } else {
                jLongValue2 = 0;
            }
            c1288530jWi.onAdEvent(str7, tag, str6, jLongValue, jLongValue2, jSONObject2);
            return;
        }
        if (MiniAppServiceProxy.inst().getService().getMobClickCombinerIpcService().isEnabled()) {
            MiniAppServiceProxy.inst().getService().getMobClickCombinerIpcService().onEventV3(str6, jSONObject2);
        }
        if (!MiniGameServiceProxy.inst().getService().getMobClickCombinerIpcService().isEnabled()) {
            return;
        }
        MiniGameServiceProxy.inst().getService().getMobClickCombinerIpcService().onEventV3(str6, jSONObject2);
    }
}
