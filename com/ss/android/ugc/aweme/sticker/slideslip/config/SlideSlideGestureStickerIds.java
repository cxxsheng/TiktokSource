package com.ss.android.ugc.aweme.sticker.slideslip.config;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("sticker_slide_slip_gesture_stickers")
/* loaded from: classes.dex */
public final class SlideSlideGestureStickerIds {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SlideSlideGestureStickerIds$VALUE$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlideGestureStickerIds$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("sticker_slide_slip_gesture_stickers", "");
                return stringValue;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.sli3.con1.SlideSlideGestureStickerIds$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Lazy lazy = SlideSlideGestureStickerIds.LIZ;
                return stringValue;
            }
        }
    });

    @JvmStatic
    public static final List<String> LIZ() {
        return CollectionsKt___CollectionsKt.toList(StringsKt__StringsKt.split$default((CharSequence) LIZ.getValue(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
    }
}
