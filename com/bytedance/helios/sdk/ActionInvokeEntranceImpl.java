package com.bytedance.helios.sdk;

import X.C1246840iRT;
import X.C1247070iRq;
import X.C1247580iSf;
import X.C1247660iSn;
import X.C1247740iSv;
import X.InterfaceC1245790iPm;
import X.InterfaceC1247340iSH;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.detector.ActionParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class ActionInvokeEntranceImpl implements InterfaceC1247340iSH {
    public final ThreadLocal<Map<Integer, String>> eventUuidThreadLocal = new ThreadLocal<>();

    public String getEventUuid(int i) {
        return null;
    }

    public void setEventUuid(int i) {
    }

    public final ThreadLocal<Map<Integer, String>> getEventUuidThreadLocal() {
        return this.eventUuidThreadLocal;
    }

    @Override // X.InterfaceC1247340iSH
    public void actionInvoke(PrivacyEventLegacy privacyEventLegacy) {
        InterfaceC1245790iPm interfaceC1245790iPm;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (privacyEventLegacy != null && ((interfaceC1245790iPm = HeliosEnvImpl.get().LJJIFFI) == null || !interfaceC1245790iPm.LIZ(privacyEventLegacy.K, privacyEventLegacy.u2))) {
            C1247070iRq.LIZIZ(privacyEventLegacy);
        }
        C1247660iSn.LIZ(jCurrentTimeMillis, "actionInvoke", false);
    }

    @Override // X.InterfaceC1247340iSH
    public Pair<Boolean, Object> actionIntercept(PrivacyEventLegacy privacyEventLegacy) {
        Integer numValueOf;
        long jCurrentTimeMillis;
        InterfaceC1245790iPm interfaceC1245790iPm;
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hel2.sd.ActionInvokeEntranceImpl", "actionIntercept", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Pair[] pairArr = new kotlin.Pair[1];
            if (privacyEventLegacy != null) {
                numValueOf = Integer.valueOf(privacyEventLegacy.K);
            } else {
                numValueOf = null;
            }
            pairArr[0] = TuplesKt.to("id", String.valueOf(numValueOf));
            C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, th, "label_action_intercept_event", MapsKt__MapsKt.mutableMapOf(pairArr), 17));
        }
        if (privacyEventLegacy != null && ((interfaceC1245790iPm = HeliosEnvImpl.get().LJJIFFI) == null || !interfaceC1245790iPm.LIZ(privacyEventLegacy.K, privacyEventLegacy.u2))) {
            return C1247070iRq.LIZ(privacyEventLegacy);
        }
        C1247660iSn.LIZ(jCurrentTimeMillis, "actionIntercept", false);
        return new Pair<>(Boolean.FALSE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1247340iSH
    public PrivacyEventLegacy createPrivacyEvent(Object obj, Object obj2, Object[] objArr, int i, String str, long j, boolean z, String str2, String str3) {
        Object[] objArr2;
        if (z) {
            Object obj3 = null;
            if (obj2 == null || !(obj2 instanceof Method)) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            Method method = (Method) obj2;
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass, "thisOrClass.declaringClass");
            sb.append(declaringClass.getName());
            sb.append('.');
            sb.append(method.getName());
            String strRelease = StringBuilderCache.release(sb);
            C1246840iRT.LJ.getClass();
            Integer numLIZIZ = C1246840iRT.LIZIZ(C1246840iRT.LIZ.get(strRelease));
            if (numLIZIZ == null) {
                return null;
            }
            int iIntValue = numLIZIZ.intValue();
            if (objArr != null && objArr.length != 0) {
                Object declaringClass2 = objArr[0];
                if (declaringClass2 == null) {
                    declaringClass2 = method.getDeclaringClass();
                }
                if (objArr.length > 1) {
                    obj3 = (Object[]) objArr[1];
                }
                objArr2 = obj3;
                obj3 = declaringClass2;
            } else {
                objArr2 = 0;
            }
            Class<?> returnType = method.getReturnType();
            Intrinsics.checkExpressionValueIsNotNull(returnType, "thisOrClass.returnType");
            String canonicalName = returnType.getCanonicalName();
            String eventUuid = getEventUuid(iIntValue);
            Class<?> declaringClass3 = method.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass3, "thisOrClass.declaringClass");
            String name = declaringClass3.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "thisOrClass.declaringClass.name");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(name, '.', '/', false, 4, (Object) null);
            String name2 = method.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "thisOrClass.name");
            return new ActionParam(obj, obj3, objArr2, iIntValue, j, true, canonicalName, eventUuid, strReplace$default, name2).LIZ();
        }
        return new ActionParam(obj, obj2, objArr, i, j, z, str, getEventUuid(i), str2, str3).LIZ();
    }
}
