package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0J9U;
import X.C1HD5;
import X.C1HD6;
import X.C1HD8;
import Y.ACListenerS569S0100000_51;
import Y.ADListenerS442S0200000_51;
import Y.ARunnableS387S0100000_51;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class AndroidUIModule implements IBridgeModule {
    public final C1HD6 LIZ;

    public AndroidUIModule(Activity activity) {
        this.LIZ = new C1HD6(activity);
    }

    @UNBridgeMethod
    public void hideProgressPopup(@UNBridgeParam UNBridgeContext uNBridgeContext) {
        BdpLogger.d("AndroidUIModule", "hideProgressPopup");
        C1HD6 c1hd6 = this.LIZ;
        if (c1hd6 == null) {
            return;
        }
        c1hd6.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideProgressPopup - mIsLoadingDialogShowing: ");
        sb.append(c1hd6.LIZJ);
        BdpLogger.d("PopupManager", StringBuilderCache.release(sb));
        if (c1hd6.LIZIZ != null && c1hd6.LIZJ) {
            C0J9U.LIZLLL(new ARunnableS387S0100000_51(c1hd6, 16), true);
        }
    }

    @UNBridgeMethod
    public void showProgressPopup(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("text") final String str, @UNBridgeParam("cancelable") final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showProgressPopup - text: ");
        sb.append(str);
        sb.append(", cancelable: ");
        sb.append(z);
        BdpLogger.d("AndroidUIModule", StringBuilderCache.release(sb));
        final C1HD6 c1hd6 = this.LIZ;
        if (c1hd6 == null) {
            return;
        }
        final C1HD8 c1hd8 = new C1HD8(uNBridgeContext);
        C0J9U.LIZLLL(new Runnable() { // from class: X.1HD7
            @Override // java.lang.Runnable
            public final void run() {
                C1HD6 c1hd62 = c1hd6;
                String str2 = str;
                boolean z2 = z;
                C1HD9 c1hd9 = c1hd8;
                if (c1hd62.LIZJ) {
                    BdpLogger.w("PopupManager", "progress dialog is showing");
                    return;
                }
                if (!c1hd62.LIZ()) {
                    c1hd62.LIZIZ = null;
                    return;
                }
                Dialog dialog = c1hd62.LIZIZ;
                if (dialog != null) {
                    dialog.cancel();
                    c1hd62.LIZIZ = null;
                }
                Dialog loadingDialog = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getLoadingDialog(c1hd62.LIZ, str2);
                c1hd62.LIZIZ = loadingDialog;
                if (loadingDialog == null) {
                    BdpLogger.e("PopupManager", "mLoadingDialog is null");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showProgressPopup - text: ");
                sb2.append(str2);
                sb2.append(", cancelable: ");
                sb2.append(z2);
                BdpLogger.d("PopupManager", StringBuilderCache.release(sb2));
                c1hd62.LIZIZ.setCancelable(z2);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(c1hd62.LIZIZ, new ADListenerS442S0200000_51(c1hd62, c1hd9, 2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c1hd62.LIZIZ);
                c1hd62.LIZJ = true;
            }
        }, true);
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.1Ewz] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.1Ex0] */
    @UNBridgeMethod
    public void showDialogPopup(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam(MiPushMessage.KEY_TITLE) final String str, @UNBridgeParam("message") final String str2, @UNBridgeParam("positiveBtnText") final String str3, @UNBridgeParam("negativeBtnText") final String str4, @UNBridgeParam("cancelable") final boolean z) {
        BdpLogger.d("AndroidUIModule", "showDialogPopup");
        final C1HD6 c1hd6 = this.LIZ;
        if (c1hd6 == null) {
            return;
        }
        final ?? r11 = new C1HD5() { // from class: X.1Ewz
            @Override // X.C1HD5
            public final void onClick() throws JSONException {
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                HashMap map = new HashMap();
                map.put("click", "positive");
                uNBridgeContext2.callBackResult(map);
            }
        };
        final ?? r12 = new C1HD5() { // from class: X.1Ex0
            @Override // X.C1HD5
            public final void onClick() throws JSONException {
                UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                HashMap map = new HashMap();
                map.put("click", "negative");
                uNBridgeContext2.callBackResult(map);
            }
        };
        C0J9U.LIZLLL(new Runnable() { // from class: X.1HD3
            @Override // java.lang.Runnable
            public final void run() {
                C1HD6 c1hd62 = c1hd6;
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                String str8 = str4;
                boolean z2 = z;
                C1HD5 c1hd5 = r11;
                final C1HD5 c1hd52 = r12;
                if (c1hd62.LIZ()) {
                    BdpLogger.d("PopupManager", String.format("showDialogPopup - title: %s, message: %s, positiveBtnText: %s, negativeBtnText: %s, cancelable: %s", str5, str6, str7, str8, Boolean.valueOf(z2)));
                    AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(c1hd62.LIZ, R.style.Theme.Material.Light.Dialog));
                    builder.setTitle(str5);
                    builder.setMessage(str6);
                    builder.setPositiveButton(str7, new ACListenerS569S0100000_51(c1hd5, 27));
                    builder.setNegativeButton(str8, new ACListenerS569S0100000_51(c1hd52, 28));
                    builder.setCancelable(z2);
                    builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.1HD4
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            C1HD5 c1hd53 = c1hd52;
                            if (c1hd53 != null) {
                                c1hd53.onClick();
                            }
                        }
                    });
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
                }
            }
        }, true);
    }
}
