package com.ss.android.ugc.aweme.video.preload;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CacheHelper {
    public static volatile boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.video.preload.CacheHelper$enableLoadLocalVideo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_cache_enable_local_video", 31744, true));
        }
    });
    public static final ArrayList<Aweme> LIZJ = new ArrayList<>();
    public static final ConcurrentHashMap<String, String> LIZLLL = new ConcurrentHashMap<>();

    @JvmStatic
    public static final String LIZ(String str) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.getApplicationContext() != null && !TextUtils.isEmpty(str)) {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContextManager.getApplicationContext()).getAbsolutePath();
            if (!TextUtils.isEmpty(absolutePath)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath);
                String str2 = File.separator;
                sb.append(str2);
                sb.append("feedCache");
                sb.append(str2);
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str) || !((Boolean) LIZIZ.getValue()).booleanValue() || !new File(str).exists()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final Aweme LIZJ(String str) {
        Aweme next;
        try {
            Iterator<Aweme> it = LIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getSourceId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = next;
            if (aweme == null) {
                return null;
            }
            return aweme;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.cac8", "trgawfca", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
