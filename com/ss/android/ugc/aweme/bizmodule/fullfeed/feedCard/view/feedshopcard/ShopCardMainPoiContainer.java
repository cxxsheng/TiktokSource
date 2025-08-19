package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.feedshopcard;

import X.C0XNL;
import X.C1010920cIx;
import X.C1010930cIy;
import X.C1010950cJ0;
import X.InterfaceC2154508Pk;
import Y.ACListenerS31S1100000_4;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ShopCardMainPoiContainer extends LinearLayout {
    public SpuNativeNearbyShopView a;
    public C1010930cIy b;
    public MainPoiInfoView c;
    public SpuInfoListView d;
    public ViewGroup e;
    public TextView f;
    public AppCompatImageView g;
    public InterfaceC2154508Pk h;
    public FeedShopCardStruct i;
    public C1010920cIx j;

    private final List<C1010950cJ0> getAnimatorView() {
        ArrayList arrayList = new ArrayList();
        MainPoiInfoView mainPoiInfoView = this.c;
        if (mainPoiInfoView != null) {
            arrayList.add(new C1010950cJ0(mainPoiInfoView, CameraPositionSearchWaitTime.DEFAULT, LivePhotoEditExperiments.DEFAULT));
        }
        SpuInfoListView spuInfoListView = this.d;
        if (spuInfoListView != null) {
            arrayList.add(new C1010950cJ0(spuInfoListView, 250, LivePhotoEditExperiments.DEFAULT));
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            arrayList.add(new C1010950cJ0(viewGroup, 300, 600));
        }
        return arrayList;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.ShopCardMainPoiContainer", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_ShopCardMainPoiContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopCardMainPoiContainer(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26b5, this, true);
    }

    public final void LIZ(final SpuNativeNearbyShopView spuNativeNearbyShopView, InterfaceC2154508Pk interfaceC2154508Pk) {
        this.a = spuNativeNearbyShopView;
        final MainPoiInfoView mainPoiInfoView = (MainPoiInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qe9);
        SpuInfoListView spuInfoListView = null;
        if (mainPoiInfoView != null) {
            mainPoiInfoView.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.pt7);
            mainPoiInfoView.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.tv_title);
            mainPoiInfoView.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id._23f_res_0x7f0abcaf);
            mainPoiInfoView.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id._4al_res_0x7f0ac4c1);
            mainPoiInfoView.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.mvo);
            mainPoiInfoView.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id._15y_res_0x7f0ab6c5);
            mainPoiInfoView.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.m__);
            mainPoiInfoView.h = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.mvp);
            mainPoiInfoView.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id._15z_res_0x7f0ab6c6);
            mainPoiInfoView.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.m___res_0x7f0a5934);
            mainPoiInfoView.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.mvq);
            mainPoiInfoView.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id._150_res_0x7f0ab6c7);
            mainPoiInfoView.f8754m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainPoiInfoView, R.id.m___res_0x7f0a5935);
            mainPoiInfoView.n = interfaceC2154508Pk;
            ViewGroup viewGroup = mainPoiInfoView.a;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup, new View.OnLongClickListener() { // from class: X.08Po
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2154908Po.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC2154908Po viewOnLongClickListenerC2154908Po, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC2154908Po.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.MainPoiInfoView$configListener$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_MainPoiInfoView$configListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        InterfaceC2154508Pk interfaceC2154508Pk2 = mainPoiInfoView.n;
                        if (interfaceC2154508Pk2 != null) {
                            interfaceC2154508Pk2.LJJJJI("long_press", null);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS31S1100000_4(mainPoiInfoView, "click_title", 3));
            }
            ViewGroup viewGroup2 = mainPoiInfoView.d;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup2, new View.OnLongClickListener() { // from class: X.08Po
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2154908Po.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC2154908Po viewOnLongClickListenerC2154908Po, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC2154908Po.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.MainPoiInfoView$configListener$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_MainPoiInfoView$configListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        InterfaceC2154508Pk interfaceC2154508Pk2 = mainPoiInfoView.n;
                        if (interfaceC2154508Pk2 != null) {
                            interfaceC2154508Pk2.LJJJJI("long_press", null);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS31S1100000_4(mainPoiInfoView, "click_rec_dish", 3));
            }
        } else {
            mainPoiInfoView = null;
        }
        this.c = mainPoiInfoView;
        if (spuNativeNearbyShopView != null) {
            spuNativeNearbyShopView.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(spuNativeNearbyShopView, R.id.ne2);
            spuNativeNearbyShopView.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(spuNativeNearbyShopView, R.id.ne3);
            spuNativeNearbyShopView.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(spuNativeNearbyShopView, R.id._2rg_res_0x7f0abacc);
            spuNativeNearbyShopView.d = interfaceC2154508Pk;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(spuNativeNearbyShopView, new View.OnLongClickListener() { // from class: X.08Pj
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2154408Pj.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC2154408Pj viewOnLongClickListenerC2154408Pj, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC2154408Pj.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.SpuNativeNearbyShopView$setListener$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_SpuNativeNearbyShopView$setListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    InterfaceC2154508Pk interfaceC2154508Pk2 = spuNativeNearbyShopView.d;
                    if (interfaceC2154508Pk2 != null) {
                        interfaceC2154508Pk2.LJJJJI("long_press", null);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(spuNativeNearbyShopView, new ACListenerS42S0100000_4(spuNativeNearbyShopView, 151));
        }
        SpuInfoListView spuInfoListView2 = (SpuInfoListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yvx);
        if (spuInfoListView2 != null) {
            spuInfoListView2.b = interfaceC2154508Pk;
            spuInfoListView = spuInfoListView2;
        }
        this.d = spuInfoListView;
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tyr);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2i5_res_0x7f0ab979);
        this.g = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nch);
        this.h = interfaceC2154508Pk;
        this.j = new C1010920cIx(getAnimatorView());
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup3, new View.OnLongClickListener() { // from class: X.08Pn
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2154808Pn.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC2154808Pn viewOnLongClickListenerC2154808Pn, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC2154808Pn.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.ShopCardMainPoiContainer$setClickListener$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_ShopCardMainPoiContainer$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    InterfaceC2154508Pk interfaceC2154508Pk2 = viewOnLongClickListenerC2154808Pn.a.h;
                    if (interfaceC2154508Pk2 != null) {
                        interfaceC2154508Pk2.LJJJJI("long_press", null);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        ViewGroup viewGroup4 = this.e;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS42S0100000_4(this, 149));
        }
    }
}
