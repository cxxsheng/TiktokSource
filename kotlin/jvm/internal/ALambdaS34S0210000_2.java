package kotlin.jvm.internal;

import X.C0AI0;
import X.C1621630sBy;
import X.C289910BHu;
import X.C941030aUE;
import Y.ACListenerS6S0110000_2;
import android.app.Activity;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS34S0210000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0210000_2 aLambdaS34S0210000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        ((Function1) aLambdaS34S0210000_2.l1).invoke(0L);
        LiveRoomManageAppLogger.LJIJJ((Room) aLambdaS34S0210000_2.l0, false, false, aLambdaS34S0210000_2.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S0210000_2 aLambdaS34S0210000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS34S0210000_2.l0, R.color.TextReverse));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS6S0110000_2((DuxPopupNotice.Builder) aLambdaS34S0210000_2.l1, aLambdaS34S0210000_2.z2, 18));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0210000_2 aLambdaS34S0210000_2, Object obj) {
        C0AI0 c0ai0;
        boolean z;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (c0ai0 = (C0AI0) c941030aUE.data) != null) {
            if (c0ai0.a) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_RECEIVE_GIFT;
                Boolean boolValueOf = Boolean.valueOf(aLambdaS34S0210000_2.z2);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                ((Function1) aLambdaS34S0210000_2.l1).invoke(0L);
            } else {
                ((Function1) aLambdaS34S0210000_2.l1).invoke(Long.valueOf(c0ai0.c));
                C0AI0 c0ai02 = (C0AI0) c941030aUE.data;
                long j = c0ai02.c;
                if (j == 5) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b1cd);
                } else if (j == 7) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b1cc);
                } else {
                    String strLJJIII = c0ai02.d;
                    if (strLJJIII == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b1cb);
                    }
                    ToastUtil.centerToast(strLJJIII);
                }
            }
            Room room = (Room) aLambdaS34S0210000_2.l0;
            C0AI0 c0ai03 = (C0AI0) c941030aUE.data;
            boolean z2 = c0ai03.a;
            if (c0ai03.c == 5) {
                z = true;
            } else {
                z = false;
            }
            LiveRoomManageAppLogger.LJIJJ(room, z2, z, aLambdaS34S0210000_2.z2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0210000_2(Function1 function1, Function1<? super Long, Unit> function12, Room room, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = function1;
        this.l0 = function12;
        this.z2 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0210000_2(Activity activity, DuxPopupNotice.Builder builder, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = builder;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0210000_2(boolean z, boolean z2, Function1<? super Long, Unit> function1, Room room) {
        super(1);
        this.$t = room;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = function1;
    }
}
