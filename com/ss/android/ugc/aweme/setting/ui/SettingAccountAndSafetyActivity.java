package com.ss.android.ugc.aweme.setting.ui;

import X.C01Z8;
import X.C08C4;
import X.C0VMG;
import X.C0W3D;
import X.C0X1W;
import X.C0XE4;
import X.C0XNL;
import X.C10W6;
import X.C1254810ieK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1271920j5v;
import X.C143000Zt;
import X.C1440650nU4;
import X.C19270310Kk;
import X.C20701015sj;
import X.C2227308hI;
import X.C2249061Cth;
import X.C2251331CxM;
import X.C796520V6h;
import X.C800490VLo;
import X.C803820VYj;
import X.C807370Vf2;
import X.C807380Vf3;
import X.C807540VfJ;
import X.C808820VhN;
import X.C808830VhO;
import X.C808880VhT;
import X.C808940VhZ;
import X.C808960Vhb;
import X.C808970Vhc;
import X.C808980Vhd;
import X.C8286035l;
import X.C8398039t;
import X.HandlerC276560Alv;
import X.InterfaceC1992507kW;
import X.InterfaceC370550EXy;
import X.InterfaceC796550V6k;
import X.InterfaceC799920VJj;
import Y.ADListenerS707S0100000_19;
import Y.AObjectS100S1100000_19;
import Y.AObjectS26S1000000_19;
import Y.AObjectS310S0100000_19;
import Y.ARunnableS156S0200000_19;
import Y.ARunnableS355S0100000_19;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.credential.AccountRedDotServiceImpl;
import com.ss.android.ugc.aweme.account.experiment.AccountRemoveAccountUseSaaSExperiment;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.account.service.IAccountRedDotService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.ss.android.ugc.aweme.commerce.CooperationCodeInfo;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.metrics.ChangePasswordEvent;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.metrics.SetPasswordEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.EnableVcdAuthOnSetting;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ab.AccountSafetyCenterUrlExp;
import com.ss.android.ugc.aweme.setting.ab.AccountVirtualReportSettings;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.vcd.Vcd;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes13.dex */
public class SettingAccountAndSafetyActivity extends C0XE4 implements View.OnClickListener, C08C4, InterfaceC796550V6k, WeakHandler.IHandler {
    public static final long V = TimeUnit.SECONDS.toMillis(10);
    public static final /* synthetic */ int W = 0;
    public boolean B;
    public boolean C;
    public String F;
    public boolean G;
    public String I;
    public User K;
    public IAccountService L;
    public IAccountRedDotService M;
    public IAccountUserService N;
    public WeakHandler P;
    public HandlerC276560Alv Q;
    public LoginAuthLoadingDialog R;
    public final C808980Vhd S;
    public final C808980Vhd T;
    public final List<C808980Vhd> U;
    public ScrollView a;
    public LinearLayout b;
    public TextView c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public CommonItemView i;
    public CommonItemView j;
    public CommonItemView k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f12302m;
    public CommonItemView n;
    public CommonItemView o;
    public CommonItemView p;
    public CommonItemView q;
    public CommonItemView r;
    public CommonItemView s;

    /* renamed from: t, reason: collision with root package name */
    public CommonItemView f12303t;
    public ConstraintLayout u;
    public View v;
    public boolean w;
    public String x;
    public boolean y;
    public boolean z;
    public final boolean A = true;
    public boolean D = false;
    public boolean E = false;
    public int H = -1;

