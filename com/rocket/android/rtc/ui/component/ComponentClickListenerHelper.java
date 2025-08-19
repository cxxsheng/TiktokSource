package com.rocket.android.rtc.ui.component;

import X.C1811910x8s;
import X.C1812040x95;
import X.C1812410x9g;
import X.C1814480xD1;
import X.C1817500xHt;
import X.C1822560xQ3;
import X.InterfaceC1811290x7s;
import X.InterfaceC1811970x8y;
import X.InterfaceC1812000x91;
import X.InterfaceC1812020x93;
import X.InterfaceC1823580xRh;
import X.ViewOnClickListenerC1274804s3;
import android.content.Context;
import android.view.View;
import com.bytedance.android.xr.business.ab.XrBeautyTipsExp;
import com.bytedance.android.xr.business.ab.XrEffectIconOpt;
import com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.rocket.android.rtc.ui.component.ComponentClickListenerHelper;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class ComponentClickListenerHelper {
    public final Function0<List<InterfaceC1812000x91>> LIZ;
    public final String LIZIZ;
    public final InterfaceC1812020x93 LIZJ;
    public XrRoomInfo LIZLLL;
    public Context LJ;
    public final C1811910x8s LJFF;
    public final ViewOnClickListenerC1274804s3 LJI;

    static {
        new Object() { // from class: X.0x9C
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.view.View r12, java.lang.String r13) {
        /*
            r0 = 2
            r12.setImportantForAccessibility(r0)
            android.content.Context r1 = r12.getContext()
            java.lang.String r0 = "accessibility"
            java.lang.Object r8 = r1.getSystemService(r0)
            boolean r0 = r8 instanceof android.view.accessibility.AccessibilityManager
            r2 = 0
            if (r0 == 0) goto L82
            android.view.accessibility.AccessibilityManager r8 = (android.view.accessibility.AccessibilityManager) r8
            if (r8 == 0) goto L82
            r4 = 101307(0x18bbb, float:1.41961E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r3 = 1
            if (r0 != 0) goto L87
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1 = 0
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L87
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r11.<init>(r1, r0)
            r0 = 574093097(0x2237f729, float:2.493197E-18)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 101307(0x18bbb, float:1.41961E-40)
            java.lang.String r6 = "android/view/accessibility/AccessibilityManager"
            java.lang.String r7 = "getEnabledAccessibilityServiceList"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L5d:
            java.lang.String r1 = "getEnabledAccessibilityServiceList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L82
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L83
            r12.setAccessibilityPaneTitle(r13)
            r12.setAccessibilityPaneTitle(r2)
        L76:
            kotlin.jvm.internal.ALambdaS860S0100000_29 r2 = new kotlin.jvm.internal.ALambdaS860S0100000_29
            r0 = 95
            r2.<init>(r12, r0)
            r0 = 100
            com.ss.android.ugc.aweme.utils.ThreadExtensionKt.LIZLLL(r0, r2)
        L82:
            return
        L83:
            r12.announceForAccessibility(r13)
            goto L76
        L87:
            java.util.List r0 = r8.getEnabledAccessibilityServiceList(r3)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper.LIZIZ(android.view.View, java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0x8s] */
    public ComponentClickListenerHelper(XrComponentController$1 getComponent, String callId, AvCallViewDelegate$getComponentListener$1 componentListener) {
        Intrinsics.checkNotNullParameter(getComponent, "getComponent");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(componentListener, "componentListener");
        this.LIZ = getComponent;
        this.LIZIZ = callId;
        this.LIZJ = componentListener;
        componentListener.LJJIIZ(new InterfaceC1811290x7s() { // from class: X.0x8t
            @Override // X.InterfaceC1811290x7s
            public final void LIZ(boolean z, boolean z2) throws JSONException {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCameraClick. isOpen=");
                sb.append(z);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentClickListenerHelper", StringBuilderCache.release(sb), 1);
                List<InterfaceC1812000x91> listInvoke = this.LIZ.LIZ.invoke();
                ComponentClickListenerHelper componentClickListenerHelper = this.LIZ;
                for (InterfaceC1812000x91 interfaceC1812000x91 : listInvoke) {
                    componentClickListenerHelper.LIZ(interfaceC1812000x91, z, z2);
                    interfaceC1812000x91.LLILZLL();
                }
            }
        });
        this.LJFF = new InterfaceC1823580xRh() { // from class: X.0x8s
            @Override // X.InterfaceC1823580xRh
            @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
            public final void LJIIIIZZ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) throws JSONException {
                boolean zIsFrontCamera;
                Intrinsics.checkNotNullParameter(source, "source");
                C1814820xDZ c1814820xDZ = C1814770xDU.f3758Y.h;
                if (c1814820xDZ != null) {
                    zIsFrontCamera = c1814820xDZ.LIZ.isFrontCamera();
                } else {
                    zIsFrontCamera = true;
                }
                List<InterfaceC1812000x91> listInvoke = this.a.LIZ.invoke();
                ComponentClickListenerHelper componentClickListenerHelper = this.a;
                for (InterfaceC1812000x91 interfaceC1812000x91 : listInvoke) {
                    componentClickListenerHelper.LIZ(interfaceC1812000x91, z, zIsFrontCamera);
                    interfaceC1812000x91.LLILZLL();
                }
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIL(int i, Boolean bool, String source, boolean z) {
                String strLJIIZILJ;
                View view;
                View view2;
                View view3;
                int i2;
                Intrinsics.checkNotNullParameter(source, "source");
                List<InterfaceC1812000x91> listInvoke = this.a.LIZ.invoke();
                ComponentClickListenerHelper componentClickListenerHelper = this.a;
                for (InterfaceC1812000x91 interfaceC1812000x91 : listInvoke) {
                    componentClickListenerHelper.getClass();
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("changeMicrophoneUI. isMicOn=");
                    sb.append(z);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentClickListenerHelper", StringBuilderCache.release(sb), 1);
                    InterfaceC1811970x8y interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LIZLLL;
                    InterfaceC1811970x8y interfaceC1811970x8y2 = interfaceC1812000x91.LIZJ().LIZ.LJ;
                    XrRoomInfo xrRoomInfo = componentClickListenerHelper.LIZLLL;
                    if (xrRoomInfo != null) {
                        strLJIIZILJ = xrRoomInfo.LJIIZILJ();
                    } else {
                        strLJIIZILJ = null;
                    }
                    C1814480xD1.LIZLLL(strLJIIZILJ);
                    if (z) {
                        if (interfaceC1811970x8y != null) {
                            interfaceC1811970x8y.LIZ(true);
                        }
                        if (interfaceC1811970x8y != null) {
                            interfaceC1811970x8y.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087526));
                        }
                        if (interfaceC1811970x8y2 != null) {
                            interfaceC1811970x8y2.LIZ(true);
                            interfaceC1811970x8y2.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087526));
                        }
                    } else {
                        if (interfaceC1811970x8y != null) {
                            interfaceC1811970x8y.LIZ(false);
                        }
                        if (interfaceC1811970x8y != null) {
                            interfaceC1811970x8y.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087527));
                        }
                        if (interfaceC1811970x8y2 != null) {
                            interfaceC1811970x8y2.LIZ(false);
                            interfaceC1811970x8y2.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087527));
                        }
                    }
                    C1812410x9g c1812410x9g = C1812410x9g.LIZ;
                    if (interfaceC1811970x8y != null) {
                        view = interfaceC1811970x8y.getView();
                    } else {
                        view = null;
                    }
                    Context context = componentClickListenerHelper.LJ;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    C1812410x9g.LJFF(c1812410x9g, 2, view, false, context.getResources().getString(R.string.__res_0x7f11bae7), componentClickListenerHelper.LIZIZ, z, 68);
                    if (interfaceC1811970x8y2 != null) {
                        view2 = interfaceC1811970x8y2.getView();
                    } else {
                        view2 = null;
                    }
                    Context context2 = componentClickListenerHelper.LJ;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    C1812410x9g.LJFF(c1812410x9g, 2, view2, false, context2.getResources().getString(R.string.__res_0x7f11bae7), componentClickListenerHelper.LIZIZ, z, 68);
                    if (interfaceC1811970x8y != null && (view3 = interfaceC1811970x8y.getView()) != null) {
                        Context context3 = componentClickListenerHelper.LJ;
                        if (context3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context3 = null;
                        }
                        if (z) {
                            i2 = R.string.__res_0x7f11bae9;
                        } else {
                            i2 = R.string.__res_0x7f11bae8;
                        }
                        String string = context3.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        ComponentClickListenerHelper.LIZIZ(view3, string);
                    }
                }
            }
        };
        this.LJI = C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.rocket.android.rtc.ui.component.ComponentClickListenerHelper$forbidClickListener$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "forbidClickListener invoke.", 1);
                XrToast.LIZLLL(XrToast.a, this.this$0.LIZIZ, R.string.__res_0x7f11ba4c, ToastType.TYPE_NORMAL, null, 8);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZ(InterfaceC1812000x91 interfaceC1812000x91, boolean z, boolean z2) throws JSONException {
        String strLJIIZILJ;
        XrRoomInfo xrRoomInfo;
        View view;
        XrRoomInfo xrRoomInfo2;
        InterfaceC1811970x8y interfaceC1811970x8y;
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        int i;
        XrRoomInfo xrRoomInfo3;
        XrRoomInfo xrRoomInfo4;
        InterfaceC1811970x8y interfaceC1811970x8y2;
        View view7;
        View view8;
        View view9;
        View view10;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCameraUI. openCamera=");
        sb.append(z);
        Context context = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentClickListenerHelper", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo5 = this.LIZLLL;
        if (xrRoomInfo5 != null) {
            strLJIIZILJ = xrRoomInfo5.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        C1814480xD1.LIZJ(strLJIIZILJ);
        if (z) {
            InterfaceC1811970x8y interfaceC1811970x8y3 = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
            if (interfaceC1811970x8y3 != null) {
                interfaceC1811970x8y3.LIZ(true);
            }
            InterfaceC1811970x8y interfaceC1811970x8y4 = interfaceC1812000x91.LIZJ().LIZ.LJII;
            if (interfaceC1811970x8y4 != null && (view10 = interfaceC1811970x8y4.getView()) != null) {
                view10.setVisibility(0);
            }
            InterfaceC1811970x8y interfaceC1811970x8y5 = interfaceC1812000x91.LIZJ().LIZ.LJII;
            if (interfaceC1811970x8y5 != null && (view9 = interfaceC1811970x8y5.getView()) != null) {
                view9.setAlpha(1.0f);
            }
            InterfaceC1811970x8y interfaceC1811970x8y6 = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
            if (interfaceC1811970x8y6 != null) {
                interfaceC1811970x8y6.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087525));
            }
            InterfaceC1811970x8y interfaceC1811970x8y7 = interfaceC1812000x91.LIZJ().LIZ.LJIILJJIL;
            if (interfaceC1811970x8y7 != null && (view8 = interfaceC1811970x8y7.getView()) != null) {
                view8.setVisibility(0);
            }
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentClickListenerHelper", "changeCameraUI. beauty, effect visible", 1);
            XrRoomInfo xrRoomInfo6 = this.LIZLLL;
            if (xrRoomInfo6 != null && !xrRoomInfo6.LJJIJIIJI() && (interfaceC1811970x8y2 = interfaceC1812000x91.LIZJ().LIZ.LJIILIIL) != null && (view7 = interfaceC1811970x8y2.getView()) != null) {
                C1812410x9g.LIZ.getClass();
                C1812410x9g.LIZLLL(0, view7);
                if (!XrEffectIconOpt.LIZ()) {
                    String str = C1817500xHt.LIZ;
                    C1817500xHt.LJJIII(this.LIZLLL);
                }
            }
        } else {
            InterfaceC1811970x8y interfaceC1811970x8y8 = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
            if (interfaceC1811970x8y8 != null) {
                interfaceC1811970x8y8.LIZ(false);
            }
            InterfaceC1811970x8y interfaceC1811970x8y9 = interfaceC1812000x91.LIZJ().LIZ.LJII;
            if (interfaceC1811970x8y9 != null && (view3 = interfaceC1811970x8y9.getView()) != null) {
                view3.setAlpha(0.5f);
            }
            InterfaceC1811970x8y interfaceC1811970x8y10 = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
            if (interfaceC1811970x8y10 != null) {
                interfaceC1811970x8y10.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087524));
            }
            InterfaceC1811970x8y interfaceC1811970x8y11 = interfaceC1812000x91.LIZJ().LIZ.LJIILJJIL;
            if (interfaceC1811970x8y11 != null && (view2 = interfaceC1811970x8y11.getView()) != null) {
                view2.setVisibility(8);
            }
            if (XrBeautyTipsExp.LIZ() && (interfaceC1811970x8y = interfaceC1812000x91.LIZJ().LIZ.LJIILJJIL) != null) {
                interfaceC1811970x8y.LJJIZ();
            }
            if ((!XrEffectIconOpt.LIZ() || ((xrRoomInfo2 = this.LIZLLL) != null && !xrRoomInfo2.LJJIIZI())) && (xrRoomInfo = this.LIZLLL) != null && !xrRoomInfo.LJJIJIIJI()) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentClickListenerHelper", "changeCameraUI. beauty, effect gone", 1);
                InterfaceC1811970x8y interfaceC1811970x8y12 = interfaceC1812000x91.LIZJ().LIZ.LJIILIIL;
                if (interfaceC1811970x8y12 != null && (view = interfaceC1811970x8y12.getView()) != null) {
                    C1812410x9g.LIZ.getClass();
                    C1812410x9g.LIZLLL(8, view);
                }
            }
        }
        if (XrEffectIconOpt.LIZ() && (((xrRoomInfo3 = this.LIZLLL) != null && xrRoomInfo3.LJJIIZI()) || (z && (xrRoomInfo4 = this.LIZLLL) != null && !xrRoomInfo4.LJJIJIIJI()))) {
            String str2 = C1817500xHt.LIZ;
            C1817500xHt.LJJIII(this.LIZLLL);
        }
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        InterfaceC1811970x8y interfaceC1811970x8y13 = interfaceC1812000x91.LIZJ().LIZ.LJII;
        if (interfaceC1811970x8y13 != null) {
            view4 = interfaceC1811970x8y13.getView();
        } else {
            view4 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 1, view4, z, null, this.LIZIZ, z2, 72);
        InterfaceC1811970x8y interfaceC1811970x8y14 = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
        if (interfaceC1811970x8y14 != null) {
            view5 = interfaceC1811970x8y14.getView();
        } else {
            view5 = null;
        }
        Context context2 = this.LJ;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 3, view5, false, context2.getResources().getString(R.string.__res_0x7f11ba08), this.LIZIZ, z, 68);
        InterfaceC1811970x8y interfaceC1811970x8y15 = interfaceC1812000x91.LIZJ().LIZ.LIZJ;
        if (interfaceC1811970x8y15 != null && (view6 = interfaceC1811970x8y15.getView()) != null) {
            Context context3 = this.LJ;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context = context3;
            }
            if (z) {
                i = R.string.__res_0x7f11ba0a;
            } else {
                i = R.string.__res_0x7f11ba09;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZIZ(view6, string);
        }
    }
}
