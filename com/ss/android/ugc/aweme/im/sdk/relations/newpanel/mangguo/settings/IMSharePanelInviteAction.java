package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.settings;

import X.C0FEA;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.model.SharePanelInviteAction;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_share_panel_select_click_action_settings")
/* loaded from: classes31.dex */
public final class IMSharePanelInviteAction {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, Map<String, SharePanelInviteAction>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("PetInvite", MapsKt__MapsKt.mapOf(TuplesKt.to("0", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b67), 1)), TuplesKt.to("50002", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b66), 3)), TuplesKt.to("50007", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b66), 3)), TuplesKt.to("50010", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b66), 3)), TuplesKt.to("50015", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b62), 0)), TuplesKt.to("50016", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b61), 0)))), TuplesKt.to("PetInviteBubble", MapsKt__MapsKt.mapOf(TuplesKt.to("0", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b63), 3)), TuplesKt.to("50002", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b66), 3)), TuplesKt.to("50007", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b66), 3)), TuplesKt.to("50010", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b66), 3)), TuplesKt.to("50015", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b62), 0)), TuplesKt.to("50016", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b61), 0)), TuplesKt.to("60008", new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b64), 3)))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(666));

    public static SharePanelInviteAction LIZ(String scene, String statusCode) {
        SharePanelInviteAction sharePanelInviteAction;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Map map = (Map) ((Map) LIZIZ.getValue()).get(scene);
        if (map == null || (sharePanelInviteAction = (SharePanelInviteAction) map.get(statusCode)) == null) {
            return new SharePanelInviteAction(C0FEA.LIZ(R.string.__res_0x7f114b65), 0);
        }
        return sharePanelInviteAction;
    }
}