    /* renamed from: J, reason: collision with root package name */
    public int f12300J = 0;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12301O = true;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d327c;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public final boolean B4() {
        if (this.A) {
            C808820VhN.LIZ.getClass();
            if (C808820VhN.LJIIIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        LoginAuthLoadingDialog loginAuthLoadingDialog = this.R;
        if (loginAuthLoadingDialog != null && loginAuthLoadingDialog.isShowing()) {
            C0X1W.LIZ(this.R);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        q4();
        this.E = false;
        F4();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final void d4() {
        String uniqueId;
        User user = this.K;
        if (user != null && this.e != null) {
            if (TextUtils.isEmpty(user.getUniqueId())) {
                uniqueId = this.K.getShortId();
            } else {
                uniqueId = this.K.getUniqueId();
            }
            this.e.setRightText(uniqueId);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.set21", "com_ss_android_ugc_aweme_setting_ui_SettingAccountAndSafetyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.set21", "com_ss_android_ugc_aweme_setting_ui_SettingAccountAndSafetyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public SettingAccountAndSafetyActivity() {
        List<C808980Vhd> listAsList;
        C808980Vhd c808980Vhd = new C808980Vhd();
        this.S = c808980Vhd;
        C808980Vhd c808980Vhd2 = new C808980Vhd();
        this.T = c808980Vhd2;
        if (AccountProxyService.userService().isLarkEnterpriseEmployee()) {
            listAsList = Arrays.asList(new C808980Vhd[0]);
        } else if (AccountProxyService.userService().isBusinessAccount()) {
            listAsList = Arrays.asList(c808980Vhd, c808980Vhd2);
        } else {
            listAsList = Arrays.asList(c808980Vhd);
        }
        this.U = listAsList;
    }

    public final void F4() {
        if (!this.E && this.C && this.B && this.D) {
            this.E = true;
            C808820VhN c808820VhN = C808820VhN.LIZ;
            HashMap<String, String> map = c4();
            c808820VhN.getClass();
            Intrinsics.checkNotNullParameter(map, "map");
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("params_for_special", "uc_login");
            eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("account_security_page_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.AccountAndSafetyUtils", "com.ss.android.ugc.aweme.setting.utils.AccountAndSafetyUtils", "mobAccountSecurityPageShow", "(Ljava/util/Map;)V", "0");
        }
    }

    public final void h4() {
        int iLIZIZ = AccountProxyService.userService().getOperatorUserInfo().LIZIZ();
        boolean z = false;
        this.C = false;
        if (AccountProxyService.userService().isBusinessAccount() && !AccountProxyService.userService().getOperatorUserInfo().LJ().isEmpty() && iLIZIZ >= 0) {
            if (iLIZIZ == 1) {
                z = true;
            }
            o4(z);
            this.C = true;
            return;
        }
        if (!AccountProxyService.userService().isLarkEnterpriseEmployee()) {
            AccountProxyService.userService().getSetPasswordStatus(this);
        }
        if (AccountProxyService.userService().isLarkEnterpriseEmployee() && this.A) {
            this.C = true;
            X3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0VhY] */
    public final void q4() {
        CommonItemView commonItemView;
        User user = this.K;
        if (user != null && (commonItemView = this.d) != null) {
            commonItemView.setRightText(user.getNickname());
        }
        d4();
        j4(this.K);
        this.N.queryUser(this.P, "SettingAccountAndSafetyActivity_onResume");
        this.N.queryVerifyStatus(this, !this.f12301O);
        this.B = false;
        this.f12301O = false;
        if (this.A) {
            this.D = false;
            if (this.s != null) {
                C808820VhN.LIZ.getClass();
                if (C808820VhN.LJIIIIZZ()) {
                    this.s.setVisibility(0);
                } else {
                    this.s.setVisibility(8);
                }
            }
            C808820VhN.LIZ.getClass();
            if (C808820VhN.LJIIIZ()) {
                this.M.LIZ(new InterfaceC370550EXy() { // from class: X.0VhY
                    @Override // X.InterfaceC370550EXy
                    public final void onLoadFail() {
                        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = this.LIZ;
                        settingAccountAndSafetyActivity.D = true;
                        settingAccountAndSafetyActivity.X3();
                        settingAccountAndSafetyActivity.F4();
                    }

                    @Override // X.InterfaceC370550EXy
                    public final void onLoadSuccess() {
                        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = this.LIZ;
                        settingAccountAndSafetyActivity.D = true;
                        settingAccountAndSafetyActivity.X3();
                        settingAccountAndSafetyActivity.F4();
                    }
                });
                return;
            }
            this.D = true;
            X3();
            F4();
        }
    }

    public final void X3() {
        String string;
        String string2;
        int i;
        CommonItemView commonItemView;
        String str;
        CommonItemView commonItemView2;
        C807540VfJ c807540VfJLIZIZ;
        if (this.A && this.C && this.B && this.D) {
            CommonItemView commonItemView3 = this.f;
            boolean z = this.w;
            boolean z2 = !z;
            if (z) {
                string = this.x;
            } else {
                string = getString(R.string.__res_0x7f1162fc);
            }
            r4(commonItemView3, z2, string);
            CommonItemView commonItemView4 = this.g;
            if (this.y) {
                string2 = this.F;
            } else {
                string2 = getString(R.string.__res_0x7f1162fc);
            }
            r4(commonItemView4, false, string2);
            CommonItemView commonItemView5 = this.k;
            if (this.G) {
                i = R.string.__res_0x7f117cd2;
            } else {
                i = R.string.__res_0x7f117d8a;
            }
            r4(commonItemView5, false, getString(i));
            CommonItemView commonItemView6 = this.l;
            int i2 = this.H;
            boolean z3 = true;
            if (i2 == 1 || i2 == 2) {
                z3 = false;
            }
            r4(commonItemView6, z3, a4(i2));
            if (this.s != null) {
                C808820VhN.LIZ.getClass();
                if (C808820VhN.LJIIIIZZ()) {
                    this.s.setVisibility(0);
                    CommonItemView itemView = this.s;
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    C807370Vf2 c807370Vf2LIZIZ = C808820VhN.LIZIZ();
                    if (c807370Vf2LIZIZ != null && (c807540VfJLIZIZ = c807370Vf2LIZIZ.LIZIZ()) != null) {
                        C808820VhN.LJII(itemView, c807540VfJLIZIZ);
                    }
                } else {
                    this.s.setVisibility(8);
                }
            }
            if (B4()) {
                C808820VhN c808820VhN = C808820VhN.LIZ;
                LinearLayout allItemsView = this.b;
                c808820VhN.getClass();
                Intrinsics.checkNotNullParameter(allItemsView, "allItemsView");
                C808830VhO.LIZ.getClass();
                List listLIZJ = C808830VhO.LIZJ();
                if (listLIZJ != null) {
                    Iterator it = ((ArrayList) listLIZJ).iterator();
                    while (it.hasNext()) {
                        View viewFindViewWithTag = allItemsView.findViewWithTag(it.next());
                        if ((viewFindViewWithTag instanceof CommonItemView) && (commonItemView2 = (CommonItemView) viewFindViewWithTag) != null) {
                            commonItemView2.LJFF();
                        }
                    }
                }
                C808820VhN c808820VhN2 = C808820VhN.LIZ;
                LinearLayout viewGroup = this.b;
                c808820VhN2.getClass();
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                List listLIZJ2 = C808820VhN.LIZJ();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZJ2) {
                    C808830VhO.LIZ.getClass();
                    if (C808830VhO.LIZ((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    View viewFindViewWithTag2 = viewGroup.findViewWithTag(str2);
                    if ((viewFindViewWithTag2 instanceof CommonItemView) && (commonItemView = (CommonItemView) viewFindViewWithTag2) != null) {
                        IAccountRedDotService.LIZ.getClass();
                        IAccountRedDotService iAccountRedDotServiceLIZ = C808880VhT.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append("_red_dot");
                        if (iAccountRedDotServiceLIZ.LIZLLL(StringBuilderCache.release(sb))) {
                            commonItemView.setVisibility(0);
                            C808820VhN.LIZ.getClass();
                            Object tag = commonItemView.getTag();
                            if (tag instanceof String) {
                                str = (String) tag;
                            } else {
                                str = null;
                            }
                            C807540VfJ c807540VfJLIZ = C808820VhN.LIZ(str);
                            if (c807540VfJLIZ != null) {
                                C808820VhN.LJII(commonItemView, c807540VfJLIZ);
                            }
                            C808880VhT.LIZ().LJFF("first_show");
                        }
                    }
                }
            }
        }
    }

    public final HashMap<String, String> c4() {
        String strValueOf;
        String str;
        String strValueOf2;
        String str2;
        String strValueOf3;
        String str3;
        String str4;
        String str5;
        String strValueOf4;
        HashMap<String, String> map = new HashMap<>();
        CommonItemView commonItemView = this.f;
        String str6 = ProfileManager.VERSION;
        if (commonItemView != null && commonItemView.getVisibility() == 0) {
            if (!this.w) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            map.put("mobile_status", str5);
            CommonItemView commonItemView2 = this.f;
            if (!commonItemView2.r) {
                strValueOf4 = "0";
            } else {
                C808820VhN.LIZ.getClass();
                strValueOf4 = String.valueOf(C808820VhN.LIZLLL(commonItemView2));
            }
            map.put("mobile_guide_status", strValueOf4);
        }
        CommonItemView commonItemView3 = this.g;
        if (commonItemView3 != null) {
            if (commonItemView3.getVisibility() != 0) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            map.put("is_support_mobile_bind", str3);
            if (this.g.getVisibility() == 0) {
                if (!this.y) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                map.put("assist_mobile_status", str4);
            }
        }
        CommonItemView commonItemView4 = this.k;
        if (commonItemView4 != null && commonItemView4.getVisibility() == 0) {
            if (!this.G) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            map.put("password_status", str2);
            CommonItemView commonItemView5 = this.k;
            if (!commonItemView5.r) {
                strValueOf3 = "0";
            } else {
                C808820VhN.LIZ.getClass();
                strValueOf3 = String.valueOf(C808820VhN.LIZLLL(commonItemView5));
            }
            map.put("password_guide_status", strValueOf3);
        }
        CommonItemView commonItemView6 = this.l;
        if (commonItemView6 != null && commonItemView6.getVisibility() == 0) {
            if (!this.z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("auth_status", str);
            CommonItemView commonItemView7 = this.l;
            if (!commonItemView7.r) {
                strValueOf2 = "0";
            } else {
                C808820VhN.LIZ.getClass();
                strValueOf2 = String.valueOf(C808820VhN.LIZLLL(commonItemView7));
            }
            map.put("auth_guide_status", strValueOf2);
        }
        CommonItemView commonItemView8 = this.s;
        if (commonItemView8 != null && commonItemView8.getVisibility() == 0) {
            CommonItemView commonItemView9 = this.s;
            if (!commonItemView9.r) {
                strValueOf = "0";
            } else {
                C808820VhN.LIZ.getClass();
                strValueOf = String.valueOf(C808820VhN.LIZLLL(commonItemView9));
            }
            map.put("account_security_guide_status", strValueOf);
        } else {
            map.put("account_security_guide_status", GeckoXAdapter.INVALID_BUCKET_ID);
        }
        C808820VhN.LIZ.getClass();
        C807380Vf3 c807380Vf3LJ = C808820VhN.LJ();
        if (B4() && c807380Vf3LJ != null && !TextUtils.isEmpty(c807380Vf3LJ.LJ())) {
            map.put("task_id", c807380Vf3LJ.LJ());
        }
        if (!getIntent().getBooleanExtra("is_pre_red_dot", false)) {
            str6 = "0";
        }
        map.put("is_pre_red_dot", str6);
        return map;
    }

    public final void initData() {
        String uniqueId;
        CommonItemView commonItemView;
        this.c.setText(R.string.__res_0x7f117b1b);
        h4();
        User curUser = AccountProxyService.userService().getCurUser();
        this.K = curUser;
        if (curUser != null && (commonItemView = this.d) != null) {
            commonItemView.setRightText(curUser.getNickname());
        }
        d4();
        if (AccountProxyService.userService().isBusinessAccount()) {
            CommonItemView commonItemView2 = this.l;
            if (commonItemView2 != null) {
                commonItemView2.setLeftText(getString(R.string.__res_0x7f117b66));
            }
            CommonItemView commonItemView3 = this.g;
            if (commonItemView3 != null) {
                commonItemView3.setLeftText(getString(R.string.__res_0x7f117b67));
            }
            CommonItemView commonItemView4 = this.k;
            if (commonItemView4 != null) {
                commonItemView4.setLeftText(getString(R.string.__res_0x7f117b68));
            }
        }
        if (this.A && this.u != null && this.K != null) {
            this.b.setPadding(0, (int) UIUtils.dip2Px(this, 1.0f), 0, 0);
            this.u.setVisibility(0);
            final DuxAvatar duxAvatar = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.u, R.id.avatar);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.u, R.id.osw);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.u, R.id.zmx);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.u, R.id.bg_);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.u, R.id.r9);
            if (duxAvatar != null) {
                duxAvatar.setAvatarInset(0);
                duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_48);
                UrlModel urlModelLIZIZ = C0W3D.LIZIZ(this.K);
                if (urlModelLIZIZ != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZIZ));
                    lightenImageRequestBuilderLoad.LIZLLL = this;
                    lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0VhW
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCanceled() {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            duxAvatar.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            C1275970jCS.LIZ(bitmap);
                            if (bitmap == null) {
                                duxAvatar.setAvatar(R.drawable.ic_img_signin_defaultavatar);
                            } else {
                                duxAvatar.setAvatar(bitmap);
                            }
                        }
                    });
                }
            }
            if (textView != null && this.K.getNickname() != null) {
                textView.setText(this.K.getNickname());
            }
            User user = this.K;
            if (user != null && textView2 != null) {
                if (TextUtils.isEmpty(user.getUniqueId())) {
                    uniqueId = this.K.getShortId();
                } else {
                    uniqueId = this.K.getUniqueId();
                }
                textView2.setText((String) AwemePaasTargetUtilsKt.call(new AObjectS26S1000000_19(uniqueId, 2)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
            }
        }
        if (!TextUtils.isEmpty(getIntent().getStringExtra("KEY_EXTRA_REFRESH_MOBILE"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("手机号更换为：");
            sb.append(getIntent().getStringExtra("KEY_EXTRA_REFRESH_MOBILE"));
            DuxToastV2.INSTANCE.LJIIIIZZ(this, StringBuilderCache.release(sb));
            getIntent().removeExtra("KEY_EXTRA_REFRESH_MOBILE");
        }
    }

    public void exit(View view) {
        finish();
    }

    @Subscribe
    public void onBindMobileFinishEvent(C803820VYj c803820VYj) {
        Worker.postMain(new ARunnableS156S0200000_19(this, c803820VYj, 5), LivePhotoEditExperiments.DEFAULT);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj = message.obj;
        if (obj instanceof User) {
            User user = (User) obj;
            this.K = user;
            this.N.updateCurUser(user, "settings_page");
            j4(this.K);
            w4(this.K);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            Y3(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        new SettingAccountAndSafetyActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    public final Bundle Z3(CommonItemView commonItemView) {
        Bundle bundle = new Bundle();
        if (this.A && commonItemView != null && commonItemView.r) {
            bundle.putString("creds_guide_type", "red_dot");
            C808820VhN.LIZ.getClass();
            if (C808820VhN.LJ() != null && C808820VhN.LJ().LJ() != null) {
                bundle.putString("creds_guide_task_id", C808820VhN.LJ().LJ());
            } else {
                bundle.putString("creds_guide_task_id", "");
                return bundle;
            }
        }
        return bundle;
    }

    public final String a4(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return "";
                        }
                        return getString(R.string.__res_0x7f117368);
                    }
                } else {
                    return getString(R.string.__res_0x7f117369);
                }
            } else {
                return getString(R.string.__res_0x7f11736a);
            }
        }
        return getString(R.string.__res_0x7f11736d);
    }

    public final void n4(C808980Vhd c808980Vhd) {
        c808980Vhd.LIZ = false;
        Iterator<C808980Vhd> it = this.U.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ) {
                return;
            }
        }
        C0X1W.LIZ(this.R);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("error_code", (Integer) 0);
        TerminalMonitor.monitorStatusRate("monitor_enter_account_safety", 0, eventJsonBuilderNewBuilder.build());
    }

