package com.ss.android.ugc.closefriends.camera.ui.imcamera;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.RecordCallback;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.ALambdaS179S0101000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS85S0100100_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS92S0210000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ImShootView$recordCallback$1 implements RecordCallback {
    public final /* synthetic */ ImShootView LIZ;

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void onTouchDown() {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(this.LIZ, 374));
    }

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void onAudioPremissRejected() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._35__res_0x7f0ac371);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            this.LIZ.LJIIZILJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void onRecordStart() {
        IMomentCameraImCallback iMomentCameraImCallback = this.LIZ.a;
        if (iMomentCameraImCallback != null) {
            IMomentCameraImCallback.DefaultImpls.tryMob$default(iMomentCameraImCallback, "im_record_video", null, true, 2, null);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS866S0100000_35(this.LIZ, 373));
    }

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void shotScreen() {
        IMomentCameraImCallback iMomentCameraImCallback = this.LIZ.a;
        if (iMomentCameraImCallback != null) {
            IMomentCameraImCallback.DefaultImpls.tryMob$default(iMomentCameraImCallback, "im_record_video", null, false, 2, null);
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this.LIZ, this, 62));
    }

    public ImShootView$recordCallback$1(ImShootView imShootView) {
        this.LIZ = imShootView;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void onProcessMicros(long j) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS85S0100100_35(this.LIZ, j, 0));
    }

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void onRecordEnd(MomentShootInfo shootInfo) {
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        onRecordEnd(false, shootInfo);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void onRecordFail(int i) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS179S0101000_35(i, this.LIZ, 2));
    }

    @Override // com.ss.android.ugc.aweme.services.camera.RecordCallback
    public final void onRecordEnd(boolean z, MomentShootInfo shootInfo) {
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS92S0210000_35(z, shootInfo, this.LIZ, 3));
    }
}
