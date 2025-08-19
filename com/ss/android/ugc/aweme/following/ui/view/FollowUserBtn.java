package com.ss.android.ugc.aweme.following.ui.view;

import X.C045C;
import X.C08WA;
import X.C08WB;
import X.C08WC;
import X.C0XNL;
import X.InterfaceC1382030lxW;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.rebranding.NiceWidthTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import defpackage.v2;
import java.util.ArrayList;

/* loaded from: classes45.dex */
public class FollowUserBtn extends RelativeLayout implements C08WC, InterfaceC1382030lxW {
    public NiceWidthTextView a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public boolean h;
    public int i;

    public int getLayout() {
        return R.layout.__res_0x7f0d05e6;
    }

    public int getUnFollowBgResId() {
        return R.drawable.__res_0x7f0841e6;
    }

    public int getUnFollowTextColorResId() {
        return R.color.ConstTextInverse;
    }

    public void setFollowBtnType(int i) {
    }

    public DmtTextView getTextView() {
        return this.a;
    }

    public ViewGroup.LayoutParams getButtonLayoutParams() {
        return this.a.getLayoutParams();
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        return (ComponentActivity) ViewUtils.getActivity(this);
    }

    public void LIZLLL() {
        this.a.setText(getResources().getText(R.string.__res_0x7f1125b7));
    }

    public int getFollowedBgResId() {
        if (!this.h && this.i != 2) {
            int i = this.g;
            if (i == 2 || i != 1) {
                return R.drawable.__res_0x7f080eb6;
            }
            return R.drawable.__res_0x7f080eae;
        }
        return R.drawable.__res_0x7f080ea6;
    }

    public int getFollowedTextColorResId() {
        int i = this.i;
        if (i == 2) {
            return R.color.__res_0x7f0601ad;
        }
        if (i == 1) {
            return R.color.__res_0x7f0601ae;
        }
        int i2 = this.g;
        if (i2 == 2 || i2 == 1) {
            return R.color.TextReverse;
        }
        return R.color.TextPrimary;
    }

    public void setForceDarkMode(boolean z) {
        this.h = z;
    }

    public void setForceTheme(int i) {
        this.i = i;
    }

    public void setShowFollowBackState(boolean z) {
        this.f = z;
    }

    public void setTheme(int i) {
        this.g = i;
    }

    public void setForceWidth(int i) {
        if (this.c != i) {
            this.c = i;
        }
    }

