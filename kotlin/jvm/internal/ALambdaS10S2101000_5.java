package kotlin.jvm.internal;

import X.C1621630sBy;
import X.C648850PQi;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.message.model.PermissionType;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes51.dex */
public class ALambdaS10S2101000_5 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S2101000_5 aLambdaS10S2101000_5) {
        C648850PQi.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("limit_type", aLambdaS10S2101000_5.s0), TuplesKt.to("popup_type", aLambdaS10S2101000_5.s1), TuplesKt.to("btn_type", "cancel")));
        RTChorusOperateType rTChorusOperateType = (RTChorusOperateType) aLambdaS10S2101000_5.l2;
        if (rTChorusOperateType == RTChorusOperateType.ORDER_SONG) {
            int i = aLambdaS10S2101000_5.i3;
            if (i == PermissionType.FansClub.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae67));
            } else if (i == PermissionType.Subscribe.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae72));
            } else if (i == PermissionType.SendAssignGift.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6f));
            }
        } else if (rTChorusOperateType == RTChorusOperateType.JOIN_CHORUS) {
            int i2 = aLambdaS10S2101000_5.i3;
            if (i2 == PermissionType.FansClub.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae66));
            } else if (i2 == PermissionType.Subscribe.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae71));
            } else if (i2 == PermissionType.SendAssignGift.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6e));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S2101000_5 aLambdaS10S2101000_5) {
        C648850PQi.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("limit_type", aLambdaS10S2101000_5.s0), TuplesKt.to("popup_type", aLambdaS10S2101000_5.s1), TuplesKt.to("btn_type", "cancel")));
        RTChorusOperateType rTChorusOperateType = (RTChorusOperateType) aLambdaS10S2101000_5.l2;
        if (rTChorusOperateType == RTChorusOperateType.ORDER_SONG) {
            int i = aLambdaS10S2101000_5.i3;
            if (i == PermissionType.FansClub.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae67));
            } else if (i == PermissionType.Subscribe.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae72));
            } else if (i == PermissionType.SendAssignGift.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6f));
            }
        } else if (rTChorusOperateType == RTChorusOperateType.JOIN_CHORUS) {
            int i2 = aLambdaS10S2101000_5.i3;
            if (i2 == PermissionType.FansClub.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae66));
            } else if (i2 == PermissionType.Subscribe.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae71));
            } else if (i2 == PermissionType.SendAssignGift.getValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6e));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S2101000_5(String str, String str2, RTChorusOperateType rTChorusOperateType, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = rTChorusOperateType;
        this.i3 = i;
    }
}
