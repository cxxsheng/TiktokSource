package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop;

import X.AbstractC677700QbN;
import X.C0SOF;
import X.C1G59;
import X.C767710TxG;
import X.C768970TzI;
import X.InterfaceC769050TzQ;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class UnifyEditorCropPreviewScene extends UIScene<C768970TzI, C767710TxG> {
    public SurfaceView a;
    public UnifyEditorCropTouchLayer b;
    public ToolsCustomizedUISeekBar c;
    public TextView d;
    public TextView e;
    public View f;
    public View g;
    public View h;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.c;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0TzJ
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "tlogi UnifyEditorCropPreviewScene-onStartTrackingTouch: ");
                    this.a.getUiActions().LIZIZ.invoke(Boolean.TRUE);
                }

                @Override // X.AbstractC677700QbN
                public final void LIZ(float f) {
                    ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tlogi UnifyEditorCropPreviewScene-onProgressChanged: progress ");
                    sb.append((int) (this.a.getUiStates().getState().LIZLLL * f));
                    C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
                    this.a.getUiActions().LIZJ.invoke(Integer.valueOf((int) (f * this.a.getUiStates().getState().LIZLLL)));
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tlogi UnifyEditorCropPreviewScene-onStopTrackingTouch: cancel ");
                    sb.append(z);
                    C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
                    this.a.getUiActions().LIZIZ.invoke(Boolean.FALSE);
                }
            });
        }
        UnifyEditorCropTouchLayer unifyEditorCropTouchLayer = this.b;
        if (unifyEditorCropTouchLayer != null) {
            unifyEditorCropTouchLayer.setOnActionEventListener(new InterfaceC769050TzQ() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.2
                @Override // X.InterfaceC769050TzQ
                public final void LIZ() {
                    UnifyEditorCropPreviewScene.this.getUiActions().LJ.invoke();
                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = UnifyEditorCropPreviewScene.this.c;
                    if (toolsCustomizedUISeekBar2 != null && toolsCustomizedUISeekBar2.getVisibility() == 0) {
                        UnifyEditorCropPreviewScene.LLJJIJIIJIL(new ALambdaS902S0100000_18(toolsCustomizedUISeekBar2, 893), 1.0f, 0.0f).start();
                    }
                }

                @Override // X.InterfaceC769050TzQ
                public final void LIZIZ(RectF viewRectF) {
                    int i;
                    Intrinsics.checkNotNullParameter(viewRectF, "viewRectF");
                    UnifyEditorCropPreviewScene.this.getUiActions().LJFF.invoke();
                    UnifyEditorCropPreviewScene unifyEditorCropPreviewScene = UnifyEditorCropPreviewScene.this;
                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = unifyEditorCropPreviewScene.c;
                    if (toolsCustomizedUISeekBar2 != null) {
                        ViewGroup.LayoutParams layoutParams = toolsCustomizedUISeekBar2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        layoutParams2.width = (int) Math.abs(viewRectF.left - viewRectF.right);
                        Rect rect = new Rect();
                        View view2 = unifyEditorCropPreviewScene.g;
                        if (view2 != null) {
                            view2.getGlobalVisibleRect(rect);
                        }
                        float fLIZ = (rect.bottom - viewRectF.bottom) + C0SOF.LIZ(24);
                        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UnifyEditorCropPreviewScene-onChangeResult: ");
                        sb.append(rect.bottom);
                        sb.append(" / ");
                        sb.append(viewRectF.bottom);
                        sb.append(" / ");
                        sb.append(fLIZ);
                        C1G59.LIZJ(infiniFramework, StringBuilderCache.release(sb));
                        if (fLIZ <= 0.0f) {
                            i = 0;
                        } else {
                            i = (int) fLIZ;
                        }
                        layoutParams2.bottomMargin = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(toolsCustomizedUISeekBar2, layoutParams2);
                    }
                    View view3 = UnifyEditorCropPreviewScene.this.h;
                    if (view3 != null) {
                        View view4 = view;
                        ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams.topMargin = (int) viewRectF.top;
                        marginLayoutParams.leftMargin = (int) viewRectF.left;
                        marginLayoutParams.rightMargin = (int) (view4.getRight() - viewRectF.right);
                        marginLayoutParams.bottomMargin = (int) (view4.getBottom() - viewRectF.bottom);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                    }
                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = UnifyEditorCropPreviewScene.this.c;
                    if (toolsCustomizedUISeekBar3 != null && toolsCustomizedUISeekBar3.getVisibility() == 4) {
                        UnifyEditorCropPreviewScene.LLJJIJIIJIL(new ALambdaS900S0100000_16(toolsCustomizedUISeekBar3, 1149), 0.0f, 1.0f).start();
                    }
                }
            });
        }
        SurfaceView surfaceView = this.a;
        if (surfaceView != null) {
            getUiActions().LIZ.invoke(surfaceView);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 901), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C768970TzI) obj).LIZJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 902), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C768970TzI) obj).LIZLLL);
            }
        }, null, new ALambdaS902S0100000_18(this, 903), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 888), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768970TzI) obj).LJI);
            }
        }, null, new ALambdaS902S0100000_18(this, 889), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768970TzI) obj).LJFF);
            }
        }, null, new ALambdaS902S0100000_18(this, 890), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 891), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LJII;
            }
        }, null, new ALambdaS902S0100000_18(this, 892), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 894), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LJIIIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 895), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LJIIJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 896), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LJIIJJI;
            }
        }, null, new ALambdaS902S0100000_18(this, 897), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C768970TzI) obj).LJIIL;
            }
        }, null, new ALambdaS902S0100000_18(this, 898), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.30
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768970TzI) obj).LJIILJJIL);
            }
        }, null, new ALambdaS902S0100000_18(this, 899), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewScene.onViewCreated.32
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C768970TzI) obj).LJIILIIL);
            }
        }, null, new ALambdaS902S0100000_18(this, 900), 2, null);
    }

    public static ValueAnimator LLJJIJIIJIL(Function1 function1, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(240L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(function1, 263));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eb6, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.zkf);
        this.b = (UnifyEditorCropTouchLayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fft);
        this.c = (ToolsCustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress_bar);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d8r);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._03a_res_0x7f0ab016);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q3_);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0i9_res_0x7f0aacd9);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ffl);
        return viewGroup;
    }
}
