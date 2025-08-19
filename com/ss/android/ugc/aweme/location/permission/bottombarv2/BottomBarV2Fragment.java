package com.ss.android.ugc.aweme.location.permission.bottombarv2;

import X.C041T;
import X.C0WX4;
import X.C1536040pxv;
import X.C15LS;
import X.C15LV;
import X.C15LW;
import X.C15LY;
import X.C990250blc;
import X.InterfaceC20546415Lf;
import Y.ACListenerS54S0100000_17;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes38.dex */
public final class BottomBarV2Fragment extends DialogFragment implements C0WX4, SceneInterface {
    public static final C15LV Companion = new Object() { // from class: X.15LV
    };
    public TextView actionView;
    public InterfaceC20546415Lf callback;
    public View closeView;
    public C15LS data;
    public TextView descView;
    public C15LW timer;

    public static CountDownTimer com_ss_android_ugc_aweme_location_permission_bottombarv2_BottomBarV2Fragment$Timer_fork_by_transmit_start(C15LW c15lw) {
        if (c15lw != null) {
            CallbackContextCarrier.captureAndSet(c15lw);
        }
        return c15lw.start();
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/location/permission/bottombarv2/BottomBarV2Fragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BottomBarV2Fragment";
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAction(C990250blc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        closeDialog(false, false);
        InterfaceC20546415Lf interfaceC20546415Lf = this.callback;
        if (interfaceC20546415Lf != null) {
            interfaceC20546415Lf.onBottomBarEvent(event.LIZIZ, event.LIZ);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int iIntValue;
        Integer num;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BottomBarDialog bottomBarDialog = new BottomBarDialog(contextRequireContext, R.style.__res_0x7f1209fe);
        C15LS c15ls = this.data;
        if (c15ls != null && (num = c15ls.LJFF) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 34;
        }
        bottomBarDialog.setBottomMargin(iIntValue);
        bottomBarDialog.setListsener(this);
        return bottomBarDialog;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void receiveAnniexLitePageLifeCycle(C1536040pxv event) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveAnniexLitePageLifeCycle: ");
        C15LS c15ls = this.data;
        String str4 = null;
        if (c15ls != null) {
            str = c15ls.LJII;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("   ");
        C15LS c15ls2 = this.data;
        if (c15ls2 != null) {
            str2 = c15ls2.LJIIIIZZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        String str5 = event.LIZ;
        C15LS c15ls3 = this.data;
        if (c15ls3 != null) {
            str3 = c15ls3.LJII;
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(str5, str3)) {
            String str6 = event.LIZIZ;
            C15LS c15ls4 = this.data;
            if (c15ls4 != null) {
                str4 = c15ls4.LJIIIIZZ;
            }
            if (Intrinsics.areEqual(str6, str4) && event.LIZJ == 6) {
                closeDialog(false, false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.15LW] */
    @Override // X.C0WX4
    public void onCreated(View view) {
        String str;
        String str2;
        Integer num;
        String str3;
        String str4;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated: ");
        sb.append(view);
        sb.append(' ');
        C15LS c15ls = this.data;
        if (c15ls != null) {
            str = c15ls.LIZJ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("  ");
        C15LS c15ls2 = this.data;
        if (c15ls2 != null) {
            str2 = c15ls2.LIZLLL;
        } else {
            str2 = null;
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        EventBusWrapper.register(this);
        if (view instanceof ViewGroup) {
            this.descView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
            this.actionView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1lv_res_0x7f0ab39c);
            this.closeView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
            C15LS c15ls3 = this.data;
            if (c15ls3 != null) {
                str3 = c15ls3.LIZJ;
            } else {
                str3 = null;
            }
            if (C041T.LIZ(str3) && str3 != null && (textView2 = this.descView) != null) {
                textView2.setText(str3);
            }
            C15LS c15ls4 = this.data;
            if (c15ls4 != null) {
                str4 = c15ls4.LIZLLL;
            } else {
                str4 = null;
            }
            if (C041T.LIZ(str4) && str4 != null && (textView = this.actionView) != null) {
                textView.setText(str4);
            }
            View view2 = this.closeView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS54S0100000_17(this, 29));
            }
            TextView textView3 = this.actionView;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS54S0100000_17(this, 30));
            }
        }
        C15LS c15ls5 = this.data;
        if (c15ls5 != null && (num = c15ls5.LJ) != null) {
            int iIntValue = num.intValue();
            C15LW c15lw = this.timer;
            if (c15lw != null) {
                c15lw.cancel();
            }
            final long j = iIntValue;
            ?? r2 = new CountDownTimer(j) { // from class: X.15LW
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.LIZ.closeDialog(false, true);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            this.timer = r2;
            com_ss_android_ugc_aweme_location_permission_bottombarv2_BottomBarV2Fragment$Timer_fork_by_transmit_start(r2);
        }
        C15LS c15ls6 = this.data;
        if (c15ls6 != null) {
            C15LY.LIZ("location_float_guide_bar_show", c15ls6.LIZ, null, c15ls6.LJI);
        }
    }

    public final void closeDialog(boolean z, boolean z2) {
        if (isAdded()) {
            try {
                dismissAllowingStateLoss();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.loc2.per.bottombarv2.BottomBarV2Fragment", "clodi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        InterfaceC20546415Lf interfaceC20546415Lf = this.callback;
        if (interfaceC20546415Lf != null) {
            interfaceC20546415Lf.LIZJ(z, z2);
        }
        C15LW c15lw = this.timer;
        if (c15lw != null) {
            c15lw.cancel();
        }
    }
}
