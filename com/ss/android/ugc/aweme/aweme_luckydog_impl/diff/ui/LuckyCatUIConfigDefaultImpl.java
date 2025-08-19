package com.ss.android.ugc.aweme.aweme_luckydog_impl.diff.ui;

import X.C0WGM;
import X.C1144150flq;
import X.C1144160flr;
import X.C1144170fls;
import X.C1147990fs2;
import X.InterfaceC1144180flt;
import X.InterfaceC1144190flu;
import X.InterfaceC1144200flv;
import X.InterfaceC1144290fm4;
import X.InterfaceC1156830g6I;
import X.InterfaceC824670WGo;
import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LuckyCatUIConfigDefaultImpl implements ILuckyCatUIConfig {
    public static volatile LuckyCatUIConfigDefaultImpl LIZIZ;
    public final String LIZ = "LuckyCatUIConfig";

    public static LuckyCatUIConfigDefaultImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (LuckyCatUIConfigDefaultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LuckyCatUIConfigDefaultImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final InterfaceC1156830g6I getErrorView(Context context) {
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final C0WGM getInviteCodeDialog(Activity activity) {
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final InterfaceC1144190flu getInviteCodeRecognitionDialog(Activity activity) {
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final InterfaceC824670WGo getPopUpDialog(Activity activity) {
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final InterfaceC1144290fm4 getProfitRemindDialog(Activity activity) {
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final Class<?> getRedPacketActivity() {
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final InterfaceC1144180flt getRedPacketDialog(Activity activity) {
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final boolean showActionSheet(C1144160flr c1144160flr, InterfaceC1144200flv interfaceC1144200flv) {
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final boolean showDialog(C1144170fls c1144170fls) {
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final void showToast(Context context, String str) {
        if (context != null && str != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
    public final void showRewardToast(Context context, C1144150flq c1144150flq) {
        if (context != null && c1144150flq != null) {
            String str = c1144150flq.LIZIZ;
            int i = c1144150flq.LIZ;
            String string = context.getString(R.string.__res_0x7f1130d8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{str, Integer.valueOf(i)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ != null) {
                iGoldBoosterServiceLIZ.showRewardToast(context, str2);
                return;
            }
            return;
        }
        C1147990fs2.LIZLLL(this.LIZ, "showRewardToast context is null or reward money is null");
    }
}
