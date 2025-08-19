package com.ss.android.ugc.aweme.tools.infini.tag;

import X.C0R1K;
import X.C1G45;
import X.C1G4F;
import X.C1G4K;
import X.C2318551FiU;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C736840SoZ;
import X.C740200Stz;
import X.C741760SwV;
import X.C741770SwW;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.OneShotPreDrawListener;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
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
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CustomTagLengthLimit;
import com.ss.android.ugc.aweme.setting.TagMaxCountForImage;
import com.ss.android.ugc.aweme.setting.TagMaxCountForPerImage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.interact.animator.InteractStickerAnimatorHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.view.style.StyleEditText;
import com.ss.android.ugc.tools.view.style.StyleLinearLayout;
import com.ss.ugc.aweme.CustomTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashMap;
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
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS19S2200000_16;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class InfiniTagPanelScene extends UIScene<C740200Stz, C741760SwV> implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public C1G45 b;
    public ViewGroup c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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

    public final C741770SwW LLJJIJIIJIL() {
        return (C741770SwW) this.j.getValue();
    }

    public final InteractStickerAnimatorHelper LLJJIJIL() {
        return (InteractStickerAnimatorHelper) this.g.getValue();
    }

    public final EditStickerAdaptApi LLJJJIL() {
        return (EditStickerAdaptApi) this.e.getValue(this, k[1]);
    }

    public final InfiniWindowsPreviewApi LLJJL() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, k[0]);
    }

    public final C741770SwW LLJLIL() {
        return (C741770SwW) this.h.getValue();
    }

    public final C1G45 LLJLLIL() {
        C1G45 c1g45 = this.b;
        if (c1g45 != null) {
            return c1g45;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tagStickerPanel");
        return null;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniTagPanelScene.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniTagPanelScene.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniTagPanelScene.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final TagInteractionStickerStruct LLJJJ() {
        TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
        tagInteractionStickerStruct.customTag = new CustomTagInteractionStickerStruct((String) this.i.getValue());
        tagInteractionStickerStruct.title = (String) this.i.getValue();
        tagInteractionStickerStruct.orientation = 0;
        tagInteractionStickerStruct.type = 1;
        return tagInteractionStickerStruct;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public InfiniTagPanelScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 820));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 822));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 821));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 819));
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

    /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelScene$onCreateView$3] */
    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        StyleLinearLayout styleLinearLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (getUiStates().getState().LIZJ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e1d, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.y32);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            final ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.c = viewGroup2;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerContainer");
                viewGroup2 = null;
            }
            OneShotPreDrawListener.add(viewGroup2, new Runnable() { // from class: X.0SwT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewGroup2;
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    this.LLJJIJIL().LJIIIIZZ(view.getWidth(), view.getHeight(), iArr[0], iArr[1]);
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIL = this.LLJJIJIL();
                    C739520Sst c739520Sst = new C739520Sst(0.0f, 0.25f, 0.0f, 0.0f, 29);
                    interactStickerAnimatorHelperLLJJIJIL.getClass();
                    interactStickerAnimatorHelperLLJJIJIL.LIZLLL = c739520Sst;
                }
            });
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e1c, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        }
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d2u);
        if (CreationReviewerExtKt.LLLZ((CreationData) this.f.getValue(this, k[2])) && (styleLinearLayout = (StyleLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.luk)) != null) {
            styleLinearLayout.LIZ(AFLambdaS371S0000000_16.get$arr$(473));
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        Intrinsics.checkNotNull(viewGroup3);
        this.b = new C1G45(activityRequireActivity, viewGroup3, getUiStates().getState().LIZJ, new C1G4F() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelScene.onCreateView.3
            @Override // X.C1G4F
            public final InfiniTagPanelScene getLifecycleOwner() {
                return InfiniTagPanelScene.this;
            }

            @Override // X.C1G4F
            public final InfiniPackData LJ() {
                return InfiniTagPanelScene.this.LLJJL().r5().getData();
            }

            @Override // X.C1G4F
            public final void LJI() {
                InfiniTagPanelScene.this.getUiActions().LIZ.invoke();
            }

            @Override // X.C1G4F
            public final void LJIIJ() {
                InfiniTagPanelScene.this.getUiActions().LIZ.invoke();
            }

            @Override // X.C1G4F
            public final CreationData getCreationData() {
                InfiniTagPanelScene infiniTagPanelScene = InfiniTagPanelScene.this;
                return (CreationData) infiniTagPanelScene.f.getValue(infiniTagPanelScene, InfiniTagPanelScene.k[2]);
            }

            @Override // X.C1G4F
            public final String LIZIZ() {
                return InfiniTagPanelScene.this.getUiActions().LIZJ.invoke();
            }

            @Override // X.C1G4F
            public final HashMap<String, C2318551FiU> LIZJ() {
                return InfiniTagPanelScene.this.getUiActions().LIZLLL.invoke();
            }

            @Override // X.C1G4F
            public final int LJJJJLI() {
                return InfiniTagPanelScene.this.LLJJL().Ae().LJJIJLIJ().indexOf(InfiniTagPanelScene.this.LLJJL().r5());
            }

            @Override // X.C1G4F
            public final void LIZLLL() {
                Activity activity = InfiniTagPanelScene.this.getActivity();
                if (activity != null) {
                    Object systemService = activity.getSystemService("input_method");
                    Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
                    if (systemService instanceof InputMethodManager) {
                        ((InputMethodManager) systemService).hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getWindowToken(), 0);
                    }
                }
            }

            @Override // X.C1G4F
            public final boolean LJFF() {
                int i;
                int i2;
                InterfaceC733950Sju interfaceC733950SjuXw0;
                List<BaseSticker> listLJLLI;
                List<InterfaceC733950Sju> listAM;
                int i3;
                InterfaceC732660Shp editStickerServiceApi = InfiniTagPanelScene.this.LLJJJIL().hf0().getEditStickerServiceApi();
                if (editStickerServiceApi != null && (listAM = editStickerServiceApi.AM()) != null) {
                    Iterator<T> it = listAM.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        List<BaseSticker> listLJLLI2 = ((InterfaceC733950Sju) it.next()).LJLLI();
                        if ((listLJLLI2 instanceof Collection) && listLJLLI2.isEmpty()) {
                            i3 = 0;
                        } else {
                            Iterator<T> it2 = listLJLLI2.iterator();
                            i3 = 0;
                            while (it2.hasNext()) {
                                if ((it2.next() instanceof C736840SoZ) && (i3 = i3 + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        i += i3;
                    }
                } else {
                    i = 0;
                }
                if (i >= TagMaxCountForImage.get()) {
                    return false;
                }
                InterfaceC732660Shp editStickerServiceApi2 = InfiniTagPanelScene.this.LLJJJIL().hf0().getEditStickerServiceApi();
                if (editStickerServiceApi2 == null || (interfaceC733950SjuXw0 = editStickerServiceApi2.Xw0()) == null || (listLJLLI = interfaceC733950SjuXw0.LJLLI()) == null || ((listLJLLI instanceof Collection) && listLJLLI.isEmpty())) {
                    i2 = 0;
                } else {
                    Iterator<T> it3 = listLJLLI.iterator();
                    i2 = 0;
                    while (it3.hasNext()) {
                        if ((it3.next() instanceof C736840SoZ) && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (i2 >= TagMaxCountForPerImage.get()) {
                    return false;
                }
                return true;
            }

            @Override // X.C1G4F
            public final void LJII(String tagType) {
                Intrinsics.checkNotNullParameter(tagType, "tagType");
                InfiniTagPanelScene infiniTagPanelScene = InfiniTagPanelScene.this;
                CreationData creationData = (CreationData) infiniTagPanelScene.f.getValue(infiniTagPanelScene, InfiniTagPanelScene.k[2]);
                Integer numValueOf = Integer.valueOf(LJJJJLI());
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                CreativeMonitorExperiment.LJII("change_tag_tab", new ALambdaS98S1200000_16(creationData, numValueOf, tagType, 35));
            }

            @Override // X.C1G4F
            public final void LJIIIZ(String tagType) {
                Intrinsics.checkNotNullParameter(tagType, "tagType");
                CreationData creationData = getCreationData();
                Integer numValueOf = Integer.valueOf(LJJJJLI());
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                CreativeMonitorExperiment.LJII("add_tag_option", new ALambdaS19S2200000_16(tagType, "close", creationData, numValueOf, 7));
            }

            @Override // X.C1G4F
            public final void LJIIL(TagInteractionStickerStruct struct) {
                Intrinsics.checkNotNullParameter(struct, "struct");
                if (InfiniTagPanelScene.this.getUiStates().getState().LIZJ) {
                    InfiniTagPanelScene.this.LLJLIL().LIZJ(new ALambdaS490S0200000_17(struct, InfiniTagPanelScene.this, 383));
                } else {
                    InfiniTagPanelScene.this.getUiActions().LIZIZ.invoke(struct);
                }
            }

            @Override // X.C1G4F
            public final void LJIILIIL(String tagType) {
                Intrinsics.checkNotNullParameter(tagType, "tagType");
                CreationData creationData = getCreationData();
                Integer numValueOf = Integer.valueOf(LJJJJLI());
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                CreativeMonitorExperiment.LJII("add_tag_option", new ALambdaS19S2200000_16(tagType, "add", creationData, numValueOf, 7));
            }

            @Override // X.C1G4F
            public final void onTextChange(String str) {
                if (str == null || str.length() == 0) {
                    str = (String) InfiniTagPanelScene.this.i.getValue();
                }
                InfiniTagPanelScene.this.LLJLIL().LIZJ(new ALambdaS142S1100000_17(InfiniTagPanelScene.this, str, 57));
            }

            @Override // X.C1G4F
            public final void LJIIIIZZ(String str, boolean z) {
                String str2;
                if (z) {
                    str2 = "tag_history";
                } else {
                    str2 = "tag_custom";
                }
                if (LJFF()) {
                    C1G4K.LIZJ("custom", str2, getCreationData(), Integer.valueOf(LJJJJLI()), str, LIZIZ(), null, -1, null);
                }
            }

            @Override // X.C1G4F
            public final void LJIIJJI(StyleEditText tagCustomSearch, String keyword) {
                Intrinsics.checkNotNullParameter(tagCustomSearch, "tagCustomSearch");
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                InfiniTagPanelScene infiniTagPanelScene = InfiniTagPanelScene.this;
                infiniTagPanelScene.getClass();
                int iMin = Math.min(CustomTagLengthLimit.get(), keyword.length());
                String strSubstring = keyword.substring(0, iMin);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                tagCustomSearch.setText(strSubstring);
                tagCustomSearch.setSelection(iMin);
                tagCustomSearch.requestFocus();
                Activity activity = infiniTagPanelScene.getActivity();
                if (activity != null) {
                    Object systemService = activity.getSystemService("input_method");
                    Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
                    if (systemService instanceof InputMethodManager) {
                        ((InputMethodManager) systemService).showSoftInput(tagCustomSearch, 1);
                    }
                }
            }
        });
        return viewGroup;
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
