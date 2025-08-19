package com.ss.android.ugc.aweme.feed.component;

import X.AbstractC2208801BQd;
import X.C039G;
import X.C0G0D;
import X.C0O4K;
import X.C0XIN;
import X.C1227850hwq;
import X.C18MQ;
import X.C1BG3;
import X.C1BG7;
import X.C1BG8;
import X.C1BJ2;
import X.C1BJ3;
import X.C1BJ4;
import X.C1BJE;
import X.C1BJL;
import X.C1BJV;
import X.C1BKP;
import X.C1BPH;
import X.C1I11;
import X.C2206911BIw;
import X.C2206921BIx;
import X.C788130Up6;
import X.C853803Fd;
import X.C855670Xak;
import X.C855730Xaq;
import X.InterfaceC1297170jke;
import X.InterfaceC1665400tKZ;
import X.InterfaceC497770JXg;
import X.InterfaceC714370RtQ;
import X.InterfaceC855700Xan;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewVerticalScrollHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewWindowLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrySettingStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewSwitchStageTimeExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.c2recommend.vm.C2HeaderVM;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MFPreviewObserveComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ KProperty<Object>[] T;
    public static final /* synthetic */ Collection U;
    public Animator B;
    public Observer<C1I11> C;
    public Drawable D;
    public boolean E;
    public final TransmitHandler F;
    public final C1BG7 G;
    public final C1BG8 H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final C1BJ2 f9823J;
    public boolean K;
    public long L;
    public final C1BJ4 M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9824O;
    public boolean P;
    public final Lazy Q;
    public boolean R;
    public final Lazy S;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 436));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 325));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 301));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 415));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 411));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 412));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 413));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 410));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 414));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 302));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 432));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 433));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9825m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 431));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 304));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 435));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 422));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 303));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 434));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 194));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9826t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 406));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 405));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 407));
    public final C1BJE w = new C1BJE(new ALambdaS851S0100000_20(this, 324));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 232));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 409));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 408));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(285));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return U;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPreviewObserveComponent";
    }

    public final void LLI() {
        Animator animator = this.B;
        if (animator != null) {
            animator.cancel();
        }
        this.B = null;
    }

    public final C2PreviewViewModel LLIIII() {
        return (C2PreviewViewModel) this.s.getValue();
    }

    public final DuxTextView LLIILZL() {
        return (DuxTextView) this.e.getValue();
    }

    public final DuxTextView LLIIZ() {
        return (DuxTextView) this.d.getValue();
    }

    public final View LLIL() {
        return (View) this.r.getValue();
    }

    public final XTabContainerCustomViewPager LLILII() {
        return (XTabContainerCustomViewPager) this.a.getValue();
    }

    public final FrameLayout LLILIL() {
        return (FrameLayout) this.b.getValue();
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        U = arrayList;
        arrayList.add(new C0O4K(101, -100, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MFPreviewObserveComponent.class, "c2EntranceAbility", "getC2EntranceAbility()Lcom/ss/android/ugc/aweme/ability/IEntranceAbility;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        T = new KProperty[]{mutablePropertyReference1Impl};
    }

    public static boolean LLILLL() {
        if (C2HomePageLongPressExp.LIZJ() && C855670Xak.LIZ(C2PreviewSettingImpl.LJ().getSetting())) {
            C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
            Locale locale = Locale.ROOT;
            String lowerCase = "NORMAL".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strLIZIZ = c855730Xaq.LIZIZ("key_c2_hometab_show_with_icon", lowerCase);
            String lowerCase2 = "STRENGTHEN".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(strLIZIZ, lowerCase2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int LLIILII() {
        Integer numValueOf;
        int iIntValue = 0;
        if (!C2TopHeaderRefactor.LIZ()) {
            return 0;
        }
        C2HeaderVM c2HeaderVM = (C2HeaderVM) this.f9826t.getValue();
        if (c2HeaderVM != null) {
            int i = c2HeaderVM.b;
            Integer value = c2HeaderVM.a.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            numValueOf = Integer.valueOf(i - iIntValue);
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    public final void LLILZIL() {
        Integer videoViewBackGroundColor;
        VideoItemParams videoItemParams;
        BaseFeedPlayerView baseFeedPlayerView;
        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
        FragmentActivity activity = getActivity();
        c2MoveAnimHelper.getClass();
        InterfaceC1665400tKZ interfaceC1665400tKZLJIILIIL = C2MoveAnimHelper.LJIILIIL(activity);
        Drawable background = null;
        if (interfaceC1665400tKZLJIILIIL != null && (videoItemParams = interfaceC1665400tKZLJIILIIL.getVideoItemParams()) != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null) {
            videoViewBackGroundColor = baseFeedPlayerView.getVideoViewBackGroundColor();
        } else {
            videoViewBackGroundColor = null;
        }
        FrameLayout frameLayoutLLILIL = LLILIL();
        if (frameLayoutLLILIL != null) {
            background = frameLayoutLLILIL.getBackground();
        }
        this.D = background;
        if (videoViewBackGroundColor != null) {
            FrameLayout frameLayoutLLILIL2 = LLILIL();
            if (frameLayoutLLILIL2 != null) {
                frameLayoutLLILIL2.setBackgroundColor(videoViewBackGroundColor.intValue());
                return;
            }
            return;
        }
        FrameLayout frameLayoutLLILIL3 = LLILIL();
        if (frameLayoutLLILIL3 == null) {
            return;
        }
        frameLayoutLLILIL3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2C2E33"));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLII() {
        /*
            r14 = this;
            java.lang.String r1 = "xqdebug"
            java.lang.String r0 = "changePreViewState"
            com.ss.android.agilelogger.ALog.d(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewClickOptimizeExp.LIZIZ()
            r5 = 2
            r6 = 1
            r8 = 0
            r2 = 0
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r14.LLIIII()
            if (r0 == 0) goto Lae
            boolean r0 = r0.dl1()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L1f:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 != 0) goto Lac
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r3 = r14.LLIIII()
            if (r3 == 0) goto Laa
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState[] r1 = new com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState[r5]
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState$NORMAL_TO_SINGLE_PREVIEW r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE
            r1[r8] = r0
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState$NORMAL_TO_DOUBLE_PREVIEW r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE
            r1[r6] = r0
            java.util.Set r1 = kotlin.collections.SetsKt__SetsKt.setOf(r1)
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState> r0 = r3.e
            java.lang.Object r0 = r0.getValue()
            boolean r0 = r1.contains(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L47:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 != 0) goto Lac
            r4 = 0
        L4e:
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r3 = r14.LLIIII()
            if (r3 == 0) goto La8
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState[] r1 = new com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState[r5]
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState$NORMAL_TO_SINGLE_PREVIEW r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE
            r1[r8] = r0
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState$NORMAL_TO_DOUBLE_PREVIEW r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE
            r1[r6] = r0
            java.util.Set r1 = kotlin.collections.SetsKt__SetsKt.setOf(r1)
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState> r0 = r3.e
            java.lang.Object r0 = r0.getValue()
            boolean r0 = r1.contains(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L70:
            boolean r3 = X.C098S.LIZIZ(r0)
            com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper r1 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LIZ
            androidx.fragment.app.FragmentActivity r0 = r14.getActivity()
            r1.getClass()
            X.0tKZ r0 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIILIIL(r0)
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getCurrentItem()
        L87:
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r5 = r14.LLIIII()
            if (r5 == 0) goto La7
            androidx.fragment.app.FragmentActivity r6 = r14.getActivity()
            r7 = 0
            android.animation.ValueAnimator[] r9 = r14.LLIIJI()
            android.animation.ValueAnimator[] r10 = r14.LLIIJLIL(r8)
            int r11 = r14.LLIILII()
            com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent$changePreViewState$1 r12 = new com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent$changePreViewState$1
            r12.<init>()
            r13 = 6
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel.Yk1(r5, r6, r7, r8, r9, r10, r11, r12, r13)
        La7:
            return
        La8:
            r0 = r2
            goto L70
        Laa:
            r0 = r2
            goto L47
        Lac:
            r4 = 1
            goto L4e
        Lae:
            r0 = r2
            goto L1f
        Lb1:
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r14.LLIIII()
            if (r0 == 0) goto Lc4
            boolean r0 = r0.dl1()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Lbf:
            boolean r4 = X.C098S.LIZIZ(r0)
            goto L4e
        Lc4:
            r0 = r2
            goto Lbf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent.LLII():void");
    }

    public final ValueAnimator[] LLIIJI() {
        ObjectAnimator[] objectAnimatorArr;
        int i = C18MQ.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = C2PreviewWindowLayoutHelper.LIZ;
                    View configButton = LLIL();
                    XTabContainerCustomViewPager xTabContainerCustomViewPagerLLILII = LLILII();
                    c2PreviewWindowLayoutHelper.getClass();
                    Intrinsics.checkNotNullParameter(configButton, "configButton");
                    if (xTabContainerCustomViewPagerLLILII == null) {
                        objectAnimatorArr = new ObjectAnimator[0];
                    } else {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(configButton, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        objectAnimatorOfFloat.setInterpolator(C2PreviewWindowLayoutHelper.LIZLLL);
                        objectAnimatorOfFloat.setDuration(C2PreviewWindowLayoutHelper.LIZJ());
                        objectAnimatorArr = new ObjectAnimator[]{objectAnimatorOfFloat};
                    }
                    List mutableList = ArraysKt___ArraysKt.toMutableList(objectAnimatorArr);
                    if (C2PreviewWindowLayoutConfig.LIZLLL()) {
                        mutableList.add(C2PreviewWindowLayoutHelper.LJ((View) this.p.getValue(), LLIIII(), true));
                    }
                    return (ValueAnimator[]) mutableList.toArray(new ObjectAnimator[0]);
                }
                throw new NoWhenBranchMatchedException();
            }
            C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = C2PreviewVerticalLayoutHelper.LIZ;
            Object refreshButton = this.l.getValue();
            XTabContainerCustomViewPager xTabContainerCustomViewPagerLLILII2 = LLILII();
            c2PreviewVerticalLayoutHelper.getClass();
            Intrinsics.checkNotNullParameter(refreshButton, "refreshButton");
            if (xTabContainerCustomViewPagerLLILII2 == null) {
                return new ObjectAnimator[0];
            }
            C2ViewHelper.LIZ.getClass();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(refreshButton, (Property<Object, Float>) View.TRANSLATION_Y, (C2ViewHelper.LJII(null) + C2PreviewVerticalLayoutHelper.LJIIIZ(xTabContainerCustomViewPagerLLILII2.getHeight())) - C2PreviewVerticalLayoutHelper.LJII(xTabContainerCustomViewPagerLLILII2.getHeight(), C2PreviewVerticalLayoutHelper.VerticalPreviewItemType.BUTTON), 0.0f);
            PathInterpolator pathInterpolator = C2PreviewVerticalLayoutHelper.LIZJ;
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat2.setDuration(C2PreviewVerticalLayoutHelper.LIZIZ());
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(refreshButton, (Property<Object, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat3.setDuration(C2PreviewVerticalLayoutHelper.LIZIZ());
            return new ObjectAnimator[]{objectAnimatorOfFloat2, objectAnimatorOfFloat3};
        }
        return new ValueAnimator[0];
    }

    /* JADX WARN: Type inference failed for: r0v57, types: [X.1BG7] */
    /* JADX WARN: Type inference failed for: r0v58, types: [X.1BG8] */
    /* JADX WARN: Type inference failed for: r0v61, types: [X.1BJ2] */
    /* JADX WARN: Type inference failed for: r0v62, types: [X.1BJ4] */
    public MFPreviewObserveComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MFPreviewObserveComponent_<init>_handler");
        this.F = transmitHandler;
        this.G = new InterfaceC714370RtQ() { // from class: X.1BG7
            /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
            @Override // X.InterfaceC714370RtQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onKeyDown(int r7, android.view.KeyEvent r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "keyEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "inFeed: "
                    r1.append(r0)
                    com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper r2 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LIZ
                    com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent r0 = r6.a
                    androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                    r2.getClass()
                    boolean r0 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIJJ(r0)
                    r1.append(r0)
                    java.lang.String r0 = ", inPreview: "
                    r1.append(r0)
                    com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent r0 = r6.a
                    com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r0.LLIIII()
                    r2 = 0
                    if (r0 == 0) goto Led
                    boolean r0 = r0.dl1()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L36:
                    r1.append(r0)
                    java.lang.String r0 = "， enableQuit: "
                    r1.append(r0)
                    com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent r0 = r6.a
                    com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r0.LLIIII()
                    r4 = 0
                    if (r0 == 0) goto Lea
                    kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.v
                    if (r0 == 0) goto Le7
                    java.lang.Object r0 = r0.invoke()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                L55:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L59:
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    int r1 = r8.getKeyCode()
                    r0 = 4
                    r5 = 1
                    if (r1 != r0) goto Le5
                    com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent r0 = r6.a
                    androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                    boolean r0 = com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper.LJIJJ(r0)
                    if (r0 == 0) goto Le5
                    com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent r0 = r6.a
                    com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r0.LLIIII()
                    if (r0 == 0) goto Le3
                    boolean r0 = r0.dl1()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L83:
                    boolean r0 = X.C098S.LIZIZ(r0)
                    if (r0 == 0) goto Le5
                    com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent r0 = r6.a
                    com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r0.LLIIII()
                    if (r0 == 0) goto La3
                    kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.v
                    if (r0 == 0) goto Le1
                    java.lang.Object r0 = r0.invoke()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                L9f:
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
                La3:
                    boolean r0 = X.C098S.LIZ(r2)
                    if (r0 == 0) goto Le5
                    com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent r0 = r6.a
                    com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r0.LLIIII()
                    if (r0 == 0) goto Lba
                    androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r1 = r0.n
                    if (r1 == 0) goto Lba
                    com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$PHYSICS_BACK r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.PHYSICS_BACK.INSTANCE
                    r1.setValue(r0)
                Lba:
                    r0 = 1
                Lbb:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    boolean r3 = r1.booleanValue()
                    if (r3 == 0) goto Le0
                    X.0XNK r2 = X.C0XNK.LJII
                    r0 = 2
                    java.lang.String[] r1 = new java.lang.String[r0]
                    java.lang.String r0 = java.lang.String.valueOf(r7)
                    r1[r4] = r0
                    java.lang.String r0 = r8.toString()
                    r1[r5] = r0
                    java.lang.String r0 = "onKeyDown"
                    r2.LJIILIIL(r0, r4, r1)
                Le0:
                    return r3
                Le1:
                    r0 = 0
                    goto L9f
                Le3:
                    r0 = r2
                    goto L83
                Le5:
                    r0 = 0
                    goto Lbb
                Le7:
                    r0 = 0
                    goto L55
                Lea:
                    r0 = r2
                    goto L59
                Led:
                    r0 = r2
                    goto L36
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BG7.onKeyDown(int, android.view.KeyEvent):boolean");
            }
        };
        this.H = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1BG8
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MFPreviewObserveComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                MutableLiveData<PreviewModeGesture> mutableLiveData;
                C2PreviewViewModel c2PreviewViewModelLLIIII = this.a.LLIIII();
                if (c2PreviewViewModelLLIIII != null && (mutableLiveData = c2PreviewViewModelLLIIII.n) != null) {
                    mutableLiveData.setValue(PreviewModeGesture.USER_LOGIN.INSTANCE);
                }
            }
        };
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 404));
        this.f9823J = new InterfaceC497770JXg() { // from class: X.1BJ2
            @Override // X.InterfaceC497770JXg
            public final Pair<Boolean, String> LIZ() {
                Boolean boolValueOf;
                C2PreviewViewModel c2PreviewViewModelLLIIII = this.LIZ.LLIIII();
                if (c2PreviewViewModelLLIIII != null) {
                    boolValueOf = Boolean.valueOf(c2PreviewViewModelLLIIII.bl1());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    return new Pair<>(Boolean.TRUE, "c2_preview");
                }
                return new Pair<>(Boolean.FALSE, "");
            }
        };
        this.M = new Runnable() { // from class: X.1BJ4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<PreviewModeGesture> mutableLiveData;
                C2PreviewViewModel c2PreviewViewModelLLIIII = this.a.LLIIII();
                if (c2PreviewViewModelLLIIII != null && (mutableLiveData = c2PreviewViewModelLLIIII.n) != null) {
                    mutableLiveData.setValue(PreviewModeGesture.CLICK_HOME_TAB.INSTANCE);
                }
                MFPreviewObserveComponent mFPreviewObserveComponent = this.a;
                mFPreviewObserveComponent.K = false;
                mFPreviewObserveComponent.L = System.currentTimeMillis();
            }
        };
        this.f9824O = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 428));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 429));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 430));
    }

    public final void LLILZ(View view) {
        FrameLayout frameLayoutLLILIL = LLILIL();
        if (frameLayoutLLILIL != null && frameLayoutLLILIL.isLaidOut()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLLILIL, view);
        }
    }

    public final void LLILZLL(boolean z) {
        Context context;
        if (!z && LLILLL()) {
            Fragment fragment = getFragment();
            if (fragment != null && (context = fragment.getContext()) != null) {
                C1BJV.LIZ.getClass();
                C1BJV.LIZIZ(context, true, false);
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null) {
            return;
        }
        bottomTabAbility.ZD0("homepage_home", null, 2);
    }

    public final void vO0(String str) {
        Fragment fragment;
        Context context;
        if (((Boolean) C2PreviewSwitchStageTimeExp.LIZ.getValue()).booleanValue() && LLILLL() && (fragment = getFragment()) != null && (context = fragment.getContext()) != null) {
            C1BJV.LIZ.getClass();
            if (ContextExtKt.getLifecycleOwner(context) != null) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
                Intrinsics.checkNotNull(lifecycleOwner);
                c788130Up6.getClass();
                InterfaceC855700Xan interfaceC855700Xan = (InterfaceC855700Xan) C788130Up6.LJFF(InterfaceC855700Xan.class, lifecycleOwner);
                if (interfaceC855700Xan != null) {
                    interfaceC855700Xan.vO0(str);
                }
            }
        }
    }

    public final void LLILLIZIL(PreviewState previewState) {
        if (!this.P) {
            this.P = true;
            C2PreviewViewModel c2PreviewViewModelLLIIII = LLIIII();
            if (c2PreviewViewModelLLIIII != null) {
                c2PreviewViewModelLLIIII.q = (C2206921BIx) this.Q.getValue();
            }
            XTabContainerCustomViewPager xTabContainerCustomViewPagerLLILII = LLILII();
            if (xTabContainerCustomViewPagerLLILII != null) {
                xTabContainerCustomViewPagerLLILII.setOnCustomViewPagerScrollListener((C2206921BIx) this.Q.getValue());
            }
        }
        if (this.E) {
            View view = (View) this.l.getValue();
            C2PreviewVerticalLayoutHelper c2PreviewVerticalLayoutHelper = C2PreviewVerticalLayoutHelper.LIZ;
            FrameLayout frameLayoutLLILIL = LLILIL();
            c2PreviewVerticalLayoutHelper.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, C2PreviewVerticalLayoutHelper.LJ(view, frameLayoutLLILIL));
            if (C2PreviewEntrySettingStyleExp.LIZ()) {
                View view2 = (View) this.f9825m.getValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, C2PreviewVerticalLayoutHelper.LIZ(view2, LLILIL()));
            }
            DuxTextView duxTextView = (DuxTextView) this.j.getValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, C2PreviewVerticalLayoutHelper.LJI(duxTextView, LLILIL()));
            this.E = false;
        }
        LLFZ(this, (View) this.j.getValue(), new ALambdaS571S0200000_46(this, previewState, 47), null, false, 12);
        MFPreviewObserveComponent mFPreviewObserveComponent = this;
        Function0 function0 = null;
        LLFZ(mFPreviewObserveComponent, (View) this.l.getValue(), null, null, true, 6);
        if (C2PreviewEntrySettingStyleExp.LIZ()) {
            View view3 = (View) mFPreviewObserveComponent.f9825m.getValue();
            mFPreviewObserveComponent = mFPreviewObserveComponent;
            function0 = null;
            LLFZ(mFPreviewObserveComponent, view3, null, null, false, 14);
        }
        LLFZ(mFPreviewObserveComponent, (View) mFPreviewObserveComponent.k.getValue(), new ALambdaS877S0100000_46(mFPreviewObserveComponent, 420), function0, false, 12);
    }

    public final void LLILLJJLI(PreviewState previewState) {
        if (!this.R) {
            this.R = true;
            C2PreviewViewModel c2PreviewViewModelLLIIII = LLIIII();
            if (c2PreviewViewModelLLIIII != null) {
                c2PreviewViewModelLLIIII.q = (C1BG3) this.S.getValue();
            }
            XTabContainerCustomViewPager xTabContainerCustomViewPagerLLILII = LLILII();
            if (xTabContainerCustomViewPagerLLILII != null) {
                xTabContainerCustomViewPagerLLILII.setOnCustomViewPagerScrollListener((C1BG3) this.S.getValue());
            }
        }
        if (this.E) {
            if (C2PreviewEntrySettingStyleExp.LIZ()) {
                View viewLLIL = LLIL();
                C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper = C2PreviewWindowLayoutHelper.LIZ;
                FrameLayout frameLayoutLLILIL = LLILIL();
                c2PreviewWindowLayoutHelper.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLLIL, C2PreviewWindowLayoutHelper.LIZIZ(viewLLIL, frameLayoutLLILIL));
            }
            DuxTextView duxTextView = (DuxTextView) this.n.getValue();
            C2PreviewWindowLayoutHelper c2PreviewWindowLayoutHelper2 = C2PreviewWindowLayoutHelper.LIZ;
            FrameLayout frameLayoutLLILIL2 = LLILIL();
            c2PreviewWindowLayoutHelper2.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, C2PreviewWindowLayoutHelper.LJIIL(duxTextView, frameLayoutLLILIL2));
            this.E = false;
        }
        if (C2PreviewWindowLayoutConfig.LIZLLL()) {
            LLFZ(this, (View) this.p.getValue(), null, null, false, 14);
        }
        LLFZ(this, (View) this.n.getValue(), new ALambdaS571S0200000_46(this, previewState, 48), null, false, 12);
        if (C2PreviewEntrySettingStyleExp.LIZ()) {
            LLFZ(this, LLIL(), null, null, true, 6);
        }
        LLFZ(this, (View) this.q.getValue(), null, null, false, 14);
        LLFZ(this, (View) this.o.getValue(), new ALambdaS877S0100000_46(this, 421), null, false, 12);
    }

    public final void LLILL(PreviewState previewState) {
        if (!this.N) {
            this.N = true;
            XTabContainerCustomViewPager xTabContainerCustomViewPagerLLILII = LLILII();
            if (xTabContainerCustomViewPagerLLILII != null) {
                xTabContainerCustomViewPagerLLILII.setOnCustomViewPagerScrollListener((C2206911BIw) this.f9824O.getValue());
            }
        }
        if (this.E) {
            View view = (View) this.g.getValue();
            C2PreviewHorizontalLayoutHelper c2PreviewHorizontalLayoutHelper = C2PreviewHorizontalLayoutHelper.LIZ;
            FrameLayout frameLayoutLLILIL = LLILIL();
            c2PreviewHorizontalLayoutHelper.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, C2PreviewHorizontalLayoutHelper.LJIIIZ(view, frameLayoutLLILIL));
            if (((Number) C2PreviewEntrySettingStyleExp.LIZ.getValue()).intValue() == 1) {
                View view2 = (View) this.h.getValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, C2PreviewHorizontalLayoutHelper.LJII(view2, LLILIL()));
            }
            if (C2PreviewEntrySettingStyleExp.LIZIZ()) {
                View view3 = (View) this.i.getValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, C2PreviewHorizontalLayoutHelper.LJIIJJI(view3, LLILIL()));
            }
            DuxTextView duxTextViewLLIILZL = LLIILZL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextViewLLIILZL, C2PreviewHorizontalLayoutHelper.LJIILJJIL(duxTextViewLLIILZL, C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.LEFT_TITLE, LLILIL()));
            DuxTextView duxTextViewLLIIZ = LLIIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextViewLLIIZ, C2PreviewHorizontalLayoutHelper.LJIILJJIL(duxTextViewLLIIZ, C2PreviewHorizontalLayoutHelper.HorizontalPreviewItemType.RIGHT_TITLE, LLILIL()));
            this.E = false;
        }
        LLFZ(this, (View) this.g.getValue(), null, new ALambdaS877S0100000_46(this, 416), false, 10);
        if (((Number) C2PreviewEntrySettingStyleExp.LIZ.getValue()).intValue() == 1) {
            LLFZ(this, (View) this.h.getValue(), null, new ALambdaS877S0100000_46(this, 417), false, 10);
        }
        if (C2PreviewEntrySettingStyleExp.LIZIZ()) {
            LLFZ(this, (View) this.i.getValue(), null, new ALambdaS877S0100000_46(this, 418), false, 10);
        }
        LLFZ(this, LLIIZ(), new ALambdaS571S0200000_46(this, previewState, 45), null, false, 12);
        LLFZ(this, LLIILZL(), new ALambdaS571S0200000_46(this, previewState, 46), null, false, 12);
        LLFZ(this, (View) this.f.getValue(), new ALambdaS877S0100000_46(this, 419), null, false, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.ValueAnimator[] LLIIJLIL(boolean r19) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent.LLIIJLIL(boolean):android.animation.ValueAnimator[]");
    }

    public static float LLIIIL(int i, View view) {
        return view.getTranslationX() + (((1 - view.getScaleX()) * i) / 2);
    }

    public static float LLIIIZ(int i, View view) {
        return view.getTranslationY() + (((1 - view.getScaleY()) * i) / 2);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C0XIN c0xin;
        IHomeBottomTabAbility bottomTabAbility;
        C1BKP c1bkpPh1;
        C1BKP c1bkpPh12;
        C0XIN c0xin2;
        IHomeBottomTabAbility bottomTabAbility2;
        C1BKP c1bkpPh13;
        C1BKP c1bkpPh14;
        LifecycleCoroutineScope lifecycleScope;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C2PreviewViewModel c2PreviewViewModelLLIIII = LLIIII();
            if (c2PreviewViewModelLLIIII != null && (mutableLiveData = c2PreviewViewModelLLIIII.n) != null) {
                mutableLiveData.observe(getActivity(), new C853803Fd(new ALambdaS930S0100000_46(this, 393)));
            }
            Fragment fragment = getFragment();
            if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                lifecycleScope.launchWhenCreated(new MFPreviewObserveComponent$observePreviewState$1(this, null));
            }
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null && (c1bkpPh14 = bottomTabAbility3.ph1()) != null) {
                c1bkpPh14.LJFF((AbstractC2208801BQd) this.y.getValue());
            }
            if (C2HomePageLongPressExp.LIZIZ() && (bottomTabAbility2 = EzHomePage.getBottomTabAbility()) != null && (c1bkpPh13 = bottomTabAbility2.ph1()) != null) {
                c1bkpPh13.LJFF((AbstractC2208801BQd) this.z.getValue());
            }
            AccountProxyService.get().userService().addUserChangeListener(this.H);
            KeyEventDispatcher.Component activity = getActivity();
            if ((activity instanceof C0XIN) && (c0xin2 = (C0XIN) activity) != null) {
                c0xin2.registerActivityOnKeyDownListener(this.G);
            }
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(getActivity());
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.1BG9
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Boolean boolValueOf;
                    C2PreviewViewModel c2PreviewViewModelLLIIII2;
                    MutableLiveData<PreviewModeGesture> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    MFPreviewObserveComponent mFPreviewObserveComponent = this.LIZ;
                    mFPreviewObserveComponent.E = true;
                    C2PreviewViewModel c2PreviewViewModelLLIIII3 = mFPreviewObserveComponent.LLIIII();
                    if (c2PreviewViewModelLLIIII3 != null) {
                        boolValueOf = Boolean.valueOf(c2PreviewViewModelLLIIII3.bl1());
                    } else {
                        boolValueOf = null;
                    }
                    if (C098S.LIZIZ(boolValueOf) && (c2PreviewViewModelLLIIII2 = this.LIZ.LLIIII()) != null && (mutableLiveData2 = c2PreviewViewModelLLIIII2.n) != null) {
                        mutableLiveData2.setValue(PreviewModeGesture.WINDOW_SIZE_CHANGE.INSTANCE);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.C = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
            C1BJL mPFBottom2TabReplaceAbility = EzHomePage.getMPFBottom2TabReplaceAbility();
            if (mPFBottom2TabReplaceAbility != null) {
                mPFBottom2TabReplaceAbility.bk1((C1BJ3) this.I.getValue());
            }
            C1BPH.LIZJ.LIZIZ(this.f9823J);
            return;
        }
        if (i == 102) {
            IHomeBottomTabAbility bottomTabAbility4 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility4 != null && (c1bkpPh12 = bottomTabAbility4.ph1()) != null) {
                c1bkpPh12.LIZJ((AbstractC2208801BQd) this.y.getValue());
            }
            if (C2HomePageLongPressExp.LIZIZ() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (c1bkpPh1 = bottomTabAbility.ph1()) != null) {
                c1bkpPh1.LIZJ((AbstractC2208801BQd) this.z.getValue());
            }
            KeyEventDispatcher.Component activity2 = getActivity();
            if ((activity2 instanceof C0XIN) && (c0xin = (C0XIN) activity2) != null) {
                c0xin.unRegisterActivityOnKeyDownListener(this.G);
            }
            DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
            Observer<C1I11> observer = this.C;
            duxWindowAdaptManager2.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
            this.C = null;
            AccountProxyService.get().userService().removeUserChangeListener(this.H);
            C1BJL mPFBottom2TabReplaceAbility2 = EzHomePage.getMPFBottom2TabReplaceAbility();
            if (mPFBottom2TabReplaceAbility2 != null) {
                mPFBottom2TabReplaceAbility2.xG0((C1BJ3) this.I.getValue());
            }
            C1BPH.LIZJ.LJIIJJI(this.f9823J);
        }
    }

    public static void LLFZ(MFPreviewObserveComponent mFPreviewObserveComponent, View view, Function0 function0, Function0 function02, boolean z, int i) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function02 = AFLambdaS344S0000000_46.get$arr$(271);
        }
        if ((i & 8) != 0) {
            z = false;
        }
        FrameLayout frameLayoutLLILIL = mFPreviewObserveComponent.LLILIL();
        if (frameLayoutLLILIL != null && frameLayoutLLILIL.isLaidOut() && frameLayoutLLILIL.indexOfChild(view) == -1 && ((Boolean) function02.invoke()).booleanValue()) {
            if (function0 != null) {
                function0.invoke();
            }
            if (z) {
                frameLayoutLLILIL.addView(view);
            } else {
                frameLayoutLLILIL.addView(view, 0);
            }
        }
    }

    public final void LLJ(View view, View view2, float f, float f2, boolean z, int i, int i2) {
        ObjectAnimator[] objectAnimatorArrLJFF;
        if (z) {
            objectAnimatorArrLJFF = C2PreviewVerticalScrollHelper.LIZ.LJFF(f, f2, i, i2, view, view2);
        } else {
            objectAnimatorArrLJFF = C2PreviewVerticalScrollHelper.LIZ.LJFF(f2, f, i, i2, view2, view);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator[]) Arrays.copyOf(objectAnimatorArrLJFF, objectAnimatorArrLJFF.length));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1BJF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.B = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.B = null;
            }
        });
        this.B = animatorSet;
        animatorSet.start();
    }

    public final void LLIZ(View view, View view2, DuxTextView duxTextView, DuxTextView duxTextView2, float f, float f2, boolean z, int i, int i2) {
        ObjectAnimator[] objectAnimatorArrLJFF;
        if (z) {
            objectAnimatorArrLJFF = C2PreviewHorizontalScrollHelper.LJFF(view, view2, duxTextView, duxTextView2, f, f2, i, i2);
        } else {
            objectAnimatorArrLJFF = C2PreviewHorizontalScrollHelper.LJFF(view2, view, duxTextView, duxTextView2, f2, f, i, i2);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator[]) Arrays.copyOf(objectAnimatorArrLJFF, objectAnimatorArrLJFF.length));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1BJG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.B = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.B = null;
            }
        });
        this.B = animatorSet;
        animatorSet.start();
    }
}
