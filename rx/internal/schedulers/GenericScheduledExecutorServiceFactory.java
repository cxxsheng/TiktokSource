package rx.internal.schedulers;

import com.GlobalProxyLancet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import rx.internal.util.RxThreadFactory;

/* loaded from: classes41.dex */
public enum GenericScheduledExecutorServiceFactory {
    ;

    public static final RxThreadFactory THREAD_FACTORY = new RxThreadFactory("RxScheduledExecutorPool-");

    public static ThreadFactory threadFactory() {
        return THREAD_FACTORY;
    }

    public static ScheduledExecutorService create() {
        return createDefault();
    }

    public static ScheduledExecutorService createDefault() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1, threadFactory());
    }
}
