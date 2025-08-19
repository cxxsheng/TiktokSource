package com.bytedance.android.livesdk.schema;

import X.C1417440msd;
import X.C1634230sWI;
import X.C2359291HGy;
import X.InterfaceC1419010mvA;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.WithdrawSchemaModel;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes25.dex */
public class WithdrawSchemaHandler implements IBaseSchemaHandler<WithdrawSchemaModel> {
    public Dialog mProgressDialog;

    public void hideProgressDlg() {
        Dialog dialog = this.mProgressDialog;
        if (dialog != null && dialog.isShowing()) {
            this.mProgressDialog.dismiss();
            this.mProgressDialog = null;
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals("webcast_withdraw", uri.getHost());
    }

    private void showProgressDlg(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            if (this.mProgressDialog == null) {
                this.mProgressDialog = new LiveLoadingDialog(activity);
            }
            this.mProgressDialog.setCancelable(false);
            this.mProgressDialog.setCanceledOnTouchOutside(false);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mProgressDialog);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.wit1", "spro2dl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(final Context context, WithdrawSchemaModel withdrawSchemaModel) {
        if (withdrawSchemaModel == null) {
            return false;
        }
        final String openUrl = withdrawSchemaModel.getOpenUrl();
        final String tag = withdrawSchemaModel.getTag();
        if (!TextUtils.isEmpty(tag)) {
            HashMap map = new HashMap();
            map.put("request_page", "wallet");
            map.put("entrance_position", "wallet_live_gift");
            C2359291HGy.LIZLLL().sendLog("livesdk_withdraw_entrance_click", map, new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("bindPhone");
        arrayList.add("verify");
        arrayList.add("faceRecognize");
        if (!(context instanceof Activity) || !(context instanceof LifecycleOwner)) {
            return false;
        }
        Activity activity = (Activity) context;
        showProgressDlg(activity);
        ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService().getClass();
        ((InterfaceC1419010mvA) C1417440msd.LIZ(activity, tag, arrayList).as(C1634230sWI.LJFF((LifecycleOwner) context))).LIZJ(new Consumer<Map<String, Boolean>>() { // from class: X.04QG
            @Override // io.reactivex.functions.Consumer
            public final void accept(Map<String, Boolean> map2) {
                Map<String, Boolean> map3 = map2;
                this.d.hideProgressDlg();
                if (map3 == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("withdraw preVerify ");
                    sb.append(tag);
                    ALogger.e("WithdrawSchemaHandler", StringBuilderCache.release(sb));
                    return;
                }
                for (Map.Entry<String, Boolean> entry : map3.entrySet()) {
                    if (!entry.getValue().booleanValue()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("withdraw preVerify ");
                        sb2.append(tag);
                        sb2.append(", ");
                        sb2.append(entry.getKey());
                        sb2.append(" -> ");
                        sb2.append(entry.getValue());
                        ALogger.e("WithdrawSchemaHandler", StringBuilderCache.release(sb2));
                        return;
                    }
                }
                if (TextUtils.isEmpty(openUrl) || context == null) {
                    return;
                }
                ((IRoomService) ServiceManager.getService(IRoomService.class)).actionHandler().handle(context, openUrl);
            }
        }, new Consumer<Throwable>() { // from class: X.04QH
            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                this.b.hideProgressDlg();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("withdraw preVerify ");
                sb.append(tag);
                ALogger.e("WithdrawSchemaHandler", StringBuilderCache.release(sb), th);
            }
        });
        return true;
    }
}
