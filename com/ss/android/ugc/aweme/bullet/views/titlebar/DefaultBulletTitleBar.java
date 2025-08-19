package com.ss.android.ugc.aweme.bullet.views.titlebar;

import X.C0XNL;
import X.C2197208cR;
import X.C2197308cS;
import X.C2197408cT;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DefaultBulletTitleBar extends FrameLayout {
    public Map<Integer, View> a;

    public final C2197408cT getTitleWrap() {
        return null;
    }

    public final void setTitleWrap(C2197408cT c2197408cT) {
    }

    public final void setBackgroundAlpha(float f) {
        LIZ(R.id.bw__res_0x7f0a108e).setAlpha(f);
    }

    public void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ((TextView) LIZ(R.id.title)).setText(title);
    }

    private final void setRightBtnVisibility(View view) {
        ((ImageView) LIZ(R.id.v23)).setVisibility(8);
        ((ImageView) LIZ(R.id.blb)).setVisibility(8);
        LIZ(R.id.ilf).setVisibility(8);
        ((ImageView) LIZ(R.id.v_2)).setVisibility(8);
        view.setVisibility(0);
    }

    public final View LIZ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.tit.def57", "com_ss_android_ugc_aweme_bullet_views_titlebar_DefaultBulletTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTitle(CharSequence str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ((TextView) LIZ(R.id.title)).setText(str);
    }

    public void setNavBarRightActions(List<C2197208cR> actionsInfoList) {
        Intrinsics.checkNotNullParameter(actionsInfoList, "actionsInfoList");
        if (actionsInfoList.isEmpty()) {
            return;
        }
        C2197208cR c2197208cR = actionsInfoList.get(0);
        FrescoHelper.bindImage((RemoteImageView) LIZ(R.id.mua), c2197208cR.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.mua), c2197208cR.LIZJ);
        setRightBtnVisibility(LIZ(R.id.mua));
        if (actionsInfoList.size() > 1) {
            C2197208cR c2197208cR2 = actionsInfoList.get(1);
            FrescoHelper.bindImage((RemoteImageView) LIZ(R.id.muc), c2197208cR2.LIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.muc), c2197208cR2.LIZJ);
            setRightBtnVisibility(LIZ(R.id.muc));
        }
    }

    public void setTitleBarStatus(TitleBarConfig titleBarConfig) {
        if (titleBarConfig == null) {
            return;
        }
        String str = titleBarConfig.LIZ;
        if (str != null) {
            setTitle(str);
        }
        try {
            String str2 = titleBarConfig.LIZIZ;
            if (str2 != null) {
                ((DmtTextView) LIZ(R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
            }
            String str3 = titleBarConfig.LIZJ;
            if (str3 != null) {
                setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.tit.def57", "setitbarsta", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DefaultBulletTitleBar", e);
        }
        TitleBarRightBtn titleBarRightBtn = titleBarConfig.LIZLLL;
        if (titleBarRightBtn != null) {
            int i = C2197308cS.LIZ[titleBarRightBtn.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    setRightBtnVisibility(LIZ(R.id.v23));
                    return;
                }
                return;
            }
            setRightBtnVisibility(LIZ(R.id.blb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBulletTitleBar(Context context, AttributeSet attrs) throws Throwable {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d05d2, this, true);
        setBackgroundResource(R.drawable.__res_0x7f080dc5);
        setMinimumHeight((int) getResources().getDimension(R.dimen.__res_0x7f070ab5));
    }
}
