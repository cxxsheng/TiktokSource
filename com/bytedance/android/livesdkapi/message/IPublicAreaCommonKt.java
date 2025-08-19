package com.bytedance.android.livesdkapi.message;

/* loaded from: classes51.dex */
public final class IPublicAreaCommonKt {
    public static final boolean getNeedFilterDisplay(IPublicAreaCommon iPublicAreaCommon) {
        IPublicAreaCommonExtension iPublicAreaCommonExtension;
        if (iPublicAreaCommon != null && (iPublicAreaCommonExtension = (IPublicAreaCommonExtension) iPublicAreaCommon.castToOrNull(IPublicAreaCommonExtension.class)) != null) {
            return iPublicAreaCommonExtension.getNeedFilterDisplay();
        }
        return false;
    }
}
