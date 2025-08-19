package com.ss.android.ugc.aweme.photo.jump;

import X.C0R8G;
import X.C0R9E;
import X.C0RJY;
import X.C0T5T;
import X.C422670Gb0;
import X.C701690RXo;
import X.C702620RaT;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.music.Music;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS49S0301000_37;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InfiniComposerShootPhotoBuilder {
    public final Activity LIZ;
    public final LifecycleOwner LIZIZ;
    public final InfiniComposer LIZJ;
    public final CompositeDisposable LIZLLL;

    public final void LIZJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Iterator<T> it = this.LIZJ.getPacks().iterator();
        while (it.hasNext()) {
            ((PackComposer) it.next()).filter(new ALambdaS896S0100000_12(shortVideoContext, 673));
        }
    }

    public final void LJII(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Iterator<T> it = this.LIZJ.getPacks().iterator();
        while (it.hasNext()) {
            ((PackComposer) it.next()).stickers(new ALambdaS900S0100000_16(shortVideoContext, 316));
        }
    }

    public InfiniComposerShootPhotoBuilder(long j, Activity activity, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        InfiniComposer infiniComposer = new InfiniComposer();
        this.LIZJ = infiniComposer;
        this.LIZLLL = new CompositeDisposable();
        infiniComposer.setFirstFrameStartTime(j);
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_build_data");
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Rbj
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LIZLLL.dispose();
            }
        });
    }

    public static void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
        Serializable serializableExtra;
        MusicModel musicModel;
        EditorComposer infiniEditor;
        Music music;
        String musicId = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("music_model");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof MusicModel) {
            musicModel = (MusicModel) serializableExtra;
        } else {
            musicModel = null;
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (musicModel != null && aVMusic != null) {
            infiniComposer.audio(new ALambdaS239S0300000_16(aVMusic, shortVideoContext, musicModel, 60));
            return;
        }
        Creation creation = shortVideoContext.U6;
        if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (music = infiniEditor.getMusic()) != null) {
            musicId = music.getMusicId();
        }
        if (StringExtKt.isNotNullOrEmpty(musicId)) {
            infiniComposer.audio(new ALambdaS141S1100000_16(musicId, shortVideoContext, 16));
        } else {
            infiniComposer.audio(new ALambdaS900S0100000_16(shortVideoContext, 314));
        }
    }

    public final void LJI(C0R8G photoResult, Intent intent, ShortVideoContext shortVideoContext) {
        EditPreviewInfo editPreviewInfo;
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        Intrinsics.checkNotNullParameter(photoResult, "photoResult");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        System.currentTimeMillis();
        VideoFileInfo videoFileInfo = null;
        if (intent != null && (editPreviewInfo = (EditPreviewInfo) intent.getParcelableExtra("extra_edit_preview_info")) != null && (videoList = editPreviewInfo.getVideoList()) != null && (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) != null) {
            videoFileInfo = editVideoSegment.getVideoFileInfo();
        }
        InfiniComposer infiniComposer = this.LIZJ;
        infiniComposer.pack(new ALambdaS489S0200000_16(photoResult, videoFileInfo, 96));
        infiniComposer.setEnterFrom("take_photo");
        System.currentTimeMillis();
        C0T5T.LJ(new ALambdaS541S0200000_16(shortVideoContext, this, 39));
    }

    public final void LJFF(List recordList, Intent intent, ShortVideoContext shortVideoContext, C0RJY shootPhotoParams) {
        VideoFileInfo videoFileInfo;
        BizDataCompat bizDataCompat;
        Boolean boolIsImageTemplateSticker;
        EditPreviewInfo editPreviewInfo;
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(shootPhotoParams, "shootPhotoParams");
        System.currentTimeMillis();
        BizData bizData = null;
        if (intent != null && (editPreviewInfo = (EditPreviewInfo) intent.getParcelableExtra("extra_edit_preview_info")) != null && (videoList = editPreviewInfo.getVideoList()) != null && (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) != null) {
            videoFileInfo = editVideoSegment.getVideoFileInfo();
        } else {
            videoFileInfo = null;
        }
        Creation creation = shortVideoContext.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (boolIsImageTemplateSticker = bizDataCompat.isImageTemplateSticker()) != null) {
            boolIsImageTemplateSticker.booleanValue();
        }
        InfiniComposer infiniComposer = this.LIZJ;
        Iterator it = recordList.iterator();
        while (it.hasNext()) {
            infiniComposer.pack(new ALambdaS94S0400000_16((C0R9E) it.next(), shootPhotoParams, videoFileInfo, shortVideoContext, 6));
        }
        infiniComposer.setEnterFrom("take_photo");
        System.currentTimeMillis();
        C0T5T.LJ(new ALambdaS541S0200000_16(shortVideoContext, this, 38));
    }

    public final void LIZLLL(final C0R9E photoResult, Intent intent, final ShortVideoContext shortVideoContext, final C0RJY shootPhotoParams) {
        final VideoFileInfo videoFileInfo;
        final boolean z;
        long duration;
        long value;
        Triple triple;
        final boolean z2;
        EditPreviewInfo editPreviewInfo;
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        Intrinsics.checkNotNullParameter(photoResult, "photoResult");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(shootPhotoParams, "shootPhotoParams");
        System.currentTimeMillis();
        String unzipPath = null;
        if (intent != null && (editPreviewInfo = (EditPreviewInfo) intent.getParcelableExtra("extra_edit_preview_info")) != null && (videoList = editPreviewInfo.getVideoList()) != null && (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) != null) {
            videoFileInfo = editVideoSegment.getVideoFileInfo();
        } else {
            videoFileInfo = null;
        }
        final LivePhotoModel livePhotoModelLJIIJJI = shortVideoContext.LJIIJJI();
        Intrinsics.checkNotNullExpressionValue(livePhotoModelLJIIJJI, "getLivePhotoModel(...)");
        if (livePhotoModelLJIIJJI.isOpen() && !TextUtils.isEmpty(livePhotoModelLJIIJJI.getVideoPath()) && new File(livePhotoModelLJIIJJI.getVideoPath()).exists()) {
            z = true;
        } else {
            z = false;
        }
        if (videoFileInfo != null) {
            duration = videoFileInfo.getDuration();
        } else {
            duration = 0;
        }
        long value2 = LivePhotoEditExperiments.getValue();
        if (duration > 0) {
            value = duration / 3;
        } else {
            value = LivePhotoEditExperiments.getValue();
        }
        long jMin = Math.min(value2, value);
        if (videoFileInfo != null) {
            Long lValueOf = Long.valueOf(jMin);
            Boolean bool = Boolean.TRUE;
            Effect effect = livePhotoModelLJIIJJI.getEffect();
            if (effect != null) {
                unzipPath = effect.getUnzipPath();
            }
            triple = new Triple(lValueOf, bool, unzipPath);
        } else {
            triple = null;
        }
        if (!z) {
            livePhotoModelLJIIJJI.setOpen(false);
        }
        InfiniComposer infiniComposer = new InfiniComposer();
        LIZ(intent, infiniComposer, shortVideoContext);
        final int iLIZ = C702620RaT.LIZ(intent, infiniComposer, shortVideoContext);
        if (iLIZ == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        InfiniComposer infiniComposer2 = this.LIZJ;
        final Triple triple2 = triple;
        infiniComposer2.pack(new Function1<PackComposer, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder$buildLivePhotoMedias$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PackComposer packComposer) {
                PackComposer pack = packComposer;
                Intrinsics.checkNotNullParameter(pack, "$this$pack");
                pack.syntheticData(new ALambdaS900S0100000_16(shortVideoContext, 315));
                C0R9E c0r9e = photoResult;
                VideoFileInfo videoFileInfo2 = videoFileInfo;
                boolean z3 = z;
                ClipComposer clipComposer = new ClipComposer();
                clipComposer.setFrom(InfiniResourceFrom.SHOOT);
                C0R8G c0r8g = c0r9e.LIZ;
                if (c0r8g != null) {
                    clipComposer.setFileUri(c0r8g.LIZJ);
                    clipComposer.setFileUrl(c0r8g.LIZJ);
                    clipComposer.setOriginWidth(c0r8g.LIZ);
                    clipComposer.setOriginHeight(c0r8g.LIZIZ);
                }
                clipComposer.setOriginOrientation(0);
                clipComposer.setOriginRotation(0);
                clipComposer.setFastImport(false);
                clipComposer.setNeedTranscode(false);
                clipComposer.setType(InfiniResourceMode.IMAGE);
                clipComposer.setDuration(AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration());
                if (videoFileInfo2 != null) {
                    if (z3) {
                        clipComposer.setStartTime(0);
                        clipComposer.setEndTime(clipComposer.getDuration());
                        clipComposer.setStartTimeInTrack((int) videoFileInfo2.getDuration());
                        clipComposer.setEndTimeInTrack(((int) videoFileInfo2.getDuration()) + clipComposer.getDuration());
                    }
                    clipComposer.setOriginFps(videoFileInfo2.getFps());
                    clipComposer.setOriginBitrate(videoFileInfo2.getBitrate());
                    clipComposer.setOriginCodeId(videoFileInfo2.getCodecType());
                }
                clipComposer.setLivePhoto(true);
                ClipComposer clipComposerLJ = InfiniComposerShootPhotoBuilder.LJ(z, livePhotoModelLJIIJJI, shootPhotoParams, videoFileInfo, triple2, shortVideoContext);
                if (z2) {
                    Boolean bool2 = Boolean.TRUE;
                    clipComposerLJ.setEnable(bool2);
                    clipComposerLJ.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
                    clipComposerLJ.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
                    clipComposerLJ.setEndTransition(null);
                    pack.addClip(clipComposerLJ);
                    clipComposer.setStartTimeInTrack(clipComposerLJ.getStartTimeInTrack());
                    clipComposer.setEndTimeInTrack(clipComposer.getStartTimeInTrack() + clipComposer.getDuration());
                    clipComposer.setEnable(bool2);
                    clipComposer.setEndTransition(null);
                    pack.addClip(clipComposer);
                    ClipComposer clipComposerLJ2 = InfiniComposerShootPhotoBuilder.LJ(z, livePhotoModelLJIIJJI, shootPhotoParams, videoFileInfo, triple2, shortVideoContext);
                    clipComposerLJ2.setStartTimeInTrack(clipComposer.getEndTimeInTrack());
                    clipComposerLJ2.setEndTimeInTrack(clipComposerLJ2.getStartTimeInTrack() + clipComposerLJ2.getDuration());
                    clipComposerLJ2.setEnable(Boolean.FALSE);
                    clipComposerLJ2.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
                    clipComposerLJ2.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
                    clipComposerLJ2.setEndTransition(null);
                    pack.addClip(clipComposerLJ2);
                } else {
                    pack.addClip(clipComposerLJ);
                    pack.addClip(clipComposer);
                }
                if ((RecordLivePhotoOptimize.LIZ() || z2) && z) {
                    pack.setType(InfiniPackMode.SINGLE_VIDEO);
                    pack.livePhoto(new ALambdaS49S0301000_37(clipComposerLJ, livePhotoModelLJIIJJI, clipComposer, iLIZ, 4));
                } else {
                    pack.setType(InfiniPackMode.SINGLE_IMAGE);
                }
                return Unit.INSTANCE;
            }
        });
        infiniComposer2.setEnterFrom("take_photo");
        System.currentTimeMillis();
        C0T5T.LJ(new ALambdaS543S0200000_18(shortVideoContext, this, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(android.content.Intent r16, com.ss.android.ugc.aweme.services.composer.common.Creation r17, java.lang.String r18, com.ss.ugc.aweme.creation.DataConfig r19, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder> r20) {
        /*
            r15 = this;
            r4 = r20
            r8 = r16
            r2 = r17
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder$buildComposerModel$1
            if (r0 == 0) goto Lcf
            r14 = r4
            com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder$buildComposerModel$1 r14 = (com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder$buildComposerModel$1) r14
            int r3 = r14.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto Lcf
            int r3 = r3 - r1
            r14.label = r3
        L18:
            java.lang.Object r5 = r14.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r4 = 1
            if (r0 == 0) goto L3e
            if (r0 != r4) goto Ld6
            java.lang.Object r2 = r14.L$2
            com.ss.android.ugc.aweme.services.composer.common.Creation r2 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r2
            java.lang.Object r8 = r14.L$1
            android.content.Intent r8 = (android.content.Intent) r8
            java.lang.Object r1 = r14.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L32:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0KOt r0 = r0.LJJIIJZLJL()
            r0.LIZJ(r8, r2)
            return r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r5)
            if (r2 == 0) goto Lde
            com.ss.ugc.aweme.EditorComposer r10 = r2.getInfiniEditor()
            if (r10 == 0) goto Lde
            java.util.List r0 = r10.getInstances()
            java.util.Iterator r7 = r0.iterator()
        L51:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r7.next()
            com.ss.ugc.aweme.EditorInstance r0 = (com.ss.ugc.aweme.EditorInstance) r0
            com.ss.ugc.aweme.sticker.StickersConfig r0 = r0.getStickerConfig()
            if (r0 == 0) goto L51
            java.util.List r0 = r0.getInfoSticker()
            if (r0 == 0) goto L51
            java.util.Iterator r6 = r0.iterator()
        L6d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r5 = r6.next()
            com.ss.ugc.aweme.sticker.InfoStickerConfig r5 = (com.ss.ugc.aweme.sticker.InfoStickerConfig) r5
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat
            r1 = 0
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat r5 = (com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat) r5
            if (r5 == 0) goto L86
            java.lang.String r1 = r5.getEffectIdentifer()
        L86:
            com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompatPoll r0 = com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompatPoll.INSTANCE
            java.util.Map r0 = r0.getCompatEffectMap()
            java.lang.Object r1 = r0.get(r1)
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L6d
            if (r5 == 0) goto L6d
            java.lang.Object r0 = r1.getFirst()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            r5.setEffect(r0)
            java.lang.Object r0 = r1.getSecond()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            r5.setAnimEffect(r0)
            goto L6d
        La9:
            r5 = r1
            goto L86
        Lab:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0KOt r6 = r0.LJJIIJZLJL()
            android.app.Activity r7 = r15.LIZ
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r9 = r15.LIZJ
            io.reactivex.disposables.CompositeDisposable r12 = r15.LIZLLL
            r14.L$0 = r15
            r14.L$1 = r8
            r14.L$2 = r2
            r14.label = r4
            r11 = r19
            r13 = r18
            java.lang.Object r0 = r6.LJ(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r0 != r3) goto Lcc
            return r3
        Lcc:
            r1 = r15
            goto L32
        Lcf:
            com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder$buildComposerModel$1 r14 = new com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder$buildComposerModel$1
            r14.<init>(r15, r4)
            goto L18
        Ld6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lde:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.services.composer.common.Creation, java.lang.String, com.ss.ugc.aweme.creation.DataConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ClipComposer LJ(boolean z, LivePhotoModel livePhotoModel, C0RJY c0rjy, VideoFileInfo videoFileInfo, Triple<Long, Boolean, String> triple, ShortVideoContext shortVideoContext) {
        String shootWay;
        float fFloatValue;
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        FeatureEditor feature;
        Float livePhotoInitVolume;
        BizData bizData;
        ClipComposer clipComposer = new ClipComposer();
        if (z) {
            clipComposer.setFrom(InfiniResourceFrom.SHOOT);
            clipComposer.setType(InfiniResourceMode.VIDEO);
            clipComposer.setFileUri(livePhotoModel.getVideoPath());
            clipComposer.setFileUrl(livePhotoModel.getVideoPath());
            clipComposer.setRecordMp4(livePhotoModel.isRecordMp4());
            clipComposer.setOriginWidth(livePhotoModel.getVideoWidth());
            clipComposer.setOriginHeight(livePhotoModel.getVideoHeight());
            clipComposer.setRatio(c0rjy.LIZ());
            if (videoFileInfo != null) {
                clipComposer.setDuration((int) videoFileInfo.getDuration());
                clipComposer.setStartTime(0);
                clipComposer.setEndTime((int) videoFileInfo.getDuration());
                clipComposer.setStartTimeInTrack(0);
                clipComposer.setEndTimeInTrack((int) videoFileInfo.getDuration());
                if (videoFileInfo.getFps() > 0) {
                    clipComposer.setOriginFps(videoFileInfo.getFps());
                }
                clipComposer.setOriginBitrate(videoFileInfo.getBitrate());
                clipComposer.setOriginCodeId(videoFileInfo.getCodecType());
            }
            clipComposer.setEndTransition(triple);
            clipComposer.setLivePhoto(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livephoto/shootWay, ");
            Creation creation = shortVideoContext.U6;
            if (creation != null && (bizData = creation.getBizData()) != null) {
                shootWay = bizData.getShootWay();
            } else {
                shootWay = null;
            }
            sb.append(shootWay);
            IMLog.i(StringBuilderCache.release(sb));
            Creation creation2 = shortVideoContext.U6;
            if (creation2 != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (livePhotoInitVolume = feature.getLivePhotoInitVolume()) != null) {
                fFloatValue = livePhotoInitVolume.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            clipComposer.setInitVolume(fFloatValue);
        }
        return clipComposer;
    }
}
