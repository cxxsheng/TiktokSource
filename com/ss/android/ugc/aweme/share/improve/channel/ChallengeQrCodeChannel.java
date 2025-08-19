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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ChallengeQrCodeChannel extends QrCodeWrapperChannel {
    public final Challenge b;
    public final SharePackage c;

    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        int i;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (CommerceChallengeServiceImpl.LJJ().LJIILIIL(this.b)) {
            i = 23;
        } else {
            i = 2;
        }
        C20694915rk c20694915rk = new C20694915rk();
        c20694915rk.LIZ(i, this.b.getCid(), "challenge");
        String challengeName = this.b.getChallengeName();
        long displayCount = this.b.getDisplayCount();
        C20695015rl c20695015rl = c20694915rk.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#");
        sb.append(challengeName);
        c20695015rl.LIZJ = StringBuilderCache.release(sb);
        c20694915rk.LIZ.LIZLLL = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f111124, C1HGI.LIZIZ(displayCount));
        c20694915rk.LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonQrShareDialog(C1280360jJX.LIZIZ(context), c20694915rk.LIZ, 7, this.a.key(), this.c));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag_id", this.b.getCid());
        eventMapBuilderNewBuilder.appendParam("platform", this.a.key());
        eventMapBuilderNewBuilder.appendParam("share_mode", "shaped_qr_code");
        eventMapBuilderNewBuilder.appendParam("enter_method", "normal_share");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_tag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.channel.ChallengeQrCodeChannel", "com.ss.android.ugc.aweme.share.improve.channel.ChallengeQrCodeChannel", "shareByQrCode", "(Lcom/ss/android/ugc/aweme/sharer/ShareContent;Landroid/content/Context;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeQrCodeChannel(InterfaceC1094210eTI channel, Challenge challenge, String str, SharePackage sharePackage) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = challenge;
        this.c = sharePackage;
    }
}
