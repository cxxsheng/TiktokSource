package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import android.app.Activity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LogoutNode extends ChainNode {
    public static final Companion Companion = new Companion();
    public static final AtomicBoolean logoutFlag = new AtomicBoolean(false);

    public static final class Companion {
        public final void resetFlag() {
            LogoutNode.logoutFlag.set(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoutNode(ChainNode next) {
        super(next);
        Intrinsics.checkNotNullParameter(next, "next");
    }

    private final void processForceLogout(final Request request) {
        try {
            if (logoutFlag.compareAndSet(false, true)) {
                Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.lancet.ssretrofitchain.LogoutNode.processForceLogout.1
                    @Override // java.util.concurrent.Callable
                    public final Void call() {
                        LogoutNode.this.tryShowLogoutDialog(request);
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ssr.log26", "prfor2log4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void tryShowLogoutDialog(Request request) {
        String url;
        List<Header> headers;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && AccountProxyService.userService().isLogin()) {
            if (request != null) {
                url = request.getUrl();
            } else {
                url = null;
            }
            ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
            if (request != null && (headers = request.getHeaders()) != null) {
                for (Header header : headers) {
                    arrayList.add(new Pair<>(header.getName(), header.getValue()));
                }
            }
            AccountProxyService.loginService().LJJ(currentActivity, url, arrayList, null);
            return;
        }
        Companion.resetFlag();
    }

    private final void mobForForceLogout(String str, Request request) {
        String path;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (request == null || (path = request.getPath()) == null) {
            path = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("URL", path);
        eventJsonBuilderNewBuilder.addValuePair("errorCode", (Integer) 8);
        eventJsonBuilderNewBuilder.addValuePair("x-tt-logid", str);
        TerminalMonitor.monitorStatusRate("request_force_logout_log", 0, eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode.Result doSelf(X.C802800VUl r8, com.bytedance.retrofit2.client.Request r9, com.bytedance.retrofit2.SsResponse<?> r10) {
        /*
            r7 = this;
            r6 = 1
            r5 = 0
            if (r8 == 0) goto L6e
            X.0VUm r0 = r8.LIZ
            if (r0 == 0) goto L6e
            int r1 = r0.LIZ
            r0 = 8
            if (r1 != r0) goto L6e
            if (r10 == 0) goto L45
            java.util.List r0 = r10.headers()     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L45
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r0)     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L45
            r0 = 40
            kotlin.jvm.internal.AFLambdaS363S0000000_10 r0 = kotlin.jvm.internal.AFLambdaS363S0000000_10.get$arr$(r0)     // Catch: java.lang.Throwable -> L39
            kotlin.jvm.internal.AFLambdaS363S0000000_10 r0 = (kotlin.jvm.internal.AFLambdaS363S0000000_10) r0     // Catch: java.lang.Throwable -> L39
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filter(r1, r0)     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L45
            java.lang.Object r0 = kotlin.sequences.SequencesKt.elementAtOrNull(r0, r5)     // Catch: java.lang.Throwable -> L39
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L45
            java.lang.String r3 = r0.getValue()     // Catch: java.lang.Throwable -> L39
            if (r3 == 0) goto L45
            goto L47
        L39:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.la.ssr.log26"
            java.lang.String r2 = "dosel2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L45:
            java.lang.String r3 = ""
        L47:
            r7.mobForForceLogout(r3, r9)
            boolean r0 = com.ss.android.ugc.aweme.ab.KickLogoutOptExperiment.LIZ()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.account.service.ILoginService r2 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            r1 = 0
            if (r9 == 0) goto L68
            java.lang.String r0 = r9.getHost()
            java.lang.String r1 = r9.getPath()
        L5f:
            r2.LJJIIZI(r0, r1, r3)
        L62:
            com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode$Result r0 = new com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode$Result
            r0.<init>(r6, r5)
            return r0
        L68:
            r0 = r1
            goto L5f
        L6a:
            r7.processForceLogout(r9)
            goto L62
        L6e:
            com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode$Result r1 = com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainManager.IGNORE_RESULT
            java.lang.String r0 = "IGNORE_RESULT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.ssretrofitchain.LogoutNode.doSelf(X.0VUl, com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse):com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode$Result");
    }
}
