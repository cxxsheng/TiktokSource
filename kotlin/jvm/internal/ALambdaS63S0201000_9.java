package kotlin.jvm.internal;

import X.C0G5G;
import X.C0G5H;
import X.C0GFD;
import X.C0JX0;
import X.C1920630zyE;
import X.C19270310Kk;
import X.C407850FsC;
import X.C500380Jd3;
import X.C536670KuU;
import X.C711530Roq;
import X.C761230Tmo;
import X.InterfaceC428940Gl7;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageViewModel;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.rv.CategoryPagerAdapter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCPushManagerImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniPublishMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.android.ugc.gamora.recorder.inspire.InspireScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS63S0201000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0201000_9(int i, int i2, C0G5H<User> c0g5h, C0G5H<User> c0g5h2) {
        super(1);
        this.$t = c0g5h2;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = c0g5h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(int i, EditPageSlideEffectMobModel editPageSlideEffectMobModel, AICreationTaskInfo aICreationTaskInfo, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = editPageSlideEffectMobModel;
        this.l1 = aICreationTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(IAICreationQueueService iAICreationQueueService, Context context, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = iAICreationQueueService;
        this.l0 = context;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(ChangeCoverPresenter changeCoverPresenter, Bundle bundle, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = changeCoverPresenter;
        this.l0 = bundle;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(InfiniPublishMusicPreloadComponent infiniPublishMusicPreloadComponent, AVMusic aVMusic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = infiniPublishMusicPreloadComponent;
        this.l0 = aVMusic;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy, AVMusic aVMusic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = infiniStableMusicBeatStrategy;
        this.l0 = aVMusic;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(InspireScene inspireScene, InspireCategory inspireCategory, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = inspireScene;
        this.l0 = inspireCategory;
        this.i2 = i;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        C0G5G.LIZ(aLambdaS63S0201000_9.i2, (Throwable) obj, (C0G5H) aLambdaS63S0201000_9.l1, (C0G5H) aLambdaS63S0201000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        C0G5G.LIZ(aLambdaS63S0201000_9.i2, (Throwable) obj, (C0G5H) aLambdaS63S0201000_9.l1, (C0G5H) aLambdaS63S0201000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        C0G5G.LIZ(aLambdaS63S0201000_9.i2, (Throwable) obj, (C0G5H) aLambdaS63S0201000_9.l1, (C0G5H) aLambdaS63S0201000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((C536670KuU) aLambdaS63S0201000_9.l1).LIZ != null) {
            execute.albumService().startChooseMediaActivityForResult(((C536670KuU) aLambdaS63S0201000_9.l1).LIZ, (Bundle) aLambdaS63S0201000_9.l0, aLambdaS63S0201000_9.i2);
        } else {
            C0JX0 c0jx0AlbumService = execute.albumService();
            Activity activity = ((C536670KuU) aLambdaS63S0201000_9.l1).LIZJ;
            Intrinsics.checkNotNull(activity);
            c0jx0AlbumService.startChooseMediaActivityForResult(activity, (Bundle) aLambdaS63S0201000_9.l0, aLambdaS63S0201000_9.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZ(((InterfaceC732090Sgu) ((List) ((Ref.ObjectRef) aLambdaS63S0201000_9.l0).element).get(aLambdaS63S0201000_9.i2)).LJJIJIIJI(), (InterfaceC741680SwN) aLambdaS63S0201000_9.l1, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REMOVE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        if (((BaseResponse) obj).status_code == 0) {
            C19270310Kk.LIZIZ.LJIJJ().LJFF((List) aLambdaS63S0201000_9.l0);
            ((LiveData) ((CollectPrivacyStatusManageViewModel) aLambdaS63S0201000_9.l1).g.getValue()).setValue(new C407850FsC((List) aLambdaS63S0201000_9.l0, aLambdaS63S0201000_9.i2));
        }
        ((CollectPrivacyStatusManageViewModel) aLambdaS63S0201000_9.l1).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ChangeCoverPresenter changeCoverPresenter = (ChangeCoverPresenter) aLambdaS63S0201000_9.l1;
        if (changeCoverPresenter.LIZ != null) {
            execute.albumService().startChooseMediaActivityForResult(((ChangeCoverPresenter) aLambdaS63S0201000_9.l1).LIZ, (Bundle) aLambdaS63S0201000_9.l0, aLambdaS63S0201000_9.i2);
            return Unit.INSTANCE;
        }
        Activity activity = changeCoverPresenter.LIZJ;
        if (activity != null) {
            execute.albumService().startChooseMediaActivityForResult(activity, (Bundle) aLambdaS63S0201000_9.l0, aLambdaS63S0201000_9.i2);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setTaskStatus(aLambdaS63S0201000_9.i2);
        setAIGCLivePhotoInfo.setSyncToAsync(true);
        Effect effect = ((EditPageSlideEffectMobModel) aLambdaS63S0201000_9.l0).getEffect();
        if (effect == null) {
            effect = ((AICreationTaskInfo) aLambdaS63S0201000_9.l1).LJIIL;
        }
        setAIGCLivePhotoInfo.setEffect(effect);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InspireRVAdapter) aLambdaS63S0201000_9.l1).d.LIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((InspireRVAdapter) aLambdaS63S0201000_9.l1).d.LIZ);
        creativeMobEvent.appendParam("shoot_enter_from", ((InspireRVAdapter) aLambdaS63S0201000_9.l1).d.LIZLLL);
        creativeMobEvent.appendParam("enter_from", "inspiration_page");
        creativeMobEvent.appendParam("category_name", ((InspireCategory) aLambdaS63S0201000_9.l0).getName());
        creativeMobEvent.appendParam("category_id", ((InspireCategory) aLambdaS63S0201000_9.l0).getId());
        creativeMobEvent.appendParam("category_count", aLambdaS63S0201000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        Map taskMap = (Map) obj;
        Intrinsics.checkNotNullParameter(taskMap, "taskMap");
        IAICreationQueueService iAICreationQueueService = (IAICreationQueueService) aLambdaS63S0201000_9.l1;
        Context context = (Context) aLambdaS63S0201000_9.l0;
        int i = aLambdaS63S0201000_9.i2;
        AIGCPushManagerImpl aIGCPushManagerImpl = AIGCPushManagerImpl.LIZ;
        ArrayList arrayList = new ArrayList(taskMap.size());
        Iterator it = taskMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        iAICreationQueueService.showInnerPushFromPopView(context, i, aIGCPushManagerImpl.LIZ(arrayList));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("task_id", ((C0GFD) aLambdaS63S0201000_9.l0).LJFF());
        creativeMobEvent.appendParam("server_task_id", ((C0GFD) aLambdaS63S0201000_9.l0).LJ());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((C0GFD) aLambdaS63S0201000_9.l0).LIZLLL().LIZ);
        if (aLambdaS63S0201000_9.i2 == 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("status", i);
        creativeMobEvent.appendParam("error_code", aLambdaS63S0201000_9.i2);
        for (Map.Entry entry : ((Map) aLambdaS63S0201000_9.l1).entrySet()) {
            creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, Object> mapLIZIZ = ((C0GFD) aLambdaS63S0201000_9.l0).LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry<String, Object> entry2 : mapLIZIZ.entrySet()) {
                creativeMobEvent.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("task_id", ((C0GFD) aLambdaS63S0201000_9.l0).LJFF());
        creativeMobEvent.appendParam("server_task_id", ((C0GFD) aLambdaS63S0201000_9.l0).LJ());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((C0GFD) aLambdaS63S0201000_9.l0).LIZLLL().LIZ);
        if (aLambdaS63S0201000_9.i2 == 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("status", i);
        creativeMobEvent.appendParam("error_code", aLambdaS63S0201000_9.i2);
        for (Map.Entry entry : ((Map) aLambdaS63S0201000_9.l1).entrySet()) {
            creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
        }
        Map<String, Object> mapLIZIZ = ((C0GFD) aLambdaS63S0201000_9.l0).LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry<String, Object> entry2 : mapLIZIZ.entrySet()) {
                creativeMobEvent.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((CreationData) aLambdaS63S0201000_9.l0).getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        String creationId = ((CreationData) aLambdaS63S0201000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null && (creationId = C500380Jd3.LIZ()) == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ((CreationData) aLambdaS63S0201000_9.l0));
        String contentSource = ((CreationData) aLambdaS63S0201000_9.l0).getEditReportModel().getContentSource();
        if (contentSource == null) {
            contentSource = "";
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        String contentType = ((CreationData) aLambdaS63S0201000_9.l0).getEditReportModel().getContentType();
        if (contentType != null) {
            str = contentType;
        }
        creativeMobEvent.appendParam("content_type", str);
        MobUtilsKt.LJJIJIIJI(creativeMobEvent, (SlideGenericTemplateModel) aLambdaS63S0201000_9.l1, false);
        creativeMobEvent.appendParam("duration", aLambdaS63S0201000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        String creationId;
        String shootWay;
        String strLJIL;
        String strLJIJJ;
        String musicId;
        EditMusicModel editMusicModel;
        EditReportModel editReportModel;
        EditContextModel editContextModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel videoPublishEditModel = ((StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1).LIZIZ;
        Integer numValueOf = null;
        if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        VideoPublishEditModel videoPublishEditModel2 = ((StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1).LIZIZ;
        if (videoPublishEditModel2 != null && (editReportModel = videoPublishEditModel2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        VideoPublishEditModel videoPublishEditModel3 = ((StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1).LIZIZ;
        if (videoPublishEditModel3 != null) {
            strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel3);
        } else {
            strLJIL = null;
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        VideoPublishEditModel videoPublishEditModel4 = ((StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1).LIZIZ;
        if (videoPublishEditModel4 != null) {
            strLJIJJ = VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel4);
        } else {
            strLJIJJ = null;
        }
        creativeMobEvent.appendParam("content_source", strLJIJJ);
        creativeMobEvent.appendParam("duration", SystemClock.elapsedRealtime() - ((StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1).LJIIL);
        AVMusic aVMusic = (AVMusic) aLambdaS63S0201000_9.l0;
        if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
            musicId = "";
        }
        creativeMobEvent.appendParam("music_id", musicId);
        creativeMobEvent.appendParam("status", aLambdaS63S0201000_9.i2);
        VideoPublishEditModel videoPublishEditModel5 = ((StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1).LIZIZ;
        if (videoPublishEditModel5 != null && (editMusicModel = videoPublishEditModel5.getEditMusicModel()) != null) {
            numValueOf = Integer.valueOf(editMusicModel.getMusicRecTypeAutoLoad());
        }
        creativeMobEvent.appendParam("music_rec_type_auto_load", numValueOf);
        StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1;
        if (staticImageVideoAutoMusicLoader.LIZIZ != null) {
            VideoPublishEditModel videoPublishEditModel6 = staticImageVideoAutoMusicLoader.LIZIZ;
            Intrinsics.checkNotNull(videoPublishEditModel6);
            Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(videoPublishEditModel6);
            int iIntValue = pairLJJLIIIJ.getFirst().intValue();
            int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
            int i = 0;
            creativeMobEvent.appendParam("live_cnt", 0);
            creativeMobEvent.appendParam("pic_cnt", iIntValue2);
            creativeMobEvent.appendParam("video_cnt", iIntValue);
            if (iIntValue + iIntValue2 > 1) {
                i = 1;
            }
            creativeMobEvent.appendParam("is_multi_content", i);
            VideoPublishEditModel videoPublishEditModel7 = ((StaticImageVideoAutoMusicLoader) aLambdaS63S0201000_9.l1).LIZIZ;
            if (videoPublishEditModel7 != null && videoPublishEditModel7.getLivePhotoDraftModel() != null) {
                creativeMobEvent.appendParam("live_content_type", "live");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        String name;
        int id;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", SystemClock.uptimeMillis() - ((InspireScene) aLambdaS63S0201000_9.l1).i.getSecond().longValue());
        InspireCategory first = ((InspireScene) aLambdaS63S0201000_9.l1).i.getFirst();
        if (first == null || (name = first.getName()) == null) {
            name = "";
        }
        creativeMobEvent.appendParam("category_name", name);
        InspireCategory first2 = ((InspireScene) aLambdaS63S0201000_9.l1).i.getFirst();
        int itemCount = -1;
        if (first2 != null) {
            id = first2.getId();
        } else {
            id = -1;
        }
        creativeMobEvent.appendParam("category_id", id);
        creativeMobEvent.appendParam(MiPushMessage.KEY_CONTENT, "card");
        CategoryPagerAdapter<InspireCategory, InspirePageItemViewHolder> categoryPagerAdapter = ((InspireScene) aLambdaS63S0201000_9.l1).f14004O;
        if (categoryPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            categoryPagerAdapter = null;
        }
        InspirePageItemViewHolder inspirePageItemViewHolder = (InspirePageItemViewHolder) categoryPagerAdapter.getHolderMap().get((InspireCategory) aLambdaS63S0201000_9.l0);
        if (inspirePageItemViewHolder != null) {
            itemCount = inspirePageItemViewHolder.LJI.getItemCount();
        }
        creativeMobEvent.appendParam("count", itemCount);
        creativeMobEvent.appendParam("type", aLambdaS63S0201000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS63S0201000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS63S0201000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((CreationData) aLambdaS63S0201000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS63S0201000_9.l0));
        creativeMobEvent.appendParam("is_multi_content", ((C711530Roq) aLambdaS63S0201000_9.l1).LIZIZ() ? 1 : 0);
        creativeMobEvent.appendParam("pre_multi_content", aLambdaS63S0201000_9.i2);
        if (CreationReviewerExtKt.LLLLZLLIL((CreationData) aLambdaS63S0201000_9.l0)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_note", str);
        creativeMobEvent.appendParam("is_infini", 1);
        creativeMobEvent.appendParam("is_delete", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        String shootWay;
        String musicId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData().getEditContextModel().getCreationId());
        EditReportModel editReportModel = ((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData().getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData()));
        creativeMobEvent.appendParam("duration", SystemClock.elapsedRealtime() - ((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).f13421m);
        AVMusic aVMusic = (AVMusic) aLambdaS63S0201000_9.l0;
        if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
            musicId = "";
        }
        creativeMobEvent.appendParam("music_id", musicId);
        creativeMobEvent.appendParam("status", aLambdaS63S0201000_9.i2);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData()));
        creativeMobEvent.appendParam("music_rec_type_auto_load", ((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData().getEditorData().getAudioData().getMusicModel().getMusicRecTypeAutoLoad());
        List<InfiniPackData> packData = ((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData().getEditorData().getPackData();
        int i = 0;
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("live_cnt", i);
        C711530Roq mediaCount = ((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData().getEditorData().getMediaCount();
        int i2 = mediaCount.LIZ;
        creativeMobEvent.appendParam("pic_cnt", mediaCount.LIZIZ);
        creativeMobEvent.appendParam("video_cnt", i2);
        if (((InfiniPublishMusicPreloadComponent) aLambdaS63S0201000_9.l1).getCreationData().getLivePhotoModel() != null) {
            creativeMobEvent.appendParam("live_content_type", "live");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS63S0201000_9 aLambdaS63S0201000_9, Object obj) {
        String shootWay;
        long jElapsedRealtime;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ.getEditContextModel().getCreationId());
        EditReportModel editReportModel = ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ.getEditReportModel();
        String musicId = null;
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ));
        InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy = (InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1;
        Long l = infiniStableMusicBeatStrategy.LJJ;
        if (l != null) {
            long jLongValue = l.longValue();
            creativeMobEvent.appendParam("duration", SystemClock.elapsedRealtime() - jLongValue);
            Long l2 = infiniStableMusicBeatStrategy.LJJI;
            if (l2 != null) {
                jElapsedRealtime = l2.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime() - jLongValue;
            }
            creativeMobEvent.appendParam("duration_music", jElapsedRealtime);
        }
        Long l3 = ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJJIFFI;
        if (l3 != null) {
            creativeMobEvent.appendParam("duration_download_files", l3.longValue());
        }
        Long l4 = ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJJII;
        if (l4 != null) {
            creativeMobEvent.appendParam("duration_ve_algorithm", l4.longValue());
        }
        Long l5 = ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJJIII;
        if (l5 != null) {
            creativeMobEvent.appendParam("duration_clip_beats", l5.longValue());
        }
        AVMusic aVMusic = (AVMusic) aLambdaS63S0201000_9.l0;
        if (aVMusic != null) {
            musicId = aVMusic.getMusicId();
        }
        creativeMobEvent.appendParam("music_id", musicId);
        creativeMobEvent.appendParam("status", aLambdaS63S0201000_9.i2);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ));
        creativeMobEvent.appendParam("music_rec_type_auto_load", ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ.getEditorData().getAudioData().getMusicModel().getMusicRecTypeAutoLoad());
        List<InfiniPackData> packData = ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ.getEditorData().getPackData();
        int i = 0;
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("live_cnt", i);
        C711530Roq mediaCount = ((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ.getEditorData().getMediaCount();
        int i2 = mediaCount.LIZ;
        creativeMobEvent.appendParam("pic_cnt", mediaCount.LIZIZ);
        creativeMobEvent.appendParam("video_cnt", i2);
        if (((InfiniStableMusicBeatStrategy) aLambdaS63S0201000_9.l1).LJ.getLivePhotoModel() != null) {
            creativeMobEvent.appendParam("live_content_type", "live");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(CreationData creationData, C711530Roq c711530Roq, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creationData;
        this.l1 = c711530Roq;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(CreationData creationData, SlideGenericTemplateModel slideGenericTemplateModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creationData;
        this.l1 = slideGenericTemplateModel;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0201000_9(C0GFD c0gfd, C0GFD c0gfd2, int i, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l0 = c0gfd;
        this.i2 = c0gfd2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0201000_9(List list, List<C1920630zyE> list2, int i, CollectPrivacyStatusManageViewModel collectPrivacyStatusManageViewModel) {
        super(1);
        this.$t = collectPrivacyStatusManageViewModel;
        this.l0 = list;
        this.i2 = list2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0201000_9(Ref.ObjectRef objectRef, Ref.ObjectRef<List<InterfaceC732090Sgu>> objectRef2, int i, InterfaceC741680SwN interfaceC741680SwN) {
        super(1);
        this.$t = interfaceC741680SwN;
        this.l0 = objectRef;
        this.i2 = objectRef2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(InspireRVAdapter inspireRVAdapter, InspireCategory inspireCategory, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = inspireRVAdapter;
        this.l0 = inspireCategory;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(C536670KuU c536670KuU, Bundle bundle, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c536670KuU;
        this.l0 = bundle;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0201000_9(StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader, AVMusic aVMusic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = staticImageVideoAutoMusicLoader;
        this.l0 = aVMusic;
        this.i2 = i;
    }
}
