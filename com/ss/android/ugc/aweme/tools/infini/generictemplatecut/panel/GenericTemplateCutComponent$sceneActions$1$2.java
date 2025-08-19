package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ugc.aweme.pixelplastic.LivePhotoInfo;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes48.dex */
public /* synthetic */ class GenericTemplateCutComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public GenericTemplateCutComponent$sceneActions$1$2(Object obj) {
        super(1, obj, GenericTemplateCutComponent.class, "onClickLivePhotoTag", "onClickLivePhotoTag(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        LivePhotoInfo livePhotoInfo;
        String livePhotoStaticPath;
        String str;
        GenericTemplateCutComponent genericTemplateCutComponent = (GenericTemplateCutComponent) this.receiver;
        MediaItem mediaItem = genericTemplateCutComponent.r;
        if (mediaItem != null && (livePhotoInfo = mediaItem.getLivePhotoInfo()) != null) {
            if (z) {
                livePhotoStaticPath = livePhotoInfo.getLivePhotoVideoPath();
            } else {
                livePhotoStaticPath = livePhotoInfo.getLivePhotoStaticPath();
            }
            MediaItem mediaItem2 = genericTemplateCutComponent.r;
            if (mediaItem2 != null) {
                LivePhotoInfo livePhotoInfo2 = mediaItem2.getLivePhotoInfo();
                if (livePhotoInfo2 != null) {
                    livePhotoInfo2.setLiveMode(z);
                }
                genericTemplateCutComponent.tq0("");
                if (z) {
                    str = UGCMonitor.TYPE_VIDEO;
                } else {
                    str = UGCMonitor.TYPE_PHOTO;
                }
                if (livePhotoStaticPath == null) {
                    livePhotoStaticPath = mediaItem2.getMaterialPath();
                }
                MediaItem mediaItemCopy = mediaItem2.copy(mediaItem2.materialId, mediaItem2.alignMode, mediaItem2.width, mediaItem2.height, mediaItem2.slotWidth, mediaItem2.slotHeight, mediaItem2.duration, mediaItem2.slotDuration, mediaItem2.sourceStartTime, mediaItem2.cropScale, mediaItem2.crop, str, livePhotoStaticPath, mediaItem2.livePhotoInfo);
                genericTemplateCutComponent.r = mediaItemCopy;
                genericTemplateCutComponent.t0(mediaItemCopy);
                genericTemplateCutComponent.setState(new ALambdaS489S0200000_16(mediaItemCopy, genericTemplateCutComponent, 370));
            }
        }
    }
}
