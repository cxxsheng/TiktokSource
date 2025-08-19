package com.ss.android.ugc.aweme.bullet.views;

import X.C0L4N;
import X.C0XNL;
import X.C2197508cU;
import X.InterfaceC1658806Ut;
import Y.ACListenerS41S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimizeSecond;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletCommonTitleBar extends FrameLayout {
    public Map<Integer, View> a;
    public InterfaceC1658806Ut b;
    public Uri c;

    public final Uri getMOriginUrl() {
        return this.c;
    }

    public final InterfaceC1658806Ut getTitleWrap() {
        return this.b;
    }

    public final void LIZJ() {
        LIZ(R.id.title).setVisibility(0);
        ((ImageView) LIZ(R.id.search_btn)).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.search_btn), new ACListenerS41S0100000_3(this, 287));
        LIZ(R.id.i0r).setVisibility(8);
    }

    public final void LJI() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        StatusBarUtil.setStatusBarColor((Activity) context, 0);
        setBackgroundColor(0);
        LIZ(R.id.title).setBackground(new ColorDrawable(0));
    }

    public final void LIZIZ() {
        LIZ(R.id.title).setVisibility(8);
        ((ImageView) LIZ(R.id.search_btn)).setVisibility(8);
        LIZ(R.id.i0r).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.i0r), new ACListenerS41S0100000_3(this, 285));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.cnp), new ACListenerS41S0100000_3(this, 286));
    }

    public final void LJ() {
        String queryParameter;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        StatusBarUtil.setStatusBarColor((Activity) context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        StatusBarUtil.LJ((Activity) context2, false);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        ((AppCompatImageView) LIZ(R.id.dxf)).setImageResource(R.drawable.__res_0x7f080e86);
        ((AppCompatImageView) LIZ(R.id.v_2)).setImageResource(R.drawable.__res_0x7f080e8d);
        LIZ(R.id.title).setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
        ((TextView) LIZ(R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
        ((AppCompatImageView) LIZ(R.id.search_btn)).setImageResource(R.drawable.__res_0x7f080e93);
        LIZ(R.id.i0r).setBackgroundResource(R.drawable.__res_0x7f080e99);
        ((AppCompatImageView) LIZ(R.id.ka__res_0x7f0a4648)).setImageResource(R.drawable.__res_0x7f080e7e);
        ((TextView) LIZ(R.id._289_res_0x7f0abd99)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        ((TextView) LIZ(R.id._289_res_0x7f0abd99)).setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        LIZ(R.id._0xy_res_0x7f0aaf3c).setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF")));
        ((TextView) LIZ(R.id.cnp)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        Uri uri = this.c;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("search_full_screen");
        } else {
            queryParameter = null;
        }
        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
            LJI();
        }
    }

    public final void LJFF() {
        String queryParameter;
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        StatusBarUtil.setStatusBarColor((Activity) context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        StatusBarUtil.LJ((Activity) context2, true);
        ((AppCompatImageView) LIZ(R.id.dxf)).setImageResource(R.drawable.__res_0x7f080e85);
        ((AppCompatImageView) LIZ(R.id.v_2)).setImageResource(R.drawable.__res_0x7f080e8c);
        LIZ(R.id.title).setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")));
        ((TextView) LIZ(R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        ((AppCompatImageView) LIZ(R.id.search_btn)).setImageResource(R.drawable.__res_0x7f080e92);
        LIZ(R.id.i0r).setBackgroundResource(R.drawable.__res_0x7f080e98);
        ((AppCompatImageView) LIZ(R.id.ka__res_0x7f0a4648)).setImageResource(R.drawable.__res_0x7f080e7d);
        ((TextView) LIZ(R.id._289_res_0x7f0abd99)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        ((TextView) LIZ(R.id._289_res_0x7f0abd99)).setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        LIZ(R.id._0xy_res_0x7f0aaf3c).setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823")));
        ((TextView) LIZ(R.id.cnp)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        Uri uri = this.c;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("search_full_screen");
        } else {
            queryParameter = null;
        }
        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
            LJI();
        }
    }

    public final void setMOriginUrl(Uri uri) {
        this.c = uri;
    }

    public final void setTitleWrap(InterfaceC1658806Ut interfaceC1658806Ut) {
        this.b = interfaceC1658806Ut;
    }

    public final void setBackgroundAlpha(float f) {
        LIZ(R.id.j8b).setAlpha(f);
    }

    public final void setTitle(CharSequence str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ((TextView) LIZ(R.id.title)).setText(str);
        ((TextView) LIZ(R.id.bw__res_0x7f0a108e)).setText(str);
    }

    private final void setRightBtnVisibility(View view) {
        ((ImageView) LIZ(R.id.v23)).setVisibility(8);
        ((ImageView) LIZ(R.id.blb)).setVisibility(8);
        LIZ(R.id.ilf).setVisibility(8);
        ((ImageView) LIZ(R.id.v_2)).setVisibility(8);
        if (view != null) {
            view.setVisibility(0);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.bul24", "com_ss_android_ugc_aweme_bullet_views_BulletCommonTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ((TextView) LIZ(R.id.title)).setText(title);
    }

    public void setNavBarRightActions(List<C0L4N> actionsInfoList) {
        Intrinsics.checkNotNullParameter(actionsInfoList, "actionsInfoList");
        if (actionsInfoList.isEmpty()) {
            return;
        }
        C0L4N c0l4n = actionsInfoList.get(0);
        FrescoHelper.bindImage((RemoteImageView) LIZ(R.id.mua), c0l4n.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.mua), c0l4n.LIZJ);
        setRightBtnVisibility(LIZ(R.id.mua));
        if (actionsInfoList.size() > 1) {
            C0L4N c0l4n2 = actionsInfoList.get(1);
            FrescoHelper.bindImage((RemoteImageView) LIZ(R.id.muc), c0l4n2.LIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.muc), c0l4n2.LIZJ);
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
        String str2 = titleBarConfig.LIZIZ;
        if (str2 != null) {
            ((TextView) LIZ(R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        }
        String str3 = titleBarConfig.LIZJ;
        if (str3 != null) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
        }
        TitleBarRightBtn titleBarRightBtn = titleBarConfig.LIZLLL;
        if (titleBarRightBtn != null) {
            int i = C2197508cU.LIZ[titleBarRightBtn.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        setRightBtnVisibility(null);
                        return;
                    }
                    return;
                }
                setRightBtnVisibility(LIZ(R.id.v23));
                return;
            }
            setRightBtnVisibility(LIZ(R.id.blb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletCommonTitleBar(Context context, AttributeSet attrs) throws Throwable {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d05d2, this, true);
        setBackgroundResource(R.drawable.__res_0x7f080dc5);
        if (SearchLandingPageOptimizeSecond.LIZ()) {
            setMinimumHeight((int) getResources().getDimension(R.dimen.__res_0x7f070ab6));
        } else {
            setMinimumHeight((int) getResources().getDimension(R.dimen.__res_0x7f070ab5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.ies.bullet.service.schema.model.BDXPageModel r13, com.bytedance.ies.bullet.service.schema.ISchemaData r14) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar.LIZLLL(com.bytedance.ies.bullet.service.schema.model.BDXPageModel, com.bytedance.ies.bullet.service.schema.ISchemaData):void");
    }
}
