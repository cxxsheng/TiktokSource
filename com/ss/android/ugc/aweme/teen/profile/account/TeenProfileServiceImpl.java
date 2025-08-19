package com.ss.android.ugc.aweme.teen.profile.account;

import X.C1298460jmj;
import X.C1304890jx6;
import X.C1305550jyA;
import X.C1305620jyH;
import X.C1307860k1t;
import X.C384100Euz;
import X.C515500K3l;
import X.C515510K3m;
import X.InterfaceC1232904lI;
import X.InterfaceC1298450jmi;
import X.InterfaceC1304910jx8;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenBottomConfirmFragment;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.teen.profile.author.TeenProfileAuthorFragment;
import com.ss.android.ugc.aweme.teen.profile.util.ProfileSubscribeAndBlockHelper;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProfileServiceImpl implements ITeenProfileService {
    public static volatile TeenProfileServiceImpl LIZ;

    public static TeenProfileServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (TeenProfileServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenProfileServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final Class<? extends TeenAmeBaseFragment> LIZ() {
        return C1307860k1t.class;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final Class<? extends TeenAmeBaseFragment> LJIIIIZZ() {
        return TeenProfileAuthorFragment.class;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final boolean LIZLLL() {
        C515500K3l c515500K3l = C1304890jx6.LIZ;
        return C1304890jx6.LJ;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final void addNitaView() {
        Nita.INSTANCE.addNitaView(new AbsGlobalNitaView() { // from class: X.0jxZ
            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d36a9};
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "TeenProfileNitaView";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                return NitaFullInflaterFactory.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final void preloadNitaView() {
        Nita.INSTANCE.preCreateView("TeenProfileNitaView", 1, null);
    }

    public static ITeenProfileService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenProfileService.class, false);
        if (serviceFromMap != null) {
            return (ITeenProfileService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final void init() {
        C515500K3l c515500K3l;
        C515500K3l c515500K3l2 = C1304890jx6.LIZ;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c515500K3l = C515510K3m.LIZ;
            C515500K3l c515500K3l3 = (C515500K3l) settingsManager.getValueSafely("teen_profile_edit_guide_config", C515500K3l.class, c515500K3l);
            if (c515500K3l3 != null) {
                c515500K3l = c515500K3l3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.tee43", "g", "java/lang/Exception", ProfileManager.VERSION);
            c515500K3l = C515510K3m.LIZ;
        }
        C1304890jx6.LIZ = c515500K3l;
        List<Long> listLIZIZ = c515500K3l.LIZIZ();
        if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
            C1304890jx6.LIZJ = listLIZIZ;
        }
        InterfaceC1298450jmi interfaceC1298450jmi = new InterfaceC1298450jmi() { // from class: X.0jvs
            @Override // X.InterfaceC1298450jmi
            public void onEvent(String eventName, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                params.put("minor_mode_type", ComplianceServiceProvider.teenModeService().getMinorModeTypeStr());
                String str = ProfileManager.VERSION;
                params.put("is_teen_mode", ProfileManager.VERSION);
                if (C1295300jhd.LIZ()) {
                    if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation != 2) {
                        str = "0";
                    }
                    params.put("is_pad_landscape", str);
                }
            }
        };
        ArrayList<InterfaceC1298450jmi> arrayList = C1298460jmj.LIZIZ;
        if (!arrayList.contains(interfaceC1298450jmi)) {
            arrayList.add(interfaceC1298450jmi);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final void LIZJ() {
        String curUserId;
        int size;
        boolean z;
        C515500K3l c515500K3l = C1304890jx6.LIZ;
        if (!TeenModeEnterOptService.INSTANCE.isNewUserGuideLaunch() && !TeenModeServiceProxy.INSTANCE.isTerminalTeen() && ComplianceServiceProvider.teenModeService().isTeenModeON() && C1304890jx6.LIZ.LIZ() && !TeenInnerServiceProxy.INSTANCE.LJ()) {
            C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
            if (c1305620jyH.hasLogin()) {
                curUserId = c1305620jyH.getCurUserId();
            } else {
                curUserId = "device_teen_tag";
            }
            if (!Intrinsics.areEqual(curUserId, C1304890jx6.LJFF)) {
                C1304890jx6.LJ = false;
                C1304890jx6.LJFF = curUserId;
                long jLIZ = C384100Euz.LIZ(C1304890jx6.LIZ.LIZJ());
                Keva repo = Keva.getRepo("keva_repo_profile_component");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("birthday_picker_shown_times");
                sb.append(curUserId);
                int i = repo.getInt(StringBuilderCache.release(sb), 0);
                if (i >= 0 && i != 0) {
                    Keva repo2 = Keva.getRepo("keva_repo_profile_component");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("birthday_picker_last_show_time");
                    sb2.append(curUserId);
                    long j = jLIZ - repo2.getLong(StringBuilderCache.release(sb2), jLIZ);
                    List<Long> list = C1304890jx6.LIZJ;
                    if (i > list.size()) {
                        size = C1304890jx6.LIZJ.size() - 1;
                    } else {
                        size = i - 1;
                    }
                    if (j >= list.get(size).longValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1304890jx6.LIZLLL = z;
                } else {
                    C1304890jx6.LIZLLL = true;
                }
            }
            if (C1304890jx6.LIZLLL && !C1304890jx6.LJ && c1305620jyH.hasPulledUserInfo()) {
                if (TextUtils.isEmpty(c1305620jyH.getGenderAndBirthday().getSecond()) || c1305620jyH.getGenderAndBirthday().getFirst().intValue() == 0) {
                    C1304890jx6.LJ = true;
                    Keva repo3 = Keva.getRepo("keva_repo_profile_component");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("birthday_picker_shown_times");
                    sb3.append(C1304890jx6.LJFF);
                    String strRelease = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("birthday_picker_shown_times");
                    sb4.append(C1304890jx6.LJFF);
                    repo3.storeInt(strRelease, repo3.getInt(StringBuilderCache.release(sb4), 0) + 1);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("birthday_picker_last_show_time");
                    sb5.append(C1304890jx6.LJFF);
                    repo3.storeLong(StringBuilderCache.release(sb5), C384100Euz.LIZ(C1304890jx6.LIZ.LIZJ()));
                    CrashlyticsWrapper.log("TeenProfilePopup", "onFirstTeenProfile");
                    if (TextUtils.isEmpty(C1305620jyH.LIZIZ.getGenderAndBirthday().getSecond())) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "//teen_mode_only/new_profile_edit_popup_v2");
                        smartRouteBuildRoute.withParam("enter_from", "homepage_follow");
                        smartRouteBuildRoute.open();
                        Iterator it = ((ArrayList) C1304890jx6.LJI).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1304910jx8) it.next()).rF();
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final void LJI(InterfaceC1304910jx8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C515500K3l c515500K3l = C1304890jx6.LIZ;
        ((ArrayList) C1304890jx6.LJI).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final void LJII(InterfaceC1304910jx8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C515500K3l c515500K3l = C1304890jx6.LIZ;
        ((ArrayList) C1304890jx6.LJI).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final boolean LIZIZ(Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (C1305550jyA.LIZIZ.worksBeenPublished()) {
                Keva repo = Keva.getRepo("TeenCreationCacheManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1305620jyH.LIZIZ.getCurUserId());
                sb.append("_work_published_enter_mine_work_tab");
                repo.storeBoolean(StringBuilderCache.release(sb), zBooleanValue);
            }
            return zBooleanValue;
        }
        Keva repo2 = Keva.getRepo("TeenCreationCacheManager");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1305620jyH.LIZIZ.getCurUserId());
        sb2.append("_work_published_enter_mine_work_tab");
        return repo2.getBoolean(StringBuilderCache.release(sb2), false);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final Disposable LJ(String str, String str2, boolean z, HashMap mobMap, AConsumerS99S0100000_12 onNext, AConsumerS99S0100000_12 onError) {
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return ProfileSubscribeAndBlockHelper.LJ(str, str2, z, mobMap, onNext, onError);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final Disposable LJIIIZ(Aweme aweme, User user, HashMap<String, String> mobMap, String str, Consumer<BaseResponse> onNext, Consumer<Throwable> onError) {
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return ProfileSubscribeAndBlockHelper.LIZLLL(aweme, user, mobMap, str, onNext, onError);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService
    public final void LJFF(final int i, final Aweme aweme, final User user, final String enterMother, Fragment fragment, final String str) {
        String strLJIILJJIL;
        User author;
        Intrinsics.checkNotNullParameter(enterMother, "enterMother");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (i != 0) {
            if (i != 1) {
                strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118979);
            } else {
                strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f11897a);
            }
        } else {
            strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118978);
        }
        final TeenBottomConfirmFragment teenBottomConfirmFragment = new TeenBottomConfirmFragment();
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("author_info", user);
            bundle.putString("dialog_title_tips", strLJIILJJIL);
            teenBottomConfirmFragment.setArguments(bundle);
            if (i == 2) {
                if (aweme == null || (author = aweme.getAuthor()) == null) {
                    author = user;
                }
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMother);
                eventMapBuilderNewBuilder.appendParam("author_id", author.getUid());
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("teen_follow_cancel_check_popup", mapBuilder);
            }
            teenBottomConfirmFragment.setOnConfirmClickListener(new InterfaceC1232904lI() { // from class: X.08hL
                @Override // X.InterfaceC1232904lI
                public final void onConfirm() {
                    Context context = teenBottomConfirmFragment.getContext();
                    if (context == null) {
                        return;
                    }
                    int i2 = i;
                    if (i2 != 0) {
                        if (i2 != 2) {
                            ProfileSubscribeAndBlockHelper.LIZ(context, enterMother, aweme, user, str, null);
                            return;
                        } else {
                            ProfileSubscribeAndBlockHelper.LIZ(context, enterMother, aweme, user, str, teenBottomConfirmFragment.getString(R.string.__res_0x7f1189dd));
                            return;
                        }
                    }
                    ProfileSubscribeAndBlockHelper.LIZJ(user, null);
                }
            });
            FragmentManager fragmentManager = fragment.getFragmentManager();
            Intrinsics.checkNotNull(fragmentManager);
            teenBottomConfirmFragment.show(fragmentManager, "profileConfirm");
        }
    }
}
