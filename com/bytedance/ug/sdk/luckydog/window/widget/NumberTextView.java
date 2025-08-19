package com.bytedance.ug.sdk.luckydog.window.widget;

import X.C0XNL;
import X.C1146870fqE;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes45.dex */
public class NumberTextView extends AppCompatTextView {
    public static final Map<String, Typeface> a = new HashMap();

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.w.num2", "com_bytedance_ug_sdk_luckydog_window_widget_NumberTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NumberTextView(Context context, AttributeSet attributeSet) {
        Typeface typefaceCreateFromAsset;
        super(context, attributeSet);
        HashMap map = (HashMap) a;
        if (map.containsKey("Byte-Number-center-v1.ttf")) {
            typefaceCreateFromAsset = (Typeface) map.get("Byte-Number-center-v1.ttf");
            if (typefaceCreateFromAsset == null) {
                return;
            }
        } else {
            try {
                C1146870fqE.LIZ.getClass();
                typefaceCreateFromAsset = Typeface.createFromAsset(LuckyDogSDKConfigManager.LIZIZ().getAssets(), "fonts/Byte-Number-center-v1.ttf");
                if (typefaceCreateFromAsset == null) {
                    return;
                } else {
                    ((HashMap) a).put("Byte-Number-center-v1.ttf", typefaceCreateFromAsset);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.w.num2", "gtyfac", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        setTypeface(typefaceCreateFromAsset);
    }
}
