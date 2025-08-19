package kotlin.jvm.internal;

import X.C0RE6;
import X.C1295040jhD;
import X.C1357880lKZ;
import X.C1369260lcv;
import X.C1369280lcx;
import X.C683960QlT;
import X.C697470RHi;
import X.C697890RIy;
import X.C702770Rai;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KMutableProperty0;

/* loaded from: classes9.dex */
public class ALambdaS19S1201000_16 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1201000_16 aLambdaS19S1201000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("infini_enter_status", aLambdaS19S1201000_16.i3);
        creativeMobEvent.appendParam("content_type", aLambdaS19S1201000_16.s0);
        int i = 1;
        if (((ArrayList) aLambdaS19S1201000_16.l2).size() <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("chosen_scene", ((Number) ((KMutableProperty0) aLambdaS19S1201000_16.l1).get()).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S1201000_16 aLambdaS19S1201000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("impr_position", C697470RHi.LJ(((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZIZ));
        creativeMobEvent.appendParam("shoot_way", ((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", C697470RHi.LJI(((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZIZ));
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("camera_direction", C697470RHi.LIZIZ(((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZJ));
        creativeMobEvent.appendParam("content_type", "pic");
        creativeMobEvent.appendParam("content_cnt", aLambdaS19S1201000_16.i3);
        creativeMobEvent.appendParam("content_selected_from", aLambdaS19S1201000_16.s0);
        creativeMobEvent.appendParam("prop_id", C697470RHi.LJFF((Effect) aLambdaS19S1201000_16.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS19S1201000_16 aLambdaS19S1201000_16, Object obj) {
        String str;
        C1369260lcv c1369260lcv;
        C1369260lcv c1369260lcv2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((FilterUIComponent) aLambdaS19S1201000_16.l2).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((FilterUIComponent) aLambdaS19S1201000_16.l2).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        C1369280lcx c1369280lcx = (C1369280lcx) aLambdaS19S1201000_16.l1;
        Integer numValueOf = null;
        if (c1369280lcx != null && (c1369260lcv2 = c1369280lcx.LIZLLL) != null) {
            str = c1369260lcv2.LJFF;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("filter_name", str);
        C1369280lcx c1369280lcx2 = (C1369280lcx) aLambdaS19S1201000_16.l1;
        if (c1369280lcx2 != null && (c1369260lcv = c1369280lcx2.LIZLLL) != null) {
            numValueOf = Integer.valueOf(c1369260lcv.LIZ);
        }
        creativeMobEvent.appendParam("filter_id", numValueOf);
        creativeMobEvent.appendParam("tab_name", aLambdaS19S1201000_16.s0);
        creativeMobEvent.appendParam("filter_vlaue", aLambdaS19S1201000_16.i3);
        ((FilterUIComponent) aLambdaS19S1201000_16.l2).t0(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S1201000_16 aLambdaS19S1201000_16, Object obj) {
        int iIntValue;
        int i;
        int i2;
        int i3;
        C1295040jhD c1295040jhDLLJJJJ;
        Integer num;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        boolean z = false;
        if ((iLiveOuterServiceLLLLLLIL != null && (c1295040jhDLLJJJJ = iLiveOuterServiceLLLLLLIL.LLJJJJ()) != null && (num = (Integer) c1295040jhDLLJJJJ.LIZ("live_new_live_stream_reuse_type", 0)) != null && num.intValue() == 0) || !Intrinsics.areEqual(C0RE6.LIZIZ(((CKRecordBeautyComponent) aLambdaS19S1201000_16.l2).getShortVideoContext()), "live")) {
            C697890RIy c697890RIyLJJJJIZL = ((CKRecordBeautyComponent) aLambdaS19S1201000_16.l2).getCameraApiComponent().l0().getEffectController().LJJJJIZL();
            if (c697890RIyLJJJJIZL != null) {
                i = c697890RIyLJJJJIZL.LIZ;
            } else {
                i = 0;
            }
            creativeMobEvent.appendParam("lag_count", i);
            if (c697890RIyLJJJJIZL != null) {
                i2 = c697890RIyLJJJJIZL.LIZIZ;
            } else {
                i2 = 0;
            }
            creativeMobEvent.appendParam("lag_total_duration", i2);
            if (c697890RIyLJJJJIZL != null) {
                i3 = c697890RIyLJJJJIZL.LIZJ;
            } else {
                i3 = 0;
            }
            creativeMobEvent.appendParam("sticker_duration", i3);
        }
        creativeMobEvent.appendParam("status", aLambdaS19S1201000_16.i3);
        creativeMobEvent.appendParam("type", "composer");
        creativeMobEvent.appendParam("enter_from", ((CKRecordBeautyComponent) aLambdaS19S1201000_16.l2).getShortVideoContext().getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((CKRecordBeautyComponent) aLambdaS19S1201000_16.l2).getShortVideoContext().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("is_app_new_upgrade", C683960QlT.LIZ());
        RecordStickerLogicComponent.T4.getClass();
        if (RecordStickerLogicComponent.V4) {
            RecordStickerLogicComponent.V4 = false;
            z = true;
        }
        creativeMobEvent.appendParam("cold_start", Boolean.valueOf(z));
        C1357880lKZ c1357880lKZ = (C1357880lKZ) aLambdaS19S1201000_16.l1;
        if (c1357880lKZ != null) {
            Integer num2 = c1357880lKZ.LIZ;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 10080824;
            }
            creativeMobEvent.appendParam("error_code", iIntValue);
            String str = c1357880lKZ.LIZIZ;
            if (str == null) {
                str = "default error msg";
            }
            creativeMobEvent.appendParam("error_msg", str);
        }
        String str2 = aLambdaS19S1201000_16.s0;
        if (str2 != null) {
            C702770Rai.LIZLLL(str2, creativeMobEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S1201000_16 aLambdaS19S1201000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("impr_position", C697470RHi.LJ(((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZIZ));
        creativeMobEvent.appendParam("shoot_way", ((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", C697470RHi.LJI(((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZIZ));
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("camera_direction", C697470RHi.LIZIZ(((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZJ));
        creativeMobEvent.appendParam("content_type", "pic");
        creativeMobEvent.appendParam("content_cnt", aLambdaS19S1201000_16.i3);
        String str = aLambdaS19S1201000_16.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("enter_method", str);
        creativeMobEvent.appendParam("prop_id", C697470RHi.LJFF((Effect) aLambdaS19S1201000_16.l1));
        creativeMobEvent.appendParam("shoot_enter_from", ((DiyPropMobHelper) aLambdaS19S1201000_16.l2).LIZ.getEditReportModel().getShootEnterFrom());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1201000_16(DiyPropMobHelper diyPropMobHelper, int i, String str, Effect effect, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = diyPropMobHelper;
        this.i3 = i;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1201000_16(FilterUIComponent filterUIComponent, C1369280lcx c1369280lcx, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = filterUIComponent;
        this.l1 = c1369280lcx;
        this.s0 = str;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1201000_16(CKRecordBeautyComponent cKRecordBeautyComponent, int i, C1357880lKZ c1357880lKZ, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = cKRecordBeautyComponent;
        this.i3 = i;
        this.l1 = c1357880lKZ;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S1201000_16(int i, int i2, String str, ArrayList<MediaModel> arrayList, KMutableProperty0<Integer> kMutableProperty0) {
        super(1);
        this.$t = kMutableProperty0;
        this.i3 = i;
        this.s0 = i2;
        this.l2 = str;
        this.l1 = arrayList;
    }
}
