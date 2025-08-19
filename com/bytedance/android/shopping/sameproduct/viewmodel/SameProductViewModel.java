package com.bytedance.android.shopping.sameproduct.viewmodel;

import X.C08EJ;
import X.C0DBM;
import X.C0DC7;
import X.C338300D7x;
import X.C340230DFi;
import android.text.TextUtils;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.android.shopping.feed.repository.api.InnerGuessULikeApi;
import com.bytedance.android.shopping.sameproduct.model.SameProductPageParams;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS89S1200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SameProductViewModel extends JediViewModel<SameProductState> implements IDisposableScope {
    public SameProductPageParams b;
    public InnerFlowPageStyleDTO c;
    public PromotionProductStruct d;
    public int g;
    public Disposable h;
    public SkuRestoreState j;
    public String k;
    public boolean l;
    public boolean o;
    public boolean p;
    public final /* synthetic */ DisposableScope a = new DisposableScope();
    public List<? extends Object> e = CollectionsKt__CollectionsKt.emptyList();
    public int f = 1;
    public final C0DBM i = new C0DBM();

    /* renamed from: m, reason: collision with root package name */
    public boolean f7216m = true;
    public final HashSet<String> n = new HashSet<>();

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.a.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    public final void Zk1() {
        final String mainProductId;
        SameProductPageParams sameProductPageParams = this.b;
        if (sameProductPageParams == null || (mainProductId = sameProductPageParams.getMainProductId()) == null) {
            mainProductId = "";
        }
        if (TextUtils.isEmpty(mainProductId)) {
            return;
        }
        withState(new Function1<SameProductState, Unit>() { // from class: com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel$loadSameProductList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SameProductState sameProductState) {
                List<String> arrayList;
                String metaParam;
                String authorId;
                String shopId;
                String videoId;
                Integer sameProductScene;
                Observable<InflowGuessFeedResponse> observableSubscribeOn;
                Observable<InflowGuessFeedResponse> observableObserveOn;
                AnchorV3PromotionRequestParam mainCardRequestParam;
                AnchorV3PromotionRequestParam mainCardRequestParam2;
                SameProductState it = sameProductState;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!it.isProductListLoading() && it.getHasMoreSameProduct()) {
                    Disposable disposable = this.this$0.h;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.this$0.setState(AFLambdaS359S0000000_7.get$arr$(266));
                    InnerGuessULikeApi.LIZ.getClass();
                    InnerGuessULikeApi innerGuessULikeApi = C340230DFi.LIZIZ;
                    if (innerGuessULikeApi != null) {
                        String str = mainProductId;
                        SameProductViewModel sameProductViewModel = this.this$0;
                        int i = sameProductViewModel.f;
                        int i2 = sameProductViewModel.g;
                        String strLIZ = C08EJ.LIZ();
                        SameProductViewModel sameProductViewModel2 = this.this$0;
                        SameProductPageParams sameProductPageParams2 = sameProductViewModel2.b;
                        StringBuilder sb = new StringBuilder();
                        ArrayList<String> arrayList2 = sameProductViewModel2.i.LIZIZ;
                        if (sameProductPageParams2 == null || (arrayList = sameProductPageParams2.getFilterProductIds()) == null) {
                            arrayList = new ArrayList<>();
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.addAll(arrayList);
                        arrayList3.addAll(arrayList2);
                        int i3 = 0;
                        if (arrayList2.size() + arrayList.size() > 100) {
                            arrayList3.removeAll(arrayList3.subList(0, (arrayList2.size() + arrayList.size()) - 100));
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            sb.append((String) next);
                            if (i3 < arrayList3.size() - 1) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            i3 = i4;
                        }
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SameProductPageParams sameProductPageParams3 = this.this$0.b;
                        if (sameProductPageParams3 != null && (mainCardRequestParam2 = sameProductPageParams3.getMainCardRequestParam()) != null) {
                            metaParam = mainCardRequestParam2.getMetaParam();
                        } else {
                            metaParam = null;
                        }
                        SameProductPageParams sameProductPageParams4 = this.this$0.b;
                        if (sameProductPageParams4 != null) {
                            authorId = sameProductPageParams4.getAuthorId();
                        } else {
                            authorId = null;
                        }
                        SameProductPageParams sameProductPageParams5 = this.this$0.b;
                        if (sameProductPageParams5 != null) {
                            shopId = sameProductPageParams5.getShopId();
                        } else {
                            shopId = null;
                        }
                        SameProductPageParams sameProductPageParams6 = this.this$0.b;
                        if (sameProductPageParams6 != null) {
                            videoId = sameProductPageParams6.getVideoId();
                        } else {
                            videoId = null;
                        }
                        String strLIZ2 = C0DC7.LIZ();
                        SameProductPageParams sameProductPageParams7 = this.this$0.b;
                        if (sameProductPageParams7 != null && (mainCardRequestParam = sameProductPageParams7.getMainCardRequestParam()) != null) {
                            sameProductScene = mainCardRequestParam.getSameProductScene();
                        } else {
                            sameProductScene = null;
                        }
                        Observable<InflowGuessFeedResponse> observableFetchRecommendData = innerGuessULikeApi.fetchRecommendData(str, 6, i, "product_flow_page", i2, strLIZ, string, "from_internal_feed", 7, metaParam, authorId, null, shopId, videoId, strLIZ2, null, null, sameProductScene, null, null, null, null, null, false, false, null);
                        if (observableFetchRecommendData != null && (observableSubscribeOn = observableFetchRecommendData.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                            final SameProductViewModel sameProductViewModel3 = this.this$0;
                            observableObserveOn.subscribe(new Observer<InflowGuessFeedResponse>() { // from class: com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel$loadSameProductList$1.2
                                @Override // io.reactivex.Observer
                                public final void onComplete() {
                                    sameProductViewModel3.h = null;
                                }

                                @Override // io.reactivex.Observer
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                    DisposableScopeKt.addTo(d, sameProductViewModel3);
                                    sameProductViewModel3.h = d;
                                }

                                @Override // io.reactivex.Observer
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    SameProductViewModel sameProductViewModel4 = sameProductViewModel3;
                                    if (sameProductViewModel4.f7216m) {
                                        sameProductViewModel4.l = true;
                                        sameProductViewModel4.f7216m = false;
                                    }
                                    sameProductViewModel4.setState(AFLambdaS359S0000000_7.get$arr$(267));
                                    sameProductViewModel3.p = true;
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                }

                                @Override // io.reactivex.Observer
                                public final void onNext(InflowGuessFeedResponse inflowGuessFeedResponse) {
                                    Integer numLIZ;
                                    InflowGuessFeedResponse resp = inflowGuessFeedResponse;
                                    Intrinsics.checkNotNullParameter(resp, "resp");
                                    SameProductViewModel sameProductViewModel4 = sameProductViewModel3;
                                    sameProductViewModel4.setState(new ALambdaS480S0200000_7(resp, sameProductViewModel4, 154));
                                    SameProductViewModel sameProductViewModel5 = sameProductViewModel3;
                                    int iIntValue = 0;
                                    sameProductViewModel5.p = false;
                                    if (sameProductViewModel5.f7216m) {
                                        sameProductViewModel5.l = true;
                                        sameProductViewModel5.f7216m = false;
                                    }
                                    C338300D7x page = resp.getPage();
                                    if (page != null && (numLIZ = page.LIZ()) != null) {
                                        iIntValue = numLIZ.intValue();
                                    }
                                    sameProductViewModel5.g = iIntValue;
                                    sameProductViewModel3.i.LIZIZ(resp.getFeedItemAnchors());
                                    sameProductViewModel3.f++;
                                }
                            });
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new SameProductState(CollectionsKt__CollectionsKt.emptyList(), new ArrayList(), false, false, true, false, false, false);
    }

    public final void Yk1() {
        String mainPromotionId;
        SameProductPageParams sameProductPageParams;
        AnchorV3PromotionRequestParam mainCardRequestParam;
        SameProductPageParams sameProductPageParams2 = this.b;
        if (sameProductPageParams2 != null) {
            mainPromotionId = sameProductPageParams2.getMainPromotionId();
        } else {
            mainPromotionId = null;
        }
        if (!TextUtils.isEmpty(mainPromotionId) && (sameProductPageParams = this.b) != null && (mainCardRequestParam = sameProductPageParams.getMainCardRequestParam()) != null) {
            withState(new ALambdaS89S1200000_7(this, mainCardRequestParam, mainPromotionId, 8));
        }
    }
}
