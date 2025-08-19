package com.ss.android.ugc.aweme.im.share.abtest;

import X.C1087460eIP;
import X.C1089980eMT;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.share.api.abtest.NewSharePanelRefactorExp;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("im_share_panel_contact_vertical_layout_config")
/* loaded from: classes18.dex */
public final class IMAbSharePanelVerticalSettings {

    @Group(isDefault = true, value = "线上对照")
    public static final C1087460eIP LIZ = new C1087460eIP(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{SharePanelScene.FEED_SHARE_PANEL.getScene(), SharePanelScene.FEED_AD_SHARE_PANEL.getScene(), SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene(), SharePanelScene.GROUP_SHARE_PANEL.getScene(), SharePanelScene.USER_CARD_SHARE_PANEL.getScene(), SharePanelScene.LONG_ARTICLE.getScene()}), MapsKt__MapsKt.mapOf(TuplesKt.to("3", 9), TuplesKt.to("4", 7)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(517));

    public static boolean LIZ(String str) {
        List<String> listLIZIZ;
        if (str == null) {
            return true;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getPad().isPad() || platformAbility.getPad().isFoldDevice() || (listLIZIZ = ((C1087460eIP) LIZIZ.getValue()).LIZIZ()) == null || !NewSharePanelRefactorExp.LIZIZ(str) || NewSharePanelRefactorExp.LIZ() != 1 || ((C1089980eMT) IMAbSharePanelVerticalExp.LIZIZ.getValue()).LIZIZ() != 1 || !listLIZIZ.contains(str)) {
            return true;
        }
        return false;
    }
}
