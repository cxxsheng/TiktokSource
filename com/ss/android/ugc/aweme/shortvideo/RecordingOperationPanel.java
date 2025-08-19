package com.ss.android.ugc.aweme.shortvideo;

import X.AbstractC2274651Dts;
import X.AbstractC707570RiS;
import X.C0R03;
import X.C0R23;
import X.C0R6H;
import X.C0R6I;
import X.C0RCT;
import X.C1339120kqJ;
import X.C1496380ovx;
import X.C676810QZw;
import X.C685620Qo9;
import X.C704130Rcu;
import X.C706210RgG;
import X.InterfaceC2352261Gvl;
import X.InterfaceC419010GOi;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import X.InterfaceC694490R5w;
import X.InterfaceC694530R6a;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes9.dex */
public final class RecordingOperationPanel implements IRecordingOperationPanel {
    public final ObjectContainer LIZ;
    public final AbstractC2274651Dts LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public String LJI;
    public C0R6H LJII;
    public ObjectContainer LJIIIIZZ;

    public final InterfaceC690560Qw7 LIZ() {
        return (InterfaceC690560Qw7) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final int getCameraPos() {
        return LIZ().getCameraFacing();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.LIZIZ.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final SimpleDraweeView backgroundView() {
        if (this.LIZIZ.getView() != null) {
            return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ.getView(), R.id.vpx);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0R6H] */
    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final InterfaceC694530R6a filterModule() {
        if (!this.LIZ.LIZLLL(C0R23.class)) {
            return null;
        }
        if (this.LJII == null) {
            final ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 431);
            this.LJII = new InterfaceC694530R6a(aLambdaS847S0100000_16) { // from class: X.0R6H
                public final Function0<C0R23> LIZ;
                public Function<FilterBean, Float> LIZIZ;

                @Override // X.InterfaceC694530R6a
                public final void LIZIZ() {
                    C0R23 c0r23Invoke = this.LIZ.invoke();
                    if (c0r23Invoke != null) {
                        c0r23Invoke.CZ(true);
                    }
                }

                @Override // X.InterfaceC694530R6a
                public final void LIZ(C0R6K intensityProvider) {
                    Intrinsics.checkNotNullParameter(intensityProvider, "intensityProvider");
                    this.LIZIZ = intensityProvider;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(aLambdaS847S0100000_16, "api");
                    this.LIZ = aLambdaS847S0100000_16;
                    final int i = 0;
                    new InterfaceC1368210lbE(i) { // from class: X.0lbD
                        public final List<? extends FilterBean> a;
                        public final C1354480lF5 b;
                        public final BehaviorSubject<C1368260lbJ> c;
                        public final BehaviorSubject<Map<Integer, C1368230lbG>> d;

                        @Override // X.InterfaceC1368210lbE
                        public final void LJII() {
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final void LJIIIZ(int i2, boolean z) {
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final C0R7Z LJIIL() {
                            return this.b;
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final InterfaceC1368570lbo LJIJI() {
                            throw new UnsupportedOperationException("option not supported.");
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final void LJIJJ() {
                            throw new UnsupportedOperationException("option not supported.");
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final Observable LIZIZ() {
                            Observable observableEmpty = Observable.empty();
                            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                            return observableEmpty;
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final Observable<C1368260lbJ> LJIILJJIL() {
                            Observable<C1368260lbJ> observableHide = this.c.hide();
                            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
                            return observableHide;
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final Observable<C1365150lWI> LJIL() {
                            Observable<C1365150lWI> observableEmpty = Observable.empty();
                            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                            return observableEmpty;
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final void LJI(C1368780lc9 filterData) {
                            Intrinsics.checkNotNullParameter(filterData, "filterData");
                            throw new UnsupportedOperationException("option not supported.");
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final Observable<C1368230lbG> LJIJ(C1368780lc9 filterData) {
                            Intrinsics.checkNotNullParameter(filterData, "filterData");
                            return LIZ(filterData);
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final FilterState LIZLLL(int i2) {
                            FilterState filterState;
                            Iterator<T> it = this.a.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (((FilterBean) next).getId() == i2) {
                                    if (next != null && (filterState = FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) != null) {
                                        return filterState;
                                    }
                                }
                            }
                            return FilterState.FILTER_STATE_UNKNOWN;
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final Observable<C1368230lbG> LIZ(C1368780lc9 filterData) {
                            Object next;
                            Observable<C1368230lbG> observableJust;
                            Intrinsics.checkNotNullParameter(filterData, "filterData");
                            Iterator<T> it = this.a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((FilterBean) next).getId() == filterData.LIZ) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            FilterBean filterBean = (FilterBean) next;
                            if (filterBean == null || (observableJust = Observable.just(C1368750lc6.LJ(filterBean, FilterState.FILTER_STATE_DOWNLOAD_SUCCESS))) == null) {
                                Observable<C1368230lbG> observableJust2 = Observable.just(new C1368230lbG(filterData.LIZ, FilterState.FILTER_STATE_DOWNLOAD_FAILED, "", ""));
                                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
                                return observableJust2;
                            }
                            return observableJust;
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final Observable<C1368230lbG> LJIIZILJ(FilterBean filterBean) {
                            Object next;
                            Observable<C1368230lbG> observableJust;
                            Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                            Iterator<T> it = this.a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((FilterBean) next).getId() == filterBean.getId()) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            FilterBean filterBean2 = (FilterBean) next;
                            if (filterBean2 == null || (observableJust = Observable.just(C1368750lc6.LJ(filterBean2, FilterState.FILTER_STATE_DOWNLOAD_SUCCESS))) == null) {
                                Observable<C1368230lbG> observableJust2 = Observable.just(new C1368230lbG(filterBean.getId(), FilterState.FILTER_STATE_DOWNLOAD_FAILED, "", ""));
                                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
                                return observableJust2;
                            }
                            return observableJust;
                        }

                        {
                            List<FilterBean> filterList = CollectionsKt__CollectionsKt.emptyList();
                            C1354480lF5 c1354480lF5 = new C1354480lF5(0);
                            Intrinsics.checkNotNullParameter(filterList, "filterList");
                            this.a = filterList;
                            this.b = c1354480lF5;
                            BehaviorSubject<C1368260lbJ> behaviorSubjectCreate = BehaviorSubject.create();
                            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                            this.c = behaviorSubjectCreate;
                            BehaviorSubject<Map<Integer, C1368230lbG>> behaviorSubjectCreate2 = BehaviorSubject.create();
                            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
                            this.d = behaviorSubjectCreate2;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterList, 10));
                            for (FilterBean filterBean : filterList) {
                                C1368280lbL c1368280lbL = C1368750lc6.LIZ;
                                Intrinsics.checkNotNullParameter(filterBean, "<this>");
                                arrayList.add(C1368750lc6.LIZIZ(filterBean));
                            }
                            behaviorSubjectCreate.onNext(new C1368260lbJ(arrayList, CollectionsKt__CollectionsKt.emptyList()));
                            BehaviorSubject<Map<Integer, C1368230lbG>> behaviorSubject = this.d;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterList, 10)), 16));
                            for (FilterBean filterBean2 : filterList) {
                                Pair pair = TuplesKt.to(Integer.valueOf(filterBean2.getId()), C1368750lc6.LJ(filterBean2, FilterState.FILTER_STATE_DOWNLOAD_SUCCESS));
                                linkedHashMap.put(pair.getFirst(), pair.getSecond());
                            }
                            behaviorSubject.onNext(linkedHashMap);
                            C1354480lF5 c1354480lF52 = this.b;
                            c1354480lF52.getClass();
                            c1354480lF52.LIZ.setValue(filterList);
                            c1354480lF52.LIZLLL.setValue(filterList);
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final Observable<C1368230lbG> LJIILLIIL(C1368780lc9 filterData, List<? extends Pair<? extends EffectCategoryResponse, ? extends List<C1368780lc9>>> list) {
                            Intrinsics.checkNotNullParameter(filterData, "filterData");
                            throw new UnsupportedOperationException("option not supported.");
                        }

                        @Override // X.InterfaceC1368210lbE
                        public final C1368780lc9 LJFF(int i2, String category) {
                            Object next;
                            Intrinsics.checkNotNullParameter(category, "category");
                            Iterator<T> it = this.a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (C0S6L.LJFF((FilterBean) next, i2, category)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            FilterBean filterBean = (FilterBean) next;
                            if (filterBean == null) {
                                return null;
                            }
                            C1368280lbL c1368280lbL = C1368750lc6.LIZ;
                            return C1368750lc6.LIZIZ(filterBean);
                        }
                    };
                }
            };
        }
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final FragmentManager fragmentManager() {
        Fragment fragment;
        FragmentManager childFragmentManager;
        Object obj = (InterfaceC694490R5w) this.LJFF.getValue();
        if ((obj instanceof Fragment) && (fragment = (Fragment) obj) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            return childFragmentManager;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) this.LIZIZ.getActivity();
        if (fragmentActivity == null) {
            return null;
        }
        return fragmentActivity.getSupportFragmentManager();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final InterfaceC2352261Gvl videoRecorder() {
        if (this.LIZIZ.getActivity() instanceof C0R6I) {
            ComponentCallbacks2 activity = this.LIZIZ.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.internal.IObtainVideoRecorder");
            return ((C0R6I) activity).i();
        }
        if (this.LJ.getValue() instanceof C0R6I) {
            C0R6I c0r6i = (C0R6I) this.LJ.getValue();
            Intrinsics.checkNotNull(c0r6i, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.internal.IObtainVideoRecorder");
            return c0r6i.i();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void closeRecording() {
        boolean z;
        if (this.LIZIZ.getActivity() == null) {
            return;
        }
        Object objLJII = this.LIZ.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII).B41(InterfaceC692890Qzs.class);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordingOperationPanel closeRecording fromTag=");
        sb.append(this.LJI);
        sb.append(", recordControlApi isNull:");
        if (interfaceC692890Qzs == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("exit_camera", new ALambdaS900S0100000_16(this, 409));
        if (interfaceC692890Qzs != null) {
            interfaceC692890Qzs.closeRecording();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void updateLiveBackgroundView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout.LayoutParams layoutParams = null;
        if (this.LIZIZ.getView() != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ.getView(), R.id.vpx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ViewGroup.LayoutParams layoutParams2 = LIZ().G().getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && layoutParams != null) {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.width = layoutParams.width;
            layoutParams4.height = layoutParams.height;
            layoutParams4.topMargin = layoutParams.topMargin;
            layoutParams4.bottomMargin = layoutParams.bottomMargin;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams4);
        }
    }

    public static boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual("xssticker", str) && !Intrinsics.areEqual("xsbeauty", str) && !Intrinsics.areEqual("livestreaming", str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void onHidePanel(String str) {
        if (LIZIZ(str)) {
            LIZ().gR(new C704130Rcu(true, false, true));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void onShowPanel(String str) {
        if (LIZIZ(str)) {
            LIZ().gR(new C704130Rcu(false, false, true));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void setCameraPos(int i) {
        C685620Qo9 c685620Qo9LIZIZ;
        if (this.LIZIZ.getActivity() == null) {
            return;
        }
        if (i == 1) {
            c685620Qo9LIZIZ = C685620Qo9.LIZ();
        } else {
            c685620Qo9LIZIZ = C685620Qo9.LIZIZ();
        }
        Intrinsics.checkNotNull(c685620Qo9LIZIZ);
        LIZ().Db1(c685620Qo9LIZIZ, C1496380ovx.LIZ("bpea-camera_tools_live_record_switch"), "live_switch");
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void onGameStickerChosen(IStickerService.FaceSticker faceSticker, String str) {
        Intrinsics.checkNotNullParameter(faceSticker, "faceSticker");
        C0R03 c0r03 = (C0R03) this.LIZ.LJIILIIL(null, C0R03.class);
        if (c0r03 != null) {
            c0r03.AJ(new C0RCT());
        }
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void onStickerCancel(IStickerService.FaceSticker faceSticker, String str) {
        Intrinsics.checkNotNullParameter(faceSticker, "faceSticker");
        C0R03 c0r03 = (C0R03) this.LIZ.LJIILIIL(null, C0R03.class);
        if (c0r03 != null) {
            c0r03.AJ(new C0RCT());
        }
    }

    public RecordingOperationPanel(ObjectContainer diContainer, AbstractC2274651Dts scene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = diContainer;
        this.LIZIZ = scene;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 432));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 434));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 433));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 430));
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel
    public final void onStickerChosen(IStickerService.FaceSticker faceSticker, String panel) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(faceSticker, "faceSticker");
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (Intrinsics.areEqual("livestreaming", panel)) {
            C0R03 c0r03 = (C0R03) this.LIZ.LJIILIIL(null, C0R03.class);
            if (!C676810QZw.LIZ(faceSticker.tags) && faceSticker.tags.contains("transfer_touch")) {
                if (c0r03 != null) {
                    final Activity activity = this.LIZIZ.getActivity();
                    final InterfaceC2352261Gvl interfaceC2352261GvlVideoRecorder = videoRecorder();
                    c0r03.AJ(new AbstractC707570RiS(activity, interfaceC2352261GvlVideoRecorder) { // from class: X.0RgH
                        public final InterfaceC2352261Gvl a;
                        public final int b;
                        public int c;
                        public boolean d;
                        public final PointF e = new PointF(-2.0f, -2.0f);
                        public final PointF f = new PointF();

                        @Override // X.C1FYZ
                        public final C0RCS scene() {
                            return C706260RgL.LIZLLL;
                        }

                        @Override // X.AbstractC707580RiT, X.C1FYZ
                        public final boolean onSingleTapUp(MotionEvent motionEvent) {
                            LJIIL(motionEvent.getX(), motionEvent.getY());
                            InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
                            PointF pointF = this.f;
                            interfaceC2352261Gvl.processTouchEvent(pointF.x / this.b, pointF.y / this.c);
                            return true;
                        }

                        @Override // X.AbstractC707580RiT, X.C1FYZ
                        public final boolean onDown(MotionEvent motionEvent) {
                            LJIIL(motionEvent.getX(), motionEvent.getY());
                            InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
                            PointF pointF = this.f;
                            interfaceC2352261Gvl.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 0, 1);
                            this.d = true;
                            return false;
                        }

                        @Override // X.AbstractC707580RiT, X.C1FYZ
                        public final boolean onUp(MotionEvent motionEvent) {
                            LJIIL(motionEvent.getX(), motionEvent.getY());
                            InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
                            PointF pointF = this.f;
                            interfaceC2352261Gvl.LJIILLIIL(pointF.x / this.b, pointF.y / this.c, 2, 1);
                            this.d = false;
                            return false;
                        }

                        {
                            this.b = C706770RhA.LJIIIZ(activity);
                            this.a = interfaceC2352261GvlVideoRecorder;
                        }

                        public final void LJIIL(float f, float f2) {
                            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
                            this.c = aVScreenAdaptPresenter.LIZ();
                            int iLIZLLL = aVScreenAdaptPresenter.LIZLLL();
                            this.f.set(f, f2);
                            this.f.offset(0.0f, -iLIZLLL);
                        }

                        @Override // X.AbstractC707580RiT, X.C1FYZ
                        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                            if (this.d) {
                                this.e.x = motionEvent.getX();
                                this.e.y = motionEvent.getY();
                                this.d = false;
                            }
                            float x = motionEvent2.getX() - this.e.x;
                            float y = motionEvent2.getY() - this.e.y;
                            LJIIL(motionEvent2.getX(), motionEvent2.getY());
                            InterfaceC2352261Gvl interfaceC2352261Gvl = this.a;
                            PointF pointF = this.f;
                            float f3 = pointF.x;
                            float f4 = this.b;
                            float f5 = pointF.y;
                            float f6 = this.c;
                            interfaceC2352261Gvl.LJIILJJIL(f3 / f4, f5 / f6, x / f4, y / f6, 1.0f);
                            this.e.x = motionEvent2.getX();
                            this.e.y = motionEvent2.getY();
                            return true;
                        }
                    });
                    return;
                }
                return;
            }
            List<String> list = faceSticker.types;
            boolean z3 = true;
            if (list != null && list.contains("AR")) {
                z = true;
            } else {
                z = false;
            }
            List<String> list2 = faceSticker.requirements;
            if (list2 != null && list2.contains("AR")) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                z3 = false;
            }
            if (z3) {
                Point pointLg = LIZ().lg();
                if (c0r03 == null) {
                    return;
                }
                C706210RgG c706210RgG = new C706210RgG(videoRecorder());
                int i = pointLg.x;
                int i2 = pointLg.y;
                if (i != 0 && i2 != 0) {
                    c706210RgG.i = i;
                    c706210RgG.j = i2;
                }
                c0r03.AJ(c706210RgG);
                return;
            }
            if (!C676810QZw.LIZ(faceSticker.types) && faceSticker.types.contains("TouchGes")) {
                Point pointLg2 = LIZ().lg();
                if (c0r03 == null) {
                    return;
                }
                C706210RgG c706210RgG2 = new C706210RgG(videoRecorder());
                int i3 = pointLg2.x;
                int i4 = pointLg2.y;
                if (i3 != 0 && i4 != 0) {
                    c706210RgG2.i = i3;
                    c706210RgG2.j = i4;
                }
                c0r03.AJ(c706210RgG2);
                return;
            }
            if (c0r03 == null) {
                return;
            }
            c0r03.AJ(new C0RCT());
        }
    }
}
