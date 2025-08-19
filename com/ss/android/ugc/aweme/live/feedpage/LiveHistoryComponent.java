package com.ss.android.ugc.aweme.live.feedpage;

import X.AbstractC928140a9R;
import X.C1EWD;
import X.C2178201A6l;
import X.C908570Zds;
import X.C928150a9S;
import X.C928160a9T;
import X.InterfaceC1659530tB6;
import X.InterfaceC928340a9l;
import X.RunnableC499230JbC;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.live.feedpage.LiveHistoryComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes16.dex */
public final class LiveHistoryComponent extends AbsFeedComponent {
    public final Lazy j;
    public volatile boolean k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveHistoryComponent";
    }

    public final InterfaceC928340a9l LJLJI() {
        return (InterfaceC928340a9l) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        AbstractC928140a9R abstractC928140a9RLJLJJLL = LJLJJLL();
        if (abstractC928140a9RLJLJJLL != null) {
            LJLJI().LIZIZ(abstractC928140a9RLJLJJLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        AbstractC928140a9R abstractC928140a9RLJLJJLL = LJLJJLL();
        if (abstractC928140a9RLJLJJLL != null) {
            LJLJI().LJII(abstractC928140a9RLJLJJLL);
        }
    }

    public final boolean LJLIL() {
        if (!Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot") || !ABManager.getInstance().getBooleanValue(true, "live_preview_0vv_record_unread", 31744, false)) {
            return false;
        }
        return true;
    }

    public final AbstractC928140a9R LJLJJLL() {
        String eventType = this.a.getFeedParamP().getEventType();
        if (Intrinsics.areEqual(eventType, "homepage_hot")) {
            return C928150a9S.LJFF;
        }
        if (Intrinsics.areEqual(eventType, "homepage_tablive")) {
            return C928160a9T.LJFF;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveHistoryComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(355));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC928140a9R abstractC928140a9RLJLJJLL = LJLJJLL();
        if (abstractC928140a9RLJLJJLL != null) {
            LJLJI().LJ(abstractC928140a9RLJLJJLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(final int i) {
        Aweme currentItem;
        Long lValueOf;
        super.onPageSelected(i);
        AbstractC928140a9R abstractC928140a9RLJLJJLL = LJLJJLL();
        if ((Intrinsics.areEqual(abstractC928140a9RLJLJJLL, C928150a9S.LJFF) || Intrinsics.areEqual(abstractC928140a9RLJLJJLL, C928160a9T.LJFF)) && (currentItem = this.a.feedDataContext().getCurrentItem()) != null && currentItem.isLive() && currentItem.getLiveRoom() != null) {
            Long lValueOf2 = null;
            if (1 != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove current live at ");
                sb.append(abstractC928140a9RLJLJJLL.LIZ);
                sb.append(", id = ");
                IRoom liveRoom = currentItem.getLiveRoom();
                if (liveRoom != null) {
                    lValueOf = Long.valueOf(liveRoom.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                C1EWD.LIZJ(4, "LiveHistoryComponent", StringBuilderCache.release(sb));
                InterfaceC928340a9l interfaceC928340a9lLJLJI = LJLJI();
                IRoom liveRoom2 = currentItem.getLiveRoom();
                if (liveRoom2 != null) {
                    lValueOf2 = Long.valueOf(liveRoom2.getId());
                }
                interfaceC928340a9lLJLJI.LJIILIIL(abstractC928140a9RLJLJJLL, String.valueOf(lValueOf2));
            }
        }
        LJJZ("onPageSelected");
        Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
        if (mainThreadHandler != null) {
            mainThreadHandler.postDelayed(new Runnable() { // from class: X.0a9m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid;
                    String nickName;
                    IRoom liveRoom3;
                    IBaseUser owner;
                    User author;
                    String aid2;
                    Long lValueOf3;
                    LiveHistoryComponent liveHistoryComponent = this.a;
                    int i2 = i;
                    liveHistoryComponent.getClass();
                    if (C3073010y.LIZ() > 0 && !C3074010z.LIZ() && Intrinsics.areEqual("homepage_hot", liveHistoryComponent.a.getFeedParamP().getEventType()) && i2 >= 1 && !liveHistoryComponent.k) {
                        liveHistoryComponent.k = true;
                        Aweme item = liveHistoryComponent.a.feedDataContext().getItem(i2 - 1);
                        if (item != null && item.isLive() && item.getLiveRoom() != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkReadLiveRedistribute markRead: ");
                            IRoom liveRoom4 = item.getLiveRoom();
                            if (liveRoom4 != null) {
                                lValueOf3 = Long.valueOf(liveRoom4.getId());
                            } else {
                                lValueOf3 = null;
                            }
                            sb2.append(lValueOf3);
                            C1EWD.LIZJ(4, "LiveHistoryComponent", StringBuilderCache.release(sb2));
                            liveHistoryComponent.LJLJI().LIZJ(item);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(C3073010y.LIZ());
                        long j = 0;
                        if (jCurrentTimeMillis > 0) {
                            Aweme currentItem2 = liveHistoryComponent.a.feedDataContext().getCurrentItem();
                            HashSet<String> hashSet = new HashSet<>();
                            int i3 = 0;
                            for (Map.Entry<String, String> entry : liveHistoryComponent.LJLJI().LJIIIIZZ().entrySet()) {
                                String key = entry.getKey();
                                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(entry.getValue());
                                LongRange longRange = new LongRange(j, jCurrentTimeMillis);
                                if (longOrNull != null && longRange.contains(longOrNull.longValue())) {
                                    if (currentItem2 != null) {
                                        aid2 = currentItem2.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    if (Intrinsics.areEqual(key, aid2)) {
                                        C1EWD.LIZJ(4, "LiveHistoryComponent", "checkReadLiveRedistribute ignoreCurrent");
                                    } else {
                                        hashSet.add(key);
                                    }
                                    i3++;
                                    if (i3 >= 5) {
                                        break;
                                    }
                                }
                                j = 0;
                            }
                            liveHistoryComponent.LJLJI().LJI(hashSet);
                            C2127808Fd c2127808Fd = new C2127808Fd();
                            if (hashSet.size() > 0) {
                                c2127808Fd.LIZ.LJFF = hashSet;
                                Aweme currentAweme = liveHistoryComponent.getCurrentAweme();
                                if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
                                    aid = "";
                                }
                                c2127808Fd.LIZ.LIZLLL = aid;
                                int iLJJLIL = liveHistoryComponent.LJJLIL();
                                DeleteParams deleteParams = c2127808Fd.LIZ;
                                deleteParams.LIZJ = iLJJLIL;
                                deleteParams.LIZIZ = 4;
                                deleteParams.LIZ = 1;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("直播消重回收 删除 ");
                                sb3.append(hashSet.size());
                                sb3.append(" 个直播预览流  消重回收窗口时间：");
                                sb3.append(C3073010y.LIZ());
                                sb3.append("   当前触发删除的item  ");
                                Aweme currentAweme2 = liveHistoryComponent.getCurrentAweme();
                                if (currentAweme2 == null || (author = currentAweme2.getAuthor()) == null || (nickName = author.getNickname()) == null) {
                                    Aweme currentAweme3 = liveHistoryComponent.getCurrentAweme();
                                    if (currentAweme3 != null && (liveRoom3 = currentAweme3.getLiveRoom()) != null && (owner = liveRoom3.getOwner()) != null) {
                                        nickName = owner.getNickName();
                                    } else {
                                        nickName = null;
                                    }
                                }
                                sb3.append(nickName);
                                C1EWD.LIZJ(4, "LiveHistoryComponent_", StringBuilderCache.release(sb3));
                                IFeedDataContext iFeedDataContextFeedDataContext = liveHistoryComponent.a.feedDataContext();
                                DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
                                Intrinsics.checkNotNullExpressionValue(deleteParamsLIZ, "build(...)");
                                iFeedDataContextFeedDataContext.LIZ(deleteParamsLIZ, "none");
                            }
                            liveHistoryComponent.k = false;
                        }
                    }
                }
            }, 100L);
        }
    }

    public final void LJJZ(String str) {
        Long lValueOf;
        List<Aweme> listLJFF = LJLJI().LJFF();
        if (listLJFF.isEmpty() || !C908570Zds.LIZLLL.LIZ() || !C2178201A6l.LIZLLL(getContext())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectNoDistributeFeed,from:");
        sb.append(str);
        C908570Zds.LIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listLJFF);
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IRoom liveRoom = ((Aweme) it.next()).getLiveRoom();
                if (liveRoom != null && (lValueOf = Long.valueOf(liveRoom.getId())) != null) {
                    arrayList2.add(lValueOf);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() > 0) {
                LJLJI().LIZ(C928150a9S.LJFF, strJoinToString$default);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", strJoinToString$default), TuplesKt.to("count", String.valueOf(arrayList.size())));
                mapMutableMapOf.put("type", "no_distribute");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_feed_recycle", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.live.feedpage.LiveHistoryComponent", "com.ss.android.ugc.aweme.live.feedpage.LiveHistoryComponent", "reportNoDistributeFeed", "(Ljava/util/List;Ljava/lang/String;)V", "0");
                Map<String, Object> map = C908570Zds.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reportNoDistributeFeed: ");
                sb2.append(strJoinToString$default);
                sb2.append(" , from ");
                sb2.append(str);
                sb2.append(' ');
                C908570Zds.LIZ(StringBuilderCache.release(sb2));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Aweme aweme = (Aweme) it2.next();
                LJLJI().LJIIJJI(aweme);
                LJLJI().LJIIIZ(aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!LJLIL() || LJLJI().LJIIL().isEmpty()) {
            return;
        }
        ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 757);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            aLambdaS853S0100000_22.invoke();
        } else {
            ThreadUtils.runOnUiThread(new RunnableC499230JbC(aLambdaS853S0100000_22));
        }
        LJJZ("handleRefreshResult");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!LJLIL()) {
            return;
        }
        List<Aweme> listLJIIL = LJLJI().LJIIL();
        if (listLJIIL.isEmpty()) {
            return;
        }
        int awemePosition = this.a.feedDataContext().getAwemePosition(listLJIIL.get(0).getAid());
        int currentPosition = this.a.feedDataContext().getCurrentPosition();
        if (awemePosition >= 0 && currentPosition >= awemePosition + 12) {
            ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 756);
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                aLambdaS853S0100000_22.invoke();
            } else {
                ThreadUtils.runOnUiThread(new RunnableC499230JbC(aLambdaS853S0100000_22));
            }
        }
        LJJZ("handleLoadMore");
    }

    public final void LJL(String str, boolean z) {
        boolean z2;
        Long lValueOf;
        if (!LJLIL()) {
            return;
        }
        List<Aweme> listLJIIL = LJLJI().LJIIL();
        if (listLJIIL.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.addAll(listLJIIL);
        } else {
            for (Aweme aweme : listLJIIL) {
                int currentPosition = this.a.feedDataContext().getCurrentPosition();
                int awemePosition = this.a.feedDataContext().getAwemePosition(aweme.getAid());
                if (awemePosition >= 0 && currentPosition >= awemePosition + 12) {
                    arrayList.add(aweme);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IRoom liveRoom = ((Aweme) it.next()).getLiveRoom();
                if (liveRoom != null && (lValueOf = Long.valueOf(liveRoom.getId())) != null) {
                    arrayList2.add(lValueOf);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                LJLJI().LIZ(C928150a9S.LJFF, strJoinToString$default);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_nostream_recycle", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", strJoinToString$default), TuplesKt.to("count", String.valueOf(arrayList.size()))), "com.ss.android.ugc.aweme.live.feedpage.LiveHistoryComponent", "com.ss.android.ugc.aweme.live.feedpage.LiveHistoryComponent", "reportNoStreamFeed", "(ZLjava/util/List;Ljava/lang/String;)V", "0");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeNoStreamFeed: ");
                sb.append(strJoinToString$default);
                sb.append(" , from ");
                sb.append(str);
                C1EWD.LIZJ(4, "LiveHistoryComponent", StringBuilderCache.release(sb));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = (Aweme) it2.next();
                LJLJI().LIZLLL(aweme2);
                LJLJI().LJIIJ(aweme2);
                if (!z) {
                    this.a.feedDataContext().LJIIJ(aweme2.getAid(), "none");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("deleteByAid: ");
                    sb2.append(aweme2.getAid());
                    sb2.append(' ');
                    C1EWD.LIZJ(4, "LiveHistoryComponent", StringBuilderCache.release(sb2));
                }
            }
        }
    }
}
