package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.C690140QvR;
import X.InterfaceC680210QfQ;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import kotlin.jvm.internal.ALambdaS77S0100100_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LiveBottomTabMob implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final ShortVideoContext b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final void LIZ() {
        String shootWay;
        EditReportModel editReportModel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ShortVideoContext shortVideoContext = this.b;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        LiveTabMobHelper.LIZ = true;
        LiveTabMobHelper.LIZIZ = "";
        if (shootWay == null) {
            shootWay = "";
        }
        LiveTabMobHelper.LIZJ = shootWay;
        C690140QvR.LIZIZ(this, new ALambdaS77S0100100_16(this, jCurrentTimeMillis, 1));
    }

    public LiveBottomTabMob(ObjectContainer diContainer, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = diContainer;
        this.b = shortVideoContext;
    }
}
