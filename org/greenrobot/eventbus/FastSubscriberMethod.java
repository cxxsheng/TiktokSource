package org.greenrobot.eventbus;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;

/* loaded from: classes46.dex */
public class FastSubscriberMethod extends SubscriberMethod implements Runnable {
    public CallbackRunnable _d_p;
    public final Object createMethodLock;
    public volatile Method createdMethod;
    public final Class<?> declaringClass;
    public final String methodName;

    @Override // java.lang.Runnable
    public void run() {
        getMethod();
        EventBus.lookupAllEventTypes(this.eventType);
    }

    @Override // org.greenrobot.eventbus.SubscriberMethod
    public int hashCode() {
        return this.declaringClass.getName().hashCode() ^ this.methodName.hashCode();
    }

    @Override // org.greenrobot.eventbus.SubscriberMethod
    public synchronized void checkMethodString() {
        if (this.methodString == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.declaringClass.getName());
            sb.append('#');
            sb.append(this.methodName);
            sb.append('(');
            sb.append(this.eventType.getName());
            this.methodString = sb.toString();
        }
    }

    @Override // org.greenrobot.eventbus.SubscriberMethod
    public Method getMethod() {
        Method method = this.method;
        if (method == null) {
            Method method2 = this.createdMethod;
            if (method2 != null) {
                this.method = method2;
                return method2;
            }
            synchronized (this.createMethodLock) {
                Method method3 = this.createdMethod;
                if (method3 != null) {
                    this.method = method3;
                    return method3;
                }
                try {
                    this.createdMethod = this.declaringClass.getDeclaredMethod(this.methodName, this.eventType);
                    Method method4 = this.createdMethod;
                    this.method = method4;
                    return method4;
                } catch (NoSuchMethodException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Could not find subscriber method in ");
                    sb.append(this.declaringClass);
                    sb.append(". Maybe a missing ProGuard rule?");
                    throw new EventBusException(StringBuilderCache.release(sb), e);
                }
            }
        }
        return method;
    }

    public FastSubscriberMethod(Class<?> cls, String str, Class<?> cls2, ThreadMode threadMode, int i, boolean z) {
        super(null, cls2, threadMode, i, z);
        this.createMethodLock = new Object();
        this.declaringClass = cls;
        this.methodName = str;
    }
}
