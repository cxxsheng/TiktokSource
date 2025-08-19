package com.bytedance.ies.ugc.aweme.classroom.uploader.video;

import X.AbstractC1831780xev;
import X.C0UQQ;
import X.InterfaceC21425518mI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.uploader.image.UploadException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.bduploader.BDVideoUploader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes40.dex */
public final class VideoUploader extends AbstractC1831780xev<C0UQQ> {
    public final C0UQQ LIZJ;
    public final CoroutineScope LIZLLL;
    public BDVideoUploader LJ;

    public final void LIZLLL() {
        BDVideoUploader bDVideoUploader = this.LJ;
        if (bDVideoUploader != null) {
            bDVideoUploader.close();
        }
        BDVideoUploader bDVideoUploader2 = this.LJ;
        if (bDVideoUploader2 != null) {
            bDVideoUploader2.setListener(null);
        }
        this.LJ = null;
    }

    @Override // X.AbstractC1831780xev
    public final void LIZ() {
        Unit unit;
        try {
            BDVideoUploader bDVideoUploader = this.LJ;
            if (bDVideoUploader != null) {
                bDVideoUploader.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.vi.vid66", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC1831780xev
    public final void LIZIZ() {
        Unit unit;
        try {
            BDVideoUploader bDVideoUploader = this.LJ;
            if (bDVideoUploader != null) {
                bDVideoUploader.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.vi.vid66", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public VideoUploader(C0UQQ videoMedia) {
        Intrinsics.checkNotNullParameter(videoMedia, "videoMedia");
        this.LIZJ = videoMedia;
        this.LIZLLL = CoroutineScopeKt.MainScope();
    }

    @Override // X.AbstractC1831780xev
    public final void LIZJ(InterfaceC21425518mI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (StringsKt__StringsKt.isBlank(this.LIZJ.LIZ)) {
            listener.LIZJ(new UploadException(2, "upload video file is empty!", null));
            return;
        }
        try {
            this.LJ = new BDVideoUploader();
            BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new VideoUploader$upload$1(this, listener, null), 3, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.vi.vid66", "up", "java/lang/Throwable", ProfileManager.VERSION);
            listener.LIZJ(new UploadException(3, "init BDVideoUploader failed!", null));
            EnsureManager.ensureNotReachHere(th, "init BDVideoUploader failed");
        }
    }
}
