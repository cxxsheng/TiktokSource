package com.ss.android.ugc.aweme.core;

import X.C0G3X;
import X.C1391640mD1;
import X.C1391650mD2;
import X.C1391670mD4;
import X.C1391810mDI;
import X.C1391850mDM;
import X.C1391880mDP;
import X.C1391890mDQ;
import X.C1392110mDm;
import X.C1392430mEI;
import X.C700970RUu;
import X.InterfaceC1391570mCu;
import X.InterfaceC1391900mDR;
import X.InterfaceC1392410mEG;
import X.InterfaceC698250RKi;
import X.InterfaceC698290RKm;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Supplier;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.core.CKBeautyDataFetcher;
import com.ss.android.ugc.aweme.request.BeautyPanelDataStrategy;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CKBeautyDataFetcher implements InterfaceC698290RKm {
    public final C1391850mDM LIZ;
    public final C1391890mDQ LIZIZ;
    public final Supplier<String> LIZJ;
    public final Boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;

    @Override // X.InterfaceC698290RKm
    public final void LIZ() {
        LJ().LIZ();
    }

    public final InterfaceC1391900mDR LJ() {
        if (this.LJIIJ) {
            if (this.LIZ.LJIJI) {
                return (C1391880mDP) this.LJIIIIZZ.getValue();
            }
            return (C1392430mEI) this.LJIIIZ.getValue();
        }
        if (this.LIZ.LJIILJJIL) {
            return (C1392430mEI) this.LJIIIZ.getValue();
        }
        return (C1391880mDP) this.LJIIIIZZ.getValue();
    }

    public final C1391640mD1 LJFF(Effect effect) {
        C1391650mD2 c1391650mD2;
        C1391670mD4 c1391670mD4;
        try {
            c1391650mD2 = (C1391650mD2) this.LIZIZ.LIZLLL.fromJson(effect.getExtra(), C1391650mD2.class);
            if (c1391650mD2 == null) {
                c1391650mD2 = new C1391650mD2(false, null, false, false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.co.ck", "paitex", "java/lang/Exception", ProfileManager.VERSION);
            c1391650mD2 = new C1391650mD2(false, null, false, false);
        }
        try {
            if (this.LIZ.LIZLLL && effect.getComposerParams().length() > 0) {
                Object objFromJson = this.LIZIZ.LIZLLL.fromJson(effect.getComposerParams(), new TypeToken<ArrayList<C1392110mDm>>() { // from class: X.0mD7
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                c1391670mD4 = new C1391670mD4(null, (List) objFromJson);
            } else {
                String strLIZ = c1391650mD2.LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    c1391670mD4 = (C1391670mD4) this.LIZIZ.LIZLLL.fromJson(c1391650mD2.LIZ(), C1391670mD4.class);
                } else {
                    c1391670mD4 = new C1391670mD4(null, null);
                }
            }
            Intrinsics.checkNotNull(c1391670mD4);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.co.ck", "pacatite", "java/lang/Exception", ProfileManager.VERSION);
            c1391670mD4 = new C1391670mD4(null, null);
        }
        if (C0G3X.LIZ(effect)) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = effect.getChildEffects().iterator();
            while (it.hasNext()) {
                arrayList.add(LJFF((Effect) it.next()));
            }
            return new C1391640mD1(effect, c1391650mD2, arrayList, c1391670mD4, null, 16);
        }
        return new C1391640mD1(effect, c1391650mD2, null, c1391670mD4, null, 20);
    }

    @Override // X.InterfaceC698290RKm
    public final void LIZIZ(InterfaceC698250RKi callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        BeautyPanelDataStrategy beautyPanelDataStrategy = (BeautyPanelDataStrategy) this.LJI.getValue();
        C1391850mDM c1391850mDM = this.LIZ;
        boolean zLIZ = beautyPanelDataStrategy.LIZ(c1391850mDM.LIZ, c1391850mDM.LJIILJJIL);
        if (zLIZ) {
            ThreadExtensionKt.LIZIZ(new ALambdaS860S0100000_29(this, 234));
        }
        if (LJ() instanceof C1391880mDP) {
            ((Keva) ((BeautyPanelDataStrategy) this.LJI.getValue()).LIZ.getValue()).clear();
        } else {
            BeautyPanelDataStrategy beautyPanelDataStrategy2 = (BeautyPanelDataStrategy) this.LJI.getValue();
            int i = this.LIZ.LIZ;
            if (i >= 0) {
                ((Keva) beautyPanelDataStrategy2.LIZ.getValue()).storeInt("last_beauty_group", i);
            } else {
                beautyPanelDataStrategy2.getClass();
            }
        }
        C1391850mDM c1391850mDM2 = this.LIZ;
        boolean z2 = true;
        boolean z3 = false;
        if (c1391850mDM2.LJIILL && !this.LJIIJ && !zLIZ) {
            z = true;
        } else {
            z = false;
        }
        if (c1391850mDM2.LJIJ) {
            if (z && this.LIZIZ.LIZ.invoke().LJJIZ(LJ().LIZIZ())) {
                z3 = true;
            }
            z = z3;
        }
        C1391850mDM c1391850mDM3 = this.LIZ;
        if (!c1391850mDM3.LJIILLIIL) {
            z2 = z;
        }
        InterfaceC1391570mCu interfaceC1391570mCu = this.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJIIJJI(c1391850mDM3.LIZ, 0L, z2, 0, "start", "");
        }
        C1391810mDI c1391810mDI = new C1391810mDI(z2, this, callback);
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreFetchBeautyData# queryBeautyData ing: ");
        sb.append(this.LIZ.LIZ);
        sb.append(" region:");
        sb.append(this.LIZ.LIZIZ);
        sb.append(" useCache:");
        sb.append(z2);
        sb.append(" opti:");
        sb.append(LJ() instanceof C1392430mEI);
        sb.append(" thread=");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", isGlobalQuery=");
        sb.append(this.LIZ.LJIJJ);
        sb.append(", isForceCache=");
        sb.append(this.LIZ.LJIILLIIL);
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        if (z2) {
            LJ().LIZLLL(c1391810mDI);
        } else {
            LJ().LIZJ(c1391810mDI);
        }
    }

    public final Map LIZLLL(Boolean bool, boolean z) {
        int i;
        if (this.LIZ.LJIILJJIL) {
            if (LJ() instanceof C1392430mEI) {
                i = 1;
            } else {
                i = 2;
            }
        } else {
            i = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enable_optimize", String.valueOf(i));
        linkedHashMap.put("try_again", String.valueOf(this.LJIIJ));
        linkedHashMap.put("is_cache", String.valueOf(z));
        linkedHashMap.put("ab_group", String.valueOf(this.LIZ.LIZ));
        linkedHashMap.put("region", String.valueOf(this.LIZ.LIZIZ));
        linkedHashMap.put("is_global", String.valueOf(this.LIZ.LJIJJ));
        if (bool != null) {
            linkedHashMap.put("is_effect_list_exist", String.valueOf(bool.booleanValue()));
        }
        return linkedHashMap;
    }

    public final void LIZJ(final String str, final InterfaceC698250RKi interfaceC698250RKi, final boolean z) {
        if (!this.LJIIJ && !this.LIZ.LJIILLIIL) {
            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dealFail try again msg:");
            sb.append(str);
            CKBeautyLog.LIZ(StringBuilderCache.release(sb));
            this.LJIIJ = true;
            LIZIZ(interfaceC698250RKi);
            return;
        }
        ((Handler) this.LJFF.getValue()).post(new Runnable() { // from class: X.0mDK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map mapLIZLLL = this.a.LIZLLL(null, z);
                InterfaceC698250RKi interfaceC698250RKi2 = interfaceC698250RKi;
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZLLL);
                mutableMap.put("msg", str);
                interfaceC698250RKi2.LIZIZ(mutableMap);
                interfaceC698250RKi.onError(str);
                CKBeautyDataFetcher cKBeautyDataFetcher = this.a;
                cKBeautyDataFetcher.LIZIZ.LIZIZ.LJI(1, cKBeautyDataFetcher.LJ().LIZIZ(), str, this.a.LJIIJJI, mapLIZLLL);
                this.a.LJIIJJI = null;
                InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch data fail, group:");
                sb2.append(this.a.LIZ.LIZ);
                sb2.append(" region:");
                sb2.append(this.a.LIZ.LIZIZ);
                sb2.append(" msg:");
                sb2.append(str);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb2));
            }
        });
    }

    public /* synthetic */ CKBeautyDataFetcher(C1391850mDM c1391850mDM, C1391890mDQ c1391890mDQ, C700970RUu c700970RUu, int i) {
        this(c1391850mDM, c1391890mDQ, (i & 4) != 0 ? null : c700970RUu, (Boolean) null);
    }

    public CKBeautyDataFetcher(C1391850mDM abBeautyConfig, C1391890mDQ providerConfig, Supplier<String> supplier, Boolean bool) {
        Intrinsics.checkNotNullParameter(abBeautyConfig, "abBeautyConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        this.LIZ = abBeautyConfig;
        this.LIZIZ = providerConfig;
        this.LIZJ = supplier;
        this.LIZLLL = bool;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(238));
        this.LJFF = LazyKt__LazyJVMKt.lazy((CKBeautyDataFetcher$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.core.CKBeautyDataFetcher$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CKBeautyDataFetcher$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(239));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 232));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 231));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 233));
    }
}
