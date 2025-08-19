package com.ss.android.ugc.aweme.tools.infini.beauty.network;

import X.C1391640mD1;
import X.C1391650mD2;
import X.C1391670mD4;
import X.C1391820mDJ;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C1392110mDm;
import X.C1392420mEH;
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
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.request.BeautyPanelDataStrategy;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMonitor;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniBeautyDataFetcher implements InterfaceC698290RKm {
    public final C1391850mDM LIZ;
    public final C1391890mDQ LIZIZ;
    public final CreationData LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC698290RKm
    public final void LIZ() {
        ((C1392420mEH) this.LJII.getValue()).LIZ();
    }

    public final C1391640mD1 LIZLLL(Effect effect) {
        C1391650mD2 c1391650mD2;
        C1391670mD4 c1391670mD4;
        try {
            c1391650mD2 = (C1391650mD2) this.LIZIZ.LIZLLL.fromJson(effect.getExtra(), C1391650mD2.class);
            if (c1391650mD2 == null) {
                c1391650mD2 = new C1391650mD2(false, null, false, false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bea.n.inf34", "paitex", "java/lang/Exception", ProfileManager.VERSION);
            c1391650mD2 = new C1391650mD2(false, null, false, false);
        }
        try {
            if (this.LIZ.LIZLLL && effect.getComposerParams().length() > 0) {
                Object objFromJson = this.LIZIZ.LIZLLL.fromJson(effect.getComposerParams(), new TypeToken<ArrayList<C1392110mDm>>() { // from class: X.0mD8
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.bea.n.inf34", "pacatite", "java/lang/Exception", ProfileManager.VERSION);
            c1391670mD4 = new C1391670mD4(null, null);
        }
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (1 == effect.getEffectType()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = effect.getChildEffects().iterator();
            while (it.hasNext()) {
                arrayList.add(LIZLLL((Effect) it.next()));
            }
            return new C1391640mD1(effect, c1391650mD2, arrayList, c1391670mD4, null, 16);
        }
        return new C1391640mD1(effect, c1391650mD2, null, c1391670mD4, null, 20);
    }

    @Override // X.InterfaceC698290RKm
    public final void LIZIZ(InterfaceC698250RKi callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        BeautyPanelDataStrategy beautyPanelDataStrategy = (BeautyPanelDataStrategy) this.LJFF.getValue();
        C1391850mDM c1391850mDM = this.LIZ;
        boolean zLIZ = beautyPanelDataStrategy.LIZ(c1391850mDM.LIZ, c1391850mDM.LJIILJJIL);
        if (zLIZ) {
            ThreadExtensionKt.LIZIZ(new ALambdaS860S0100000_29(this, 832));
        }
        BeautyPanelDataStrategy beautyPanelDataStrategy2 = (BeautyPanelDataStrategy) this.LJFF.getValue();
        int i = this.LIZ.LIZ;
        if (i >= 0) {
            ((Keva) beautyPanelDataStrategy2.LIZ.getValue()).storeInt("last_beauty_group", i);
        } else {
            beautyPanelDataStrategy2.getClass();
        }
        C1391850mDM c1391850mDM2 = this.LIZ;
        boolean z2 = true;
        boolean z3 = false;
        if (c1391850mDM2.LJIILL && !this.LJIIIIZZ && !zLIZ) {
            z = true;
        } else {
            z = false;
        }
        if (c1391850mDM2.LJIJ) {
            if (z && this.LIZIZ.LIZ.invoke().LJJIZ(((C1392420mEH) this.LJII.getValue()).LIZIZ)) {
                z3 = true;
            }
            z = z3;
        }
        if (!this.LIZ.LJIILLIIL) {
            z2 = z;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfiniBeautyMonitor.LIZJ(this.LIZJ, "start", this.LIZ.LIZ, z2, 0L, 0, "");
        C1391820mDJ c1391820mDJ = new C1391820mDJ(z2, this, jCurrentTimeMillis, callback);
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreFetchBeautyData# queryBeautyData ing: ");
        sb.append(this.LIZ.LIZ);
        sb.append(" region:");
        sb.append(this.LIZ.LIZIZ);
        sb.append(" useCache:");
        sb.append(z2);
        sb.append(" thread=");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", isGlobalQuery=");
        sb.append(this.LIZ.LJIJJ);
        sb.append(", isForceCache=");
        sb.append(this.LIZ.LJIILLIIL);
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        if (z2) {
            ((C1392420mEH) this.LJII.getValue()).LIZLLL(c1391820mDJ);
        } else {
            ((C1392420mEH) this.LJII.getValue()).LIZJ(c1391820mDJ);
        }
    }

    public final void LIZJ(final String str, final InterfaceC698250RKi interfaceC698250RKi, boolean z) {
        if (!this.LJIIIIZZ && !this.LIZ.LJIILLIIL) {
            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dealFail try again msg:");
            sb.append(str);
            CKBeautyLog.LIZ(StringBuilderCache.release(sb));
            this.LJIIIIZZ = true;
            LIZIZ(interfaceC698250RKi);
            return;
        }
        ((Handler) this.LJ.getValue()).post(new Runnable() { // from class: X.0mDL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC698250RKi.onError(str);
                this.getClass();
                InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch data fail, group:");
                sb2.append(this.LIZ.LIZ);
                sb2.append(" region:");
                sb2.append(this.LIZ.LIZIZ);
                sb2.append(" msg:");
                sb2.append(str);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb2));
            }
        });
    }

    public InfiniBeautyDataFetcher(C1391850mDM abBeautyConfig, C1391890mDQ providerConfig, CreationData creationData) {
        Intrinsics.checkNotNullParameter(abBeautyConfig, "abBeautyConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = abBeautyConfig;
        this.LIZIZ = providerConfig;
        this.LIZJ = creationData;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(622));
        this.LJ = LazyKt__LazyJVMKt.lazy((InfiniBeautyDataFetcher$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.network.InfiniBeautyDataFetcher$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "InfiniBeautyDataFetcher$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(623));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 830));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 831));
    }
}
