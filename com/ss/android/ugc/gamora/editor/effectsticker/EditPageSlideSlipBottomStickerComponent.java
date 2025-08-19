package com.ss.android.ugc.gamora.editor.effectsticker;

import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GX3;
import X.C0GZQ;
import X.C0R7N;
import X.C0RVB;
import X.C0S1H;
import X.C0TR2;
import X.C0TRM;
import X.C0U8T;
import X.C0U8Y;
import X.C0U98;
import X.C0UCM;
import X.C1098190eZi;
import X.C1340020krl;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2301961Ewp;
import X.C2312821FYf;
import X.C406090FpM;
import X.C406140FpR;
import X.C408280Fst;
import X.C413310G2k;
import X.C679090Qdc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C700650RTo;
import X.C713260Rrd;
import X.C713290Rrg;
import X.C715310Ruw;
import X.C771660U8r;
import X.InterfaceC1386040m3z;
import X.InterfaceC1826950xX8;
import X.InterfaceC2312851FYi;
import X.InterfaceC383470Ety;
import X.InterfaceC413960G4x;
import X.InterfaceC680210QfQ;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC700170RRs;
import X.InterfaceC716520Rwt;
import X.InterfaceC726790SWc;
import X.InterfaceC730710Seg;
import X.InterfaceC771570U8i;
import Y.AObjectS288S0100000_18;
import Y.AObjectS352S0200000_18;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editframe.OptimizeEditFrameByLazyEffectPanel;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.handler.PrivacyNoticeStickerHandler;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.mob.StickerTryFinishMobHandler;
import com.ss.android.ugc.aweme.sticker.mob.StickerTryMobHandler;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.utils.ToolsStickerLocalCache;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageEffectUseAIRecommendConfig;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.NlEImageSessionHelper;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class EditPageSlideSlipBottomStickerComponent extends LogicComponent<EditSlideSlipBottomStickerApi> implements EditSlideSlipBottomStickerApi, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] V0;
    public final MutableLiveData<Boolean> A;
    public boolean B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final C680160QfL G;
    public final C680160QfL H;
    public final Lazy H0;
    public final C680160QfL I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f13822J;
    public InterfaceC1386040m3z K;
    public final Lazy L;
    public final Lazy L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13823O;
    public String P;
    public final HashSet<EditSlideSlipBottomStickerApi.HidePointEntranceReason> P0;
    public boolean Q;
    public long R;
    public VEEffectFilterParam S;
    public final Lazy T;
    public final C0U8Y U;
    public final EditPageSlideSlipBottomStickerComponent V;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13824X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13825Y;
    public final Lazy Z;
    public final AbstractC2274651Dts a;
    public final int b;
    public final View c;
    public final LifecycleOwner d;
    public final List<String> e;
    public final IStickerMob f;
    public final ObjectContainer g;
    public final Lazy h;
    public final Lazy i;
    public final Map<String, Boolean> j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public Effect f13826m;
    public final C692300Qyv<Effect> n;
    public final C694510R5y<Effect> o;
    public final C694510R5y<Boolean> p;
    public final C694510R5y<Effect> q;
    public final C694510R5y<Boolean> r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13827t;
    public boolean u;
    public final Lazy v;
    public final MutableLiveData w;
    public final MutableLiveData<Boolean> x;
    public final CountDownTimer y;
    public final MutableLiveData<Boolean> z;

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void C0() {
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void J2(boolean z) {
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final InterfaceC700130RRo K0() {
        return null;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LJJJJL(float f, boolean z) {
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LLJLILLLLZIIL() {
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void W() {
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final boolean e2() {
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final boolean w4() {
        return false;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y LJIIJ() {
        return this.o;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y LLLLLLJ() {
        return this.p;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y e0() {
        return this.q;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.V;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final Effect getCurrentEffect() {
        return this.f13826m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final MutableLiveData getPanelStatus() {
        return this.A;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final LiveData<Boolean> getShowStatus() {
        return this.z;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final C694510R5y o() {
        return this.r;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void pf0() {
        F0(this.f13826m);
    }

    public final SlideSlipStickerSourceManager A0() {
        return (SlideSlipStickerSourceManager) this.f13823O.getValue();
    }

    public final InterfaceC700130RRo B() {
        return (InterfaceC700130RRo) this.F.getValue();
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final boolean LJIILJJIL() {
        if (z0().getCurrentPanelStatus() == SlipBottomStatus.HORIZONTAL) {
            return true;
        }
        return false;
    }

    public final VideoPublishEditModel s0() {
        return (VideoPublishEditModel) this.l.getValue(this, V0[1]);
    }

    public final InterfaceC716520Rwt t0() {
        return (InterfaceC716520Rwt) this.k.getValue(this, V0[0]);
    }

    public final InterfaceC771570U8i u0() {
        return (InterfaceC771570U8i) this.I.getValue(this, V0[6]);
    }

    public final SlideImageTemplateModel x0() {
        Object value = this.E.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SlideImageTemplateModel) value;
    }

    public final InterfaceC691960QyN z() {
        return (InterfaceC691960QyN) this.i.getValue();
    }

    public final SlideSlipBottomStickerScene z0() {
        return (SlideSlipBottomStickerScene) this.M.getValue();
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void ED0() {
        VEEffectFilterParam vEEffectFilterParam = this.S;
        Effect effect = this.f13826m;
        if (effect instanceof ImageEffect) {
            F0(null);
            this.f13826m = effect;
            F0(effect);
        } else {
            E0(null);
            this.f13826m = effect;
            E0(vEEffectFilterParam);
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void Qk() {
        SlideImageTemplateModel slideImageTemplateModelX0 = x0();
        if (slideImageTemplateModelX0 != null && slideImageTemplateModelX0.getUseImageTemplate()) {
            Object value = this.W.getValue();
            T value2 = t0().Ll().getValue();
            Intrinsics.checkNotNull(value2);
            AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(350);
            value.getClass();
            NlEImageSessionHelper.LIZIZ((C0S1H) value2, aFLambdaS375S0000000_18);
        }
    }

    public final EditInsertPropConfig oj1() {
        if (VideoPublishEditModelExtKt.LJJLJLI(s0())) {
            EditInsertPropParam editInsertPropParam = s0().getEditInsertPropParam();
            Intrinsics.checkNotNull(editInsertPropParam);
            String propId = editInsertPropParam.getPropId();
            EditInsertPropParam editInsertPropParam2 = s0().getEditInsertPropParam();
            Intrinsics.checkNotNull(editInsertPropParam2);
            return new EditInsertPropConfig(propId, editInsertPropParam2.getAutoApply(), false, (List) null, 28);
        }
        return null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (C1340020krl.LIZ() && C0TRM.LJIJI()) {
            ((IPoiService) this.f13825Y.getValue()).LJII((C2301961Ewp) this.Z.getValue());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditPageSlideSlipBottomStickerComponent.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditPageSlideSlipBottomStickerComponent.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditPageSlideSlipBottomStickerComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EditPageSlideSlipBottomStickerComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EditPageSlideSlipBottomStickerComponent.class, "gestureService", "getGestureService()Lcom/bytedance/createx/editor/gesture/IGestureService;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EditPageSlideSlipBottomStickerComponent.class, "editFilterApi", "getEditFilterApi()Lcom/ss/android/ugc/gamora/editor/filter/core/EditFilterApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(EditPageSlideSlipBottomStickerComponent.class, "slideEffectGuideApi", "getSlideEffectGuideApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/guide/SlideEffectGuideApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        V0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void R2() {
        if (!this.P0.isEmpty()) {
            C1098190eZi tag = C1098190eZi.LIZIZ;
            HashSet<EditSlideSlipBottomStickerApi.HidePointEntranceReason> hashSet = this.P0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator<EditSlideSlipBottomStickerApi.HidePointEntranceReason> it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().name());
            }
            arrayList.toString();
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            return;
        }
        View view = this.c;
        if (view != null) {
            C679090Qdc.LIZLLL(view);
        }
        this.z.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C0GX3 c0gx3;
        super.onDestroy();
        ((LinkedHashMap) ((NlEImageSessionHelper) this.W.getValue()).c).clear();
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if ((componentCallbacks2LJ instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LJ) != null) {
            c0gx3.LJJIJIIJIL((C0GR3) this.N.getValue());
        }
        C0U8T c0u8t = (C0U8T) this.h.getValue();
        C0U98 c0u98 = c0u8t.LJ;
        if (c0u98 != null) {
            c0u98.d.clear();
            c0u98.e.clear();
            c0u98.a = "";
        }
        C0U98 c0u982 = c0u8t.LJ;
        if (c0u982 != null) {
            c0u982.a = "";
            MessageCenter.removeListener(c0u982);
        }
        if (C1340020krl.LIZ() && C0TRM.LJIJI()) {
            ((IPoiService) this.f13825Y.getValue()).LJII((C2301961Ewp) this.Z.getValue());
        }
    }

    public final void B0() {
        Boolean value;
        LiveData<Boolean> showStatus;
        C680160QfL c680160QfL = this.H;
        KProperty<?>[] kPropertyArr = V0;
        C0R7N c0r7n = (C0R7N) c680160QfL.getValue(this, kPropertyArr[5]);
        if (c0r7n != null) {
            c0r7n.Vh0(false);
        }
        InterfaceC726790SWc interfaceC726790SWc = (InterfaceC726790SWc) this.G.getValue(this, kPropertyArr[4]);
        if (interfaceC726790SWc != null) {
            InterfaceC726790SWc interfaceC726790SWc2 = (InterfaceC726790SWc) this.G.getValue(this, kPropertyArr[4]);
            Intrinsics.checkNotNull(interfaceC726790SWc2);
            final FrameLayout rootView = interfaceC726790SWc2.getRootView();
            final ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18(this, 53);
            final AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(578);
            final ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 940);
            final ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 949);
            final ALambdaS849S0100000_18 aLambdaS849S0100000_182 = new ALambdaS849S0100000_18(this, 941);
            interfaceC726790SWc.LJ(new C2312821FYf(0, new InterfaceC2312851FYi(rootView, aLambdaS955S0100000_18, aFLambdaS362S0000000_9, aLambdaS849S0100000_18, aLambdaS902S0100000_18, aLambdaS849S0100000_182) { // from class: X.0kZP
                public final View a;
                public final Function2<Integer, Float, Boolean> b;
                public final Function1<Float, Boolean> c;
                public final Function0<Boolean> d;
                public final Function1<MotionEvent, Boolean> e;
                public final Function0<Boolean> f;
                public float g;
                public final int h;
                public boolean i;
                public boolean j;

                @Override // X.InterfaceC2312851FYi
                public final boolean onDoubleClick(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onMove(C1FYK detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final void onMoveEnd(C1FYK detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                }

                @Override // X.InterfaceC2312851FYi
                public final void onMultiPointerDown(MotionEvent event, int[] location) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(location, "location");
                }

                @Override // X.InterfaceC2312851FYi
                public final void onMultiPointerMove(MotionEvent event, int[] location) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(location, "location");
                }

                @Override // X.InterfaceC2312851FYi
                public final void onMultiPointerSingleTapDown(MotionEvent event, int[] location) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(location, "location");
                }

                @Override // X.InterfaceC2312851FYi
                public final void onMultiPointerSingleTapUp(MotionEvent event, int[] location) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(location, "location");
                }

                @Override // X.InterfaceC2312851FYi
                public final void onMultiPointerUp(MotionEvent event, int[] location) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(location, "location");
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onPointerDown() {
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onPointerUp() {
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onRotation(float f) {
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onRotationBegin(C1FYP detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onRotationEnd(float f) {
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onScale(ScaleGestureDetector scaleFactor) {
                    Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onScaleBegin(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onScaleEnd(float f) {
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onSingleTapUp(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onUp(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public void onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!this.j) {
                        this.i = false;
                    } else {
                        this.i = true;
                    }
                    int actionMasked = event.getActionMasked();
                    if (actionMasked != 1 && actionMasked != 3) {
                        return;
                    }
                    this.j = false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onDown(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!this.f.invoke().booleanValue()) {
                        return false;
                    }
                    return this.d.invoke().booleanValue();
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onSingleTapConfirmed(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (!this.f.invoke().booleanValue()) {
                        return false;
                    }
                    return this.e.invoke(e).booleanValue();
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onMoveBegin(C1FYK detector, float f, float f2) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    this.j = true;
                    return false;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e1, "e1");
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    int i = 0;
                    if (!this.f.invoke().booleanValue() || !this.i) {
                        return false;
                    }
                    this.i = false;
                    float x = e1.getX() - e2.getX();
                    float y = e1.getY() - e2.getY();
                    if (Math.abs(x) >= Math.abs(y)) {
                        if (x < 0.0f) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                    } else if (y <= 0.0f) {
                        i = 1;
                    }
                    boolean zBooleanValue = this.b.invoke(Integer.valueOf(i), Float.valueOf(this.g)).booleanValue();
                    this.g = 0.0f;
                    return zBooleanValue;
                }

                @Override // X.InterfaceC2312851FYi
                public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
                    Intrinsics.checkNotNullParameter(e1, "e1");
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    if (!this.f.invoke().booleanValue()) {
                        return false;
                    }
                    int iAbs = (int) Math.abs(e1.getX() - e2.getX());
                    int iAbs2 = (int) Math.abs(e1.getY() - e2.getY());
                    if (iAbs <= this.h || iAbs <= iAbs2) {
                        return false;
                    }
                    float width = this.g + (f / this.a.getWidth());
                    this.g = width;
                    float fMin = Math.min(width, 1.0f);
                    this.g = fMin;
                    float fMax = Math.max(fMin, -1.0f);
                    this.g = fMax;
                    return this.c.invoke(Float.valueOf(fMax)).booleanValue();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(rootView, "mView");
                    Intrinsics.checkNotNullParameter(aLambdaS955S0100000_18, "fling");
                    Intrinsics.checkNotNullParameter(aFLambdaS362S0000000_9, "scrollToAimEffectAndApply");
                    Intrinsics.checkNotNullParameter(aLambdaS849S0100000_18, "hideGuide");
                    Intrinsics.checkNotNullParameter(aLambdaS902S0100000_18, "singleTap");
                    Intrinsics.checkNotNullParameter(aLambdaS849S0100000_182, "allGestureCanBeConsumed");
                    this.a = rootView;
                    this.b = aLambdaS955S0100000_18;
                    this.c = aFLambdaS362S0000000_9;
                    this.d = aLambdaS849S0100000_18;
                    this.e = aLambdaS902S0100000_18;
                    this.f = aLambdaS849S0100000_182;
                    this.h = ViewConfiguration.get(C704300RdB.LIZIZ()).getScaledPagingTouchSlop();
                }
            }));
        }
        InterfaceC771570U8i interfaceC771570U8iU0 = u0();
        if (interfaceC771570U8iU0 != null && (showStatus = interfaceC771570U8iU0.getShowStatus()) != null) {
            value = showStatus.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, Boolean.FALSE) || value == null) {
            R2();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final List<InteractStickerStruct> LLD() {
        List<InteractStickerStruct> listLIZJ;
        C0U8T c0u8t = (C0U8T) this.h.getValue();
        C0S1H c0s1h = (C0S1H) c0u8t.LIZIZ.Ll().getValue();
        if (c0s1h != null) {
            int duration = c0s1h.getDuration();
            Effect effect = c0u8t.LIZJ.f13826m;
            if (effect == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            C0U98 c0u98 = c0u8t.LJ;
            if (c0u98 != null) {
                boolean z = false;
                if (c0u98.c && !Intrinsics.areEqual(c0u98.a, "") && duration > -1) {
                    z = true;
                }
                if (z) {
                    try {
                        ExtraParams extraParams = (ExtraParams) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), effect.getExtra(), ExtraParams.class);
                        if (extraParams != null && extraParams.isUrlInteractionStickerValid()) {
                            c0u8t.LIZJ(extraParams);
                            String currentKey = effect.getEffectId();
                            Intrinsics.checkNotNullParameter(currentKey, "currentKey");
                            c0u98.b = currentKey;
                            c0u98.LIZ(extraParams);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.bu.edi40", "u", "org/json/JSONException", ProfileManager.VERSION);
                        CreativeMonitorExperiment.LIZIZ(4, null, "interact json parse error");
                    }
                }
            }
            C0U98 c0u982 = c0u8t.LJ;
            if (c0u982 != null && (listLIZJ = c0u982.LIZJ()) != null) {
                return listLIZJ;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0GX3 c0gx3;
        LiveData<Boolean> showStatus;
        InterfaceC771570U8i interfaceC771570U8iU0;
        LiveData<Boolean> showStatus2;
        Boolean value;
        C0RVB c0rvbStickerChanges;
        MutableLiveData mutableLiveDataLIZIZ;
        EditSlideEffectMobHelper editSlideEffectMobHelper;
        InterfaceC1826950xX8 interfaceC1826950xX8;
        super.onCreate();
        C2268221DjV.LIZ().LJLLI().LIZIZ();
        Object value2 = this.f13824X.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        String effectUUidInNle = ((EditPageSlideEffectMobModel) value2).getEffectUUidInNle();
        if (effectUUidInNle == null) {
            effectUUidInNle = "";
        }
        D0(effectUUidInNle);
        SlideImageTemplateModel slideImageTemplateModelX0 = x0();
        if (slideImageTemplateModelX0.getUseImageTemplate()) {
            this.f13826m = new ImageEffect((TemplateItem) GsonUtil.fromJson(slideImageTemplateModelX0.getTemplateStr(), TemplateItem.class), new ResourceInfo(slideImageTemplateModelX0.getModelStr(), slideImageTemplateModelX0.getTempDir(), slideImageTemplateModelX0.getResourceMap(), false, false), 0L, 0L, 0L, 0L, 0L, false);
        } else {
            Object value3 = this.f13824X.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            this.f13826m = ((EditPageSlideEffectMobModel) value3).getEffect();
            Object value4 = this.f13824X.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((EditPageSlideEffectMobModel) value4).getEffect();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restore from:");
        sb.append(s0().fromDraft());
        sb.append(", pre has add effect: ");
        sb.append(StringUtilsKt.isNonNullOrEmpty(this.P));
        sb.append(", pre add effectUUIDInNle: ");
        sb.append(this.P);
        sb.append(", pre effect: ");
        sb.append(this.f13826m);
        C713260Rrd.LIZ(new C713290Rrg(StringBuilderCache.release(sb)));
        InterfaceC413960G4x interfaceC413960G4xLIZIZ = B().LJJIJIIJIL().LIZIZ();
        FavoriteStickerFetcher favoriteStickerFetcher = new FavoriteStickerFetcher(LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 936)));
        Context applicationContext = C2274291DtI.LJ(this).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        boolean zBooleanValue = false;
        interfaceC413960G4xLIZIZ.addCustomStickerCategory(new C406090FpM(favoriteStickerFetcher, applicationContext, false));
        interfaceC413960G4xLIZIZ.addCustomStickerCategory(new C406140FpR(new SlidePanelRecentlyUsedFetcher(LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(new C413310G2k(B(), new C408280Fst(0, AFLambdaS362S0000000_9.get$arr$(577), false, 3)), 1137)), ToolsStickerLocalCache.LIZIZ()), C2274291DtI.LJ(this)));
        IStickerMob iStickerMob = this.f;
        if (iStickerMob != null) {
            z().LIZ(new C700650RTo(B(), iStickerMob));
        }
        InterfaceC700170RRs interfaceC700170RRs = new InterfaceC700170RRs() { // from class: X.0U8J
            @Override // X.InterfaceC700170RRs
            public final int getPriority() {
                return C700190RRu.LIZ();
            }

            @Override // X.InterfaceC700170RRs
            public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                this.a.n.LJFF(session.LIZ());
                StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(session);
                if (session instanceof C700320RSh) {
                    if (!this.a.LJIILJJIL()) {
                        this.a.z0().onlyScrollToHotFirst();
                    }
                    this.a.z0().setCurrentChooseEffect(null);
                }
                return stickerHandleResponseLIZ;
            }
        };
        c(new C0TR2(s0(), this.f13826m).LIZIZ);
        c(interfaceC700170RRs);
        IStickerMob iStickerMob2 = this.f;
        if ((iStickerMob2 instanceof EditSlideEffectMobHelper) && (editSlideEffectMobHelper = (EditSlideEffectMobHelper) iStickerMob2) != null && (interfaceC1826950xX8 = editSlideEffectMobHelper.a) != null) {
            c(new StickerTryMobHandler(interfaceC1826950xX8));
            c(new StickerTryFinishMobHandler(interfaceC1826950xX8, B(), this.d));
            c(new PrivacyNoticeStickerHandler(interfaceC1826950xX8, C2274291DtI.LJ(this)));
        }
        C0S1H c0s1h = (C0S1H) t0().Ll().getValue();
        if (c0s1h != null) {
            c0s1h.LJJJI(new VECommonCallback() { // from class: X.0U8V
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str) {
                    Long lLIZJ;
                    String strLIZLLL;
                    ImageEffect imageEffectLIZ;
                    ImageEffect imageEffectLIZ2;
                    ImageEffect imageEffectLIZ3;
                    TemplateItem templateItem;
                    ImageEffect imageEffectLIZ4;
                    TemplateItem templateItem2;
                    if (i == 4253) {
                        EditPageSlideSlipBottomStickerComponent editPageSlideSlipBottomStickerComponent = this.LIZ;
                        if ((editPageSlideSlipBottomStickerComponent.f13826m instanceof ImageEffect) && editPageSlideSlipBottomStickerComponent.R != 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.R;
                            C0S5E c0s5e = C0S5E.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("image template display ");
                            Effect effect = this.LIZ.f13826m;
                            ImageEffect imageEffectLIZ5 = null;
                            if (effect != null && (imageEffectLIZ4 = C771660U8r.LIZ(effect)) != null && (templateItem2 = imageEffectLIZ4.getTemplateItem()) != null) {
                                lLIZJ = templateItem2.LIZJ();
                            } else {
                                lLIZJ = null;
                            }
                            sb2.append(lLIZJ);
                            sb2.append(" name : ");
                            Effect effect2 = this.LIZ.f13826m;
                            if (effect2 != null && (imageEffectLIZ3 = C771660U8r.LIZ(effect2)) != null && (templateItem = imageEffectLIZ3.getTemplateItem()) != null) {
                                strLIZLLL = templateItem.LIZLLL();
                            } else {
                                strLIZLLL = null;
                            }
                            sb2.append(strLIZLLL);
                            sb2.append(" time : ");
                            sb2.append(jCurrentTimeMillis);
                            sb2.append(' ');
                            c0s5e.LJIIJ(StringBuilderCache.release(sb2));
                            Effect effect3 = this.LIZ.f13826m;
                            if (effect3 != null && (imageEffectLIZ2 = C771660U8r.LIZ(effect3)) != null) {
                                imageEffectLIZ2.setApplyEndTime(System.currentTimeMillis());
                            }
                            Effect effect4 = this.LIZ.f13826m;
                            if (effect4 != null) {
                                imageEffectLIZ = C771660U8r.LIZ(effect4);
                            } else {
                                imageEffectLIZ = null;
                            }
                            C0U8U.LIZ(imageEffectLIZ, this.LIZ.u);
                            Effect effect5 = this.LIZ.f13826m;
                            if (effect5 != null) {
                                imageEffectLIZ5 = C771660U8r.LIZ(effect5);
                            }
                            C0U8U.LIZIZ(imageEffectLIZ5, this.LIZ.u);
                            this.LIZ.R = 0L;
                        }
                    }
                }
            });
        }
        ((C0U8T) this.h.getValue()).init();
        B().LJJIJIIJIL().LJIIIZ().LJIJ(true, true, null, false, null, false).observe(this, new C0GZQ(new ALambdaS902S0100000_18(this, 950)));
        InterfaceC700130RRo interfaceC700130RRoB = B();
        if (interfaceC700130RRoB != null && (c0rvbStickerChanges = interfaceC700130RRoB.stickerChanges()) != null && (mutableLiveDataLIZIZ = c0rvbStickerChanges.LIZIZ()) != null) {
            mutableLiveDataLIZIZ.observe(this, new C0GZQ(new ALambdaS902S0100000_18(this, 951)));
        }
        A0().initObserver();
        InterfaceC700130RRo interfaceC700130RRoB2 = B();
        if (interfaceC700130RRoB2 != null) {
            interfaceC700130RRoB2.LJI();
        }
        LIZLLL();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InterfaceC771570U8i interfaceC771570U8iU02 = u0();
        if (interfaceC771570U8iU02 != null && (showStatus2 = interfaceC771570U8iU02.getShowStatus()) != null && (value = showStatus2.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        }
        booleanRef.element = zBooleanValue;
        if (zBooleanValue && (interfaceC771570U8iU0 = u0()) != null) {
            interfaceC771570U8iU0.LIZ(true);
        }
        InterfaceC771570U8i interfaceC771570U8iU03 = u0();
        if (interfaceC771570U8iU03 != null && (showStatus = interfaceC771570U8iU03.getShowStatus()) != null) {
            showStatus.observe(this, new AObjectS352S0200000_18(booleanRef, this, 12));
        }
        t0().qO().observe(this, new AObjectS288S0100000_18(this, 220));
        t0().f2().observe(this, new C0GZQ(new ALambdaS901S0100000_17(this, 798)));
        t0().ve0().observe(this, new AObjectS288S0100000_18(this, 221));
        if (VideoPublishEditModelExtKt.LJJLJLI(s0())) {
            A0().getObserveInsertAndHotDataReady().observe(this, new AObjectS288S0100000_18(this, 222));
        }
        System.currentTimeMillis();
        if (((Boolean) OptimizeEditFrameByLazyEffectPanel.LIZ.getValue()).booleanValue()) {
            t0().ve0().observe(this, new C0GZQ(new ALambdaS902S0100000_18(this, 952)));
            return;
        }
        B0();
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if (!(componentCallbacks2LJ instanceof C0GX3) || (c0gx3 = (C0GX3) componentCallbacks2LJ) == null) {
            return;
        }
        c0gx3.LJJLIL((C0GR3) this.N.getValue());
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LLJJ(boolean z) {
        this.Q = z;
    }

    public final void D0(String str) {
        s0().getEditPageSlideEffectMobModel().setEffectUUidInNle(str);
        this.P = str;
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.P0.remove(reason);
    }

    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    public final void LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.P0.add(reason);
        View view = this.c;
        if (view != null) {
            C679090Qdc.LIZIZ(view);
        }
        this.z.setValue(Boolean.FALSE);
    }

    public final int E0(VEEffectFilterParam vEEffectFilterParam) {
        if (t0().Ll().getValue() == 0) {
            return -1;
        }
        T value = t0().Ll().getValue();
        Intrinsics.checkNotNull(value);
        C715310Ruw.LIZLLL("", (C0S1H) value, new ALambdaS490S0200000_17(vEEffectFilterParam, this, 403));
        this.S = vEEffectFilterParam;
        return 0;
    }

    public final int F0(Effect effect) {
        ImageEffect imageEffectLIZ;
        ResourceInfo resourceInfo;
        TemplateItem templateItem;
        Long lLIZJ;
        C0S1H c0s1h = (C0S1H) t0().Ll().getValue();
        if (c0s1h == null) {
            return -1;
        }
        if (effect instanceof ImageEffect) {
            String string = null;
            if (effect != null && (imageEffectLIZ = C771660U8r.LIZ(effect)) != null && imageEffectLIZ.getResourceInfo() != null) {
                this.R = System.currentTimeMillis();
                NlEImageSessionHelper nlEImageSessionHelper = (NlEImageSessionHelper) this.W.getValue();
                ImageEffect imageEffectLIZ2 = C771660U8r.LIZ(effect);
                if (imageEffectLIZ2 != null) {
                    resourceInfo = imageEffectLIZ2.getResourceInfo();
                } else {
                    resourceInfo = null;
                }
                Intrinsics.checkNotNull(resourceInfo);
                ImageEffect imageEffectLIZ3 = C771660U8r.LIZ(effect);
                if (imageEffectLIZ3 != null && (templateItem = imageEffectLIZ3.getTemplateItem()) != null && (lLIZJ = templateItem.LIZJ()) != null) {
                    string = lLIZJ.toString();
                }
                nlEImageSessionHelper.LIZ(resourceInfo, string, new ALambdaS241S0300000_18(this, effect, c0s1h, 137));
                return 0;
            }
            return 0;
        }
        this.u = true;
        Object value = this.W.getValue();
        T value2 = t0().Ll().getValue();
        Intrinsics.checkNotNull(value2);
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 948);
        value.getClass();
        NlEImageSessionHelper.LIZIZ((C0S1H) value2, aLambdaS902S0100000_18);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0 A[PHI: r4
      0x00f0: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:45:0x00ee, B:43:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLZIL(java.lang.String r23, boolean r24, boolean r25, boolean r26, int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent.LLLLLLLZIL(java.lang.String, boolean, boolean, boolean, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v61, types: [X.0U8Y] */
    public EditPageSlideSlipBottomStickerComponent(EditRootScene parentScene, int i, View view, final LifecycleOwner lifecycleOwner, List filterEffectIds, EditSlideEffectMobHelper editSlideEffectMobHelper, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(filterEffectIds, "filterEffectIds");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = i;
        this.c = view;
        this.d = lifecycleOwner;
        this.e = filterEffectIds;
        this.f = editSlideEffectMobHelper;
        this.g = diContainer;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS849S0100000_18(this, 952));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS849S0100000_18(this, 954));
        this.j = new LinkedHashMap();
        this.k = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.l = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.n = new C692300Qyv<>(null);
        this.o = new C694510R5y<>();
        this.p = new C694510R5y<>();
        this.q = new C694510R5y<>();
        new C694510R5y();
        new ArrayList();
        this.r = new C694510R5y<>();
        this.s = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(864));
        this.w = new MutableLiveData();
        Boolean bool = Boolean.FALSE;
        this.x = new MutableLiveData<>(bool);
        this.y = new CountDownTimer(((long) EditPageEffectUseAIRecommendConfig.LIZ().LIZJ()) * 1000, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0U8h
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.x.setValue(Boolean.TRUE);
            }
        });
        this.z = new MutableLiveData<>(bool);
        this.A = new MutableLiveData<>(bool);
        this.B = true;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 939));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(865));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 947));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 502));
        this.G = C680170QfM.LIZIZ(diContainer, InterfaceC726790SWc.class);
        this.H = C680170QfM.LIZIZ(diContainer, C0R7N.class);
        this.I = C680170QfM.LIZIZ(diContainer, InterfaceC771570U8i.class);
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 937));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 949));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 942));
        this.f13823O = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 951));
        this.P = "";
        this.Q = true;
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 953));
        this.U = new BaseStickerModule(lifecycleOwner) { // from class: X.0U8Y
            @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
            public final InterfaceC700130RRo B() {
                return this.n.B();
            }

            @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
            public final InterfaceC691960QyN z() {
                return this.n.z();
            }

            @Override // com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule
            public final C0RBT De() {
                return (C0RBT) this.n.T.getValue();
            }
        };
        this.V = this;
        this.W = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(866));
        this.f13824X = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 938));
        this.f13825Y = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(867));
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 944));
        this.H0 = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(821));
        this.L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(820));
        this.P0 = new HashSet<>();
    }
}
