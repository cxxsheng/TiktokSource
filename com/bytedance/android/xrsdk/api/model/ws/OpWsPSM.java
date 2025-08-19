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
public final class OpWsPSM extends AbstractC1822810xQS<Method> {
    public static final Set<Method> LIZ = SetsKt__SetsKt.setOf((Object[]) new Method[]{Method.OPERATION, Method.REPLY});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(211));
    public static final int LIZJ;
    public static final int LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Method {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Method[] $VALUES;
        public static final Method OPERATION;
        public static final Method REPLY;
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
            Method method2 = new Method("OPERATION", 1, 1);
            OPERATION = method2;
            Method method3 = new Method("REPLY", 2, 2);
            REPLY = method3;
            Method[] methodArr = {method, method2, method3};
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
        public static final WsRequestMethod OPERATION;
        public static final WsRequestMethod REPLY;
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
            WsRequestMethod wsRequestMethod = new WsRequestMethod("OPERATION", 0, 1);
            OPERATION = wsRequestMethod;
            WsRequestMethod wsRequestMethod2 = new WsRequestMethod("REPLY", 1, 2);
            REPLY = wsRequestMethod2;
            WsRequestMethod[] wsRequestMethodArr = {wsRequestMethod, wsRequestMethod2};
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
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Integer] */
    static {
        int i;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        int i2 = 20076;
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (AbstractC1822810xQS.LIZIZ()) {
                i = 20076;
            } else {
                i = 20103;
            }
            callResult.value = Integer.valueOf(i);
        }
        LIZJ = ((Number) callScope.getCallResult().value).intValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            if (!AbstractC1822810xQS.LIZIZ()) {
                i2 = 20103;
            }
            callResult2.value = Integer.valueOf(i2);
        }
        LIZLLL = ((Number) callScope2.getCallResult().value).intValue();
    }
}
