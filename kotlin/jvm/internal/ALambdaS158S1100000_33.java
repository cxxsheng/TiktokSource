package kotlin.jvm.internal;

import X.C05DQ;
import X.C1677200tdb;
import X.C1678740tg5;
import X.C1678750tg6;
import X.C1696920u9P;
import X.C1699130uCy;
import X.C1700060uET;
import X.C1733170v5s;
import X.C1972707hK;
import X.C1B22;
import X.C1B47;
import X.C20073313Zg;
import X.C2379609Dz;
import X.C281310Ata;
import X.C281320Atb;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlaySharedPresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.component.FeedCommonBarPointEventUpComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.services.entertainment.IEntertainmentDebugUIService;
import com.ss.android.ugc.aweme.mix.model.MixInfo;
import com.ss.android.ugc.aweme.mix.model.MixList;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.compilation.PlayableCardCompilationPlayStatePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.compilation.CompilationDataStorage;
import com.ss.android.ugc.aweme.playlet.api.PlayletResponse;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent;
import com.ss.android.ugc.aweme.playlet.model.PlayletInfo;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.model.PopupType;
import com.ss.android.ugc.aweme.playlet.model.SeriesPopupStruct;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public class ALambdaS158S1100000_33 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(String str, PlayableCardCompilationPlayStatePresenter playableCardCompilationPlayStatePresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = playableCardCompilationPlayStatePresenter;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        C20073313Zg buildPlayRequest = (C20073313Zg) obj;
        Intrinsics.checkNotNullParameter(buildPlayRequest, "$this$buildPlayRequest");
        buildPlayRequest.LJ(aLambdaS158S1100000_33.s0);
        buildPlayRequest.LIZ.setInitialStartTimeMs(((MusicPlaySharedPresenter) aLambdaS158S1100000_33.l1).A);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        final BulletContainerView bulletContainerView = (BulletContainerView) obj;
        final C1677200tdb c1677200tdb = (C1677200tdb) aLambdaS158S1100000_33.l1;
        final String str = aLambdaS158S1100000_33.s0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tde
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1677200tdb c1677200tdb2 = c1677200tdb;
                BulletContainerView bulletContainerView2 = bulletContainerView;
                c1677200tdb2.y = bulletContainerView2;
                if (bulletContainerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1677200tdb2.getMUgBulletContainer());
                    c1677200tdb.getMUgBulletContainer().addView(c1677200tdb.y, 0);
                } else {
                    ALog.i(c1677200tdb2.x, "create lucky bullet view error");
                }
                c1677200tdb.LJIILLIIL(str);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(aLambdaS158S1100000_33.s0);
        String string = ((Activity) aLambdaS158S1100000_33.l1).getString(R.string.__res_0x7f11266f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C05DQ.LIZ(textView, string, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"), AFLambdaS391S0000000_33.get$arr$(245), null, 18);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        IEntertainmentDebugUIService iEntertainmentDebugUIService;
        String str;
        PlayletResponse playletResponse = (PlayletResponse) obj;
        Aweme adAweme = playletResponse.getAdAweme();
        if (adAweme != null) {
            ((PlayletFeedInsertAdComponent) aLambdaS158S1100000_33.l1).LJLLI(adAweme, aLambdaS158S1100000_33.s0);
        } else {
            PlayletFeedInsertAdComponent playletFeedInsertAdComponent = (PlayletFeedInsertAdComponent) aLambdaS158S1100000_33.l1;
            if (Intrinsics.areEqual(aLambdaS158S1100000_33.s0, "debug") && (iEntertainmentDebugUIService = (IEntertainmentDebugUIService) playletFeedInsertAdComponent.r.getValue()) != null) {
                iEntertainmentDebugUIService.updateMockInsertResult("广告数据为空");
            }
            Log.i("PlayletFeedInsertAdComponent", "requestAd() --> adAweme is null, return");
        }
        PlayletFeedInsertAdComponent playletFeedInsertAdComponent2 = (PlayletFeedInsertAdComponent) aLambdaS158S1100000_33.l1;
        if (playletResponse.getAdAweme() != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        MapsKt__MapsJVMKt.mapOf(TuplesKt.to("has_ad_model", str));
        playletFeedInsertAdComponent2.getClass();
        Disposable disposable = ((PlayletFeedInsertAdComponent) aLambdaS158S1100000_33.l1).y;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        boolean z;
        Object objFirstOrNull;
        Observable observableJust;
        PlayletList response = (PlayletList) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<Aweme> list = response.awemeList;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String imprId = null;
        if (z) {
            C1696920u9P c1696920u9P = (C1696920u9P) aLambdaS158S1100000_33.l1;
            String str = aLambdaS158S1100000_33.s0;
            String str2 = response.failReason;
            if (str2 == null) {
                str2 = "";
            }
            LogPbBean logPbBean = response.logPb;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            }
            c1696920u9P.getClass();
            C1696920u9P.LJFF(str, -1, str2, imprId);
        }
        List<Aweme> list2 = response.awemeList;
        if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null && (observableJust = Observable.just(objFirstOrNull)) != null) {
            return observableJust;
        }
        return Observable.empty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        ShareCompilationContent shareCompilationContent;
        MixStatusStruct mixStatusStruct;
        MixInfo response = (MixInfo) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        for (C1733170v5s c1733170v5s : (List) ((Ref.ObjectRef) aLambdaS158S1100000_33.l1).element) {
            BaseContent baseContent = c1733170v5s.LIZIZ;
            String str = null;
            if ((baseContent instanceof ShareCompilationContent) && (shareCompilationContent = (ShareCompilationContent) baseContent) != null) {
                if (response.mixInfo == null && response.statusCode == 0) {
                    MixStruct mixStruct = new MixStruct();
                    mixStruct.mixId = aLambdaS158S1100000_33.s0;
                    MixStatusStruct mixStatusStruct2 = new MixStatusStruct();
                    mixStatusStruct2.setStatus(4);
                    mixStruct.status = mixStatusStruct2;
                    MixStatisStruct mixStatisStruct = new MixStatisStruct();
                    mixStatisStruct.playVV = 0L;
                    mixStruct.statis = mixStatisStruct;
                    mixStruct.mixName = "null";
                    response.mixInfo = mixStruct;
                    arrayList.add(c1733170v5s);
                    ShareBaseMixContent.Companion.markMaxInfoValidate(c1733170v5s.LIZ, false);
                } else {
                    String compilationId = shareCompilationContent.getCompilationId();
                    MixStruct mixStruct2 = response.mixInfo;
                    if (mixStruct2 != null) {
                        str = mixStruct2.mixId;
                    }
                    if (Intrinsics.areEqual(compilationId, str)) {
                        arrayList.add(c1733170v5s);
                        MixStruct mixStruct3 = response.mixInfo;
                        if (mixStruct3 == null || (mixStatusStruct = mixStruct3.status) == null || mixStatusStruct.getStatus() != 2) {
                            ShareBaseMixContent.Companion.markMaxInfoValidate(c1733170v5s.LIZ, false);
                        }
                    }
                }
            }
        }
        return new Pair(response, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        SharePlayletContent sharePlayletContent;
        SeriesStatusStruct seriesStatusStruct;
        PlayletInfo response = (PlayletInfo) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        for (C1733170v5s c1733170v5s : (List) ((Ref.ObjectRef) aLambdaS158S1100000_33.l1).element) {
            BaseContent baseContent = c1733170v5s.LIZIZ;
            String str = null;
            if ((baseContent instanceof SharePlayletContent) && (sharePlayletContent = (SharePlayletContent) baseContent) != null) {
                if (response.seriesInfo == null && response.statusCode == 0) {
                    SeriesStructV2 seriesStructV2 = new SeriesStructV2();
                    seriesStructV2.seriesId = aLambdaS158S1100000_33.s0;
                    SeriesStatusStruct seriesStatusStruct2 = new SeriesStatusStruct();
                    seriesStatusStruct2.status = 4;
                    seriesStructV2.status = seriesStatusStruct2;
                    SeriesStatsStruct seriesStatsStruct = new SeriesStatsStruct();
                    seriesStatsStruct.playVv = 0L;
                    seriesStructV2.stats = seriesStatsStruct;
                    seriesStructV2.seriesName = "null";
                    response.seriesInfo = seriesStructV2;
                    arrayList.add(c1733170v5s);
                    ShareBaseMixContent.Companion.markMaxInfoValidate(c1733170v5s.LIZ, false);
                } else {
                    String seriesId = sharePlayletContent.getSeriesId();
                    SeriesStructV2 seriesStructV22 = response.seriesInfo;
                    if (seriesStructV22 != null) {
                        str = seriesStructV22.seriesId;
                    }
                    if (Intrinsics.areEqual(seriesId, str)) {
                        arrayList.add(c1733170v5s);
                        SeriesStructV2 seriesStructV23 = response.seriesInfo;
                        if (seriesStructV23 == null || (seriesStatusStruct = seriesStructV23.status) == null || seriesStatusStruct.status != 2) {
                            ShareBaseMixContent.Companion.markMaxInfoValidate(c1733170v5s.LIZ, false);
                        }
                    }
                }
            }
        }
        return new Pair(response, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        C1678750tg6 c1678750tg6LIZLLL;
        ILive live;
        PlayletTabPopupResponse playletTabPopupResponse = (PlayletTabPopupResponse) obj;
        Context context = ((C1B22) aLambdaS158S1100000_33.l1).getContext();
        if (context != null) {
            String fromChannel = aLambdaS158S1100000_33.s0;
            SeriesPopupStruct popupInfo = playletTabPopupResponse.getPopupInfo();
            Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
            if (popupInfo != null && popupInfo.getPopupType() == PopupType.FREE_WATCH.getValue() && (c1678750tg6LIZLLL = C1678740tg5.LIZLLL(popupInfo.getBizInfo())) != null) {
                ((ArrayList) C1678740tg5.LIZ).add(fromChannel);
                C1678740tg5.LJ(c1678750tg6LIZLLL);
                if (c1678750tg6LIZLLL.LIZJ()) {
                    long j = C1678740tg5.LIZJ().getLong("last_popup_time", 0L);
                    long j2 = C1678740tg5.LIZJ().getLong("last_toast_time", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean zLJI = DateUtils.LJI(j, jCurrentTimeMillis);
                    if (popupInfo.getCanPopup()) {
                        if (zLJI) {
                            C1678740tg5.LJFF(context, c1678750tg6LIZLLL.LIZIZ());
                            C1678740tg5.LIZJ().storeLong("last_toast_time", jCurrentTimeMillis);
                        } else {
                            String url = popupInfo.getUrl();
                            if (url != null && url.length() > 0) {
                                C281320Atb c281320AtbLIZ = C281310Ata.LIZ(url);
                                c281320AtbLIZ.LIZ("enter_from", "homepage_playlet_stream");
                                String string = c281320AtbLIZ.LIZLLL().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                try {
                                    Uri uri = Uri.parse(string);
                                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                                    if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && live.handleSchema(context, uri)) {
                                        C1678740tg5.LIZJ().storeLong("last_popup_time", System.currentTimeMillis());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uti.pla31", "oplypop", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    } else if (!zLJI && !DateUtils.LJI(j2, jCurrentTimeMillis)) {
                        C1678740tg5.LJFF(context, c1678750tg6LIZLLL.LIZIZ());
                        C1678740tg5.LIZJ().storeLong("last_toast_time", jCurrentTimeMillis);
                    }
                }
            }
        }
        ((C1B22) aLambdaS158S1100000_33.l1).U = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        String aid;
        MixStruct mixInfo;
        QLiveData<String> qLiveData;
        String value;
        RelatedVideoStruct relatedVideoStruct;
        RelatedVideoStruct relatedVideoStruct2;
        String aid2;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme currentItem = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).a.feedDataContext().getCurrentItem();
        String str = "";
        if (currentItem == null || (aid = currentItem.getAid()) == null) {
            aid = "";
        }
        it.appendParam("group_id", aid);
        Aweme currentAweme = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
        if (currentAweme != null && (relatedVideoStruct = currentAweme.relatedVideo) != null && relatedVideoStruct.type == 1) {
            Aweme currentAweme2 = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
            if (currentAweme2 != null && (aid2 = currentAweme2.getAid()) != null) {
                str = aid2;
            }
            it.appendParam("group_id", str);
            Aweme currentAweme3 = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
            if (currentAweme3 != null && (relatedVideoStruct2 = currentAweme3.relatedVideo) != null) {
                for (Map.Entry<String, String> entry : C2379609Dz.LIZ(relatedVideoStruct2).entrySet()) {
                    it.appendParam(entry.getKey(), entry.getValue());
                }
            }
        }
        C1700060uET c1700060uET = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).l;
        String strLJII = null;
        if (c1700060uET != null && (qLiveData = c1700060uET.b) != null && (value = qLiveData.getValue()) != null && value.length() != 0) {
            it.appendParam("bar_type", value);
        }
        Aweme currentAweme4 = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
        if (currentAweme4 != null && currentAweme4.toutiaoReadingBar != null && Intrinsics.areEqual(aLambdaS158S1100000_33.s0, "related_toutiao")) {
            Aweme currentAweme5 = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
            if (currentAweme5 != null) {
                FeedBottomArticleBarHelper.LIZ.getClass();
                strLJII = FeedBottomArticleBarHelper.LJII(currentAweme5);
            }
            it.appendParam("log_data", strLJII);
            Aweme currentAweme6 = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
            if (currentAweme6 != null) {
                FeedBottomArticleBarHelper.LIZ.getClass();
                it.appendParam("daoliang_route_type", FeedBottomArticleBarHelper.LJI(currentAweme6));
            }
        }
        if (Intrinsics.areEqual(aLambdaS158S1100000_33.s0, BottomBarName.RELATED_VIDEO.getNameValue())) {
            FeedBottomBarMobHelper feedBottomBarMobHelper = FeedBottomBarMobHelper.INSTANCE;
            Aweme currentAweme7 = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
            feedBottomBarMobHelper.getClass();
            it.appendParam("bar_source", FeedBottomBarMobHelper.LIZ(null, currentAweme7));
        }
        Aweme currentAweme8 = ((FeedCommonBarPointEventUpComponent) aLambdaS158S1100000_33.l1).getCurrentAweme();
        if (currentAweme8 != null && (mixInfo = currentAweme8.getMixInfo()) != null && C1699130uCy.LJIIL(mixInfo)) {
            it.appendParam("playlist_id", mixInfo.mixId);
            it.appendParam("game_content_collection_id", mixInfo.getGameContentCollectionId());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS158S1100000_33 aLambdaS158S1100000_33, Object obj) {
        boolean z;
        String imprId;
        Long lValueOf;
        Long lValueOf2;
        MixStruct mixInfo;
        MixStruct mixInfo2;
        MixStatisStruct mixStatisStruct;
        Long lValueOf3;
        MixStruct mixInfo3;
        MixStatisStruct mixStatisStruct2;
        MixStatisStruct mixStatisStruct3;
        MixStatisStruct mixStatisStruct4;
        MixStruct mixInfo4;
        MixStatisStruct mixStatisStruct5;
        MixStruct.MixExtra extraData;
        int i;
        MixStruct mixInfo5;
        MixStruct.MixExtra extraData2;
        MixList mixList = (MixList) obj;
        if (mixList != null && mixList.statusCode == 0) {
            Map map = (Map) CompilationDataStorage.LIZIZ.getValue();
            String str = aLambdaS158S1100000_33.s0;
            if (mixList.hasMore == 1) {
                z = true;
            } else {
                z = false;
            }
            map.put(str, Boolean.valueOf(z));
            List<Aweme> list = mixList.awemeList;
            if (list != null) {
                String str2 = aLambdaS158S1100000_33.s0;
                PlayableCardCompilationPlayStatePresenter playableCardCompilationPlayStatePresenter = (PlayableCardCompilationPlayStatePresenter) aLambdaS158S1100000_33.l1;
                Iterator<T> it = list.iterator();
                while (true) {
                    ChanFeedVideoStruct chanFeedVideoStruct = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Aweme aweme = (Aweme) it.next();
                    Intrinsics.checkNotNull(aweme);
                    playableCardCompilationPlayStatePresenter.getClass();
                    LogPbBean logPbBean = mixList.logPb;
                    if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                        imprId = "";
                    }
                    aweme.setRequestId(imprId);
                    C1972707hK.LIZ.LJII(mixList.logPb, aweme.getRequestId());
                    MixStruct mixInfo6 = aweme.getMixInfo();
                    if (mixInfo6 != null && (extraData = mixInfo6.getExtraData()) != null) {
                        Aweme awemeU = playableCardCompilationPlayStatePresenter.U();
                        if (awemeU != null && (mixInfo5 = awemeU.getMixInfo()) != null && (extraData2 = mixInfo5.getExtraData()) != null) {
                            i = extraData2.chanWholeView;
                        } else {
                            i = 0;
                        }
                        extraData.chanWholeView = i;
                    } else {
                        MixStruct mixInfo7 = aweme.getMixInfo();
                        if (mixInfo7 != null) {
                            MixStruct.MixExtra mixExtra = new MixStruct.MixExtra();
                            mixExtra.chanWholeView = 1;
                            mixInfo7.extra = GsonUtil.toJson(mixExtra);
                        }
                    }
                    Aweme awemeU2 = playableCardCompilationPlayStatePresenter.U();
                    if (awemeU2 != null && (mixInfo4 = awemeU2.getMixInfo()) != null && (mixStatisStruct5 = mixInfo4.statis) != null) {
                        lValueOf = Long.valueOf(mixStatisStruct5.playVV);
                    } else {
                        lValueOf = null;
                    }
                    MixStruct mixInfo8 = aweme.getMixInfo();
                    if (mixInfo8 != null && (mixStatisStruct4 = mixInfo8.statis) != null) {
                        lValueOf2 = Long.valueOf(mixStatisStruct4.playVV);
                    } else {
                        lValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(lValueOf, lValueOf2) && (((mixInfo = aweme.getMixInfo()) == null || (mixStatisStruct3 = mixInfo.statis) == null || mixStatisStruct3.playVV == 0) && (mixInfo2 = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo2.statis) != null)) {
                        Aweme awemeU3 = playableCardCompilationPlayStatePresenter.U();
                        if (awemeU3 != null && (mixInfo3 = awemeU3.getMixInfo()) != null && (mixStatisStruct2 = mixInfo3.statis) != null) {
                            lValueOf3 = Long.valueOf(mixStatisStruct2.playVV);
                        } else {
                            lValueOf3 = null;
                        }
                        Intrinsics.checkNotNull(lValueOf3);
                        mixStatisStruct.playVV = lValueOf3.longValue();
                    }
                    if (aweme.chanFeedVideo == null) {
                        Aweme awemeU4 = playableCardCompilationPlayStatePresenter.U();
                        if (awemeU4 != null) {
                            chanFeedVideoStruct = awemeU4.chanFeedVideo;
                        }
                        aweme.chanFeedVideo = chanFeedVideoStruct;
                    }
                }
                if (!CompilationDataStorage.LIZIZ(str2, list) && mixList.hasMore == 1) {
                    C1B47.LIZ(10, null, "");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(C1696920u9P c1696920u9P, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1696920u9P;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(C1677200tdb c1677200tdb, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1677200tdb;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS158S1100000_33(Ref.ObjectRef objectRef, Ref.ObjectRef<List<C1733170v5s>> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(PlayletFeedInsertAdComponent playletFeedInsertAdComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = playletFeedInsertAdComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(C1B22 c1b22, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1b22;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(FeedCommonBarPointEventUpComponent feedCommonBarPointEventUpComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedCommonBarPointEventUpComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(String str, MusicPlaySharedPresenter musicPlaySharedPresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = musicPlaySharedPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS158S1100000_33(String str, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = activity;
    }
}
