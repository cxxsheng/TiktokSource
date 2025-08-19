package com.ss.android.ugc.aweme.account.service.flavor;

import X.C0V57;
import X.C0VCF;
import X.C0VCI;
import X.C0VDN;
import X.C0VEK;
import X.C0VER;
import X.C0VES;
import X.C0VL1;
import Y.ACListenerS535S0100000_6;
import Y.ACallableS114S0200000_19;
import Y.AContinuationS186S0300000_19;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.AccountForceUpdatePadSettings;
import com.ss.android.ugc.aweme.account.business.experiment.AccountForceUpdateSettings;
import com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DouyinAccountFlavorService implements IAccountFlavorService {
    public static volatile DouyinAccountFlavorService LIZ;

    public static DouyinAccountFlavorService LJIIZILJ() {
        if (LIZ == null) {
            synchronized (DouyinAccountFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DouyinAccountFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final String LIZLLL(String subAccountMsg) {
        Intrinsics.checkNotNullParameter(subAccountMsg, "subAccountMsg");
        return subAccountMsg;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJIIJJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final void LJIILJJIL(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean isCurrentAppCallOnAdapted() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final List<C0VL1> LJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static IAccountFlavorService LJIILLIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccountFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IAccountFlavorService) serviceFromMap;
        }
        return LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final String LIZIZ(String projectKey) {
        Intrinsics.checkNotNullParameter(projectKey, "projectKey");
        return "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final C0VES LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0VES();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final C0VDN LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0VDN(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8ECEE")));
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final List<C0VCI> LJIILIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06093c);
        ArrayList arrayList = new ArrayList();
        String string = context.getString(R.string.__res_0x7f1154c4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(new C0VCF(string, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, "https://www.douyin.com/falcon/douyin_falcon/user_agreement/", false, null, false, 56));
        String string2 = context.getString(R.string.__res_0x7f110180);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(new C0V57(string2, true));
        String string3 = context.getString(R.string.__res_0x7f1154c3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new C0VCF(string3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, C0VER.LIZ(), false, null, false, 56));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final void LJFF(DuxButton button, int i) {
        Intrinsics.checkNotNullParameter(button, "button");
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final void LJIILL(C0VEK params, Function0<Unit> fallbackBlock) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fallbackBlock, "fallbackBlock");
        fallbackBlock.invoke();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final DmtDialog.Builder LJII(final Function1 handleDismissDialog, final BaseAccountFlowFragment fragment, String errorMsg) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(handleDismissDialog, "handleDismissDialog");
        if (((Number) AccountForceUpdateSettings.LIZ.getValue()).intValue() == 1 && (((Number) AccountForceUpdatePadSettings.LIZ.getValue()).intValue() != 1 || !IPadCommonServiceDelegate.INSTANCE.isPad())) {
            new ForceUpdateDialog().LIZJ(fragment, errorMsg);
            return null;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(fragment.getContext());
        builder.setMessage(errorMsg);
        builder.setPositiveButton(R.string.__res_0x7f110ec2, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService$showForceUpdateDialog$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                IAppUpdateService iAppUpdateServiceLIZ = AppUpdateService.LIZ();
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService$showForceUpdateDialog$1$tag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                Task.callInBackground(new ACallableS114S0200000_19(bDNetworkTagContextProviderAdapter, iAppUpdateServiceLIZ, 2)).continueWith(new AContinuationS186S0300000_19(fragment, iAppUpdateServiceLIZ, bDNetworkTagContextProviderAdapter, 2));
                Function1<Dialog, Unit> function1 = handleDismissDialog;
                if (!(dialogInterface instanceof Dialog)) {
                    dialogInterface = null;
                }
                function1.invoke(dialogInterface);
            }
        });
        builder.setNegativeButton(R.string.__res_0x7f110ebe, new ACListenerS535S0100000_6(handleDismissDialog, 89));
        return builder;
    }
}
