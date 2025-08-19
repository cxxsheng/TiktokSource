package com.bytedance.minigame.merge.app.minigame.live.module.bi;

import X.C0IZ9;
import X.C473260IaP;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveEventUtil {
    public static final GLiveEventUtil INSTANCE = new GLiveEventUtil();

    public final void mpLiveStartClick(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C0IZ9.LIZ("mp_live_start_click", appContext, null, null).LIZ();
    }

    public final void mpClickFloatWindow(BdpAppContext appContext, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_live_float_window_click", appContext, null, null);
        if (z) {
            str = "fold";
        } else {
            str = "unfold";
        }
        c473260IaPLIZ.LIZ.kv("click_result", str);
        c473260IaPLIZ.LIZ();
    }

    public final void mpLiveAudienceClick(BdpAppContext appContext, long j) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_live_audience_click", appContext, null, null);
        c473260IaPLIZ.LIZ.kv("audience_cnt", Long.valueOf(j));
        c473260IaPLIZ.LIZ();
    }

    public final void mpLiveAuthorizeShow(BdpAppContext appContext, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_live_authorize_show", appContext, null, null);
        if (z) {
            str = "authorize";
        } else {
            str = "guide";
        }
        c473260IaPLIZ.LIZ.kv("authorize_type", str);
        c473260IaPLIZ.LIZ();
    }

    public final void mpPopupShow(BdpAppContext appContext, String popupName) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(popupName, "popupName");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_popup_show", appContext, null, null);
        c473260IaPLIZ.LIZ.kv("popup_name", popupName);
        c473260IaPLIZ.LIZ();
    }

    public final void mpUnCertification(BdpAppContext appContext, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_live_certification_unverified", appContext, null, null);
        if (z) {
            str = "verified";
        } else {
            str = "unverified";
        }
        c473260IaPLIZ.LIZ.kv("certification", str);
        c473260IaPLIZ.LIZ();
    }

    public final void mpClick(String currentMpId, IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(currentMpId, "currentMpId");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_click", null, appInfo.getSchemeInfo(), appInfo.getMetaInfo());
        c473260IaPLIZ.LIZ.kv("host_mp_id", currentMpId);
        c473260IaPLIZ.LIZ.kv("launch_from", "live");
        c473260IaPLIZ.LIZ.kv("location", "exit_game_popup");
        c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, "023019");
        c473260IaPLIZ.LIZ();
    }

    public final void mpShow(String str, IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_show", null, appInfo.getSchemeInfo(), appInfo.getMetaInfo());
        if (str == null) {
            str = "";
        }
        c473260IaPLIZ.LIZ.kv("host_mp_id", str);
        c473260IaPLIZ.LIZ.kv("launch_from", "live");
        c473260IaPLIZ.LIZ.kv("location", "exit_game_popup");
        c473260IaPLIZ.LIZ.kv(Scene.SCENE_SERVICE, "023019");
        c473260IaPLIZ.LIZ();
    }

    public final void mpLiveStart(BdpAppContext appContext, String startType, Boolean bool) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(startType, "startType");
        C473260IaP c473260IaP = new C473260IaP("mp_live_start", appContext, null, null);
        c473260IaP.LIZ.kv("live_start_type", startType);
        if (bool != null) {
            if (!bool.booleanValue()) {
                str = "authorize";
            } else {
                str = "guide";
            }
            c473260IaP.LIZIZ(str, "authorize_type");
        }
        c473260IaP.LIZ();
    }

    public final void mpPopupClick(BdpAppContext appContext, String popupName, String resultType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(popupName, "popupName");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_popup_click", appContext, null, null);
        c473260IaPLIZ.LIZ.kv("popup_name", popupName);
        c473260IaPLIZ.LIZ.kv("result_type", resultType);
        c473260IaPLIZ.LIZ();
    }

    public final void mpLiveAuthorizeResult(BdpAppContext appContext, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_live_authorize_result", appContext, null, null);
        if (z) {
            str = "authorize";
        } else {
            str = "guide";
        }
        c473260IaPLIZ.LIZ.kv("authorize_type", str);
        if (z2) {
            str2 = "agree";
        } else {
            str2 = "disagree";
        }
        c473260IaPLIZ.LIZ.kv("popup_result", str2);
        if (z3) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        c473260IaPLIZ.LIZ.kv("authorize_result", str3);
        c473260IaPLIZ.LIZ();
    }

    public final void mpLiveEnd(BdpAppContext appContext, String startType, String endType, long j) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(startType, "startType");
        Intrinsics.checkNotNullParameter(endType, "endType");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_live_end", appContext, null, null);
        c473260IaPLIZ.LIZ.kv("start_type", startType);
        c473260IaPLIZ.LIZ.kv("end_type", endType);
        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(j));
        c473260IaPLIZ.LIZ();
    }
}
