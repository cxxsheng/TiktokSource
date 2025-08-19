package com.ss.android.ugc.aweme.lancet;

import X.AbstractC392601Xt;
import X.C02EP;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.player.ab.LaunchOpt;
import kotlin.jvm.JvmStatic;

@ABKey("unregister_config_update_json_opt")
/* loaded from: classes.dex */
public final class UnRegisterConfigUpdateJsonOpt extends AbstractC392601Xt {

    @Group(isDefault = true, value = "关闭")
    public static final int DISABLE = 0;

    @Group("Keva切换线程处理")
    public static final int ENABLE_KEVA_ASYNC;

    @Group("开启Json存储")
    public static final int ENABLE_STORE_JSON;
    public static final UnRegisterConfigUpdateJsonOpt INSTANCE;
    public static final boolean isEnableKevaAsync;
    public static final boolean isEnableStoreJson;

    @JvmStatic
    public static /* synthetic */ void isEnableKevaAsync$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isEnableStoreJson$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public String kevaKey() {
        return "unregister_config_update_json_opt";
    }

    public static final boolean isEnableKevaAsync() {
        return isEnableKevaAsync;
    }

    public static final boolean isEnableStoreJson() {
        return isEnableStoreJson;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "unregister_config_update_json_opt", 31744, 0));
    }

    static {
        boolean z;
        UnRegisterConfigUpdateJsonOpt unRegisterConfigUpdateJsonOpt = new UnRegisterConfigUpdateJsonOpt();
        INSTANCE = unRegisterConfigUpdateJsonOpt;
        boolean z2 = true;
        ENABLE_STORE_JSON = 1;
        ENABLE_KEVA_ASYNC = 2;
        C02EP c02ep = LaunchOpt.Companion;
        int iIntValue = unRegisterConfigUpdateJsonOpt.getValue().intValue();
        c02ep.getClass();
        if ((iIntValue & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        isEnableStoreJson = z;
        if ((unRegisterConfigUpdateJsonOpt.getValue().intValue() & 2) != 2) {
            z2 = false;
        }
        isEnableKevaAsync = z2;
    }
}
