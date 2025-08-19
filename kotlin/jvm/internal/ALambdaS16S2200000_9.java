package kotlin.jvm.internal;

import X.C1041510d6I;
import X.C21575419Oz;
import X.InterfaceC1379550ltW;
import android.app.Activity;
import android.content.Context;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.VEVoiceEffectLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.streamvc.StreamVCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VCOriginalAudioLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.TextConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS149S1100000_24;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS16S2200000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(C1041510d6I c1041510d6I, Activity activity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1041510d6I;
        this.l2 = activity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(String str, String str2, VideoPublishEditModel videoPublishEditModel, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = videoPublishEditModel;
        this.l3 = num;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final C1041510d6I c1041510d6I = (C1041510d6I) aLambdaS16S2200000_9.l3;
        Context context = c1041510d6I.LIZ;
        final Activity activity = (Activity) aLambdaS16S2200000_9.l2;
        final String str = aLambdaS16S2200000_9.s1;
        final String str2 = aLambdaS16S2200000_9.s0;
        execute.asyncService(context, "shoot_pic_cmt", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.comment.helper.CommentPublishImageHelper$startCamera$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                Activity activity2 = activity;
                CameraComposer cameraComposer = new CameraComposer(null, null, null, null, null, null, new Mode("text", new LinkedHashMap(), null, new LinkedHashMap(), new ArrayList(), new ArrayList()), null);
                EditorComposer editorComposerInfiniEditor = CreationDslKt.infiniEditor(AFLambdaS362S0000000_9.get$arr$(85));
                C1041510d6I c1041510d6I2 = c1041510d6I;
                c1041510d6I2.getClass();
                PublishComposerCompat publishComposerCompatPublish = CreationDslKt.publish(new ALambdaS896S0100000_12(c1041510d6I2, 176));
                C1041510d6I c1041510d6I3 = c1041510d6I;
                String str3 = str;
                c1041510d6I3.getClass();
                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activity2, cameraComposer, editorComposerInfiniEditor, publishComposerCompatPublish, CreationDslKt.bizData(new ALambdaS149S1100000_24(c1041510d6I3, str3, 1)), new DataConfig(null, null, null, new TextConfig(null, str2), null), null, null, null, null, 896, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        infini.setEnterFrom("ai_dance_queue");
        infini.pack(new ALambdaS33S2100000_9((AICreationQueueInfoActivity) aLambdaS16S2200000_9.l3, aLambdaS16S2200000_9.s0, aLambdaS16S2200000_9.s1, 10));
        AVMusic aVMusic = (AVMusic) aLambdaS16S2200000_9.l2;
        if (aVMusic != null) {
            infini.audio(new ALambdaS893S0100000_9(aVMusic, 442));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        Throwable th = (Throwable) obj;
        String str = "";
        if (th instanceof ApiServerException) {
            String str2 = aLambdaS16S2200000_9.s1;
            String str3 = aLambdaS16S2200000_9.s0;
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS16S2200000_9.l3).element;
            ApiException apiException = (ApiException) th;
            String strValueOf = String.valueOf(apiException.getErrorCode());
            String message = apiException.getMessage();
            if (message != null) {
                str = message;
            }
            C21575419Oz.LIZ("/aweme/v1/series/tab/window/", str2, false, (Map) aLambdaS16S2200000_9.l2, 0, str3, jCurrentTimeMillis, strValueOf, str);
        } else {
            String str4 = aLambdaS16S2200000_9.s1;
            String str5 = aLambdaS16S2200000_9.s0;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS16S2200000_9.l3).element;
            String message2 = th.getMessage();
            if (message2 != null) {
                str = message2;
            }
            C21575419Oz.LIZ("/aweme/v1/series/tab/window/", str4, false, (Map) aLambdaS16S2200000_9.l2, 0, str5, jCurrentTimeMillis2, GeckoXAdapter.INVALID_BUCKET_ID, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", ((InterfaceC1379550ltW) aLambdaS16S2200000_9.l2).getContentSource());
        creativeMobEvent.appendParam("content_type", ((BaseShortVideoContext) aLambdaS16S2200000_9.l3).getEditReportModel().getContentType());
        creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) aLambdaS16S2200000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("category_name", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("tab_id", aLambdaS16S2200000_9.s1);
        creativeMobEvent.appendParam("draft_id", ((BaseShortVideoContext) aLambdaS16S2200000_9.l3).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC1379550ltW) aLambdaS16S2200000_9.l2).LIZ());
        creativeMobEvent.appendParam("shoot_enter_from", ((BaseShortVideoContext) aLambdaS16S2200000_9.l3).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("creation_id", ((BaseShortVideoContext) aLambdaS16S2200000_9.l3).getEditContextModel().getCreationId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        String shootWay;
        String creationId;
        String contentSource;
        String storyShootEntrance;
        String contentType;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("effect_name", ((Effect) aLambdaS16S2200000_9.l2).getName());
        creativeMobEvent.appendParam("effect_id", ((Effect) aLambdaS16S2200000_9.l2).getEffectId());
        EditReportModel editReportModel = ((VEVoiceEffectLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        String str = "";
        if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        EditContextModel editContextModel = ((VEVoiceEffectLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditContextModel();
        if (editContextModel == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        EditReportModel editReportModel2 = ((VEVoiceEffectLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        if (editReportModel2 == null || (contentSource = editReportModel2.getContentSource()) == null) {
            contentSource = "";
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        EditReportModel editReportModel3 = ((VEVoiceEffectLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        if (editReportModel3 == null || (storyShootEntrance = editReportModel3.getStoryShootEntrance()) == null) {
            storyShootEntrance = "";
        }
        creativeMobEvent.appendParam("shoot_entrance", storyShootEntrance);
        EditReportModel editReportModel4 = ((VEVoiceEffectLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        if (editReportModel4 != null && (contentType = editReportModel4.getContentType()) != null) {
            str = contentType;
        }
        creativeMobEvent.appendParam("content_type", str);
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        creativeMobEvent.appendParam("enter_method", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS16S2200000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        String shootWay;
        String creationId;
        String contentSource;
        String storyShootEntrance;
        String contentType;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("effect_name", ((Effect) aLambdaS16S2200000_9.l2).getName());
        creativeMobEvent.appendParam("effect_id", ((Effect) aLambdaS16S2200000_9.l2).getEffectId());
        EditReportModel editReportModel = ((StreamVCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).B0().getEditReportModel();
        String str = "";
        if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        EditContextModel editContextModel = ((StreamVCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).B0().getEditContextModel();
        if (editContextModel == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        EditReportModel editReportModel2 = ((StreamVCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).B0().getEditReportModel();
        if (editReportModel2 == null || (contentSource = editReportModel2.getContentSource()) == null) {
            contentSource = "";
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        EditReportModel editReportModel3 = ((StreamVCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).B0().getEditReportModel();
        if (editReportModel3 == null || (storyShootEntrance = editReportModel3.getStoryShootEntrance()) == null) {
            storyShootEntrance = "";
        }
        creativeMobEvent.appendParam("shoot_entrance", storyShootEntrance);
        EditReportModel editReportModel4 = ((StreamVCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).B0().getEditReportModel();
        if (editReportModel4 != null && (contentType = editReportModel4.getContentType()) != null) {
            str = contentType;
        }
        creativeMobEvent.appendParam("content_type", str);
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        creativeMobEvent.appendParam("enter_method", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS16S2200000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        String shootWay;
        String creationId;
        String contentSource;
        String storyShootEntrance;
        String contentType;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("effect_name", ((Effect) aLambdaS16S2200000_9.l2).getName());
        creativeMobEvent.appendParam("effect_id", ((Effect) aLambdaS16S2200000_9.l2).getEffectId());
        EditReportModel editReportModel = ((VCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        String str = "";
        if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        EditContextModel editContextModel = ((VCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditContextModel();
        if (editContextModel == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        EditReportModel editReportModel2 = ((VCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        if (editReportModel2 == null || (contentSource = editReportModel2.getContentSource()) == null) {
            contentSource = "";
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        EditReportModel editReportModel3 = ((VCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        if (editReportModel3 == null || (storyShootEntrance = editReportModel3.getStoryShootEntrance()) == null) {
            storyShootEntrance = "";
        }
        creativeMobEvent.appendParam("shoot_entrance", storyShootEntrance);
        EditReportModel editReportModel4 = ((VCOriginalAudioLogicComponent) aLambdaS16S2200000_9.l3).u0().getEditReportModel();
        if (editReportModel4 != null && (contentType = editReportModel4.getContentType()) != null) {
            str = contentType;
        }
        creativeMobEvent.appendParam("content_type", str);
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        creativeMobEvent.appendParam("enter_method", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS16S2200000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS16S2200000_9.s1);
        creativeMobEvent.appendParam("click_type", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS16S2200000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS16S2200000_9.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS16S2200000_9.l2).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS16S2200000_9.l3;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS16S2200000_9.s1);
        creativeMobEvent.appendParam("tag_id", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS16S2200000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS16S2200000_9.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS16S2200000_9.l2).getImageAlbumData().getImageAlbumItems().size());
        Integer num = (Integer) aLambdaS16S2200000_9.l3;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        String shootWay;
        String creationId;
        String storyShootEntrance;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("effect_name", ((Effect) aLambdaS16S2200000_9.l3).getName());
        creativeMobEvent.appendParam("effect_id", ((Effect) aLambdaS16S2200000_9.l3).getEffectId());
        EditReportModel editReportModel = ((CreationData) aLambdaS16S2200000_9.l2).getEditReportModel();
        String str = "";
        if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        EditContextModel editContextModel = ((CreationData) aLambdaS16S2200000_9.l2).getEditContextModel();
        if (editContextModel == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIJ((CreationData) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS16S2200000_9.l2));
        EditReportModel editReportModel2 = ((CreationData) aLambdaS16S2200000_9.l2).getEditReportModel();
        if (editReportModel2 != null && (storyShootEntrance = editReportModel2.getStoryShootEntrance()) != null) {
            str = storyShootEntrance;
        }
        creativeMobEvent.appendParam("shoot_entrance", str);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS16S2200000_9.l2));
        creativeMobEvent.appendParam("local_time_ms", System.currentTimeMillis());
        creativeMobEvent.appendParam("enter_method", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS16S2200000_9.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS16S2200000_9 aLambdaS16S2200000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_source", ((StickerPanelMobComponent) aLambdaS16S2200000_9.l3).getDataProvider().getContentSource());
        creativeMobEvent.appendParam("content_type", ((BaseShortVideoContext) aLambdaS16S2200000_9.l2).getEditReportModel().getContentType());
        creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) aLambdaS16S2200000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("category_name", aLambdaS16S2200000_9.s0);
        creativeMobEvent.appendParam("tab_id", aLambdaS16S2200000_9.s1);
        creativeMobEvent.appendParam("draft_id", ((BaseShortVideoContext) aLambdaS16S2200000_9.l2).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("is_multi_content", ((StickerPanelMobComponent) aLambdaS16S2200000_9.l3).getDataProvider().LIZ());
        creativeMobEvent.appendParam("shoot_enter_from", ((BaseShortVideoContext) aLambdaS16S2200000_9.l2).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("creation_id", ((BaseShortVideoContext) aLambdaS16S2200000_9.l2).getEditContextModel().getCreationId());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(Effect effect, CreationData creationData, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = effect;
        this.l2 = creationData;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(InterfaceC1379550ltW interfaceC1379550ltW, BaseShortVideoContext baseShortVideoContext, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC1379550ltW;
        this.l3 = baseShortVideoContext;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(Effect effect, StreamVCOriginalAudioLogicComponent streamVCOriginalAudioLogicComponent, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = effect;
        this.l3 = streamVCOriginalAudioLogicComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(StickerPanelMobComponent stickerPanelMobComponent, BaseShortVideoContext baseShortVideoContext, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = stickerPanelMobComponent;
        this.l2 = baseShortVideoContext;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(AVMusic aVMusic, AICreationQueueInfoActivity aICreationQueueInfoActivity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = aVMusic;
        this.l3 = aICreationQueueInfoActivity;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(Effect effect, VCOriginalAudioLogicComponent vCOriginalAudioLogicComponent, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = effect;
        this.l3 = vCOriginalAudioLogicComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2200000_9(Effect effect, VEVoiceEffectLogicComponent vEVoiceEffectLogicComponent, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = effect;
        this.l3 = vEVoiceEffectLogicComponent;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S2200000_9(String str, String str2, String str3, Ref.LongRef longRef, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = str3;
        this.l2 = longRef;
    }
}
