package com.bytedance.android.livesdk.widget;

import X.C02ZF;
import X.C0XNL;
import X.C936910aNa;
import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class SafeFrameLayout extends FrameLayout {
    public boolean com_bytedance_android_livesdk_widget_SafeFrameLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdk_widget_SafeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public SafeFrameLayout(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void restoreHierarchyState(SparseArray<Parcelable> sparseArray) throws JSONException {
        try {
            super.restoreHierarchyState(sparseArray);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.saf26", "res7hiesta1", "java/lang/Exception", ProfileManager.VERSION);
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "error_msg", e.toString());
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            JSONObject jSONObject2 = new JSONObject();
            int i = 1;
            if (getId() != -1) {
                arrayList.add(Integer.valueOf(getId()));
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C02ZF.LIZ(this), C02ZF.LIZIZ(this, arrayList, hashSet));
                jSONObject2.put("view_info", jSONObject3);
                if (!CollectionUtils.isEmpty(hashSet)) {
                    jSONObject2.put("repeat_id", TextUtils.join(", ", hashSet));
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.vie26", "gvtre", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            BaseMonitor.LJIILL(jSONObject, "dump", jSONObject2);
            if (jSONObject2.optJSONObject("repeat_id") == null) {
                i = 0;
            }
            C936910aNa.LJIIIIZZ("ttlive_xg_restore_dump", i, jSONObject);
        }
    }

    public SafeFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_android_livesdk_widget_SafeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SafeFrameLayout safeFrameLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(safeFrameLayout.com_bytedance_android_livesdk_widget_SafeFrameLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, safeFrameLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.saf26", "com_bytedance_android_livesdk_widget_SafeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SafeFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
