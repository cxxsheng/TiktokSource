package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor;

import X.C0R8K;
import X.C0RVP;
import X.C0U8H;
import X.C0UAC;
import X.C0UAF;
import X.C0UAL;
import X.C2301161EvX;
import X.C2301231Eve;
import X.C512720Jwx;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C707180Rhp;
import X.C707190Rhq;
import X.C707230Rhu;
import X.C707390RiA;
import X.C707430RiE;
import X.C707440RiF;
import X.C707470RiI;
import X.C707480RiJ;
import X.C707510RiM;
import X.C771750U9a;
import X.C772020UAb;
import X.C772130UAm;
import X.InterfaceC680210QfQ;
import X.InterfaceC707270Rhy;
import X.InterfaceC761440Tn9;
import Y.AComparatorS69S0000000_16;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.PlaceHolderProcessor;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.InfiniSlideConfig;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public abstract class BaseSlideLogicComponent<API extends C0UAC> extends LogicComponent<API> implements C0UAC, InterfaceC680210QfQ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13307t;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C694510R5y<C0UAF> g;
    public final C694510R5y<C772020UAb> h;
    public final C694510R5y<C772130UAm> i;
    public final C694510R5y<Unit> j;
    public final C694510R5y<C707180Rhp> k;
    public final C694510R5y<CommonUiState> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<C771750U9a> f13308m;
    public final C694510R5y<C0R8K> n;
    public final Lazy o;
    public final C680150QfK p;
    public final Lazy q;
    public final List<C0UAL> r;
    public final List<InterfaceC707270Rhy<SlipEffect>> s;

    public abstract void B0(long j);

    public boolean F0() {
        return true;
    }

    @Override // X.C0UAC
    public void cancelEffect() {
    }

    @Override // X.C0UAC
    public abstract EditInsertPropConfig oj1();

    public abstract InfiniSlideConfig u0();

    @Override // X.C0UAC
    public final C694510R5y BQ() {
        return this.j;
    }

    @Override // X.C0UAC
    public final C694510R5y K4() {
        return this.g;
    }

    @Override // X.C0UAC
    public final C694510R5y W9() {
        return this.f13308m;
    }

    @Override // X.C0UAC
    public final C694510R5y Wc() {
        return this.k;
    }

    @Override // X.C0UAC
    public final C694510R5y YY() {
        return this.n;
    }

    @Override // X.C0UAC
    public final C694510R5y ef() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0UAC
    public final C694510R5y jw() {
        return this.i;
    }

    @Override // X.C0UAC
    public final C694510R5y yG0() {
        return this.h;
    }

    public final IStickerMob A0() {
        return (IStickerMob) this.p.getValue(this, f13307t[5]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, f13307t[0]);
    }

    @Override // X.C0UAC
    public final C0RVP iR0() {
        return (C0RVP) this.o.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        ((ArrayList) this.r).clear();
    }

    public final EditEffectPanelPerfMonitor t0() {
        return (EditEffectPanelPerfMonitor) this.e.getValue(this, f13307t[3]);
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, f13307t[1]);
    }

    public final C0U8H z0() {
        return (C0U8H) this.f.getValue(this, f13307t[4]);
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        x0().Yh().observe(this, new C512720Jwx(new ALambdaS902S0100000_18(this, 563)));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BaseSlideLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BaseSlideLogicComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BaseSlideLogicComponent.class, "conflictApi", "getConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BaseSlideLogicComponent.class, "editEffectPanelPerfMonitor", "getEditEffectPanelPerfMonitor()Lcom/ss/android/ugc/gamora/editor/effectsticker/mob/EditEffectPanelPerfMonitor;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(BaseSlideLogicComponent.class, "slideGroupApi", "getSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(BaseSlideLogicComponent.class, "stickerMob", "getStickerMob()Lcom/ss/android/ugc/aweme/sticker/mob/IStickerMob;", 0);
        Reflection.property1(propertyReference1Impl6);
        f13307t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public List<InterfaceC707270Rhy<SlipEffect>> s0() {
        ArrayList arrayList = (ArrayList) this.s;
        arrayList.add(new PlaceHolderProcessor(5));
        arrayList.add(new C707440RiF(oj1(), 2));
        arrayList.add(new C707480RiJ());
        arrayList.add(new C707390RiA());
        arrayList.add(new C707470RiI());
        arrayList.add(new C707510RiM(sd()));
        arrayList.add(new C707440RiF((EditInsertPropConfig) null, 3));
        return CollectionsKt___CollectionsKt.sortedWith(this.s, new AComparatorS69S0000000_16(24));
    }

    public final void E0(C0UAL fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        ((ArrayList) this.r).add(fetcher);
    }

    public BaseSlideLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.e = C680170QfM.LIZ(diContainer, EditEffectPanelPerfMonitor.class);
        this.f = C680170QfM.LIZ(diContainer, C0U8H.class);
        this.g = new C694510R5y<>();
        this.h = new C694510R5y<>();
        this.i = new C694510R5y<>();
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        this.l = new C694510R5y<>();
        this.f13308m = new C694510R5y<>();
        this.n = new C694510R5y<>();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 562));
        this.p = C680170QfM.LIZ(diContainer, IStickerMob.class);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(789));
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    public static void D0(BaseSlideLogicComponent baseSlideLogicComponent, boolean z, boolean z2, String str, boolean z3, int i) {
        boolean z4;
        Function0<Integer> function0;
        Function1<Integer, Unit> function1;
        boolean z5 = z3;
        String enterMethod = str;
        boolean z6 = z2;
        boolean z7 = z;
        if ((i & 1) != 0) {
            z7 = false;
        }
        if ((i & 2) != 0) {
            z6 = false;
        }
        if ((i & 4) != 0) {
            enterMethod = "";
        }
        if ((i & 16) != 0) {
            z5 = false;
        }
        baseSlideLogicComponent.getClass();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ready to changeData, onlyScrollNoApply:");
        sb.append(z7);
        sb.append(", hitCache:");
        sb.append(z6);
        sb.append(", enterMethod:");
        sb.append(enterMethod);
        sb.append(", onlySetData:");
        sb.append(false);
        C707190Rhq.LIZ(StringBuilderCache.release(sb));
        C707430RiE c707430RiELIZ = new C707230Rhu(baseSlideLogicComponent.s0(), 0).LIZ(new SlideDataProcessSession(baseSlideLogicComponent.sd(), enterMethod, z6, z5, null, baseSlideLogicComponent.wB0().LJ, baseSlideLogicComponent.wB0().LJIILL, baseSlideLogicComponent.wB0().LJIILLIIL, baseSlideLogicComponent.wB0().LJIIZILJ, 976));
        ArrayList arrayList = (ArrayList) baseSlideLogicComponent.wB0().LJII;
        arrayList.clear();
        arrayList.addAll(c707430RiELIZ.LIZ);
        C2301161EvX c2301161EvX = baseSlideLogicComponent.sd().LIZLLL;
        if (c2301161EvX != null && (function1 = c2301161EvX.LJI) != null) {
            List<SlipEffect> list = baseSlideLogicComponent.wB0().LJII;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!(next instanceof C2301231Eve)) {
                    arrayList2.add(next);
                }
            }
            function1.invoke(Integer.valueOf(arrayList2.size()));
        }
        baseSlideLogicComponent.l.LJI(CommonUiState.NONE);
        C694510R5y<C707180Rhp> c694510R5y = baseSlideLogicComponent.k;
        C2301161EvX c2301161EvX2 = baseSlideLogicComponent.sd().LIZLLL;
        if (c2301161EvX2 != null && (function0 = c2301161EvX2.LIZLLL) != null && function0.invoke().intValue() >= 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        c694510R5y.LJI(new C707180Rhp(c707430RiELIZ, enterMethod, z7, false, z4, false, 32));
    }
}
