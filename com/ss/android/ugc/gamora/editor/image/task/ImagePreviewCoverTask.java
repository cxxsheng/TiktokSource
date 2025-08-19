package com.ss.android.ugc.gamora.editor.image.task;

import X.C0SD8;
import X.C0THS;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C540660L2f;
import X.C542850LAq;
import X.InterfaceC721760SCt;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImagePreviewCoverTask extends C0SD8 {
    public CallbackRunnable _d_p;
    public final ImageEditBean e;
    public final int f;

    @Override // X.AbstractRunnableC721740SCr
    public final void LIZIZ() {
        String syntheticPath;
        if (VideoPublishEditModelExt.LJJLIIIJJI(this.b)) {
            ImageSyntheticData syntheticData = this.e.getSyntheticData();
            if (syntheticData != null) {
                syntheticPath = syntheticData.getSyntheticPath();
            } else {
                syntheticPath = null;
            }
            if (FileUtils.LIZ(syntheticPath)) {
                if (this.e.getSyntheticData() != null) {
                    ImageSyntheticData syntheticData2 = this.e.getSyntheticData();
                    Intrinsics.checkNotNull(syntheticData2);
                    if (syntheticData2.getSyntheticScene() != 0) {
                        ImageSyntheticData syntheticData3 = this.e.getSyntheticData();
                        Intrinsics.checkNotNull(syntheticData3);
                        syntheticData3.setSyntheticScene(1);
                    }
                }
                C0THS.LIZJ.getClass();
                C0THS.LJIIL("ImagePreviewCoverTask", "cover hit compile cache");
                ImageSyntheticData syntheticData4 = this.e.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData4);
                String syntheticPath2 = syntheticData4.getSyntheticPath();
                Intrinsics.checkNotNull(syntheticPath2);
                ImageSyntheticData syntheticData5 = this.e.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData5);
                LJII(syntheticData5.getUiWidth(), syntheticPath2);
                return;
            }
        }
        this.e.setSyntheticData(null);
        LJ(this.b, this.e, true, new ALambdaS954S0100000_17(this, 108));
    }

    public final void LJII(float f, String str) {
        EffectTextModel effectTextModel = this.b.getCoverPublishModel().getEffectTextModel();
        if (!effectTextModel.getHasCoverText() && effectTextModel.getTextSticker() == null) {
            this.b.setVideoCoverPath(str);
            return;
        }
        String creationId = this.b.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(creationId).LIZLLL(DraftResourceType.SYNTHETIC_DATA);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLIZLLL);
        sb.append("/cover_");
        sb.append(C542850LAq.LJII(".jpg"));
        String strRelease = StringBuilderCache.release(sb);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = (int) (options.outWidth / f);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            EffectTextModel effectTextModel2 = this.b.getCoverPublishModel().getEffectTextModel();
            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            C540660L2f.LJII(25, Bitmap.CompressFormat.JPEG, effectTextModel2.mergeCoverText(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile), new File(strRelease));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ta.ima55", "deaeftecovifnee", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C1776250wDM.LIZIZ, "ImagePreviewCoverTask", e);
        }
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (FileUtils.LIZ(strRelease)) {
            str = strRelease;
        }
        videoPublishEditModel.setVideoCoverPath(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreviewCoverTask(VideoPublishEditModel model, ImageEditBean imageEditBean, int i) {
        super(model, (InterfaceC721760SCt) null, 6);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        this.e = imageEditBean;
        this.f = i;
    }
}
