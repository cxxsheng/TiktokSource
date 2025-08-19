package com.bytedance.android.xr.fusion.view;

import X.C0XNL;
import X.C1822560xQ3;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class ChatBottomBtnPanel extends FrameLayout {
    public boolean a;
    public RoomState b;
    public Map<Integer, ? extends View> c;
    public XrRoomInfo d;
    public final int e;

    public final void LIZIZ() {
        this.b = RoomState.CALLING;
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS867S0100000_36(this, 136));
    }

    public final void LIZJ() {
        this.b = RoomState.ONTHECALL;
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS867S0100000_36(this, 137));
    }

    public final void LIZLLL() {
        this.b = RoomState.RINGING;
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS867S0100000_36(this, 138));
    }

    public final void setCameraOn(boolean z) {
        this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.ChatBottomBtnPanel", "com_bytedance_android_xr_fusion_view_ChatBottomBtnPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int... iArr) {
        Number numberValueOf;
        Number numberValueOf2;
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i = 0;
        while (true) {
            View view = null;
            if (i >= length) {
                break;
            }
            int i2 = iArr[i];
            Map<Integer, ? extends View> map = this.c;
            if (map != null) {
                view = map.get(Integer.valueOf(i2));
            }
            arrayList.add(view);
            i++;
        }
        List<View> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call configButtons start, ");
        sb.append(listFilterNotNull.size());
        sb.append(", ");
        String string = Arrays.toString(iArr);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "xr/guyan", StringBuilderCache.release(sb), 1);
        for (View view2 : listFilterNotNull) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call configButtons view is visible? ");
            sb2.append(view2.getVisibility());
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "xr/guyan", StringBuilderCache.release(sb2), 1);
        }
        int size = listFilterNotNull.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                    StringBuilder sb3 = new StringBuilder("call configButtons size = error, ");
                    String string2 = Arrays.toString(iArr);
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    sb3.append(string2);
                    C1822560xQ3.LIZLLL(xrRtcLogger3, null, "xr/guyan", sb3.toString(), 1);
                    return;
                }
                XrRtcLogger xrRtcLogger4 = XrRtcLogger.LIZ;
                C1822560xQ3.LIZLLL(xrRtcLogger4, null, "xr/guyan", "call configButtons size = 3", 1);
                View view3 = (View) listFilterNotNull.get(0);
                View view4 = (View) listFilterNotNull.get(1);
                View view5 = (View) listFilterNotNull.get(2);
                int i3 = this.e;
                if (i3 > 0) {
                    numberValueOf2 = Double.valueOf(i3 * 0.1154d);
                } else {
                    numberValueOf2 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                int iIntValue = numberValueOf2.intValue();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view3.getLayoutParams().width, view3.getLayoutParams().height);
                layoutParams.gravity = 8388611;
                layoutParams.setMarginStart(iIntValue);
                addView(view3, layoutParams);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(view4.getLayoutParams().width, view4.getLayoutParams().height);
                layoutParams2.gravity = 17;
                addView(view4, layoutParams2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(view5.getLayoutParams().width, view5.getLayoutParams().height);
                layoutParams3.gravity = 8388613;
                layoutParams3.setMarginEnd(iIntValue);
                addView(view5, layoutParams3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("call config3Button, width1 = ");
                sb4.append(view3.getLayoutParams().width);
                sb4.append(", height1 = ");
                sb4.append(view3.getLayoutParams().height);
                sb4.append(" width2 = ");
                sb4.append(view4.getLayoutParams().width);
                sb4.append(", height2 = ");
                sb4.append(view4.getLayoutParams().height);
                sb4.append(" width3 = ");
                sb4.append(view5.getLayoutParams().width);
                sb4.append(", height3 = ");
                sb4.append(view5.getLayoutParams().height);
                sb4.append(" now size ");
                sb4.append(getChildCount());
                C1822560xQ3.LIZLLL(xrRtcLogger4, null, "xr/guyan", StringBuilderCache.release(sb4), 1);
                return;
            }
            XrRtcLogger xrRtcLogger5 = XrRtcLogger.LIZ;
            C1822560xQ3.LIZLLL(xrRtcLogger5, null, "xr/guyan", "call configButtons size = 2", 1);
            View view6 = (View) listFilterNotNull.get(0);
            View view7 = (View) listFilterNotNull.get(1);
            int i4 = this.e;
            if (i4 > 0) {
                numberValueOf = Double.valueOf(i4 * 0.159d);
            } else {
                numberValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            int iIntValue2 = numberValueOf.intValue();
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(view6.getLayoutParams().width, view6.getLayoutParams().height);
            layoutParams4.gravity = 8388611;
            layoutParams4.setMarginStart(iIntValue2);
            addView(view6, layoutParams4);
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(view7.getLayoutParams().width, view7.getLayoutParams().height);
            layoutParams5.gravity = 8388613;
            layoutParams5.setMarginEnd(iIntValue2);
            addView(view7, layoutParams5);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("call config2Button, width1 = ");
            sb5.append(view6.getLayoutParams().width);
            sb5.append(", height1 = ");
            sb5.append(view6.getLayoutParams().height);
            sb5.append(" width2 = ");
            sb5.append(view7.getLayoutParams().width);
            sb5.append(", height2 = ");
            sb5.append(view7.getLayoutParams().height);
            sb5.append(" now size ");
            sb5.append(getChildCount());
            C1822560xQ3.LIZLLL(xrRtcLogger5, null, "xr/guyan", StringBuilderCache.release(sb5), 1);
            return;
        }
        XrRtcLogger xrRtcLogger6 = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger6, null, "xr/guyan", "call configButtons size = 1", 1);
        View view8 = (View) listFilterNotNull.get(0);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(view8.getLayoutParams().width, view8.getLayoutParams().height);
        layoutParams6.gravity = 17;
        addView(view8, layoutParams6);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("call config1Button, width = ");
        sb6.append(view8.getLayoutParams().width);
        sb6.append(", height = ");
        sb6.append(view8.getLayoutParams().height);
        sb6.append(", now size ");
        sb6.append(getChildCount());
        C1822560xQ3.LIZLLL(xrRtcLogger6, null, "xr/guyan", StringBuilderCache.release(sb6), 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBottomBtnPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = RoomState.START;
        AhaUtil.Companion.getClass();
        this.e = UIUtils.getScreenWidth(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.android.xr.fusion.view.ChatBottomBtnPanel r14, boolean r15, boolean r16, java.lang.String r17, int r18) {
        /*
            Method dump skipped, instructions count: 2048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.ChatBottomBtnPanel.LJ(com.bytedance.android.xr.fusion.view.ChatBottomBtnPanel, boolean, boolean, java.lang.String, int):void");
    }
}
