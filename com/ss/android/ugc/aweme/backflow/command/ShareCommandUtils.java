package com.ss.android.ugc.aweme.backflow.command;

import X.C0T8S;
import X.C1155710g4U;
import X.C20716515vE;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.ss.android.ugc.aweme.backflow.experiment.CommandSelfBackFlowSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes38.dex */
public final class ShareCommandUtils {
    public static final ShareCommandUtils LIZ = new ShareCommandUtils();
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    public static final ShareCommandUtils$longUrlCache$1 LIZJ = new ShareCommandUtils$longUrlCache$1();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.lang.String r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            java.lang.String r0 = "https?://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]"
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Exception -> L20
            if (r6 == 0) goto Ld
            java.util.regex.Matcher r2 = r0.matcher(r6)     // Catch: java.lang.Exception -> L20
            goto Le
        Ld:
            r2 = 0
        Le:
            if (r2 == 0) goto L18
            boolean r1 = r2.find()     // Catch: java.lang.Exception -> L20
            r0 = 1
            if (r1 != r0) goto L18
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 == 0) goto L2f
            java.lang.String r0 = r2.group()     // Catch: java.lang.Exception -> L20
            goto L31
        L20:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bac.com9.ShareCommandUtils"
            java.lang.String r0 = "gsho2urfcom5"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
        L2f:
            java.lang.String r0 = ""
        L31:
            java.lang.Object r0 = r5.LIZJ(r0, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils.LJFF(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$1
            if (r0 == 0) goto L22
            r4 = r9
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$1 r4 = (com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L22
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            java.lang.String r5 = ""
            r3 = 1
            if (r0 == 0) goto L30
            if (r0 != r3) goto L28
            goto L69
        L22:
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$1 r4 = new com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$1
            r4.<init>(r7, r9)
            goto L12
        L28:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getLongUrlCodeByShort url"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CommandObserver"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
            if (r8 == 0) goto L54
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            if (r0 != 0) goto L54
            r0 = 0
        L51:
            if (r0 == 0) goto L56
            return r5
        L54:
            r0 = 1
            goto L51
        L56:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L6f
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$2 r1 = new com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrlCodeByShort$2     // Catch: java.lang.Exception -> L6f
            r0 = 0
            r1.<init>(r8, r0)     // Catch: java.lang.Exception -> L6f
            r4.label = r3     // Catch: java.lang.Exception -> L6f
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r4)     // Catch: java.lang.Exception -> L6f
            if (r1 != r6) goto L6c
            return r6
        L69:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L6f
        L6c:
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L6f
            return r1
        L6f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bac.com9.ShareCommandUtils"
            java.lang.String r0 = "glonurcodbsho2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils.LIZJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0FvJ, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(final java.lang.String r13, kotlin.coroutines.Continuation<? super java.lang.String> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrl$1
            if (r0 == 0) goto L28
            r9 = r14
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrl$1 r9 = (com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrl$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r1 = r9.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            java.lang.String r6 = "1"
            java.lang.String r5 = "glonur"
            java.lang.String r4 = "c.s.a.u.aw.bac.com9.ShareCommandUtils"
            java.lang.String r11 = ""
            r8 = 1
            if (r0 == 0) goto L36
            if (r0 != r8) goto L2e
            goto L9e
        L28:
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrl$1 r9 = new com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrl$1
            r9.<init>(r12, r14)
            goto L12
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = 0
            if (r13 == 0) goto L46
            boolean r0 = kotlin.text.StringsKt.isBlank(r13)
            if (r0 != 0) goto L46
            r0 = 0
        L43:
            if (r0 == 0) goto L48
            return r11
        L46:
            r0 = 1
            goto L43
        L48:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurSecUserId()
            X.0FvJ r7 = new X.0FvJ
            r7.<init>(r13, r0)
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$longUrlCache$1 r0 = com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils.LIZJ     // Catch: java.lang.Throwable -> Lbb
            java.lang.Object r3 = r0.get(r7)     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> Lbb
            if (r3 == 0) goto L6b
            int r0 = r3.length()     // Catch: java.lang.Throwable -> Lbb
            if (r0 <= 0) goto L67
            r0 = 1
            goto L68
        L67:
            r0 = 0
        L68:
            if (r0 != r8) goto L6b
            r1 = 1
        L6b:
            if (r1 == 0) goto L8b
            java.lang.String r2 = "CommandObserver"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r0 = "getLongUrl from cache: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbb
            r1.append(r13)     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r0 = " cached result"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbb
            r1.append(r3)     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbb
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)     // Catch: java.lang.Throwable -> Lbb
            return r3
        L8b:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrl$2 r1 = new com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getLongUrl$2     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
            r0 = 0
            r1.<init>(r13, r7, r0)     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
            r9.label = r8     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
            if (r1 != r10) goto La1
            return r10
        L9e:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
        La1:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> La7 java.lang.NullPointerException -> Lb1
            return r1
        La7:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r1)
            return r11
        Lb1:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NullPointerException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r1)
            return r11
        Lbb:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCode$1
            if (r0 == 0) goto L3d
            r3 = r10
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCode$1 r3 = (com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCode$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3d
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r2 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r6 = 1
            if (r0 == 0) goto L2f
            if (r0 != r6) goto L95
            java.lang.Object r9 = r3.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L43
            return r2
        L2f:
            kotlin.ResultKt.throwOnFailure(r2)
            r3.L$0 = r9
            r3.label = r6
            java.lang.Object r2 = r8.LJ(r9, r3)
            if (r2 != r1) goto L26
            return r1
        L3d:
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCode$1 r3 = new com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCode$1
            r3.<init>(r8, r10)
            goto L12
        L43:
            X.0jhH r0 = X.C1295080jhH.LIZJ()
            com.ss.android.ugc.aweme.setting.model.ShareSettings r1 = r0.c
            java.lang.String r7 = ""
            if (r1 == 0) goto L94
            java.util.List r0 = r1.LJJLIIIJLJLI()
            if (r0 == 0) goto L94
            java.util.List r0 = r1.LJJLIIIJLJLI()
            java.util.Iterator r5 = r0.iterator()
        L5b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Exception -> L87
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L87
            if (r9 == 0) goto L85
            java.util.regex.Matcher r2 = r0.matcher(r9)
        L74:
            r1 = 0
            if (r2 == 0) goto L7e
            boolean r0 = r2.find()
            if (r0 != r6) goto L7e
            r1 = 1
        L7e:
            if (r1 == 0) goto L5b
            java.lang.String r0 = r2.group()
            return r0
        L85:
            r2 = 0
            goto L74
        L87:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bac.com9.ShareCommandUtils"
            java.lang.String r0 = "gsymcod"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L5b
        L94:
            return r7
        L95:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils.LIZLLL(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCodeByLocal$1
            if (r0 == 0) goto L79
            r6 = r9
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCodeByLocal$1 r6 = (com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCodeByLocal$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L79
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r0 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r4 = 0
            r3 = 2
            r1 = 1
            if (r2 == 0) goto L43
            if (r2 == r1) goto L35
            if (r2 != r3) goto L96
            java.lang.Object r2 = r6.L$1
            java.lang.Object r8 = r6.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r0)
        L2c:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L7f
            return r2
        L35:
            java.lang.Object r2 = r6.L$2
            java.lang.Object r8 = r6.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r1 = r6.L$0
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils r1 = (com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L61
        L43:
            kotlin.ResultKt.throwOnFailure(r0)
            r6.L$0 = r7
            r6.L$1 = r8
            java.lang.String r2 = ""
            r6.L$2 = r2
            r6.label = r1
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getGroupCode$2 r0 = new com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getGroupCode$2
            r0.<init>(r8, r4)
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)
            if (r0 != r5) goto L60
            return r5
        L60:
            r1 = r7
        L61:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6a
            return r2
        L6a:
            r6.L$0 = r8
            r6.L$1 = r2
            r6.L$2 = r4
            r6.label = r3
            java.lang.Object r0 = r1.LJFF(r8, r6)
            if (r0 != r5) goto L2c
            return r5
        L79:
            com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCodeByLocal$1 r6 = new com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils$getSymbolCodeByLocal$1
            r6.<init>(r7, r9)
            goto L12
        L7f:
            X.0vkk r0 = X.C1758520vkl.LIZ
            java.lang.String r1 = r0.getSymbolCodeByPlugin(r8)
            java.lang.String r0 = "exception"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L8e
            return r2
        L8e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L95
            return r1
        L95:
            return r2
        L96:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils.LJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r14, java.lang.String r15, kotlin.coroutines.Continuation<? super java.lang.String[]> r16) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils.LIZ(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static boolean LJI(String str, String str2, String str3, Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap(1);
        String string = params.getString("reflowtime", "search");
        C1155710g4U.LIZ("check command valid", null);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (params.getBoolean("support_backflow_self", false)) {
                CommandObserver.k = false;
                map.put("msg", "need self backflow");
                C1155710g4U.LIZ("check command valid", map);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need self backflow ");
                sb.append(string);
                CrashlyticsWrapper.log(3, "CommandObserver", StringBuilderCache.release(sb));
                TimonClipboardSuite timonClipboardSuite = TimonClipboardSuite.LJIIL;
                UGPermissionsCert.LIZ.getClass();
                String token = UGPermissionsCert.LIZIZ.getToken();
                Intrinsics.checkNotNull(token);
                timonClipboardSuite.getClass();
                TimonClipboardSuite.LJIILL(token, true);
                return false;
            }
            if (!ABManager.getInstance().getBooleanValue(true, "ug_reflow_clipboard_opt", 31744, false)) {
                String strLJJIIZ = ShareProxyService.extService().LJJIIZ();
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(strLJJIIZ) && str3.contains(strLJJIIZ)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clear clipboard message,lastCommand is empty? : ");
                    sb2.append(TextUtils.isEmpty(strLJJIIZ));
                    CrashlyticsWrapper.log(4, "ShareCommandUtil", StringBuilderCache.release(sb2));
                    C0T8S.LIZ(true);
                } else {
                    String strLJ = ShareProxyService.extService().LJ(AppContextManager.INSTANCE.getApplicationContext());
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(strLJ) && str3.contains(strLJ)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("clear clipboard message,lastCommand is empty? : ");
                        sb3.append(TextUtils.isEmpty(strLJ));
                        CrashlyticsWrapper.log(4, "ShareCommandUtil", StringBuilderCache.release(sb3));
                        C0T8S.LIZ(false);
                    }
                }
                CommandObserver.k = false;
                map.put("msg", "is own command");
                C1155710g4U.LIZ("check command valid", map);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("check is own share command ");
                sb4.append(string);
                CrashlyticsWrapper.log(3, "CommandObserver", StringBuilderCache.release(sb4));
                if (((Boolean) CommandSelfBackFlowSettings.LIZ.getValue()).booleanValue()) {
                    ShareExtService shareExtServiceExtService = ShareProxyService.extService();
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    shareExtServiceExtService.markLocalCommand(appContextManager.getApplicationContext(), "");
                    C20716515vE.LIZ(appContextManager.getApplicationContext());
                }
                TimonClipboardSuite timonClipboardSuite2 = TimonClipboardSuite.LJIIL;
                UGPermissionsCert.LIZ.getClass();
                String token2 = UGPermissionsCert.LIZIZ.getToken();
                Intrinsics.checkNotNull(token2);
                timonClipboardSuite2.LJIIZILJ(token2);
                return true;
            }
            TimonClipboardSuite timonClipboardSuite3 = TimonClipboardSuite.LJIIL;
            UGPermissionsCert.LIZ.getClass();
            String token3 = UGPermissionsCert.LIZIZ.getToken();
            Intrinsics.checkNotNull(token3);
            timonClipboardSuite3.getClass();
            TimonClipboardSuite.LJIILL(token3, true);
            return false;
        }
        CommandObserver.k = false;
        CrashlyticsWrapper.log(3, "CommandObserver", "code or type is empty");
        map.put("msg", "code or type is empty");
        C1155710g4U.LIZ("check command valid", map);
        TimonClipboardSuite timonClipboardSuite4 = TimonClipboardSuite.LJIIL;
        UGPermissionsCert.LIZ.getClass();
        String token4 = UGPermissionsCert.LIZIZ.getToken();
        Intrinsics.checkNotNull(token4);
        timonClipboardSuite4.LJIIZILJ(token4);
        return true;
    }
}
