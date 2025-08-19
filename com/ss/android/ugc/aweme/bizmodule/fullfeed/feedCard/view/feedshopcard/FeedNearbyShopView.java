package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard;

import X.C0XNL;
import X.C10K4;
import X.C2227308hI;
import X.C925403cn;
import X.InterfaceC2154508Pk;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.NearbyPoiInfoStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedNearbyShopView extends ConstraintLayout {
    public SmartImageView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public NearbyPoiInfoStruct e;
    public InterfaceC2154508Pk f;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ni3);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x_u_res_0x7f0a9e96);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_p_res_0x7f0abdfd);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_q_res_0x7f0abdfe);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.FeedNearbyShopView", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_FeedNearbyShopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedNearbyShopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(NearbyPoiInfoStruct nearbyPoiInfoStruct, InterfaceC2154508Pk interfaceC2154508Pk) {
        int i;
        String strRelease;
        this.f = interfaceC2154508Pk;
        if (nearbyPoiInfoStruct == null) {
            i = 8;
        } else {
            i = 0;
        }
        UIUtils.setViewVisibility(this, i);
        if (nearbyPoiInfoStruct != null) {
            SmartImageView smartImageView = this.a;
            if (smartImageView != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(nearbyPoiInfoStruct.getIcon()));
                lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(101));
                lightenImageRequestBuilderLoad.callerId("FeedNearbyShopView");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            TextView textView = this.b;
            if (textView != null) {
                C925403cn.LIZ(textView, nearbyPoiInfoStruct.getNearbyPoiName());
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                C925403cn.LIZ(textView2, nearbyPoiInfoStruct.getTypeName());
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                String cost = nearbyPoiInfoStruct.getCost();
                if (cost != null && cost.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("人均¥");
                    sb.append(nearbyPoiInfoStruct.getCost());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                C925403cn.LIZ(textView3, strRelease);
            }
        }
        this.e = nearbyPoiInfoStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedNearbyShopView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26b4, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 148));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.08Pm
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2154708Pm.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC2154708Pm viewOnLongClickListenerC2154708Pm, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC2154708Pm.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.FeedNearbyShopView$2", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_FeedNearbyShopView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                InterfaceC2154508Pk interfaceC2154508Pk = viewOnLongClickListenerC2154708Pm.a.f;
                if (interfaceC2154508Pk != null) {
                    interfaceC2154508Pk.LJJJJI("long_press", null);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
