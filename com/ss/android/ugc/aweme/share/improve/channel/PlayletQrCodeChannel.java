package com.ss.android.ugc.aweme.share.improve.channel;

import X.AbstractC20673315oG;
import X.C1280360jJX;
import X.C1HGI;
import X.C20694915rk;
import X.C20695015rl;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PlayletQrCodeChannel extends QrCodeWrapperChannel {
    public final SeriesStructV2 b;
    public final SharePackage c;

    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        C20694915rk c20694915rk = new C20694915rk();
        c20694915rk.LIZ(43, this.b.seriesId, "");
        SeriesStructV2 seriesStructV2 = this.b;
        String str = seriesStructV2.seriesName;
        long j = seriesStructV2.stats.playVv;
        C20695015rl c20695015rl = c20694915rk.LIZ;
        c20695015rl.LIZJ = str;
        c20695015rl.LIZLLL = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f115d95, C1HGI.LIZIZ(j));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonQrShareDialog(C1280360jJX.LIZIZ(context), c20694915rk.LIZ, 7, this.a.key(), this.c));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletQrCodeChannel(InterfaceC1094210eTI channel, SeriesStructV2 playlet, SharePackage sharePackage) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(playlet, "playlet");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = playlet;
        this.c = sharePackage;
    }
}
