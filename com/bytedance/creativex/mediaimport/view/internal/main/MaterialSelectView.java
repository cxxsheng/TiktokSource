package com.bytedance.creativex.mediaimport.view.internal.main;

import X.AbstractC1758160vkB;
import X.AbstractC2311921FUt;
import X.AbstractC2312141FVp;
import X.AbstractC568110M9u;
import X.C0M99;
import X.C0MBA;
import X.C0MBH;
import X.C0MBJ;
import X.C0MBL;
import X.C0MBM;
import X.C0MBQ;
import X.C0U20;
import X.C1359940lNt;
import X.C1370320led;
import X.C1375710lnK;
import X.C1FU3;
import X.C1FU5;
import X.C1FUA;
import X.C1FVQ;
import X.C1FVW;
import X.C2311931FUu;
import X.C2311941FUv;
import X.C2311981FUz;
import X.C2312121FVn;
import X.C2312131FVo;
import X.C2312191FVu;
import X.C2312201FVv;
import X.C2312211FVw;
import X.C2312231FVy;
import X.C2312241FVz;
import X.C506190JmQ;
import X.C567970M9g;
import X.C568050M9o;
import X.C568500MBh;
import X.C568590MBq;
import X.InterfaceC1360780lPF;
import X.InterfaceC546960LQl;
import X.InterfaceC567940M9d;
import X.InterfaceC567960M9f;
import X.InterfaceC568000M9j;
import X.InterfaceC568100M9t;
import X.InterfaceC568410MAy;
import X.InterfaceC568420MAz;
import X.InterfaceC568440MBb;
import X.InterfaceC568570MBo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS100S0100000_13;
import Y.AConsumerS116S0100000_29;
import Y.AConsumerS137S0100000_50;
import Y.AConsumerS280S0200000_29;
import Y.AObjectS151S0100000_13;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.view.internal.IMediaSelectDragCloseView$Event;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.MediaSelectViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;
import com.ss.android.ugc.tools.view.base.TransitionViewState;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class MaterialSelectView implements C0MBQ {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> LIZJ;
    public final C2312191FVu LIZLLL;
    public ViewGroup LJ;
    public BaseTransitionView LJFF;
    public C1370320led LJI;
    public C1375710lnK LJII;
    public C1359940lNt LJIIIIZZ;
    public C2311981FUz LJIIIZ;
    public C1FU5<InterfaceC568000M9j> LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final PublishSubject LJIILJJIL;
    public final PublishSubject LJIILL;
    public final PublishSubject LJIILLIIL;
    public final PublishSubject LJIIZILJ;
    public final PublishSubject LJIJ;
    public final PublishSubject LJIJI;
    public final PublishSubject LJIJJ;
    public final CompositeDisposable LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;

    @Override // X.C0MBQ
    public final Observable<C0MBJ> LIZ() {
        Observable observableHide = this.LJIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final ViewGroup LIZJ() {
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final Observable<AbstractC568110M9u> LJI() {
        Observable observableHide = this.LJIJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.C0MBQ
    public final void show() throws Throwable {
        LJ(new ALambdaS860S0100000_29(this, 58));
    }

    @Override // X.C0MBQ
    public final void hide() {
        if (!this.LJIL) {
            return;
        }
        C2312191FVu c2312191FVu = this.LIZLLL;
        Function1<? super Boolean, Unit> function1 = c2312191FVu.LJIIJ;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        BaseTransitionView baseTransitionView = null;
        if (c2312191FVu.LIZIZ) {
            BaseTransitionView baseTransitionView2 = this.LJFF;
            if (baseTransitionView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                baseTransitionView2 = null;
            }
            baseTransitionView2.LIZJ(null);
            return;
        }
        BaseTransitionView baseTransitionView3 = this.LJFF;
        if (baseTransitionView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            baseTransitionView = baseTransitionView3;
        }
        baseTransitionView.LJ();
    }

    public final void onSelectAllEvent(AbstractC568110M9u abstractC568110M9u) {
        this.LJIJJ.onNext(abstractC568110M9u);
    }

    public ViewGroup LJII(ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3764, root, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final InterfaceC1360780lPF<InterfaceC568000M9j> LIZLLL(InterfaceC546960LQl interfaceC546960LQl) {
        if (interfaceC546960LQl == BuiltInMaterialType.ALL) {
            return (InterfaceC1360780lPF) this.LJIIJJI.getValue();
        }
        if (interfaceC546960LQl == BuiltInMaterialType.VIDEO) {
            return (InterfaceC1360780lPF) this.LJIIL.getValue();
        }
        if (interfaceC546960LQl == BuiltInMaterialType.IMAGE) {
            return (InterfaceC1360780lPF) this.LJIILIIL.getValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("XXY");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public final void onDragEvent(IMediaSelectDragCloseView$Event iMediaSelectDragCloseView$Event) {
        if (iMediaSelectDragCloseView$Event == IMediaSelectDragCloseView$Event.PRE_CLOSE) {
            this.LJIILJJIL.onNext(TransitionViewState.PRE_HIDE);
            return;
        }
        if (iMediaSelectDragCloseView$Event != IMediaSelectDragCloseView$Event.CLOSED) {
            return;
        }
        Function1<? super Boolean, Unit> function1 = this.LIZLLL.LJIIJ;
        if (function1 != null) {
            this.LJIILJJIL.onNext(TransitionViewState.PRE_HIDE);
            function1.invoke(Boolean.TRUE);
            this.LJIILJJIL.onNext(TransitionViewState.HIDDEN);
        } else {
            BaseTransitionView baseTransitionView = this.LJFF;
            if (baseTransitionView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                baseTransitionView = null;
            }
            baseTransitionView.LJ();
        }
        this.LJIJ.onNext(C0MBL.LIZ);
    }

    public final void onSelectorEvent(AbstractC2311921FUt abstractC2311921FUt) {
        if (Intrinsics.areEqual(abstractC2311921FUt, C2311941FUv.LIZ)) {
            this.LJIJ.onNext(C0MBH.LIZ);
        } else {
            if (Intrinsics.areEqual(abstractC2311921FUt, C2311931FUu.LIZ)) {
                this.LJIJ.onNext(new C0MBJ() { // from class: X.0MBK
                });
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public C1FU5<InterfaceC568000M9j> LJIIIZ(ViewGroup content) throws Resources.NotFoundException {
        C1FU3 c1fua;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ2 = null;
        InterfaceC568440MBb<C0M99> interfaceC568440MBbLJ = null;
        if (!this.LIZLLL.LJI) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.xqo);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            LifecycleOwner lifecycleOwner = this.LIZIZ;
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t = this.LIZJ;
            if (interfaceC568100M9t != null) {
                interfaceC568420MAzLIZ = interfaceC568100M9t.LIZ();
            } else {
                interfaceC568420MAzLIZ = null;
            }
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t2 = this.LIZJ;
            if (interfaceC568100M9t2 != null) {
                interfaceC568440MBbLJ = interfaceC568100M9t2.LJ();
            }
            boolean zLIZIZ = this.LIZLLL.LJIILJJIL.LIZIZ();
            C2312211FVw c2312211FVw = this.LIZLLL.LJIILJJIL;
            String string = c2312211FVw.LJ;
            if (string == null) {
                string = this.LIZ.getContext().getResources().getString(c2312211FVw.LIZ());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            c1fua = new C1FUA(viewGroup, lifecycleOwner, interfaceC568420MAzLIZ, interfaceC568440MBbLJ, zLIZIZ, string, this.LIZLLL.LJIILJJIL.LJFF);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.zub);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            final ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            final LifecycleOwner lifecycleOwner2 = this.LIZIZ;
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t3 = this.LIZJ;
            if (interfaceC568100M9t3 != null) {
                interfaceC568420MAzLIZ2 = interfaceC568100M9t3.LIZ();
            }
            final boolean zLIZIZ2 = this.LIZLLL.LJIILJJIL.LIZIZ();
            C2312211FVw c2312211FVw2 = this.LIZLLL.LJIILJJIL;
            String string2 = c2312211FVw2.LJ;
            if (string2 == null) {
                string2 = this.LIZ.getContext().getResources().getString(c2312211FVw2.LIZ());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            final InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz = interfaceC568420MAzLIZ2;
            final String str = string2;
            c1fua = new C1FU3<InterfaceC568000M9j>(viewGroup2, lifecycleOwner2, interfaceC568420MAz, zLIZIZ2, str) { // from class: X.1FTm
                @Override // X.C1FU3
                public final TextView LJII(ViewGroup content2) {
                    Intrinsics.checkNotNullParameter(content2, "content");
                    TextView textViewLJII = super.LJII(content2);
                    if (textViewLJII != null) {
                        C0U20.LIZIZ(textViewLJII, true);
                        return textViewLJII;
                    }
                    return null;
                }

                @Override // X.C1FU3
                public final ViewGroup LJIIIZ(ViewGroup root) throws Throwable {
                    Intrinsics.checkNotNullParameter(root, "root");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3769, root, true);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewGroup2, lifecycleOwner2, interfaceC568420MAz, zLIZIZ2, str);
                    Intrinsics.checkNotNullParameter(viewGroup2, "root");
                    Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
                    Intrinsics.checkNotNullParameter(str, "confirmText");
                }
            };
        }
        c1fua.LJ();
        return c1fua;
    }

    public void LJ(Function0<Unit> onViewReady) throws Throwable {
        InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t;
        InterfaceC567940M9d<IFolderItem> interfaceC567940M9dLIZLLL;
        InterfaceC568410MAy interfaceC568410MAyLJFF;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
        ViewGroup viewGroupLIZ;
        final InterfaceC568570MBo interfaceC568570MBoLIZJ;
        Observable<AbstractC568110M9u> observableEmpty;
        int i;
        Intrinsics.checkNotNullParameter(onViewReady, "onViewReady");
        if (this.LJIL) {
            onViewReady.invoke();
            return;
        }
        this.LJIL = true;
        ViewGroup viewGroupLJII = LJII(this.LIZ);
        Intrinsics.checkNotNullParameter(viewGroupLJII, "<set-?>");
        this.LJ = viewGroupLJII;
        ViewGroup content = LIZJ();
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.qnj);
        Function1 aLambdaS934S0100000_50 = this.LIZLLL.LJIILLIIL.LIZ;
        if (aLambdaS934S0100000_50 == null) {
            aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 61);
        }
        BaseTransitionView baseTransitionView = new BaseTransitionView(content, null, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aLambdaS934S0100000_50);
        Observable<TransitionViewState> observableLJII = baseTransitionView.LJII();
        AConsumerS137S0100000_50 aConsumerS137S0100000_50 = new AConsumerS137S0100000_50(this, 19);
        Consumer<? super Throwable> consumer = C567970M9g.LIZ;
        Disposable disposableSubscribe = observableLJII.subscribe(aConsumerS137S0100000_50, consumer);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJIJJLI.add(disposableSubscribe);
        this.LJFF = baseTransitionView;
        ViewGroup content2 = LIZJ();
        Intrinsics.checkNotNullParameter(content2, "content");
        C2312241FVz c2312241FVz = this.LIZLLL.LJIIL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id._0n7_res_0x7f0aad9f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C2312201FVv c2312201FVv = new C2312201FVv((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c2312241FVz.LIZ, c2312241FVz.LIZIZ);
        ViewGroup root = c2312201FVv.LIZ;
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d376a, root, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup content3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        c2312201FVv.LIZLLL = content3;
        if (content3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            content3 = null;
        }
        Intrinsics.checkNotNullParameter(content3, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content3, R.id.zub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        int i2 = c2312201FVv.LIZJ.LIZ;
        if (i2 != 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(i2);
        }
        ViewGroup content4 = c2312201FVv.LIZLLL;
        if (content4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            content4 = null;
        }
        Intrinsics.checkNotNullParameter(content4, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content4, R.id.bex);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            C0U20.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, c2312201FVv.LIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(c2312201FVv, 1041));
        }
        ViewGroup content5 = c2312201FVv.LIZLLL;
        if (content5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            content5 = null;
        }
        Intrinsics.checkNotNullParameter(content5, "content");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content5, R.id.bex);
        if (imageView != null && (i = c2312201FVv.LIZJ.LIZIZ) != 0) {
            imageView.setImageResource(i);
        }
        Observable<T> observableHide = c2312201FVv.LJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        Disposable disposableSubscribe2 = observableHide.subscribe(new AConsumerS100S0100000_13(this, 15), consumer);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.LJIJJLI.add(disposableSubscribe2);
        if (this.LIZLLL.LJII) {
            final LifecycleOwner lifecycleOwner = this.LIZIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id._0n7_res_0x7f0aad9f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t2 = this.LIZJ;
            if (interfaceC568100M9t2 != null) {
                interfaceC568570MBoLIZJ = interfaceC568100M9t2.LIZJ();
            } else {
                interfaceC568570MBoLIZJ = null;
            }
            final Function1<? super C568590MBq, Unit> function1 = this.LIZLLL.LJIIZILJ;
            BaseMediaSelectSelectAllView<InterfaceC568000M9j, IFolderItem> baseMediaSelectSelectAllView = new BaseMediaSelectSelectAllView<InterfaceC568000M9j, IFolderItem>(lifecycleOwner, viewGroup, interfaceC568570MBoLIZJ, function1) { // from class: X.0MBp
                @Override // com.bytedance.creativex.mediaimport.view.internal.main.BaseMediaSelectSelectAllView, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner2, event);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(lifecycleOwner, viewGroup, interfaceC568570MBoLIZJ, function1);
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                    Intrinsics.checkNotNullParameter(viewGroup, "root");
                }
            };
            ViewGroup content6 = baseMediaSelectSelectAllView.c;
            Intrinsics.checkNotNullParameter(content6, "content");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content6, R.id.cnt);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS50S0100000_13(baseMediaSelectSelectAllView, 6));
            baseMediaSelectSelectAllView.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            ViewGroup content7 = baseMediaSelectSelectAllView.c;
            Intrinsics.checkNotNullParameter(content7, "content");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content7, R.id.cnt);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            baseMediaSelectSelectAllView.g = textView;
            baseMediaSelectSelectAllView.LIZ(true);
            InterfaceC568570MBo interfaceC568570MBo = baseMediaSelectSelectAllView.d;
            if (interfaceC568570MBo != null) {
                interfaceC568570MBo.LIZJ().observe(baseMediaSelectSelectAllView.b, new C506190JmQ(new ALambdaS897S0100000_13(baseMediaSelectSelectAllView, (BaseMediaSelectSelectAllView<Object, Object>) 42)));
                interfaceC568570MBo.LIZLLL().observe(baseMediaSelectSelectAllView.b, new C506190JmQ(new ALambdaS897S0100000_13(baseMediaSelectSelectAllView, (BaseMediaSelectSelectAllView<Object, Object>) 43)));
            }
            baseMediaSelectSelectAllView.b.getLifecycle().addObserver(baseMediaSelectSelectAllView);
            InterfaceC568570MBo interfaceC568570MBo2 = baseMediaSelectSelectAllView.d;
            if (interfaceC568570MBo2 == null || (observableEmpty = interfaceC568570MBo2.LIZIZ()) == null) {
                observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            }
            Disposable disposableSubscribe3 = observableEmpty.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS897S0100000_13(this, 44), 16), consumer);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            this.LJIJJLI.add(disposableSubscribe3);
        }
        C2312231FVy c2312231FVy = this.LIZLLL.LJIILL;
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.qo3);
        viewPager.setOffscreenPageLimit(3);
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.qow);
        tabLayout.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(content2.getContext().getResources(), c2312231FVy.LIZ));
        tabLayout.setTabTextColors(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewPager.getContext().getResources(), c2312231FVy.LIZJ), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewPager.getContext().getResources(), c2312231FVy.LIZIZ));
        tabLayout.setOverScrollMode(2);
        C1370320led c1370320led = new C1370320led(viewPager, tabLayout, this, new ALambdaS502S0200000_29(this, (MaterialSelectView) new ALambdaS966S0100000_29(this, 3), (Function2<? super C0M99, ? super Function1<? super Boolean, Unit>, ? extends InterfaceC1360780lPF<InterfaceC568000M9j>>) 3), AFLambdaS410S0000000_50.get$arr$(32), this.LIZLLL.LJIILL.LIZLLL);
        Observable<Pair<C568500MBh<C0M99>, Integer>> observableHide2 = c1370320led.LJIIIIZZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide2, "hide(...)");
        Disposable disposableSubscribe4 = observableHide2.subscribe(new AConsumerS100S0100000_13(this, 13), consumer);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
        this.LJIJJLI.add(disposableSubscribe4);
        this.LJI = c1370320led;
        boolean z = this.LIZLLL.LJ;
        ViewPager viewPager2 = c1370320led.LIZ;
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.qnj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        C1375710lnK c1375710lnK = new C1375710lnK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, viewPager2, z);
        if (z) {
            ViewPagerBottomSheetBehavior<View> viewPagerBottomSheetBehavior = c1375710lnK.LIZ;
            if (viewPagerBottomSheetBehavior != null) {
                viewPagerBottomSheetBehavior.setState(5);
            }
            Observable<IMediaSelectDragCloseView$Event> observableHide3 = c1375710lnK.LIZIZ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide3, "hide(...)");
            Disposable disposableSubscribe5 = observableHide3.subscribe(new AConsumerS116S0100000_29(this, 18), consumer);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe5, "subscribe(...)");
            this.LJIJJLI.add(disposableSubscribe5);
        }
        this.LJII = c1375710lnK;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.zub);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.jbg);
        Intrinsics.checkNotNull(viewGroup2);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        C2312191FVu c2312191FVu = this.LIZLLL;
        C1359940lNt c1359940lNt = new C1359940lNt(viewGroup2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, c2312191FVu.LIZJ, c2312191FVu.LJIILIIL.LIZ);
        c1359940lNt.LIZ();
        Observable<Boolean> observableHide4 = c1359940lNt.LJIIIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide4, "hide(...)");
        observableHide4.subscribe(new AConsumerS100S0100000_13(this, 12), consumer);
        Observable<Boolean> observableHide5 = c1359940lNt.LJIIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide5, "hide(...)");
        observableHide5.subscribe(new AConsumerS137S0100000_50(this, 17), consumer);
        this.LJIIIIZZ = c1359940lNt;
        C2312191FVu c2312191FVu2 = this.LIZLLL;
        if (c2312191FVu2.LJIIIIZZ || c2312191FVu2.LJI) {
            C1FU5<InterfaceC568000M9j> c1fu5LJIIIZ = LJIIIZ(content2);
            Disposable disposableSubscribe6 = c1fu5LJIIIZ.LIZIZ().subscribe(new AConsumerS137S0100000_50(this, 18), consumer);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe6, "subscribe(...)");
            this.LJIJJLI.add(disposableSubscribe6);
            this.LJIIJ = c1fu5LJIIIZ;
        }
        C2312191FVu c2312191FVu3 = this.LIZLLL;
        if (c2312191FVu3.LJIIIIZZ && c2312191FVu3.LJIIIZ) {
            C1FU5<InterfaceC568000M9j> c1fu5 = this.LJIIJ;
            if (c1fu5 != null && (viewGroupLIZ = c1fu5.LIZ()) != null) {
                content2 = viewGroupLIZ;
            }
            Context context = content2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LifecycleOwner lifecycleOwner2 = this.LIZIZ;
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t3 = this.LIZJ;
            if (interfaceC568100M9t3 != null) {
                interfaceC568420MAzLIZ = interfaceC568100M9t3.LIZ();
            } else {
                interfaceC568420MAzLIZ = null;
            }
            C2311981FUz c2311981FUz = new C2311981FUz(context, lifecycleOwner2, interfaceC568420MAzLIZ, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.xqk), false, this.LIZLLL.LJIILJJIL.LJI);
            c2311981FUz.LJII();
            Observable observableHide6 = c2311981FUz.LJIIL.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide6, "hide(...)");
            Disposable disposableSubscribe7 = observableHide6.subscribe(new AConsumerS100S0100000_13(this, 14), consumer);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe7, "subscribe(...)");
            this.LJIJJLI.add(disposableSubscribe7);
            Observable<AbstractC1758160vkB> observableHide7 = c2311981FUz.LJIILIIL.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide7, "hide(...)");
            Disposable disposableSubscribe8 = observableHide7.subscribe(new AConsumerS116S0100000_29(this, 19), consumer);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe8, "subscribe(...)");
            this.LJIJJLI.add(disposableSubscribe8);
            this.LJIIIZ = c2311981FUz;
        }
        onViewReady.invoke();
        LifecycleOwner lifecycleOwner3 = this.LIZIZ;
        InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t4 = this.LIZJ;
        if (interfaceC568100M9t4 != null && (interfaceC568410MAyLJFF = interfaceC568100M9t4.LJFF()) != null) {
            interfaceC568410MAyLJFF.getCategory().observe(lifecycleOwner3, new AObjectS151S0100000_13(this, 9));
        }
        InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t5 = this.LIZJ;
        if (interfaceC568100M9t5 != null && (interfaceC567940M9dLIZLLL = interfaceC568100M9t5.LIZLLL()) != null) {
            interfaceC567940M9dLIZLLL.FT0().observe(lifecycleOwner3, new AObjectS166S0100000_29(this, 26));
        }
        if (!this.LIZLLL.LJFF && (interfaceC568100M9t = this.LIZJ) != null) {
            interfaceC568100M9t.LJLIL();
        }
    }

    @Override // X.C0MBQ
    public final View LIZIZ(InterfaceC546960LQl interfaceC546960LQl, int i) {
        if (interfaceC546960LQl == null) {
            C2311981FUz c2311981FUz = this.LJIIIZ;
            if (c2311981FUz != null) {
                return c2311981FUz.LIZJ(i);
            }
            return null;
        }
        return LIZLLL(interfaceC546960LQl).LIZJ(i);
    }

    public final InterfaceC1360780lPF LJFF(ViewGroup viewGroup, BuiltInMaterialType builtInMaterialType) {
        InterfaceC1360780lPF interfaceC1360780lPFLJIIIIZZ = LJIIIIZZ(viewGroup, builtInMaterialType);
        Disposable disposableSubscribe = interfaceC1360780lPFLJIIIIZZ.LIZIZ().subscribe(new AConsumerS280S0200000_29(this, builtInMaterialType, 0), C567970M9g.LIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJIJJLI.add(disposableSubscribe);
        return interfaceC1360780lPFLJIIIIZZ;
    }

    public final void onListItemClickEvent(AbstractC2312141FVp<InterfaceC568000M9j> abstractC2312141FVp, InterfaceC546960LQl interfaceC546960LQl) {
        if (abstractC2312141FVp instanceof C2312121FVn) {
            C2312121FVn c2312121FVn = (C2312121FVn) abstractC2312141FVp;
            this.LJIJ.onNext(new C0MBM((InterfaceC568000M9j) c2312121FVn.LIZ, c2312121FVn.LIZIZ, c2312121FVn.LIZJ, interfaceC546960LQl));
            return;
        }
        if (!(abstractC2312141FVp instanceof C2312131FVo)) {
            return;
        }
        C2312131FVo c2312131FVo = (C2312131FVo) abstractC2312141FVp;
        this.LJIJ.onNext(new C0MBA((InterfaceC568000M9j) c2312131FVo.LIZ, c2312131FVo.LIZIZ, c2312131FVo.LIZJ, interfaceC546960LQl));
    }

    public InterfaceC1360780lPF LJIIIIZZ(ViewGroup content, final BuiltInMaterialType categoryType) {
        Function1<? super C1FVW<InterfaceC568000M9j>, Unit> function1Invoke;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ;
        InterfaceC567960M9f<InterfaceC568000M9j> interfaceC567960M9fLIZIZ;
        final InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ2;
        final InterfaceC567960M9f<InterfaceC568000M9j> interfaceC567960M9fLIZIZ2;
        final InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAzLIZ3;
        final InterfaceC567960M9f<InterfaceC568000M9j> interfaceC567960M9fLIZIZ3;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        Function1<? super InterfaceC546960LQl, ? extends Function1<? super C1FVW<InterfaceC568000M9j>, Unit>> function1 = this.LIZLLL.LJIIJJI;
        InterfaceC568440MBb<C0M99> interfaceC568440MBbLJ = null;
        if (function1 != null) {
            function1Invoke = function1.invoke(categoryType);
        } else {
            function1Invoke = null;
        }
        C2312211FVw c2312211FVw = this.LIZLLL.LJIILJJIL;
        if (c2312211FVw.LIZIZ) {
            final Context context = content.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final LifecycleOwner lifecycleOwner = this.LIZIZ;
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t = this.LIZJ;
            if (interfaceC568100M9t != null) {
                interfaceC568420MAzLIZ3 = interfaceC568100M9t.LIZ();
            } else {
                interfaceC568420MAzLIZ3 = null;
            }
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t2 = this.LIZJ;
            if (interfaceC568100M9t2 != null) {
                interfaceC567960M9fLIZIZ3 = interfaceC568100M9t2.LIZIZ(categoryType);
            } else {
                interfaceC567960M9fLIZIZ3 = null;
            }
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t3 = this.LIZJ;
            if (interfaceC568100M9t3 != null) {
                interfaceC568440MBbLJ = interfaceC568100M9t3.LJ();
            }
            final InterfaceC568440MBb<C0M99> interfaceC568440MBb = interfaceC568440MBbLJ;
            final Function1<? super C1FVW<InterfaceC568000M9j>, Unit> function12 = function1Invoke;
            return new C1FVQ(context, lifecycleOwner, categoryType, interfaceC568420MAzLIZ3, interfaceC567960M9fLIZIZ3, interfaceC568440MBb, function12) { // from class: X.1FVO
                @Override // X.C1FVQ, com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView
                public final MediaSelectViewHolder LJIJI(ViewGroup parent, int i, Function3 contentClickListener, Function3 selectorClickListener) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(contentClickListener, "contentClickListener");
                    Intrinsics.checkNotNullParameter(selectorClickListener, "selectorClickListener");
                    MediaSelectViewHolder mediaSelectViewHolderLJIJI = super.LJIJI(parent, i, contentClickListener, selectorClickListener);
                    C1FV7 c1fv7 = (C1FV7) mediaSelectViewHolderLJIJI.g.getValue();
                    if (c1fv7 != null) {
                        c1fv7.LIZJ(AFLambdaS410S0000000_50.get$arr$(33));
                        View itemView = mediaSelectViewHolderLJIJI.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c1fv7.LIZIZ(new ViewHolderSelectedHandler.Duplicated(itemView));
                    }
                    return mediaSelectViewHolderLJIJI;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, lifecycleOwner, categoryType, interfaceC568420MAzLIZ3, interfaceC567960M9fLIZIZ3, interfaceC568440MBb, null, false, function12);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycle");
                    Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                }
            };
        }
        if (c2312211FVw.LIZ) {
            final Context context2 = content.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final LifecycleOwner lifecycleOwner2 = this.LIZIZ;
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t4 = this.LIZJ;
            if (interfaceC568100M9t4 != null) {
                interfaceC568420MAzLIZ2 = interfaceC568100M9t4.LIZ();
            } else {
                interfaceC568420MAzLIZ2 = null;
            }
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t5 = this.LIZJ;
            if (interfaceC568100M9t5 != null) {
                interfaceC567960M9fLIZIZ2 = interfaceC568100M9t5.LIZIZ(categoryType);
            } else {
                interfaceC567960M9fLIZIZ2 = null;
            }
            InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t6 = this.LIZJ;
            if (interfaceC568100M9t6 != null) {
                interfaceC568440MBbLJ = interfaceC568100M9t6.LJ();
            }
            final InterfaceC568440MBb<C0M99> interfaceC568440MBb2 = interfaceC568440MBbLJ;
            final Function1<? super C1FVW<InterfaceC568000M9j>, Unit> function13 = function1Invoke;
            return new C1FVQ(context2, lifecycleOwner2, categoryType, interfaceC568420MAzLIZ2, interfaceC567960M9fLIZIZ2, interfaceC568440MBb2, function13) { // from class: X.1FVP
                @Override // X.C1FVQ, com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView
                public final MediaSelectViewHolder LJIJI(ViewGroup parent, int i, Function3 contentClickListener, Function3 selectorClickListener) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(contentClickListener, "contentClickListener");
                    Intrinsics.checkNotNullParameter(selectorClickListener, "selectorClickListener");
                    MediaSelectViewHolder mediaSelectViewHolderLJIJI = super.LJIJI(parent, i, contentClickListener, selectorClickListener);
                    C1FV7 c1fv7 = (C1FV7) mediaSelectViewHolderLJIJI.g.getValue();
                    if (c1fv7 != null) {
                        c1fv7.LIZJ(AFLambdaS410S0000000_50.get$arr$(34));
                        View itemView = mediaSelectViewHolderLJIJI.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c1fv7.LIZIZ(new C1FVL(itemView) { // from class: X.1Ceh
                            @Override // com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler
                            public final void LJFF() {
                                super.LJFF();
                                LIZLLL().setText("");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(itemView);
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                            }

                            @Override // com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler
                            public final void LJ(int i2) {
                                LIZLLL().setBackgroundResource(R.drawable.__res_0x7f085f15);
                                if (i2 >= 0) {
                                    LIZLLL().setText(String.valueOf(i2 + 1));
                                }
                            }
                        });
                    }
                    return mediaSelectViewHolderLJIJI;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2, lifecycleOwner2, categoryType, interfaceC568420MAzLIZ2, interfaceC567960M9fLIZIZ2, interfaceC568440MBb2, null, false, function13);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycle");
                    Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                }
            };
        }
        Context context3 = content.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        LifecycleOwner lifecycleOwner3 = this.LIZIZ;
        InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t7 = this.LIZJ;
        if (interfaceC568100M9t7 != null) {
            interfaceC568420MAzLIZ = interfaceC568100M9t7.LIZ();
        } else {
            interfaceC568420MAzLIZ = null;
        }
        InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t8 = this.LIZJ;
        if (interfaceC568100M9t8 != null) {
            interfaceC567960M9fLIZIZ = interfaceC568100M9t8.LIZIZ(categoryType);
        } else {
            interfaceC567960M9fLIZIZ = null;
        }
        InterfaceC568100M9t<InterfaceC568000M9j, IFolderItem> interfaceC568100M9t9 = this.LIZJ;
        if (interfaceC568100M9t9 != null) {
            interfaceC568440MBbLJ = interfaceC568100M9t9.LJ();
        }
        return new C1FVQ(context3, lifecycleOwner3, categoryType, interfaceC568420MAzLIZ, interfaceC567960M9fLIZIZ, interfaceC568440MBbLJ, null, false, function1Invoke);
    }

    public MaterialSelectView(ViewGroup root, LifecycleOwner lifecycleOwner, C568050M9o c568050M9o, Function1 function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = root;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = c568050M9o;
        C2312191FVu c2312191FVu = new C2312191FVu(null);
        this.LIZLLL = c2312191FVu;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 83));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 84));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 82));
        function1.invoke(c2312191FVu);
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIILJJIL = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIILL = publishSubjectCreate2;
        PublishSubject publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIILLIIL = publishSubjectCreate3;
        PublishSubject publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIIZILJ = publishSubjectCreate4;
        PublishSubject publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        this.LJIJ = publishSubjectCreate5;
        PublishSubject publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        this.LJIJI = publishSubjectCreate6;
        PublishSubject publishSubjectCreate7 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate7, "create(...)");
        this.LJIJJ = publishSubjectCreate7;
        this.LJIJJLI = new CompositeDisposable();
    }
}
