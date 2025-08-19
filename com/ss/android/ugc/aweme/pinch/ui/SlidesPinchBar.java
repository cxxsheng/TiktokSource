package com.ss.android.ugc.aweme.pinch.ui;

import X.C0XNL;
import X.C1008903qG;
import X.C1072150dti;
import X.C1658270t94;
import X.C2314408vL;
import X.InterfaceC1658360t9D;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class SlidesPinchBar extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11580m = 0;
    public final Context a;
    public final View b;
    public Aweme c;
    public String d;
    public C1658270t94 e;
    public IPinchViewModel f;
    public final AppCompatImageView g;
    public final AppCompatImageView h;
    public PinchSpeedView i;
    public boolean j;
    public SheetAction k;
    public final AObjectS162S0100000_24 l;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d10d3;
    }

    public final AppCompatImageView getMDownloadBtn() {
        return this.h;
    }

    public final AppCompatImageView getMPlayPauseView() {
        return this.g;
    }

    public final View getMRootView() {
        return this.b;
    }

    public final PinchSpeedView getMSpeedBtn() {
        return this.i;
    }

    public final boolean LIZIZ() {
        boolean z;
        PhotosService photosService = PhotosService.LIZIZ;
        Aweme aweme = this.c;
        C1658270t94 c1658270t94 = this.e;
        if (c1658270t94 != null) {
            z = c1658270t94.LJJIIJ;
        } else {
            z = false;
        }
        return photosService.LJIJ(aweme, z);
    }

    public void LIZJ() {
        if (PinchLargeFontExperiment.LIZ()) {
            int i = PinchLargeFontExperiment.LIZJ;
            AppCompatImageView mPlayPauseView = this.g;
            Intrinsics.checkNotNullExpressionValue(mPlayPauseView, "mPlayPauseView");
            mPlayPauseView.setPadding(i, i, i, i);
            AppCompatImageView mDownloadBtn = this.h;
            Intrinsics.checkNotNullExpressionValue(mDownloadBtn, "mDownloadBtn");
            mDownloadBtn.setPadding(i, i, i, i);
            this.i.setPadding(i, i, i, i);
        }
    }

    public final void setMSpeedBtn(PinchSpeedView pinchSpeedView) {
        Intrinsics.checkNotNullParameter(pinchSpeedView, "<set-?>");
        this.i = pinchSpeedView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.SlidesPinchBar", "com_ss_android_ugc_aweme_pinch_ui_SlidesPinchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZ(C1658270t94 params) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        this.e = params;
        Aweme aweme = params.LJII;
        this.c = aweme;
        this.d = params.LJ;
        if ((this.a instanceof Activity) && aweme != null) {
            this.k = ShareExtServiceImpl.LJJIJL().LJIJJ((Activity) this.a, aweme, this.d, "pinch", null);
        }
        boolean z = true;
        if (LIZIZ()) {
            this.i.setVisibility(0);
            this.i.LIZJ(1.0f, this.c, this.d, true);
        } else {
            this.i.setVisibility(8);
        }
        if (LIZIZ()) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
            SheetAction sheetAction = this.k;
            if (sheetAction == null || !sheetAction.enable()) {
                z = false;
            }
            if (z) {
                AppCompatImageView mDownloadBtn = this.h;
                Intrinsics.checkNotNullExpressionValue(mDownloadBtn, "mDownloadBtn");
                C1008903qG.LIZ(mDownloadBtn, R.drawable.__res_0x7f082af2, Integer.valueOf(R.color.ConstTextInverse));
            } else {
                AppCompatImageView mDownloadBtn2 = this.h;
                Intrinsics.checkNotNullExpressionValue(mDownloadBtn2, "mDownloadBtn");
                C1008903qG.LIZ(mDownloadBtn2, R.drawable.__res_0x7f082af2, Integer.valueOf(R.color.__res_0x7f060097));
            }
        }
        C1658270t94 c1658270t94 = this.e;
        if (c1658270t94 != null && (fragment = c1658270t94.LIZIZ) != null) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            InterfaceC1658360t9D pinchItemViewModel = feedPinchService.getPinchItemViewModel(fragment);
            if (pinchItemViewModel != null) {
                pinchItemViewModel.c4(fragment, this.l);
            }
            this.f = feedPinchService.getPinchViewModel(params.LIZ, params.LJ);
        }
        LJFF(Boolean.valueOf(this.j), "other");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SlidesPinchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZLLL(Boolean bool, String str) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.d);
        eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
        Aweme aweme = this.c;
        String str2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("icon_name", str);
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_available", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_icon_for_visual", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.ui.SlidesPinchBar", "com.ss.android.ugc.aweme.pinch.ui.SlidesPinchBar", "mobClick", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    public final void LJFF(Boolean bool, String source) {
        int i;
        Intrinsics.checkNotNullParameter(source, "source");
        if (bool != null) {
            this.j = bool.booleanValue();
        }
        this.g.setEnabled(true);
        if (C1072150dti.LIZ(this.c)) {
            this.g.setImageResource(R.drawable.__res_0x7f081e5b);
            this.g.setSelected(true ^ this.j);
        } else if (this.j) {
            this.g.setImageResource(R.drawable.__res_0x7f081e55);
        } else {
            AppCompatImageView mPlayPauseView = this.g;
            Intrinsics.checkNotNullExpressionValue(mPlayPauseView, "mPlayPauseView");
            C1008903qG.LIZ(mPlayPauseView, R.drawable.__res_0x7f082e2a, Integer.valueOf(R.color.ConstTextInverse));
        }
        if (C1072150dti.LIZ(this.c)) {
            if (this.j) {
                i = R.string.__res_0x7f112cc4;
            } else {
                i = R.string.__res_0x7f112cc3;
            }
        } else if (this.j) {
            i = R.string.__res_0x7f112cc6;
        } else {
            i = R.string.__res_0x7f112cca;
        }
        this.g.setContentDescription(getContext().getString(i));
        int iHashCode = source.hashCode();
        if (iHashCode != -810883302) {
            if (iHashCode != 3443508) {
                if (iHashCode != 1753989447 || !source.equals("click_picture")) {
                    return;
                }
            } else if (!source.equals("play")) {
                return;
            }
        } else if (!source.equals("volume")) {
            return;
        }
        C2314408vL.LIZ(this.d, this.c, source, true, "pinch_view", null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesPinchBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        View viewInflate = View.inflate(context, getLayoutId(), this);
        this.b = viewInflate;
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.skm);
        this.g = appCompatImageView;
        AppCompatImageView mDownloadBtn = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gcr);
        this.h = mDownloadBtn;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yr3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (PinchSpeedView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.l = new AObjectS162S0100000_24(this, 123);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: X.04hM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1208504hM.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1208504hM viewOnClickListenerC1208504hM, View view) {
                String simpleName;
                viewOnClickListenerC1208504hM.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1208504hM.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.SlidesPinchBar$1", "com_ss_android_ugc_aweme_pinch_ui_SlidesPinchBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(appCompatImageView, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS61S0100000_24(this, 128));
        }
        if (mDownloadBtn != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mDownloadBtn, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        Intrinsics.checkNotNullExpressionValue(mDownloadBtn, "mDownloadBtn");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mDownloadBtn, new ACListenerS25S0300000_24(mDownloadBtn, this, context, 28));
        LIZJ();
    }

    public final void LJ(Boolean bool, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.d);
        eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
        String str3 = null;
        if (str2 == null) {
            Aweme aweme = this.c;
            if (aweme != null) {
                str2 = aweme.getAid();
            } else {
                str2 = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("icon_name", str);
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_available", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_icon_for_visual", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.ui.SlidesPinchBar", "com.ss.android.ugc.aweme.pinch.ui.SlidesPinchBar", "mobShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }
}
