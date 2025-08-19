package com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.notice;

import X.C03KB;
import X.C0UU5;
import X.C157D;
import X.C1849320y7D;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C1866960yZf;
import X.InterfaceC1728110uxi;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.experiment.ImRedPointSizeOpt;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes31.dex */
public final class DuoShanTopInteractiveNoticeUI extends BasicTitleBarUI<DuoshanTopInteractiveLogic, C0UU5> {
    public DuxBadgeView dotCountIcon;
    public DuxImageView interactiveIcon;
    public ViewGroup noticeUIContainer;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d17c1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU5 initialState() {
        return new C0UU5(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        getRipsContext().LIZLLL(DuoShanTopInteractiveNoticeUI.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick() {
        int i;
        C0UU5 c0uu5 = (C0UU5) getUiState().getValue();
        if (c0uu5 != null) {
            i = c0uu5.a;
        } else {
            i = 0;
        }
        logNoticeClick(i);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C157D socialNotice = platformAbility.getSocialNotice();
        C1866960yZf c1866960yZfLJIILLIIL = platformAbility.getSocialNotice().LJIILLIIL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("notice_enter_notification_enter_method", "click_bell");
        if (i > 0) {
            linkedHashMap.put("notice_type", "number_dot");
            linkedHashMap.put("show_cnt", String.valueOf(i));
        }
        c1866960yZfLJIILLIIL.LJIILIIL(linkedHashMap);
        socialNotice.LJJIJIL(c1866960yZfLJIILLIIL);
        ((DuoshanTopInteractiveLogic) getLogic()).setState(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuoShanTopInteractiveNoticeUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    private final void logNoticeClick(int i) {
        if (i <= 0) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", "click");
        c1849320y7D.LJJIFFI("enter_from", "message");
        c1849320y7D.LJJIFFI("notice_type", "number_dot");
        c1849320y7D.LJIL(i, "show_cnt");
        C1866710yZG.LJFF("notification_notice", c1849320y7D.builder());
    }

    private final void mobNoticeShow(int i) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("notice_type", "number_dot");
        c1849320y7D.LJIL(i, "show_cnt");
        c1849320y7D.LJJIFFI("action_type", "show");
        c1849320y7D.LJJIFFI("enter_from", "message");
        C1866710yZG.LJFF("notification_notice", c1849320y7D.builder());
    }

    public final void changeCount(int i) {
        if (i > 0) {
            DuxBadgeView duxBadgeView = this.dotCountIcon;
            if (duxBadgeView != null) {
                duxBadgeView.setVisibility(0);
            }
            if (i > 99) {
                i = 99;
            }
            DuxBadgeView duxBadgeView2 = this.dotCountIcon;
            if (duxBadgeView2 != null) {
                duxBadgeView2.setCount(i);
            }
            DuxBadgeView duxBadgeView3 = this.dotCountIcon;
            if (duxBadgeView3 != null) {
                PlatformAbility.LIZIZ.getAwemeMain().e0(duxBadgeView3, duxBadgeView3.getText().toString());
            }
            mobNoticeShow(i);
            return;
        }
        DuxBadgeView duxBadgeView4 = this.dotCountIcon;
        if (duxBadgeView4 == null) {
            return;
        }
        duxBadgeView4.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView(myView);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.notice.DuoShanTopInteractiveNoticeUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0UU5) obj).a);
            }
        }).observe(getLifecycleOwner(), new C03KB(new ALambdaS920S0100000_36(this, 141)));
    }

    private final void initView(View view) {
        ViewParent parent;
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb0);
        this.noticeUIContainer = viewGroup2;
        DuxBadgeView duxBadgeView = null;
        if (viewGroup2 != null) {
            parent = viewGroup2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l4m);
        if (duxImageView != null) {
            if (IMMessageTabBigFontOpt.LIZ()) {
                duxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                List<Integer> list = ZoomUtils.LIZ;
                ZoomUtils.LIZ(26.0f, 26.0f, duxImageView);
            }
        } else {
            duxImageView = null;
        }
        this.interactiveIcon = duxImageView;
        DuxBadgeView duxBadgeView2 = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gae);
        if (duxBadgeView2 != null) {
            if (IMMessageTabBigFontOpt.LIZ()) {
                int iLIZIZ = (int) (ImRedPointSizeOpt.LIZ().LIZIZ() * PlatformAbility.LIZIZ.getFont().getFontMode().LIZ);
                AhaUtil.Companion.getClass();
                duxBadgeView2.LJJ(C1865690yXc.LIZLLL(ImRedPointSizeOpt.LIZ().LIZ(), duxBadgeView2.getContext()), iLIZIZ);
            } else {
                duxBadgeView2.LJJ(ImRedPointSizeOpt.LIZ().LIZ(), (int) (ImRedPointSizeOpt.LIZ().LIZIZ() * IMViewZoomHelper.LIZ()));
            }
            duxBadgeView = duxBadgeView2;
        }
        this.dotCountIcon = duxBadgeView;
        DuxImageView duxImageView2 = this.interactiveIcon;
        if (duxImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS16S0200000_2(duxImageView2, this, 655));
        }
    }
}
