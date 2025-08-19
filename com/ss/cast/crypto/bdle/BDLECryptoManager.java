package com.ss.cast.crypto.bdle;

import X.C21757819yn;
import X.C21758019yp;
import X.InterfaceC21757919yo;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.bean.DeviceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes41.dex */
public final class BDLECryptoManager {
    public static final /* synthetic */ BDLECryptoManager[] $VALUES;
    public static final BDLECryptoManager INSTANCE;
    public static final List<String> SUPPORTED_BDLE_STRATEGY_VERSION_LIST;
    public static final String TAG;
    public final ConcurrentHashMap<String, Boolean> mCryptoStateMap = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, InterfaceC21757919yo> mStrategyMap = new ConcurrentHashMap<>();

    public static BDLECryptoManager[] values() {
        return (BDLECryptoManager[]) $VALUES.clone();
    }

    public final synchronized String LIZLLL() {
        return SUPPORTED_BDLE_STRATEGY_VERSION_LIST.get(0);
    }

    public synchronized void clear() {
        this.mCryptoStateMap.clear();
        this.mStrategyMap.clear();
    }

    static {
        BDLECryptoManager bDLECryptoManager = new BDLECryptoManager();
        INSTANCE = bDLECryptoManager;
        $VALUES = new BDLECryptoManager[]{bDLECryptoManager};
        TAG = "BDLECryptoManager";
        SUPPORTED_BDLE_STRATEGY_VERSION_LIST = new ArrayList<String>() { // from class: com.ss.cast.crypto.bdle.BDLECryptoManager.1
            {
                add(ProfileManager.VERSION);
            }
        };
    }

    public static BDLECryptoManager valueOf(String str) {
        return (BDLECryptoManager) Enum.valueOf(BDLECryptoManager.class, str);
    }

