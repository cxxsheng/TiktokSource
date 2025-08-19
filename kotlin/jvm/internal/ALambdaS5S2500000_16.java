package kotlin.jvm.internal;

import X.C0TM6;
import X.C500380Jd3;
import android.text.TextUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VECameraFrameTime;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS5S2500000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2500000_16 aLambdaS5S2500000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS5S2500000_16.s1);
        creativeMobEvent.appendParam("btn_type", aLambdaS5S2500000_16.s0);
        creativeMobEvent.appendParam("beautify_name_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l6));
        creativeMobEvent.appendParam("beautify_id_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l5));
        creativeMobEvent.appendParam("beautify_name_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l3));
        creativeMobEvent.appendParam("beautify_id_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l2));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS5S2500000_16.l4));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS5S2500000_16.l4));
        String creationId = ((CreationData) aLambdaS5S2500000_16.l4).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS5S2500000_16.l4).getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S2500000_16 aLambdaS5S2500000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS5S2500000_16.s1);
        creativeMobEvent.appendParam("btn_type", aLambdaS5S2500000_16.s0);
        creativeMobEvent.appendParam("beautify_name_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l5));
        creativeMobEvent.appendParam("beautify_id_parent", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l4));
        creativeMobEvent.appendParam("beautify_name_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l3));
        creativeMobEvent.appendParam("beautify_id_child", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (List) aLambdaS5S2500000_16.l2));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((RefactorEditBeautyMobImpl) aLambdaS5S2500000_16.l6).LIZ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((RefactorEditBeautyMobImpl) aLambdaS5S2500000_16.l6).LIZ));
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS5S2500000_16.l6).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS5S2500000_16.l6).LIZ.getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS5S2500000_16 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S2500000_16.invoke$0(kotlin.jvm.internal.ALambdaS5S2500000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S2500000_16(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, CreationData creationData) {
        super(1);
        this.$t = creationData;
        this.s1 = str;
        this.s0 = str2;
        this.l6 = str3;
        this.l5 = list;
        this.l3 = list2;
        this.l2 = list3;
        this.l4 = list4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S2500000_16(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, RefactorEditBeautyMobImpl refactorEditBeautyMobImpl) {
        super(1);
        this.$t = refactorEditBeautyMobImpl;
        this.s1 = str;
        this.s0 = str2;
        this.l5 = str3;
        this.l4 = list;
        this.l3 = list2;
        this.l2 = list3;
        this.l6 = list4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2500000_16(ObjectContainer objectContainer, String str, Effect effect, C0TM6 c0tm6, String str2, VECameraFrameTime vECameraFrameTime, Long l, int i) {
        super(1);
        this.$t = i;
        this.l5 = objectContainer;
        this.s1 = str;
        this.l6 = effect;
        this.l4 = c0tm6;
        this.s0 = str2;
        this.l3 = vECameraFrameTime;
        this.l2 = l;
    }
}
