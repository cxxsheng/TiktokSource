package com.bytedance.bdp.appbase.service.shortcut.dialog;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes23.dex */
public final class MicroApkConfirmFeatureDialog$Companion$show$1$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ BdpAppContext $appContext;
    public final /* synthetic */ int $desireHeight;
    public final /* synthetic */ String $developer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicroApkConfirmFeatureDialog$Companion$show$1$1(BdpAppContext bdpAppContext, int i, String str) {
        super(0);
        this.$appContext = bdpAppContext;
        this.$desireHeight = i;
        this.$developer = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MicroApkConfirmFeatureDialog(this.$appContext, this.$desireHeight, this.$developer));
        return Unit.INSTANCE;
    }
}
