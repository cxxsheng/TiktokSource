package com.ss.android.ugc.aweme.cmtmanager.qmodel;

import X.C1045350dCU;
import X.C1046170dDo;
import X.C1046950dF4;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.cmtmanager.utils.CmtPageType;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtModel extends ViewModel implements QModel {
    public static final /* synthetic */ int s = 0;
    public final C1046170dDo a;
    public final Lazy b;
    public Aweme c;
    public int d;
    public Comment e;
    public String f;
    public String g;
    public VideoCommentPageParam h;
    public CmtPageType i;
    public final Map<String, C1046950dF4> j;
    public final Map<String, String> k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public String f8937m;
    public final Set<Comment> n;
    public final List<User> o;
    public boolean p;
    public String q;
    public String r;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final C1045350dCU Zk1() {
        return (C1045350dCU) this.b.getValue();
    }

    public final String al1() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.n, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS382S0000000_24.get$arr$(20), 30, null);
    }

    public final void Yk1() {
        MutableLiveData<Integer> mutableLiveData;
        this.n.clear();
        ((ArrayList) this.o).clear();
        C1046170dDo c1046170dDo = this.a;
        if (c1046170dDo != null && (mutableLiveData = c1046170dDo.LJIIJJI) != null) {
            mutableLiveData.setValue(Integer.valueOf(this.n.size()));
        }
    }

    public final int dl1() {
        List<User> list = this.o;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<User> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUid());
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        mutableSet.remove(AccountProxyService.userService().getCurUser().getUid());
        return mutableSet.size();
    }

    public final String bl1() {
        String uid;
        String uid2 = AccountProxyService.userService().getCurUser().getUid();
        Set<Comment> set = this.n;
        ArrayList arrayList = new ArrayList();
        for (Comment comment : set) {
            User user = comment.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(uid, uid2)) {
                arrayList.add(comment);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS382S0000000_24.get$arr$(21), 30, null);
    }

    public final int cl1() {
        String uid;
        String uid2 = AccountProxyService.userService().getCurUser().getUid();
        Set<Comment> set = this.n;
        ArrayList arrayList = new ArrayList();
        for (Comment comment : set) {
            User user = comment.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(uid, uid2)) {
                arrayList.add(comment);
            }
        }
        return arrayList.size();
    }

    public final String el1() {
        List<User> list = this.o;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<User> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUid());
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        mutableSet.remove(AccountProxyService.userService().getCurUser().getUid());
        return CollectionsKt___CollectionsKt.joinToString$default(mutableSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(188), 30, null);
    }

    public final void fl1(Comment comment) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.n.remove(comment);
        User user = comment.getUser();
        if (user != null) {
            ((ArrayList) this.o).remove(user);
        }
        C1046170dDo c1046170dDo = this.a;
        if (c1046170dDo != null && (mutableLiveData = c1046170dDo.LJIIJJI) != null) {
            mutableLiveData.setValue(Integer.valueOf(this.n.size()));
        }
    }

    public CmtModel(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24((Activity) activity, 202));
        this.d = -1;
        this.i = CmtPageType.ManagerMain;
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.n = new LinkedHashSet();
        this.o = new ArrayList();
        this.r = "";
        this.a = new C1046170dDo(activity);
    }
}
