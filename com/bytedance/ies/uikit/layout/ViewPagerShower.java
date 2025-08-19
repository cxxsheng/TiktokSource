package com.bytedance.ies.uikit.layout;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class ViewPagerShower extends LinearLayout {
    public ArrayList<ImageView> mAl;
    public final LinearLayout.LayoutParams mLayoutParams;
    public Drawable mNormalDrawable;
    public int mNow;
    public Drawable mSelectedDrawable;

    public boolean com_bytedance_ies_uikit_layout_ViewPagerShower__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_layout_ViewPagerShower_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public ViewPagerShower(Context context) {
        super(context);
        this.mAl = new ArrayList<>();
        this.mNow = -1;
        this.mLayoutParams = new LinearLayout.LayoutParams(-2, -2);
    }

    public void onPageSelect(int i) {
        ArrayList<ImageView> arrayList = this.mAl;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = this.mNow;
            if (i2 >= 0 && i2 < this.mAl.size()) {
                if (this.mNormalDrawable != null) {
                    this.mAl.get(this.mNow).setImageDrawable(this.mNormalDrawable);
                } else {
                    this.mAl.get(this.mNow).setImageResource(R.drawable.__res_0x7f0817b6);
                }
            }
            if (i >= 0 && i < this.mAl.size()) {
                if (this.mSelectedDrawable != null) {
                    this.mAl.get(i).setImageDrawable(this.mSelectedDrawable);
                } else {
                    this.mAl.get(i).setImageResource(R.drawable.__res_0x7f0817b5);
                }
                this.mNow = i;
            }
        }
    }

    public void initDrawable(Drawable drawable, Drawable drawable2) {
        this.mNormalDrawable = drawable;
        this.mSelectedDrawable = drawable2;
    }

    public ViewPagerShower(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAl = new ArrayList<>();
        this.mNow = -1;
        this.mLayoutParams = new LinearLayout.LayoutParams(-2, -2);
    }

    public static boolean com_bytedance_ies_uikit_layout_ViewPagerShower_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewPagerShower viewPagerShower, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewPagerShower.com_bytedance_ies_uikit_layout_ViewPagerShower__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewPagerShower);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.lay.ViewPagerShower", "com_bytedance_ies_uikit_layout_ViewPagerShower_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void initViews(int i, int i2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.mAl.clear();
        for (int i3 = 0; i3 < i; i3++) {
            ImageView imageView = new ImageView(getContext());
            Drawable drawable = this.mNormalDrawable;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f0817b6);
            }
            if (i3 < i - 1) {
                this.mLayoutParams.setMargins(0, 0, (int) UIUtils.dip2Px(getContext(), 10.0f), 0);
                addView(imageView, this.mLayoutParams);
            } else {
                addView(imageView);
            }
            this.mAl.add(imageView);
        }
        onPageSelect(i2);
    }
}
