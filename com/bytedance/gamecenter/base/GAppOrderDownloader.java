package com.bytedance.gamecenter.base;

import X.C11NG;
import X.C11NJ;
import X.C11OB;
import X.C11OC;
import X.C11OP;
import X.C11OS;
import X.C19533711Ns;
import com.bytedance.gamecenter.base.GAppOrderDownloader;
import com.bytedance.gamecenter.base.order.GWaitDownloadSDKInit;
import com.bytedance.gamecenter.base.order.IOrderDownloader;
import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import com.ss.android.downloadlib.addownload.model.OrderItem;

/* loaded from: classes35.dex */
public class GAppOrderDownloader implements IOrderDownloader {
    public final IOrderDownloader LIZ;

    public static GAppOrderDownloader getInstance() {
        return C11NG.LIZ;
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final IOrderDownloader.CurUserIdGetter LIZJ() {
        return this.LIZ.LIZJ();
    }

    public GAppOrderDownloader() {
        if (C19533711Ns.LJIIIIZZ()) {
            this.LIZ = new C11OB();
        } else {
            this.LIZ = new C11OC();
        }
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void start() {
        if (C19533711Ns.LJIIJ()) {
            GWaitDownloadSDKInit.LIZ(new C11NJ() { // from class: X.11NF
                @Override // X.C11NJ
                public final void LIZ(boolean z) {
                    SdkInitStatusEnum sdkInitStatusEnum;
                    GAppOrderDownloader gAppOrderDownloader = this.LIZ;
                    if (z) {
                        sdkInitStatusEnum = SdkInitStatusEnum.INIT_FINISH;
                    } else {
                        sdkInitStatusEnum = SdkInitStatusEnum.WAIT_INIT;
                    }
                    gAppOrderDownloader.LJ(sdkInitStatusEnum);
                    this.LIZ.LIZ.start();
                    GWaitDownloadSDKInit.LIZIZ(this);
                }
            });
        } else {
            LJ(SdkInitStatusEnum.DEFAULT);
            this.LIZ.start();
        }
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final boolean LIZ(OrderItem orderItem) {
        return this.LIZ.LIZ(orderItem);
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LIZLLL(C11OP c11op) {
        this.LIZ.LIZLLL(c11op);
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LJ(SdkInitStatusEnum sdkInitStatusEnum) {
        this.LIZ.LJ(sdkInitStatusEnum);
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public final void LJFF(C11OS c11os) {
        this.LIZ.LJFF(c11os);
    }

    @Override // com.bytedance.gamecenter.base.order.IOrderDownloader
    public void registerCurUserIdGetter(IOrderDownloader.CurUserIdGetter curUserIdGetter) {
        this.LIZ.registerCurUserIdGetter(curUserIdGetter);
    }
}
