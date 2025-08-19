package com.ss.android.ugc.aweme.brush;

import X.C0XNL;
import X.C1396120mKF;
import X.C1396130mKG;
import X.C2268221DjV;
import X.C674540QRd;
import X.C674550QRe;
import X.InterfaceC1372180lhd;
import X.InterfaceC1396250mKS;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brush.BrushPanelView;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.SizeSlider;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BrushPanelView extends ConstraintLayout implements InterfaceC1396250mKS {
    public Map<Integer, View> a;
    public Map<String, C1396120mKF> b;
    public final Interpolator c;
    public float d;
    public int e;
    public C1396130mKG f;
    public final C674550QRe g;

    public void setEffectData(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1396250mKS
    public final void j1() {
        this.g.a = false;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.alpha(0.0f);
        viewPropertyAnimatorAnimate.setDuration(100);
        viewPropertyAnimatorAnimate.setInterpolator(this.c);
        viewPropertyAnimatorAnimate.start();
    }

    @Override // X.InterfaceC1396250mKS
    public void setScale(float f) {
        this.d = f;
    }

    @Override // X.InterfaceC1396250mKS
    public void setSelectColor(int i) {
        ((ColorSelectLayout) D1(R.id.d8h)).setSelectColorView(i);
    }

    @Override // X.InterfaceC1396250mKS
    public void setSliderProgress(int i) {
        ((ProgressBar) D1(R.id.cbs)).setProgress(i);
    }

    @Override // X.InterfaceC1396250mKS
    public final void W(int i) {
        setAlpha(0.0f);
        this.g.a = true;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.alpha(1.0f);
        viewPropertyAnimatorAnimate.setDuration(i);
        viewPropertyAnimatorAnimate.setInterpolator(this.c);
        viewPropertyAnimatorAnimate.start();
    }

    @Override // X.InterfaceC1396250mKS
    public void setStrokePreviewRadius(int i) {
        this.e = i;
        ((BrushStrokePreview) D1(R.id.cbt)).setRadius((i / 2.0f) * this.d);
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.BrushPanelView", "com_ss_android_ugc_aweme_brush_BrushPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1396250mKS
    public void setEffectDataMap(Map<String, C1396120mKF> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.b = map;
        ((BrushPaintView) D1(R.id.cly)).setData(map.get("PENCIL"));
        ((BrushPaintView) D1(R.id.ci_)).setData(map.get("HIGHLIGHT"));
        ((BrushPaintView) D1(R.id.chr)).setData(map.get("ERASER"));
        ((BrushPaintView) D1(R.id.ceu)).setData(map.get("ARROW"));
    }

    @Override // X.InterfaceC1396250mKS
    public final void LLZZZIL(final C1396130mKG actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.f = actions;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.cly), new ACListenerS17S0200000_3(this, actions, 59));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.ceu), new ACListenerS17S0200000_3(this, actions, 60));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.ci_), new ACListenerS17S0200000_3(this, actions, 61));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.chr), new ACListenerS17S0200000_3(this, actions, 62));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.cp__res_0x7f0a161b), new ACListenerS40S0100000_2(actions, 1497));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.bmt), new ACListenerS40S0100000_2(actions, 1498));
        ((ColorSelectLayout) D1(R.id.d8h)).setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0QbK
            @Override // X.InterfaceC1372180lhd
            public final void LIZ(int i) {
                actions.LJFF.invoke(Integer.valueOf(i));
            }
        });
        ((SeekBar) D1(R.id.cbs)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this) { // from class: X.0QbJ
            public final /* synthetic */ BrushPanelView b;

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                this.b.D1(R.id.cbt).setVisibility(0);
                BrushPanelView brushPanelView = this.b;
                brushPanelView.setStrokePreviewRadius(brushPanelView.e);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                int progress;
                this.b.D1(R.id.cbt).setVisibility(8);
                Function1<Integer, Unit> function1 = actions.LJI;
                if (seekBar != null) {
                    progress = seekBar.getProgress();
                } else {
                    progress = 0;
                }
                function1.invoke(Integer.valueOf(progress));
            }

            {
                this.b = this;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                int progress;
                if (z) {
                    Function1<Integer, Unit> function1 = actions.LJIIIIZZ;
                    if (seekBar != null) {
                        progress = seekBar.getProgress();
                    } else {
                        progress = 0;
                    }
                    function1.invoke(Integer.valueOf(progress));
                }
            }
        });
        ((SizeSlider) D1(R.id.cbs)).LIZJ(100L);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC1396250mKS
    public void setSelectPaint(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ((BrushPaintView) D1(R.id.cly)).setSelected(false);
        ((BrushPaintView) D1(R.id.chr)).setSelected(false);
        ((BrushPaintView) D1(R.id.ci_)).setSelected(false);
        ((BrushPaintView) D1(R.id.ceu)).setSelected(false);
        switch (name.hashCode()) {
            case -1938521843:
                if (name.equals("PENCIL")) {
                    ((BrushPaintView) D1(R.id.cly)).setSelected(true);
                    break;
                }
                break;
            case 62553065:
                if (name.equals("ARROW")) {
                    ((BrushPaintView) D1(R.id.ceu)).setSelected(true);
                    break;
                }
                break;
            case 2053158540:
                if (name.equals("ERASER")) {
                    ((BrushPaintView) D1(R.id.chr)).setSelected(true);
                    break;
                }
                break;
            case 2105384084:
                if (name.equals("HIGHLIGHT")) {
                    ((BrushPaintView) D1(R.id.ci_)).setSelected(true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BrushPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1396250mKS
    public final void o(ICON icon, boolean z) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        if (C674540QRd.LIZ[icon.ordinal()] == 1) {
            if (z) {
                D1(R.id.cp__res_0x7f0a161b).setContentDescription(getContext().getString(R.string.__res_0x7f110e89));
                ((TextView) D1(R.id.cp__res_0x7f0a161b)).setText(R.string.__res_0x7f110e89);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.cp__res_0x7f0a161b), new ACListenerS40S0100000_2(this, 1499));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(D1(R.id.cp__res_0x7f0a161b), new View.OnLongClickListener() { // from class: X.050N
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, C050N.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(C050N c050n, View view) {
                        Function0<Unit> function0;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(c050n.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.BrushPanelView$changeIconState$2", "com_ss_android_ugc_aweme_brush_BrushPanelView$changeIconState$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        C1396130mKG c1396130mKG = c050n.a.f;
                        if (c1396130mKG != null && (function0 = c1396130mKG.LJ) != null) {
                            function0.invoke();
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                return;
            }
            D1(R.id.cp__res_0x7f0a161b).setContentDescription(getContext().getString(R.string.__res_0x7f110e83));
            ((TextView) D1(R.id.cp__res_0x7f0a161b)).setText(R.string.__res_0x7f110e83);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.cp__res_0x7f0a161b), new ACListenerS40S0100000_2(this, 1500));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(D1(R.id.cp__res_0x7f0a161b), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrushPanelView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = MapsKt__MapsKt.emptyMap();
        this.c = new DecelerateInterpolator();
        this.d = 1.0f;
        C674550QRe c674550QRe = new C674550QRe(this);
        animate().setListener(c674550QRe);
        this.g = c674550QRe;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d02d1, this, true);
        ((BrushPaintView) D1(R.id.cly)).setName("PENCIL");
        ((BrushPaintView) D1(R.id.ci_)).setName("HIGHLIGHT");
        ((BrushPaintView) D1(R.id.chr)).setName("ERASER");
        ((BrushPaintView) D1(R.id.ceu)).setName("ARROW");
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
            TextView textView = (TextView) D1(R.id.cp__res_0x7f0a161b);
            if (textView != null) {
                ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
                ViewZoomUtils.LJ(textView, 1.15f);
            }
            TextView textView2 = (TextView) D1(R.id.bmt);
            if (textView2 != null) {
                ViewZoomUtils viewZoomUtils2 = ViewZoomUtils.LIZ;
                ViewZoomUtils.LJ(textView2, 1.15f);
            }
        }
    }
}
