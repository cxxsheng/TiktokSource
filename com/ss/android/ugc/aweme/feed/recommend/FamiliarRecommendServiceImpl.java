package com.ss.android.ugc.aweme.feed.recommend;

import X.C01BI;
import X.C0G0D;
import X.C0UY4;
import X.C1090400eN9;
import X.C1093580eSH;
import X.C1677660teL;
import X.C19342210f3;
import X.C19342310f4;
import X.C19450610wX;
import X.C1D2O;
import X.C1D32;
import X.C1D37;
import X.C20276514Fk;
import X.C21286118Bs;
import X.C21629519e6;
import X.C2214121BeR;
import X.C2236251CXs;
import X.C2236261CXt;
import X.C2251941CyL;
import X.C2253501D2b;
import X.C2253521D2d;
import X.C2253531D2e;
import X.C2253541D2f;
import X.C2253561D2h;
import X.C2253571D2i;
import X.C2253581D2j;
import X.C2253591D2k;
import X.C2253611D2m;
import X.C2253641D2p;
import X.C2253691D2u;
import X.C233900oY;
import X.C430401f9;
import X.C556160Lkp;
import X.C619602Nb;
import X.C827630WRy;
import X.InterfaceC1854150yF0;
import X.InterfaceC922270Zzy;
import Y.ACListenerS2S3200000_48;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.experiment.DailyWeeklyAndRecommendGuideTagShowConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.component.FamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.recommend.event.UpdateSource;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarRecommendGuideUIExperiment;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarRecommendLabelRelatedActionFrequencyCountTotal;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarRecommendShowEntrancePassiveStoreMaxSize;
import com.ss.android.ugc.aweme.feed.recommend.freq.FamiliarRecommendGuideFreqManager;
import com.ss.android.ugc.aweme.feed.recommend.list.model.FamiliarRecommendUserListResponse;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.android.ugc.aweme.feed.recommend.manager.FamiliarRecommendRequestManager;
import com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager;
import com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import com.ss.ugc.aweme.LabelCandidate;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class FamiliarRecommendServiceImpl implements IFamiliarRecommendService {
    public static volatile FamiliarRecommendServiceImpl LIZIZ;
    public final CopyOnWriteArrayList<String> LIZ;

    public static FamiliarRecommendServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (FamiliarRecommendServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarRecommendServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final IRenameManager LJJIJIIJI() {
        return C2253561D2h.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final InterfaceC922270Zzy LJJJJL() {
        return new InterfaceC922270Zzy() { // from class: X.0eR4
            @Override // X.InterfaceC922270Zzy
            public final boolean isFirstRecommend() {
                return RecommendToFriendsHelper.LIZJ(1L);
            }

            @Override // X.InterfaceC922270Zzy
            public final void setIsFirstRecommend() {
                RecommendToFriendsHelper.LJII(1L);
            }

            @Override // X.InterfaceC922270Zzy
            public final void LIZIZ(long j) {
                C08CD.LIZLLL(j, "key_recommend_to_friends_room_id");
            }

            @Override // X.InterfaceC922270Zzy
            public final void LIZJ(long j) {
                C08CD.LIZJ(j, "key_recommend_to_friends_room_id");
            }

            @Override // X.InterfaceC922270Zzy
            public final boolean LJ(long j) {
                return RecommendToFriendsHelper.LIZLLL(j, 1L);
            }

            @Override // X.InterfaceC922270Zzy
            public final Disposable LIZLLL(long j, C1092850eR6 c1092850eR6) {
                return RecommendToFriendsHelper.LIZIZ(j, 1L, c1092850eR6);
            }

            @Override // X.InterfaceC922270Zzy
            public final Disposable LIZ(long j, boolean z, C1092850eR6 c1092850eR6) {
                return RecommendToFriendsHelper.LJI(j, 1L, z, c1092850eR6);
            }

            @Override // X.InterfaceC922270Zzy
            public final Disposable LJFF(long j, boolean z, C1092850eR6 c1092850eR6) {
                return RecommendToFriendsHelper.LIZ(j, 1L, z, c1092850eR6);
            }
        };
    }

    public FamiliarRecommendServiceImpl() {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1D2y
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamiliarRecommendServiceImpl";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 1 || i == 3 || i == 2) {
                        this.a.LIZ.clear();
                    }
                }
            }
        });
        this.LIZ = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJI() {
        if (C01BI.LIZ() && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIIJJI() {
        if (C2236261CXt.LIZJ.LIZIZ().intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIIL() {
        if (C2236251CXs.LIZJ.LIZIZ().intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final double LJIIZILJ() {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
        return Math.max(FamiliarRecommendGuideUIExperiment.LIZ().LIZIZ() * 1000.0d, 0.0d);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJI() {
        FansRecommendVisibilityGuideManager.LIZ.getClass();
        FansRecommendVisibilityGuideManager.LIZJ("FansRecommendVisibilityKeva setEverOpen");
        C430401f9.LIZ().storeBoolean("key_boolean_ever_set", true);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJJIII() {
        String stringValue = ABManager.getInstance().getStringValue(true, "music_detail_share_to_story_button_text", 31744, "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (stringValue.length() == 0) {
            return null;
        }
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIIJZLJL() {
        if (C2236251CXs.LIZJ.LIZIZ().intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJLIIL() {
        return !ABManager.getInstance().getBooleanValue(true, "recommend_produce_fan_entrance_reverse", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIJL() {
        if (!C01BI.LIZ() || SettingsManager.getInstance().getIntValue("social_produce_reverse", 0) == 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLJLI() {
        if (C2236261CXt.LIZJ.LIZIZ().intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIJL(Aweme aweme) {
        return FamiliarRecommendLabelInfoUtils.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIL(Aweme aweme) {
        return FamiliarRecommendLabelInfoUtils.LJIIIIZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJJJ(Aweme aweme) {
        return FamiliarRecommendLabelInfoUtils.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIIJ(long j) {
        return RecommendToFriendsHelper.LIZLLL(j, 1L);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLL(Aweme aweme) {
        return FamiliarRecommendLabelInfoUtils.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJJZ(Aweme aweme) {
        return FamiliarRecommendLabelInfoUtils.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIIIIZZ(String str) {
        Set<String> set = C2253541D2f.LIZ;
        Set<String> set2 = C2253541D2f.LIZ;
        if (str == null) {
            str = "";
        }
        set2.add(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIILIIL(Aweme aweme) {
        FansRecommendVisibilityGuideManager.LIZ.getClass();
        return FansRecommendVisibilityGuideManager.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIL(C2253531D2e param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FamiliarRecommendRequestManager.LIZ.LIZJ(param);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final C827630WRy LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1D2O.LIZ()) {
            return new C2253571D2i(context);
        }
        return new C2253581D2j(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJII(Aweme aweme) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            C2253501D2b.LIZJ.add(aweme.getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIIJ(C2253531D2e param) {
        Intrinsics.checkNotNullParameter(param, "param");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_video_toast", (Map<String, String>) FamiliarRecommendMobUtils.LIZJ(param), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobRecommendVideoToast", "(Lcom/ss/android/ugc/aweme/feed/recommend/param/FamiliarRecommendMobParam;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIFFI(Aweme aweme) {
        if (FamiliarRecommendLabelInfoUtils.LJIIIIZZ(aweme) || StringExtKt.isNotNullOrEmpty(FamiliarRecommendLabelInfoUtils.LJ(aweme, true))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJIZL(C2253531D2e param) {
        Intrinsics.checkNotNullParameter(param, "param");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("unlogin_recommend_video_toast", (Map<String, String>) FamiliarRecommendMobUtils.LIZJ(param), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobUnLoginRecommendVideoToast", "(Lcom/ss/android/ugc/aweme/feed/recommend/param/FamiliarRecommendMobParam;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJLL(Aweme aweme) {
        if (FamiliarRecommendLabelInfoUtils.LIZ(aweme) && !this.LIZ.contains(aweme.getAid()) && !C2253501D2b.LIZ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final int LJJJLZIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (FamiliarRecommendLabelInfoUtils.LJI(aweme, true)) {
            return 1;
        }
        if (FamiliarRecommendLabelInfoUtils.LJIIJ(aweme)) {
            return 2;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJL(Aweme aweme) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            return C2253501D2b.LIZIZ.contains(aweme.getAid());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJJIJ(Aweme aweme) {
        if (((C0UY4) DailyWeeklyAndRecommendGuideTagShowConfig.LIZIZ.getValue()).LIZJ() != DailyWeeklyAndRecommendGuideTagShowConfig.LIZ.LIZJ() && aweme != null) {
            LabelCandidate feedLabelCandidate = aweme.getFeedLabelCandidate();
            if (feedLabelCandidate != null && C20276514Fk.LIZ(feedLabelCandidate)) {
                return "daily_select";
            }
            LabelCandidate feedLabelCandidate2 = aweme.getFeedLabelCandidate();
            if (feedLabelCandidate2 != null && C20276514Fk.LIZJ(feedLabelCandidate2)) {
                return "weekly_select";
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJIL(View view) {
        if (view != null) {
            UIUtils.expandClickRegion(view, 0, 0, UnitUtils.dp2px(FamiliarRecommendGuideUIExperiment.LIZ().LIZ()), UnitUtils.dp2px(FamiliarRecommendGuideUIExperiment.LIZ().LJI()));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final List<RelationLabelUser> LIZIZ(List<User> userList) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(userList, "userList");
        Set<String> set = C2253541D2f.LIZ;
        ArrayList arrayList = new ArrayList();
        for (User user : userList) {
            RelationLabelUser relationLabelUser = new RelationLabelUser();
            relationLabelUser.setNickName(user.getNickname());
            relationLabelUser.setRemarkName(user.getRemarkName());
            relationLabelUser.setAvatarLarger(user.getAvatarLarger());
            relationLabelUser.setAvatarThumb(user.getAvatarThumb());
            String uid = user.getUid();
            if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                relationLabelUser.setUid(longOrNull.longValue());
            }
            relationLabelUser.setSecUid(user.getSecUid());
            relationLabelUser.setFollowStatus(user.getFollowStatus());
            arrayList.add(relationLabelUser);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJL(Aweme aweme) {
        ILiveService liveService;
        Boolean bool;
        Room roomLIZ;
        Room roomLIZ2;
        com.bytedance.android.live.base.model.user.User owner;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() || (liveService = TTLiveService.getLiveService()) == null || (bool = (Boolean) liveService.getLiveSettingValue("allow_recommend_to_friends", Boolean.FALSE)) == null || !bool.booleanValue() || aweme == null || (((roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (owner = roomLIZ.getOwner()) != null && owner.getSecret() == 1) || (roomLIZ2 = AwemeUtilsKt.LIZ(aweme)) == null || roomLIZ2.isMediaRoom())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJLJLI(Aweme aweme) {
        FamiliarRecommendGuideFreqManager familiarRecommendGuideFreqManager = FamiliarRecommendGuideFreqManager.LIZ;
        familiarRecommendGuideFreqManager.getClass();
        if (!C233900oY.LIZ() && aweme != null && aweme.getAid() != null && !TextUtils.isEmpty(aweme.getAid())) {
            if (!FamiliarRecommendGuideUIExperiment.LIZ().LJII()) {
                FamiliarRecommendGuideFreqManager.LIZLLL.LIZIZ(familiarRecommendGuideFreqManager, FamiliarRecommendGuideFreqManager.LIZIZ[0], -1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("现在的结果是");
            sb.append(FamiliarRecommendGuideFreqManager.LIZJ);
            RelationLog.i("FamiliarRecommendGuideFreqManager", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLJ(Aweme aweme) {
        List<RelationLabelUser> userList;
        String aid;
        RelationDynamicLabel relationLabel;
        ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null) {
            userList = relationLabel.getUserList();
        } else {
            userList = null;
        }
        for (RelationLabelUser relationLabelUser : C0G0D.LIZ(userList)) {
            if (relationLabelUser != null) {
                String remarkName = relationLabelUser.getRemarkName();
                if (remarkName == null) {
                    remarkName = "";
                }
                long uid = relationLabelUser.getUid();
                IUserService iUserService = C556160Lkp.LIZ;
                iUserService.LJJJJJ();
                BasicUserService basicUserService = BasicUserService.LIZ;
                C19342310f4 c19342310f4LIZ = basicUserService.LIZ(String.valueOf(uid));
                if (c19342310f4LIZ != null) {
                    C19342210f3<String> c19342210f3 = c19342310f4LIZ.LJII;
                    if (c19342210f3 != null) {
                        remarkName = c19342210f3.LIZ;
                    } else {
                        remarkName = null;
                    }
                } else {
                    iUserService.LJJJJJ();
                    String strLIZIZ = basicUserService.LIZIZ(String.valueOf(uid));
                    if (strLIZIZ != null) {
                        remarkName = strLIZIZ;
                    }
                }
                relationLabelUser.setRemarkName(remarkName);
                String strValueOf = String.valueOf(uid);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C2253591D2k.LIZJ(strValueOf, aid, remarkName);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIJIIJIL(C2253531D2e param) {
        String aid;
        String authorUid;
        Integer numValueOf;
        String str;
        int i;
        User author;
        Intrinsics.checkNotNullParameter(param, "param");
        Aweme aweme = param.LIZ;
        if (aweme != null && aweme.getRelationLabel() != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", param.LIZJ);
            Aweme aweme2 = param.LIZ;
            Integer numValueOf2 = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aid);
            Aweme aweme3 = param.LIZ;
            if (aweme3 != null) {
                authorUid = aweme3.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
            Aweme aweme4 = param.LIZ;
            if (aweme4 != null && (author = aweme4.getAuthor()) != null) {
                numValueOf = Integer.valueOf(author.getFollowStatus());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", param.LIZLLL);
            CopyOnWriteArraySet<String> copyOnWriteArraySet = C2253501D2b.LIZ;
            Aweme aweme5 = param.LIZ;
            if (aweme5 == null || TextUtils.isEmpty(aweme5.getAid()) || (str = C2253501D2b.LIZLLL.get(aweme5.getAid())) == null) {
                str = "";
            }
            if (!TextUtils.equals(str, "click_recommend_btn") && !TextUtils.equals(str, "plus_one")) {
                i = 0;
            } else {
                i = 1;
            }
            eventMapBuilderNewBuilder.appendParam("is_plus_one", i);
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", param.LIZIZ);
            eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", param.LJFF);
            Aweme aweme6 = param.LIZ;
            if (aweme6 != null) {
                numValueOf2 = Integer.valueOf(aweme6.getAwemeType());
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf2);
            eventMapBuilderNewBuilder.appendParamIfNotNull("recommend_range", FamiliarRecommendLabelInfoUtils.LIZLLL());
            FamiliarRecommendMobUtils.LIZ(eventMapBuilderNewBuilder, param.LIZ);
            FamiliarRecommendMobUtils.LIZIZ(eventMapBuilderNewBuilder, false, param.LIZ);
            Map<String, String> map = param.LJIIIZ;
            if (map != null) {
                eventMapBuilderNewBuilder.appendParam(map);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_recommend_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobFriendsWatchingCancelRecommend", "(Lcom/ss/android/ugc/aweme/feed/recommend/param/FamiliarRecommendMobParam;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJI(Aweme aweme) {
        String aid;
        String[] strArr;
        long jLongValue;
        FamiliarRecommendGuideFreqManager.LIZ.getClass();
        if (!C233900oY.LIZ() && aweme != null && (aid = aweme.getAid()) != null) {
            ArrayList arrayList = new ArrayList();
            Map<String, ?> all = FamiliarRecommendGuideFreqManager.LIZ().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                Object value = entry.getValue();
                if ((value instanceof String[]) && (strArr = (String[]) value) != null) {
                    for (String str : strArr) {
                        if (StringsKt__StringsJVMKt.startsWith$default(str, aid, false, 2, null)) {
                            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null).get(1));
                            if (longOrNull != null) {
                                jLongValue = longOrNull.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            arrayList.add(new C2214121BeR(aid, jLongValue, entry.getKey()));
                        }
                    }
                }
            }
            C2214121BeR c2214121BeR = new C2214121BeR(0);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2214121BeR c2214121BeR2 = (C2214121BeR) it.next();
                if (c2214121BeR2.LIZIZ > c2214121BeR.LIZIZ) {
                    c2214121BeR = c2214121BeR2;
                }
            }
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("清空频控 aid = ");
            sb.append(aweme.getAid());
            sb.append(" , action = ");
            sb.append(c2214121BeR.LIZJ);
            socialLog.LIZLLL("FamiliarRecommendGuideFreqManager", StringBuilderCache.release(sb));
            if (StringExtKt.isNotNullOrEmpty(c2214121BeR.LIZJ)) {
                FamiliarRecommendGuideFreqManager.LIZ().storeStringArray(c2214121BeR.LIZJ, new String[0]);
                FamiliarRecommendGuideFreqManager.LIZ().storeStringArray("TOTAL", new String[0]);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIILLIIL(Aweme aweme, String str) {
        C2253541D2f.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJ(Aweme aweme, String str) {
        C2253591D2k.LJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final String LJIIIZ(Aweme aweme, boolean z) {
        return FamiliarRecommendLabelInfoUtils.LJ(aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final IFamiliarRecommendTagHandler LJIL(Context context, ViewGroup viewGroup) {
        return new FamiliarRecommendTagHandler(context, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIZ(Aweme aweme, String str) {
        return C2253501D2b.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJJZ(Aweme aweme, String str) {
        return C2251941CyL.LIZ(aweme, null, null, str, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final View LJJ(TemplateTagView rootView, ACListenerS2S3200000_48 clickListener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return C1D32.LJ(rootView, clickListener);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIIZ(C2253531D2e param, String recommendSource) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(recommendSource, "recommendSource");
        FamiliarRecommendRequestManager.LIZ.LIZLLL(param, recommendSource);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIJJ(String str, boolean z) {
        if (!FamiliarRecommendGuideUIExperiment.LIZ().LJFF() || str == null) {
            return;
        }
        if (z) {
            if (!this.LIZ.contains(str)) {
                this.LIZ.add(str);
                return;
            }
            return;
        }
        this.LIZ.remove(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIJJLI(Aweme aweme, String str) {
        String aid;
        String aid2 = null;
        if (FamiliarRecommendGuideUIExperiment.LIZ().LJFF() && C2251941CyL.LIZ(aweme, null, str, null, null)) {
            if (aweme == null || (aid = aweme.getAid()) == null) {
                return false;
            }
            return this.LIZ.contains(aid);
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.LIZ;
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        copyOnWriteArrayList.remove(aid2);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object[]] */
    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJIIZI(Aweme aweme, String str) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        InterfaceC1854150yF0 feedService;
        if (!TextUtils.equals(str, "chat") || (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) == null || (feedService = iIMServiceCreateIIMServicebyMonsterPlugin.getFeedService()) == null || !feedService.LJIILLIIL(aweme)) {
            C21286118Bs.LIZ.getClass();
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = C21286118Bs.LIZIZ;
            ?? r0 = (Object[]) settingsManager.getValueSafely("familiar_recommend_entrance_panel_page_block_list", String[].class, strArr);
            if (r0 != 0) {
                strArr = r0;
            }
            if (ArraysKt___ArraysKt.contains(strArr, str)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIJ(Aweme aweme, String str) {
        if (!C2253501D2b.LIZJ(aweme) || aweme == null || TextUtils.isEmpty(aweme.getAid()) || !C2253501D2b.LIZIZ.contains(aweme.getAid())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJILLIZJL(String actionType, String enterMethod) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", "privacy_setting");
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_range_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobRecommendRangeSetting", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJZZI(Aweme aweme, String str) {
        Set<String> set = C2253541D2f.LIZ;
        if (!RelationLabelHelper.LIZJ(aweme) && (CollectionUtils.isEmpty(aweme.relationLabels) || aweme.getAnchorType() > 0 || aweme.getRelationLabel() != null)) {
            C2253541D2f.LIZLLL(aweme);
            if (RelationLabelHelper.LIZLLL(aweme) && LJJIIZI(aweme, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIILJJIL(Aweme aweme, Map map) {
        RelationDynamicLabel relationLabel;
        String strJoinToString$default;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null) {
            List<RelationLabelUser> userList = relationLabel.getUserList();
            if (userList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = userList.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((RelationLabelUser) it.next()).getUid()));
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            FamiliarRecommendMobUtils.LJIIIZ(aweme, strJoinToString$default, FamiliarRecommendMobUtils.LJI(relationLabel.getType(), "friends_watching_show"), null, null, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJZI(Aweme aweme, User user) {
        RelationDynamicLabel relationLabel;
        Set<String> set = C2253541D2f.LIZ;
        if (aweme != null) {
            if (!FamiliarRecommendLabelInfoUtils.LJFF(aweme)) {
                if (aweme.getRelationLabel() == null || (relationLabel = aweme.getRelationLabel()) == null || relationLabel.getType() != 75) {
                    RelationDynamicLabel relationDynamicLabel = new RelationDynamicLabel();
                    relationDynamicLabel.setUserList(new ArrayList());
                    relationDynamicLabel.setType(75);
                    RelationLabelExtra relationLabelExtra = new RelationLabelExtra();
                    relationLabelExtra.setCount(0);
                    relationDynamicLabel.setExtra(relationLabelExtra);
                    aweme.setRelationLabel(relationDynamicLabel);
                }
                if (C1D2O.LIZ() && aweme.friendRecommendInfo == null) {
                    FriendRecommendInfoStruct friendRecommendInfoStruct = new FriendRecommendInfoStruct();
                    friendRecommendInfoStruct.labelUserList = new ArrayList();
                    aweme.friendRecommendInfo = friendRecommendInfoStruct;
                }
            }
            RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
            if (relationLabel2 != null) {
                List<RelationLabelUser> userList = relationLabel2.getUserList();
                if (userList != null) {
                    userList.add(0, C2253541D2f.LIZ(user));
                }
                RelationLabelExtra extra = relationLabel2.getExtra();
                if (extra != null) {
                    extra.setCount(extra.getCount() + 1);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJIJ(Aweme aweme, String str) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        String string;
        List<FriendRecommendLabelUserStruct> list;
        Long lValueOf;
        if (str == null || str.length() == 0 || aweme == null || (relationLabel = aweme.getRelationLabel()) == null || relationLabel.getType() != 75) {
            return false;
        }
        Set<String> set = FRPostscriptUtils.LIZ;
        if (FRPostscriptUtils.LJI(aweme)) {
            FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
            if (friendRecommendInfoStruct != null && (list = friendRecommendInfoStruct.labelUserList) != null) {
                if ((list instanceof Collection) && list.isEmpty()) {
                    return false;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) it.next()).user;
                    if (relationLabelUser != null) {
                        lValueOf = Long.valueOf(relationLabelUser.getUid());
                    } else {
                        lValueOf = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(lValueOf), str)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
        if (relationLabel2 == null || (userList = relationLabel2.getUserList()) == null) {
            return false;
        }
        if ((userList instanceof Collection) && userList.isEmpty()) {
            return false;
        }
        for (RelationLabelUser relationLabelUser2 : userList) {
            if (relationLabelUser2 != null) {
                string = Long.valueOf(relationLabelUser2.getUid()).toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final Pair LJJJJ(int i, Aweme aweme) {
        if (aweme == null) {
            return new Pair(0, "");
        }
        if (FamiliarRecommendLabelInfoUtils.LJFF(aweme) && i == 1) {
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            Intrinsics.checkNotNull(relationLabel);
            if (!C619602Nb.LIZ(relationLabel.getUserList())) {
                String curUserId = AccountProxyService.userService().getCurUserId();
                RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
                Intrinsics.checkNotNull(relationLabel2);
                List<RelationLabelUser> userList = relationLabel2.getUserList();
                Intrinsics.checkNotNull(userList);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userList, 10));
                Iterator<T> it = userList.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((RelationLabelUser) it.next()).getUid()));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!Intrinsics.areEqual(next, curUserId)) {
                        arrayList2.add(next);
                    }
                }
                List list = CollectionsKt___CollectionsKt.toList(arrayList2);
                if (list.isEmpty()) {
                    return new Pair(0, "");
                }
                if (FamiliarRecommendLabelInfoUtils.LJFF(aweme)) {
                    return new Pair(2, CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                return new Pair(0, "");
            }
        }
        return new Pair(0, "");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLI(X.C1D34 r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.Set<java.lang.String> r0 = X.C2253541D2f.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZ
            if (r0 == 0) goto L56
            java.lang.String r1 = r5.LIZJ
            int r0 = r1.hashCode()
            java.lang.String r2 = "is_watching_cancel_recommend_actively"
            java.lang.String r3 = "is_watching_recommend_actively"
            switch(r0) {
                case -1303985208: goto L59;
                case 514022041: goto L62;
                case 541818077: goto L7d;
                case 1040655907: goto L98;
                default: goto L18;
            }
        L18:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateRecommendLabelUser "
            r2.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZ
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getAid()
        L29:
            r2.append(r0)
            r1 = 32
            r2.append(r1)
            java.lang.Boolean r0 = r5.LIZIZ
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r5.LIZJ
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r5.LIZLLL
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "FamiliarRecommendServiceImpl"
            X.C1677660teL.LIZ(r0, r1)
            java.lang.Boolean r1 = r5.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LIZ
            X.C2253541D2f.LIZJ(r1, r0, r6)
        L56:
            return
        L57:
            r0 = 0
            goto L29
        L59:
            java.lang.String r0 = "digg_view_click"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La2
            goto L18
        L62:
            java.lang.String r0 = "recommend_bar_click"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LIZ
            if (r1 == 0) goto L73
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.putOtherParams(r3, r0)
        L73:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LIZ
            if (r1 == 0) goto L18
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.putOtherParams(r2, r0)
            goto L18
        L7d:
            java.lang.String r0 = "cancel_recommend_btn_click"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LIZ
            if (r1 == 0) goto L8e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.putOtherParams(r3, r0)
        L8e:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LIZ
            if (r1 == 0) goto L18
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.putOtherParams(r2, r0)
            goto L18
        L98:
            java.lang.String r0 = "digg_update"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La2
            goto L18
        La2:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LIZ
            if (r1 == 0) goto Lab
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.putOtherParams(r3, r0)
        Lab:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.LIZ
            if (r1 == 0) goto L18
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.putOtherParams(r2, r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendServiceImpl.LJJLI(X.1D34, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Object[]] */
    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final boolean LJJLIIIJJI(Aweme aweme, String str) {
        boolean z;
        String str2;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2251941CyL.LIZ;
        if (aweme != null) {
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            if (!c2253641D2p.LJJIL(aweme)) {
                if (C2236251CXs.LIZJ.LIZIZ().intValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && C2236261CXt.LIZJ.LIZIZ().intValue() <= 0) {
                    FamiliarRecommendMobUtils.LJIIL(aweme, str, "panel exp");
                    SocialLog.LIZ.LIZLLL("FamiliarRecommendEntranceManager", "cannot show reason: lpp & share panel exp");
                } else {
                    if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJI(aweme)) {
                        FamiliarRecommendMobUtils.LJIIL(aweme, str, "StoryLongPress exp");
                        SocialLog.LIZ.LIZLLL("FamiliarRecommendEntranceManager", "cannot show reason: StoryLongPress exp");
                        return false;
                    }
                    if (!C1093580eSH.LIZIZ.getCommonService().LIZIZ(aweme)) {
                        if (C21629519e6.LJJJJLL(aweme) && !PrivacyPermissionService.LIZIZ.LJFF(aweme) && !c2253641D2p.LJJIL(aweme)) {
                            FamiliarRecommendMobUtils.LJIIL(aweme, str, "self aweme");
                            SocialLog.LIZ.LIZLLL("FamiliarRecommendEntranceManager", "cannot show reason: it is mine");
                            return false;
                        }
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        if (!C2253521D2d.LIZ(aweme, str2)) {
                            SocialLog.LIZ.LIZLLL("FamiliarRecommendEntranceManager", "cannot show reason: tag cannot show");
                            FamiliarRecommendMobUtils.LJIIL(aweme, str, "basic condition");
                            SocialLog.LIZ.LIZLLL("FamiliarRecommendEntranceManager", "cannot show reason: checkCanShowEntranceBasic");
                            return false;
                        }
                        C21286118Bs.LIZ.getClass();
                        SettingsManager settingsManager = SettingsManager.getInstance();
                        String[] strArr = C21286118Bs.LIZIZ;
                        ?? r0 = (Object[]) settingsManager.getValueSafely("familiar_recommend_entrance_panel_page_block_list", String[].class, strArr);
                        if (r0 != 0) {
                            strArr = r0;
                        }
                        if (ArraysKt___ArraysKt.contains(strArr, str)) {
                            FamiliarRecommendMobUtils.LJIIL(aweme, str, "block page");
                            SocialLog socialLog = SocialLog.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cannot show reason: enterFrom:");
                            sb.append(str);
                            sb.append(" not in white");
                            socialLog.LIZLLL("FamiliarRecommendEntranceManager", StringBuilderCache.release(sb));
                            return false;
                        }
                        if (!c2253641D2p.LJJIL(aweme) && !FamiliarRecommendLabelInfoUtils.LIZ(aweme)) {
                            FamiliarRecommendMobUtils.LJIIL(aweme, str, "server filter");
                            SocialLog.LIZ.LIZLLL("FamiliarRecommendEntranceManager", "cannot show reason: can not be recommended by myself");
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void setAwemeRead(Aweme aweme, String str) {
        String aid;
        FamiliarRecommendGuideFreqManager.LIZ.getClass();
        if (!C233900oY.LIZ() && Intrinsics.areEqual(str, "homepage_hot") && aweme != null && (aid = aweme.getAid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAwemeRead-");
            sb.append(FamiliarRecommendGuideFreqManager.LJI);
            C1677660teL.LIZ("FamiliarRecommendGuideFreqManager", StringBuilderCache.release(sb));
            List<Pair<String, Boolean>> list = FamiliarRecommendGuideFreqManager.LJI;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((Pair) it.next()).first, aid)) {
                        return;
                    }
                }
            }
            FamiliarRecommendGuideFreqManager.LJI.add(new Pair<>(aid, Boolean.FALSE));
            int size = FamiliarRecommendGuideFreqManager.LJI.size();
            Lazy lazy = FamiliarRecommendShowEntrancePassiveStoreMaxSize.LIZ;
            if (size > ((Number) lazy.getValue()).intValue() * 2) {
                FamiliarRecommendGuideFreqManager.LJI = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.takeLast(FamiliarRecommendGuideFreqManager.LJI, ((Number) lazy.getValue()).intValue()));
            }
            C1677660teL.LIZ("FamiliarRecommendGuideFreqManager", "setAwemeRead-" + FamiliarRecommendGuideFreqManager.LJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJJIZ(String str, String str2, String str3) {
        FamiliarRecommendMobUtils.LJIILIIL(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIJLIJ(String uid, String str, String str2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C2253591D2k.LIZJ(uid, str, str2);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJZZIII(Aweme aweme, String str, QContext qContext) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C2253641D2p.LIZIZ.LJJJJLL(aweme, null, str, "share");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJI(com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendServiceImpl.LJIJI(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJI(Aweme aweme, String str, String str2) {
        String strRelease;
        FamiliarRecommendGuideFreqManager.LIZ.getClass();
        if (!C233900oY.LIZ() && aweme != null) {
            FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
            if (friendRecommendInfoStruct != null && friendRecommendInfoStruct.forceFriendRecommendGuideLabel && (Intrinsics.areEqual(str, "force_show") || aweme == null)) {
                return;
            }
            if (TextUtils.equals("play_finish", str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('_');
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = str;
            }
            if (!Intrinsics.areEqual(str, "like")) {
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("总频控增加: action:");
                sb2.append(str);
                sb2.append(' ');
                socialLog.LIZLLL("FamiliarRecommendGuideFreqManager", StringBuilderCache.release(sb2));
                String[] stringArray = FamiliarRecommendGuideFreqManager.LIZ().getStringArray("TOTAL", new String[0]);
                if (stringArray == null) {
                    stringArray = new String[0];
                }
                FamiliarRecommendGuideFreqManager.LIZ().storeStringArray("TOTAL", (String[]) ArraysKt___ArraysKt.takeLast(ArraysKt___ArraysJvmKt.plus(stringArray, String.valueOf(System.currentTimeMillis())), ((Number) FamiliarRecommendLabelRelatedActionFrequencyCountTotal.LIZ.getValue()).intValue()).toArray(new String[0]));
            }
            if (TextUtils.equals("homepage_hot", str2) && (Intrinsics.areEqual(str, "play_finish") || Intrinsics.areEqual(str, "play_x_second"))) {
                Iterator<Pair<String, Boolean>> it = FamiliarRecommendGuideFreqManager.LJI.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().first, aweme.getAid())) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (CollectionsKt___CollectionsKt.getOrNull(FamiliarRecommendGuideFreqManager.LJI, i) != null) {
                    List<Pair<String, Boolean>> list = FamiliarRecommendGuideFreqManager.LJI;
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    list.set(i, new Pair<>(aid, Boolean.TRUE));
                }
            }
            FamiliarRecommendGuideFreqManager.LIZJ.add(aweme.getAid());
            if (!(!Intrinsics.areEqual(str, "like"))) {
                return;
            }
            SocialLog socialLog2 = SocialLog.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("分频控增加: action:");
            sb3.append(str);
            sb3.append(' ');
            socialLog2.LIZLLL("FamiliarRecommendGuideFreqManager", StringBuilderCache.release(sb3));
            String[] stringArray2 = FamiliarRecommendGuideFreqManager.LIZ().getStringArray(strRelease, new String[0]);
            if (stringArray2 == null) {
                stringArray2 = new String[0];
            }
            Keva kevaLIZ = FamiliarRecommendGuideFreqManager.LIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(aweme.getAid());
            sb4.append('_');
            sb4.append(System.currentTimeMillis());
            kevaLIZ.storeStringArray(strRelease, (String[]) ArraysKt___ArraysKt.takeLast(ArraysKt___ArraysJvmKt.plus(stringArray2, StringBuilderCache.release(sb4)), ((Number) FamiliarRecommendLabelRelatedActionFrequencyCountTotal.LIZ.getValue()).intValue()).toArray(new String[0]));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJZ(Aweme aweme, String str, String str2, String str3) {
        FamiliarRecommendMobUtils.LJIIJJI(aweme, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJIILL(Aweme aweme, String str, String str2, Map map) {
        FamiliarRecommendMobUtils.LJIIIZ(aweme, FamiliarRecommendLabelInfoUtils.LJ(aweme, false), "recommend", str, str2, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final View LJJII(Aweme aweme, ViewGroup rootView, String str, ACListenerS2S3200000_48 clickListener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return C1D32.LIZLLL(aweme, rootView, str, clickListener);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJIIJ(Aweme aweme, String str, String str2, String str3) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2251941CyL.LIZ;
        if (aweme != null && C2251941CyL.LIZ(aweme, null, str, str2, str3)) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            EventBusWrapper.post(new C1D37(aid, str2, str3));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final C2253531D2e LJJIJIL(Aweme aweme, String enterFrom, String tabName, Map map) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return C1090400eN9.LIZJ(aweme, "show", enterFrom, tabName, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJJL(String str, String source, String str2, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(source, "source");
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        EventBusWrapper.post(new C19450610wX(str3, z, source, str2));
        if (str != null && str.length() != 0) {
            Event event = new Event("recommend_status_change_event", System.currentTimeMillis(), null);
            event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("aweme_id", str), TuplesKt.to("recommend_status", Integer.valueOf(z ? 1 : 0))));
            EventCenter.enqueueEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJLL(Aweme aweme, QContext qContext, String str, String str2) {
        String aid = null;
        if (C233900oY.LIZ() && !ArraysKt___ArraysKt.contains(new String[]{"like", "force_show"}, str2)) {
            if (Intrinsics.areEqual(str2, "play_finish") || Intrinsics.areEqual(str2, "play_x_second")) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("action", "play_finish");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_recommend_video_play_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendServiceImpl", "com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendServiceImpl", "tryShowRecommendTagEntrance", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/kiwi/presenter/QContext;Ljava/lang/String;)V", "0");
                return;
            }
            return;
        }
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2251941CyL.LIZ;
        if (aweme != null && C2251941CyL.LIZ(aweme, qContext, str, str2, null)) {
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            EventBusWrapper.post(new C1D37(aid2, str2, null));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIIJLLLLLLLZ(Aweme aweme, String event, String str, String str2) {
        RelationDynamicLabel relationLabel;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (RelationLabelHelper.LIZLLL(aweme) && aweme != null && (relationLabel = aweme.getRelationLabel()) != null) {
            String strLJI = FamiliarRecommendMobUtils.LJI(relationLabel.getType(), event);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
            eventMapBuilderNewBuilder.appendParamIfNotNull("type", strLJI);
            eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", aweme.getAuthorUid());
            List<RelationLabelUser> userList = relationLabel.getUserList();
            if (userList != null && !userList.isEmpty()) {
                i = 0;
            } else {
                i = 1;
            }
            eventMapBuilderNewBuilder.appendParam("friends_head", i ^ 1);
            eventMapBuilderNewBuilder.appendParamIfNotNull("is_friend_watching", FamiliarRecommendLabelInfoUtils.LIZIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("has_content", 0);
            eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", str2);
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            FamiliarRecommendMobUtils.LIZ(eventMapBuilderNewBuilder, aweme);
            FamiliarRecommendMobUtils.LIZIZ(eventMapBuilderNewBuilder, false, aweme);
            if (FamiliarRecommendLabelInfoUtils.LJI(aweme, true)) {
                eventMapBuilderNewBuilder.appendParam("recommend_from_appid", "568863");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils", "mobFriendsWatchingShowForRecommendFeed", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJLIIJ(Context context, Aweme aweme, String previousPage, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        if (!StringExtKt.isNotNullOrEmpty(FamiliarRecommendLabelInfoUtils.LJ(aweme, true))) {
            String aid = aweme.getAid();
            C2253691D2u c2253691D2u = null;
            if (aid != null) {
                c2253691D2u = new C2253691D2u(aid, null, 0, UpdateSource.DISAPPEAR);
            }
            EventBusWrapper.post(c2253691D2u);
            return;
        }
        FamiliarRecommendUsersDialog.Companion.getClass();
        C2253611D2m.LIZIZ(context, aweme, "friends_like_list", previousPage, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.service.IFamiliarRecommendService
    public final void LJJJJLI(Context context, Aweme aweme, String enterFrom, String tabName, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        C1090400eN9.LIZIZ(context, aweme, enterFrom, tabName, map, z);
    }
}
