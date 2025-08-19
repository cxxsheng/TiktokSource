package com.ss.android.ugc.aweme.feed.trackextension;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EcomAwemeTrackExtension implements IExtendTrackExtension {
    public static volatile EcomAwemeTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish"});

    public static EcomAwemeTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (EcomAwemeTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EcomAwemeTrackExtension();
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
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null) {
            if (aweme.isEcomAweme()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            params.LIZJ(str, "is_ecom_aweme", false, "default");
        }
    }
}
