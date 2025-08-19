package kotlin.jvm.internal;

import X.AbstractC21647719h2;
import X.AnonymousClass1454;
import X.C01VX;
import X.C1121980fC5;
import X.C1122540fCz;
import X.C1668880tQB;
import X.C1668890tQC;
import X.C1668970tQK;
import X.C1669030tQQ;
import X.C1669040tQR;
import X.C1671290tU4;
import X.C1678910tgM;
import X.C1681230tk6;
import X.C1681250tk8;
import X.C1691240u0F;
import X.C1691470u0c;
import X.C1694530u5Y;
import X.C818850VxY;
import X.InterfaceC1181330gjo;
import X.InterfaceC1665920tLP;
import X.InterpolatorC836940Wld;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PinchStableViewEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwitchOptConfig;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PadPIPComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPContentViewErrorExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPBackgroundGuideExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.keva.PadPIPKeva;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FamiliarFeedIMGreetViewHolder;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.popup.PlayletAnnieXCardDialog;
import com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ALambdaS209S1100000_33 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(PadPIPComponent padPIPComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = padPIPComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(String str, AutoOpenAnnieCardStep autoOpenAnnieCardStep, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = autoOpenAnnieCardStep;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        return ((PadPIPComponent) aLambdaS209S1100000_33.l1).LLIILII(Intrinsics.areEqual(aLambdaS209S1100000_33.s0, "pad_switch_page"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        RelationService.INSTANCE.recommendService().LJIIJ(aLambdaS209S1100000_33.s0, ((FamiliarFeedIMGreetViewHolder) aLambdaS209S1100000_33.l1).f10684m);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        RelationService.INSTANCE.recommendService().LJIIJ(aLambdaS209S1100000_33.s0, ((FamiliarFeedIMGreetViewHolder) aLambdaS209S1100000_33.l1).f10684m);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        FragmentActivity fragmentActivity = ((PlayletAnnieXCardDialog) aLambdaS209S1100000_33.l1).getFragmentActivity();
        if (fragmentActivity != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, aLambdaS209S1100000_33.s0, null, null, 0, true, null, false, 220, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter = (PlayletInnerStickyBottomPresenter) aLambdaS209S1100000_33.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFailed, errorMsg: ");
        sb.append(aLambdaS209S1100000_33.s0);
        playletInnerStickyBottomPresenter.W(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        C818850VxY.LIZ.LIZIZ().LIZ(aLambdaS209S1100000_33.s0, (Function0) aLambdaS209S1100000_33.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        ((PinchBasicPresenter) aLambdaS209S1100000_33.l1).LJJJJL().onStableViewEvent(new PinchStableViewEvent(aLambdaS209S1100000_33.s0, "enter_end"));
        InterfaceC1665920tLP interfaceC1665920tLP = ((PinchBasicPresenter) aLambdaS209S1100000_33.l1).k;
        if (interfaceC1665920tLP != null) {
            interfaceC1665920tLP.changeToFullPreview(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        if (Intrinsics.areEqual(aLambdaS209S1100000_33.s0, "stopPlayAnimation")) {
            FeedBottomProgressPresenter feedBottomProgressPresenter = (FeedBottomProgressPresenter) aLambdaS209S1100000_33.l1;
            if (!feedBottomProgressPresenter.q) {
                feedBottomProgressPresenter.y.LIZJ(feedBottomProgressPresenter.LJJIJLIJ());
                LineProgressBar lineProgressBar = feedBottomProgressPresenter.r;
                if (lineProgressBar != null) {
                    lineProgressBar.clearAnimation();
                    lineProgressBar.onDestroyView();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        String str = aLambdaS209S1100000_33.s0;
        if (str != null && str.length() != 0) {
            Map<String, Set<C1694530u5Y>> map = AutoOpenAnnieXCardMonitor.LIZIZ;
            Set<C1694530u5Y> linkedHashSet = (Set) ((LinkedHashMap) map).get(aLambdaS209S1100000_33.s0);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            AutoOpenAnnieCardStep autoOpenAnnieCardStep = (AutoOpenAnnieCardStep) aLambdaS209S1100000_33.l1;
            AutoOpenAnnieCardStep autoOpenAnnieCardStep2 = AutoOpenAnnieCardStep.BEFORE_CHECK_AUTO_OPEN;
            if (autoOpenAnnieCardStep == autoOpenAnnieCardStep2) {
                linkedHashSet.clear();
            }
            if (((AutoOpenAnnieCardStep) aLambdaS209S1100000_33.l1) == AutoOpenAnnieCardStep.START_CHECK_AUTO_OPEN && AutoOpenAnnieXCardMonitor.LIZ(autoOpenAnnieCardStep2, linkedHashSet) == null) {
                linkedHashSet.clear();
            }
            linkedHashSet.add(new C1694530u5Y((AutoOpenAnnieCardStep) aLambdaS209S1100000_33.l1, System.currentTimeMillis()));
            map.put(aLambdaS209S1100000_33.s0, linkedHashSet);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        String str = aLambdaS209S1100000_33.s0;
        if (Intrinsics.areEqual(str, "compilation_play")) {
            return (C1681230tk6) ViewModelProviders.of((FragmentActivity) aLambdaS209S1100000_33.l1).get(C1691470u0c.class);
        }
        if (Intrinsics.areEqual(str, "playlet")) {
            return (C1681230tk6) ViewModelProviders.of((FragmentActivity) aLambdaS209S1100000_33.l1).get(C1691240u0F.class);
        }
        return (C1681230tk6) ViewModelProviders.of((FragmentActivity) aLambdaS209S1100000_33.l1).get(C1681250tk8.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        String playletId;
        String str;
        if (PlayletColdStartExp.LIZJ()) {
            PlayletVideoParam playletVideoParam = ((PlayletVideoPlayActivity) aLambdaS209S1100000_33.l1).L1;
            if (playletVideoParam != null) {
                playletId = playletVideoParam.getPlayletId();
            } else {
                playletId = null;
            }
            if (!Intrinsics.areEqual(playletId, aLambdaS209S1100000_33.s0) && (str = aLambdaS209S1100000_33.s0) != null && str.length() != 0) {
                PlayletServiceProvider.INSTANCE.activity().LIZ((PlayletVideoPlayActivity) aLambdaS209S1100000_33.l1, new Uri.Builder().scheme("aweme").path("playlet").appendQueryParameter("from", "toufanglahuo").appendQueryParameter("playlet_id", aLambdaS209S1100000_33.s0).build(), true);
                ((PlayletVideoPlayActivity) aLambdaS209S1100000_33.l1).finish();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v29, types: [X.0tQM, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS209S1100000_33 aLambdaS209S1100000_33) {
        FragmentActivity fragmentActivity;
        String strBl1;
        String str;
        String aid;
        Window window;
        Window window2;
        String str2;
        String str3;
        String str4;
        View view;
        QArchLiveData<Boolean> qArchLiveData;
        CrashlyticsWrapper.log(6, "PadPIPComponent", "small window show");
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        Activity activityP = ((PadPIPComponent) aLambdaS209S1100000_33.l1).a.getActivityP();
        String str5 = null;
        if (activityP instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityP;
        } else {
            fragmentActivity = null;
        }
        anonymousClass1454.LJIILJJIL(fragmentActivity, "small_window");
        ((PadPIPComponent) aLambdaS209S1100000_33.l1).a.feedMobContext().LJIIJJI(((PadPIPComponent) aLambdaS209S1100000_33.l1).getCurrentAweme());
        PadPIPHelper.LIZ.getClass();
        PadPIPHelper.LIZIZ(true);
        PadPIPHelper.LJIIL++;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            PadPIPHelper.LJIILLIIL.setValue(0);
        } else {
            PadPIPHelper.LJIILLIIL.postValue(0);
        }
        ComplianceServiceProvider.antiAddictionService().LJJIJIIJI("feed_pip");
        ThreadUtilsKt.runOnMainThread(new ALambdaS864S0100000_33((PadPIPComponent) aLambdaS209S1100000_33.l1, 383));
        C01VX.LIZ().setAutoAudioFocus(false);
        IMuteModeService iMuteModeServiceLJJ = MuteModeServiceImpl.LJJ();
        if (!iMuteModeServiceLJJ.LJIJJLI() || !iMuteModeServiceLJJ.LIZIZ()) {
            boolean z = C1121980fC5.LIZ;
            if (!C1121980fC5.LIZIZ(((PadPIPComponent) aLambdaS209S1100000_33.l1).getContext())) {
                CrashlyticsWrapper.log(6, "PadPIPComponent", "requestAudioFocus false, dismiss float win");
                PadPIPComponent padPIPComponent = (PadPIPComponent) aLambdaS209S1100000_33.l1;
                Bundle bundle = new Bundle();
                bundle.putString("close_type", "not_audio_focus");
                padPIPComponent.LJLJL(bundle);
            }
            C1122540fCz c1122540fCz = ((PadPIPComponent) aLambdaS209S1100000_33.l1).T2;
            if (c1122540fCz != null) {
                C1121980fC5.LIZLLL.add(new WeakReference<>(c1122540fCz));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerAudioFocusListener ");
                sb.append(c1122540fCz);
                StringBuilderCache.release(sb);
            }
        }
        PadPIPComponent padPIPComponent2 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
        QmiHandler.removeMessages2(padPIPComponent2.j, 10);
        padPIPComponent2.j.sendEmptyMessageDelayed(10, PageSessionHandleDelay.DEFAULT);
        final PadPIPComponent padPIPComponent3 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
        padPIPComponent3.j.post(new Runnable() { // from class: X.0t5m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPlayerManager iPlayerManagerLJIIJ = padPIPComponent3.a.feedPlayerContext().LJIIJ();
                if (iPlayerManagerLJIIJ != null) {
                    iPlayerManagerLJIIJ.resumePlay();
                }
            }
        });
        PadPIPComponent padPIPComponent4 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
        padPIPComponent4.getClass();
        LiveData<RemindEvent> liveDataLJJIIZ = ComplianceServiceProvider.antiAddictionService().LJJIIZ();
        if ((liveDataLJJIIZ instanceof MutableLiveData) && liveDataLJJIIZ != null && liveDataLJJIIZ.getValue() != null) {
            C1669040tQR c1669040tQRLIZ = C1669030tQQ.LIZ(padPIPComponent4.getFragment());
            if (c1669040tQRLIZ != null && (qArchLiveData = c1669040tQRLIZ.a) != null) {
                qArchLiveData.postValue(Boolean.TRUE);
            }
            liveDataLJJIIZ.postValue(null);
        }
        PadPIPComponent padPIPComponent5 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
        WeakReference<View> weakReference = padPIPComponent5.L1;
        if (weakReference != null && (view = weakReference.get()) != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(320L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.07kx
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 137));
            valueAnimatorOfFloat.start();
        } else {
            ALog.i("ErrorPadPIPComponent", "floatWinAnimToShow，pipContentView null");
            if (((Boolean) PIPContentViewErrorExperiment.LIZ.getValue()).booleanValue()) {
                NoticeSessionUtilsKt.runOnMain(padPIPComponent5, new ALambdaS864S0100000_33(padPIPComponent5, 380));
            }
        }
        ((PadPIPComponent) aLambdaS209S1100000_33.l1).j.sendEmptyMessage(30);
        PadPIPKeva.LIZIZ().storeString(PadPIPKeva.LIZJ, ProfileManager.VERSION);
        String enterFrom = ((PadPIPComponent) aLambdaS209S1100000_33.l1).getEventType();
        String enterMethod = aLambdaS209S1100000_33.s0;
        PadPIPComponent padPIPComponent6 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
        AbstractC21647719h2 scrollStateManager = padPIPComponent6.getScrollStateManager();
        if (scrollStateManager != null) {
            strBl1 = scrollStateManager.bl1();
        } else {
            strBl1 = null;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!appMonitor.isAppBackground()) {
            if (appMonitor.getCurrentActivity() instanceof InterfaceC1181330gjo) {
                str5 = "search";
            } else {
                AbstractC21647719h2 scrollStateManager2 = padPIPComponent6.getScrollStateManager();
                if (scrollStateManager2 != null && scrollStateManager2.isCurrentPager("page_profile")) {
                    str5 = "others_homepage";
                } else {
                    AbstractC21647719h2 scrollStateManager3 = padPIPComponent6.getScrollStateManager();
                    if (scrollStateManager3 != null) {
                        str2 = scrollStateManager3.j;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(str2, "FAMILIAR")) {
                        str5 = "homepage_familiar";
                    } else {
                        AbstractC21647719h2 scrollStateManager4 = padPIPComponent6.getScrollStateManager();
                        if (scrollStateManager4 != null) {
                            str3 = scrollStateManager4.j;
                        } else {
                            str3 = null;
                        }
                        if (Intrinsics.areEqual(str3, "NOTIFICATION")) {
                            str5 = "message";
                        } else {
                            AbstractC21647719h2 scrollStateManager5 = padPIPComponent6.getScrollStateManager();
                            if (scrollStateManager5 != null) {
                                str4 = scrollStateManager5.j;
                            } else {
                                str4 = null;
                            }
                            if (Intrinsics.areEqual(str4, "USER")) {
                                str5 = "personal_homepage";
                            } else if (Intrinsics.areEqual(strBl1, "IFeedListType.HOME_PAGE_PAD_CINEMA") || Intrinsics.areEqual(strBl1, "homepage_pad_cinema")) {
                                str5 = "pad_cinema";
                            }
                        }
                    }
                }
            }
        }
        if (((PadPIPComponent) aLambdaS209S1100000_33.l1).LLIIII()) {
            str = "image";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        Aweme currentAweme = ((PadPIPComponent) aLambdaS209S1100000_33.l1).getCurrentAweme();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("small_window_enter_method", enterMethod);
        eventMapBuilder.appendParam("content_type", str);
        eventMapBuilder.appendParam("page_name", str5);
        if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        eventMapBuilder.appendParam("small_window_type", "portrait");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_small_window_mode", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "enterFloatWin", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        C1668970tQK.LJIIIIZZ(((PadPIPComponent) aLambdaS209S1100000_33.l1).getCurrentAweme(), aLambdaS209S1100000_33.s0, ((PadPIPComponent) aLambdaS209S1100000_33.l1).getEventType());
        PadPIPHelper.LJIILL.setValue(aLambdaS209S1100000_33.s0);
        if (((Number) PadPIPBackgroundGuideExperiment.LIZ.getValue()).intValue() == 1 && Intrinsics.areEqual(aLambdaS209S1100000_33.s0, "switch_to_background") && appMonitor.isAppBackground()) {
            final PadPIPComponent padPIPComponent7 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
            padPIPComponent7.getClass();
            boolean z2 = PadPIPKeva.LIZIZ().getBoolean("has_click_pip_guide_dialog_button", false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("try show BgGuideDialog, dontShowDialog: ");
            sb2.append(z2);
            ALog.i("PadPIPComponent", StringBuilderCache.release(sb2));
            if (((Number) PadPIPExperiment.LIZ.getValue()).intValue() != 0 && !z2) {
                ALog.i("PadPIPComponent", "hasPermission, show guide");
                Context context = padPIPComponent7.getContext();
                if (context != null) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                    duxAlertDialogBuilder.message("你可以选择退出抖音时是否默认开启小窗播放");
                    duxAlertDialogBuilder.title("小窗播放");
                    duxAlertDialogBuilder.verticalButton();
                    duxAlertDialogBuilder.neutralButton("默认关闭", new ALambdaS970S0100000_33(padPIPComponent7, 33));
                    duxAlertDialogBuilder.negativeButton("以后再说", new ALambdaS970S0100000_33(padPIPComponent7, 34));
                    duxAlertDialogBuilder.positiveButton("默认开启", new ALambdaS970S0100000_33(padPIPComponent7, 35));
                    DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.0tQ5
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            final PadPIPComponent padPIPComponent8 = padPIPComponent7;
                            padPIPComponent8.j.post(new Runnable() { // from class: X.0tQ6
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    PadPIPComponent.LLILLJJLI(padPIPComponent8, true, true, 4);
                                }
                            });
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_guide_show", new EventMapBuilder().builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobSmallWindowGuideShow", "()V", "0");
                        }
                    };
                    duxAlertDialogBuilder.getClass();
                    duxAlertDialogBuilder.LIZIZ = onShowListener;
                    DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
                    padPIPComponent7.P = duxAlertDialogBuild;
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (duxAlertDialogBuild != null && (window2 = duxAlertDialogBuild.getWindow()) != null) {
                            window2.setType(2038);
                        }
                    } else if (duxAlertDialogBuild != null && (window = duxAlertDialogBuild.getWindow()) != null) {
                        window.setType(2002);
                    }
                    AbstractDialog abstractDialog = padPIPComponent7.P;
                    if (abstractDialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialog);
                    }
                }
            }
        }
        CrashlyticsWrapper.log(6, "PadPIPComponent", "show small window over");
        PadPIPComponent padPIPComponent8 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
        padPIPComponent8.f9971Y = new C1668890tQC(padPIPComponent8.LJJLIIJ(), AFLambdaS331S0000000_33.get$arr$(363));
        PadPIPComponent padPIPComponent9 = (PadPIPComponent) aLambdaS209S1100000_33.l1;
        final C1668890tQC c1668890tQC = padPIPComponent9.f9971Y;
        if (c1668890tQC != null) {
            final C1668880tQB listener = padPIPComponent9.Z;
            Intrinsics.checkNotNullParameter(listener, "listener");
            final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c1668890tQC.LIZ.getWindow());
            ?? r1 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0tQM
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Function0<Boolean> function0 = c1668890tQC.LIZIZ;
                    if (function0 != null && function0.invoke().booleanValue() && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView() != null) {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView(), rect);
                        int i = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView().getContext().getResources().getDisplayMetrics().heightPixels;
                        C1668890tQC c1668890tQC2 = c1668890tQC;
                        int keyBoardHeightInPx = i - rect.bottom;
                        if (keyBoardHeightInPx <= 0) {
                            keyBoardHeightInPx = KeyboardUtils.getKeyBoardHeightInPx();
                        }
                        c1668890tQC2.LJ = keyBoardHeightInPx;
                        if (rect.bottom < i * 0.75f) {
                            C1668890tQC c1668890tQC3 = c1668890tQC;
                            if (!c1668890tQC3.LIZJ) {
                                c1668890tQC3.LIZJ = true;
                                listener.onShow(c1668890tQC3.LJ);
                                return;
                            }
                            return;
                        }
                        C1668890tQC c1668890tQC4 = c1668890tQC;
                        if (!c1668890tQC4.LIZJ) {
                            return;
                        }
                        c1668890tQC4.LIZJ = false;
                        listener.onHide();
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView().getViewTreeObserver(), r1);
            c1668890tQC.LIZLLL = r1;
        }
        if (BgPlaySwitchOptConfig.LIZIZ() && C1678910tgM.LIZ() && !C1671290tU4.LJFF()) {
            PadPIPComponent.LLILLJJLI((PadPIPComponent) aLambdaS209S1100000_33.l1, true, true, 4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(String str, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(String str, FamiliarFeedIMGreetViewHolder familiarFeedIMGreetViewHolder, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = familiarFeedIMGreetViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(PlayletInnerStickyBottomPresenter playletInnerStickyBottomPresenter, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = playletInnerStickyBottomPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(PlayletAnnieXCardDialog playletAnnieXCardDialog, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = playletAnnieXCardDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(PinchBasicPresenter pinchBasicPresenter, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pinchBasicPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(String str, FeedBottomProgressPresenter feedBottomProgressPresenter, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = feedBottomProgressPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(String str, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS209S1100000_33(PlayletVideoPlayActivity playletVideoPlayActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = playletVideoPlayActivity;
        this.s0 = str;
    }
}
