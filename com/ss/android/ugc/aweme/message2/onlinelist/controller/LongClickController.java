package com.ss.android.ugc.aweme.message2.onlinelist.controller;

import X.C1754050vdY;
import X.C1754620veT;
import X.C1850540y9B;
import X.C1851010y9w;
import X.C1851100yA5;
import X.C519570KJc;
import X.InterfaceC1851070yA2;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class LongClickController extends C1851100yA5 {
    public volatile boolean LIZIZ;
    public final Lazy LIZJ;

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBlockUserEvent(C1851010y9w event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongClickController(InterfaceC1851070yA2 iListHandler) {
        super(iListHandler);
        Intrinsics.checkNotNullParameter(iListHandler, "iListHandler");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS305S0000000_9.get$arr$(323));
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDefaultLongClickEixt(C519570KJc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RecommendUserResponse response = this.LIZ.getResponse();
        if (response != null) {
            this.LIZ.sortAndUpdate(response, false, "long_click_exit", 1);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReduceRecommendUserEvent(C1850540y9B event) {
        List<RecommendFriendsInfo> friends;
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        RecommendUserResponse response = this.LIZ.getResponse();
        if (response != null && (friends = response.getFriends()) != null) {
            Iterator<T> it = friends.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((RecommendFriendsInfo) next).LJII(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) next;
            if (recommendFriendsInfo != null) {
                List<? extends RecommendFriendsInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) friends);
                mutableList.remove(recommendFriendsInfo);
                String conversationId = C1754620veT.LIZJ(recommendFriendsInfo.LJIILLIIL(false));
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Set<String> set = (Set) this.LIZJ.getValue();
                set.add(conversationId);
                C1754050vdY.LJ().LIZ.storeStringSet("key_online_list_block_list", set);
                response.LJJZ(mutableList);
            }
            this.LIZ.sortAndUpdate(response, false, "onReduceRecommendUser", 1);
        }
    }

    public final void LIZIZ(Set<String> set, boolean z) {
        Set set2 = (Set) this.LIZJ.getValue();
        synchronized (set2) {
            set2.clear();
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    set2.add((String) it.next());
                }
            }
            this.LIZIZ = true;
            if (z) {
                C1754050vdY.LJ().LIZ.storeStringSet("key_online_list_block_list", set);
            }
        }
    }
}
