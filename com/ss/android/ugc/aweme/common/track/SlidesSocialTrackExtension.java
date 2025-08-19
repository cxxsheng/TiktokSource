package com.ss.android.ugc.aweme.common.track;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1068800doJ;
import X.C21629519e6;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SlidesSocialTrackExtension implements IExtendTrackExtension {
    public static volatile SlidesSocialTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("slides_image_load");

    public static SlidesSocialTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (SlidesSocialTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SlidesSocialTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null) {
            boolean zLLIL = FamiliarTabService.INSTANCE.baseService().LLIL();
            String str3 = ProfileManager.VERSION;
            if (!zLLIL) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_waterfall_flow", str, InterfaceC1992507kW.LIZ);
            if (!aweme.isStory()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_story", str2, InterfaceC1992507kW.LIZ);
            if (!C21629519e6.LJJL(aweme)) {
                str3 = "0";
            }
            C1068800doJ.LIZ(params, "is_24_story", str3, InterfaceC1992507kW.LIZ);
        }
    }
}
