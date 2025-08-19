package com.ss.android.ugc.aweme.mobile.v3.ui;

import X.AbstractC819390VyQ;
import X.C0XNL;
import X.C10QB;
import X.C1291604ul;
import X.C819330VyK;
import X.C819510Vyc;
import X.C819580Vyj;
import X.C858660XfZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS707S0100000_19;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import androidx.gridlayout.widget.GridLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mobile.EditProfileActivityV3;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.service.flavor.DefaultProfileFlavorService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes13.dex */
public final class EditGenderAndAgeAfterLoginFragment extends AbstractC819390VyQ implements View.OnClickListener {
    public String k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f11354m;
    public Integer n;
    public ChooseBirthDayDialogForLogin o;
    public boolean q;
    public boolean r;
    public boolean x;
    public Map<Integer, View> j = new LinkedHashMap();
    public boolean p = ComplianceServiceProvider.settingsService().isVerified();
    public final List<Integer> s = CollectionsKt__CollectionsKt.mutableListOf(14, 18, 24, 31, 41, 51, 0);

    /* renamed from: t, reason: collision with root package name */
    public final List<Integer> f11355t = CollectionsKt__CollectionsKt.mutableListOf(0, 14, 18, 24, 31, 41, 51);
    public final List<Integer> u = CollectionsKt__CollectionsKt.mutableListOf(0, -1, 0, 0, 0, 0, 0);
    public final List<Integer> v = CollectionsKt__CollectionsKt.mutableListOf(0, 1, 1, 1, 1, 1, 1);
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 532));
    public final int y = R.layout.__res_0x7f0d2aa4;

    @Override // X.AbstractC819390VyQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mobile/v3/ui/EditGenderAndAgeAfterLoginFragment";
    }

    @Override // X.AbstractC819390VyQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EditGenderAndAgeAfterLoginFragment";
    }

    @Override // X.AbstractC819390VyQ
    public final int getLayoutId() {
        return this.y;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        ChooseBirthDayDialogForLogin chooseBirthDayDialogForLogin = this.o;
        if (chooseBirthDayDialogForLogin != null) {
            chooseBirthDayDialogForLogin.dismiss();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.q && getActivity() != null) {
            if (!this.r && !this.p) {
                DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f116f32).show();
                this.l = null;
                this.k = null;
                xV();
            } else {
                xV();
            }
            this.q = false;
        }
    }

    public final void EV() {
        boolean z = true;
        if (!_$_findCachedViewById(R.id.glo).isSelected() && !_$_findCachedViewById(R.id.gln).isSelected() && this.l == null && StringsKt__StringsKt.trim((CharSequence) ((DmtTextView) _$_findCachedViewById(R.id.gky)).getText().toString()).toString().length() <= 0) {
            z = false;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.y9q);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setClickable(false);
        }
        CompoundButton compoundButton = (CompoundButton) _$_findCachedViewById(R.id.y9q);
        if (compoundButton != null) {
            compoundButton.setChecked(false);
        }
        this.x = false;
        TextView textView = (TextView) _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e);
        textView.setEnabled(z);
        C10QB.LIZIZ.updateProfileActionBtnStyle(textView, z);
    }

    @Override // X.AbstractC819390VyQ
    public final void saveProfile() {
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            return;
        }
        C819580Vyj c819580VyjLIZ = C819330VyK.LIZ(getActivity());
        if (_$_findCachedViewById(R.id.gln).isSelected()) {
            c819580VyjLIZ.LIZLLL = "2";
            c819580VyjLIZ.LJIIIIZZ = 1;
        } else if (_$_findCachedViewById(R.id.glo).isSelected()) {
            c819580VyjLIZ.LIZLLL = ProfileManager.VERSION;
            c819580VyjLIZ.LJIIIIZZ = 1;
        }
        String str = this.k;
        if (str != null) {
            c819580VyjLIZ.LIZIZ = str;
            c819580VyjLIZ.LIZJ = 1;
        }
        Integer num = this.l;
        if (num != null) {
            c819580VyjLIZ.LJIIIZ = num.intValue() + 1;
        }
        UserPresenter userPresenter = this.g;
        if (userPresenter != null) {
            userPresenter.updateUserInfo(c819580VyjLIZ.LIZ());
        }
    }

    @Override // X.AbstractC819390VyQ
    public final void wV() {
        if (!this.x) {
            super.wV();
            return;
        }
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null) {
            editProfileActivityV3ZV.Z3(getString(R.string.__res_0x7f115dd2), true);
        }
        String str = C819330VyK.LIZ(getActivity()).LJI;
        if (str == null) {
            str = "";
        }
        try {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            super.wV();
            ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(new ALambdaS94S1200000_12(this, str, activity, 30));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mob4.v3.ui.edi25", "afususu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Subscribe
    public final void enterVerification(C1291604ul c1291604ul) {
        this.q = true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            FV(this, view);
        } else {
            OperateMonitor.onClick(view, EditGenderAndAgeAfterLoginFragment.class.getName());
            FV(this, view);
        }
    }

    public static int IV(Calendar calendar) {
        int i = Calendar.getInstance().get(1) - calendar.get(1);
        int i2 = Calendar.getInstance().get(2);
        int i3 = Calendar.getInstance().get(5);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        if (i2 < i4 || (i2 == i4 && i3 < i5)) {
            return i - 1;
        }
        return i;
    }

    public final void JV(View view) {
        Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) _$_findCachedViewById(R.id.j2s)).iterator();
        while (it.hasNext()) {
            it.next().setSelected(false);
        }
        view.setSelected(true);
        this.l = Integer.valueOf(SequencesKt___SequencesKt.indexOf(ViewGroupKt.getChildren((ViewGroup) _$_findCachedViewById(R.id.j2s)), view));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe
    public final void setUserBirthday(C819510Vyc setBirthdayEvent) {
        Intrinsics.checkNotNullParameter(setBirthdayEvent, "setBirthdayEvent");
        this.r = true;
        this.p = true;
        if (!setBirthdayEvent.LIZ) {
            ComplianceServiceProvider.settingsService().LIZJ("EditGenderAndAgeAfterLoginFragment setUserBirthday");
            ComplianceServiceProvider.settingsService().LJ(new C858660XfZ(TokenEnum.PROFILE_EDIT_PAGE_USER_BIRTHDAY_CHANGED).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment.setUserBirthday.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
    }

    @Override // X.AbstractC819390VyQ, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Integer num = this.l;
        if (num != null) {
            outState.putInt("save_state_age_level", num.intValue());
        }
        Integer num2 = this.f11354m;
        if (num2 != null) {
            outState.putInt("save_state_age_level", num2.intValue());
        }
        String string = ((DmtTextView) _$_findCachedViewById(R.id.gk0)).getText().toString();
        int i = 1;
        if (string.length() > 0) {
            outState.putString("save_state_birthday", string);
        }
        if (_$_findCachedViewById(R.id.gln).isSelected()) {
            i = 0;
        } else if (!_$_findCachedViewById(R.id.glo).isSelected()) {
            i = -1;
        }
        outState.putInt("save_state_gender", i);
        super.onSaveInstanceState(outState);
    }

    public final void GV(final int i) {
        ScrollView scrollView;
        if (!isAdded()) {
            return;
        }
        ChooseBirthDayDialogForLogin chooseBirthDayDialogForLogin = this.o;
        if (chooseBirthDayDialogForLogin != null) {
            chooseBirthDayDialogForLogin.dismiss();
        }
        ChooseBirthDayDialogForLogin.Companion.getClass();
        final ChooseBirthDayDialogForLogin chooseBirthDayDialogForLogin2 = new ChooseBirthDayDialogForLogin();
        this.o = chooseBirthDayDialogForLogin2;
        chooseBirthDayDialogForLogin2.show(getParentFragmentManager(), "EditGenderAndAgeAfterLoginFragment");
        _$_findCachedViewById(R.id.pdp).setVisibility(0);
        if (((Boolean) this.w.getValue()).booleanValue() && (scrollView = (ScrollView) _$_findCachedViewById(R.id.uz0)) != null) {
            scrollView.smoothScrollTo(0, 0);
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        if (i < this.s.size() - 1 && i >= 0) {
            calendar.set(1, calendar.get(1) - this.s.get(i).intValue());
            calendar.add(5, this.v.get(i).intValue());
            chooseBirthDayDialogForLogin2.setDialogStartDate(calendar);
        }
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar2.set(1, calendar2.get(1) - this.f11355t.get(i).intValue());
        calendar2.add(5, this.u.get(i).intValue());
        chooseBirthDayDialogForLogin2.setDialogEndDate(calendar2);
        chooseBirthDayDialogForLogin2.setDialogDefaultDate(calendar2.getTime());
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        chooseBirthDayDialogForLogin2.setPickCallback(new Function4<Boolean, Integer, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment$displayBirthdayDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, Integer num2, Integer num3) {
                bool.booleanValue();
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                int iIntValue3 = num3.intValue();
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iIntValue, iIntValue2 - 1, iIntValue3);
                if (Calendar.getInstance().getTimeInMillis() < gregorianCalendar.getTimeInMillis()) {
                    if (this.this$0.getActivity() != null) {
                        DmtToast.makeNeutralToast(this.this$0.getActivity(), R.string.__res_0x7f110f49).show();
                    }
                } else {
                    EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment = this.this$0;
                    editGenderAndAgeAfterLoginFragment.getClass();
                    editGenderAndAgeAfterLoginFragment.n = Integer.valueOf(EditGenderAndAgeAfterLoginFragment.IV(gregorianCalendar));
                    EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment2 = this.this$0;
                    String str = String.format(Locale.CHINA, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    editGenderAndAgeAfterLoginFragment2.k = str;
                    TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.gk0);
                    String str2 = String.format(Locale.CHINA, "%04d年%02d月%02d日", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView.setText(str2);
                    this.this$0.f11354m = Integer.valueOf(i);
                    booleanRef.element = true;
                    chooseBirthDayDialogForLogin2.dismiss();
                    this.this$0.HV("bio_sub_panel_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender_age"), TuplesKt.to("click_type", "confirm")));
                }
                return Unit.INSTANCE;
            }
        });
        chooseBirthDayDialogForLogin2.setDismissCallback(new ALambdaS529S0200000_4(this, booleanRef, 87));
        HV("bio_sub_panel_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender_age")));
    }

    /* JADX WARN: Type inference failed for: r0v97, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v99, types: [T, java.lang.String] */
    @Override // X.AbstractC819390VyQ
    public final void AV(Bundle bundle) {
        View view_$_findCachedViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        EventBusWrapper.register(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.glo), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gln), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gk0), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2h3_res_0x7f0ab94e), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gky), this);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(getString(R.string.__res_0x7f116f79), getString(R.string.__res_0x7f116f7a), getString(R.string.__res_0x7f116f7b), getString(R.string.__res_0x7f116f7c), getString(R.string.__res_0x7f116f7d), getString(R.string.__res_0x7f116f7e), getString(R.string.__res_0x7f116f7f));
        int size = listMutableListOf.size();
        for (int i = 0; i < size; i++) {
            GridLayout.LayoutParams layoutParams4 = new GridLayout.LayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams4).width = 0;
            if (((Boolean) this.w.getValue()).booleanValue()) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).height = PandaViewUtils.LJIIL(38.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams4).height = PandaViewUtils.LJIIL(47.0f);
            }
            int i2 = i % 2;
            layoutParams4.columnSpec = GridLayout.spec(i2, 1, 1.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = PandaViewUtils.LJIIL(8.0f);
            if (i2 == 0) {
                layoutParams4.setMarginEnd(PandaViewUtils.LJIIL(7.0f));
            }
            TextView textView = new TextView(getContext());
            textView.setText((CharSequence) listMutableListOf.get(i));
            textView.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f0850ef));
            textView.setTextColor(ContextCompat.getColorStateList(textView.getContext(), R.color.__res_0x7f061609));
            textView.setGravity(17);
            textView.setTextSize(2, 15.0f);
            textView.setSelected(false);
            ((ViewGroup) _$_findCachedViewById(R.id.j2s)).addView(textView, layoutParams4);
        }
        Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) _$_findCachedViewById(R.id.j2s)).iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(it.next(), new ACListenerS42S0100000_4(this, 428));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (DefaultProfileFlavorService.LIZ().isCurrentAppCallOnAdapted()) {
            callScope.getCallResult().value = C10QB.LIZIZ.getEnterAwemeText();
            callScope.setHasMatched(true);
        }
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = getString(R.string.__res_0x7f112b6f);
        }
        textView2.setText((CharSequence) callScope.getCallResult().value);
        C10QB c10qb = C10QB.LIZIZ;
        c10qb.adaptProfileActionBtnStyle(getContext(), textView2);
        c10qb.setBirthdayPageTitle((TextView) _$_findCachedViewById(R.id.gk1));
        _$_findCachedViewById(R.id.y9n).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.y9q), new ACListenerS40S0100000_2(this, 3192));
        if (((Boolean) this.w.getValue()).booleanValue()) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.gk_);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(8);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.gk__res_0x7f0a2ec4);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(8);
            }
            EditProfileActivityV3 editProfileActivityV3ZV = zV();
            if (editProfileActivityV3ZV != null) {
                String string = getString(R.string.__res_0x7f116f83);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                editProfileActivityV3ZV.c4(string);
            }
            int iLJIIL = PandaViewUtils.LJIIL(20.0f);
            int iLJIIL2 = PandaViewUtils.LJIIL(24.0f);
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.gkv);
            ViewGroup.LayoutParams layoutParams5 = null;
            if (view_$_findCachedViewById4 != null) {
                layoutParams = view_$_findCachedViewById4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(iLJIIL);
                marginLayoutParams.topMargin = iLJIIL2;
            }
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.glp);
            int iLJIIL3 = PandaViewUtils.LJIIL(14.0f);
            if (view_$_findCachedViewById5 != null) {
                layoutParams2 = view_$_findCachedViewById5.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart(iLJIIL);
                marginLayoutParams2.topMargin = iLJIIL3;
            }
            CV(iLJIIL, _$_findCachedViewById(R.id.pdp));
            CV(iLJIIL, _$_findCachedViewById(R.id.piw));
            CV(iLJIIL, _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e));
            CV(iLJIIL, _$_findCachedViewById(R.id.j2s));
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.piw);
            if (view_$_findCachedViewById6 != null && (layoutParams3 = view_$_findCachedViewById6.getLayoutParams()) != null) {
                layoutParams3.height = PandaViewUtils.LJIIL(38.0f);
            }
            View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.gk2);
            if (view_$_findCachedViewById7 != null) {
                layoutParams5 = view_$_findCachedViewById7.getLayoutParams();
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.bottomMargin = PandaViewUtils.LJIIL(20.0f);
            }
        }
        if (bundle != null) {
            this.l = Integer.valueOf(bundle.getInt("save_state_age_level"));
            String string2 = bundle.getString("save_state_birthday");
            Integer numValueOf = Integer.valueOf(bundle.getInt("save_state_gender"));
            if (string2 != null) {
                this.f11354m = this.l;
            }
            Integer num = this.l;
            if (num != null) {
                int iIntValue = num.intValue();
                ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.j2s);
                if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, iIntValue)) != null) {
                    JV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
                View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.pdp);
                if (view_$_findCachedViewById8 != null) {
                    view_$_findCachedViewById8.setVisibility(0);
                }
            }
            int iIntValue2 = numValueOf.intValue();
            if (iIntValue2 == 1) {
                View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.glo);
                if (view_$_findCachedViewById9 != null) {
                    view_$_findCachedViewById9.callOnClick();
                }
            } else if (iIntValue2 == 0 && (view_$_findCachedViewById = _$_findCachedViewById(R.id.gln)) != null) {
                view_$_findCachedViewById.callOnClick();
            }
            if (string2 != null) {
                TextView textView3 = (TextView) _$_findCachedViewById(R.id.gk0);
                if (textView3 != null) {
                    textView3.setText(string2);
                }
                TextView textView4 = (TextView) _$_findCachedViewById(R.id.gky);
                if (textView4 != null) {
                    textView4.setText(string2);
                }
            }
        }
        EV();
        HV("set_bio_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender_age")));
    }

    public static void CV(int i, View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
        }
    }

    public final void HV(String str, HashMap<String, String> map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
        eventMapBuilderNewBuilder.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment", "com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment", "mobEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void FV(final EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment, View view) {
        String simpleName;
        int iIntValue;
        editGenderAndAgeAfterLoginFragment.getClass();
        if (view != null && !NoDoubleClickUtils.LIZ(view, 500L)) {
            int id = view.getId();
            if (id == R.id._2h3_res_0x7f0ab94e) {
                Integer num = editGenderAndAgeAfterLoginFragment.n;
                int iIntValue2 = 100;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 100;
                }
                Integer num2 = editGenderAndAgeAfterLoginFragment.l;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                if (!editGenderAndAgeAfterLoginFragment.p && (iIntValue < 14 || iIntValue2 == 0)) {
                    FragmentActivity activity = editGenderAndAgeAfterLoginFragment.getActivity();
                    if (activity != null) {
                        ComplianceServiceProvider.teenModeService().showGuideVerifyDialog(activity, new ADListenerS707S0100000_19(editGenderAndAgeAfterLoginFragment, 14));
                    }
                } else {
                    editGenderAndAgeAfterLoginFragment.xV();
                }
            } else if (id == R.id.glo) {
                editGenderAndAgeAfterLoginFragment._$_findCachedViewById(R.id.gln).setSelected(false);
                editGenderAndAgeAfterLoginFragment._$_findCachedViewById(R.id.glo).setSelected(true);
                editGenderAndAgeAfterLoginFragment.EV();
                editGenderAndAgeAfterLoginFragment.HV("click_bio", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender")));
            } else if (id == R.id.gln) {
                editGenderAndAgeAfterLoginFragment._$_findCachedViewById(R.id.gln).setSelected(true);
                editGenderAndAgeAfterLoginFragment._$_findCachedViewById(R.id.glo).setSelected(false);
                editGenderAndAgeAfterLoginFragment.EV();
                editGenderAndAgeAfterLoginFragment.HV("click_bio", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender")));
            } else if (id == R.id.gk0) {
                Integer num3 = editGenderAndAgeAfterLoginFragment.l;
                if (num3 != null) {
                    editGenderAndAgeAfterLoginFragment.GV(num3.intValue());
                }
                editGenderAndAgeAfterLoginFragment.HV("click_bio", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "age")));
            } else if (id == R.id.gky) {
                if (editGenderAndAgeAfterLoginFragment.isAdded()) {
                    ChooseBirthDayDialogForLogin chooseBirthDayDialogForLogin = editGenderAndAgeAfterLoginFragment.o;
                    if (chooseBirthDayDialogForLogin != null) {
                        chooseBirthDayDialogForLogin.dismiss();
                    }
                    ChooseBirthDayDialogForLogin.Companion.getClass();
                    final ChooseBirthDayDialogForLogin chooseBirthDayDialogForLogin2 = new ChooseBirthDayDialogForLogin();
                    editGenderAndAgeAfterLoginFragment.o = chooseBirthDayDialogForLogin2;
                    chooseBirthDayDialogForLogin2.show(editGenderAndAgeAfterLoginFragment.getParentFragmentManager(), "EditGenderAndAgeAfterLoginFragment");
                    chooseBirthDayDialogForLogin2.setDialogDefaultDate(Calendar.getInstance().getTime());
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    chooseBirthDayDialogForLogin2.setPickCallback(new Function4<Boolean, Integer, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment$displayBirthdayDialogForPlan3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num4, Integer num5, Integer num6) {
                            bool.booleanValue();
                            int iIntValue3 = num4.intValue();
                            int iIntValue4 = num5.intValue();
                            int iIntValue5 = num6.intValue();
                            GregorianCalendar gregorianCalendar = new GregorianCalendar(iIntValue3, iIntValue4 - 1, iIntValue5);
                            if (Calendar.getInstance().getTimeInMillis() < gregorianCalendar.getTimeInMillis()) {
                                if (this.this$0.getActivity() != null) {
                                    DmtToast.makeNeutralToast(this.this$0.getActivity(), R.string.__res_0x7f110f49).show();
                                }
                            } else {
                                EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment2 = this.this$0;
                                editGenderAndAgeAfterLoginFragment2.getClass();
                                editGenderAndAgeAfterLoginFragment2.n = Integer.valueOf(EditGenderAndAgeAfterLoginFragment.IV(gregorianCalendar));
                                EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment3 = this.this$0;
                                String str = String.format(Locale.CHINA, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5)}, 3));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                editGenderAndAgeAfterLoginFragment3.k = str;
                                TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.gky);
                                String str2 = String.format(Locale.CHINA, "%04d年%02d月%02d日", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5)}, 3));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                textView.setText(str2);
                                booleanRef.element = true;
                                chooseBirthDayDialogForLogin2.dismiss();
                                this.this$0.EV();
                                this.this$0.HV("bio_sub_panel_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender_age"), TuplesKt.to("click_type", "confirm")));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    chooseBirthDayDialogForLogin2.setDismissCallback(new ALambdaS529S0200000_4(booleanRef, editGenderAndAgeAfterLoginFragment, 88));
                    editGenderAndAgeAfterLoginFragment.HV("bio_sub_panel_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "gender_age")));
                }
                editGenderAndAgeAfterLoginFragment.HV("click_bio", MapsKt__MapsKt.hashMapOf(TuplesKt.to("bio_type", "age")));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(editGenderAndAgeAfterLoginFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mob4.v3.ui.edi25", "com_ss_android_ugc_aweme_mobile_v3_ui_EditGenderAndAgeAfterLoginFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC819390VyQ, X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(toast, "toast");
        super.onUserInfoReviewResult(i, user, toast, z, i2);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("bio_type", "gender_age");
        String str = "0";
        if (i == 2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("status", obj);
        HV("set_bio_response", MapsKt__MapsKt.hashMapOf(pairArr));
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = TuplesKt.to("bio_type", "gender_age");
        if (i == 2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr2[1] = TuplesKt.to("status", obj2);
        CompoundButton compoundButton = (CompoundButton) _$_findCachedViewById(R.id.y9q);
        if (compoundButton != null && compoundButton.isChecked()) {
            str = ProfileManager.VERSION;
        }
        pairArr2[2] = TuplesKt.to("is_select", str);
        HV("set_bio_result", MapsKt__MapsKt.hashMapOf(pairArr2));
    }
}
