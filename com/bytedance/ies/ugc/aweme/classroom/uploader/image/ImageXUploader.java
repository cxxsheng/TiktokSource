package com.bytedance.ies.ugc.aweme.classroom.uploader.image;

import X.AbstractC1831780xev;
import X.C0UQN;
import X.C0X0O;
import X.InterfaceC21425518mI;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDImageXUploader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes40.dex */
public final class ImageXUploader extends AbstractC1831780xev<C0UQN> {
    public final C0UQN LIZJ;
    public final CoroutineScope LIZLLL;
    public BDImageXUploader LJ;

    @Override // X.AbstractC1831780xev
    public final void LIZ() {
        BDImageXUploader bDImageXUploader = this.LJ;
        if (bDImageXUploader != null) {
            bDImageXUploader.close();
        }
    }

    @Override // X.AbstractC1831780xev
    public final void LIZIZ() {
        BDImageXUploader bDImageXUploader = this.LJ;
        if (bDImageXUploader != null) {
            bDImageXUploader.stop();
        }
    }

    public ImageXUploader(C0UQN imageMedia) {
        Intrinsics.checkNotNullParameter(imageMedia, "imageMedia");
        this.LIZJ = imageMedia;
        this.LIZLLL = CoroutineScopeKt.MainScope();
    }

    @Override // X.AbstractC1831780xev
    public final void LIZJ(InterfaceC21425518mI listener) {
        boolean zIsBoe;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZJ.LIZ.isEmpty()) {
            listener.LIZJ(new UploadException(2, "upload image list is empty!", null));
            return;
        }
        try {
            this.LJ = new BDImageXUploader();
            IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
            if (iBaseHostApp != null) {
                zIsBoe = iBaseHostApp.isBoe();
            } else {
                zIsBoe = false;
            }
            BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new ImageXUploader$upload$1(listener, this, zIsBoe, null), 3, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.ima.ima68", "up", "java/lang/Throwable", ProfileManager.VERSION);
            listener.LIZJ(new UploadException(3, "init BDImageXUploader failed!", null));
        }
    }
}
