package com.bytedance.android.livesdkapi.openplatform;

import android.app.Dialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public interface IOpenPlatformGameService extends IService {
    public static final Companion LLLLIIIILLL = Companion.LIZ;

    /* loaded from: classes.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<Object> LIZIZ = LazyKt__LazyJVMKt.lazy((IOpenPlatformGameService$Companion$service$2) new Function0<Object>() { // from class: com.bytedance.android.livesdkapi.openplatform.IOpenPlatformGameService$Companion$service$2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objCreateFailure;
                try {
                    objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.broadcastgame.OpenPlatformGameService").newInstance();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.liv4.o.IOpenPlatformGameService$Companion$service$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    return null;
                }
                return objCreateFailure;
            }
        });
    }

    Disposable openCertificatePage(Context context, Function0<Unit> function0);

    Dialog openOuterGameFeedback(Context context, boolean z);

    Dialog openOuterGameReport(Context context, String str, String str2, String str3, boolean z);
}
