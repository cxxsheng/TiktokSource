package com.ss.android.ugc.aweme.commercialize.service;

import X.AbstractC1559250qZM;
import X.AbstractC1566370qkq;
import X.AnonymousClass1980;
import X.C0LML;
import X.C1231970i3U;
import X.C1347080l39;
import X.C146D;
import X.C1554280qRL;
import X.C1554520qRj;
import X.C1555320qT1;
import X.C1565710qjm;
import X.C1570370qrI;
import X.C16YH;
import X.C16YM;
import X.C199I;
import X.C19PI;
import X.C20234413zf;
import X.C20834716Yc;
import X.C21400218iD;
import X.C21401218iN;
import X.C21426618mT;
import X.C21629519e6;
import X.C410370FwG;
import X.C701360RWh;
import X.C788050Uoy;
import X.C788130Up6;
import X.C951620alJ;
import X.C951990alu;
import X.InterfaceC1005800cAh;
import X.InterfaceC1056080dTn;
import X.InterfaceC1146810fq8;
import X.InterfaceC202373140i;
import X.InterfaceC21402018iV;
import X.InterfaceC762820TpN;
import X.InterfaceC944310aZW;
import Y.AObjectS318S0100000_27;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.LiteNoConsecutiveAdAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCheckDuplicateExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.abtest.TopViewAwemeUpdateAb;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentCore;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentsRegister;
import com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask;
import com.ss.android.ugc.aweme.commercialize.xigua.AwemeToXiguaSettings;
import com.ss.android.ugc.aweme.commercialize.xigua.xgvideo.UILynxXGVideoView;
import com.ss.android.ugc.aweme.common.presenter.InsertOutOfRangeException;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.TaskAnchorInfo;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommerceMaterialType;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommercePostBusinessType;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommercializeGlueService implements ICommercializeGlueService {
    public static volatile CommercializeGlueService LIZ;

    public static CommercializeGlueService LJJII() {
        if (LIZ == null) {
            synchronized (CommercializeGlueService.class) {
                if (LIZ == null) {
                    LIZ = new CommercializeGlueService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final C1570370qrI LJII() {
        return new C1570370qrI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LJIIIZ() {
        return C16YM.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LJIIJJI() {
        boolean z = C20834716Yc.LIZ;
        return C20834716Yc.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final AdFeedComponentCore LJIIL() {
        return new AdFeedComponentCore(false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final CommercializeGlueOpenService LJIJJ() {
        return new CommercializeGlueOpenService();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LIZJ() {
        return SplashAdServices.getSplashAdService().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final void LJIIJ() {
        SplashAdServices.LJII().LIZLLL(System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final void LJIJJLI() {
        C16YM.LIZ = null;
        C16YM.LIZIZ = false;
        C16YM.LIZJ = false;
        C16YM.LIZLLL = false;
        C16YM.LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final HashMap<InterfaceC944310aZW, Function1<C146D, BaseAdFeedComponent>> LJIL() {
        return (HashMap) AdFeedComponentsRegister.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final Gson LJJI() {
        Gson gson = GsonProvider.CC.get().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        return gson;
    }

    public static ICommercializeGlueService LJJIFFI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeGlueService.class, false);
        if (serviceFromMap != null) {
            return (ICommercializeGlueService) serviceFromMap;
        }
        return LJJII();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.19PI] */
    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final C19PI LJIIIIZZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AwemeToXiguaSettings.CommonConfig commonConfig = AwemeToXiguaSettings.LIZ;
        AwemeToXiguaSettings.CommonConfig commonConfig2 = (AwemeToXiguaSettings.CommonConfig) settingsManager.getValueSafely("aweme_to_xigua", AwemeToXiguaSettings.CommonConfig.class, commonConfig);
        if (commonConfig2 != null) {
            commonConfig = commonConfig2;
        }
        if (!commonConfig.getInjectXgLynxVideoEnabled()) {
            return null;
        }
        return new AbstractC1559250qZM() { // from class: X.19PI
            @Override // X.AbstractC1559250qZM
            public final LynxUIWrapper<? extends View> LIZ(C1572290quO context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UILynxXGVideoView(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LIZ(Aweme aweme) {
        return C1565710qjm.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LJIJ(Aweme aweme) {
        if (!LJIILL(aweme) && LJIILIIL(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LJJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1565710qjm.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LJIILL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !awemeRawAdLIZIZ.isHardAd()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final List<Aweme> LJIILLIIL(Fragment fragment) {
        C1231970i3U c1231970i3U;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof C20234413zf) && (c1231970i3U = ((C20234413zf) fragment).v) != null && c1231970i3U.getAdapter() != null) {
            return c1231970i3U.getAdapter().getItems();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LJIILJJIL(FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            List<Fragment> fragments = fragmentManager.getFragments();
            if (!CollectionUtils.isEmpty(fragments)) {
                for (ActivityResultCaller activityResultCaller : fragments) {
                    if (activityResultCaller != null && !(activityResultCaller instanceof C0LML)) {
                        if (activityResultCaller instanceof DialogFragment) {
                            Dialog dialog = ((DialogFragment) activityResultCaller).getDialog();
                            if (dialog != null) {
                                return dialog.isShowing();
                            }
                        } else if (activityResultCaller instanceof InterfaceC1056080dTn) {
                            return ((InterfaceC1056080dTn) activityResultCaller).isShowing();
                        }
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final void init(Application application) {
        IAutoTrackerService iAutoTrackerServiceLIZIZ;
        Intrinsics.checkNotNullParameter(application, "application");
        application.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.197e
            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                C215289197c.LIZLLL.onConfigurationChanged(newConfig);
            }
        });
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAutoTrackerService.class, false);
        if (serviceFromMap != null) {
            iAutoTrackerServiceLIZIZ = (IAutoTrackerService) serviceFromMap;
        } else {
            iAutoTrackerServiceLIZIZ = AutoTrackerService.LIZIZ();
        }
        iAutoTrackerServiceLIZIZ.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            r2 = this;
            r1 = 1
            if (r3 == 0) goto L3c
            boolean r0 = r3.isAd()
            if (r0 == r1) goto L1d
            if (r3 == 0) goto L3c
            java.util.List r0 = r3.getCommerceConfigDataList()
            if (r0 == 0) goto L1e
            java.util.List r0 = r3.getCommerceConfigDataList()
            if (r0 == 0) goto L20
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L20
        L1d:
            return r1
        L1e:
            if (r3 == 0) goto L3c
        L20:
            com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct r0 = r3.getActivityPendant()
            if (r0 != 0) goto L1d
            if (r3 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.SpecialSticker r0 = r3.getSpecialSticker()
            if (r0 != 0) goto L1d
            if (r3 == 0) goto L3c
            com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo r0 = r3.getMicroAppInfo()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.model.MiniAppCard r0 = r0.getMiniAppCard()
            if (r0 != 0) goto L1d
        L3c:
            X.14IO r0 = X.C14IO.LIZ
            r0.getClass()
            boolean r0 = X.C14IO.LIZ(r3)
            if (r0 != 0) goto L1d
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService.LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final AdRouterTask LIZLLL(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1555320qT1.LIZ(params, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final void LJIJI(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C951620alJ.LIZ(i, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LIZIZ(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return AbstractC1566370qkq.LJIILLIIL(context, url, false, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final void LJI(final NationalTask nationalTask, Challenge challenge) {
        CommerceChallengeTask commerceChallengeTask;
        TaskMentionedUser taskMentionedUser;
        String string;
        Music music;
        if (nationalTask != null) {
            ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
            if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.setCommerceMaterialMonitorParams(new C199I("task_platform", CommercePostBusinessType.NATIONAL_TASK));
            }
            InterfaceC762820TpN interfaceC762820TpN = new InterfaceC762820TpN() { // from class: X.0l38
                @Override // X.InterfaceC762820TpN
                public final List<C199G> LIZ() {
                    TaskMentionedUser taskMentionedUser2;
                    String str;
                    String str2;
                    String str3;
                    ArrayList arrayList = new ArrayList();
                    List<Integer> optionalMaterials = nationalTask.getOptionalMaterials();
                    arrayList.add(C1347080l39.LIZ(CommerceMaterialType.TASK_INFO, nationalTask.getId()));
                    TaskAnchorInfo anchor = nationalTask.getAnchor();
                    if (anchor != null) {
                        arrayList.add(C1347080l39.LIZ(CommerceMaterialType.ANCHOR, String.valueOf(anchor.getType())));
                    }
                    String userId = null;
                    if (!C701360RWh.LIZJ(3, optionalMaterials) && !C410370FwG.LIZ(nationalTask.getMusicIds())) {
                        CommerceMaterialType commerceMaterialType = CommerceMaterialType.MUSIC;
                        List<String> musicIds = nationalTask.getMusicIds();
                        if (musicIds != null) {
                            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) musicIds);
                        } else {
                            str3 = null;
                        }
                        arrayList.add(C1347080l39.LIZ(commerceMaterialType, str3));
                    }
                    if (!C701360RWh.LIZJ(4, optionalMaterials) && !C410370FwG.LIZ(nationalTask.getStickerIds())) {
                        CommerceMaterialType commerceMaterialType2 = CommerceMaterialType.STICKER_ID;
                        List<String> stickerIds = nationalTask.getStickerIds();
                        if (stickerIds != null) {
                            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
                        } else {
                            str2 = null;
                        }
                        arrayList.add(C1347080l39.LIZ(commerceMaterialType2, str2));
                    }
                    if (!C701360RWh.LIZJ(2, optionalMaterials)) {
                        CommerceMaterialType commerceMaterialType3 = CommerceMaterialType.CHALLENGE_NAME;
                        List<String> challengeNames = nationalTask.getChallengeNames();
                        if (challengeNames != null) {
                            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) challengeNames);
                        } else {
                            str = null;
                        }
                        arrayList.add(C1347080l39.LIZ(commerceMaterialType3, str));
                    }
                    if (!C701360RWh.LIZJ(7, optionalMaterials)) {
                        CommerceMaterialType commerceMaterialType4 = CommerceMaterialType.MENTION_USER;
                        List<TaskMentionedUser> mentionedUsers = nationalTask.getMentionedUsers();
                        if (mentionedUsers != null && (taskMentionedUser2 = (TaskMentionedUser) CollectionsKt___CollectionsKt.firstOrNull((List) mentionedUsers)) != null) {
                            userId = taskMentionedUser2.getUserId();
                        }
                        arrayList.add(C1347080l39.LIZ(commerceMaterialType4, userId));
                    }
                    return arrayList;
                }
            };
            if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin != null) {
                iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin.fillOriginalCommerceMaterial(interfaceC762820TpN);
                return;
            }
            return;
        }
        if (challenge == null || !challenge.isCommerce() || (commerceChallengeTask = challenge.getCommerceChallengeTask()) == null) {
            return;
        }
        ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2 = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
        if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2 != null) {
            iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2.setCommerceMaterialMonitorParams(new C199I("challenge", CommercePostBusinessType.NATIONAL_TASK_CHALLENGE));
        }
        final ArrayList arrayList = new ArrayList();
        List<Integer> optionalMaterials = commerceChallengeTask.getOptionalMaterials();
        String id = commerceChallengeTask.getId();
        if (id != null) {
            arrayList.add(C1347080l39.LIZ(CommerceMaterialType.TASK_INFO, id));
        }
        TaskAnchorInfo anchor = commerceChallengeTask.getAnchor();
        if (anchor != null) {
            arrayList.add(C1347080l39.LIZ(CommerceMaterialType.ANCHOR, String.valueOf(anchor.getType())));
        }
        String userId = null;
        if (!C701360RWh.LIZJ(3, optionalMaterials) && !C410370FwG.LIZ(challenge.getConnectMusics())) {
            CommerceMaterialType commerceMaterialType = CommerceMaterialType.MUSIC;
            List<Music> connectMusics = challenge.getConnectMusics();
            if (connectMusics != null && (music = (Music) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusics)) != null) {
                string = Long.valueOf(music.getId()).toString();
            } else {
                string = null;
            }
            arrayList.add(C1347080l39.LIZ(commerceMaterialType, string));
        }
        if (!C701360RWh.LIZJ(4, optionalMaterials) && !TextUtils.isEmpty(challenge.getStickerId())) {
            arrayList.add(C1347080l39.LIZ(CommerceMaterialType.STICKER_ID, challenge.getStickerId()));
        }
        if (!C701360RWh.LIZJ(2, optionalMaterials)) {
            arrayList.add(C1347080l39.LIZ(CommerceMaterialType.CHALLENGE_NAME, challenge.getChallengeName()));
        }
        if (!C701360RWh.LIZJ(7, optionalMaterials)) {
            CommerceMaterialType commerceMaterialType2 = CommerceMaterialType.MENTION_USER;
            List<TaskMentionedUser> mentionedUsers = commerceChallengeTask.getMentionedUsers();
            if (mentionedUsers != null && (taskMentionedUser = (TaskMentionedUser) CollectionsKt___CollectionsKt.firstOrNull((List) mentionedUsers)) != null) {
                userId = taskMentionedUser.getUserId();
            }
            arrayList.add(C1347080l39.LIZ(commerceMaterialType2, userId));
        }
        if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2 == null) {
            return;
        }
        iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2.fillOriginalCommerceMaterial(new InterfaceC762820TpN() { // from class: X.0Tpo
            @Override // X.InterfaceC762820TpN
            public final List<C199G> LIZ() {
                return arrayList;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean LJIIZILJ(Fragment fragment, Aweme aweme) {
        InterfaceC202373140i adapter;
        Aweme awemeLIZ;
        InterfaceC1146810fq8 interfaceC1146810fq8;
        int i;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(fragment instanceof C20234413zf)) {
            return false;
        }
        C20234413zf c20234413zf = (C20234413zf) fragment;
        SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
        splashAdLogger.i("showOn awemeBySdk true");
        C1231970i3U c1231970i3U = c20234413zf.v;
        int curIndex = c1231970i3U.getCurIndex();
        InterfaceC202373140i adapter2 = c1231970i3U.getAdapter();
        int iLJJZ = C21629519e6.LJJZ(aweme, adapter2.getItems());
        if (iLJJZ >= 0) {
            Aweme item = adapter2.getItem(iLJJZ);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (item.isAd()) {
                i = 1;
            } else {
                i = 2;
            }
            AnonymousClass1980.LJJJ(applicationContext, aweme, i);
        }
        if (((Boolean) TopViewAwemeUpdateAb.LIZ.getValue()).booleanValue()) {
            aweme.setBlockAwemeUpdateForSplashAd(true);
            AwemeService.LJIJI().LLIIIZ(aweme);
        } else {
            aweme = AwemeService.LJIJI().LLIIIZ(aweme);
        }
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL != null) {
            awemeSplashInfoLJIILLIIL.setShown(false);
            awemeSplashInfoLJIILLIIL.contextTrackSent = false;
        }
        FreeFlowMemberServiceImpl.LJIJI().LIZJ(true);
        try {
            FragmentActivity activity = c20234413zf.getActivity();
            if (activity != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
                if (interfaceC1005800cAh != null && !interfaceC1005800cAh.isUnderRecommendFeed() && (interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, activity)) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("tabid", "homepage_hot");
                    bundle.putString("route_cid", "AwesomeSplashShowUtils_insert");
                    interfaceC1146810fq8.z81(bundle, activity);
                }
            }
            ((C788050Uoy) C21400218iD.LJ()).LIZIZ(aweme, false);
            int itemCount = c1231970i3U.getItemCount();
            splashAdLogger.i("showOn insert aweme " + aweme.getAid() + " index is " + curIndex + " before count " + c1231970i3U.getItemCount());
            if (iLJJZ >= 0 && ((Boolean) SplashAdCheckDuplicateExperiment.LIZJ.getValue()).booleanValue()) {
                c1231970i3U.deleteAwemeAtPosNew(curIndex, aweme);
            }
            c1231970i3U.insertItem(aweme, curIndex);
            int itemCount2 = c1231970i3U.getItemCount();
            splashAdLogger.i("showOn insert aweme " + aweme.getAid() + " index is " + curIndex + " after count " + c1231970i3U.getItemCount());
            if (itemCount + 1 == itemCount2) {
                AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(c1231970i3U, 5));
                if (((Boolean) LiteNoConsecutiveAdAb.LIZ.getValue()).booleanValue() && (adapter = c1231970i3U.getAdapter()) != null && (awemeLIZ = C951990alu.LIZ("insert", adapter.getItems())) != null) {
                    splashAdLogger.i("showOn 开屏和feed广告有连续 ，重排feed广告位置 到第三个 aid " + awemeLIZ.getAid());
                }
                C21426618mT.LIZ("品牌开屏", "插入数据成功");
            }
        } catch (InsertOutOfRangeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.spl.awe56", "ins", "com/ss/android/ugc/aweme/common/presenter/InsertOutOfRangeException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            SplashAdLogger.INSERT.i("showOn real insert aweme...error " + e);
        }
        c1231970i3U.setCurrentItem(curIndex, false);
        FreeFlowMemberServiceImpl.LJIJI().LIZJ(false);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final boolean openAdWebUrl(Context context, String url, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        return AdContainerServiceProvider.LIZ().LJIIL(new C1554280qRL(context, url, title, false, null, false, null, null, 4088));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final C21401218iN LJFF(FragmentActivity activity, Object viewHolder, Fragment feedItemFragment, Fragment feedFragment, InterfaceC21402018iV dataProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(feedFragment, "feedFragment");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        return new C21401218iN(activity, (IFeedViewHolder) viewHolder, feedItemFragment, feedFragment, dataProvider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService
    public final void LJ(String id, String title, String anchorTag, String ownerId, Map map, Map map2) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(anchorTag, "anchorTag");
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", id);
        jSONObject.put(MiPushMessage.KEY_TITLE, title);
        jSONObject.put("ownerId", ownerId);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AnchorTransData anchorTransData = new AnchorTransData("user_click", 13009, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, title, anchorTag, 1, id, null, null);
        anchorTransData.setEventParams(map);
        anchorTransData.setFinishEventParams(map2);
        EventBusWrapper.post(new C16YH(anchorTransData));
    }
}
