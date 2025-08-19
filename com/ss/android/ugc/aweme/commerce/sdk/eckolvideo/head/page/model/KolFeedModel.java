package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.model;

import X.AbstractC1023460cdB;
import X.C0G0D;
import X.C1046970dF6;
import X.C202606149h;
import X.C20630715hO;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.KolBottomPanelStyle;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoListRepository;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class KolFeedModel extends AbstractC1023460cdB<Aweme, FeedItemList> implements Cloneable {
    public final KolFeedVideoViewModel a;
    public Disposable b;

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // X.C0G80
    public final boolean needInterceptHandleData() {
        return false;
    }

    public final Object clone() {
        return super.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedItemList feedItemList;
        T t2 = this.mData;
        if (t2 == 0 || (feedItemList = (FeedItemList) t2) == null) {
            return null;
        }
        return feedItemList.getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList;
        T t2 = this.mData;
        if (t2 == 0 || (feedItemList = (FeedItemList) t2) == null || !feedItemList.isHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(true);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(true);
    }

    public KolFeedModel(Fragment host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.a = (KolFeedVideoViewModel) ViewModelProviders.of(host).get(KolFeedVideoViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> items) {
        FeedItemList feedItemList;
        Intrinsics.checkNotNullParameter(items, "items");
        T t2 = this.mData;
        if (t2 != 0 && (feedItemList = (FeedItemList) t2) != null) {
            feedItemList.setItems(items);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        List<Aweme> items;
        List<Aweme> items2;
        Aweme aweme;
        FeedItemList feedItemList;
        List<Aweme> items3;
        List<Aweme> items4;
        ?? r6 = (FeedItemList) obj;
        if (r6 != 0 && (items4 = r6.getItems()) != null && !items4.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (z) {
            T t2 = this.mData;
            if (t2 != 0 && this.mListQueryType != 2) {
                ((FeedItemList) t2).setHasMore(0);
                return;
            }
            return;
        }
        if (r6 == 0) {
            return;
        }
        if (r6.getItems() == null) {
            r6.setItems(new ArrayList());
        }
        int i = this.mListQueryType;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (this.mData == 0) {
                        this.mData = r6;
                    } else {
                        List<Aweme> items5 = r6.getItems();
                        if (items5 != null && (feedItemList = (FeedItemList) this.mData) != null && (items3 = feedItemList.getItems()) != null) {
                            items3.addAll(items5);
                        }
                        FeedItemList feedItemList2 = (FeedItemList) this.mData;
                        if (feedItemList2 != null) {
                            feedItemList2.setHasMore(r6.getHasMore());
                        }
                    }
                }
            } else {
                List<Aweme> items6 = r6.getItems();
                if (items6 != null) {
                    Collection<? extends Aweme> items7 = getItems();
                    if (items7 == null) {
                        items7 = new ArrayList<>();
                    }
                    items6.addAll(items7);
                }
                FeedItemList feedItemList3 = (FeedItemList) this.mData;
                if (feedItemList3 != null) {
                    feedItemList3.setItems(r6.getItems());
                }
            }
        } else {
            this.mData = r6;
        }
        FeedItemList feedItemList4 = (FeedItemList) this.mData;
        if (feedItemList4 != null) {
            items = feedItemList4.getItems();
        } else {
            items = null;
        }
        int size = C0G0D.LIZIZ(items).size();
        for (int i2 = 0; i2 < size; i2++) {
            FeedItemList feedItemList5 = (FeedItemList) this.mData;
            if (feedItemList5 != null && (items2 = feedItemList5.getItems()) != null && (aweme = items2.get(i2)) != null) {
                aweme.setAwemePosition(i2);
            }
        }
    }

    public final void LJIIJJI(boolean z) throws JSONException {
        Observable observableError;
        Observable observableLJJI;
        String str;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        KolFeedVideoViewModel kolFeedVideoViewModel = this.a;
        String str2 = kolFeedVideoViewModel.g;
        if (str2 != null && str2.length() != 0) {
            if (z) {
                kolFeedVideoViewModel.f = 0;
                kolFeedVideoViewModel.e = true;
            }
            if (!kolFeedVideoViewModel.e) {
                ECKolVideoListResponse eCKolVideoListResponse = new ECKolVideoListResponse();
                eCKolVideoListResponse.LJFF(new ArrayList());
                observableError = Observable.just(eCKolVideoListResponse);
                Intrinsics.checkNotNullExpressionValue(observableError, "just(...)");
            } else {
                if (kolFeedVideoViewModel.f == 0) {
                    ((LiveData) kolFeedVideoViewModel.c.getValue()).postValue(KolBottomPanelStyle.LOADING);
                } else {
                    ((LiveData) kolFeedVideoViewModel.b.getValue()).postValue(Boolean.TRUE);
                }
                JSONObject jSONObject = new JSONObject();
                if (kolFeedVideoViewModel.f == 0 && (str = kolFeedVideoViewModel.h) != null) {
                    jSONObject.put("force_item_id_list", str);
                }
                String str3 = kolFeedVideoViewModel.i;
                if (str3 != null) {
                    jSONObject.put("dedup_item_id_list", str3);
                }
                String str4 = kolFeedVideoViewModel.g;
                if (str4 == null) {
                    str4 = "";
                }
                int i = kolFeedVideoViewModel.f;
                C1046970dF6 c1046970dF6 = new C1046970dF6(str4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), i, 20, "goods_detail_head", 0);
                ECALogService eCALogService = ECALogService.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadDataObservable start, currentPage: ");
                sb.append(kolFeedVideoViewModel.f);
                eCALogService.logINFO("KolFeedVideoViewModel", StringBuilderCache.release(sb));
                ConcurrentHashMap<String, ECKolVideoListResponse> concurrentHashMap = C202606149h.LIZ;
                if (i == 0) {
                    ECKolVideoListResponse eCKolVideoListResponse2 = C202606149h.LIZ.get(str4);
                    if (eCKolVideoListResponse2 == null) {
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("KolRequestHelper");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("cacheOrRequest, page: ");
                        sb2.append(i);
                        sb2.append(", request, ");
                        sb2.append(str4);
                        eCLoggerTag.i(StringBuilderCache.release(sb2));
                        C20630715hO c20630715hO = new C20630715hO();
                        c20630715hO.LJ = false;
                        c20630715hO.LJFF = false;
                        c20630715hO.LJI();
                        C202606149h.LIZJ.getClass();
                        observableLJJI = KolVideoListRepository.LJJI(c1046970dF6);
                    } else {
                        C20630715hO c20630715hO2 = new C20630715hO();
                        c20630715hO2.LJ = true;
                        c20630715hO2.LJFF = false;
                        c20630715hO2.LJI();
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("KolRequestHelper");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cacheOrRequest, page: ");
                        sb3.append(i);
                        sb3.append(", cache, ");
                        sb3.append(str4);
                        eCLoggerTag2.i(StringBuilderCache.release(sb3));
                        observableLJJI = Observable.just(eCKolVideoListResponse2);
                        Intrinsics.checkNotNullExpressionValue(observableLJJI, "just(...)");
                    }
                } else {
                    ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("KolRequestHelper");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("cacheOrRequest, page: ");
                    sb4.append(i);
                    sb4.append(", request, ");
                    sb4.append(str4);
                    eCLoggerTag3.i(StringBuilderCache.release(sb4));
                    C202606149h.LIZJ.getClass();
                    observableLJJI = KolVideoListRepository.LJJI(c1046970dF6);
                }
                observableError = observableLJJI.map(new AFunctionS472S0100000_40(new ALambdaS924S0100000_40(kolFeedVideoViewModel, 41), 5)).doOnError(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(kolFeedVideoViewModel, 42), 14));
                Intrinsics.checkNotNullExpressionValue(observableError, "doOnError(...)");
            }
        } else {
            observableError = Observable.error(new Throwable("loadData error, productId is NULL!"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        this.b = observableError.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 39), 13), new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 40), 13));
    }
}
