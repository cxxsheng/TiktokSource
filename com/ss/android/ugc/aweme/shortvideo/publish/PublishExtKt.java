package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C1GAI;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C748300TGv;
import X.C748360THb;
import X.C756580TfJ;
import X.C756630TfO;
import X.InterfaceC427000Ghz;
import X.InterfaceC746200T8t;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.publish.UtilFunsKt;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class PublishExtKt {
    public static final InterfaceC746200T8t LIZ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
            return new InterfaceC746200T8t(videoPublishEditModel) { // from class: X.0TGw
                public final VideoPublishEditModel LIZ;
                public final Bundle LIZIZ;

                @Override // X.InterfaceC746200T8t
                public final Bundle build() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC746200T8t
                public final InterfaceC746200T8t LIZ(Parcelable parcelable) {
                    this.LIZIZ.putParcelable("extra_recommend_hash_tags_data", parcelable);
                    return this;
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel, "editModel");
                    this.LIZ = videoPublishEditModel;
                    this.LIZIZ = new Bundle();
                }

                @Override // X.InterfaceC746200T8t
                public final InterfaceC746200T8t LIZIZ(String key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    this.LIZIZ.putBoolean(key, z);
                    return this;
                }

                @Override // X.InterfaceC746200T8t
                public final InterfaceC746200T8t LIZLLL(MicroAppModel microAppModel, int i, AVMusic aVMusic, int i2, EditGameModel editGameModel) {
                    Intrinsics.checkNotNullParameter(editGameModel, "editGameModel");
                    this.LIZIZ.putSerializable("micro_app_info", microAppModel);
                    this.LIZIZ.putInt("activity_task_id", i);
                    if (aVMusic != null && Long.valueOf(aVMusic.id) != null) {
                        long j = aVMusic.id;
                        if (j != 0) {
                            this.LIZIZ.putString("miniapp_share_douyin_bgm_music", String.valueOf(j));
                        }
                    }
                    this.LIZIZ.putInt("miniapp_share_douyin_bgm_status_code", i2);
                    this.LIZIZ.putSerializable("extra_edit_game_model", editGameModel);
                    return this;
                }

                @Override // X.InterfaceC746200T8t
                public final InterfaceC746200T8t LIZJ(boolean z, int i, boolean z2, boolean z3, boolean z4) {
                    boolean z5;
                    boolean z6 = false;
                    this.LIZIZ.putInt("video_type", 0);
                    this.LIZIZ.putSerializable("extra_video_publish_args", this.LIZ);
                    this.LIZIZ.putString("shoot_way", this.LIZ.getEditReportModel().getShootWay());
                    this.LIZIZ.putInt("extra_stick_point_type", i);
                    this.LIZIZ.putString("extra_sticker_id", this.LIZ.getStickers());
                    this.LIZIZ.putParcelable("extra_social_data", this.LIZ.getSocialData());
                    this.LIZIZ.putBoolean("enter_record_from_other_platform", z);
                    this.LIZIZ.putBoolean("extra_enter_from_live", z2);
                    Bundle bundle = this.LIZIZ;
                    if (z2 && this.LIZ.publishFromLiveHighLight()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bundle.putBoolean(EnterInfiniBlockUtil.LIVE_HIGHLIGHT, z5);
                    this.LIZIZ.putBoolean("live_duet", this.LIZ.publishLiveDuet());
                    this.LIZIZ.putInt("publish_private_state", this.LIZ.isPrivate());
                    this.LIZIZ.putBoolean("publish_is_story", this.LIZ.getPublishModel().isFromShortCutPublish());
                    Bundle bundle2 = this.LIZIZ;
                    C2268221DjV.LIZ().LIZLLL().LIZLLL();
                    bundle2.putInt("publish_story_ttl", 0);
                    this.LIZIZ.putBoolean("parallel_synthesize_upload", true);
                    this.LIZIZ.putBoolean("silent_publish", z3);
                    Bundle bundle3 = this.LIZIZ;
                    if (this.LIZ.publishInCommentPanel() && !this.LIZ.fromDraft()) {
                        z6 = true;
                    }
                    bundle3.putBoolean("publish_in_comment_panel", z6);
                    this.LIZIZ.putBoolean("image_album_story", z4);
                    this.LIZIZ.putString("text", this.LIZ.getPublishModel().getText());
                    this.LIZIZ.putInt("aweme_type", VideoPublishEditModelExtKt.LJIIZILJ(this.LIZ));
                    return this;
                }
            };
        }
        if (baseShortVideoContext instanceof CreationData) {
            return new C748300TGv((CreationData) baseShortVideoContext);
        }
        throw new UnsupportedOperationException();
    }

    public static final boolean LJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        C2268221DjV.LIZ().LJJIIZ();
        AwemeDraft awemeDraftLJIJI = DraftServiceOld.LIZ.LJIJI(videoPublishEditModel.getDraftPrimaryKey());
        if (awemeDraftLJIJI != null && awemeDraftLJIJI.LJLJLLL() == 51) {
            return true;
        }
        return false;
    }

    public static final void LJI(final String draftKey) {
        Intrinsics.checkNotNullParameter(draftKey, "draftKey");
        C2317371Fga.LJJIII.LJJIIZ();
        final DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        if (!C416000GCt.LIZ()) {
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GEd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AwemeDraft awemeDraftQueryDraft = draftServiceOld.queryDraft(draftKey);
                    if (awemeDraftQueryDraft != null) {
                        int iLJLJLLL = awemeDraftQueryDraft.LJLJLLL();
                        boolean z = !Publish.LIZ.contains(Integer.valueOf(iLJLJLLL));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[showDraftAfterCancel]: prevPublishStage: ");
                        sb.append(iLJLJLLL);
                        sb.append(" isVisibleDraft: ");
                        sb.append(z);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        if (!z) {
                            if (!PublishExtKt.LJII(awemeDraftQueryDraft, DraftSaveFrom.PUBLISH_CANCEL, draftServiceOld)) {
                                return;
                            }
                        }
                        InterfaceC427000Ghz interfaceC427000Ghz = draftServiceOld;
                        C0GYL c0gyl = DraftSaveFrom.Companion;
                        PublishExtKt.LJFF(awemeDraftQueryDraft, interfaceC427000Ghz);
                    }
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PublishExtKt$showDraftAfterCancel$1(draftKey, draftServiceOld, null), 2, null);
        }
    }

    public static final void LJIIIIZZ(final String draftKey) {
        Intrinsics.checkNotNullParameter(draftKey, "draftKey");
        C2317371Fga.LJJIII.LJJIIZ();
        final DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!C416000GCt.LIZ()) {
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GEc
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r8 = this;
                        X.0Ghz r1 = r1
                        java.lang.String r0 = r2
                        com.ss.android.ugc.aweme.draft.model.AwemeDraft r5 = r1.queryDraft(r0)
                        if (r5 == 0) goto L73
                        int r6 = r5.LJLJLLL()
                        X.0TNy r0 = r5.LJJJJI()
                        r4 = 0
                        if (r0 == 0) goto Ld2
                        boolean r3 = r0.LJJLIIIIJ()
                    L19:
                        java.util.List<java.lang.Integer> r1 = com.ss.android.ugc.aweme.photo.publish.Publish.LIZ
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                        boolean r0 = r1.contains(r0)
                        r2 = 1
                        r7 = r0 ^ 1
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "[showOrHideDraftWhenError]: from draft: "
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = " prevPublishStage : "
                        r1.append(r0)
                        r1.append(r6)
                        java.lang.String r0 = " isVisibleDraft: "
                        r1.append(r0)
                        r1.append(r7)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
                        if (r3 == 0) goto L81
                        if (r7 == 0) goto L74
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r3
                        r0.element = r2
                    L51:
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        java.lang.String r0 = "{showOrHideDraftWhenError]: showDraft: "
                        r1.<init>(r0)
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r3
                        boolean r0 = r0.element
                        r1.append(r0)
                        java.lang.String r0 = r1.toString()
                        com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZIZ(r0)
                        kotlin.jvm.internal.Ref$BooleanRef r0 = r3
                        boolean r0 = r0.element
                        if (r0 == 0) goto L73
                        X.0Ghz r1 = r1
                        X.0GYL r0 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.Companion
                        com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt.LJFF(r5, r1)
                    L73:
                        return
                    L74:
                        kotlin.jvm.internal.Ref$BooleanRef r2 = r3
                        X.0Ghz r1 = r1
                        com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r0 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH_ERROR
                        boolean r0 = com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt.LJII(r5, r0, r1)
                        r2.element = r0
                        goto L51
                    L81:
                        r0 = 6
                        kotlin.Pair r6 = com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJFF(r0, r5)
                        java.lang.Object r0 = r6.getFirst()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r0 = r0.intValue()
                        if (r0 != 0) goto La4
                        kotlin.jvm.internal.Ref$BooleanRef r2 = r3
                        if (r7 != 0) goto La0
                        X.0Ghz r1 = r1
                        com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r0 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH_ERROR
                        boolean r0 = com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt.LJII(r5, r0, r1)
                        if (r0 == 0) goto La1
                    La0:
                        r4 = 1
                    La1:
                        r2.element = r4
                        goto L51
                    La4:
                        kotlin.jvm.internal.Ref$BooleanRef r3 = r3
                        if (r7 == 0) goto Lcf
                        X.0Ghz r2 = r1
                        com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$hideDraftSuccess$1 r1 = new com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt$hideDraftSuccess$1
                        r1.<init>()
                        java.lang.String r0 = "update_invalid_draft"
                        com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
                        r0 = 56
                        r5.LLLLLLZ(r0)
                        com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH_ERROR
                        int r0 = r1.getUniqueCode()
                        r5.LLLII(r0)
                        int r1 = r1.getUniqueCode()
                        com.ss.android.ugc.aweme.draft.base.DraftVisibility r0 = com.ss.android.ugc.aweme.draft.base.DraftVisibility.INVISIBLE
                        boolean r0 = r2.LJ(r1, r0, r5)
                        if (r0 != 0) goto Lcf
                        r4 = 1
                    Lcf:
                        r3.element = r4
                        goto L51
                    Ld2:
                        r3 = 0
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC416350GEc.run():void");
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C756580TfJ.LIZIZ, null, new PublishExtKt$showOrHideDraftWhenError$1(draftKey, booleanRef, draftServiceOld, null), 2, null);
        }
    }

    public static final boolean LIZJ(VideoPublishEditModel videoPublishEditModel, boolean z) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        boolean zPublishLiveDuet = videoPublishEditModel.publishLiveDuet();
        if (zPublishLiveDuet && z) {
            DraftMonitorLog.LIZIZ("forbid save draft");
        }
        return zPublishLiveDuet;
    }

    public static final void LJFF(AwemeDraft awemeDraft, InterfaceC427000Ghz interfaceC427000Ghz) {
        interfaceC427000Ghz.getDataWatcher().notifyDraftUpdate(awemeDraft);
        if ("hotsoon_history_draft".equals(awemeDraft.LJLZ())) {
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZJ(awemeDraft.LJJIII());
        }
    }

    public static final void LJIIIZ(AwemeDraft draft, VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(draft, "draft");
        C2268221DjV.LIZ().LJJIIZ();
        AwemeDraft awemeDraftLJIJI = DraftServiceOld.LIZ.LJIJI(videoPublishEditModel.getDraftPrimaryKey());
        if (awemeDraftLJIJI == null) {
            draft.LLLLLLZ(51);
        } else {
            draft.LLLLLLZ(awemeDraftLJIJI.LJLJLLL());
        }
    }

    @Deprecated(message = "请使用[EditModelDraftExtKt.toDraft]下的方法")
    public static final AwemeDraft LIZIZ(VideoPublishEditModel videoPublishEditModel, String str) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        C2317371Fga.LJIIL.getClass();
        C748360THb c748360THb = new C748360THb();
        boolean z = true;
        if (videoPublishEditModel.isPrivate() != 1) {
            z = false;
        }
        c748360THb.LIZ(Boolean.valueOf(z));
        AwemeDraft awemeDraftLJIIL = C2268221DjV.LIZ().LJIIZILJ().LJIIL(videoPublishEditModel, "VideoPublishFragment", str);
        awemeDraftLJIIL.LJIIJ(System.currentTimeMillis());
        if (videoPublishEditModel.needPoiData && TextUtils.isEmpty(videoPublishEditModel.poiData)) {
            awemeDraftLJIIL.LLLLZ(C1GAI.LIZLLL(9));
        }
        return awemeDraftLJIIL;
    }

    public static final boolean LJII(AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, InterfaceC427000Ghz interfaceC427000Ghz) {
        awemeDraft.LLLLLLZ(0);
        awemeDraft.LLLII(draftSaveFrom.getUniqueCode());
        return interfaceC427000Ghz.LJ(draftSaveFrom.getUniqueCode(), DraftVisibility.VISIBLE, awemeDraft);
    }

    public static final VideoPublishEditModel LIZLLL(AwemeDraft draft, VideoPublishEditModel oldModel, String scene) {
        Intrinsics.checkNotNullParameter(oldModel, "oldModel");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(scene, "scene");
        String mainBusinessData = oldModel.getMainBusinessData();
        int draftSaveFrom = oldModel.getDraftSaveFrom();
        PublishSafeModel publishSafeModel = oldModel.getPublishSafeModel();
        Intrinsics.checkNotNullExpressionValue(publishSafeModel, "getPublishSafeModel(...)");
        VideoPublishEditModel videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(draft, oldModel, scene);
        videoPublishEditModelLJJJI.setDraftSaveFrom(draftSaveFrom);
        videoPublishEditModelLJJJI.setMainBusinessData(mainBusinessData);
        PublishSafeModel publishSafeModel2 = videoPublishEditModelLJJJI.getPublishSafeModel();
        Intrinsics.checkNotNullExpressionValue(publishSafeModel2, "getPublishSafeModel(...)");
        UtilFunsKt.LIZ(publishSafeModel2, publishSafeModel);
        return videoPublishEditModelLJJJI;
    }
}
