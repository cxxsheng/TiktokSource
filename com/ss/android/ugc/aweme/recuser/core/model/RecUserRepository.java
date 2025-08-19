package com.ss.android.ugc.aweme.recuser.core.model;

import X.AbstractC2063307vw;
import X.C0G0B;
import X.C100C;
import X.C100K;
import X.C102D;
import X.C102F;
import X.C102N;
import X.C102O;
import X.C102P;
import X.C102U;
import X.C102W;
import X.C102X;
import X.C104P;
import X.C1758920vlP;
import X.C192228102d;
import X.C19326710cY;
import X.C19343010fB;
import X.C19343610fH;
import X.C556160Lkp;
import X.C775860UOv;
import X.C784780Ujh;
import X.InterfaceC19328310co;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendCampaignBanner;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.logic.campaign.RecommendCampaignCellRemoteSettings;
import com.ss.android.ugc.aweme.recuser.core.logic.campaign.RecommendCampaignIgnoreFrequencySettings;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.recuserdialog.RecommendDialogInteractionHelper;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS110S0101000_4;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RecUserRepository {
    public final C104P LIZ;
    public final RelationItemViewMobParams LIZIZ;
    public final RecUserModelConfig LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final C19326710cY LJFF;
    public int LJI;
    public int LJII;
    public C102W LJIIIIZZ;
    public RecommendList LJIIIZ;
    public int LJIIJ;
    public Boolean LJIIJJI;
    public final C102N LJIIL;
    public final Lazy LJIILIIL;
    public final C102O LJIILJJIL;
    public final C102P LJIILL;

    public final int LIZJ() {
        RecommendList recommendList = this.LJIIIZ;
        if (recommendList != null) {
            return recommendList.getStrategyType();
        }
        return 0;
    }

    public final void LJ() {
        this.LJ = 4;
        this.LJII++;
        LJI();
    }

    public final void LJFF() {
        this.LJ = 1;
        this.LJI = 0;
        this.LJII = 0;
        this.LJIIJ = 0;
        LJI();
    }

    public final boolean LIZIZ() {
        boolean zLIZJ = LIZJ();
        boolean zLIZJ2 = LIZJ();
        boolean zLIZJ3 = LIZJ();
        if (!zLIZJ && !zLIZJ2 && !zLIZJ3) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        RecommendList recommendList = this.LJIIIZ;
        if (recommendList != null) {
            return recommendList.hasMore();
        }
        Boolean bool = this.LJIIJJI;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void LJI() {
        int i;
        RelationService relationService = RelationService.INSTANCE;
        InterfaceC19328310co relationListPerformanceMonitor = relationService.getRelationListPerformanceMonitor();
        C19326710cY c19326710cY = this.LJFF;
        String str = c19326710cY.LJIIJJI;
        int i2 = c19326710cY.LIZ;
        String str2 = c19326710cY.LJIIL;
        int i3 = c19326710cY.LIZIZ;
        boolean z = false;
        if (this.LJ == 1) {
            i = 0;
        } else {
            i = 1;
        }
        relationListPerformanceMonitor.LJII(new C784780Ujh(i2, i3, i, str, str2));
        int iIntValue = this.LIZJ.LIZJ.invoke(Integer.valueOf(this.LJII)).intValue();
        if (iIntValue > 0) {
            this.LJFF.LIZ = iIntValue;
        }
        C19326710cY c19326710cY2 = this.LJFF;
        RecommendList recommendList = c19326710cY2.LJIJ;
        Object value = null;
        if (recommendList != null) {
            c19326710cY2.LJIJ = null;
        } else {
            recommendList = null;
        }
        if (recommendList != null) {
            C102N c102n = this.LJIIL;
            c102n.getClass();
            Observable<RecommendList> observableJust = Observable.just(recommendList);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            c102n.LIZ = c102n.LJ(c102n.LIZLLL(observableJust));
            return;
        }
        if (this.LJ == 1 && Intrinsics.areEqual(this.LIZ.LIZJ, C102X.LIZ) && this.LIZJ.LIZIZ) {
            C102P c102p = this.LJIILL;
            c102p.getClass();
            Observable<RecommendList> observableJust2 = Observable.just(new RecommendList());
            Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
            c102p.LIZ = c102p.LJ(c102p.LIZLLL(observableJust2));
        }
        String shareResponseKey = this.LIZJ.LJIIJ;
        if (shareResponseKey == null || StringsKt__StringsKt.isBlank(shareResponseKey)) {
            z = true;
        }
        if (z) {
            C102O c102o = this.LJIILJJIL;
            C19326710cY params = this.LJFF;
            int i4 = this.LJI;
            c102o.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            c102o.LIZ = c102o.LJ(C0G0B.LIZ(c102o.LIZLLL(relationService.recommendService().LIZIZ().LIZ(params, i4))));
            return;
        }
        RecUserShareResponseDataSource recUserShareResponseDataSource = (RecUserShareResponseDataSource) this.LJIILIIL.getValue();
        LifecycleOwner lifecycleOwner = this.LIZ.LJ.LIZ;
        C19326710cY params2 = this.LJFF;
        int i5 = this.LJI;
        int i6 = this.LJII;
        recUserShareResponseDataSource.getClass();
        Intrinsics.checkNotNullParameter(shareResponseKey, "shareResponseKey");
        Intrinsics.checkNotNullParameter(params2, "params");
        LinkedHashMap linkedHashMap = (LinkedHashMap) RecUserShareResponseDataSource.LJI;
        Object linkedHashMap2 = linkedHashMap.get(shareResponseKey);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(shareResponseKey, linkedHashMap2);
        }
        Map map = (Map) linkedHashMap2;
        LiveData liveData = (LiveData) map.get(Integer.valueOf(i6));
        if (liveData != null) {
            value = liveData.getValue();
        }
        int i7 = params2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchList: responseStateData=");
        sb.append(liveData);
        sb.append(", responseState=");
        sb.append(value);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shareResponseKey=");
        sb2.append(shareResponseKey);
        sb2.append(", recommendType=");
        sb2.append(i7);
        sb2.append(", page=");
        sb2.append(i6);
        sb2.append(", ");
        sb2.append(strRelease);
        RelationLog.i("RecUserShareResponseDataSource", StringBuilderCache.release(sb2));
        if (liveData == null) {
            Observable<RecommendList> observableDoOnError = C0G0B.LIZ(relationService.recommendService().LIZIZ().LIZ(params2, i5)).doOnSubscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS110S0101000_4(map, (Map<Integer, MutableLiveData<AbstractC2063307vw>>) i6, 9), 135)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS110S0101000_4(map, (Map<Integer, MutableLiveData<AbstractC2063307vw>>) i6, 10), 135)).doOnError(new AConsumerS125S0100000_38((Function1) new ALambdaS110S0101000_4(map, (Map<Integer, MutableLiveData<AbstractC2063307vw>>) i6, 11), 135));
            Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
            recUserShareResponseDataSource.LIZ = recUserShareResponseDataSource.LJ(recUserShareResponseDataSource.LIZLLL(observableDoOnError));
        } else if (value == null) {
            Observable<RecommendList> observableError = Observable.error(new RuntimeException("responseState is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            recUserShareResponseDataSource.LJ(recUserShareResponseDataSource.LIZLLL(observableError));
        } else {
            liveData.removeObserver(recUserShareResponseDataSource.LJ);
            if (lifecycleOwner == null) {
                liveData.observeForever(recUserShareResponseDataSource.LJ);
            } else {
                liveData.observe(lifecycleOwner, recUserShareResponseDataSource.LJ);
            }
        }
    }

    public final class InsertDynamicUserProcessor implements C100C {
        public InsertDynamicUserProcessor() {
        }

        @Override // X.C100C
        public final List<C100K> LIZ(List<? extends C100K> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return RecommendDialogInteractionHelper.LIZ(RecUserRepository.this.LJIIIZ, list, AFLambdaS396S0000000_38.get$arr$(462));
        }
    }

    public static final class SyncUserListProcessor implements C102D {
        @Override // X.C102D
        public final RecommendList LIZ(RecommendList recommendList) {
            Intrinsics.checkNotNullParameter(recommendList, "recommendList");
            Intrinsics.checkNotNullExpressionValue(recommendList.getUserList(), "getUserList(...)");
            if (!r1.isEmpty()) {
                C556160Lkp.LIZ.LJJJJJ();
                BasicUserService basicUserService = BasicUserService.LIZ;
                C19343010fB c19343010fB = SyncConfig.Companion;
                AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(463);
                c19343010fB.getClass();
                basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), recommendList.getUserList());
            }
            return recommendList;
        }
    }

    public final void LIZ(AbsRecUserDataSource absRecUserDataSource) {
        absRecUserDataSource.LIZIZ(new C102D() { // from class: X.102E
            public int LIZ;

            @Override // X.C102D
            public final RecommendList LIZ(RecommendList recommendList) {
                Intrinsics.checkNotNullParameter(recommendList, "recommendList");
                if (this.LIZIZ.LJ == 1) {
                    this.LIZ = recommendList.getNewUserCount();
                }
                for (User user : recommendList.getUserList()) {
                    user.setRequestId(recommendList.getRid());
                    if (this.LIZ > 0) {
                        user.setNewRecommend(true);
                        this.LIZ--;
                    }
                }
                return recommendList;
            }
        });
        absRecUserDataSource.LIZIZ(new SyncUserListProcessor());
        absRecUserDataSource.LIZIZ(new C102D() { // from class: X.102a
            public final AtomicInteger LIZ = new AtomicInteger(0);

            @Override // X.C102D
            public final RecommendList LIZ(RecommendList recommendList) {
                Intrinsics.checkNotNullParameter(recommendList, "recommendList");
                if (recommendList.getUserList().isEmpty() && recommendList.hasMore()) {
                    int maxRequestCountForEmpty = C1919450zwK.LIZ().getMaxRequestCountForEmpty();
                    int iIncrementAndGet = this.LIZ.incrementAndGet();
                    if (iIncrementAndGet >= maxRequestCountForEmpty) {
                        this.LIZ.set(0);
                        recommendList.setHasMore(false);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ.LJFF.LJIIL);
                    eventMapBuilderNewBuilder.appendParam("recommend_type", this.LIZIZ.LJFF.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("request_count", iIncrementAndGet);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_list_page_empty", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository", "com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository$ResponsePreProcessor", "mobPageEmptyEvent", "(I)V", "0");
                } else {
                    this.LIZ.set(0);
                    List<User> userList = recommendList.getUserList();
                    Intrinsics.checkNotNullExpressionValue(userList, "getUserList(...)");
                    Iterator<T> it = userList.iterator();
                    while (it.hasNext()) {
                        ((User) it.next()).setRequestId(recommendList.getRid());
                    }
                }
                return recommendList;
            }
        });
        absRecUserDataSource.LIZIZ(new C102D() { // from class: X.102r
            @Override // X.C102D
            public final RecommendList LIZ(RecommendList recommendList) {
                Intrinsics.checkNotNullParameter(recommendList, "recommendList");
                C818920Vxf.LIZ.LIZIZ();
                C1972707hK.LIZ.LJII(recommendList.getLogPb(), recommendList.getRid());
                if (this.LIZ.LJ == 1) {
                    C19345510fa c19345510fa = C19345510fa.LIZIZ;
                    boolean zIsEmpty = recommendList.getUserList().isEmpty();
                    C19326710cY c19326710cY = this.LIZ.LJFF;
                    c19345510fa.LIZJ(Integer.valueOf(c19326710cY.LIZIZ), c19326710cY.LJIIL, zIsEmpty);
                }
                return recommendList;
            }
        });
        absRecUserDataSource.LIZIZ(new C102D() { // from class: X.102s
            @Override // X.C102D
            public final RecommendList LIZ(RecommendList recommendList) {
                Object next;
                int type;
                List<Aweme> listLIZJ;
                UrlModel cover;
                String uri;
                UrlModel cover2;
                Intrinsics.checkNotNullParameter(recommendList, "recommendList");
                List<C407420FrV> recommendFollowList = recommendList.getRecommendFollowList();
                if (recommendFollowList != null && !recommendFollowList.isEmpty()) {
                    List<User> userList = recommendList.getUserList();
                    Intrinsics.checkNotNullExpressionValue(userList, "getUserList(...)");
                    if (userList.isEmpty()) {
                        return recommendList;
                    }
                    for (C407420FrV c407420FrV : recommendFollowList) {
                        Iterator<T> it = userList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                User user = (User) next;
                                String uid = user.getUid();
                                if (uid != null && !StringsKt__StringsKt.isBlank(uid) && Intrinsics.areEqual(user.getUid(), c407420FrV.LJFF())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        User user2 = (User) next;
                        if (user2 != null) {
                            user2.setAwemeList(c407420FrV.LIZJ());
                            Integer numLIZIZ = c407420FrV.LIZIZ();
                            if (numLIZIZ != null) {
                                type = numLIZIZ.intValue();
                            } else {
                                type = AddButtonType.ADD_BUTTON_UNKNOWN.getType();
                            }
                            user2.setButtonType(type);
                            Intrinsics.checkNotNull(c407420FrV);
                            if (this.LIZ.LIZ.LJ.LJ.LJIIIIZZ.LIZJ && SettingsManager.getInstance().getBooleanValue("rec_user_aweme_pre_crop_switch", true) && (listLIZJ = c407420FrV.LIZJ()) != null) {
                                for (Aweme aweme : listLIZJ) {
                                    InterfaceC192309105g interfaceC192309105gRecUserService = RelationService.INSTANCE.recUserService();
                                    Video video = aweme.getVideo();
                                    if (video != null) {
                                        cover = video.getCover();
                                    } else {
                                        cover = null;
                                    }
                                    Video video2 = aweme.getVideo();
                                    if (video2 != null && (cover2 = video2.getCover()) != null) {
                                        uri = cover2.getUri();
                                    } else {
                                        uri = null;
                                    }
                                    interfaceC192309105gRecUserService.LJI(new C192310105h(cover, uri, "AwemePreProcessor"));
                                }
                            }
                        }
                    }
                    return recommendList;
                }
                return recommendList;
            }
        });
        absRecUserDataSource.LIZIZ(new C102D() { // from class: X.102V
            @Override // X.C102D
            public final RecommendList LIZ(RecommendList recommendList) {
                Intrinsics.checkNotNullParameter(recommendList, "recommendList");
                this.LIZ.LJIIJ += recommendList.getUserList().size();
                RecUserRepository recUserRepository = this.LIZ;
                RecUserModelConfig recUserModelConfig = recUserRepository.LIZJ;
                if (recUserModelConfig.LJ || recUserRepository.LJIIJ >= recUserModelConfig.LIZLLL) {
                    recommendList.setHasMore(false);
                }
                this.LIZ.LJI = recommendList.getCursor();
                RecUserRepository recUserRepository2 = this.LIZ;
                recUserRepository2.LJIIIZ = recommendList;
                RelationItemViewMobParams relationItemViewMobParams = recUserRepository2.LIZIZ;
                relationItemViewMobParams.LJJI = recUserRepository2.LIZJ();
                if (recUserRepository2.LIZJ() == 1) {
                    relationItemViewMobParams.LJIIIZ = 42;
                }
                return recommendList;
            }
        });
        absRecUserDataSource.LIZ(new C100C() { // from class: X.100B
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C100C
            public final List<C100K> LIZ(List<? extends C100K> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                RecUserRepository recUserRepository = this.LIZ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof RecUserUser) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                for (C100K c100k : list) {
                    if (c100k instanceof RecUserUser) {
                        ((RecUserUser) c100k).setImprOrder((recUserRepository.LJIIJ - size) + i);
                        i++;
                    }
                }
                return list;
            }
        });
        final RecUserModelConfig recUserModelConfig = this.LIZJ;
        absRecUserDataSource.LIZ(new C100C(recUserModelConfig) { // from class: X.101s
            public final RecUserModelConfig LIZ;

            {
                Intrinsics.checkNotNullParameter(recUserModelConfig, "config");
                this.LIZ = recUserModelConfig;
            }

            @Override // X.C100C
            public final List<C100K> LIZ(List<? extends C100K> list) {
                Set setEmptySet;
                List<String> listInvoke;
                Intrinsics.checkNotNullParameter(list, "list");
                Function0<List<String>> function0 = this.LIZ.LJIIIZ;
                if (function0 == null || (listInvoke = function0.invoke()) == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(listInvoke)) == null) {
                    setEmptySet = SetsKt__SetsKt.emptySet();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!setEmptySet.contains(((C100K) obj).id())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        });
        final C1758920vlP c1758920vlP = this.LIZJ.LJII;
        absRecUserDataSource.LIZ(new C100C(this, c1758920vlP) { // from class: X.102x
            public final C1758920vlP LIZ;
            public final String LIZIZ;
            public final /* synthetic */ RecUserRepository LIZJ;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C100C
            public final List<C100K> LIZ(List<? extends C100K> list) {
                List<RecommendCampaignBanner> campaignBannerList;
                List<String> listEmptyList;
                List<RecommendCampaignBanner> campaignBannerList2;
                Intrinsics.checkNotNullParameter(list, "list");
                RecUserRepository recUserRepository = this.LIZJ;
                if (recUserRepository.LJ == 1) {
                    RecommendList recommendList = recUserRepository.LJIIIZ;
                    if (recommendList != null && recommendList.getUserList() != null) {
                        RecommendList recommendList2 = this.LIZJ.LJIIIZ;
                        if (recommendList2 != null && (campaignBannerList = recommendList2.getCampaignBannerList()) != null && !campaignBannerList.isEmpty()) {
                            if (this.LIZJ.LJFF.LIZIZ == 16) {
                                RelationLog.i(this.LIZIZ, "insertCampaignCell, skip, recommendType not allow");
                            } else {
                                if (Intrinsics.areEqual(this.LIZ.LIZ, "recommend_user_dialog")) {
                                    RelationLog.i(this.LIZIZ, "insertCampaignCell, skip, recommendScene not allow");
                                    return list;
                                }
                                C780840UdL c780840UdL = (C780840UdL) RecommendCampaignCellRemoteSettings.LIZ.getValue();
                                if (c780840UdL == null || (listEmptyList = c780840UdL.LIZ()) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                if ((!listEmptyList.isEmpty()) && !listEmptyList.contains(this.LIZ.LIZ)) {
                                    RelationLog.i(this.LIZIZ, "insertCampaignCell, skip, recommendScene not in whitelist");
                                    return list;
                                }
                                RecommendList recommendList3 = this.LIZJ.LJIIIZ;
                                if (recommendList3 != null && (campaignBannerList2 = recommendList3.getCampaignBannerList()) != null) {
                                    RecUserRepository recUserRepository2 = this.LIZJ;
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : campaignBannerList2) {
                                        RecommendCampaignBanner recommendCampaignBanner = (RecommendCampaignBanner) obj;
                                        String scene = C1758910vlO.LIZ(recUserRepository2.LJFF.LIZIZ, this.LIZ.LIZ);
                                        if (!TextUtils.isEmpty(recommendCampaignBanner.getActivityType())) {
                                            Intrinsics.checkNotNull(recommendCampaignBanner);
                                            C192249102y c192249102y = new C192249102y(recommendCampaignBanner);
                                            Intrinsics.checkNotNullParameter(scene, "scene");
                                            if (!((Boolean) RecommendCampaignIgnoreFrequencySettings.LIZ.getValue()).booleanValue()) {
                                                Keva kevaLIZ = c192249102y.LIZ();
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("remove_time_");
                                                sb.append(scene);
                                                long j = kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("isFrequencyAllow scene=");
                                                sb2.append(scene);
                                                sb2.append(", not allow show");
                                                String strRelease = StringBuilderCache.release(sb2);
                                                if (j > 0) {
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append(strRelease);
                                                    sb3.append(", removeTime=");
                                                    sb3.append(j);
                                                    RelationLog.i("recommend_campaign", StringBuilderCache.release(sb3));
                                                } else if (c192249102y.LIZ().getLong("enter_time", 0L) == 0) {
                                                    int i = c192249102y.LIZ().getInt("show_days", 0);
                                                    if (i > c192249102y.LIZ.getMaxImprDays()) {
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append(strRelease);
                                                        sb4.append(", showDays=");
                                                        sb4.append(i);
                                                        sb4.append(", over limit ");
                                                        sb4.append(c192249102y.LIZ.getMaxImprDays());
                                                        RelationLog.i("recommend_campaign", StringBuilderCache.release(sb4));
                                                    } else if (i == c192249102y.LIZ.getMaxImprDays() && !DateUtils.isToday(c192249102y.LIZ().getLong("show_time", 0L))) {
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append(strRelease);
                                                        sb5.append(", showDays=");
                                                        sb5.append(i);
                                                        sb5.append(" before today, over limit ");
                                                        sb5.append(c192249102y.LIZ.getMaxImprDays());
                                                        RelationLog.i("recommend_campaign", StringBuilderCache.release(sb5));
                                                    }
                                                }
                                            }
                                            arrayList.add(obj);
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        RecommendCampaignBanner recommendCampaignBanner2 = (RecommendCampaignBanner) it.next();
                                        String activityType = recommendCampaignBanner2.getActivityType();
                                        if (activityType == null) {
                                            activityType = "";
                                        }
                                        C192250102z c192250102z = new C192250102z(activityType);
                                        c192250102z.b = recommendCampaignBanner2;
                                        arrayList2.add(c192250102z);
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        Iterator it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            if (((C192250102z) it2.next()).b != null) {
                                                int i2 = AnonymousClass1030.LIZ;
                                            }
                                        }
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("insertCampaignCell realInsert -> count=");
                                        sb6.append(arrayList2.size());
                                        RelationLog.i("recommend_campaign", StringBuilderCache.release(sb6));
                                        List<C100K> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                                        mutableList.addAll(0, arrayList2);
                                        return mutableList;
                                    }
                                }
                            }
                        } else {
                            RelationLog.i(this.LIZIZ, "insertCampaignCell, skip, campaignList empty");
                            return list;
                        }
                    } else {
                        RelationLog.i(this.LIZIZ, "insertCampaignCell, skip, userList null");
                        return list;
                    }
                }
                return list;
            }

            {
                Intrinsics.checkNotNullParameter(c1758920vlP, "config");
                this.LIZJ = this;
                this.LIZ = c1758920vlP;
                this.LIZIZ = "recommend_campaign";
            }
        });
        absRecUserDataSource.LIZ(new InsertDynamicUserProcessor());
        if (!C19343610fH.LIZIZ.LIZLLL().LIZIZ()) {
            final C192228102d c192228102d = this.LIZJ.LJI;
            absRecUserDataSource.LIZ(new C100C(this, c192228102d) { // from class: X.102b
                public final C192228102d LIZ;
                public final /* synthetic */ RecUserRepository LIZIZ;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C100C
                public final List<C100K> LIZ(List<? extends C100K> list) {
                    int i;
                    Intrinsics.checkNotNullParameter(list, "list");
                    if (!C01BC.LIZ()) {
                        if (this.LIZIZ.LIZJ() != 0) {
                            int i2 = this.LIZIZ.LJFF.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("checkInsertContactCondition: strategyType=");
                            sb.append(this.LIZIZ.LIZJ());
                            sb.append(", return");
                            C192315105m.LIZIZ(i2, StringBuilderCache.release(sb));
                        } else {
                            if (!this.LIZ.LIZ) {
                                C192315105m.LIZIZ(this.LIZIZ.LJFF.LIZIZ, "checkInsertContactCondition: config.enable=false, return");
                                return list;
                            }
                            if (list.isEmpty()) {
                                C192315105m.LIZIZ(this.LIZIZ.LJFF.LIZIZ, "checkInsertContactCondition: list is empty, return");
                                return list;
                            }
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (next instanceof C105L) {
                                    if (next != null) {
                                        C192315105m.LIZIZ(this.LIZIZ.LJFF.LIZIZ, "checkInsertContactCondition: 已经插入过通讯录, return");
                                        return list;
                                    }
                                }
                            }
                            if (!C19343610fH.LIZIZ.LJIIIIZZ().LIZ()) {
                                return list;
                            }
                            if (!this.LIZIZ.LIZLLL) {
                                return list;
                            }
                        }
                    } else {
                        if (!this.LIZIZ.LIZLLL || (i = this.LIZ.LIZIZ) < 0) {
                            return list;
                        }
                        if (i > list.size() && this.LIZIZ.LIZLLL()) {
                            return list;
                        }
                        List<C100K> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                        if (i > list.size()) {
                            mutableList.add(new C105M() { // from class: X.105L
                                {
                                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                    this.b = R.drawable.__res_0x7f082143;
                                    this.d = R.drawable.__res_0x7f082144;
                                    this.c = R.drawable.__res_0x7f082145;
                                    String string = applicationContext.getString(R.string.__res_0x7f113092);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    this.e = string;
                                    String string2 = applicationContext.getString(R.string.__res_0x7f1102b0);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    this.f = string2;
                                }
                            });
                            return mutableList;
                        }
                        mutableList.add(i, new C105M() { // from class: X.105L
                            {
                                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                this.b = R.drawable.__res_0x7f082143;
                                this.d = R.drawable.__res_0x7f082144;
                                this.c = R.drawable.__res_0x7f082145;
                                String string = applicationContext.getString(R.string.__res_0x7f113092);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                this.e = string;
                                String string2 = applicationContext.getString(R.string.__res_0x7f1102b0);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                this.f = string2;
                            }
                        });
                        return mutableList;
                    }
                    return list;
                }

                {
                    Intrinsics.checkNotNullParameter(c192228102d, "config");
                    this.LIZIZ = this;
                    this.LIZ = c192228102d;
                }
            });
        }
        final C775860UOv c775860UOv = this.LIZJ.LJIIIIZZ;
        absRecUserDataSource.LIZ(new C100C(c775860UOv) { // from class: X.100F
            public final C775860UOv LIZ;

            {
                Intrinsics.checkNotNullParameter(c775860UOv, "config");
                this.LIZ = c775860UOv;
            }

            @Override // X.C100C
            public final List<C100K> LIZ(List<? extends C100K> list) {
                User user;
                UrlModel avatarMedium;
                Intrinsics.checkNotNullParameter(list, "list");
                List list2 = list;
                if (this.LIZ.LIZ) {
                    boolean zIsEmpty = list.isEmpty();
                    list2 = list;
                    if (!zIsEmpty) {
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                        ArrayList arrayList = new ArrayList();
                        int i = this.LIZ.LIZIZ;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list) {
                            if (!(obj instanceof RecUserUser)) {
                                arrayList2.add(obj);
                            }
                        }
                        int size = i + arrayList2.size();
                        if (list.size() > size) {
                            int size2 = list.size() - size;
                            List listReversed = CollectionsKt___CollectionsKt.reversed(mutableList);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, 10));
                            for (Object obj2 : listReversed) {
                                if ((obj2 instanceof RecUserUser) && size2 > 0) {
                                    arrayList.add(0, obj2);
                                    size2--;
                                }
                                arrayList3.add(Unit.INSTANCE);
                            }
                            mutableList.removeAll(arrayList);
                        }
                        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList);
                        ArrayList arrayList4 = new ArrayList();
                        if (arrayList.size() >= 2) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Object obj3 = (C100K) it.next();
                                if ((obj3 instanceof RecUserUser) && (user = (User) obj3) != null && (avatarMedium = user.getAvatarMedium()) != null) {
                                    arrayList4.add(avatarMedium);
                                }
                            }
                        }
                        mutableList2.add(new C100G(arrayList4));
                        list2 = mutableList2;
                    }
                }
                return list2;
            }
        });
        absRecUserDataSource.LIZ(new C102F(this, this.LIZJ.LJFF));
        absRecUserDataSource.LIZLLL = new C102U() { // from class: X.102T
            {
                super(this.LIZIZ);
            }

            @Override // X.C102U, X.C100E
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LIZ(throwable);
                RecUserRepository recUserRepository = this.LIZIZ;
                recUserRepository.getClass();
                RelationService.INSTANCE.getRelationListPerformanceMonitor().LIZLLL(new C784790Uji(recUserRepository.LJFF.LJIIJJI, 0, 1));
            }

            @Override // X.C102U, X.C100E
            public final void LIZIZ(List<? extends C100K> list) {
                int size;
                List<User> userList;
                Intrinsics.checkNotNullParameter(list, "list");
                super.LIZIZ(list);
                RecUserRepository recUserRepository = this.LIZIZ;
                RecommendList recommendList = recUserRepository.LJIIIZ;
                int i = 0;
                if (recommendList != null && (userList = recommendList.getUserList()) != null) {
                    size = userList.size();
                } else {
                    size = 0;
                }
                InterfaceC19328310co relationListPerformanceMonitor = RelationService.INSTANCE.getRelationListPerformanceMonitor();
                String str = recUserRepository.LJFF.LJIIJJI;
                if (size == 0) {
                    i = 1;
                }
                relationListPerformanceMonitor.LIZLLL(new C784790Uji(str, 1, i));
            }
        };
        Intrinsics.checkNotNull(absRecUserDataSource, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository.build");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.102N, com.ss.android.ugc.aweme.recuser.core.model.AbsRecUserDataSource] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.102O, com.ss.android.ugc.aweme.recuser.core.model.AbsRecUserDataSource] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.102P, com.ss.android.ugc.aweme.recuser.core.model.AbsRecUserDataSource, java.lang.Object] */
    public RecUserRepository(C104P recUserConfig, RelationItemViewMobParams mobParams) {
        Intrinsics.checkNotNullParameter(recUserConfig, "recUserConfig");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = recUserConfig;
        this.LIZIZ = mobParams;
        RecUserModelConfig recUserModelConfig = recUserConfig.LJFF;
        this.LIZJ = recUserModelConfig;
        this.LJ = 1;
        this.LJFF = recUserModelConfig.LIZ;
        this.LJIIJJI = Boolean.FALSE;
        ?? r0 = new AbsRecUserDataSource() { // from class: X.102N
        };
        LIZ(r0);
        this.LJIIL = r0;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 681));
        ?? r02 = new AbsRecUserDataSource() { // from class: X.102O
        };
        LIZ(r02);
        this.LJIILJJIL = r02;
        ?? r2 = new AbsRecUserDataSource() { // from class: X.102P
        };
        r2.LIZ(new C100C() { // from class: X.100J
            @Override // X.C100C
            public final List<C100K> LIZ(List<? extends C100K> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                return CollectionsKt__CollectionsJVMKt.listOf(new C100K() { // from class: X.100I
                    @Override // X.C100K
                    public final String id() {
                        return "rec_user_skeleton";
                    }

                    @Override // X.C100K
                    public final boolean areItemTheSame(C100K c100k) {
                        return C100H.LIZ(this, c100k);
                    }

                    @Override // X.C100K
                    public final boolean areContentsTheSame(C100K other) {
                        Intrinsics.checkNotNullParameter(other, "other");
                        return Intrinsics.areEqual(other, this);
                    }
                });
            }
        });
        r2.LIZ(new C102F(this, recUserModelConfig.LJFF));
        r2.LIZLLL = new C102U(this);
        Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository.buildSkeletonProcessor");
        this.LJIILL = r2;
    }
}
