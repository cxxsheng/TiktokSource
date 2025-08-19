package com.ss.android.ugc.aweme.profile.tab.lynx;

import X.C0XNL;
import X.C1533520ptr;
import X.C1533530pts;
import X.InterfaceC1323950kRq;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.tab.lynx.AnnieXTabView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXTabView extends FrameLayout implements InterfaceC1323950kRq {
    public AnnieXLynxView a;
    public AnnieXLynxModel b;
    public long c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String g;
    public final C1533530pts h;
    public final C1533520ptr i;

    @Override // X.InterfaceC1323950kRq
    public final boolean isTop() {
        return this.d;
    }

    public final String getSessionId() {
        AnnieXLynxModel annieXLynxModel = this.b;
        if (annieXLynxModel != null) {
            return annieXLynxModel.getSessionId();
        }
        return null;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            return;
        }
        super.onConfigurationChanged(configuration);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.AnnieXTabView", "com_ss_android_ugc_aweme_profile_tab_lynx_AnnieXTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0pts] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ptr] */
    public AnnieXTabView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.f = "profile_tab_top_arrived";
        this.g = "profile_tab_top_left";
        this.h = new JsEventSubscriber() { // from class: X.0pts
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), this.a.f)) {
                    this.a.d = true;
                }
            }
        };
        this.i = new JsEventSubscriber() { // from class: X.0ptr
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), this.a.g)) {
                    this.a.d = false;
                }
            }
        };
        if (IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0pmo
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws JSONException {
                    String str;
                    AnnieXTabView annieXTabView = this.a;
                    Context context2 = context;
                    int i9 = i3 - i;
                    if (i9 != i7 - i5 || i4 - i2 != i8 - i6) {
                        int i10 = i4 - i2;
                        AnnieXLynxView annieXLynxView = annieXTabView.a;
                        if (annieXLynxView != null) {
                            annieXLynxView.updateScreenMetrics(i9, i10);
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (context2.getResources().getConfiguration().orientation == 2) {
                            str = "landscape";
                        } else {
                            str = "portrait";
                        }
                        jSONObject.put("screenOrientation", str);
                        float f = i10;
                        jSONObject.put("screenHeight", UIUtils.px2dip(context2, f));
                        float f2 = i9;
                        jSONObject.put("screenWidth", UIUtils.px2dip(context2, f2));
                        jSONObject.put("kitViewHeight", UIUtils.px2dip(context2, f));
                        jSONObject.put("kitViewWidth", UIUtils.px2dip(context2, f2));
                        AnnieXLynxView annieXLynxView2 = annieXTabView.a;
                        if (annieXLynxView2 != null) {
                            annieXLynxView2.sendEvent("screenOrientationChange", jSONObject, true);
                        }
                    }
                }
            });
        }
    }
}
