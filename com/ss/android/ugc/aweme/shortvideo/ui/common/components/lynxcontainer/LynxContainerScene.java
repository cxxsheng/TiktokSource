package com.ss.android.ugc.aweme.shortvideo.ui.common.components.lynxcontainer;

import X.AbstractC764190Tra;
import X.C764160TrX;
import X.C764170TrY;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.anniex.CreativeToolsAnniexLynxView;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class LynxContainerScene extends UIScene<C764160TrX, C764170TrY> {
    public final void LLJJIJIIJIL(CreativeToolsAnniexLynxView creativeToolsAnniexLynxView) {
        if (getUiStates().getState().LIZ.length() > 0) {
            creativeToolsAnniexLynxView.LIZ(getUiStates().getState().LIZ, new AbstractC764190Tra() { // from class: X.0TrZ
            }, null);
            creativeToolsAnniexLynxView.setVisibility(0);
        } else {
            creativeToolsAnniexLynxView.setVisibility(8);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = findViewById(R.id.r4d);
        Intrinsics.checkNotNull(viewFindViewById);
        CreativeToolsAnniexLynxView creativeToolsAnniexLynxView = (CreativeToolsAnniexLynxView) viewFindViewById;
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.lynxcontainer.LynxContainerScene.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C764160TrX) obj).LIZ;
            }
        }, null, new ALambdaS491S0200000_18(this, creativeToolsAnniexLynxView, 78), 2, null);
        LLJJIJIIJIL(creativeToolsAnniexLynxView);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e71, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
