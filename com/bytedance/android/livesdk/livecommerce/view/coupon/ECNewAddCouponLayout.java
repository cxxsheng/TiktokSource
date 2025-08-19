package com.bytedance.android.livesdk.livecommerce.view.coupon;

import X.AbstractC562230Luc;
import X.C0XNL;
import X.C555840LkJ;
import X.C562240Lud;
import X.InterfaceC555830LkI;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.broadcast.bindcoupon.ui.ECBindCouponFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ECNewAddCouponLayout extends AbstractC562230Luc {
    public Map<Integer, View> b;
    public final TextView c;
    public InterfaceC555830LkI d;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = null;
    }

    public final void setHandler(InterfaceC555830LkI handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.d = handler;
    }

    @Override // X.AbstractC562230Luc
    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC562230Luc, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.cou.ECNewAddCouponLayout", "com_bytedance_android_livesdk_livecommerce_view_coupon_ECNewAddCouponLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC562230Luc
    public final void LIZIZ(final C562240Lud ecuiCoupon) {
        Intrinsics.checkNotNullParameter(ecuiCoupon, "ecuiCoupon");
        super.LIZIZ(ecuiCoupon);
        ViewGroup viewGroup = (ViewGroup) LIZ(R.id.gx__res_0x7f0a30cb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        viewGroup.addView(this.c, new FrameLayout.LayoutParams(-1, -1));
        final TextView textView = this.c;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f060acb));
        textView.setText(textView.getContext().getString(R.string.__res_0x7f11270a));
        textView.setTextSize(1, 12.0f);
        textView.setBackgroundResource(R.drawable.__res_0x7f0819a0);
        textView.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.livecommerce.view.coupon.ECNewAddCouponLayout$updateInfo$2$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ECNewAddCouponLayout$updateInfo$2$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ECNewAddCouponLayout$updateInfo$2$1 eCNewAddCouponLayout$updateInfo$2$1, View view) {
                String simpleName;
                boolean z;
                eCNewAddCouponLayout$updateInfo$2$1.getClass();
                Bundle bundle = new Bundle();
                C562240Lud c562240Lud = ecuiCoupon;
                bundle.putString("meta_id", c562240Lud.LJIIJ);
                bundle.putString("shop_id", c562240Lud.LJIILJJIL);
                bundle.putInt("self_shop", c562240Lud.LJIILIIL);
                InterfaceC555830LkI interfaceC555830LkI = eCNewAddCouponLayout$updateInfo$2$1.a.d;
                if (interfaceC555830LkI != null) {
                    ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(textView, 23);
                    C555840LkJ c555840LkJ = (C555840LkJ) interfaceC555830LkI;
                    ECBindCouponFragment eCBindCouponFragment = c555840LkJ.LIZ;
                    String str = eCBindCouponFragment.mRoomId;
                    String string = bundle.getString("meta_id");
                    String string2 = bundle.getString("shop_id");
                    int i = bundle.getInt("self_shop");
                    if (c555840LkJ.LIZ.mUICoupon.LJIJ == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    eCBindCouponFragment.bindCoupon(str, string, string2, i, z, aLambdaS832S0100000_1);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(eCNewAddCouponLayout$updateInfo$2$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.cou.ECNewAddCouponLayout$updateInfo$2$1", "com_bytedance_android_livesdk_livecommerce_view_coupon_ECNewAddCouponLayout$updateInfo$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECNewAddCouponLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
        this.c = new TextView(context);
    }
}
