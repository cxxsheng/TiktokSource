package com.bytedance.novel.open_novel_impl.feed;

import bolts.Task;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.novel.open_novel_impl.resource.ResourceConfig;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabPreloadSetting;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class XTabUtil {
    public static final XTabUtil LIZ = new XTabUtil();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static boolean LIZ() {
        if (LIZIZ()) {
            NovelXTabPreloadSetting.LIZ.getClass();
            if (Intrinsics.areEqual(NovelXTabPreloadSetting.LIZ().LIZIZ(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ() {
        NovelXTabPreloadSetting.LIZ.getClass();
        return Intrinsics.areEqual(NovelXTabPreloadSetting.LIZ().LIZ(), Boolean.TRUE);
    }

    public static boolean LIZJ() {
        if (LIZIZ()) {
            NovelXTabPreloadSetting.LIZ.getClass();
            if (Intrinsics.areEqual(NovelXTabPreloadSetting.LIZ().LJFF(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZLLL() {
        if (!LIZIZ.getAndSet(true)) {
            ALog.i("NovelSDKXTabUtil", "[preloadWebView]");
            Task.call(new Callable() { // from class: com.bytedance.novel.open_novel_impl.feed.XTabUtil$preloadWebView$1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ResourceConfig.LIZ.getClass();
                    TTWebSdk.preconnectUrl(ResourceConfig.LIZIZ, 5);
                    IWebPreCreateService iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class);
                    if (iWebPreCreateService != null) {
                        iWebPreCreateService.submitPreCreateWebView(AppContextManager.INSTANCE.getApplicationContext());
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
            Task.call(new Callable() { // from class: com.bytedance.novel.open_novel_impl.feed.XTabUtil$preloadWebView$2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(TTWebSdk.launchRenderProcess());
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
    }
}
