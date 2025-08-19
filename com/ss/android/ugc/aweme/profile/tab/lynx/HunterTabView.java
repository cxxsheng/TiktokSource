package com.ss.android.ugc.aweme.profile.tab.lynx;

import X.C0XNL;
import X.C1562000qdn;
import X.C1562010qdo;
import X.InterfaceC1323950kRq;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegate;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.tab.lynx.HunterTabView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class HunterTabView extends HunterContainerView implements InterfaceC1323950kRq {
    public boolean v;
    public final String w;
    public final String x;
    public final C1562010qdo y;
    public final C1562000qdn z;

    @Override // X.InterfaceC1323950kRq
    public final boolean isTop() {
        return this.v;
    }

    public final BulletContext getBulletContext() {
        HunterBulletDelegate hunterBulletDelegate;
        BulletContainerView bulletContainerView;
        IHunterView hunterView = getHunterView();
        if (!(hunterView instanceof HunterBulletDelegate) || (hunterBulletDelegate = (HunterBulletDelegate) hunterView) == null || (bulletContainerView = hunterBulletDelegate.LIZIZ) == null) {
            return null;
        }
        return bulletContainerView.getBulletContext();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            return;
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.ies.hunter.base.HunterContainerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.HunterTabView", "com_ss_android_ugc_aweme_profile_tab_lynx_HunterTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0qdo] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0qdn] */
    public HunterTabView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = true;
        this.w = "profile_tab_top_arrived";
        this.x = "profile_tab_top_left";
        this.y = new JsEventSubscriber() { // from class: X.0qdo
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), this.a.w)) {
                    this.a.v = true;
                }
            }
        };
        this.z = new JsEventSubscriber() { // from class: X.0qdn
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), this.a.x)) {
                    this.a.v = false;
                }
            }
        };
        if (IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0qdm
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws JSONException {
                    String str;
                    ILynxKitViewService iLynxKitViewService;
                    HunterBulletDelegate hunterBulletDelegate;
                    BulletContainerView bulletContainerView;
                    HunterTabView hunterTabView = this.a;
                    Context context2 = context;
                    int i9 = i3 - i;
                    if (i9 != i7 - i5 || i4 - i2 != i8 - i6) {
                        int i10 = i4 - i2;
                        IHunterView hunterView = hunterTabView.getHunterView();
                        IKitViewService kitView = null;
                        if ((hunterView instanceof HunterBulletDelegate) && (hunterBulletDelegate = (HunterBulletDelegate) hunterView) != null && (bulletContainerView = hunterBulletDelegate.LIZIZ) != null) {
                            kitView = bulletContainerView.getKitView();
                        }
                        if ((kitView instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) kitView) != null) {
                            iLynxKitViewService.updateScreenMetrics(i9, i10);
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
                        hunterTabView.LJIIZILJ("screenOrientationChange", jSONObject);
                    }
                }
            });
        }
    }
}
