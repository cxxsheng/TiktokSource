package com.ss.android.ugc.aweme.opt;

import X.C01C5;
import X.InterfaceC1659530tB6;
import X.InterfaceC8308036h;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.fps.unify.FpsConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FpsControlFeedComponent extends AbsFeedComponent {
    public final String j;
    public FpsConfig k;
    public View l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FpsControlFeedComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FpsControlFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "fps_feed_switch";
        this.k = FpsConfig.FPS_FULL;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        FpsConfig fpsConfig = C01C5.LIZJ;
        FpsConfig fpsConfig2 = FpsConfig.FPS_FULL;
        if (fpsConfig == fpsConfig2 && this.k == fpsConfig2) {
            return;
        }
        this.k = fpsConfig;
        if (i != 0) {
            if (i == 1) {
                LJJZ(true);
                return;
            }
            return;
        }
        LJJZ(false);
    }

    public final void LJJZ(boolean z) {
        String str;
        InterfaceC8308036h interfaceC8308036h;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (this.l == null) {
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4tz_res_0x7f0ac7ce);
            }
            this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        KeyEvent.Callback callback = this.l;
        if (callback == null) {
            return;
        }
        if (z) {
            str = this.j;
        } else {
            str = "";
        }
        if ((callback instanceof InterfaceC8308036h) && (interfaceC8308036h = (InterfaceC8308036h) callback) != null) {
            interfaceC8308036h.setFpsGroup(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LJJZ(false);
    }
}
