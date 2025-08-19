package com.ss.android.ugc.aweme.feed;

import X.C03WM;
import X.C104F;
import X.C10W6;
import X.C1141670fhq;
import X.C1348700l5l;
import X.C14JH;
import X.C19326910ca;
import X.C19357210hT;
import X.C19362310iI;
import X.C19421210rn;
import X.C19421410rp;
import X.C19423210s7;
import X.C19423410s9;
import X.C19423810sD;
import X.C19ZY;
import X.C1D93;
import X.C20722815wF;
import X.C21629519e6;
import X.C2253641D2p;
import X.C806102ye;
import X.InterfaceC19357410hV;
import X.InterfaceC19378810kx;
import X.InterfaceC19423310s8;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiments.FamiliarOtherPageCanShowRecBtn;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.uimodule.FamiliarFollowActionModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoButtonModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoButtonWaterFallModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoRelationTagWaterFallModule;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendUserFollowActionModule;
import com.ss.android.ugc.aweme.feed.utils.RelationStatistics;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.mate.mob.IMateMobHelper$mobFriendCardEnterPersonalEvent$1;
import com.ss.android.ugc.aweme.pineapple.FeedRedPacketModule;
import com.ss.android.ugc.aweme.pineapple.RPBtnSettings;
import com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.TCVideoRedPacketStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class RelationFeedServiceImpl implements InterfaceC19423310s8 {
    public static final RelationFeedServiceImpl LIZ = new RelationFeedServiceImpl();

    @Override // X.InterfaceC19423310s8
    public final void LJFF() {
        Set<String> set = RelationStatistics.LIZ;
    }

    @Override // X.InterfaceC19423310s8
    public final Map<String, Integer> LJIJJ() {
        return C19421210rn.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14JH] */
    @Override // X.InterfaceC19423310s8
    public final C14JH LIZ() {
        return new C1348700l5l() { // from class: X.14JH
            public final C14JG u = new InterfaceC1067880dmp() { // from class: X.14JG
                @Override // X.InterfaceC1067880dmp
                public final void LIZIZ(Set<String> aids, boolean z) {
                    Intrinsics.checkNotNullParameter(aids, "aids");
                    Aweme aweme = this.a.h;
                    if (aweme != null && z && !C1328330kYu.LIZIZ.LJ()) {
                        RelationService.INSTANCE.feedService().LJIIL(aweme.getAid(), "like");
                    }
                }
            };

            @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustUnbind() {
                WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                GlobalDiggStateManager.LIZLLL(this.u);
            }

            @Override // X.C1348700l5l
            public final void LJJJ(VideoItemParams videoItemParams) {
                C1025120cfr c1025120cfr;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                    WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
                    GlobalDiggStateManager.LIZIZ(this.u, c1025120cfr);
                }
            }
        };
    }

    @Override // X.InterfaceC19423310s8
    public final RecommendUserFollowActionModule LJIIIZ() {
        return new RecommendUserFollowActionModule();
    }

    @Override // X.InterfaceC19423310s8
    public final FamiliarFollowActionModule LJIIJJI() {
        return new FamiliarFollowActionModule(0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.19ZY] */
    @Override // X.InterfaceC19423310s8
    public final C19ZY LJIILL() {
        return new C1348700l5l() { // from class: X.19ZY
            public final C19ZZ u = new InterfaceC21603719Zw() { // from class: X.19ZZ
                @Override // X.InterfaceC21603719Zw
                public boolean interceptAvatarClick(View view, QContext qContext, QModel qModel, Aweme aweme) {
                    return false;
                }

                @Override // X.InterfaceC21603719Zw
                public void onBindAvatar(QContext qContext, QModel qModel, Aweme aweme) {
                }

                @Override // X.InterfaceC21603719Zw
                public void onProcessUnFollowAction(QContext qContext, QModel qModel, Aweme aweme) {
                }

                @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
                public Map<String, Integer> providePriorityInfo() {
                    return new LinkedHashMap();
                }

                @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
                public Map<String, String> providePrioritySceneInfo() {
                    return new LinkedHashMap();
                }

                @Override // X.InterfaceC21603719Zw
                public void afterAsyncBind(QContext qContext, QModel qModel, Aweme aweme, View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // X.InterfaceC21603719Zw
                public boolean interceptTurnProfile(QContext qContext, QModel qModel, Aweme aweme, int i) {
                    VideoItemParams videoItemParams;
                    if (qModel instanceof VideoItemParams) {
                        videoItemParams = (VideoItemParams) qModel;
                    } else {
                        videoItemParams = null;
                    }
                    if (videoItemParams == null) {
                        return false;
                    }
                    RelationService.INSTANCE.feedService().LJI(new C19423410s9(aweme, this.LIZ.i, "enter_profile", "", -1, new C1233120i5L(C14BS.LIZIZ.getMobService().LIZLLL(videoItemParams.fragment), videoItemParams.LJJ())));
                    return false;
                }

                @Override // X.InterfaceC21603719Zw
                public void onProcessFollowAction(QContext qContext, QModel qModel, Aweme aweme, String enterMethod) throws NumberFormatException {
                    Context context;
                    VideoItemParams videoItemParams;
                    C1025120cfr c1025120cfr;
                    String str;
                    int i;
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    if (qContext != null && (context = qContext.context()) != null) {
                        String secondPreviousPage = null;
                        FeedParam feedParamLJJ = null;
                        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && C1044620dBJ.LJJJJJ(c1025120cfr)) {
                            if (this.LIZ.h.getMobParams() == null) {
                                str = null;
                            } else {
                                str = this.LIZ.h.getMobParams().get("follow_from_type_pre");
                            }
                            int iIntValue = -1;
                            if (str != null && TextUtils.isDigitsOnly(str)) {
                                i = Integer.parseInt(str);
                            } else {
                                i = -1;
                            }
                            getClass();
                            if (i != 4219 && i != 4237) {
                                C1994307ko.b.getClass();
                                if (!TextUtils.equals("personal_homepage_recommend", C562730LvQ.LIZ(context).getPreviousPage())) {
                                    C19ZY c19zy = this.LIZ;
                                    VideoItemParams videoItemParams2 = c19zy.g;
                                    if ((videoItemParams2 != null && videoItemParams2.LJJ() != null && (TextUtils.equals(c19zy.g.LJJ().getFrom(), "from_rec_large_card") || TextUtils.equals(c19zy.g.LJJ().getFrom(), "from_relation_list_card"))) || !TextUtils.equals(this.LIZ.i, "others_homepage")) {
                                        RelationService relationService = RelationService.INSTANCE;
                                        Integer num = relationService.feedService().LJIJJ().get(this.LIZ.h.getAid());
                                        InterfaceC19423310s8 interfaceC19423310s8FeedService = relationService.feedService();
                                        C19ZY c19zy2 = this.LIZ;
                                        Aweme aweme2 = c19zy2.h;
                                        String str2 = c19zy2.i;
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        }
                                        FeedLiveShareParams feedLiveShareParamsLIZLLL = C14BS.LIZIZ.getMobService().LIZLLL(c1025120cfr);
                                        VideoItemParams videoItemParams3 = this.LIZ.g;
                                        if (videoItemParams3 != null) {
                                            feedParamLJJ = videoItemParams3.LJJ();
                                        }
                                        interfaceC19423310s8FeedService.LJI(new C19423410s9(aweme2, str2, "follow", "click_head", iIntValue, new C1233120i5L(feedLiveShareParamsLIZLLL, feedParamLJJ)));
                                        C19ZY c19zy3 = this.LIZ;
                                        c19zy3.getClass();
                                        RenamedArrayMap<String, Object> renamedArrayMap = new RenamedArrayMap<>();
                                        renamedArrayMap.put("event_type", "follow");
                                        renamedArrayMap.put("enter_from", c19zy3.i);
                                        relationService.feedService().LJIIZILJ("common_interest_follow_card", c19zy3.h, renamedArrayMap);
                                        return;
                                    }
                                    ProfileToFeedDetailParam profileToFeedDetailParam = C562730LvQ.LIZ(context).getProfileToFeedDetailParam();
                                    if (profileToFeedDetailParam != null) {
                                        secondPreviousPage = profileToFeedDetailParam.getSecondPreviousPage();
                                    }
                                    RelationService relationService2 = RelationService.INSTANCE;
                                    Aweme aweme3 = this.LIZ.h;
                                    relationService2.mobFollowFromCard(new C19423510sA(aweme3, aweme3.getRequestId(), C562730LvQ.LIZ(context).getPreviousPage(), C562730LvQ.LIZ(context).getReasonFromRecommendCard(), secondPreviousPage, C562730LvQ.LIZ(context).getIsFromMessageInFamiliar()));
                                }
                            }
                        }
                    }
                }
            };

            @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustUnbind() {
                C1025120cfr c1025120cfr;
                VideoItemParams videoItemParams = this.g;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && C1044620dBJ.LJJJJJ(c1025120cfr)) {
                    C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC21603719Zw.class, this.u);
                }
            }

            @Override // X.C1348700l5l
            public final void LJJJ(VideoItemParams videoItemParams) {
                C1025120cfr c1025120cfr;
                if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && C1044620dBJ.LJJJJJ(c1025120cfr)) {
                    C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC21603719Zw.class, this.u);
                }
            }
        };
    }

    @Override // X.InterfaceC19423310s8
    public final boolean LIZJ() {
        return LiveOuterService.LLLLLLIL().inLivingRoom();
    }

    @Override // X.InterfaceC19423310s8
    public final RecommendMateVideoRelationTagWaterFallModule LJIIJ() {
        if (C806102ye.LIZ()) {
            return new RecommendMateVideoRelationTagWaterFallModule();
        }
        return null;
    }

    @Override // X.InterfaceC19423310s8
    public final RecommendMateVideoButtonWaterFallModule LJIILIIL() {
        if (C806102ye.LIZ()) {
            return new RecommendMateVideoButtonWaterFallModule();
        }
        return null;
    }

    @Override // X.InterfaceC19423310s8
    public final boolean LJIJ() {
        return ((Boolean) FamiliarOtherPageCanShowRecBtn.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC19423310s8
    public final Set<String> getFeedBottomGroupBarrageModeModuleNameSet() {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"RecommendMateVideoButtonModule", "FamiliarFollowActionModule"});
    }

    @Override // X.InterfaceC19423310s8
    public final FamiliarFollowActionModule LJIIIIZZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new FamiliarFollowActionModule(eventType);
    }

    @Override // X.InterfaceC19423310s8
    public final boolean LJIILJJIL(C19423210s7 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (LJIJJLI(param) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19423310s8
    public final FeedRedPacketModule LJ(int i) {
        RelationRPServiceImpl relationRPServiceImpl = RelationRPServiceImpl.LIZ;
        if (RPBtnSettings.LIZ().isEnable()) {
            return new FeedRedPacketModule(i);
        }
        return null;
    }

    @Override // X.InterfaceC19423310s8
    public final RecommendMateVideoButtonModule LIZLLL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("homepage_hot", "homepage_familiar");
        if (((Boolean) FamiliarOtherPageCanShowRecBtn.LIZ.getValue()).booleanValue()) {
            arrayListArrayListOf.add("others_homepage");
            arrayListArrayListOf.add("close_friends_moment");
        }
        if (!arrayListArrayListOf.contains(eventType) || !C806102ye.LIZ()) {
            return null;
        }
        return new RecommendMateVideoButtonModule(eventType);
    }

    @Override // X.InterfaceC19423310s8
    public final void LJI(C19423410s9 param) throws JSONException {
        User author;
        int i;
        User author2;
        String uid;
        Intrinsics.checkNotNullParameter(param, "param");
        RelationStatistics.LJIIIZ(param);
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        if (c19362310iI.LJIJJ(param.LIZ, param.LIZIZ, "mobRecommendFamiliarVideoAction_IMPRESSION")) {
            Aweme aweme = param.LIZ;
            if (aweme != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            C19326910ca c19326910ca = new C19326910ca(author);
            String str = param.LIZIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            c19326910ca.LIZJ = str;
            String str3 = param.LIZJ;
            if (str3 == null) {
                str3 = "";
            }
            c19326910ca.LIZIZ = str3;
            c19326910ca.LJ = "item";
            c19326910ca.LJFF = param.LJ;
            Aweme aweme2 = param.LIZ;
            if (aweme2 != null && aweme2.showAddMateBtn) {
                i = 1;
            } else {
                i = 0;
            }
            c19326910ca.LJI = 1 ^ i;
            if (RelationStatistics.LIZLLL(aweme2)) {
                c19326910ca.LIZLLL = "out_push";
                c19326910ca.LJ = "publish_push";
            }
            c19326910ca.LJIIIZ = param.LIZ;
            C19357210hT c19357210hT = new C19357210hT(c19326910ca);
            String str4 = param.LIZJ;
            if (Intrinsics.areEqual(str4, "impression")) {
                c19362310iI.LJJIFFI().LIZ(c19357210hT, AFLambdaS327S0000000_29.get$arr$(382));
                Aweme aweme3 = param.LIZ;
                C104F c104fLJIILL = c19362310iI.LJIILL();
                if (aweme3 != null && (author2 = aweme3.getAuthor()) != null && (uid = author2.getUid()) != null) {
                    str2 = uid;
                }
                c104fLJIILL.LIZ(new C03WM(21, CollectionsKt__CollectionsJVMKt.listOf(str2))).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(184), 58), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(185), 58));
                return;
            }
            if (!Intrinsics.areEqual(str4, "enter_profile")) {
                return;
            }
            InterfaceC19357410hV interfaceC19357410hVLJJIFFI = c19362310iI.LJJIFFI();
            String str5 = param.LIZLLL;
            if (str5 != null) {
                str2 = str5;
            }
            interfaceC19357410hVLJJIFFI.LJFF(c19357210hT, str2, (IMateMobHelper$mobFriendCardEnterPersonalEvent$1) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.mate.mob.IMateMobHelper$mobFriendCardEnterPersonalEvent$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                    return MapsKt__MapsKt.emptyMap();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00e3  */
    @Override // X.InterfaceC19423310s8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJJLI(X.C19423210s7 r14) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.RelationFeedServiceImpl.LJIJJLI(X.10s7):int");
    }

    @Override // X.InterfaceC19423310s8
    public final Function0<Boolean> LJIJI(Fragment fragment, Aweme aweme) {
        return new ALambdaS526S0200000_1(fragment, aweme, 25);
    }

    @Override // X.InterfaceC19423310s8
    public final void LJIIL(String str, String triggerType) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        EventBusWrapper.post(new C19421410rp(str, triggerType));
    }

    @Override // X.InterfaceC19423310s8
    public final boolean LIZIZ(Aweme aweme, String str) {
        AFLambdaS336S0000000_38 skipCheckInteractionFrequency = AFLambdaS336S0000000_38.get$arr$(274);
        Intrinsics.checkNotNullParameter(skipCheckInteractionFrequency, "skipCheckInteractionFrequency");
        if (LJIILLIIL(aweme, str, skipCheckInteractionFrequency) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19423310s8
    public final Map<String, String> LJII(Aweme aweme, String str) {
        Object obj;
        String str2;
        Object obj2;
        String str3;
        Object objCreateFailure;
        String str4;
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str5 = "0";
        if (C20722815wF.LIZIZ.LJ(aweme).LIZ != ActionStatus.NORMAL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("download_status", obj);
        RelationRPServiceImpl relationRPServiceImpl = RelationRPServiceImpl.LIZ;
        if (RPBtnSettings.LIZ().isEnable() && relationRPServiceImpl.LJIIZILJ(aweme)) {
            linkedHashMap.put("is_redpacket_video", ProfileManager.VERSION);
            boolean z = true;
            if (relationRPServiceImpl.LJIIIZ(aweme)) {
                C1D93 c1d93LJ = relationRPServiceImpl.LJ(new C19423810sD(aweme));
                if (c1d93LJ != null) {
                    i = c1d93LJ.LIZIZ;
                } else {
                    i = 0;
                }
                if (i != 1) {
                    if (i != 4) {
                        if (i != 5) {
                            str2 = "not_accepted";
                        } else {
                            str2 = "expired";
                        }
                    } else {
                        str2 = "empty";
                    }
                } else {
                    str2 = "have_accepted";
                }
            } else {
                str2 = "hidden";
            }
            linkedHashMap.put("redpacket_status", str2);
            linkedHashMap.put("redpacket_for", "usual");
            TCVideoRedPacketStruct tCVideoRedPacketStruct = aweme.videoRedPacketInfo;
            if (tCVideoRedPacketStruct == null || (str4 = tCVideoRedPacketStruct.videoRedPacketId) == null || !StringsKt__StringsJVMKt.endsWith$default(str4, "_mg", false, 2, null)) {
                z = false;
            }
            String str6 = "";
            if (z) {
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(anchorInfo.getExtra()).optJSONObject(MiPushMessage.KEY_EXTRA);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject.optString("track_data", ""));
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Intrinsics.checkNotNull(next);
                            linkedHashMap.put(next, jSONObject.optString(next, ""));
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.rel29", "apmicgap", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("launch_from", str);
                linkedHashMap.put("location", "in_video_tag");
            }
            if (!z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_mg_redpacket", obj2);
            TCVideoRedPacketStruct tCVideoRedPacketStruct2 = aweme.videoRedPacketInfo;
            if (tCVideoRedPacketStruct2 == null || (str3 = tCVideoRedPacketStruct2.videoRedPacketId) == null) {
                str3 = "";
            }
            linkedHashMap.put("redpacket_id", str3);
            String authorUid = aweme.getAuthorUid();
            if (authorUid != null) {
                str6 = authorUid;
            }
            if (C10W6.LJJ(str6)) {
                str5 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_author", str5);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC19423310s8
    public final int LJIILLIIL(Aweme aweme, String str, Function0<Boolean> skipCheckInteractionFrequency) {
        String authorUid;
        Intrinsics.checkNotNullParameter(skipCheckInteractionFrequency, "skipCheckInteractionFrequency");
        C1141670fhq c1141670fhq = C1141670fhq.LIZ;
        SchoolService schoolService = SchoolService.INSTANCE;
        if (!schoolService.getSchoolConfig().isEnabled() || !schoolService.shouldShowSchoolDaily() ? !(RelationService.INSTANCE.getRelationUtils().LJIIJJI(str) || (TextUtils.equals(str, "homepage_hot") && aweme != null && aweme.isFamiliar())) : !(!schoolService.LJIILJJIL(aweme) ? RelationService.INSTANCE.getRelationUtils().LJIIJJI(str) || (TextUtils.equals(str, "homepage_hot") && aweme != null && aweme.isFamiliar()) : aweme != null && aweme.isFamiliar())) {
            return 1;
        }
        InterfaceC19378810kx relationUtils = RelationService.INSTANCE.getRelationUtils();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (relationUtils.LJIIIIZZ(authorUid)) {
            return 9;
        }
        if (C21629519e6.LJJJJLL(aweme)) {
            return 10;
        }
        if (C10W6.LJIIL(aweme) && !skipCheckInteractionFrequency.invoke().booleanValue()) {
            return 11;
        }
        if (ABManager.getInstance().getIntValue(true, "enhance_unfollow_accquaintance_follow_dislike", 31744, 1) != 0) {
            if (aweme != null && !aweme.getIsForcePlaced()) {
                if (C2253641D2p.LIZIZ.LJJJJJ(aweme) && Intrinsics.areEqual(str, "homepage_familiar")) {
                    return 14;
                }
                if (!C19362310iI.LIZIZ.LJIJJ(aweme, str, "")) {
                    return 0;
                }
                return 19;
            }
            return 13;
        }
        return 12;
    }

    @Override // X.InterfaceC19423310s8
    public final void LJIIZILJ(String eventName, Aweme aweme, RenamedArrayMap<String, Object> paramsMap) {
        boolean z;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (aweme != null && aweme.recallType == 3) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (Intrinsics.areEqual(eventName, "common_interest_follow_card")) {
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                paramsMap.put("rec_uid", aweme.getAuthorUid());
                paramsMap.put("group_id", aweme.getAid());
            } else if (Intrinsics.areEqual(eventName, "common_interest_follow_from_card")) {
                Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
                paramsMap.put("to_user_id", aweme.getAuthorUid());
                paramsMap.put("group_id", aweme.getAid());
            }
            Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
            if (aweme.recallType == 3) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                paramsMap.put("common_interest", -1);
                paramsMap.put("highest_rated_common_interest", -1);
            } else {
                User author = aweme.getAuthor();
                if (author != null && (list = author.commonInterest) != null) {
                    paramsMap.put("common_interest", list);
                    if (!list.isEmpty()) {
                        paramsMap.put("highest_rated_common_interest", list.get(0));
                    }
                }
            }
            for (Map.Entry<String, Object> entry : paramsMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    if (value instanceof String) {
                        eventMapBuilderNewBuilder.appendParam(key, (String) value);
                    } else {
                        eventMapBuilderNewBuilder.appendParam(key, value);
                    }
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.YouthInterestMobUtil", "com.ss.android.ugc.aweme.feed.statistics.YouthInterestMobUtil", "mobYouthInterestEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroidx/collection/ArrayMap;)V", "0");
        }
    }
}
