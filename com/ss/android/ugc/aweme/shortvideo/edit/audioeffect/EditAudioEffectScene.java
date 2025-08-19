package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.C0GR3;
import X.C0GU1;
import X.C0GX3;
import X.C0R1K;
import X.C0RVH;
import X.C0S1H;
import X.C0SJT;
import X.C0SJV;
import X.C0SJZ;
import X.C0SK0;
import X.C0SK6;
import X.C0SK7;
import X.C0SK9;
import X.C0SKB;
import X.C1395270mIs;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C696830REw;
import X.C701050RVc;
import X.C723400SJb;
import X.C723420SJd;
import X.C723430SJe;
import X.C723560SJr;
import X.C723570SJs;
import X.InterfaceC680210QfQ;
import X.InterfaceC699510RPe;
import X.InterfaceC716520Rwt;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS2S1220000_17;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class EditAudioEffectScene extends Scene implements BaseJediView, C0SK0, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] F;
    public FrameLayout A;
    public final C680150QfK B;
    public final Lazy C;
    public final Lazy D;
    public final Keva E;
    public final ObjectContainer a;
    public View b;
    public View c;
    public View d;
    public ViewPager e;
    public TabLayout f;
    public StyleImageView g;
    public DefaultViewTransition h;
    public C723570SJs i;
    public C723430SJe j;
    public C723560SJr k;
    public C0S1H l;

    /* renamed from: m, reason: collision with root package name */
    public List<? extends Effect> f12413m;
    public List<? extends Effect> n;
    public View o;
    public CheckableImageView p;
    public TextView q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12414t;
    public long u;
    public DmtStatusView v;
    public DmtTextView w;
    public TextView x;
    public C0GX3 y;
    public final C0SJT z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final VideoPublishEditModel LLJJL() {
        return (VideoPublishEditModel) this.B.getValue(this, F[0]);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditAudioEffectScene.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        F = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        C0SK6.LIZ().getClass();
        C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
        if (c0gu1LIZIZ != null) {
            c0gu1LIZIZ.destroy();
        }
        AudioEffectManager.LIZIZ = null;
    }

    public final void LLJJIJIIJIL() {
        this.u = System.currentTimeMillis();
        DmtStatusView dmtStatusView = this.v;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtTextView dmtTextView = this.w;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.v;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        C0SK9 c0sk9 = new C0SK9() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene$buildCategoryEffectList$1
            @Override // X.C0SK9
            public final void LIZIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS848S0100000_17(this.LIZ, 176));
            }

            @Override // X.C0SK9
            public final void LIZ(List<? extends EffectCategoryResponse> list, List<? extends Effect> list2) {
                if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS291S0300000_17(this.LIZ, (EditAudioEffectScene) list2, (List<? extends Effect>) list, (List<? extends EffectCategoryResponse>) 1));
                } else {
                    LIZIZ("catagory is empty");
                }
            }
        };
        audioEffectManagerLIZ.getClass();
        C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
        if (c0gu1LIZIZ != null) {
            c0gu1LIZIZ.LJJJIL(new C0SK7(c0sk9), "voicechanger", false, false);
        }
    }

    public final void LLJJJ() {
        C0SJZ c0sjz;
        C723400SJb c723400SJb;
        ViewPager viewPager = this.e;
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        C723420SJd c723420SJd = (C723420SJd) adapter;
        if (c723420SJd != null && (c0sjz = c723420SJd.j) != null && (c723400SJb = c0sjz.k) != null) {
            c723400SJb.LLLLLIL();
            c723400SJb.LLLLLJLJLL(-1);
            c723400SJb.g.LLZLLLL();
            c723400SJb.n = -1;
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void initData() {
        if (this.j == null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            C723430SJe c723430SJe = new C723430SJe((AppCompatActivity) activity, this.l, LLJJL(), LLJJL().veAudioEffectParam);
            this.j = c723430SJe;
            c723430SJe.j = this;
        }
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        C0SJV c0sjv = new C0SJV(this);
        audioEffectManagerLIZ.getClass();
        AudioEffectManager.LIZIZ(c0sjv);
        LLJJIJIIJIL();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        C0RVH c0rvh;
        super.onDestroy();
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        C0SK6.LIZ().getClass();
        AudioEffectManager.LIZJ.getValue().LIZ.trimToSize(1);
        C723560SJr c723560SJr = this.k;
        if (c723560SJr != null && (c0rvh = c723560SJr.LIZJ) != null) {
            c0rvh.hide(true);
        }
    }

    public final void hide() {
        C0SJZ c0sjz;
        C723400SJb c723400SJb;
        JediViewModel jediViewModel = (JediViewModel) this.C.getValue();
        jediViewModel.getClass();
        jediViewModel.setStateImmediate(AFLambdaS373S0000000_17.get$arr$(35));
        C723430SJe c723430SJe = this.j;
        if (c723430SJe != null) {
            c723430SJe.LLLLL();
        }
        ViewPager viewPager = this.e;
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        C723420SJd c723420SJd = (C723420SJd) adapter;
        if (c723420SJd != null && (c0sjz = c723420SJd.j) != null && (c723400SJb = c0sjz.k) != null) {
            c723400SJb.LLLLLIL();
        }
        C0GX3 c0gx3 = this.y;
        if (c0gx3 != null) {
            c0gx3.LJJIJIIJIL(this.z);
        }
        DefaultViewTransition defaultViewTransition = this.h;
        if (defaultViewTransition != null) {
            defaultViewTransition.endTransition(new C696830REw() { // from class: X.0SJq
                @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZ() {
                    AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) this.LIZ.getParentScene();
                    if (abstractC2274651Dts != null) {
                        abstractC2274651Dts.hide(this.LIZ);
                    }
                }
            });
        }
        C2268221DjV.LIZ().getPublishService().LJIILIIL(getActivity(), LLJJL(), this.l);
    }

    @Override // X.C0SK0
    public final void LLJJIII(Effect effect) {
        C723560SJr c723560SJr = this.k;
        if (c723560SJr != null) {
            c723560SJr.LIZ(effect);
        }
    }

    public final boolean LLJLIL(String str) {
        List<? extends Effect> list = this.n;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Effect) it.next()).getEffectId(), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0SJT] */
    public EditAudioEffectScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.r = "first_landing";
        this.s = "";
        this.f12414t = true;
        this.z = new C0GR3() { // from class: X.0SJT
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.hide();
                    return true;
                }
                return false;
            }
        };
        this.B = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditAudioEffectViewModel.class);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 14));
        this.D = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("voice_conversion_last_effect", 1);
    }

    public final void LLJJJIL(List<? extends Effect> list) {
        ArrayList arrayList;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            List<? extends Effect> list2 = this.n;
            if (list2 != null) {
                for (Effect effect : list2) {
                    if (LLJJIJIL(effect.getEffectId(), list)) {
                        arrayList2.add(effect.getEffectId());
                    }
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                List<? extends Effect> list3 = this.n;
                if (list3 != null) {
                    arrayList = new ArrayList();
                    int i = 0;
                    for (Object obj : list3) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (!Intrinsics.areEqual(((Effect) obj).getEffectId(), next)) {
                            arrayList.add(obj);
                        }
                        i = i2;
                    }
                } else {
                    arrayList = null;
                }
                this.n = arrayList;
            }
        }
    }

    public final void LLJLLL(String str) {
        if (str == null) {
            return;
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (LLJLIL(str)) {
            View view2 = this.o;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) UIUtils.dip2Px(contextRequireSceneContext, 90.0f);
            CheckableImageView checkableImageView = this.p;
            if (checkableImageView != null) {
                checkableImageView.setImageResource(R.drawable.__res_0x7f082622);
            }
            TextView textView = this.q;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f1185f3);
                return;
            }
            return;
        }
        View view3 = this.o;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        Context contextRequireSceneContext2 = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) UIUtils.dip2Px(contextRequireSceneContext2, 76.0f);
        CheckableImageView checkableImageView2 = this.p;
        if (checkableImageView2 != null) {
            checkableImageView2.setImageResource(R.drawable.__res_0x7f082623);
        }
        TextView textView2 = this.q;
        if (textView2 == null) {
            return;
        }
        textView2.setText(R.string.__res_0x7f1185ee);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0SJs] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() instanceof C0GX3) {
            ComponentCallbacks2 activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            this.y = (C0GX3) activity;
        } else {
            InterfaceC699510RPe uiService = C2268221DjV.LIZ().getUiService();
            Activity activity2 = getActivity();
            uiService.getClass();
            this.y = C701050RVc.LIZ(activity2);
        }
        VideoPublishEditModel videoPublishEditModelLLJJL = LLJJL();
        if (videoPublishEditModelLLJJL != null) {
            videoPublishEditModelLLJJL.isFastImport();
        }
        this.i = new C0SKB() { // from class: X.0SJs
            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                EditAudioEffectScene editAudioEffectScene = this.LIZ;
                editAudioEffectScene.getClass();
                ((InterfaceC716520Rwt) editAudioEffectScene.D.getValue()).tc(true, false, true);
            }
        };
        selectNonNullSubscribe((JediViewModel) this.C.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene.onActivityCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditAudioEffectState) obj).getClearAudioEffect();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 35));
    }

    public final boolean LLJJIJIL(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Effect) it.next()).getEffectId(), str)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dba, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.A = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            return null;
        }
        return frameLayout;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    public final void LLJLLIL(String str, boolean z, boolean z2, List list) {
        this.f12414t = false;
        C1395270mIs.LIZJ(0L, new ALambdaS2S1220000_17(z, (boolean) this, (EditAudioEffectScene) z2, (boolean) list, (List<? extends EffectCategoryResponse>) str, (String) 0));
        C1395270mIs.LIZJ(0L, new ALambdaS848S0100000_17(this, 177));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
