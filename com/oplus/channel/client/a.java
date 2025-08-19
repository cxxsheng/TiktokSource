package com.oplus.channel.client;

import X.C0H58;
import X.C2214631BfG;
import X.InterfaceC2214621BfF;
import Y.ARunnableS346S0100000_10;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes43.dex */
public final class a {
    public static final CountDownLatch LIZ = new CountDownLatch(1);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final List<ClientProxy> LIZJ = new ArrayList();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(C0182a.a);
    public static volatile IClientUserContext LJ;

    /* loaded from: classes35.dex */
    public final class b extends Lambda implements Function0<Context> {
        public final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.a = function0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return this.a.invoke();
        }
    }

    public final class c extends Lambda implements Function0<ExecutorService> {
        public final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.a = function0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.concurrent.ExecutorService] */
        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return this.a.invoke();
        }
    }

    public final class d extends Lambda implements Function0<Context> {
        public final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke() {
            return this.a;
        }
    }

    public final class e extends Lambda implements Function0<ExecutorService> {
        public final /* synthetic */ ExecutorService a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ExecutorService executorService) {
            super(0);
            this.a = executorService;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return this.a;
        }
    }

    public static void LIZIZ(String serverAuthority, String clientName, IClient client) throws InterruptedException {
        Intrinsics.checkNotNullParameter(serverAuthority, "serverAuthority");
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(client, "client");
        LIZ.await(200L, TimeUnit.MILLISECONDS);
        List<ClientProxy> list = LIZJ;
        synchronized (list) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initClientImpl serverAuthority = [");
            sb.append(serverAuthority);
            sb.append("], clientName = [");
            sb.append(clientName);
            sb.append("], client = [");
            sb.append(client);
            sb.append(']');
            C0H58.LIZLLL(StringBuilderCache.release(sb));
            ((ArrayList) list).add(new ClientProxy(serverAuthority, clientName, client));
        }
    }

    public static void LIZ(Context context) {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0GwN
            public final ThreadGroup a;
            public final AtomicInteger b;
            public final String c;

            {
                AtomicInteger atomicInteger = new AtomicInteger(1);
                this.b = new AtomicInteger(1);
                SecurityManager securityManager = System.getSecurityManager();
                this.a = securityManager != null ? securityManager.getThreadGroup() : ThreadMethodProxy.currentThread().getThreadGroup();
                StringBuilder sb = new StringBuilder();
                sb.append(TextUtils.isEmpty("ClientChannel") ? "pool-" : Intrinsics.stringPlus("ClientChannel", Constants.ACCEPT_TIME_SEPARATOR_SERVER));
                sb.append(atomicInteger.getAndIncrement());
                sb.append("-thread-");
                this.c = sb.toString();
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(this.a, runnable, Intrinsics.stringPlus(this.c, Integer.valueOf(this.b.getAndIncrement())), 0L);
                if (transmitThread.isDaemon()) {
                    transmitThread.setDaemon(false);
                }
                if (transmitThread.getPriority() != 5) {
                    ThreadMethodProxy.setPriority(transmitThread, 5);
                }
                return transmitThread;
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "newFixedThreadPool(\n    …eadFactory(TAG)\n        )");
        Intrinsics.checkNotNullParameter(context, "context");
        C0H58.LIZLLL("initClientChannel by Context");
        if (LIZIZ.compareAndSet(false, true)) {
            d dVar = new d(context);
            ConcurrentHashMap<KClass<?>, Lazy<?>> concurrentHashMap = C2214631BfG.LIZ;
            if (concurrentHashMap.get(Reflection.getOrCreateKotlinClass(Context.class)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Object of the same class [");
                sb.append((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName());
                sb.append("] type are injected");
                C2214631BfG.LIZ(StringBuilderCache.release(sb));
            } else {
                concurrentHashMap.put(Reflection.getOrCreateKotlinClass(Context.class), LazyKt__LazyJVMKt.lazy(new b(dVar)));
            }
            e eVar = new e(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool);
            if (concurrentHashMap.get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Object of the same class [");
                sb2.append((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName());
                sb2.append("] type are injected");
                C2214631BfG.LIZ(StringBuilderCache.release(sb2));
            } else {
                concurrentHashMap.put(Reflection.getOrCreateKotlinClass(ExecutorService.class), LazyKt__LazyJVMKt.lazy(new c(eVar)));
            }
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.submit(new ARunnableS346S0100000_10(context, 5));
            LIZ.countDown();
            return;
        }
        C0H58.LIZLLL("initClientChannel, other thread is executing this method.");
    }

    /* renamed from: com.oplus.channel.client.a$a, reason: collision with other inner class name */
    public static final class C0182a extends Lambda implements Function0<C0183a> {
        public static final C0182a a = new C0182a();

        public C0182a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0183a invoke() {
            return new C0183a();
        }

        /* renamed from: com.oplus.channel.client.a$a$a, reason: collision with other inner class name */
        public static final class C0183a implements InterfaceC2214621BfF {
            @Override // X.InterfaceC2214621BfF
            public final boolean LIZ(String clientName, List<String> callbackIds, byte[] data) {
                Object next;
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(clientName, "clientName");
                Intrinsics.checkNotNullParameter(callbackIds, "callbackIds");
                Intrinsics.checkNotNullParameter(data, "data");
                C0H58.LIZ(Intrinsics.stringPlus("batchCallback clientName:", clientName));
                Iterator it = ((ArrayList) a.LIZJ).iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ClientProxy) next).LIZIZ, clientName));
                ClientProxy clientProxy = (ClientProxy) next;
                if (clientProxy != null && (boolValueOf = Boolean.valueOf(clientProxy.LIZ(clientName, callbackIds, data))) != null) {
                    return boolValueOf.booleanValue();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("batchCallback clientName:");
                sb.append(clientName);
                sb.append(" clientProxy not found");
                C0H58.LJ(StringBuilderCache.release(sb));
                return false;
            }
        }
    }
}
