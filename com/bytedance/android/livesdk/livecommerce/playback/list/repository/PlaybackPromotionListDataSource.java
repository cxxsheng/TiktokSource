package com.bytedance.android.livesdk.livecommerce.playback.list.repository;

import X.AbstractC620810OGm;
import X.C0OGK;
import X.C0OGL;
import X.C0OGQ;
import X.C0OGU;
import X.C0OGW;
import X.C0OYD;
import X.C19884812kN;
import X.C1AJB;
import X.C620530OFk;
import X.C620800OGl;
import X.C621190OHy;
import X.C624970OWm;
import X.InterfaceC620690OGa;
import Y.AConsumerS101S0100000_14;
import androidx.paging.PageKeyedDataSource;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PlaybackPromotionListDataSource extends PageKeyedDataSource<Integer, C0OGW> {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final C0OGK LJFF;
    public final InterfaceC620690OGa LJI;
    public final PlaybackPromotionListRequest LJII;
    public final C0OGQ LJIIIIZZ;
    public Pair<? extends C620800OGl<Integer>, ? extends AbstractC620810OGm<Integer, C0OGW>> LJIIIZ;
    public int LJIIJ;

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILL(C1AJB callback, C620800OGl params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadState[] $VALUES;
        public static final LoadState EMPTY;
        public static final LoadState END;
        public static final LoadState ERROR;
        public static final LoadState LOADING;
        public static final LoadState SUCCESS;

        public static EnumEntries<LoadState> getEntries() {
            return $ENTRIES;
        }

        public static LoadState[] values() {
            return (LoadState[]) $VALUES.clone();
        }

        static {
            LoadState loadState = new LoadState("SUCCESS", 0);
            SUCCESS = loadState;
            LoadState loadState2 = new LoadState("LOADING", 1);
            LOADING = loadState2;
            LoadState loadState3 = new LoadState("ERROR", 2);
            ERROR = loadState3;
            LoadState loadState4 = new LoadState("END", 3);
            END = loadState4;
            LoadState loadState5 = new LoadState("EMPTY", 4);
            EMPTY = loadState5;
            LoadState[] loadStateArr = {loadState, loadState2, loadState3, loadState4, loadState5};
            $VALUES = loadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
        }

        public static LoadState valueOf(String str) {
            return (LoadState) Enum.valueOf(LoadState.class, str);
        }

        public LoadState(String str, int i) {
        }
    }

    public final FilterNullArrayList<C19884812kN> LJIJ(PlaybackPromotionListRequest playbackPromotionListRequest) {
        String fragmentId;
        LogExtraData logExtraData;
        C620530OFk c620530OFk = this.LJFF.d.LJ;
        if (c620530OFk == null || (logExtraData = c620530OFk.LIZLLL) == null || (fragmentId = logExtraData.getFragmentId()) == null) {
            fragmentId = "";
        }
        playbackPromotionListRequest.setFragmentId(fragmentId);
        FilterNullArrayList<C19884812kN> filterNullArrayList = new FilterNullArrayList<>();
        if (C624970OWm.LJFF()) {
            filterNullArrayList.add(new C19884812kN("author_id", "0"));
            filterNullArrayList.add(new C19884812kN("author_open_id", playbackPromotionListRequest.getAuthorId()));
        } else {
            filterNullArrayList.add(new C19884812kN("author_id", playbackPromotionListRequest.getAuthorId()));
        }
        filterNullArrayList.add(new C19884812kN("entrance_info", playbackPromotionListRequest.getEntranceInfo()));
        filterNullArrayList.add(new C19884812kN("fragment_id", playbackPromotionListRequest.getFragmentId()));
        filterNullArrayList.add(new C19884812kN("room_id", playbackPromotionListRequest.getRoomId()));
        filterNullArrayList.add(new C19884812kN("source_page", playbackPromotionListRequest.getSourcePage()));
        filterNullArrayList.add(new C19884812kN("offset", String.valueOf(playbackPromotionListRequest.getOffset())));
        filterNullArrayList.add(new C19884812kN("limit", String.valueOf(playbackPromotionListRequest.getLimit())));
        return filterNullArrayList;
    }

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILJJIL(AbstractC620810OGm callback, C620800OGl params) {
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJII.getOffset() == -1) {
            this.LJFF.al1(false, LoadState.END);
            return;
        }
        this.LJFF.al1(false, LoadState.LOADING);
        FilterNullArrayList<C19884812kN> filterNullArrayListLJIJ = LJIJ(this.LJII);
        InterfaceC620690OGa interfaceC620690OGa = this.LJI;
        if (interfaceC620690OGa != null) {
            String URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST = C0OYD.LJJJJL;
            Intrinsics.checkNotNullExpressionValue(URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST, "URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST");
            Observable observableLIZIZ = interfaceC620690OGa.LIZIZ(filterNullArrayListLJIJ, null, C0OGL.class, URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST);
            if (observableLIZIZ != null && (observableSubscribeOn = observableLIZIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(this, (PlaybackPromotionListDataSource) params, (C620800OGl<Integer>) callback, (AbstractC620810OGm<Integer, C0OGW>) 15), 22), new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(this, (PlaybackPromotionListDataSource) params, (C620800OGl<Integer>) callback, (AbstractC620810OGm<Integer, C0OGW>) 16), 22))) != null) {
                C0OGU.LIZ(disposableSubscribe, this.LJIIIIZZ);
            }
        }
    }

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILLIIL(C621190OHy<Integer> params, PageKeyedDataSource.LoadInitialCallback<Integer, C0OGW> callback) {
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF.al1(true, LoadState.LOADING);
        FilterNullArrayList<C19884812kN> filterNullArrayListLJIJ = LJIJ(this.LJII);
        InterfaceC620690OGa interfaceC620690OGa = this.LJI;
        if (interfaceC620690OGa != null) {
            String URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST = C0OYD.LJJJJL;
            Intrinsics.checkNotNullExpressionValue(URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST, "URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST");
            Observable observableLIZIZ = interfaceC620690OGa.LIZIZ(filterNullArrayListLJIJ, null, C0OGL.class, URL_API_PROMOTION_COMMENTARY_PROMOTION_LIST);
            if (observableLIZIZ != null && (observableSubscribeOn = observableLIZIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, (PlaybackPromotionListDataSource) callback, (PageKeyedDataSource.LoadInitialCallback<Integer, C0OGW>) 26), 22), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 96), 22))) != null) {
                C0OGU.LIZ(disposableSubscribe, this.LJIIIIZZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJIJI(long r20, java.util.List r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource.LJIJI(long, java.util.List):java.util.List");
    }

    public PlaybackPromotionListDataSource(C0OGK vm, InterfaceC620690OGa interfaceC620690OGa, PlaybackPromotionListRequest requestParams, C0OGQ disposableScope) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LJFF = vm;
        this.LJI = interfaceC620690OGa;
        this.LJII = requestParams;
        this.LJIIIIZZ = disposableScope;
    }
}
