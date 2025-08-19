package com.ss.android.ugc.aweme.payment.service;

import X.C05DD;
import X.C1692680u2Z;
import X.C419901dS;
import X.InterfaceC1236004ln;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.PaymentPreviewSeekBarDrawer;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.ad.FeedLVideoAdsPreviewPresenter;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideUIConfig;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletIAATaskUtils;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletPlayGuideDialog;
import com.ss.android.ugc.aweme.payment.api.IPaymentUIService;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentSegmentDistributeExperiment;
import com.ss.android.ugc.aweme.payment.inneranniex.OpenAnnieXCardVM;
import com.ss.android.ugc.aweme.payment.qmodule.ads.FeedAdsPaymentSlideBlockModule;
import com.ss.android.ugc.aweme.payment.qmodule.payment.PlayletInnerAnnieXCardModule;
import com.ss.android.ugc.aweme.payment.qmodule.root.FeedPaymentAnnieXCardRootModule;
import com.ss.android.ugc.aweme.payment.qmodule.root.FeedPaymentCardRootModule;
import com.ss.android.ugc.aweme.payment.qmodule.root.FeedPaymentMaskRootModule;
import com.ss.android.ugc.aweme.payment.qmodule.root.FeedPaymentTagRootModule;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentUIService implements IPaymentUIService {
    public static volatile PaymentUIService LIZ;

    public static PaymentUIService LJIILLIIL() {
        if (LIZ == null) {
            synchronized (PaymentUIService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentUIService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final <T extends QUIModule> Class<T> LJIIJJI() {
        return PlayletInnerAnnieXCardModule.class;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LIZJ() {
        return new FeedAdsPaymentSlideBlockModule();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJFF() {
        return new FeedPaymentMaskRootModule();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJII() {
        return new FeedPaymentTagRootModule();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QIPresenter LJIILIIL() {
        return new FeedLVideoAdsPreviewPresenter();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final String LIZLLL() {
        String name = FeedPaymentMaskRootModule.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final String LJIIJ() {
        String name = FeedPaymentAnnieXCardRootModule.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public static IPaymentUIService LJIILL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentUIService.class, false);
        if (serviceFromMap != null) {
            return (IPaymentUIService) serviceFromMap;
        }
        return LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        if (!(videoItemParams instanceof VideoItemParams)) {
            videoItemParams = null;
        }
        return C1692680u2Z.LIZ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final void LJIIL(CustomizedUISeekBar videoSeekBar) {
        Intrinsics.checkNotNullParameter(videoSeekBar, "videoSeekBar");
        if (videoSeekBar instanceof CustomizedUISeekBar) {
            new PaymentPreviewSeekBarDrawer(videoSeekBar);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final boolean LJI(String str) {
        if (FeedPaymentSegmentDistributeExperiment.LIZ() && !C419901dS.LIZIZ(TagReverseType.TAG_REVERSE_ID, "reverse_exp_payment_tags", str, null)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final boolean LJIIIZ(FragmentActivity activity) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        OpenAnnieXCardVM openAnnieXCardVM = (OpenAnnieXCardVM) ViewModelProviders.of(activity).get(OpenAnnieXCardVM.class);
        if (openAnnieXCardVM != null) {
            String str = (String) openAnnieXCardVM.a.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needInterceptInnerBack: ");
            sb.append(openAnnieXCardVM.d);
            ALog.i(str, StringBuilderCache.release(sb));
            boolValueOf = Boolean.valueOf(openAnnieXCardVM.d);
        } else {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJIILJJIL(View view, View view2) {
        return new FeedPaymentCardRootModule(view, view2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LIZ(View view, IDetailFeedContext iDetailFeedContext) {
        if (!(iDetailFeedContext instanceof IDetailFeedContext) || iDetailFeedContext == null) {
            return null;
        }
        return new PlayletInnerAnnieXCardModule(view, iDetailFeedContext);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final QUIModule LJIIIIZZ(View view, View view2, int i) {
        return new FeedPaymentAnnieXCardRootModule(view, view2, i);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUIService
    public final DialogFragment LJ(FragmentActivity context, PlayletDetailGuideUIConfig playletDetailGuideUIConfig, final Function0 rightBtnClickCallback, final Function0 closeClickCallback) {
        DialogFragment dialogFragment;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rightBtnClickCallback, "rightBtnClickCallback");
        Intrinsics.checkNotNullParameter(closeClickCallback, "closeClickCallback");
        DialogFragment dialogFragment2 = null;
        dialogFragment2 = null;
        dialogFragment2 = null;
        if ((playletDetailGuideUIConfig instanceof PlayletDetailGuideUIConfig) && playletDetailGuideUIConfig != null && !context.isDestroyed()) {
            C05DD c05dd = PlayletPlayGuideDialog.Companion;
            InterfaceC1236004ln interfaceC1236004ln = new InterfaceC1236004ln() { // from class: X.0tzZ
                @Override // X.InterfaceC1236004ln
                public final void LIZ() {
                }

                @Override // X.InterfaceC1236004ln
                public final void LIZIZ() {
                    rightBtnClickCallback.invoke();
                }

                @Override // X.InterfaceC1236004ln
                public final void onDismiss() {
                    closeClickCallback.invoke();
                }
            };
            c05dd.getClass();
            if (context.getSupportFragmentManager().findFragmentByTag("PlayletPlayGuideDialog") == null) {
                PlayletPlayGuideDialog playletPlayGuideDialog = new PlayletPlayGuideDialog();
                playletPlayGuideDialog.callback = interfaceC1236004ln;
                playletPlayGuideDialog.uiConfig = playletDetailGuideUIConfig;
                playletPlayGuideDialog.show(context.getSupportFragmentManager(), "PlayletPlayGuideDialog");
                dialogFragment = playletPlayGuideDialog;
            } else {
                Fragment fragmentFindFragmentByTag = context.getSupportFragmentManager().findFragmentByTag("PlayletPlayGuideDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                DialogFragment dialogFragment3 = (DialogFragment) fragmentFindFragmentByTag;
                boolean zIsVisible = dialogFragment3.isVisible();
                dialogFragment = dialogFragment3;
                if (!zIsVisible) {
                    boolean zIsAdded = dialogFragment3.isAdded();
                    dialogFragment = dialogFragment3;
                    if (!zIsAdded) {
                        dialogFragment3.show(context.getSupportFragmentManager(), "PlayletPlayGuideDialog");
                        dialogFragment = dialogFragment3;
                    }
                }
            }
            Lazy lazy = PlayletIAATaskUtils.LIZ;
            ((Keva) lazy.getValue()).storeBoolean("has_iaa_task_dialog_showed", true);
            ((Keva) lazy.getValue()).storeLong("iaa_task_dialog_last_show_time", System.currentTimeMillis());
            dialogFragment2 = dialogFragment;
        }
        return dialogFragment2;
    }
}
