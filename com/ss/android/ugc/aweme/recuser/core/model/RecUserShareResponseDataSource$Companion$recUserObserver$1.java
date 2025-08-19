package com.ss.android.ugc.aweme.recuser.core.model;

import X.AbstractC2063307vw;
import X.C192223101y;
import X.C2063507vy;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public /* synthetic */ class RecUserShareResponseDataSource$Companion$recUserObserver$1 extends FunctionReferenceImpl implements Function1<String, List<? extends User>> {
    public RecUserShareResponseDataSource$Companion$recUserObserver$1(Object obj) {
        super(1, obj, C192223101y.class, "findTargetUser", "findTargetUser(Ljava/lang/String;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<User> invoke(String str) {
        C2063507vy c2063507vy;
        RecommendList recommendList;
        List<User> userList;
        this.receiver.getClass();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Map<String, Map<Integer, MutableLiveData<AbstractC2063307vw>>> map = RecUserShareResponseDataSource.LJI;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                Map map2 = (Map) ((Map.Entry) it.next()).getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry : map2.entrySet()) {
                    ArrayList arrayList3 = new ArrayList();
                    Object value = ((LiveData) entry.getValue()).getValue();
                    Object obj = null;
                    if ((value instanceof C2063507vy) && (c2063507vy = (C2063507vy) value) != null && (recommendList = c2063507vy.LIZ) != null && (userList = recommendList.getUserList()) != null) {
                        Iterator<T> it2 = userList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (Intrinsics.areEqual(((User) next).getUid(), str)) {
                                obj = next;
                                break;
                            }
                        }
                        User user = (User) obj;
                        if (user != null) {
                            arrayList3.add(user);
                            List<Aweme> awemeList = user.getAwemeList();
                            if (awemeList != null) {
                                ArrayList arrayList4 = new ArrayList();
                                Iterator<T> it3 = awemeList.iterator();
                                while (it3.hasNext()) {
                                    User author = ((Aweme) it3.next()).getAuthor();
                                    if (author != null) {
                                        arrayList4.add(author);
                                    }
                                }
                                Iterator it4 = arrayList4.iterator();
                                while (it4.hasNext()) {
                                    Object next2 = it4.next();
                                    if (Intrinsics.areEqual(((User) next2).getUid(), str)) {
                                        arrayList3.add(next2);
                                    }
                                }
                            }
                        }
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, CollectionsKt___CollectionsKt.toList(arrayList3));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
