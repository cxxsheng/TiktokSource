package com.ss.android.ugc.aweme.setting.serverpush;

import X.AnonymousClass1164;
import X.C0W5K;
import X.C0W5V;
import X.C0W5X;
import X.C0W6O;
import X.C19512111Fk;
import X.C2264311DdC;
import X.C437401gH;
import X.C821640W4x;
import Y.ACallableS114S0200000_19;
import Y.ACallableS406S0100000_19;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingManager;
import com.ss.android.ugc.aweme.experiment.RedPointOptExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeRepo;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelRepository;
import com.ss.android.ugc.aweme.feed.utils.CsrColorEffectSettingCallback;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.op.standard.DeviceScoreCacheManager;
import com.ss.android.ugc.aweme.setting.SearchDeviceScoreSettings;
import com.ss.android.ugc.aweme.setting.ab.IMOfflinePushShowDetailAb;
import com.ss.android.ugc.aweme.setting.ab.IMSetReadState;
import com.ss.android.ugc.aweme.setting.serverpush.PushSettingsManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.ContentLanguage;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.pushsettings.CloudAlbumPushSettingCallback;
import com.ss.android.ugc.aweme.setting.services.IPushSettingManager;
import com.ss.android.ugc.aweme.setting.ui.DisableImConfirmBottomSheetFragment;
import com.ss.android.ugc.aweme.setting.ui.WhoCanSeeMyLikeListActivity;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class PushSettingsManager implements IPushSettingManager {
    public static final PushSettingsManager LIZ;
    public static final List<C0W5X> LIZIZ;
    public static C0W5X LIZJ;
    public static final boolean LIZLLL;
    public static final Lazy LJ;

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final PushSettings LIZ() {
        return C437401gH.LIZ();
    }

    static {
        C0W5X settingCallback;
        C0W5X c0w5x;
        C0W5X c0w5x2;
        C0W5X c0w5x3;
        C0W5X c0w5x4;
        PushSettingsManager pushSettingsManager = new PushSettingsManager();
        LIZ = pushSettingsManager;
        LIZIZ = new ArrayList();
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0VnL
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                if (settings.LLZL() != null) {
                    List<ContentLanguage> listLLZL = settings.LLZL();
                    Intrinsics.checkNotNull(listLLZL);
                    int size = listLLZL.size();
                    String string = "";
                    for (int i = 0; i < size; i++) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(string);
                        List<ContentLanguage> listLLZL2 = settings.LLZL();
                        Intrinsics.checkNotNull(listLLZL2);
                        sb.append(listLLZL2.get(i).getLanguageCode());
                        sb.append(',');
                        string = sb.toString();
                    }
                    SharePrefCache.inst().getUserAddLanguages().LIZLLL(string, false);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("content_language", string);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("user_language_set_by_push_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.FetchContentLanguageUtil", "com.ss.android.ugc.aweme.feed.utils.FetchContentLanguageUtil", "onSuccess", "(Lcom/ss/android/ugc/aweme/setting/serverpush/model/PushSettings;)V", "0");
                }
            }
        });
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W2C
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                C0W2B c0w2b = C0W2B.LIZIZ;
                c0w2b.LIZ.storeInt("mutual_friend_comment", settings.LLLLLLLLLL());
                c0w2b.LIZ.storeInt("show_mutual_friend_comment_button", settings.LLZZLLIL());
            }
        });
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W1M
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                C0W1N c0w1n = C0W1N.LIZIZ;
                c0w1n.LIZ.storeInt("enable_nearby_visible", settings.LLIIIL());
            }
        });
        List<Object> listLJIIZILJ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIZILJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIIZILJ) {
            if (obj instanceof C0W5X) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LIZ.LJFF((C0W5X) it.next());
        }
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W4l
            public boolean a = true;

            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                boolean z;
                boolean z2;
                float fFloatValue;
                boolean z3;
                boolean z4;
                String str;
                Intrinsics.checkNotNullParameter(settings, "settings");
                C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                c855730Xaq.LIZLLL(settings.B6, "comment_translate");
                c855730Xaq.LIZLLL(settings.C6, "show_search_feed");
                c855730Xaq.LIZLLL(settings.A6, "disable_image_comment_saved");
                c855730Xaq.LIZLLL(settings.z6, "key_frequently_visited_permission");
                c855730Xaq.LIZLLL(settings.D6, "key_view_live_history_permission");
                c855730Xaq.LIZLLL(settings.y6, "key_view_history_permission");
                c855730Xaq.LIZLLL(settings.LLLZZ(), "school_daily_switch_on");
                c855730Xaq.LIZLLL(settings.LLZZJLIL(), "view_comment_block_keyword");
                c855730Xaq.LIZLLL(settings.j(), "quick_teen_switch_open");
                c855730Xaq.LIZLLL(settings.a(), "quick_teen_switch_open_show");
                ITeenModeService iTeenModeServiceTeenModeService = ComplianceServiceProvider.teenModeService();
                if (settings.j() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                iTeenModeServiceTeenModeService.setTeenModeQuickSwitchEnable(z);
                c855730Xaq.LIZLLL(settings.LLZIL(), "homepage_big_inbox");
                c855730Xaq.LIZLLL(settings.LLZILL(), "search_same_style_permission");
                c855730Xaq.LIZLLL(settings.LLZZZZ(), "show_related_video_permission");
                c855730Xaq.LIZLLL(settings.LJLILLLLZI(), "close_friends_moment");
                c855730Xaq.LIZLLL(settings.s(), "works_title_support_search");
                c855730Xaq.LIZLLL(settings.LLLLLLJ(), "mentioned_list_show");
                c855730Xaq.LIZLLL(settings.d6, "not_mate_can_see");
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (settings.d == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                privacyPermissionService.LJJJJ(z2);
                MuteModeService.LIZIZ.LJIIIZ(settings.c(), Boolean.FALSE, "");
                c855730Xaq.LIZLLL(settings.LLILIL(), "enhance_voice_open_douyin");
                c855730Xaq.LIZLLL(settings.LJLLLL(), "continuing_chat_milestone");
                List<C1920630zyE> listLLLLLZIL = settings.LLLLLZIL();
                if (listLLLLLZIL != null) {
                    if (this.a) {
                        str = "code";
                    } else {
                        str = "privacy_manage";
                    }
                    C19270310Kk.LIZIZ.LJIJJ().LIZJ(str, listLLLLLZIL);
                }
                Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(SearchDeviceScoreSettings.getDeviceScore());
                if (floatOrNull != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 6.5f;
                }
                boolean zIsPersonalRecommendOn = ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn();
                float orUpdateDeviceScore = DeviceScoreCacheManager.getOrUpdateDeviceScore();
                boolean zLLLIIII = ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIII();
                boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当前获取的设备评分为:");
                sb.append(orUpdateDeviceScore);
                sb.append(", 是否满足设备评分的要求:");
                if (orUpdateDeviceScore >= fFloatValue) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb.append(z3);
                sb.append(", 当前是否开启搜索中间页双列: ");
                sb.append(zLLLIIII);
                ALog.d("SearchMiddlePageDual", StringBuilderCache.release(sb));
                if (orUpdateDeviceScore < 0.0f) {
                    ALog.e("SearchMiddlePageDual", "获取当前设备评分失败，暂时不在客户端进行设备评分判断，避免bad case");
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (zIsPersonalRecommendOn && ((orUpdateDeviceScore >= fFloatValue || z4) && zLLLIIII && !zIsTeenModeON)) {
                    c855730Xaq.LIZLLL(1, "show_search_feed_config_entrance");
                } else {
                    c855730Xaq.LIZLLL(0, "show_search_feed_config_entrance");
                }
                InterfaceC821610W4u interfaceC821610W4uLJIILL = C19270310Kk.LIZIZ.LJIILL();
                List<String> listLLLLZLLLI = settings.LLLLZLLLI();
                if (listLLLLZLLLI == null) {
                    listLLLLZLLLI = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC821610W4uLJIILL.LIZIZ(listLLLLZLLLI);
                this.a = false;
                IMProxy.get().getConversationService().LJIIZILJ(settings.LJLLLL());
            }
        });
        pushSettingsManager.LJFF(C821640W4x.a);
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W4o
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                MusicPluginGlueService.LJ().LIZLLL();
                C821560W4p c821560W4p = C821560W4p.LIZ;
                c821560W4p.LJI(settings.LLLLLLLZIL());
                c821560W4p.LJII(settings.LLLLLLZZ());
                c821560W4p.LIZJ(settings.LLILII());
                c821560W4p.LJIIIIZZ(settings.i());
            }
        });
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0tll
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                LongerVideoProxyService.landscapeService().LJIIJJI(settings);
            }
        });
        pushSettingsManager.LJFF(C0W6O.a);
        if (LIZLLL) {
            pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W4r
                @Override // X.C0W5X
                public final boolean S() {
                    return true;
                }

                @Override // X.C0W5X
                public final void onFailed(Exception exc) {
                }

                @Override // X.C0W5X
                public final void onSuccess(PushSettings pushSettings) {
                    boolean z;
                    if (pushSettings != null) {
                        SharePrefCache.inst().getStorySettingViewPermission().LIZLLL(Integer.valueOf(pushSettings.e()), false);
                        SharePrefCache.inst().getStorySettingReplyPermission().LIZLLL(Integer.valueOf(pushSettings.d()), false);
                        SharePrefCacheItem<Boolean> storySettingSyncDuoshan = SharePrefCache.inst().getStorySettingSyncDuoshan();
                        boolean z2 = true;
                        if (pushSettings.g() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        storySettingSyncDuoshan.LIZLLL(Boolean.valueOf(z), false);
                        SharePrefCacheItem<Boolean> storySettingDoudouPhoto = SharePrefCache.inst().getStorySettingDoudouPhoto();
                        if (pushSettings.LL() != 0) {
                            z2 = false;
                        }
                        storySettingDoudouPhoto.LIZLLL(Boolean.valueOf(z2), false);
                        SharePrefCache.inst().getStorySettingSyncToast().LIZLLL(Integer.valueOf(pushSettings.h()), false);
                    }
                }
            });
        }
        pushSettingsManager.LJFF(WhoCanSeeMyLikeListActivity.j);
        Object objProvideParentalPlatformManager = ComplianceServiceProvider.parentalService().provideParentalPlatformManager();
        if ((objProvideParentalPlatformManager instanceof C0W5X) && (c0w5x4 = (C0W5X) objProvideParentalPlatformManager) != null) {
            LIZ.LJFF(c0w5x4);
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLLIIL();
        C0W5V c0w5v = C0W5V.a;
        PushSettingsManager pushSettingsManager2 = LIZ;
        pushSettingsManager2.LJFF(c0w5v);
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W5W
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
            }
        });
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if ((iNotificationManagerLIZ instanceof C0W5X) && (c0w5x3 = (C0W5X) iNotificationManagerLIZ) != null) {
            pushSettingsManager2.LJFF(c0w5x3);
        }
        Object pushSettingCallback = C2264311DdC.LIZIZ.getPushSettingCallback();
        if ((pushSettingCallback instanceof C0W5X) && (c0w5x2 = (C0W5X) pushSettingCallback) != null) {
            pushSettingsManager2.LJFF(c0w5x2);
        }
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W5Q
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ToolsLogUtil.LIZ("EnablePreUploadByUser onFailed");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                Task.callInBackground(new ACallableS406S0100000_19(settings, 48));
            }
        });
        pushSettingsManager.LJFF(new CloudAlbumPushSettingCallback());
        Object pushSettingCallback2 = C19512111Fk.LIZIZ.getPushSettingCallback();
        if ((pushSettingCallback2 instanceof C0W5X) && (c0w5x = (C0W5X) pushSettingCallback2) != null) {
            pushSettingsManager2.LJFF(c0w5x);
        }
        pushSettingsManager2.LJFF(new C0W5X() { // from class: X.0W4m
            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final boolean S() {
                return ABManager.getInstance().getBooleanValue(true, "jank_opt_on_combine_request_callback", 31744, false);
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                InterfaceC821540W4n spService;
                InterfaceC821540W4n spService2;
                InterfaceC821540W4n spService3;
                boolean z;
                InterfaceC821540W4n spService4;
                boolean z2;
                InterfaceC821540W4n spService5;
                boolean z3;
                InterfaceC821540W4n spService6;
                boolean z4;
                InterfaceC821540W4n spService7;
                boolean z5;
                InterfaceC821540W4n spService8;
                InterfaceC821540W4n spService9;
                boolean z6;
                IExternalContactService contactService;
                IIMService iIMService;
                InterfaceC821540W4n spService10;
                InterfaceC821620W4v b2CService;
                InterfaceC821620W4v b2CService2;
                IExternalContactService contactService2;
                boolean z7;
                IExternalContactService contactService3;
                boolean z8;
                Intrinsics.checkNotNullParameter(settings, "settings");
                IIMService iIMService2 = IMProxy.get();
                boolean z9 = false;
                if (iIMService2 != null && (contactService3 = iIMService2.getContactService()) != null) {
                    if (settings.LJZI() == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    contactService3.LJJLI(z8);
                }
                IIMService iIMService3 = IMProxy.get();
                if (iIMService3 != null && (contactService2 = iIMService3.getContactService()) != null) {
                    if (settings.LLII() == 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    contactService2.LJJLIIIJ(z7);
                }
                IIMService iIMService4 = IMProxy.get();
                if (iIMService4 != null && (b2CService2 = iIMService4.getB2CService()) != null) {
                    b2CService2.LJI(settings.LLILL());
                }
                IIMService iIMService5 = IMProxy.get();
                if (iIMService5 != null && (b2CService = iIMService5.getB2CService()) != null) {
                    b2CService.LJFF(settings.LJLL());
                }
                String strLJLI = settings.LJLI();
                if (strLJLI != null && (iIMService = IMProxy.get()) != null && (spService10 = iIMService.getSpService()) != null) {
                    spService10.LJIIIZ(strLJLI);
                }
                IIMService iIMService6 = IMProxy.get();
                if (iIMService6 != null && (contactService = iIMService6.getContactService()) != null) {
                    contactService.LIZLLL(settings.LJLIL());
                }
                IIMService iIMService7 = IMProxy.get();
                if (iIMService7 != null && (spService9 = iIMService7.getSpService()) != null) {
                    if (settings.LJLIIL() == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    spService9.LJIL(z6);
                }
                IIMService iIMService8 = IMProxy.get();
                if (iIMService8 != null && (spService8 = iIMService8.getSpService()) != null) {
                    spService8.LIZ(settings.LJJZZIII());
                }
                IIMService iIMService9 = IMProxy.get();
                if (iIMService9 != null && (spService7 = iIMService9.getSpService()) != null) {
                    if (settings.LLIILII() == 1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    spService7.LJIJJ(z5);
                }
                IIMService iIMService10 = IMProxy.get();
                if (iIMService10 != null && (spService6 = iIMService10.getSpService()) != null) {
                    if (settings.LLIL() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    spService6.LJIILJJIL(z4);
                }
                IIMService iIMService11 = IMProxy.get();
                if (iIMService11 != null && (spService5 = iIMService11.getSpService()) != null) {
                    if (settings.J4 == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    spService5.LJIIIIZZ(z3);
                }
                IIMService iIMService12 = IMProxy.get();
                if (iIMService12 != null && (spService4 = iIMService12.getSpService()) != null) {
                    if (settings.LLLLLLL() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    spService4.LJIJI(z2);
                }
                IIMService iIMService13 = IMProxy.get();
                if (iIMService13 != null && (spService3 = iIMService13.getSpService()) != null) {
                    if (settings.LLIILZL() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    spService3.LJII(z);
                }
                IIMService iIMService14 = IMProxy.get();
                if (iIMService14 != null && (spService2 = iIMService14.getSpService()) != null) {
                    if (settings.LLIFFJFJJ() == 1) {
                        z9 = true;
                    }
                    spService2.LIZJ(z9);
                }
                IIMService iIMService15 = IMProxy.get();
                if (iIMService15 != null && (spService = iIMService15.getSpService()) != null) {
                    spService.LJIILL(settings.LLJJJJLIIL());
                }
                IMProxy.get().getShareService().LLF(settings.LLIZLLLIL());
            }
        });
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W4z
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ExifPermissionSettingCallback onFailed: e: ");
                sb.append(e.getMessage());
                CrashlyticsWrapper.logExcludePoorDevice(6, "ExifPermissionSettingCallback", StringBuilderCache.release(sb));
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ExifPermissionSettingCallback onSuccess() ");
                sb.append(settings.LJJLIIJ());
                CrashlyticsWrapper.logExcludePoorDevice(4, "exif_setting", StringBuilderCache.release(sb));
                ExifPermissionSettingManager.LIZJ(settings.LJJLIIJ());
            }
        });
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (settingCallback = iLargeFontModeServiceLIZ.getSettingCallback()) != null) {
            pushSettingsManager2.LJFF(settingCallback);
        }
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W5R
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                C038Z.LIZ().storeInt("sync_bg_to_comment", settings.f());
            }
        });
        pushSettingsManager.LJFF(IMOfflinePushShowDetailAb.a);
        pushSettingsManager.LJFF(IMSetReadState.a);
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.039i
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C8386039h.LIZ().storeInt("life_follow_spu_card_switch_key", -1);
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                if (settings.LLLLIILL() == null) {
                    C8386039h.LIZ().storeInt("life_follow_spu_card_switch_key", -1);
                    return;
                }
                Integer numLLLLIILL = settings.LLLLIILL();
                Intrinsics.checkNotNull(numLLLLIILL);
                C8386039h.LIZ().storeInt("life_follow_spu_card_switch_key", numLLLLIILL.intValue());
            }
        });
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W5F
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                ((C0W60) IMProxy.get().getTickleService()).LIZ(settings, "IMTickleSettingCallback");
            }
        });
        pushSettingsManager.LJFF(new CsrColorEffectSettingCallback());
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W4s
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                boolean z;
                Intrinsics.checkNotNullParameter(settings, "settings");
                boolean z2 = false;
                if (settings.LLLZZIL() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                ScreenshotPanelRepository.Setting.LIZ("setting_api", z);
                if (settings.LLZ() == 1) {
                    z2 = true;
                }
                ((Keva) ScreenshotPanelRepository.Setting.LIZIZ.getValue()).storeBoolean("screenshot_panel_by_user", z2);
            }
        });
        if (MultiDeviceResumeExperiment.LIZJ().LIZIZ() == 1) {
            pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W5a
                @Override // X.C0W5X
                public final boolean S() {
                    return false;
                }

                @Override // X.C0W5X
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.C0W5X
                public final void onSuccess(PushSettings settings) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(settings, "settings");
                    if (settings.LLLLLLLLL() != 2 && settings.LLLLLLLLL() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    MultiDeviceResumeRepo.LIZ.storeBoolean("enable_passive_switch", z);
                }
            });
        }
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W5P
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                C19UD c19ud = C19UD.LIZ;
                int iLJJZ = settings.LJJZ();
                c19ud.getClass();
                C855730Xaq.LIZJ.LIZLLL(iLJJZ, "chapter_auto_apply");
            }
        });
        pushSettingsManager.LJFF(new C0W5X() { // from class: X.0W4t
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                C855730Xaq.LIZJ.LIZLLL(settings.LJJZZI(), "ds_ai_chapter_show");
            }
        });
        if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            LIZLLL = Keva.getRepo("ab_repo_cold_boot").getBoolean("clear_red_point_cost", false);
        }
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(892));
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LJ(C0W5X c0w5x) {
        if (Intrinsics.areEqual(LIZJ, c0w5x)) {
            LIZJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LJFF(C0W5X callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ.add(callback);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void onFailed(final Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Iterator<C0W5X> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onFailed(e);
        }
        RedPointOptExperiment.LIZIZ(new Runnable() { // from class: X.0W5S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0W5X c0w5x = PushSettingsManager.LIZJ;
                if (c0w5x != null) {
                    c0w5x.onFailed(e);
                }
                PushSettingsManager.LIZJ = null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void onSuccess(final PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        C437401gH.LIZJ(settings);
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            C0W5X c0w5x = (C0W5X) it.next();
            if (LIZLLL && c0w5x.S()) {
                Task.callInBackground(new ACallableS114S0200000_19(settings, c0w5x, 8));
            } else {
                c0w5x.onSuccess(settings);
            }
        }
        RedPointOptExperiment.LIZIZ(new Runnable() { // from class: X.0W5T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0W5X c0w5x2 = PushSettingsManager.LIZJ;
                if (c0w5x2 != null) {
                    c0w5x2.onSuccess(settings);
                }
                PushSettingsManager.LIZJ = null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LIZJ(FragmentManager fragmentManager, Function1<? super Boolean, Unit> function1) {
        DisableImConfirmBottomSheetFragment.Companion.getClass();
        DisableImConfirmBottomSheetFragment disableImConfirmBottomSheetFragment = new DisableImConfirmBottomSheetFragment();
        disableImConfirmBottomSheetFragment.setSource("nobody");
        disableImConfirmBottomSheetFragment.setDismissCallback(function1);
        if (fragmentManager != null) {
            disableImConfirmBottomSheetFragment.show(fragmentManager);
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LIZLLL(C0W5X c0w5x, boolean z, final boolean z2, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LIZJ = c0w5x;
        try {
            ((C0W5K) LJ.getValue()).sendRequest(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.setting.serverpush.PushSettingsManager$syncPUshSettingData$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return !z2 ? 1 : 0;
                }
            }, source);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.pus36", "sypushsetd", "java/lang/Exception", ProfileManager.VERSION);
            if (z) {
                onFailed(new Exception());
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new PushSettingsManager$syncPUshSettingData$1(c0w5x, z2, source, null), 2, null);
            }
        }
    }
}
