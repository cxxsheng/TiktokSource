package com.bytedance.common.jato.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes44.dex */
public class LayoutInflateMonitor {
    public static volatile LayoutInflateMonitor instance;
    public final CopyOnWriteArrayList<InflateListener> inflateListeners = new CopyOnWriteArrayList<>();

    public static LayoutInflateMonitor getInstance() {
        if (instance == null) {
            synchronized (LayoutInflateMonitor.class) {
                if (instance == null) {
                    instance = new LayoutInflateMonitor();
                }
            }
        }
        return instance;
    }

    public static class LayoutInflateMonitorProxy extends LayoutInflateProxy {
        public LayoutInflateMonitor monitor;

        public LayoutInflateMonitorProxy(Context context) {
            super(context);
        }

        public void setMonitor(LayoutInflateMonitor layoutInflateMonitor) {
            this.monitor = layoutInflateMonitor;
        }

        @Override // com.bytedance.common.jato.view.LayoutInflateProxy, android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            LayoutInflateMonitorProxy layoutInflateMonitorProxy = new LayoutInflateMonitorProxy(context);
            layoutInflateMonitorProxy.setImpl(this.impl.cloneInContext(context));
            layoutInflateMonitorProxy.setMonitor(this.monitor);
            return layoutInflateMonitorProxy;
        }

        public LayoutInflateMonitorProxy(LayoutInflater layoutInflater, Context context) {
            super(layoutInflater, context);
        }

        @Override // android.view.LayoutInflater
        public View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup) {
            boolean z;
            LayoutInflateMonitor layoutInflateMonitor = this.monitor;
            boolean z2 = true;
            if (viewGroup != null) {
                z = true;
            } else {
                z = false;
            }
            layoutInflateMonitor.onInflateStart(-1, viewGroup, z);
            try {
                View viewInflate = super.inflate(xmlPullParser, viewGroup);
                LayoutInflateMonitor layoutInflateMonitor2 = this.monitor;
                if (viewGroup == null) {
                    z2 = false;
                }
                layoutInflateMonitor2.onInflateEnd(viewInflate, -1, viewGroup, z2);
                return viewInflate;
            } catch (Throwable th) {
                LayoutInflateMonitor layoutInflateMonitor3 = this.monitor;
                if (viewGroup == null) {
                    z2 = false;
                }
                layoutInflateMonitor3.onInflateEnd(null, -1, viewGroup, z2);
                throw th;
            }
        }

        @Override // android.view.LayoutInflater
        public View inflate(int i, ViewGroup viewGroup, boolean z) {
            this.monitor.onInflateStart(i, viewGroup, z);
            try {
                View viewInflate = super.inflate(i, viewGroup, z);
                this.monitor.onInflateEnd(viewInflate, i, viewGroup, z);
                return viewInflate;
            } catch (Throwable th) {
                this.monitor.onInflateEnd(null, i, viewGroup, z);
                throw th;
            }
        }
    }

    public synchronized void addInflateListener(InflateListener inflateListener) {
        this.inflateListeners.add(inflateListener);
    }

    public synchronized void removeInflateListener(InflateListener inflateListener) {
        this.inflateListeners.remove(inflateListener);
    }

    public void init(Context context) throws NoSuchFieldException, SecurityException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.SystemServiceRegistry");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.SystemServiceRegistry$ServiceFetcher");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("SYSTEM_SERVICE_FETCHERS");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                Map map = (Map) declaredField.get(null);
                map.put("layout_inflater", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2}, new LayoutInflaterHandler(map.get("layout_inflater"))));
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.LayoutInflateMonitor", "in", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        }
    }

    public class LayoutInflaterHandler implements InvocationHandler {
        public final Object original;

        public LayoutInflaterHandler(Object obj) {
            this.original = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if ("getService".equals(method.getName())) {
                return LayoutInflateMonitor.this.newMonitor((LayoutInflater) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.original, objArr), (Context) objArr[0]);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.original, objArr);
        }
    }

    public LayoutInflateProxy newMonitor(LayoutInflater layoutInflater, Context context) {
        LayoutInflateMonitorProxy layoutInflateMonitorProxy = new LayoutInflateMonitorProxy(context);
        layoutInflateMonitorProxy.setImpl(layoutInflater);
        layoutInflateMonitorProxy.setMonitor(this);
        return layoutInflateMonitorProxy;
    }

    public void onInflateStart(int i, ViewGroup viewGroup, boolean z) {
        Iterator<InflateListener> it = this.inflateListeners.iterator();
        while (it.hasNext()) {
            it.next().onStart(i, viewGroup, z);
        }
    }

    public void onInflateEnd(View view, int i, ViewGroup viewGroup, boolean z) {
        Iterator<InflateListener> it = this.inflateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnd(view, i, viewGroup, z);
        }
    }
}
