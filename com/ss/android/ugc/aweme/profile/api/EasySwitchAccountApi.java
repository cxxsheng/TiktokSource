package com.ss.android.ugc.aweme.profile.api;

import X.C20980083r;
import X.C801500VPl;
import Y.AConsumerS106S0100000_19;
import com.bytedance.vcloud.vctrace.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes13.dex */
public final class EasySwitchAccountApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(826));

    public static Observable LIZ(String str, List localUserList) {
        Intrinsics.checkNotNullParameter(localUserList, "localUserList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localUserList, 10));
        Iterator it = localUserList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C801500VPl) it.next()).LJII());
        }
        SwitchUserInfoInterface switchUserInfoInterface = (SwitchUserInfoInterface) LIZ.getValue();
        String string = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Observable<C20980083r> observableSubscribeOn = switchUserInfoInterface.switchUserInfo(string, str).doOnNext(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(localUserList, (List<String>) 556), BuildConfig.VERSION_CODE)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
