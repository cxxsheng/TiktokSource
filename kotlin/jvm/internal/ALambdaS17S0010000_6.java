package kotlin.jvm.internal;

import X.C0BYR;
import X.C0C07;
import X.C289910BHu;
import X.C294720Ba7;
import X.C310510Bza;
import X.C442650HHg;
import X.C941030aUE;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS17S0010000_6 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0010000_6(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_VIP_OPEN;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS17S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (!aLambdaS17S0010000_6.z0) {
            ToastUtil.centerToast(R.string.__res_0x7f11a06a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJI;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS17S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        int i;
        Map monitorClose = (Map) obj;
        Intrinsics.checkNotNullParameter(monitorClose, "$this$monitorClose");
        if (aLambdaS17S0010000_6.z0) {
            i = 2;
        } else {
            i = 1;
        }
        monitorClose.put("close_type", Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJI;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS17S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJIIJIL;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS17S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS17S0010000_6.z0) {
            str = "button";
        } else {
            str = "other";
        }
        it.appendParam("click_position", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        int i;
        C941030aUE c941030aUE = (C941030aUE) obj;
        PluginProperty<Integer> pluginProperty = C0C07.LLILZ;
        if (aLambdaS17S0010000_6.z0) {
            i = 1;
        } else {
            i = 2;
        }
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        if (!TextUtils.isEmpty(((C0BYR) c941030aUE.data).LIZ())) {
            ToastUtil.centerToast(((C0BYR) c941030aUE.data).LIZ());
        }
        if (aLambdaS17S0010000_6.z0) {
            C294720Ba7.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        int i;
        C941030aUE c941030aUE = (C941030aUE) obj;
        PluginProperty<Integer> pluginProperty = C0C07.LLILZ;
        if (aLambdaS17S0010000_6.z0) {
            i = 1;
        } else {
            i = 2;
        }
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        if (!TextUtils.isEmpty(((C0BYR) c941030aUE.data).LIZ())) {
            ToastUtil.centerToast(((C0BYR) c941030aUE.data).LIZ());
        }
        if (aLambdaS17S0010000_6.z0) {
            C294720Ba7.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) throws Resources.NotFoundException {
        Throwable th = (Throwable) obj;
        if (th == null) {
            MultiLinkLynxEmojiPanelActionHandler.a.dismissDialog();
        } else if (aLambdaS17S0010000_6.z0) {
            ExceptionUtils.handleException(C442650HHg.LIZ(), th, R.string.__res_0x7f11a233);
        } else if (!(th instanceof ApiServerException) || ((ApiException) th).getErrorCode() != 4004468) {
            ExceptionUtils.handleException(C442650HHg.LIZ(), th, R.string.__res_0x7f11a235);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        int i;
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS17S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        LinkDistributeSettingDialog.Companion.getClass();
        C310510Bza.LIZIZ();
        if (aLambdaS17S0010000_6.z0) {
            i = R.string.__res_0x7f1199d2;
        } else {
            i = R.string.__res_0x7f1199d1;
        }
        ToastUtil.centerToast(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS17S0010000_6 aLambdaS17S0010000_6, Object obj) {
        int i;
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS17S0010000_6.z0);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        LinkDistributeSettingDialog.Companion.getClass();
        C310510Bza.LIZIZ();
        if (aLambdaS17S0010000_6.z0) {
            i = R.string.__res_0x7f1199d2;
        } else {
            i = R.string.__res_0x7f1199d1;
        }
        ToastUtil.centerToast(i);
        return Unit.INSTANCE;
    }
}
