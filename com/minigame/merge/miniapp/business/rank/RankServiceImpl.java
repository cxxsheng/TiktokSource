package com.minigame.merge.miniapp.business.rank;

import X.C0HV1;
import X.C0JJ3;
import X.C0JRY;
import X.C1808920x43;
import X.C1808980x49;
import X.C1808990x4A;
import X.C1809000x4B;
import X.C1809010x4C;
import X.C1809080x4J;
import X.C1C2J;
import X.C1C2K;
import X.C1C2L;
import X.C1C2M;
import X.C1C2N;
import X.C480030IlK;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.MultiOptional2;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS280S0300000_6;
import kotlin.jvm.internal.ALambdaS356S0300000_47;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS622S0200000_47;
import kotlin.jvm.internal.ALambdaS76S0500000_47;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public final class RankServiceImpl extends RankListService {
    public static final C1C2N Companion = new Object() { // from class: X.1C2N
    };
    public final Lazy a;
    public final AtomicBoolean isRankListShowing;

    public final RankListRequester getNetRequester() {
        return (RankListRequester) this.a.getValue();
    }

    public final void tryShowTipDialog() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        C0JJ3 hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hostClientUserInfo.LJI);
        sb.append("rankList");
        String strLIZIZ = C0HV1.LIZIZ(StringBuilderCache.release(sb));
        SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(getAppContext().getApplicationContext(), "miniGameRankList");
        if (sharedPreferencesLIZIZ == null || !sharedPreferencesLIZIZ.getBoolean(strLIZIZ, false)) {
            BdpPool.runOnMain(new ALambdaS833S0100000_2(this, 170));
        }
        if (sharedPreferencesLIZIZ != null && (editorEdit = sharedPreferencesLIZIZ.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(strLIZIZ, true)) != null) {
            editorPutBoolean.apply();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RankServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 209));
        this.isRankListShowing = new AtomicBoolean(false);
    }

    public final void showRankDataDialog(C1808990x4A c1808990x4A, RankListDataCallback rankListDataCallback) {
        BdpPool.runOnMain(new ALambdaS560S0200000_35(this, c1808990x4A, 40));
        rankListDataCallback.onSuccess(null);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService
    public void rankListGetList(C1C2L param, RankListDataCallback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.isRankListShowing.get()) {
            callback.onFail(ResultType.RANK_LIST_SHOWING, null);
        } else {
            this.isRankListShowing.set(true);
            Chain.Companion.create().join(new ALambdaS356S0300000_47(this, param, callback, 7)).map(new ALambdaS622S0200000_47(this, callback, 7)).start(null);
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final Chain<C1808990x4A> getRankListContent(final C1C2L param, final RankListDataCallback rankListDataCallback) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1C2M c1c2m = RelationType.Companion;
        String str = param.LIZJ;
        c1c2m.getClass();
        String value = C1C2M.LIZ(str).getValue();
        C1809080x4J c1809080x4J = RankType.Companion;
        String str2 = param.LIZ;
        c1809080x4J.getClass();
        final C1809000x4B c1809000x4B = new C1809000x4B(C1809080x4J.LIZ(str2).getValue(), param.LIZIZ, value, param.LIZLLL, 1, 0, param.LJ, param.LJFF, 64);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        String str3 = param.LIZJ;
        final ?? r5 = str3;
        if (str3 == null) {
            r5 = "";
        }
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = r5;
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        return chainCreate.join(new Function2<Flow, Object, Chain<Boolean>>() { // from class: com.minigame.merge.miniapp.business.rank.RankServiceImpl.getRankListContent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<Boolean> invoke(Flow flow, Object obj) {
                boolean zAreEqual;
                Flow join = flow;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                String str4 = r5;
                if (Intrinsics.areEqual(str4, RelationType.DEFAULT.getContent())) {
                    Chain<Object> chainCreate2 = Chain.Companion.create();
                    chainCreate2.postOnIO();
                    MultiOptional2 multiOptional2AppendJoin = chainCreate2.asMulti().appendJoin(new ALambdaS622S0200000_47(this, c1809000x4B, 5)).appendJoin(new ALambdaS622S0200000_47(this, c1809000x4B, 6));
                    final RankServiceImpl rankServiceImpl = this;
                    final Ref.ObjectRef<C1808920x43> objectRef5 = objectRef;
                    final Ref.ObjectRef<C1808920x43> objectRef6 = objectRef2;
                    final Ref.ObjectRef<C1808980x49> objectRef7 = objectRef3;
                    final Ref.ObjectRef<String> objectRef8 = objectRef4;
                    final C1C2L c1c2l = param;
                    final RankListDataCallback rankListDataCallback2 = rankListDataCallback;
                    return multiOptional2AppendJoin.combine(new Function2<Flow, MultiResult.Multi2<NetResult<C1809010x4C>, NetResult<C1809010x4C>>, Boolean>() { // from class: com.minigame.merge.miniapp.business.rank.RankServiceImpl.getRankListContent.1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
                        /* JADX WARN: Type inference failed for: r0v38, types: [T, X.0x43] */
                        /* JADX WARN: Type inference failed for: r0v43, types: [T, X.0x43] */
                        /* JADX WARN: Type inference failed for: r0v48, types: [T, X.0x49] */
                        @Override // kotlin.jvm.functions.Function2
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ java.lang.Boolean invoke(com.bytedance.bdp.appbase.chain.Flow r10, com.bytedance.bdp.appbase.chain.MultiResult.Multi2<com.bytedance.bdp.appbase.netapi.base.NetResult<X.C1809010x4C>, com.bytedance.bdp.appbase.netapi.base.NetResult<X.C1809010x4C>> r11) {
                            /*
                                Method dump skipped, instructions count: 350
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.rank.RankServiceImpl.AnonymousClass1.AnonymousClass3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                        }
                    });
                }
                if (Intrinsics.areEqual(str4, RelationType.FRIEND.getContent())) {
                    zAreEqual = true;
                } else {
                    zAreEqual = Intrinsics.areEqual(str4, "");
                }
                if (zAreEqual) {
                    BdpLogger.i("RankService", "request /rank/get start, relationType:friend");
                    return this.getNetRequester().LIZ(c1809000x4B).map(new ALambdaS76S0500000_47(param, (C1C2L) this, (RankServiceImpl) objectRef, (Ref.ObjectRef<C1808920x43>) objectRef3, (Ref.ObjectRef<C1808980x49>) rankListDataCallback, (RankListDataCallback) 0));
                }
                if (Intrinsics.areEqual(str4, RelationType.ALL.getContent())) {
                    BdpLogger.i("RankService", "request /rank/get start, relationType:all");
                    return this.getNetRequester().LIZ(c1809000x4B).map(new ALambdaS76S0500000_47(param, (C1C2L) this, (RankServiceImpl) objectRef2, (Ref.ObjectRef<C1808920x43>) objectRef3, (Ref.ObjectRef<C1808980x49>) rankListDataCallback, (RankListDataCallback) 1));
                }
                return Chain.Companion.simple(Boolean.FALSE);
            }
        }).map(new ALambdaS76S0500000_47(param, (C1C2L) objectRef3, (Ref.ObjectRef<C1808980x49>) objectRef, (Ref.ObjectRef<C1808920x43>) objectRef2, (Ref.ObjectRef<C1808920x43>) objectRef4, (Ref.ObjectRef<String>) 2));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService
    public void rankListGetData(C1C2J param, RankListDataCallback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1C2M c1c2m = RelationType.Companion;
        String str = param.LIZ;
        c1c2m.getClass();
        String value = C1C2M.LIZ(str).getValue();
        int i = param.LIZIZ;
        C1809080x4J c1809080x4J = RankType.Companion;
        String str2 = param.LIZJ;
        c1809080x4J.getClass();
        C1809000x4B c1809000x4B = new C1809000x4B(C1809080x4J.LIZ(str2).getValue(), i, value, null, param.LIZLLL, param.LJ, null, param.LJFF, 12);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request /rank/get start, relationType:");
        sb.append(param.LIZ);
        BdpLogger.i("RankService", StringBuilderCache.release(sb));
        getNetRequester().LIZ(c1809000x4B).map(new ALambdaS356S0300000_47(param, this, callback, 6)).start(null);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListService
    public void setRankData(C1C2K param, RankListDataCallback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C480030IlK c480030IlK = new C480030IlK(param.LIZ, param.LIZIZ, param.LIZJ, param.LIZLLL, param.LJ);
        BdpLogger.i("RankService", "request /rank/set start");
        RankListRequester netRequester = getNetRequester();
        netRequester.getClass();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.map(new ALambdaS587S0200000_11(netRequester, c480030IlK, 156)).join(new ALambdaS948S0100000_11(netRequester, 349)).map(AFLambdaS424S0000000_11.get$arr$(137));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(netRequester, 350);
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hox
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param2, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param2, "param");
                return function2.invoke(flow, param2);
            }
        }).map(new ALambdaS622S0200000_47(this, callback, 8)).start(null);
    }

    public final void showFailDialogOrCallbackDirectly(C1C2L c1c2l, ResultType resultType, String str, RankListDataCallback rankListDataCallback) {
        this.isRankListShowing.set(false);
        ResultType resultType2 = ResultType.NETWORK_ERROR;
        if (resultType == resultType2) {
            BdpPool.runOnMain(new ALambdaS280S0300000_6(this, c1c2l, rankListDataCallback, 11));
        }
        if (resultType == ResultType.SUCCESS) {
            resultType = resultType2;
        }
        rankListDataCallback.onFail(resultType, str);
    }
}
