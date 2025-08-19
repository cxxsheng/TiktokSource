package com.ss.android.ugc.aweme.commercialize.coupon;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.setting.CouponNoticeStyleOptAB;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdCouponUtils implements IAdCouponUtils {
    public static volatile AdCouponUtils LIZ;

    public static AdCouponUtils LIZIZ() {
        if (LIZ == null) {
            synchronized (AdCouponUtils.class) {
                if (LIZ == null) {
                    LIZ = new AdCouponUtils();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.coupon.IAdCouponUtils
    public final void LIZ(IRoomState currentRoomState, Context context, String str) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(currentRoomState, "currentRoomState");
        if (str == null) {
            return;
        }
        Lazy lazy = CouponNoticeStyleOptAB.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0 && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, NoticeBizProxy.INSTANCE.LIZLLL());
            builder.setLeftTitle(str);
            builder.setRightTitle("去看看");
            builder.setRightIconAttrs(new ALambdaS885S0100000_1(context, 93));
            if (((Number) lazy.getValue()).intValue() == 1 && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                builder.setParentView(builder.LJIIZILJ, builder.LJIJ, 17, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            }
            builder.setPopViewClickAction(new ALambdaS267S0300000_44(this, currentRoomState, context, 10));
            builder.build().show();
            return;
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
    }
}
