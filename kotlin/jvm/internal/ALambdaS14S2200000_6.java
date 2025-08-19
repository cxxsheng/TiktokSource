package kotlin.jvm.internal;

import X.C0BVO;
import X.C296430Bcs;
import X.InterfaceC296260Bcb;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter.SwitchCameraViewPresenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.school.ChooseSchoolDialog;
import com.ss.android.ugc.aweme.school.model.SchoolUserInfo;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS14S2200000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S2200000_6 aLambdaS14S2200000_6, Object obj) {
        ((SwitchCameraViewPresenter) aLambdaS14S2200000_6.l3).LIZJ().dismiss();
        C0BVO c0bvo = ((SwitchCameraViewPresenter) aLambdaS14S2200000_6.l3).LJ;
        if (c0bvo != null && c0bvo.isEngineOn()) {
            DataCenter dataCenter = ((SwitchCameraViewPresenter) aLambdaS14S2200000_6.l3).LIZLLL;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_switch_camera_view", new String[]{aLambdaS14S2200000_6.s1, aLambdaS14S2200000_6.s0});
            }
            C0BVO c0bvo2 = ((SwitchCameraViewPresenter) aLambdaS14S2200000_6.l3).LJ;
            if (c0bvo2 != null) {
                c0bvo2.LJFF(aLambdaS14S2200000_6.s1);
            }
            ((Function1) aLambdaS14S2200000_6.l2).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS14S2200000_6.l2).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S2200000_6 aLambdaS14S2200000_6, Object obj) {
        SchoolUserInfo it = (SchoolUserInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC296260Bcb interfaceC296260Bcb = (InterfaceC296260Bcb) aLambdaS14S2200000_6.l3;
        if (interfaceC296260Bcb != null) {
            interfaceC296260Bcb.LIZIZ();
        }
        if (!Intrinsics.areEqual(it.LJJLIIIJLLLLLLLZ(), Boolean.TRUE)) {
            C296430Bcs c296430Bcs = ChooseSchoolDialog.Companion;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c296430Bcs.getClass();
            C296430Bcs.LIZJ(jCurrentTimeMillis);
            C296430Bcs.LIZ((Activity) aLambdaS14S2200000_6.l2, aLambdaS14S2200000_6.s0, aLambdaS14S2200000_6.s1);
        } else {
            C296430Bcs c296430Bcs2 = ChooseSchoolDialog.Companion;
            Activity activity = (Activity) aLambdaS14S2200000_6.l2;
            String str = aLambdaS14S2200000_6.s0;
            InterfaceC296260Bcb interfaceC296260Bcb2 = (InterfaceC296260Bcb) aLambdaS14S2200000_6.l3;
            c296430Bcs2.getClass();
            if (!Intrinsics.areEqual(str, "message") || MainActivityTabServiceImpl.LJI().U(activity)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseSchoolDialog(activity, it, interfaceC296260Bcb2));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", ChooseSchoolDialog.enterFrom);
                eventMapBuilderNewBuilder.appendParam("event_type", "show");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("school_daily_window", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.ChooseSchoolDialog", "com.ss.android.ugc.aweme.school.ChooseSchoolDialog$Companion", "showChooseDialog", "(Landroid/app/Activity;Ljava/lang/String;Lcom/ss/android/ugc/aweme/school/model/SchoolUserInfo;Lcom/ss/android/ugc/aweme/school/api/OnSchoolChooseCallback;)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS14S2200000_6(SwitchCameraViewPresenter switchCameraViewPresenter, SwitchCameraViewPresenter switchCameraViewPresenter2, String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = switchCameraViewPresenter;
        this.s1 = switchCameraViewPresenter2;
        this.s0 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S2200000_6(InterfaceC296260Bcb interfaceC296260Bcb, String str, Activity activity, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = interfaceC296260Bcb;
        this.s0 = str;
        this.l2 = activity;
        this.s1 = str2;
    }
}
