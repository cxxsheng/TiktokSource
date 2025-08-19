package com.bytedance.android.shopping.anchorv3.dualstream;

import X.C0DS6;
import X.C0DX7;
import X.C0DXT;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C344790DWw;
import X.InterfaceC325100Ci1;
import Y.AFunctionS441S0100000_7;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamState;
import com.bytedance.android.shopping.anchorv3.dualstream.model.LoadSource;
import com.bytedance.android.shopping.anchorv3.dualstream.model.LoadState;
import com.bytedance.android.shopping.commentfeed.model.CommentListResponse;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class DualStreamVM extends JediViewModel<DualStreamState> implements InterfaceC325100Ci1 {
    public final /* synthetic */ C328270Cn8 a = new C328270Cn8();
    public String b = "";
    public final boolean c = C0DS6.LIZ();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(265));

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public final void Zk1() {
        withState(new ALambdaS515S0200000_42(this, (DualStreamVM) new ArrayList(), (List<PromotionProductCommentDTO>) 8));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new DualStreamState(new ArrayList(), true, 0L, false, false, LoadState.DEFAULT, null, null);
    }

    public DualStreamVM() {
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onItemLikedChanged(C344790DWw event) {
        Intrinsics.checkNotNullParameter(event, "event");
        bl1(event.LIZ, event.LIZJ, event.LIZIZ);
    }

    public final void Yk1(final LoadSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM$loadDualStreamData$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C0DX7> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (source == LoadSource.REFRESH) {
                    this.setState(AFLambdaS359S0000000_7.get$arr$(70));
                }
                if (source == LoadSource.FIRST_LOAD) {
                    this.setState(AFLambdaS359S0000000_7.get$arr$(71));
                }
                DualStreamVM dualStreamVM = this;
                dualStreamVM.withState(new ALambdaS480S0200000_7(source, dualStreamVM, 21));
                DualStreamVM dualStreamVM2 = this;
                dualStreamVM2.withState(new ALambdaS480S0200000_7(dualStreamVM2, (DualStreamVM) emitter, (ObservableEmitter<C0DX7>) 22));
            }
        }).flatMap(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(73), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<CommentListResponse>() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM$loadDualStreamData$3
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                C325090Ci0.LIZ(d, this);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.setState(AFLambdaS359S0000000_7.get$arr$(74));
            }

            @Override // io.reactivex.Observer
            public final void onNext(CommentListResponse commentListResponse) {
                CommentListResponse resp = commentListResponse;
                Intrinsics.checkNotNullParameter(resp, "resp");
                if (resp.getStatusCode() == 0) {
                    this.setState(new ALambdaS230S0300000_7(source, (LoadSource) new ArrayList(), (List<PromotionProductCommentDTO>) resp, (CommentListResponse) 2));
                } else {
                    this.setState(AFLambdaS359S0000000_7.get$arr$(75));
                }
            }
        });
    }

    public final void bl1(final long j, final long j2, final boolean z) {
        final ArrayList arrayList = new ArrayList();
        setState(new Function1<DualStreamState, DualStreamState>() { // from class: com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM$updateItemDiggInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ DualStreamState invoke(DualStreamState dualStreamState) {
                DualStreamState setState = dualStreamState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                arrayList.addAll(setState.getDualStreamVO());
                List<PromotionProductCommentDTO> list = arrayList;
                long j3 = j;
                Iterator<PromotionProductCommentDTO> it = list.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        Long id = it.next().getId();
                        if (id != null && id.longValue() == j3) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() >= 0) {
                    List<PromotionProductCommentDTO> list2 = arrayList;
                    long j4 = j2;
                    boolean z2 = z;
                    int iIntValue = numValueOf.intValue();
                    PromotionProductCommentDTO promotionProductCommentDTO = list2.get(iIntValue);
                    list2.set(iIntValue, promotionProductCommentDTO.copy(promotionProductCommentDTO.id, promotionProductCommentDTO.productId, promotionProductCommentDTO.orderId, promotionProductCommentDTO.parentId, promotionProductCommentDTO.content, promotionProductCommentDTO.highlights, promotionProductCommentDTO.origContent, promotionProductCommentDTO.shopReply, promotionProductCommentDTO.commentTime, promotionProductCommentDTO.sku, promotionProductCommentDTO.shopDescription, promotionProductCommentDTO.isSelected, promotionProductCommentDTO.userId, promotionProductCommentDTO.userType, promotionProductCommentDTO.userName, promotionProductCommentDTO.userAvatar, promotionProductCommentDTO.appId, Long.valueOf(j4), Boolean.valueOf(z2), promotionProductCommentDTO.consed, promotionProductCommentDTO.recommend, promotionProductCommentDTO.rank, promotionProductCommentDTO.rankShop, promotionProductCommentDTO.rankLogistic, promotionProductCommentDTO.rankProduct, promotionProductCommentDTO.rankType, promotionProductCommentDTO.appends, promotionProductCommentDTO.photos, promotionProductCommentDTO.videos, promotionProductCommentDTO.videosV2, promotionProductCommentDTO.posterUrl, promotionProductCommentDTO.productCard, promotionProductCommentDTO.tags, promotionProductCommentDTO.photoPoster, promotionProductCommentDTO.videoPoster, promotionProductCommentDTO.browseCount, promotionProductCommentDTO.rankTypeIcon, promotionProductCommentDTO.replyCount, promotionProductCommentDTO.showOrderInfo, promotionProductCommentDTO.isAnonymous, promotionProductCommentDTO.userPageSchema, promotionProductCommentDTO.lowQualityType, promotionProductCommentDTO.logMap, promotionProductCommentDTO.moreActions, promotionProductCommentDTO.isAuthor, promotionProductCommentDTO.replyData));
                }
                return setState.copy(arrayList, setState.hasMore, setState.cursor, setState.loadMore, setState.refresh, setState.loadState, setState.surveyV2, setState.newNpsInfo);
            }
        });
    }

    public static void al1(JSONObject params, PromotionProductCommentSurveyDTO surveyV2, final FragmentActivity context, final String successString) {
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(surveyV2, "surveyV2");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(successString, "successString");
        String surveyId = surveyV2.getSurveyId();
        if (surveyId == null) {
            surveyId = "";
        }
        int iOptInt = params.optInt("selectedOption", -1);
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("selectedSubOptions");
        if (jSONArrayOptJSONArray == null || (string = jSONArrayOptJSONArray.toString()) == null) {
            string = "";
        }
        String strOptString = params.optString("contentText", "");
        Intrinsics.checkNotNull(strOptString);
        C0DXT.LIZIZ(surveyId, 1, iOptInt, string, strOptString, "", "", "", "").subscribe(new Observer<Object>() { // from class: X.0BJC
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                ECToast.INSTANCE.showToast(context, successString, null);
            }
        });
    }
}
