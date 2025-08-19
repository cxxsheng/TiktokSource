package com.ss.android.ugc.aweme.minigame_impl.merge.feed.component;

import X.AbstractC1674240tYp;
import X.C2236531CYu;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardConfigUtil;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.ALambdaS69S0100100_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class MglFeedCardTemplateCallback extends AbstractC1674240tYp {
    public TimeMeter l;

    @Override // X.AbstractC1674240tYp
    public final void LJIILLIIL(boolean z) {
        C2236531CYu.a.onAppEnterBackground(z);
    }

    @Override // X.AbstractC1674240tYp
    public final void LJIILL(JSONObject optJSONObject) {
        Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
        C2236531CYu.a.onDynamicCardOpen();
    }

    @Override // X.AbstractC1674240tYp
    public final void LJIJJ(JSONObject optJSONObject) {
        Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
        C2236531CYu.a.onDynamicCardDislike();
    }

    @Override // X.AbstractC1674240tYp
    public final void LJIJI(boolean z) {
        this.l = TimeMeter.newAndStart();
        if (z) {
            C2236531CYu.a.onResume();
        }
        C2236531CYu.a.onDynamicCardShow(z);
    }

    @Override // X.AbstractC1674240tYp
    public final void LJIJ(boolean z) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        TimeMeter timeMeter = this.l;
        if (timeMeter != null) {
            MglFeedCardConfigUtil.getConfig(new ALambdaS69S0100100_48(timeMeter.stop(), booleanRef, 4));
            this.l = null;
        }
        if (z) {
            C2236531CYu.a.onPause();
        }
        C2236531CYu.a.onDynamicCardDraw(z, booleanRef.element);
    }
}
