package com.ss.android.ugc.aweme.poi.content.component;

import X.AbstractC2274651Dts;
import X.AbstractC687270Qqo;
import X.AbstractC687310Qqs;
import X.C0GY5;
import X.C0R57;
import X.C1382280lxv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683750Ql8;
import X.C686210Qp6;
import X.C687340Qqv;
import X.C687430Qr4;
import X.C694440R5r;
import X.C694510R5y;
import X.HandlerC276560Alv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC686230Qp8;
import X.InterfaceC687330Qqu;
import X.InterfaceC687450Qr6;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.content.component.PoiRecordBottomTabComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.bottom.BottomTabManager;
import com.ss.android.ugc.gamora.recorder.bottom.RecordBottomTabScene;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class PoiRecordBottomTabComponent extends LogicComponent<InterfaceC686230Qp8> implements InterfaceC686230Qp8, InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f11680t;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final List<InterfaceC687450Qr6> c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final PoiRecordBottomTabComponent i;
    public final C694510R5y<C686210Qp6> j;
    public final C694510R5y k;
    public final BottomTabManager l;

    /* renamed from: m, reason: collision with root package name */
    public final RecordBottomTabScene f11681m;
    public final Lazy n;
    public final C694510R5y<Boolean> o;
    public final C694510R5y<Integer> p;
    public final C694510R5y<Integer> q;
    public boolean r;
    public boolean s;

    @Override // X.InterfaceC686230Qp8
    public final void LJJIIJ(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final void LLLLILI(int i) {
    }

    @Override // X.InterfaceC686230Qp8
    public final void Q6(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final boolean Qg() {
        return false;
    }

    @Override // X.InterfaceC686230Qp8
    public final void Z4(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC686230Qp8
    public final boolean c5() {
        return false;
    }

    @Override // X.InterfaceC686230Qp8
    public final void k7(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final void n7(boolean z) {
    }

    @Override // X.InterfaceC686230Qp8
    public final String t8() {
        return "";
    }

    @Override // X.InterfaceC686230Qp8
    public final C694510R5y R0() {
        return this.k;
    }

    @Override // X.InterfaceC686230Qp8
    public final BottomTabManager fp() {
        return this.l;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC686230Qp8
    public final String P1() {
        return this.l.LIZLLL();
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.f.getValue(this, f11680t[3]);
    }

    @Override // X.InterfaceC686230Qp8
    public final int xg() {
        return ((ArrayList) this.l.d).size();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiRecordBottomTabComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiRecordBottomTabComponent.class, "planCUiApiComponent", "getPlanCUiApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PoiRecordBottomTabComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PoiRecordBottomTabComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PoiRecordBottomTabComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PoiRecordBottomTabComponent.class, "recordPermissionComponent", "getRecordPermissionComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        f11680t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (C683750Ql8.LJ((Context) this.e.getValue(this, f11680t[2])) && !this.s) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 393));
        }
        String strP1 = P1();
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((InterfaceC687450Qr6) it.next()).onResume(strP1);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = f11680t;
        if (!C683750Ql8.LJ((Context) c680150QfK.getValue(this, kPropertyArr[2]))) {
            s0();
        }
        this.k.observe(this, new AObjectS286S0100000_16(this, 115));
        this.p.observe(this, new AObjectS286S0100000_16(this, 116));
        this.q.observe(this, new AObjectS286S0100000_16(this, 117));
        getCameraApiComponent().Vd1().observe(this, new AObjectS286S0100000_16(this, 118));
        getCameraApiComponent().Eb1().observe(this, new AObjectS286S0100000_16(this, 119));
        ((InterfaceC692890Qzs) this.g.getValue(this, kPropertyArr[4])).XG().observe(this, new AObjectS286S0100000_16(this, 120));
        ((InterfaceC692890Qzs) this.g.getValue(this, kPropertyArr[4])).yj1().observe(this, new AObjectS286S0100000_16(this, BuildConfig.VERSION_CODE));
    }

    public final void s0() {
        Object obj;
        Object next;
        this.s = true;
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((InterfaceC687330Qqu) it.next()).initialize();
        }
        this.l.LJFF(this.c, this.j);
        ArrayList arrayList = (ArrayList) this.l.d;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC687310Qqs abstractC687310Qqs = ((C687430Qr4) it2.next()).LIZIZ;
            if (abstractC687310Qqs != null) {
                C1382280lxv.LIZ(this.a, R.id.von, abstractC687310Qqs, abstractC687310Qqs.getTag());
            }
        }
        if (!this.a.isAdded(this.f11681m) && this.a.findSceneByTag("RecordBottomTabScene") == null) {
            this.a.add(R.id.von, this.f11681m, "RecordBottomTabScene");
        }
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C687430Qr4 c687430Qr4 = (C687430Qr4) it3.next();
            c687430Qr4.LIZJ.observe(C0GY5.LIZIZ(abstractC2274651Dts), new AObjectS350S0200000_16(abstractC2274651Dts, c687430Qr4, 15));
        }
        this.o.observe(abstractC2274651Dts, new AObjectS286S0100000_16(abstractC2274651Dts, 129));
        Iterator it4 = arrayList.iterator();
        while (true) {
            obj = null;
            if (it4.hasNext()) {
                next = it4.next();
                if (((C687430Qr4) next).LIZ.LIZLLL) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C687430Qr4 c687430Qr42 = (C687430Qr4) next;
        if (c687430Qr42 != null) {
            Scene sceneFindSceneByTag = abstractC2274651Dts.findSceneByTag("RecordBottomTabScene");
            Intrinsics.checkNotNull(sceneFindSceneByTag);
            AbstractC687270Qqo abstractC687270Qqo = (AbstractC687270Qqo) sceneFindSceneByTag;
            int iLLJJIJIIJIL = abstractC687270Qqo.LLJJIJIIJIL(c687430Qr42.LIZ.LIZIZ);
            if (iLLJJIJIIJIL >= 0) {
                abstractC687270Qqo.LLJJIJIL(iLLJJIJIIJIL, true);
            }
        }
        AbstractC2274651Dts abstractC2274651Dts2 = this.a;
        if (!this.r) {
            this.r = true;
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (((C687430Qr4) next2).LIZ.LIZLLL) {
                    obj = next2;
                    break;
                }
            }
            C687430Qr4 c687430Qr43 = (C687430Qr4) obj;
            if (c687430Qr43 != null) {
                Scene sceneFindSceneByTag2 = abstractC2274651Dts2.findSceneByTag("RecordBottomTabScene");
                Intrinsics.checkNotNull(sceneFindSceneByTag2);
                AbstractC687270Qqo abstractC687270Qqo2 = (AbstractC687270Qqo) sceneFindSceneByTag2;
                int iLLJJIJIIJIL2 = abstractC687270Qqo2.LLJJIJIIJIL(c687430Qr43.LIZ.LIZIZ);
                if (iLLJJIJIIJIL2 >= 0) {
                    abstractC687270Qqo2.LLJJIJIL(iLLJJIJIIJIL2, false);
                }
                this.l.LJIIIIZZ();
            }
        }
        HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
        QmiHandler.setName2(handlerC276560Alv, "PoiRecordBottomTabComponent_initBottomTabs");
        handlerC276560Alv.post(new Runnable() { // from class: X.0Qqx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiRecordBottomTabComponent poiRecordBottomTabComponent = this.a;
                RecordPermissionComponent recordPermissionComponent = (RecordPermissionComponent) poiRecordBottomTabComponent.h.getValue(poiRecordBottomTabComponent, PoiRecordBottomTabComponent.f11680t[5]);
                if (recordPermissionComponent != null) {
                    recordPermissionComponent.cp(true);
                }
            }
        });
    }

    @Override // X.InterfaceC686230Qp8
    public final void LJJJLIIL(boolean z) {
        this.o.LJI(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC686230Qp8
    public final View f5(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.l.LIZIZ(tag);
    }

    @Override // X.InterfaceC686230Qp8
    public final void LLZZZIL(C0R57 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((C694440R5r) this.n.getValue()).onEvent(event);
    }

    @Override // X.InterfaceC686230Qp8
    public final void E6(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        BottomTabManager.LJII(this.l, tag, false, i, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiRecordBottomTabComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, List<? extends InterfaceC687450Qr6> bottoms) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bottoms, "bottoms");
        this.a = parentScene;
        this.b = diContainer;
        this.c = bottoms;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = c680150QfKLIZ;
        C680150QfK c680150QfKLIZ2 = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        C680150QfK c680150QfKLIZ3 = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.e = c680150QfKLIZ3;
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.h = C680170QfM.LIZIZ(diContainer, RecordPermissionComponent.class);
        this.i = this;
        C694510R5y<C686210Qp6> c694510R5y = new C694510R5y<>();
        this.j = c694510R5y;
        this.k = c694510R5y;
        C694510R5y c694510R5y2 = new C694510R5y();
        C694510R5y c694510R5y3 = new C694510R5y();
        KProperty<?>[] kPropertyArr = f11680t;
        BottomTabManager bottomTabManager = new BottomTabManager((FragmentActivity) c680150QfKLIZ3.getValue(this, kPropertyArr[2]), diContainer, (C687340Qqv) null, 12);
        this.l = bottomTabManager;
        this.f11681m = new RecordBottomTabScene((ShortVideoContext) c680150QfKLIZ.getValue(this, kPropertyArr[0]), bottomTabManager, ((InterfaceC684500QmL) c680150QfKLIZ2.getValue(this, kPropertyArr[1])).rw(), c694510R5y2, c694510R5y3);
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 394));
        this.o = new C694510R5y<>();
        this.p = new C694510R5y<>();
        this.q = new C694510R5y<>();
    }
}
