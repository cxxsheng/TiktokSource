package com.ss.android.ugc.aweme.tools.infini.slotedit;

import X.AbstractC2274651Dts;
import X.C0GOD;
import X.C0QZU;
import X.C0QZV;
import X.C0QZW;
import X.C0QZX;
import X.C0SM6;
import X.C0UCE;
import X.C0UCM;
import X.C1395270mIs;
import X.C1DRD;
import X.C2274291DtI;
import X.C2402101Itx;
import X.C422500Gaj;
import X.C513020JxR;
import X.C548350LVu;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C767190TwQ;
import X.C769110TzW;
import X.C769120TzX;
import X.InterfaceC1882870yzK;
import X.InterfaceC428000Gjb;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC767530Twy;
import X.InterfaceC771270U7e;
import Y.ACListenerS545S0100000_18;
import Y.AComparatorS69S0000000_16;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditComponent;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditEvent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SlotEditComponent extends UISlotComponent<C0UCE, SlotEditScene, C0QZV, C0QZU> implements C0UCE, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final int A;
    public static final /* synthetic */ KProperty<Object>[] z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final List<C769110TzW> c;
    public C769110TzW d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C694510R5y<Pair<SlotEditEnterType, Boolean>> g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public SlotEditScene k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public SlotEditEnterType f13460m;
    public volatile boolean n;
    public boolean o;
    public boolean p;
    public final Map<String, ClipComposer> q;
    public final AObjectS286S0100000_16 r;
    public final InterfaceC428000Gjb s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C0QZV> f13461t;
    public final Function0<C0QZU> u;
    public final Function0<SlotEditScene> v;
    public final C694510R5y<Pair<SlotEditEnterType, SlotEditEvent>> w;
    public final C769120TzX x;
    public final String y;

    @Override // X.C0UCE
    public final void dj1() {
        this.o = true;
    }

    @Override // X.C0UCE
    public final C694510R5y LIZLLL() {
        return this.g;
    }

    @Override // X.C0UCE
    public final C694510R5y eS0() {
        return this.w;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QZV> getDefaultStates() {
        return this.f13461t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.y;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0QZU> getSceneActions() {
        return this.u;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<SlotEditScene> getSceneInstance() {
        return this.v;
    }

    @Override // X.C0UCE
    public final boolean isShow() {
        return this.p;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, z[1]);
    }

    @Override // X.C0UCE
    public final void Nt() {
        setState(new ALambdaS21S0000100_16(ik().Op0() / 1000, 28));
    }

    @Override // X.C0UCE
    public final void i30() {
        List<C769110TzW> listT0 = t0();
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(listT0);
        this.d = null;
        setState(new ALambdaS900S0100000_16(listT0, (List<String>) 1116));
    }

    public final void onCancel() {
        ObjectContainer objectContainer = this.b;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        new C422500Gaj(objectContainer, (FragmentActivity) activityLJ).LIZ(new ALambdaS849S0100000_18(this, CameraPositionConfigMaxFrameSize.DEFAULT));
    }

    public final boolean x0() {
        long j = 0;
        for (C769110TzW c769110TzW : this.c) {
            long j2 = c769110TzW.LIZLLL;
            if (c769110TzW.LIZJ < j) {
                return false;
            }
            j = j2;
        }
        return true;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ik().Yh().observe(this, new C513020JxR(new ALambdaS900S0100000_16(this, 1110)));
        ik().R9().observe(this, new C513020JxR(new ALambdaS900S0100000_16(this, 1111)));
        ik().R9().observe(this, new C513020JxR(new ALambdaS900S0100000_16(this, 1113)));
        final NLEEditor nLEEditor = ik().r5().getEditor().LIZ;
        nLEEditor.addConsumer(new NLEEditorListener() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditComponent$onCreate$4$1
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                if (this.n) {
                    return;
                }
                C1395270mIs.LIZJ(0L, new ALambdaS543S0200000_18(nLEEditor, this, 84));
            }
        });
    }

    public final List<C769110TzW> t0() {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ik().r5().getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIIJLLLLLLLZ, 10));
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            String uuid = next.getUUID();
            if (uuid == null) {
                uuid = "";
            }
            long j = 1000;
            long duration = next.getDuration() / j;
            long jLJIIJJI = next.LJIIJJI() / j;
            long jLIZIZ = next.LIZIZ() / j;
            Intrinsics.checkNotNull(next);
            arrayList.add(new C769110TzW(duration, jLJIIJJI, jLIZIZ, uuid, C548350LVu.LIZJ(next), next.getExtra("recommend_material_id"), false));
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS69S0000000_16(26));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SlotEditComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SlotEditComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SlotEditComponent.class, "exitStateDialogApi", "getExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SlotEditComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SlotEditComponent.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SlotEditComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        A = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 246, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCE
    public final void hidePanel() {
        setState(AFLambdaS371S0000000_16.get$arr$(472));
        this.d = null;
        ((InterfaceC429780GmT) this.e.getValue(this, z[0])).zo0().LIZJ(this.x);
        hide();
        this.p = false;
        this.g.LJI(TuplesKt.to(this.f13460m, Boolean.FALSE));
        this.f13460m = null;
        float f = 0.0f;
        C767190TwQ c767190TwQ = new C767190TwQ(true, f, f, 0L, UIAreaManagerReason.SlotEdit, false, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 262120);
        ik().L40().removeObserver(this.r);
        ik().rL(null, c767190TwQ, true, null);
        ik().RC(InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_MATERIAL_REPLACE, new ALambdaS491S0200000_18(this, (SlotEditComponent) this.q, (Map<String, ClipComposer>) 250));
    }

    @Override // X.C0UCE
    public final void uI(boolean z2) {
        this.n = z2;
    }

    @Override // X.C0UCE
    public final void aD(boolean z2) {
        SlotEditScene slotEditScene = this.k;
        if (slotEditScene == null) {
            return;
        }
        if (z2) {
            show();
        } else {
            if (!this.a.isAdded(slotEditScene)) {
                return;
            }
            this.a.hide(slotEditScene);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCE
    public final void CF0(InfiniComposer composer) {
        List<ClipComposer> clips;
        Object objFirstOrNull;
        C769110TzW c769110TzW;
        String str;
        Intrinsics.checkNotNullParameter(composer, "composer");
        PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) composer.getPacks());
        if (packComposer != null && (clips = packComposer.getClips()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) clips)) != null && (c769110TzW = this.d) != null && (str = c769110TzW.LIZ) != null) {
            this.q.put(str, objFirstOrNull);
        }
    }

    public final C769110TzW s0(long j) {
        Iterator it = ((ArrayList) this.c).iterator();
        C769110TzW c769110TzW = null;
        while (it.hasNext()) {
            C769110TzW c769110TzW2 = (C769110TzW) it.next();
            long j2 = c769110TzW2.LIZJ;
            if (j2 <= j) {
                long j3 = c769110TzW2.LIZLLL;
                if (j < j3 && !c769110TzW2.LJI) {
                    c769110TzW = new C769110TzW(c769110TzW2.LIZIZ, j2, j3, c769110TzW2.LIZ, c769110TzW2.LJ, c769110TzW2.LJII, true);
                }
            }
        }
        return c769110TzW;
    }

    public final void u0(boolean z2, boolean z3) {
        if (z2) {
            ik().mj(C2402101Itx.LIZIZ);
            if (z3 && this.b.LIZLLL(InterfaceC771270U7e.class)) {
                whenReadyOrThrowInternal(this.b, InterfaceC771270U7e.class, new ALambdaS902S0100000_18(this, CameraPositionConfigMaxFrameSize.DEFAULT));
                return;
            }
            return;
        }
        ik().rW(C2402101Itx.LIZIZ);
        if (!z3 || !this.b.LIZLLL(InterfaceC771270U7e.class)) {
            return;
        }
        whenReadyOrThrowInternal(this.b, InterfaceC771270U7e.class, new ALambdaS902S0100000_18(this, 769));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0TzX] */
    public SlotEditComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = new ArrayList();
        this.e = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = new C694510R5y<>();
        this.h = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.l = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = new LinkedHashMap();
        this.r = new AObjectS286S0100000_16(this, 573);
        Context contextLJFF = C2274291DtI.LJFF(this);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f118463);
        c1drd.LIZ(C2274291DtI.LJFF(this).getString(R.string.__res_0x7f110665), new ACListenerS545S0100000_18(this, 21));
        c1drd.LIZIZ(C2274291DtI.LJFF(this).getString(R.string.__res_0x7f110667), new ACListenerS545S0100000_18(this, 22));
        this.s = CreativeStyleDialogFactory.LIZ(contextLJFF, 1311, c1drd);
        this.f13461t = AFLambdaS314S0000000_16.get$arr$(790);
        this.u = new ALambdaS849S0100000_18(this, 771);
        this.v = new ALambdaS849S0100000_18(this, 772);
        this.w = new C694510R5y<>();
        this.x = new InterfaceC429700GmL() { // from class: X.0TzX
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    if (this.a.s.isShowing()) {
                        this.a.s.dismiss();
                        return true;
                    }
                    SlotEditComponent slotEditComponent = this.a;
                    slotEditComponent.w.LJI(TuplesKt.to(slotEditComponent.f13460m, SlotEditEvent.CANCEL_EDIT_PAGE));
                    SlotEditComponent slotEditComponent2 = this.a;
                    slotEditComponent2.w.LJI(TuplesKt.to(slotEditComponent2.f13460m, SlotEditEvent.CANCEL_POPUP_SHOW));
                    SlotEditComponent slotEditComponent3 = this.a;
                    if (slotEditComponent3.o) {
                        slotEditComponent3.s.show();
                        return true;
                    }
                    slotEditComponent3.onCancel();
                    return true;
                }
                return false;
            }
        };
        this.y = "SlotEditComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCE
    public final void es0(C0QZW slotEditConfig, C0QZX slotEditBottomTabConfig, SlotEditEnterType slotEditEnterType) {
        Intrinsics.checkNotNullParameter(slotEditConfig, "slotEditConfig");
        Intrinsics.checkNotNullParameter(slotEditBottomTabConfig, "slotEditBottomTabConfig");
        Intrinsics.checkNotNullParameter(slotEditEnterType, "slotEditEnterType");
        List<C769110TzW> listT0 = t0();
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(listT0);
        Nt();
        show();
        this.g.LJI(TuplesKt.to(slotEditEnterType, Boolean.TRUE));
        this.p = true;
        this.f13460m = slotEditEnterType;
        this.w.LJI(TuplesKt.to(slotEditEnterType, SlotEditEvent.ENTER_EDIT_PAGE));
        float f = 0.0f;
        ik().rL(null, new C767190TwQ(false, TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), A, 0L, UIAreaManagerReason.SlotEdit, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, f, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 262120), true, null);
        ((InterfaceC429780GmT) this.e.getValue(this, z[0])).zo0().LIZIZ(this.x);
        ik().L40().observe(this, this.r);
        setState(new ALambdaS239S0300000_16((List) listT0, (List<C769110TzW>) slotEditConfig, (C0QZW) slotEditBottomTabConfig, (C0QZX) 315));
        if (this.b.LIZLLL(C0UCM.class)) {
            whenReadyOrThrowInternal(this.b, C0UCM.class, new ALambdaS902S0100000_18(this, 770));
        }
    }
}
