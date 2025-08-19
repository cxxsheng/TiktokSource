package com.bytedance.im.mangguo;

import X.C1157360g79;
import X.C1351540lAL;
import X.C1725540utZ;
import X.C559630LqQ;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMOpenMangoCardRoute extends BaseActionbarRoute {
    private final boolean doCheckByUg() {
        try {
            Object settingsByKey = C1157360g79.LIZ().getSettingsService().getSettingsByKey(ILuckyDogCommonSettingsService.Channel.DYNAMIC, ((C1725540utZ) IMMangoPlusSettings.LIZIZ.getValue()).LIZJ());
            IMModuleTag iMModuleTag = IMModuleTag.MANGO_CARD25;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check by ug result ");
            sb.append(settingsByKey);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(settingsByKey, Boolean.TRUE)) {
                C1351540lAL.LIZ("ug_close", getParam("enter_from"), getParam("enter_method"));
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.man3.imo2", "dochbug", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            IMLog2.LIZLLL(IMModuleTag.MANGO_CARD25, "check by ug error ", e);
            C1351540lAL.LIZ("ug_err", getParam("enter_from"), getParam("enter_method"));
            return false;
        }
    }

    private final String buildUgActivitySchema(String str) {
        boolean z;
        String enterFromForMob;
        String str2;
        String str3 = ProfileManager.VERSION;
        String enterMethodForMob = null;
        try {
            Uri uri = Uri.parse(str);
            String strLIZLLL = ((C1725540utZ) IMMangoPlusSettings.LIZIZ.getValue()).LIZLLL();
            if (strLIZLLL == null) {
                IMLog2.LIZJ(IMModuleTag.MANGO_CARD25, "proxy schema is null");
                C1351540lAL.LIZ("schema_err", null, null);
                return null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(strLIZLLL).buildUpon();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str4 : queryParameterNames) {
                builderBuildUpon.appendQueryParameter(str4, uri.getQueryParameter(str4));
            }
            SessionInfo sessionInfo = getSessionInfo();
            Intrinsics.checkNotNull(builderBuildUpon);
            HunterUtilsKt.LJ(builderBuildUpon, "enter_from");
            boolean z2 = true;
            if (sessionInfo != null && sessionInfo.isGroupChat()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str3 = "2";
            }
            builderBuildUpon.appendQueryParameter("c_type", str3);
            if (sessionInfo != null) {
                enterFromForMob = sessionInfo.getEnterFromForMob();
            } else {
                enterFromForMob = null;
            }
            builderBuildUpon.appendQueryParameter("enter_chat_from", enterFromForMob);
            if (sessionInfo != null) {
                enterMethodForMob = sessionInfo.getEnterMethodForMob();
            }
            builderBuildUpon.appendQueryParameter("enter_chat_method", enterMethodForMob);
            if (sessionInfo == null || !sessionInfo.getFromHalfScreen()) {
                z2 = false;
            }
            if (z2) {
                str2 = "chat_half";
            } else {
                str2 = "chat";
            }
            builderBuildUpon.appendQueryParameter("enter_from", str2);
            return builderBuildUpon.build().toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.man3.imo2", "buugacsc", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.MANGO_CARD25, "build schema fail ", e);
            C1351540lAL.LIZ("schema_err", getParam("enter_from"), getParam("enter_method"));
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (((Boolean) IMAbMangoCardExperiment.LIZ.getValue()).booleanValue()) {
            Lazy lazy = IMMangoPlusSettings.LIZIZ;
            if (!((C1725540utZ) lazy.getValue()).LIZ()) {
                if (!((C1725540utZ) lazy.getValue()).LIZIZ()) {
                    return doCheckByUg();
                }
                IMLog2.LJIIJ(IMModuleTag.MANGO_CARD25, "ignore ug result", null);
                return true;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.MANGO_CARD25, "close by settings", null);
        C1351540lAL.LIZ("im_close", getParam("enter_from"), getParam("enter_method"));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String strBuildUgActivitySchema = buildUgActivitySchema(url);
        if (strBuildUgActivitySchema == null) {
            IMLog2.LIZJ(IMModuleTag.MANGO_CARD25, "proxy schema is null");
            return Boolean.FALSE;
        }
        C1157360g79.LIZ().openSchema(context, strBuildUgActivitySchema);
        return Boolean.TRUE;
    }
}
