package com.ss.android.ugc.aweme.services.video;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;

/* loaded from: classes11.dex */
public final class VideoCoverServiceImpl implements IVideoCoverService {
    public final Bitmap mergeCoverTextImage(Bitmap bitmap, CoverPublishModel coverPublishModel) {
        if (coverPublishModel == null) {
            return bitmap;
        }
        return coverPublishModel.getEffectTextModel().mergeCoverText(bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0092  */
    @Override // com.ss.android.ugc.aweme.services.video.IVideoCoverService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getVideoCoverByCallback(final com.ss.android.ugc.aweme.draft.model.AwemeDraft r7, final com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback r8) {
        /*
            r6 = this;
            java.lang.String r0 = "draft"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.ss.android.ugc.aweme.effect.EffectListModel r0 = r7.LJJJI()
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.effect.EffectListModel r0 = r7.LJJJI()
            java.util.ArrayList r0 = r0.LIZ()
            r5.addAll(r0)
        L1b:
            int r0 = r7.LJJJ()
            r4 = 0
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.effect.EffectPointModel r1 = new com.ss.android.ugc.aweme.effect.EffectPointModel
            r1.<init>()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.setKey(r0)
            int r0 = r7.LLF()
            r1.setEndPoint(r0)
            r5.add(r1)
            java.lang.String r1 = r1.getKey()
            java.lang.String r0 = "1"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L92
            r3 = 1
        L45:
            X.0kqJ r2 = X.C1339120kqJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "DraftBoxViewHolder SetCoverImage EffectPointModelList:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "\n filterId:"
            r1.append(r0)
            java.lang.String r0 = r7.LJJJJL()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            com.ss.android.ugc.aweme.services.video.VideoCoverServiceImpl$getVideoCoverByCallback$delegateCallback$1 r2 = new com.ss.android.ugc.aweme.services.video.VideoCoverServiceImpl$getVideoCoverByCallback$delegateCallback$1
            r2.<init>()
            com.ss.android.ugc.aweme.services.IInternalAVService r0 = com.ss.android.ugc.aweme.out.AVServiceImpl.LIZIZ()
            com.ss.android.ugc.aweme.services.filter.IFilterService r1 = r0.getFilterService()
            int r0 = r7.LJJJJJL()
            com.ss.android.ugc.aweme.filter.FilterBean r0 = r1.getFilter(r0)
            r0.getFilterFilePath()
            r7.LJJJJLI()
            float r1 = r7.LJJIIJ()
            r0 = 1000(0x3e8, float:1.401E-42)
            float r0 = (float) r0
            float r1 = r1 * r0
            int r1 = (int) r1
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJIIIZ(r7)
            X.C751490TTc.LIZ(r1, r3, r0, r4, r2)
            return
        L92:
            r3 = 0
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.video.VideoCoverServiceImpl.getVideoCoverByCallback(com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.services.effect.IEffectService$OnVideoCoverCallback):void");
    }
}
