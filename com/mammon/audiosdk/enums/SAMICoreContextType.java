package com.mammon.audiosdk.enums;

import java.util.HashMap;

/* loaded from: classes47.dex */
public enum SAMICoreContextType {
    SAMICoreContextType_Lic_Auth(0),
    TokenVerifyOnlineContext(1),
    TokenVerifyOfflineContext(2),
    TokenVerifyMixedContext(3),
    SAMICoreContextType_AbConfig(4),
    WebSocketConnectPoolContext(5),
    WebSocketConnectPoolContextShutDown(6),
    ConnectPoolInit(7),
    ConnectPoolAddConnectClient(8),
    ConnectPoolRemoveConnectClient(9),
    ConnectPoolShutDown(10),
    TTNETDynamicInit(11),
    FrontierClientInit(12),
    FrontierClientClose(13),
    FrontierClientUpdatePingInterval(14),
    WakeupFingerprintInit(17),
    WakeupFingerprintUpdateUid(18),
    WakeupFingerprintUpdateModelPath(19),
    WakeupFingerprintUpdateFWEngineVersion(20),
    WakeupFingerprintSetSidThreshold(21),
    WakeupFingerprintFetchAudio(22);

    public static final HashMap<Integer, SAMICoreContextType> intToEnumMap = new HashMap<>();
    public int value;

    public int getValue() {
        return this.value;
    }

    static {
        for (SAMICoreContextType sAMICoreContextType : values()) {
            intToEnumMap.put(Integer.valueOf(sAMICoreContextType.getValue()), sAMICoreContextType);
        }
    }

    public static SAMICoreContextType fromInt(int i) {
        return intToEnumMap.get(Integer.valueOf(i));
    }

    SAMICoreContextType(int i) {
        this.value = i;
    }
}
