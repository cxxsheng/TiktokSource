package kotlin.jvm.internal;

import X.C1325500kUL;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper;
import com.ss.android.ugc.aweme.experiment.FirstFrameAnimationDelayTime;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.material.ui.vega.VegaCancelDownloadDialog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS73S2100000_28 extends Lambda implements Function0 {
    public final int $t;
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S2100000_28 aLambdaS73S2100000_28) {
        HotSpotMainViewModel.nl1((HotSpotMainViewModel) aLambdaS73S2100000_28.l2, aLambdaS73S2100000_28.s1, aLambdaS73S2100000_28.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S2100000_28 aLambdaS73S2100000_28) {
        if (FirstFrameAnimationDelayTime.LIZ() > 0) {
            ((FeedAnimDelayHelper) aLambdaS73S2100000_28.l2).LIZIZ.remove(aLambdaS73S2100000_28.s0);
            String str = aLambdaS73S2100000_28.s1;
            if (str != null) {
                ((FeedAnimDelayHelper) aLambdaS73S2100000_28.l2).LIZIZ.remove(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S2100000_28 aLambdaS73S2100000_28) {
        Object objCreateFailure;
        Activity context = (Activity) aLambdaS73S2100000_28.l2;
        String str = aLambdaS73S2100000_28.s1;
        String str2 = aLambdaS73S2100000_28.s0;
        try {
            ALambdaS204S1100000_28 aLambdaS204S1100000_28 = new ALambdaS204S1100000_28(context, str2, 7);
            ALambdaS204S1100000_28 aLambdaS204S1100000_282 = new ALambdaS204S1100000_28(context, str2, 8);
            Intrinsics.checkNotNullParameter(context, "context");
            VegaCancelDownloadDialog vegaCancelDownloadDialog = new VegaCancelDownloadDialog(context, str, aLambdaS204S1100000_28, aLambdaS204S1100000_282);
            C1325500kUL.LIZ = vegaCancelDownloadDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(vegaCancelDownloadDialog);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.se.GeneralVegaServiceImpl$showCancelDownloadDialog$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S2100000_28(Activity activity, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = activity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S2100000_28(HotSpotMainViewModel hotSpotMainViewModel, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = hotSpotMainViewModel;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S2100000_28(FeedAnimDelayHelper feedAnimDelayHelper, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedAnimDelayHelper;
        this.s0 = str;
        this.s1 = str2;
    }
}
