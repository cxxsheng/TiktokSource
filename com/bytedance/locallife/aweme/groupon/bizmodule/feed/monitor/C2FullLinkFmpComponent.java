package com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor;

import O.O;
import X.AnonymousClass1373;
import X.C021T;
import X.C1002490c5M;
import X.C199997136y;
import X.C1BTA;
import X.C465480I7b;
import X.C533500KpN;
import X.C547560LSt;
import X.C781130Udo;
import X.C967280bAZ;
import X.C970840bGJ;
import X.C972830bJW;
import X.C973550bKg;
import X.C974610bMO;
import X.C974970bMy;
import X.C975710bOA;
import X.C975750bOE;
import X.C976990bQE;
import X.C978470bSc;
import X.C985260bdZ;
import X.C987630bhO;
import X.C987680bhT;
import X.C988060bi5;
import X.C989900bl3;
import X.C993790brK;
import X.C997103oM;
import X.InterfaceC1013140cMX;
import X.InterfaceC1279060jHR;
import X.InterfaceC974390bM2;
import X.InterfaceC987530bhE;
import X.InterfaceC987590bhK;
import X.RunnableC987600bhL;
import android.net.Uri;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.GrouponBsrSessionManager;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponNewFulllinkFmpExp;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class C2FullLinkFmpComponent implements InterfaceC987530bhE, InterfaceC987590bhK {
    public static final C972830bJW<C2FullLinkFmpComponent> LJLJL = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(46));
    public final NearbyPageType LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public List<String> LJIIL;
    public final Lazy LJIILIIL;
    public final RunnableC987600bhL LJIILJJIL;
    public volatile boolean LJIILL;
    public volatile boolean LJIILLIIL;
    public volatile boolean LJIIZILJ;
    public volatile boolean LJIJ;
    public volatile boolean LJIJI;
    public volatile long LJIJJ;
    public volatile long LJIJJLI;
    public volatile long LJIL;
    public volatile long LJJ;
    public volatile long LJJI;
    public volatile long LJJIFFI;
    public volatile long LJJII;
    public volatile long LJJIII;
    public volatile long LJJIIJ;
    public volatile long LJJIIJZLJL;
    public volatile String LJJIIZ;
    public volatile long LJJIIZI;
    public volatile long LJJIJ;
    public volatile long LJJIJIIJI;
    public volatile String LJJIJIIJIL;
    public volatile String LJJIJIL;
    public volatile long LJJIJL;
    public volatile long LJJIJLIJ;
    public volatile long LJJIL;
    public volatile long LJJIZ;
    public volatile long LJJJ;
    public volatile long LJJJI;
    public volatile long LJJJIL;
    public volatile long LJJJJ;
    public volatile long LJJJJI;
    public volatile long LJJJJIZL;
    public volatile long LJJJJJ;
    public volatile long LJJJJJL;
    public volatile long LJJJJL;
    public volatile long LJJJJLI;
    public volatile long LJJJJLL;
    public volatile long LJJJJZ;
    public volatile long LJJJJZI;
    public volatile long LJJJLIIL;
    public volatile long LJJJLL;
    public volatile long LJJJLZIJ;
    public volatile long LJJJZ;
    public volatile boolean LJJL;
    public volatile boolean LJJLI;
    public volatile boolean LJJLIIIIJ;
    public volatile boolean LJJLIIIJ;
    public volatile boolean LJJLIIIJILLIZJL;
    public volatile Map<String, String> LJJLIIIJJI;
    public volatile Map<String, Long> LJJLIIIJJIZ;
    public volatile long LJJLIIIJL;
    public volatile long LJJLIIIJLJLI;
    public volatile long LJJLIIIJLLLLLLLZ;
    public volatile long LJJLIIJ;
    public volatile long LJJLIL;
    public final HashSet<Integer> LJJLJ;
    public long LJJLJLI;
    public long LJJLL;
    public InterfaceC987590bhK LJJZ;
    public boolean LJJZZI;
    public boolean LJJZZIII;
    public String LJL;
    public String LJLI;
    public String LJLIIIL;
    public String LJLIIL;
    public final List<String> LJLIL;
    public final List<String> LJLILLLLZI;
    public Integer LJLJI;
    public boolean LJLJJI;
    public final Map<String, String> LJLJJL;
    public final CopyOnWriteArrayList<InterfaceC974390bM2> LJLJJLL;

    @Override // X.InterfaceC987530bhE
    public final void LJIIIZ() {
        this.LJI = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIIJ() {
        this.LJIIJJI = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIIZILJ() {
        this.LJII = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJ() {
        this.LJIIJ = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJI() {
        this.LJ = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIIZ() {
        this.LJFF = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJLIIL() {
        this.LIZIZ = true;
    }

    public final C978470bSc LJFF() {
        return (C978470bSc) this.LIZJ.getValue();
    }

    public final C978470bSc LJII() {
        return (C978470bSc) this.LIZLLL.getValue();
    }

    public final Handler LJJJLZIJ() {
        return (Handler) this.LJIILIIL.getValue();
    }

    public final int LJI() {
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        return C547560LSt.LIZIZ(0, StringsKt__StringNumberConversionsKt.toIntOrNull(C973550bKg.LIZ(this.LJII, this.LJI)));
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIJ() {
        if (!this.LJIILL && this.LJIL > 0 && this.LJJ <= 0) {
            this.LJJ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIJIIJI() {
        if (!this.LJIILLIIL && this.LJJIIZI <= 0) {
            this.LJJIIZI = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJIL() {
        if (!this.LJIILLIIL && this.LJJJJZI <= 0) {
            this.LJJJJZI = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJJ() {
        if (!this.LJIILL && this.LJJIII <= 0) {
            this.LJJIII = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJL() {
        if (this.LJIJJLI <= 0) {
            this.LJIJJLI = System.currentTimeMillis();
        }
        if (this.LJLJI == null) {
            this.LJLJI = Integer.valueOf(C533500KpN.LIZ());
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJZ() {
        if (!this.LJIILLIIL && this.LJJI > 0 && this.LJJIFFI <= 0) {
            this.LJJIFFI = System.currentTimeMillis();
        }
    }

    public final long LJJJZ() {
        if (this.LJJJJ <= 0) {
            return this.LJJJJIZL;
        }
        if (this.LJJJJIZL <= 0) {
            return this.LJJJJ;
        }
        return Math.min(this.LJJJJ, this.LJJJJIZL);
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIJJ() {
        if (!this.LJIILL && this.LJIL <= 0) {
            this.LJIL = System.currentTimeMillis();
            if ((this.LJJI <= 0 || !this.LJII) && this.LJJII <= 0) {
                this.LJJII = this.LJIL;
            }
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJI() {
        if (!this.LJIILLIIL && this.LJJI <= 0) {
            this.LJJI = System.currentTimeMillis();
            if ((this.LJIL <= 0 || !this.LJI) && this.LJJII <= 0) {
                this.LJJII = this.LJJI;
            }
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIILL(long j) {
        this.LJJLJLI = j;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIILLIIL(long j) {
        this.LJJLIIJ = j;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIIJZLJL(long j) {
        this.LJJLIIIJLLLLLLLZ = j;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIL(long j) {
        this.LJJLIIIJL = j;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJIZL(long j) {
        this.LJJLIIIJLJLI = j;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJJL(long j) {
        this.LJJLIL = j;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIIJJI(List<String> mutableList) {
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
        this.LJIIL = mutableList;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJII(long j) {
        if (this.LJJJJLL <= 0) {
            this.LJJJJLL = j;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIJIIJIL(long j) {
        if (this.LJJJJLI <= 0) {
            this.LJJJJLI = j;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJ(int i) {
        this.LJJLJ.add(Integer.valueOf(i));
    }

    public final void LIZJ(long j) {
        if (this.LJJJLIIL <= 0) {
            this.LJJJLIIL = j;
            if (this.LJJJJZ > 0 && this.LJJJLL <= 0) {
                LIZLLL(j);
            }
            this.LJIILLIIL = true;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIFFI(boolean z) {
        if (!z && !this.LJIILLIIL && this.LJJIJIIJI <= 0 && this.LJJIJ > 0) {
            this.LJJIJIIJI = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJ(boolean z) {
        if (!z && !this.LJIILL && this.LJJIIJ <= 0) {
            this.LJJIIJ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJLL(boolean z) {
        if (!z && !this.LJIILLIIL && this.LJJIJ <= 0) {
            this.LJJIJ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC987590bhK
    public final Long LIZ(String cacheMode) {
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        if (Intrinsics.areEqual(cacheMode, String.valueOf(LJI()))) {
            long j = this.LJJLL;
            if (j > 0) {
                return Long.valueOf(j);
            }
            return null;
        }
        return null;
    }

    public final void LIZLLL(long j) {
        if (this.LJJJLL <= 0 && !GrouponNewFulllinkFmpExp.LIZ()) {
            this.LJJJLL = j;
            LJJLIIIJJI(j, false, null, null);
            QmiHandler.removeCallbacks2(LJJJLZIJ(), this.LJIILJJIL);
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJ(boolean z) {
        if (!this.LJIILLIIL) {
            if (z) {
                if (this.LJJIL <= 0) {
                    this.LJJIL = System.currentTimeMillis();
                    if (this.LJJJ < 0) {
                        LJJLIIIIJ(this.LJJIL);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.LJJJJIZL > 0) {
                return;
            }
            this.LJJJJIZL = System.currentTimeMillis();
            if (this.LJJJJJL > 0) {
                return;
            }
            this.LJJJJJL = this.LJJJJIZL;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIJJLI(Long l) {
        long jCurrentTimeMillis;
        if (!this.LJIILLIIL) {
            int i = this.LJIIIZ + 1;
            this.LJIIIZ = i;
            if (i >= this.LJIIIIZZ && this.LJJJLIIL <= 0) {
                if (l != null) {
                    jCurrentTimeMillis = l.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                LIZJ(jCurrentTimeMillis);
            }
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIIZI(long j) {
        if (!this.LJIILL && this.LJJJJZ <= 0) {
            this.LJJJJZ = j;
            if (this.LJJJLIIL > 0 && this.LJJJLL <= 0) {
                LIZLLL(j);
            }
            this.LJIILL = true;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIJLIJ(boolean z) {
        if (!this.LJIILL) {
            if (z) {
                if (this.LJJIJL <= 0) {
                    this.LJJIJL = System.currentTimeMillis();
                    if (this.LJJJ <= 0) {
                        LJJLIIIIJ(this.LJJIJL);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.LJJJJ > 0) {
                return;
            }
            this.LJJJJ = System.currentTimeMillis();
            if (this.LJJJJJL > 0) {
                return;
            }
            this.LJJJJJL = this.LJJJJ;
        }
    }

    public final void LJJL(long j) {
        if (this.LJJJJL <= 0) {
            this.LJJJJL = j;
            LJJLIIIJILLIZJL(j, false, null);
            C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
            if (NearbyC2FeedMemoryDetailUploadExp.LIZ(this.LIZ)) {
                C985260bdZ.LJII("after_fmp");
            }
            QmiHandler.removeCallbacks2(LJJJLZIJ(), this.LJIILJJIL);
        }
    }

    public final void LJJLIIIIJ(long j) {
        long j2;
        this.LJJJ = j;
        C970840bGJ c970840bGJ = GrouponFeedUsingSaasExperiment.LIZ;
        if (GrouponFeedUsingSaasExperiment.LIZ(this.LIZ)) {
            C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW = NearbyC2SaasFeedCacheManager.LJIJ;
            NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(this.LIZ);
            if (nearbyC2SaasFeedCacheManagerLIZ != null) {
                j2 = nearbyC2SaasFeedCacheManagerLIZ.LIZIZ;
            } else {
                C972830bJW<NearbyC2FeedCacheManager> c972830bJW2 = NearbyC2FeedCacheManager.LJIJ;
                NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(this.LIZ);
                if (nearbyC2FeedCacheManagerLIZ == null) {
                    return;
                } else {
                    j2 = nearbyC2FeedCacheManagerLIZ.LIZIZ;
                }
            }
        } else {
            C972830bJW<NearbyC2FeedCacheManager> c972830bJW3 = NearbyC2FeedCacheManager.LJIJ;
            NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ2 = C974970bMy.LIZ(this.LIZ);
            if (nearbyC2FeedCacheManagerLIZ2 == null) {
                return;
            } else {
                j2 = nearbyC2FeedCacheManagerLIZ2.LIZIZ;
            }
        }
        if (j2 > 0) {
            this.LJJJI = j2 / 1000;
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0bhL] */
    public C2FullLinkFmpComponent(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(61));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(62));
        this.LJIIIIZZ = 4;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy((C2FullLinkFmpComponent$handler$2) new Function0<Handler>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "C2FullLinkFmpComponent$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIILJJIL = new Runnable() { // from class: X.0bhL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLI(System.currentTimeMillis(), InterruptedReason.FEED_COVER_TIMEOUT);
            }
        };
        this.LJJLJ = new HashSet<>();
        this.LJLIL = new ArrayList();
        this.LJLILLLLZI = new ArrayList();
        this.LJLJJL = new LinkedHashMap();
        this.LJLJJLL = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIILJJIL(long j) {
        int i;
        JSONObject jSONObject;
        if (this.LJIJJ <= 0) {
            if (j <= 0) {
                j = System.currentTimeMillis();
            }
            this.LJIJJ = j;
        }
        if (this.LJLJI == null) {
            this.LJLJI = Integer.valueOf(C533500KpN.LIZ());
        }
        try {
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.LIZ);
            NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.LIZ);
            if (nearbyBottomDialogStructLJIIIZ != null && nearbyBottomDialogStructLJIIIZ.getHalfScreen() != null) {
                this.LJLJJL.put("current_undertake_type", UnderTakeType.HALF_SCREE.getType());
            }
            Map<String, String> map = this.LJLJJL;
            if (c993790brKLJIIL != null) {
                i = c993790brKLJIIL.LJJIJ;
            } else {
                i = 0;
            }
            map.put("first_pull_scene", String.valueOf(Math.max(i, 0)));
            if (c993790brKLJIIL != null && (jSONObject = c993790brKLJIIL.LJJJI) != null) {
                if (jSONObject.length() > 0) {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    for (String str : SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence(itKeys))) {
                        String strOptString = jSONObject.optString(str);
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            this.LJLJJL.put(str, strOptString);
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.c2f5", "initUndertakeParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIIJ(Map<String, String> map, Map<String, Long> map2) {
        this.LJJLIIIJJI = map;
        this.LJJLIIIJJIZ = map2;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIJI(long j, InterruptedReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.LJIILLIIL) {
            LJJLI(j, reason);
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJLI(long j, InterruptedReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.LJIILL) {
            LJJLI(j, reason);
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIJIL(long j, long j2) {
        if (this.LJJJLZIJ <= 0) {
            this.LJJJLZIJ = j;
        }
        if (this.LJJJZ <= 0) {
            this.LJJJZ = j2;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIZ(int i, boolean z) {
        if (!this.LJIILLIIL && i > 0 && !z) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, this.LJIIIIZZ);
            this.LJIIIIZZ = iCoerceAtMost;
            if (this.LJIIIZ >= iCoerceAtMost) {
                LIZJ(System.currentTimeMillis());
            }
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJI(long j, InterruptedReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.LJIILLIIL || !this.LJIILL || !this.LJIIZILJ || !this.LJIJ) {
            LJJLI(j, reason);
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJLL(long j, boolean z) {
        if (!this.LJIILL || !this.LJIIZILJ) {
            if (z) {
                if (this.LJJIJLIJ <= 0) {
                    this.LJJIJLIJ = j;
                    if ((this.LJJIZ > 0 || !this.LJII) && this.LJJJIL <= 0) {
                        this.LJJJIL = j;
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.LJJJJI > 0) {
                return;
            }
            this.LJJJJI = j;
            if (this.LJJJJJ <= 0) {
                return;
            }
            LJJL(j);
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIIIIZZ(String area, boolean z) {
        Intrinsics.checkNotNullParameter(area, "area");
        if (!z) {
            if (Intrinsics.areEqual(area, "2") && !this.LJJL) {
                this.LJJL = true;
            } else if (Intrinsics.areEqual(area, ProfileManager.VERSION) && !this.LJJLI) {
                this.LJJLI = true;
            }
            if (!this.LJJZZI && this.LJJL && this.LJJLI) {
                C1BTA.LIZIZ.LJFF("homepage_groupon", false, true);
                this.LJJZZI = true;
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(area, "2") && !this.LJJLIIIIJ) {
            this.LJJLIIIIJ = true;
        } else if (Intrinsics.areEqual(area, ProfileManager.VERSION) && !this.LJJLIIIJ) {
            this.LJJLIIIJ = true;
        }
        if (this.LJJZZIII || !this.LJJLIIIIJ || !this.LJJLIIIJ) {
            return;
        }
        C1BTA.LIZIZ.LJFF("homepage_groupon", true, true);
        this.LJJZZIII = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIILIIL(long j, boolean z) {
        if (!this.LJIILLIIL || !this.LJIIZILJ) {
            if (z) {
                if (this.LJJIL > 0 && this.LJJIZ <= 0) {
                    this.LJJIZ = j;
                    if ((this.LJJIJLIJ > 0 || !this.LJI) && this.LJJJIL <= 0) {
                        this.LJJJIL = j;
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.LJJJJIZL <= 0 || this.LJJJJJ > 0) {
                return;
            }
            this.LJJJJJ = j;
            QmiHandler.removeCallbacks2(LJJJLZIJ(), this.LJIILJJIL);
            LJJJLZIJ().postDelayed(this.LJIILJJIL, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            if (this.LJJJJI <= 0) {
                return;
            }
            LJJL(j);
        }
    }

    public final void LJJLI(final long j, final InterruptedReason interruptedReason) {
        if (interruptedReason != InterruptedReason.DIAMOND_SDK_FAILED && interruptedReason != InterruptedReason.PLAY_FAILED) {
            if (this.LJJL && this.LJJLI) {
                LJJJLZIJ().post(new Runnable() { // from class: X.0bhM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJLIIIJILLIZJL(j, true, interruptedReason);
                    }
                });
                this.LJJLIIIJILLIZJL = true;
            } else {
                LJJLIIIJILLIZJL(j, true, interruptedReason);
            }
        }
        if (!this.LJIJ) {
            C1BTA.LIZIZ.LJFF("homepage_groupon", false, false);
        }
        LJJLIIIJJI(j, true, interruptedReason, null);
        QmiHandler.removeCallbacks2(LJJJLZIJ(), this.LJIILJJIL);
        this.LJIILLIIL = true;
        this.LJIILL = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJZI(long j, String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.LJIILL) {
            LJJJJLI(j, InterruptedReason.DIAMOND_SDK_FAILED);
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIIL(String str, String str2, boolean z) {
        if (!z && !this.LJIILL && this.LJJIIJ > 0 && this.LJJIIJZLJL <= 0) {
            this.LJJIIJZLJL = System.currentTimeMillis();
            this.LJJIIZ = str;
            this.LJJIJIL = str2;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIII(String resFrom, String str, boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        if (z) {
            this.LJL = resFrom;
            this.LJLIIIL = str;
        } else {
            this.LJLI = resFrom;
            this.LJLIIL = str;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIJ(String schema, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            if (schema.length() == 0) {
                return;
            }
            Uri uri = Uri.parse(schema);
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (StringExtKt.isNotNullOrEmpty(queryParameter) && StringExtKt.isNotNullOrEmpty(queryParameter2)) {
                String strC = O.C("channel=", queryParameter, "&bundle=", queryParameter2);
                if (z) {
                    ((ArrayList) this.LJLIL).add(strC);
                } else if (z2) {
                    ((ArrayList) this.LJLILLLLZI).add(strC);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.c2f5", "onCardPreloadSuccess", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJLIIIJILLIZJL(long j, boolean z, InterruptedReason interruptedReason) {
        InterfaceC987590bhK interfaceC987590bhK;
        Long lLIZ;
        if (this.LJIIZILJ) {
            return;
        }
        this.LJIIZILJ = true;
        LIZIZ(LJFF(), j, z, interruptedReason);
        LJFF().LIZIZ("has_post_when_interrupt", C547560LSt.LIZ(Boolean.valueOf(this.LJJLIIIJILLIZJL)), NearbyMonitorParameterType.METRIC);
        if (LJI() <= 1 && (interfaceC987590bhK = this.LJJZ) != null && (lLIZ = interfaceC987590bhK.LIZ(String.valueOf(LJI()))) != null) {
            long jLongValue = lLIZ.longValue();
            LJFF().LIZIZ("total_time_create", String.valueOf(jLongValue), NearbyMonitorParameterType.METRIC);
            if (this.LJJLL > 0) {
                LJFF().LIZIZ("gap_with_events", String.valueOf(jLongValue - this.LJJLL), NearbyMonitorParameterType.METRIC);
            }
        }
        C978470bSc c978470bScLJFF = LJFF();
        LJJLIIIJ(this, c978470bScLJFF, "duration_response_back_to_main", this.LJJLIIJ, this.LJJLIL, null, 24);
        LJJLIIIJ(this, c978470bScLJFF, "duration_response_back_to_main_new", this.LJJLJLI, this.LJJLIL, null, 24);
        LJJLIIIJ(this, c978470bScLJFF, "duration_response_after_parse", this.LJJLIIJ, this.LJJLJLI, null, 24);
        LJJLIIIJ(this, c978470bScLJFF, "duration_app_call_pre", this.LJJLIIIJL, this.LJJLIIIJLJLI, null, 24);
        LJJLIIIJ(this, c978470bScLJFF, "duration_end_to_end", this.LJJLIIIJL, this.LJJLIL, null, 24);
        Map<String, String> map = this.LJJLIIIJJI;
        if (map != null) {
            c978470bScLJFF.LIZ(map, NearbyMonitorParameterType.METRIC);
            c978470bScLJFF.LIZIZ("duration_json_to_model", map.get("net_json_to_model_time"), NearbyMonitorParameterType.METRIC);
            c978470bScLJFF.LIZIZ("duration_pure_request", map.get("net_total_time"), NearbyMonitorParameterType.METRIC);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("app_call_start_request_time", Long.valueOf(this.LJJLIIIJL));
        linkedHashMap.put("app_repo_call_start_request_time", Long.valueOf(this.LJJLIIIJLJLI));
        linkedHashMap.put("app_dito_parse_start_time", Long.valueOf(this.LJJLIIIJLLLLLLLZ));
        linkedHashMap.put("app_dito_parse_end_time", Long.valueOf(this.LJJLIIJ));
        linkedHashMap.put("app_response_back_to_main_time", Long.valueOf(this.LJJLIL));
        linkedHashMap.put("app_response_after_parse_end_time", Long.valueOf(this.LJJLJLI));
        Map<String, Long> map2 = this.LJJLIIIJJIZ;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
            Long l = map2.get("net_app_request_start_time");
            if (l != null && l.longValue() > 0) {
                LJJLIIIJ(this, c978470bScLJFF, "duration_net_call_pre", this.LJJLIIIJLJLI, l.longValue(), null, 24);
            }
        }
        try {
            Result.m1866constructorimpl((C978470bSc) c978470bScLJFF.LIZIZ("timestamp_log", C021T.LIZJ(linkedHashMap), NearbyMonitorParameterType.METRIC));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.c2f5", "trirfm", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJFF().LJ();
        Iterator<InterfaceC974390bM2> it = this.LJLJJLL.iterator();
        while (it.hasNext()) {
            InterfaceC974390bM2 next = it.next();
            if (next != null) {
                next.LIZ();
            }
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIL(int i, String str, String str2, boolean z) {
        if (!z && !this.LJIILLIIL) {
            if (i > 0) {
                this.LJIIIIZZ = RangesKt___RangesKt.coerceAtMost(i, 4);
            }
            if (str == null) {
                str = "";
            }
            this.LJJIJIIJIL = str;
            this.LJJIJIL = str2;
        }
    }

    public final void LJJLIIIJJI(long j, boolean z, InterruptedReason interruptedReason, Map<String, String> map) {
        if (this.LJIJ) {
            return;
        }
        this.LJIJ = true;
        LIZIZ(LJII(), j, z, interruptedReason);
        if (!z) {
            LJJLIIIJ(this, LJII(), "duration_resource_load", this.LJJJJL, this.LJJJLL, null, 24);
            LJJLIIIJ(this, LJII(), "duration_full_link_diamond_fmp", this.LJIJJ, this.LJJJJZ, null, 24);
            LJJLIIIJ(this, LJII(), "duration_full_link_feed_fmp", this.LJIJJ, this.LJJJLIIL, null, 24);
            LJJLIIIJ(this, LJII(), "duration_full_link_fmp", this.LJIJJ, j, null, 24);
            LJJLIIIJ(this, LJII(), "duration_full_link_render", LJJJZ(), j, null, 24);
        }
        if (map != null) {
            LJII().LIZ(map, NearbyMonitorParameterType.METRIC);
        }
        LJII().LJ();
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIJL(FmpCallback.Type type, long j, FmpCallback.Metrics metrics, List cardFmpResult) {
        Object objCreateFailure;
        String str;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(cardFmpResult, "cardFmpResult");
        this.LJIILLIIL = true;
        this.LJIILL = true;
        this.LJJJJZ = j;
        this.LJJJLIIL = j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("fmp_finish_type", String.valueOf(type.ordinal()));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total_cost", String.valueOf(metrics.LIZ));
            jSONObject.put("total_count", String.valueOf(metrics.LIZIZ));
            jSONObject.put("single_cost", String.valueOf(metrics.LIZJ));
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mon.c2f5", "onFulllinkFmpFinish", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        linkedHashMap.put("fmp_sdk_cost", objCreateFailure);
        if (this.LJLJJI) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("has_feed_partly_task_run", str);
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cardFmpResult, 10));
            Iterator it = cardFmpResult.iterator();
            while (it.hasNext()) {
                arrayList.add(((C967280bAZ) it.next()).LIZ);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jSONArray.put((String) it2.next());
            }
            objCreateFailure2 = jSONArray.toString();
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.bi.f.mon.c2f5", "onFulllinkFmpFinish", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2) || objCreateFailure2 == null) {
            objCreateFailure2 = "";
        }
        linkedHashMap.put("load_card_tags", objCreateFailure2);
        LJJLIIIJJI(j, false, null, linkedHashMap);
        if (type == FmpCallback.Type.Normal && !this.LJIJI) {
            this.LJIJI = true;
            Iterator it3 = cardFmpResult.iterator();
            while (it3.hasNext()) {
                C967280bAZ c967280bAZ = (C967280bAZ) it3.next();
                C978470bSc c978470bSc = new C978470bSc("nearby_dual_card_fmp_performance", NearbyBaseMonitorType.REPORT_TEA);
                c978470bSc.LIZIZ("tag", c967280bAZ.LIZ, NearbyMonitorParameterType.METRIC);
                c978470bSc.LIZIZ("size_easy_duration", String.valueOf(c967280bAZ.LIZJ.LIZ), NearbyMonitorParameterType.METRIC);
                long jLJJJZ = LJJJZ();
                long jMax = Math.max(0L, c967280bAZ.LIZJ.LIZIZ - c967280bAZ.LIZIZ);
                c978470bSc.LIZIZ("size_total_duration", String.valueOf(jMax), NearbyMonitorParameterType.METRIC);
                c978470bSc.LIZIZ("size_max_duration", String.valueOf(Math.max(c967280bAZ.LIZJ.LIZ, jMax)), NearbyMonitorParameterType.METRIC);
                c978470bSc.LIZIZ("pos_easy_duration", String.valueOf(c967280bAZ.LIZLLL.LIZ), NearbyMonitorParameterType.METRIC);
                LJJLIIIJ(this, c978470bSc, "pos_total_duration", jLJJJZ, c967280bAZ.LIZLLL.LIZIZ, null, 24);
                c978470bSc.LIZ(MapsKt__MapsKt.toMutableMap(c967280bAZ.LJ), NearbyMonitorParameterType.METRIC);
                LIZIZ(c978470bSc, c967280bAZ.LIZJ.LIZIZ, false, null);
                c978470bSc.LJ();
            }
        }
    }

    public final void LIZIZ(C978470bSc c978470bSc, long j, boolean z, InterruptedReason interruptedReason) {
        boolean z2;
        boolean z3;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        Float fValueOf5;
        String str;
        InterfaceC1013140cMX interfaceC1013140cMX;
        InterfaceC1013140cMX interfaceC1013140cMX2;
        InterfaceC1013140cMX interfaceC1013140cMX3;
        InterfaceC1013140cMX interfaceC1013140cMX4;
        InterfaceC1013140cMX interfaceC1013140cMX5;
        String strLIZ;
        c978470bSc.LIZIZ("page_type", String.valueOf(this.LIZ.getServerCode()), NearbyMonitorParameterType.METRIC);
        boolean z4 = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.LIZ);
        if (nearbyEnterStatusHelperLIZ != null) {
            C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
            c978470bSc.LIZIZ("enter_from", c988060bi5LIZ.LIZ(), NearbyMonitorParameterType.METRIC);
            c978470bSc.LIZIZ("enter_method", c988060bi5LIZ.LIZIZ(), NearbyMonitorParameterType.METRIC);
        }
        int i = 0;
        int i2 = 1;
        if (!this.LJFF && !this.LJ) {
            z2 = false;
        } else {
            z2 = true;
        }
        c978470bSc.LIZIZ("is_pre_request", C547560LSt.LIZ(Boolean.valueOf(z2)), NearbyMonitorParameterType.METRIC);
        if (!this.LJII && !this.LJI) {
            z3 = false;
        } else {
            z3 = true;
        }
        c978470bSc.LIZIZ("is_cache_request", C547560LSt.LIZ(Boolean.valueOf(z3)), NearbyMonitorParameterType.METRIC);
        c978470bSc.LIZIZ("cache_mode", String.valueOf(LJI()), NearbyMonitorParameterType.METRIC);
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        c978470bSc.LIZIZ("pre_mode", String.valueOf(C547560LSt.LIZIZ(0, StringsKt__StringNumberConversionsKt.toIntOrNull(C973550bKg.LIZ(this.LJFF, this.LJ)))), NearbyMonitorParameterType.METRIC);
        C972830bJW<GrouponBsrSessionManager> c972830bJW2 = GrouponBsrSessionManager.LIZIZ;
        GrouponBsrSessionManager grouponBsrSessionManagerLIZ = C975710bOA.LIZ(this.LIZ);
        String value = null;
        if (grouponBsrSessionManagerLIZ != null && (strLIZ = grouponBsrSessionManagerLIZ.LIZ(false)) != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
            c978470bSc.LIZIZ("groupon_bsr_session_id", strLIZ, NearbyMonitorParameterType.METRIC);
            c978470bSc.LIZIZ("guess_like_bsr_session_id", strLIZ, NearbyMonitorParameterType.METRIC);
        }
        c978470bSc.LIZIZ("interrupted", C547560LSt.LIZ(Boolean.valueOf(z)), NearbyMonitorParameterType.METRIC);
        c978470bSc.LIZIZ("diamond_card_list", C021T.LIZJ(this.LJIIL), NearbyMonitorParameterType.METRIC);
        C976990bQE.LIZ(c978470bSc, this.LIZ);
        if (!C987630bhO.LIZ) {
            C987630bhO.LIZ = true;
            C199997136y.LIZJ(ApplicationUtil.LIZ());
        }
        InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX5 = ((C987680bhT) interfaceC1279060jHRLIZ).LIZ) != null) {
            fValueOf = Float.valueOf(interfaceC1013140cMX5.LIZJ());
        } else {
            fValueOf = null;
        }
        linkedHashMap.put("main", String.valueOf(fValueOf));
        if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX4 = ((C987680bhT) interfaceC1279060jHRLIZ).LIZJ) != null) {
            fValueOf2 = Float.valueOf(interfaceC1013140cMX4.LIZJ());
        } else {
            fValueOf2 = null;
        }
        linkedHashMap.put("memory", String.valueOf(fValueOf2));
        if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX3 = ((C987680bhT) interfaceC1279060jHRLIZ).LIZLLL) != null) {
            fValueOf3 = Float.valueOf(interfaceC1013140cMX3.LIZJ());
        } else {
            fValueOf3 = null;
        }
        linkedHashMap.put("network", String.valueOf(fValueOf3));
        if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX2 = ((C987680bhT) interfaceC1279060jHRLIZ).LJ) != null) {
            fValueOf4 = Float.valueOf(interfaceC1013140cMX2.LIZJ());
        } else {
            fValueOf4 = null;
        }
        linkedHashMap.put("power", String.valueOf(fValueOf4));
        if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX = ((C987680bhT) interfaceC1279060jHRLIZ).LIZIZ) != null) {
            fValueOf5 = Float.valueOf(interfaceC1013140cMX.LIZJ());
        } else {
            fValueOf5 = null;
        }
        linkedHashMap.put("compute", String.valueOf(fValueOf5));
        c978470bSc.LIZIZ("dynamic_perf_value", C021T.LIZJ(linkedHashMap), NearbyMonitorParameterType.METRIC);
        c978470bSc.LIZ(this.LJLJJL, NearbyMonitorParameterType.METRIC);
        C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
        c978470bSc.LIZIZ("hit_diamond_count", String.valueOf(NLynxShotHelper.LJI(NLynxShotScene.DIAMOND)), NearbyMonitorParameterType.METRIC);
        c978470bSc.LIZIZ("hit_feed_count", String.valueOf(NLynxShotHelper.LJI(NLynxShotScene.FEED)), NearbyMonitorParameterType.METRIC);
        Integer num = this.LJLJI;
        if (num != null) {
            c978470bSc.LIZIZ("network_state", String.valueOf(num.intValue()), NearbyMonitorParameterType.METRIC);
        }
        if (this.LIZIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c978470bSc.LIZIZ("is_feed_cache_contains_lynx_product_card", str, NearbyMonitorParameterType.METRIC);
        if (z) {
            if (this.LJJJJI > 0) {
                i2 = 2;
            } else if (this.LJJJJJ > 0) {
                i2 = 3;
            }
            c978470bSc.LIZIZ("interrupted_scene", String.valueOf(i2), NearbyMonitorParameterType.METRIC);
            c978470bSc.LIZIZ("duration_interrupted", String.valueOf(j - this.LJIJJ), NearbyMonitorParameterType.METRIC);
            if (interruptedReason != null) {
                value = interruptedReason.getValue();
            }
            if (value == null) {
                value = "";
            }
            c978470bSc.LIZIZ("interrupted_reason", value, NearbyMonitorParameterType.METRIC);
            LJJLIIIJ(this, c978470bSc, "duration_cold_start_to_groupon", C997103oM.LIZ.LJIIL, this.LJIJJ, null, 24);
            return;
        }
        LJJLIIIJ(this, c978470bSc, "duration_actual_fmp", this.LJIJJ, this.LJJJJL, null, 24);
        if (Intrinsics.areEqual(c978470bSc, LJFF()) && LJI() == 0) {
            this.LJJLL = RangesKt___RangesKt.coerceAtLeast(this.LJJJJL - this.LJIJJ, 0L);
        }
        LJJLIIIJ(this, c978470bSc, "duration_diamond_actual_fmp", this.LJIJJ, this.LJJJJI, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_feed_actual_fmp", this.LJIJJ, this.LJJJJJ, null, 24);
        LJJLIIIJ(this, c978470bSc, "feed_diamond_actual_fmp_diff", this.LJJJJI, this.LJJJJJ, null, 16);
        LJJLIIIJ(this, c978470bSc, "duration_pre_load", this.LJIJJ, this.LJJII, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_load_diamond_cache", this.LJIL, this.LJJ, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_load_feed_cache", this.LJJI, this.LJJIFFI, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_feed_pre_cache_show", this.LJJIFFI, this.LJJIL, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_diamond_pre_cache_show", this.LJJ, this.LJJIJL, null, 24);
        LJJLIIIJ(this, c978470bSc, "feed_cache_render_duration", this.LJJIL, this.LJJIZ, null, 24);
        LJJLIIIJ(this, c978470bSc, "diamond_cache_render_duration", this.LJJIJL, this.LJJIJLIJ, null, 24);
        LJJLIIIJ(this, c978470bSc, "cache_render_duration", this.LJJJ, this.LJJJIL, null, 24);
        LJJLIIIJ(this, c978470bSc, "feed_actual_render_duration", this.LJJJJIZL, this.LJJJJJ, null, 24);
        LJJLIIIJ(this, c978470bSc, "diamond_actual_render_duration", this.LJJJJ, this.LJJJJI, null, 24);
        LJJLIIIJ(this, c978470bSc, "actual_render_duration", this.LJJJJJL, this.LJJJJL, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_search_bar", this.LJIJJ, this.LJJJLZIJ, null, 16);
        LJJLIIIJ(this, c978470bSc, "duration_search_key_word", this.LJIJJ, this.LJJJZ, null, 16);
        LJJLIIIJ(this, c978470bSc, "duration_feed_fmp", this.LJIJJ, this.LJJIZ, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_diamond_fmp", this.LJIJJ, this.LJJIJLIJ, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_fmp", this.LJIJJ, this.LJJJIL, null, 24);
        if (this.LJJJI > 0) {
            c978470bSc.LIZIZ("duration_cache_exist_time", String.valueOf(this.LJJJI), NearbyMonitorParameterType.METRIC);
        }
        if (Intrinsics.areEqual(c978470bSc, LJFF()) && LJI() == 1) {
            this.LJJLL = RangesKt___RangesKt.coerceAtLeast(this.LJJJIL - this.LJIJJ, 0L);
        }
        LJJLIIIJ(this, c978470bSc, "duration_fmp_gap", this.LJJJIL, this.LJJJJL, null, 24);
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType != NearbyPageType.TAB_GROUP_BUY && nearbyPageType != NearbyPageType.PAGE_GROUP_BUY) {
            LJJLIIIJ(this, c978470bSc, "duration_pre_diamond_request", this.LJIJJ, this.LJJIIJ, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_pre_feed_request", this.LJIJJ, this.LJJIJ, 0L, 8);
            LJJLIIIJ(this, c978470bSc, "duration_diamond_request", this.LJJIIJ, this.LJJIIJZLJL, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_feed_request", this.LJJIJ, this.LJJIJIIJI, null, 24);
        } else {
            LJJLIIIJ(this, c978470bSc, "duration_pre_diamond_request", this.LJIJJ, this.LJJIII, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_pre_feed_request", this.LJIJJ, this.LJJIIZI, 0L, 8);
            LJJLIIIJ(this, c978470bSc, "duration_diamond_request", this.LJJIII, this.LJJIIJZLJL, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_feed_request", this.LJJIIZI, this.LJJIJIIJI, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_pre_diamond_request_old", this.LJIJJ, this.LJJIIJ, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_pre_feed_request_old", this.LJIJJ, this.LJJIJ, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_diamond_request_old", this.LJJIIJ, this.LJJIIJZLJL, null, 24);
            LJJLIIIJ(this, c978470bSc, "duration_feed_request_old", this.LJJIJ, this.LJJIJIIJI, null, 24);
        }
        String str2 = this.LJJIJIIJIL;
        if (str2 != null) {
            c978470bSc.LIZIZ("duration_feed_server_latency", str2, NearbyMonitorParameterType.METRIC);
        }
        String str3 = this.LJJIJIL;
        if (str3 != null) {
            c978470bSc.LIZIZ("main_fetch_log_id", str3, NearbyMonitorParameterType.METRIC);
        }
        String str4 = this.LJJIIZ;
        if (str4 != null) {
            c978470bSc.LIZIZ("duration_diamond_server_latency", str4, NearbyMonitorParameterType.METRIC);
        }
        LJJLIIIJ(this, c978470bSc, "duration_diamond_pre_fresh_show", this.LJJIIJZLJL, this.LJJJJ, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_feed_pre_fresh_show", this.LJJIJIIJI, this.LJJJJIZL, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_feed_pre_draw", this.LJIJJ, this.LJJJJLI, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_diamond_pre_draw", this.LJIJJ, this.LJJJJLL, null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_pre_draw", this.LJIJJ, Math.max(this.LJJJJLI, this.LJJJJLL), null, 24);
        LJJLIIIJ(this, c978470bSc, "duration_cold_start_to_groupon", C997103oM.LIZ.LJIIL, this.LJIJJ, null, 24);
        if (this.LJJJJJ > this.LJJJJI) {
            i = 1;
        }
        c978470bSc.LIZIZ("fmp_type", String.valueOf(i), NearbyMonitorParameterType.METRIC);
        LJJLIIIJ(this, c978470bSc, "duration_dito_parse", this.LJJLIIIJLLLLLLLZ, this.LJJLIIJ, null, 24);
        c978470bSc.LIZIZ("groupon_suspend_type", C973550bKg.LIZ(this.LJIIJ, this.LJIIJJI), NearbyMonitorParameterType.METRIC);
        if (!this.LJJLJ.isEmpty()) {
            c978470bSc.LIZIZ("replace_cache_data", this.LJJLJ.toString(), NearbyMonitorParameterType.METRIC);
        }
        String str5 = this.LJL;
        if (str5 != null) {
            c978470bSc.LIZIZ("diamond_cache_res_from", str5, NearbyMonitorParameterType.METRIC);
        }
        String str6 = this.LJLI;
        if (str6 != null) {
            c978470bSc.LIZIZ("diamond_actual_res_from", str6, NearbyMonitorParameterType.METRIC);
        }
        String str7 = this.LJLIIIL;
        if (str7 != null) {
            c978470bSc.LIZIZ("diamond_cache_path", str7, NearbyMonitorParameterType.METRIC);
        }
        String str8 = this.LJLIIL;
        if (str8 != null) {
            c978470bSc.LIZIZ("diamond_actual_path", str8, NearbyMonitorParameterType.METRIC);
        }
        ArrayList arrayList = (ArrayList) this.LJLIL;
        if (!arrayList.isEmpty()) {
            c978470bSc.LIZIZ("pre_load_cards", C021T.LIZJ(arrayList), NearbyMonitorParameterType.METRIC);
        }
        ArrayList arrayList2 = (ArrayList) this.LJLILLLLZI;
        if (!(!arrayList2.isEmpty())) {
            return;
        }
        c978470bSc.LIZIZ("pre_create_cards", C021T.LIZJ(arrayList2), NearbyMonitorParameterType.METRIC);
    }

    public static void LJJLIIIJ(C2FullLinkFmpComponent c2FullLinkFmpComponent, C465480I7b c465480I7b, String str, long j, long j2, Long l, int i) {
        boolean z;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 16) != 0) {
            l = null;
        }
        c2FullLinkFmpComponent.getClass();
        if (j > 0 && j2 > 0 && (j <= j2 || !z)) {
            c465480I7b.LIZIZ(str, String.valueOf(j2 - j), NearbyMonitorParameterType.METRIC);
        } else {
            if (l == null) {
                return;
            }
            c465480I7b.LIZIZ(str, l.toString(), NearbyMonitorParameterType.METRIC);
        }
    }
}