    public final void o4(boolean z) {
        String string;
        this.G = z;
        this.C = true;
        CommonItemView commonItemView = this.k;
        if (commonItemView != null) {
            if (z) {
                commonItemView.setRightText(getString(R.string.__res_0x7f117cd2));
            }
            if (!B4() && !this.A) {
                CommonItemView commonItemView2 = this.k;
                if (z) {
                    string = getString(R.string.__res_0x7f117cd2);
                } else {
                    string = getString(R.string.__res_0x7f117d8a);
                }
                commonItemView2.setRightText(string);
            } else {
                X3();
            }
        }
        F4();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (!TextUtils.isEmpty(intent.getStringExtra("KEY_EXTRA_REFRESH_MOBILE"))) {
            getIntent().putExtra("KEY_EXTRA_REFRESH_MOBILE", intent.getStringExtra("KEY_EXTRA_REFRESH_MOBILE"));
        }
        if (intent.getBooleanExtra("KEY_EXTRA_REFRESH_USER_INFO", false)) {
            initData();
        }
    }

    public final void w4(User user) {
        if (this.p == null) {
            return;
        }
        if (!EnableVcdAuthOnSetting.isEnabled()) {
            v4(this.p, 8);
            return;
        }
        v4(this.p, 0);
        if (user.getAwemeHotsoonAuth() > 0) {
            this.p.LJIILJJIL(0, getString(R.string.__res_0x7f117f84));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, null);
        } else {
            this.p.LJIILJJIL(R.drawable.__res_0x7f0873c6, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0VVi] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E4(final boolean r10) {
        /*
            r9 = this;
            if (r10 == 0) goto Lb
            java.lang.String r0 = r9.F
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L14
            return
        Lb:
            java.lang.String r0 = r9.x
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L14
            return
        L14:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = r1.isAccountAssistRegister(r0)
            r6 = 0
            r1 = 2131824990(0x7f11115e, float:1.9282823E38)
            if (r0 == 0) goto La5
            if (r10 == 0) goto La5
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.isPhoneBinded()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getSafeMobileInfo()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La5
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder r3 = new com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder
            r3.<init>(r9)
            r3.title(r1)
            java.lang.String r0 = r9.F
            r3.message(r0)
            r3.verticalButton()
            Y.ACListenerS546S0100000_19 r1 = new Y.ACListenerS546S0100000_19
            r0 = 39
            r1.<init>(r9, r0)
            r0 = 2131824964(0x7f111144, float:1.928277E38)
            r3.LJIIJJI(r0, r1)
            Y.ACListenerS546S0100000_19 r2 = new Y.ACListenerS546S0100000_19
            r0 = 40
            r2.<init>(r9, r0)
            android.content.Context r1 = r3.LJIIIZ
            r0 = 2131866810(0x7f11b4ba, float:1.9367645E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.LJJII = r1
            r3.LJJIII = r2
            r3.LJJIIJ = r6
            r1 = 1
            r3.LJIJI = r1
            Y.ACListenerS546S0100000_19 r5 = new Y.ACListenerS546S0100000_19
            r0 = 41
            r5.<init>(r9, r0)
            r4 = 2131823818(0x7f110cca, float:1.9280446E38)
            r7 = 4
            r8 = r6
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder.negativeButton$default(r3, r4, r5, r6, r7, r8)
            r3.show()
            java.lang.String r0 = "second"
            l4(r1, r0)
            return
        La5:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isBusinessAccount()
            if (r0 == 0) goto Ldf
            if (r10 == 0) goto Le2
            r1 = 2131824991(0x7f11115f, float:1.9282826E38)
        Lb4:
            X.0VVi r2 = new X.0VVi
            r2.<init>()
            if (r10 != 0) goto Le6
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isBusinessAccount()
            if (r0 != 0) goto Le6
            com.ss.android.ugc.aweme.setting.ui.LoginAuthLoadingDialog r0 = r9.R
            X.C0X1W.LIZJ(r0)
            com.ss.android.ugc.aweme.account.service.IBindService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.bindService()
            java.lang.String r0 = "setting_page"
            X.0VMG r1 = (X.C0VMG) r1
            io.reactivex.Observable r1 = r1.LJFF(r6, r0, r10)
            X.0VhR r0 = new X.0VhR
            r0.<init>()
            r1.subscribe(r0)
            return
        Ldf:
            if (r10 == 0) goto Le2
            goto Lb4
        Le2:
            r1 = 2131824953(0x7f111139, float:1.9282748E38)
            goto Lb4
        Le6:
            r2.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity.E4(boolean):void");
    }

    public final void j4(User user) {
        CommonItemView commonItemView = this.k;
        if (commonItemView != null) {
            v4(commonItemView, 0);
        }
        String safeMobileInfo = AccountProxyService.userService().getSafeMobileInfo();
        if (this.g != null) {
            if (AccountProxyService.userService().isBusinessAccount()) {
                String strLIZJ = AccountProxyService.userService().getOperatorUserInfo().LIZJ();
                if (TextUtils.isEmpty(strLIZJ)) {
                    strLIZJ = AccountProxyService.userService().getSafeMobileInfo();
                }
                if (!TextUtils.isEmpty(strLIZJ)) {
                    this.y = true;
                    this.F = strLIZJ;
                    this.g.setRightText(strLIZJ);
                } else {
                    this.g.setRightText(getString(R.string.__res_0x7f1162fc));
                }
            } else if (!TextUtils.isEmpty(safeMobileInfo)) {
                this.y = true;
                this.F = safeMobileInfo;
                this.g.setRightText(safeMobileInfo);
            } else if (!B4() && !this.A) {
                this.g.setRightText(getString(R.string.__res_0x7f1162fc));
            } else {
                X3();
            }
        }
        String bindPhone = user.getBindPhone();
        if (this.f != null) {
            if (!TextUtils.isEmpty(bindPhone)) {
                this.w = true;
                this.x = bindPhone;
                this.f.setRightText(bindPhone);
            } else if (!B4() && !this.A) {
                this.f.setRightText(getString(R.string.__res_0x7f1162fc));
            } else {
                X3();
            }
        }
        F4();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        IAccountRedDotService iAccountRedDotServiceLJII;
        int i;
        boolean z;
        CommonItemView commonItemView;
        List listEmptyList;
        CommonItemView commonItemView2;
        int iIntValue;
        CommonItemView commonItemView3;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (!AccountProxyService.userService().isLogin()) {
            DuxToast.showText(this, getString(R.string.__res_0x7f117d7d));
            finish();
            return;
        }
        ScrollView scrollView = this.a;
        if (scrollView != null && scrollView.getChildCount() <= 0) {
            LinearLayout allItemsView = (LinearLayout) LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d3310, (ViewGroup) null);
            this.u = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.r8);
            CommonItemView commonItemView4 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.zmw);
            this.d = commonItemView4;
            t4(this, commonItemView4);
            CommonItemView commonItemView5 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.bhz);
            this.e = commonItemView5;
            t4(this, commonItemView5);
            t4(this, (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.rxm));
            CommonItemView commonItemView6 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.bzw);
            this.f = commonItemView6;
            t4(this, commonItemView6);
            CommonItemView commonItemView7 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.bzy);
            this.g = commonItemView7;
            t4(this, commonItemView7);
            CommonItemView commonItemView8 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.bzv);
            this.h = commonItemView8;
            commonItemView8.setRightText(AccountProxyService.userService().getEmailInfo());
            t4(this, (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.bz0));
            CommonItemView commonItemView9 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.a_p);
            this.i = commonItemView9;
            t4(this, commonItemView9);
            CommonItemView commonItemView10 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.wth);
            this.j = commonItemView10;
            t4(this, commonItemView10);
            CommonItemView commonItemView11 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.bh7);
            this.k = commonItemView11;
            t4(this, commonItemView11);
            CommonItemView commonItemView12 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.c_p);
            this.l = commonItemView12;
            t4(this, commonItemView12);
            CommonItemView commonItemView13 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.f1a);
            this.f12302m = commonItemView13;
            t4(this, commonItemView13);
            t4(this, (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.s_l_res_0x7f0a7ee6));
            this.n = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.bh__res_0x7f0a0e2b);
            String str = (String) AccountSafetyCenterUrlExp.LIZ.getValue();
            if (str != null && str.length() != 0 && (commonItemView3 = this.n) != null) {
                commonItemView3.setDesc("查看账号状态，使用安全工具");
            }
            t4(this, this.n);
            CommonItemView commonItemView14 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.rw8);
            this.o = commonItemView14;
            t4(this, commonItemView14);
            this.p = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.xyb);
            t4(this, (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.vzc));
            CommonItemView commonItemView15 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.r5);
            this.f12303t = commonItemView15;
            t4(this, commonItemView15);
            CommonItemView commonItemView16 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.v6f);
            this.r = commonItemView16;
            t4(this, commonItemView16);
            this.q = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id._4u__res_0x7f0ac801);
            if (this.A) {
                CommonItemView commonItemView17 = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(allItemsView, R.id.r__res_0x7f0a0342);
                this.s = commonItemView17;
                t4(this, commonItemView17);
            }
            t4(this, this.q);
            this.a.addView(allItemsView);
            this.b = allItemsView;
            this.f.setLeftText(getString(R.string.__res_0x7f110de5));
            this.r.setLeftText(getString(R.string.__res_0x7f1101b5));
            C808820VhN c808820VhN = C808820VhN.LIZ;
            Intrinsics.checkNotNullParameter(allItemsView, "allItemsView");
            for (View view : ViewKt.getChildren(allItemsView)) {
                Map<String, Integer> map = C808820VhN.LIZIZ;
                if (map.containsKey(view.getTag()) && (view instanceof CommonItemView) && (commonItemView2 = (CommonItemView) view) != null) {
                    commonItemView2.setLeftIconTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(commonItemView2.getContext(), R.color.TextPrimary));
                    Integer num = map.get(view.getTag());
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    commonItemView2.setLeftIcon(iIntValue);
                }
            }
            C808830VhO c808830VhO = C808830VhO.LIZ;
            if (this.A) {
                listEmptyList = Collections.singletonList("account_info");
            } else {
                listEmptyList = Collections.emptyList();
            }
            c808830VhO.getClass();
            C808830VhO.LJ(listEmptyList, allItemsView);
        }
        this.L = AccountProxyService.get();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccountRedDotService.class, false);
        if (serviceFromMap != null) {
            iAccountRedDotServiceLJII = (IAccountRedDotService) serviceFromMap;
        } else {
            iAccountRedDotServiceLJII = AccountRedDotServiceImpl.LJII();
        }
        this.M = iAccountRedDotServiceLJII;
        this.N = AccountProxyService.userService();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "SettingAccountAndSafetyActivity_com_ss_android_ugc_aweme_setting_ui_SettingAccountAndSafetyActivity__onCreate$___twin____mUpdateUserHandler");
        this.P = weakHandler;
        if (!this.U.isEmpty()) {
            LoginAuthLoadingDialog loginAuthLoadingDialog = new LoginAuthLoadingDialog(this);
            this.R = loginAuthLoadingDialog;
            loginAuthLoadingDialog.setCancelable(false);
            this.R.setCanceledOnTouchOutside(false);
            HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this);
            QmiHandler.setName2(handlerC276560Alv, "SettingAccountAndSafetyActivity_initLoading_mLoadingTimeoutHandler");
            this.Q = handlerC276560Alv;
            this.R.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0VhK
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = this.a;
                    QmiHandler.removeCallbacksAndMessages2(settingAccountAndSafetyActivity.Q, null);
                    if (!settingAccountAndSafetyActivity.isFinishing()) {
                        settingAccountAndSafetyActivity.Q.postDelayed(new ARunnableS355S0100000_19(settingAccountAndSafetyActivity, 20), SettingAccountAndSafetyActivity.V);
                    }
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.R, new ADListenerS707S0100000_19(this, 16));
        }
        ViewGroup.LayoutParams layoutParams = this.v.getLayoutParams();
        layoutParams.height = StatusBarUtil.getStatusBarHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.v, layoutParams);
        if (C808940VhZ.LIZ() && (commonItemView = this.h) != null) {
            v4(commonItemView, 0);
        }
        C808820VhN.LIZ.getClass();
        if (C808820VhN.LJIIJ()) {
            v4(this.g, 0);
            t4(this, this.g);
        } else {
            v4(this.g, 8);
        }
        if (!TextUtils.isEmpty(AccountProxyService.userService().getEmailInfo())) {
            v4(this.h, 0);
        }
        CommonItemView commonItemView18 = this.j;
        if (commonItemView18 != null && commonItemView18.getVisibility() != 8) {
            int currentLoginHistoryState = this.N.getCurrentLoginHistoryState();
            if (currentLoginHistoryState != -1 && currentLoginHistoryState != 0) {
                CommonItemView commonItemView19 = this.j;
                if (currentLoginHistoryState == 1) {
                    z = true;
                } else {
                    z = false;
                }
                commonItemView19.setChecked(z);
            } else {
                this.j.setChecked(this.N.loginHistoryLegacyEnabled());
            }
            if (this.U.contains(this.S)) {
                this.N.fetchLoginHistoryState(this, new AObjectS310S0100000_19(this, 21));
            }
        } else if (this.U.contains(this.S)) {
            n4(this.S);
        }
        if (AccountProxyService.userService().isBusinessAccount()) {
            C808830VhO.LIZ.getClass();
            if (C808830VhO.LIZ("account_fallback")) {
                this.N.checkAccountFallback(this, new AObjectS310S0100000_19(this, 18));
            }
        }
        int iIntValue2 = C01Z8.LIZIZ.LIZ.getShowDeviceManagerEntry().intValue();
        CommonItemView commonItemView20 = this.f12302m;
        if (commonItemView20 != null) {
            if (iIntValue2 == 1) {
                i = 0;
            } else {
                i = 8;
            }
            v4(commonItemView20, i);
        }
        CommonItemView commonItemView21 = this.p;
        if (commonItemView21 != null) {
            v4(commonItemView21, 8);
        }
        AwemePaasTargetUtilsKt.call(new AObjectS310S0100000_19(this, 20));
        if (C8286035l.LIZ()) {
            v4(this.d, 0);
        } else {
            v4(this.d, 8);
        }
        CommonItemView commonItemView22 = this.r;
        if (commonItemView22 != null) {
            v4(commonItemView22, 0);
            this.r.setDesc(getString(R.string.__res_0x7f117686));
        }
        initData();
        C2251331CxM.LJ(this, this.a, getIntent());
    }

    public void com_ss_android_ugc_aweme_setting_ui_SettingAccountAndSafetyActivity__onClick$___twin___(View view) {
        final String uniqueId;
        CooperationCodeInfo cooperationCodeInfo;
        CooperationCodeInfo cooperationCodeInfo2;
        String str;
        String str2;
        String strRelease;
        String str3;
        C807540VfJ c807540VfJLIZ;
        String strLJ;
        CommonItemView commonItemView;
        int dotMode;
        CommonItemView commonItemView2;
        int id = view.getId();
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (id != R.id.wth) {
            C808820VhN c808820VhN = C808820VhN.LIZ;
            String string = view.getTag().toString();
            HashMap<String, String> mapC4 = c4();
            c808820VhN.getClass();
            C808820VhN.LJI(string, null, mapC4);
        }
        final int i = 2;
        boolean z = false;
        String str4 = "";
        if (this.A) {
            C808820VhN.LIZ.getClass();
            Object tag = view.getTag();
            if ((tag instanceof String) && (str3 = (String) tag) != null && (c807540VfJLIZ = C808820VhN.LIZ(str3)) != null) {
                boolean z2 = view instanceof CommonItemView;
                if (z2 && (commonItemView2 = (CommonItemView) view) != null && commonItemView2.r) {
                    IAccountRedDotService.LIZ.getClass();
                    IAccountRedDotService iAccountRedDotServiceLIZ = C808880VhT.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c807540VfJLIZ.LIZ());
                    sb.append("_red_dot");
                    if (iAccountRedDotServiceLIZ.LIZLLL(StringBuilderCache.release(sb))) {
                        IAccountRedDotService iAccountRedDotServiceLIZ2 = C808880VhT.LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c807540VfJLIZ.LIZ());
                        sb2.append("_red_dot");
                        iAccountRedDotServiceLIZ2.LJI(StringBuilderCache.release(sb2));
                        C808880VhT.LIZ().LIZIZ();
                        if (C808820VhN.LJFF()) {
                            C808880VhT.LIZ().LJFF("clear_flag");
                            C808880VhT.LIZ().LJFF("auto_exit");
                        }
                    }
                }
                String strLIZIZ = c807540VfJLIZ.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    if (z2 && (commonItemView = (CommonItemView) view) != null && ((dotMode = commonItemView.getDotMode()) == 1 || dotMode == 3)) {
                        str4 = "red_dot";
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("enter_from=setting_page&creds_guide_type=");
                    sb3.append(str4);
                    sb3.append("&creds_guide_task_id=");
                    C807380Vf3 c807380Vf3LJ = C808820VhN.LJ();
                    if (c807380Vf3LJ != null) {
                        strLJ = c807380Vf3LJ.LJ();
                    } else {
                        strLJ = null;
                    }
                    sb3.append(strLJ);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "url_query", false, 2, (Object) null)) {
                        SmartRouter.buildRoute(view.getContext(), Uri.parse(strLIZIZ).buildUpon().appendQueryParameter("url_query", strRelease2).build().toString()).open();
                    } else {
                        try {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strLIZIZ);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append('&');
                            sb5.append(strRelease2);
                            sb4.append(Uri.encode(StringBuilderCache.release(sb5)));
                            SmartRouter.buildRoute(view.getContext(), StringBuilderCache.release(sb4)).open();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ut.AccountAndSafetyUtils", "onInterceptClick", "java/lang/Exception", ProfileManager.VERSION);
                            SmartRouter.buildRoute(view.getContext(), strLIZIZ).open();
                        }
                    }
                    C808820VhN.LIZ.getClass();
                    if (C808820VhN.LJFF()) {
                        q4();
                        h4();
                    }
                    this.f12301O = true;
                    return;
                }
            }
        }
        if (id != R.id.bhz && id != R.id.bg_) {
            String str5 = "setting_page";
            if (id == R.id.bzw) {
                if (AccountProxyService.userService().isLarkEnterpriseEmployee()) {
                    DmtToast.makeNeutralToast(this, R.string.__res_0x7f117b5e).show();
                    return;
                }
                if (this.w) {
                    E4(false);
                    MobClickHelper.onEvent(this, "account_click", "modify_phone", AccountProxyService.userService().getCurUserId(), 0L);
                    return;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("previous_page", "account_security_settings");
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_phone_binding", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "clickBindPhone", "()V", "0");
                ((C0VMG) this.L.bindService()).LIZIZ(this, "setting_page", Z3(this.f), new C796520V6h());
                return;
            }
            if (id == R.id.bzy) {
                if (this.y) {
                    E4(true);
                    return;
                } else {
                    ((C0VMG) this.L.bindService()).LIZJ(this, "setting_page", Z3(this.g), new C796520V6h());
                    return;
                }
            }
            if (id == R.id.bz0) {
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("enter_third_party_binding");
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent.LJ("previous_page", "account_security_settings", c8398039t);
                mobClickHelperV3$TrickEvent.LJ("enter_method", "click_button", c8398039t);
                mobClickHelperV3$TrickEvent.post();
                this.L.bindService().getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) AccountManagerActivity.class));
                return;
            }
            if (id == R.id.a_p) {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C808970Vhc c808970Vhc = C808960Vhb.LIZ;
                C808970Vhc c808970Vhc2 = (C808970Vhc) settingsManager.getValueSafely("openplatform_auth_management_config", C808970Vhc.class, c808970Vhc);
                if (c808970Vhc2 != null) {
                    c808970Vhc = c808970Vhc2;
                }
                if (c808970Vhc.LIZIZ() == 1) {
                    if (!TextUtils.isEmpty(c808970Vhc.LIZ())) {
                        strRelease = c808970Vhc.LIZ();
                    } else {
                        ALog.e("AccountSafetySetting", "getAuthManageSchema: authManagementConfig.getAuthManagementPage() is empty");
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("aweme://webview/?url=https%3A%2F%2Fsecurity.snssdk.com%2Fsafe_info%2Fuser%2Fuser_management%2Findex%2F%3Fitem%3Dauthorize%26aid%3D");
                        sb6.append(AppContextManager.INSTANCE.getAppId());
                        sb6.append("%26hide_nav_bar%3D1%26enter_from%3Daccount_and_security%26status_bar_color%3D161823%26status_font_dark%3D0");
                        strRelease = StringBuilderCache.release(sb6);
                    }
                } else {
                    StringBuilder sb62 = StringBuilderCache.get();
                    sb62.append("aweme://webview/?url=https%3A%2F%2Fsecurity.snssdk.com%2Fsafe_info%2Fuser%2Fuser_management%2Findex%2F%3Fitem%3Dauthorize%26aid%3D");
                    sb62.append(AppContextManager.INSTANCE.getAppId());
                    sb62.append("%26hide_nav_bar%3D1%26enter_from%3Daccount_and_security%26status_bar_color%3D161823%26status_font_dark%3D0");
                    strRelease = StringBuilderCache.release(sb62);
                }
                SmartRouter.buildRoute(this, strRelease).open();
                return;
            }
            if (id == R.id.wth) {
                if (!this.S.LIZ && this.j != null) {
                    if (this.f12300J == 2) {
                        i = 1;
                        str2 = "save_login_info_on";
                        z = true;
                    } else {
                        str2 = "save_login_info_off";
                    }
                    C808820VhN c808820VhN2 = C808820VhN.LIZ;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    HashMap<String, String> mapC42 = c4();
                    c808820VhN2.getClass();
                    C808820VhN.LJI(str2, boolValueOf, mapC42);
                    this.S.LIZ = true;
                    if (!this.R.isShowing()) {
                        C0X1W.LIZJ(this.R);
                    }
                    this.N.updateLoginHistoryState(this, i, new Function1() { // from class: X.0VhQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i2;
                            SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = this.a;
                            int i3 = i;
                            Integer num = (Integer) obj;
                            settingAccountAndSafetyActivity.n4(settingAccountAndSafetyActivity.S);
                            if (i3 != num.intValue()) {
                                DmtToast.makeNeutralToast(settingAccountAndSafetyActivity, R.string.__res_0x7f115484).show();
                                return null;
                            }
                            settingAccountAndSafetyActivity.f12300J = num.intValue();
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            boolean z3 = false;
                            if (num.intValue() == 1) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            eventMapBuilderNewBuilder2.appendParam("state", i2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_login_save", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "lambda$clickSaveLoginInfo$30", "(ILjava/lang/Integer;)Lkotlin/Unit;", "0");
                            CommonItemView commonItemView3 = settingAccountAndSafetyActivity.j;
                            if (num.intValue() == 1) {
                                z3 = true;
                            }
                            commonItemView3.setChecked(z3);
                            return null;
                        }
                    });
                    return;
                }
                return;
            }
            if (id == R.id.bh7) {
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent2 = new MobClickHelperV3$TrickEvent("enter_password_settings");
                C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent2.LJ("previous_page", "account_security_settings", c8398039t2);
                mobClickHelperV3$TrickEvent2.LJ("enter_method", "click_button", c8398039t2);
                mobClickHelperV3$TrickEvent2.post();
                MobClickHelper.onEvent(this, "account_click", "modify_psd", AccountProxyService.userService().getCurUserId(), 0L);
                if (this.G) {
                    new ChangePasswordEvent().post();
                } else {
                    new SetPasswordEvent().post();
                }
                if (TextUtils.isEmpty(this.x) && !AccountProxyService.userService().isAccountHasSafeMobile() && !AccountProxyService.userService().isAccountHasOperatorMobile().booleanValue()) {
                    DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f116819)).show();
                    return;
                }
                if (this.G) {
                    new ChangePasswordEvent().post();
                } else {
                    new SetPasswordEvent().post();
                }
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", "setting_page");
                bundle.putString("enter_method", "");
                if (this.A && this.k.r) {
                    C808820VhN.LIZ.getClass();
                    C807380Vf3 c807380Vf3LJ2 = C808820VhN.LJ();
                    if (c807380Vf3LJ2 != null && !TextUtils.isEmpty(c807380Vf3LJ2.LJ())) {
                        bundle.putString("set_password_scene", String.format("reddot_%s", c807380Vf3LJ2.LJ()));
                    }
                }
                ((C800490VLo) this.L.passwordService()).LIZ(this, bundle, new IAccountService.OnLoginAndLogoutResult() { // from class: X.08C5
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onResult(int r3, int r4, java.lang.Object r5) {
                        /*
                            r2 = this;
                            com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity r1 = r2.a
                            r1.getClass()
                            r0 = 8
                            if (r3 != r0) goto L10
                            r0 = 1
                            if (r4 != r0) goto L10
                        Lc:
                            r1.o4(r0)
                            return
                        L10:
                            r0 = 0
                            goto Lc
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C08C5.onResult(int, int, java.lang.Object):void");
                    }
                });
                return;
            }
            if (id == R.id.c_p) {
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent3 = new MobClickHelperV3$TrickEvent("enter_self_verification");
                C8398039t c8398039t3 = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent3.LJ("previous_page", "account_security_settings", c8398039t3);
                mobClickHelperV3$TrickEvent3.LJ("enter_method", "click_button", c8398039t3);
                mobClickHelperV3$TrickEvent3.post();
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (!iAccountUserServiceUserService.isDouyinCommonEnterpriseAccountType() && iAccountUserServiceUserService.getCurUser() != null && iAccountUserServiceUserService.getCurUser().getBindPhone() != null && iAccountUserServiceUserService.getCurUser().getBindPhone().isEmpty() && !AccountProxyService.userService().isAccountHasSafeMobile() && !AccountProxyService.userService().isAccountHasOperatorMobile().booleanValue()) {
                    ((C0VMG) AccountProxyService.bindService()).LIZIZ(this, "account_security_settings", null, new C796520V6h());
                    finish();
                    return;
                }
                this.f12301O = true;
                try {
                    if (SettingsManager.getInstance().getBooleanValue("setting_cert_result_page", false) && !TextUtils.isEmpty(this.I)) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, this.I);
                        smartRouteBuildRoute.withParam("hide_nav_bar", true);
                        smartRouteBuildRoute.withParam("should_full_screen", true);
                        smartRouteBuildRoute.open();
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.SettingCertResultPageSettings", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("flow", "webcast_common");
                map.put(Scene.SCENE_SERVICE, "new_safety");
                CertServiceImpl.LJII().startBytedCertFlow(this, map, new IAwemeCert.ICertResultCallbackProxy() { // from class: X.0Vhe
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                    public final void onCertResult(int i2, String str6, BaseResult baseResult) {
                    }
                });
                return;
            }
            String code = null;
            if (id == R.id.f1a) {
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent4 = new MobClickHelperV3$TrickEvent("enter_device_management");
                C8398039t c8398039t4 = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent4.LJ("previous_page", "account_security_settings", c8398039t4);
                mobClickHelperV3$TrickEvent4.LJ("enter_method", "click_button", c8398039t4);
                mobClickHelperV3$TrickEvent4.post();
                if (!NetworkUtils.isNetworkAvailable(this)) {
                    DmtToast.makeNegativeToast(this, R.string.network_unavailable).show();
                    return;
                }
                C1440650nU4 c1440650nU4 = new C1440650nU4("https://aweme.snssdk.com/ucenter_web/app/aweme/device_management_goofy/");
                c1440650nU4.LIZIZ("aid", C1271920j5v.LIZ);
                c1440650nU4.LIZIZ("hide_nav_bar", 1);
                c1440650nU4.LIZLLL("locale", "zh-Hans-CN");
                String strLJ2 = c1440650nU4.LJ();
                Intent intent = new Intent();
                intent.setData(Uri.parse(strLJ2));
                intent.putExtra("hide_nav_bar", true);
                AppBaseUtils.LIZJ(this, intent);
                return;
            }
            if (id == R.id.s_l_res_0x7f0a7ee6) {
                if (AppContextManager.INSTANCE.isHotsoon()) {
                    str5 = "certification_user_profile_hotsoon";
                }
                C19270310Kk.LIZIZ.LJIL().LIZ(this, str5, this.K.getUid());
                return;
            }
            if (id == R.id.bh__res_0x7f0a0e2b) {
                MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent5 = new MobClickHelperV3$TrickEvent("enter_security_center");
                C8398039t c8398039t5 = InterfaceC1992507kW.LIZ;
                mobClickHelperV3$TrickEvent5.LJ("previous_page", "account_security_settings", c8398039t5);
                mobClickHelperV3$TrickEvent5.LJ("enter_method", "click_button", c8398039t5);
                mobClickHelperV3$TrickEvent5.post();
                Lazy lazy = AccountSafetyCenterUrlExp.LIZ;
                String str6 = (String) lazy.getValue();
                if (str6 != null && str6.length() != 0) {
                    SmartRouter.buildRoute(this, (String) lazy.getValue()).open();
                    return;
                }
                Intent intent2 = new Intent();
                AwemeSettings.LIZ().getClass();
                if (SettingsManager.getInstance().getIntValue("awe_security_center_v2", 1) == 1) {
                    str = "https://api.amemv.com/ucenter_web/app/aweme/security_center";
                } else {
                    str = "https://aweme.snssdk.com/falcon/douyin_falcon/security/";
                }
                intent2.setData(Uri.parse(str));
                intent2.putExtra("hide_nav_bar", true);
                AppBaseUtils.LIZJ(this, intent2);
                return;
            }
            if (id == R.id.xyb) {
                if (!NetworkUtils.isNetworkAvailable(this)) {
                    DmtToast.makeNeutralToast(this, R.string.network_unavailable).show();
                    return;
                } else {
                    C0X1W.LIZJ(this.R);
                    Vcd.LIZ().LJIIIZ(5, new AObjectS310S0100000_19(this, 17));
                    return;
                }
            }
            if (id != R.id.rxm && id != R.id.r9) {
                if (id == R.id.rw8) {
                    User user = this.K;
                    if (user != null && (cooperationCodeInfo = user.getCooperationCodeInfo()) != null && cooperationCodeInfo.getShowCooperationCode()) {
                        User user2 = this.K;
                        if (user2 != null && (cooperationCodeInfo2 = user2.getCooperationCodeInfo()) != null) {
                            code = cooperationCodeInfo2.getCooperationCodeSchema();
                        }
                    } else {
                        try {
                            code = C01Z8.LIZIZ.LIZ.getAwemeFeConf().getVideoAuth().getCode();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ui.set21", "opaut1codpag", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            code = "";
                        }
                    }
                    if (TextUtils.isEmpty(code)) {
                        code = "aweme://lynxview/?hide_nav_bar=1&channel=ad-talent-authorization&bundle=pages%2Fcode%2Ftemplate.js&use_gecko_first=1&use_bdx=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fad%2Faweme%2Ftalent-authorization%2Fad-talent-authorization%2Fpages%2Fcode%2Ftemplate.js&dynamic=1&enter_form=settings";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "setting_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("copy_cooperation_code", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "openAuthCodePage", "()V", "0");
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(code);
                    return;
                }
                if (id == R.id.vzc) {
                    if (((Number) AccountRemoveAccountUseSaaSExperiment.LIZ.getValue()).intValue() > 0) {
                        HashMap map2 = new HashMap();
                        map2.put("enter_from", "settings_page");
                        C808820VhN.LIZ.getClass();
                        IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                        InterfaceC799920VJj interfaceC799920VJj = (InterfaceC799920VJj) IESAccountSaasKit.LIZ(InterfaceC799920VJj.class);
                        if (interfaceC799920VJj != null) {
                            interfaceC799920VJj.LJ(map2);
                            return;
                        }
                        return;
                    }
                    String strRelease3 = C143000Zt.LIZ;
                    if (TextUtils.isEmpty(strRelease3)) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("https://aweme.snssdk.com/passport/cancel/page/?from=setting_page&aid=");
                        sb7.append(AppContextManager.INSTANCE.getAppId());
                        strRelease3 = StringBuilderCache.release(sb7);
                    }
                    C1440650nU4 c1440650nU42 = new C1440650nU4(strRelease3);
                    c1440650nU42.LIZIZ("hide_nav_bar", 1);
                    c1440650nU42.LIZIZ("append_common_params", 1);
                    String strEncode = URLEncoder.encode(c1440650nU42.LJ());
                    HashMap map3 = new HashMap();
                    map3.put("hide_nav_bar", ProfileManager.VERSION);
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("aweme://webview/?url=");
                    sb8.append(strEncode);
                    c2249061Cth.LJFF(StringBuilderCache.release(sb8), map3);
                    return;
                }
                if (id != R.id.zmw && id != R.id.zmx) {
                    if (id == R.id._4u__res_0x7f0ac801) {
                        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder3.appendParam("position", "account_page");
                        eventMapBuilderNewBuilder3.appendParam("button", "apply");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("virtual_account_apply_entrance_click", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "clickVirtualReport", "()V", "0");
                        SmartRouter.buildRoute(this, (String) AccountVirtualReportSettings.LIZ.getValue()).open();
                        return;
                    }
                    if (id == R.id.v6f) {
                        SmartRouter.buildRoute(this, "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Faccount_rebind_auth_verify%3Fenter_from%3Dnew_safety_&hide_nav_bar=1").open();
                        return;
                    }
                    if (id == R.id.r5) {
                        String strEncode2 = URLEncoder.encode("https://fe.amemv.com/falcon/account_react/pages/account_reverse/account_back_to_customer/index.html?hide_nav_bar=1&enter_from=setting_page");
                        HashMap map4 = new HashMap();
                        map4.put("hide_nav_bar", ProfileManager.VERSION);
                        C2249061Cth.LIZLLL();
                        C2249061Cth c2249061Cth2 = C2249061Cth.LJFF;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("aweme://webview/?url=");
                        sb9.append(strEncode2);
                        c2249061Cth2.LJFF(StringBuilderCache.release(sb9), map4);
                        return;
                    }
                    return;
                }
                if (this.K != null) {
                    AccountProxyService.loginService().LJJIFFI(this, "account_safety_page", "switch_account");
                    return;
                }
                return;
            }
            User curUser = AccountProxyService.userService().getCurUser();
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(this, "//qrcodev2");
            C20701015sj c20701015sj = new C20701015sj();
            c20701015sj.LIZIZ(C10W6.LJII(curUser), "account_and_security");
            c20701015sj.LIZ(C10W6.LJFF(curUser), C10W6.LJI(curUser), C10W6.LJIIJJI(curUser));
            smartRouteBuildRoute2.withParam("extra_params", c20701015sj.LIZ);
            smartRouteBuildRoute2.open();
            return;
        }
        User user3 = this.K;
        if (user3 != null) {
            if (TextUtils.isEmpty(user3.getUniqueId())) {
                uniqueId = this.K.getShortId();
            } else {
                uniqueId = this.K.getUniqueId();
            }
            try {
                TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) getSystemService("clipboard"), TokenCert.with("bpea-account_click_aweme_id_setPrimaryClip"), ClipData.newPlainText(uniqueId, uniqueId));
                if (id == R.id.bg_) {
                    UIUtils.displayToast(this, (String) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0VhX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = this.a;
                            String str7 = uniqueId;
                            CallScope callScope = (CallScope) obj;
                            settingAccountAndSafetyActivity.getClass();
                            callScope.on(3, new AObjectS100S1100000_19(settingAccountAndSafetyActivity, str7, 0));
                            return callScope.onDefault(new AObjectS100S1100000_19(settingAccountAndSafetyActivity, str7, 1));
                        }
                    }));
                } else {
                    UIUtils.displayToast(this, R.string.__res_0x7f113a74);
                }
            } catch (BPEAException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.ui.set21", "clawid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
    }

    public static void t4(View.OnClickListener onClickListener, CommonItemView commonItemView) {
        if (commonItemView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, onClickListener);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(SettingAccountAndSafetyActivity settingAccountAndSafetyActivity, View view) {
        String simpleName;
        settingAccountAndSafetyActivity.com_ss_android_ugc_aweme_setting_ui_SettingAccountAndSafetyActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(settingAccountAndSafetyActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.set21", "com_ss_android_ugc_aweme_setting_ui_SettingAccountAndSafetyActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void l4(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
        String commonEnterpriseAccountSource = AccountProxyService.userService().getCommonEnterpriseAccountSource();
        if (TextUtils.isEmpty(commonEnterpriseAccountSource)) {
            commonEnterpriseAccountSource = LiveAudienceAvatarConfig.DEFAULT;
        }
        eventMapBuilderNewBuilder.appendParam("uid_type", commonEnterpriseAccountSource);
        eventMapBuilderNewBuilder.appendParam("mobile_type", str);
        eventMapBuilderNewBuilder.appendParam("got_delete_option", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_window_notify", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "mobChangeMobileDialogShow", "(Ljava/lang/String;I)V", "0");
    }

    @Override // X.InterfaceC796550V6k
    public final void LLJ(int i, String str) {
        boolean z;
        final boolean z2;
        this.H = i;
        this.I = str;
        final boolean z3 = false;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.z = z;
        this.B = true;
        CommonItemView commonItemView = this.l;
        if (commonItemView != null) {
            if (i == 1 || i == 2) {
                commonItemView.setRightText(a4(i));
            }
            if (!B4() && !this.A) {
                this.l.setRightText(a4(i));
            } else {
                X3();
            }
        }
        F4();
        if (this.o != null) {
            User user = this.K;
            if (user != null && user.getCommerceUserInfo() != null && i == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.K.getEnterpriseUserInfo() != null && (TextUtils.equals(this.K.getEnterpriseUserInfo().getERoleKey(), "EAccountK") || TextUtils.equals(this.K.getEnterpriseUserInfo().getERoleKey(), "EAccountS"))) {
                z3 = true;
            }
            AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0VhV
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    final SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = this.a;
                    final boolean z4 = z2;
                    final boolean z5 = z3;
                    CallScope callScope = (CallScope) obj;
                    settingAccountAndSafetyActivity.getClass();
                    callScope.on(3, new ARunnableS355S0100000_19(settingAccountAndSafetyActivity, 21));
                    return callScope.onDefault(new Runnable() { // from class: X.0VhU
                        @Override // java.lang.Runnable
                        public final void run() {
                            User user2;
                            CooperationCodeInfo cooperationCodeInfo;
                            SettingAccountAndSafetyActivity settingAccountAndSafetyActivity2 = settingAccountAndSafetyActivity;
                            boolean z6 = z4;
                            boolean z7 = z5;
                            CommonItemView commonItemView2 = settingAccountAndSafetyActivity2.o;
                            int i2 = 0;
                            if (!z6 && !z7 && ((user2 = settingAccountAndSafetyActivity2.K) == null || (cooperationCodeInfo = user2.getCooperationCodeInfo()) == null || !cooperationCodeInfo.getShowCooperationCode())) {
                                i2 = 8;
                            }
                            settingAccountAndSafetyActivity2.v4(commonItemView2, i2);
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v4(com.bytedance.ies.dmt.ui.common.views.CommonItemView r7, int r8) {
        /*
            r6 = this;
            if (r7 == 0) goto L7e
            r7.setVisibility(r8)
            X.0VhO r0 = X.C808830VhO.LIZ
            android.widget.ScrollView r2 = r6.a
            r0.getClass()
            if (r2 == 0) goto L7e
            java.util.List r1 = X.C808830VhO.LIZLLL()
            r5 = 1
            if (r1 == 0) goto L7e
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7e
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r4 = r1.iterator()
        L24:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r3 = r4.next()
            r0 = r3
            X.0VhS r0 = (X.C808870VhS) r0
            java.util.List<java.lang.String> r1 = r0.LIZIZ
            if (r1 == 0) goto L24
            java.lang.Object r0 = r7.getTag()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r5) goto L24
        L3f:
            X.0VhS r3 = (X.C808870VhS) r3
            if (r3 == 0) goto L7e
            java.util.List<java.lang.String> r1 = r3.LIZIZ
            if (r1 == 0) goto L9a
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L7f
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7f
        L54:
            java.lang.String r0 = r3.LIZ
            android.view.View r0 = r2.findViewWithTag(r0)
            if (r0 == 0) goto L5f
            r0.setVisibility(r8)
        L5f:
            java.lang.String r0 = r3.LIZ
            if (r0 != 0) goto L65
            java.lang.String r0 = ""
        L65:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = "_container"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.view.View r0 = r2.findViewWithTag(r0)
            if (r0 == 0) goto L7e
            r0.setVisibility(r8)
        L7e:
            return
        L7f:
            java.util.Iterator r1 = r1.iterator()
        L83:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r1.next()
            android.view.View r0 = r2.findViewWithTag(r0)
            if (r0 == 0) goto L9a
            int r0 = r0.getVisibility()
            if (r0 != r8) goto L9a
            goto L83
        L9a:
            if (r8 != 0) goto L7e
            goto L54
        L9d:
            r3 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity.v4(com.bytedance.ies.dmt.ui.common.views.CommonItemView, int):void");
    }

    public final void r4(CommonItemView commonItemView, boolean z, String str) {
        if (commonItemView != null && this.A) {
            commonItemView.setRightText(str);
            if (z) {
                Drawable drawable = ContextCompat.getDrawable(commonItemView.getContext(), R.drawable.__res_0x7f0858a8);
                if (drawable != null) {
                    drawable.mutate();
                }
                commonItemView.LJIIJ(drawable);
                return;
            }
            commonItemView.LJFF();
        }
    }

    public static void k4(int i, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
        String commonEnterpriseAccountSource = AccountProxyService.userService().getCommonEnterpriseAccountSource();
        if (TextUtils.isEmpty(commonEnterpriseAccountSource)) {
            commonEnterpriseAccountSource = LiveAudienceAvatarConfig.DEFAULT;
        }
        eventMapBuilderNewBuilder.appendParam("uid_type", commonEnterpriseAccountSource);
        eventMapBuilderNewBuilder.appendParam("mobile_type", str);
        eventMapBuilderNewBuilder.appendParam("click_type", str2);
        eventMapBuilderNewBuilder.appendParam("got_delete_option", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_window_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity", "mobChangeMobileDialogBtnClick", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
