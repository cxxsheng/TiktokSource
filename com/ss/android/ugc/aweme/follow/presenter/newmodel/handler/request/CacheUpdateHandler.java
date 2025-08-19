package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request;

import X.C20217513ww;
import X.C20218813x9;
import X.C20221513xa;
import X.C20221613xb;
import X.C408310Fsw;
import X.InterfaceC1020340cY9;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedFakeRefresh;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedFetchHandler;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CacheUpdateHandler extends FollowFeedFetchHandler {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler", f = "CacheUpdateHandler.kt", i = {0, 0, 1, 1}, l = {55, 57, 60}, m = "handle", n = {"model", "params", "model", "params"}, s = {"L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CacheUpdateHandler.this.handle(null, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedFetchHandler, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C20218813x9, FollowFeedModelV2> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C20218813x9 c20218813x9Request = chain.request();
        if (c20218813x9Request.LJIILL) {
            return FollowFeedFakeRefresh.LIZ();
        }
        if (c20218813x9Request.LJIIZILJ == 1 && c20218813x9Request.LJIILLIIL && FollowFeedFakeRefresh.LIZJ()) {
            return true;
        }
        return false;
    }

    private final FollowFeedList fakeColdStartRefresh(Map<String, String> map, FollowFeedModelV2 followFeedModelV2) throws ExecutionException, InterruptedException {
        String string;
        C20217513ww.LIZ.getClass();
        if (FollowFeedFakeRefresh.LIZ()) {
            Keva keva = C20217513ww.LIZIZ;
            if (System.currentTimeMillis() - keva.getLong("persist_cache_time", 0L) <= C20217513ww.LJII * 60000 && (string = keva.getString("persist_cache", null)) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("init_aweme_ids", "");
                linkedHashMap.put("fake_refresh_params", string);
                C20221513xa.LIZ.getClass();
                FollowFeedList followFeedListLIZ = C20221613xb.LIZ(linkedHashMap);
                List<FollowFeed> items = followFeedListLIZ.getItems();
                if (items != null && !items.isEmpty()) {
                    followFeedModelV2.q = true;
                    C20217513ww.LJIIJ = null;
                    C20217513ww.LJIIJJI = null;
                } else if (((Boolean) FollowFeedFakeRefresh.LIZJ.getValue()).booleanValue() || ((List) GsonUtil.fromJson(string, (Class) new ArrayList().getClass())).size() >= ((Number) FollowFeedFakeRefresh.LJIIJ.getValue()).intValue()) {
                    return null;
                }
                return followFeedListLIZ;
            }
        }
        return null;
    }

    private final FollowFeedList fakeNormalRefresh(Map<String, String> map, FollowFeedModelV2 followFeedModelV2) throws ExecutionException, InterruptedException {
        List<FollowFeed> items;
        String json;
        Aweme aweme;
        String aid;
        FollowFeedList followFeedListLIZ = C20217513ww.LIZ.LIZ(2);
        if (followFeedListLIZ == null || (items = followFeedListLIZ.getItems()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FollowFeed followFeed : items) {
            if (arrayList.size() < ((Number) FollowFeedFakeRefresh.LJIIIZ.getValue()).intValue() && (aweme = followFeed.getAweme()) != null && (aid = aweme.getAid()) != null && (followFeed.getItemType() == 0 || followFeed.getItemType() == 1)) {
                arrayList.add(new C408310Fsw(aid, followFeed.getItemType(), null));
            }
        }
        if (arrayList.isEmpty() || (json = GsonUtil.toJson(arrayList)) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put("fake_refresh_params", json);
        C20221513xa.LIZ.getClass();
        FollowFeedList followFeedListLIZ2 = C20221613xb.LIZ(linkedHashMap);
        List<FollowFeed> items2 = followFeedListLIZ2.getItems();
        if (items2 != null && !items2.isEmpty()) {
            followFeedModelV2.q = true;
            C20217513ww.LIZ.getClass();
            C20217513ww.LJIIJ = items;
            C20217513ww.LJIIJJI = arrayList;
        } else if (((Boolean) FollowFeedFakeRefresh.LIZJ.getValue()).booleanValue() || arrayList.size() >= ((Number) FollowFeedFakeRefresh.LJIIJ.getValue()).intValue()) {
            return null;
        }
        return followFeedListLIZ2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0cY9, X.0cY9<X.13x9, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2, com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.ss.android.ugc.aweme.mvp.TetrisBaseListModel] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.ss.android.ugc.aweme.mvp.TetrisBaseListModel] */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C20218813x9, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler.AnonymousClass1
            if (r0 == 0) goto Lbb
            r7 = r12
            com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler$handle$1 r7 = (com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler.AnonymousClass1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbb
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r8 = 3
            r3 = 1
            r5 = 2
            if (r0 == 0) goto L39
            if (r0 == r3) goto L2b
            if (r0 == r5) goto L2b
            if (r0 != r8) goto Lc2
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            java.lang.Object r9 = r7.L$1
            X.13x9 r9 = (X.C20218813x9) r9
            java.lang.Object r4 = r7.L$0
            com.ss.android.ugc.aweme.mvp.TetrisBaseListModel r4 = (com.ss.android.ugc.aweme.mvp.TetrisBaseListModel) r4
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L37
            goto L28
        L37:
            r5 = move-exception
            goto L8a
        L39:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r4 = r11.LIZIZ()
            com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2 r4 = (com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2) r4
            java.lang.Object r9 = r11.request()
            X.13x9 r9 = (X.C20218813x9) r9
            r4.n = r9
            java.util.LinkedHashMap r0 = X.C20218913xA.LIZIZ(r9, r4)     // Catch: java.lang.Exception -> L89
            com.ss.android.ugc.aweme.follow.presenter.FollowFeedList r2 = r10.getFollowFeedListWithCache(r9, r0, r4)     // Catch: java.lang.Exception -> L89
            X.13ww r0 = X.C20217513ww.LIZ     // Catch: java.lang.Exception -> L89
            r0.getClass()     // Catch: java.lang.Exception -> L89
            boolean r0 = com.ss.android.ugc.aweme.follow.experiment.FollowFeedFakeRefresh.LIZIZ()     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L63
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L89
            X.C20217513ww.LJI = r0     // Catch: java.lang.Exception -> L89
        L63:
            if (r2 == 0) goto L7c
            kotlinx.coroutines.flow.MutableSharedFlow r1 = r4.LJIILIIL()     // Catch: java.lang.Exception -> L89
            X.0cYH r0 = X.C1020750cYo.LIZLLL     // Catch: java.lang.Exception -> L89
            X.0cYo r0 = X.C1020420cYH.LIZ(r0, r2)     // Catch: java.lang.Exception -> L89
            r7.L$0 = r4     // Catch: java.lang.Exception -> L89
            r7.L$1 = r9     // Catch: java.lang.Exception -> L89
            r7.label = r3     // Catch: java.lang.Exception -> L89
            java.lang.Object r0 = r1.emit(r0, r7)     // Catch: java.lang.Exception -> L89
            if (r0 != r6) goto L28
            goto Lca
        L7c:
            r7.L$0 = r4     // Catch: java.lang.Exception -> L89
            r7.L$1 = r9     // Catch: java.lang.Exception -> L89
            r7.label = r5     // Catch: java.lang.Exception -> L89
            java.lang.Object r0 = r11.LIZ(r9, r7)     // Catch: java.lang.Exception -> L89
            if (r0 != r6) goto L28
            goto Lcb
        L89:
            r5 = move-exception
        L8a:
            java.lang.String r3 = "c.s.a.u.aw.fo.pre.new14.ha.req1.cac6"
            java.lang.String r2 = "h"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            kotlinx.coroutines.flow.MutableSharedFlow r4 = r4.LJIILIIL()
            X.0cYH r0 = X.C1020750cYo.LIZLLL
            com.ss.android.ugc.aweme.follow.monitor.FollowMonitorException r3 = new com.ss.android.ugc.aweme.follow.monitor.FollowMonitorException
            r3.<init>(r5, r9)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r0.getClass()
            X.0cYo r1 = new X.0cYo
            r0 = 0
            r1.<init>(r0, r3, r2)
            r7.L$0 = r0
            r7.L$1 = r0
            r7.label = r8
            java.lang.Object r0 = r4.emit(r1, r7)
            if (r0 != r6) goto L28
            return r6
        Lbb:
            com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler$handle$1 r7 = new com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler$handle$1
            r7.<init>(r12)
            goto L12
        Lc2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lca:
            return r6
        Lcb:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final FollowFeedList getFollowFeedListWithCache(C20218813x9 c20218813x9, Map<String, String> map, FollowFeedModelV2 followFeedModelV2) {
        if (c20218813x9.LJIILL) {
            return fakeColdStartRefresh(map, followFeedModelV2);
        }
        return fakeNormalRefresh(map, followFeedModelV2);
    }
}
