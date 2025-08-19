package com.bytedance.minigame.merge.app.minigame.basic.util.cache;

import X.C0JRY;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MicroGameCacheHelper {
    public static final MicroGameCacheHelper INSTANCE = new MicroGameCacheHelper();

    private final void reportMicroGameCache() {
        BdpLogger.i("MicroGameCacheHelper", "start calculate microgame local cache");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain chainCombine = chainCreate.asMulti().appendJoin(AFLambdaS424S0000000_11.get$arr$(112)).appendJoin(AFLambdaS424S0000000_11.get$arr$(113)).combine(AFLambdaS424S0000000_11.get$arr$(114));
        final AnonymousClass4 anonymousClass4 = (AnonymousClass4) new Function2<Flow, Throwable, Unit>() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.cache.MicroGameCacheHelper.reportMicroGameCache.4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                BdpLogger.e("MicroGameCacheHelper", it);
                return Unit.INSTANCE;
            }
        };
        chainCombine.catchJava(Throwable.class, new ICnCall() { // from class: com.bytedance.minigame.merge.app.minigame.basic.util.cache.MicroGameCacheHelper$reportMicroGameCache$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = anonymousClass4;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void reportMicroGameLocalCahce() {
        SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication().getApplicationContext(), "microgame_local_cache_report_record");
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String str2 = "";
        try {
            str2 = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").secUID;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bas1.uti.ca.mic27", "rmicgaloccah", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MicroGameCacheHelper", e);
        }
        if (str2 != null) {
            if (str2.length() != 0) {
                if (sharedPreferencesLIZIZ.getInt(str + '_' + str2, 0) < 1) {
                    reportMicroGameCache();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("had reported today");
                BdpLogger.i("MicroGameCacheHelper", StringBuilderCache.release(sb));
            }
        }
    }
}
