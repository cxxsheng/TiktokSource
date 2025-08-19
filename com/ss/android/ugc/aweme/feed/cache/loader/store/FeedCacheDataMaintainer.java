package com.ss.android.ugc.aweme.feed.cache.loader.store;

import X.C1239950iGM;
import X.C1240030iGU;
import X.C1240040iGV;
import X.C1240050iGW;
import X.C1240130iGe;
import X.C1240190iGk;
import X.C1240290iGu;
import X.InterfaceC1240020iGT;
import X.InterfaceC1240140iGf;
import X.InterfaceC1240210iGm;
import X.InterfaceC1240220iGn;
import X.InterfaceC1240230iGo;
import X.InterfaceC1240420iH7;
import X.InterfaceC780800UdH;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRefactorAB;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedMultistageCountAB;
import com.ss.android.ugc.aweme.feed.cache.experiment.UnconsumedVideoDownloadConfigExp;
import com.ss.android.ugc.aweme.feed.cache.loader.UnconsumedVideoDownloader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S0400000_27;
import kotlin.jvm.internal.ALambdaS146S0400000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedCacheDataMaintainer implements InterfaceC1240420iH7 {
    public final List<InterfaceC1240020iGT> LIZ;
    public final InterfaceC1240210iGm LIZIZ;
    public final List<InterfaceC780800UdH<Aweme>> LIZJ;
    public final SerialActionExecutor LIZLLL;

    @Override // X.InterfaceC1240420iH7
    public final void LIZIZ() {
        this.LIZLLL.LIZIZ(new InterfaceC1240220iGn() { // from class: X.0iGi
            @Override // X.InterfaceC1240220iGn
            public final void LIZ(InterfaceC1240230iGo trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                ArrayList arrayList = new ArrayList();
                int iLLD = 1;
                for (InterfaceC1240020iGT interfaceC1240020iGT : this.LIZ.LIZ) {
                    interfaceC1240020iGT.LLF(false);
                    iLLD -= interfaceC1240020iGT.LLD(iLLD, arrayList);
                }
                this.LIZ.LIZIZ.LJIIIIZZ(arrayList);
                trigger.LIZ(this);
            }
        });
    }

    @Override // X.InterfaceC1240420iH7
    public final void LIZJ() {
        this.LIZLLL.LIZIZ(new InterfaceC1240220iGn() { // from class: X.0iGh
            @Override // X.InterfaceC1240220iGn
            public final void LIZ(InterfaceC1240230iGo trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Iterator<T> it = this.LIZ.LIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1240020iGT) it.next()).LLFF();
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void LJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.InterfaceC1240420iH7
    public final List<String> LIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((InterfaceC1240020iGT) it.next()).LIZ());
        }
        return arrayList;
    }

    @Override // X.InterfaceC1240420iH7
    public final void clearCache(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearCache submit: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.LIZLLL.LIZIZ(new InterfaceC1240220iGn() { // from class: X.0iGj
            @Override // X.InterfaceC1240220iGn
            public final void LIZ(InterfaceC1240230iGo trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                List<InterfaceC1240020iGT> list = this.LIZ.LIZ;
                String str2 = str;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1240020iGT) it.next()).LL(str2);
                }
                trigger.LIZ(this);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer$updateCache$1, java.lang.Object] */
    @Override // X.InterfaceC1240420iH7
    public final void LIZLLL(final Function0<Unit> completeListener) {
        Intrinsics.checkNotNullParameter(completeListener, "completeListener");
        SerialActionExecutor serialActionExecutor = this.LIZLLL;
        ?? r4 = new InterfaceC1240220iGn() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer$updateCache$1
            @Override // X.InterfaceC1240220iGn
            public final void LIZ(InterfaceC1240230iGo trigger) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                FeedCacheDataMaintainer feedCacheDataMaintainer = this.LIZ;
                feedCacheDataMaintainer.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new InterfaceC1240140iGf<C1240050iGW>(feedCacheDataMaintainer.LIZ, FeedCacheRefactorAB.LIZIZ()) { // from class: X.0iGL
                    public final List<InterfaceC1240020iGT> LIZ;
                    public final boolean LIZIZ;
                    public final InterfaceC1239860iGD LIZJ;

                    {
                        InterfaceC1239860iGD interfaceC1239860iGDCreate = C1239900iGH.LIZ.create();
                        Intrinsics.checkNotNullParameter(depDistributors, "depDistributors");
                        this.LIZ = depDistributors;
                        this.LIZIZ = z;
                        this.LIZJ = interfaceC1239860iGDCreate;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d9, code lost:
                    
                        if (com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r3) == false) goto L44;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1240140iGf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C1240130iGe<X.C1240050iGW> r14, X.C1240050iGW r15) {
                        /*
                            Method dump skipped, instructions count: 432
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1239940iGL.LIZ(X.0iGe, java.lang.Object):void");
                    }
                });
                arrayList.add(new C1239950iGM(feedCacheDataMaintainer.LIZJ));
                arrayList.add(new InterfaceC1240140iGf<C1240050iGW>() { // from class: X.0iGx
                    /* JADX WARN: Removed duplicated region for block: B:85:0x0200  */
                    @Override // X.InterfaceC1240140iGf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C1240130iGe<X.C1240050iGW> r22, X.C1240050iGW r23) {
                        /*
                            Method dump skipped, instructions count: 533
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1240320iGx.LIZ(X.0iGe, java.lang.Object):void");
                    }
                });
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = feedCacheDataMaintainer.LIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1240040iGV((InterfaceC1240020iGT) it.next(), arrayList2));
                }
                if (FeedCacheRefactorAB.LIZIZ()) {
                    arrayList.add(new C1240030iGU(feedCacheDataMaintainer.LIZ, ((Number) FeedMultistageCountAB.LIZ.getValue()).intValue()));
                }
                arrayList.add(new InterfaceC1240140iGf<C1240050iGW>(feedCacheDataMaintainer.LIZ, feedCacheDataMaintainer.LIZIZ) { // from class: X.0iGv
                    public static int LIZJ;
                    public final List<InterfaceC1240020iGT> LIZ;
                    public final InterfaceC1240210iGm LIZIZ;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(depDistributors, "depDistributors");
                        Intrinsics.checkNotNullParameter(depository, "depository");
                        this.LIZ = depDistributors;
                        this.LIZIZ = depository;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Set] */
                    @Override // X.InterfaceC1240140iGf
                    public final void LIZ(C1240130iGe<C1240050iGW> pipeline, C1240050iGW model) {
                        LinkedHashSet linkedHashSetEmptySet;
                        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
                        Intrinsics.checkNotNullParameter(model, "model");
                        if (!FeedCacheRefactorAB.LIZ(2) || AppMonitor.INSTANCE.isAppBackground()) {
                            int i = LIZJ;
                            LIZJ = i + 1;
                            if (i < 1 || UnconsumedVideoDownloadConfigExp.LIZ().getEnable()) {
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it2 = this.LIZ.iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC1240020iGT) it2.next()).LLD(UserPublishActiveness.INVALID_VALUE, arrayList3);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("clearAll: ");
                                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, null, 63, null));
                                StringBuilderCache.release(sb);
                                List<InterfaceC1240360iH1> list = UnconsumedVideoDownloader.LIZ;
                                if (!UnconsumedVideoDownloadConfigExp.LIZ().getEnable()) {
                                    linkedHashSetEmptySet = SetsKt__SetsKt.emptySet();
                                } else {
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    String strLJI = RecommendFeedRestoreService.LJII().LJI();
                                    if (strLJI != null) {
                                        linkedHashSet.add(strLJI);
                                    }
                                    linkedHashSet.addAll(UnconsumedVideoDownloader.LIZJ);
                                    linkedHashSetEmptySet = linkedHashSet;
                                }
                                arrayList3.addAll(linkedHashSetEmptySet);
                                this.LIZIZ.LJIIIIZZ(arrayList3);
                                pipeline.LIZIZ(model);
                                return;
                            }
                        }
                        pipeline.LIZIZ(model);
                    }
                });
                C1240130iGe c1240130iGe = new C1240130iGe(arrayList, new ALambdaS146S0400000_27((Function0) completeListener, (Function0<Unit>) this.LIZ, (FeedCacheDataMaintainer) trigger, (InterfaceC1240230iGo) this, (FeedCacheDataMaintainer$updateCache$1) 0), new ALambdaS105S0400000_27((Function0) completeListener, (Function0<Unit>) this.LIZ, (FeedCacheDataMaintainer) trigger, (InterfaceC1240230iGo) this, (FeedCacheDataMaintainer$updateCache$1) 4));
                if (FeedCacheRefactorAB.LIZIZ()) {
                    iIntValue = ((Number) FeedMultistageCountAB.LIZ.getValue()).intValue();
                } else {
                    iIntValue = 5;
                }
                c1240130iGe.LIZIZ(new C1240050iGW(iIntValue, 3));
            }
        };
        serialActionExecutor.getClass();
        synchronized (serialActionExecutor.LIZ) {
            if (serialActionExecutor.LIZ.containsKey(1)) {
                return;
            }
            serialActionExecutor.LIZ.put(1, r4);
            serialActionExecutor.LIZIZ(new C1240190iGk(r4));
        }
    }

    public FeedCacheDataMaintainer(List depDistributors, C1240290iGu cleanableCaches, List list) {
        Intrinsics.checkNotNullParameter(depDistributors, "depDistributors");
        Intrinsics.checkNotNullParameter(cleanableCaches, "cleanableCaches");
        this.LIZ = depDistributors;
        this.LIZIZ = cleanableCaches;
        this.LIZJ = list;
        this.LIZLLL = SerialActionExecutor.LJ.getValue();
    }
}
