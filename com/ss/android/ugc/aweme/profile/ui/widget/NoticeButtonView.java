package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C05CB;
import X.C05CD;
import X.C0XNL;
import X.C1485805kz;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NoticeButtonView extends LinearLayout implements View.OnClickListener, IColorChangeListener {
    public final Context a;
    public final AttributeSet b;
    public final int c;
    public Map<Integer, View> d;
    public int e;

    public final C05CD getMClickListener() {
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
    }

    public final void setMClickListener(C05CD c05cd) {
    }

    public final void setOnInternalClickListener(C05CD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final AttributeSet getAttrs() {
        return this.b;
    }

    public final int getDefStyleAttr() {
        return this.c;
    }

    public final int getMColorMode() {
        return this.e;
    }

    public final Context getMContext() {
        return this.a;
    }

    public final TextView getContextTextView() {
        return (TextView) LIZ(R.id.ms3);
    }

    public final TextView getTitleTextView() {
        return (TextView) LIZ(R.id.kgt);
    }

    public final void setMColorMode(int i) {
        this.e = i;
    }

    private final void setColorMode(int i) {
        if (this.e != i) {
            this.e = i;
        }
    }

    public final void setButtonBackgroundColor(int i) {
        LIZ(R.id.moo).setBackgroundColor(i);
    }

    public final void setButtonBackgroundDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        LIZ(R.id.moo).setBackground(drawable);
    }

    public final void setButtonTextColor(int i) {
        ((TextView) LIZ(R.id.moo)).setTextColor(i);
    }

    public final void setCloseImage(int i) {
        ((ImageView) LIZ(R.id.iv_close)).setImageResource(i);
    }

    public final void setContextTextColor(int i) {
        ((TextView) LIZ(R.id.ms3)).setTextColor(i);
    }

    public final void setIconImage(int i) {
        ((ImageView) LIZ(R.id.iv_icon)).setImageResource(i);
    }

    public final void setNoticeBackgroundColor(int i) {
        LIZ(R.id.sbs).setBackgroundColor(i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, NoticeButtonView.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void setCloseImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ((ImageView) LIZ(R.id.iv_close)).setImageBitmap(bitmap);
    }

    public final void setContextText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.ms3)).setText(text);
    }

    public final void setIconImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ((ImageView) LIZ(R.id.iv_icon)).setImageBitmap(bitmap);
    }

    public final void setItemText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.moo)).setText(text);
    }

    public final void setTitleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.kgt)).setText(text);
    }

    public final View LIZ(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.NoticeButtonView", "com_ss_android_ugc_aweme_profile_ui_widget_NoticeButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setContextText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.ms3)).setText(text);
    }

    public final void setTitleText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.kgt)).setText(text);
    }

    public final void setContextText(int i) {
        ((TextView) LIZ(R.id.ms3)).setText(getContext().getResources().getText(i));
    }

    public final void setTitleText(int i) {
        ((TextView) LIZ(R.id.kgt)).setText(getContext().getResources().getText(i));
    }

    public static void LIZIZ(NoticeButtonView noticeButtonView, View view) {
        Integer numValueOf;
        String simpleName = null;
        if (view != null) {
            noticeButtonView.getClass();
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        int id = noticeButtonView.LIZ(R.id.moo).getId();
        if (numValueOf == null || numValueOf.intValue() != id) {
            int id2 = noticeButtonView.LIZ(R.id.iv_close).getId();
            if (numValueOf == null || numValueOf.intValue() != id2) {
                int id3 = noticeButtonView.LIZ(R.id.ms3).getId();
                if (numValueOf == null || numValueOf.intValue() != id3) {
                    noticeButtonView.LIZ(R.id.kgt).getId();
                    if (numValueOf != null) {
                        numValueOf.intValue();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(noticeButtonView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.NoticeButtonView", "com_ss_android_ugc_aweme_profile_ui_widget_NoticeButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeButtonView(Context mContext, AttributeSet attributeSet) {
        super(mContext, attributeSet, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.b = attributeSet;
        this.c = 0;
        this.d = new LinkedHashMap();
        this.e = -1;
        LinearLayout.inflate(mContext, R.layout.__res_0x7f0d2b64, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.moo), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.iv_close), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.ms3), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.kgt), this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZ(R.id.moo), new C05CB(0.5f, 150L));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZ(R.id.iv_close), new C05CB(0.5f, 150L));
        setColorMode(C1485805kz.LIZ.LIZ);
        TypedArray typedArrayObtainStyledAttributes = mContext.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040306, R.attr.__res_0x7f040307, R.attr.__res_0x7f040308, R.attr.__res_0x7f040309, R.attr.__res_0x7f04030a, R.attr.__res_0x7f04030b, R.attr.__res_0x7f04030c, R.attr.__res_0x7f04030d});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable != null) {
            ((ImageView) LIZ(R.id.iv_icon)).setImageDrawable(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable2 != null) {
            ((ImageView) LIZ(R.id.iv_close)).setImageDrawable(drawable2);
        }
        ((TextView) LIZ(R.id.kgt)).setText(typedArrayObtainStyledAttributes.getString(6));
        ((TextView) LIZ(R.id.kgt)).setTextColor(typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse)));
        ((TextView) LIZ(R.id.ms3)).setText(typedArrayObtainStyledAttributes.getString(1));
        ((TextView) LIZ(R.id.ms3)).setTextColor(typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse)));
        ((TextView) LIZ(R.id.moo)).setText(typedArrayObtainStyledAttributes.getString(4));
        typedArrayObtainStyledAttributes.recycle();
    }
}
