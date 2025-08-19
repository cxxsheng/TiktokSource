package com.ss.android.ugc.aweme.session;

import X.C0CVE;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSession;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.session.pojo.FilterModelSession;
import com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference;
import com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class ModelReferenceRegister {
    public static final HashMap<Class<?>, Class<?>> PROXY_DELEGATE_MAP;
    public static final HashMap<Class<?>, Class<?>> PROXY_MAP;

    public static HashMap<Class<?>, Class<?>> getDelegateMap() {
        return PROXY_DELEGATE_MAP;
    }

    public static HashMap<Class<?>, Class<?>> getMap() {
        return PROXY_MAP;
    }

    static {
        HashMap<Class<?>, Class<?>> map = new HashMap<>();
        PROXY_MAP = map;
        HashMap<Class<?>, Class<?>> map2 = new HashMap<>();
        PROXY_DELEGATE_MAP = map2;
        map.put(SmartVideoModelSessionReference.class, SmartVideoModelSession.class);
        map.put(NLEDataSessionReference.class, C0CVE.class);
        map.put(FilterModelSessionReference.class, FilterModelSession.class);
        map.put(EditUiConfigSessionReference.class, EditUiConfigSession.class);
        map2.put(SmartVideoModelSessionReference.class, SmartVideoModelSessionReference.Delegate.class);
        map2.put(NLEDataSessionReference.class, NLEDataSessionReference.Delegate.class);
        map2.put(FilterModelSessionReference.class, FilterModelSessionReference.Delegate.class);
        map2.put(EditUiConfigSessionReference.class, EditUiConfigSessionReference.Delegate.class);
    }
}
