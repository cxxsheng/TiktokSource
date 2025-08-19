package com.ss.android.ugc.aweme.common.circle.socialrelation;

import X.C055D;
import X.C1DCZ;
import X.C381860ErN;
import X.C382600EsZ;
import Y.AConsumerS96S0100000_8;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalizedDataSupportNetworkQueryImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class FriendListTest implements C055D {
    public static final FriendListTest LIZ = new FriendListTest();

    @Override // X.C055D
    public final String LIZ() {
        return "FriendList";
    }

    public static void LIZJ(String str, C382600EsZ c382600EsZ) {
        String strJoinToString$default;
        if (c382600EsZ.LIZJ()) {
            List list = (List) c382600EsZ.LIZIZ();
            if (list != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(216), 31, null);
            } else {
                strJoinToString$default = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(':');
            sb.append(c382600EsZ.LIZIZ);
            sb.append(", ");
            sb.append(strJoinToString$default);
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(": failed, ");
        sb2.append(c382600EsZ.LIZ());
        StringBuilderCache.release(sb2);
    }

    @Override // X.C055D
    public final void LIZIZ(int i, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LocalizedDataSupportNetworkQueryImpl localizedDataSupportNetworkQueryImplLIZIZ = C1DCZ.LIZIZ.LIZLLL().LIZIZ();
        C381860ErN c381860ErN = new C381860ErN("xxx");
        switch (i) {
            case 1:
                LIZJ("内存读", localizedDataSupportNetworkQueryImplLIZIZ.LIZIZ(c381860ErN));
                break;
            case 2:
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FriendListTest$trigger$1(localizedDataSupportNetworkQueryImplLIZIZ, c381860ErN, null), 2, null);
                break;
            case 3:
                localizedDataSupportNetworkQueryImplLIZIZ.LIZLLL(c381860ErN).LIZ().subscribe(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(183), 2), new AConsumerS96S0100000_8((FriendListTest$trigger$3) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.common.circle.socialrelation.FriendListTest$trigger$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("本地异步读: exception, ");
                        sb.append(th.getMessage());
                        StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                }, 2));
                break;
            case 4:
                localizedDataSupportNetworkQueryImplLIZIZ.LJFF(c381860ErN).LIZ.subscribe(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(184), 2), new AConsumerS96S0100000_8((FriendListTest$trigger$5) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.common.circle.socialrelation.FriendListTest$trigger$5
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("本地优先读: exception, ");
                        sb.append(th.getMessage());
                        StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                }, 2));
                break;
            case 5:
                localizedDataSupportNetworkQueryImplLIZIZ.LIZ(c381860ErN).LIZ().subscribe(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(185), 2), new AConsumerS96S0100000_8((FriendListTest$trigger$7) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.common.circle.socialrelation.FriendListTest$trigger$7
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("网络读: exception, ");
                        sb.append(th.getMessage());
                        StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                }, 2));
                break;
            case 6:
                localizedDataSupportNetworkQueryImplLIZIZ.LIZJ(c381860ErN).LIZ.subscribe(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(186), 2), new AConsumerS96S0100000_8((FriendListTest$trigger$9) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.common.circle.socialrelation.FriendListTest$trigger$9
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("同时读: exception, ");
                        sb.append(th.getMessage());
                        StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                }, 2));
                break;
        }
    }
}
