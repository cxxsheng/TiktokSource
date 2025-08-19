package com.ss.android.ugc.aweme.relation.mate;

import X.C0G0B;
import X.C103L;
import X.C103O;
import X.C103Q;
import X.C382040Erf;
import Y.AConsumerS125S0100000_38;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.MateStateCacheWriteParams;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateDataServiceImpl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(647));
    public static final PublishSubject<C103O> LIZIZ;

    static {
        PublishSubject<C103O> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
    }

    public static void LIZ(C103O event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyMateChange, ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reason:");
        sb2.append(event.LIZIZ);
        sb2.append(", ");
        StringBuilder sb3 = new StringBuilder(StringBuilderCache.release(sb2));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append('[');
        sb4.append(CollectionsKt___CollectionsKt.joinToString$default(event.LIZ, null, null, null, 0, null, AFLambdaS396S0000000_38.get$arr$(472), 31, null));
        sb4.append(']');
        sb3.append(StringBuilderCache.release(sb4));
        String string = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        C382040Erf.LJ(StringBuilderCache.release(sb));
        LIZIZ.onNext(event);
    }

    public static Disposable LIZIZ(C103Q config, Function1 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Disposable disposableSubscribe = C0G0B.LIZ(LIZIZ).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(listener, (Function1<? super FriendSearchHint, Unit>) 849), 138), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), 138));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static void LIZJ(MateStateCacheWriteParams params, Function0 function0) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJ) {
            ((C103L) LIZ.getValue()).LIZIZ(params.LIZIZ);
        }
        ((C103L) LIZ.getValue()).LIZ(params.LIZIZ, new ALambdaS563S0200000_38(params, (MateStateCacheWriteParams) function0, (Function0<Unit>) 112));
    }
}
