package com.tt.miniapp.video.base;

import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.BuiltinComponents;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PreloadVideoMgr {
    public static TTVideoEngine preloadTTVideoEngine;
    public static final PreloadVideoMgr INSTANCE = new PreloadVideoMgr();
    public static final ConcurrentHashMap<Integer, SoftReference<View>> videoLayoutRefMap = new ConcurrentHashMap<>();

    public final void preloadVideoView() {
        try {
            preInflateVideoLayout();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.ba.PreloadVideoMgr", "preloadVideoView", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.logOrThrow("PreloadVideoMgr", "#preloadVideoEngine catch error", e);
        }
    }

    private final void preInflateVideoLayout() {
        View viewInflate;
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        int[] iArr = {R.layout.__res_0x7f0d250f, R.layout.__res_0x7f0d2509, R.layout.__res_0x7f0d2506, R.layout.__res_0x7f0d24e8, R.layout.__res_0x7f0d24ff, R.layout.__res_0x7f0d2501, R.layout.__res_0x7f0d2500, R.layout.__res_0x7f0d250c, R.layout.__res_0x7f0d250e, R.layout.__res_0x7f0d250d, R.layout.__res_0x7f0d2502, R.layout.__res_0x7f0d24fe, R.layout.__res_0x7f0d250b, R.layout.__res_0x7f0d250a};
        int i = 0;
        do {
            int i2 = iArr[i];
            ConcurrentHashMap<Integer, SoftReference<View>> concurrentHashMap = videoLayoutRefMap;
            SoftReference<View> softReferenceRemove = concurrentHashMap.remove(Integer.valueOf(i2));
            if (softReferenceRemove == null || (viewInflate = softReferenceRemove.get()) == null) {
                viewInflate = LayoutInflater.from(application).inflate(i2, (ViewGroup) null);
            }
            concurrentHashMap.put(Integer.valueOf(i2), new SoftReference<>(viewInflate));
            i++;
        } while (i < 14);
    }

    private final int getPx(int i) {
        return BdpBaseApp.getApplication().getResources().getDimensionPixelSize(i);
    }

    public final Pair<TTVideoEngine, Boolean> getOrCreateVideoEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TTVideoEngine tTVideoEngine = preloadTTVideoEngine;
        if (tTVideoEngine != null) {
            preloadTTVideoEngine = null;
            return TuplesKt.to(tTVideoEngine, Boolean.TRUE);
        }
        TTVideoEngine tTVideoEngineCreateVideoEngineCommon = TTBaseVideoController.createVideoEngineCommon(context, "");
        Intrinsics.checkNotNullExpressionValue(tTVideoEngineCreateVideoEngineCommon, "createVideoEngineCommon(context, \"\")");
        return TuplesKt.to(tTVideoEngineCreateVideoEngineCommon, Boolean.FALSE);
    }

    public final View takeVideoLayout(int i) {
        View view;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        try {
            SoftReference<View> softReferenceRemove = videoLayoutRefMap.remove(Integer.valueOf(i));
            if (softReferenceRemove != null && (view = softReferenceRemove.get()) != null) {
                if (i != R.layout.__res_0x7f0d250f && i != R.layout.__res_0x7f0d2509) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && i != R.layout.__res_0x7f0d2506) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2 && i != R.layout.__res_0x7f0d24ff) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3 && i != R.layout.__res_0x7f0d2501) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4 && i != R.layout.__res_0x7f0d2500) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!z5 && i != R.layout.__res_0x7f0d2502) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (!z6 && i != R.layout.__res_0x7f0d250a) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z7) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
                    return view;
                }
                if (i != R.layout.__res_0x7f0d24fe && i != R.layout.__res_0x7f0d250b) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                if (z8) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -2));
                    return view;
                }
                if (i == R.layout.__res_0x7f0d24e8) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(getPx(R.dimen.__res_0x7f070797), -1));
                    return view;
                }
                if (i == R.layout.__res_0x7f0d250c) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, getPx(R.dimen.__res_0x7f0707b3)));
                    return view;
                }
                if (i == R.layout.__res_0x7f0d250e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, getPx(R.dimen.__res_0x7f0707b2)));
                    return view;
                }
                if (i == R.layout.__res_0x7f0d250d) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, getPx(R.dimen.__res_0x7f0707b1)));
                    return view;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.ba.PreloadVideoMgr", "takeVideoLayout", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.logOrThrow("PreloadVideoMgr", "#takeVideoLayout catch error", e);
            return null;
        }
    }

    public final void preloadVideoEngine(Context context, String preloadId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadTTVideoEngine == null) {
            BdpPool.executeQuickly(new ALambdaS187S1100000_11(context, preloadId, 41));
        }
    }

    @JvmStatic
    public static final boolean hasVideoComponent(AppConfig config, String startPagePath) {
        BuiltinComponents builtinComponents;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(startPagePath, "startPagePath");
        PathConfig pathConfig = config.getPathConfig(startPagePath);
        if (pathConfig == null || (builtinComponents = (BuiltinComponents) pathConfig.LJIILL.getValue()) == null || builtinComponents.LIZ.getValue() == null) {
            return false;
        }
        return true;
    }
}
