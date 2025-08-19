package com.ss.android.ugc.aweme.refactor.douyin.share.improve.business;

import X.AbstractC20673315oG;
import X.C1093370eRw;
import X.C19914512pA;
import X.C20678615p7;
import X.C20701515so;
import X.InterfaceC1093650eSO;
import X.InterfaceC1094210eTI;
import X.InterfaceC1427605bb;
import X.InterfaceC20701415sn;
import X.InterfaceC20701615sp;
import Y.ACallableS399S0100000_12;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.bar.ShareChannelBar;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class HotSearchShareDialog extends CommonShareDialog implements InterfaceC20701615sp {
    public final Activity activity;
    public Disposable disposable;
    public QRCodeInfo qrCodeInfo;
    public final C20701515so qrCodePresenter;
    public final InterfaceC20701415sn shareAbility;

    public final Activity getActivity() {
        return this.activity;
    }

    private final void requestQrCode() {
        this.shareAbility.LIZIZ(this.qrCodePresenter);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.HotSearchShareDialog$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 implements InterfaceC1427605bb {
        @Override // X.InterfaceC1427605bb
        public final void LIZ(InterfaceC1094210eTI channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
        }

        public AnonymousClass1() {
        }

        @Override // X.InterfaceC1427605bb
        public final void onChannelClicked(InterfaceC1094210eTI channel) {
            boolean zLJI;
            Intrinsics.checkNotNullParameter(channel, "channel");
            CountDownLatch countDownLatchLIZ = HotSearchShareDialog.this.shareAbility.LIZ();
            if (countDownLatchLIZ != null && countDownLatchLIZ.getCount() != 0) {
                HotSearchShareDialog.this.disposable = Flowable.LJIJ(new ACallableS399S0100000_12(countDownLatchLIZ, 35)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).LJJIJ(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, channel, 82), 88));
                return;
            }
            HashMap map = new HashMap();
            map.put("schema_type", 10);
            map.put("enter_from", "hot_search");
            map.put("object_id", HotSearchShareDialog.this.getConfig().getSharePackage().getIdentifier());
            map.put("click_area", channel.key());
            map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
            Object obj = HotSearchShareDialog.this.getConfig().getSharePackage().getExtras().get("panel_name");
            if (obj == null) {
                obj = "";
            }
            map.put("panel_name", obj);
            C19914512pA.LIZ(map);
            C1093370eRw.LIZIZ(map);
            SharePackage sharePackage = HotSearchShareDialog.this.getConfig().getSharePackage();
            Context context = HotSearchShareDialog.this.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!sharePackage.intercept(channel, context) && !HotSearchShareDialog.this.hookChannelShare(channel)) {
                AbstractC20673315oG abstractC20673315oGSelectContent = HotSearchShareDialog.this.getConfig().getSharePackage().selectContent(channel);
                Context context2 = HotSearchShareDialog.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                zLJI = channel.LJI(context2, abstractC20673315oGSelectContent);
            } else {
                zLJI = true;
            }
            InterfaceC1093650eSO listener = HotSearchShareDialog.this.getConfig().getListener();
            if (listener != null) {
                SharePackage sharePackage2 = HotSearchShareDialog.this.getConfig().getSharePackage();
                Context context3 = HotSearchShareDialog.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                listener.LIZJ(channel, zLJI, sharePackage2, context3);
            }
            HotSearchShareDialog.this.dismiss();
        }
    }

    @Override // X.InterfaceC20701615sp
    public void getQRCodeFailed(Exception exc) {
        this.qrCodeInfo = null;
        CountDownLatch countDownLatchLIZ = this.shareAbility.LIZ();
        if (countDownLatchLIZ != null) {
            countDownLatchLIZ.countDown();
        }
    }

    @Override // X.InterfaceC20701615sp
    public void onGetQRCodeInfoSuccess(QRCodeInfo qRCodeInfo) {
        this.qrCodeInfo = qRCodeInfo;
        CountDownLatch countDownLatchLIZ = this.shareAbility.LIZ();
        if (countDownLatchLIZ != null) {
            countDownLatchLIZ.countDown();
        }
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog, com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ShareChannelBar shareChannelBar = (ShareChannelBar) findViewById(R.id.x4__res_0x7f0a9d67);
        if (shareChannelBar != null) {
            shareChannelBar.b = new AnonymousClass1();
        }
        requestQrCode();
    }

    public final boolean hookChannelShare(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!(channel instanceof WechatChannel) && !(channel instanceof QQChannel) && !(channel instanceof WechatMomentChannel) && !(channel instanceof QzoneChannel) && !(channel instanceof WeiboChannel)) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.shareAbility.LIZJ(this.qrCodeInfo, channel));
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HotSearchShareDialog(Activity activity, SharePanelConfig config, InterfaceC20701415sn shareAbility) {
        this(activity, config, R.style.__res_0x7f120924, shareAbility);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(shareAbility, "shareAbility");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchShareDialog(Activity activity, SharePanelConfig config, int i, InterfaceC20701415sn shareAbility) {
        super(activity, config, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(shareAbility, "shareAbility");
        this.activity = activity;
        this.shareAbility = shareAbility;
        this.qrCodePresenter = new C20701515so(new C20678615p7(), this);
    }
}
