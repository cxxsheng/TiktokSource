package com.ss.android.ugc.aweme.profile.widgets;

import X.C0FWH;
import X.C11ET;
import X.C19404110p2;
import X.C19500911Bc;
import X.InterfaceC1451305fQ;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.ext.adapter.ExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.api.ProfileTipActionType;
import com.ss.android.ugc.aweme.profile.api.ProfileTipApi;
import com.ss.android.ugc.aweme.profile.api.ProfileTipsResponse;
import com.ss.android.ugc.aweme.profile.model.HomePageBottomToast;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.profile.ui.RefreshType;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileState;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS275S0300000_53;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class MyProfileGuideWidget extends BaseMyProfileGuideWidget {
    public static final /* synthetic */ int f = 0;
    public final ProfileTipManager e;

    @Override // com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget, com.ss.android.ugc.aweme.profile.widgets.ProfileWidget, com.bytedance.widget.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget, com.bytedance.widget.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.e.LIZ.dispose();
    }

    public final ProfileBottomTipView LJIIJJI() {
        View contentView = getContentView();
        if (contentView != null) {
            return (ProfileBottomTipView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._4p5_res_0x7f0ac730);
        }
        return null;
    }

    public final boolean LJIILIIL() {
        ProfileBottomTipView profileBottomTipViewLJIIJJI = LJIIJJI();
        if (profileBottomTipViewLJIIJJI != null && ViewExtensionsKt.isVisibile(profileBottomTipViewLJIIJJI)) {
            return true;
        }
        NoticeView noticeViewLIZIZ = LIZIZ();
        if (noticeViewLIZIZ != null && ViewExtensionsKt.isVisibile(noticeViewLIZIZ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.widgets.BaseMyProfileGuideWidget, com.ss.android.ugc.aweme.profile.widgets.ProfileWidget, com.bytedance.widget.Widget
    public final void onCreate() {
        super.onCreate();
        NoticeView noticeViewLIZIZ = LIZIZ();
        if (noticeViewLIZIZ != null) {
            noticeViewLIZIZ.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(noticeViewLIZIZ.getResources(), R.color.__res_0x7f060133));
        }
    }

    @Override // com.bytedance.widget.Widget
    public final void onStop() {
        super.onStop();
        JediView.DefaultImpls.withState(this, LIZ(), new ALambdaS922S0100000_38(this, 791));
    }

    public final void LJIILJJIL() {
        Object next;
        C11ET c11etLIZ;
        Iterator<T> it = LJ().getProfileTip().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C19500911Bc c19500911Bc = (C19500911Bc) next;
                if (c19500911Bc != null && c19500911Bc.LIZJ() == 200) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C19500911Bc c19500911Bc2 = (C19500911Bc) next;
        if (c19500911Bc2 != null && (c11etLIZ = c19500911Bc2.LIZ()) != null) {
            LJIILLIIL(c11etLIZ, ProfileTipActionType.ACTION_REFRESH, System.currentTimeMillis());
            LJIIL(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)), RefreshType.AFTER_PUBLISH);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyProfileGuideWidget(ViewGroup contentView) {
        super(contentView);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.e = new ProfileTipManager();
    }

    public static boolean LJIIJ(HomePageBottomToast homePageBottomToast) {
        Integer toastType;
        if (homePageBottomToast != null && (toastType = homePageBottomToast.getToastType()) != null) {
            int iIntValue = toastType.intValue();
            Integer groupId = homePageBottomToast.getGroupId();
            if (groupId != null) {
                int iIntValue2 = groupId.intValue();
                Integer limit = homePageBottomToast.getLimit();
                if (limit != null && limit.intValue() != -1 && C19404110p2.LIZ(iIntValue2) >= limit.intValue()) {
                    return false;
                }
                Integer typeLimit = homePageBottomToast.getTypeLimit();
                if (typeLimit != null && typeLimit.intValue() != -1 && C19404110p2.LIZIZ(iIntValue) >= typeLimit.intValue()) {
                    return false;
                }
                Long interval = homePageBottomToast.getInterval();
                if (interval != null) {
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    Keva repo = Keva.getRepo("keva_repo_homepage_bottomtoast");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_homepage_bottomtoast_toasttype_user_group_last_close_time");
                    sb.append(curUserId);
                    sb.append(iIntValue2);
                    if (repo.getLong(StringBuilderCache.release(sb), 0L) + interval.longValue() >= Calendar.getInstance().getTimeInMillis() / 1000) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJIILL(final NoticeView noticeBar, MyProfileGuideState myProfileGuideState) {
        Intrinsics.checkNotNullParameter(noticeBar, "noticeBar");
        Intrinsics.checkNotNullParameter(myProfileGuideState, "myProfileGuideState");
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LIZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget$showSetLiveForenotice$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileState) obj).getUser();
            }
        }, null, new ALambdaS975S0100000_38(noticeBar, 27), 2, null);
        noticeBar.setTag(R.id.u0a, Boolean.TRUE);
        noticeBar.setVisibility(0);
        noticeBar.setIconImage(R.drawable.__res_0x7f085089);
        String string = ExtensionsKt.activityFinder(this).getString(R.string.__res_0x7f113641);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(ExtensionsKt.activityFinder(this).getResources(), R.color.__res_0x7f0601f2)), 0, spannableString.length(), 18);
        noticeBar.setTitleText(new SpannableStringBuilder(AccountProxyService.userService().getCurUser().getAnchorScheduleGuideTxt()).append((CharSequence) "  ").append((CharSequence) spannableString));
        noticeBar.setOnInternalClickListener(new InterfaceC1451305fQ() { // from class: X.10Ua
            @Override // X.InterfaceC1451305fQ
            public final void onCloseClick() {
                noticeBar.setVisibility(8);
                Keva.getRepo("keva_repo_profile_component").storeBoolean(C08RA.LIZ("profile_page_has_show_announce_guide"), true);
                Keva.getRepo("keva_repo_profile_component").storeBoolean(C08RA.LIZ("profile_page_has_show_set_live_forenotice_time"), true);
                noticeBar.setTag(R.id.u0a, Boolean.FALSE);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("_param_live_platform", "live");
                eventMapBuilderNewBuilder.appendParam("status", "ignore");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget$showSetLiveForenotice$3", "onCloseClick", "()V", "0");
            }

            @Override // X.InterfaceC1451305fQ
            public final void onItemClick() {
                IAnnouncementService iAnnouncementServiceAnnouncementService;
                View contentView;
                Context context;
                ILive live;
                MyProfileGuideWidget myProfileGuideWidget = this;
                NoticeView noticeView = noticeBar;
                myProfileGuideWidget.getClass();
                if (!NoDoubleClickUtils.isDoubleClick(noticeView)) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                        iAnnouncementServiceAnnouncementService = live.announcementService();
                    } else {
                        iAnnouncementServiceAnnouncementService = null;
                    }
                    if (iAnnouncementServiceAnnouncementService != null && iAnnouncementServiceAnnouncementService.enable() && (contentView = myProfileGuideWidget.getContentView()) != null && contentView.getContext() != null) {
                        ALogService.dSafely("announcement", "open announcement setting from douyin self profile page");
                        View contentView2 = myProfileGuideWidget.getContentView();
                        if (contentView2 != null) {
                            context = contentView2.getContext();
                        } else {
                            context = null;
                        }
                        Intrinsics.checkNotNull(context);
                        iAnnouncementServiceAnnouncementService.openAnnouncementSettingEntryDialog(context, true, "trailer_prop", null);
                        Keva.getRepo("keva_repo_profile_component").storeBoolean(C08RA.LIZ("profile_page_has_show_announce_guide"), true);
                    } else {
                        Keva.getRepo("keva_repo_profile_component").storeBoolean(C08RA.LIZ("profile_page_has_show_set_live_forenotice_time"), true);
                        FragmentActivity fragmentActivityActivityFinder = ExtensionsKt.activityFinder(myProfileGuideWidget);
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("enter_from", "personal_homepage");
                        c0vss.LIZ.putString("enter_method", "click_button");
                        c0vss.LIZ.putBoolean("set_live_forenotice_time", true);
                        ProfileEditActivity.X3(fragmentActivityActivityFinder, c0vss.LIZ);
                        ExtensionsKt.activityFinder(myProfileGuideWidget).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    }
                }
                noticeBar.setVisibility(8);
                noticeBar.setTag(R.id.u0a, Boolean.FALSE);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("_param_live_platform", "live");
                eventMapBuilderNewBuilder.appendParam("status", "setting");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget$showSetLiveForenotice$3", "onItemClick", "()V", "0");
            }
        });
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("_param_live_platform", "live");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "showSetLiveForenotice", "(Lcom/ss/android/ugc/aweme/discover/ui/NoticeView;Lcom/ss/android/ugc/aweme/profile/viewmodel/MyProfileGuideState;)V", "0");
    }

    public final void LJIIL(final List<Integer> types, final RefreshType forceRefresh) {
        int i;
        String str;
        Object next;
        C11ET c11etLIZ;
        String jSONString;
        boolean z;
        JSONObject jSONObjectLJJIIJZLJL;
        String strOptString;
        String strOptString2;
        String strLJFF;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        final ProfileTipManager profileTipManager = this.e;
        final MyProfileGuideViewModel viewModel = LJI();
        MyProfileGuideState state = LJ();
        profileTipManager.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!profileTipManager.LIZIZ && !types.isEmpty()) {
            if (state.getHasProfileTip() == null || forceRefresh != RefreshType.NONE) {
                Iterator<T> it = state.getProfileTip().iterator();
                while (true) {
                    i = 0;
                    str = null;
                    if (it.hasNext()) {
                        next = it.next();
                        C19500911Bc c19500911Bc = (C19500911Bc) next;
                        if (c19500911Bc != null && c19500911Bc.LIZJ() == 200) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C19500911Bc c19500911Bc2 = (C19500911Bc) next;
                if (c19500911Bc2 != null) {
                    c11etLIZ = c19500911Bc2.LIZ();
                } else {
                    c11etLIZ = null;
                }
                ProfileTipApi.LIZ.getClass();
                ProfileTipApi value = ProfileTipApi.Companion.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ProfileTipApi profileTipApi = value;
                Keva repo = Keva.getRepo("PROFILE_SHOWED_TIP_INFO");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(types, 10));
                Iterator<T> it2 = types.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    int i2 = repo.getInt(ProfileTipManager.LIZLLL(iIntValue, ProfileTipManager.LIZJ("profile_showed_bottom_tip_id")), i);
                    int i3 = repo.getInt(ProfileTipManager.LIZLLL(iIntValue, ProfileTipManager.LIZJ("profile_showed_scene_type_id")), i);
                    String string = repo.getString(ProfileTipManager.LIZLLL(iIntValue, ProfileTipManager.LIZJ("transparent_transmission_data")), str);
                    int i4 = repo.getInt(ProfileTipManager.LIZLLL(iIntValue, ProfileTipManager.LIZJ("profile_showed_bottom_tip_count")), i);
                    long j = repo.getLong(ProfileTipManager.LIZLLL(iIntValue, ProfileTipManager.LIZJ("profile_showed_bottom_tip_time")), 0L);
                    int i5 = repo.getInt(ProfileTipManager.LIZLLL(iIntValue, ProfileTipManager.LIZJ("profile_tips_action_type")), i);
                    long j2 = repo.getLong(ProfileTipManager.LIZLLL(iIntValue, ProfileTipManager.LIZJ("profile_tips_action_time")), 0L);
                    Integer numValueOf = Integer.valueOf(i2);
                    Integer numValueOf2 = Integer.valueOf(i4);
                    Long lValueOf = Long.valueOf(j);
                    Integer numValueOf3 = Integer.valueOf(i5);
                    Long lValueOf2 = Long.valueOf(j2);
                    Integer numValueOf4 = Integer.valueOf(i3);
                    if (forceRefresh == RefreshType.AFTER_SHOW) {
                        if (c11etLIZ != null && (strLJFF = c11etLIZ.LJFF()) != null) {
                            jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(strLJFF);
                        } else {
                            jSONObjectLJJIIJZLJL = null;
                        }
                        Pair[] pairArr = new Pair[2];
                        if (jSONObjectLJJIIJZLJL != null) {
                            strOptString = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_type");
                        } else {
                            strOptString = null;
                        }
                        pairArr[0] = TuplesKt.to("publish_guide_type", strOptString);
                        if (jSONObjectLJJIIJZLJL != null) {
                            strOptString2 = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_id");
                        } else {
                            strOptString2 = null;
                        }
                        pairArr[1] = TuplesKt.to("publish_guide_id", strOptString2);
                        jSONString = FormatExtensionKtKt.toJSONString(MapsKt__MapsKt.mapOf(pairArr));
                    } else {
                        jSONString = null;
                    }
                    SceneStore sceneStore = SceneStore.LIZIZ;
                    if (sceneStore.LIZ("scene_main", "android.permission.ACCESS_FINE_LOCATION") != 0 && sceneStore.LIZ("scene_main", "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    arrayList.add(new C0FWH(iIntValue, numValueOf, numValueOf2, lValueOf, numValueOf3, lValueOf2, numValueOf4, string, jSONString, Boolean.valueOf(z)));
                    i = 0;
                    str = null;
                }
                profileTipApi.getProfileTips(FormatExtensionKtKt.toJSONString(arrayList)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<ProfileTipsResponse>() { // from class: com.ss.android.ugc.aweme.profile.ui.ProfileTipManager$getProfileTips$1
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        ProfileTipManager profileTipManager2 = profileTipManager;
                        profileTipManager2.LIZIZ = true;
                        profileTipManager2.LIZ.add(d);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("do not show tip caused by ");
                        sb.append(e.getMessage());
                        ALog.d("ProfileBottomTip", StringBuilderCache.release(sb));
                        viewModel.Zk1(AFLambdaS413S0000000_53.get$arr$(312));
                        profileTipManager.LIZIZ = false;
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(ProfileTipsResponse profileTipsResponse) {
                        ProfileTipsResponse resp = profileTipsResponse;
                        Intrinsics.checkNotNullParameter(resp, "resp");
                        ProfileTipManager profileTipManager2 = profileTipManager;
                        List<Integer> list = types;
                        profileTipManager2.getClass();
                        Keva repo2 = Keva.getRepo("PROFILE_SHOWED_TIP_INFO");
                        Iterator<Integer> it3 = list.iterator();
                        while (it3.hasNext()) {
                            int iIntValue2 = it3.next().intValue();
                            repo2.erase(ProfileTipManager.LIZLLL(iIntValue2, ProfileTipManager.LIZJ("profile_showed_bottom_tip_id")));
                            repo2.erase(ProfileTipManager.LIZLLL(iIntValue2, ProfileTipManager.LIZJ("profile_showed_scene_type_id")));
                            repo2.erase(ProfileTipManager.LIZLLL(iIntValue2, ProfileTipManager.LIZJ("profile_showed_bottom_tip_count")));
                            repo2.erase(ProfileTipManager.LIZLLL(iIntValue2, ProfileTipManager.LIZJ("profile_showed_bottom_tip_time")));
                            repo2.erase(ProfileTipManager.LIZLLL(iIntValue2, ProfileTipManager.LIZJ("profile_tips_action_type")));
                            repo2.erase(ProfileTipManager.LIZLLL(iIntValue2, ProfileTipManager.LIZJ("profile_tips_action_time")));
                            repo2.erase(ProfileTipManager.LIZLLL(iIntValue2, ProfileTipManager.LIZJ("transparent_transmission_data")));
                        }
                        List<C19500911Bc> listLJJLIIJ = resp.LJJLIIJ();
                        if (listLJJLIIJ != null && !listLJJLIIJ.isEmpty()) {
                            MyProfileGuideViewModel myProfileGuideViewModel = viewModel;
                            ALambdaS275S0300000_53 aLambdaS275S0300000_53 = new ALambdaS275S0300000_53(profileTipManager, forceRefresh, resp, 1);
                            myProfileGuideViewModel.getClass();
                            myProfileGuideViewModel.setState(aLambdaS275S0300000_53);
                            profileTipManager.LIZJ = (System.currentTimeMillis() / 1000) - resp.LJJLIIIJLLLLLLLZ();
                        } else {
                            viewModel.Zk1(AFLambdaS413S0000000_53.get$arr$(313));
                        }
                        String strLJJLIIIJLJLI = resp.LJJLIIIJLJLI();
                        if (strLJJLIIIJLJLI != null && strLJJLIIIJLJLI.length() != 0) {
                            try {
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("is_homepage_flash_mob_exit", JsonUtilKt.toJsonObject(strLJJLIIIJLJLI), "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager", "com.ss.android.ugc.aweme.profile.ui.ProfileTipManager$getProfileTips$1", "onSuccess", "(Lcom/ss/android/ugc/aweme/profile/api/ProfileTipsResponse;)V", "0");
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileTipManager$getProfileTips$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        profileTipManager.LIZIZ = false;
                    }
                });
            }
        }
    }

    public final void LJIILLIIL(C11ET c11et, ProfileTipActionType actionType, long j) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        ProfileTipManager profileTipManager = this.e;
        profileTipManager.getClass();
        if (c11et != null) {
            Keva.getRepo("PROFILE_SHOWED_TIP_INFO").storeString(ProfileTipManager.LIZLLL(CameraPositionSearchWaitTime.DEFAULT, ProfileTipManager.LIZJ("transparent_transmission_data")), c11et.LJIJ());
            profileTipManager.LIZIZ(CameraPositionSearchWaitTime.DEFAULT, c11et.LJIILLIIL(), actionType, j);
        }
    }
}
