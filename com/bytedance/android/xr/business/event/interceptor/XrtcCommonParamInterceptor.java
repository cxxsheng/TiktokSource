package com.bytedance.android.xr.business.event.interceptor;

import X.InterfaceC1818630xJi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class XrtcCommonParamInterceptor implements InterfaceC1818630xJi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(77));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CallBusinessType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CallBusinessType[] $VALUES;
        public static final CallBusinessType AV_CALL;
        public static final CallBusinessType CUSTOMER_SERVICE_CALL;
        public static final CallBusinessType SECURITY_CALL;
        public final int value;

        public static EnumEntries<CallBusinessType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CallBusinessType[] values() {
            return (CallBusinessType[]) $VALUES.clone();
        }

        static {
            CallBusinessType callBusinessType = new CallBusinessType("AV_CALL", 0, 0);
            AV_CALL = callBusinessType;
            CallBusinessType callBusinessType2 = new CallBusinessType("SECURITY_CALL", 1, 1);
            SECURITY_CALL = callBusinessType2;
            CallBusinessType callBusinessType3 = new CallBusinessType("CUSTOMER_SERVICE_CALL", 2, 2);
            CUSTOMER_SERVICE_CALL = callBusinessType3;
            CallBusinessType[] callBusinessTypeArr = {callBusinessType, callBusinessType2, callBusinessType3};
            $VALUES = callBusinessTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(callBusinessTypeArr);
        }

        public static CallBusinessType valueOf(String str) {
            return (CallBusinessType) Enum.valueOf(CallBusinessType.class, str);
        }

        public CallBusinessType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e A[PHI: r9
      0x007e: PHI (r9v1 com.bytedance.android.xr.group.room.XrRoomInfo) = (r9v0 com.bytedance.android.xr.group.room.XrRoomInfo), (r9v2 com.bytedance.android.xr.group.room.XrRoomInfo) binds: [B:16:0x0074, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1818630xJi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r7, org.json.JSONObject r8, com.bytedance.android.xr.group.room.XrRoomInfo r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.event.interceptor.XrtcCommonParamInterceptor.LIZ(java.lang.String, org.json.JSONObject, com.bytedance.android.xr.group.room.XrRoomInfo):void");
    }
}
