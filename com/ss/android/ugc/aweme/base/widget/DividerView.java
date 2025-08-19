package com.ss.android.ugc.aweme.base.widget;

import X.C07L3;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.mvvm.IView;
import com.ss.android.ugc.aweme.base.widget.divider.DividerViewModel;
import defpackage.v2;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public class DividerView extends View implements IView {
    public static Map<Class, Constructor<ViewGroup.LayoutParams>> sConstructorMapCache = new HashMap();
    public Class layoutParamClazz;
    public int mBackgroundColor;
    public int mForegroundColor;
    public DividerViewModel mViewModel;

    public boolean com_ss_android_ugc_aweme_base_widget_DividerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public DividerView create(Context context, ViewGroup viewGroup) {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public View getAndroidView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_base_widget_DividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public void refresh() {
        DividerViewModel dividerViewModel = this.mViewModel;
        if (dividerViewModel != null) {
            bind(dividerViewModel);
        }
    }

    private void hide() {
        if (getVisibility() != 8) {
            setVisibility(8);
            requestLayout();
        }
    }

    public DividerView setLayoutParamClazz(Class cls) {
        this.layoutParamClazz = cls;
        return this;
    }

    public DividerView(Context context) {
        super(context);
    }

    private void setColor(DividerViewModel dividerViewModel) {
        dividerViewModel.getClass();
        this.mForegroundColor = 0;
        this.mBackgroundColor = 0;
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public void bind(DividerViewModel dividerViewModel) {
        this.mViewModel = dividerViewModel;
        if (dividerViewModel == null) {
            hide();
            return;
        }
        setColor(dividerViewModel);
        hide();
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        setPadding(0, 0, 0, 0);
        if (getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, createLayoutParams(null, 0, null));
        } else {
            getLayoutParams();
            int[] iArr = C07L3.LIZ;
            throw null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mViewModel != null) {
            canvas.clipRect(0, 0, getWidth(), getHeight());
            canvas.drawColor(this.mBackgroundColor);
            canvas.clipRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            canvas.drawColor(this.mForegroundColor);
        }
    }

    public DividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public /* bridge */ /* synthetic */ IView create(Context context, ViewGroup viewGroup) {
        create(context, viewGroup);
        return this;
    }

    public static boolean com_ss_android_ugc_aweme_base_widget_DividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DividerView dividerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dividerView.com_ss_android_ugc_aweme_base_widget_DividerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dividerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.w.DividerView", "com_ss_android_ugc_aweme_base_widget_DividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DividerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private ViewGroup.LayoutParams createLayoutParams(Class cls, int i, DividerViewModel.Orientation orientation) throws NoSuchMethodException, SecurityException {
        if (cls == null) {
            cls = ViewGroup.LayoutParams.class;
        }
        try {
            Constructor<ViewGroup.LayoutParams> constructor = sConstructorMapCache.get(cls);
            if (constructor == null) {
                Class<?> cls2 = Integer.TYPE;
                constructor = cls.getConstructor(cls2, cls2);
                sConstructorMapCache.put(cls, constructor);
            }
            if (C07L3.LIZ[orientation.ordinal()] != 2) {
                return constructor.newInstance(-1, Integer.valueOf(i));
            }
            return constructor.newInstance(Integer.valueOf(i), -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.w.DividerView", "createLayoutParams", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
