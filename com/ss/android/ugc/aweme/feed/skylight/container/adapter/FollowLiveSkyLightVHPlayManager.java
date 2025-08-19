package com.ss.android.ugc.aweme.feed.skylight.container.adapter;

import X.C0ZTR;
import X.C0ZTX;
import X.C141R;
import X.C141Y;
import X.InterfaceC19498211Ab;
import X.InterfaceC916180Zq9;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.template.SkyLightCenterView;
import com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowLiveSkyLightVHPlayManager implements InterfaceC916180Zq9 {
    public final C141R<Object> a;
    public final SkyLightCenterView b;
    public final Context c;
    public final Lazy d;
    public int e;
    public C141Y f;
    public boolean g;
    public final View h;

    @Override // X.InterfaceC916180Zq9
    public final void onDataReady() {
        RadiusLayout previewContainer;
        RadiusLayout previewContainer2;
        if (this.h == null) {
            return;
        }
        SkyLightCenterView skyLightCenterView = this.b;
        if (skyLightCenterView != null && (previewContainer2 = skyLightCenterView.getPreviewContainer()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(previewContainer2);
        }
        SkyLightCenterView skyLightCenterView2 = this.b;
        if (skyLightCenterView2 != null && (previewContainer = skyLightCenterView2.getPreviewContainer()) != null) {
            previewContainer.addView(this.h, -1, -1);
        }
    }

    @Override // X.InterfaceC916180Zq9
    public final void LJIL(AvatarPreviewState state) {
        RadiusLayout previewContainer;
        RadiusLayout previewContainer2;
        RadiusLayout previewContainer3;
        SkyLightCenterView skyLightCenterView;
        RadiusLayout previewContainer4;
        RadiusLayout previewContainer5;
        Intrinsics.checkNotNullParameter(state, "state");
        switch (C0ZTX.LIZ[state.ordinal()]) {
            case 1:
                SkyLightCenterView skyLightCenterView2 = this.b;
                if ((skyLightCenterView2 == null || (previewContainer5 = skyLightCenterView2.getPreviewContainer()) == null || previewContainer5.getVisibility() != 0) && (skyLightCenterView = this.b) != null && (previewContainer4 = skyLightCenterView.getPreviewContainer()) != null) {
                    previewContainer4.setVisibility(0);
                    break;
                }
                break;
            case 2:
            case 3:
            case 4:
                SkyLightCenterView skyLightCenterView3 = this.b;
                if (skyLightCenterView3 != null && (previewContainer3 = skyLightCenterView3.getPreviewContainer()) != null) {
                    previewContainer3.setVisibility(8);
                    break;
                }
                break;
            case 5:
                SkyLightCenterView skyLightCenterView4 = this.b;
                if (skyLightCenterView4 != null && (previewContainer2 = skyLightCenterView4.getPreviewContainer()) != null) {
                    previewContainer2.setVisibility(8);
                    break;
                }
                break;
            case 6:
                SkyLightCenterView skyLightCenterView5 = this.b;
                if (skyLightCenterView5 != null && (previewContainer = skyLightCenterView5.getPreviewContainer()) != null) {
                    previewContainer.setVisibility(8);
                    break;
                }
                break;
        }
    }

    public FollowLiveSkyLightVHPlayManager(C141R<Object> c141r, SkyLightCenterView skyLightCenterView, Context context) {
        C0ZTR c0ztrLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c141r;
        this.b = skyLightCenterView;
        this.c = context;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 144));
        this.d = lazy;
        InterfaceC19498211Ab interfaceC19498211Ab = (InterfaceC19498211Ab) lazy.getValue();
        if (interfaceC19498211Ab != null) {
            c0ztrLIZIZ = interfaceC19498211Ab.LIZIZ();
        } else {
            c0ztrLIZIZ = null;
        }
        this.h = c0ztrLIZIZ;
    }
}
