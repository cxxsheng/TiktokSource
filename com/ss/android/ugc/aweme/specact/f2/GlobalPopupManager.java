package com.ss.android.ugc.aweme.specact.f2;

import X.C098S;
import X.C1109350eri;
import X.C1149970fvE;
import X.C1230400i0x;
import X.C1259590im2;
import X.C1354570lFE;
import X.C1529110pmk;
import X.C154G;
import X.C154H;
import X.C1677560teB;
import X.C1697760uAl;
import X.C19343610fH;
import X.C1FR0;
import X.C1FR1;
import X.C1FR2;
import X.C2002107m4;
import X.C2185701AZh;
import X.C2185721AZj;
import X.C2309441FLf;
import X.C2310931FQy;
import Y.AConsumerS128S0100000_41;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.IPreRenderServiceWithBundle;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTokenType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.trigger.AntiAddictionTimeManagerDialogTrigger;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.specact.experiment.BlockListExperiment;
import com.ss.android.ugc.aweme.specact.experiment.DelayTimerSetting;
import com.ss.android.ugc.aweme.specact.experiment.GlobalPopupAvoidAllBlockPop;
import com.ss.android.ugc.aweme.specact.experiment.PageReadyTimerExperiment;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import com.ss.android.ugc.aweme.specact.f2.GlobalSettingStore;
import com.ss.android.ugc.aweme.specact.f2.utils.MainState;
import com.ss.android.ugc.aweme.specact.f2.utils.NativeState;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.xtab.guidemanager.EnterLearnPageTrigger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class GlobalPopupManager {
    public static WeakReference<LifecycleOwner> LIZ;
    public static final C1109350eri LIZIZ = new C1109350eri(AppContextManager.INSTANCE.getApplicationContext());
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(547));
    public static Disposable LJ;
    public static Disposable LJFF;
    public static volatile boolean LJI;
    public static volatile boolean LJII;
    public static volatile C1354570lFE LJIIIIZZ;
    public static volatile boolean LJIIIZ;
    public static volatile int LJIIJ;
    public static volatile boolean LJIIJJI;

    public static void LJIIJJI() {
        LJIIIIZZ(AFLambdaS348S0000000_50.get$arr$(459));
    }

    public static long LIZLLL() {
        SpecActUtilImpl.LIZIZ().getServerTime();
        return TimeManager.inst().getCurrentTimeStamp() / 1000;
    }

    public static void LJII() {
        LJIIIZ = false;
        long jLongValue = ((Number) DelayTimerSetting.LIZ.getValue()).longValue();
        Disposable disposable = LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        LJFF = Observable.timer(jLongValue, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS410S0000000_50.get$arr$(85), 58), new AConsumerS128S0100000_41((Function1) AFLambdaS383S0000000_25.get$arr$(535), 58));
    }

    public static boolean LJIILJJIL() {
        AwemeActivity awemeActivity;
        Room roomLIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity)) {
            LJFF("GlobalPopupManager [validVideo]=true: not FragmentActivity");
            return true;
        }
        Aweme awemeAl1 = C2002107m4.al1((FragmentActivity) currentActivity);
        if (awemeAl1 == null) {
            LJFF("GlobalPopupManager [validVideo]=true: no Aweme");
            return true;
        }
        int[] iArr = BlockListExperiment.LIZ;
        awemeAl1.getAwemeType();
        if (!ArraysKt___ArraysKt.contains(BlockListExperiment.LIZ, awemeAl1.getAwemeType()) && !ArraysKt___ArraysKt.contains((int[]) BlockListExperiment.LIZJ.getValue(), awemeAl1.getAwemeType()) && !RelationService.INSTANCE.isRecUserBigCard(awemeAl1)) {
            AwemeCommerceStruct commerceVideoAuthInfo = awemeAl1.getCommerceVideoAuthInfo();
            if (commerceVideoAuthInfo != null && commerceVideoAuthInfo.isAvoidGlobalPendant()) {
                LJFF("GlobalPopupManager [validVideo]=false: isAvoidGlobalPendant");
                return false;
            }
            User author = awemeAl1.getAuthor();
            if (author != null && author.isGovMediaVip()) {
                LJFF("GlobalPopupManager [validVideo]=false: isGovMediaVip");
                return false;
            }
            if (awemeAl1.isAd() && (!CommonAdDataBaseUtils.LJJJJL(awemeAl1) || CommonAdDataBaseUtils.LJJJJLI(awemeAl1))) {
                LJFF("GlobalPopupManager [validVideo]=false: isAd");
                return false;
            }
            if (awemeAl1.isLive() && (roomLIZ = AwemeUtilsKt.LIZ(awemeAl1)) != null && roomLIZ.isTcMediaLive()) {
                LJFF("GlobalPopupManager [validVideo]=false: is invalid live");
                return false;
            }
            if (CommonAdDataBaseUtils.LJJJ(awemeAl1)) {
                LJFF("GlobalPopupManager [validVideo]=false: isAdAweme, return");
                return false;
            }
            if (!C1677560teB.LIZ(awemeAl1) && !C098S.LIZIZ(Boolean.valueOf(awemeAl1.isRelieve()))) {
                if (awemeAl1.getAwemeActivity() != null) {
                    AwemeActivity awemeActivity2 = awemeAl1.getAwemeActivity();
                    String activityId = null;
                    if (awemeActivity2 != null) {
                        activityId = awemeActivity2.getActivityId();
                    }
                    if (!TextUtils.isEmpty(activityId) && (awemeActivity = awemeAl1.getAwemeActivity()) != null && awemeActivity.getShowDelayTime() != null) {
                        LJFF("GlobalPopupManager [validVideo]=false: is interactive video");
                        return false;
                    }
                }
                if (!C1697760uAl.LIZIZ.LJIIL(awemeAl1)) {
                    return true;
                }
                LJFF("GlobalPopupManager [validVideo]=false: is charge video");
                return false;
            }
            LJFF("GlobalPopupManager [validVideo]=false: is invalid antiAddiction");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupManager [validVideo]=false: current aweme type ");
        sb.append(awemeAl1.getAwemeType());
        sb.append(" is in block list");
        LJFF(StringBuilderCache.release(sb));
        return false;
    }

    public static boolean LJI() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Activity currentActivity;
        FragmentActivity fragmentActivity;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentShowTab3;
        String strCurrentShowTab4;
        String strCurrentShowTab5;
        String strCurrentShowTab6;
        String strCurrentShowTab7;
        String strCurrentShowTab8;
        ICampaignPendantAndDialogService iCampaignPendantAndDialogServiceLIZIZ = CampaignPendantAndDialogManager.LIZIZ();
        if (iCampaignPendantAndDialogServiceLIZIZ != null && iCampaignPendantAndDialogServiceLIZIZ.LIZ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            Boolean boolValueOf5 = null;
            if (!LJI) {
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab = null;
                }
                if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                    if (bottomTabAbility != null) {
                        strCurrentShowTab2 = bottomTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab2 = null;
                    }
                    if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_mall")) {
                        if (bottomTabAbility != null) {
                            strCurrentShowTab3 = bottomTabAbility.currentShowTab();
                        } else {
                            strCurrentShowTab3 = null;
                        }
                        if (!Intrinsics.areEqual(strCurrentShowTab3, "homepage_notification")) {
                            if (bottomTabAbility != null) {
                                strCurrentShowTab4 = bottomTabAbility.currentShowTab();
                            } else {
                                strCurrentShowTab4 = null;
                            }
                            if (!Intrinsics.areEqual(strCurrentShowTab4, "homepage_profile")) {
                                if (topTabAbility != null) {
                                    strCurrentShowTab5 = topTabAbility.currentShowTab(true);
                                } else {
                                    strCurrentShowTab5 = null;
                                }
                                if (!Intrinsics.areEqual(strCurrentShowTab5, "homepage_hangout")) {
                                    if (topTabAbility != null) {
                                        strCurrentShowTab6 = topTabAbility.currentShowTab(true);
                                    } else {
                                        strCurrentShowTab6 = null;
                                    }
                                    if (!Intrinsics.areEqual(strCurrentShowTab6, "homepage_square")) {
                                        if (topTabAbility != null) {
                                            strCurrentShowTab7 = topTabAbility.currentShowTab(true);
                                        } else {
                                            strCurrentShowTab7 = null;
                                        }
                                        if (!Intrinsics.areEqual(strCurrentShowTab7, "homepage_groupon")) {
                                            if (topTabAbility != null) {
                                                strCurrentShowTab8 = topTabAbility.currentShowTab(true);
                                            } else {
                                                strCurrentShowTab8 = null;
                                            }
                                            if (!Intrinsics.areEqual(strCurrentShowTab8, "homepage_mediumvideo")) {
                                                LJFF("GlobalPopupManager [preCheckCondition]=false: need a video change（not landing in other page）");
                                                LJIIIZ(MainState.NO_AWEME_IN_FEED);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (AppMonitor.INSTANCE.isAppBackground()) {
                LJFF("GlobalPopupManager [preCheckCondition]=false: app is in background");
                LJIIIZ(MainState.APP_IN_BACKGROUND);
                return false;
            }
            if (!AccountProxyService.userService().isLogin()) {
                LJFF("GlobalPopupManager [preCheckCondition]=false: user is not login");
                LJIIIZ(MainState.NOT_LOGIN);
                return false;
            }
            ITeenModeBusinessService iTeenModeBusinessServiceLIZLLL = TeenModeBusinessServiceImpl.LIZLLL();
            if (iTeenModeBusinessServiceLIZLLL != null) {
                boolValueOf = Boolean.valueOf(iTeenModeBusinessServiceLIZLLL.isTeenModeOn());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                LJFF("GlobalPopupManager [preCheckCondition]=false: isTeenMode");
                LJIIIZ(MainState.NOT_LOGIN);
                return false;
            }
            C1354570lFE c1354570lFE = LJIIIIZZ;
            if (c1354570lFE != null) {
                boolValueOf2 = Boolean.valueOf(c1354570lFE.a);
            } else {
                boolValueOf2 = null;
            }
            if (C098S.LIZIZ(boolValueOf2)) {
                LJFF("GlobalPopupManager [preCheckCondition]=false: global popup is showing");
                LJIIIZ(MainState.GLOBAL_POPUP_IS_SHOWING);
                return false;
            }
            if (C19343610fH.LIZIZ.LIZ().LJIIIZ()) {
                LJFF("GlobalPopupManager [guideShowing]=true: 通讯录弹窗 is Showing");
            } else if ((!PopViewManager.LJI(EnterHomeTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(AppForegroundTrigger.LIZ).isEmpty())) {
                LJFF("GlobalPopupManager [guideShowing]=true: 冷启弹窗 is Showing");
            } else if (!PopViewManager.LJI(EnterLearnPageTrigger.LIZ).isEmpty()) {
                LJFF("GlobalPopupManager [guideShowing]=true: 学习页引导弹窗 is Showing");
            } else if (!PopViewManager.LJI(AntiAddictionTimeManagerDialogTrigger.LIZ).isEmpty()) {
                LJFF("GlobalPopupManager [guideShowing]=true: 防沉迷弹窗 is Showing");
            } else {
                List<String> listLJI = PopViewManager.LJI(MessagePopViewTrigger.LIZ);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJI) {
                    if (Intrinsics.areEqual(obj, "FireGoDeductionGoldDialogRegistry")) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    LJFF("GlobalPopupManager [guideShowing]=true: 消息页弹窗 is Showing");
                } else if (((Boolean) GlobalPopupAvoidAllBlockPop.LIZ.getValue()).booleanValue() && (!PopViewManager.LJII(true).isEmpty())) {
                    LJFF("GlobalPopupManager [guideShowing]=true: 弹窗管理器有block弹窗正在展示");
                } else {
                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity2) != null) {
                        DialogShowingManager companion = DialogShowingManager.Companion.getInstance(fragmentActivity);
                        if (companion.isSwipeUpGuideShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 隐私弹窗 is Showing");
                        } else if (companion.isSwipeUpGuideShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 引导弹窗 is Showing");
                        } else if (companion.isCommentPanelShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 评论面板 is Showing");
                        } else if (companion.isCommentKeyBoardShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 评论面板输入 is Showing");
                        } else if (companion.isSharePanelShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 分享面板 is Showing");
                        } else if (companion.isLongPressLayerShowing(true)) {
                            CrashlyticsWrapper.log("GlobalPopupManager", "GlobalPopupManager [guideShowing]=true: 长按面板 is Showing");
                        } else if (companion.isPoiPopupFragmentShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 锚点面板 is Showing");
                        } else if (companion.isAnyDanmakuPanelShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 弹幕面板 is Showing");
                        } else if (companion.isCoCreatorPanelShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 共创面板 is Showing");
                        } else if (companion.getMovieAnchorDialogShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: MovieAnchor面板 is Showing");
                        } else if (companion.isHotSpotDialogShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 热点面板 is Showing");
                        } else if (companion.isMixDialogShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: 合集面板 is Showing");
                        } else if (companion.isAnyDialogShowing(true)) {
                            LJFF("GlobalPopupManager [guideShowing]=true: someone dialog is Showing");
                        } else {
                            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                            if (iPoiServiceLLJJJJLIIL != null) {
                                boolValueOf3 = Boolean.valueOf(iPoiServiceLLJJJJLIIL.LJIJJ());
                            } else {
                                boolValueOf3 = null;
                            }
                            if (C098S.LIZIZ(boolValueOf3)) {
                                LJFF("GlobalPopupManager [guideShowing]=true: 地理位置面板 is Showing");
                            } else {
                                IPoiService iPoiServiceLLJJJJLIIL2 = PoiServiceImpl.LLJJJJLIIL();
                                if (iPoiServiceLLJJJJLIIL2 != null) {
                                    boolValueOf4 = Boolean.valueOf(iPoiServiceLLJJJJLIIL2.LJLJLJ());
                                } else {
                                    boolValueOf4 = null;
                                }
                                if (C098S.LIZIZ(boolValueOf4)) {
                                    LJFF("GlobalPopupManager [guideShowing]=true: 团购面板 is Showing");
                                } else if (C098S.LIZIZ(((C1230400i0x) ViewModelProviders.of(fragmentActivity).get(C1230400i0x.class)).a.getValue())) {
                                    LJFF("GlobalPopupManager [guideShowing]=true: 蒙层面板 is Showing");
                                } else {
                                    ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                                    if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                                        boolValueOf5 = Boolean.valueOf(iCommerceServiceCreateICommerceServicebyMonsterPlugin.isShopAnchorDialogShow(fragmentActivity));
                                    }
                                    if (C098S.LIZIZ(boolValueOf5)) {
                                        LJFF("GlobalPopupManager [guideShowing]=true: 商详面板 is Showing");
                                    } else if (DetailPagePanelProxy.LJ(fragmentActivity)) {
                                        LJFF("GlobalPopupManager [guideShowing]=true: 相关推荐详情页面板 is Showing");
                                    }
                                }
                            }
                        }
                    }
                    try {
                        currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.f2.glo4", "pre1chcon18", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (currentActivity == null) {
                        return false;
                    }
                    if (currentActivity.getResources().getConfiguration().orientation != 1) {
                        LJFF("GlobalPopupManager [preCheckCondition]=false: orientation wrong " + currentActivity.getResources().getConfiguration().orientation);
                        LJIIIZ(MainState.NOT_IN_PORTRAIT);
                        return false;
                    }
                    return true;
                }
            }
            LJFF("GlobalPopupManager [preCheckCondition]=false: guideShowing");
            LJIIIZ(MainState.OTHER_POPUP_IS_SHOWING);
            return false;
        }
        LJFF("GlobalPopupManager [preCheckCondition]=false: global check failed");
        LJIIIZ(MainState.GLOBAL_CHECK_FAILED);
        return false;
    }

    public static void LJIIL() {
        C154H c154h;
        C1FR0 c1fr0LIZIZ;
        String strLIZ;
        String str;
        String str2;
        final FragmentActivity fragmentActivity;
        LJFF("GlobalPopupManager [tryShowLynxPopup]: Start Trying Show Lynx Popup=================================");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ActivityStageBean entranceStartData = LuckyDogSDK.getEntranceStartData("douyin_global_popup");
        String str3 = "";
        if (entranceStartData == null) {
            LJFF("GlobalPopupManager [checkShouldShowPopup]: 当前没有活动");
            LJIIIZ(MainState.NO_ACTIVITY_SETTINGS);
            c1fr0LIZIZ = new C1FR0(false, 4);
        } else if (entranceStartData.LJIIIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GlobalPopupManager [checkShouldShowPopup]: 活动阶段管理时间校正失败, id=");
            sb.append(entranceStartData.LIZIZ);
            LJFF(StringBuilderCache.release(sb));
            LJIIIZ(MainState.NO_ACTIVITY_SETTINGS);
            c1fr0LIZIZ = new C1FR0(false, 4);
        } else {
            String str4 = entranceStartData.LJFF;
            if (str4 == null) {
                str4 = "";
            }
            try {
                JSONObject jSONObject = new JSONObject(str4);
                c154h = new C154H(jSONObject.optString("f2", ""), 0, jSONObject.optString("fe_data", ""));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.f2.glo4", "chshospop", "java/lang/Exception", ProfileManager.VERSION);
                c154h = null;
            }
            c1fr0LIZIZ = LIZIZ(new C154G(entranceStartData, c154h));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GlobalPopupManager [tryShowLynxPopup]: Check Time = ");
        sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb2.append(" ms");
        LJFF(StringBuilderCache.release(sb2));
        if (c1fr0LIZIZ.LIZ && !LJIIIZ) {
            LJIIIZ = true;
            final C154G c154g = c1fr0LIZIZ.LIZJ;
            if (c154g == null) {
                return;
            }
            ActivityStageBean activityStageBean = c154g.LIZ;
            final String resourceId = activityStageBean.LIZIZ;
            final String cycleId = activityStageBean.LIZJ;
            final long j = activityStageBean.LIZLLL;
            Intrinsics.checkNotNullParameter(resourceId, "resourceId");
            Intrinsics.checkNotNullParameter(cycleId, "cycleId");
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("an", resourceId);
            eventJsonBuilderNewBuilder.addValuePair("cid", cycleId);
            TerminalMonitor.monitorStatusRate("monitor_f2_should_show", 0, eventJsonBuilderNewBuilder.build());
            C154H c154h2 = c154g.LIZIZ;
            if (c154h2 != null && (strLIZ = c154h2.LIZ()) != null && strLIZ.length() != 0) {
                try {
                    Uri uri = Uri.parse(strLIZ);
                    String host = uri.getHost();
                    if (host != null) {
                        int iHashCode = host.hashCode();
                        if (iHashCode != -1001735703) {
                            if (iHashCode == -398224152 && host.equals("polaris")) {
                                str = "BDUG_BID";
                            }
                        } else {
                            host.equals("lynxview_popup");
                        }
                        str = "default_bid";
                    } else {
                        str = "default_bid";
                    }
                    Uri.Builder builderAppendQueryParameter = uri.buildUpon().appendQueryParameter("view_cache_key", UUID.randomUUID().toString());
                    C1354570lFE c1354570lFE = LJIIIIZZ;
                    if (c1354570lFE == null || (str2 = c1354570lFE.c) == null) {
                        str2 = "";
                    }
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("enter_from", str2).appendQueryParameter("activity_name", resourceId).appendQueryParameter("rid", cycleId);
                    String strLIZIZ = c154g.LIZIZ.LIZIZ();
                    if (strLIZIZ != null) {
                        str3 = strLIZIZ;
                    }
                    Uri uriBuild = builderAppendQueryParameter2.appendQueryParameter("fe_data", str3).build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    final Uri uriRemoveQueryParametersSafely = SchemaUtilsKt.removeQueryParametersSafely(uriBuild, CollectionsKt__CollectionsKt.arrayListOf("show_on_success", "preload_popup"));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("GlobalPopupManager [tryShowLynxPopup]: bid = ");
                    sb3.append(str);
                    sb3.append(", schema = ");
                    sb3.append(uriRemoveQueryParametersSafely);
                    LJFF(StringBuilderCache.release(sb3));
                    IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get(str, IPreRenderService.class);
                    if (iPreRenderService == null) {
                        LJFF("GlobalPopupManager [tryShowLynxPopup]=failed: PreRender Service Failed Invalid IPreRenderServiceWithBundle");
                        C2309441FLf.LIZ(1, resourceId, cycleId, null);
                        LJIIIZ(MainState.PRERENDER_ERROR_SERVICE_NULL);
                        LJIILIIL(j, resourceId, cycleId);
                        return;
                    }
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                        LJFF("GlobalPopupManager [tryShowLynxPopup]: Start PreRender");
                        final String str5 = str;
                        iPreRenderService.preRender(uriRemoveQueryParametersSafely, fragmentActivity, -1L, new IPreRenderCallback() { // from class: X.1FQs
                            /* JADX WARN: Type inference failed for: r10v1, types: [X.1FQx, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
                            /* JADX WARN: Type inference failed for: r5v0, types: [X.1FQv, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
                            @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                            public final void onSuccess(String sessionId) {
                                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                                GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup] [preRender]: PreRender Success");
                                if (fragmentActivity.isFinishing()) {
                                    GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup] [preRender]=failed: ActivityFinishedException");
                                    C2309441FLf.LIZJ(0, 6, resourceId, cycleId);
                                    C2309441FLf.LIZ(2, resourceId, cycleId, null);
                                    GlobalPopupManager.LJIIIZ(MainState.CONTEXT_FINISHING);
                                    GlobalPopupManager.LJII();
                                    return;
                                }
                                final String str6 = str5;
                                final Uri uri2 = uriRemoveQueryParametersSafely;
                                final FragmentActivity fragmentActivity2 = fragmentActivity;
                                final String str7 = resourceId;
                                final String str8 = cycleId;
                                final long j2 = j;
                                final C154G c154g2 = c154g;
                                final ?? r5 = new JsEventSubscriber() { // from class: X.1FQv
                                    /* JADX WARN: Type inference failed for: r12v0, types: [X.0dMD] */
                                    /* JADX WARN: Type inference failed for: r13v0, types: [X.0dME] */
                                    /* JADX WARN: Type inference failed for: r14v0, types: [X.0dMF] */
                                    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                                    public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws NumberFormatException {
                                        String string;
                                        C2310931FQy c2310931FQy;
                                        final String strLJIIIZ;
                                        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                                        Disposable disposable = GlobalPopupManager.LJ;
                                        if (disposable != null) {
                                            disposable.dispose();
                                        }
                                        EventCenter.unregisterJsEventSubscriber("pageReady", this);
                                        EventCenter.unregisterJsEventSubscriber("pageNotReady", this);
                                        XReadableMap params = jsEvent.getParams();
                                        if (params == null || (string = params.getString("code")) == null) {
                                            string = "0";
                                        }
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("GlobalPopupManager [tryShowLynxPopup] [registerPageReady]: Receive PageReady Event, Code = ");
                                        sb4.append(string);
                                        sb4.append("-----------------");
                                        GlobalPopupManager.LJFF(StringBuilderCache.release(sb4));
                                        if (!Intrinsics.areEqual(ProfileManager.VERSION, string)) {
                                            GlobalPopupManager.LJIIIZ(MainState.WRONG_PAGE_READY);
                                            C2309441FLf.LIZ(4, str7, str8, null);
                                            GlobalPopupManager.LJIILIIL(j2, str7, str8);
                                            return;
                                        }
                                        C2309441FLf.LIZ(0, str7, str8, null);
                                        C1FR0 c1fr0LIZIZ2 = GlobalPopupManager.LIZIZ(c154g2);
                                        final boolean zLJII = true;
                                        if (c1fr0LIZIZ2.LIZ) {
                                            GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup] [registerPageReady]: Recheck Complete! Ready to Show Lynx");
                                            final FragmentActivity fragmentActivity3 = fragmentActivity2;
                                            Uri uri3 = uri2;
                                            final String str9 = str7;
                                            final String str10 = str8;
                                            String str11 = str6;
                                            final long j3 = j2;
                                            GlobalSettingStore globalSettingStoreLIZ = C1109350eri.LIZ(GlobalPopupManager.LIZIZ, str9);
                                            if (globalSettingStoreLIZ != null) {
                                                c2310931FQy = globalSettingStoreLIZ.LJ;
                                                if (c2310931FQy != null) {
                                                    zLJII = c2310931FQy.LJII();
                                                }
                                            } else {
                                                c2310931FQy = null;
                                            }
                                            if (c2310931FQy == null || (strLJIIIZ = c2310931FQy.LJIIIZ()) == null) {
                                                strLJIIIZ = "f2_unknown_token";
                                            }
                                            final ?? r12 = new JsEventSubscriber() { // from class: X.0dMD
                                                public final /* synthetic */ String a = "lynxPopupSetDNDMode";

                                                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                                                public void onReceiveJsEvent(Js2NativeEvent jsEvent2) {
                                                    Intrinsics.checkNotNullParameter(jsEvent2, "jsEvent");
                                                    if (Intrinsics.areEqual(jsEvent2.getEventName(), this.a)) {
                                                        long jLIZLLL = GlobalPopupManager.LIZLLL();
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]: receive lynxPopupSetDNDMode event in ");
                                                        sb5.append(GlobalPopupManager.LJ(jLIZLLL));
                                                        GlobalPopupManager.LJFF(StringBuilderCache.release(sb5));
                                                        GlobalPopupManager.LJIIJJI = true;
                                                        C1091760ePL.LIZ.storeLong("do_not_disturb", jLIZLLL);
                                                        C1091760ePL.LIZ();
                                                    }
                                                }
                                            };
                                            final ?? r13 = new JsEventSubscriber() { // from class: X.0dME
                                                public final /* synthetic */ String a = "lynxPopupSetCloseClick";

                                                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                                                public void onReceiveJsEvent(Js2NativeEvent jsEvent2) {
                                                    Intrinsics.checkNotNullParameter(jsEvent2, "jsEvent");
                                                    if (Intrinsics.areEqual(jsEvent2.getEventName(), this.a)) {
                                                        long jLIZLLL = GlobalPopupManager.LIZLLL();
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]: receive lynxPopupSetCloseClick event in ");
                                                        sb5.append(GlobalPopupManager.LJ(jLIZLLL));
                                                        GlobalPopupManager.LJFF(StringBuilderCache.release(sb5));
                                                        GlobalPopupManager.LJIIJJI = true;
                                                        C1091760ePL.LIZIZ(jLIZLLL);
                                                    }
                                                }
                                            };
                                            final ?? r14 = new JsEventSubscriber() { // from class: X.0dMF
                                                public final /* synthetic */ String a = "lynxPopupClearCloseCount";

                                                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                                                public void onReceiveJsEvent(Js2NativeEvent jsEvent2) {
                                                    Intrinsics.checkNotNullParameter(jsEvent2, "jsEvent");
                                                    if (Intrinsics.areEqual(jsEvent2.getEventName(), this.a)) {
                                                        GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]: receive lynxPopupClearCloseCount event");
                                                        GlobalPopupManager.LJIIJJI = true;
                                                        C1091760ePL.LIZ();
                                                    }
                                                }
                                            };
                                            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                                            routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.1FQt
                                                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                                public final void onLoadSuccess(IBulletUIComponent component) {
                                                    Intrinsics.checkNotNullParameter(component, "component");
                                                    GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]: onLoadSuccess ");
                                                    C2309441FLf.LIZLLL(1, str9, str10);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                                public final void onClose(IBulletUIComponent component) {
                                                    String str12;
                                                    Intrinsics.checkNotNullParameter(component, "component");
                                                    GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]: onClose ");
                                                    GlobalPopupManager.LIZJ(150, j3, strLJIIIZ);
                                                    C1354570lFE c1354570lFE2 = GlobalPopupManager.LJIIIIZZ;
                                                    if (c1354570lFE2 != null) {
                                                        c1354570lFE2.a = false;
                                                    }
                                                    if (zLJII) {
                                                        InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "globalPopupManager", fragmentActivity3, false, false, null);
                                                    }
                                                    if (!GlobalPopupManager.LJIIJJI) {
                                                        GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]: onClose 补偿埋点+频控");
                                                        Keva keva = C1091760ePL.LIZ;
                                                        C1091760ePL.LIZIZ(GlobalPopupManager.LIZLLL());
                                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                                        C1354570lFE c1354570lFE3 = GlobalPopupManager.LJIIIIZZ;
                                                        if (c1354570lFE3 == null || (str12 = c1354570lFE3.c) == null) {
                                                            str12 = "";
                                                        }
                                                        eventMapBuilderNewBuilder.appendParam("enter_from", str12);
                                                        eventMapBuilderNewBuilder.appendParam("activity_name", str9);
                                                        eventMapBuilderNewBuilder.appendParam("click_type", "close");
                                                        eventMapBuilderNewBuilder.appendParam("rid", str10);
                                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager", "com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager$realShowLynxPopup$1", "onClose", "(Lcom/bytedance/ies/bullet/service/base/api/IBulletUIComponent;)V", "0");
                                                    }
                                                    EventCenter.unregisterJsEventSubscriber("lynxPopupSetDNDMode", r12);
                                                    EventCenter.unregisterJsEventSubscriber("lynxPopupSetCloseClick", r13);
                                                    EventCenter.unregisterJsEventSubscriber("lynxPopupClearCloseCount", r14);
                                                    C1149970fvE.LJI(new Runnable() { // from class: X.0qHl
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            IPreRenderServiceWithBundle iPreRenderServiceWithBundle;
                                                            IPreRenderServiceWithBundle iPreRenderServiceWithBundle2;
                                                            WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
                                                            try {
                                                                StandardServiceManager standardServiceManager = StandardServiceManager.INSTANCE;
                                                                Object obj = standardServiceManager.get("BDUG_BID", IPreRenderService.class);
                                                                if ((obj instanceof IPreRenderServiceWithBundle) && (iPreRenderServiceWithBundle2 = (IPreRenderServiceWithBundle) obj) != null) {
                                                                    iPreRenderServiceWithBundle2.clear();
                                                                }
                                                                Object obj2 = standardServiceManager.get("default_bid", IPreRenderService.class);
                                                                if ((obj2 instanceof IPreRenderServiceWithBundle) && (iPreRenderServiceWithBundle = (IPreRenderServiceWithBundle) obj2) != null) {
                                                                    iPreRenderServiceWithBundle.clear();
                                                                }
                                                            } catch (Exception e2) {
                                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.f2.glo4", "clepre1renca", "java/lang/Exception", ProfileManager.VERSION);
                                                                GlobalPopupManager.LJFF("GlobalPopupManager [clearPreRenderCache]=failed: exception is " + e2);
                                                            }
                                                        }
                                                    });
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                                public final void onOpen(IBulletUIComponent component) {
                                                    Intrinsics.checkNotNullParameter(component, "component");
                                                    WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]: tryTime=");
                                                    sb5.append(C2309441FLf.LIZ);
                                                    sb5.append(", onOpen: resourceId=");
                                                    sb5.append(str9);
                                                    sb5.append(", cycleId=");
                                                    sb5.append(str10);
                                                    sb5.append(", token=");
                                                    sb5.append(strLJIIIZ);
                                                    GlobalPopupManager.LJFF(StringBuilderCache.release(sb5));
                                                    C2309441FLf.LIZLLL(0, str9, str10);
                                                    C2309441FLf.LIZJ(1, 0, str9, str10);
                                                    GlobalPopupManager.LJIIIZ(MainState.LYNX_POPUP_SHOW_SUCCESS);
                                                    GlobalPopupManager.LIZJ(50, j3, strLJIIIZ);
                                                    if (zLJII) {
                                                        InterceptVideoPlayImpl.LIZJ().LIZIZ(true, "", "globalPopupManager", fragmentActivity3, false, false, null);
                                                    }
                                                    long jLIZLLL = GlobalPopupManager.LIZLLL();
                                                    C1354570lFE c1354570lFE2 = GlobalPopupManager.LJIIIIZZ;
                                                    if (c1354570lFE2 != null) {
                                                        c1354570lFE2.a = true;
                                                    }
                                                    C1354570lFE c1354570lFE3 = GlobalPopupManager.LJIIIIZZ;
                                                    if (c1354570lFE3 != null) {
                                                        c1354570lFE3.b = zLJII;
                                                    }
                                                    Keva keva = C1091760ePL.LIZ;
                                                    C1091760ePL.LIZJ(str9, str10);
                                                    C1091760ePL.LIZLLL(jLIZLLL);
                                                    GlobalPopupManager.LJIIIZ = false;
                                                    GlobalPopupManager.LJIIJJI = false;
                                                    EventCenter.registerJsEventSubscriber("lynxPopupSetDNDMode", r12);
                                                    EventCenter.registerJsEventSubscriber("lynxPopupSetCloseClick", r13);
                                                    EventCenter.registerJsEventSubscriber("lynxPopupClearCloseCount", r14);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                                                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                                                    GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup][realShowLynxPopup]=failed: onLoadFailed ");
                                                    C2309441FLf.LIZLLL(2, str9, str10);
                                                    GlobalPopupManager.LJIIIZ(MainState.LYNX_POPUP_SHOW_FAILED);
                                                    GlobalPopupManager.LJIILIIL(j3, str9, str10);
                                                }
                                            });
                                            BulletSdk.INSTANCE.open(fragmentActivity3, uri3, routerOpenConfig, str11);
                                            return;
                                        }
                                        GlobalPopupManager.LJIIIZ = false;
                                        C2309441FLf.LIZJ(0, 1, str7, str8);
                                        if (!c1fr0LIZIZ2.LIZIZ) {
                                            return;
                                        }
                                        GlobalPopupManager.LJII();
                                    }
                                };
                                final ?? r10 = new JsEventSubscriber() { // from class: X.1FQx
                                    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                                    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                                        String string;
                                        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                                        Disposable disposable = GlobalPopupManager.LJ;
                                        if (disposable != null) {
                                            disposable.dispose();
                                        }
                                        EventCenter.unregisterJsEventSubscriber("pageReady", this);
                                        EventCenter.unregisterJsEventSubscriber("pageNotReady", this);
                                        XReadableMap params = jsEvent.getParams();
                                        if (params == null || (string = params.getString("code")) == null) {
                                            string = "0";
                                        }
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("GlobalPopupManager [tryShowLynxPopup] [registerPageReady]: Receive PageNotReady Event, Code = ");
                                        sb4.append(string);
                                        sb4.append("-----------------");
                                        GlobalPopupManager.LJFF(StringBuilderCache.release(sb4));
                                        C2309441FLf.LIZ(4, str7, str8, null);
                                        GlobalPopupManager.LJIIIZ = false;
                                        if (!Intrinsics.areEqual(ProfileManager.VERSION, string)) {
                                            GlobalPopupManager.LJIIIZ(MainState.WRONG_PAGE_NOT_READY);
                                            C2309441FLf.LIZJ(0, 9, str7, str8);
                                        } else {
                                            GlobalPopupManager.LJIIIZ(MainState.PAGE_NOT_READY);
                                            C2309441FLf.LIZJ(0, 8, str7, str8);
                                            GlobalPopupManager.LJII();
                                        }
                                    }
                                };
                                EventCenter.registerJsEventSubscriber("pageReady", (JsEventSubscriber) r5, sessionId);
                                EventCenter.registerJsEventSubscriber("pageNotReady", (JsEventSubscriber) r10, sessionId);
                                Disposable disposable = GlobalPopupManager.LJ;
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                                GlobalPopupManager.LJ = Observable.timer(((Number) PageReadyTimerExperiment.LIZ.getValue()).longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager$registerPageReady$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                                        GlobalPopupManager.LJFF("GlobalPopupManager [tryShowLynxPopup] [registerPageReady]=failed: Timeout Still Do Not Receive Page Ready");
                                        EventCenter.unregisterJsEventSubscriber("pageReady", r5);
                                        EventCenter.unregisterJsEventSubscriber("pageNotReady", r10);
                                        C2309441FLf.LIZ(4, str7, str8, null);
                                        GlobalPopupManager.LJIIIZ(MainState.PAGE_READY_TIME_OUT);
                                        GlobalPopupManager.LJIILIIL(j2, str7, str8);
                                        return Unit.INSTANCE;
                                    }
                                }, 58), new AConsumerS128S0100000_41((Function1) AFLambdaS383S0000000_25.get$arr$(536), 58));
                            }

                            @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                            public final void onFailed(PoolResult result, String str6) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("GlobalPopupManager [tryShowLynxPopup] [preRender]=failed: ErrorMsg=");
                                sb4.append(str6);
                                GlobalPopupManager.LJFF(StringBuilderCache.release(sb4));
                                C2309441FLf.LIZ(5, resourceId, cycleId, str6);
                                GlobalPopupManager.LJIIIZ(MainState.PRERENDER_FAILED);
                                GlobalPopupManager.LJIILIIL(j, resourceId, cycleId);
                            }
                        }, new C1529110pmk(fragmentActivity, uriRemoveQueryParametersSafely, "BDUG_BID"));
                        return;
                    } else {
                        LJFF("GlobalPopupManager [tryShowLynxPopup]=failed: Context is Null");
                        C2309441FLf.LIZ(2, resourceId, cycleId, null);
                        LJIIIZ(MainState.PRERENDER_ERROR_CONTEXT_NULL);
                        LJIILIIL(j, resourceId, cycleId);
                        return;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.f2.glo4", "trslypop", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("GlobalPopupManager [tryShowLynxPopup]=failed: target url parse error: ");
                    sb4.append(e2);
                    LJFF(StringBuilderCache.release(sb4));
                    LJIIIZ(MainState.SCHEMA_IS_WRONG);
                    LJIILIIL(j, resourceId, cycleId);
                    return;
                }
            }
            LJFF("GlobalPopupManager [tryShowLynxPopup]=failed: target url is null or empty");
            LJIIIZ(MainState.SCHEMA_IS_WRONG);
            LJIILIIL(j, resourceId, cycleId);
            return;
        }
        if (c1fr0LIZIZ.LIZIZ && !LJIIIZ) {
            LJII();
            return;
        }
        if (LJIIIZ) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("GlobalPopupManager [tryShowLynxPopup]: failed, other task is tryShowing, shouldShow=");
            sb5.append(c1fr0LIZIZ.LIZ);
            sb5.append(", shouldRetry=");
            sb5.append(c1fr0LIZIZ.LIZIZ);
            LJFF(StringBuilderCache.release(sb5));
        }
    }

    public static void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("GlobalPopupManager", msg);
    }

    public static void LJIIIZ(MainState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        MainState mainState = C1FR2.LIZ;
        C1FR2.LIZ = state;
    }

    public static void LJIIJ(NativeState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        MainState mainState = C1FR2.LIZ;
        C1FR2.LIZIZ = state;
    }

    public static String LJ(long j) {
        String str = LIZJ.format(new Date(j * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static void LJIIIIZZ(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Observable.timer(0L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS888S0100000_4(action, (Function0<Unit>) 706), 58), new AConsumerS128S0100000_41((Function1) AFLambdaS383S0000000_25.get$arr$(537), 58));
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x04cb, code lost:
    
        if (r1 >= (r3 - r15)) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x035c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1FR0 LIZIZ(X.C154G r29) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager.LIZIZ(X.154G):X.1FR0");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.util.List r12, java.util.List r13) {
        /*
            Method dump skipped, instructions count: 1168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager.LIZ(java.util.List, java.util.List):boolean");
    }

    public static void LIZJ(int i, long j, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("activityTime", new JsonPrimitive((Number) Long.valueOf(j * 1000)));
        C1259590im2.LIZJ(token, BusinessTokenType.SPEC_F2_POPUP, i, jsonObject);
    }

    public static void LJIILIIL(final long j, final String resourceId, final String cycleId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        LJFF("GlobalPopupManager [tryShowNativePopup]: Start Trying Show Native Popup--------------------");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("an", resourceId);
        eventJsonBuilderNewBuilder.addValuePair("cid", cycleId);
        TerminalMonitor.monitorStatusRate("monitor_f2_dg_native", 0, eventJsonBuilderNewBuilder.build());
        LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager$tryShowNativePopup$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z;
                WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
                final String resourceId2 = resourceId;
                final String cycleId2 = cycleId;
                final long j2 = j;
                final GlobalSettingStore globalSettingStoreLIZ = C1109350eri.LIZ(GlobalPopupManager.LIZIZ, resourceId2);
                if (globalSettingStoreLIZ == null) {
                    GlobalPopupManager.LJFF("GlobalPopupManager [checkResourceAndShow]: native setting == null");
                    C2309441FLf.LIZJ(0, 4, resourceId2, cycleId2);
                    GlobalPopupManager.LJIIJ(NativeState.NO_ACTIVITY_SETTINGS);
                    GlobalPopupManager.LJII();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GlobalPopupManager [checkResourceAndShow]: find ");
                    sb.append(resourceId2);
                    GlobalPopupManager.LJFF(StringBuilderCache.release(sb));
                    Function1<C2185721AZj, Unit> function1 = new Function1<C2185721AZj, Unit>() { // from class: com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager$checkResourceAndShow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C2185721AZj c2185721AZj) {
                            final C2185721AZj it = c2185721AZj;
                            Intrinsics.checkNotNullParameter(it, "it");
                            GlobalPopupManager.LJFF("GlobalPopupManager [checkResourceAndShow]: check resource done ready to show");
                            final String str = resourceId2;
                            final String str2 = cycleId2;
                            final long j3 = j2;
                            C1149970fvE.LJI(new Runnable() { // from class: X.1FQw
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
                                /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
                                /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.String] */
                                /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
                                /* JADX WARN: Type inference failed for: r4v6, types: [int] */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void run() {
                                    /*
                                        Method dump skipped, instructions count: 493
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2310911FQw.run():void");
                                }
                            });
                            return Unit.INSTANCE;
                        }
                    };
                    final AFLambdaS410S0000000_50 failed = AFLambdaS410S0000000_50.get$arr$(84);
                    Intrinsics.checkNotNullParameter(resourceId2, "resourceId");
                    Intrinsics.checkNotNullParameter(cycleId2, "cycleId");
                    Intrinsics.checkNotNullParameter(failed, "failed");
                    C2310931FQy c2310931FQy = globalSettingStoreLIZ.LJ;
                    final String strLIZ = null;
                    if (c2310931FQy != null) {
                        final String strLIZ2 = c2310931FQy.LIZ();
                        C1FR1 c1fr1LJ = c2310931FQy.LJ();
                        if (c1fr1LJ != null) {
                            strLIZ = c1fr1LJ.LIZ();
                        }
                        if (C098S.LIZ(Boolean.valueOf(c2310931FQy.LJIIJ()))) {
                            CrashlyticsWrapper.log("GlobalPopupManager", "GlobalPopupManager [checkSettingResource]: current setting do not use native");
                            C2309441FLf.LIZJ(0, 5, resourceId2, cycleId2);
                            failed.invoke("盖亚配置不能使用本地弹窗");
                        } else {
                            if (strLIZ2 != null && strLIZ2.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                CrashlyticsWrapper.log("GlobalPopupManager", "GlobalPopupManager [checkSettingResource]: background url is empty");
                                C2309441FLf.LIZJ(0, 2, resourceId2, cycleId2);
                                failed.invoke("盖亚配置背景URL为空");
                            } else if (strLIZ != null && strLIZ.length() != 0) {
                                final ALambdaS319S0300000_46 aLambdaS319S0300000_46 = new ALambdaS319S0300000_46((Function1) function1, (Function1<? super C2185721AZj, Unit>) c2310931FQy, (C2310931FQy) globalSettingStoreLIZ, (GlobalSettingStore) 17);
                                final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.specact.f2.GlobalSettingStore$checkSettingResource$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                        Throwable it = th;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        failed.invoke("资源下载失败");
                                        C2309441FLf.LIZJ(0, 7, resourceId2, cycleId2);
                                        String str = globalSettingStoreLIZ.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("GlobalSettingStore [checkSettingResource]: error : ");
                                        sb2.append(it);
                                        CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb2));
                                        return Unit.INSTANCE;
                                    }
                                };
                                final C2185701AZh c2185701AZh = (C2185701AZh) globalSettingStoreLIZ.LIZJ.getValue();
                                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.1AZf
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(final ObservableEmitter<String> emitter) {
                                        boolean z2;
                                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                                        String str = strLIZ2;
                                        if (str != null && str.length() != 0) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            CrashlyticsWrapper.log(4, globalSettingStoreLIZ.LIZIZ, "GlobalSettingStore [getImgDownloadOb]: url is empty");
                                            emitter.onNext(ProfileManager.VERSION);
                                            return;
                                        }
                                        String str2 = globalSettingStoreLIZ.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("GlobalSettingStore [getImgDownloadOb]: ");
                                        sb2.append(strLIZ2);
                                        CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb2));
                                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ2);
                                        lightenImageRequestBuilderLoad.with(globalSettingStoreLIZ.LIZ);
                                        final GlobalSettingStore globalSettingStore = globalSettingStoreLIZ;
                                        final String str3 = strLIZ2;
                                        final C2185701AZh c2185701AZh2 = c2185701AZh;
                                        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.1AZg
                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onCanceled() {
                                            }

                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onProgress(float f) {
                                            }

                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onCompleted(Bitmap bitmap) {
                                                C1275970jCS.LIZ(bitmap);
                                                c2185701AZh2.LIZ = bitmap;
                                                String str4 = globalSettingStore.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("GlobalSettingStore [getImgDownloadOb] onCompleted: ");
                                                sb3.append(str3);
                                                CrashlyticsWrapper.log(4, str4, StringBuilderCache.release(sb3));
                                                emitter.onNext(ProfileManager.VERSION);
                                            }

                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onFailed(Throwable th) {
                                                String str4 = globalSettingStore.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("GlobalSettingStore [getImgDownloadOb] onFailed: ");
                                                sb3.append(str3);
                                                CrashlyticsWrapper.log(4, str4, StringBuilderCache.release(sb3));
                                                C2185701AZh c2185701AZh3 = c2185701AZh2;
                                                c2185701AZh3.LIZ = null;
                                                c2185701AZh3.getClass();
                                                emitter.tryOnError(new Throwable("图片下载失败"));
                                            }
                                        });
                                    }
                                });
                                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                                final C2185701AZh c2185701AZh2 = (C2185701AZh) globalSettingStoreLIZ.LIZLLL.getValue();
                                Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.1AZf
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(final ObservableEmitter<String> emitter) {
                                        boolean z2;
                                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                                        String str = strLIZ;
                                        if (str != null && str.length() != 0) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        if (z2) {
                                            CrashlyticsWrapper.log(4, globalSettingStoreLIZ.LIZIZ, "GlobalSettingStore [getImgDownloadOb]: url is empty");
                                            emitter.onNext(ProfileManager.VERSION);
                                            return;
                                        }
                                        String str2 = globalSettingStoreLIZ.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("GlobalSettingStore [getImgDownloadOb]: ");
                                        sb2.append(strLIZ);
                                        CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb2));
                                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ);
                                        lightenImageRequestBuilderLoad.with(globalSettingStoreLIZ.LIZ);
                                        final GlobalSettingStore globalSettingStore = globalSettingStoreLIZ;
                                        final String str3 = strLIZ;
                                        final C2185701AZh c2185701AZh22 = c2185701AZh2;
                                        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.1AZg
                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onCanceled() {
                                            }

                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onProgress(float f) {
                                            }

                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onCompleted(Bitmap bitmap) {
                                                C1275970jCS.LIZ(bitmap);
                                                c2185701AZh22.LIZ = bitmap;
                                                String str4 = globalSettingStore.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("GlobalSettingStore [getImgDownloadOb] onCompleted: ");
                                                sb3.append(str3);
                                                CrashlyticsWrapper.log(4, str4, StringBuilderCache.release(sb3));
                                                emitter.onNext(ProfileManager.VERSION);
                                            }

                                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                            public final void onFailed(Throwable th) {
                                                String str4 = globalSettingStore.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("GlobalSettingStore [getImgDownloadOb] onFailed: ");
                                                sb3.append(str3);
                                                CrashlyticsWrapper.log(4, str4, StringBuilderCache.release(sb3));
                                                C2185701AZh c2185701AZh3 = c2185701AZh22;
                                                c2185701AZh3.LIZ = null;
                                                c2185701AZh3.getClass();
                                                emitter.tryOnError(new Throwable("图片下载失败"));
                                            }
                                        });
                                    }
                                });
                                Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                                Observable.zip(observableCreate, observableCreate2, new BiFunction(AFLambdaS426S0000000_13.get$arr$(52)) { // from class: X.1AZk
                                    public final /* synthetic */ Function2 LIZ;

                                    {
                                        Intrinsics.checkNotNullParameter(function, "function");
                                        this.LIZ = function;
                                    }

                                    @Override // io.reactivex.functions.BiFunction
                                    public final /* synthetic */ Object apply(Object obj, Object obj2) {
                                        return this.LIZ.invoke(obj, obj2);
                                    }
                                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<String>() { // from class: X.08Co
                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                        CrashlyticsWrapper.log(4, globalSettingStoreLIZ.LIZIZ, "GlobalSettingStore [downloadImage] onComplete: ");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        CrashlyticsWrapper.log(4, globalSettingStoreLIZ.LIZIZ, "GlobalSettingStore [downloadImage] onError: ");
                                        function12.invoke(e);
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(String str) {
                                        String t2 = str;
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        String str2 = globalSettingStoreLIZ.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("GlobalSettingStore [downloadImage] onNext: ");
                                        sb2.append(t2);
                                        CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb2));
                                        aLambdaS319S0300000_46.invoke();
                                    }
                                });
                            } else {
                                CrashlyticsWrapper.log("GlobalPopupManager", "GlobalPopupManager [checkSettingResource]: background url is empty");
                                C2309441FLf.LIZJ(0, 3, resourceId2, cycleId2);
                                failed.invoke("盖亚配置主按钮URL为空");
                            }
                        }
                    } else {
                        GlobalPopupManager.LJFF("GlobalPopupManager [checkSettingResource]: native setting == null");
                        C2309441FLf.LIZJ(0, 4, resourceId2, cycleId2);
                        failed.invoke("盖亚配置为空");
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
