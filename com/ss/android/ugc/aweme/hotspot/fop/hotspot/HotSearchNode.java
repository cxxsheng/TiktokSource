package com.ss.android.ugc.aweme.hotspot.fop.hotspot;

import X.AbstractC1320090kLc;
import X.AbstractC1320230kLq;
import X.C0G29;
import X.C1319960kLP;
import X.C1320040kLX;
import X.C1320140kLh;
import X.C1320360kM3;
import X.C1320410kM8;
import Y.AConsumerS115S0100000_28;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.api.HotSearchApi;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSearchNode;
import com.ss.android.ugc.aweme.hotspot.hotsearch.model.HotSearchStruct;
import com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel;
import com.ss.android.ugc.aweme.search.model.HotSearchDataSource;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS76S0201000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public final class HotSearchNode extends AbstractC1320230kLq {
    public final HotSpotParam LJIIL;
    public final boolean LJIILIIL;

    @Override // X.AbstractC1320090kLc
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1320090kLc
    public final boolean LJFF() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC1320090kLc
    public final String LIZLLL() {
        HotSpotParam hotSpotParam = this.LJIIL;
        if (hotSpotParam == null) {
            return "";
        }
        return C1320040kLX.LIZIZ(hotSpotParam.getKeyword(), hotSpotParam.getParentWord());
    }

    @Override // X.AbstractC1320090kLc
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final C1320360kM3 LIZ() {
        String keyword = this.LJIIL.getKeyword();
        String parentWord = this.LJIIL.getParentWord();
        HotSpotParam hotSpotParam = this.LJIIL;
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        HotSearchItem hotSearchItem = new HotSearchItem();
        hotSearchItem.setWord(hotSpotParam.getKeyword());
        hotSearchItem.channelInfo = C1319960kLP.LIZIZ(hotSpotParam);
        return new C1320360kM3(keyword, parentWord, hotSearchItem, 8);
    }

    @Override // X.AbstractC1320090kLc
    public final Disposable LJII(final int i) {
        String path;
        String path2;
        final List<HotSearchDataSource> dataSource = this.LJIIL.getDataSource();
        final int size = dataSource.size();
        final HotSearchAwemeListModel hotSearchListModel = this.LJIIL.getHotSearchListModel();
        if (hotSearchListModel == null) {
            hotSearchListModel = new HotSearchAwemeListModel();
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        Intrinsics.checkNotNull(dataSource);
        Iterator<T> it = dataSource.iterator();
        while (it.hasNext()) {
            intRef.element += ((HotSearchDataSource) it.next()).getTotalCount();
        }
        boolean z = true;
        if (i == 1) {
            Iterator<HotSearchDataSource> it2 = dataSource.iterator();
            final int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getKey(), this.LJIIL.getCardKey())) {
                    if (i2 >= 0) {
                        ArrayList arrayList = new ArrayList();
                        int i3 = i2;
                        do {
                            HotSearchDataSource hotSearchDataSource = dataSource.get(i3);
                            if ((hotSearchDataSource.getHasMore() || hotSearchListModel.getItemList(hotSearchDataSource.getKey()).isEmpty()) && (path2 = hotSearchDataSource.getPath()) != null && path2.length() != 0) {
                                HotSearchApi.LIZ.getClass();
                                Observable<HotSearchStruct> observableDoOnNext = C1320410kM8.LIZIZ.getHotSearchApi(hotSearchDataSource.getPath(), hotSearchDataSource.getParams()).doOnNext(new AConsumerS115S0100000_28((Function1) new ALambdaS76S0201000_26(i3, hotSearchListModel, hotSearchDataSource, 2), 49));
                                Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
                                arrayList.add(observableDoOnNext);
                            }
                            i3--;
                        } while (-1 < i3);
                        return Observable.merge(arrayList).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS384S0000000_26.get$arr$(48), 49), new AConsumerS115S0100000_28((Function1) AFLambdaS377S0000000_19.get$arr$(355), 49), new Action() { // from class: X.0kM7
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                                HotSearchNode hotSearchNode = this.a;
                                C1320140kLh c1320140kLh = hotSearchNode.LIZ;
                                int i4 = i2;
                                c1320140kLh.LIZIZ = i4 + 1;
                                boolean z2 = true;
                                if (i4 >= size - 1) {
                                    z2 = false;
                                }
                                c1320140kLh.LIZ = z2;
                                hotSearchNode.LIZLLL = intRef.element;
                                HotSearchAwemeListModel hotSearchAwemeListModel = hotSearchListModel;
                                List<HotSearchDataSource> list = dataSource;
                                Intrinsics.checkNotNull(list);
                                List<Aweme> initList = hotSearchAwemeListModel.getInitList(i4, list);
                                String keyword = this.a.LJIIL.getKeyword();
                                Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
                                List listLIZ = C0G29.LIZ(initList, keyword, this.a.LJIIL.getParentWord(), null);
                                HotSearchNode hotSearchNode2 = this.a;
                                Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function4 = hotSearchNode2.LJII;
                                if (function4 != null) {
                                    function4.invoke(hotSearchNode2, listLIZ, Integer.valueOf(i), null);
                                }
                            }
                        });
                    }
                } else {
                    i2++;
                }
            }
            Function1<? super AbstractC1320090kLc, Unit> function1 = this.LJIIIZ;
            if (function1 != null) {
                function1.invoke(this);
            }
            return null;
        }
        final int i4 = this.LIZ.LIZIZ;
        if (i4 >= 0 && i4 < dataSource.size()) {
            final HotSearchDataSource hotSearchDataSource2 = dataSource.get(i4);
            String key = hotSearchDataSource2.getKey();
            if (key == null || key.length() == 0 || (((path = hotSearchDataSource2.getPath()) == null || path.length() == 0) && hotSearchListModel.getItemList(hotSearchDataSource2.getKey()).isEmpty())) {
                Function1<? super AbstractC1320090kLc, Unit> function12 = this.LJIIIZ;
                if (function12 != null) {
                    function12.invoke(this);
                }
                return null;
            }
            if ((!hotSearchListModel.getItemList(hotSearchDataSource2.getKey()).isEmpty()) && !hotSearchDataSource2.getHasMore()) {
                C1320140kLh c1320140kLh = this.LIZ;
                c1320140kLh.LIZIZ = i4 + 1;
                if (i4 >= size - 1) {
                    z = false;
                }
                c1320140kLh.LIZ = z;
                this.LIZLLL = intRef.element;
                List<Aweme> itemList = hotSearchListModel.getItemList(hotSearchDataSource2.getKey());
                String keyword = this.LJIIL.getKeyword();
                Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
                List listLIZ = C0G29.LIZ(itemList, keyword, this.LJIIL.getParentWord(), null);
                Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function4 = this.LJII;
                if (function4 != null) {
                    function4.invoke(this, listLIZ, Integer.valueOf(i), null);
                }
                return null;
            }
            boolean zIsEmpty = hotSearchListModel.getItemList(hotSearchDataSource2.getKey()).isEmpty();
            String path3 = hotSearchDataSource2.getPath();
            if (zIsEmpty && Intrinsics.areEqual(path3, "/horizontal")) {
                int i5 = i4 + 1;
                if (i5 == dataSource.size()) {
                    this.LIZ.LIZ = false;
                    Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function42 = this.LJII;
                    if (function42 != null) {
                        function42.invoke(this, new ArrayList(), Integer.valueOf(i), null);
                    }
                    return null;
                }
                this.LIZ.LIZIZ = i5;
                return LJII(i);
            }
            HotSearchApi.LIZ.getClass();
            final HotSearchAwemeListModel hotSearchAwemeListModel = hotSearchListModel;
            return C1320410kM8.LIZIZ.getHotSearchApi(hotSearchDataSource2.getPath(), hotSearchDataSource2.getParams()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new Function1<HotSearchStruct, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSearchNode$tryToLoadData$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(HotSearchStruct hotSearchStruct) {
                    HotSearchStruct hotSearchStruct2 = hotSearchStruct;
                    HotSearchNode hotSearchNode = this.this$0;
                    C1320140kLh c1320140kLh2 = hotSearchNode.LIZ;
                    int i6 = i4;
                    c1320140kLh2.LIZIZ = i6 + 1;
                    boolean z2 = true;
                    if (i6 >= size - 1) {
                        z2 = false;
                    }
                    c1320140kLh2.LIZ = z2;
                    hotSearchNode.LIZLLL = intRef.element;
                    hotSearchAwemeListModel.setData(hotSearchDataSource2.getKey(), hotSearchStruct2.getAwemeList());
                    List<Aweme> itemList2 = hotSearchAwemeListModel.getItemList(hotSearchDataSource2.getKey());
                    String keyword2 = this.this$0.LJIIL.getKeyword();
                    Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
                    List listLIZ2 = C0G29.LIZ(itemList2, keyword2, this.this$0.LJIIL.getParentWord(), null);
                    HotSearchNode hotSearchNode2 = this.this$0;
                    Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function43 = hotSearchNode2.LJII;
                    if (function43 != null) {
                        function43.invoke(hotSearchNode2, listLIZ2, Integer.valueOf(i), null);
                    }
                    return Unit.INSTANCE;
                }
            }, 49), new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 1), 49));
        }
        Function1<? super AbstractC1320090kLc, Unit> function13 = this.LJIIIZ;
        if (function13 != null) {
            function13.invoke(this);
        }
        return null;
    }

    public HotSearchNode(FeedParam feedParam, HotSpotParam hotSpotParam, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        this.LJIIL = hotSpotParam;
        this.LJIILIIL = z;
    }
}
