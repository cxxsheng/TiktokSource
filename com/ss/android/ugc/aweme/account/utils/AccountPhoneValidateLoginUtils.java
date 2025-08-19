package com.ss.android.ugc.aweme.account.utils;

import X.C0QXC;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.experiment.AccountSMSSendOpt;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class AccountPhoneValidateLoginUtils {
    public static C0QXC LIZIZ;
    public static final AccountPhoneValidateLoginUtils LIZ = new AccountPhoneValidateLoginUtils();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZIZ() {
        Boolean boolValueOf;
        boolean z;
        String str;
        String str2;
        String str3;
        if (AccountSMSSendOpt.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from: ");
            sb.append("show_sms_login");
            sb.append(", isPrefetching: ");
            AtomicBoolean atomicBoolean = LIZJ;
            sb.append(atomicBoolean.get());
            sb.append(" , isCacheValid: ");
            C0QXC c0qxc = LIZIZ;
            if (c0qxc != null) {
                String str4 = c0qxc.LIZ;
                if (str4 != null && str4.length() != 0 && (str = c0qxc.LIZIZ) != null && str.length() != 0 && (str2 = c0qxc.LIZLLL) != null && str2.length() != 0 && (str3 = c0qxc.LJ) != null && str3.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            AccountLog.LIZJ("AccountValidateLoginUtils", StringBuilderCache.release(sb));
            if (!atomicBoolean.get()) {
                C0QXC c0qxc2 = LIZIZ;
                if (c0qxc2 != null && c0qxc2.LIZ()) {
                    return;
                }
                atomicBoolean.set(true);
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AccountPhoneValidateLoginUtils$prefetchPhoneOneKeyLoginParam$1(null), 2, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[PHI: r6
      0x0054: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String), (r6v3 java.lang.String) binds: [B:13:0x0034, B:15:0x0042, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super X.C0QXC> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1
            if (r0 == 0) goto La5
            r3 = r12
            com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1 r3 = (com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La5
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r2 = 2
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L57
            if (r0 == r5) goto L6c
            if (r0 != r2) goto Lac
            java.lang.Object r5 = r3.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r10 = r3.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r3.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L32:
            android.os.BaseBundle r1 = (android.os.BaseBundle) r1
            if (r1 == 0) goto L54
            java.lang.String r0 = "access_token"
            java.lang.String r6 = r1.getString(r0)
            java.lang.String r0 = "expires_time"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto L54
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L54
            long r7 = r0.longValue()
        L4e:
            X.0QXC r4 = new X.0QXC
            r4.<init>(r5, r6, r7, r9, r10)
            return r4
        L54:
            r7 = 0
            goto L4e
        L57:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$phoneBundle$1 r0 = new com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$phoneBundle$1
            r0.<init>(r6)
            r3.label = r5
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r3)
            if (r1 != r4) goto L6f
            return r4
        L6c:
            kotlin.ResultKt.throwOnFailure(r1)
        L6f:
            android.os.BaseBundle r1 = (android.os.BaseBundle) r1
            if (r1 == 0) goto Lb4
            java.lang.String r0 = "carrier_from"
            java.lang.String r9 = r1.getString(r0)
            java.lang.String r0 = "carrier_app_id"
            java.lang.String r10 = r1.getString(r0)
            java.lang.String r0 = "security_phone"
            java.lang.String r5 = r1.getString(r0)
            if (r5 == 0) goto Lb4
            int r0 = r5.length()
            if (r0 == 0) goto Lb4
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$validateBundle$1 r0 = new com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$validateBundle$1
            r0.<init>(r6)
            r3.L$0 = r9
            r3.L$1 = r10
            r3.L$2 = r5
            r3.label = r2
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r3)
            if (r1 != r4) goto L32
            return r4
        La5:
            com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1 r3 = new com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1
            r3.<init>(r11, r12)
            goto L12
        Lac:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
