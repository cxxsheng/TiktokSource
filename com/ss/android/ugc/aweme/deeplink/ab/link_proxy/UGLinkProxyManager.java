package com.ss.android.ugc.aweme.deeplink.ab.link_proxy;

import X.C02UW;
import X.C02UY;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UGLinkProxyManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(109));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((UGLinkProxyManager$TIMEOUT$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager$TIMEOUT$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Lazy lazy = UGLinkProxyTimeoutSettings.LIZ;
            return Long.valueOf(((Number) UGLinkProxyTimeoutSettings.LIZ.getValue()).intValue());
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((UGLinkProxyManager$isRequesting$2) new Function0<AtomicBoolean>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager$isRequesting$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AtomicBoolean invoke() {
            return new AtomicBoolean(false);
        }
    });

    public static String LIZ(String str) {
        Object objCreateFailure;
        Uri.Builder builderBuildUpon = Uri.parse("snssdk" + AppContextManager.INSTANCE.getAppId() + "://main").buildUpon();
        Object obj = null;
        try {
            Uri uri = Uri.parse(str);
            if (!uri.isHierarchical()) {
                uri = null;
            }
            if (uri == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = uri.getQueryParameter("gd_label");
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.link_proxy.UGLinkProxyManager", "buildMainActivityScheme", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str2 = (String) obj;
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            builderBuildUpon.appendQueryParameter("gd_label", str2);
        }
        builderBuildUpon.appendQueryParameter("server_origin_scheme", str);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final boolean LIZIZ(Intent deeplinkIntent) {
        boolean z;
        String queryParameter;
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        String strValueOf = String.valueOf(deeplinkIntent.getData());
        if (strValueOf.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALog.i("UGLinkProxyManager", "isEnable is called, url isEmpty.");
            return false;
        }
        try {
            Uri uri = Uri.parse(strValueOf);
            String queryParameter2 = null;
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("gd_label");
            } else {
                queryParameter = null;
            }
            boolean zLIZ = C02UW.LIZ(queryParameter, "fdslh");
            if (uri.isHierarchical()) {
                queryParameter2 = uri.getQueryParameter("ug_link_proxy");
            }
            boolean zAreEqual = Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION);
            ALog.i("UGLinkProxyManager", "isEnable is called, gdLabel = " + queryParameter + ", isLaHuo = " + zLIZ + ", ugLinkProxy = " + queryParameter2 + ", isUgLinkProxy= " + zAreEqual + '.');
            if (zLIZ && zAreEqual) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.ab.link_proxy.UGLinkProxyManager", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("UGLinkProxyManager", "isEnable is called, deeplinkIntent error msg = " + th.getMessage());
            return false;
        }
    }

    @JvmStatic
    public static final void LIZJ(Intent deeplinkIntent, final Function1<? super Uri, Unit> onFinish) {
        boolean z;
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        final String strValueOf = String.valueOf(deeplinkIntent.getData());
        if (strValueOf.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            onFinish.invoke(null);
            ALog.i("UGLinkProxyManager", "requestRealUrl is called, originUrl isEmpty.");
            return;
        }
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager$requestRealUrl$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String strLIZ = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestRealUrl is called, realSchema = ");
                sb.append(strLIZ);
                sb.append('.');
                ALog.i("UGLinkProxyManager", StringBuilderCache.release(sb));
                if (strLIZ == null || strLIZ.length() == 0) {
                    Lazy lazy = UGLinkProxyManager.LIZ;
                    strLIZ = UGLinkProxyManager.LIZ(strValueOf);
                }
                onFinish.invoke(Uri.parse(strLIZ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestRealUrl is called, finalSchema = ");
                sb2.append(strLIZ);
                sb2.append('.');
                ALog.i("UGLinkProxyManager", StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
        };
        Lazy lazy = LIZJ;
        if (((AtomicBoolean) lazy.getValue()).get()) {
            ALog.i("UGLinkProxyManager", "doRequest is called, isRequesting.");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRequest start, originUrl = ");
        sb.append(strValueOf);
        sb.append('.');
        ALog.i("UGLinkProxyManager", StringBuilderCache.release(sb));
        final long jUptimeMillis = SystemClock.uptimeMillis();
        ((AtomicBoolean) lazy.getValue()).set(true);
        Observable<UGLinkProxyApi.UGLinkProxyResponse> observableTimeout = ((UGLinkProxyApi) LIZ.getValue()).getRealUrl(strValueOf).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).timeout(((Number) LIZIZ.getValue()).longValue(), TimeUnit.SECONDS);
        final Function1<UGLinkProxyApi.UGLinkProxyResponse, Unit> function12 = new Function1<UGLinkProxyApi.UGLinkProxyResponse, Unit>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager$doRequest$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyApi.UGLinkProxyResponse r16) {
                /*
                    Method dump skipped, instructions count: 336
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager$doRequest$disposable$1.invoke(java.lang.Object):java.lang.Object");
            }
        };
        Consumer<? super UGLinkProxyApi.UGLinkProxyResponse> consumer = new Consumer(function12) { // from class: X.02UX
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function12, "function");
                this.a = function12;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final Function1<Throwable, Unit> function13 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager$doRequest$disposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                ((AtomicBoolean) UGLinkProxyManager.LIZJ.getValue()).set(false);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                String strLIZ = UGLinkProxyManager.LIZ(strValueOf);
                C02UY.LIZ(-104, jUptimeMillis2, false, message, strValueOf, strLIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doRequest end, finalSchema = ");
                sb2.append(strLIZ);
                sb2.append(", errorCode = ");
                sb2.append(-104);
                sb2.append(", errorMsg = ");
                sb2.append(message);
                sb2.append(", costTime = ");
                sb2.append(jUptimeMillis2);
                sb2.append("..");
                ALog.i("UGLinkProxyManager", StringBuilderCache.release(sb2));
                function1.invoke(strLIZ);
                return Unit.INSTANCE;
            }
        };
        observableTimeout.subscribe(consumer, new Consumer(function13) { // from class: X.02UX
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function13, "function");
                this.a = function13;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
    }
}
