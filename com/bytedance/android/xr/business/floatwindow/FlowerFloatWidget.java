package com.bytedance.android.xr.business.floatwindow;

import X.C0XNL;
import X.C1812280x9T;
import X.C1812290x9U;
import X.C1814110xCQ;
import X.C1817110xHG;
import X.C1822360xPj;
import X.InterfaceC1815780xF7;
import X.InterfaceC1823720xRv;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.floatwindow.FlowerFloatWidget;
import com.bytedance.android.xr.business.model.FlowerTaskModel;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrCallingTaskSettings;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.MayaAsyncImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FlowerFloatWidget extends MovedFrameLayout {
    public int p;
    public int q;
    public float r;
    public MayaAsyncImageView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f7364t;
    public boolean u;

    public final void LJI() {
        String strLJIIIIZZ;
        boolean z;
        C1812280x9T c1812280x9TLIZJ;
        C1812290x9U c1812290x9ULJ = XrCallingTaskSettings.LJ();
        TextView textView = null;
        if (c1812290x9ULJ != null && (c1812280x9TLIZJ = c1812290x9ULJ.LIZJ()) != null && c1812280x9TLIZJ.LJIIJJI()) {
            strLJIIIIZZ = c1812280x9TLIZJ.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallWidgetOverText，ret=");
        sb.append(strLJIIIIZZ);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
        if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            TextView textView2 = this.f7364t;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipView");
            } else {
                textView = textView2;
            }
            textView.setText(strLJIIIIZZ);
        } else {
            TextView textView3 = this.f7364t;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipView");
            } else {
                textView = textView3;
            }
            textView.setText(getContext().getResources().getString(R.string.__res_0x7f11ba73));
        }
        this.u = true;
    }

    public final void LJ() {
        String strLJI;
        String strLJIIJ;
        C1812280x9T c1812280x9TLIZJ;
        C1812280x9T c1812280x9TLIZJ2;
        C1812290x9U c1812290x9ULJ = XrCallingTaskSettings.LJ();
        if (c1812290x9ULJ != null && (c1812280x9TLIZJ2 = c1812290x9ULJ.LIZJ()) != null && c1812280x9TLIZJ2.LIZ()) {
            strLJI = c1812280x9TLIZJ2.LJI();
        } else {
            strLJI = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallWidgetBgUrl，ret=");
        sb.append(strLJI);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
        if (strLJI != null && strLJI.length() != 0 && XrCallingTaskSettings.LIZLLL() > 0 && XrCallingTaskSettings.LIZJ() > 0) {
            MayaAsyncImageView mayaAsyncImageView = this.s;
            if (mayaAsyncImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgView");
                mayaAsyncImageView = null;
            }
            mayaAsyncImageView.getLayoutParams().width = C1814110xCQ.LIZJ(Integer.valueOf(XrCallingTaskSettings.LIZLLL()));
            MayaAsyncImageView mayaAsyncImageView2 = this.s;
            if (mayaAsyncImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgView");
                mayaAsyncImageView2 = null;
            }
            mayaAsyncImageView2.getLayoutParams().height = C1814110xCQ.LIZJ(Integer.valueOf(XrCallingTaskSettings.LIZJ()));
            MayaAsyncImageView mayaAsyncImageView3 = this.s;
            if (mayaAsyncImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgView");
                mayaAsyncImageView3 = null;
            }
            mayaAsyncImageView3.setUrl(strLJI);
        }
        C1812290x9U c1812290x9ULJ2 = XrCallingTaskSettings.LJ();
        if (c1812290x9ULJ2 != null && (c1812280x9TLIZJ = c1812290x9ULJ2.LIZJ()) != null && c1812280x9TLIZJ.LIZ()) {
            strLJIIJ = c1812280x9TLIZJ.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCallWidgetTextColor，ret=");
        sb2.append(strLJIIJ);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb2));
        if (strLJIIJ != null && strLJIIJ.length() != 0) {
            C1822360xPj.LJIIIIZZ(new ALambdaS205S1100000_29(this, strLJIIJ, 2), null);
        }
    }

    @Override // com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.FlowerFloatWidget", "com_bytedance_android_xr_business_floatwindow_FlowerFloatWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(String str) {
        final String string;
        int iIntValue;
        C1812280x9T c1812280x9TLIZJ;
        C1812290x9U c1812290x9ULJ = XrCallingTaskSettings.LJ();
        TextView textView = null;
        if (c1812290x9ULJ != null && (c1812280x9TLIZJ = c1812290x9ULJ.LIZJ()) != null && c1812280x9TLIZJ.LJIIJJI()) {
            string = c1812280x9TLIZJ.LIZJ();
        } else {
            string = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCallFeedWidgetMiddleText，ret=");
        sb.append(string);
        xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
        if (string == null || string.length() == 0) {
            string = getContext().getResources().getString(R.string.__res_0x7f11ba70);
            Intrinsics.checkNotNull(string);
        }
        Integer numLIZ = XrCallingTaskSettings.LIZ();
        if (numLIZ == null || (iIntValue = numLIZ.intValue()) <= 0) {
            iIntValue = 10;
        }
        TextView textView2 = this.f7364t;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipView");
        } else {
            textView = textView2;
        }
        String string2 = getContext().getResources().getString(R.string.__res_0x7f11ba6e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{string, Integer.valueOf(iIntValue)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
        if (xrRoomInfoLIZJ != null) {
            FlowerTaskModel flowerTaskModel = xrRoomInfoLIZJ.LJI.getFlowerTaskModel();
            InterfaceC1815780xF7 interfaceC1815780xF7 = new InterfaceC1815780xF7() { // from class: com.bytedance.android.xr.business.floatwindow.FlowerFloatWidget$switchFeedMiddleState$1$1
                @Override // X.InterfaceC1815780xF7
                public final void onFinish() {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS867S0100000_36(this.LIZ, 52));
                }

                @Override // X.InterfaceC1815780xF7
                public final void LIZ(final int i) {
                    final FlowerFloatWidget flowerFloatWidget = this.LIZ;
                    final String str3 = string;
                    ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.bytedance.android.xr.business.floatwindow.FlowerFloatWidget$switchFeedMiddleState$1$1$onTimeLeftUpdate$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                            TextView textView3 = flowerFloatWidget.f7364t;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tipView");
                                textView3 = null;
                            }
                            String string3 = flowerFloatWidget.getContext().getResources().getString(R.string.__res_0x7f11ba6e);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            String str4 = String.format(string3, Arrays.copyOf(new Object[]{str3, Integer.valueOf(i + 1)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            textView3.setText(str4);
                            return Unit.INSTANCE;
                        }
                    });
                }
            };
            flowerTaskModel.getClass();
            flowerTaskModel.LJII = interfaceC1815780xF7;
            if (flowerTaskModel.LJIIIIZZ == FlowerTaskModel.CountDownTaskStatus.FINISH) {
                interfaceC1815780xF7.onFinish();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowerFloatWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d453f, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5dy_res_0x7f0acb98);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f7364t = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5dx_res_0x7f0acb97);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.s = (MayaAsyncImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setOnMoveGestureListener(new InterfaceC1823720xRv() { // from class: X.0x9X
            @Override // X.InterfaceC1823720xRv
            public final void LIZ(boolean z) {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LIZLLL(float f) {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LJFF(Function0<Unit> function0) {
            }

            @Override // X.InterfaceC1823720xRv
            public final void LJ(Float f) {
                FlowerFloatWidget flowerFloatWidget = this.LIZ;
                flowerFloatWidget.p = 0;
                flowerFloatWidget.q = 0;
                flowerFloatWidget.getClass();
                this.LIZ.r = 0.0f;
            }

            @Override // X.InterfaceC1823720xRv
            public final void LJI(int i, int i2) {
                FlowerFloatWidget flowerFloatWidget = this.LIZ;
                flowerFloatWidget.p = i;
                flowerFloatWidget.q = i2;
                this.getTranslationX();
                flowerFloatWidget.getClass();
                this.LIZ.r = this.getTranslationY();
            }

            @Override // X.InterfaceC1823720xRv
            public final void LIZIZ(int i, int i2) {
                FlowerFloatWidget flowerFloatWidget = this.LIZ;
                if (flowerFloatWidget.q == 0 && flowerFloatWidget.p == 0) {
                    LJI(i, i2);
                    return;
                }
                float f = (i2 - r1) + flowerFloatWidget.r;
                float f2 = i2;
                if (f2 >= UIUtils.dip2Px(40.0f) && f2 <= UIUtils.getScreenHeight(this.LIZ.getContext()) - UIUtils.dip2Px(50.0f)) {
                    this.setTranslationY(f);
                }
            }
        });
    }
}
