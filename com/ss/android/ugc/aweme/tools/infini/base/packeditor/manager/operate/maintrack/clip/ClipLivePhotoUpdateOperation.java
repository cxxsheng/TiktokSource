package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.clip;

import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipLivePhotoDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipLivePhotoUpdateOperation extends ClipOperation {
    public final NLELivePhotoType LJI;
    public final String LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ClipOperation
    public final IClipDecoration LJIIIZ() {
        ClipLivePhotoDecoration clipLivePhotoDecoration = (ClipLivePhotoDecoration) this.LIZLLL.getDecoration(ClipLivePhotoDecoration.class);
        if (clipLivePhotoDecoration != null) {
            NLELivePhotoType livePhotoType = this.LJI;
            if (livePhotoType == null) {
                livePhotoType = clipLivePhotoDecoration.getLivePhotoType();
            }
            String livePhotoId = this.LJII;
            if (livePhotoId == null) {
                livePhotoId = clipLivePhotoDecoration.getLivePhotoId();
            }
            ClipLivePhotoDecoration clipLivePhotoDecorationCopy = clipLivePhotoDecoration.copy(livePhotoType, livePhotoId);
            if (clipLivePhotoDecorationCopy != null) {
                return clipLivePhotoDecorationCopy;
            }
        }
        return new ClipLivePhotoDecoration(this.LJI, this.LJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipLivePhotoUpdateOperation(NLECanvasClip canvasClip, TrackModel myTrackModel, NLELivePhotoType nLELivePhotoType, String str) {
        super(canvasClip, myTrackModel);
        Intrinsics.checkNotNullParameter(canvasClip, "canvasClip");
        Intrinsics.checkNotNullParameter(myTrackModel, "myTrackModel");
        this.LJI = nLELivePhotoType;
        this.LJII = str;
    }
}
