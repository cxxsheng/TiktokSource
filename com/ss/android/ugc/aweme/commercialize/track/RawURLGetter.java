package com.ss.android.ugc.aweme.commercialize.track;

import X.AnonymousClass0844;
import X.AnonymousClass0845;
import Y.AConsumerS114S0100000_27;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.ServiceType;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;

/* loaded from: classes21.dex */
public final class RawURLGetter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(LivePhotoEditExperiments.DEFAULT));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(501));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(502));
    public static String LIZLLL;
    public static boolean LJ;

    public interface RawUrlApi {
        @ServiceType("vas_ad_track")
        @GET
        ListenableFuture<String> doGet(@Url String str, @HeaderList List<Header> list);
    }

    public static String LIZ() {
        String string;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Lazy lazy = LIZJ;
        SharedPreferences sharedPreferences = (SharedPreferences) lazy.getValue();
        if (sharedPreferences != null && (string = sharedPreferences.getString("ad_user_agent_sp", null)) != null && string.length() != 0) {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS382S0000000_24.get$arr$(73), 27));
        } else {
            Lazy lazy2 = LIZIZ;
            string = (String) lazy2.getValue();
            SharedPreferences sharedPreferences2 = (SharedPreferences) lazy.getValue();
            if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null && (editorPutString = editorEdit.putString("ad_user_agent_sp", (String) lazy2.getValue())) != null) {
                editorPutString.apply();
                return string;
            }
        }
        return string;
    }

    public static void LIZIZ(AnonymousClass0845 anonymousClass0845, int i, boolean z, Exception exc) {
        if (anonymousClass0845 == null) {
            return;
        }
        try {
            ((AnonymousClass0844) anonymousClass0845).LIZ(i, exc, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.tr.raw1", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
