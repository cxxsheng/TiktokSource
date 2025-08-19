package com.ss.android.ugc.aweme.update;

import X.C120O;
import Y.ACallableS426S0100000_39;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import bolts.Task;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.lang.ref.WeakReference;

/* loaded from: classes35.dex */
public final class SettingHelper implements WeakHandler.IHandler {
    public final Context a;
    public final IComponent b;
    public final WeakHandler c;
    public C120O d;
    public WeakReference<AlertDialog> e;

    public final void LIZ() {
        UpdateHelper.LJIIIIZZ();
        final C120O c120oLJIILIIL = UpdateHelper.LJJJ.LJIILIIL();
        this.d = c120oLJIILIIL;
        if (c120oLJIILIIL.isUpdating()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.a);
            builder.setTitle(R.string.tip);
            builder.setMessage(R.string.__res_0x7f114e4e);
            builder.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
            builder.show();
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            AlertDialog.Builder builder2 = new AlertDialog.Builder(this.a);
            builder2.setTitle(R.string.tip);
            builder2.setMessage(R.string.network_unavailable);
            builder2.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
            builder2.show();
            return;
        }
        AlertDialog.Builder builder3 = new AlertDialog.Builder(this.a);
        builder3.setTitle(R.string.tip);
        builder3.setMessage(R.string.__res_0x7f111361);
        builder3.setCancelable(false);
        this.e = new WeakReference<>(builder3.show());
        Task.call(new ACallableS426S0100000_39(new Runnable() { // from class: com.ss.android.ugc.aweme.update.SettingHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!c120oLJIILIIL.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.update.SettingHelper.1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                })) {
                    if (!NetworkUtils.isNetworkAvailable(SettingHelper.this.a)) {
                        SettingHelper.this.c.sendEmptyMessage(1);
                        return;
                    } else {
                        SettingHelper.this.c.sendEmptyMessage(2);
                        return;
                    }
                }
                if (!c120oLJIILIIL.LIZJ()) {
                    SettingHelper.this.c.sendEmptyMessage(2);
                } else {
                    SettingHelper.this.c.sendEmptyMessage(3);
                }
            }
        }, 2), ThreadPoolHelper.getIOExecutor());
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Context context;
        AlertDialog alertDialog;
        if (!this.b.isViewValid()) {
            return;
        }
        WeakReference<AlertDialog> weakReference = this.e;
        if (weakReference != null && (alertDialog = weakReference.get()) != null) {
            alertDialog.dismiss();
        }
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        UIUtils.displayToastWithIcon(this.a, R.drawable.__res_0x7f0817b3, R.string.__res_0x7f118c0b);
                        return;
                    }
                    return;
                } else {
                    C120O c120o = this.d;
                    if (c120o == null || (context = this.a) == null) {
                        return;
                    }
                    c120o.LIZ(context);
                    return;
                }
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(this.a);
            builder.setTitle(R.string.tip);
            builder.setMessage(R.string.__res_0x7f116345);
            builder.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
            builder.create().showDmtDialog();
            return;
        }
        DmtDialog.Builder builder2 = new DmtDialog.Builder(this.a);
        builder2.setTitle(R.string.tip);
        builder2.setMessage(R.string.__res_0x7f116154);
        builder2.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
        builder2.create().showDmtDialog();
    }

    public SettingHelper(Context context, IComponent iComponent) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "SettingHelper_<init>_mHandler");
        this.c = weakHandler;
        this.e = null;
        this.a = context;
        this.b = iComponent;
    }
}
