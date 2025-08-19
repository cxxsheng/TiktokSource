package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("im_share_merge_refactor_cover_valid")
/* loaded from: classes.dex */
public final class IMShareMergeRefactorCopyCoverValid {
    public static final boolean isEnable;
    public static final IMShareMergeRefactorCopyCoverValid INSTANCE = new IMShareMergeRefactorCopyCoverValid();

    @Group(isDefault = true, value = "默认")
    public static final boolean DEFAULT = true;

    @JvmStatic
    public static /* synthetic */ void isEnable$annotations() {
    }

    public static final boolean isEnable() {
        return isEnable;
    }

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    static {
        boolean booleanValue;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "im_share_merge_refactor_ref_status", 31744, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMShareMergeRefactorCopyCoverValid", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            booleanValue = DEFAULT;
        }
        isEnable = booleanValue;
    }
}
