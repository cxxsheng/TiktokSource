package com.ss.android.ugc.aweme.notification.fragment;

import X.C157D;
import X.C15AD;
import X.C15AJ;
import X.C15AO;
import X.C15AU;
import X.C1728470uyI;
import X.C1740710vI2;
import X.C1867490yaW;
import X.C1867580yaf;
import X.C1E64;
import X.C205115157u;
import X.C205153159g;
import X.C2279821E5h;
import X.C2279871E5m;
import X.InterfaceC1713600uaJ;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC20463214vT;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.experiment.GeneralNoticeCompactStyleExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.ImRipsInflaterProvider2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.notification.sidebar.preload.GeneralNoticeListPreloadHelper;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class GeneralNoticeRipsFragment extends AmeBaseFragment implements InterfaceC20463214vT, C1E64, InterfaceC1721500un3, DI {
    public static final C15AO j;
    public static final /* synthetic */ KProperty<Object>[] k;
    public static final int l;

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy<Float> f11451m;
    public final C2279871E5m c;
    public final RipsScene d;
    public final InterfaceC1713600uaJ e;
    public final ReadOnlyProperty f;
    public View g;
    public final C15AD h;

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/notification/fragment/GeneralNoticeRipsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GeneralNoticeRipsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.e;
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return this.c;
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return this.d;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName(this.h.LIZIZ);
        return analysis;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Lazy lazy = GeneralNoticeListPreloadHelper.LIZ;
        GeneralNoticeListPreloadHelper.LIZIZ(this.h.LJII);
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // X.C1E64
    public final Context provideContext() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.InterfaceC20463214vT
    public final C15AU getAdapter() {
        IGeneralNoticeContentApi iGeneralNoticeContentApi = (IGeneralNoticeContentApi) this.f.getValue(this, k[0]);
        if (iGeneralNoticeContentApi != null) {
            return iGeneralNoticeContentApi.getAdapter();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImmersionBar.with(activity).destroy();
        }
        EventBusWrapper.post(new Object() { // from class: X.1579
        });
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C157D socialNotice = platformAbility.getSocialNotice();
        int i = this.h.LIZJ;
        platformAbility.getPerfOpt().LJJJJ();
        socialNotice.LJJJJL(i, 1);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15AO] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralNoticeRipsFragment.class, "mGeneralNoticeContentApi", "getMGeneralNoticeContentApi()Lcom/ss/android/ugc/aweme/notification/general/view/rips/api/IGeneralNoticeContentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
        j = new Object() { // from class: X.15AO
        };
        l = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 20.0f);
        f11451m = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(524));
    }

    public GeneralNoticeRipsFragment() {
        C2279871E5m c2279871E5m = new C2279871E5m();
        this.c = c2279871E5m;
        this.d = RipsScene.SessionList;
        C2279821E5h c2279821E5h = c2279871E5m.LIZ.LIZLLL;
        this.e = c2279821E5h;
        this.f = c2279821E5h.LJI(this, IGeneralNoticeContentApi.class, null);
        this.h = new C15AD();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b9333", (String) null);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        HashMap<String, String> map = C1867580yaf.LIZ;
        C1867490yaW c1867490yaW = C1867580yaf.LIZIZ;
        if (c1867490yaW.LIZ > 0) {
            c1867490yaW.LIZIZ = System.currentTimeMillis();
        } else {
            if (ActivityStack.getActivityStack().length > 1) {
                return;
            }
            c1867490yaW.LIZ = System.currentTimeMillis();
            c1867490yaW.LIZIZ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intent intent;
        int intExtra;
        Integer num;
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c.clean();
        C2279871E5m c2279871E5m = this.c;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        c2279871E5m.LIZJ(new ImRipsInflaterProvider2(contextRequireContext, c2279871E5m));
        long jCurrentTimeMillis = System.currentTimeMillis();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        if (intent == null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        } else {
            String stringExtra = intent.getStringExtra("enter_from");
            if (stringExtra == null) {
                stringExtra = "";
            }
            C15AD c15ad = this.h;
            if (stringExtra.length() == 0) {
                stringExtra = "message";
            }
            c15ad.getClass();
            c15ad.LIZIZ = stringExtra;
            this.h.LIZJ = intent.getIntExtra("from_where", -1);
            this.h.LIZLLL = intent.getBooleanExtra("hide_back_unread_count", false);
            this.h.LJFF = intent.getStringExtra("notice_name");
            this.h.LJI = intent.getIntExtra("unRead_message_count", 0);
            this.h.LJII = intent.getLongExtra("side_bar_notice_preload_key", 0L);
            int intExtra2 = intent.getIntExtra("show_type", 0);
            int i = this.h.LIZJ;
            if (i > 1000 && (num = C205115157u.LIZ.get(Integer.valueOf(i - 1000))) != null && (iIntValue = num.intValue()) > 0 && intExtra2 == 2) {
                this.h.LJI += iIntValue;
            }
            C15AD c15ad2 = this.h;
            if (!Intrinsics.areEqual(c15ad2.LIZIZ, "homepage_navigation") && !Intrinsics.areEqual(this.h.LIZIZ, "notification_navigation") && !Intrinsics.areEqual(this.h.LIZIZ, "personal_homepage") && !Intrinsics.areEqual(this.h.LIZIZ, "personal_navigation")) {
                Integer num2 = C205115157u.LIZIZ.get(Integer.valueOf(this.h.LIZJ - 1000));
                if (num2 != null) {
                    intExtra = num2.intValue();
                } else {
                    intExtra = 0;
                }
            } else {
                intExtra = intent.getIntExtra("notice_demote_status", 0);
            }
            c15ad2.LJ = intExtra;
            this.h.LJIILIIL = intent.getBooleanExtra("notice_fold_item", false);
            this.h.LJIIIIZZ = Intrinsics.areEqual(intent.getStringExtra("can_set_dnd"), ProfileManager.VERSION);
            this.h.LJIIIZ = intent.getBooleanExtra("do_not_disturb", false);
            this.h.LJIIJ = intent.getStringExtra("session_id");
            this.h.LJIIJJI = intent.getStringExtra("notice_id");
            this.h.LJIIL = intent.getStringExtra("key_notice_scene");
            C15AD c15ad3 = this.h;
            intent.getBooleanExtra("key_hide_config", false);
            c15ad3.getClass();
            this.h.LJIILJJIL = getActivity();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evc);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(getContext());
        if (GeneralNoticeCompactStyleExperiment.LIZ(this.h.LIZIZ) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jw__res_0x7f0a4374)) != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060004));
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060123));
            }
        }
        C15AD c15ad4 = this.h;
        int i2 = c15ad4.LIZJ;
        if (i2 > 1000) {
            c15ad4.LIZ = i2 - 1000;
            int[] iArr = {i2 - 1000};
            NoticeManager.LIZ("GeneralNoticeRipsFragment_clearUnreadCount", Arrays.copyOf(iArr, iArr.length));
            for (int i3 : iArr) {
                IMLog2.INSTANCE.getDelegate().logPostUnread(i3, 0, "GeneralNoticeFragment clearUnreadCount");
                EventBusWrapper.post(new NotificationIndicator("GeneralNoticeRipsFragment_clearUnreadCount", i3, 0));
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getAwemeMain().Y() && C205153159g.LIZ(this.h.LIZIZ)) {
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "clearUnreadCount", null);
                platformAbility.getAwemeMain().c0();
            }
            platformAbility.getInnerPush().LJFF();
            HashMap<String, String> map = C1867580yaf.LIZ;
            C1867580yaf.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "GeneralNoticeFragment_onViewCreated");
            RipsDslKt.scopedData(this, null, new ALambdaS925S0100000_41(this, 63));
            RipsDslKt.attach(this, null, new ALambdaS872S0100000_41(this, 195));
            IMLog2.LJIIJ(IMModuleTag.GENERAL_NOTICE, "GeneralNoticeRipsFragment onViewCreated", null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData error,cause mType is illegal:");
        sb.append(this.h);
        sb.append(".mType");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = C15AJ.LIZ;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        View viewLIZ = C15AJ.LIZ(activity, R.layout.__res_0x7f0d0549, new ALambdaS526S0200000_1(inflater, viewGroup, 44));
        HashMap<String, String> map = C1867580yaf.LIZ;
        C1867580yaf.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "GeneralNoticeFragment_onCreateView");
        return viewLIZ;
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
