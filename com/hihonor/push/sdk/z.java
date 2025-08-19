package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.hihonor.push.sdk.b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class z implements Handler.Callback {
    public static final z c = new z();
    public final Handler a;
    public final Map<w, a> b = new ConcurrentHashMap(5, 0.75f, 1);

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_hihonor_push_sdk_z_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public class a implements b0.a {
        public final Queue<f1<?>> a = new LinkedList();
        public final Queue<f1<?>> b = new LinkedList();
        public final b0 c = new d0(this);
        public HonorPushErrorEnum d = null;
        public final w e;

        public final synchronized void b() {
            com.hihonor.push.sdk.b.a(z.this.a);
            this.d = null;
            Iterator<f1<?>> it = this.a.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            this.a.clear();
        }

        public void a() {
            com.hihonor.push.sdk.b.a(z.this.a);
            d0 d0Var = (d0) this.c;
            int i = d0Var.a.get();
            if (i != 3) {
                if (i == 5) {
                    d0Var.a.set(4);
                }
            } else {
                f0 f0Var = d0Var.d;
                if (f0Var != null) {
                    f0Var.b();
                }
                d0Var.a.set(1);
            }
        }

        public final synchronized void a(HonorPushErrorEnum honorPushErrorEnum) {
            com.hihonor.push.sdk.b.a(z.this.a);
            Iterator<f1<?>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b(honorPushErrorEnum.toApiException(), null);
            }
            this.a.clear();
            this.d = honorPushErrorEnum;
            a();
            z.this.b.remove(this.e);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized void a(com.hihonor.push.sdk.f1<?> r8) {
            /*
                r7 = this;
                monitor-enter(r7)
                java.util.Queue<com.hihonor.push.sdk.f1<?>> r0 = r7.b     // Catch: java.lang.Throwable -> L8a
                r0.add(r8)     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.sdk.b0 r5 = r7.c     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.sdk.z$b r4 = new com.hihonor.push.sdk.z$b     // Catch: java.lang.Throwable -> L8a
                r4.<init>(r8)     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.sdk.h0 r6 = new com.hihonor.push.sdk.h0     // Catch: java.lang.Throwable -> L8a
                r8.getClass()     // Catch: java.lang.Throwable -> L8a
                r3 = 0
                java.lang.Class r0 = r8.getClass()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                java.lang.reflect.Type r0 = r0.getGenericSuperclass()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                if (r0 == 0) goto L4f
                java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                java.lang.reflect.Type[] r1 = r0.getActualTypeArguments()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                r0 = 0
                r1 = r1[r0]     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                if (r1 == 0) goto L4f
                java.lang.Class r1 = (java.lang.Class) r1     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                if (r1 == 0) goto L4f
                boolean r0 = r1.isPrimitive()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                if (r0 != 0) goto L4f
                java.lang.Object r3 = r1.newInstance()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L8a
                goto L4f
            L37:
                r2 = move-exception
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8a
                java.lang.String r0 = "In newResponseInstance, instancing exception."
                r1.append(r0)     // Catch: java.lang.Throwable -> L8a
                java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> L8a
                r1.append(r0)     // Catch: java.lang.Throwable -> L8a
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.sdk.c.a(r0)     // Catch: java.lang.Throwable -> L8a
            L4f:
                r6.<init>(r3, r4)     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.sdk.d0 r5 = (com.hihonor.push.sdk.d0) r5     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.framework.aidl.IPushInvoke r5 = r5.b     // Catch: java.lang.Throwable -> L8a
                java.lang.String r4 = r8.b     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.framework.aidl.entity.RequestHeader r3 = r8.e     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.framework.aidl.IMessageEntity r0 = r8.c     // Catch: java.lang.Throwable -> L8a
                android.os.Bundle r2 = new android.os.Bundle     // Catch: java.lang.Throwable -> L8a
                r2.<init>()     // Catch: java.lang.Throwable -> L8a
                android.os.Bundle r1 = new android.os.Bundle     // Catch: java.lang.Throwable -> L8a
                r1.<init>()     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.framework.aidl.MessageCodec.formMessageEntity(r3, r2)     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.framework.aidl.MessageCodec.formMessageEntity(r0, r1)     // Catch: java.lang.Throwable -> L8a
                com.hihonor.push.framework.aidl.DataBuffer r0 = new com.hihonor.push.framework.aidl.DataBuffer     // Catch: java.lang.Throwable -> L8a
                r0.<init>(r4, r2, r1)     // Catch: java.lang.Throwable -> L8a
                if (r5 == 0) goto L88
                r5.call(r0, r6)     // Catch: java.lang.Exception -> L77 java.lang.Throwable -> L8a
                goto L88
            L77:
                r2 = move-exception
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8a
                java.lang.String r0 = "transport remote error. "
                r1.append(r0)     // Catch: java.lang.Throwable -> L8a
                r1.append(r2)     // Catch: java.lang.Throwable -> L8a
                com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8a
            L88:
                monitor-exit(r7)
                return
            L8a:
                r0 = move-exception
                monitor-exit(r7)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hihonor.push.sdk.z.a.a(com.hihonor.push.sdk.f1):void");
        }

        public a(w wVar) {
            this.e = wVar;
        }
    }

    public z() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("HonorApiManager");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(transmitHandler, "z_<init>_a");
        this.a = transmitHandler;
    }

    public static class b implements i0 {
        public f1<?> a;

        public b(f1<?> f1Var) {
            this.a = f1Var;
        }
    }

    public <TResult> a1 a(f1<TResult> f1Var) {
        n0<TResult> n0Var = new n0<>();
        f1Var.a = n0Var;
        Handler handler = this.a;
        handler.sendMessage(handler.obtainMessage(1, f1Var));
        return n0Var.a;
    }

    public boolean com_hihonor_push_sdk_z_fork_by_async_handleMessage(Message message) {
        a aVar;
        int i = message.what;
        if (i == 1) {
            f1<?> f1Var = (f1) message.obj;
            w wVar = f1Var.d;
            a aVar2 = this.b.get(wVar);
            if (aVar2 == null) {
                aVar2 = new a(wVar);
                this.b.put(wVar, aVar2);
            }
            synchronized (aVar2) {
                com.hihonor.push.sdk.b.a(z.this.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendRequest ");
                sb.append(f1Var.b);
                StringBuilderCache.release(sb);
                if (((d0) aVar2.c).a()) {
                    aVar2.a(f1Var);
                } else {
                    aVar2.a.add(f1Var);
                    HonorPushErrorEnum honorPushErrorEnum = aVar2.d;
                    if (honorPushErrorEnum != null && honorPushErrorEnum.getErrorCode() != 0) {
                        aVar2.a(aVar2.d);
                    } else {
                        synchronized (aVar2) {
                            com.hihonor.push.sdk.b.a(z.this.a);
                            if (!((d0) aVar2.c).a() && ((d0) aVar2.c).a.get() != 5) {
                                d0 d0Var = (d0) aVar2.c;
                                d0Var.getClass();
                                int i2 = d0Var.a.get();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("enter connect, connection Status: ");
                                sb2.append(i2);
                                StringBuilderCache.release(sb2);
                                if (i2 != 3 && i2 != 5 && i2 != 4) {
                                    l lVar = l.e;
                                    int iB = com.hihonor.push.sdk.b.b(lVar.a());
                                    if (iB == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
                                        d0Var.a.set(5);
                                        RemoteServiceBean remoteServiceBeanA = com.hihonor.push.sdk.b.a(lVar.a());
                                        f0 f0Var = new f0(remoteServiceBeanA);
                                        d0Var.d = f0Var;
                                        f0Var.b = new c0(d0Var);
                                        if (!remoteServiceBeanA.checkServiceInfo()) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("bind core is null : ");
                                            sb3.append(f0Var.a);
                                            StringBuilderCache.release(sb3);
                                            f0Var.a(8002004);
                                        } else {
                                            Intent intent = new Intent();
                                            String packageName = f0Var.a.getPackageName();
                                            String packageAction = f0Var.a.getPackageAction();
                                            String packageServiceName = f0Var.a.getPackageServiceName();
                                            if (!TextUtils.isEmpty(packageServiceName)) {
                                                intent.setComponent(new ComponentName(packageName, packageServiceName));
                                            } else {
                                                intent.setAction(packageAction);
                                                intent.setPackage(packageName);
                                            }
                                            synchronized (f0.e) {
                                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(lVar.a(), intent, f0Var, 1)) {
                                                    Handler handler = f0Var.c;
                                                    if (handler != null) {
                                                        QmiHandler.removeMessages2(handler, 1001);
                                                    } else {
                                                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new e0(f0Var));
                                                        QmiHandler.setName2(transmitHandler, "z_com_hihonor_push_sdk_z_fork_by_async_handleMessage_c");
                                                        f0Var.c = transmitHandler;
                                                    }
                                                    f0Var.c.sendEmptyMessageDelayed(1001, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                                } else {
                                                    f0Var.d = true;
                                                    f0Var.a(8002001);
                                                }
                                            }
                                        }
                                    } else {
                                        d0Var.a(iB);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        f1 f1Var2 = (f1) message.obj;
        w wVar2 = f1Var2.d;
        if (wVar2 != null && this.b.containsKey(wVar2) && (aVar = this.b.get(wVar2)) != null) {
            synchronized (aVar) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("resolveResult apiCall ");
                sb4.append(f1Var2.b);
                StringBuilderCache.release(sb4);
                aVar.b.remove(f1Var2);
                if (aVar.a.peek() == null || aVar.b.peek() == null) {
                    aVar.a();
                    z.this.b.remove(aVar.e);
                }
            }
        }
        return true;
    }
}
