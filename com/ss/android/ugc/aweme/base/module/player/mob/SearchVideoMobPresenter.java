package com.ss.android.ugc.aweme.base.module.player.mob;

import X.C0YR2;
import X.C1074280dx9;
import X.C1169910gRO;
import X.C1213540hZl;
import X.C211200kt;
import X.C21629519e6;
import X.C405220Fnx;
import X.C8398039t;
import X.C860990XjK;
import X.C861510XkA;
import X.C861520XkB;
import X.C861530XkC;
import X.C861540XkD;
import X.C861550XkE;
import X.C861680XkR;
import X.C863290Xn2;
import X.C865370XqO;
import X.C868170Xuu;
import X.C872240Y3n;
import X.C874000YAh;
import X.C876050YIe;
import X.InterfaceC1992507kW;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.experiment.SearchQuickFixVM;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoMobPresenter;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPlayMobSendForIOThreadExp;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.VSearchTagStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoMobPresenter extends SearchBasePresenter {
    public final Lazy A;
    public SearchVideoPlayer B;
    public final String C;
    public final String D;
    public final String E;
    public final AObjectS159S0100000_21 i = new AObjectS159S0100000_21(this, 87);
    public final AObjectS159S0100000_21 j = new AObjectS159S0100000_21(this, 93);
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 88);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 98);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8646m = new AObjectS159S0100000_21(this, 94);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 99);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 90);
    public final AObjectS159S0100000_21 p = new AObjectS159S0100000_21(this, 96);
    public final AObjectS159S0100000_21 q = new AObjectS159S0100000_21(this, 92);
    public final AObjectS159S0100000_21 r = new AObjectS159S0100000_21(this, 91);
    public final AObjectS159S0100000_21 s = new AObjectS159S0100000_21(this, 95);

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8647t = new AObjectS159S0100000_21(this, 89);
    public final VideoEventReporter u;
    public final AObjectS159S0100000_21 v;
    public final AObjectS159S0100000_21 w;
    public final AObjectS159S0100000_21 x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
    }

    public final C861510XkA e0() {
        return (C861510XkA) this.A.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        QLiveData<Unit> qLiveData;
        this.u.release();
        C861510XkA c861510XkAE0 = e0();
        if (c861510XkAE0 != null && (qLiveData = c861510XkAE0.b) != null) {
            qLiveData.postValue(Unit.INSTANCE);
        }
    }

    public final Map<String, String> d0() {
        SearchResultParam searchResultParamLJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Context context = getQContext().context();
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            searchResultParamLJ = searchCardParams.LJ();
        } else {
            searchResultParamLJ = null;
        }
        C1074280dx9.LIZ(linkedHashMap, context, searchResultParamLJ);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C868170Xuu> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        QLiveData<C860990XjK> qLiveData3;
        super.onUnBind();
        if (SearchQuickFixVM.LIZIZ) {
            C865370XqO c865370XqOU = U();
            if (c865370XqOU != null && (qLiveData3 = c865370XqOU.f2463m) != null) {
                qLiveData3.removeObserver(this.q);
            }
            C865370XqO c865370XqOU2 = U();
            if (c865370XqOU2 != null && (qLiveData2 = c865370XqOU2.e) != null) {
                qLiveData2.removeObserver(this.o);
            }
            C865370XqO c865370XqOU3 = U();
            if (c865370XqOU3 != null && (qLiveData = c865370XqOU3.f) != null) {
                qLiveData.removeObserver(this.l);
            }
        }
    }

    public SearchVideoMobPresenter() {
        VideoEventReporter videoEventReporter = new VideoEventReporter();
        videoEventReporter.LJIIL(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "general_search"), TuplesKt.to("bundle", "common_video")));
        this.u = videoEventReporter;
        this.v = new AObjectS159S0100000_21(this, 97);
        this.w = new AObjectS159S0100000_21(this, 100);
        this.x = new AObjectS159S0100000_21(this, 101);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 105));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 103));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 104));
        this.C = "";
        this.D = "";
        this.E = "";
    }

    public final void f0() {
        p pVar;
        final ItemMobParam itemMobParamLIZJ;
        final ShortAnswer shortAnswer;
        String eventType;
        String aid;
        String eventType2;
        VideoAbstract videoAbstract;
        SearchVideoPlayer searchVideoPlayer = this.B;
        String str = null;
        if (searchVideoPlayer != null && (pVar = searchVideoPlayer.LJIIIZ) != null && !pVar.LJ) {
            pVar.LJ = true;
            if (getAweme() == null) {
                return;
            }
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null) {
                itemMobParamLIZJ = searchCardParams.LIZJ();
            } else {
                itemMobParamLIZJ = null;
            }
            Aweme aweme = getAweme();
            Intrinsics.checkNotNull(aweme);
            if (aweme.isAd() && C861680XkR.LIZ() && itemMobParamLIZJ != null) {
                itemMobParamLIZJ.LJIJJLI(AFLambdaS378S0000000_20.get$arr$(66));
                itemMobParamLIZJ.LJIIJJI(AFLambdaS378S0000000_20.get$arr$(67));
            }
            Aweme aweme2 = getAweme();
            if (aweme2 != null && (videoAbstract = aweme2.videoAbstract) != null) {
                shortAnswer = videoAbstract.getShortAnswer();
            } else {
                shortAnswer = null;
            }
            SearchCardParams searchCardParams2 = this.h;
            String str2 = "";
            if (searchCardParams2 == null || (eventType = searchCardParams2.getEventType()) == null) {
                eventType = "";
            }
            final VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(itemMobParamLIZJ);
            ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
            Aweme aweme3 = getAweme();
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            videoPlayMobEvent.LJJJJIZL = iSearchAdDataServiceLJI.getAdExtraData(aid);
            SearchCardParams searchCardParams3 = this.h;
            if (searchCardParams3 != null && (eventType2 = searchCardParams3.getEventType()) != null) {
                str2 = eventType2;
            }
            videoPlayMobEvent.LIZJ = str2;
            SearchCardParams searchCardParams4 = this.h;
            if (searchCardParams4 != null) {
                str = searchCardParams4.U;
            }
            EventTrackingUtils.mergeBtmReportParams(videoPlayMobEvent, str, getView());
            videoPlayMobEvent.LIZLLL("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0(itemMobParamLIZJ)));
            videoPlayMobEvent.LJJJJZ(C0YR2.LJ(getAweme(), "video_play", eventType, videoPlayMobEvent.LLLII));
            Runnable runnable = new Runnable() { // from class: X.0Xje
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str3;
                    String str4;
                    String strInvoke;
                    int followStatus;
                    String answerText;
                    int i;
                    int i2;
                    int i3;
                    Integer numValueOf;
                    String str5;
                    HotListStruct hotListStruct;
                    HashMap<String, String> extra;
                    long jLIZLLL;
                    PlayProgressStruct playProgressStruct;
                    String string;
                    C0YWY c0ywy;
                    VSearchTagStruct vSearchTagStruct;
                    VideoAbstract videoAbstract2;
                    String contentText;
                    User author;
                    Function1<? super Aweme, String> function1;
                    INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                    VideoPlayMobEvent videoPlayMobEvent2 = videoPlayMobEvent;
                    String str6 = "";
                    videoPlayMobEvent2.LJJLIIIJJIZ = "";
                    videoPlayMobEvent2.LJJJJJ(this.getAweme());
                    ItemMobParam itemMobParam = itemMobParamLIZJ;
                    DcmInfo dcmInfo = null;
                    if (itemMobParam != null) {
                        str3 = itemMobParam.LJFF;
                    } else {
                        str3 = null;
                    }
                    videoPlayMobEvent2.LJJLIIIJLLLLLLLZ = str3;
                    videoPlayMobEvent2.LJIJJLI = "";
                    boolean zLIZ = iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(this.getAweme());
                    String str7 = ProfileManager.VERSION;
                    if (!zLIZ) {
                        str4 = "0";
                    } else {
                        str4 = ProfileManager.VERSION;
                    }
                    videoPlayMobEvent2.LJJJJLI = str4;
                    videoPlayMobEvent2.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(this.getAweme(), TokenCert.Companion.with("bpea-nearby_search_mix_video_vh_auto_video_play_get_mob_distance_from_cache"));
                    videoPlayMobEvent2.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
                    ItemMobParam itemMobParam2 = itemMobParamLIZJ;
                    if (itemMobParam2 != null && (function1 = itemMobParam2.LJJIFFI) != null) {
                        strInvoke = function1.invoke(this.getAweme());
                    } else {
                        strInvoke = null;
                    }
                    videoPlayMobEvent2.LJJIJIIJIL = strInvoke;
                    videoPlayMobEvent2.LJJLJLI = "";
                    videoPlayMobEvent2.LJJLIIJ = 0;
                    Aweme aweme4 = this.getAweme();
                    if (aweme4 != null && (author = aweme4.getAuthor()) != null) {
                        followStatus = author.getFollowStatus();
                    } else {
                        followStatus = 0;
                    }
                    String strValueOf = String.valueOf(followStatus);
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    videoPlayMobEvent2.LJ("relation_tag", strValueOf, c8398039t);
                    videoPlayMobEvent2.LJ("mix_pic_type", C874000YAh.LIZJ(this.getAweme()), c8398039t);
                    videoPlayMobEvent2.LJ("is_aladdin", "0", c8398039t);
                    videoPlayMobEvent2.LJ("has_abstract", C863290Xn2.LIZ(this.getAweme()), c8398039t);
                    ShortAnswer shortAnswer2 = shortAnswer;
                    if (shortAnswer2 != null) {
                        answerText = shortAnswer2.getAnswerText();
                    } else {
                        answerText = null;
                    }
                    if (answerText != null && answerText.length() != 0) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    videoPlayMobEvent2.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
                    ShortAnswer shortAnswer3 = shortAnswer;
                    if (shortAnswer3 != null && (contentText = shortAnswer3.getContentText()) != null && contentText.length() != 0) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    videoPlayMobEvent2.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                    if (shortAnswer == null) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    videoPlayMobEvent2.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                    Aweme aweme5 = this.getAweme();
                    if (aweme5 != null && (videoAbstract2 = aweme5.videoAbstract) != null) {
                        numValueOf = Integer.valueOf(videoAbstract2.getSectionsType());
                    } else {
                        numValueOf = null;
                    }
                    videoPlayMobEvent2.LJ("has_part", String.valueOf(numValueOf), c8398039t);
                    videoPlayMobEvent2.LJ("chapter_type", C874000YAh.LIZ(this.getAweme()), c8398039t);
                    videoPlayMobEvent2.LJ("has_summary", C874000YAh.LJII(this.getAweme()), c8398039t);
                    videoPlayMobEvent2.LJ("has_fullsummary", C874000YAh.LJFF(this.getAweme()), c8398039t);
                    Aweme aweme6 = this.getAweme();
                    if (aweme6 != null && aweme6.isAwemeFromXiGua()) {
                        str5 = "xigua_unauth";
                    } else {
                        str5 = "douyin";
                    }
                    videoPlayMobEvent2.LJ("video_source", str5, c8398039t);
                    Aweme aweme7 = this.getAweme();
                    if (aweme7 == null || (vSearchTagStruct = aweme7.vtagSearch) == null || !vSearchTagStruct.defaultVtagEnable) {
                        str7 = "0";
                    }
                    videoPlayMobEvent2.LJ("group_intent", str7, c8398039t);
                    SearchVideoMobPresenter searchVideoMobPresenter = this;
                    videoPlayMobEvent2.appendExtraParams(searchVideoMobPresenter.d0());
                    Aweme aweme8 = searchVideoMobPresenter.getAweme();
                    Intrinsics.checkNotNull(aweme8);
                    if (aweme8.isAd() && C861680XkR.LIZ()) {
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(searchVideoMobPresenter.getAweme());
                        Intrinsics.checkNotNull(videoPlayMobEvent2);
                        C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayMobEvent2, true);
                    }
                    if (ContinuePlayTimeMobExp.LIZ()) {
                        SearchVideoPlayer searchVideoPlayer2 = searchVideoMobPresenter.B;
                        if (searchVideoPlayer2 != null && (c0ywy = searchVideoPlayer2.LJI) != null) {
                            jLIZLLL = c0ywy.LIZLLL();
                            if (jLIZLLL >= 0) {
                            }
                        } else {
                            jLIZLLL = 0;
                        }
                        videoPlayMobEvent2.LIZLLL("start_moment", String.valueOf(jLIZLLL));
                        Aweme aweme9 = searchVideoMobPresenter.getAweme();
                        if (aweme9 != null && (playProgressStruct = aweme9.playProgress) != null && (string = Long.valueOf(playProgressStruct.playProgress).toString()) != null) {
                            str6 = string;
                        }
                        videoPlayMobEvent2.LIZLLL("server_progress_moment", str6);
                    }
                    Aweme aweme10 = searchVideoMobPresenter.getAweme();
                    if (aweme10 != null) {
                        dcmInfo = aweme10.getDcmInfo();
                    }
                    EventTrackingUtils.mergeSearchParamsFromDcm(videoPlayMobEvent2, dcmInfo, Boolean.TRUE);
                    Aweme aweme11 = searchVideoMobPresenter.getAweme();
                    if (aweme11 != null && (hotListStruct = aweme11.getHotListStruct()) != null && (extra = hotListStruct.getExtra()) != null) {
                        videoPlayMobEvent2.LIZLLL("hotspot_params", FormatExtensionKtKt.toJSONString(extra));
                    }
                    videoPlayMobEvent2.post();
                }
            };
            if (C211200kt.LIZ) {
                C1169910gRO.LIZIZ(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<C868170Xuu> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        QLiveData<C860990XjK> qLiveData3;
        QLiveData<Unit> qLiveData4;
        QLiveData<Unit> qLiveData5;
        QLiveData<Unit> qLiveData6;
        C865370XqO c865370XqOU;
        QLiveData<Unit> qLiveData7;
        QLiveData<C868170Xuu> qLiveData8;
        QLiveData<C860990XjK> qLiveData9;
        QLiveData<C860990XjK> qLiveData10;
        QLiveData<C860990XjK> qLiveData11;
        QLiveData<C861520XkB> qLiveData12;
        QLiveData<C860990XjK> qLiveData13;
        QLiveData<C861540XkD> qLiveData14;
        QLiveData<C861550XkE> qLiveData15;
        QLiveData<C861530XkC> qLiveData16;
        QLiveData<C860990XjK> qLiveData17;
        QLiveData<Integer> qLiveData18;
        super.X();
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData18 = c865370XqOU2.w) != null) {
            qLiveData18.observe(getQContext().lifecycleOwner(), this.s);
        }
        C865370XqO c865370XqOU3 = U();
        if (c865370XqOU3 != null && (qLiveData17 = c865370XqOU3.c) != null) {
            qLiveData17.observe(getQContext().lifecycleOwner(), this.f8646m);
        }
        C865370XqO c865370XqOU4 = U();
        if (c865370XqOU4 != null && (qLiveData16 = c865370XqOU4.j) != null) {
            qLiveData16.observe(getQContext().lifecycleOwner(), this.i);
        }
        C865370XqO c865370XqOU5 = U();
        if (c865370XqOU5 != null && (qLiveData15 = c865370XqOU5.l) != null) {
            qLiveData15.observe(getQContext().lifecycleOwner(), this.j);
        }
        C865370XqO c865370XqOU6 = U();
        if (c865370XqOU6 != null && (qLiveData14 = c865370XqOU6.n) != null) {
            qLiveData14.observe(getQContext().lifecycleOwner(), this.k);
        }
        C865370XqO c865370XqOU7 = U();
        if (c865370XqOU7 != null && (qLiveData13 = c865370XqOU7.d) != null) {
            qLiveData13.observe(getQContext().lifecycleOwner(), this.n);
        }
        C865370XqO c865370XqOU8 = U();
        if (c865370XqOU8 != null && (qLiveData12 = c865370XqOU8.o) != null) {
            qLiveData12.observe(getQContext().lifecycleOwner(), this.p);
        }
        C865370XqO c865370XqOU9 = U();
        if (c865370XqOU9 != null && (qLiveData11 = c865370XqOU9.k) != null) {
            qLiveData11.observe(getQContext().lifecycleOwner(), this.r);
        }
        if (SearchQuickFixVM.LIZIZ) {
            C865370XqO c865370XqOU10 = U();
            if (c865370XqOU10 != null && (qLiveData10 = c865370XqOU10.f2463m) != null) {
                qLiveData10.observeForever(this.q);
            }
            C865370XqO c865370XqOU11 = U();
            if (c865370XqOU11 != null && (qLiveData9 = c865370XqOU11.e) != null) {
                qLiveData9.observeForever(this.o);
            }
            C865370XqO c865370XqOU12 = U();
            if (c865370XqOU12 != null && (qLiveData8 = c865370XqOU12.f) != null) {
                qLiveData8.observeForever(this.l);
            }
        } else {
            C865370XqO c865370XqOU13 = U();
            if (c865370XqOU13 != null && (qLiveData3 = c865370XqOU13.f2463m) != null) {
                qLiveData3.observe(getQContext().lifecycleOwner(), this.q);
            }
            C865370XqO c865370XqOU14 = U();
            if (c865370XqOU14 != null && (qLiveData2 = c865370XqOU14.e) != null) {
                qLiveData2.observe(getQContext().lifecycleOwner(), this.o);
            }
            C865370XqO c865370XqOU15 = U();
            if (c865370XqOU15 != null && (qLiveData = c865370XqOU15.f) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), this.l);
            }
        }
        if (SearchColumnDynamicAddViewExp.LIZ() && (c865370XqOU = U()) != null && (qLiveData7 = c865370XqOU.q) != null) {
            qLiveData7.observe(getQContext().lifecycleOwner(), this.f8647t);
        }
        C861510XkA c861510XkAE0 = e0();
        if (c861510XkAE0 != null && (qLiveData6 = c861510XkAE0.b) != null) {
            qLiveData6.observe(getQContext().lifecycleOwner(), this.v);
        }
        C861510XkA c861510XkAE02 = e0();
        if (c861510XkAE02 != null && (qLiveData5 = c861510XkAE02.a) != null) {
            qLiveData5.observe(getQContext().lifecycleOwner(), this.w);
        }
        C861510XkA c861510XkAE03 = e0();
        if (c861510XkAE03 != null && (qLiveData4 = c861510XkAE03.c) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.x);
        }
    }

    public final void k0() {
        p pVar;
        final ItemMobParam itemMobParamLIZJ;
        final ShortAnswer shortAnswer;
        String eventType;
        String str;
        VideoAbstract videoAbstract;
        String aid;
        C405220Fnx.LIZLLL(getAweme());
        SearchVideoPlayer searchVideoPlayer = this.B;
        if (searchVideoPlayer != null && (pVar = searchVideoPlayer.LJIIIZ) != null) {
            pVar.LJ();
            if (pVar.LIZLLL != -1) {
                final long jCurrentTimeMillis = System.currentTimeMillis() - pVar.LIZLLL;
                pVar.LIZLLL = -1L;
                if (getAweme() != null && jCurrentTimeMillis >= 0) {
                    if (getQContext().getFragment() != null) {
                        Fragment fragment = getQContext().getFragment();
                        Intrinsics.checkNotNull(fragment);
                        if (fragment.getActivity() != null) {
                            Fragment fragment2 = getQContext().getFragment();
                            Intrinsics.checkNotNull(fragment2);
                            C1213540hZl c1213540hZl = (C1213540hZl) ViewModelProviders.of(fragment2).get(C1213540hZl.class);
                            if (c1213540hZl != null) {
                                Aweme aweme = getAweme();
                                if (aweme != null) {
                                    aid = aweme.getAid();
                                } else {
                                    aid = null;
                                }
                                c1213540hZl.bl1(jCurrentTimeMillis, aid);
                            }
                        }
                    }
                    SearchCardParams searchCardParams = this.h;
                    if (searchCardParams != null) {
                        itemMobParamLIZJ = searchCardParams.LIZJ();
                    } else {
                        itemMobParamLIZJ = null;
                    }
                    Aweme aweme2 = getAweme();
                    Intrinsics.checkNotNull(aweme2);
                    if (aweme2.isAd() && C861680XkR.LIZ() && itemMobParamLIZJ != null) {
                        itemMobParamLIZJ.LJIJJLI(AFLambdaS378S0000000_20.get$arr$(70));
                    }
                    Aweme aweme3 = getAweme();
                    if (aweme3 != null && (videoAbstract = aweme3.videoAbstract) != null) {
                        shortAnswer = videoAbstract.getShortAnswer();
                    } else {
                        shortAnswer = null;
                    }
                    SearchCardParams searchCardParams2 = this.h;
                    if (searchCardParams2 == null || (eventType = searchCardParams2.getEventType()) == null) {
                        eventType = "";
                    }
                    final VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(itemMobParamLIZJ);
                    videoPlayTimeMobEvent.LIZJ = eventType;
                    SearchCardParams searchCardParams3 = this.h;
                    if (searchCardParams3 != null) {
                        str = searchCardParams3.U;
                    } else {
                        str = null;
                    }
                    EventTrackingUtils.mergeBtmReportParams(videoPlayTimeMobEvent, str, getView());
                    videoPlayTimeMobEvent.LIZLLL("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0(null)));
                    videoPlayTimeMobEvent.LLIIJI(C0YR2.LJ(getAweme(), "play_time", eventType, videoPlayTimeMobEvent.LLJJIII));
                    Runnable runnable = new Runnable() { // from class: X.0Xjf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strInvoke;
                            String requestId;
                            String str2;
                            int followStatus;
                            String answerText;
                            int i;
                            int i2;
                            Integer numValueOf;
                            HotListStruct hotListStruct;
                            HashMap<String, String> extra;
                            SearchVideoPlayer searchVideoPlayer2;
                            C0YWY c0ywy;
                            VideoAbstract videoAbstract2;
                            String contentText;
                            User author;
                            Function1<? super Aweme, String> function1;
                            VideoPlayTimeMobEvent videoPlayTimeMobEvent2 = videoPlayTimeMobEvent;
                            SearchVideoMobPresenter searchVideoMobPresenter = this;
                            videoPlayTimeMobEvent2.LJJLIIJ = searchVideoMobPresenter.C;
                            videoPlayTimeMobEvent2.LJJJJL(searchVideoMobPresenter.getAweme());
                            videoPlayTimeMobEvent2.LJJJLIIL = jCurrentTimeMillis;
                            SearchVideoMobPresenter searchVideoMobPresenter2 = this;
                            videoPlayTimeMobEvent2.LJJLIIIJJI = searchVideoMobPresenter2.E;
                            videoPlayTimeMobEvent2.LJIJJLI = searchVideoMobPresenter2.D;
                            ItemMobParam itemMobParam = itemMobParamLIZJ;
                            DcmInfo dcmInfo = null;
                            if (itemMobParam != null && (function1 = itemMobParam.LJJIFFI) != null) {
                                strInvoke = function1.invoke(searchVideoMobPresenter2.getAweme());
                            } else {
                                strInvoke = null;
                            }
                            videoPlayTimeMobEvent2.LJJIJIIJIL = strInvoke;
                            this.getClass();
                            int i3 = 0;
                            videoPlayTimeMobEvent2.LJJL = 0;
                            Aweme aweme4 = this.getAweme();
                            if (aweme4 != null) {
                                requestId = aweme4.getRequestId();
                            } else {
                                requestId = null;
                            }
                            videoPlayTimeMobEvent2.LJJLIIIJ = requestId;
                            ItemMobParam itemMobParam2 = itemMobParamLIZJ;
                            if (itemMobParam2 != null) {
                                str2 = itemMobParam2.LJFF;
                            } else {
                                str2 = null;
                            }
                            videoPlayTimeMobEvent2.LJLL = str2;
                            Aweme aweme5 = this.getAweme();
                            if (aweme5 != null && (author = aweme5.getAuthor()) != null) {
                                followStatus = author.getFollowStatus();
                            } else {
                                followStatus = 0;
                            }
                            String strValueOf = String.valueOf(followStatus);
                            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                            videoPlayTimeMobEvent2.LJ("relation_tag", strValueOf, c8398039t);
                            videoPlayTimeMobEvent2.LJ("mix_pic_type", C874000YAh.LIZJ(this.getAweme()), c8398039t);
                            videoPlayTimeMobEvent2.LJ("is_aladdin", "0", c8398039t);
                            videoPlayTimeMobEvent2.LJ("postseek_duration", C405220Fnx.LIZ(this.getAweme()), c8398039t);
                            videoPlayTimeMobEvent2.LJ("has_abstract", C863290Xn2.LIZ(this.getAweme()), c8398039t);
                            ShortAnswer shortAnswer2 = shortAnswer;
                            if (shortAnswer2 != null) {
                                answerText = shortAnswer2.getAnswerText();
                            } else {
                                answerText = null;
                            }
                            if (answerText != null && answerText.length() != 0) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            videoPlayTimeMobEvent2.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
                            ShortAnswer shortAnswer3 = shortAnswer;
                            if (shortAnswer3 != null && (contentText = shortAnswer3.getContentText()) != null && contentText.length() != 0) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            videoPlayTimeMobEvent2.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                            if (shortAnswer != null) {
                                i3 = 1;
                            }
                            videoPlayTimeMobEvent2.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                            Aweme aweme6 = this.getAweme();
                            if (aweme6 != null && (videoAbstract2 = aweme6.videoAbstract) != null) {
                                numValueOf = Integer.valueOf(videoAbstract2.getSectionsType());
                            } else {
                                numValueOf = null;
                            }
                            videoPlayTimeMobEvent2.LJ("has_part", String.valueOf(numValueOf), c8398039t);
                            videoPlayTimeMobEvent2.LJ("chapter_type", C874000YAh.LIZ(this.getAweme()), c8398039t);
                            videoPlayTimeMobEvent2.LJ("has_summary", C874000YAh.LJII(this.getAweme()), c8398039t);
                            videoPlayTimeMobEvent2.LJ("has_fullsummary", C874000YAh.LJFF(this.getAweme()), c8398039t);
                            SearchVideoMobPresenter searchVideoMobPresenter3 = this;
                            videoPlayTimeMobEvent2.appendExtraParams(searchVideoMobPresenter3.d0());
                            Aweme aweme7 = searchVideoMobPresenter3.getAweme();
                            Intrinsics.checkNotNull(aweme7);
                            if (aweme7.isAd() && C861680XkR.LIZ()) {
                                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(searchVideoMobPresenter3.getAweme());
                                Intrinsics.checkNotNull(videoPlayTimeMobEvent2);
                                C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayTimeMobEvent2, true);
                            }
                            if (ContinuePlayTimeMobExp.LIZ() && (searchVideoPlayer2 = searchVideoMobPresenter3.B) != null && (c0ywy = searchVideoPlayer2.LJI) != null) {
                                long jLIZLLL = c0ywy.LIZLLL();
                                if (jLIZLLL > 0) {
                                    videoPlayTimeMobEvent2.LIZLLL("end_moment", String.valueOf(jLIZLLL));
                                }
                            }
                            Aweme aweme8 = searchVideoMobPresenter3.getAweme();
                            if (aweme8 != null) {
                                dcmInfo = aweme8.getDcmInfo();
                            }
                            EventTrackingUtils.mergeSearchParamsFromDcm(videoPlayTimeMobEvent2, dcmInfo, Boolean.FALSE);
                            Aweme aweme9 = searchVideoMobPresenter3.getAweme();
                            if (aweme9 != null && (hotListStruct = aweme9.getHotListStruct()) != null && (extra = hotListStruct.getExtra()) != null) {
                                videoPlayTimeMobEvent2.LIZLLL("hotspot_params", FormatExtensionKtKt.toJSONString(extra));
                            }
                            videoPlayTimeMobEvent2.post();
                        }
                    };
                    if (((Boolean) SearchPlayMobSendForIOThreadExp.LIZ.getValue()).booleanValue()) {
                        C1169910gRO.LIZIZ(runnable);
                    } else {
                        runnable.run();
                    }
                }
            }
        }
    }

    public final void i0() {
        ShortAnswer shortAnswer;
        ItemMobParam itemMobParamLIZJ;
        String aid;
        String eventType;
        String strInvoke;
        String str;
        String str2;
        String answerText;
        int i;
        int i2;
        int i3;
        Integer numValueOf;
        String eventType2;
        HotListStruct hotListStruct;
        HashMap<String, String> extra;
        Map<String, String> map;
        VideoAbstract videoAbstract;
        String contentText;
        ItemMobParam itemMobParamLIZJ2;
        ItemMobParam itemMobParamLIZJ3;
        Function1<? super Aweme, String> function1;
        VideoAbstract videoAbstract2;
        ItemMobParam itemMobParamLIZJ4;
        ItemMobParam itemMobParamLIZJ5;
        if (getAweme() != null && !C21629519e6.LJJJIL(getAweme())) {
            Aweme aweme = getAweme();
            Intrinsics.checkNotNull(aweme);
            if (aweme.isAd() && C861680XkR.LIZ()) {
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams != null && (itemMobParamLIZJ5 = searchCardParams.LIZJ()) != null) {
                    itemMobParamLIZJ5.LJIJJLI(AFLambdaS378S0000000_20.get$arr$(68));
                }
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null && (itemMobParamLIZJ4 = searchCardParams2.LIZJ()) != null) {
                    itemMobParamLIZJ4.LJIIJJI(AFLambdaS378S0000000_20.get$arr$(69));
                }
            }
            Aweme aweme2 = getAweme();
            DcmInfo dcmInfo = null;
            if (aweme2 != null && (videoAbstract2 = aweme2.videoAbstract) != null) {
                shortAnswer = videoAbstract2.getShortAnswer();
            } else {
                shortAnswer = null;
            }
            SearchCardParams searchCardParams3 = this.h;
            if (searchCardParams3 != null) {
                itemMobParamLIZJ = searchCardParams3.LIZJ();
            } else {
                itemMobParamLIZJ = null;
            }
            VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(itemMobParamLIZJ);
            ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
            Aweme aweme3 = getAweme();
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            videoPlayFinishMobEvent.LJJJJIZL = iSearchAdDataServiceLJI.getAdExtraData(aid);
            SearchCardParams searchCardParams4 = this.h;
            if (searchCardParams4 == null || (eventType = searchCardParams4.getEventType()) == null) {
                eventType = "";
            }
            videoPlayFinishMobEvent.LIZJ = eventType;
            videoPlayFinishMobEvent.LJJLIIIIJ = this.C;
            videoPlayFinishMobEvent.LJJJJJ(getAweme());
            videoPlayFinishMobEvent.LJJL = this.E;
            videoPlayFinishMobEvent.LJIJJLI = this.D;
            SearchCardParams searchCardParams5 = this.h;
            if (searchCardParams5 != null && (itemMobParamLIZJ3 = searchCardParams5.LIZJ()) != null && (function1 = itemMobParamLIZJ3.LJJIFFI) != null) {
                strInvoke = function1.invoke(getAweme());
            } else {
                strInvoke = null;
            }
            videoPlayFinishMobEvent.LJJIJIIJIL = strInvoke;
            videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
            SearchCardParams searchCardParams6 = this.h;
            if (searchCardParams6 != null && (itemMobParamLIZJ2 = searchCardParams6.LIZJ()) != null) {
                str = itemMobParamLIZJ2.LJFF;
            } else {
                str = null;
            }
            videoPlayFinishMobEvent.LJLJL = str;
            SearchCardParams searchCardParams7 = this.h;
            if (searchCardParams7 != null) {
                str2 = searchCardParams7.U;
            } else {
                str2 = null;
            }
            EventTrackingUtils.mergeBtmReportParams(videoPlayFinishMobEvent, str2, getView());
            String strLIZJ = C874000YAh.LIZJ(getAweme());
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            videoPlayFinishMobEvent.LJ("mix_pic_type", strLIZJ, c8398039t);
            videoPlayFinishMobEvent.LJ("is_aladdin", "0", c8398039t);
            videoPlayFinishMobEvent.LJ("has_abstract", C863290Xn2.LIZ(getAweme()), c8398039t);
            if (shortAnswer != null) {
                answerText = shortAnswer.getAnswerText();
            } else {
                answerText = null;
            }
            if (answerText != null && answerText.length() != 0) {
                i = 0;
            } else {
                i = 1;
            }
            videoPlayFinishMobEvent.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
            if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            videoPlayFinishMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
            if (shortAnswer == null) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            videoPlayFinishMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
            Aweme aweme4 = getAweme();
            if (aweme4 != null && (videoAbstract = aweme4.videoAbstract) != null) {
                numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
            } else {
                numValueOf = null;
            }
            videoPlayFinishMobEvent.LJ("has_part", String.valueOf(numValueOf), c8398039t);
            videoPlayFinishMobEvent.LJ("chapter_type", C874000YAh.LIZ(getAweme()), c8398039t);
            videoPlayFinishMobEvent.LJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0(null)), c8398039t);
            videoPlayFinishMobEvent.LJ("has_summary", C874000YAh.LJII(getAweme()), c8398039t);
            videoPlayFinishMobEvent.LJ("has_fullsummary", C874000YAh.LJFF(getAweme()), c8398039t);
            Aweme aweme5 = getAweme();
            SearchCardParams searchCardParams8 = this.h;
            if (searchCardParams8 != null) {
                eventType2 = searchCardParams8.getEventType();
            } else {
                eventType2 = null;
            }
            videoPlayFinishMobEvent.LJJJJZ(C0YR2.LIZLLL(aweme5, "video_play_finish", eventType2));
            videoPlayFinishMobEvent.appendExtraParams(d0());
            SearchCardParams searchCardParams9 = this.h;
            if (searchCardParams9 != null && searchCardParams9.k) {
                ItemMobParam itemMobParamLIZJ6 = searchCardParams9.LIZJ();
                if (itemMobParamLIZJ6 != null) {
                    map = itemMobParamLIZJ6.LJJIIJZLJL;
                } else {
                    map = null;
                }
                videoPlayFinishMobEvent.appendExtraParams(map);
            }
            Aweme aweme6 = getAweme();
            Intrinsics.checkNotNull(aweme6);
            if (aweme6.isAd() && C861680XkR.LIZ()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(getAweme());
                Intrinsics.checkNotNull(videoPlayFinishMobEvent);
                C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayFinishMobEvent, false);
            }
            Aweme aweme7 = getAweme();
            if (aweme7 != null) {
                dcmInfo = aweme7.getDcmInfo();
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(videoPlayFinishMobEvent, dcmInfo, Boolean.FALSE);
            Aweme aweme8 = getAweme();
            if (aweme8 != null && (hotListStruct = aweme8.getHotListStruct()) != null && (extra = hotListStruct.getExtra()) != null) {
                videoPlayFinishMobEvent.LIZLLL("hotspot_params", FormatExtensionKtKt.toJSONString(extra));
            }
            videoPlayFinishMobEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.B = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject c0(com.ss.android.ugc.aweme.search.mob.ItemMobParam r6) throws org.json.JSONException {
        /*
            r5 = this;
            r3 = 0
            if (r6 != 0) goto Lb
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r5.h
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r6 = r0.LIZJ()
        Lb:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            if (r6 == 0) goto L8a
            java.lang.String r1 = r6.LJIIL
        L14:
            java.lang.String r0 = "search_id"
            r2.put(r0, r1)
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r5.h
            r4 = 0
            if (r0 == 0) goto L88
            boolean r1 = r0.k
            r0 = 1
            if (r1 != r0) goto L88
        L23:
            java.lang.String r1 = "search_result_id"
            if (r0 == 0) goto L78
            if (r6 == 0) goto L76
            kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String> r0 = r6.LJIL
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.invoke(r3)
        L31:
            r2.put(r1, r0)
        L34:
            if (r6 == 0) goto L74
            java.lang.String r1 = r6.LJFF
        L38:
            java.lang.String r0 = "search_keyword"
            r2.put(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "general_search"
            r2.put(r1, r0)
            java.lang.String r0 = "is_fullscreen"
            r2.put(r0, r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            java.lang.String r1 = com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper.LIZLLL(r0)
            java.lang.String r0 = "token_type"
            r2.put(r0, r1)
        L60:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r5.getQContext()
            android.content.Context r1 = r0.context()
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r5.h
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.search.model.SearchResultParam r3 = r0.LJ()
        L70:
            X.C1074280dx9.LIZIZ(r2, r1, r3)
            return r2
        L74:
            r1 = r3
            goto L38
        L76:
            r0 = r3
            goto L31
        L78:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L86
            java.lang.String r0 = r0.getAid()
        L82:
            r2.put(r1, r0)
            goto L34
        L86:
            r0 = r3
            goto L82
        L88:
            r0 = 0
            goto L23
        L8a:
            r1 = r3
            goto L14
        L8c:
            r6 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoMobPresenter.c0(com.ss.android.ugc.aweme.search.mob.ItemMobParam):org.json.JSONObject");
    }
}
