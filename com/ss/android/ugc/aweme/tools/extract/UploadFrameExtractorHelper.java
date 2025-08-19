package com.ss.android.ugc.aweme.tools.extract;

import X.C0TRN;
import X.C0TRO;
import X.C0TRS;
import X.C0TU4;
import X.C676810QZw;
import X.C732750Shy;
import android.app.Application;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.model.PublishSlidesModel;
import com.ss.android.ugc.aweme.shortvideo.model.SlidesClipInfo;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadFrameExtractorHelper {
    public static int LIZ = -1;

    /* JADX WARN: Removed duplicated region for block: B:114:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c3  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0TU4 LIZ(final android.app.Application r31, final java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 2272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper.LIZ(android.app.Application, java.lang.Object):X.0TU4");
    }

    @JvmStatic
    public static final boolean LJII(Object source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof VideoPublishEditModel) {
            if (!C732750Shy.LIZ()) {
                return false;
            }
            return ((VideoPublishEditModel) source).shouldUploadOriginalSound();
        }
        if (!(source instanceof CreationData) || !C732750Shy.LIZ()) {
            return false;
        }
        return CreationReviewerExtKt.o0((CreationData) source);
    }

    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIIIZZ(java.lang.Object r5) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper.LJIIIIZZ(java.lang.Object):boolean");
    }

    @JvmStatic
    public static final String LIZIZ(CreationData creationData, VideoCreation videoCreation) {
        List<PublishImageModel> list;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (videoCreation == null || (list = videoCreation.imageGroupModel) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (PublishImageModel publishImageModel : list) {
            arrayList.add(new C0TRN(publishImageModel.getUuid(), publishImageModel.getVideoId(), publishImageModel.getUri(), publishImageModel.isImageCoverItem()));
        }
        return LIZJ(creationData, new C0TRO(arrayList, creationData.getEditContextModel().getOrigin()));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[PHI: r3 r5
      0x0026: PHI (r3v2 boolean) = (r3v1 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:20:0x0070, B:8:0x0022, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r5v3 boolean) = (r5v2 boolean), (r5v5 boolean), (r5v5 boolean) binds: [B:20:0x0070, B:8:0x0022, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[ADDED_TO_REGION] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJ(android.app.Application r6, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r7) {
        /*
            java.lang.String r0 = "application"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r5 = LJIIIIZZ(r7)
            boolean r4 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.o0(r7)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLLLZ(r7)
            if (r0 != 0) goto L67
            r3 = 0
        L19:
            if (r5 == 0) goto L6e
            if (r4 == 0) goto L22
        L1d:
            java.lang.String r0 = "av_extra_audio_frame_qps"
            com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper.LJIIJJI(r7, r0)
        L22:
            if (r5 != 0) goto L26
            if (r3 == 0) goto L2b
        L26:
            java.lang.String r0 = "av_extra_video_frame_qps"
            com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper.LJIIJJI(r7, r0)
        L2b:
            java.util.List r2 = LJI(r6, r7)
            com.ss.android.ugc.aweme.tools.extract.checker.frame.UploadMonitorInfo r1 = new com.ss.android.ugc.aweme.tools.extract.checker.frame.UploadMonitorInfo
            r1.<init>()
            r1.setCheckVideoFrame(r5)
            r1.setCheckAudioFrame(r4)
            r1.setCheckImageFrame(r3)
            java.lang.String r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIL(r7)
            r1.setContentType(r0)
            int r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIJIL(r7)
            r1.setAwemeType(r0)
            int r0 = com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper.LIZ
            r1.setVideoType(r0)
            if (r2 == 0) goto L55
            r1.setPhotoDurationList(r2)
        L55:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r7.getEditContextModel()
            int r0 = r0.getOriginal()
            r1.setVideoOrigin(r0)
            com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper.LIZ = r1
            java.lang.String r0 = r1.toJSONString()
            return r0
        L67:
            boolean r3 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.n0(r7)
            if (r3 == 0) goto L19
            r5 = 0
        L6e:
            if (r4 != 0) goto L1d
            if (r3 != 0) goto L26
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper.LJ(android.app.Application, com.ss.android.ugc.aweme.shortvideo.infini.CreationData):java.lang.String");
    }

    @JvmStatic
    public static final String LJFF(CreationData creationData, VideoCreation videoCreation) {
        PublishSlidesModel publishSlidesModel;
        List<SlidesClipInfo> clips;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (videoCreation == null || (publishSlidesModel = videoCreation.slidesModel) == null || (clips = publishSlidesModel.getClips()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(clips, 10));
        for (SlidesClipInfo slidesClipInfo : clips) {
            arrayList.add(new C0TRN(slidesClipInfo.getUuid(), slidesClipInfo.getVideoId(), slidesClipInfo.getImageUri(), null));
        }
        return LIZJ(creationData, new C0TRO(arrayList, 0));
    }

    public static List LJI(Application application, Object obj) {
        List<C0TRS> listLIZIZ;
        C0TU4 c0tu4LIZ = LIZ(application, obj);
        if (c0tu4LIZ != null) {
            listLIZIZ = c0tu4LIZ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        if (!LJIIIIZZ(obj) || C676810QZw.LIZ(listLIZIZ) || listLIZIZ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C0TRS c0trs : listLIZIZ) {
            if (c0trs != null) {
                if (!FileUtils.LIZJ(c0trs.LIZ)) {
                    return null;
                }
                String str = c0trs.LIZ;
                if (str != null && FileAdapterUtils.LJIJ(str, true)) {
                    arrayList.add(Integer.valueOf((int) c0trs.LIZIZ));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0067 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r9, X.C0TRO r10) {
        /*
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List<X.0TRN> r0 = r10.LIZ
            java.util.Iterator r8 = r0.iterator()
        Lb:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r7 = r8.next()
            X.0TRN r7 = (X.C0TRN) r7
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r9.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r3 = r0.iterator()
        L23:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            java.lang.String r1 = r0.getUuid()
            java.lang.String r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L23
        L3c:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            if (r2 == 0) goto Lb
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJJL(r2)
            r6 = 0
            if (r0 != 0) goto L87
            java.lang.Boolean r1 = r7.LIZLLL
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L87
            r4 = 0
        L52:
            r3 = 0
            if (r4 != 0) goto L5c
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLJ(r2)
            if (r0 == 0) goto L5c
            r6 = 1
        L5c:
            boolean r2 = X.C732740Shx.LJFF(r9, r2)
            if (r6 != 0) goto L67
            if (r2 != 0) goto L69
            if (r3 != 0) goto L72
            goto Lb
        L67:
            if (r2 == 0) goto L6e
        L69:
            java.lang.String r0 = "av_extra_audio_frame_qps"
            com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper.LJIIJJI(r9, r0)
        L6e:
            if (r6 != 0) goto L72
            if (r3 == 0) goto L77
        L72:
            java.lang.String r0 = "av_extra_video_frame_qps"
            com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper.LJIIJJI(r9, r0)
        L77:
            com.ss.android.ugc.aweme.shortvideo.infini.safe.SlidesCheckItem r1 = new com.ss.android.ugc.aweme.shortvideo.infini.safe.SlidesCheckItem
            if (r4 == 0) goto L84
            java.lang.String r0 = r7.LIZJ
        L7d:
            r1.<init>(r0, r6, r3, r2)
            r5.add(r1)
            goto Lb
        L84:
            java.lang.String r0 = r7.LIZIZ
            goto L7d
        L87:
            r4 = 1
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLJ(r2)
            if (r0 == 0) goto L52
            r3 = 1
            goto L5c
        L90:
            r2 = 0
            goto L3c
        L92:
            com.ss.android.ugc.aweme.tools.extract.checker.frame.UploadMonitorInfo r2 = new com.ss.android.ugc.aweme.tools.extract.checker.frame.UploadMonitorInfo
            r2.<init>()
            com.google.gson.Gson r0 = X.C2317371Fga.LIZIZ
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r5)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.setSlideCheckString(r1)
            java.lang.String r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIL(r9)
            r2.setContentType(r0)
            int r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIJIL(r9)
            r2.setAwemeType(r0)
            r0 = 17
            r2.setVideoType(r0)
            int r0 = r10.LIZIZ
            r2.setVideoOrigin(r0)
            com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper.LIZ = r2
            java.lang.String r0 = r2.toJSONString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper.LIZJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0TRO):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037 A[PHI: r5
      0x0037: PHI (r5v6 boolean) = (r5v1 boolean), (r5v1 boolean), (r5v7 boolean) binds: [B:18:0x0033, B:19:0x0035, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZLLL(android.app.Application r9, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r10) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper.LIZLLL(android.app.Application, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):java.lang.String");
    }
}
