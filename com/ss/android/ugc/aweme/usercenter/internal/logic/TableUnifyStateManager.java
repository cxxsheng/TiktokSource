package com.ss.android.ugc.aweme.usercenter.internal.logic;

import X.C378450Els;
import X.C379200En5;
import X.C379650Eno;
import X.C379660Enp;
import Y.AFunctionS442S0100000_8;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes54.dex */
public final class TableUnifyStateManager {
    public static final PublishSubject<C379650Eno> LIZ;
    public static final PublishSubject<Pair<UCTable, C379200En5>> LIZIZ;
    public static final PublishSubject<UCTable> LIZJ;
    public static final Map<ApiTable, MutableSharedFlow<C378450Els<Object>>> LIZLLL;

    static {
        PublishSubject<C379650Eno> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
        PublishSubject<Pair<UCTable, C379200En5>> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        LIZIZ = publishSubjectCreate2;
        PublishSubject<UCTable> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        LIZJ = publishSubjectCreate3;
        LIZLLL = new ConcurrentHashMap();
    }

    public static Observable LIZIZ(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Observable<C379650Eno> observableFilter = LIZ.filter(new C379660Enp(new ALambdaS892S0100000_8(table, 397)));
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }

    public static Observable LIZJ(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        Observable<R> map = LIZIZ.filter(new C379660Enp(new ALambdaS892S0100000_8(table, 398))).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(316), 15));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static void LIZ(ApiTable table, Function0 block) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(block, "block");
        MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) ((ConcurrentHashMap) LIZLLL).get(table);
        if (mutableSharedFlow == null || mutableSharedFlow.getSubscriptionCount().getValue().intValue() <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new TableUnifyStateManager$notifyDetailChangeIfNeed$1(mutableSharedFlow, block, null), 3, null);
    }

    public static Observable LIZLLL(UCTable table, String uid) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Observable<R> map = LIZJ.filter(new C379660Enp(new ALambdaS128S1100000_2(table, uid, 14))).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(317), 15));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
