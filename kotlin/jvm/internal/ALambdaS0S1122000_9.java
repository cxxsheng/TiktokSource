package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S1122000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l1;
    public String s0;
    public boolean z2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1122000_9 aLambdaS0S1122000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S1122000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S1122000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S1122000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S1122000_9.l1));
        int i = 1;
        if (aLambdaS0S1122000_9.i5 + aLambdaS0S1122000_9.i4 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1122000_9.i4);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1122000_9.i5);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S1122000_9.s0);
        if (aLambdaS0S1122000_9.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_text_template_used", str);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S1122000_9.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1122000_9 aLambdaS0S1122000_9, Object obj) {
        String effectListString;
        Object obj2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InfiniEditEffectData editPageEffectData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) ((CreationData) aLambdaS0S1122000_9.l1).getEditorData().getPackData())).getEditPageEffectData();
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = null;
        if (editPageEffectData != null) {
            editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
        }
        Pair[] pairArr = new Pair[7];
        String shootWay = ((CreationData) aLambdaS0S1122000_9.l1).getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[0] = TuplesKt.to("shoot_way", shootWay);
        pairArr[1] = TuplesKt.to("enter_from", "video_edit_page");
        String str2 = aLambdaS0S1122000_9.s0;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        } else if (editPageSlideEffectMobModel != null && (effectListString = editPageSlideEffectMobModel.getEffectListString()) != null) {
            str = effectListString;
        }
        pairArr[2] = TuplesKt.to("prop_id", str);
        pairArr[3] = TuplesKt.to("impr_position", String.valueOf(aLambdaS0S1122000_9.i4));
        boolean z = aLambdaS0S1122000_9.z3;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("is_user_tray", obj2);
        if (!aLambdaS0S1122000_9.z2) {
            str3 = "0";
        }
        pairArr[5] = TuplesKt.to("is_multi_style", str3);
        pairArr[6] = TuplesKt.to("try_agin_cnt", String.valueOf(aLambdaS0S1122000_9.i5));
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1122000_9 aLambdaS0S1122000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S1122000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S1122000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S1122000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S1122000_9.l1));
        int i = 1;
        if (aLambdaS0S1122000_9.i5 + aLambdaS0S1122000_9.i4 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1122000_9.i4);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1122000_9.i5);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S1122000_9.s0);
        if (!aLambdaS0S1122000_9.z3) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_text_template_used", str);
        creativeMobEvent.appendParam("is_subtitle", "0");
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S1122000_9.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1122000_9 aLambdaS0S1122000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S1122000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S1122000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S1122000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S1122000_9.l1));
        int i = 1;
        if (aLambdaS0S1122000_9.i5 + aLambdaS0S1122000_9.i4 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1122000_9.i4);
        String str = "0";
        creativeMobEvent.appendParam("is_subtitle", "0");
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1122000_9.i5);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S1122000_9.s0);
        if (aLambdaS0S1122000_9.z3) {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_text_template_used", str);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S1122000_9.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1122000_9(CreationData creationData, String str, int i, boolean z, boolean z2, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = creationData;
        this.s0 = str;
        this.i4 = i;
        this.z3 = z;
        this.z2 = z2;
        this.i5 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1122000_9(CreationData creationData, int i, int i2, String str, boolean z, boolean z2, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = creationData;
        this.i5 = i;
        this.i4 = i2;
        this.s0 = str;
        this.z3 = z;
        this.z2 = z2;
    }
}
