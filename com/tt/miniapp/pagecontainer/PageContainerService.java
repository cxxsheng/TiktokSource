package com.tt.miniapp.pagecontainer;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PageContainerService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final HashMap<Integer, PageContainerInfo> pageContainerInfoMaps;
    public final ReentrantReadWriteLock pageContainerInfoMapsLock;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExitReason.values().length];
            try {
                iArr[ExitReason.TITLE_BAR_BACK_BTN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pagecontainer.PageContainerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ExitReason.ANDROID_PHYSICAL_BACK_BTN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.pagecontainer.PageContainerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ExitReason.ANDROID_SYSTEM_BTN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.pagecontainer.PageContainerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ExitReason.SLIDE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.pagecontainer.PageContainerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageContainerService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.pageContainerInfoMaps = new HashMap<>();
        this.pageContainerInfoMapsLock = new ReentrantReadWriteLock();
    }

    private final PageContainerInterceptedReason formatInterceptedReason(ExitReason exitReason) {
        int i = WhenMappings.$EnumSwitchMapping$0[exitReason.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                return PageContainerInterceptedReason.UNKNOWN;
            }
            return PageContainerInterceptedReason.BACK_GESTURE;
        }
        return PageContainerInterceptedReason.BACK_CLICK;
    }

    private final boolean needInterception(int i) {
        Boolean boolNeedInterception;
        PageContainerInfo pageContainerInfo = this.pageContainerInfoMaps.get(Integer.valueOf(i));
        if (pageContainerInfo != null && (boolNeedInterception = pageContainerInfo.needInterception()) != null) {
            return boolNeedInterception.booleanValue();
        }
        return false;
    }

    private final void triggerBackInterception(int i) {
        ((WebViewManager) getAppContext().getService(WebViewManager.class)).publish(i, "triggerBackInterception", "");
    }

    private final void uploadInfoToTimeline(int i) {
        PageContainerInfo pageContainerInfo = this.pageContainerInfoMaps.get(Integer.valueOf(i));
        if (pageContainerInfo != null) {
            ((PageTimeline) getAppContext().getService(PageTimeline.class)).pageContainerEvent(pageContainerInfo.getRouteId(), new ALambdaS842S0100000_11(pageContainerInfo, 626));
        }
    }

    public final boolean onNavigateBack(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onNavigateBack ");
        sb.append(i);
        BdpLogger.d("PageContainerService", StringBuilderCache.release(sb));
        return dealIntercepted(i, PageContainerInterceptedReason.API_NAVIGATE_BACK);
    }

    public final boolean onSlideInterceptEvent(int i, ExitReason exitReason) {
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onSlideStart ");
        sb.append(i);
        sb.append("  exitReason:");
        sb.append(exitReason);
        BdpLogger.d("PageContainerService", StringBuilderCache.release(sb));
        return dealIntercepted(i, formatInterceptedReason(exitReason));
    }

    private final boolean dealIntercepted(int i, PageContainerInterceptedReason pageContainerInterceptedReason) {
        PageContainerInfo pageContainerInfo;
        ReentrantReadWriteLock.ReadLock lock = this.pageContainerInfoMapsLock.readLock();
        lock.lock();
        try {
            boolean zNeedInterception = needInterception(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#dealIntercepted needInterception ");
            sb.append(zNeedInterception);
            BdpLogger.d("PageContainerService", StringBuilderCache.release(sb));
            if (zNeedInterception && (pageContainerInfo = this.pageContainerInfoMaps.get(Integer.valueOf(i))) != null) {
                pageContainerInfo.setIntercepted(pageContainerInterceptedReason);
                uploadInfoToTimeline(i);
                triggerBackInterception(i);
            }
            return zNeedInterception;
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void setNavigateBackInterception(int i, String routeId, String state) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(state, "state");
        ReentrantReadWriteLock reentrantReadWriteLock = this.pageContainerInfoMapsLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (!this.pageContainerInfoMaps.containsKey(Integer.valueOf(i))) {
                this.pageContainerInfoMaps.put(Integer.valueOf(i), new PageContainerInfo(i, routeId));
            }
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
            ReentrantReadWriteLock.ReadLock lock2 = this.pageContainerInfoMapsLock.readLock();
            lock2.lock();
            try {
                PageContainerInfo pageContainerInfo = this.pageContainerInfoMaps.get(Integer.valueOf(i));
                if (pageContainerInfo != null) {
                    if (Intrinsics.areEqual(state, "start")) {
                        pageContainerInfo.show();
                    } else {
                        pageContainerInfo.hide();
                        uploadInfoToTimeline(i);
                    }
                }
            } finally {
                lock2.unlock();
            }
        } catch (Throwable th) {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final boolean onBackPressed(int i, int i2, ExitReason exitReason, String str) {
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onBackPressed ");
        sb.append(i);
        sb.append(" exitType:");
        sb.append(i2);
        sb.append(", exitReason:");
        sb.append(exitReason);
        sb.append(", exitReasonDesc:");
        sb.append(str);
        BdpLogger.d("PageContainerService", StringBuilderCache.release(sb));
        return dealIntercepted(i, formatInterceptedReason(exitReason));
    }
}
