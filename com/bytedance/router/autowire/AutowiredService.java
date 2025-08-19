package com.bytedance.router.autowire;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class AutowiredService {
    public LruCache<String, ISyringe> classCache;
    public List<String> denyList;

    public static final class Single {
        public static final AutowiredService single = new AutowiredService();
    }

    public static AutowiredService inst() {
        return Single.single;
    }

    public AutowiredService() {
        this.classCache = new LruCache<>(66);
        this.denyList = new ArrayList();
    }

    public void autowire(Object obj) {
        String name = obj.getClass().getName();
        try {
            if (!this.denyList.contains(name)) {
                ISyringe iSyringe = this.classCache.get(name);
                if (iSyringe == null) {
                    iSyringe = (ISyringe) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(obj.getClass().getName().concat("$$SmartRouter$$Autowired")).getConstructor(new Class[0]).newInstance(new Object[0]);
                }
                iSyringe.inject(obj);
                this.classCache.put(name, iSyringe);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.autowire.AutowiredService", "autowire", "java/lang/Exception", ProfileManager.VERSION);
            this.denyList.add(name);
        }
    }
}
