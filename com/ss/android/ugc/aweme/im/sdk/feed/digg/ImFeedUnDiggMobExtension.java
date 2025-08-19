package com.ss.android.ugc.aweme.im.sdk.feed.digg;

import X.C03AH;
import X.C03B7;
import X.C16EO;
import X.C1994307ko;
import X.C21611119b8;
import X.C393101Xy;
import X.C562730LvQ;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ImFeedUnDiggMobExtension implements IExtendTrackExtension {
    public static volatile ImFeedUnDiggMobExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf(DiggNotCheckLoginExperiment.LIZIZ());

    public static ImFeedUnDiggMobExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (ImFeedUnDiggMobExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ImFeedUnDiggMobExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        boolean z = C393101Xy.LIZ;
        if (C393101Xy.LIZ && this.LIZ.contains(eventName)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C21611119b8 c21611119b8 = (C21611119b8) contextGetter.get(C21611119b8.class);
        if (c21611119b8 == null) {
            IMLog.e("ImFeedDiggMobExtension", "trackContext is null");
            return;
        }
        Aweme aweme = c21611119b8.LIZ;
        if (aweme == null) {
            IMLog.e("ImFeedDiggMobExtension", "aweme is null");
            return;
        }
        Context context = c21611119b8.LIZIZ;
        if (context == null) {
            IMLog.e("ImFeedDiggMobExtension", "context is null");
        } else {
            C1994307ko.b.getClass();
            params.LIZJ(C16EO.LJIILJJIL(aweme, C562730LvQ.LIZ(context)), "share_id", false, "default");
        }
    }
}
