package kotlin.jvm.internal;

import X.C1621630sBy;
import X.C2585009xt;
import android.view.View;
import com.bytedance.android.live.broadcast.api.model.FansClubSwitchResponse;
import com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS108S0101000_2 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS108S0101000_2 aLambdaS108S0101000_2, Object obj) {
        ((View) aLambdaS108S0101000_2.l0).setTranslationX((((Number) obj).intValue() - aLambdaS108S0101000_2.i1) / 2.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS108S0101000_2 aLambdaS108S0101000_2, Object obj) {
        ((View) aLambdaS108S0101000_2.l0).setTranslationX(((Number) obj).intValue() - aLambdaS108S0101000_2.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS108S0101000_2 aLambdaS108S0101000_2, Object obj) {
        String strLJJIII;
        C2585009xt fansClubConfig;
        FansClubSwitchResponse fansClubSwitchResponse = (FansClubSwitchResponse) obj;
        if (fansClubSwitchResponse != null && fansClubSwitchResponse.getStatusCode() == 0) {
            C2585009xt c2585009xt = ((FansClubSettingDetailDialog) aLambdaS108S0101000_2.l0).fansClubConfig;
            if (c2585009xt != null && (fansClubConfig = fansClubSwitchResponse.getFansClubConfig()) != null) {
                c2585009xt.a = fansClubConfig.a;
                c2585009xt.b = fansClubConfig.b;
                c2585009xt.c = fansClubConfig.c;
                c2585009xt.d = fansClubConfig.d;
            }
            FansClubSettingDetailDialog fansClubSettingDetailDialog = (FansClubSettingDetailDialog) aLambdaS108S0101000_2.l0;
            fansClubSettingDetailDialog.currentFansClubType = aLambdaS108S0101000_2.i1;
            fansClubSettingDetailDialog.updateFansClubType();
            if (aLambdaS108S0101000_2.i1 == 2) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11abd9);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11abe5);
            }
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11abe4, strLJJIII));
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11abe1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0101000_2(FansClubSettingDetailDialog fansClubSettingDetailDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = fansClubSettingDetailDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S0101000_2(View view, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = view;
        this.i1 = i;
    }
}
