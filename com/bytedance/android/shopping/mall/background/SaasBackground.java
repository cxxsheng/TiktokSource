package com.bytedance.android.shopping.mall.background;

import X.C584450MpM;
import android.view.View;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.BackgroundInfo;
import com.bytedance.android.shopping.api.mall.model.BackgroundWrapper;
import com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SaasBackground extends C584450MpM {
    public final IECNativeHomeHost LJ;
    public final String LJFF;
    public final ECFMiddleware LJI;
    public BackgroundWrapper LJII;

    @Override // X.C584450MpM
    public final void LIZJ() {
        BackgroundWrapper backgroundWrapper = this.LJII;
        if (backgroundWrapper != null) {
            LJI(backgroundWrapper);
        }
    }

    public final void LJIIJ() {
        String str;
        BackgroundWrapper backgroundWrapper = this.LJII;
        if (backgroundWrapper != null) {
            LJI(backgroundWrapper);
        }
        if (this.LJI.LJIJ()) {
            str = "dark";
        } else {
            str = "light";
        }
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.updateGlobalProps", this.LJFF, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("appTheme", str)), false, false));
    }

    @Override // X.C584450MpM
    public final void LJ(BackgroundWrapper backgroundWrapper) {
        Intrinsics.checkNotNullParameter(backgroundWrapper, "backgroundWrapper");
        LJII(backgroundWrapper);
        this.LJII = backgroundWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaasBackground(IECNativeHomeHost homeHost, View view, SimpleDraweeView simpleDraweeView, String sceneID, ECFMiddleware mallMiddleware) {
        super(homeHost, view, simpleDraweeView, mallMiddleware);
        Intrinsics.checkNotNullParameter(homeHost, "homeHost");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(mallMiddleware, "mallMiddleware");
        this.LJ = homeHost;
        this.LJFF = sceneID;
        this.LJI = mallMiddleware;
        this.LJII = new BackgroundWrapper(new BackgroundInfo("#F5F6F9", null), new BackgroundInfo("#222222", null), null, null, null);
        new ALambdaS898S0100000_14(this, 233);
    }
}
