package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.C1030290coC;
import X.C1271630j5S;
import X.C19470910zo;
import X.C20137313k0;
import X.C20217813wz;
import X.C20218413x5;
import X.C20218813x9;
import X.C20218913xA;
import X.C20219013xB;
import X.InterfaceC1020340cY9;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.FollowFeedEmptyRecUserOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.FollowFeedGlobalUnwatchStateMachine;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import com.ss.android.ugc.aweme.follow.gson.GsonGetter;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class DataEmptyHandler extends FollowFeedResponseHandler {
    @Override // com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return super.canHandle(chain);
    }

    private final boolean tryInsertRecUserCard(FollowFeedList followFeedList) {
        if (!C1030290coC.LIZ() && (!FollowFeedEmptyRecUserOpt.LIZ() || ((Number) FollowFeedEmptyRecUserOpt.LIZ.getValue()).intValue() != 2)) {
            return false;
        }
        if (followFeedList != null) {
            followFeedList.setItems(CollectionsKt__CollectionsKt.mutableListOf(C20218413x5.LIZ(RecUserTrigger.EMPTY_PAGE)));
        }
        return true;
    }

    private final void monitorGlobalDistinctFromInsert(FollowFeedModelV2 followFeedModelV2) {
        String aid;
        if (C20137313k0.LIZIZ) {
            Iterator it = ((HashSet) followFeedModelV2.i).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = pair.first;
                if (obj != null && ((BaseFlowFeed) obj).getAweme() != null) {
                    Aweme aweme = ((BaseFlowFeed) pair.first).getAweme();
                    String str = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    C20218813x9 c20218813x9 = followFeedModelV2.n;
                    if (c20218813x9 != null) {
                        str = c20218813x9.LJIIIIZZ;
                    }
                    boolean zEquals = TextUtils.equals(aid, str);
                    String str2 = (String) pair.second;
                    Intrinsics.checkNotNull(aweme);
                    String aid2 = aweme.getAid();
                    Object obj2 = pair.first;
                    Intrinsics.checkNotNull(obj2);
                    C20219013xB.LIZ("on_response", str2, aid2, Boolean.valueOf(((FollowFeed) obj2).isFromSort()), Boolean.valueOf(zEquals));
                }
            }
        }
    }

    private final void tryInsertSinkData(FollowFeedModelV2 followFeedModelV2) {
        List<FollowFeed> items;
        Aweme aweme;
        String tag;
        IUnwatchStateMachine.WatchedScene watchedScene;
        FollowFeedList data = followFeedModelV2.getData();
        if (data != null && (items = data.getItems()) != null && C20137313k0.LIZ == 2 && (!followFeedModelV2.j.isEmpty())) {
            HashSet hashSet = new HashSet();
            for (FollowFeed followFeed : items) {
                if (followFeed.getAweme() != null) {
                    Aweme aweme2 = followFeed.getAweme();
                    Intrinsics.checkNotNull(aweme2);
                    if (!TextUtils.isEmpty(aweme2.getAid())) {
                        Aweme aweme3 = followFeed.getAweme();
                        Intrinsics.checkNotNull(aweme3);
                        hashSet.add(aweme3.getAid());
                    }
                }
            }
            Iterator<FollowFeed> it = followFeedModelV2.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                FollowFeed next = it.next();
                if (next.getAweme() != null) {
                    Aweme aweme4 = next.getAweme();
                    Intrinsics.checkNotNull(aweme4);
                    if (!TextUtils.isEmpty(aweme4.getAid()) && (aweme = next.getAweme()) != null && aweme.getFollowStatus() == 1) {
                        Aweme aweme5 = next.getAweme();
                        Intrinsics.checkNotNull(aweme5);
                        if (!hashSet.contains(aweme5.getAid())) {
                            items.add(next);
                            Aweme aweme6 = next.getAweme();
                            Intrinsics.checkNotNull(aweme6);
                            hashSet.add(aweme6.getAid());
                            FollowFeedGlobalUnwatchStateMachine followFeedGlobalUnwatchStateMachine = FollowFeedGlobalUnwatchStateMachine.b;
                            String awemeAuthorId = next.getAwemeAuthorId();
                            Aweme aweme7 = next.getAweme();
                            Intrinsics.checkNotNull(aweme7);
                            C19470910zo c19470910zoLJIIIZ = followFeedGlobalUnwatchStateMachine.a.LJIIIZ(aweme7.getAid(), awemeAuthorId);
                            if (c19470910zoLJIIIZ != null && (watchedScene = c19470910zoLJIIIZ.LIZLLL) != null) {
                                Intrinsics.checkNotNull(watchedScene);
                                tag = watchedScene.getTag();
                            } else {
                                tag = null;
                            }
                            Aweme aweme8 = next.getAweme();
                            Intrinsics.checkNotNull(aweme8);
                            C20219013xB.LIZ("on_sink_into", tag, aweme8.getAid(), Boolean.valueOf(next.isFromSort()), null);
                        }
                    }
                }
            }
            followFeedModelV2.j.clear();
        }
    }

    private final void monitorDeleteDuplicate(List<String> list, String str) throws JSONException {
        if (!CollectionUtils.isEmpty(list)) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("request_id", str);
            eventJsonBuilderNewBuilder.addValuePair("user_id", AccountProxyService.userService().getCurUserId());
            eventJsonBuilderNewBuilder.addValuePair("list_count", Integer.valueOf(list.size()));
            eventJsonBuilderNewBuilder.addValuePair("item_ids_str", C20218913xA.LIZJ(list));
            eventJsonBuilderNewBuilder.addValuePair("page_type", "homepage_follow");
            C1271630j5S.LJIIJJI(eventJsonBuilderNewBuilder);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.follow.presenter.FollowFeedList] */
    private final void checkAndGetCache(FollowFeedModelV2 followFeedModelV2, FollowFeedList followFeedList) {
        int size;
        if (followFeedList != null && followFeedList.needUseCache()) {
            if (followFeedModelV2.getData() == null || CollectionUtils.isEmpty(followFeedModelV2.getData().getItems())) {
                C20217813wz.LIZ.getClass();
                if (C20217813wz.LIZ()) {
                    String strLJIIZILJ = FileHelper.LJIIZILJ(C20217813wz.LIZJ());
                    Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "readFile(...)");
                    try {
                        ?? r0 = (FollowFeedList) C20217813wz.LIZIZ.fromJson(strLJIIZILJ, FollowFeedList.class);
                        if (r0 != 0) {
                            followFeedModelV2.mData = r0;
                            List<FollowFeed> items = r0.getItems();
                            if (items != null) {
                                size = items.size();
                            } else {
                                size = 0;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("item_cnt", size);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("followfeed_snapshot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataEmptyHandler", "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataEmptyHandler", "checkAndGetCache", "(Lcom/ss/android/ugc/aweme/follow/presenter/newmodel/FollowFeedModelV2;Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedList;)V", "0");
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.ca.fol22", "jsoobj", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    private final FollowFeedList getLoadMoreLazyParseData(String str, FollowFeedModelV2 followFeedModelV2) {
        FollowFeedList followFeedList = (FollowFeedList) GsonProtectorUtils.fromJson(GsonGetter.LIZ(), str, FollowFeedList.class);
        if (followFeedList != null && followFeedList.getItems() != null) {
            List<FollowFeed> items = followFeedList.getItems();
            Intrinsics.checkNotNull(items);
            if (items.size() > 1) {
                List<FollowFeed> items2 = followFeedList.getItems();
                Intrinsics.checkNotNull(items2);
                List<FollowFeed> items3 = followFeedList.getItems();
                Intrinsics.checkNotNull(items3);
                followFeedList.setItems(items2.subList(1, items3.size()));
                followFeedList.setRequestId(followFeedModelV2.k);
                followFeedModelV2.k = "";
                followFeedList.setLastViewData(null);
                return followFeedList;
            }
        }
        return null;
    }

    private final void insertSinkDataAfterRefreshEmpty(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        Aweme aweme;
        String tag;
        IUnwatchStateMachine.WatchedScene watchedScene;
        if ((!followFeedModelV2.j.isEmpty()) && C20137313k0.LIZ == 2 && followFeedList.getItems() != null && CollectionUtils.isEmpty(followFeedList.getItems()) && followFeedModelV2.getListQueryType() == 1) {
            HashSet hashSet = new HashSet();
            Iterator<FollowFeed> it = followFeedModelV2.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                FollowFeed next = it.next();
                if (next.getAweme() != null) {
                    Aweme aweme2 = next.getAweme();
                    Intrinsics.checkNotNull(aweme2);
                    if (!TextUtils.isEmpty(aweme2.getAid()) && (aweme = next.getAweme()) != null && aweme.getFollowStatus() == 1) {
                        Aweme aweme3 = next.getAweme();
                        Intrinsics.checkNotNull(aweme3);
                        if (!hashSet.contains(aweme3.getAid())) {
                            List<FollowFeed> items = followFeedList.getItems();
                            Intrinsics.checkNotNull(items);
                            items.add(next);
                            Aweme aweme4 = next.getAweme();
                            Intrinsics.checkNotNull(aweme4);
                            hashSet.add(aweme4.getAid());
                            FollowFeedGlobalUnwatchStateMachine followFeedGlobalUnwatchStateMachine = FollowFeedGlobalUnwatchStateMachine.b;
                            String awemeAuthorId = next.getAwemeAuthorId();
                            Aweme aweme5 = next.getAweme();
                            Intrinsics.checkNotNull(aweme5);
                            C19470910zo c19470910zoLJIIIZ = followFeedGlobalUnwatchStateMachine.a.LJIIIZ(aweme5.getAid(), awemeAuthorId);
                            if (c19470910zoLJIIIZ != null && (watchedScene = c19470910zoLJIIIZ.LIZLLL) != null) {
                                Intrinsics.checkNotNull(watchedScene);
                                tag = watchedScene.getTag();
                            } else {
                                tag = null;
                            }
                            Aweme aweme6 = next.getAweme();
                            Intrinsics.checkNotNull(aweme6);
                            C20219013xB.LIZ("on_sink_into_refresh_empty", tag, aweme6.getAid(), Boolean.valueOf(next.isFromSort()), null);
                        }
                    }
                }
            }
            followFeedModelV2.j.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6 A[EDGE_INSN: B:54:0x00b6->B:40:0x00b6 BREAK  A[LOOP:0: B:32:0x008f->B:57:?], EDGE_INSN: B:55:0x00b6->B:40:0x00b6 BREAK  A[LOOP:0: B:32:0x008f->B:57:?], EDGE_INSN: B:56:0x00b6->B:40:0x00b6 BREAK  A[LOOP:0: B:32:0x008f->B:57:?]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.follow.presenter.FollowFeedList>, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.Object r4 = r8.LIZIZ()
            com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2 r4 = (com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2) r4
            java.lang.Object r0 = r8.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            DATA r6 = r0.LIZ
            com.ss.android.ugc.aweme.follow.presenter.FollowFeedList r6 = (com.ss.android.ugc.aweme.follow.presenter.FollowFeedList) r6
            int r1 = r4.getListQueryType()
            r0 = 1
            r3 = 0
            if (r1 != r0) goto L5e
            if (r6 == 0) goto L56
            java.util.List r0 = r6.getItems()
        L1e:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L5e
            java.lang.String r1 = "FollowFeedModelV2"
            java.lang.String r0 = "follow feed refresh filter empty,try use lazy data to parse"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0)
            X.13wz r0 = X.C20217813wz.LIZ
            r0.getClass()
            java.lang.String r1 = X.C20217813wz.LIZJ
            X.C20217813wz.LIZJ = r3
            if (r1 == 0) goto L5b
            int r0 = r1.length()
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.follow.presenter.FollowFeedList r2 = r7.getLoadMoreLazyParseData(r1, r4)
            if (r2 == 0) goto L5b
            kotlinx.coroutines.flow.MutableSharedFlow r1 = r4.LJIILIIL()
            X.0cYo r0 = new X.0cYo
            r0.<init>(r2, r3, r3)
            java.lang.Object r1 = r1.emit(r0, r9)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L58
            return r1
        L56:
            r0 = r3
            goto L1e
        L58:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5b:
            r7.checkAndGetCache(r4, r6)
        L5e:
            if (r6 == 0) goto L6e
            r7.insertSinkDataAfterRefreshEmpty(r6, r4)
            java.lang.String r1 = r6.getRequestId()
            if (r1 == 0) goto L6e
            java.util.List<java.lang.String> r0 = r4.h
            r7.monitorDeleteDuplicate(r0, r1)
        L6e:
            r7.monitorGlobalDistinctFromInsert(r4)
            T r0 = r4.mData
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.follow.presenter.FollowFeedList r0 = (com.ss.android.ugc.aweme.follow.presenter.FollowFeedList) r0
            java.util.List r0 = r0.getItems()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto Ld3
            T r0 = r4.mData
            com.ss.android.ugc.aweme.follow.presenter.FollowFeedList r0 = (com.ss.android.ugc.aweme.follow.presenter.FollowFeedList) r0
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto Ld3
            java.util.Iterator r5 = r0.iterator()
        L8f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r2 = r5.next()
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r2 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r2
            int r1 = r2.getFeedType()
            r0 = 65280(0xff00, float:9.1477E-41)
            if (r1 == r0) goto Lb6
            int r1 = r2.getFeedType()
            r0 = 65298(0xff12, float:9.1502E-41)
            if (r1 == r0) goto Lb6
            int r1 = r2.getFeedType()
            r0 = 65303(0xff17, float:9.1509E-41)
            if (r1 != r0) goto L8f
        Lb6:
            boolean r0 = r4.isHasMore()
            if (r0 != 0) goto Lc4
            r7.tryInsertSinkData(r4)
            com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger r0 = com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger.EMPTY_HISTORY_DATA
            r4.LJJJJ(r0)
        Lc4:
            java.lang.Object r0 = r8.request()
            java.lang.Object r1 = r8.LIZ(r0, r9)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Le6
            return r1
        Ld3:
            if (r6 == 0) goto Ld9
            java.util.List r3 = r6.getItems()
        Ld9:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r3)
            if (r0 == 0) goto Lb6
            boolean r0 = r7.tryInsertRecUserCard(r6)
            r4.o = r0
            goto Lc4
        Le6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataEmptyHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
