package com.ss.android.ugc.aweme.qrcode.ecom.view;

import X.C03BT;
import X.C0XNL;
import X.C1224420hrJ;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.ecom.util.ScanPermissionHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PermissionGuideView extends FrameLayout {
    public Map<Integer, View> a;
    public Function0<Unit> b;
    public Function1<? super Integer, Unit> c;
    public int d;

    public final Function0<Unit> getGrantedCallback() {
        return this.b;
    }

    public final int getState() {
        return this.d;
    }

    public final Function1<Integer, Unit> getStateChangeCallback() {
        return this.c;
    }

    public final void LIZIZ() {
        final Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (EzPermission.isGranted(activity, "android.permission.CAMERA")) {
                Function0<Unit> function0 = this.b;
                if (function0 != null) {
                    function0.invoke();
                }
                ViewExtensionsKt.makeGone(this);
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(this);
            final C1224420hrJ c1224420hrJ = new C1224420hrJ(activity);
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-camera_qrcode_scan_request_permission"));
            ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0hrI
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    C0L19 c0l19;
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    C1224420hrJ c1224420hrJ2 = c1224420hrJ;
                    TransmitHandler transmitHandler = c1224420hrJ2.LIZIZ;
                    if (transmitHandler != null) {
                        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                    }
                    if (c1224420hrJ2.LIZJ && (c0l19 = c1224420hrJ2.LIZ) != null) {
                        c0l19.LIZJ();
                    }
                    c1224420hrJ2.LIZJ = false;
                    if (z) {
                        Function0<Unit> grantedCallback = this.getGrantedCallback();
                        if (grantedCallback != null) {
                            grantedCallback.invoke();
                            return;
                        }
                        return;
                    }
                    ScanPermissionHelper.LIZIZ(activity);
                }
            });
        }
    }

    public final void setGrantedCallback(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setStateChangeCallback(Function1<? super Integer, Unit> function1) {
        this.c = function1;
    }

    public final void setAlbumListener(Function1<? super View, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        View viewLIZ = LIZ(R.id.s_u_res_0x7f0a7ea5);
        if (viewLIZ != null) {
            ViewExtensionFunctionsKt.onDebounceClick(1000L, viewLIZ, onClick);
        }
    }

    public final void setMyQrCodeListener(Function1<? super View, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        View viewLIZ = LIZ(R.id.s_t);
        if (viewLIZ != null) {
            ViewExtensionFunctionsKt.onDebounceClick(1000L, viewLIZ, onClick);
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.eco.v.PermissionGuideView", "com_ss_android_ugc_aweme_qrcode_ecom_view_PermissionGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setState(int i) {
        this.d = i;
        if (i == 1) {
            View viewLIZ = LIZ(R.id.s_t);
            if (viewLIZ != null) {
                ViewExtensionsKt.LJIIIIZZ(viewLIZ);
            }
            View viewLIZ2 = LIZ(R.id.s_7);
            if (viewLIZ2 != null) {
                ViewExtensionsKt.makeGone(viewLIZ2);
            }
        } else {
            View viewLIZ3 = LIZ(R.id.s_t);
            if (viewLIZ3 != null) {
                ViewExtensionsKt.makeGone(viewLIZ3);
            }
            View viewLIZ4 = LIZ(R.id.s_7);
            if (viewLIZ4 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewLIZ4);
            }
        }
        Function1<? super Integer, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.d));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionGuideView(Context context, AttributeSet attributeSet) {
        View viewLIZ;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d44b1, this);
        View viewLIZ2 = LIZ(R.id.c09);
        if (viewLIZ2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(1000L, viewLIZ2, new ALambdaS910S0100000_26(this, 230));
        }
        View viewLIZ3 = LIZ(R.id.s_7);
        if (viewLIZ3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(1000L, viewLIZ3, new ALambdaS910S0100000_26(this, 231));
        }
        if (CommodityScanSettings.INSTANCE.getFixQr2760() && (viewLIZ = LIZ(R.id.s_7)) != null) {
            ViewExtensionsKt.makeGone(viewLIZ);
        }
        ((TextView) LIZ(R.id.s_c_res_0x7f0a7edd)).setText(C03BT.LIZIZ.permissionTitleText());
    }
}
