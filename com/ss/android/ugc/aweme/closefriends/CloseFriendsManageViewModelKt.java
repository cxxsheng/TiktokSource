package com.ss.android.ugc.aweme.closefriends;

import X.C103Y;
import X.C113D;
import X.C194774112b;
import android.os.Looper;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsManageViewModelKt {
    public static final C113D LIZ(C113D c113d) {
        Intrinsics.checkNotNullParameter(c113d, "<this>");
        List<Object> list = c113d.LIZ;
        boolean z = c113d.LIZIZ;
        c113d.getClass();
        return C113D.LIZ(list, z, null, true, true, null);
    }

    public static final Pair<List<FriendList>, C194774112b> LIZLLL(Pair<? extends List<? extends FriendList>, C194774112b> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return TuplesKt.to(LIZJ(pair.getFirst()), pair.getSecond());
    }

    public static final List<FriendList> LIZJ(List<? extends FriendList> from) {
        String uid;
        int iIntValue;
        Intrinsics.checkNotNullParameter(from, "from");
        Map<String, CloseFriendModel> mapLJFF = CloseFriendsDataService.INSTANCE.LJFF();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (FriendList friendList : from) {
            User user = friendList.getUser();
            Integer numValueOf = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            CloseFriendModel closeFriendModel = mapLJFF.get(uid);
            if (closeFriendModel != null) {
                numValueOf = Integer.valueOf(closeFriendModel.getCloseFriendType());
            }
            User user2 = friendList.getUser();
            boolean z = false;
            if (user2 != null) {
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                user2.setCloseFriendType(iIntValue);
            }
            if (numValueOf != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 3)) {
                z = true;
            }
            User user3 = friendList.getUser();
            if (user3 != null) {
                user3.setIsCloseFriend(ObjectExtKt.toInt(z));
            }
            if (z) {
                arrayList.add(friendList);
            } else {
                arrayList2.add(friendList);
            }
        }
        arrayList.addAll(arrayList2);
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(116), 31, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshByCloseFriends names:");
        sb.append(strJoinToString$default);
        C103Y.LIZ(StringBuilderCache.release(sb));
        return arrayList;
    }

    public static final void LJ(List list, Function1 predicate) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
    }

    public static final void LJFF(MediatorLiveData mediatorLiveData, Object obj) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<this>");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            mediatorLiveData.setValue(obj);
        } else {
            mediatorLiveData.postValue(obj);
        }
    }

    public static final C113D LIZIZ(C113D c113d, List<? extends Object> data, boolean z) {
        Intrinsics.checkNotNullParameter(c113d, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        c113d.getClass();
        return C113D.LIZ(data, z, null, false, true, null);
    }
}
