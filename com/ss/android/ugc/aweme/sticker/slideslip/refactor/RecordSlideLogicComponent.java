package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.C0G6E;
import X.C0RHL;
import X.C2301191Eva;
import X.C357601Kh;
import X.C405840Fox;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680270QfW;
import X.C694510R5y;
import X.C707140Rhl;
import X.C707180Rhp;
import X.C707190Rhq;
import X.C707220Rht;
import X.C707230Rhu;
import X.C707340Ri5;
import X.C707390RiA;
import X.C707430RiE;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC685800QoR;
import X.InterfaceC687550QrG;
import X.InterfaceC688380Qsb;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import X.InterfaceC700130RRo;
import X.InterfaceC706950RhS;
import X.InterfaceC707270Rhy;
import Y.AObjectS154S0100000_16;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipMob;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessorPriority;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.PlaceHolderProcessor;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class RecordSlideLogicComponent extends LogicComponent<InterfaceC706950RhS> implements InterfaceC706950RhS, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] F;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final RecordSlideLogicComponent$actionConfig$1 D;
    public boolean E;
    public final ObjectContainer a;
    public final RecordSlideLogicComponent b;
    public final C680150QfK c;
    public final C680270QfW d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Set<String> h;
    public final C694510R5y<C357601Kh> i;
    public final MutableLiveData<Unit> j;
    public final C694510R5y<CommonUiState> k;
    public final C694510R5y<C707180Rhp> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Unit> f12828m;
    public final C694510R5y<C405840Fox> n;
    public final C694510R5y<Unit> o;
    public final C694510R5y<SlipEffect.SlipHotEffect> p;
    public final List<SlipEffect.SlipHotEffect> q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public AObjectS154S0100000_16 f12829t;
    public final Keva u;
    public long v;
    public boolean w;
    public boolean x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC706950RhS
    public final C694510R5y K4() {
        return this.i;
    }

    @Override // X.InterfaceC706950RhS
    public final C694510R5y Rj() {
        return this.f12828m;
    }

    @Override // X.InterfaceC706950RhS
    public final C694510R5y Wc() {
        return this.l;
    }

    @Override // X.InterfaceC706950RhS
    public final C694510R5y cG0() {
        return this.n;
    }

    @Override // X.InterfaceC706950RhS
    public final C694510R5y ef() {
        return this.k;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC706950RhS
    public final C694510R5y ho0() {
        return this.o;
    }

    @Override // X.InterfaceC706950RhS
    public final IActionConfig o4() {
        return this.D;
    }

    @Override // X.InterfaceC706950RhS
    public final MutableLiveData rY0() {
        return this.j;
    }

    @Override // X.InterfaceC706950RhS
    public final C694510R5y vb0() {
        return this.p;
    }

    @Override // X.InterfaceC706950RhS
    public final C707140Rhl JO0() {
        return (C707140Rhl) this.B.getValue();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, F[0]);
    }

    @Override // X.InterfaceC706950RhS
    public final C2301191Eva sd() {
        return (C2301191Eva) this.C.getValue();
    }

    public final InterfaceC692890Qzs x0() {
        return (InterfaceC692890Qzs) this.e.getValue(this, F[2]);
    }

    public final C0RHL z0() {
        return (C0RHL) this.d.getValue(this, F[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordSlideLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordSlideLogicComponent.class, "stickerComponent", "getStickerComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordSlideLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordSlideLogicComponent.class, "dockBarApiComponent", "getDockBarApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/DockBarApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordSlideLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordSlideLogicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordSlideLogicComponent.class, "newBottomTabRootApi", "getNewBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RecordSlideLogicComponent.class, "iStickerMob", "getIStickerMob()Lcom/ss/android/ugc/aweme/sticker/mob/IStickerMob;", 0);
        Reflection.property1(propertyReference1Impl8);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final void s0() {
        boolean z;
        String first;
        int iIntValue;
        InterfaceC700130RRo interfaceC700130RRoB;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        if (JO0().LJIJI) {
            return;
        }
        JO0().LJIJI = true;
        long jLJII = SlideSlipBottomStickerExperiment.LIZIZ().LJII();
        if (jLJII > -1 && System.currentTimeMillis() - this.u.getLong("list_cache_interval", 0L) < jLJII) {
            z = true;
        } else {
            z = false;
        }
        String strInvoke = sd().LIZ.LJI.invoke();
        if (strInvoke != null && !StringsKt__StringsKt.isBlank(strInvoke)) {
            String strInvoke2 = sd().LIZ.LJI.invoke();
            Intrinsics.checkNotNull(strInvoke2);
            first = strInvoke2;
        } else {
            first = sd().LIZ.LJIIIIZZ.invoke().getFirst();
        }
        LiveData<LiveDataWrapper<CategoryEffectModel>> liveDataT0 = null;
        if (sd().LIZ.LIZJ.invoke().booleanValue()) {
            this.s = true;
            if (JO0().LJIJJ == 0) {
                iIntValue = sd().LIZ.LIZLLL.invoke().intValue();
            } else {
                iIntValue = sd().LIZ.LJ.invoke().intValue();
            }
            if (JO0().LJIJJ != 0) {
                z = false;
            }
            C0RHL c0rhlZ0 = z0();
            if (c0rhlZ0 != null && (interfaceC700130RRoB = c0rhlZ0.B()) != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) != null && (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) != null) {
                liveDataT0 = c0g6eLJIIIZ.LIZIZ(true, z, first, JO0().LJIJJ, JO0().LJIJJLI, JO0().LJIL, iIntValue, null);
            }
        } else {
            liveDataT0 = t0(this, first, z, null, 10);
        }
        AObjectS154S0100000_16 aObjectS154S0100000_16 = this.f12829t;
        if (aObjectS154S0100000_16 != null) {
            Intrinsics.checkNotNull(aObjectS154S0100000_16, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
        } else {
            aObjectS154S0100000_16 = new AObjectS154S0100000_16(this, 17);
            this.f12829t = aObjectS154S0100000_16;
            Intrinsics.checkNotNull(aObjectS154S0100000_16, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
        }
        if (liveDataT0 != null) {
            liveDataT0.removeObserver(aObjectS154S0100000_16);
            liveDataT0.observe(this, aObjectS154S0100000_16);
        }
    }

    @Override // X.InterfaceC706950RhS
    public final void LJLIIL(String str) {
        this.D.LJLIIL("left");
    }

    public final void B0(boolean z) {
        this.r = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNeedRefresh = ");
        sb.append(this.r);
        C707190Rhq.LIZ(StringBuilderCache.release(sb));
    }

    public RecordSlideLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = new C680270QfW(diContainer);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC688380Qsb.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.g = C680170QfM.LIZIZ(diContainer, IStickerMob.class);
        this.h = new LinkedHashSet();
        this.i = new C694510R5y<>();
        this.j = new MutableLiveData<>();
        this.k = new C694510R5y<>();
        this.l = new C694510R5y<>();
        this.f12828m = new C694510R5y<>();
        this.n = new C694510R5y<>();
        this.o = new C694510R5y<>();
        this.p = new C694510R5y<>();
        this.q = new ArrayList();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("slide_slip", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.u = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        this.x = true;
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(716));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 868));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(478));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 867));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 873));
        this.D = new RecordSlideLogicComponent$actionConfig$1(this);
    }

    public static final void A0(RecordSlideLogicComponent recordSlideLogicComponent, LiveDataWrapper<CategoryEffectModel> liveDataWrapper) {
        boolean zIsCache;
        CategoryEffectModel categoryEffectModel = liveDataWrapper.LIZ;
        if (categoryEffectModel != null) {
            zIsCache = categoryEffectModel.isCache();
        } else {
            zIsCache = false;
        }
        IPM.LIZ.LIZ(0L, "tool_perf_record_open_prop_slide_panel", new ALambdaS80S0110000_9(zIsCache, (boolean) liveDataWrapper, (LiveDataWrapper<CategoryEffectModel>) 25));
        if (zIsCache && WeakNetworkRecordEffectLoadConfig.LIZ().isNotUpdateCursorWhenCache()) {
            recordSlideLogicComponent.JO0().LJIJJ++;
            recordSlideLogicComponent.s = false;
        } else if (recordSlideLogicComponent.sd().LIZ.LIZJ.invoke().booleanValue() && recordSlideLogicComponent.s) {
            recordSlideLogicComponent.JO0().LJIJJ++;
            CategoryEffectModel categoryEffectModel2 = liveDataWrapper.LIZ;
            if (categoryEffectModel2 != null) {
                recordSlideLogicComponent.JO0().LJIJJLI = categoryEffectModel2.getCursor();
                recordSlideLogicComponent.JO0().LJIL = categoryEffectModel2.getSortingPosition();
            }
            recordSlideLogicComponent.s = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    @Override // X.InterfaceC706950RhS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zr0(java.lang.String r15, com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource r16) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent.Zr0(java.lang.String, com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource):void");
    }

    public static void u0(final RecordSlideLogicComponent recordSlideLogicComponent, boolean z, boolean z2, int i) {
        final String enterMethod;
        if ((i & 1) != 0) {
            enterMethod = "";
        } else {
            enterMethod = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        recordSlideLogicComponent.getClass();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        recordSlideLogicComponent.B0(true);
        if (z) {
            recordSlideLogicComponent.k.LJI(CommonUiState.LOADING);
        } else {
            recordSlideLogicComponent.k.LJI(CommonUiState.NONE);
            recordSlideLogicComponent.N11(enterMethod, false, false, false, true, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchStickerWithTimeMill: retryFetchData:");
        sb.append(z);
        sb.append(", scrollInAdvance:");
        sb.append(z2);
        C707190Rhq.LIZ(StringBuilderCache.release(sb));
        recordSlideLogicComponent.s0();
        if (z2) {
            ((Handler) recordSlideLogicComponent.z.getValue()).postDelayed(new Runnable() { // from class: X.0Rhn
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r8 = this;
                        java.lang.String r0 = "fetch check time out"
                        X.C707190Rhq.LIZ(r0)
                        com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent r0 = r8.a
                        java.util.List<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipHotEffect> r0 = r0.q
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        boolean r0 = r0.isEmpty()
                        r0 = r0 ^ 1
                        r3 = 0
                        if (r0 == 0) goto L36
                        com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent r1 = r8.a
                        boolean r0 = r1.r
                        if (r0 == 0) goto L36
                        java.lang.String r2 = r2
                        r4 = r3
                        r5 = r3
                        r6 = r3
                        r7 = r3
                        r1.N11(r2, r3, r4, r5, r6, r7)
                        java.lang.String r0 = "fetch check time out, directly refresh data"
                        X.C707190Rhq.LIZ(r0)
                        com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent r0 = r8.a
                        r0.B0(r3)
                    L2d:
                        com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent r0 = r8.a
                        X.0Rhl r0 = r0.JO0()
                        r0.LJIJI = r3
                        return
                    L36:
                        com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent r0 = r8.a
                        boolean r0 = r0.r
                        if (r0 == 0) goto L2d
                        java.lang.String r0 = "fetch check time out, show error View"
                        X.C707190Rhq.LIZ(r0)
                        com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent r0 = r8.a
                        X.0R5y<com.ss.android.ugc.tools.view.widget.state.CommonUiState> r1 = r0.k
                        com.ss.android.ugc.tools.view.widget.state.CommonUiState r0 = com.ss.android.ugc.tools.view.widget.state.CommonUiState.ERROR
                        r1.LJI(r0)
                        com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent r0 = r8.a
                        r0.B0(r3)
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC707160Rhn.run():void");
                }
            }, 5000L);
        }
    }

    public static LiveData t0(RecordSlideLogicComponent recordSlideLogicComponent, String str, boolean z, Map map, int i) {
        boolean z2;
        InterfaceC700130RRo interfaceC700130RRoB;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        C0RHL c0rhlZ0 = recordSlideLogicComponent.z0();
        if (c0rhlZ0 == null || (interfaceC700130RRoB = c0rhlZ0.B()) == null || (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRoB.LJJIJIIJIL()) == null || (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) == null) {
            return null;
        }
        return c0g6eLJIIIZ.LJIJJ(map, str, z2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC706950RhS
    public final void N11(String enterMethod, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        final InterfaceC700130RRo interfaceC700130RRoB;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ready to changeData, onlyScrollNoApply:");
        sb.append(z);
        sb.append(", hitCache:");
        sb.append(z2);
        sb.append(", enterMethod:");
        sb.append(enterMethod);
        sb.append(", onlySetData:");
        sb.append(z3);
        C707190Rhq.LIZ(StringBuilderCache.release(sb));
        SlideDataProcessSession slideDataProcessSession = new SlideDataProcessSession(sd(), enterMethod, z2, z4, JO0().LJIJ, JO0().LJ, null, null, null, 8128);
        int i = 7;
        InterfaceC707270Rhy[] interfaceC707270RhyArr = new InterfaceC707270Rhy[7];
        interfaceC707270RhyArr[0] = new PlaceHolderProcessor(5);
        C0RHL c0rhlZ0 = z0();
        if (c0rhlZ0 != null) {
            interfaceC700130RRoB = c0rhlZ0.B();
        } else {
            interfaceC700130RRoB = null;
        }
        final C707140Rhl c707140RhlJO0 = JO0();
        final ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 865);
        interfaceC707270RhyArr[1] = new C707220Rht(interfaceC700130RRoB, c707140RhlJO0, aLambdaS847S0100000_16) { // from class: X.0Rhr
            public final C707140Rhl LIZLLL;

            /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
            
                if (kotlin.collections.CollectionsKt___CollectionsKt.contains(r6, r4) == true) goto L54;
             */
            /* JADX WARN: Code restructure failed: missing block: B:97:0x0128, code lost:
            
                if (r0 != null) goto L98;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:100:0x012e  */
            /* JADX WARN: Removed duplicated region for block: B:156:0x035b  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x035f  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x0368  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x036a  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0379 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00b1 A[PHI: r11
              0x00b1: PHI (r11v4 com.ss.android.ugc.effectmanager.effect.model.Effect) = 
              (r11v2 com.ss.android.ugc.effectmanager.effect.model.Effect)
              (r11v8 com.ss.android.ugc.effectmanager.effect.model.Effect)
              (r11v9 com.ss.android.ugc.effectmanager.effect.model.Effect)
             binds: [B:55:0x00af, B:99:0x012c, B:100:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x00dd A[PHI: r11
              0x00dd: PHI (r11v3 com.ss.android.ugc.effectmanager.effect.model.Effect) = 
              (r11v2 com.ss.android.ugc.effectmanager.effect.model.Effect)
              (r11v4 com.ss.android.ugc.effectmanager.effect.model.Effect)
             binds: [B:55:0x00af, B:57:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x00e3  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x00ef  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x00ff  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x0126  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0128  */
            @Override // X.C707220Rht
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.effectmanager.effect.model.Effect LIZJ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect> r91) {
                /*
                    Method dump skipped, instructions count: 890
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C707200Rhr.LIZJ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession):com.ss.android.ugc.effectmanager.effect.model.Effect");
            }

            {
                Intrinsics.checkNotNullParameter(c707140RhlJO0, "slideDataManager");
                Intrinsics.checkNotNullParameter(aLambdaS847S0100000_16, "getCurrentEffect");
                this.LIZLLL = c707140RhlJO0;
            }
        };
        interfaceC707270RhyArr[2] = new C707390RiA();
        final C707140Rhl c707140RhlJO02 = JO0();
        interfaceC707270RhyArr[3] = new InterfaceC707270Rhy<SlipEffect>(c707140RhlJO02) { // from class: X.0Rhv
            public final C707140Rhl LIZ;

            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return C707490RiK.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(c707140RhlJO02, "recordSlideDataManager");
                this.LIZ = c707140RhlJO02;
            }

            @Override // X.InterfaceC707270Rhy
            public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                SlipEffect.SlipHotEffect slipHotEffect = this.LIZ.LJIIIZ;
                if (slipHotEffect != null) {
                    session.LJII.add(slipHotEffect);
                }
                return chain.LIZ(session);
            }
        };
        interfaceC707270RhyArr[4] = new InterfaceC707270Rhy<SlipEffect>() { // from class: X.0Rhx
            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return C707490RiK.LIZ();
            }

            @Override // X.InterfaceC707270Rhy
            public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                session.LJII.addAll(session.LJFF);
                return chain.LIZ(session);
            }
        };
        final ALambdaS847S0100000_16 aLambdaS847S0100000_162 = new ALambdaS847S0100000_16(this, 866);
        interfaceC707270RhyArr[5] = new InterfaceC707270Rhy<SlipEffect>(aLambdaS847S0100000_162) { // from class: X.0Rhw
            public final Function0<C2301291Evk> LIZ;

            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return C707490RiK.LIZ();
            }

            {
                this.LIZ = aLambdaS847S0100000_162;
            }

            @Override // X.InterfaceC707270Rhy
            public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
                C2301291Evk c2301291EvkInvoke;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                Function0<C2301291Evk> function0 = this.LIZ;
                if (function0 != null && (c2301291EvkInvoke = function0.invoke()) != null) {
                    session.LJII.add(c2301291EvkInvoke);
                }
                return chain.LIZ(session);
            }
        };
        final ShortVideoContext shortVideoContext = getShortVideoContext();
        interfaceC707270RhyArr[6] = new InterfaceC707270Rhy<SlipEffect>(shortVideoContext) { // from class: X.0Ri9
            public final ShortVideoContext LIZ;
            public final int LIZIZ;

            @Override // X.InterfaceC707270Rhy
            public final int getPriority() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                this.LIZ = shortVideoContext;
                this.LIZIZ = SlideDataProcessorPriority.DEFAULT_SELECTED_PRIORITY.getPriority();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x008e A[EDGE_INSN: B:63:0x008e->B:39:0x008e BREAK  A[LOOP:0: B:34:0x007f->B:65:?], SYNTHETIC] */
            @Override // X.InterfaceC707270Rhy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C707430RiE LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession r6, X.C707230Rhu r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "session"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "chain"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    T r2 = r6.LJIIIIZZ
                    r4 = 0
                    if (r2 != 0) goto L8f
                    T r0 = r6.LJIIIZ
                    com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r0 = (com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect) r0
                    if (r0 == 0) goto Le3
                    com.ss.android.ugc.effectmanager.effect.model.Effect r3 = X.C2306291F9c.LIZ(r0)
                L19:
                    java.lang.String r2 = r6.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.LIZ
                    com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
                    if (r0 == 0) goto Le0
                    com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
                    if (r0 == 0) goto Le0
                    com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera r0 = r0.getPageCamera()
                    if (r0 == 0) goto Le0
                    com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera r0 = r0.getFeature()
                    if (r0 == 0) goto Le0
                    com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect r0 = r0.getEffect()
                    if (r0 == 0) goto Le0
                    java.lang.Boolean r1 = r0.getAutoApplyEffectWithEnterMethod()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                L43:
                    java.lang.String r1 = "auto_open"
                    if (r0 == 0) goto Lab
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
                    if (r0 == 0) goto Lab
                    com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.LIZ
                    boolean r0 = r0.U
                    if (r0 == 0) goto La8
                    com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r0 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_RIGHT
                L55:
                    int[] r1 = X.C707400RiB.LIZ
                    int r0 = r0.ordinal()
                    r1 = r1[r0]
                    r0 = 1
                    if (r1 == r0) goto L9d
                    r0 = 2
                    if (r1 != r0) goto L79
                    X.1Eva r0 = r6.LIZ
                    X.1EvU r0 = r0.LIZIZ
                    kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.LIZJ
                    java.lang.Object r0 = r0.invoke()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L79
                    X.0UAZ r2 = X.C0UAZ.LIZ
                L77:
                    if (r2 != 0) goto L8f
                L79:
                    java.util.List<T> r0 = r6.LJII
                    java.util.Iterator r2 = r0.iterator()
                L7f:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L8e
                    java.lang.Object r1 = r2.next()
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect.SlipHotEffect
                    if (r0 == 0) goto L7f
                    r4 = r1
                L8e:
                    r2 = r4
                L8f:
                    java.util.List<T> r1 = r6.LJI
                    java.util.List<T> r0 = r6.LJII
                    java.util.List r1 = kotlin.collections.CollectionsKt.plus(r1, r0)
                    X.0RiE r0 = new X.0RiE
                    r0.<init>(r1, r2)
                    return r0
                L9d:
                    java.util.List<T> r0 = r6.LJII
                    java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    if (r2 != 0) goto L8f
                    X.0UAZ r2 = X.C0UAZ.LIZ
                    goto L77
                La8:
                    com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r0 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_CANCEL
                    goto L55
                Lab:
                    com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.LIZ
                    boolean r0 = X.C0RE4.LJIIIZ(r0)
                    if (r0 == 0) goto Lb8
                    if (r3 != 0) goto Lb8
                    com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r0 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_RIGHT
                    goto L55
                Lb8:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
                    if (r0 != 0) goto Ldc
                    java.lang.String r0 = "click_tap"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 != 0) goto Ldc
                    java.lang.String r0 = "recover"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 != 0) goto Ldc
                    com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.LIZ
                    boolean r0 = r0.U
                    if (r0 == 0) goto Ld8
                    com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r0 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_RIGHT
                    goto L55
                Ld8:
                    com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r0 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_NONE
                    goto L55
                Ldc:
                    com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType r0 = com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType.DEFAULT_SELECT_TYPE_CANCEL
                    goto L55
                Le0:
                    r0 = 0
                    goto L43
                Le3:
                    r3 = r4
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C707380Ri9.LIZ(com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession, X.0Rhu):X.0RiE");
            }
        };
        C707430RiE c707430RiELIZ = new C707230Rhu(CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC707270RhyArr), 0).LIZ(slideDataProcessSession);
        ArrayList arrayList = (ArrayList) JO0().LJII;
        arrayList.clear();
        arrayList.addAll(c707430RiELIZ.LIZ);
        this.k.LJI(CommonUiState.NONE);
        this.j.setValue(Unit.INSTANCE);
        JO0().LJIILLIIL = (SlipEffect.SlipHotEffect) CollectionsKt___CollectionsKt.firstOrNull((List) this.q);
        JO0().LJIILL = (SlipEffect) c707430RiELIZ.LIZIZ;
        if (this.x && enterMethod.length() > 0) {
            List<T> list = c707430RiELIZ.LIZ;
            T t2 = c707430RiELIZ.LIZIZ;
            if (C707340Ri5.LIZ == SlipBottomStatus.HORIZONTAL) {
                int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List) list, (Object) t2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("first screen count, defaultIndex = ");
                sb2.append(iIndexOf);
                C707190Rhq.LIZ(StringBuilderCache.release(sb2));
                C707340Ri5.LJFF = System.currentTimeMillis();
                if (iIndexOf + 1 < 4) {
                    i = iIndexOf + 4;
                }
                C707340Ri5.LIZJ = i;
                C707340Ri5.LIZIZ = i;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("first screen count, firstScreenIconSize = ");
                sb3.append(C707340Ri5.LIZJ);
                C707190Rhq.LIZ(StringBuilderCache.release(sb3));
            }
            this.x = false;
        }
        this.l.LJI(new C707180Rhp(c707430RiELIZ, enterMethod, z, z3, false, z5, 48));
        if (enterMethod.length() > 0) {
            SlideSlipMob.LJI(System.currentTimeMillis() - this.v, z2, enterMethod, "hot", getShortVideoContext());
            IPM.LIZ.LJI("tool_perf_record_open_prop_slide_panel", "request_prop_list_finish", null, new ALambdaS26S0010000_16(z2, 65));
        }
    }
}
