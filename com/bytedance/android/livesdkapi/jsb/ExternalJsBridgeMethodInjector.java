package com.bytedance.android.livesdkapi.jsb;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class ExternalJsBridgeMethodInjector {
    public static final ExternalJsBridgeMethodInjector LIZ = new ExternalJsBridgeMethodInjector();
    public static final Collection<Function0<Map<String, BaseStatelessMethod<?, ?>>>> LIZIZ = new CopyOnWriteArrayList();
    public static final Collection<Function0<Map<String, BaseStatefulMethod.Provider>>> LIZJ = new CopyOnWriteArrayList();
    public static final Collection<Function0<Map<String, BaseStatefulMethod.Provider>>> LIZLLL = new CopyOnWriteArrayList();
    public static final Collection<Function0<Map<String, IJavaMethod>>> LJ = new CopyOnWriteArrayList();

    public final Collection<Function0<Map<String, BaseStatefulMethod.Provider>>> getStatefulMethodsProvidersForFragmentScene() {
        return LIZLLL;
    }
}
