package com.ss.android.ugc.aweme.commercialize.depend;

import O.O;
import X.C1328930kZs;
import X.C1345970l1M;
import X.C1346750l2c;
import X.C1346810l2i;
import X.C1346860l2n;
import X.C1440650nU4;
import X.C1554520qRj;
import X.C1554530qRk;
import X.C1696880u9L;
import X.C19512111Fk;
import X.C1B0H;
import X.C2249061Cth;
import X.C562600LvD;
import X.C701360RWh;
import X.C811950VmQ;
import X.InterfaceC1323240kQh;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS10S1500000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CommerceChallengeDependImpl implements InterfaceC1323240kQh {
    public final IChallengeDetailService LIZ;

    @Override // X.InterfaceC1323240kQh
    public final void LIZ() {
    }

    @Override // X.InterfaceC1323240kQh
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1323240kQh
    public final String getSecUid() {
        return AccountProxyService.userService().getCurSecUserId();
    }

    @Override // X.InterfaceC1323240kQh
    public final void removeAVNationalTaskTips() {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().removeAVNationalTaskTips();
    }

    @Override // X.InterfaceC1323240kQh
    public final void removeVideoBindMaterial() {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().removeVideoBindMaterial();
    }

    public CommerceChallengeDependImpl() {
        IChallengeDetailService.LIZ.getClass();
        IChallengeDetailService iChallengeDetailServiceLIZ = ChallengeDetailServiceImpl.LIZ();
        Intrinsics.checkNotNull(iChallengeDetailServiceLIZ);
        this.LIZ = iChallengeDetailServiceLIZ;
    }

    @Override // X.InterfaceC1323240kQh
    public final void LIZJ(List<? extends Aweme> list) {
        this.LIZ.LIZJ(list);
    }

    @Override // X.InterfaceC1323240kQh
    public final void LIZLLL(List<? extends Aweme> list) {
        this.LIZ.LIZLLL(list);
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJ(view);
    }

    @Override // X.InterfaceC1323240kQh
    public final boolean LJIILLIIL(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return BdpApiUtils.isAppBrandSchema(schema);
    }

    @Override // X.InterfaceC1323240kQh
    public final void addChallenge(Challenge challenge) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addChallenge(challenge);
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJI(NationalTask nationalTask) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addNationalTask(C1346810l2i.LIZIZ(nationalTask));
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIIIIZZ(NationalTask nationalTask) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addAVNationalTaskTips(LJIJJ(C1346810l2i.LIZIZ(nationalTask)));
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIIL(Challenge challenge) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addAVNationalTaskTips(LJIJI(challenge));
    }

    @Override // X.InterfaceC1323240kQh
    public final FrameLayout LJFF(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewStub viewStub = (ViewStub) activity.findViewById(R.id.fws);
        if (viewStub != null) {
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            return (FrameLayout) viewInflate;
        }
        return (FrameLayout) activity.findViewById(R.id.c_r_res_0x7f0a19cd);
    }

    @Override // X.InterfaceC1323240kQh
    public final FrameLayout LJIIJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewStub viewStub = (ViewStub) activity.findViewById(R.id.ef0);
        if (viewStub != null) {
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
            return (FrameLayout) viewInflate;
        }
        return (FrameLayout) activity.findViewById(R.id.c_4_res_0x7f0a19b2);
    }

    public static C701360RWh LJIJI(Challenge challenge) {
        List<Music> connectMusics;
        Music music = null;
        if (challenge == null || challenge.getCommerceChallengeTask() == null) {
            return null;
        }
        CommerceChallengeTask commerceChallengeTask = challenge.getCommerceChallengeTask();
        Intrinsics.checkNotNull(commerceChallengeTask);
        String id = commerceChallengeTask.getId();
        String stickerId = challenge.getStickerId();
        if (!CollectionUtils.isEmpty(challenge.getConnectMusics()) && (connectMusics = challenge.getConnectMusics()) != null) {
            music = connectMusics.get(0);
        }
        Music music2 = music;
        String mvId = challenge.getMvId();
        CommerceChallengeTask commerceChallengeTask2 = challenge.getCommerceChallengeTask();
        Intrinsics.checkNotNull(commerceChallengeTask2);
        String stickerText = commerceChallengeTask2.getStickerText();
        ArrayList arrayList = new ArrayList();
        String challengeName = challenge.getChallengeName();
        if (challengeName == null) {
            challengeName = "";
        }
        arrayList.add(challengeName);
        CommerceChallengeTask commerceChallengeTask3 = challenge.getCommerceChallengeTask();
        Intrinsics.checkNotNull(commerceChallengeTask3);
        List<TaskMentionedUser> mentionedUsers = commerceChallengeTask3.getMentionedUsers();
        CommerceChallengeTask commerceChallengeTask4 = challenge.getCommerceChallengeTask();
        Intrinsics.checkNotNull(commerceChallengeTask4);
        return new C701360RWh(id, stickerId, music2, null, mvId, stickerText, arrayList, mentionedUsers, commerceChallengeTask4.getOptionalMaterials());
    }

    public static C701360RWh LJIJJ(AVNationalTask aVNationalTask) {
        String str;
        AVMusic aVMusic;
        String str2 = null;
        if (aVNationalTask == null) {
            return null;
        }
        String id = aVNationalTask.getId();
        List<String> stickerIds = aVNationalTask.getStickerIds();
        if (stickerIds != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
        } else {
            str = null;
        }
        List<AVMusic> connectMusic = aVNationalTask.getConnectMusic();
        if (connectMusic != null) {
            aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusic);
        } else {
            aVMusic = null;
        }
        List<String> mvIds = aVNationalTask.getMvIds();
        if (mvIds != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) mvIds);
        }
        return new C701360RWh(id, str, null, aVMusic, str2, aVNationalTask.getStickerText(), aVNationalTask.getChallengeNames(), aVNationalTask.getMentionedUsers(), aVNationalTask.getOptionalMaterials());
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIIJJI(NationalTask nationalTask) {
        String str;
        AVMusic aVMusic;
        if (nationalTask == null) {
            return;
        }
        VideoBindMaterial videoBindMaterialLIZ = C1346860l2n.LIZ(nationalTask);
        IExternalService.Companion companion = IExternalService.Companion;
        C701360RWh c701360RWh = null;
        String str2 = null;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addVideoBindMaterial(videoBindMaterialLIZ);
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService();
        if (videoBindMaterialLIZ != null) {
            List<String> stickerIds = videoBindMaterialLIZ.getStickerIds();
            if (stickerIds != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
            } else {
                str = null;
            }
            List<AVMusic> connectMusic = videoBindMaterialLIZ.getConnectMusic();
            if (connectMusic != null) {
                aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusic);
            } else {
                aVMusic = null;
            }
            List<String> mvIds = videoBindMaterialLIZ.getMvIds();
            if (mvIds != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) mvIds);
            }
            c701360RWh = new C701360RWh(null, str, null, aVMusic, str2, videoBindMaterialLIZ.getStickerText(), videoBindMaterialLIZ.getChallengeNames(), videoBindMaterialLIZ.getMentionedUsers(), videoBindMaterialLIZ.getOptionalMaterials());
        }
        iAVPublishServicePublishService.addAVNationalTaskTips(c701360RWh);
    }

    @Override // X.InterfaceC1323240kQh
    public final boolean openMiniApp(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1554520qRj c1554520qRj = new C1554520qRj(0);
        C1554530qRk c1554530qRk = c1554520qRj.LIZLLL;
        if (str == null) {
            str = "";
        }
        c1554530qRk.getClass();
        c1554530qRk.LIZ = str;
        C1554530qRk c1554530qRk2 = c1554520qRj.LIZLLL;
        c1554530qRk2.getClass();
        c1554530qRk2.LIZJ = "challenge";
        return AdRouterTaskFactoryServiceImpl.LJIILIIL().LJ(c1554520qRj, context).execute();
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIILJJIL(Activity activity, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJIILLIIL(aweme);
        if (activity == null) {
            return;
        }
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(aweme.getAid());
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("refer", "challenge");
        c1b0h.LIZIZ("video_from", "from_challenge");
        c1b0h.LIZIZ("challenge_id", str);
        c1b0h.LIZ(2, "video_type");
        c1b0h.LIZ(aweme.getEnterpriseType(), "profile_enterprise_type");
        c2249061Cth.LJI(activity, c1b0h.LIZJ());
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIILL(Activity activity, List<? extends Aweme> list, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C562600LvD.LIZ = C19512111Fk.LIZIZ.createAwemeModel(list);
        C1696880u9L.LIZ(aweme);
        if (activity == null) {
            return;
        }
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(aweme.getAid());
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("refer", "challenge");
        c1b0h.LIZIZ("video_from", "from_no_request");
        c1b0h.LIZ(2, "video_type");
        c1b0h.LIZ(aweme.getEnterpriseType(), "profile_enterprise_type");
        c2249061Cth.LJI(activity, c1b0h.LIZJ());
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIILIIL(Activity activity, String entry, String shootWay, String enterFrom, NationalTask nationalTask) {
        String str;
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (nationalTask == null) {
            return;
        }
        String id = nationalTask.getId();
        List<Aweme> duetAwemes = nationalTask.getDuetAwemes();
        if (nationalTask.getAnchor() == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        String dynamicActivityInfo = nationalTask.getDynamicActivityInfo();
        if (dynamicActivityInfo != null) {
            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).dynamicRecordService().fetchActivityInfo(dynamicActivityInfo);
        }
        String str3 = "";
        if (duetAwemes != null && (!duetAwemes.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : duetAwemes) {
                if (aweme.canDuetVideoType()) {
                    arrayList.add(aweme);
                }
            }
            if (!arrayList.isEmpty()) {
                ICommerceChallengeService iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ();
                List<String> stickerIds = nationalTask.getStickerIds();
                if (stickerIds != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
                } else {
                    str2 = null;
                }
                List<Integer> optionalMaterials = nationalTask.getOptionalMaterials();
                if (optionalMaterials != null) {
                    Iterator<Integer> it = optionalMaterials.iterator();
                    while (it.hasNext()) {
                        if (it.next().intValue() == 8) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    iCommerceChallengeServiceLJJ.LJII(Boolean.valueOf(z), arrayList, shootWay, enterFrom, null, id, str2, null, nationalTask);
                    iCommerceChallengeServiceLJJ.LIZ(activity);
                } else {
                    z = false;
                    iCommerceChallengeServiceLJJ.LJII(Boolean.valueOf(z), arrayList, shootWay, enterFrom, null, id, str2, null, nationalTask);
                    iCommerceChallengeServiceLJJ.LIZ(activity);
                }
            } else {
                if (id != null) {
                    str3 = id;
                }
                LJIJ(activity, enterFrom, shootWay, str3, str, nationalTask.getFlashId());
            }
        } else {
            if (id != null) {
                str3 = id;
            }
            LJIJ(activity, enterFrom, shootWay, str3, str, nationalTask.getFlashId());
        }
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addNationalTask(C1346810l2i.LIZIZ(nationalTask));
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().addAVNationalTaskTips(C1346750l2c.LIZ(C1346810l2i.LIZIZ(nationalTask)));
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIIIZ(final Context context, final String shootWay, String enterFrom, final Challenge challenge, final NationalTask nationalTask, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        final RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay(shootWay);
        builder.enterFrom(enterFrom);
        builder.creationId(UUID.randomUUID().toString());
        builder.translationType(3);
        builder.musicType(1);
        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("star_atlas_object", ""))) {
            HashMap<String, String> map = new HashMap<>();
            map.put("star_atlas_object", jSONObject.optString("star_atlas_object", ""));
            builder.starAtlasConfig(map);
        }
        Worker.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.commercialize.depend.CommerceChallengeDependImpl$goToShoot$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                Context context2 = context;
                if (context2 instanceof Activity) {
                    asyncServiceAsyncSpi.withDialog(context2);
                }
                asyncServiceAsyncSpi.execute(new ALambdaS10S1500000_28(shootWay, challenge, context, builder, this, nationalTask, 1));
            }
        });
    }

    public static void LJIJ(Activity activity, String str, String str2, String str3, String str4, String str5) {
        try {
            if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                return;
            }
            C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://openRecord");
            c1440650nU4.LIZLLL("enter_from", str);
            c1440650nU4.LIZLLL("shoot_way", str2);
            c1440650nU4.LIZLLL("recordParam", "task_platform");
            c1440650nU4.LIZLLL("task_id", str3);
            c1440650nU4.LIZLLL("has_shopping_cart_authority", str4);
            c1440650nU4.LIZLLL("is_limited", "0");
            c1440650nU4.LIZLLL("group", ProfileManager.VERSION);
            if (str5 != null && str5.length() > 0) {
                c1440650nU4.LIZIZ("is_quick_flash", 1);
                c1440650nU4.LIZLLL("flash_mob_id", str5);
            }
            C811950VmQ.LIZ().startAdsAppActivity(activity, c1440650nU4.LJ());
            IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("shoot_way", str2);
            eventMapBuilderNewBuilder.appendParam("task_id", str3);
            eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
            iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.dep.com307", "gotsho4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJIIZILJ(Activity activity, List list, Aweme aweme, int i, Challenge challenge, C1328930kZs view) {
        String cid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(view, "view");
        C562600LvD.LIZ = C19512111Fk.LIZIZ.createAwemeModel(list);
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        C1B0H c1b0h = new C1B0H(O.C("aweme://aweme/detail/", aweme.getAid()));
        c1b0h.LIZIZ("refer", "challenge");
        c1b0h.LIZIZ("video_from", "from_no_request");
        c1b0h.LIZ(2, "video_type");
        c1b0h.LIZ(aweme.getEnterpriseType(), "profile_enterprise_type");
        c2249061Cth.LJI(activity, c1b0h.LIZJ());
        VideoPreLoadHelper.LIZ(aweme);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (challenge != null) {
            cid = challenge.getCid();
        } else {
            cid = "";
        }
        eventMapBuilderNewBuilder.appendParam("challenge_id", cid);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("order", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_challenge_video_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.depend.CommerceChallengeDependImpl", "com.ss.android.ugc.aweme.commercialize.depend.CommerceChallengeDependImpl", "onVideoClick", "(Landroid/app/Activity;Ljava/util/List;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILcom/ss/android/ugc/aweme/discover/model/Challenge;Landroid/view/View;)V", "0");
    }

    @Override // X.InterfaceC1323240kQh
    public final void LJII(Aweme aweme, FragmentActivity activity, String enterFrom, String shootWay, String str, Challenge challenge, JSONObject jSONObject) {
        C1345970l1M c1345970l1MLJJII;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        if (iToolsExternalBusinessServiceLJJJJZI != null && (c1345970l1MLJJII = iToolsExternalBusinessServiceLJJJJZI.LJJII()) != null) {
            c1345970l1MLJJII.LIZIZ(aweme, activity, enterFrom, shootWay, str, challenge, jSONObject);
        }
    }
}
