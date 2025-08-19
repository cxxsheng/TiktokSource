package com.ss.android.ugc.aweme.hotspot.share.longimage.channel;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.app.Dialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.hotspot.share.longimage.LongImageShareDialog;
import com.ss.android.ugc.aweme.hotspot.share.longimage.channel.LongImageChannelModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongImageChannelItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongImageChannelItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.15qA
            public final ChannelKey d = ChannelKey.qrCode;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                LongImageChannelModel longImageChannelModel;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if ((abstractC1069140dorZ instanceof LongImageChannelModel) && (longImageChannelModel = (LongImageChannelModel) abstractC1069140dorZ) != null) {
                    C20685315qC c20685315qC = LongImageShareDialog.Companion;
                    Context context = getQContext().context();
                    InterfaceC20708915u0 params = longImageChannelModel.u;
                    C20685415qD.LIZ.getClass();
                    C20685715qG c20685715qG = C20685415qD.LIZJ;
                    c20685315qC.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Dialog dialog = LongImageShareDialog.lastDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    LongImageShareDialog longImageShareDialog = new LongImageShareDialog(context, params, c20685715qG);
                    LongImageShareDialog.lastDialog = longImageShareDialog;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(longImageShareDialog);
                    return true;
                }
                return false;
            }
        };
    }

    public LongImageChannelItem(int i) {
        super(i);
    }
}
