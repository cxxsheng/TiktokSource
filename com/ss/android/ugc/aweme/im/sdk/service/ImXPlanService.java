package com.ss.android.ugc.aweme.im.sdk.service;

import X.C10ZF;
import X.C1740710vI2;
import X.C1750380vXd;
import X.C1754270vdu;
import X.C20861016dR;
import X.C2401341Isj;
import X.C568800MCl;
import X.InterfaceC20861416dV;
import Y.ACListenerS560S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDeleteReportXInstallSetting;
import com.ss.android.ugc.aweme.im.sdk.share.ShareStyle;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImXPlanService implements C10ZF {
    public final IChatRoomExternalService LIZ = ChatRoomExternalServiceImpl.LIZIZ();
    public int LIZIZ;

    @Override // X.C10ZF
    public final boolean LIZIZ() {
        int i = this.LIZIZ;
        if (1 > i || i >= 1001) {
            return false;
        }
        return true;
    }

    @Override // X.C10ZF
    public final void LJ() {
        if (C568800MCl.LJ()) {
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.service.ImXPlanService$reportX$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            };
            if (!((Boolean) ABImDeleteReportXInstallSetting.LIZ.getValue()).booleanValue()) {
                C1750380vXd.LIZIZ(bDNetworkTagContextProviderAdapter, C20861016dR.LIZ(C1740710vI2.LIZJ()));
            }
        }
    }

    @Override // X.C10ZF
    public final void LJIIIIZZ(TextView textView) {
        String string;
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setVisibility(0);
        C2401341Isj c2401341Isj = C1754270vdu.LIZ().getProxy().getIMSetting().LIZJ;
        if (c2401341Isj != null) {
            string = c2401341Isj.LIZLLL();
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d64);
        }
        textView.setText(string);
    }

    @Override // X.C10ZF
    public final void LJFF(final Context context, final RemoteImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        ShareStyle.LIZ(new Runnable() { // from class: X.0xzW
            public CallbackRunnable _d_p;
            public final /* synthetic */ int c = 0;

            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                SimpleDraweeView simpleDraweeView = imageView;
                int i = this.c;
                boolean z = true;
                if (ShareStyle.LIZIZ() != 1) {
                    z = false;
                }
                C20861016dR.LJI(context2, simpleDraweeView, i, z);
            }
        });
    }

    @Override // X.C10ZF
    public final void LJII(FragmentActivity context, boolean z, ACListenerS560S0100000_38 aCListenerS560S0100000_38) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20861016dR.LJFF(context, z, aCListenerS560S0100000_38);
    }

    @Override // X.C10ZF
    public final void LIZJ(Context context, boolean z, Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog iMLog = IMLog.LIZ;
        C20861016dR.LIZLLL(context, 2, z, runnable, null, null, null, null);
    }

    @Override // X.C10ZF
    public final void LIZ(final Activity activity, IMUser iMUser, final int i, final EnterChatParamsV2 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Runnable runnable = new Runnable() { // from class: X.0uxJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                int i3 = i;
                if (i3 == 2) {
                    i2 = 5;
                } else if (i3 == 3) {
                    i2 = 10;
                } else {
                    i2 = 0;
                }
                params.getBusinessExtra().setEnterFromEnum(i2);
                C1754270vdu.LIZIZ().LJJLIIIJJI(activity, params, null);
            }
        };
        if (activity != null && iMUser != null) {
            runnable.run();
        }
    }

    @Override // X.C10ZF
    public final void LIZLLL(Context context, boolean z, Runnable runnable, InterfaceC20861416dV interfaceC20861416dV) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog iMLog = IMLog.LIZ;
        C20861016dR.LIZLLL(context, 2, z, runnable, interfaceC20861416dV, null, null, null);
    }

    @Override // X.C10ZF
    public final void LJI(final int i, final Activity activity, final IMAdLog iMAdLog, final IMChatExt iMChatExt, final IMUser iMUser, final String str) {
        Runnable runnable = new Runnable() { // from class: X.0LKp
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0177  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0180  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0185  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x018a  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x019f  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 418
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC545440LKp.run():void");
            }
        };
        if (activity != null && iMUser != null) {
            runnable.run();
        }
    }
}
