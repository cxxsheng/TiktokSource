package kotlin.jvm.internal;

import X.C1289670jYY;
import X.C2252381Cz3;
import X.C418760GNj;
import X.C418770GNk;
import X.C427770GjE;
import X.C500380Jd3;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.ActivityDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.IMAIGCTransferToAsyncComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEUtils;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes2.dex */
public class ALambdaS33S2100000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(C418760GNj c418760GNj, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c418760GNj;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(AICreationQueueInfoActivity aICreationQueueInfoActivity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = aICreationQueueInfoActivity;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(EffectUGCDownloader effectUGCDownloader, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = effectUGCDownloader;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(InfiniPackMode infiniPackMode, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniPackMode;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(IMAIGCTransferToAsyncComponent iMAIGCTransferToAsyncComponent, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = iMAIGCTransferToAsyncComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(Integer num, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = num;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, TEImageFactory.ImageInfo imageInfo, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = imageInfo;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, InfiniMusicPanelComponent infiniMusicPanelComponent, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = infiniMusicPanelComponent;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, VEUtils.VEVideoFileInfo vEVideoFileInfo, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = vEVideoFileInfo;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, String str2, CoCreateMobParam coCreateMobParam, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = coCreateMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S2100000_9(String str, String str2, String str3, List<String> list) {
        super(1);
        this.$t = list;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S2100000_9(Function3 function3, Function3<? super String, ? super String, ? super String, Unit> function32, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = function3;
        this.s1 = function32;
        this.s0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        ((Function3) aLambdaS33S2100000_9.l2).invoke(aLambdaS33S2100000_9.s1, (String) obj, aLambdaS33S2100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        PublishDraftManager.LIZLLL().erase(aLambdaS33S2100000_9.s0);
        PublishDraftManager.LIZIZ(aLambdaS33S2100000_9.l2, aLambdaS33S2100000_9.s0, aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVDraftService iAVDraftServiceDraftService = execute.draftService();
        String str = aLambdaS33S2100000_9.s0;
        String str2 = aLambdaS33S2100000_9.s1;
        final Function1 function1 = (Function1) aLambdaS33S2100000_9.l2;
        iAVDraftServiceDraftService.deleteImage(str, str2, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl$deleteImageInDB$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                num.intValue();
                function1.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS33S2100000_9((AICreationQueueInfoActivity) aLambdaS33S2100000_9.l2, aLambdaS33S2100000_9.s0, aLambdaS33S2100000_9.s1, 9));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        String string;
        ActivityDsl activity = (ActivityDsl) obj;
        Intrinsics.checkNotNullParameter(activity, "$this$activity");
        Integer num = (Integer) aLambdaS33S2100000_9.l2;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        activity.setActivityVideoType(string);
        activity.setActivityExtraJson(aLambdaS33S2100000_9.s0);
        activity.setActivityMobJson(aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((EffectUGCDownloader) aLambdaS33S2100000_9.l2).LIZ);
        creativeMobEvent.appendParam("enter_from", ((EffectUGCDownloader) aLambdaS33S2100000_9.l2).LIZIZ);
        creativeMobEvent.appendParam("event_type", EffectUGCDownloader.EventType.START.getValue());
        creativeMobEvent.appendParam("effect_id", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("ugc_id", aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS33S2100000_9.s1);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("role_id_list", (List) aLambdaS33S2100000_9.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS21S2000000_9(aLambdaS33S2100000_9.s1, aLambdaS33S2100000_9.s0, 35));
        InfiniPackMode infiniPackMode = (InfiniPackMode) aLambdaS33S2100000_9.l2;
        if (infiniPackMode == null) {
            infiniPackMode = InfiniPackMode.MULTI;
        }
        pack.setType(infiniPackMode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        if (((AICreationQueueInfoActivity) aLambdaS33S2100000_9.l2).g) {
            clip.setFileUrl(aLambdaS33S2100000_9.s0);
            clip.setFileUri(aLambdaS33S2100000_9.s0);
        } else {
            clip.setFileUrl(aLambdaS33S2100000_9.s1);
            clip.setFileUri(aLambdaS33S2100000_9.s1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        ISocialCameraFollowShootService.EnterFrom enterFrom;
        String original_effect_id;
        Creation cr = (Creation) obj;
        Intrinsics.checkNotNullParameter(cr, "cr");
        String str = aLambdaS33S2100000_9.s0;
        String str2 = aLambdaS33S2100000_9.s1;
        Effect effect = ((AICreationModel) aLambdaS33S2100000_9.l2).getEffect();
        if (Intrinsics.areEqual(str, "trends_page")) {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL;
        } else if (Intrinsics.areEqual(str, "single_song")) {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.MUSIC_DETAIL;
        } else {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.AI_CREATION_ENTER_ALBUM;
        }
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        if (effect != null) {
            original_effect_id = effect.getOriginal_effect_id();
        } else {
            original_effect_id = null;
        }
        if (!iSocialCameraFollowShootServiceLJ.LJIIIZ(original_effect_id, str2, enterFrom)) {
            return null;
        }
        c2252381Cz3.LIZLLL().LJII(cr, new SocialCameraConfig(SocialCameraCreationType.FOLLOW_SHOOT, SocialCameraFeatureType.FOLLOW_SHOOT, SocialCameraFlowType.FOLLOW_SHOOT), null);
        return cr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS33S2100000_9.s1);
        clip.setFileUri(aLambdaS33S2100000_9.s1);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setAigcEffectId(aLambdaS33S2100000_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS33S2100000_9 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.services.composer.editor.ClipComposer r3 = (com.ss.android.ugc.aweme.services.composer.editor.ClipComposer) r3
            java.lang.String r0 = "$this$clip"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = r2.s1
            r3.setFileUrl(r0)
            java.lang.String r0 = r2.s1
            r3.setFileUri(r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r0 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r0
            r1 = 540(0x21c, float:7.57E-43)
            if (r0 == 0) goto L62
            int r0 = r0.width
        L1b:
            r3.setOriginWidth(r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r0 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r0
            if (r0 == 0) goto L26
            int r1 = r0.height
        L26:
            r3.setOriginHeight(r1)
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom.UPLOAD
            r3.setFrom(r0)
            com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode r0 = com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode.VIDEO
            r3.setType(r0)
            r0 = 1
            r3.setFastImport(r0)
            java.lang.Object r0 = r2.l2
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r0 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r0
            if (r0 == 0) goto L5f
            int r0 = r0.duration
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L5f
            int r0 = r1.intValue()
        L4d:
            r3.setDuration(r0)
            int r0 = r3.getDuration()
            r3.setEndTime(r0)
            java.lang.String r0 = r2.s0
            r3.setAigcEffectId(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5f:
            r0 = 10000(0x2710, float:1.4013E-41)
            goto L4d
        L62:
            r0 = 540(0x21c, float:7.57E-43)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S2100000_9.invoke$12(kotlin.jvm.internal.ALambdaS33S2100000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS33S2100000_9.s1);
        clip.setFileUri(aLambdaS33S2100000_9.s1);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setAigcEffectId(aLambdaS33S2100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS33S2100000_9.s1);
        clip.setFileUri(aLambdaS33S2100000_9.s1);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS33S2100000_9.l2).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        clip.setAigcEffectId(aLambdaS33S2100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("is_success", aLambdaS33S2100000_9.s1);
        String str = aLambdaS33S2100000_9.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("error_info", str);
        String str3 = ((CoCreateMobParam) aLambdaS33S2100000_9.l2).c;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[2] = TuplesKt.to("creation_id", str3);
        String str4 = ((CoCreateMobParam) aLambdaS33S2100000_9.l2).b;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[3] = TuplesKt.to("shoot_way", str4);
        String str5 = ((CoCreateMobParam) aLambdaS33S2100000_9.l2).d;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[4] = TuplesKt.to("content_type", str5);
        String str6 = ((CoCreateMobParam) aLambdaS33S2100000_9.l2).a;
        if (str6 != null) {
            str2 = str6;
        }
        pairArr[5] = TuplesKt.to("enter_from", str2);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("category_name", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("shoot_entrance", C427770GjE.LIZ((VideoPublishEditModel) aLambdaS33S2100000_9.l2, "shoot_entrance"));
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("prop_id", aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("is_subtitle", ProfileManager.VERSION);
        creativeMobEvent.appendParam("enter_from", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("language", aLambdaS33S2100000_9.s1);
        creativeMobEvent.appendParam("is_subtitle", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS33S2100000_9.l2).F);
        creativeMobEvent.appendParam("to_status", aLambdaS33S2100000_9.s1);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((ShortVideoContext) aLambdaS33S2100000_9.l2).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (((ShortVideoContext) aLambdaS33S2100000_9.l2).u1) {
            str = "click_draft";
        } else {
            str = "";
        }
        creativeMobEvent.appendParam("enter_method", str);
        creativeMobEvent.appendParam("music_id", ((ShortVideoContext) aLambdaS33S2100000_9.l2).d);
        creativeMobEvent.appendParam("mic_permission ", aLambdaS33S2100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("search_params", aLambdaS33S2100000_9.s0);
        pairArr[1] = TuplesKt.to("creation_id", ((ShortVideoContext) aLambdaS33S2100000_9.l2).F);
        pairArr[2] = TuplesKt.to("enter_from", "video_shoot_page");
        pairArr[3] = TuplesKt.to("enter_method", "video_shoot_page");
        pairArr[4] = TuplesKt.to("shoot_entrance", ((ShortVideoContext) aLambdaS33S2100000_9.l2).getEditReportModel().getShootEntrance());
        String shootWay = ((ShortVideoContext) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[5] = TuplesKt.to("shoot_way", shootWay);
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str = aLambdaS33S2100000_9.s1;
        if (str.length() > 0) {
            mapMutableMapOf.put("prop_id", str);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((ShortVideoContext) aLambdaS33S2100000_9.l2).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("group_id", C1289670jYY.LIZIZ());
        creativeMobEvent.appendParam("prop_id", aLambdaS33S2100000_9.s1);
        creativeMobEvent.appendParam("music_id", aLambdaS33S2100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS33S2100000_9.l2).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS33S2100000_9.l2).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("enter_method", ((CreationData) aLambdaS33S2100000_9.l2).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("template_id", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("template_name", aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS33S2100000_9.l2).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS33S2100000_9.l2).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("enter_method", ((CreationData) aLambdaS33S2100000_9.l2).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("template_id", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("template_name", aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getContentType());
        String str = aLambdaS33S2100000_9.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("sug_keyword", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ \"impr_id\": \"");
        sb.append(aLambdaS33S2100000_9.s0);
        sb.append("\" }");
        creativeMobEvent.appendParam("log_pb", StringBuilderCache.release(sb));
        creativeMobEvent.appendParam("impr_id", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditContextModel().getCreationId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        String shootWay;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS33S2100000_9.l2;
        String str = null;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS33S2100000_9.l2;
        if (shortVideoContext2 != null) {
            str = shortVideoContext2.F;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        creativeMobEvent.appendParam("content_source", "shoot");
        creativeMobEvent.appendParam("canvas_type", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("enter_method", aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("category_name", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("tab_id", aLambdaS33S2100000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ((CreationData) aLambdaS33S2100000_9.l2) ? 1 : 0);
        String str = aLambdaS33S2100000_9.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("tab_name", str);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        String str2 = aLambdaS33S2100000_9.s0;
        if (str2 == null) {
            str2 = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ((CreationData) aLambdaS33S2100000_9.l2) ? 1 : 0);
        String str = aLambdaS33S2100000_9.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_type", str);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        String str2 = aLambdaS33S2100000_9.s0;
        if (str2 == null) {
            str2 = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ((CreationData) aLambdaS33S2100000_9.l2) ? 1 : 0);
        String str = aLambdaS33S2100000_9.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("text_id", str);
        String str2 = aLambdaS33S2100000_9.s0;
        if (str2 == null) {
            str2 = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str2);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS33S2100000_9.l2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS33S2100000_9 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r6 = (com.ss.android.ugc.aweme.app.event.EventMapBuilder) r6
            java.lang.String r0 = "$this$creativeMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.IMAIGCTransferToAsyncComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.IMAIGCTransferToAsyncComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.d
            com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel r4 = X.C0TMK.LIZ(r0)
            r0 = 0
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r0)
            r3 = 1
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
            if (r0 == 0) goto L2c
            boolean r0 = r0.LJJII()
            if (r0 != r3) goto L2c
            java.lang.String r1 = "chat_game_type"
            java.lang.String r0 = "new_year_call"
            r6.appendParam(r1, r0)
        L2c:
            r2 = 0
            if (r4 == 0) goto Lb1
            com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam r0 = r4.getStartEditPageParam()
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.im.camera.ImShootBaseData r0 = r0.getBaseData()
            if (r0 == 0) goto Lb1
            java.lang.Integer r1 = r0.getConversationType()
            if (r1 == 0) goto Lb1
            int r0 = r1.intValue()
            if (r0 != r3) goto La7
            java.lang.String r1 = "private"
        L49:
            java.lang.String r0 = "chat_type"
            r6.appendParam(r0, r1)
            if (r4 == 0) goto La5
            java.lang.String r1 = r4.getToUserId()
        L54:
            java.lang.String r0 = "to_user_id"
            r6.appendParam(r0, r1)
            if (r4 == 0) goto La3
            com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam r0 = r4.getStartEditPageParam()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.im.camera.ImShootBaseData r0 = r0.getBaseData()
            if (r0 == 0) goto La3
            java.lang.String r1 = r0.getConversationId()
        L6b:
            java.lang.String r0 = "conversation_id"
            r6.appendParam(r0, r1)
            java.lang.Object r0 = r5.l2
            com.ss.android.ugc.aweme.tools.infini.effect.ai.IMAIGCTransferToAsyncComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.IMAIGCTransferToAsyncComponent) r0
            java.lang.String r1 = r0.b
            java.lang.String r0 = "effect_id"
            r6.appendParam(r0, r1)
            if (r4 == 0) goto L8d
            com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam r0 = r4.getStartEditPageParam()
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.im.camera.ImShootBaseData r0 = r0.getBaseData()
            if (r0 == 0) goto L8d
            java.lang.String r2 = r0.getEnterMethod()
        L8d:
            java.lang.String r0 = "shoot_enter_method"
            r6.appendParam(r0, r2)
            java.lang.String r1 = "click_location"
            java.lang.String r0 = r5.s0
            r6.appendParam(r1, r0)
            java.lang.String r1 = "sub_button"
            java.lang.String r0 = r5.s1
            r6.appendParam(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La3:
            r1 = r2
            goto L6b
        La5:
            r1 = r2
            goto L54
        La7:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto Lb1
            java.lang.String r1 = "group"
            goto L49
        Lb1:
            java.lang.String r1 = ""
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S2100000_9.invoke$24(kotlin.jvm.internal.ALambdaS33S2100000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("category_name", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((InfiniMusicPanelComponent) aLambdaS33S2100000_9.l2).B.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniMusicPanelComponent) aLambdaS33S2100000_9.l2).B.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniMusicPanelComponent) aLambdaS33S2100000_9.l2).B));
        creativeMobEvent.appendParam("shoot_entrance", C427770GjE.LIZ(((InfiniMusicPanelComponent) aLambdaS33S2100000_9.l2).B, "shoot_entrance"));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniMusicPanelComponent) aLambdaS33S2100000_9.l2).B));
        creativeMobEvent.appendParam("prop_id", aLambdaS33S2100000_9.s1);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniMusicPanelComponent) aLambdaS33S2100000_9.l2).B));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("content_type", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getContentType());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("category_name", aLambdaS33S2100000_9.s0);
        creativeMobEvent.appendParam("tab_id", aLambdaS33S2100000_9.s1);
        creativeMobEvent.appendParam("draft_id", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS33S2100000_9.l2));
        creativeMobEvent.appendParam("shoot_enter_from", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS33S2100000_9.l2).getEditContextModel().getCreationId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS33S2100000_9 aLambdaS33S2100000_9, Object obj) {
        long jLongValue;
        CharSequence charSequenceInvoke;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingStateInvoke;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayInvoke;
        int iIntValue;
        C418770GNk setState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Function0<Long> function0 = ((C418760GNj) aLambdaS33S2100000_9.l2).LIZJ;
        if (function0 != null) {
            jLongValue = function0.invoke().longValue();
        } else {
            jLongValue = -1;
        }
        Function0<? extends CharSequence> function02 = ((C418760GNj) aLambdaS33S2100000_9.l2).LJIIL;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneTypeInvoke = null;
        if (function02 != null) {
            charSequenceInvoke = function02.invoke();
        } else {
            charSequenceInvoke = null;
        }
        Function0<? extends UnifyAIGCEditLoadingState> function03 = ((C418760GNj) aLambdaS33S2100000_9.l2).LIZLLL;
        if (function03 == null || (unifyAIGCEditLoadingStateInvoke = function03.invoke()) == null) {
            unifyAIGCEditLoadingStateInvoke = UnifyAIGCEditLoadingState.LOADING_SHORT;
        }
        Function0<? extends UnifyAIGCLoadingSceneDisplay> function04 = ((C418760GNj) aLambdaS33S2100000_9.l2).LJ;
        if (function04 == null || (unifyAIGCLoadingSceneDisplayInvoke = function04.invoke()) == null) {
            unifyAIGCLoadingSceneDisplayInvoke = UnifyAIGCLoadingSceneDisplay.PROP;
        }
        Function0<? extends UnifyAIGCLoadingSceneType> function05 = ((C418760GNj) aLambdaS33S2100000_9.l2).LJFF;
        if (function05 != null) {
            unifyAIGCLoadingSceneTypeInvoke = function05.invoke();
        }
        Function0<Integer> function06 = ((C418760GNj) aLambdaS33S2100000_9.l2).LJII;
        if (function06 != null) {
            iIntValue = function06.invoke().intValue();
        } else {
            iIntValue = 0;
        }
        return C418770GNk.LIZ(setState, aLambdaS33S2100000_9.s0, null, jLongValue, charSequenceInvoke, unifyAIGCEditLoadingStateInvoke, unifyAIGCLoadingSceneDisplayInvoke, unifyAIGCLoadingSceneTypeInvoke, null, null, Integer.valueOf(iIntValue), false, false, false, null, null, false, null, null, aLambdaS33S2100000_9.s1, 0, null, false, 0, 8124802);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S2100000_9(String str, String str2, String str3, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, String str2, AICreationModel aICreationModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = aICreationModel;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS33S2100000_9(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 4: goto L11;
                case 17: goto L11;
                case 26: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S2100000_9.<init>(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, java.lang.String, java.lang.String, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS33S2100000_9(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 5: goto L11;
                case 6: goto L11;
                case 7: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S2100000_9.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String, java.lang.String, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS33S2100000_9(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 18: goto L11;
                case 19: goto L5;
                case 20: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S2100000_9.<init>(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, java.lang.String, java.lang.String, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, Object obj, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = obj;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, ShortVideoContext shortVideoContext, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = shortVideoContext;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S2100000_9(String str, VideoPublishEditModel videoPublishEditModel, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = videoPublishEditModel;
        this.s1 = str2;
    }
}
