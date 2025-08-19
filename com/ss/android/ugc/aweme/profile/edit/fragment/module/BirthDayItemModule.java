package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.C00EA;
import X.C0XNL;
import X.C107W;
import X.C1174904bw;
import X.C1291604ul;
import X.C819510Vyc;
import X.C858660XfZ;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.BirthDayItemModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ChooseBirthdayDialog;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class BirthDayItemModule extends C107W {
    public boolean f = ComplianceServiceProvider.settingsService().isVerified();
    public boolean g;
    public boolean h;

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return true;
    }

    @Override // X.C107W
    public final void LJIIIZ() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        EventBusWrapper.register(this);
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1081
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                BirthDayItemModule birthDayItemModule = this.a;
                FragmentActivity activity = birthDayItemModule.LIZIZ().getActivity();
                if (birthDayItemModule.h && activity != null) {
                    if (!birthDayItemModule.g && !birthDayItemModule.f) {
                        DmtToast.makeNeutralToast(activity, R.string.__res_0x7f116f32).show();
                    } else {
                        birthDayItemModule.LIZ().LIZLLL();
                    }
                    birthDayItemModule.h = false;
                }
            }
        });
        LIZLLL().g.observe(LIZIZ().getViewLifecycleOwner(), new C1174904bw(new ALambdaS922S0100000_38(this, 669)));
    }

    @Subscribe
    public final void enterVerification(C1291604ul c1291604ul) {
        this.h = true;
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, BirthDayItemModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Subscribe
    public final void setUserBirthday(C819510Vyc setBirthdayEvent) {
        Intrinsics.checkNotNullParameter(setBirthdayEvent, "setBirthdayEvent");
        this.g = true;
        this.f = true;
        if (!setBirthdayEvent.LIZ) {
            ComplianceServiceProvider.settingsService().LIZJ("ProfileEditFragment setUserBirthday");
            ComplianceServiceProvider.settingsService().LJ(new C858660XfZ(TokenEnum.PROFILE_EDIT_PAGE_USER_BIRTHDAY_CHANGED).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.profile.edit.fragment.module.BirthDayItemModule.setUserBirthday.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f11019d));
        LIZJ().setHintText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.EDIT_BIRTHDAY));
        try {
            LIZJ().setRightText(LJIIL(user.getBirthdayHideLevel(), user.getBirthday()));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.bir1", "lous", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJII("edit_profile_birthday_show");
    }

    public static void LJIIJJI(BirthDayItemModule birthDayItemModule, View view) {
        String simpleName;
        birthDayItemModule.LJII("edit_profile_birthday_click");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            boolean z = true;
            if (curUser.getBirthdayHideLevel() != 1) {
                z = false;
            }
            String birthday = curUser.getBirthday();
            ChooseBirthdayDialog.Companion.getClass();
            final ChooseBirthdayDialog chooseBirthdayDialog = new ChooseBirthdayDialog(z, birthday);
            chooseBirthdayDialog.setPickCallback(new Function4<Boolean, Integer, Integer, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.profile.edit.fragment.module.BirthDayItemModule.onClick.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, Integer num2, Integer num3) {
                    boolean zBooleanValue = bool.booleanValue();
                    Integer num4 = num;
                    int iIntValue = num2.intValue();
                    Integer num5 = num3;
                    BirthDayItemModule birthDayItemModule2 = BirthDayItemModule.this;
                    ChooseBirthdayDialog chooseBirthdayDialog2 = chooseBirthdayDialog;
                    birthDayItemModule2.getClass();
                    Intrinsics.checkNotNull(num4);
                    Intrinsics.checkNotNull(num5);
                    GregorianCalendar gregorianCalendar = new GregorianCalendar(num4.intValue(), iIntValue - 1, num5.intValue());
                    if (Calendar.getInstance().getTimeInMillis() < gregorianCalendar.getTimeInMillis()) {
                        DmtToast.makeNeutralToast(birthDayItemModule2.LIZJ().getContext(), R.string.__res_0x7f110f49).show();
                    } else {
                        int i = Calendar.getInstance().get(1) - gregorianCalendar.get(1);
                        int i2 = Calendar.getInstance().get(2);
                        int i3 = Calendar.getInstance().get(5);
                        int i4 = gregorianCalendar.get(2);
                        int i5 = gregorianCalendar.get(5);
                        if (i2 < i4 || (i2 == i4 && i3 < i5)) {
                            i--;
                        }
                        String str = String.format(Locale.CHINA, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{num4, Integer.valueOf(iIntValue), num5}, 3));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        birthDayItemModule2.LIZ().e.setBirthday(str);
                        birthDayItemModule2.LIZ().e.setBirthdayHideLevel(zBooleanValue ? 1 : 0);
                        if (i < 14 && !birthDayItemModule2.f && C00EA.LIZ) {
                            chooseBirthdayDialog2.dismiss();
                            FragmentActivity activity = birthDayItemModule2.LIZIZ().getActivity();
                            if (activity != null) {
                                ComplianceServiceProvider.teenModeService().showGuideVerifyDialog(activity, null);
                            }
                        } else {
                            birthDayItemModule2.LIZ().LIZLLL();
                            chooseBirthdayDialog2.dismiss();
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            chooseBirthdayDialog.show(birthDayItemModule.LIZIZ().getChildFragmentManager(), "ChooseBirthdayDialog");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "edit_profile_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_birthday", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.BirthDayItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.BirthDayItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_BirthDayItemModule__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(birthDayItemModule.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.bir1", "com_ss_android_ugc_aweme_profile_edit_fragment_module_BirthDayItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final String LJIIL(int i, String str) {
        List listEmptyList;
        if (str != null && str.length() != 0) {
            if (i == 1) {
                return LJ(R.string.__res_0x7f110e01);
            }
            List<String> listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SERVER).split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            if (strArr.length == 3) {
                String str2 = String.format(Locale.CHINA, "%d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(Integer.parseInt(strArr[0])), Integer.valueOf(Integer.parseInt(strArr[1])), Integer.valueOf(Integer.parseInt(strArr[2]))}, 3));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            }
            throw new NumberFormatException("Date format as year-month-day");
        }
        return "";
    }
}
