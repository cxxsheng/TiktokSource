package com.tt.miniapp.titlemenu.view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class MenuPageLayout extends RelativeLayout {
    public int mColCount;
    public boolean mIsDoubleLine;
    public List<IMenuItemView> mMenuItemList;

    public boolean com_tt_miniapp_titlemenu_view_MenuPageLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_titlemenu_view_MenuPageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public MenuPageLayout(Context context) {
        super(context);
    }

    public static boolean com_tt_miniapp_titlemenu_view_MenuPageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MenuPageLayout menuPageLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(menuPageLayout.com_tt_miniapp_titlemenu_view_MenuPageLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, menuPageLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tit2.v.MenuPageLayout", "com_tt_miniapp_titlemenu_view_MenuPageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int itemHeight = this.mMenuItemList.get(0).getItemHeight();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 26.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 36.0f);
        int i3 = iDip2Px + itemHeight;
        if (this.mIsDoubleLine) {
            i3 += itemHeight + iDip2Px2;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MenuPageLayout(Context context, List<IMenuItemView> list, int i) {
        boolean z;
        if (list.size() > i) {
            z = true;
        } else {
            z = false;
        }
        this(context, list, i, z);
    }

    public MenuPageLayout(Context context, List<IMenuItemView> list, int i, boolean z) {
        super(context);
        this.mMenuItemList = list;
        this.mColCount = i;
        this.mIsDoubleLine = z;
        Iterator<IMenuItemView> it = list.iterator();
        while (it.hasNext()) {
            addView(it.next(), new RelativeLayout.LayoutParams(-2, -2));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int itemWidth = this.mMenuItemList.get(0).getItemWidth();
        int itemHeight = this.mMenuItemList.get(0).getItemHeight();
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i5 = this.mColCount;
        int i6 = (measuredWidth - (itemWidth * i5)) / (i5 - 1);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 26.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 36.0f);
        for (int i7 = 0; i7 < this.mColCount && i7 < this.mMenuItemList.size(); i7++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i7);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            layoutParams.topMargin = iDip2Px;
            layoutParams.setMarginStart((i6 + itemWidth) * i7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams);
        }
        if (this.mIsDoubleLine) {
            for (int i8 = this.mColCount; i8 < this.mColCount * 2 && i8 < this.mMenuItemList.size(); i8++) {
                IMenuItemView iMenuItemView = this.mMenuItemList.get(i8);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) iMenuItemView.getLayoutParams();
                layoutParams2.topMargin = iDip2Px + itemHeight + iDip2Px2;
                layoutParams2.setMarginStart((i6 + itemWidth) * (i8 - this.mColCount));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iMenuItemView, layoutParams2);
            }
        }
    }
}
