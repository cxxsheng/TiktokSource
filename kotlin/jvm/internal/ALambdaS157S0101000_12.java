package kotlin.jvm.internal;

import X.C536610KuO;
import X.InterfaceC541490L5k;
import Y.ACListenerS540S0100000_12;
import android.app.Activity;
import android.content.Intent;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.similaradvert.AdSimilarAdvertView;
import com.ss.android.ugc.aweme.task.SyntheticImageTask;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ALambdaS157S0101000_12 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS157S0101000_12 aLambdaS157S0101000_12) {
        ((C536610KuO) aLambdaS157S0101000_12.l0).LJFF(aLambdaS157S0101000_12.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS157S0101000_12 aLambdaS157S0101000_12) {
        if (aLambdaS157S0101000_12.i1 == 4) {
            ALogger.i("VoiceCommonMultiLinkWindowManager", "[3d-avatar] linkmicStatusChange");
            ((VoiceCommonMultiLinkWindowManager) aLambdaS157S0101000_12.l0).V = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS157S0101000_12 aLambdaS157S0101000_12) {
        Function2<Integer, String, Unit> function2 = ((SyntheticImageTask) aLambdaS157S0101000_12.l0).f.LJFF;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aLambdaS157S0101000_12.i1), "Synthetic Image failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS157S0101000_12 aLambdaS157S0101000_12) {
        boolean zBooleanValue;
        InterfaceC541490L5k callback = ((AdSimilarAdvertView) aLambdaS157S0101000_12.l0).getCallback();
        if (callback != null) {
            int i = aLambdaS157S0101000_12.i1;
            Boolean bool = ((AdSimilarAdvertView) aLambdaS157S0101000_12.l0).n.get(Integer.valueOf(i));
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            callback.LIZLLL(i, zBooleanValue);
        }
        InterfaceC541490L5k callback2 = ((AdSimilarAdvertView) aLambdaS157S0101000_12.l0).getCallback();
        if (callback2 != null) {
            callback2.onShowEnd();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS157S0101000_12 aLambdaS157S0101000_12) {
        boolean zBooleanValue;
        InterfaceC541490L5k callback = ((AdSimilarAdvertView) aLambdaS157S0101000_12.l0).getCallback();
        if (callback != null) {
            int i = aLambdaS157S0101000_12.i1;
            Boolean bool = ((AdSimilarAdvertView) aLambdaS157S0101000_12.l0).n.get(Integer.valueOf(i));
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            callback.LIZLLL(i, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS157S0101000_12 aLambdaS157S0101000_12) {
        final C536610KuO c536610KuO = (C536610KuO) aLambdaS157S0101000_12.l0;
        final int i = aLambdaS157S0101000_12.i1;
        c536610KuO.getClass();
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(c536610KuO.LIZ, TokenCert.Companion.with("bpea-cover_change_need_camera"));
        ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener(i) { // from class: X.0KY3
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (z) {
                    C536610KuO c536610KuO2 = this.a;
                    Activity activity = c536610KuO2.LIZ;
                    Fragment fragment = c536610KuO2.LIZIZ;
                    String str = c536610KuO2.LIZLLL;
                    String str2 = c536610KuO2.LJ;
                    if (!FileHelper.LJIILLIIL()) {
                        UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f1100d9);
                        return;
                    }
                    Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    File file = new File(str);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, str2);
                    intent.addFlags(1);
                    intent.putExtra("output", C0I88.LIZ(activity, file2));
                    try {
                        if (fragment != null) {
                            fragment.startActivityForResult(intent, BuildConfig.VERSION_CODE);
                            return;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, BuildConfig.VERSION_CODE);
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.cov3", "stcamac", "java/lang/Exception", ProfileManager.VERSION);
                        UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08105e, R.string.__res_0x7f1100d9);
                        return;
                    }
                }
                if (ActivityCompat.shouldShowRequestPermissionRationale(this.a.LIZ, deniedList.get(0))) {
                    return;
                }
                C536610KuO c536610KuO3 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(c536610KuO3.LIZ, R.string.__res_0x7f110f71, R.string.__res_0x7f110cca, null, R.string.__res_0x7f11363b, new ACListenerS540S0100000_12(c536610KuO3, 4)));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0101000_12(SyntheticImageTask syntheticImageTask, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = syntheticImageTask;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0101000_12(AdSimilarAdvertView adSimilarAdvertView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = adSimilarAdvertView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0101000_12(C536610KuO c536610KuO, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c536610KuO;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0101000_12(int i, VoiceCommonMultiLinkWindowManager voiceCommonMultiLinkWindowManager, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = voiceCommonMultiLinkWindowManager;
    }
}
