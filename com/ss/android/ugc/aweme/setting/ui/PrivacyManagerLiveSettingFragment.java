package com.ss.android.ugc.aweme.setting.ui;

import X.AbstractC817160Vup;
import X.C0G80;
import X.C0W03;
import X.C0W1G;
import X.C0W1N;
import X.C0W5X;
import X.C0W6B;
import X.C0XNL;
import X.C1464905hc;
import X.C2244551CmQ;
import X.C2397761Imx;
import X.C785420Ukj;
import X.C805902yc;
import X.InterfaceC1407190mc6;
import X.InterfaceC310590Bzi;
import X.InterfaceC817150Vuo;
import X.InterfaceC820910W2c;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ab.PrivacySettingExplainTextSettings;
import com.ss.android.ugc.aweme.setting.ab.RecommendGoodsToFriendConfig;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacyManagerLiveSettingFragment extends AmeBaseFragment implements C0W5X, C0W6B, View.OnClickListener, InterfaceC817150Vuo {
    public Map<Integer, View> c = new LinkedHashMap();
    public int d;
    public final InterfaceC820910W2c e;
    public final C2244551CmQ<C0G80<BaseResponse>, C0W6B> f;
    public Pair<String, Integer> g;
    public final int h;
    public final int j;
    public final int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f12298m;
    public C0W1G n;
    public C0W1G o;
    public C0W1G p;
    public int q;
    public int r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final String f12299t;
    public boolean u;
    public boolean v;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacyManagerLiveSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacyManagerLiveSettingFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C2397761Imx.LIZIZ.getPushSettingsManager().LJ(this);
        this.f.unBindView();
        this.e.LIZJ();
    }

    public PrivacyManagerLiveSettingFragment() {
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        this.e = c2397761Imx.getLoadingController();
        this.f = c2397761Imx.providePushSettingChangePresenter();
        this.h = 1;
        this.j = 2;
        this.k = 50;
        this.f12298m = 1;
        this.q = 1;
        this.r = 1;
        this.s = "privacy_settings_download";
        this.f12299t = "privacy_settings_prop";
        this.u = true;
    }

    public final void vV() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("default_show_dialog")) != null && string.hashCode() == -1948906506 && string.equals("tag_recommend_goods_to_friend_dialog")) {
            CV(true);
        }
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        String str;
        int i;
        Integer num;
        if (isViewValid()) {
            this.e.LIZ();
            if (this.g != null && getContext() != null) {
                DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f117d7e).show();
                Pair<String, Integer> pair = this.g;
                if (pair != null) {
                    str = (String) pair.first;
                } else {
                    str = null;
                }
                if (TextUtils.equals(str, "webcast_have_viewed") && isViewValid()) {
                    Pair<String, Integer> pair2 = this.g;
                    if (pair2 != null && (num = (Integer) pair2.second) != null && num.intValue() == 0) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    zV(i);
                }
            }
        }
        this.g = null;
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
        this.e.LJ();
        Pair<String, Integer> pair = this.g;
        if (pair != null) {
            if (TextUtils.equals((CharSequence) pair.first, "linkmic_delegate_setting")) {
                if (isViewValid()) {
                    Pair<String, Integer> pair2 = this.g;
                    Intrinsics.checkNotNull(pair2);
                    Object second = pair2.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    xV(((Number) second).intValue());
                    return;
                }
                return;
            }
            if (TextUtils.equals((CharSequence) pair.first, "webcast_have_viewed")) {
                if (!isViewValid()) {
                    return;
                }
                Pair<String, Integer> pair3 = this.g;
                Intrinsics.checkNotNull(pair3);
                Object second2 = pair3.second;
                Intrinsics.checkNotNullExpressionValue(second2, "second");
                zV(((Number) second2).intValue());
                return;
            }
            if (!TextUtils.equals((CharSequence) pair.first, "goods_rec_to_friend") || !isViewValid()) {
                return;
            }
            Pair<String, Integer> pair4 = this.g;
            Intrinsics.checkNotNull(pair4);
            Object second3 = pair4.second;
            Intrinsics.checkNotNullExpressionValue(second3, "second");
            AV(((Number) second3).intValue());
        }
    }

    public final void BV(int i) {
        ViewExtensionsKt.makeGone(_$_findCachedViewById(i));
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            wV(this, view);
        } else {
            OperateMonitor.onClick(view, PrivacyManagerLiveSettingFragment.class.getName());
            wV(this, view);
        }
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (getContext() != null) {
            DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f117d7e).show();
        }
        vV();
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (isViewValid()) {
            zV(settings.N6);
        }
        xV(settings.LLIIIJ());
        vV();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void xV(int i) {
        C0W1N.LIZIZ.LIZJ(i, "linkmic_delegate_setting");
        this.d = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_o_res_0x7f0a5320);
                    if (commonItemView != null) {
                        commonItemView.setRightText(null);
                        return;
                    }
                    return;
                }
                CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_o_res_0x7f0a5320);
                if (commonItemView2 == null) {
                    return;
                }
                commonItemView2.setRightText(getString(R.string.__res_0x7f1105a1));
                return;
            }
            CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l_o_res_0x7f0a5320);
            if (commonItemView3 == null) {
                return;
            }
            commonItemView3.setRightText(getString(R.string.__res_0x7f117e3e));
            return;
        }
        CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.l_o_res_0x7f0a5320);
        if (commonItemView4 == null) {
            return;
        }
        commonItemView4.setRightText(getString(R.string.__res_0x7f116470));
    }

    public final void zV(int i) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("displayLiveDistributestatus value = ");
        sb.append(i);
        ALog.i("PrivacyManagerLiveSettingFragment", StringBuilderCache.release(sb));
        C0W1N.LIZIZ.LIZJ(i, "webcast_have_viewed");
        this.l = i;
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l_r_res_0x7f0a5323);
                if (commonItemView != null) {
                    commonItemView.setRightText(null);
                }
            } else {
                CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l_r_res_0x7f0a5323);
                if (commonItemView2 != null) {
                    commonItemView2.setRightText(getString(R.string.__res_0x7f116470));
                }
            }
        } else {
            CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l_r_res_0x7f0a5323);
            if (commonItemView3 != null) {
                commonItemView3.setRightText(getString(R.string.__res_0x7f1151fc));
            }
        }
        C0W1G c0w1g = this.n;
        if (c0w1g != null) {
            if (this.l != 0) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setIndicatorOn(z);
        }
        C0W1G c0w1g2 = this.n;
        if (c0w1g2 != null) {
            if (this.l != 0) {
                z2 = false;
            }
            c0w1g2.setSwitchOn(z2);
        }
    }

    public final void AV(int i) {
        boolean z;
        C0W1N.LIZIZ.LIZJ(i, "goods_rec_to_friend");
        this.f12298m = i;
        String strLIZIZ = ((C785420Ukj) RecommendGoodsToFriendConfig.LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = getString(R.string.__res_0x7f117e32);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        }
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.mdq);
        if (commonItemView != null) {
            commonItemView.setLeftTextOnly(strLIZIZ);
        }
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.mdq);
                if (commonItemView2 != null) {
                    commonItemView2.setRightText(null);
                }
            } else {
                CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.mdq);
                if (commonItemView3 != null) {
                    commonItemView3.setRightText(getString(R.string.__res_0x7f116470));
                }
            }
        } else {
            CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.mdq);
            if (commonItemView4 != null) {
                commonItemView4.setRightText(getString(R.string.__res_0x7f117e18));
            }
        }
        C0W1G c0w1g = this.o;
        if (c0w1g != null) {
            if (this.f12298m != 0) {
                z = true;
            } else {
                z = false;
            }
            c0w1g.setIndicatorOn(z);
        }
        C0W1G c0w1g2 = this.o;
        if (c0w1g2 != null) {
            if (this.f12298m != 0) {
                z2 = false;
            }
            c0w1g2.setSwitchOn(z2);
        }
    }

    public final void CV(boolean z) {
        boolean z2;
        String queryParameter;
        String str;
        String string;
        Intent intent;
        Bundle extras;
        Lazy lazy = RecommendGoodsToFriendConfig.LIZIZ;
        String strLIZIZ = ((C785420Ukj) lazy.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = getString(R.string.__res_0x7f117e32);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        }
        String strLIZ = ((C785420Ukj) lazy.getValue()).LIZ();
        if (strLIZ == null) {
            PrivacySettingExplainTextSettings.LIZ.getClass();
            strLIZ = PrivacySettingExplainTextSettings.LIZ().getRecommendGoodsToFriendSettingText();
        }
        C1464905hc c1464905hc = new C1464905hc(strLIZIZ);
        c1464905hc.LIZIZ = strLIZ;
        boolean z3 = false;
        c1464905hc.LIZLLL = 0;
        c1464905hc.LJIIJJI = strLIZIZ;
        c1464905hc.LIZJ(R.drawable.__res_0x7f08585e);
        c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
        int i = this.f12298m;
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1464905hc.LJIIJ = z2;
        if (i == 0) {
            z3 = true;
        }
        c1464905hc.LJIIIZ = z3;
        c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(466);
        c1464905hc.LJI = new ALambdaS89S0110000_19(this, z, 7);
        C0W1G c0w1gLIZ = c1464905hc.LIZ();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        c0w1gLIZ.showDialog(childFragmentManager, "tag_recommend_goods_to_friend_dialog");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            FragmentActivity activity = getActivity();
            queryParameter = null;
            if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("uri_string", "");
            } else {
                string = null;
            }
            Uri uri = Uri.parse(string);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("enter_from");
            }
        } else {
            queryParameter = "privacy_setting";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", queryParameter);
        if (z) {
            str = "homepage_hot.settings_page";
        } else {
            str = "settings_page";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_friends_ecom_tag_privacy_settings", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment", "showRecommendGoodsToFriendDialog", "(Z)V", "0");
    }

    public final void uV(int i, String str) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (Intrinsics.areEqual(str, this.s)) {
            this.q = i;
            if (i != 1) {
                if (i != 2) {
                    CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.l___res_0x7f0a52d7);
                    if (commonItemView != null) {
                        commonItemView.setRightText(null);
                    }
                } else {
                    CommonItemView commonItemView2 = (CommonItemView) _$_findCachedViewById(R.id.l___res_0x7f0a52d7);
                    if (commonItemView2 != null) {
                        commonItemView2.setRightText(getString(R.string.__res_0x7f117e18));
                    }
                }
            } else {
                CommonItemView commonItemView3 = (CommonItemView) _$_findCachedViewById(R.id.l___res_0x7f0a52d7);
                if (commonItemView3 != null) {
                    commonItemView3.setRightText(getString(R.string.__res_0x7f116470));
                }
            }
            C0W1G c0w1g = this.p;
            if (c0w1g != null) {
                if (this.q != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0w1g.setIndicatorOn(z2);
            }
            C0W1G c0w1g2 = this.p;
            if (c0w1g2 != null) {
                if (this.q == 2) {
                    z3 = true;
                }
                c0w1g2.setSwitchOn(z3);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, this.f12299t)) {
            return;
        }
        this.r = i;
        if (i != 1) {
            if (i != 2) {
                CommonItemView commonItemView4 = (CommonItemView) _$_findCachedViewById(R.id.l_a_res_0x7f0a52d8);
                if (commonItemView4 != null) {
                    commonItemView4.setRightText(null);
                }
            } else {
                CommonItemView commonItemView5 = (CommonItemView) _$_findCachedViewById(R.id.l_a_res_0x7f0a52d8);
                if (commonItemView5 != null) {
                    commonItemView5.setRightText(getString(R.string.__res_0x7f117e18));
                }
            }
        } else {
            CommonItemView commonItemView6 = (CommonItemView) _$_findCachedViewById(R.id.l_a_res_0x7f0a52d8);
            if (commonItemView6 != null) {
                commonItemView6.setRightText(getString(R.string.__res_0x7f116470));
            }
        }
        C0W1G c0w1g3 = this.p;
        if (c0w1g3 != null) {
            if (this.r != 2) {
                z = true;
            } else {
                z = false;
            }
            c0w1g3.setIndicatorOn(z);
        }
        C0W1G c0w1g4 = this.p;
        if (c0w1g4 == null) {
            return;
        }
        if (this.r == 2) {
            z3 = true;
        }
        c0w1g4.setSwitchOn(z3);
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        ButtonTitleBar buttonTitleBar;
        AbstractC817160Vup abstractC817160Vup;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zub);
        Intent intent = null;
        if ((view_$_findCachedViewById instanceof ButtonTitleBar) && (abstractC817160Vup = (AbstractC817160Vup) view_$_findCachedViewById) != null) {
            if (C805902yc.LIZ()) {
                if (this.u) {
                    i = R.string.__res_0x7f116c55;
                } else {
                    i = R.string.__res_0x7f116c4e;
                }
            } else {
                i = R.string.__res_0x7f117d42;
            }
            abstractC817160Vup.setTitle(i);
        }
        C0W1N c0w1n = C0W1N.LIZIZ;
        int iLIZ = c0w1n.LIZ(-1, "linkmic_delegate_setting");
        int iLIZ2 = c0w1n.LIZ(0, "webcast_have_viewed");
        int iLIZ3 = c0w1n.LIZ(0, "goods_rec_to_friend");
        xV(iLIZ);
        zV(iLIZ2);
        AV(iLIZ3);
        ((CommonItemView) _$_findCachedViewById(R.id.may)).setDesc(getString(R.string.__res_0x7f117e65));
        if (C805902yc.LIZ() && !this.u) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BV(R.id.l_r_res_0x7f0a5323);
            BV(R.id.l_o_res_0x7f0a5320);
            BV(R.id.l___res_0x7f0a52d7);
            BV(R.id.l_a_res_0x7f0a52d8);
        }
        if (C805902yc.LIZ() && this.u) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            BV(R.id.mdq);
            BV(R.id.may);
        }
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        c2397761Imx.getPushSettingsManager().LIZLLL(this, false, false, "");
        this.f.LJJ(this);
        this.e.LIZIZ(getContext());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.getGamePromoteRankSetting(this.s, new InterfaceC1407190mc6() { // from class: X.0W2Z
                    @Override // X.InterfaceC1407190mc6
                    public final void onStatusChanged(int i2) {
                        PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment = this.LIZ;
                        privacyManagerLiveSettingFragment.uV(i2, privacyManagerLiveSettingFragment.s);
                    }

                    @Override // X.InterfaceC1407190mc6
                    public final void LIZ(boolean z3) {
                        if (z3) {
                            PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment = this.LIZ;
                            privacyManagerLiveSettingFragment.getClass();
                            if (!C805902yc.LIZ() || privacyManagerLiveSettingFragment.u) {
                                View view_$_findCachedViewById2 = this.LIZ._$_findCachedViewById(R.id.l___res_0x7f0a52d7);
                                if (view_$_findCachedViewById2 == null) {
                                    return;
                                }
                                view_$_findCachedViewById2.setVisibility(0);
                                return;
                            }
                        }
                        View view_$_findCachedViewById3 = this.LIZ._$_findCachedViewById(R.id.l___res_0x7f0a52d7);
                        if (view_$_findCachedViewById3 != null) {
                            view_$_findCachedViewById3.setVisibility(8);
                        }
                    }
                });
            }
            ILiveService liveService2 = TTLiveService.getLiveService();
            if (liveService2 != null) {
                liveService2.getGamePromoteRankSetting(this.f12299t, new InterfaceC1407190mc6() { // from class: X.0W2a
                    @Override // X.InterfaceC1407190mc6
                    public final void onStatusChanged(int i2) {
                        PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment = this.LIZ;
                        privacyManagerLiveSettingFragment.uV(i2, privacyManagerLiveSettingFragment.f12299t);
                    }

                    @Override // X.InterfaceC1407190mc6
                    public final void LIZ(boolean z3) {
                        if (z3) {
                            PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment = this.LIZ;
                            privacyManagerLiveSettingFragment.getClass();
                            if (!C805902yc.LIZ() || privacyManagerLiveSettingFragment.u) {
                                View view_$_findCachedViewById2 = this.LIZ._$_findCachedViewById(R.id.l_a_res_0x7f0a52d8);
                                if (view_$_findCachedViewById2 == null) {
                                    return;
                                }
                                view_$_findCachedViewById2.setVisibility(0);
                                return;
                            }
                        }
                        View view_$_findCachedViewById3 = this.LIZ._$_findCachedViewById(R.id.l_a_res_0x7f0a52d8);
                        if (view_$_findCachedViewById3 != null) {
                            view_$_findCachedViewById3.setVisibility(8);
                        }
                    }
                });
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.l_o_res_0x7f0a5320);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.l___res_0x7f0a52d7);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, this);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.l_a_res_0x7f0a52d8);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, this);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.l_r_res_0x7f0a5323);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, this);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.mdq);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, this);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.may);
        if (view_$_findCachedViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, this);
        }
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.zub);
        if ((view_$_findCachedViewById8 instanceof ButtonTitleBar) && (buttonTitleBar = (ButtonTitleBar) view_$_findCachedViewById8) != null) {
            buttonTitleBar.setOnTitleBarClickListener(this);
        }
        if (!this.v) {
            this.v = true;
            FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.xy1);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            }
            c2397761Imx.landingFromSearch(this, frameLayout, intent);
        }
    }

    public static void wV(final PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment, View view) {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        privacyManagerLiveSettingFragment.getClass();
        String simpleName = null;
        if (view != null) {
            int id = view.getId();
            boolean z4 = true;
            if (id == R.id.l_o_res_0x7f0a5320) {
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null) {
                    Context context = view.getContext();
                    int i2 = privacyManagerLiveSettingFragment.d;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                i = privacyManagerLiveSettingFragment.j;
                            } else {
                                i = privacyManagerLiveSettingFragment.k;
                            }
                        } else {
                            i = privacyManagerLiveSettingFragment.h;
                        }
                    } else {
                        i = privacyManagerLiveSettingFragment.j;
                    }
                    liveService.handleShowLinkDistributionSetting(context, i, "privacy_settings", Boolean.TRUE, new InterfaceC310590Bzi() { // from class: X.0W2W
                        @Override // X.InterfaceC310590Bzi
                        public final void onStatusChanged(int i3) {
                            int i4;
                            PrivacyManagerLiveSettingFragment privacyManagerLiveSettingFragment2 = this.LIZ;
                            if (i3 == privacyManagerLiveSettingFragment2.h) {
                                i4 = 1;
                            } else if (i3 == privacyManagerLiveSettingFragment2.k) {
                                i4 = 2;
                            } else {
                                i4 = 0;
                            }
                            if (!privacyManagerLiveSettingFragment2.f.isLoading()) {
                                privacyManagerLiveSettingFragment2.e.LIZLLL(0L);
                                privacyManagerLiveSettingFragment2.g = new Pair<>("linkmic_delegate_setting", Integer.valueOf(i4));
                                privacyManagerLiveSettingFragment2.f.sendRequest("linkmic_delegate_setting", Integer.valueOf(i4));
                            }
                        }
                    });
                }
            } else if (id == R.id.l___res_0x7f0a52d7) {
                PrivacySettingExplainTextSettings.LIZ.getClass();
                SpannableString spannableString = new SpannableString(PrivacySettingExplainTextSettings.LIZ().getGamecpDownloadTips());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0W2X
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        ILiveService liveService2 = TTLiveService.getLiveService();
                        if (liveService2 != null) {
                            liveService2.openGameCPPlayerRankInstruction(this.a.getContext());
                        }
                    }
                }, spannableString.length() - 8, spannableString.length() - 1, 17);
                String string = privacyManagerLiveSettingFragment.getString(R.string.__res_0x7f117e17);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1464905hc c1464905hc = new C1464905hc(string);
                c1464905hc.LIZLLL = 0;
                String string2 = privacyManagerLiveSettingFragment.getString(R.string.__res_0x7f117e1d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c1464905hc.LIZLLL(string2);
                c1464905hc.LIZJ(R.drawable.__res_0x7f085848);
                c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                int i3 = privacyManagerLiveSettingFragment.q;
                if (i3 != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c1464905hc.LJIIJ = z3;
                if (i3 != 2) {
                    z4 = false;
                }
                c1464905hc.LJIIIZ = z4;
                c1464905hc.LIZJ = spannableString;
                c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(464);
                c1464905hc.LJI = new ALambdaS903S0100000_19(privacyManagerLiveSettingFragment, 593);
                C0W1G c0w1gLIZ = c1464905hc.LIZ();
                FragmentManager childFragmentManager = privacyManagerLiveSettingFragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                c0w1gLIZ.showDialog(childFragmentManager, "tag_gamecp_player_rank_dialog");
            } else if (id == R.id.l_a_res_0x7f0a52d8) {
                PrivacySettingExplainTextSettings.LIZ.getClass();
                SpannableString spannableString2 = new SpannableString(PrivacySettingExplainTextSettings.LIZ().getGamecpPropTips());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ClickableSpan() { // from class: X.0W2Y
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        ILiveService liveService2 = TTLiveService.getLiveService();
                        if (liveService2 != null) {
                            liveService2.openGameCPPlayerRankInstruction(this.a.getContext());
                        }
                    }
                }, spannableString2.length() - 8, spannableString2.length() - 1, 17);
                String string3 = privacyManagerLiveSettingFragment.getString(R.string.__res_0x7f117e19);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                C1464905hc c1464905hc2 = new C1464905hc(string3);
                c1464905hc2.LIZLLL = 0;
                String string4 = privacyManagerLiveSettingFragment.getString(R.string.__res_0x7f117e1d);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                c1464905hc2.LIZLLL(string4);
                c1464905hc2.LIZJ(R.drawable.__res_0x7f085848);
                c1464905hc2.LIZIZ(R.drawable.__res_0x7f084e59);
                c1464905hc2.LIZJ = spannableString2;
                int i4 = privacyManagerLiveSettingFragment.r;
                if (i4 != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1464905hc2.LJIIJ = z2;
                if (i4 != 2) {
                    z4 = false;
                }
                c1464905hc2.LJIIIZ = z4;
                c1464905hc2.LJII = AFLambdaS377S0000000_19.get$arr$(465);
                c1464905hc2.LJI = new ALambdaS903S0100000_19(privacyManagerLiveSettingFragment, 594);
                C0W1G c0w1gLIZ2 = c1464905hc2.LIZ();
                FragmentManager childFragmentManager2 = privacyManagerLiveSettingFragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
                c0w1gLIZ2.showDialog(childFragmentManager2, "tag_gamecp_player_rank_dialog");
            } else if (id == R.id.l_r_res_0x7f0a5323) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("request_page", "privacy_settings");
                if (privacyManagerLiveSettingFragment.l == 0) {
                    str = "on";
                } else {
                    str = "off";
                }
                eventMapBuilderNewBuilder.appendParam("status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_mutual_tag_select_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment", "com.ss.android.ugc.aweme.setting.ui.PrivacyManagerLiveSettingFragment", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerLiveSettingFragment__onClick$___twin___", "(Landroid/view/View;)V", "0");
                String string5 = privacyManagerLiveSettingFragment.getString(R.string.__res_0x7f117e22);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                C1464905hc c1464905hc3 = new C1464905hc(string5);
                PrivacySettingExplainTextSettings.LIZ.getClass();
                c1464905hc3.LIZIZ = PrivacySettingExplainTextSettings.LIZ().getLiveDistributeOnItemSettingText();
                c1464905hc3.LIZLLL = 0;
                String string6 = privacyManagerLiveSettingFragment.getString(R.string.__res_0x7f117e22);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                c1464905hc3.LIZLLL(string6);
                c1464905hc3.LIZJ(R.drawable.__res_0x7f08585d);
                c1464905hc3.LIZIZ(R.drawable.__res_0x7f084e59);
                int i5 = privacyManagerLiveSettingFragment.l;
                if (i5 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1464905hc3.LJIIJ = z;
                if (i5 != 0) {
                    z4 = false;
                }
                c1464905hc3.LJIIIZ = z4;
                c1464905hc3.LJII = AFLambdaS377S0000000_19.get$arr$(463);
                c1464905hc3.LJI = new ALambdaS903S0100000_19(privacyManagerLiveSettingFragment, 592);
                C0W1G c0w1gLIZ3 = c1464905hc3.LIZ();
                FragmentManager childFragmentManager3 = privacyManagerLiveSettingFragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager3, "getChildFragmentManager(...)");
                c0w1gLIZ3.showDialog(childFragmentManager3, "tag_live_distribute_dialog");
            } else if (id == R.id.mdq) {
                privacyManagerLiveSettingFragment.CV(false);
            } else if (id == R.id.may) {
                C0W03 c0w03 = new C0W03();
                FragmentActivity activity = privacyManagerLiveSettingFragment.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                    fragmentTransactionBeginTransaction.add(R.id.un6, c0w03, (String) null);
                    fragmentTransactionBeginTransaction.addToBackStack(null);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(privacyManagerLiveSettingFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PrivacyManagerLiveSettingFragment", "com_ss_android_ugc_aweme_setting_ui_PrivacyManagerLiveSettingFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32cd, viewGroup, false);
    }
}
