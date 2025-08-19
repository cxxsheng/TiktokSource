package com.bytedance.android.shopping.anchorv3.matchpurchase.view;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C0XNL;
import X.C2261908ms;
import X.C322130CdE;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC2261608mp;
import X.InterfaceC321340Cbx;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.Point;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.view.FloatingTagLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class FloatingTagLayout extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public InterfaceC2261608mp a;
    public final boolean b;
    public final List<Function1<Float, Unit>> c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingTagLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.mat4.v.FloatingTagLayout", "com_bytedance_android_shopping_anchorv3_matchpurchase_view_FloatingTagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingTagLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        boolean zIsAccessibilityEnabled = AccessibilityUtil.INSTANCE.isAccessibilityEnabled();
        this.b = zIsAccessibilityEnabled;
        this.c = new ArrayList();
        if (zIsAccessibilityEnabled) {
            PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0cbf, this, true);
        }
    }

    public final void LIZ(final CombinationVO vo, String str, final InterfaceC2261608mp interfaceC2261608mp, boolean z, final InterfaceC321340Cbx interfaceC321340Cbx) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(vo, "vo");
        if (this.b) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz), new AbstractViewOnClickListenerC324150CgU() { // from class: X.08mt
                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    String str2;
                    IVideoFloatWindowAdapter liveWindowService;
                    Intrinsics.checkNotNullParameter(v, "v");
                    InterfaceC2261608mp interfaceC2261608mp2 = interfaceC2261608mp;
                    if (interfaceC2261608mp2 != null) {
                        interfaceC2261608mp2.LIZ();
                    }
                    IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                    if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                        liveWindowService.stopShowFloatInNextLifecycle();
                    }
                    Context context = this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C2261908ms instructBoard = vo.getInstructBoard();
                    if (instructBoard != null) {
                        str2 = instructBoard.LIZ;
                    } else {
                        str2 = null;
                    }
                    C337760D5v.LIZ(context, str2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 3);
                }
            });
            if (str != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz).setContentDescription(str);
            }
        }
        this.a = interfaceC2261608mp;
        C2261908ms instructBoard = vo.getInstructBoard();
        boolean v4Head = vo.getV4Head();
        if (instructBoard != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            if (v4Head) {
                i = R.layout.__res_0x7f0d347f;
            } else {
                i = R.layout.__res_0x7f0d347e;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, this, false);
            if (C337620D5h.LIZJ(instructBoard.LIZIZ) && C337620D5h.LIZJ(instructBoard.LIZ)) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ef_res_0x7f0ab8bc)).setText(instructBoard.LIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS18S0200000_4(this, instructBoard, 35));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(24));
                layoutParams.gravity = 85;
                C322130CdE.LIZ.getClass();
                if (C322130CdE.LIZIZ()) {
                    i2 = 60;
                } else if (v4Head) {
                    i2 = 47;
                } else {
                    i2 = 12;
                }
                layoutParams.bottomMargin = C357840Dtj.LIZIZ(Integer.valueOf(i2));
                addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
            }
        }
        if (z) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08ml
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final float width;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    ViewGroup.MarginLayoutParams marginLayoutParams2;
                    final FloatingTagLayout floatingTagLayout = this.a;
                    List<C2261408mn> tags = vo.getTags();
                    final List<Point> positions = vo.getPositions();
                    Integer numValueOf = Integer.valueOf(vo.getHeadImageHeight());
                    final InterfaceC321340Cbx interfaceC321340Cbx2 = interfaceC321340Cbx;
                    if (numValueOf != null) {
                        width = floatingTagLayout.getWidth() / C357840Dtj.LIZIZ(numValueOf);
                    } else {
                        floatingTagLayout.getClass();
                        width = 1.0f;
                    }
                    int i3 = 0;
                    final int i4 = 0;
                    for (final C2261408mn info : tags) {
                        int i5 = i4 + 1;
                        if (i4 < positions.size()) {
                            Context context = floatingTagLayout.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            final C2261108mk c2261108mk = new C2261108mk(context);
                            Intrinsics.checkNotNullParameter(info, "info");
                            if (info.LIZ != null) {
                                c2261108mk.e.setVisibility(i3);
                                ECFrescoHelper.bindImage(c2261108mk.e, info.LIZ);
                            } else {
                                c2261108mk.e.setVisibility(8);
                            }
                            c2261108mk.f.setText(info.LIZIZ);
                            c2261108mk.g.setText(info.LIZJ);
                            if (info.LIZLLL.length() == 0) {
                                c2261108mk.h.setVisibility(8);
                            } else {
                                c2261108mk.h.setVisibility(i3);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2261108mk.h, new ACListenerS18S0200000_4(c2261108mk, info, 36));
                            }
                            int i6 = info.LJFF;
                            if (i6 != 0) {
                                if (i6 != 1) {
                                    if (i6 != 2) {
                                        if (i6 == 3) {
                                            c2261108mk.a.setVisibility(i3);
                                            View view = c2261108mk.i;
                                            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                                marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(8);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
                                            }
                                        }
                                    } else {
                                        c2261108mk.b.setVisibility(i3);
                                    }
                                } else {
                                    c2261108mk.c.setVisibility(i3);
                                    View view2 = c2261108mk.i;
                                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                        marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(8);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                                    }
                                }
                            } else {
                                c2261108mk.d.setVisibility(i3);
                            }
                            c2261108mk.setVisibility(4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2261108mk, new ACListenerS6S0300000_4(floatingTagLayout, info, c2261108mk, 8));
                            floatingTagLayout.addView(c2261108mk, new FrameLayout.LayoutParams(-2, -2));
                            final Ref.FloatRef floatRef = new Ref.FloatRef();
                            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                            List<Point> list = positions;
                            TimonTransmit.android_view_View_post(c2261108mk, new Runnable() { // from class: X.08mq
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void run() {
                                    /*
                                        Method dump skipped, instructions count: 309
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2261708mq.run():void");
                                }
                            });
                            if (interfaceC321340Cbx2 != null && interfaceC321340Cbx2.LJII()) {
                                ((ArrayList) floatingTagLayout.c).add(new ALambdaS227S0300000_4(c2261108mk, floatingTagLayout, floatRef2, 3));
                            }
                            i4 = i5;
                            positions = list;
                            i3 = 0;
                        } else {
                            return;
                        }
                    }
                }
            });
        }
    }
}
