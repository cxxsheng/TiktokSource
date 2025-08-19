package com.ss.android.ugc.aweme.ad.comment;

import X.C09BC;
import X.C0G0D;
import X.C1033110csk;
import X.C1034350cuk;
import X.C1043940dAD;
import X.C1044600dBH;
import X.C1044620dBJ;
import X.C1069490dpQ;
import X.C1078460e3t;
import X.C10788043r;
import X.C1318760kJT;
import X.C193I;
import X.C19780812Kt;
import X.C197M;
import X.C197N;
import X.C197P;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.settings.ButtonTextConfig;
import com.ss.android.ugc.aweme.ad.comment.CommentAdWidget;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.ad.experiment.AdCommentBottomShowExp;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommentAdWidget extends C197N implements View.OnClickListener {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final C1044600dBH j;
    public final C197P k;
    public final C197P l;

    /* renamed from: m, reason: collision with root package name */
    public final C197P f8465m;
    public final C197P n;
    public final C197P o;
    public final C197P p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8466t;
    public final Lazy u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final Lazy y;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d44f2;
    }

    @Override // X.C197N, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C197N, X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1330370kcC
    public final void onPause() {
        super.onPause();
        LJJJ();
    }

    @Override // X.AbstractC1330370kcC
    public final void onResume() {
        super.onResume();
        LJJII();
    }

    public final DmtTextView LJJIIZ() {
        return (DmtTextView) this.n.LIZ(this, z[3]);
    }

    public final DmtTextView LJJIIZI() {
        return (DmtTextView) this.f8465m.LIZ(this, z[2]);
    }

    public final View LJJIJ() {
        return this.k.LIZ(this, z[0]);
    }

    public final DmtTextView LJJIJIIJI() {
        return (DmtTextView) this.l.LIZ(this, z[1]);
    }

    public final AvatarWithBorderView LJJIJIIJIL() {
        return (AvatarWithBorderView) this.o.LIZ(this, z[4]);
    }

    public final IAdAppDownloadService LJJIJIL() {
        return (IAdAppDownloadService) this.s.getValue();
    }

    public final void LJJIJLIJ() throws JSONException {
        LJJIIJ(LJJIJ(), this.a.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700dd), 360, false);
    }

    public final void LJJIL() throws JSONException {
        this.v = true;
        LJJIIJ(LJJIJ(), this.a.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700dd), 0, false);
        C10788043r.LIZ(LJJIIZ());
        C10788043r.LIZ(LJJIJIIJI());
        C10788043r.LIZ(LJJIIZI());
        C10788043r.LIZ(LJJIJIIJIL());
    }

    public final void LJJJ() {
        if (LJJI() && AwemeRawAdExtensions.LJII(LJIJI()) && AwemeRawAdExtensions.LIZIZ(LJIJI()) != null && this.w) {
            ITTDownloader iTTDownloaderLJIIJ = LJJIJIL().LJIIJ();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJIJI());
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            iTTDownloaderLJIIJ.unbind(awemeRawAdLIZIZ.getDownloadUrl(), hashCode());
            this.w = false;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CommentAdWidget.class, "mCommentAdLayout", "getMCommentAdLayout()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CommentAdWidget.class, "mCommentAdSourceTv", "getMCommentAdSourceTv()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CommentAdWidget.class, "mCommentAdDesTv", "getMCommentAdDesTv()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CommentAdWidget.class, "mCommentAdBtn", "getMCommentAdBtn()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CommentAdWidget.class, "mCommentAdUserAvatar", "getMCommentAdUserAvatar()Lcom/ss/android/ugc/aweme/base/ui/AvatarWithBorderView;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CommentAdWidget.class, "mCommentAdCloseBtn", "getMCommentAdCloseBtn()Landroid/widget/ImageView;", 0);
        Reflection.property1(propertyReference1Impl6);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.C197N, X.AbstractC1330370kcC
    public final void onCreate() {
        super.onCreate();
        C1318760kJT c1318760kJT = this.d;
        c1318760kJT.al1("comment_ad_struct", this, true);
        c1318760kJT.al1("comment_ad_view_state", this, true);
        AvatarWithBorderView avatarWithBorderViewLJJIJIIJIL = LJJIJIIJIL();
        avatarWithBorderViewLJJIJIIJIL.setBorderColor(R.color.__res_0x7f0624fe);
        avatarWithBorderViewLJJIJIIJIL.setBorderWidthPx((int) UIUtils.dip2Px(this.a, 0.5f));
        if (((Number) AdCommentBottomShowExp.LIZ.getValue()).longValue() >= 0) {
            EventBusWrapper.register(this);
        }
        ButtonTextConfig buttonTextConfigLIZ = C1069490dpQ.LIZ(1);
        if (buttonTextConfigLIZ != null) {
            C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, buttonTextConfigLIZ.getImageSize(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, buttonTextConfigLIZ.getImageSize(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), LJJIJIIJIL());
            C1034350cuk.LIZ(LJJIIZ(), buttonTextConfigLIZ);
        }
    }

    @Override // X.C197N
    public final void LJJ() {
        boolean zLJJII;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIJ(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIJIIJI(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIIZI(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIIZ(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIJIIJIL(), this);
        C197P c197p = this.p;
        KProperty<?>[] kPropertyArr = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c197p.LIZ(this, kPropertyArr[5]), this);
        if (this.a instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.a;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            zLJJII = commentServiceLLLL.LJJII((FragmentActivity) context);
        } else {
            zLJJII = false;
        }
        if (zLJJII) {
            LJJIJ().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.BGPrimary));
            LJJIJIIJI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextPrimary));
            LJJIIZI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060198));
            ((ImageView) this.p.LIZ(this, kPropertyArr[5])).setImageResource(R.drawable.__res_0x7f0826de);
        } else if (this.a instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
            Context context2 = this.a;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            if (commentServiceLLLL2.LJJIJIL((FragmentActivity) context2)) {
                LJJIJ().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextReverse));
                LJJIJIIJI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060095));
                LJJIIZI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060097));
                ((ImageView) this.p.LIZ(this, kPropertyArr[5])).setImageResource(R.drawable.__res_0x7f0826de);
            }
        }
        LJJIJ().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.197O
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) this.LIZ.LJJIJIIJI().getText());
                sb.append(',');
                sb.append((Object) this.LIZ.LJJIIZI().getText());
                info.setContentDescription(StringBuilderCache.release(sb));
                if (Build.VERSION.SDK_INT >= 28) {
                    info.setTooltipText(this.LIZ.a.getResources().getString(R.string.__res_0x7f110ec1));
                }
            }
        });
    }

    public final void LJJII() {
        PkgInfos pkgInfos;
        if (!LJJI() || !AwemeRawAdExtensions.LJII(LJIJI()) || C193I.LJIILIIL(AwemeRawAdExtensions.LIZIZ(LJIJI()), LJJIZ(AwemeRawAdExtensions.LIZIZ(LJIJI())))) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJIJI());
        if ((awemeRawAdLIZIZ != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null && pkgInfos.getJumpWeb()) || this.w) {
            return;
        }
        ITTDownloader iTTDownloaderLJIIJ = LJJIJIL().LJIIJ();
        Context context = this.a;
        int iHashCode = hashCode();
        C19780812Kt c19780812Kt = (C19780812Kt) this.q.getValue();
        AdDownloadModel adDownloadModelCreateDownloadModel = LJJIJIL().getDownloadDepend().createDownloadModel(this.a, AwemeRawAdExtensions.LIZIZ(LJIJI()));
        if (adDownloadModelCreateDownloadModel != null) {
            adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_comment_ad_widget");
        } else {
            adDownloadModelCreateDownloadModel = null;
        }
        iTTDownloaderLJIIJ.bind(context, iHashCode, c19780812Kt, adDownloadModelCreateDownloadModel);
        this.w = true;
    }

    @Override // X.C197N, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIII(this, view);
        } else {
            OperateMonitor.onClick(view, CommentAdWidget.class.getName());
            LJJIII(this, view);
        }
    }

    public final JSONObject LJJIIJZLJL(boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (StringUtilsKt.isNonNullOrEmpty(this.j.LIZIZ)) {
            jSONObject2.put("tab_name", this.j.LIZIZ);
        }
        if (z2) {
            C1078460e3t.LIZ(jSONObject2, LJIJI());
            C1078460e3t.LIZIZ(jSONObject2, LJIJI());
        }
        jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        return jSONObject;
    }

    public final boolean LJJIZ(AwemeRawAd awemeRawAd) {
        Boolean boolValueOf;
        if (awemeRawAd == null || awemeRawAd.getPkgInfos() == null) {
            return false;
        }
        PkgInfos pkgInfos = awemeRawAd.getPkgInfos();
        if (pkgInfos != null) {
            boolValueOf = Boolean.valueOf(pkgInfos.getJumpWeb());
        } else {
            boolValueOf = null;
        }
        if (!C0G0D.LIZLLL(boolValueOf)) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD comment) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (comment.LIZ == 1) {
            Lazy lazy = AdCommentBottomShowExp.LIZ;
            if (((Number) lazy.getValue()).longValue() >= 0 && LJJI() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJIJI())) != null && awemeRawAdLIZIZ.isCommentAreaSwitch()) {
                long jLongValue = ((Number) lazy.getValue()).longValue();
                if (jLongValue == 0) {
                    LJJIIJ(LJJIJ(), 0, 360, true);
                    return;
                } else {
                    ((Handler) this.y.getValue()).postDelayed(new Runnable() { // from class: X.197W
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            CommentAdWidget commentAdWidget = this.a;
                            commentAdWidget.LJJIIJ(commentAdWidget.LJJIJ(), 0, 360, true);
                        }
                    }, jLongValue);
                    return;
                }
            }
            return;
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.y.getValue(), null);
    }

    public CommentAdWidget(C1044600dBH commentWidgetParams) {
        Intrinsics.checkNotNullParameter(commentWidgetParams, "commentWidgetParams");
        this.j = commentWidgetParams;
        this.k = new C197P(R.id.d_b_res_0x7f0a1fd5);
        this.l = new C197P(R.id.d_a_res_0x7f0a1fd4);
        this.f8465m = new C197P(R.id.d9__res_0x7f0a1fd3);
        this.n = new C197P(R.id.d9__res_0x7f0a1fd0);
        this.o = new C197P(R.id.d_c_res_0x7f0a1fd6);
        this.p = new C197P(R.id.d9_);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 449));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS337S0000000_39.get$arr$(332));
        this.f8466t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 448));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 447));
        this.v = true;
        this.y = LazyKt__LazyJVMKt.lazy((CommentAdWidget$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ad.comment.CommentAdWidget$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CommentAdWidget$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014a  */
    @Override // X.C197N
    /* renamed from: LJJIFFI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(X.C09BC r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.comment.CommentAdWidget.onChanged(X.09BC):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(int r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.comment.CommentAdWidget.LJJIJL(int, android.view.View):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIII(com.ss.android.ugc.aweme.ad.comment.CommentAdWidget r13, android.view.View r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.comment.CommentAdWidget.LJJIII(com.ss.android.ugc.aweme.ad.comment.CommentAdWidget, android.view.View):void");
    }

    public final void LJJIIJ(View view, int i, int i2, boolean z2) throws JSONException {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z3;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int i3 = marginLayoutParams.bottomMargin;
            if (i3 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (!z3) {
                    JSONObject jSONObjectLJJIIJZLJL = LJJIIJZLJL(false);
                    if (LJJI()) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJIJI());
                    }
                    C1033110csk c1033110csk = new C1033110csk();
                    c1033110csk.LIZ = awemeRawAdLIZIZ;
                    c1033110csk.LIZLLL = jSONObjectLJJIIJZLJL;
                    C197M.LJIIJJI(awemeRawAdLIZIZ, "comment_end_show", c1033110csk.LIZ());
                    C10788043r.LIZIZ(i3, i, i2, view).start();
                    return;
                }
                return;
            }
            if (!z3) {
                return;
            }
            C10788043r.LIZIZ(i3, i, i2, view).start();
        }
    }
}
