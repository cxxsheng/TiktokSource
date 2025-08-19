package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import O.O;
import Y.AConsumerS99S0100000_12;
import android.util.LruCache;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.video.ISicilyCacheManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS16S1101000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class SicilyCacheManagerImpl implements ISicilyCacheManager {
    public final LruCache<Integer, String> LIZ = new LruCache<>(8);
    public final Map<Integer, ISicilyCacheManager.LazyNotifier> LIZIZ = Collections.synchronizedMap(new HashMap());

    public static int LIZ(String str, String str2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = str;
            }
            new StringBuilder();
            return O.C(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str2).hashCode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.ut.sic", "gcaid", "java/lang/Exception", ProfileManager.VERSION);
            return str.hashCode();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.ISicilyCacheManager
    public final void preloadAnchorInfo(String sourceInfo, String appName, String str) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(appName, "appName");
        int iLIZ = LIZ(sourceInfo, str);
        if (this.LIZ.get(Integer.valueOf(iLIZ)) != null) {
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadAnchorInfo(), cacheKey: ");
            sb.append(iLIZ);
            sb.append(", 已有缓存");
            log.d("dqannn", StringBuilderCache.release(sb));
            return;
        }
        Object value = SicilyAnchorRequest.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SicilyAnchorCacheApi) value).getAnchorData(sourceInfo).timeout(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS16S1101000_12(appName, this, iLIZ, 8), 88), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(708), 88));
    }

    @Override // com.ss.android.ugc.aweme.services.video.ISicilyCacheManager
    public final String observeAnchorLoad(LifecycleOwner owner, String sourceInfo, String str, ISicilyCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        final int iLIZ = LIZ(sourceInfo, str);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("尝试直接获取缓存：cacheKey: ");
        sb.append(iLIZ);
        sb.append(", cache: ");
        sb.append(this.LIZ.get(Integer.valueOf(iLIZ)));
        log.d("dqannn", StringBuilderCache.release(sb));
        String str2 = this.LIZ.get(Integer.valueOf(iLIZ));
        if (str2 == null) {
            Map<Integer, ISicilyCacheManager.LazyNotifier> lazyNotifiers = this.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(lazyNotifiers, "lazyNotifiers");
            lazyNotifiers.put(Integer.valueOf(iLIZ), lazyNotifier);
            owner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Jlk
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LIZIZ.remove(Integer.valueOf(iLIZ));
                }
            });
            return null;
        }
        return str2;
    }
}
