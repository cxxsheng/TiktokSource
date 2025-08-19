package com.ss.android.ugc.aweme.opensdk;

import X.C1325400kUB;
import X.C601502Gc;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS23S2200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class OpenSDKUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static OpenPlatformAnchorExtra LIZJ(String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Gson gson = new Gson();
        if (StringsKt__StringsKt.isBlank(extra)) {
            return null;
        }
        try {
            return (OpenPlatformAnchorExtra) gson.fromJson(extra, OpenPlatformAnchorExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope47.ope139", "goppla1ancex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZ(Context context, Aweme aweme, AnchorInfo anchorInfo, String str) {
        Integer type;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String extra = null;
        if (anchorInfo != null) {
            type = anchorInfo.getType();
            extra = anchorInfo.getExtra();
        } else {
            type = null;
        }
        LIZIZ(context, aweme, type, extra, str);
    }

    public static void LIZIZ(Context context, Aweme aweme, Integer num, String str, String str2) {
        String url;
        String groupIdForMob;
        String str3;
        Music music;
        String mid;
        String schema;
        String str4 = str2;
        int type = AnchorBusinessType.OPEN_PLATFORM_ANCHOR.getTYPE();
        if (num != null && num.intValue() == type && str != null) {
            OpenPlatformAnchorExtra openPlatformAnchorExtraLIZJ = LIZJ(str);
            String str5 = "";
            if (openPlatformAnchorExtraLIZJ != null) {
                OpenPlatformAnchorExtra.AnchorInfo anchorInfo = openPlatformAnchorExtraLIZJ.getAnchorInfo();
                if (anchorInfo != null && (schema = anchorInfo.getSchema()) != null && schema.length() > 0) {
                    if (C1325400kUB.LJIIJ(openPlatformAnchorExtraLIZJ)) {
                        C1325400kUB.LJIIIIZZ(openPlatformAnchorExtraLIZJ, context, schema, aweme, str4, new ALambdaS23S2200000_28(context, str4, aweme, schema, 1));
                        return;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
                    if (str4 == null) {
                        str4 = "";
                    }
                    smartRouteBuildRoute.withParam("enter_from", str4);
                    smartRouteBuildRoute.open();
                    return;
                }
                OpenPlatformAnchorExtra.AnchorInfo anchorInfo2 = openPlatformAnchorExtraLIZJ.getAnchorInfo();
                if (anchorInfo2 != null && (url = anchorInfo2.getUrl()) != null) {
                    Intent intent = new Intent();
                    Uri uriLIZIZ = Uri.parse(url);
                    Intrinsics.checkNotNullExpressionValue(uriLIZIZ, "parse(...)");
                    if (str4 == null) {
                        str4 = "";
                    }
                    try {
                        if (Intrinsics.areEqual(uriLIZIZ.getQueryParameter("is_luna_anchor"), ProfileManager.VERSION)) {
                            Object objFromJson = GsonUtil.fromJson(uriLIZIZ.getQueryParameter("log_extra"), (Class<Object>) new LinkedHashMap().getClass());
                            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                            HashMap map = (HashMap) objFromJson;
                            map.put("enter_from", str4);
                            if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
                                groupIdForMob = "";
                            }
                            map.put("group_id", groupIdForMob);
                            if (aweme != null && (music = aweme.getMusic()) != null && (mid = music.getMid()) != null) {
                                str5 = mid;
                            }
                            map.put("music_id", str5);
                            if (DspBaseHelper.LJIIJ().LJFF(false)) {
                                str3 = ProfileManager.VERSION;
                            } else {
                                str3 = "0";
                            }
                            map.put("is_luna_install", str3);
                            uriLIZIZ = C601502Gc.LIZIZ(uriLIZIZ, "log_extra", FormatExtensionKtKt.toJSONString(map));
                        } else {
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope7", "apmuexp", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    intent.setData(uriLIZIZ);
                    intent.putExtra("use_webview_title", true);
                    AppBaseUtils.LIZJ(context, intent);
                }
            }
        }
    }
}
