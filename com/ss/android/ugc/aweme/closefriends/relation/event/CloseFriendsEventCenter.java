package com.ss.android.ugc.aweme.closefriends.relation.event;

import X.C03WC;
import X.C0G0B;
import X.C117I;
import X.C117P;
import X.C381700Er7;
import X.C381780ErF;
import X.C382220Erx;
import X.C382250Es0;
import X.C382270Es2;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import Y.AConsumerS96S0100000_8;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.closefriends.relation.CommitCFStruct;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CloseFriendsEventCenter {
    public static final PublishSubject<C382270Es2> LIZ;
    public static final Map<C117P, Object> LIZIZ;

    static {
        PublishSubject<C382270Es2> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
        LIZIZ = new LinkedHashMap();
        C381700Er7.LIZIZ.LJJII(ApiTable.CloseFriend).observeOn(Schedulers.io()).subscribe(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(177), 1), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(178), 1));
    }

    public static void LIZ(C382270Es2 change) {
        Intrinsics.checkNotNullParameter(change, "change");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(change.LIZ, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(179), 31, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRelationChange, reason:");
        sb.append(change.LIZIZ);
        sb.append(", userInfo:");
        sb.append(strJoinToString$default);
        C117I.LIZ(StringBuilderCache.release(sb));
        LIZ.onNext(change);
        C381780ErF.LIZIZ = true;
        C381780ErF.LIZ.postValue(CloseFriendsDataService.INSTANCE.LJIIIIZZ());
        List<C382250Es0> list = change.LIZ;
        ArrayList arrayList = new ArrayList();
        for (C382250Es0 c382250Es0 : list) {
            if (!Intrinsics.areEqual(change.LIZIZ, SyncSampleEntry.TYPE)) {
                arrayList.add(new CommitCFStruct(c382250Es0.LIZ, ObjectExtKt.toInt(c382250Es0.LIZJ.isForwardCf()), c382250Es0.LIZJ.getValue(), 0));
            }
        }
        if (!arrayList.isEmpty()) {
            C117I.LIZ("notifyRelationChange, sendOldCloseFriendChangeEvent");
            CloseFriendsDataCompactService.INSTANCE.LIZJ(arrayList);
        }
    }

    public static Disposable LIZIZ(C382220Erx config, Function1 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        PublishSubject<C382270Es2> publishSubject = LIZ;
        final ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(config, 134);
        Observable<C382270Es2> observableFilter = publishSubject.filter(new Predicate(aLambdaS892S0100000_8) { // from class: X.0Es1
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS892S0100000_8, "function");
                this.a = aLambdaS892S0100000_8;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        Disposable disposableSubscribe = C0G0B.LIZ(observableFilter).subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(listener, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 135), 1), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(180), 1));
        LifecycleOwner lifecycleOwner = config.LIZIZ;
        if (lifecycleOwner != null) {
            Intrinsics.checkNotNull(disposableSubscribe);
            C03WC.LIZIZ(disposableSubscribe, lifecycleOwner);
        }
        Intrinsics.checkNotNull(disposableSubscribe);
        return disposableSubscribe;
    }
}
