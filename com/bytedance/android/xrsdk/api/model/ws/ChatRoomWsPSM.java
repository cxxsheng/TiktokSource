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
public final class ChatRoomWsPSM extends AbstractC1822810xQS<Method> {
    public static final Set<Method> LIZ = SetsKt__SetsKt.setOf((Object[]) new Method[]{Method.CHAT_ROOM_PUSH, Method.CHAT_ROOM_ROOM_OBSERVE});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(210));
    public static final int LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Method {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Method[] $VALUES;
        public static final Method CHAT_ROOM_PUSH;
        public static final Method CHAT_ROOM_ROOM_OBSERVE;
        public static final Method CREATE;
        public static final Method INVITE;
        public static final Method JOIN;
        public static final Method MODIFY;
        public static final Method MULTI_OBSERVE;
        public static final Method PATCH_FEATURE;
        public static final Method PATCH_STATUS;
        public static final Method PULL;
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
            Method method2 = new Method("CHAT_ROOM_PUSH", 1, 1);
            CHAT_ROOM_PUSH = method2;
            Method method3 = new Method("CHAT_ROOM_ROOM_OBSERVE", 2, 2);
            CHAT_ROOM_ROOM_OBSERVE = method3;
            Method method4 = new Method("PULL", 3, 1000);
            PULL = method4;
            Method method5 = new Method("PATCH_STATUS", 4, 1100);
            PATCH_STATUS = method5;
            Method method6 = new Method("PATCH_FEATURE", 5, 1200);
            PATCH_FEATURE = method6;
            Method method7 = new Method("JOIN", 6, 1300);
            JOIN = method7;
            Method method8 = new Method("CREATE", 7, 1400);
            CREATE = method8;
            Method method9 = new Method("INVITE", 8, 1500);
            INVITE = method9;
            Method method10 = new Method("MULTI_OBSERVE", 9, 1600);
            MULTI_OBSERVE = method10;
            Method method11 = new Method("MODIFY", 10, 1700);
            MODIFY = method11;
            Method[] methodArr = {method, method2, method3, method4, method5, method6, method7, method8, method9, method10, method11};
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Integer] */
    static {
        int i;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        int i2 = 20084;
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (AbstractC1822810xQS.LIZIZ()) {
                i = 20084;
            } else {
                i = 20115;
            }
            callResult.value = Integer.valueOf(i);
        }
        LIZJ = ((Number) callScope.getCallResult().value).intValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            if (!AbstractC1822810xQS.LIZIZ()) {
                i2 = 20115;
            }
            callResult2.value = Integer.valueOf(i2);
        }
        ((Number) callScope2.getCallResult().value).intValue();
    }

    public static Method LIZJ(int i) {
        Method method = Method.CHAT_ROOM_PUSH;
        if (i != method.getVALUE()) {
            Method method2 = Method.PULL;
            if (i != method2.getVALUE()) {
                Method method3 = Method.PATCH_STATUS;
                if (i != method3.getVALUE()) {
                    Method method4 = Method.PATCH_FEATURE;
                    if (i != method4.getVALUE()) {
                        Method method5 = Method.JOIN;
                        if (i != method5.getVALUE()) {
                            Method method6 = Method.CREATE;
                            if (i != method6.getVALUE()) {
                                Method method7 = Method.INVITE;
                                if (i != method7.getVALUE()) {
                                    Method method8 = Method.MULTI_OBSERVE;
                                    if (i != method8.getVALUE()) {
                                        Method method9 = Method.MODIFY;
                                        if (i != method9.getVALUE()) {
                                            return Method.UNKNOWN;
                                        }
                                        return method9;
                                    }
                                    return method8;
                                }
                                return method7;
                            }
                            return method6;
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
