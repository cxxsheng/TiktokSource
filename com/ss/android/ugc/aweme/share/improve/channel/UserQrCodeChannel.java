package com.ss.android.ugc.aweme.share.improve.channel;

import X.AbstractC20673315oG;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ProfileQrShareDialog;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UserQrCodeChannel extends QrCodeWrapperChannel {
    public final User b;
    public final SharePackage c;

    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ProfileQrShareDialog(context, this.b, 7, this.a.key(), this.c));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserQrCodeChannel(InterfaceC1094210eTI channel, User user, SharePackage sharePackage) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = user;
        this.c = sharePackage;
    }
}
