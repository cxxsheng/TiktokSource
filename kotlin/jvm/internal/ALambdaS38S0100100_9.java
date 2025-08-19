package kotlin.jvm.internal;

import X.C0TFK;
import X.C417680GJf;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCEstimateTime;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS38S0100100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = refactorEditBeautyMobImpl;
        this.j1 = j;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        List<AIGCEstimateTime> list;
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        C417680GJf c417680GJf = ((UnifyAIGCEditLoadingUIComponent) aLambdaS38S0100100_9.l0).H;
        if (c417680GJf != null && (list = c417680GJf.LJI) != null) {
            list.add(new AIGCEstimateTime(Long.valueOf(C0TFK.LIZ()), Long.valueOf(aLambdaS38S0100100_9.j1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS38S0100100_9.l0).LJJIII());
        creativeMobEvent.appendParam("duration", aLambdaS38S0100100_9.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((RefactorEditBeautyMobImpl) aLambdaS38S0100100_9.l0).LIZ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((RefactorEditBeautyMobImpl) aLambdaS38S0100100_9.l0).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS38S0100100_9.j1);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS38S0100100_9.l0).LIZ.getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS38S0100100_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS38S0100100_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS38S0100100_9.l0));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS38S0100100_9.l0));
        MobUtilsKt.LJJIJLIJ((VideoPublishEditModel) aLambdaS38S0100100_9.l0, creativeMobEvent);
        creativeMobEvent.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ((VideoPublishEditModel) aLambdaS38S0100100_9.l0));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS38S0100100_9.l0));
        creativeMobEvent.appendParam("enter_method", ((VideoPublishEditModel) aLambdaS38S0100100_9.l0).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("duration", aLambdaS38S0100100_9.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", SystemClock.uptimeMillis() - aLambdaS38S0100100_9.j1);
        String str = ((MvDetailActivity) aLambdaS38S0100100_9.l0).F;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("category_name", str);
        Object obj2 = ((MvDetailActivity) aLambdaS38S0100100_9.l0).B;
        int size = -1;
        if (obj2 == null) {
            obj2 = -1;
        }
        creativeMobEvent.appendParam("category_id", obj2);
        creativeMobEvent.appendParam(MiPushMessage.KEY_CONTENT, "feed");
        ArrayList<NewMvItem> arrayList = ((MvDetailActivity) aLambdaS38S0100100_9.l0).s;
        if (arrayList != null) {
            size = arrayList.size();
        }
        creativeMobEvent.appendParam("count", size);
        creativeMobEvent.appendParam("type", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        Integer numValueOf;
        EditReportModel editReportModel;
        EditContextModel editContextModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS38S0100100_9.j1);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS38S0100100_9.l0;
        String shootWay = null;
        if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
            numValueOf = Integer.valueOf(editContextModel.getVideoType());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("video_type", numValueOf);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS38S0100100_9.l0;
        if (videoPublishEditModel2 != null && (editReportModel = videoPublishEditModel2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        }
        creativeMobEvent.appendParam("enter_from", shootWay);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        Integer numValueOf;
        EditReportModel editReportModel;
        EditContextModel editContextModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS38S0100100_9.j1);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS38S0100100_9.l0;
        String shootWay = null;
        if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
            numValueOf = Integer.valueOf(editContextModel.getVideoType());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("video_type", numValueOf);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS38S0100100_9.l0;
        if (videoPublishEditModel2 != null && (editReportModel = videoPublishEditModel2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        }
        creativeMobEvent.appendParam("enter_from", shootWay);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        Integer numValueOf;
        EditReportModel editReportModel;
        EditContextModel editContextModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS38S0100100_9.j1);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS38S0100100_9.l0;
        String shootWay = null;
        if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
            numValueOf = Integer.valueOf(editContextModel.getVideoType());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("video_type", numValueOf);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS38S0100100_9.l0;
        if (videoPublishEditModel2 != null && (editReportModel = videoPublishEditModel2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        }
        creativeMobEvent.appendParam("enter_from", shootWay);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        Integer numValueOf;
        ContextModel context;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS38S0100100_9.j1);
        AwemeDraftModel awemeDraftModelLJJIJ = ((AwemeDraft) aLambdaS38S0100100_9.l0).LJJIJ();
        if (awemeDraftModelLJJIJ != null && (context = awemeDraftModelLJJIJ.getContext()) != null) {
            numValueOf = Integer.valueOf(context.getVideoType());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("video_type", numValueOf);
        creativeMobEvent.appendParam("enter_from", ((AwemeDraft) aLambdaS38S0100100_9.l0).LJLZ());
        creativeMobEvent.appendParam("content_type", ((AwemeDraft) aLambdaS38S0100100_9.l0).LJJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS38S0100100_9 aLambdaS38S0100100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS38S0100100_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS38S0100100_9.l0));
        creativeMobEvent.appendParam("duration", aLambdaS38S0100100_9.j1);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS38S0100100_9.l0).getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1 A[PHI: r7 r8 r9
      0x00d1: PHI (r7v3 java.lang.Integer) = (r7v2 java.lang.Integer), (r7v5 java.lang.Integer), (r7v5 java.lang.Integer) binds: [B:38:0x00cd, B:17:0x004a, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String), (r8v5 java.lang.String) binds: [B:38:0x00cd, B:17:0x004a, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String), (r9v4 java.lang.String) binds: [B:38:0x00cd, B:17:0x004a, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0103 A[PHI: r13 r14
      0x0103: PHI (r13v4 java.lang.Long) = (r13v1 java.lang.Long), (r13v5 java.lang.Long) binds: [B:83:0x0159, B:54:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r14v3 java.lang.Integer) = (r14v0 java.lang.Integer), (r14v4 java.lang.Integer) binds: [B:83:0x0159, B:54:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014c A[PHI: r16
      0x014c: PHI (r16v1 java.lang.Integer) = (r16v0 java.lang.Integer), (r16v5 java.lang.Integer) binds: [B:73:0x0149, B:65:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0151 A[PHI: r16 r17
      0x0151: PHI (r16v2 java.lang.Integer) = (r16v1 java.lang.Integer), (r16v4 java.lang.Integer) binds: [B:76:0x014e, B:68:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r17v1 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String) binds: [B:76:0x014e, B:68:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0158 A[PHI: r13
      0x0158: PHI (r13v1 java.lang.Long) = (r13v0 java.lang.Long), (r13v5 java.lang.Long), (r13v5 java.lang.Long) binds: [B:80:0x0155, B:51:0x00f5, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015c A[PHI: r13 r14
      0x015c: PHI (r13v2 java.lang.Long) = (r13v1 java.lang.Long), (r13v4 java.lang.Long), (r13v4 java.lang.Long) binds: [B:83:0x0159, B:56:0x0107, B:58:0x010f] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r14v1 java.lang.Integer) = (r14v0 java.lang.Integer), (r14v3 java.lang.Integer), (r14v3 java.lang.Integer) binds: [B:83:0x0159, B:56:0x0107, B:58:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS38S0100100_9 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS38S0100100_9.invoke$0(kotlin.jvm.internal.ALambdaS38S0100100_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0186 A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14 r15 r16
      0x0186: PHI (r6v11 java.lang.Integer) = (r6v10 java.lang.Integer), (r6v13 java.lang.Integer), (r6v13 java.lang.Integer), (r6v13 java.lang.Integer) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r7v11 java.lang.String) = (r7v10 java.lang.String), (r7v13 java.lang.String), (r7v13 java.lang.String), (r7v13 java.lang.String) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r8v10 java.lang.String) = (r8v9 java.lang.String), (r8v12 java.lang.String), (r8v12 java.lang.String), (r8v12 java.lang.String) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r9v9 java.lang.Integer) = (r9v8 java.lang.Integer), (r9v11 java.lang.Integer), (r9v11 java.lang.Integer), (r9v11 java.lang.Integer) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r10v7 java.lang.Integer) = (r10v6 java.lang.Integer), (r10v9 java.lang.Integer), (r10v9 java.lang.Integer), (r10v9 java.lang.Integer) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r11v6 java.util.ArrayList) = (r11v5 java.util.ArrayList), (r11v8 java.util.ArrayList), (r11v8 java.util.ArrayList), (r11v8 java.util.ArrayList) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r12v5 java.lang.Long) = (r12v4 java.lang.Long), (r12v7 java.lang.Long), (r12v7 java.lang.Long), (r12v7 java.lang.Long) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r13v4 java.lang.Integer) = (r13v3 java.lang.Integer), (r13v6 java.lang.Integer), (r13v6 java.lang.Integer), (r13v6 java.lang.Integer) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r14v3 java.lang.String) = (r14v2 java.lang.String), (r14v5 java.lang.String), (r14v5 java.lang.String), (r14v5 java.lang.String) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r15v2 java.lang.Integer) = (r15v1 java.lang.Integer), (r15v4 java.lang.Integer), (r15v4 java.lang.Integer), (r15v4 java.lang.Integer) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]
      0x0186: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v3 java.lang.String), (r16v3 java.lang.String), (r16v3 java.lang.String) binds: [B:100:0x0183, B:79:0x014e, B:81:0x0156, B:83:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[PHI: r6 r7 r8 r9 r10
      0x005a: PHI (r6v19 java.lang.Integer) = (r6v4 java.lang.Integer), (r6v20 java.lang.Integer) binds: [B:45:0x00d9, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r7v19 java.lang.String) = (r7v4 java.lang.String), (r7v20 java.lang.String) binds: [B:45:0x00d9, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r8v18 java.lang.String) = (r8v3 java.lang.String), (r8v19 java.lang.String) binds: [B:45:0x00d9, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r9v17 java.lang.Integer) = (r9v2 java.lang.Integer), (r9v18 java.lang.Integer) binds: [B:45:0x00d9, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r10v15 java.lang.Integer) = (r10v0 java.lang.Integer), (r10v16 java.lang.Integer) binds: [B:45:0x00d9, B:18:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3 A[PHI: r6 r7 r8
      0x00d3: PHI (r6v3 java.lang.Integer) = (r6v2 java.lang.Integer), (r6v21 java.lang.Integer), (r6v21 java.lang.Integer) binds: [B:39:0x00cf, B:10:0x0036, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00d3: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v21 java.lang.String), (r7v21 java.lang.String) binds: [B:39:0x00cf, B:10:0x0036, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00d3: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v20 java.lang.String), (r8v20 java.lang.String) binds: [B:39:0x00cf, B:10:0x0036, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8 A[PHI: r6 r7 r8 r9
      0x00d8: PHI (r6v4 java.lang.Integer) = (r6v3 java.lang.Integer), (r6v20 java.lang.Integer), (r6v20 java.lang.Integer) binds: [B:42:0x00d4, B:15:0x0048, B:17:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v20 java.lang.String), (r7v20 java.lang.String) binds: [B:42:0x00d4, B:15:0x0048, B:17:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v19 java.lang.String), (r8v19 java.lang.String) binds: [B:42:0x00d4, B:15:0x0048, B:17:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r9v2 java.lang.Integer) = (r9v1 java.lang.Integer), (r9v18 java.lang.Integer), (r9v18 java.lang.Integer) binds: [B:42:0x00d4, B:15:0x0048, B:17:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd A[PHI: r6 r7 r8 r9 r10
      0x00dd: PHI (r6v5 java.lang.Integer) = (r6v4 java.lang.Integer), (r6v19 java.lang.Integer), (r6v19 java.lang.Integer), (r6v19 java.lang.Integer) binds: [B:45:0x00d9, B:20:0x005e, B:22:0x0066, B:24:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r7v5 java.lang.String) = (r7v4 java.lang.String), (r7v19 java.lang.String), (r7v19 java.lang.String), (r7v19 java.lang.String) binds: [B:45:0x00d9, B:20:0x005e, B:22:0x0066, B:24:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v18 java.lang.String), (r8v18 java.lang.String), (r8v18 java.lang.String) binds: [B:45:0x00d9, B:20:0x005e, B:22:0x0066, B:24:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r9v3 java.lang.Integer) = (r9v2 java.lang.Integer), (r9v17 java.lang.Integer), (r9v17 java.lang.Integer), (r9v17 java.lang.Integer) binds: [B:45:0x00d9, B:20:0x005e, B:22:0x0066, B:24:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r10v1 java.lang.Integer) = (r10v0 java.lang.Integer), (r10v15 java.lang.Integer), (r10v15 java.lang.Integer), (r10v15 java.lang.Integer) binds: [B:45:0x00d9, B:20:0x005e, B:22:0x0066, B:24:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2 A[PHI: r6 r7 r8 r9 r10 r11 r12
      0x00f2: PHI (r6v17 java.lang.Integer) = (r6v6 java.lang.Integer), (r6v18 java.lang.Integer) binds: [B:88:0x0171, B:53:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r7v17 java.lang.String) = (r7v6 java.lang.String), (r7v18 java.lang.String) binds: [B:88:0x0171, B:53:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r8v16 java.lang.String) = (r8v5 java.lang.String), (r8v17 java.lang.String) binds: [B:88:0x0171, B:53:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r9v15 java.lang.Integer) = (r9v4 java.lang.Integer), (r9v16 java.lang.Integer) binds: [B:88:0x0171, B:53:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r10v13 java.lang.Integer) = (r10v2 java.lang.Integer), (r10v14 java.lang.Integer) binds: [B:88:0x0171, B:53:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r11v12 java.util.ArrayList) = (r11v1 java.util.ArrayList), (r11v13 java.util.ArrayList) binds: [B:88:0x0171, B:53:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r12v11 java.lang.Long) = (r12v0 java.lang.Long), (r12v12 java.lang.Long) binds: [B:88:0x0171, B:53:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0116 A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14
      0x0116: PHI (r6v15 java.lang.Integer) = (r6v8 java.lang.Integer), (r6v16 java.lang.Integer) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r7v15 java.lang.String) = (r7v8 java.lang.String), (r7v16 java.lang.String) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r8v14 java.lang.String) = (r8v7 java.lang.String), (r8v15 java.lang.String) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r9v13 java.lang.Integer) = (r9v6 java.lang.Integer), (r9v14 java.lang.Integer) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r10v11 java.lang.Integer) = (r10v4 java.lang.Integer), (r10v12 java.lang.Integer) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r11v10 java.util.ArrayList) = (r11v3 java.util.ArrayList), (r11v11 java.util.ArrayList) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r12v9 java.lang.Long) = (r12v2 java.lang.Long), (r12v10 java.lang.Long) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r13v8 java.lang.Integer) = (r13v1 java.lang.Integer), (r13v9 java.lang.Integer) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r14v7 java.lang.String) = (r14v0 java.lang.String), (r14v8 java.lang.String) binds: [B:94:0x017a, B:63:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014a A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14 r15 r16
      0x014a: PHI (r6v13 java.lang.Integer) = (r6v10 java.lang.Integer), (r6v14 java.lang.Integer) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r7v13 java.lang.String) = (r7v10 java.lang.String), (r7v14 java.lang.String) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r8v12 java.lang.String) = (r8v9 java.lang.String), (r8v13 java.lang.String) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r9v11 java.lang.Integer) = (r9v8 java.lang.Integer), (r9v12 java.lang.Integer) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r10v9 java.lang.Integer) = (r10v6 java.lang.Integer), (r10v10 java.lang.Integer) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r11v8 java.util.ArrayList) = (r11v5 java.util.ArrayList), (r11v9 java.util.ArrayList) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r12v7 java.lang.Long) = (r12v4 java.lang.Long), (r12v8 java.lang.Long) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r13v6 java.lang.Integer) = (r13v3 java.lang.Integer), (r13v7 java.lang.Integer) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r14v5 java.lang.String) = (r14v2 java.lang.String), (r14v6 java.lang.String) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r15v4 java.lang.Integer) = (r15v1 java.lang.Integer), (r15v5 java.lang.Integer) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]
      0x014a: PHI (r16v3 java.lang.String) = (r16v0 java.lang.String), (r16v4 java.lang.String) binds: [B:100:0x0183, B:77:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0170 A[PHI: r6 r7 r8 r9 r10 r11
      0x0170: PHI (r6v6 java.lang.Integer) = (r6v5 java.lang.Integer), (r6v18 java.lang.Integer), (r6v18 java.lang.Integer) binds: [B:48:0x00de, B:50:0x00e4, B:52:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r7v6 java.lang.String) = (r7v5 java.lang.String), (r7v18 java.lang.String), (r7v18 java.lang.String) binds: [B:48:0x00de, B:50:0x00e4, B:52:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r8v5 java.lang.String) = (r8v4 java.lang.String), (r8v17 java.lang.String), (r8v17 java.lang.String) binds: [B:48:0x00de, B:50:0x00e4, B:52:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r9v4 java.lang.Integer) = (r9v3 java.lang.Integer), (r9v16 java.lang.Integer), (r9v16 java.lang.Integer) binds: [B:48:0x00de, B:50:0x00e4, B:52:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r10v2 java.lang.Integer) = (r10v1 java.lang.Integer), (r10v14 java.lang.Integer), (r10v14 java.lang.Integer) binds: [B:48:0x00de, B:50:0x00e4, B:52:0x00ec] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r11v1 java.util.ArrayList) = (r11v0 java.util.ArrayList), (r11v13 java.util.ArrayList), (r11v13 java.util.ArrayList) binds: [B:48:0x00de, B:50:0x00e4, B:52:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0175 A[PHI: r6 r7 r8 r9 r10 r11 r12
      0x0175: PHI (r6v7 java.lang.Integer) = (r6v6 java.lang.Integer), (r6v17 java.lang.Integer), (r6v17 java.lang.Integer) binds: [B:88:0x0171, B:55:0x00f6, B:57:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r7v7 java.lang.String) = (r7v6 java.lang.String), (r7v17 java.lang.String), (r7v17 java.lang.String) binds: [B:88:0x0171, B:55:0x00f6, B:57:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r8v6 java.lang.String) = (r8v5 java.lang.String), (r8v16 java.lang.String), (r8v16 java.lang.String) binds: [B:88:0x0171, B:55:0x00f6, B:57:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r9v5 java.lang.Integer) = (r9v4 java.lang.Integer), (r9v15 java.lang.Integer), (r9v15 java.lang.Integer) binds: [B:88:0x0171, B:55:0x00f6, B:57:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r10v3 java.lang.Integer) = (r10v2 java.lang.Integer), (r10v13 java.lang.Integer), (r10v13 java.lang.Integer) binds: [B:88:0x0171, B:55:0x00f6, B:57:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r11v2 java.util.ArrayList) = (r11v1 java.util.ArrayList), (r11v12 java.util.ArrayList), (r11v12 java.util.ArrayList) binds: [B:88:0x0171, B:55:0x00f6, B:57:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r12v1 java.lang.Long) = (r12v0 java.lang.Long), (r12v11 java.lang.Long), (r12v11 java.lang.Long) binds: [B:88:0x0171, B:55:0x00f6, B:57:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0179 A[PHI: r6 r7 r8 r9 r10 r11 r12 r13
      0x0179: PHI (r6v8 java.lang.Integer) = (r6v7 java.lang.Integer), (r6v16 java.lang.Integer), (r6v16 java.lang.Integer) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r7v8 java.lang.String) = (r7v7 java.lang.String), (r7v16 java.lang.String), (r7v16 java.lang.String) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r8v7 java.lang.String) = (r8v6 java.lang.String), (r8v15 java.lang.String), (r8v15 java.lang.String) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r9v6 java.lang.Integer) = (r9v5 java.lang.Integer), (r9v14 java.lang.Integer), (r9v14 java.lang.Integer) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r10v4 java.lang.Integer) = (r10v3 java.lang.Integer), (r10v12 java.lang.Integer), (r10v12 java.lang.Integer) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r11v3 java.util.ArrayList) = (r11v2 java.util.ArrayList), (r11v11 java.util.ArrayList), (r11v11 java.util.ArrayList) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r12v2 java.lang.Long) = (r12v1 java.lang.Long), (r12v10 java.lang.Long), (r12v10 java.lang.Long) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0179: PHI (r13v1 java.lang.Integer) = (r13v0 java.lang.Integer), (r13v9 java.lang.Integer), (r13v9 java.lang.Integer) binds: [B:91:0x0176, B:60:0x0108, B:62:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017d A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14
      0x017d: PHI (r6v9 java.lang.Integer) = (r6v8 java.lang.Integer), (r6v15 java.lang.Integer), (r6v15 java.lang.Integer), (r6v15 java.lang.Integer) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r7v9 java.lang.String) = (r7v8 java.lang.String), (r7v15 java.lang.String), (r7v15 java.lang.String), (r7v15 java.lang.String) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r8v8 java.lang.String) = (r8v7 java.lang.String), (r8v14 java.lang.String), (r8v14 java.lang.String), (r8v14 java.lang.String) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r9v7 java.lang.Integer) = (r9v6 java.lang.Integer), (r9v13 java.lang.Integer), (r9v13 java.lang.Integer), (r9v13 java.lang.Integer) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r10v5 java.lang.Integer) = (r10v4 java.lang.Integer), (r10v11 java.lang.Integer), (r10v11 java.lang.Integer), (r10v11 java.lang.Integer) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r11v4 java.util.ArrayList) = (r11v3 java.util.ArrayList), (r11v10 java.util.ArrayList), (r11v10 java.util.ArrayList), (r11v10 java.util.ArrayList) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r12v3 java.lang.Long) = (r12v2 java.lang.Long), (r12v9 java.lang.Long), (r12v9 java.lang.Long), (r12v9 java.lang.Long) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r13v2 java.lang.Integer) = (r13v1 java.lang.Integer), (r13v8 java.lang.Integer), (r13v8 java.lang.Integer), (r13v8 java.lang.Integer) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v7 java.lang.String), (r14v7 java.lang.String), (r14v7 java.lang.String) binds: [B:94:0x017a, B:65:0x011a, B:67:0x0122, B:69:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0181 A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14 r15
      0x0181: PHI (r6v10 java.lang.Integer) = (r6v9 java.lang.Integer), (r6v14 java.lang.Integer), (r6v14 java.lang.Integer), (r6v14 java.lang.Integer) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r7v10 java.lang.String) = (r7v9 java.lang.String), (r7v14 java.lang.String), (r7v14 java.lang.String), (r7v14 java.lang.String) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r8v9 java.lang.String) = (r8v8 java.lang.String), (r8v13 java.lang.String), (r8v13 java.lang.String), (r8v13 java.lang.String) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r9v8 java.lang.Integer) = (r9v7 java.lang.Integer), (r9v12 java.lang.Integer), (r9v12 java.lang.Integer), (r9v12 java.lang.Integer) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r10v6 java.lang.Integer) = (r10v5 java.lang.Integer), (r10v10 java.lang.Integer), (r10v10 java.lang.Integer), (r10v10 java.lang.Integer) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r11v5 java.util.ArrayList) = (r11v4 java.util.ArrayList), (r11v9 java.util.ArrayList), (r11v9 java.util.ArrayList), (r11v9 java.util.ArrayList) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r12v4 java.lang.Long) = (r12v3 java.lang.Long), (r12v8 java.lang.Long), (r12v8 java.lang.Long), (r12v8 java.lang.Long) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r13v3 java.lang.Integer) = (r13v2 java.lang.Integer), (r13v7 java.lang.Integer), (r13v7 java.lang.Integer), (r13v7 java.lang.Integer) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v6 java.lang.String), (r14v6 java.lang.String), (r14v6 java.lang.String) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x0181: PHI (r15v1 java.lang.Integer) = (r15v0 java.lang.Integer), (r15v5 java.lang.Integer), (r15v5 java.lang.Integer), (r15v5 java.lang.Integer) binds: [B:97:0x017e, B:72:0x0136, B:74:0x013e, B:76:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS38S0100100_9 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS38S0100100_9.invoke$1(kotlin.jvm.internal.ALambdaS38S0100100_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(long j, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = videoPublishEditModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS38S0100100_9) (LINE:50528259) kotlin.jvm.internal.ALambdaS38S0100100_9.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS38S0100100_9) (LINE:50528261) kotlin.jvm.internal.ALambdaS38S0100100_9.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS38S0100100_9, kotlin.jvm.internal.Lambda] */
    public ALambdaS38S0100100_9(long j, long j2, Continuation<? super IAIGCLoraService.MultiPortraitTaskDetail> continuation) {
        long j3;
        Object obj;
        lambda.$t = continuation;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(long j, AwemeDraft awemeDraft, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(long j, MvDetailActivity mvDetailActivity, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = mvDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = unifyAIGCEditLoadingUIComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(CreationData creationData, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(AwemeDraft awemeDraft, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeDraft;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0100100_9(VideoPublishEditModel videoPublishEditModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.j1 = j;
    }
}
