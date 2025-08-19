package com.ss.android.ugc.aweme.commercialize.service;

import X.C1259640im7;
import X.C13F5;
import X.InterfaceC1232480i4J;
import Y.ACallableS133S0200000_40;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.FeedFetchBlockBenchmarkAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.refactor.AwemeAdPitayaRefactorService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.commercialize.util.UnShowAdMobHelper;
import com.ss.android.ugc.aweme.feed.experiment.FeedDolphinRerankRefactoringV2;
import com.ss.android.ugc.aweme.feed.experiment.PitayaRefactoringAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class CommerceFeedRankDelegateWrapper implements InterfaceC1232480i4J {
    public static final CommerceFeedRankDelegateWrapper LIZ = new CommerceFeedRankDelegateWrapper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(236));
    public static final InterfaceC1232480i4J LIZJ;
    public static final Lazy LIZLLL;
    public static final List<InterfaceC1232480i4J> LJ;

    @Override // X.InterfaceC1232480i4J
    public final void LIZJ() {
        Iterator it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1232480i4J) it.next()).LIZJ();
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZLLL() {
        Iterator it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1232480i4J) it.next()).LIZLLL();
        }
    }

    public static List LIZIZ() {
        Lazy lazy = LIZIZ;
        if (!((AdPitayaReRankClientAbModel) lazy.getValue()).LJIIJ() && !((AdPitayaReRankClientAbModel) lazy.getValue()).LJIIJJI()) {
            return LJ;
        }
        if (PitayaRefactoringAB.LIZ()) {
            return LJ;
        }
        return (List) LIZLLL.getValue();
    }

    static {
        InterfaceC1232480i4J interfaceC1232480i4J;
        if (FeedDolphinRerankRefactoringV2.LIZ()) {
            interfaceC1232480i4J = AwemeAdPitayaRefactorService.LIZ;
        } else {
            interfaceC1232480i4J = AwemeAdRankPitayaService.LIZ;
        }
        LIZJ = interfaceC1232480i4J;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(237));
        LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1232480i4J[]{UnShowAdMobHelper.LIZ, C1259640im7.LIZ});
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJFF(Map<String, String> map) {
        Iterator it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1232480i4J) it.next()).LJFF(map);
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void onCompletedPlay(String str) {
        Iterator it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1232480i4J) it.next()).onCompletedPlay(str);
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZ(Integer num, List list) {
        int iIntValue;
        JsonObject jsonObject = (JsonObject) FeedFetchBlockBenchmarkAB.LIZIZ.getValue();
        int iIntValue2 = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (jsonObject.has(String.valueOf(iIntValue))) {
            if (num != null) {
                try {
                    iIntValue2 = num.intValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.com213", "ofefetd", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Thread.sleep(jsonObject.getAsJsonPrimitive(String.valueOf(iIntValue2)).getAsLong());
            Result.m1866constructorimpl(Unit.INSTANCE);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (num != null) {
                    aweme.setPullType(num.intValue());
                }
            }
        }
        Task.call(new ACallableS133S0200000_40(list, num, 1), ThreadPoolHelper.getIOExecutor());
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJII(Aweme aweme, int i, C13F5 c13f5) {
        Iterator it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1232480i4J) it.next()).LJII(aweme, i, c13f5);
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJI(int i, int i2, int i3, boolean z) {
        Iterator it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1232480i4J) it.next()).LJI(i, i2, i3, z);
        }
    }
}
