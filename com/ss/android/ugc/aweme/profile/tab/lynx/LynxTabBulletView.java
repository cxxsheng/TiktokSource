package com.ss.android.ugc.aweme.profile.tab.lynx;

import X.C0XNL;
import X.C1533500ptp;
import X.C1533510ptq;
import X.InterfaceC1323950kRq;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxTabBulletView extends BulletContainerView implements InterfaceC1323950kRq {
    public boolean a;
    public final String b;
    public final String c;
    public final C1533510ptq d;
    public final C1533500ptp e;

    @Override // X.InterfaceC1323950kRq
    public final boolean isTop() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            return;
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.LynxTabBulletView", "com_ss_android_ugc_aweme_profile_tab_lynx_LynxTabBulletView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxTabBulletView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ptq] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ptp] */
    public LynxTabBulletView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = "profile_tab_top_arrived";
        this.c = "profile_tab_top_left";
        this.d = new JsEventSubscriber() { // from class: X.0ptq
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), this.a.b)) {
                    this.a.a = true;
                }
            }
        };
        this.e = new JsEventSubscriber() { // from class: X.0ptp
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), this.a.c)) {
                    this.a.a = false;
                }
            }
        };
        if (IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0pmY
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    ILynxKitViewService iLynxKitViewService;
                    int i10 = i4 - i2;
                    if (i10 != i8 - i6 || i5 - i3 != i9 - i7) {
                        int i11 = i5 - i3;
                        IKitViewService kitView = this.a.getKitView();
                        if ((kitView instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) kitView) != null) {
                            iLynxKitViewService.updateScreenMetrics(i10, i11);
                        }
                        this.a.onEvent(new IEvent(context, i11, i10) { // from class: X.0pkg
                            public final Object LIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "screenOrientationChange";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                String str;
                                JSONObject jSONObject = new JSONObject();
                                if (context.getResources().getConfiguration().orientation == 2) {
                                    str = "landscape";
                                } else {
                                    str = "portrait";
                                }
                                jSONObject.put("screenOrientation", str);
                                float f = i11;
                                jSONObject.put("screenHeight", UIUtils.px2dip(context, f));
                                float f2 = i10;
                                jSONObject.put("screenWidth", UIUtils.px2dip(context, f2));
                                jSONObject.put("kitViewHeight", UIUtils.px2dip(context, f));
                                jSONObject.put("kitViewWidth", UIUtils.px2dip(context, f2));
                                this.LIZ = jSONObject;
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        JSONObject cacheByScheme;
        BulletContainerContext containerContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        IPrefetchService iPrefetchService = (IPrefetchService) ServiceCenter.Companion.instance().get(IPrefetchService.class);
        if (iPrefetchService != null && (cacheByScheme = iPrefetchService.getCacheByScheme(uri)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("prefetchInitData", cacheByScheme);
            BulletContext bulletContext = getBulletContext();
            if (bulletContext != null && (containerContext = bulletContext.getContainerContext()) != null) {
                containerContext.setGlobalProps(linkedHashMap);
            }
        }
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
    }
}
