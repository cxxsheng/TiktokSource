package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.C0QNI;
import X.C697300RGr;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("tools_record_sticker_ui_component_config")
/* loaded from: classes9.dex */
public final class StickerRecordComponentOptimizeConfig {

    @Group(isDefault = true, value = "default")
    public static final C697300RGr LIZ = new C697300RGr(false, 0, false, 5000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(616));

    @JvmStatic
    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (((C697300RGr) LIZIZ.getValue()).LIZ() && LIZ(shortVideoContext)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (LIZIZ(shortVideoContext)) {
            return ((C697300RGr) LIZIZ.getValue()).LIZLLL();
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        RecordPresetResource recordPresetResource = shortVideoContext.L1;
        if (recordPresetResource != null && recordPresetResource.containsEffect() && CollectionsKt___CollectionsKt.contains(C0QNI.LIZ, shortVideoContext.getEditReportModel().getShootWay())) {
            return true;
        }
        return false;
    }
}
