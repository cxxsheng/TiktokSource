package kotlin.jvm.internal;

import X.C019I;
import X.C0LAF;
import X.C0T4E;
import X.C0TEN;
import X.C0TF3;
import X.C0THS;
import X.C0TJ9;
import X.C0TMK;
import X.C0U3A;
import X.C0U3B;
import X.C1748690vUu;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C23533093w;
import X.C503050JhM;
import X.C719870S5m;
import X.C760830TmA;
import X.C772590UCg;
import android.app.Application;
import android.app.Dialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editpageprepublish.InfiniEditPagePrePublishController;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask;
import com.ss.android.ugc.gamora.editor.next.task.TaskNavigator;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS32S0200100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0200100_18(long j, BaseShortVideoContext baseShortVideoContext, PublishModel publishModel, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = baseShortVideoContext;
        this.l1 = publishModel;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        ((C760830TmA) aLambdaS32S0200100_18.l1).LIZIZ(1, aLambdaS32S0200100_18.j2, ((C503050JhM) obj).LIZ);
        Continuation continuation = (Continuation) aLambdaS32S0200100_18.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        C760830TmA c760830TmA = (C760830TmA) aLambdaS32S0200100_18.l1;
        c760830TmA.LIZIZ(2, aLambdaS32S0200100_18.j2, c760830TmA.LIZ());
        Continuation continuation = (Continuation) aLambdaS32S0200100_18.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag", ((C0TJ9) aLambdaS32S0200100_18.l0).LIZ);
        creativeMobEvent.appendParam("duration", aLambdaS32S0200100_18.j2);
        creativeMobEvent.appendParam("is_success", ProfileManager.VERSION);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((TaskNavigator) aLambdaS32S0200100_18.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ((InfiniEditPagePrePublishController) aLambdaS32S0200100_18.l1).LJ = false;
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        C0T4E c0t4e = ((InfiniEditPagePrePublishController) aLambdaS32S0200100_18.l1).LJFF;
        PublishData publishData = (PublishData) aLambdaS32S0200100_18.l0;
        Intrinsics.checkNotNull(publishData);
        PrePublishHelper.LJI(true, null, iIntValue, true, c0t4e, C0TEN.LJIILJJIL(publishData), System.currentTimeMillis() - aLambdaS32S0200100_18.j2);
        ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniEditPagePrePublishController] StartPublish Success, publishType: ");
        sb.append(iIntValue);
        sb.append(", bizType: ");
        sb.append(((InfiniEditPagePrePublishController) aLambdaS32S0200100_18.l1).LJFF);
        sb.append(", totalCount: ");
        PublishData publishData2 = (PublishData) aLambdaS32S0200100_18.l0;
        Intrinsics.checkNotNull(publishData2);
        sb.append(C0TEN.LJIILJJIL(publishData2));
        StringBuilderCache.release(sb);
        C1G59.LJ(editPrePublish);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        List<ImageEditBean> imageAlbumItems;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS32S0200100_18.j2;
        C0THS c0ths = C0THS.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all compile success cost = ");
        sb.append(jCurrentTimeMillis);
        String strRelease = StringBuilderCache.release(sb);
        c0ths.getClass();
        C0THS.LJIIL("publish_thumbnail", strRelease);
        C23533093w.LIZ(((ImagesPublishFragment) aLambdaS32S0200100_18.l1).BV().getImageAlbumData().getImageAlbumItems().size(), jCurrentTimeMillis, "publish_thumbnail");
        if (VideoPublishEditModelExt.LJJLIIIJJI((VideoPublishEditModel) aLambdaS32S0200100_18.l0) && !((ImagesPublishFragment) aLambdaS32S0200100_18.l1).V0 && C019I.LIZ() && (imageAlbumItems = ((ImagesPublishFragment) aLambdaS32S0200100_18.l1).BV().getImageAlbumData().getImageAlbumItems()) != null && !imageAlbumItems.isEmpty()) {
            ImagesPublishFragment.ZV((ImagesPublishFragment) aLambdaS32S0200100_18.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        C0U3A c0u3aInvoke;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS32S0200100_18.j2 - ((C0U3B) aLambdaS32S0200100_18.l0).LIZ);
        creativeMobEvent.appendParam("ts_start", ((C0U3B) aLambdaS32S0200100_18.l0).LIZ);
        creativeMobEvent.appendParam("ts_end", aLambdaS32S0200100_18.j2);
        creativeMobEvent.appendParam("is_recommend", ((C0U3B) aLambdaS32S0200100_18.l0).LIZJ ? 1 : 0);
        Function0<C0U3A> function0 = ((HashTagStickerListView) aLambdaS32S0200100_18.l1).o;
        if (function0 != null && (c0u3aInvoke = function0.invoke()) != null) {
            creativeMobEvent.appendParam("content_type", c0u3aInvoke.LIZ);
            creativeMobEvent.appendParam("shoot_way", c0u3aInvoke.LIZJ);
            creativeMobEvent.appendParam("content_source", c0u3aInvoke.LIZIZ);
            creativeMobEvent.appendParam("enter_from", c0u3aInvoke.LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        ((SimpleImageTemplateComponent) aLambdaS32S0200100_18.l1).f.LIZ();
        ((Dialog) aLambdaS32S0200100_18.l0).dismiss();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save ImageTemplate failed, time cost = ");
        sb.append(System.currentTimeMillis() - aLambdaS32S0200100_18.j2);
        sb.append("ms");
        c719870S5m.LJ(StringBuilderCache.release(sb));
        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ((SimpleImageTemplateComponent) aLambdaS32S0200100_18.l1), "保存失败，请重试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS32S0200100_18.j2 - ((C772590UCg) aLambdaS32S0200100_18.l0).LIZIZ);
        creativeMobEvent.appendParam("ts_click_entrance", ((C772590UCg) aLambdaS32S0200100_18.l0).LIZIZ);
        creativeMobEvent.appendParam("ts_show", aLambdaS32S0200100_18.j2);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((GenericTemplateUIComponent) aLambdaS32S0200100_18.l1).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((GenericTemplateUIComponent) aLambdaS32S0200100_18.l1).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", C0TMK.LIZIZ(((GenericTemplateUIComponent) aLambdaS32S0200100_18.l1).getCreationData()));
        creativeMobEvent.appendParam("enter_from", ((GenericTemplateUIComponent) aLambdaS32S0200100_18.l1).getCreationData().getEditReportModel().getEnterFrom());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ((InfiniSingleVideoCompileTask) aLambdaS32S0200100_18.l1).getClass();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        long jMin = Math.min(C0LAF.LIZJ(applicationLIZIZ), Long.MAX_VALUE);
        creativeMobEvent.appendParam("compile_need_size", ((Ref.LongRef) aLambdaS32S0200100_18.l0).element);
        creativeMobEvent.appendParam("sd_available_size", aLambdaS32S0200100_18.j2);
        creativeMobEvent.appendParam("clean_size", jMin - aLambdaS32S0200100_18.j2);
        creativeMobEvent.appendParam("status", Boolean.valueOf(((InfiniSingleVideoCompileTask) aLambdaS32S0200100_18.l1).LIZLLL(((Ref.LongRef) aLambdaS32S0200100_18.l0).element, jMin)));
        creativeMobEvent.appendParam("is_infini", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0200100_18 aLambdaS32S0200100_18, Object obj) {
        int iAreEqual;
        BizData bizData;
        Map<String, String> coreTrackParams;
        String str;
        BizData bizData2;
        Map<String, String> coreTrackParams2;
        String str2;
        String shootWay;
        QuickStoryModel quickStoryModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", PublishScheduler.getCurrentPublishCreationId());
        creativeMobEvent.appendParam("duration", aLambdaS32S0200100_18.j2);
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aLambdaS32S0200100_18.l0;
        if (baseShortVideoContext != null && (quickStoryModel = baseShortVideoContext.getQuickStoryModel()) != null) {
            iAreEqual = Intrinsics.areEqual(quickStoryModel.is24Story(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        creativeMobEvent.appendParam("is_new_story", iAreEqual);
        PublishModel publishModel = (PublishModel) aLambdaS32S0200100_18.l1;
        if (publishModel != null && (shootWay = publishModel.getShootWay()) != null) {
            creativeMobEvent.appendParam("shoot_way", shootWay);
        }
        BaseShortVideoContext baseShortVideoContext2 = (BaseShortVideoContext) aLambdaS32S0200100_18.l0;
        if (baseShortVideoContext2 instanceof CreationData) {
            creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) baseShortVideoContext2));
            creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIJ((CreationData) ((BaseShortVideoContext) aLambdaS32S0200100_18.l0)));
            Creation creation = ((CreationData) ((BaseShortVideoContext) aLambdaS32S0200100_18.l0)).getCreation();
            if (creation != null && (bizData2 = creation.getBizData()) != null && (coreTrackParams2 = bizData2.getCoreTrackParams()) != null && (str2 = coreTrackParams2.get("is_from_share")) != null && C1748690vUu.LIZ(str2)) {
                creativeMobEvent.appendParam("is_from_share", str2);
            }
        } else if (baseShortVideoContext2 instanceof VideoPublishEditModel) {
            creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) baseShortVideoContext2));
            creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIIZI((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS32S0200100_18.l0)));
            Creation creation2 = ((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS32S0200100_18.l0)).getCreation();
            if (creation2 != null && (bizData = creation2.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null && (str = coreTrackParams.get("is_from_share")) != null && C1748690vUu.LIZ(str)) {
                creativeMobEvent.appendParam("is_from_share", str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0200100_18(InfiniEditPagePrePublishController infiniEditPagePrePublishController, PublishData publishData, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniEditPagePrePublishController;
        this.l0 = publishData;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0200100_18(SimpleImageTemplateComponent simpleImageTemplateComponent, Dialog dialog, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = simpleImageTemplateComponent;
        this.l0 = dialog;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS32S0200100_18) (LINE:67371015) kotlin.jvm.internal.ALambdaS32S0200100_18.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS32S0200100_18(C760830TmA c760830TmA, C760830TmA c760830TmA2, long j, Continuation<? super Unit> continuation) {
        Object obj;
        super(1);
        this.$t = continuation;
        this.l1 = c760830TmA;
        this.j2 = c760830TmA2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS32S0200100_18) (LINE:67436551) kotlin.jvm.internal.ALambdaS32S0200100_18.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS32S0200100_18(C0TJ9 c0tj9, C0TJ9<?> c0tj92, long j, TaskNavigator taskNavigator) {
        Object obj;
        super(1);
        this.$t = taskNavigator;
        this.l0 = c0tj9;
        this.j2 = c0tj92;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0200100_18(InfiniSingleVideoCompileTask infiniSingleVideoCompileTask, Ref.LongRef longRef, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniSingleVideoCompileTask;
        this.l0 = longRef;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0200100_18(long j, C0U3B c0u3b, HashTagStickerListView hashTagStickerListView, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = c0u3b;
        this.l1 = hashTagStickerListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0200100_18(long j, ImagesPublishFragment imagesPublishFragment, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = imagesPublishFragment;
        this.l0 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0200100_18(long j, C772590UCg c772590UCg, GenericTemplateUIComponent genericTemplateUIComponent, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = c772590UCg;
        this.l1 = genericTemplateUIComponent;
    }
}
