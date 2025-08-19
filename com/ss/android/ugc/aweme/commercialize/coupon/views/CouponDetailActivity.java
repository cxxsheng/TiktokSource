package com.ss.android.ugc.aweme.commercialize.coupon.views;

import X.C0G8J;
import X.C0XNL;
import X.C1002310c54;
import X.C1008460cEz;
import X.C10787043q;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1347250l3Q;
import X.C160O;
import X.C160P;
import X.C160T;
import X.C160U;
import X.C20702115su;
import X.C20702415sx;
import X.C207643167a;
import X.C2258008mF;
import X.InterfaceC20702215sv;
import X.InterfaceC20702615sz;
import Y.ACListenerS79S0100000_42;
import Y.ACallableS0S1001000_9;
import Y.ACallableS7S1000000_19;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.facebook.drawee.generic.RoundingParams;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfoResponse;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponMessage;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponPayType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.poi.nearby.ui.PoiCouponScopeActivity;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiRateDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public class CouponDetailActivity extends AmeSSActivity implements InterfaceC20702615sz, InterfaceC20702215sv, View.OnClickListener {
    public static final /* synthetic */ int M = 0;
    public DmtTextView A;
    public C20702415sx B;
    public C20702115su C;
    public CouponInfo D;
    public int E;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9137J;
    public boolean L;
    public DmtStatusView a;
    public RemoteImageView b;
    public ImageView c;
    public AvatarImageView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f9138m;
    public View n;
    public RemoteImageView o;
    public RemoteImageView p;
    public DmtTextView q;
    public DmtTextView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f9139t;
    public LinearLayout u;
    public DmtTextView v;
    public ViewGroup w;
    public View x;
    public View y;
    public View z;
    public String F = "";
    public String G = "";
    public String H = "";
    public String K = "";

    @Override // X.InterfaceC20702215sv
    public final void LJLLL() {
    }

    @Override // X.InterfaceC20702615sz
    public final void k1() {
        if (!isViewValid()) {
            return;
        }
        this.a.showError();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        if (this.L) {
            C160T c160t = C160U.LIZ;
            if (c160t != null) {
                c160t.LIZ();
            }
            C160U.LIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C160T c160t;
        ILivePlayerView iLivePlayerView;
        super.onPause();
        if (this.L && (c160t = C160U.LIZ) != null && c160t.LJIIIZ != null && (iLivePlayerView = c160t.LJFF) != null) {
            iLivePlayerView.stop(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060049);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public final void a4() {
        if (this.E != 0 && !TextUtils.isEmpty(this.F)) {
            C20702415sx c20702415sx = this.B;
            int i = this.E;
            String str = this.F;
            C0G8J c0g8j = (C0G8J) c20702415sx.a;
            c0g8j.getClass();
            C1008460cEz.LIZIZ().LIZ(c0g8j.a, new ACallableS0S1001000_9(i, str, 1), 0);
            return;
        }
        if (isViewValid()) {
            this.a.showError();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (this.f9137J && this.I != -1) {
            Intent intent = new Intent();
            intent.putExtra("coupon_list_position", this.I);
            intent.putExtra("coupon_info", (Serializable) this.D);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        C160T c160t;
        ILivePlayerView iLivePlayerView;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.L && (c160t = C160U.LIZ) != null && c160t.LJIIIZ != null && (iLivePlayerView = c160t.LJFF) != null) {
            iLivePlayerView.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.cou.vie3.cou9", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.cou.vie3.cou9", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void c4() {
        HashMap map = new HashMap();
        map.put("enter_from", "coupon_detail");
        map.put("previous_page", this.H);
        map.put("coupon_code", this.D.getCodeId());
        map.put("poi_id", this.D.validPoiId);
        CouponInfo couponInfo = this.D;
        String str = couponInfo.validPoiId;
        String str2 = couponInfo.validPoiName;
        String codeId = couponInfo.getCodeId();
        Integer numValueOf = Integer.valueOf(this.D.objectType);
        String strValueOf = String.valueOf(this.D.getCouponId());
        C1347250l3Q c1347250l3Q = new C1347250l3Q();
        c1347250l3Q.LIZ = str;
        c1347250l3Q.LIZIZ = str2;
        c1347250l3Q.LIZJ = "";
        c1347250l3Q.LIZLLL = "";
        c1347250l3Q.LJFF = codeId;
        c1347250l3Q.LJ = numValueOf;
        c1347250l3Q.LJI = "";
        c1347250l3Q.LJII = strValueOf;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PoiRateDialog(this, c1347250l3Q, map));
    }

    @Override // X.InterfaceC20702215sv
    public final void d2(User user) {
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).startChat(this, user);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            X3(this, view);
        }
    }

    public static String Y3(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (char c : str.toCharArray()) {
            if (i % 4 == 0) {
                sb.append(" ");
            }
            sb.append(c);
            i++;
        }
        return sb.toString();
    }

    public final void Z3(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "coupon_detail");
        eventMapBuilderNewBuilder.appendParam("previous_page", "coupon_detail");
        eventMapBuilderNewBuilder.appendParam("destination", str);
        eventMapBuilderNewBuilder.appendParam("source_type", C160P.LIZ(this.D));
        C1002310c54.LIZJ("click_coupon_link", eventMapBuilderNewBuilder.builder());
    }

    @Subscribe
    public void onEvent(ReceivedMsgEvent receivedMsgEvent) {
        Object obj = receivedMsgEvent.LIZJ;
        if (obj != null && (obj instanceof CouponMessage)) {
            CouponMessage couponMessage = (CouponMessage) obj;
            if (couponMessage.msgType == 1 && TextUtils.equals(this.D.getCodeId(), couponMessage.codeId)) {
                this.f9137J = true;
                this.D.setStatus(CouponCodeStatus.StatusRedeemed.value);
                a4();
            }
        }
    }

    public void com_ss_android_ugc_aweme_commercialize_coupon_views_CouponDetailActivity__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id.bjt) {
            finish();
            return;
        }
        CouponInfo couponInfo = this.D;
        if (couponInfo == null) {
            return;
        }
        String strValueOf = String.valueOf(couponInfo.getUserId());
        if (id == R.id.l_z_res_0x7f0a532b) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "coupon");
            smartRouteBuildRoute.withParam("uid", strValueOf);
            smartRouteBuildRoute.withParam("sec_user_id", this.D.getSecUid());
            smartRouteBuildRoute.open();
            Z3("others_homepage");
            return;
        }
        if (id == R.id.l_x_res_0x7f0a5329) {
            C0G8J c0g8j = (C0G8J) this.C.a;
            c0g8j.getClass();
            C1008460cEz.LIZIZ().LIZ(c0g8j.a, new ACallableS7S1000000_19(strValueOf, 3), 0);
            Z3("message");
            return;
        }
        if (id == R.id.l_y_res_0x7f0a532a) {
            Z3("coupon_desc");
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).openAdWebUrl(this, this.D.getDetailUrl(), "", true, null);
            return;
        }
        if (id == R.id.l_0_res_0x7f0a532c) {
            if (CollectionUtils.isEmpty(this.D.getPoiList())) {
                return;
            }
            Z3("coupon_restaurant");
            if (this.D.getPoiList().size() == 1) {
                String str = this.D.getPoiList().get(0);
                C207643167a c207643167a = new C207643167a();
                c207643167a.LJII = str;
                c207643167a.LJJIIJZLJL = "click_coupon_restaurant";
                c207643167a.LJIILIIL = "coupon_detail";
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(this, "//poi/detail");
                smartRouteBuildRoute2.withParam("poi_bundle", c207643167a.LJI());
                smartRouteBuildRoute2.open();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("poi_coupon_id", this.E);
            bundle.putString("poi_coupon_code_id", this.F);
            Intent intent = new Intent(this, (Class<?>) PoiCouponScopeActivity.class);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            return;
        }
        if (id == R.id.e_h_res_0x7f0a269e) {
            String usePageLink = this.D.getUsePageLink();
            if (usePageLink != null && BdpApiUtils.isMicroAppSchema(usePageLink)) {
                Z3("use_now_microapp");
                MiniAppServiceProxy.inst().getService().openMiniApp(this, usePageLink, (ExtraParams) null);
                return;
            } else {
                Z3("use_now_h5");
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).openAdWebUrl(this, this.D.getUsePageLink(), getString(R.string.__res_0x7f111fa0), true, null);
                return;
            }
        }
        if (id == R.id.l_1_res_0x7f0a532d) {
            Z3("store_h5");
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).openAdWebUrl(this, this.D.getStorePageLink(), "", true, null);
            return;
        }
        if (id == R.id.e_2_res_0x7f0a268b) {
            c4();
            return;
        }
        if (id != R.id.e_t_res_0x7f0a2682) {
            return;
        }
        DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f111f8c), 0).show();
        try {
            TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) getSystemService("clipboard"), TokenCert.with("bpea-poi_coupond_detail_activity_clipborad"), ClipData.newPlainText("coupon_number_copy", this.g.getText().toString().replace(" ", "")));
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.vie3.cou9", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponDetailActivity__onClick$___twin___", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            CrashlyticsWrapper.logException(e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.cou.vie3.cou9", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponDetailActivity__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC20702615sz
    public final void LLLZIL(CouponInfoResponse couponInfoResponse) throws Resources.NotFoundException {
        CouponPayType couponPayType;
        String string;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        if (!isViewValid()) {
            return;
        }
        this.a.reset(true);
        CouponInfo couponInfoLJJLIIIJLJLI = couponInfoResponse.LJJLIIIJLJLI();
        this.D = couponInfoLJJLIIIJLJLI;
        if (couponInfoLJJLIIIJLJLI == null) {
            this.a.showError();
        } else {
            FrescoHelper.LJIIJJI(couponInfoLJJLIIIJLJLI.getHeadImageUrl(), this.b);
            FrescoHelper.LJIIJJI(couponInfoLJJLIIIJLJLI.getLogoImageUrl(), this.d);
            if (couponInfoLJJLIIIJLJLI.isDefaultHeadImage()) {
                this.c.setVisibility(8);
            } else {
                this.c.setVisibility(0);
            }
            this.f.setText(couponInfoLJJLIIIJLJLI.getTitle());
            this.e.setText(couponInfoLJJLIIIJLJLI.getMerchantName());
            this.i.setText(couponInfoLJJLIIIJLJLI.getValidText());
            DmtTextView dmtTextView = this.v;
            int payType = couponInfoLJJLIIIJLJLI.getPayType();
            CouponPayType.Companion.getClass();
            CouponPayType[] couponPayTypeArrValues = CouponPayType.values();
            int length = couponPayTypeArrValues.length;
            int i5 = 0;
            while (true) {
                if (i5 < length) {
                    couponPayType = couponPayTypeArrValues[i5];
                    if (couponPayType.getValue() == payType) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    couponPayType = CouponPayType.FREE_COUPON;
                    break;
                }
            }
            int i6 = C160O.LIZIZ[couponPayType.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    string = "";
                } else {
                    string = getResources().getString(R.string.__res_0x7f111f8f);
                }
            } else {
                string = getResources().getString(R.string.__res_0x7f111f7f);
            }
            dmtTextView.setText(string);
            View view = this.l;
            if (TextUtils.isEmpty(couponInfoLJJLIIIJLJLI.getStorePageLink())) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
            if (couponInfoLJJLIIIJLJLI.canCouponRate()) {
                this.q.setVisibility(0);
            } else {
                this.q.setVisibility(8);
            }
            if (couponInfoLJJLIIIJLJLI.getCouponType() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.p.setVisibility(8);
                this.o.setVisibility(8);
                if (couponInfoLJJLIIIJLJLI.getStatus() == CouponCodeStatus.StatusRedeemed.value) {
                    this.r.setVisibility(8);
                } else {
                    this.r.setVisibility(0);
                }
                this.s.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f9139t.getLayoutParams();
                layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.__res_0x7f07032c);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f9139t, layoutParams);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.u.getLayoutParams();
                layoutParams2.topMargin = UnitUtils.dp2px(16.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams2);
            } else {
                if (couponInfoLJJLIIIJLJLI.getCodabarImageUrl() != null) {
                    this.p.setVisibility(0);
                    FrescoHelper.bindImage(this.p, couponInfoLJJLIIIJLJLI.getCodabarImageUrl());
                }
                if (couponInfoLJJLIIIJLJLI.getQrCodeUrl() != null) {
                    this.o.setVisibility(0);
                    if (this.p.getVisibility() == 8) {
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.o.getLayoutParams();
                        layoutParams3.width = UnitUtils.dp2px(220.0d);
                        layoutParams3.height = UnitUtils.dp2px(220.0d);
                        layoutParams3.topMargin = UnitUtils.dp2px(16.0d);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, layoutParams3);
                    }
                    FrescoHelper.LJIIJJI(couponInfoLJJLIIIJLJLI.getQrCodeUrl(), this.o);
                }
            }
            if (couponInfoLJJLIIIJLJLI.getCouponSource() == 0) {
                this.j.setVisibility(0);
                View view2 = this.k;
                if (CollectionUtils.isEmpty(couponInfoLJJLIIIJLJLI.getPoiList())) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                view2.setVisibility(i4);
                this.f9138m.setVisibility(0);
                this.n.setVisibility(0);
                this.g.setText(Y3(couponInfoLJJLIIIJLJLI.getCode()));
            } else if (couponInfoLJJLIIIJLJLI.getCouponSource() == 1 && couponInfoLJJLIIIJLJLI.getCouponType() == 0) {
                this.j.setVisibility(8);
                this.k.setVisibility(8);
                this.f9138m.setVisibility(8);
                View view3 = this.n;
                if (TextUtils.isEmpty(couponInfoLJJLIIIJLJLI.getDetailUrl())) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                view3.setVisibility(i3);
                this.g.setText(Y3(couponInfoLJJLIIIJLJLI.getCode()));
            } else if (couponInfoLJJLIIIJLJLI.getCouponSource() == 1 && couponInfoLJJLIIIJLJLI.getCouponType() == 1) {
                this.j.setVisibility(8);
                this.k.setVisibility(8);
                this.f9138m.setVisibility(8);
                View view4 = this.n;
                if (TextUtils.isEmpty(couponInfoLJJLIIIJLJLI.getDetailUrl())) {
                    i2 = 8;
                } else {
                    i2 = 0;
                }
                view4.setVisibility(i2);
                this.g.setText(Y3(couponInfoLJJLIIIJLJLI.getCode()));
            }
            int redeemCount = couponInfoLJJLIIIJLJLI.getRedeemCount();
            int leftCount = couponInfoLJJLIIIJLJLI.getLeftCount();
            if (redeemCount > 1) {
                this.z.setVisibility(0);
                DmtTextView dmtTextView2 = this.A;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(leftCount);
                sb.append("/");
                sb.append(redeemCount);
                dmtTextView2.setText(StringBuilderCache.release(sb));
            } else {
                this.z.setVisibility(8);
            }
            if (this.D.getStatus() == CouponCodeStatus.StatusValid.value) {
                this.h.setVisibility(8);
                if (this.o.getVisibility() == 0) {
                    this.o.setImageAlpha(255);
                }
                if (this.p.getVisibility() == 0) {
                    this.p.setImageAlpha(255);
                }
            } else {
                this.h.setText(C160P.LIZIZ(this.D.getStatus(), this, false));
                this.h.setVisibility(0);
                this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060192));
                if (this.p.getVisibility() == 0) {
                    this.p.setImageAlpha(87);
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.p.getLayoutParams();
                    layoutParams4.topMargin = UnitUtils.dp2px(12.0d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, layoutParams4);
                }
                if (this.o.getVisibility() == 0) {
                    this.o.setImageAlpha(87);
                    if (this.p.getVisibility() == 8) {
                        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.o.getLayoutParams();
                        layoutParams5.topMargin = UnitUtils.dp2px(8.0d);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, layoutParams5);
                    }
                }
                if (this.D.getCouponType() == 1) {
                    this.r.setClickable(false);
                    this.r.setBackgroundResource(R.drawable.__res_0x7f0816bd);
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) this.f9139t.getLayoutParams();
                    layoutParams6.topMargin = UnitUtils.dp2px(4.0d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f9139t, layoutParams6);
                }
            }
            if (TextUtils.equals(this.K, ProfileManager.VERSION)) {
                c4();
            }
        }
        if (!TextUtils.isEmpty(this.G) && this.D != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.G);
            eventMapBuilderNewBuilder.appendParam("previous_page", this.G);
            eventMapBuilderNewBuilder.appendParam("coupon_id", this.D.getCouponId());
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_message");
            eventMapBuilderNewBuilder.appendParam("coupon_type", C160P.LIZIZ(this.D.getStatus(), this, true));
            eventMapBuilderNewBuilder.appendParam("source_type", C160P.LIZ(this.D));
            C1002310c54.LIZJ("click_coupon", eventMapBuilderNewBuilder.builder());
        }
    }

    /* JADX WARN: Type inference failed for: r0v102, types: [X.15t0] */
    /* JADX WARN: Type inference failed for: r0v103, types: [X.15sw] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2864);
        this.a = (DmtStatusView) findViewById(R.id.uje);
        this.b = (RemoteImageView) findViewById(R.id.kka);
        this.c = (ImageView) findViewById(R.id.kkb);
        this.d = (AvatarImageView) findViewById(R.id.avatar_iv);
        this.e = (TextView) findViewById(R.id.qr7);
        this.f = (TextView) findViewById(R.id.vz6);
        this.g = (TextView) findViewById(R.id.e_w_res_0x7f0a2685);
        findViewById(R.id.e_v_res_0x7f0a2684);
        this.h = (TextView) findViewById(R.id.e___res_0x7f0a2694);
        this.i = (TextView) findViewById(R.id._3_v_res_0x7f0ac453);
        this.j = findViewById(R.id.l_z_res_0x7f0a532b);
        this.k = findViewById(R.id.l_0_res_0x7f0a532c);
        this.l = findViewById(R.id.l_1_res_0x7f0a532d);
        this.f9138m = findViewById(R.id.l_x_res_0x7f0a5329);
        this.n = findViewById(R.id.l_y_res_0x7f0a532a);
        this.o = (RemoteImageView) findViewById(R.id.u_t);
        this.p = (RemoteImageView) findViewById(R.id.b_i_res_0x7f0a1329);
        this.q = (DmtTextView) findViewById(R.id.e_2_res_0x7f0a268b);
        this.r = (DmtTextView) findViewById(R.id.e_h_res_0x7f0a269e);
        this.s = findViewById(R.id.e_3);
        this.f9139t = findViewById(R.id.e_u_res_0x7f0a2683);
        this.u = (LinearLayout) findViewById(R.id.e_p_res_0x7f0a267e);
        this.v = (DmtTextView) findViewById(R.id._2ot_res_0x7f0aba61);
        this.w = (ViewGroup) findViewById(R.id.ssc);
        this.x = findViewById(R.id.drag_layout);
        this.y = findViewById(R.id.i_5_res_0x7f0a3fa9);
        this.z = findViewById(R.id.mdw);
        this.A = (DmtTextView) findViewById(R.id._246_res_0x7f0abcf2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f9138m, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bjt), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.e_t_res_0x7f0a2682), this);
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(this, new ACListenerS79S0100000_42(this, 0));
        DmtDefaultView dmtDefaultView = new DmtDefaultView(this, null);
        dmtDefaultView.setSupportDelayVisible(true);
        dmtDefaultView.setStatus(dmtDefaultStatusLIZIZ);
        DmtStatusView dmtStatusView = this.a;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f1150e1);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        this.a.setUseScreenHeight(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a68));
        this.b.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadii(UnitUtils.dp2px(8.0d), UnitUtils.dp2px(8.0d), 0.0f, 0.0f));
        C10787043q.LIZ(this.k);
        C10787043q.LIZ(this.f9138m);
        C10787043q.LIZ(this.n);
        C10787043q.LIZ(this.j);
        this.B = new C20702415sx(new C0G8J<CouponInfoResponse>() { // from class: X.15t0
        }, this);
        this.C = new C20702115su(new C0G8J<User>() { // from class: X.15sw
        }, this);
        try {
            this.E = Integer.parseInt(getIntent().getStringExtra("coupon_id"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.vie3.cou9", "ind", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.F = getIntent().getStringExtra("code_id");
        if (!this.a.hasLoadSuccess()) {
            this.a.showLoading();
        }
        this.G = getIntent().getStringExtra("enter_from");
        this.H = getIntent().getStringExtra("previous_page");
        this.I = getIntent().getIntExtra("coupon_list_position", -1);
        this.K = getIntent().getStringExtra("auto_rate");
        this.L = getIntent().getBooleanExtra("from_live", false);
        a4();
        EventBusWrapper.register(this);
        if (this.L) {
            ViewGroup outBox = this.w;
            View dragView = this.x;
            View closeBtn = this.y;
            Intrinsics.checkNotNullParameter(outBox, "outBox");
            Intrinsics.checkNotNullParameter(dragView, "dragView");
            Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
            C160U.LIZ(this, outBox, dragView, closeBtn);
        }
        setStatusBarColor();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(CouponDetailActivity couponDetailActivity, View view) {
        String simpleName;
        couponDetailActivity.com_ss_android_ugc_aweme_commercialize_coupon_views_CouponDetailActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(couponDetailActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.vie3.cou9", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponDetailActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
