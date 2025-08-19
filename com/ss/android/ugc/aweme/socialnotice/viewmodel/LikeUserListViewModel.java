package com.ss.android.ugc.aweme.socialnotice.viewmodel;

import X.C0DWW;
import X.C16NA;
import android.text.TextUtils;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.jedi.LikeUserListRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes38.dex */
public final class LikeUserListViewModel extends JediBaseViewModel<LikeUserListState> {
    public final LikeUserListRepository a = new LikeUserListRepository();
    public final ListMiddleware<LikeUserListState, User, C16NA> b = new ListMiddleware<>(4, new ALambdaS926S0100000_42(this, 497), new ALambdaS926S0100000_42(this, 498), new Function2<List<? extends User>, List<? extends User>, List<? extends User>>() { // from class: com.ss.android.ugc.aweme.socialnotice.viewmodel.LikeUserListViewModel$middleWare$3
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ List<? extends User> invoke(List<? extends User> list, List<? extends User> list2) {
            List<? extends User> list3 = list;
            List<? extends User> loadMore = list2;
            Intrinsics.checkNotNullParameter(list3, "list");
            Intrinsics.checkNotNullParameter(loadMore, "loadMore");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list3);
            this.this$0.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : loadMore) {
                User user = (User) obj;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        User user2 = (User) it.next();
                        if (user2 == null || user == null || !TextUtils.equals(user2.getUid(), user.getUid())) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            return arrayList;
        }
    });

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        ListMiddleware<LikeUserListState, User, C16NA> listMiddleware = this.b;
        listMiddleware.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.socialnotice.viewmodel.LikeUserListViewModel$bind$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LikeUserListState) obj).getListState();
            }
        }, AFLambdaS457S0000000_42.get$arr$(25));
        bindMiddleware(listMiddleware);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new LikeUserListState(new ListState(new C16NA(0L, 0L, false, 0L, null, 63), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), 0L, 0);
    }
}
