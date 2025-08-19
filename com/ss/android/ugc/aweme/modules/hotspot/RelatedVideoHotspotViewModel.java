package com.ss.android.ugc.aweme.modules.hotspot;

import X.C0M4N;
import X.C2208041BNf;
import X.C2208071BNi;
import X.InterfaceC2208141BNp;
import X.InterfaceC23453090u;
import X.InterfaceC23656098p;
import X.InterfaceC934040aIx;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.modules.hotspot.card.RelatedVideoHotspotNormalCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import com.ss.ugc.aweme.RelatedVideoHotspotInfo;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS91S0201000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public final class RelatedVideoHotspotViewModel extends QViewModel implements C0M4N, InterfaceC2208141BNp {
    public static final /* synthetic */ int f = 0;
    public Job d;
    public final MutableLiveData<C2208041BNf> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Integer> c = new MutableLiveData<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(491));

    @Override // X.InterfaceC2208141BNp
    public final Observable<Aweme> next() {
        if (hasNext()) {
            Observable<Aweme> observable = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.modules.hotspot.RelatedVideoHotspotViewModel.next.1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Aweme> emitter) {
                    List<C2Model> list;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    C2208041BNf value = RelatedVideoHotspotViewModel.this.a.getValue();
                    if (value != null && (list = value.LIZJ) != null) {
                        int iLIZ = C2208071BNi.LIZ(list);
                        if (iLIZ == list.size() - 1) {
                            RelatedVideoHotspotViewModel relatedVideoHotspotViewModel = RelatedVideoHotspotViewModel.this;
                            ALambdaS91S0201000_46 aLambdaS91S0201000_46 = new ALambdaS91S0201000_46(relatedVideoHotspotViewModel, (RelatedVideoHotspotViewModel) emitter, (SingleEmitter<Aweme>) iLIZ, 7);
                            ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(RelatedVideoHotspotViewModel.this, 661);
                            relatedVideoHotspotViewModel.getClass();
                            relatedVideoHotspotViewModel.d = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(relatedVideoHotspotViewModel), null, null, new RelatedVideoHotspotViewModel$request$1(QueryType.LOAD_MORE, relatedVideoHotspotViewModel, null, aLambdaS930S0100000_46, aLambdaS91S0201000_46, null), 3, null);
                            return;
                        }
                        RelatedVideoHotspotViewModel.this.Zk1(iLIZ, emitter);
                    }
                }
            }).toObservable();
            Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
            return observable;
        }
        Observable<Aweme> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // X.InterfaceC2208141BNp
    public final boolean hasNext() {
        String str;
        boolean z;
        List<C2Model> list;
        RelatedVideoHotspotInfo relatedVideoHotspotInfo;
        C2208041BNf value = this.a.getValue();
        List<C2Model> list2 = null;
        if (value != null && (relatedVideoHotspotInfo = value.LIZIZ) != null) {
            str = relatedVideoHotspotInfo.timeLine;
        } else {
            str = null;
        }
        if (str != null) {
            return false;
        }
        C2208041BNf value2 = this.a.getValue();
        if (value2 != null) {
            list2 = value2.LIZJ;
        }
        int iLIZ = C2208071BNi.LIZ(list2);
        C2208041BNf value3 = this.a.getValue();
        if (value3 != null) {
            z = value3.LIZ;
        } else {
            z = false;
        }
        C2208041BNf value4 = this.a.getValue();
        if (value4 != null && (list = value4.LIZJ) != null && iLIZ == list.size() - 1 && !z) {
            return false;
        }
        return true;
    }

    @Override // X.C0M4N
    public final void wM(InterfaceC23656098p action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C2208041BNf value = this.a.getValue();
        if (value != null) {
            List list = (List) this.e.getValue();
            List<C2Model> list2 = value.LIZJ;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                list2 = (List) ((InterfaceC934040aIx) it.next()).LIZIZ(this, list2, action);
            }
            this.a.setValue(C2208041BNf.LIZ(value, list2, 11));
        }
    }

    @Override // X.C0M4N
    public final void Ej0(InterfaceC23453090u event, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public static int al1(Class cls, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getClass(), cls)) {
                i++;
            }
        }
        return i;
    }

    public final void Zk1(int i, SingleEmitter singleEmitter) {
        RelatedVideoHotspotNormalCardModel relatedVideoHotspotNormalCardModel;
        Aweme aweme;
        List<C2Model> list;
        C2208041BNf value = this.a.getValue();
        C2Model c2Model = null;
        if (value != null && (list = value.LIZJ) != null) {
            int i2 = i + 1;
            if (i2 >= 0 && i2 < list.size()) {
                c2Model = list.get(i2);
            }
            c2Model = c2Model;
        }
        if ((c2Model instanceof RelatedVideoHotspotNormalCardModel) && (relatedVideoHotspotNormalCardModel = (RelatedVideoHotspotNormalCardModel) c2Model) != null && (aweme = relatedVideoHotspotNormalCardModel.e) != null) {
            singleEmitter.onSuccess(aweme);
        }
    }

    public static RelatedVideoHotspotNormalCardModel Yk1(RelatedVideoHotspotViewModel relatedVideoHotspotViewModel, Aweme aweme, FeedItemList feedItemList, boolean z, int i) {
        UrlModel cover;
        RelatedFeedExtraStruct relatedFeedExtraStruct;
        boolean z2 = z;
        RelatedVideoHotspotInfo relatedVideoHotspotInfo = null;
        if ((i & 2) != 0) {
            feedItemList = null;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        RelationDynamicLabel relationLabel = aweme.getRelationLabel();
        Video video = aweme.getVideo();
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        String desc = aweme.getDesc();
        if (feedItemList != null && (relatedFeedExtraStruct = feedItemList.relatedFeedExtra) != null) {
            relatedVideoHotspotInfo = relatedFeedExtraStruct.hotspot;
        }
        return new RelatedVideoHotspotNormalCardModel(relationLabel, cover, desc, z2, aweme, relatedVideoHotspotInfo);
    }
}
