package com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework;

import X.AbstractC1680200tiR;
import X.C1025120cfr;
import X.C1090680eNb;
import X.C1091360eOh;
import X.C1680240tiV;
import X.C21629419e5;
import X.C514010Jz2;
import X.C704402iF;
import X.C783410UhU;
import X.C834430Wha;
import X.InterfaceC1669670tRS;
import X.InterfaceC1671980tVB;
import X.InterfaceC2238708j8;
import X.InterfaceC841560Wt5;
import X.ViewOnTouchListenerC1671970tVA;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS170S0100000_33;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPP2FastSpeedConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPRootSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPSpeedControlAbilityModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.LPPConfigManager;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2;
import com.ss.android.ugc.aweme.feed.lpp2fastspeed.LPPToFastSpeedHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LPPSpeedControlAbilityModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final View g;
    public LPPToFastSpeedHelper h;
    public AbstractC1680200tiR i;
    public C834430Wha j;
    public boolean k;
    public final C704402iF l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<AbstractC1680200tiR, Unit> f9905m;
    public final LPPRootSpace n;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPSpeedControlAbilityModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        if (!this.k) {
            LJJIL();
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LPPSpeedControlAbilityModule.class, "capsuleShowAsGuide", "getCapsuleShowAsGuide()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        o = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final boolean LJJIZ() {
        return ((Boolean) this.l.LIZ(o[0])).booleanValue();
    }

    public final void LJJIL() {
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
        String str = LJIL().b;
        CleanModeCommand cleanModeCommand = new CleanModeCommand(false, "lpp_play_control");
        if (!((C1091360eOh) LPPFunctionConfigV2.LIZIZ.getValue()).LIZIZ()) {
            cleanModeCommand.LJIIIIZZ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.igb), Integer.valueOf(R.id.ihc)}));
        }
        cleanModeService.toggleCleanMode(fragmentActivityLIZIZ, str, cleanModeCommand);
    }

    public final void LJJJIL() {
        C834430Wha c834430Wha = this.j;
        if (c834430Wha != null && c834430Wha.getAlpha() != 0.0f && c834430Wha.getVisibility() == 0) {
            if (!LJJIZ()) {
                ValueAnimator valueAnimator = c834430Wha.a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                c834430Wha.LIZ();
                return;
            }
            ValueAnimator valueAnimator2 = c834430Wha.a;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c834430Wha.d, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(c834430Wha, 59));
            valueAnimatorOfFloat.setDuration((long) (1000 * c834430Wha.d));
            valueAnimatorOfFloat.start();
            c834430Wha.a = valueAnimatorOfFloat;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow;
        final View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedViewHolder curViewHolder;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVMLIZ;
        LiveData liveData;
        LiveData liveData2;
        Window window;
        ViewGroup viewGroup;
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        if (feedPinchService.getSpeedService().LIZLLL(LJIL().getAweme(), LJIL().b) && LPP2FastSpeedConfig.LIZ() && LJIL().LIZLLL() != null && LJJIZ() && (window = LJIJ().LJI) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, android.R.id.content)) != null) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final C834430Wha c834430Wha = new C834430Wha(context);
            viewGroup.addView(c834430Wha, 0);
            final float fApplyDimension = TypedValue.applyDimension(1, 108, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c834430Wha.setY(-fApplyDimension);
            TimonTransmit.android_view_View_post(c834430Wha, new Runnable() { // from class: X.0tiQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c834430Wha.setY(fApplyDimension);
                }
            });
            this.j = c834430Wha;
            if (LJJIZ()) {
                LPPConfigManager.LJII();
            }
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL.e.getValue()) != null) {
            liveData.observe(LJIJ().LIZJ(), new C514010Jz2(new ALambdaS917S0100000_33(this, 271)));
            LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = LJIJ().LIZLLL();
            if (longPressPanelViewModelLIZLLL2 != null && (liveData2 = (LiveData) longPressPanelViewModelLIZLLL2.c.getValue()) != null) {
                liveData2.observe(LJIJ().LIZJ(), new C514010Jz2(new ALambdaS917S0100000_33(this, 272)));
            }
        }
        if (LPP2FastSpeedConfig.LIZ()) {
            VideoItemParams videoItemParamsLJII = LJIL().LJII();
            if (videoItemParamsLJII != null) {
                this.h = new LPPToFastSpeedHelper(videoItemParamsLJII, LPPToFastSpeedHelper.Scene.PANEL, new InterfaceC1669670tRS() { // from class: X.0tiN
                    @Override // X.InterfaceC1669670tRS
                    public final void LIZIZ() {
                        C834430Wha c834430Wha2 = this.LIZ.j;
                        if (c834430Wha2 != null) {
                            c834430Wha2.setVisibility(0);
                        }
                        C834430Wha c834430Wha3 = this.LIZ.j;
                        if (c834430Wha3 != null) {
                            c834430Wha3.LIZIZ(LPP2FastSpeedConfig.LIZIZ());
                        }
                    }

                    @Override // X.InterfaceC1669670tRS
                    public final void LIZJ() {
                        MutableLiveData<Boolean> mutableLiveData;
                        LongPressPanelViewModel longPressPanelViewModelLIZLLL3 = this.LIZ.LJIJ().LIZLLL();
                        if (longPressPanelViewModelLIZLLL3 != null && (mutableLiveData = longPressPanelViewModelLIZLLL3.b) != null) {
                            mutableLiveData.postValue(Boolean.TRUE);
                        }
                        LPPSpeedControlAbilityModule lPPSpeedControlAbilityModule = this.LIZ;
                        lPPSpeedControlAbilityModule.k = true;
                        C834430Wha c834430Wha2 = lPPSpeedControlAbilityModule.j;
                        if (c834430Wha2 != null) {
                            c834430Wha2.LIZ();
                        }
                    }

                    @Override // X.InterfaceC1669670tRS
                    public final void LIZ(String scene) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        LPPSpeedControlAbilityModule lPPSpeedControlAbilityModule = this.LIZ;
                        if (!lPPSpeedControlAbilityModule.k) {
                            lPPSpeedControlAbilityModule.LJJJIL();
                        }
                    }
                });
            }
            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = LJIL().C;
            if ((interfaceC2238708j8 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC2238708j8) != null && (curViewHolder = baseListFragmentPanel.getCurViewHolder()) != null && (videoItemParams = curViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (feedItemFragmentVMLIZ = C783410UhU.LIZ(c1025120cfr)) != null) {
                mutableSharedFlow = feedItemFragmentVMLIZ.o5;
            } else {
                mutableSharedFlow = null;
            }
            CoroutineScope coroutineScope = LJIJ().LJII;
            if (coroutineScope != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LPPSpeedControlAbilityModule$initLPPToFastSpeed$1(mutableSharedFlow, this, null), 3, null);
            }
            Window window2 = LJIJ().LJI;
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window2, R.id.v9__res_0x7f0a9185)) != null) {
                final ViewOnTouchListenerC1671970tVA viewOnTouchListenerC1671970tVA = new ViewOnTouchListenerC1671970tVA(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
                viewOnTouchListenerC1671970tVA.c = new ACListenerS40S0100000_2(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, 2081);
                viewOnTouchListenerC1671970tVA.b = new InterfaceC1671980tVB() { // from class: X.0tiO
                    @Override // X.InterfaceC1671980tVB
                    public final void onTouchEvent(MotionEvent event) {
                        LongPressPanelViewModel longPressPanelViewModelLIZLLL3;
                        MutableLiveData<String> mutableLiveData;
                        Intrinsics.checkNotNullParameter(event, "event");
                        LPPToFastSpeedHelper lPPToFastSpeedHelper = this.LIZ.h;
                        if (lPPToFastSpeedHelper != null) {
                            lPPToFastSpeedHelper.onTouch(null, event);
                        }
                        if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
                            LPPSpeedControlAbilityModule lPPSpeedControlAbilityModule = this.LIZ;
                            if (lPPSpeedControlAbilityModule.k && (longPressPanelViewModelLIZLLL3 = lPPSpeedControlAbilityModule.LJIJ().LIZLLL()) != null && (mutableLiveData = longPressPanelViewModelLIZLLL3.a) != null) {
                                mutableLiveData.postValue("");
                            }
                        }
                    }
                };
                final Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, rect);
                MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setTouchDelegate(new TouchDelegate(rect, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, viewOnTouchListenerC1671970tVA) { // from class: X.0tiP
                    public final /* synthetic */ View LIZ;
                    public final /* synthetic */ ViewOnTouchListenerC1671970tVA LIZIZ;

                    @Override // android.view.TouchDelegate
                    public final boolean onTouchEvent(MotionEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        this.LIZIZ.onTouch(this.LIZ, event);
                        return true;
                    }

                    {
                        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                        this.LIZIZ = viewOnTouchListenerC1671970tVA;
                    }
                });
                feedPinchService.getSpeedService().LIZIZ(LJIJ().LIZIZ(), getEnterFrom(), LJIJ().LIZJ(), new AObjectS170S0100000_33(this, 173));
            }
        }
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        if (!cleanModeService.isActivityCleanModeOn(LJIJ().LIZIZ())) {
            FragmentActivity fragmentActivityLIZIZ = LJIJ().LIZIZ();
            String str = LJIL().b;
            CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "lpp_play_control");
            cleanModeCommand.LJFF = false;
            if (!((C1091360eOh) LPPFunctionConfigV2.LIZIZ.getValue()).LIZIZ()) {
                cleanModeCommand.LJIIIIZZ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.igb), Integer.valueOf(R.id.ihc)}));
            }
            cleanModeService.toggleCleanMode(fragmentActivityLIZIZ, str, cleanModeCommand);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LPPSpeedControlAbilityModule(View rootView, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = rootView;
        this.b = pUIManager;
        this.d = params;
        LongPressPanelContext longPressPanelContext = pUIManager.LIZIZ;
        Intrinsics.checkNotNullParameter(longPressPanelContext, "<set-?>");
        this.c = longPressPanelContext;
        this.i = C1680240tiV.LIZ;
        this.l = new C704402iF(new ALambdaS855S0100000_24(params, 493));
        this.f9905m = new ALambdaS506S0200000_33(this, params, 25);
        this.n = LPPRootSpace.FRAMEWORK;
    }
}
