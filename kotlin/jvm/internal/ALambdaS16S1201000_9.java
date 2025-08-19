package kotlin.jvm.internal;

import X.C0GKC;
import X.C1G4J;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.modules.relatedList.preload.RVListPreloadManager;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public class ALambdaS16S1201000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1201000_9 aLambdaS16S1201000_9, Object obj) {
        Aweme aweme = (Aweme) obj;
        AwemeService.LJIJI().LLIIIZ(aweme);
        Aweme aweme2 = (Aweme) aLambdaS16S1201000_9.l1;
        Intrinsics.checkNotNull(aweme);
        RVListPreloadManager.LIZ(aweme2, aweme, (Map) aLambdaS16S1201000_9.l2, aLambdaS16S1201000_9.s0, aLambdaS16S1201000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1201000_9 aLambdaS16S1201000_9, Object obj) {
        Aweme aweme = (Aweme) obj;
        AwemeService.LJIJI().LLIIIZ(aweme);
        Aweme aweme2 = (Aweme) aLambdaS16S1201000_9.l1;
        Intrinsics.checkNotNull(aweme);
        RVListPreloadManager.LIZ(aweme2, aweme, (Map) aLambdaS16S1201000_9.l2, aLambdaS16S1201000_9.s0, aLambdaS16S1201000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S1201000_9 aLambdaS16S1201000_9, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aLambdaS16S1201000_9.l2;
        MapModeKtxKt.runOnUiThread(unifyAIGCEditMainComponent, 0L, new ALambdaS79S1300000_9(unifyAIGCEditMainComponent, (UnifyAIGCEditMainComponent) effect, (Effect) aLambdaS16S1201000_9.s0, (String) aLambdaS16S1201000_9.l1, (Function1<? super Effect, Unit>) 5));
        C0GKC.LIZJ(aLambdaS16S1201000_9.i3, ((UnifyAIGCEditMainComponent) aLambdaS16S1201000_9.l2).C, aLambdaS16S1201000_9.s0, null, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS16S1201000_9 aLambdaS16S1201000_9, Object obj) {
        String msg;
        ExceptionResult exceptionResult = (ExceptionResult) obj;
        Integer numValueOf = null;
        MapModeKtxKt.runOnUiThread((UnifyAIGCEditMainComponent) aLambdaS16S1201000_9.l2, 0L, new ALambdaS138S1200000_9(aLambdaS16S1201000_9.s0, (String) exceptionResult, (ExceptionResult) aLambdaS16S1201000_9.l1, (Function0<Unit>) 15));
        String str = aLambdaS16S1201000_9.s0;
        int i = aLambdaS16S1201000_9.i3;
        long j = ((UnifyAIGCEditMainComponent) aLambdaS16S1201000_9.l2).C;
        if (exceptionResult != null) {
            numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
            msg = exceptionResult.getMsg();
        } else {
            msg = null;
        }
        C0GKC.LIZJ(i, j, str, numValueOf, msg, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S1201000_9 aLambdaS16S1201000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String strLIZIZ = C1G4J.LIZIZ((TagInteractionStickerStruct) aLambdaS16S1201000_9.l2);
        creativeMobEvent.appendParam("tag_type", aLambdaS16S1201000_9.s0);
        creativeMobEvent.appendParam("tag_id", strLIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS16S1201000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS16S1201000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS16S1201000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS16S1201000_9.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS16S1201000_9.l1));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS16S1201000_9.l1).getImageAlbumData().getImageAlbumItems().size());
        creativeMobEvent.appendParam("pic_location", aLambdaS16S1201000_9.i3 + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S1201000_9 aLambdaS16S1201000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String strLIZIZ = C1G4J.LIZIZ((TagInteractionStickerStruct) aLambdaS16S1201000_9.l2);
        creativeMobEvent.appendParam("tag_type", aLambdaS16S1201000_9.s0);
        creativeMobEvent.appendParam("tag_id", strLIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS16S1201000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS16S1201000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS16S1201000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS16S1201000_9.l1));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS16S1201000_9.l1));
        creativeMobEvent.appendParam("pic_cnt", ((VideoPublishEditModel) aLambdaS16S1201000_9.l1).getImageAlbumData().getImageAlbumItems().size());
        creativeMobEvent.appendParam("pic_location", aLambdaS16S1201000_9.i3 + 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS16S1201000_9 r43, java.lang.Object r44) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS16S1201000_9.invoke$2(kotlin.jvm.internal.ALambdaS16S1201000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1201000_9(Aweme aweme, Aweme aweme2, Map<String, ? extends Object> map, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l2 = aweme2;
        this.s0 = map;
        this.i3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1201000_9(UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, UnifyAIGCEditMainComponent unifyAIGCEditMainComponent2, String str, int i, Function1<? super Effect, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = unifyAIGCEditMainComponent;
        this.s0 = unifyAIGCEditMainComponent2;
        this.i3 = str;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1201000_9(UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, UnifyAIGCEditMainComponent unifyAIGCEditMainComponent2, String str, int i, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = unifyAIGCEditMainComponent;
        this.s0 = unifyAIGCEditMainComponent2;
        this.i3 = str;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1201000_9(TagInteractionStickerStruct tagInteractionStickerStruct, String str, VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = tagInteractionStickerStruct;
        this.s0 = str;
        this.l1 = videoPublishEditModel;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S1201000_9(String str, String str2, Function2<? super AICreationTaskInfo, ? super AigcProcessTaskInfoResponse, Unit> function2, int i, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.i3 = function2;
        this.l1 = i;
    }
}
