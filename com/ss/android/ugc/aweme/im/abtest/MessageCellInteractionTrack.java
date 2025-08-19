package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_message_cell_interaction_track")
/* loaded from: classes.dex */
public final class MessageCellInteractionTrack {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MessageCellInteractionTrack$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.MessageCellInteractionTrack$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = MessageCellInteractionTrack.LIZ;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_message_cell_interaction_track", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.MessageCellInteractionTrack$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.TRUE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
