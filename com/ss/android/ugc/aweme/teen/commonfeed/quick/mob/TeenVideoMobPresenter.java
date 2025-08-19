package com.ss.android.ugc.aweme.teen.commonfeed.quick.mob;

import X.AbstractC1304120jvr;
import X.C1305840jyd;
import X.C1309090k3s;
import X.C1311360k7X;
import X.C1311630k7y;
import X.C1311640k7z;
import X.InterfaceC1304110jvq;
import X.InterfaceC1308480k2t;
import Y.ACallableS123S0200000_28;
import Y.AObjectS165S0100000_28;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenVideoMobPresenter extends AbstractC1304120jvr {
    public final TeenAmeBaseFragment LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public InterfaceC1304110jvq LJI;
    public Aweme LJII;
    public String LJIIIIZZ;
    public final HashMap<String, Boolean> LJIIIZ;
    public final HashMap<String, Boolean> LJIIJ;
    public final Lazy LJIIJJI;
    public AObjectS165S0100000_28 LJIIL;
    public final C1311630k7y LJIILIIL;

    public /* synthetic */ TeenVideoMobPresenter() {
        throw null;
    }

    @Override // X.AbstractC1304120jvr
    public final long LIZIZ() {
        long j;
        Iterator it = ((ConcurrentHashMap) this.LJIIJJI.getValue()).entrySet().iterator();
        while (true) {
            j = 0;
            if (!it.hasNext()) {
                break;
            }
            long jLongValue = ((Number) ((Map.Entry) it.next()).getValue()).longValue();
            if (jLongValue > 0) {
                j = jLongValue;
                break;
            }
        }
        return SystemClock.elapsedRealtime() - j;
    }

    @Override // X.AbstractC1304120jvr
    public final void LIZJ() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        InterfaceC1304110jvq interfaceC1304110jvq;
        Aweme awemeLJLLI;
        String str = this.LJIIIIZZ;
        if (str != null) {
            Boolean bool = this.LJIIIZ.get(str);
            this.LJIIIZ.put(str, Boolean.FALSE);
            this.LJIIIZ.remove(str);
            this.LJIIJ.remove(str);
            if (bool != null && bool.booleanValue() && (interfaceC1304110jvq = this.LJI) != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                Task.call(new ACallableS123S0200000_28(awemeLJLLI, this, 20), MobClickHelper.getExecutorService());
            }
        }
        this.LJI = null;
        this.LJII = null;
        this.LJIIIZ.clear();
        this.LJIIJ.clear();
        C1305840jyd c1305840jyd = (C1305840jyd) this.LIZLLL.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LJIIL(this.LJIILIIL);
        }
    }

    @Override // X.AbstractC1304120jvr
    public final void LIZ(InterfaceC1304110jvq mobPlayedSource) {
        C1311360k7X c1311360k7X;
        QLiveData<Pair<String, Integer>> qLiveData;
        InterfaceC1308480k2t interfaceC1308480k2t;
        Intrinsics.checkNotNullParameter(mobPlayedSource, "mobPlayedSource");
        this.LJI = mobPlayedSource;
        C1305840jyd c1305840jyd = (C1305840jyd) this.LIZLLL.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LJIIJ(this.LJIILIIL);
        }
        if (this.LJIIL == null && (c1311360k7X = (C1311360k7X) this.LJFF.getValue()) != null && (qLiveData = c1311360k7X.d) != null) {
            TeenAmeBaseFragment teenAmeBaseFragment = this.LIZIZ;
            AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(this, 145);
            this.LJIIL = aObjectS165S0100000_28;
            qLiveData.observe(teenAmeBaseFragment, aObjectS165S0100000_28);
        }
    }

    public final void LIZLLL(Aweme aweme) {
        Long l;
        String str;
        String aid = aweme.getAid();
        if (aid != null && (l = (Long) ((ConcurrentHashMap) this.LJIIJJI.getValue()).get(aid)) != null) {
            long jLongValue = l.longValue();
            if (jLongValue != 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - jLongValue;
                ((ConcurrentHashMap) this.LJIIJJI.getValue()).remove(aid);
                C1311640k7z.LIZJ = String.valueOf(jElapsedRealtime);
                MobParams mobParams = this.LIZ;
                if (this.LIZJ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C1309090k3s.LJII(aweme, mobParams, jElapsedRealtime, str, null, null, 48);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenVideoMobPresenter(TeenAmeBaseFragment fragment, boolean z) {
        super(0);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = fragment;
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 748));
        this.LJ = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 746));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 747));
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new HashMap<>();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(877));
        this.LJIILIIL = new C1311630k7y(this);
    }
}
