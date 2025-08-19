package kotlin.jvm.internal;

import X.C1391640mD1;
import X.C500380Jd3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS2S0302000_16 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0302000_16 aLambdaS2S0302000_16, Object obj) {
        String name;
        String strLJI;
        String name2;
        Effect effect;
        Effect effect2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS2S0302000_16.l1;
        String strLJI2 = null;
        if (c1391640mD1 != null && (effect2 = c1391640mD1.LIZ) != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        creativeMobEvent.appendParam("beautify_name_parent", name);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS2S0302000_16.l1;
        if (c1391640mD12 != null) {
            strLJI = c1391640mD12.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("beautify_id_parent", strLJI);
        C1391640mD1 c1391640mD13 = (C1391640mD1) aLambdaS2S0302000_16.l0;
        if (c1391640mD13 != null && (effect = c1391640mD13.LIZ) != null) {
            name2 = effect.getName();
        } else {
            name2 = null;
        }
        creativeMobEvent.appendParam("beautify_name_child", name2);
        C1391640mD1 c1391640mD14 = (C1391640mD1) aLambdaS2S0302000_16.l0;
        if (c1391640mD14 != null) {
            strLJI2 = c1391640mD14.LJI();
        }
        creativeMobEvent.appendParam("beautify_id_child", strLJI2);
        creativeMobEvent.appendParam("pre_value", aLambdaS2S0302000_16.i4);
        creativeMobEvent.appendParam("value", aLambdaS2S0302000_16.i3);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS2S0302000_16.l2));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS2S0302000_16.l2));
        String creationId = ((CreationData) aLambdaS2S0302000_16.l2).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS2S0302000_16.l2).getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0302000_16 aLambdaS2S0302000_16, Object obj) {
        String name;
        String strLJI;
        String name2;
        Effect effect;
        Effect effect2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS2S0302000_16.l1;
        String strLJI2 = null;
        if (c1391640mD1 != null && (effect2 = c1391640mD1.LIZ) != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        creativeMobEvent.appendParam("beautify_name_parent", name);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS2S0302000_16.l1;
        if (c1391640mD12 != null) {
            strLJI = c1391640mD12.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("beautify_id_parent", strLJI);
        C1391640mD1 c1391640mD13 = (C1391640mD1) aLambdaS2S0302000_16.l0;
        if (c1391640mD13 != null && (effect = c1391640mD13.LIZ) != null) {
            name2 = effect.getName();
        } else {
            name2 = null;
        }
        creativeMobEvent.appendParam("beautify_name_child", name2);
        C1391640mD1 c1391640mD14 = (C1391640mD1) aLambdaS2S0302000_16.l0;
        if (c1391640mD14 != null) {
            strLJI2 = c1391640mD14.LJI();
        }
        creativeMobEvent.appendParam("beautify_id_child", strLJI2);
        creativeMobEvent.appendParam("pre_value", aLambdaS2S0302000_16.i4);
        creativeMobEvent.appendParam("value", aLambdaS2S0302000_16.i3);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((RefactorEditBeautyMobImpl) aLambdaS2S0302000_16.l2).LIZ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((RefactorEditBeautyMobImpl) aLambdaS2S0302000_16.l2).LIZ));
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS2S0302000_16.l2).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS2S0302000_16.l2).LIZ.getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0302000_16(C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12, int i, int i2, CreationData creationData, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = c1391640mD1;
        this.l0 = c1391640mD12;
        this.i4 = i;
        this.i3 = i2;
        this.l2 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0302000_16(C1391640mD1 c1391640mD1, C1391640mD1 c1391640mD12, int i, int i2, RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = c1391640mD1;
        this.l0 = c1391640mD12;
        this.i4 = i;
        this.i3 = i2;
        this.l2 = refactorEditBeautyMobImpl;
    }
}
