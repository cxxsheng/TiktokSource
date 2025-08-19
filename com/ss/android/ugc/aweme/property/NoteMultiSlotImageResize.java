package com.ss.android.ugc.aweme.property;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("note_multi_slot_template_image_resize")
/* loaded from: classes.dex */
public final class NoteMultiSlotImageResize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NoteMultiSlotImageResize$size$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.property.NoteMultiSlotImageResize$size$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "note_multi_slot_template_image_resize", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.NoteMultiSlotImageResize$size$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