    public synchronized boolean isSupportCrypto(ContextManager.CastContext castContext) {
        return !TextUtils.isEmpty(LIZLLL());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isInCrypto(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L17
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r0 = r2.mCryptoStateMap     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            monitor-exit(r2)
            return r0
        L1a:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.cast.crypto.bdle.BDLECryptoManager.isInCrypto(java.lang.String):boolean");
    }

    public final synchronized Curve25519Strategy LIZIZ(ContextManager.CastContext castContext, String str) {
        Curve25519Strategy curve25519Strategy;
        if (TextUtils.equals(ProfileManager.VERSION, str)) {
            curve25519Strategy = new Curve25519Strategy(castContext);
        } else {
            curve25519Strategy = null;
        }
        return curve25519Strategy;
    }

    public synchronized String getCryptoVersion(ContextManager.CastContext castContext, String str) {
        if (!TextUtils.isEmpty(C21757819yn.LIZIZ)) {
            return C21757819yn.LIZIZ;
        }
        return LIZJ(castContext, str).LIZ().LJFF;
    }

    public synchronized String getPeerCryptoVersion(ContextManager.CastContext castContext, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return LIZJ(castContext, str).LIZ().LJI;
    }

    public synchronized String getSelfPSK(ContextManager.CastContext castContext, String str) {
        if (!TextUtils.isEmpty(C21757819yn.LIZ)) {
            return C21757819yn.LIZ;
        }
        return LIZJ(castContext, str).LIZ().LIZJ;
    }

    public final synchronized InterfaceC21757919yo LIZJ(ContextManager.CastContext castContext, String str) {
        if (TextUtils.isEmpty(str)) {
            ContextManager.getLogger(castContext).d(TAG, "getBDLEStrategy: deviceUniqueKey is null");
            return LIZIZ(castContext, LIZLLL());
        }
        InterfaceC21757919yo interfaceC21757919yoLIZIZ = this.mStrategyMap.get(str);
        if (interfaceC21757919yoLIZIZ == null) {
            interfaceC21757919yoLIZIZ = LIZIZ(castContext, LIZLLL());
            this.mStrategyMap.put(str, interfaceC21757919yoLIZIZ);
        }
        return interfaceC21757919yoLIZIZ;
    }

    public synchronized void resetCryptoStatus(ContextManager.CastContext castContext, String str) {
        CastLogger logger = ContextManager.getLogger(castContext);
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetCryptoStatus: deviceUniqueKey: ");
        sb.append(str);
        logger.d(str2, StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            this.mCryptoStateMap.remove(str);
            this.mStrategyMap.remove(str);
        }
    }

    public synchronized void setCryptoState(ContextManager.CastContext castContext, String str, boolean z) {
        CastLogger logger = ContextManager.getLogger(castContext);
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCryptoState: deviceUniqueKey: ");
        sb.append(str);
        sb.append(", cryptoState: ");
        sb.append(z);
        logger.d(str2, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mCryptoStateMap.put(str, Boolean.valueOf(z));
    }

    public synchronized String decrypt(ContextManager.CastContext castContext, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            InterfaceC21757919yo interfaceC21757919yoLIZJ = LIZJ(castContext, str);
            if (interfaceC21757919yoLIZJ == null) {
                ContextManager.getLogger(castContext).d(TAG, "decrypt error: ibdleStrategy is null");
                C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "failure", "", 406, "ibdleStrategy is null");
                return "DEFAULT_CRYPTO_RESULT_ERROR";
            }
            return interfaceC21757919yoLIZJ.decrypt(str, str2);
        }
        CastLogger logger = ContextManager.getLogger(castContext);
        String str3 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decrypt error: deviceUniqueKey: ");
        sb.append(str);
        sb.append(", cipherText: ");
        sb.append(str2);
        logger.d(str3, StringBuilderCache.release(sb));
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "failure", "", 405, "deviceUniqueKey is null, or cipherText is empty");
        return "DEFAULT_CRYPTO_RESULT_ERROR";
    }

    public synchronized String encrypt(ContextManager.CastContext castContext, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            InterfaceC21757919yo interfaceC21757919yoLIZJ = LIZJ(castContext, str);
            if (interfaceC21757919yoLIZJ == null) {
                ContextManager.getLogger(castContext).d(TAG, "encrypt error: ibdleStrategy is null");
                C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_ENCRYPT", "failure", "", 305, "ibdleStrategy is null");
                return "DEFAULT_CRYPTO_RESULT_ERROR";
            }
            return interfaceC21757919yoLIZJ.LIZJ(str, str2);
        }
        CastLogger logger = ContextManager.getLogger(castContext);
        String str3 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypt error: deviceUniqueKey: ");
        sb.append(str);
        sb.append(", originText: ");
        sb.append(str2);
        logger.d(str3, StringBuilderCache.release(sb));
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_ENCRYPT", "failure", "", 304, "deviceUniqueKey is null, or originText is empty");
        return "DEFAULT_CRYPTO_RESULT_ERROR";
    }

    public synchronized int initCryptoStrategyWithPeerPSK(ContextManager.CastContext castContext, String str, DeviceInfo deviceInfo) {
        InterfaceC21757919yo interfaceC21757919yoLIZJ = LIZJ(castContext, str);
        CastLogger logger = ContextManager.getLogger(castContext);
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCryptoStrategyWithPeerPSK: ibdleStrategy: ");
        sb.append(interfaceC21757919yoLIZJ);
        sb.append(", deviceUniqueKey: ");
        sb.append(str);
        logger.d(str2, StringBuilderCache.release(sb));
        if (interfaceC21757919yoLIZJ != null && !TextUtils.isEmpty(str)) {
            return interfaceC21757919yoLIZJ.LIZIZ(str, new HashMap<String, Object>(deviceInfo) { // from class: com.ss.cast.crypto.bdle.BDLECryptoManager.2
                public final /* synthetic */ DeviceInfo val$deviceInfo;

                {
                    this.val$deviceInfo = deviceInfo;
                    put("BDLE_PARAM_PEER_PUBLIC_KEY", deviceInfo.preSharedKey);
                    put("BDLE_PARAM_PEER_CRYPTO_VERSION", deviceInfo.encryptVersion);
                }
            });
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ibdleStrategy: ");
        sb2.append(interfaceC21757919yoLIZJ);
        C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_PARSE_DEVICE_INFO", "failure", StringBuilderCache.release(sb2), 203, "ibdleStrategy or deviceUniqueKey is null");
        return CameraPositionSearchWaitTime.DEFAULT;
    }
}
