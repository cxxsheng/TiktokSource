package com.ss.android.ugc.aweme.recuser.core.model;

import X.C192223101y;
import X.C2063507vy;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public /* synthetic */ class RecUserShareResponseDataSource$Companion$recUserObserver$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public RecUserShareResponseDataSource$Companion$recUserObserver$2(Object obj) {
        super(1, obj, C192223101y.class, "remove", "remove(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final String str) {
        C2063507vy c2063507vy;
        RecommendList recommendList;
        List<User> userList;
        this.receiver.getClass();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Iterator it = ((LinkedHashMap) RecUserShareResponseDataSource.LJI).values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Map) it.next()).values().iterator();
                while (it2.hasNext()) {
                    Object value = ((LiveData) it2.next()).getValue();
                    if ((value instanceof C2063507vy) && (c2063507vy = (C2063507vy) value) != null && (recommendList = c2063507vy.LIZ) != null && (userList = recommendList.getUserList()) != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) userList, (Function1) new Function1<User, Boolean>() { // from class: com.ss.android.ugc.aweme.recuser.core.model.RecUserShareResponseDataSource$Companion$remove$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(User user) {
                                String uid;
                                User user2 = user;
                                if (user2 != null) {
                                    uid = user2.getUid();
                                } else {
                                    uid = null;
                                }
                                return Boolean.valueOf(Intrinsics.areEqual(uid, str));
                            }
                        });
                    }
                }
            }
        }
    }
}
