package com.ss.android.ugc.aweme.familiar.notice.utils;

import X.C1024200ceN;
import X.C2254191D4s;
import X.C2254201D4t;
import X.C2254211D4u;
import X.C986103ma;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper;
import com.ss.android.ugc.aweme.familiar.utils.FamiliarDelayTask;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* loaded from: classes44.dex */
public final class FamiliarUnreadAvatarRequestHelper {
    public static final FamiliarUnreadAvatarRequestHelper LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final C1024200ceN LJIIIIZZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FamiliarUnreadAvatarRequestHelper.class, "validLeaveTimeMillis", "getValidLeaveTimeMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new FamiliarUnreadAvatarRequestHelper();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS346S0000000_48.get$arr$(140));
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS346S0000000_48.get$arr$(142));
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS346S0000000_48.get$arr$(141));
        LJIIIIZZ = new C1024200ceN(8, "valid_leave_time_mills", "FamiliarUnreadAvatarRequestHelper", true);
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1D4c
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamiliarUnreadAvatarRequestHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                FamiliarUnreadAvatarRequestHelper familiarUnreadAvatarRequestHelper = FamiliarUnreadAvatarRequestHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAccountResult, success=");
                sb.append(z);
                sb.append(", type=");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                familiarUnreadAvatarRequestHelper.getClass();
                FamiliarUnreadAvatarRequestHelper.LJFF(strRelease);
                if (z) {
                    if (i == 2 || i == 3) {
                        FamiliarUnreadAvatarRequestHelper.LIZ("account_change");
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper.LJI():void");
    }

    public static void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C986103ma.LIZ("FamiliarUnreadAvatarRequestHelper", msg);
    }

    public static void LIZ(String str) {
        if (C2254201D4t.LIZ()) {
            LIZIZ(str);
        }
        if (C2254191D4s.LIZ()) {
            LIZLLL(str);
        }
        if (C2254211D4u.LIZ()) {
            LIZJ(str);
        }
    }

    public static boolean LJ(String str) {
        if (!Intrinsics.areEqual(str, "profile_pic") && !Intrinsics.areEqual(str, "number_dot") && !Intrinsics.areEqual(str, "yellow_dot")) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelNormalExitFamiliarRequest, source-");
        sb.append(source);
        LJFF(StringBuilderCache.release(sb));
        Job job = ((FamiliarDelayTask) LJFF.getValue()).LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static void LIZJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelPublishEnterFamiliarRequest, source-");
        sb.append(source);
        LJFF(StringBuilderCache.release(sb));
        Job job = ((FamiliarDelayTask) LJII.getValue()).LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static void LIZLLL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelPushEnterFamiliarRequest, source-");
        sb.append(source);
        LJFF(StringBuilderCache.release(sb));
        Job job = ((FamiliarDelayTask) LJI.getValue()).LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
