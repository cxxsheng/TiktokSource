package com.ss.android.ugc.aweme.teen.profile.author.view;

import X.C0XNL;
import X.C2190108bI;
import X.C2227108hG;
import X.InterfaceC817150Vuo;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProfileAuthorTitleBar extends ButtonTitleBar {
    public final int f;
    public C2227108hG g;
    public boolean h;

    private final int getTitleMaxWidth() {
        return UiExtKt.LJIILIIL() - UnitUtils.dp2px(((this.f + 16) + 44) * 2);
    }

    public final void LIZ() {
        setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0k06
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                FragmentActivity fragmentActivityLJIIJ;
                Context context = this.a.getContext();
                if (context != null && (fragmentActivityLJIIJ = UiExtKt.LJIIJ(context)) != null) {
                    fragmentActivityLJIIJ.onBackPressed();
                }
            }
        });
        DmtTextView endBtn = getEndBtn();
        if (endBtn != null) {
            UiExtKt.LIZLLL(endBtn, AFLambdaS356S0000000_4.get$arr$(599));
        }
        DmtTextView endBtn2 = getEndBtn();
        if (endBtn2 != null) {
            endBtn2.setPadding(0, 0, 0, 0);
        }
        DmtTextView endBtn3 = getEndBtn();
        if (endBtn3 != null) {
            UiExtKt.LJ(endBtn3, AFLambdaS386S0000000_28.get$arr$(181));
        }
        DmtTextView titleView = getTitleView();
        if (titleView != null) {
            UiExtKt.LJ(titleView, AFLambdaS386S0000000_28.get$arr$(182));
        }
        DmtTextView endBtn4 = getEndBtn();
        if (endBtn4 != null) {
            endBtn4.setTextSize(1, 14.0f);
        }
    }

    private final void setSubscribeClick(User user) {
        UiExtKt.LJIL(this, AFLambdaS386S0000000_28.get$arr$(183));
        DmtTextView endBtn = getEndBtn();
        if (endBtn != null) {
            UiExtKt.LJIL(endBtn, new ALambdaS477S0200000_4(user, this, 115));
        }
    }

    @Override // com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar, X.AbstractC817160Vup, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.aut17.v.TeenProfileAuthorTitleBar", "com_ss_android_ugc_aweme_teen_profile_author_view_TeenProfileAuthorTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setScrollPercent(float f) {
        boolean z;
        DmtTextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setAlpha(f);
        }
        DmtTextView endBtn = getEndBtn();
        if (endBtn != null) {
            endBtn.setAlpha(f);
        }
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        DmtTextView titleView2 = getTitleView();
        if (titleView2 != null) {
            UiExtKt.LJJIFFI(titleView2, z2);
        }
        if (this.h) {
            getEndBtn().setVisibility(8);
            return;
        }
        DmtTextView endBtn2 = getEndBtn();
        if (endBtn2 == null) {
            return;
        }
        UiExtKt.LJJIFFI(endBtn2, z2);
    }

    private final void setSubscribeBtnStatus(boolean z) {
        int i;
        int i2;
        if (z) {
            i = R.drawable.__res_0x7f085e7c;
        } else {
            i = R.drawable.__res_0x7f085e7a;
        }
        Drawable drawableLJIIIZ = UiExtKt.LJIIIZ(i);
        if (z) {
            i2 = R.color.TextPrimary;
        } else {
            i2 = R.color.white;
        }
        int iLJII = UiExtKt.LJII(i2);
        getEndBtn().setBackground(drawableLJIIIZ);
        getEndBtn().setTextColor(iLJII);
        if (z) {
            getEndBtn().setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118802));
        } else {
            DmtTextView endBtn = getEndBtn();
            Intrinsics.checkNotNullExpressionValue(endBtn, "getEndBtn(...)");
            C2190108bI.LIZ(endBtn);
        }
        DmtTextView endBtn2 = getEndBtn();
        if (endBtn2 != null) {
            UiExtKt.LIZLLL(endBtn2, new ALambdaS912S0100000_28(this, 506));
        }
    }

    public final void LIZIZ(User user) {
        boolean z;
        Intrinsics.checkNotNullParameter(user, "user");
        boolean z2 = true;
        if (user.getAuthorSourceType() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        DmtTextView titleView = getTitleView();
        if (titleView != null) {
            UiExtKt.LJJ(titleView, user.getNickname());
        }
        if (this.h) {
            getEndBtn().setVisibility(8);
        } else {
            if (user.getMinorSubscribeStatus() == 0) {
                z2 = false;
            }
            setSubscribeBtnStatus(z2);
        }
        setSubscribeClick(user);
        DmtTextView titleView2 = getTitleView();
        if (titleView2 != null) {
            titleView2.setMaxWidth(getTitleMaxWidth());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenProfileAuthorTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenProfileAuthorTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 66;
        setScrollPercent(0.0f);
    }
}
