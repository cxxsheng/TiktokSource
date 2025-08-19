package com.ss.android.ugc.aweme.sticker.text;

import X.C0XNL;
import X.C1374850llw;
import X.C2235331CUe;
import X.InterfaceC744600T2p;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CategoryTabLayout extends TabLayout {
    public InterfaceC744600T2p a;
    public int b;
    public int c;

    public final InterfaceC744600T2p getTabSelectedListener() {
        return this.a;
    }

    public final void setTabSelectedListener(InterfaceC744600T2p interfaceC744600T2p) {
        this.a = interfaceC744600T2p;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.CategoryTabLayout", "com_ss_android_ugc_aweme_sticker_text_CategoryTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<? extends EffectCategoryModel> categoryResponseList) {
        C2235331CUe c2235331CUe;
        Intrinsics.checkNotNullParameter(categoryResponseList, "categoryResponseList");
        removeAllTabs();
        for (EffectCategoryModel effectCategoryModel : categoryResponseList) {
            C1374850llw c1374850llwNewTab = newTab();
            c1374850llwNewTab.LIZ = effectCategoryModel;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0320, this, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z_z_res_0x7f0aab61);
            textView.setText(effectCategoryModel.getName());
            textView.setTextColor(this.c);
            c1374850llwNewTab.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            c1374850llwNewTab.LIZJ();
            addTab(c1374850llwNewTab);
        }
        C1374850llw tabAt = getTabAt(0);
        if (tabAt != null && (c2235331CUe = tabAt.LJII) != null) {
            ViewGroup.LayoutParams layoutParams = c2235331CUe.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = UnitUtils.dp2px(5.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2235331CUe, marginLayoutParams);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CategoryTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c27);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c28);
        setOverScrollMode(2);
        setTabTextColors(this.c, this.b);
        setTabMode(0);
        setHideIndicatorView(true);
        super.addOnTabSelectedListener(new InterfaceC744600T2p() { // from class: X.0lPh
            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                InterfaceC744600T2p tabSelectedListener = this.LIZ.getTabSelectedListener();
                if (tabSelectedListener != null) {
                    tabSelectedListener.LIZJ(tab);
                }
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                InterfaceC744600T2p tabSelectedListener = this.LIZ.getTabSelectedListener();
                if (tabSelectedListener != null) {
                    tabSelectedListener.LIZIZ(tab);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tab.LJII, R.id.z_z_res_0x7f0aab61);
                if (textView != null) {
                    textView.setTextColor(this.LIZ.c);
                }
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                InterfaceC744600T2p tabSelectedListener = this.LIZ.getTabSelectedListener();
                if (tabSelectedListener != null) {
                    tabSelectedListener.LIZ(tab, z);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tab.LJII, R.id.z_z_res_0x7f0aab61);
                if (textView != null) {
                    textView.setTextColor(this.LIZ.b);
                }
            }
        });
    }
}
