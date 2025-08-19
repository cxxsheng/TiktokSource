package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0XNL;
import X.C1261570ipE;
import X.C1340590ksg;
import X.C2268221DjV;
import X.C427410Gie;
import X.C765500Tth;
import X.C851540XLx;
import X.InterfaceC744470T2c;
import X.InterfaceC763780Tqv;
import X.InterfaceC839100Wp7;
import X.RunnableC763770Tqu;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS105S0100000_18;
import Y.AOSubscribeS36S1000000_18;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.common.widget.PullUpLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.ChangeBanMusicFailedPopView;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS79S1000000_28;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ChangeBanMusicFailedPopView extends PopupWindow implements InterfaceC839100Wp7 {
    public final FragmentActivity a;
    public final View b;
    public LinearLayout c;
    public RemoteImageView d;
    public PullUpLayout e;
    public TextView f;
    public String g;
    public String h;
    public EditMusicStruct i;
    public EditOriginalAudioStruct j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12559m;
    public final Lazy n;

    @Override // X.InterfaceC839100Wp7
    public final void LIZ() {
    }

    @Override // X.InterfaceC839100Wp7
    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
    }

    public final void LIZJ() {
        if (C427410Gie.LIZ()) {
            LJ();
            return;
        }
        Aweme awemeLIZ = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(this.g);
        if (awemeLIZ != null) {
            awemeLIZ.setMusicEditStatus(1);
            awemeLIZ.setVideoMuteStatus(new VideoMuteStruct());
            VideoMuteStruct videoMuteStatus = awemeLIZ.getVideoMuteStatus();
            if (videoMuteStatus != null) {
                videoMuteStatus.setMute(true);
            }
            ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZJ(awemeLIZ);
        }
    }

    public final void LIZLLL() {
        if (this.a.isFinishing()) {
            return;
        }
        PullUpLayout pullUpLayout = this.e;
        Intrinsics.checkNotNull(pullUpLayout);
        pullUpLayout.LIZIZ();
        this.l = System.currentTimeMillis() + this.f12559m;
        PullUpLayout pullUpLayout2 = this.e;
        Intrinsics.checkNotNull(pullUpLayout2);
        TimonTransmit.android_view_View_postDelayed(pullUpLayout2, (RunnableC763770Tqu) this.n.getValue(), this.f12559m);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow()), 48, 0, -UIUtils.getStatusBarHeight(C765500Tth.LIZIZ()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cha26", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJ() {
        String str = this.g;
        if (str != null) {
            Observable.create(new AOSubscribeS36S1000000_18(str, 1)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).delay(2000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS79S1000000_28(str, 7), 22), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(91), 22));
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (isShowing() && !this.a.isFinishing()) {
            PullUpLayout pullUpLayout = this.e;
            Intrinsics.checkNotNull(pullUpLayout);
            if (pullUpLayout.hasWindowFocus()) {
                PullUpLayout pullUpLayout2 = this.e;
                Intrinsics.checkNotNull(pullUpLayout2);
                pullUpLayout2.LIZ(0.0f, true);
            }
        }
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                super.dismiss();
                return;
            }
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZ(this);
            }
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cha26", "dis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeBanMusicFailedPopView(FragmentActivity mFragmentActivity, String str) {
        super(mFragmentActivity);
        Intrinsics.checkNotNullParameter(mFragmentActivity, "mFragmentActivity");
        this.a = mFragmentActivity;
        this.f12559m = ReportExperiment.REPORT_RANDOM_MAX;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 139));
        Object systemService = C765500Tth.LIZIZ().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d1f03, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rl_rootview);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m6y);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x73);
        if (str != null) {
            AVFrescoHelper.bindImage(this.d, str);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u72);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.PullUpLayout");
        PullUpLayout pullUpLayout = (PullUpLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = pullUpLayout;
        Intrinsics.checkNotNull(pullUpLayout);
        pullUpLayout.c = this.c;
        PullUpLayout pullUpLayout2 = this.e;
        Intrinsics.checkNotNull(pullUpLayout2);
        pullUpLayout2.setPullUpListener(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 3984));
        RemoteImageView remoteImageView = this.d;
        Intrinsics.checkNotNull(remoteImageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(this, 3985));
        TextView textView = this.f;
        Intrinsics.checkNotNull(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.ChangeBanMusicFailedPopView$initView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NumberFormatException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ChangeBanMusicFailedPopView$initView$4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ChangeBanMusicFailedPopView$initView$4 changeBanMusicFailedPopView$initView$4, View view) throws NumberFormatException {
                String simpleName;
                long j;
                if (!TextUtils.isEmpty(changeBanMusicFailedPopView$initView$4.a.g) && !TextUtils.isEmpty(changeBanMusicFailedPopView$initView$4.a.h) && changeBanMusicFailedPopView$initView$4.a.i != null) {
                    InterfaceC744470T2c interfaceC744470T2cLJIIZILJ = C2268221DjV.LIZ().LJIIZILJ();
                    String str2 = changeBanMusicFailedPopView$initView$4.a.g;
                    if (str2 != null) {
                        j = Long.parseLong(str2);
                    } else {
                        j = 0;
                    }
                    String str3 = changeBanMusicFailedPopView$initView$4.a.h;
                    Intrinsics.checkNotNull(str3);
                    EditMusicStruct editMusicStruct = changeBanMusicFailedPopView$initView$4.a.i;
                    Intrinsics.checkNotNull(editMusicStruct);
                    ChangeBanMusicFailedPopView changeBanMusicFailedPopView = changeBanMusicFailedPopView$initView$4.a;
                    interfaceC744470T2cLJIIZILJ.LJJIJLIJ(j, str3, editMusicStruct, changeBanMusicFailedPopView.j, changeBanMusicFailedPopView.k, new ALambdaS902S0100000_18(changeBanMusicFailedPopView, 187), new ALambdaS902S0100000_18(changeBanMusicFailedPopView$initView$4.a, 188));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(changeBanMusicFailedPopView$initView$4.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ChangeBanMusicFailedPopView$initView$4", "com_ss_android_ugc_aweme_shortvideo_ui_ChangeBanMusicFailedPopView$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        PullUpLayout pullUpLayout3 = this.e;
        Intrinsics.checkNotNull(pullUpLayout3);
        pullUpLayout3.setInternalTouchEventListener(new InterfaceC763780Tqv() { // from class: X.0Tqt
            @Override // X.InterfaceC763780Tqv
            public final void onTouchEvent(MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        ChangeBanMusicFailedPopView changeBanMusicFailedPopView = this.LIZ;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ChangeBanMusicFailedPopView changeBanMusicFailedPopView2 = this.LIZ;
                        changeBanMusicFailedPopView.l = jCurrentTimeMillis + changeBanMusicFailedPopView2.f12559m;
                        ((RunnableC763770Tqu) changeBanMusicFailedPopView2.n.getValue()).a = false;
                        ChangeBanMusicFailedPopView changeBanMusicFailedPopView3 = this.LIZ;
                        PullUpLayout pullUpLayout4 = changeBanMusicFailedPopView3.e;
                        if (pullUpLayout4 != null) {
                            TimonTransmit.android_view_View_postDelayed(pullUpLayout4, (RunnableC763770Tqu) changeBanMusicFailedPopView3.n.getValue(), this.LIZ.f12559m);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ((RunnableC763770Tqu) this.LIZ.n.getValue()).a = true;
            }
        });
        setBackgroundDrawable(new ColorDrawable(0));
        setContentView(viewInflate);
        setWidth(UIUtils.getScreenWidth(C765500Tth.LIZIZ()));
        setHeight(-2);
        setAnimationStyle(R.style.__res_0x7f120ae3);
    }
}
