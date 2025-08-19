package com.ss.android.ugc.aweme.tools.infini.canvasbg;

import X.C0UD2;
import X.C1G59;
import X.C2003507mI;
import X.C2065707wK;
import X.C2274291DtI;
import X.C535200Ks7;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C761330Tmy;
import X.C761350Tn0;
import X.C766840Tvr;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716090RwC;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import Y.AConsumerS105S0100000_18;
import Y.AObjectS288S0100000_18;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.PinchCanvasPickColorGradient;
import com.ss.android.ugc.aweme.property.PinchCanvasVideo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackgroundData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.CanvasBackgroundDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniCanvasBackgroundComponent extends LogicComponent<InterfaceC716090RwC> implements InterfaceC716090RwC, C0UD2, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C694510R5y<Unit> c;
    public final HashMap<InterfaceC741680SwN, Boolean> d;
    public InfiniCanvasBackground e;
    public final AObjectS288S0100000_18 f;
    public final AObjectS288S0100000_18 g;

    @Override // X.InterfaceC716090RwC
    public final void aG(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C0UD2
    public final void j0() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC716090RwC
    public final C694510R5y n70() {
        return this.c;
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniCanvasBackgroundComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        x0().Ph().observe(this, this.f);
        x0().G71().observe(this, this.g);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        x0().Ph().LIZ(this.f);
        x0().G71().LIZ(this.g);
    }

    @Override // X.InterfaceC716090RwC
    public final void Gu() {
        InterfaceC741680SwN interfaceC741680SwNR5 = x0().r5();
        if (!A0(interfaceC741680SwNR5)) {
            return;
        }
        InfiniCanvasBackgroundData canvasBgData = interfaceC741680SwNR5.getData().getCanvasBgData();
        if (canvasBgData == null || canvasBgData.getList() == null) {
            C1G59.LIZJ(C761330Tmy.LIZIZ, "cur no list fetch");
            t0(interfaceC741680SwNR5, new ALambdaS491S0200000_18(interfaceC741680SwNR5, this, 133), AFLambdaS316S0000000_18.get$arr$(549));
        }
    }

    @Override // X.InterfaceC716090RwC
    public final void f01() {
        InterfaceC741680SwN interfaceC741680SwNR5 = x0().r5();
        for (InterfaceC741680SwN interfaceC741680SwN : x0().Ae().LJJIJLIJ()) {
            InfiniCanvasBackgroundData canvasBgData = interfaceC741680SwN.getData().getCanvasBgData();
            if (canvasBgData != null && canvasBgData.getList() != null) {
                InfiniCanvasBackgroundData canvasBgData2 = interfaceC741680SwN.getData().getCanvasBgData();
                if (canvasBgData2 != null) {
                    canvasBgData2.setCurIndex(canvasBgData2.getCurIndex() + 1);
                    canvasBgData2.setActionTime(System.currentTimeMillis());
                    s0(interfaceC741680SwN);
                    if (!Intrinsics.areEqual(interfaceC741680SwN, interfaceC741680SwNR5)) {
                        x0().uN0(interfaceC741680SwN, "backgroud_color");
                    }
                }
            } else {
                t0(interfaceC741680SwN, new ALambdaS241S0300000_18(interfaceC741680SwN, this, interfaceC741680SwNR5, 66), AFLambdaS316S0000000_18.get$arr$(548));
            }
        }
    }

    public static boolean z0(InterfaceC741680SwN interfaceC741680SwN) {
        return !interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().LJIIJ().isEmpty();
    }

    public InfiniCanvasBackgroundComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = new C694510R5y<>();
        this.d = new HashMap<>();
        this.f = new AObjectS288S0100000_18(this, 37);
        this.g = new AObjectS288S0100000_18(this, 36);
    }

    public static boolean A0(InterfaceC741680SwN interfaceC741680SwN) {
        if (((Boolean) PinchCanvasVideo.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (interfaceC741680SwN.getData().getOriginDataList().size() == 1) {
            int i = C535200Ks7.LIZ[interfaceC741680SwN.getData().getOriginDataList().get(0).getType().ordinal()];
            if (i != 1 && i == 2) {
                return true;
            }
        }
        return false;
    }

    public static void s0(InterfaceC741680SwN interfaceC741680SwN) {
        List<InfiniCanvasBackground> list;
        InfiniCanvasBackgroundData canvasBgData = interfaceC741680SwN.getData().getCanvasBgData();
        if (canvasBgData != null && (list = canvasBgData.getList()) != null) {
            InfiniCanvasBackgroundData canvasBgData2 = interfaceC741680SwN.getData().getCanvasBgData();
            Intrinsics.checkNotNull(canvasBgData2);
            InfiniCanvasBackground bgColor = list.get(canvasBgData2.getCurIndex() % list.size());
            CanvasBackgroundDecoration decoration = ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getEditor().LJIIJ().LLJ())).LJIIJ();
            InfiniCanvasBackground.Companion.getClass();
            Intrinsics.checkNotNullParameter(decoration, "decoration");
            Intrinsics.checkNotNullParameter(bgColor, "bgColor");
            int type = decoration.getType();
            if (type != 0) {
                if (type == 2 && bgColor.getType() == 2 && bgColor.getStartColor() == decoration.getStartColor() && bgColor.getEndColor() == decoration.getEndColor()) {
                    return;
                }
            } else if (bgColor.getType() == 0 && bgColor.getStartColor() == decoration.getStartColor()) {
                return;
            }
            for (InterfaceC732090Sgu interfaceC732090Sgu : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
                if (bgColor.getType() == 0) {
                    interfaceC732090Sgu.LJJ(bgColor.getStartColor(), null);
                } else if (bgColor.getType() == 2) {
                    interfaceC732090Sgu.LJJ(bgColor.getStartColor(), Integer.valueOf(bgColor.getEndColor()));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0116  */
    @Override // X.C0UD2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIZZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r16) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.canvasbg.InfiniCanvasBackgroundComponent.LLLIZZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer):void");
    }

    public static List u0(int i, int i2, boolean z) {
        InfiniCanvasBackground infiniCanvasBackgroundLIZ;
        if (((Boolean) PinchCanvasPickColorGradient.LIZ.getValue()).booleanValue()) {
            InfiniCanvasBackground.Companion.getClass();
            infiniCanvasBackgroundLIZ = new InfiniCanvasBackground(2, "", i, i2, "PICK");
        } else {
            InfiniCanvasBackground.Companion.getClass();
            infiniCanvasBackgroundLIZ = C761350Tn0.LIZ(i, "PICK");
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(infiniCanvasBackgroundLIZ);
            InfiniCanvasBackground.Companion.getClass();
            arrayList.add(C761350Tn0.LIZ(ViewCompat.MEASURED_STATE_MASK, "DEFAULT"));
        } else {
            InfiniCanvasBackground.Companion.getClass();
            arrayList.add(C761350Tn0.LIZ(ViewCompat.MEASURED_STATE_MASK, "DEFAULT"));
            arrayList.add(infiniCanvasBackgroundLIZ);
        }
        C2003507mI c2003507mI = C2065707wK.LIZ;
        ABManager aBManager = ABManager.getInstance();
        C2003507mI c2003507mI2 = C2065707wK.LIZ;
        C2003507mI c2003507mI3 = (C2003507mI) aBManager.getValueSafely(true, "pinch_canvas_background_base_color_list", 31744, C2003507mI.class, c2003507mI2);
        if (c2003507mI3 != null) {
            c2003507mI2 = c2003507mI3;
        }
        List<String> listLIZ = c2003507mI2.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        for (String str : listLIZ) {
            C761350Tn0 c761350Tn0 = InfiniCanvasBackground.Companion;
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            c761350Tn0.getClass();
            arrayList2.add(C761350Tn0.LIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "SETTINGS"));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final void t0(InterfaceC741680SwN interfaceC741680SwN, Function1<? super List<InfiniCanvasBackground>, Unit> function1, Function0<Unit> function0) {
        Pair<Integer, Integer> pickColor;
        Boolean bool = this.d.get(interfaceC741680SwN);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            C1G59.LIZJ(C761330Tmy.LIZIZ, "No cache but fetch ing");
            function0.invoke();
            return;
        }
        this.d.put(interfaceC741680SwN, bool2);
        InfiniCanvasBackgroundData canvasBgData = interfaceC741680SwN.getData().getCanvasBgData();
        if (canvasBgData != null && (pickColor = canvasBgData.getPickColor()) != null && pickColor.getSecond() != null) {
            InfiniCanvasBackgroundData canvasBgData2 = interfaceC741680SwN.getData().getCanvasBgData();
            Intrinsics.checkNotNull(canvasBgData2);
            Pair<Integer, Integer> pickColor2 = canvasBgData2.getPickColor();
            Intrinsics.checkNotNull(pickColor2);
            int iIntValue = pickColor2.getFirst().intValue();
            InfiniCanvasBackgroundData canvasBgData3 = interfaceC741680SwN.getData().getCanvasBgData();
            Intrinsics.checkNotNull(canvasBgData3);
            Pair<Integer, Integer> pickColor3 = canvasBgData3.getPickColor();
            Intrinsics.checkNotNull(pickColor3);
            Integer second = pickColor3.getSecond();
            Intrinsics.checkNotNull(second);
            List listU0 = u0(iIntValue, second.intValue(), false);
            this.d.put(interfaceC741680SwN, Boolean.FALSE);
            C1G59.LIZJ(C761330Tmy.LIZIZ, "fetch reuse data.pickcolor");
            function1.invoke(listU0);
            return;
        }
        C1G59.LIZJ(C761330Tmy.LIZIZ, "No cache start fetch");
        interfaceC741680SwN.getEditor().LJIIJ().LLIIII(C2274291DtI.LJFF(this), C766840Tvr.LIZ(998, 0.1f, 3, null, PreviewFrameConfig.TaskFrom.CANVAS_BACKGROUND, false, 40)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18(this, (InfiniCanvasBackgroundComponent) interfaceC741680SwN, (InterfaceC741680SwN) function1, (Function1<? super List<InfiniCanvasBackground>, Unit>) 67), 48), new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18((Function0) function0, (Function0<Unit>) this, (InfiniCanvasBackgroundComponent) interfaceC741680SwN, (InterfaceC741680SwN) 68), 48));
    }
}
