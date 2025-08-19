package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C0USB;
import X.C1072860dur;
import X.C1389030m8o;
import X.C1754050vdY;
import X.C1847890y4u;
import X.C1848000y55;
import X.C1848020y57;
import X.C1849860y85;
import X.C1850540y9B;
import X.C1850960y9r;
import X.C1850990y9u;
import X.C1851010y9w;
import X.C1851020y9x;
import X.C1851190yAE;
import X.C1851200yAF;
import X.C1851210yAG;
import X.C1852270yBy;
import X.C1853530yE0;
import X.C433250Gs4;
import X.C482901nc;
import X.C519570KJc;
import X.C960410azU;
import X.InterfaceC1850980y9t;
import X.InterfaceC1851540yAn;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ActiveStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BirthdayInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.MentionFeedInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfRecommendInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ShareAwemeFeedInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopOnlineListFilterInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarHost;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS4S1211000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class TopOnlineUserListController implements InterfaceC1851540yAn, ByteXGenericLifecycleObserver {
    public static RecommendUserResponse c;
    public volatile Disposable a;
    public static final Set<Class<? extends BaseInfo>> b = SetsKt__SetsKt.setOf((Object[]) new Class[]{SelfRecommendInfo.class, LiveInfo.class, BirthdayInfo.class, ActiveStatusInfo.class, OnlineListPrivacySetting.class, RecommendFriendsInfo.class, ShareAwemeFeedInfo.class, MentionFeedInfo.class});
    public static final Lazy<Integer> d = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(638));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onSessionListFragmentResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onSessionListFragmentResume() {
        throw null;
    }

    @Override // X.InterfaceC1851540yAn
    public final void onListRequestError() {
        RecommendFriendsInfo recommendFriendsInfo;
        IMLog.e("TopOnlineUserList", "onListRequestError");
        if (!ListUtils.isEmpty(null)) {
            Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) null);
            if (!(objFirst instanceof RecommendFriendsInfo) || (recommendFriendsInfo = (RecommendFriendsInfo) objFirst) == null || !recommendFriendsInfo.f10812t) {
                return;
            }
        }
        LIZJ(this, null, null, 14);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable;
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        PlatformAbility.LIZIZ.getChallenge().unregister();
        C1850960y9r c1850960y9r = C1850960y9r.a;
        Object obj = null;
        Intrinsics.checkNotNullParameter(null, "listener");
        Iterator it = ((ArrayList) C1850960y9r.b).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Reference) next).get(), (Object) null)) {
                obj = next;
                break;
            }
        }
        List<WeakReference<InterfaceC1850980y9t>> list = C1850960y9r.b;
        TypeIntrinsics.asMutableCollection(list).remove(obj);
        if (((ArrayList) list).size() == 0) {
            PlatformAbility.LIZIZ.getSecurityCompliance().LJFF(c1850960y9r);
        }
        IMLog.i("TopOnlineUserList", "onDestroy");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void OnOnlineListResetFetchTimeEvent(C1847890y4u event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog iMLog = IMLog.LIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBlockUserEvent(C1851010y9w event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1851020y9x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZIZ(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMentionFeedStatusChangeEvent(C1072860dur event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(Boolean.FALSE, "mention_feed_event");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUnreadCloseFriendChangeEvent(C1851210yAG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("close friend resetLastFetchTime");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserActiveStatusChangeEvent(C0USB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != UserActiveStatusManager.LJIL()) {
        } else {
            throw null;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVirtualAvatarGeneral(C1851200yAF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(Boolean.FALSE, "virtual_avatar_success");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClickWatchLiveTogetherEvent(C960410azU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ) {
            return;
        }
        LIZ(Boolean.FALSE, "watch_live_together_action");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseBigRoomEntranceEvent(C1852270yBy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i("TopOnlineUserList", "onCloseBigRoomEntranceEvent");
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null) {
            LIZJ(this, recommendUserResponse, "close_big_room_entrance", 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseVirtualEntranceActionEvent(C1848020y57 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null) {
            LIZJ(this, recommendUserResponse, "close_virtual_entrance", 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDefaultLongClickEixt(C519570KJc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null) {
            LIZJ(this, recommendUserResponse, "long_click_exit", 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshPastMemoryEntranceEvent(C1389030m8o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null) {
            LIZJ(this, recommendUserResponse, "refresh_pastmemory_entrance", 8);
        }
    }

    public final void LIZIZ(int i) {
        RecommendUserResponse recommendUserResponse;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFriends().LJIILLIIL();
        if (i != 0) {
            platformAbility.getFriends().LJJI();
            if (i != 1) {
                platformAbility.getFriends().LJIJ();
                if (i != 2) {
                    platformAbility.getFriends().LJJJJJ();
                    if (i != 4) {
                        return;
                    }
                }
            }
        }
        platformAbility.getFriends().LJJJJJ();
        if (i != 4 && (recommendUserResponse = c) != null) {
            LIZJ(this, recommendUserResponse, "close_friends_action", 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChallengeClickEvent(C433250Gs4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChallengeClickEvent1 : ");
        sb.append(event.LIZ);
        sb.append(' ');
        sb.append(event.LIZIZ);
        ALog.i("TopOnlineUserList", StringBuilderCache.release(sb));
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReduceRecommendUserEvent(C1850540y9B event) {
        List<RecommendFriendsInfo> friends;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null && (friends = recommendUserResponse.getFriends()) != null) {
            Iterator<T> it = friends.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((RecommendFriendsInfo) next).LJII(), str)) {
                    if (next != null) {
                        List<? extends RecommendFriendsInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) friends);
                        mutableList.remove(next);
                        recommendUserResponse.LJJZ(mutableList);
                    }
                }
            }
            LIZJ(this, recommendUserResponse, "onReduceRecommendUser", 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVirtualAvatarEdit(C1851190yAE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1848000y55.LIZIZ = false;
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null) {
            VirtualAvatarHost virtualAvatarHostLJJLL = recommendUserResponse.LJJLL();
            if (virtualAvatarHostLJJLL != null) {
                virtualAvatarHostLJJLL.LIZLLL();
            }
            C1853530yE0.LJFF(recommendUserResponse);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeLong("key_top_window_friend_list_cache_time", System.currentTimeMillis());
            IMLog iMLog = IMLog.LIZ;
            LIZJ(this, recommendUserResponse, "virtual_avatar_success", 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendShareFeedEntranceEvent(C1849860y85 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i("TopOnlineUserList", "onCloseFriendShareFeedEntranceEvent");
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null) {
            List<RecommendFriendsInfo> friends = recommendUserResponse.getFriends();
            if (friends != null) {
                for (RecommendFriendsInfo recommendFriendsInfo : friends) {
                    if (recommendFriendsInfo.LJIILIIL() != null && Intrinsics.areEqual(recommendFriendsInfo.LJIIL(), event.LIZ)) {
                        recommendFriendsInfo.LJJIJIIJI();
                    }
                }
            }
            LIZJ(this, recommendUserResponse, "close_friend_share_feed", 8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateUiEvent(C1850990y9u event) {
        List<RecommendFriendsInfo> friends;
        long jLongValue;
        Intrinsics.checkNotNullParameter(event, "event");
        RecommendUserResponse recommendUserResponse = c;
        if (recommendUserResponse != null && (friends = recommendUserResponse.getFriends()) != null) {
            for (RecommendFriendsInfo recommendFriendsInfo : friends) {
                String str = event.LIZ;
                if (str != null && Intrinsics.areEqual(recommendFriendsInfo.LJIIL(), str)) {
                    UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                    Long lLJIIJ = UserActiveStatusManager.LJIIJ(str);
                    if (lLJIIJ != null) {
                        jLongValue = lLJIIJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    recommendFriendsInfo.LJJII(jLongValue);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUpdateUiEvent-");
                    sb.append(str);
                    LIZJ(this, recommendUserResponse, StringBuilderCache.release(sb), 8);
                }
            }
        }
    }

    public final void LIZ(Boolean bool, String source) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(source, "source");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else if (System.currentTimeMillis() - 0 < 60000) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            throw null;
        }
        throw null;
    }

    @Override // X.InterfaceC1851540yAn
    public final void onListRequestSuccess(RecommendUserResponse recommendUserResponse, String source) {
        String str;
        Long lValueOf;
        List<TopOnlineListFilterInfo> filterList;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        BaseResponse.ServerTimeExtra serverTimeExtra2;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logid = ");
        if (recommendUserResponse != null && (serverTimeExtra2 = recommendUserResponse.extra) != null) {
            str = serverTimeExtra2.logid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", now = ");
        if (recommendUserResponse != null && (serverTimeExtra = recommendUserResponse.extra) != null) {
            lValueOf = Long.valueOf(serverTimeExtra.now);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", localTime = ");
        sb.append(System.currentTimeMillis());
        IMLog.i("TopOnlineUserList", StringBuilderCache.release(sb));
        c = recommendUserResponse;
        if (recommendUserResponse != null && (filterList = recommendUserResponse.getFilterList()) != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = filterList.iterator();
            while (it.hasNext()) {
                String strLIZJ = ((TopOnlineListFilterInfo) it.next()).LIZJ();
                if (strLIZJ != null) {
                    hashSet.add(strLIZJ);
                }
            }
            throw null;
        }
        throw null;
    }

    public static void LIZJ(TopOnlineUserListController topOnlineUserListController, RecommendUserResponse recommendUserResponse, String str, int i) {
        boolean z;
        int i2;
        String str2 = str;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        topOnlineUserListController.getClass();
        C482901nc.LIZIZ(new ALambdaS4S1211000_36(z, str2, i2, recommendUserResponse, topOnlineUserListController, 0));
    }
}
