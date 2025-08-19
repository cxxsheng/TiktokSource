package com.bytedance.im.core.exp;

import X.InterfaceC20412614nJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.ab_settings.ABSettingsValueMemoryCache;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImUnReadGroupOwnerMsgFallbackSettingSettings {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ImUnReadGroupOwnerMsgFallbackSettingSettings();
    }

    @JvmStatic
    public static final String LIZ(IMSdkContext context) {
        String stringValue;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        try {
            ABSettingsValueMemoryCache aBSettingsCache = context.getABSettingsCache();
            aBSettingsCache.getClass();
            String str = aBSettingsCache.LJ.get("im_un_read_group_owner_msg_fallback_setting");
            if (str == null) {
                InterfaceC20412614nJ aBSettingsDepend = context.getABSettingsDepend();
                if (aBSettingsDepend == null || (stringValue = aBSettingsDepend.getStringValue()) == null) {
                    stringValue = "";
                }
                ABSettingsValueMemoryCache aBSettingsCache2 = context.getABSettingsCache();
                aBSettingsCache2.getClass();
                aBSettingsCache2.LJ.put("im_un_read_group_owner_msg_fallback_setting", stringValue);
                return stringValue;
            }
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.ab_.abs9", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }
}
