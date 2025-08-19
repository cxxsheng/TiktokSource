package com.bytedance.timon.network.hook.urlconnection;

import X.InterfaceC1248930iUq;
import X.InterfaceC1255900ig5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class UrlConnectionHookServiceImpl implements InterfaceC1248930iUq {
    @Override // X.InterfaceC1248930iUq
    public Object addInterceptor(Object obj, InterfaceC1255900ig5 interfaceC1255900ig5) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String protocol;
        if (obj instanceof URL) {
            try {
                Object objInvoke = ((URL) obj).getClass().getMethod("openConnection", new Class[0]).invoke(obj, new Object[0]);
                String name = objInvoke.getClass().getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "originalConnection.javaClass.name");
                if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "Cronet", false, 2, (Object) null) && (protocol = ((URL) obj).getProtocol()) != null) {
                    int iHashCode = protocol.hashCode();
                    if (iHashCode != 3213448) {
                        if (iHashCode == 99617003 && protocol.equals("https")) {
                            return new TMHttpsURLConnectionHookProxy(interfaceC1255900ig5, (HttpsURLConnection) objInvoke);
                        }
                    } else if (protocol.equals("http")) {
                        return new TMHttpURLConnectionHookProxy(interfaceC1255900ig5, (HttpURLConnection) objInvoke);
                    }
                }
                return objInvoke;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.n.hoo.urlconnection.UrlConnectionHookServiceImpl", "addInterceptor", "java/lang/Exception", ProfileManager.VERSION);
                interfaceC1255900ig5.LIZLLL("UrlConnectionHookServiceImpl", e);
            }
        }
        return null;
    }
}
