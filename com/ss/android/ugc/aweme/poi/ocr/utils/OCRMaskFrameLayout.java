package com.ss.android.ugc.aweme.poi.ocr.utils;

import X.C041T;
import X.C0XNL;
import X.C1758590vks;
import X.C1780960wKx;
import X.C779050UaS;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.ocr.model.Direction;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public final class OCRMaskFrameLayout extends FrameLayout {
    public int a;
    public final Rect b;
    public final C1758590vks c;
    public DuxImageView d;
    public DuxTextView e;
    public View f;
    public FrameLayout g;
    public SmartImageView h;
    public LinearLayout i;
    public LinearLayout j;
    public DuxTextView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f11726m;

    public final DuxTextView getGuideButton() {
        return this.e;
    }

    public final DuxImageView getQuestionIcon() {
        return this.d;
    }

    public final void LIZ() {
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 != null) {
            linearLayout2.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS919S0100000_35(this, 154)));
        }
    }

    public final void setGuideButton(DuxTextView duxTextView) {
        this.e = duxTextView;
    }

    public final void setQuestionIcon(DuxImageView duxImageView) {
        this.d = duxImageView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.oc.ut.OCRMaskFrameLayout", "com_ss_android_ugc_aweme_poi_ocr_utils_OCRMaskFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OCRMaskFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = Direction.PORTRAIT.getValue();
        this.b = new Rect();
        this.c = new C1758590vks(UIUtils.getScreenWidth(context), UIUtils.getScreenHeight(context));
    }

    public final void LIZIZ(int i, C1780960wKx cardConfig) {
        C779050UaS c779050UaSLJFF;
        int iIntValue;
        float fFloatValue;
        int i2;
        int i3;
        float f;
        DisplayMetrics displayMetrics;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        this.a = i;
        Direction direction = Direction.LANDSCAPE;
        if (i == direction.getValue()) {
            c779050UaSLJFF = cardConfig.LJ();
        } else {
            c779050UaSLJFF = cardConfig.LJFF();
        }
        int i4 = 0;
        if (c779050UaSLJFF != null) {
            int i5 = this.c.LIZJ;
            Integer numLJ = c779050UaSLJFF.LJ();
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = 0;
            }
            int iRoundToInt = i5 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue * 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fFloatValue2 = 1.0f;
            if (this.a == direction.getValue()) {
                Float fLIZIZ = c779050UaSLJFF.LIZIZ();
                if (fLIZIZ != null) {
                    fFloatValue2 = fLIZIZ.floatValue();
                }
            } else {
                Float fLIZIZ2 = c779050UaSLJFF.LIZIZ();
                if (fLIZIZ2 != null) {
                    fFloatValue = fLIZIZ2.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                fFloatValue2 = 1.0f / fFloatValue;
            }
            C1758590vks c1758590vks = new C1758590vks(iRoundToInt, (int) (iRoundToInt * fFloatValue2));
            if (this.a == direction.getValue()) {
                i2 = (this.c.LIZIZ - c1758590vks.LIZIZ) / 2;
            } else {
                i2 = (this.c.LIZJ - c1758590vks.LIZIZ) / 2;
            }
            if (this.a == direction.getValue()) {
                i3 = (this.c.LIZJ - c1758590vks.LIZJ) / 2;
            } else {
                i3 = (this.c.LIZIZ - c1758590vks.LIZJ) / 2;
            }
            this.b.set(i2, i3, c1758590vks.LIZIZ + i2, c1758590vks.LIZJ + i3);
            View view = this.f;
            ViewGroup.LayoutParams layoutParams3 = null;
            if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                layoutParams2.width = this.b.width();
                layoutParams2.height = this.b.height();
                View view2 = this.f;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                }
            }
            float f2 = 8;
            int iWidth = this.b.width() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iHeight = this.b.height() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            FrameLayout frameLayout = this.g;
            if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                layoutParams.width = iWidth;
                layoutParams.height = iHeight;
                FrameLayout frameLayout2 = this.g;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
                }
            }
            String strLIZJ = c779050UaSLJFF.LIZJ();
            if (strLIZJ != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZJ);
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.callerId("life_service_ocr_scan_bg");
                lightenImageRequestBuilderLoad.into(this.h);
                lightenImageRequestBuilderLoad.display();
            }
            DuxTextView duxTextView = this.f11726m;
            if (duxTextView != null) {
                duxTextView.setText(cardConfig.LJI());
            }
            if (this.a == direction.getValue()) {
                f = 30;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 40;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            DuxTextView duxTextView2 = this.f11726m;
            if (duxTextView2 != null) {
                layoutParams3 = duxTextView2.getLayoutParams();
            }
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.topMargin = (this.b.height() / 2) + iRoundToInt2;
            }
        }
        DuxTextView duxTextView3 = this.k;
        if (duxTextView3 != null) {
            duxTextView3.setText(cardConfig.LIZLLL());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new View.OnClickListener() { // from class: X.04hb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1210004hb.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1210004hb viewOnClickListenerC1210004hb, View view3) {
                    String simpleName;
                    viewOnClickListenerC1210004hb.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1210004hb.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.oc.ut.OCRMaskFrameLayout$handleGuideInfo$1$1", "com_ss_android_ugc_aweme_poi_ocr_utils_OCRMaskFrameLayout$handleGuideInfo$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.04hc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1210104hc.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1210104hc viewOnClickListenerC1210104hc, View view3) {
                    String simpleName;
                    viewOnClickListenerC1210104hc.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1210104hc.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.oc.ut.OCRMaskFrameLayout$handleGuideInfo$2$1", "com_ss_android_ugc_aweme_poi_ocr_utils_OCRMaskFrameLayout$handleGuideInfo$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            List<String> listLIZJ = cardConfig.LIZJ();
            if (listLIZJ != null) {
                for (String str : listLIZJ) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(linearLayout.getContext()), R.layout.__res_0x7f0d298c, linearLayout, false);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ked)).setText(str);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams4.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams4);
                }
            }
        }
        DuxTextView duxTextView4 = this.e;
        if (duxTextView4 != null) {
            String strLIZIZ = cardConfig.LIZIZ();
            if (strLIZIZ == null || !C041T.LIZ(strLIZIZ)) {
                i4 = 4;
            }
            duxTextView4.setVisibility(i4);
            duxTextView4.setText(cardConfig.LIZIZ());
            duxTextView4.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS359S0000000_7.get$arr$(339)));
        }
    }
}
