package com.ss.android.ugc.aweme.sticker.util;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class NoteTemplateExtKt {
    public static final boolean isNoteTemplate(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        boolean zOptBoolean = false;
        if (TextUtils.isEmpty(effect.getExtra())) {
            return false;
        }
        try {
            zOptBoolean = new JSONObject(effect.getExtra()).optBoolean("is_note_image_template_sticker");
            return zOptBoolean;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.uti.not20", "isnot4tem", "java/lang/Exception", ProfileManager.VERSION);
            return zOptBoolean;
        }
    }
}
