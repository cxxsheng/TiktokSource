package com.ss.android.ugc.aweme.search.asr.ability;

import X.AbstractC1191560h0J;
import X.C0K29;
import X.C1174090gY8;
import X.C1201220hFt;
import X.C1201290hG0;
import X.C1201310hG2;
import X.C776220UQf;
import X.InterfaceC1201170hFo;
import android.app.Activity;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.asr.ability.AsrSignalEnum;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class AbsAsrAbility {
    public final InterfaceC1201170hFo LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final C1201290hG0 LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public void LIZJ() {
    }

    public abstract void LIZLLL(boolean z);

    public abstract void LJ();

    public final void LIZ() {
        if (!this.LIZJ && this.LIZ.LJIIZILJ() && this.LIZIZ) {
            AsrRecorder asrRecorder = (AsrRecorder) this.LJFF.getValue();
            TransmitHandler transmitHandler = asrRecorder.LJIIIZ;
            if (transmitHandler != null) {
                QmiHandler.removeMessages2(transmitHandler, 1);
            }
            asrRecorder.LJIIL = true;
            LIZJ();
        }
    }

    public final void LIZIZ() {
        T value = this.LIZ.LJIIIZ().getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(this.LIZ.LIZIZ().getValue(), bool)) {
            C1174090gY8.LIZ(this.LIZ.LJIILJJIL(), AsrSignalEnum.READY);
        }
    }

    public final void LJI() {
        if (this.LIZJ) {
            return;
        }
        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 777);
        if (this.LIZ.LJIIZILJ()) {
            aLambdaS857S0100000_26.invoke();
            return;
        }
        InterfaceC1201170hFo interfaceC1201170hFo = this.LIZ;
        FragmentActivity activity = interfaceC1201170hFo.getActivity();
        Intrinsics.checkNotNullParameter(activity, "activity");
        interfaceC1201170hFo.LJFF(EzPermission.isGranted(activity, "android.permission.RECORD_AUDIO"));
        if (this.LIZ.LJIIZILJ()) {
            aLambdaS857S0100000_26.invoke();
            return;
        }
        this.LIZJ = true;
        final FragmentActivity activity2 = this.LIZ.getActivity();
        final C1201290hG0 c1201290hG0 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        if (c1201290hG0 != null) {
            c1201290hG0.LIZLLL();
        }
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("107843842", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
        }
        final C1201310hG2 c1201310hG2 = new C1201310hG2(activity2);
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity2, TokenCert.Companion.with("bpea-voice_search_request_permission"));
        ezPermissionRequestBuilderWith.permissions("android.permission.RECORD_AUDIO");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0hG1
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                C1201310hG2 c1201310hG22 = c1201310hG2;
                c1201310hG22.getClass();
                QmiHandler.removeCallbacksAndMessages2(SearchTool.LJII(), null);
                if (c1201310hG22.LIZIZ) {
                    c1201310hG22.LIZ.LIZJ();
                }
                c1201310hG22.LIZIZ = false;
                if (C776220UQf.LIZ()) {
                    RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("107843842");
                }
                if (!z) {
                    FragmentActivity fragmentActivity = activity2;
                    InterfaceC1201340hG5 interfaceC1201340hG5 = c1201290hG0;
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                    duxAlertDialogBuilder.title(fragmentActivity.getString(R.string.__res_0x7f117844, AppContextManager.INSTANCE.getStringAppName()));
                    duxAlertDialogBuilder.message(fragmentActivity.getString(R.string.__res_0x7f117843));
                    String string = fragmentActivity.getString(R.string.__res_0x7f117841);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    duxAlertDialogBuilder.positiveButton(string, new ALambdaS602S0200000_26(fragmentActivity, interfaceC1201340hG5, 9));
                    String string2 = fragmentActivity.getString(R.string.__res_0x7f117842);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    duxAlertDialogBuilder.negativeButton(string2, new ALambdaS963S0100000_26(interfaceC1201340hG5, 43));
                    duxAlertDialogBuilder.show();
                    if (interfaceC1201340hG5 != null) {
                        interfaceC1201340hG5.LIZIZ();
                    }
                    InterfaceC1201340hG5 interfaceC1201340hG52 = c1201290hG0;
                    if (interfaceC1201340hG52 != null) {
                        interfaceC1201340hG52.LIZ(false);
                        return;
                    }
                    return;
                }
                InterfaceC1201340hG5 interfaceC1201340hG53 = c1201290hG0;
                if (interfaceC1201340hG53 == null) {
                    return;
                }
                interfaceC1201340hG53.LIZ(true);
            }
        });
    }

    public final void LJII() {
        if (this.LIZJ) {
            return;
        }
        if (this.LIZ.LJIIZILJ() && this.LIZIZ) {
            AsrController asrController = (AsrController) this.LJ.getValue();
            asrController.LJFF = "";
            asrController.LJI = "";
            asrController.LJII = null;
            asrController.LJIIJ = false;
            asrController.LJIIJJI = false;
            asrController.LIZ.LIZ().setValue("");
            asrController.LIZ.LIZLLL(0);
            asrController.LIZ.LJIILLIIL("");
            QmiHandler.removeMessages2(asrController.LIZLLL, 3);
            QmiHandler.removeMessages2(asrController.LIZLLL, 6);
            asrController.LIZLLL.sendEmptyMessage(2);
            AsrRecorder asrRecorder = (AsrRecorder) this.LJFF.getValue();
            TransmitHandler transmitHandler = asrRecorder.LJIIIZ;
            if (transmitHandler != null) {
                QmiHandler.removeMessages2(transmitHandler, 1);
            }
            asrRecorder.LJIIL = true;
        }
        this.LIZIZ = false;
    }

    public void LJFF(AsrSignalEnum signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        InterfaceC1201170hFo interfaceC1201170hFo = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsAsrAbility signal: ");
        sb.append(signal);
        interfaceC1201170hFo.d(StringBuilderCache.release(sb));
        switch (C1201220hFt.LIZ[signal.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                LJII();
                break;
            case 5:
                AsrController asrController = (AsrController) this.LJ.getValue();
                if (asrController.LIZ.LJIILL() > 0) {
                    asrController.LIZLLL.sendEmptyMessageDelayed(6, asrController.LIZ.LJIILL());
                }
                asrController.LIZ.LIZJ();
                break;
            case 6:
                LJII();
                break;
        }
    }

    public AbsAsrAbility(AbstractC1191560h0J asrContext) {
        Intrinsics.checkNotNullParameter(asrContext, "asrContext");
        this.LIZ = asrContext;
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0hFx
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                if (!z) {
                    C1174090gY8.LIZ(this.a.LIZ.LJIILJJIL(), AsrSignalEnum.NOT_FOCUSABLE);
                }
            }
        };
        this.LIZLLL = new C1201290hG0(this);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 775));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 776));
        asrContext.LJII.observe(asrContext.getLifecycleOwner(), new C0K29(new ALambdaS910S0100000_26(this, 382)));
        asrContext.LJ.observe(asrContext.getLifecycleOwner(), new C0K29(new ALambdaS910S0100000_26(this, 383)));
        asrContext.LIZLLL.observe(asrContext.getLifecycleOwner(), new C0K29(new ALambdaS910S0100000_26(this, 384)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(asrContext.getActivity().getWindow()).getViewTreeObserver().addOnWindowFocusChangeListener(onWindowFocusChangeListener);
        FragmentActivity activity = asrContext.getActivity();
        Intrinsics.checkNotNullParameter(activity, "activity");
        asrContext.LIZ = EzPermission.isGranted(activity, "android.permission.RECORD_AUDIO");
    }
}
