package com.minigame.merge.miniapp.video.plugin.feature.toolbar;

import X.C04DE;
import X.C0XNL;
import X.C1218950hiU;
import X.C496360JRv;
import X.InterfaceC1218960hiV;
import X.InterfaceC1218970hiW;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.video.plugin.feature.toolbar.VideoSpeedControlPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VideoSpeedControlPanel extends FrameLayout {
    public Layout a;
    public final Integer[] b;
    public final ArrayList<TextView> c;
    public final C04DE d;
    public boolean e;
    public InterfaceC1218970hiW f;
    public InterfaceC1218960hiV g;
    public float h;

    public enum Layout {
        FULLSCREEN,
        NORMAL,
        SMALL
    }

    public final InterfaceC1218960hiV getOnDismissListener() {
        return this.g;
    }

    public final InterfaceC1218970hiW getOnSpeedSelectListener() {
        return this.f;
    }

    public final float getSpeed() {
        return this.h;
    }

    public final void LIZ() {
        this.e = false;
        setVisibility(8);
        InterfaceC1218960hiV interfaceC1218960hiV = this.g;
        if (interfaceC1218960hiV != null) {
            interfaceC1218960hiV.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0JSH, android.view.View, android.widget.LinearLayout] */
    public final View LIZIZ() {
        float f;
        float f2;
        ?? linearLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<TextView> it = this.c.iterator();
        while (it.hasNext()) {
            TextView next = it.next();
            ViewGroup viewGroup = (ViewGroup) next.getParent();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, next);
            }
        }
        if (C1218950hiU.LIZ[this.a.ordinal()] == 1) {
            getContext();
            int iLIZIZ = (int) C496360JRv.LIZIZ(24.0f);
            getContext();
            int iLIZIZ2 = (int) C496360JRv.LIZIZ(20.0f);
            final Context context = getContext();
            linearLayout = new LinearLayout(context) { // from class: X.0JSH
                public float a;
                public float b;

                public void setMaxHeight(float f3) {
                    this.b = f3;
                }

                public void setMaxWidth(float f3) {
                    this.a = f3;
                }

                {
                    AlertDialogHelper.DialogStyle adjustMultiPermissionDialogStyle = AlertDialogHelper.getAdjustMultiPermissionDialogStyle(getContext());
                    this.a = adjustMultiPermissionDialogStyle.maxWidth;
                    this.b = adjustMultiPermissionDialogStyle.maxHeight;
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
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.lay.MaxWHLinearLayout", "com_minigame_merge_miniapp_component_nativeview_layout_MaxWHLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.LinearLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    int mode = View.MeasureSpec.getMode(i);
                    int mode2 = View.MeasureSpec.getMode(i2);
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    float f3 = this.a;
                    if (f3 > 0.0f && size > f3) {
                        size = (int) f3;
                    }
                    float f4 = this.b;
                    if (f4 > 0.0f && size2 > f4) {
                        size2 = (int) f4;
                    }
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
                }
            };
            linearLayout.setOrientation(1);
            linearLayout.getContext();
            linearLayout.setMaxHeight(C496360JRv.LIZIZ(327.0f));
            linearLayout.setMaxWidth(-1.0f);
            linearLayout.setPadding(0, iLIZIZ2, 0, iLIZIZ2);
            getContext();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C496360JRv.LIZIZ(200.0f), -1);
            layoutParams.gravity = 8388613;
            getContext();
            layoutParams.setMargins(0, iLIZIZ, (int) C496360JRv.LIZIZ(44.0f), iLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            Iterator<TextView> it2 = this.c.iterator();
            while (it2.hasNext()) {
                TextView next2 = it2.next();
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, 0, 1.0f);
                layoutParams2.gravity = 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(next2, layoutParams2);
            }
        } else {
            getContext();
            Layout layout = this.a;
            Layout layout2 = Layout.NORMAL;
            if (layout == layout2) {
                f = 8.0f;
            } else {
                f = 15.0f;
            }
            int iLIZIZ3 = (int) C496360JRv.LIZIZ(f);
            getContext();
            if (this.a == layout2) {
                f2 = 12.0f;
            } else {
                f2 = 5.0f;
            }
            int iLIZIZ4 = (int) C496360JRv.LIZIZ(f2);
            getContext();
            int iLIZIZ5 = (int) C496360JRv.LIZIZ(16.0f);
            linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            linearLayout.setPadding(iLIZIZ3, 0, iLIZIZ3, 0);
            getContext();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, (int) C496360JRv.LIZIZ(44.0f));
            layoutParams3.setMargins(0, 0, 0, iLIZIZ5);
            layoutParams3.gravity = 81;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams3);
            Iterator<TextView> it3 = this.c.iterator();
            while (it3.hasNext()) {
                TextView next3 = it3.next();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(next3, new LinearLayout.LayoutParams(-2, -1));
                next3.setPadding(iLIZIZ4, 0, iLIZIZ4, 0);
            }
        }
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f08488c);
        Iterator<TextView> it4 = this.c.iterator();
        while (it4.hasNext()) {
            linearLayout.addView(it4.next());
        }
        setSpeed(this.h);
        return linearLayout;
    }

    public final void setOnDismissListener(InterfaceC1218960hiV interfaceC1218960hiV) {
        this.g = interfaceC1218960hiV;
    }

    public final void setOnSpeedSelectListener(InterfaceC1218970hiW interfaceC1218970hiW) {
        this.f = interfaceC1218970hiW;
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.to.VideoSpeedControlPanel", "com_minigame_merge_miniapp_video_plugin_feature_toolbar_VideoSpeedControlPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.04DE] */
    public VideoSpeedControlPanel(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        this.a = Layout.NORMAL;
        Float[] fArr = {Float.valueOf(2.0f), Float.valueOf(1.5f), Float.valueOf(1.25f), Float.valueOf(1.0f), Float.valueOf(0.75f)};
        this.b = new Integer[]{Integer.valueOf(R.string.__res_0x7f115b58), Integer.valueOf(R.string.__res_0x7f115b57), Integer.valueOf(R.string.__res_0x7f115b56), Integer.valueOf(R.string.__res_0x7f115b54), Integer.valueOf(R.string.__res_0x7f115b53)};
        this.c = new ArrayList<>(5);
        this.d = new Drawable() { // from class: X.04DE
            public final Paint LIZ;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i2) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }

            {
                Paint paint = new Paint();
                paint.setColor(-1);
                this.LIZ = paint;
                int iLIZIZ = (int) C496360JRv.LIZIZ(6.0f);
                setBounds(0, 0, iLIZIZ, iLIZIZ);
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                canvas.drawOval(0.0f, 0.0f, getBounds().width(), getBounds().height(), this.LIZ);
            }
        };
        int i2 = 0;
        do {
            final float fFloatValue = fArr[i].floatValue();
            ArrayList<TextView> arrayList = this.c;
            TextView textView = new TextView(context);
            textView.setTag(Float.valueOf(fFloatValue));
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setText(this.b[i2].intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.0hiX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1218980hiX.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1218980hiX viewOnClickListenerC1218980hiX, View view) {
                    String simpleName;
                    String str;
                    float speed = viewOnClickListenerC1218980hiX.a.getSpeed();
                    float f = fFloatValue;
                    if (speed != f) {
                        viewOnClickListenerC1218980hiX.a.setSpeed(f);
                        VideoSpeedControlPanel videoSpeedControlPanel = viewOnClickListenerC1218980hiX.a;
                        InterfaceC1218970hiW interfaceC1218970hiW = videoSpeedControlPanel.f;
                        if (interfaceC1218970hiW != null) {
                            float f2 = videoSpeedControlPanel.h;
                            if (f2 == 2.0f) {
                                str = "2.0X";
                            } else if (f2 == 1.5f) {
                                str = "1.5X";
                            } else if (f2 == 1.25f) {
                                str = "1.25X";
                            } else if (f2 == 0.75f) {
                                str = "0.75X";
                            } else {
                                str = "1.0X";
                            }
                            C1218990hiY c1218990hiY = (C1218990hiY) interfaceC1218970hiW;
                            if (c1218990hiY.LIZ.LIZJ() != null) {
                                c1218990hiY.LIZ.g.d.setText(str);
                                c1218990hiY.LIZ.LIZJ().LIZ(new C1CAZ(2015, Float.valueOf(f2)));
                            }
                        }
                    }
                    viewOnClickListenerC1218980hiX.a.LIZ();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1218980hiX.toString());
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
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.to.VideoSpeedControlPanel$1$1$1", "com_minigame_merge_miniapp_video_plugin_feature_toolbar_VideoSpeedControlPanel$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            arrayList.add(textView);
            i++;
            i2++;
        } while (i < 5);
        addView(LIZIZ());
        setVisibility(8);
    }

    public final void setSpeed(float f) {
        boolean z;
        this.h = f;
        Iterator<TextView> it = this.c.iterator();
        while (it.hasNext()) {
            TextView next = it.next();
            Object tag = next.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Float");
            if (((Float) tag).floatValue() == this.h) {
                z = true;
            } else {
                z = false;
            }
            next.setSelected(z);
            float f2 = 14.0f;
            if (next.isSelected()) {
                next.setAlpha(1.0f);
                Layout layout = Layout.FULLSCREEN;
                if (layout == this.a) {
                    f2 = 16.0f;
                }
                next.setTextSize(f2);
                next.setTypeface(null, 1);
                if (layout == this.a) {
                    next.setCompoundDrawables(this.d, null, new ColorDrawable(), null);
                    getContext();
                    next.setCompoundDrawablePadding((int) C496360JRv.LIZIZ(12.0f));
                } else {
                    next.setCompoundDrawables(null, null, null, null);
                }
            } else {
                next.setTypeface(null, 0);
                next.setAlpha(0.8f);
                if (Layout.FULLSCREEN != this.a) {
                    f2 = 12.0f;
                }
                next.setTextSize(f2);
                next.setCompoundDrawables(null, null, null, null);
            }
        }
    }
}
