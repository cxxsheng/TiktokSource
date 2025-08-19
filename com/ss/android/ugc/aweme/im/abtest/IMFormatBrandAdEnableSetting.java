package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("format_ai_video_photo_open")
/* loaded from: classes.dex */
public final class IMFormatBrandAdEnableSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMFormatBrandAdEnableSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMFormatBrandAdEnableSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("format_ai_video_photo_open", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMFormatBrandAdEnableSetting$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = IMFormatBrandAdEnableSetting.LIZ;
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ(Conversation conversation) {
        if (!((Boolean) LIZ.getValue()).booleanValue() || conversation == null || !ConversationExtKt.LLJILJIL(conversation, true)) {
            return false;
        }
        return true;
    }
}
