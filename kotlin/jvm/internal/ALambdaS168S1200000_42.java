package kotlin.jvm.internal;

import X.C0X0R;
import X.C15G2;
import Y.ACListenerS562S0100000_42;
import Y.ACListenerS77S1100000_42;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingCallbackBlock;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCHandleActivityMethods;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes38.dex */
public class ALambdaS168S1200000_42 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS168S1200000_42 aLambdaS168S1200000_42) {
        CrashlyticsWrapper.log(4, "TimingManagerService", "nunki is pass");
        TimingCallbackBlock timingCallbackBlock = ((TimingManagerServiceImpl) aLambdaS168S1200000_42.l2).LIZJ.get(aLambdaS168S1200000_42.s0);
        if (timingCallbackBlock != null) {
            timingCallbackBlock.callback((C15G2) aLambdaS168S1200000_42.l1);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS168S1200000_42 aLambdaS168S1200000_42) {
        String str;
        if (!TextUtils.isEmpty(aLambdaS168S1200000_42.s0)) {
            String str2 = aLambdaS168S1200000_42.s0;
            PoiStruct poiStruct = ((PoiViewModel) ((PoiAnchor) aLambdaS168S1200000_42.l2).LJJIFFI()).f11661m;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                PoiBundle poiBundle = (PoiBundle) aLambdaS168S1200000_42.l1;
                if (poiBundle == null) {
                    return ((PoiAnchor) aLambdaS168S1200000_42.l2).LJJJJI();
                }
                return poiBundle;
            }
        }
        return ((PoiAnchor) aLambdaS168S1200000_42.l2).LJJJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS168S1200000_42 aLambdaS168S1200000_42) {
        String str;
        if (!TextUtils.isEmpty(aLambdaS168S1200000_42.s0)) {
            String str2 = aLambdaS168S1200000_42.s0;
            PoiStruct poiStruct = ((PoiViewModelV2) ((PoiAnchorV2) aLambdaS168S1200000_42.l2).LJJI()).f11671m;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                PoiBundle poiBundle = (PoiBundle) aLambdaS168S1200000_42.l1;
                if (poiBundle == null) {
                    return ((PoiAnchorV2) aLambdaS168S1200000_42.l2).LJJJIL();
                }
                return poiBundle;
            }
        }
        return ((PoiAnchorV2) aLambdaS168S1200000_42.l2).LJJJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS168S1200000_42 aLambdaS168S1200000_42) {
        SCreationPreventionActivity sCreationPreventionActivity;
        Activity activity = ((SCHandleActivityMethods) aLambdaS168S1200000_42.l2).LJ;
        if ((activity instanceof SCreationPreventionActivity) && (sCreationPreventionActivity = (SCreationPreventionActivity) activity) != null) {
            sCreationPreventionActivity.a4((RuntimeException) aLambdaS168S1200000_42.l1, "single_creation");
        }
        SCHandleActivityMethods sCHandleActivityMethods = (SCHandleActivityMethods) aLambdaS168S1200000_42.l2;
        String str = aLambdaS168S1200000_42.s0;
        ACListenerS77S1100000_42 aCListenerS77S1100000_42 = new ACListenerS77S1100000_42(sCHandleActivityMethods, str, 1);
        ACListenerS562S0100000_42 aCListenerS562S0100000_42 = new ACListenerS562S0100000_42((RuntimeException) aLambdaS168S1200000_42.l1, 4);
        Activity activity2 = sCHandleActivityMethods.LJ;
        if (activity2 != null) {
            Intrinsics.checkNotNull(activity2);
            AlertDialog.Builder builder = new AlertDialog.Builder(activity2);
            Activity activity3 = sCHandleActivityMethods.LJ;
            Intrinsics.checkNotNull(activity3);
            TextView textView = new TextView(activity3);
            textView.setText("相机单容器-异常调用Activity方法\n避免影响线上请及时上报");
            textView.setTextSize(20.0f);
            C0X0R.LIZJ(textView);
            textView.setTextColor(-65536);
            textView.setGravity(17);
            textView.setPadding(20, 30, 20, 10);
            builder.setCustomTitle(textView);
            builder.setMessage(str);
            builder.setNegativeButton("复制信息发给徐明强", aCListenerS77S1100000_42);
            builder.setPositiveButton("立即上报Crash", aCListenerS562S0100000_42);
            final AlertDialog alertDialogCreate = builder.create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.15gW
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Button button = alertDialogCreate.getButton(-1);
                    Button button2 = alertDialogCreate.getButton(-2);
                    button.setTextColor(-65536);
                    button2.setTextColor(-16776961);
                }
            });
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.singlecreation.SCHandleActivityMethods", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S1200000_42(TimingManagerServiceImpl timingManagerServiceImpl, String str, C15G2 c15g2, int i) {
        super(0);
        this.$t = i;
        this.l2 = timingManagerServiceImpl;
        this.s0 = str;
        this.l1 = c15g2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS168S1200000_42(String str, String str2, PoiAnchorV2<VC, VM> poiAnchorV2, PoiBundle poiBundle) {
        super(0);
        this.$t = poiBundle;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = poiAnchorV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS168S1200000_42(String str, String str2, PoiAnchor<VC, VM> poiAnchor, PoiBundle poiBundle) {
        super(0);
        this.$t = poiBundle;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = poiAnchor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS168S1200000_42(SCHandleActivityMethods sCHandleActivityMethods, RuntimeException runtimeException, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = sCHandleActivityMethods;
        this.l1 = runtimeException;
        this.s0 = str;
    }
}
