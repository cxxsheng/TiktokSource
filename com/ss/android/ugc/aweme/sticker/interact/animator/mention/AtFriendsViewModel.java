package com.ss.android.ugc.aweme.sticker.interact.animator.mention;

import X.C0T0Q;
import X.C1279710jIU;
import X.C1383860m0T;
import X.C1385110m2U;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.CallableC1385100m2T;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.friends.api.SummonFriendApi;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class AtFriendsViewModel implements C0T0Q {
    public boolean LIZ;
    public String LIZIZ = "";
    public C1385110m2U LIZJ = new C1385110m2U(new ArrayList(), true, 0);
    public final Lazy LIZLLL;
    public final List<User> LJ;
    public final List<User> LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final List<User> LIZJ() {
        return (List) this.LIZLLL.getValue();
    }

    public AtFriendsViewModel() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS327S0000000_29.get$arr$(552));
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1386));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 415));
    }

    public static List LIZIZ(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            if (!arrayList.contains(user) && !Intrinsics.areEqual(user.getUid(), C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
                arrayList.add(user);
            }
        }
        return arrayList;
    }

    @Override // X.C0T0Q
    public final Task<C1385110m2U> LIZ(boolean z, boolean z2) {
        if (z) {
            this.LIZJ = new C1385110m2U(new ArrayList(), true, 0L);
        }
        Task<C1385110m2U> taskCallInBackground = Task.callInBackground(new CallableC1385100m2T(true, this, this.LIZJ.LIZJ, true, z2));
        Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "queryFriends$default(...)");
        return taskCallInBackground;
    }

    public static final void LJ(AtFriendsViewModel atFriendsViewModel, String str) {
        List<User> users;
        Object next;
        String imprId;
        ArrayList arrayList = new ArrayList();
        try {
            ((C1279710jIU) C2268221DjV.LIZ().getSummonFriendService()).getClass();
            RecentFriendModel recentFriendModelLIZ = SummonFriendApi.LIZ();
            if (recentFriendModelLIZ != null && (users = recentFriendModelLIZ.getUsers()) != null && (!users.isEmpty())) {
                for (User user : users) {
                    if (!TextUtils.isEmpty(user.getUid())) {
                        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                        AtFriendLogPbManager atFriendLogPbManagerLIZ = C1383860m0T.LIZ();
                        String uid = user.getUid();
                        String str2 = "";
                        if (uid == null) {
                            uid = "";
                        }
                        LogPbBean logPb = recentFriendModelLIZ.getLogPb();
                        if (logPb != null && (imprId = logPb.getImprId()) != null) {
                            str2 = imprId;
                        }
                        atFriendLogPbManagerLIZ.LIZJ(uid, str, str2);
                    }
                    if (arrayList.size() < 10) {
                        Iterator<T> it = atFriendsViewModel.LIZJ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((User) next).getUid(), user.getUid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        User user2 = (User) next;
                        if (user2 != null) {
                            user = user2;
                        }
                        Intrinsics.checkNotNull(user);
                        arrayList.add(user);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.atf1", "seakwor4rec5fri", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1776250wDM.LIZIZ, e.getMessage());
        }
        ((ArrayList) atFriendsViewModel.LJ).addAll(arrayList);
    }

    public final List<User> LIZLLL(List<? extends User> data, String keyWord, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        C2268221DjV.LIZ().getSummonFriendService().getClass();
        IExternalContactService contactService = IMProxy.get().getContactService();
        ArrayList arrayList = new ArrayList();
        Iterator<? extends User> it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(IMUser.fromUser(it.next()));
        }
        List<User> listLIZ = C1279710jIU.LIZ(contactService.searchFollowIMUser(arrayList, keyWord, z));
        String lowerCase = keyWord.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        for (User user : data) {
            String uniqueId = user.getUniqueId();
            if (uniqueId != null && uniqueId.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                String uniqueId2 = user.getUniqueId();
                Intrinsics.checkNotNull(uniqueId2);
                if (!TextUtils.isEmpty(uniqueId2)) {
                    String lowerCase2 = uniqueId2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) lowerCase, false, 2, (Object) null)) {
                        ((ArrayList) listLIZ).add(user);
                    }
                }
            } else {
                String shortId = user.getShortId();
                if (shortId == null) {
                    shortId = "";
                }
                if (!TextUtils.isEmpty(shortId)) {
                    String lowerCase3 = shortId.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) lowerCase, false, 2, (Object) null)) {
                        ((ArrayList) listLIZ).add(user);
                    }
                }
            }
        }
        if (this.LIZ) {
            Intrinsics.checkNotNull(listLIZ);
            List listLIZIZ = LIZIZ(listLIZ);
            ArrayList arrayList2 = (ArrayList) listLIZ;
            arrayList2.clear();
            arrayList2.addAll(listLIZIZ);
        }
        return listLIZ;
    }
}
