package com.ss.android.ugc.aweme.newdetail.component;

import X.C0XNL;
import X.C15ME;
import X.C1909090zfc;
import X.C19843212df;
import X.C510350Jt8;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Window;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.permission.BottomBar;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailLocationBottomBarDitoView;
import com.ss.android.ugc.aweme.poi.location.permission.PoiCommonInterfaceExperiment;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiDetailLocationBottomBarDitoView extends BaseDitoView<C1909090zfc> {
    public final BottomBar v;
    public PoiBundle w;
    public final C15ME x;
    public boolean y;
    public boolean z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        this.y = true;
        this.v.LIZ(false);
        this.v.LJ = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.w = poiBundle;
        getDataCenter().LJJJJZ(0, "poi_footer_card_refresh_event").observe(this, new C510350Jt8(new ALambdaS926S0100000_42(this, 322)));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.15MC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PoiCommonInterfaceExperiment.AbParams abParams;
                Activity activity;
                int iDp2px;
                int iLIZ;
                C0UPS c0upsLIZJ;
                final PoiDetailLocationBottomBarDitoView poiDetailLocationBottomBarDitoView = this.a;
                if (!poiDetailLocationBottomBarDitoView.y && !poiDetailLocationBottomBarDitoView.z && !C19843212df.LIZIZ && PoiCommonInterfaceExperiment.LIZ() && (abParams = (PoiCommonInterfaceExperiment.AbParams) PoiCommonInterfaceExperiment.LIZ.getValue()) != null && Intrinsics.areEqual(abParams.getUseBottomBar(), Boolean.TRUE)) {
                    long j = poiDetailLocationBottomBarDitoView.x.LIZ.getLong("last_location_bottom_bar_show_time", 0L);
                    if (j > 0) {
                        if (poiDetailLocationBottomBarDitoView.x.LIZ.getBoolean("has_closed_location_bottom_bar_by_user", false)) {
                            if (System.currentTimeMillis() - j < TimeUnit.DAYS.toMillis(7L)) {
                                return;
                            }
                        } else if (C1252500iab.LIZ(j, System.currentTimeMillis())) {
                            return;
                        }
                    }
                    if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                        return;
                    }
                    Context context = poiDetailLocationBottomBarDitoView.getContext();
                    String str = null;
                    if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                        return;
                    }
                    BottomBar bottomBar = poiDetailLocationBottomBarDitoView.v;
                    Window window = activity.getWindow();
                    Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                    if (C19843612dj.LIZJ(window)) {
                        iDp2px = DuxUnitExtensionKt.dp2px(12) + Math.max(C19843612dj.LIZ(), DuxUnitExtensionKt.dp2px(34));
                    } else {
                        iDp2px = DuxUnitExtensionKt.dp2px(46);
                    }
                    bottomBar.getClass();
                    bottomBar.LJI = poiDetailLocationBottomBarDitoView;
                    bottomBar.LJIIIIZZ = 0;
                    bottomBar.LJIIIZ = iDp2px;
                    bottomBar.LJ = new InterfaceC20546415Lf() { // from class: X.15MD
                        @Override // X.InterfaceC20546415Lf
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC20546415Lf
                        public final void onPermissionDenied() {
                        }

                        @Override // X.InterfaceC20546415Lf
                        public final void onPermissionGranted() {
                            C19843212df.LIZ();
                        }

                        @Override // X.InterfaceC20546415Lf
                        public final void LIZIZ() {
                            C15ME c15me = poiDetailLocationBottomBarDitoView.x;
                            c15me.LIZ.storeLong("last_location_bottom_bar_show_time", System.currentTimeMillis());
                        }

                        @Override // X.InterfaceC20546415Lf
                        public void onBottomBarEvent(boolean z, boolean z2) {
                            C884470Yg6.onBottomBarEvent(this, z, z2);
                        }

                        @Override // X.InterfaceC20546415Lf
                        public final void LIZJ(boolean z, boolean z2) {
                            if (z) {
                                poiDetailLocationBottomBarDitoView.x.LIZ.storeBoolean("has_closed_location_bottom_bar_by_user", true);
                            }
                        }
                    };
                    bottomBar.LIZLLL(activity);
                    String strLJJIZ = poiDetailLocationBottomBarDitoView.LJJIZ();
                    C1909090zfc model = poiDetailLocationBottomBarDitoView.getModel();
                    if (model != null && (c0upsLIZJ = model.LIZJ()) != null) {
                        iLIZ = c0upsLIZJ.LIZ();
                    } else {
                        iLIZ = UserPublishActiveness.INVALID_VALUE;
                    }
                    C786020Ulh c786020Ulh = new C786020Ulh(strLJJIZ, iLIZ);
                    PoiBundle poiBundle2 = poiDetailLocationBottomBarDitoView.w;
                    if (poiBundle2 != null) {
                        str = poiBundle2.sessionId;
                    }
                    C1906980zcD.LIZ(c786020Ulh, str);
                    C19843212df.LIZIZ = true;
                }
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailLocationBottomBarDitoView", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailLocationBottomBarDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailLocationBottomBarDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TokenCert locationCert = C19843212df.LIZ;
        Intrinsics.checkNotNullParameter(locationCert, "locationCert");
        this.v = new BottomBar("poi_page", locationCert, null, null);
        this.x = new C15ME();
    }
}
