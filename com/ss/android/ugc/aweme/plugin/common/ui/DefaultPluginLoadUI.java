package com.ss.android.ugc.aweme.plugin.common.ui;

import X.C1301230jrC;
import X.C1301240jrD;
import X.InterfaceC1301220jrB;
import X.InterfaceC1301270jrG;
import X.InterfaceC2319181FjV;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginDialogBlankActivity;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginProgressDialog;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class DefaultPluginLoadUI implements InterfaceC2319181FjV, InterfaceC1301220jrB {
    public volatile InterfaceC1301270jrG LIZ;
    public volatile Integer LIZIZ;
    public Disposable LIZJ;

    @Override // X.InterfaceC1301220jrB
    public final void onCancel() {
        InterfaceC1301270jrG interfaceC1301270jrG = this.LIZ;
        if (interfaceC1301270jrG != null) {
            interfaceC1301270jrG.LIZJ();
        }
    }

    @Override // X.InterfaceC1301220jrB
    public final void onDismiss() {
        Integer num = this.LIZIZ;
        if (num == null) {
            InterfaceC1301270jrG interfaceC1301270jrG = this.LIZ;
            if (interfaceC1301270jrG != null) {
                interfaceC1301270jrG.LIZIZ(1);
                return;
            }
            return;
        }
        int iIntValue = num.intValue();
        InterfaceC1301270jrG interfaceC1301270jrG2 = this.LIZ;
        if (interfaceC1301270jrG2 != null) {
            interfaceC1301270jrG2.LIZIZ(iIntValue);
        }
        C1301240jrD c1301240jrDLIZ = C1301230jrC.LIZ();
        c1301240jrDLIZ.getClass();
        ((CopyOnWriteArrayList) c1301240jrDLIZ.LIZIZ).remove(this);
    }

    @Override // X.InterfaceC1301220jrB
    public final void onShow() {
        this.LIZJ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 323), 83));
        InterfaceC1301270jrG interfaceC1301270jrG = this.LIZ;
        if (interfaceC1301270jrG != null) {
            interfaceC1301270jrG.LIZIZ(0);
        }
    }

    @Override // X.InterfaceC2319181FjV
    public void LIZIZ(final int i) {
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0jrF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1301240jrD c1301240jrDLIZ = C1301230jrC.LIZ();
                int i2 = i;
                PluginProgressDialog pluginProgressDialog = c1301240jrDLIZ.LIZ;
                if (pluginProgressDialog != null) {
                    pluginProgressDialog.setProgress(i2);
                }
                InterfaceC1301270jrG interfaceC1301270jrG = this.LIZ;
                if (interfaceC1301270jrG != null) {
                    interfaceC1301270jrG.LIZ(i);
                }
            }
        });
    }

    @Override // X.InterfaceC2319181FjV
    public final void LIZ(int i) {
        int i2;
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            } else {
                i2 = 6;
            }
        } else {
            i2 = 3;
        }
        this.LIZIZ = Integer.valueOf(i2);
        Integer num = this.LIZIZ;
        if (num == null || num.intValue() != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy not success，origin reason：");
            sb.append(i);
            PluginLogger.e("PluginLoadUI", StringBuilderCache.release(sb));
        }
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0jrE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PluginProgressDialog pluginProgressDialog;
                Context context;
                Integer num2 = this.a.LIZIZ;
                if ((num2 == null || num2.intValue() != 2) && (pluginProgressDialog = C1301230jrC.LIZ().LIZ) != null && (context = pluginProgressDialog.getContext()) != null) {
                    UIUtils.displayToast(context, R.string.__res_0x7f11683c);
                }
                C1301230jrC.LIZ().LIZ();
            }
        });
    }

    @Override // X.InterfaceC2319181FjV
    public final void LIZJ(int i, InterfaceC1301270jrG presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        if (i >= 7) {
            return;
        }
        this.LIZ = presenter;
        C1301240jrD c1301240jrDLIZ = C1301230jrC.LIZ();
        c1301240jrDLIZ.getClass();
        ((CopyOnWriteArrayList) c1301240jrDLIZ.LIZIZ).add(this);
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0jrA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PluginDialogBlankActivity.LIZ(ApplicationHolder.getApplication());
            }
        });
    }
}
