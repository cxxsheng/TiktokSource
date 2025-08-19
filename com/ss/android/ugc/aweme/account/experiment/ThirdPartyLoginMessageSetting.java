package com.ss.android.ugc.aweme.account.experiment;

import X.C806950VeM;
import X.C806960VeN;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@SettingsKey("wechat_qq_dialog_settings")
/* loaded from: classes13.dex */
public final class ThirdPartyLoginMessageSetting {
    public static final C806960VeN LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DialogType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DialogType[] $VALUES;
        public static final DialogType QQ;
        public static final DialogType WEIXIN;
        public static final DialogType WEIXIN_FAILED;

        public static EnumEntries<DialogType> getEntries() {
            return $ENTRIES;
        }

        public static DialogType[] values() {
            return (DialogType[]) $VALUES.clone();
        }

        static {
            DialogType dialogType = new DialogType("QQ", 0);
            QQ = dialogType;
            DialogType dialogType2 = new DialogType("WEIXIN", 1);
            WEIXIN = dialogType2;
            DialogType dialogType3 = new DialogType("WEIXIN_FAILED", 2);
            WEIXIN_FAILED = dialogType3;
            DialogType[] dialogTypeArr = {dialogType, dialogType2, dialogType3};
            $VALUES = dialogTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dialogTypeArr);
        }

        public static DialogType valueOf(String str) {
            return (DialogType) Enum.valueOf(DialogType.class, str);
        }

        public DialogType(String str, int i) {
        }
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("十分抱歉，因QQ授权的限制，");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb.append(appContextManager.getStringAppName());
        sb.append("无法通过QQ为您创建新账号\n继续使用QQ登录可能会失败，建议使用手机号登录");
        C806950VeM c806950VeM = new C806950VeM("建议您用其他方式注册登录", StringBuilderCache.release(sb), "QQ登录", "手机号登录", null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("十分抱歉，因微信授权的限制，");
        sb2.append(appContextManager.getStringAppName());
        sb2.append("无法通过微信为您创建新账号\n继续使用微信登录可能会失败，建议使用手机号登录");
        C806950VeM c806950VeM2 = new C806950VeM("建议您用其他方式注册登录", StringBuilderCache.release(sb2), "微信登录", "手机号登录", null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("因微信授权的限制，");
        sb3.append(appContextManager.getStringAppName());
        sb3.append("无法通过微信授权为您注册登录账号，建议您用其他方式登录或使用账号找回功能找回您的账号");
        new C806960VeN(c806950VeM, c806950VeM2, new C806950VeM("抖音无法获得微信授权", StringBuilderCache.release(sb3), null, null, "我知道了"), null);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("因QQ授权的限制，");
        sb4.append(appContextManager.getStringAppName());
        sb4.append("可能无法通过QQ进行登录\n或创建账号，继续使用可能会失败。");
        C806950VeM c806950VeM3 = new C806950VeM("建议使用其他方式登录", StringBuilderCache.release(sb4), "继续QQ登录", "手机号登录", null);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("因微信授权的限制，");
        sb5.append(appContextManager.getStringAppName());
        sb5.append("可能无法通过微信进行登录\n或创建账号，继续使用可能会失败。");
        C806950VeM c806950VeM4 = new C806950VeM("建议使用其他方式登录", StringBuilderCache.release(sb5), "继续微信登录", "手机号登录", null);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("因微信授权的限制，");
        sb6.append(appContextManager.getStringAppName());
        sb6.append("无法通过微信登录或注册抖音，建议你使用手机号或其他方式登录");
        C806960VeN c806960VeN = new C806960VeN(c806950VeM3, c806950VeM4, new C806950VeM("抖音无法获得微信授权", StringBuilderCache.release(sb6), null, null, "我知道了"), null);
        C806960VeN c806960VeN2 = (C806960VeN) SettingsManager.getInstance().getValueSafely("wechat_qq_dialog_settings", C806960VeN.class, c806960VeN);
        if (c806960VeN2 != null) {
            c806960VeN = c806960VeN2;
        }
        LIZ = c806960VeN;
    }
}
