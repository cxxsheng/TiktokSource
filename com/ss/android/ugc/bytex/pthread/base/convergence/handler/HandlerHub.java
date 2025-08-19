package com.ss.android.ugc.bytex.pthread.base.convergence.handler;

import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.HandlerFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.HandlerThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.MessageHandlerAdapter;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.SysHandlerExecutorFactory;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HandlerHub {
    public static boolean enableAllReuse;
    public static volatile boolean enableReplace;
    public static IHandlerExecutorFactory unifiedExecutorFactory;
    public static final HandlerHub INSTANCE = new HandlerHub();
    public static final Set<String> reuseThreadNames = new LinkedHashSet();
    public static final IHandlerExecutorFactory sysExecutorFactory = new SysHandlerExecutorFactory();
    public static final IHandlerFactory handlerFactory = new HandlerFactory();
    public static final IHandlerThreadPool handlerThreadPool = new HandlerThreadPool();

    private final IHandlerExecutor createExecutor(String str, int i, Thread thread) {
        IHandlerExecutorFactory iHandlerExecutorFactory;
        if (enableReplace) {
            iHandlerExecutorFactory = unifiedExecutorFactory;
            if (iHandlerExecutorFactory == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unifiedExecutorFactory");
            }
        } else {
            iHandlerExecutorFactory = sysExecutorFactory;
        }
        return iHandlerExecutorFactory.create(str, i, thread);
    }

    @JvmStatic
    public static final Handler createHandler(Handler handler) {
        FakeHandlerThread stashThread = FakeHandlerThread.Companion.getStashThread();
        if (stashThread == null) {
            if (Intrinsics.areEqual(handler.getLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                return handler;
            }
            "not find FakeHandlerThread".toString();
            throw new IllegalArgumentException("not find FakeHandlerThread");
        }
        HandlerHub handlerHub = INSTANCE;
        String name = stashThread.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "thread.name");
        IHandler iHandlerCreateHandler = handlerHub.createHandler(handlerHub.createExecutor(name, stashThread.getPriority(), stashThread), new MessageHandlerAdapter(handler));
        if (iHandlerCreateHandler instanceof HandlerProvider) {
            return ((HandlerProvider) iHandlerCreateHandler).getHandler();
        }
        "must be is a HandlerProvider".toString();
        throw new IllegalArgumentException("must be is a HandlerProvider");
    }

    @JvmStatic
    public static final HandlerThread obtainReuseHandlerThreadForASM(String str, int i) {
        return INSTANCE.obtainReuseHandlerThread(BusyLevel.values()[i], str, 0);
    }

    @JvmStatic
    public static final HandlerThread obtainReuseHandlerThreadForASM(String str, int i, int i2) {
        return INSTANCE.obtainReuseHandlerThread(BusyLevel.values()[i2], str, i);
    }

    public final IHandlerExecutor createExecutor(String str) {
        return createExecutor(str, 0);
    }

    public final IHandlerExecutor createExecutor(String str, int i) {
        return createExecutor(str, i, null);
    }

    public final IHandler createHandler(IHandlerExecutor iHandlerExecutor, IMessageHandler iMessageHandler) {
        return handlerFactory.create(iHandlerExecutor, iMessageHandler);
    }

    public final IHandler createHandler(String str) {
        return createHandler(str, 0, (IMessageHandler) null);
    }

    public final IHandler createHandler(String str, int i) {
        return createHandler(str, i, (IMessageHandler) null);
    }

    public final IHandler createHandler(String str, int i, Handler handler) {
        return createHandler(createExecutor(str, i), new MessageHandlerAdapter(handler));
    }

    public final IHandler createHandler(String str, int i, IMessageHandler iMessageHandler) {
        return createHandler(createExecutor(str, i), iMessageHandler);
    }

    public final IHandler createHandler(String str, IMessageHandler iMessageHandler) {
        return createHandler(str, 0, iMessageHandler);
    }

    public final void init(boolean z, IHandlerExecutorFactory iHandlerExecutorFactory) {
        unifiedExecutorFactory = iHandlerExecutorFactory;
        enableReplace = z;
    }

    public final void initThreadReuse(boolean z, Collection<String> collection) {
        enableAllReuse = z;
        if (collection != null) {
            reuseThreadNames.addAll(collection);
        }
    }

    public final HandlerThread obtainReuseHandlerThread(BusyLevel busyLevel, String str, int i) {
        return !enableReplace ? new PthreadHandlerThreadV2(str, i) : (enableAllReuse || reuseThreadNames.contains(str)) ? handlerThreadPool.obtain(busyLevel, str) : new PthreadHandlerThreadV2(str, i);
    }

    public final HandlerThread obtainReuseHandlerThread(String str) {
        return obtainReuseHandlerThread(BusyLevel.P2, str, 0);
    }

    public final Handler createHandlerOnReuseThread(BusyLevel busyLevel, String str) {
        return new Handler(obtainReuseHandlerThread(busyLevel, str, 0).getLooper());
    }
}
