package com.ss.android.ugc.aweme;

import X.AbstractC422060Ga1;
import X.C2268221DjV;
import X.C681840Qi3;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.camera.CameraCallback;
import com.ss.android.ugc.aweme.services.composer.camera.CameraCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallback;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.publish.IntentCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallbackDsl;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallbackDsl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class NoteEnterAlbumActivityAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final Effect LIZIZ;
    public final String LIZJ;
    public final ShortVideoContext LIZLLL;
    public final RecordConfig LJ;
    public final Creation LJFF;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        String enterFrom;
        String shootway;
        Integer activityVideoType;
        String activityMobJsonContent;
        String activityExtraJsonContent;
        String activityFeedJsonContent;
        String effectId;
        EditReportModel editReportModel;
        String shootEnterFrom;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        String shootPreviousPage;
        ShortVideoContext shortVideoContext = this.LIZLLL;
        if (shortVideoContext == null && this.LJ == null && this.LJFF == null) {
            return;
        }
        Creation creation = this.LJFF;
        if (creation != null) {
            LIZIZ(this.LIZ, this.LIZIZ, this.LIZJ, shortVideoContext, creation);
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(51);
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
        RecordConfig recordConfig = this.LJ;
        String shootEnterFrom2 = null;
        if (recordConfig != null && (shootPreviousPage = recordConfig.getShootPreviousPage()) != null) {
            c681840Qi3.LIZ.putString("shoot_previous_page", shootPreviousPage);
        }
        RecordConfig recordConfig2 = this.LJ;
        if (recordConfig2 != null) {
            enterFrom = recordConfig2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c681840Qi3.LIZLLL = enterFrom;
        RecordConfig recordConfig3 = this.LJ;
        if (recordConfig3 != null) {
            shootway = recordConfig3.getShootway();
        } else {
            shootway = null;
        }
        c681840Qi3.LIZJ = shootway;
        c681840Qi3.LJIIJ(true);
        c681840Qi3.LJ(3);
        c681840Qi3.LJIIIIZZ(true);
        c681840Qi3.LJIIIZ(true);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        ShortVideoContext shortVideoContext2 = this.LIZLLL;
        if (shortVideoContext2 != null) {
            activityVideoType = Integer.valueOf(shortVideoContext2.X4);
        } else {
            RecordConfig recordConfig4 = this.LJ;
            if (recordConfig4 != null) {
                activityVideoType = recordConfig4.getActivityVideoType();
            } else {
                activityVideoType = null;
            }
        }
        ShortVideoContext shortVideoContext3 = this.LIZLLL;
        if (shortVideoContext3 == null || (editReportModel4 = shortVideoContext3.getEditReportModel()) == null || (activityMobJsonContent = editReportModel4.getActivityMobJson()) == null) {
            RecordConfig recordConfig5 = this.LJ;
            if (recordConfig5 != null) {
                activityMobJsonContent = recordConfig5.getActivityMobJsonContent();
            } else {
                activityMobJsonContent = null;
            }
        }
        ShortVideoContext shortVideoContext4 = this.LIZLLL;
        if (shortVideoContext4 == null || (editReportModel3 = shortVideoContext4.getEditReportModel()) == null || (activityExtraJsonContent = editReportModel3.getActivityExtraJson()) == null) {
            RecordConfig recordConfig6 = this.LJ;
            if (recordConfig6 != null) {
                activityExtraJsonContent = recordConfig6.getActivityExtraJsonContent();
            } else {
                activityExtraJsonContent = null;
            }
        }
        ShortVideoContext shortVideoContext5 = this.LIZLLL;
        if (shortVideoContext5 == null || (editReportModel2 = shortVideoContext5.getEditReportModel()) == null || (activityFeedJsonContent = editReportModel2.getActivityFeedJson()) == null) {
            RecordConfig recordConfig7 = this.LJ;
            if (recordConfig7 != null) {
                activityFeedJsonContent = recordConfig7.getActivityFeedJsonContent();
            } else {
                activityFeedJsonContent = null;
            }
        }
        if (activityVideoType != null) {
            bundleLIZLLL.putInt("activity_video_type", activityVideoType.intValue());
        }
        bundleLIZLLL.putString("activity_mob_json", activityMobJsonContent);
        bundleLIZLLL.putString("activity_extra_json", activityExtraJsonContent);
        bundleLIZLLL.putString("activity_feed_json", activityFeedJsonContent);
        ShortVideoContext shortVideoContext6 = this.LIZLLL;
        if (shortVideoContext6 != null && (editReportModel = shortVideoContext6.getEditReportModel()) != null && (shootEnterFrom = editReportModel.getShootEnterFrom()) != null) {
            shootEnterFrom2 = shootEnterFrom;
        } else {
            RecordConfig recordConfig8 = this.LJ;
            if (recordConfig8 != null) {
                shootEnterFrom2 = recordConfig8.getShootEnterFrom();
            }
        }
        bundleLIZLLL.putString("shoot_enter_from", shootEnterFrom2);
        Effect effect = this.LIZIZ;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = this.LIZJ;
        }
        Creation creation2 = CreationDslKt.creation(new ALambdaS63S1000000_12(effectId, 3));
        ShortVideoContext shortVideoContext7 = this.LIZLLL;
        if (shortVideoContext7 != null) {
            shortVideoContext7.U6 = creation2;
        }
        bundleLIZLLL.putSerializable("creation", creation2);
        bundleLIZLLL.putParcelable("key_short_video_context", this.LIZLLL);
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(this.LIZ, bundleLIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Object] */
    public static void LIZIZ(Activity activity, Effect effect, String str, ShortVideoContext shortVideoContext, Creation creation) {
        String effectId;
        String creationJsonBeforeMerge;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = str;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = creation;
        if (creation != 0 && (creationJsonBeforeMerge = creation.getCreationJsonBeforeMerge()) != null) {
            try {
                GsonBuilder gsonBuilderNewBuilder = CreativeNetworkFactory.LIZLLL().newBuilder();
                gsonBuilderNewBuilder.registerTypeAdapter(CameraCallback.class, new SafeJsonDeserializer(new CameraCallbackDsl()));
                gsonBuilderNewBuilder.registerTypeAdapter(PublishCallback.class, new SafeJsonDeserializer(new PublishCallbackDsl()));
                gsonBuilderNewBuilder.registerTypeAdapter(AlbumCallback.class, new SafeJsonDeserializer(new AlbumCallbackDsl()));
                gsonBuilderNewBuilder.registerTypeAdapter(EditCallback.class, new SafeJsonDeserializer(new EditCallbackDsl()));
                gsonBuilderNewBuilder.registerTypeAdapter(SilentPublishCallback.class, new SafeJsonDeserializer(new SilentPublishCallbackDsl()));
                gsonBuilderNewBuilder.registerTypeAdapter(IntentCallback.class, new SafeJsonDeserializer(new IntentCallback() { // from class: com.ss.android.ugc.aweme.NoteEnterAlbumActivityAction$toAlbumWithComposer$1$gson$1
                    @Override // com.ss.android.ugc.aweme.services.composer.publish.IntentCallback
                    public Intent defaultIntent() {
                        return IntentCallback.DefaultImpls.defaultIntent(this);
                    }
                }));
                objectRef.element = gsonBuilderNewBuilder.create().fromJson(creationJsonBeforeMerge, Creation.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.NoteEnterAlbumActivityAction", "toAlbumWithComposer", "java/lang/Throwable", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th, "creation_merge_revert_fail");
            }
        }
        Creation creation2 = CreationDslKt.creation(new ALambdaS91S1200000_9(objectRef, (Ref.ObjectRef<Creation>) shortVideoContext, (ShortVideoContext) effectId, (String) 0));
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        AlbumComposer album = creation2.getAlbum();
        Intrinsics.checkNotNull(album);
        IComposerService.DefaultImpls.startAlbum$default(iComposerServiceComposerService, activity, album, creation2.getInfiniEditor(), creation2.getPublish(), creation2.getBizData(), creation2.getDataConfig(), creation2.getFeatureConfig(), creation2.getFlowConfig(), null, 256, null);
    }

    public NoteEnterAlbumActivityAction(Activity context, Effect effect, String str, ShortVideoContext shortVideoContext, RecordConfig recordConfig, Creation creation, int i) {
        str = (i & 4) != 0 ? null : str;
        shortVideoContext = (i & 8) != 0 ? null : shortVideoContext;
        recordConfig = (i & 16) != 0 ? null : recordConfig;
        creation = (i & 32) != 0 ? null : creation;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = effect;
        this.LIZJ = str;
        this.LIZLLL = shortVideoContext;
        this.LJ = recordConfig;
        this.LJFF = creation;
    }
}
