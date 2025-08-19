package com.ss.android.ugc.aweme.lancet.network;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.FieldNamingStrategy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class GsonLancet {
    public List<String> getFieldNames(Field field) {
        try {
            return (List) Origin.call();
        } catch (IncompatibleClassChangeError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.gso4", "gfienam1", "java/lang/IncompatibleClassChangeError", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return Collections.singletonList(((FieldNamingStrategy) This.getField("fieldNamingPolicy")).translateName(field));
        }
    }

    public static Type resolve(Type type, Class<?> cls, Type type2, Collection<TypeVariable> collection) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            return (Type) Origin.call();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.n.gso4", "res5", "java/lang/NullPointerException", ProfileManager.VERSION);
            try {
                if ("libcore.reflect.TypeVariableImpl".equals(type2.getClass().getName())) {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.reflect.TypeVariableImpl");
                    Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("name");
                    Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("genericDeclaration");
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    EnsureManager.ensureNotReachHere("GSON_NPE:name=" + ((String) declaredField.get(type2)) + "  genericDeclaration=" + declaredField2.get(type2) + "  context=" + type + "  contextRawType=" + cls + "  toResolve=" + type2);
                    throw e;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.n.gso4", "res5", "java/lang/Exception", ProfileManager.VERSION);
            }
            throw e;
        }
    }
}
