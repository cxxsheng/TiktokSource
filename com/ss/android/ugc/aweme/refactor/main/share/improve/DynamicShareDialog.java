package com.ss.android.ugc.aweme.refactor.main.share.improve;

import X.InterfaceC1087550eIY;
import X.InterfaceC1089280eLL;
import X.InterfaceC20704415tH;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class DynamicShareDialog extends CommonShareDialog implements InterfaceC20704415tH {
    @Override // X.InterfaceC20704415tH
    public SharePackage stealSharePackage() {
        return getConfig().getSharePackage();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DynamicShareDialog(Activity activity, SharePanelConfig config) {
        this(activity, config, R.style.__res_0x7f120924);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC20704415tH
    public void updateSharePackage(SharePackage sharePackage, final OnMicroShareEventListener onMicroShareEventListener) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        SharePanelConfig.Builder builderNewBuilder = getConfig().newBuilder();
        builderNewBuilder.sharePackage(sharePackage);
        if (onMicroShareEventListener != null) {
            builderNewBuilder.imHooker(new InterfaceC1087550eIY() { // from class: X.15pt
                @Override // X.InterfaceC1087550eIY
                public final void LIZ(SharePackage sharePackage2) {
                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                }

                @Override // X.InterfaceC1087550eIY
                public final void LIZJ(boolean z) {
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareFailed(SharePackage sharePackage2) {
                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                }

                @Override // X.InterfaceC1087550eIY
                public final boolean onPreShare(SharePackage sharePackage2) {
                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    return true;
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareCancel(SharePackage sharePackage2) {
                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    onMicroShareEventListener.onCancel(null);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onDataNotReady(SharePackage sharePackage2, Function1<? super SharePackage, Unit> function1) {
                    C1087630eIg.LIZIZ(sharePackage2, function1);
                }

                @Override // X.InterfaceC1087550eIY
                public final void LIZIZ(SharePackage sharePackage2, List<? extends Object> contractList) {
                    Intrinsics.checkNotNullParameter(contractList, "contractList");
                    onMicroShareEventListener.onFail(null, contractList);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareSuccessWithUser(SharePackage sharePackage2, List<? extends Object> contractList) {
                    Intrinsics.checkNotNullParameter(contractList, "contractList");
                    onMicroShareEventListener.onSuccess(null, contractList);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onChannelShare(String channel, SharePackage sharePackage2) {
                    MicroAppSharePackage microAppSharePackage;
                    OnMicroShareEventListener onMicroShareEventListener2;
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    if ((sharePackage2 instanceof MicroAppSharePackage) && (microAppSharePackage = (MicroAppSharePackage) sharePackage2) != null && (onMicroShareEventListener2 = microAppSharePackage.a) != null) {
                        onMicroShareEventListener2.onItemClick(channel, true);
                    }
                }
            });
        }
        setConfig(builderNewBuilder.build());
        InterfaceC1089280eLL realImChannel = getRealImChannel();
        if (realImChannel != null) {
            realImChannel.updateShareConfig(getConfig());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicShareDialog(Activity activity, SharePanelConfig config, int i) {
        super(activity, config, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
