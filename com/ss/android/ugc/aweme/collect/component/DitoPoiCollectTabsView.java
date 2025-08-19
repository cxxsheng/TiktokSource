package com.ss.android.ugc.aweme.collect.component;

import X.C0XNL;
import X.C943403fh;
import X.C944503fs;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class DitoPoiCollectTabsView extends BaseDitoView<C943403fh> {
    public final Lazy A;
    public Map<Integer, View> v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public final MutableLiveData<JSONObject> getPageScrollStateLiveData() {
        return (MutableLiveData) this.y.getValue();
    }

    public final MutableLiveData<JSONObject> getPageScrolledLiveData() {
        return (MutableLiveData) this.x.getValue();
    }

    public final MutableLiveData<JSONObject> getPageSelectLiveData() {
        return (MutableLiveData) this.w.getValue();
    }

    public final MutableLiveData<JSONObject> getSetCurrentLiveData() {
        return (MutableLiveData) this.z.getValue();
    }

    public final MutableLiveData<JSONObject> getViewPagerReady() {
        return (MutableLiveData) this.A.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2918, this);
        getViewPagerReady().observe(this, new C944503fs(new ALambdaS926S0100000_42(this, 163)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectTabsView", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectTabsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoPoiCollectTabsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 126));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 125));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 124));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, NitaOptAB.OPEN_ALL));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 128));
    }
}