    @Override // android.view.View, X.InterfaceC1382030lxW
    public void setOnClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, onClickListener);
    }

    public void setButtonLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.e = layoutParams.width;
        C08WA.LIZ(getClass(), new C08WB(LIZ(this.a)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.FollowUserBtn", "com_ss_android_ugc_aweme_following_ui_view_FollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setFollowedText(CharSequence charSequence) throws Resources.NotFoundException {
        setVisibility(0);
        setFollowButtonStyle(-1);
        this.a.setText(charSequence);
        this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
        this.a.setBackground(getResources().getDrawable(getFollowedBgResId()));
    }

    public void setText(String str) throws Resources.NotFoundException {
        setVisibility(0);
        setFollowButtonStyle(-1);
        this.a.setText(str);
        this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getUnFollowTextColorResId()));
        this.a.setBackground(getResources().getDrawable(getUnFollowBgResId()));
    }

    public int LIZ(TextView textView) {
        int i = this.c;
        if (i != -1) {
            return i;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.string.__res_0x7f1132a2));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f1125b7));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f113291));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f1125b9));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f113156));
        return C045C.LIZ(textView, arrayList, (int) UIUtils.dip2Px(getContext(), 60.0f), (int) UIUtils.dip2Px(getContext(), 120.0f));
    }

    public final int LIZIZ(Drawable drawable) {
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView == null || TextUtils.isEmpty(niceWidthTextView.getText())) {
            return 0;
        }
        TextPaint paint = this.a.getPaint();
        Rect rect = new Rect();
        paint.getTextBounds(this.a.getText().toString(), 0, this.a.getText().toString().length(), rect);
        int iWidth = rect.width();
        if (this.d == 0) {
            this.d = LIZ(this.a);
        }
        return (int) ((((this.d - iWidth) - drawable.getIntrinsicWidth()) - UIUtils.dip2Px(getContext(), 4.0f)) / 2.0f);
    }

    public void setFollowButtonStyle(int i) throws Resources.NotFoundException {
        if (i == -1) {
            this.a.setPadding(0, 0, 0, 0);
            this.a.setGravity(17);
            this.a.setCompoundDrawables(null, null, null, null);
        } else {
            Drawable drawable = getContext().getResources().getDrawable(i);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.a.setPadding(LIZIZ(drawable), 0, 0, 0);
            this.a.setCompoundDrawables(drawable, null, null, null);
            this.a.setGravity(16);
        }
    }

    public void setFollowButtonTextAndIcon(int i) throws Resources.NotFoundException {
        this.a.setText(getResources().getText(R.string.__res_0x7f11314f));
        if (i == 1 && this.f) {
            this.a.setText(getResources().getText(R.string.__res_0x7f1174ff));
        }
        setFollowButtonStyle(-1);
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null && niceWidthTextView.getText() != null) {
            NiceWidthTextView niceWidthTextView2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.getText().toString());
            sb.append("，按钮");
            niceWidthTextView2.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        int followedBgResId = getFollowedBgResId();
        setVisibility(0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.a.setText(getResources().getText(R.string.__res_0x7f113291));
                            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                            this.a.setBackground(getResources().getDrawable(followedBgResId));
                        }
                    } else {
                        setVisibility(8);
                    }
                } else {
                    this.a.setText(getResources().getText(R.string.__res_0x7f1125b7));
                    this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                    this.a.setBackground(getResources().getDrawable(followedBgResId));
                }
            } else {
                this.a.setText(getResources().getText(R.string.__res_0x7f1132a2));
                this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                this.a.setBackground(getResources().getDrawable(followedBgResId));
            }
        } else {
            this.a.setText(getResources().getText(R.string.__res_0x7f11314f));
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getUnFollowTextColorResId()));
            this.a.setBackground(getResources().getDrawable(getUnFollowBgResId()));
        }
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null && niceWidthTextView.getText() != null) {
            NiceWidthTextView niceWidthTextView2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.getText().toString());
            sb.append("，按钮");
            niceWidthTextView2.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    public FollowUserBtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void LJIIIZ(int i, int i2) {
        int followedBgResId = getFollowedBgResId();
        setVisibility(0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            setFollowButtonStyle(-1);
                            this.a.setText(getResources().getText(R.string.__res_0x7f113291));
                            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                            this.a.setBackground(getResources().getDrawable(followedBgResId));
                        }
                    } else {
                        setVisibility(8);
                    }
                } else {
                    setFollowButtonStyle(-1);
                    LIZLLL();
                    this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                    this.a.setBackground(getResources().getDrawable(followedBgResId));
                }
            } else {
                setFollowButtonStyle(-1);
                this.a.setText(getResources().getText(R.string.__res_0x7f1132a2));
                this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowedTextColorResId()));
                this.a.setBackground(getResources().getDrawable(followedBgResId));
            }
        } else {
            setFollowButtonTextAndIcon(i2);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getUnFollowTextColorResId()));
            this.a.setBackground(getResources().getDrawable(getUnFollowBgResId()));
        }
        this.b = i;
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null && niceWidthTextView.getText() != null) {
            NiceWidthTextView niceWidthTextView2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.getText().toString());
            sb.append("，按钮");
            niceWidthTextView2.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    public FollowUserBtn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = -1;
        this.f = true;
        LIZJ(context, attributeSet, i);
    }

    public void LIZJ(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405f6});
        this.c = (int) typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        typedArrayObtainStyledAttributes.recycle();
        NiceWidthTextView niceWidthTextView = (NiceWidthTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayout(), this, true), R.id.ch_);
        this.a = niceWidthTextView;
        UIUtils.expandClickRegion(niceWidthTextView, 0, (int) (-UIUtils.dip2Px(context, 8.0f)), 0, (int) UIUtils.dip2Px(context, 8.0f));
        NiceWidthTextView niceWidthTextView2 = this.a;
        niceWidthTextView2.a = this;
        this.d = LIZ(niceWidthTextView2);
        C08WA.LIZ(getClass(), new C08WB(LIZ(this.a)));
        this.b = 0;
    }
}
