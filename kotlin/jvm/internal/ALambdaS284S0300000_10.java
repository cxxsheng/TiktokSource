package kotlin.jvm.internal;

import X.C614702Le;
import X.InterfaceC1658606Ur;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog;
import com.bytedance.bdp.appbase.service.shortcut.dialog.MicroApkConfirmDialog2;
import com.bytedance.minigame.merge.appbase.base.utils.NetInfoUtil;
import com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl;
import com.tt.miniapphost.AppBrandLogger;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS284S0300000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS284S0300000_10 aLambdaS284S0300000_10) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MicroApkConfirmDialog((BdpAppContext) aLambdaS284S0300000_10.l1, (List) aLambdaS284S0300000_10.l0, (InterfaceC1658606Ur) aLambdaS284S0300000_10.l2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS284S0300000_10 aLambdaS284S0300000_10) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MicroApkConfirmDialog2((BdpAppContext) aLambdaS284S0300000_10.l1, (List) aLambdaS284S0300000_10.l0, (InterfaceC1658606Ur) aLambdaS284S0300000_10.l2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS284S0300000_10 aLambdaS284S0300000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert((ContentResolver) aLambdaS284S0300000_10.l0, (Uri) aLambdaS284S0300000_10.l1, (ContentValues) aLambdaS284S0300000_10.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS284S0300000_10 aLambdaS284S0300000_10) {
        ((TmgDeviceInfoServiceImpl) aLambdaS284S0300000_10.l2).mCacheWifiSignal = NetInfoUtil.getWifiSignal(((Context) aLambdaS284S0300000_10.l0).getApplicationContext());
        AppBrandLogger.d(((TmgDeviceInfoServiceImpl) aLambdaS284S0300000_10.l2).getTAG(), ((Intent) aLambdaS284S0300000_10.l1).getAction(), Integer.valueOf(((TmgDeviceInfoServiceImpl) aLambdaS284S0300000_10.l2).mCacheWifiSignal));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS284S0300000_10(TmgDeviceInfoServiceImpl tmgDeviceInfoServiceImpl, Context context, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l2 = tmgDeviceInfoServiceImpl;
        this.l0 = context;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS284S0300000_10(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, List<? extends C614702Le> list, InterfaceC1658606Ur interfaceC1658606Ur) {
        super(0);
        this.$t = interfaceC1658606Ur;
        this.l1 = bdpAppContext;
        this.l0 = bdpAppContext2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS284S0300000_10(ContentResolver contentResolver, Uri uri, ContentValues contentValues, int i) {
        super(0);
        this.$t = i;
        this.l0 = contentResolver;
        this.l1 = uri;
        this.l2 = contentValues;
    }
}
