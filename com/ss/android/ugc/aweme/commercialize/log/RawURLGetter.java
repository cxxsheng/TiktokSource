package com.ss.android.ugc.aweme.commercialize.log;

import X.AnonymousClass0842;
import X.AnonymousClass0843;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.ServiceType;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class RawURLGetter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(490));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(491));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(492));
    public static String LIZLLL;
    public static boolean LJ;

    public interface RawUrlApi {
        @ServiceType("vas_ad_track")
        @GET
        ListenableFuture<String> doGet(@Url String str, @HeaderList List<Header> list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006c, code lost:
    
        if ((!r1) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ() {
        /*
            java.lang.String r2 = "other"
            kotlin.Lazy r8 = com.ss.android.ugc.aweme.commercialize.log.RawURLGetter.LIZJ
            java.lang.Object r1 = r8.getValue()
            android.content.SharedPreferences r1 = (android.content.SharedPreferences) r1
            r0 = 0
            java.lang.String r5 = "ad_user_agent_sp"
            java.lang.String r4 = r1.getString(r5, r0)
            r7 = 1
            r6 = 0
            if (r4 == 0) goto L34
            int r0 = r4.length()
            if (r0 == 0) goto L34
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            io.reactivex.Observable r3 = r0.getAppEnterBackgroundOb()
            r0 = 71
            kotlin.jvm.internal.AFLambdaS382S0000000_24 r2 = kotlin.jvm.internal.AFLambdaS382S0000000_24.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS382S0000000_24 r2 = (kotlin.jvm.internal.AFLambdaS382S0000000_24) r2
            Y.AConsumerS114S0100000_27 r1 = new Y.AConsumerS114S0100000_27
            r0 = 26
            r1.<init>(r2, r0)
            r3.subscribe(r1)
            return r4
        L34:
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L95
            java.lang.Object r3 = r8.getValue()
            android.content.SharedPreferences r3 = (android.content.SharedPreferences) r3
            java.lang.String r0 = "<get-sp>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r0 = "feed"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L6e
            java.lang.String r2 = "ad_user_agent_has_read_sp"
            boolean r1 = r3.getBoolean(r2, r6)
            android.content.SharedPreferences$Editor r0 = r3.edit()
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r2, r7)
            r0.apply()
            r0 = r1 ^ 1
            if (r0 != 0) goto L95
        L6e:
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils.isFirstInstallAndFirstLaunch()
            r0.booleanValue()
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.commercialize.log.RawURLGetter.LIZIZ
            java.lang.Object r4 = r2.getValue()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r8.getValue()
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0
            android.content.SharedPreferences$Editor r1 = r0.edit()
            java.lang.Object r0 = r2.getValue()
            java.lang.String r0 = (java.lang.String) r0
            android.content.SharedPreferences$Editor r0 = r1.putString(r5, r0)
            r0.apply()
            return r4
        L95:
            java.lang.String r0 = "http.agent"
            java.lang.String r4 = java.lang.System.getProperty(r0)
            if (r4 != 0) goto L9f
            java.lang.String r4 = ""
        L9f:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            io.reactivex.Observable r3 = r0.getAppEnterBackgroundOb()
            r0 = 71
            kotlin.jvm.internal.AFLambdaS382S0000000_24 r2 = kotlin.jvm.internal.AFLambdaS382S0000000_24.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS382S0000000_24 r2 = (kotlin.jvm.internal.AFLambdaS382S0000000_24) r2
            Y.AConsumerS114S0100000_27 r1 = new Y.AConsumerS114S0100000_27
            r0 = 26
            r1.<init>(r2, r0)
            r3.subscribe(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.log.RawURLGetter.LIZ():java.lang.String");
    }

    public static void LIZIZ(AnonymousClass0843 anonymousClass0843, int i, boolean z, Exception exc) {
        if (anonymousClass0843 == null) {
            return;
        }
        try {
            ((AnonymousClass0842) anonymousClass0843).LIZ(i, exc, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.raw1", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
