package com.bytedance.android.xrsdk.api.model.ws;

import X.AbstractC1822810xQS;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class XRtcWsPSM extends AbstractC1822810xQS<Method> {
    public static final Set<Method> LIZ = SetsKt__SetsKt.setOf((Object[]) new Method[]{Method.SINGLEPUSH, Method.PUSH_V2, Method.CMDPUSH, Method.SIMPLE_INFO});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(212));
    public static final int LIZJ;
    public static final int LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Method {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Method[] $VALUES;
        public static final Method CMDPUSH;
        public static final Method KEEP_ALIVE;
        public static final Method PATCH;
        public static final Method PERSONAL_ACK;
        public static final Method PULL;
        public static final Method PUSH_V2;
        public static final Method PUT;
        public static final Method SIMPLE_INFO;
        public static final Method SINGLEPUSH;
        public static final Method UNKNOWN;
        public final int VALUE;

        public static EnumEntries<Method> getEntries() {
            return $ENTRIES;
        }

        public final int getVALUE() {
            return this.VALUE;
        }

        public static Method[] values() {
            return (Method[]) $VALUES.clone();
        }

        static {
            Method method = new Method("UNKNOWN", 0, -1);
            UNKNOWN = method;
            Method method2 = new Method("SINGLEPUSH", 1, 1);
            SINGLEPUSH = method2;
            Method method3 = new Method("PUSH_V2", 2, 2);
            PUSH_V2 = method3;
            Method method4 = new Method("CMDPUSH", 3, 3);
            CMDPUSH = method4;
            Method method5 = new Method("SIMPLE_INFO", 4, 4);
            SIMPLE_INFO = method5;
            Method method6 = new Method("PUT", 5, 1102);
            PUT = method6;
            Method method7 = new Method("PATCH", 6, 1203);
            PATCH = method7;
            Method method8 = new Method("PULL", 7, 1303);
            PULL = method8;
            Method method9 = new Method("KEEP_ALIVE", 8, 2100);
            KEEP_ALIVE = method9;
            Method method10 = new Method("PERSONAL_ACK", 9, 2200);
            PERSONAL_ACK = method10;
            Method[] methodArr = {method, method2, method3, method4, method5, method6, method7, method8, method9, method10};
            $VALUES = methodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(methodArr);
        }

        public static Method valueOf(String str) {
            return (Method) Enum.valueOf(Method.class, str);
        }

        public Method(String str, int i, int i2) {
            this.VALUE = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WsRequestMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WsRequestMethod[] $VALUES;
        public static final WsRequestMethod KEEP_ALIVE;
        public static final WsRequestMethod PATCH;
        public static final WsRequestMethod PERSONAL_ACK;
        public static final WsRequestMethod PULL;
        public static final WsRequestMethod PUT;
        public final int METHOD;

        public static EnumEntries<WsRequestMethod> getEntries() {
            return $ENTRIES;
        }

        public final int getMETHOD() {
            return this.METHOD;
        }

        public static WsRequestMethod[] values() {
            return (WsRequestMethod[]) $VALUES.clone();
        }

        static {
            WsRequestMethod wsRequestMethod = new WsRequestMethod("PUT", 0, 1102);
            PUT = wsRequestMethod;
            WsRequestMethod wsRequestMethod2 = new WsRequestMethod("PATCH", 1, 1203);
            PATCH = wsRequestMethod2;
            WsRequestMethod wsRequestMethod3 = new WsRequestMethod("PULL", 2, 1303);
            PULL = wsRequestMethod3;
            WsRequestMethod wsRequestMethod4 = new WsRequestMethod("KEEP_ALIVE", 3, 2100);
            KEEP_ALIVE = wsRequestMethod4;
            WsRequestMethod wsRequestMethod5 = new WsRequestMethod("PERSONAL_ACK", 4, 2200);
            PERSONAL_ACK = wsRequestMethod5;
            WsRequestMethod[] wsRequestMethodArr = {wsRequestMethod, wsRequestMethod2, wsRequestMethod3, wsRequestMethod4, wsRequestMethod5};
            $VALUES = wsRequestMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(wsRequestMethodArr);
        }

        public static WsRequestMethod valueOf(String str) {
            return (WsRequestMethod) Enum.valueOf(WsRequestMethod.class, str);
        }

        public WsRequestMethod(String str, int i, int i2) {
            this.METHOD = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Integer] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            AbstractC1822810xQS.LIZIZ();
            callResult.value = 1016;
        }
        LIZJ = ((Number) callScope.getCallResult().value).intValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            AbstractC1822810xQS.LIZIZ();
            callResult2.value = 1016;
        }
        LIZLLL = ((Number) callScope2.getCallResult().value).intValue();
    }

    public static Method LIZJ(int i) {
        Method method = Method.PATCH;
        if (i != method.getVALUE()) {
            Method method2 = Method.KEEP_ALIVE;
            if (i != method2.getVALUE()) {
                Method method3 = Method.PERSONAL_ACK;
                if (i != method3.getVALUE()) {
                    Method method4 = Method.PUT;
                    if (i != method4.getVALUE()) {
                        Method method5 = Method.PULL;
                        if (i != method5.getVALUE()) {
                            return Method.UNKNOWN;
                        }
                        return method5;
                    }
                    return method4;
                }
                return method3;
            }
            return method2;
        }
        return method;
    }
}
