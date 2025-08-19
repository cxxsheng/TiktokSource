package com.ss.ugc.aweme.visitor.impl;

import X.C03WC;
import X.C1032020cqz;
import X.C1068880doR;
import X.C1328290kYq;
import X.C1328310kYs;
import X.C16EP;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.visitor.impl.ab.VisitorModeAb;
import com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public final class VisitorModeManager {
    public static final VisitorModeManager LIZ = new VisitorModeManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(957));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(958));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(714));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(715));
    public static final Lazy LJFF;

    public static List LIZ() {
        return (List) LIZIZ.getValue();
    }

    public static List LIZIZ() {
        return (List) LIZJ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(((Boolean) VisitorModeAb.LIZ.getValue()).booleanValue());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(713));
        LJFF = lazy;
        boolean zLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable: ");
        sb.append(zLIZJ);
        ALog.i("VisitorModeManager", StringBuilderCache.release(sb));
        if (zLIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isCurrentLogin: ");
            sb2.append(AccountProxyService.userService().isLogin());
            ALog.i("VisitorModeManager", StringBuilderCache.release(sb2));
            AccountProxyService.userService().addUserChangeListener((C1328310kYs) lazy.getValue());
        }
    }

    public static void LIZLLL(LifecycleOwner lifecycleOwner, C1032020cqz param, final Function1 resultCallback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        final User user = param.LIZJ;
        if (user == null) {
            resultCallback.invoke(new Exception("关注失败"));
            return;
        }
        final String str = param.LIZ;
        final String str2 = "";
        if (str == null) {
            str = "";
        }
        final String str3 = param.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        final String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        String secUid = user.getSecUid();
        if (secUid != null) {
            str2 = secUid;
        }
        final boolean z = param.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visitor mode follow start, eventType:");
        sb.append(str);
        sb.append(", aid:");
        sb.append(str3);
        sb.append(", secUid:");
        sb.append(str2);
        sb.append(", isFollow:");
        sb.append(z);
        ALog.i("VisitorModeManager", StringBuilderCache.release(sb));
        Observable<BaseResponse> observableObserveOn = VisitorNetworkApi.LIZ.follow(String.valueOf(C16EP.LIZ(str)), str2, !z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        AConsumerS115S0100000_28 aConsumerS115S0100000_28 = new AConsumerS115S0100000_28((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.VisitorModeManager$sendFollowRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                int followerCount;
                int fansCount;
                int i;
                User author;
                VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("visitor mode follow success, eventType:");
                sb2.append(str);
                sb2.append(", aid:");
                sb2.append(str3);
                sb2.append(", secUid:");
                sb2.append(str2);
                sb2.append(", isFollow:");
                sb2.append(z);
                ALog.i("VisitorModeManager", StringBuilderCache.release(sb2));
                boolean z2 = z;
                user.setFollowStatus(z2 ? 1 : 0);
                User user2 = user;
                if (z) {
                    followerCount = user2.getFollowerCount() + 1;
                } else {
                    followerCount = user2.getFollowerCount() - 1;
                }
                user2.setFollowerCount(RangesKt___RangesKt.coerceAtLeast(followerCount, 0));
                User user3 = user;
                if (z) {
                    fansCount = user3.getFansCount() + 1;
                } else {
                    fansCount = user3.getFansCount() - 1;
                }
                user3.setFansCount(RangesKt___RangesKt.coerceAtLeast(fansCount, 0));
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str3);
                if (awemeById != null && (author = awemeById.getAuthor()) != null) {
                    User user4 = user;
                    if (!Intrinsics.areEqual(author, user4)) {
                        author.setFollowStatus(z2 ? 1 : 0);
                        author.setFollowerCount(user4.getFollowerCount());
                        author.setFansCount(user4.getFansCount());
                    }
                }
                if (z) {
                    VisitorModeManager.LIZ.getClass();
                    VisitorModeManager.LIZIZ().add(TuplesKt.to(uid, str3));
                } else {
                    VisitorModeManager.LIZ.getClass();
                    VisitorModeManager.LIZIZ().remove(TuplesKt.to(uid, str3));
                }
                resultCallback.invoke(null);
                if (z) {
                    i = 3;
                } else {
                    i = 4;
                }
                C1328290kYq c1328290kYq = new C1328290kYq(i, str3);
                c1328290kYq.LIZIZ = user;
                EventBusWrapper.post(c1328290kYq);
                C1068880doR.LIZJ(2, null, str, !z);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("【游客模式】修改作者关注状态 发送 event，eventType = ");
                sb3.append(i);
                ALog.i("VisitorModeManager", StringBuilderCache.release(sb3));
                return Unit.INSTANCE;
            }
        }, 140);
        final String str4 = str;
        final String str5 = str3;
        final String str6 = str2;
        Disposable disposableSubscribe = observableObserveOn.subscribe(aConsumerS115S0100000_28, new AConsumerS115S0100000_28((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.VisitorModeManager$sendFollowRequest$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("visitor mode follow failed, eventType:");
                sb2.append(str4);
                sb2.append(", aid:");
                sb2.append(str5);
                sb2.append(", secUid:");
                sb2.append(str6);
                sb2.append(", isFollow:");
                sb2.append(z);
                sb2.append(", error:");
                sb2.append(th2);
                ALog.e("VisitorModeManager", StringBuilderCache.release(sb2));
                resultCallback.invoke(th2);
                C1068880doR.LIZJ(2, th2, str4, !z);
                return Unit.INSTANCE;
            }
        }, 140));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, lifecycleOwner);
    }
}
