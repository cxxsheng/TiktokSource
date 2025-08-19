package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail;

import X.C1027220cjF;
import X.C1EEK;
import X.C1EEM;
import X.C975720bOB;
import com.GlobalProxyLancet;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.async.DisposableScope;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedApi;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.api.VideoDoubleFeedRepository;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.AwemeWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.DislikeTypeStruct;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.Extra;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.PageStruct;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedResponse;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class DoubleFeedViewModel extends JediViewModel<DoubleFeedState> {
    public Disposable c;
    public VideoDoubleFeedParam d;
    public int e;
    public String f;
    public boolean o;
    public DoubleFeedAdapter p;
    public boolean q;
    public final /* synthetic */ DisposableScope a = new DisposableScope();
    public final VideoDoubleFeedRepository b = new VideoDoubleFeedRepository();
    public final int g = 10;
    public final List<Object> h = new ArrayList();
    public List<DislikeTypeStruct> i = new ArrayList();
    public boolean j = true;
    public boolean k = true;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public final List<Aweme> f9116m = new ArrayList();
    public boolean n = true;

    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.LIZ(disposable);
        return disposable;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new DoubleFeedState(false, true, false, false, new ArrayList());
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((CompositeDisposable) this.a.LIZ.getValue()).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>, java.lang.Boolean>> r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel.Yk1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Zk1(final boolean z, final boolean z2) {
        String awemeId;
        VideoDoubleFeedParam videoDoubleFeedParam = this.d;
        C1EEK c1eek = new C1EEK();
        c1eek.LJ = C1EEM.LIZ(videoDoubleFeedParam);
        String mCurMonitorId = null;
        if (videoDoubleFeedParam != null) {
            awemeId = videoDoubleFeedParam.getAwemeId();
        } else {
            awemeId = null;
        }
        c1eek.LJFF = awemeId;
        c1eek.LJI();
        if (this.j) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            VideoDoubleFeedParam videoDoubleFeedParam2 = this.d;
            if (videoDoubleFeedParam2 != null) {
                mCurMonitorId = videoDoubleFeedParam2.getMCurMonitorId();
            }
            iCommerceServiceLIZIZ.startOrStopMetricDurationMonitor(true, mCurMonitorId, "api_duration");
        }
        withState(new Function1<DoubleFeedState, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel$loadVideoDoubleFeedCards$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DoubleFeedState doubleFeedState) {
                String awemeId2;
                Observable<VideoDoubleFeedResponse> observableError;
                DoubleFeedState it = doubleFeedState;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getHasMore()) {
                    Disposable disposable = this.this$0.c;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.this$0.setState(AFLambdaS408S0000000_49.get$arr$(28));
                    DoubleFeedViewModel doubleFeedViewModel = this.this$0;
                    boolean z3 = z;
                    doubleFeedViewModel.k = z3;
                    int parentEntrance = 0;
                    String labelName = null;
                    if (z3) {
                        ((ArrayList) doubleFeedViewModel.h).clear();
                        DoubleFeedViewModel doubleFeedViewModel2 = this.this$0;
                        doubleFeedViewModel2.e = 0;
                        doubleFeedViewModel2.f = null;
                    }
                    DoubleFeedViewModel doubleFeedViewModel3 = this.this$0;
                    VideoDoubleFeedRepository videoDoubleFeedRepository = doubleFeedViewModel3.b;
                    VideoDoubleFeedParam videoDoubleFeedParam3 = doubleFeedViewModel3.d;
                    if (videoDoubleFeedParam3 != null) {
                        awemeId2 = videoDoubleFeedParam3.getAwemeId();
                    } else {
                        awemeId2 = null;
                    }
                    DoubleFeedViewModel doubleFeedViewModel4 = this.this$0;
                    String str = doubleFeedViewModel4.f;
                    int i = doubleFeedViewModel4.e;
                    int i2 = doubleFeedViewModel4.g;
                    VideoDoubleFeedParam videoDoubleFeedParam4 = doubleFeedViewModel4.d;
                    if (videoDoubleFeedParam4 != null) {
                        parentEntrance = videoDoubleFeedParam4.getParentEntrance();
                    }
                    VideoDoubleFeedParam videoDoubleFeedParam5 = this.this$0.d;
                    if (videoDoubleFeedParam5 != null) {
                        labelName = videoDoubleFeedParam5.getLabelName();
                    }
                    videoDoubleFeedRepository.getClass();
                    VideoDoubleFeedApi.Companion companion = VideoDoubleFeedApi.LIZ;
                    String str2 = "";
                    if (awemeId2 == null) {
                        awemeId2 = "";
                    }
                    if (str == null) {
                        str = "";
                    }
                    if (labelName != null) {
                        str2 = labelName;
                    }
                    C975720bOB c975720bOB = new C975720bOB(awemeId2, str, i, i2, parentEntrance, str2);
                    companion.getClass();
                    VideoDoubleFeedApi videoDoubleFeedApi = VideoDoubleFeedApi.Companion.LIZIZ;
                    if (videoDoubleFeedApi == null || (observableError = videoDoubleFeedApi.fetchVideoDoubleFeedData(c975720bOB.LIZ, c975720bOB.LIZIZ, c975720bOB.LIZJ, c975720bOB.LIZLLL, c975720bOB.LJ, c975720bOB.LJFF)) == null) {
                        observableError = Observable.error(new Exception("SimilarProductAPI.INSTANCE is null"));
                        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    }
                    Observable<VideoDoubleFeedResponse> observableObserveOn = observableError.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                    final DoubleFeedViewModel doubleFeedViewModel5 = this.this$0;
                    final boolean z4 = z2;
                    final boolean z5 = z;
                    observableObserveOn.subscribe(new Observer<VideoDoubleFeedResponse>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel$loadVideoDoubleFeedCards$1.2
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            doubleFeedViewModel5.c = null;
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            DoubleFeedViewModel disposableScope = doubleFeedViewModel5;
                            Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
                            disposableScope.add(d);
                            doubleFeedViewModel5.c = d;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            String mCurMonitorId2;
                            Intrinsics.checkNotNullParameter(e, "e");
                            C1EEM.LJIIIIZZ(doubleFeedViewModel5.d, null, null, e.getMessage());
                            if (doubleFeedViewModel5.j) {
                                ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
                                VideoDoubleFeedParam videoDoubleFeedParam6 = doubleFeedViewModel5.d;
                                if (videoDoubleFeedParam6 != null) {
                                    mCurMonitorId2 = videoDoubleFeedParam6.getMCurMonitorId();
                                } else {
                                    mCurMonitorId2 = null;
                                }
                                iCommerceServiceLIZIZ2.startOrStopMetricDurationMonitor(false, mCurMonitorId2, "api_duration");
                                C1EEM.LIZJ(doubleFeedViewModel5.d, null, null, e.getMessage());
                            }
                            if (z5) {
                                doubleFeedViewModel5.setState(AFLambdaS408S0000000_49.get$arr$(29));
                            } else {
                                doubleFeedViewModel5.setState(AFLambdaS408S0000000_49.get$arr$(30));
                            }
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(VideoDoubleFeedResponse videoDoubleFeedResponse) throws JSONException {
                            String requestId;
                            int iIntValue;
                            String requestId2;
                            Integer cardType;
                            Aweme aweme;
                            String string;
                            Integer cursor;
                            String mCurMonitorId2;
                            VideoDoubleFeedResponse resp = videoDoubleFeedResponse;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            String requestId3 = null;
                            if (resp.getStatusCode() == 0) {
                                boolean more = false;
                                if (resp.getDoubleFeedCardList() != null && (!r0.isEmpty())) {
                                    DoubleFeedViewModel doubleFeedViewModel6 = doubleFeedViewModel5;
                                    if (doubleFeedViewModel6.j) {
                                        List<DislikeTypeStruct> dislikeTypeList = resp.getDislikeTypeList();
                                        if (dislikeTypeList == null) {
                                            dislikeTypeList = new ArrayList<>();
                                        }
                                        doubleFeedViewModel6.i = dislikeTypeList;
                                        ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
                                        VideoDoubleFeedParam videoDoubleFeedParam6 = doubleFeedViewModel5.d;
                                        if (videoDoubleFeedParam6 != null) {
                                            mCurMonitorId2 = videoDoubleFeedParam6.getMCurMonitorId();
                                        } else {
                                            mCurMonitorId2 = null;
                                        }
                                        iCommerceServiceLIZIZ2.startOrStopMetricDurationMonitor(false, mCurMonitorId2, "api_duration");
                                        doubleFeedViewModel5.j = false;
                                    }
                                    DoubleFeedViewModel doubleFeedViewModel7 = doubleFeedViewModel5;
                                    PageStruct page = resp.getPage();
                                    if (page != null && (cursor = page.getCursor()) != null) {
                                        iIntValue = cursor.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    doubleFeedViewModel7.e = iIntValue;
                                    doubleFeedViewModel5.f = resp.getPenetrateData();
                                    List<CommonCard> doubleFeedCardList = resp.getDoubleFeedCardList();
                                    DoubleFeedViewModel doubleFeedViewModel8 = doubleFeedViewModel5;
                                    for (CommonCard commonCard : doubleFeedCardList) {
                                        Extra extra = resp.getExtra();
                                        if (extra != null) {
                                            requestId2 = extra.getRequestId();
                                        } else {
                                            requestId2 = null;
                                        }
                                        commonCard.setRequestId(requestId2);
                                        ((ArrayList) doubleFeedViewModel8.h).add(commonCard);
                                        Integer cardType2 = commonCard.getCardType();
                                        if ((cardType2 != null && cardType2.intValue() == 3) || ((cardType = commonCard.getCardType()) != null && cardType.intValue() == 4)) {
                                            AwemeWrapper videoCardInfo = commonCard.getVideoCardInfo();
                                            if (videoCardInfo != null && (aweme = videoCardInfo.getAweme()) != null) {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("request_id", commonCard.getRequestId());
                                                Integer categoryId = commonCard.getCategoryId();
                                                if (categoryId != null) {
                                                    string = categoryId.toString();
                                                } else {
                                                    string = null;
                                                }
                                                jSONObject.put("vertical_category_new", string);
                                                aweme.setCommerceTracker(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                                String requestId4 = commonCard.getRequestId();
                                                if (requestId4 == null) {
                                                    requestId4 = "";
                                                }
                                                aweme.setRequestId(requestId4);
                                                ((ArrayList) doubleFeedViewModel8.f9116m).add(aweme);
                                            }
                                        }
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.addAll(doubleFeedViewModel5.h);
                                    DoubleFeedViewModel doubleFeedViewModel9 = doubleFeedViewModel5;
                                    PageStruct page2 = resp.getPage();
                                    if (page2 != null) {
                                        more = page2.getMore();
                                    }
                                    doubleFeedViewModel9.n = more;
                                    if (z4) {
                                        DoubleFeedAdapter doubleFeedAdapter = doubleFeedViewModel5.p;
                                        if (doubleFeedAdapter != null) {
                                            DiffableAdapter.DefaultImpls.submitList(doubleFeedAdapter, arrayList);
                                        }
                                    } else {
                                        doubleFeedViewModel5.setState(new ALambdaS933S0100000_49(arrayList, (List<SingleSong>) 150));
                                    }
                                    DoubleFeedViewModel doubleFeedViewModel10 = doubleFeedViewModel5;
                                    doubleFeedViewModel10.setState(new ALambdaS933S0100000_49(doubleFeedViewModel10, 151));
                                    return;
                                }
                            }
                            VideoDoubleFeedParam videoDoubleFeedParam7 = doubleFeedViewModel5.d;
                            Extra extra2 = resp.getExtra();
                            if (extra2 != null) {
                                requestId = extra2.getRequestId();
                            } else {
                                requestId = null;
                            }
                            C1EEM.LJIIIIZZ(videoDoubleFeedParam7, requestId, Integer.valueOf(resp.getStatusCode()), resp.getStatusMsg());
                            DoubleFeedViewModel doubleFeedViewModel11 = doubleFeedViewModel5;
                            if (doubleFeedViewModel11.j) {
                                VideoDoubleFeedParam videoDoubleFeedParam8 = doubleFeedViewModel11.d;
                                Extra extra3 = resp.getExtra();
                                if (extra3 != null) {
                                    requestId3 = extra3.getRequestId();
                                }
                                C1EEM.LIZJ(videoDoubleFeedParam8, requestId3, Integer.valueOf(resp.getStatusCode()), resp.getStatusMsg());
                            }
                            if (z5) {
                                doubleFeedViewModel5.setState(AFLambdaS408S0000000_49.get$arr$(31));
                            } else {
                                doubleFeedViewModel5.setState(AFLambdaS408S0000000_49.get$arr$(32));
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }
}
