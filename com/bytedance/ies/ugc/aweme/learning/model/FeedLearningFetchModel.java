package com.bytedance.ies.ugc.aweme.learning.model;

import X.C0Z3G;
import X.C1758560vkp;
import X.C1972707hK;
import X.C1AHU;
import X.C2181121AHr;
import X.C2181131AHs;
import X.C2181151AHu;
import X.C414000G5b;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.os.Message;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedLearningFetchModel extends C0Z3G<Aweme, FeedLearningResponse> {
    public CompositeDisposable a;
    public final boolean b = true;
    public final C2181121AHr c = new C2181121AHr();
    public final AtomicBoolean d = new AtomicBoolean(false);

    /* loaded from: classes33.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class RequestReturnType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ RequestReturnType[] $VALUES;
            public static final RequestReturnType REQUEST_FAIL;
            public static final RequestReturnType REQUEST_SUCCESS;
            public final int type;

            public static EnumEntries<RequestReturnType> getEntries() {
                return $ENTRIES;
            }

            public final int getType() {
                return this.type;
            }

            public static RequestReturnType[] values() {
                return (RequestReturnType[]) $VALUES.clone();
            }

            static {
                RequestReturnType requestReturnType = new RequestReturnType("REQUEST_SUCCESS", 0, 0);
                REQUEST_SUCCESS = requestReturnType;
                RequestReturnType requestReturnType2 = new RequestReturnType("REQUEST_FAIL", 1, 1);
                REQUEST_FAIL = requestReturnType2;
                RequestReturnType[] requestReturnTypeArr = {requestReturnType, requestReturnType2};
                $VALUES = requestReturnTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(requestReturnTypeArr);
            }

            public static RequestReturnType valueOf(String str) {
                return (RequestReturnType) Enum.valueOf(RequestReturnType.class, str);
            }

            public RequestReturnType(String str, int i, int i2) {
                this.type = i2;
            }
        }
    }

    @Override // X.C0Z3G
    public final boolean LJIILIIL() {
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedLearningResponse feedLearningResponse = (FeedLearningResponse) this.mData;
        if (feedLearningResponse != null) {
            return feedLearningResponse.LJJLIIIJLJLI();
        }
        return null;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 3) {
            return true;
        }
        return false;
    }

    @Deprecated(message = "chunk全量了")
    public final Observable<FeedItemList> LJIJJ(C1AHU c1ahu) {
        return C2181131AHs.LIZ(c1ahu).map(new AFunctionS470S0100000_38(new ALambdaS518S0200000_46(this, c1ahu, 6), 3));
    }

    public final void LJJ(C1AHU c1ahu) {
        C2181151AHu.LIZIZ(c1ahu, Companion.RequestReturnType.REQUEST_FAIL.getType());
        LJJII(c1ahu.LIZ);
        Exception exc = new Exception();
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = exc;
        handleMsg(messageObtain);
    }

    public final void LJJII(PullType pullType) {
        int i;
        if (pullType.getType() == PullType.REFRESH.getType()) {
            i = 1;
        } else {
            i = 4;
        }
        this.mListQueryType = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Object obj) {
        String aid;
        FeedLearningResponse feedLearningResponse;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && (aid = aweme.getAid()) != null && (feedLearningResponse = (FeedLearningResponse) this.mData) != null) {
            return feedLearningResponse.LJJLIIIJLLLLLLLZ(aid);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<C414000G5b> listLJJLJ;
        FeedLearningResponse feedLearningResponse;
        List<C414000G5b> listLJJLJ2;
        ?? r3 = (FeedLearningResponse) obj;
        if (this.mListQueryType == 1) {
            this.mData = r3;
        } else {
            if (r3 == 0 || (listLJJLJ = r3.LJJLJ()) == null || (feedLearningResponse = (FeedLearningResponse) this.mData) == null || (listLJJLJ2 = feedLearningResponse.LJJLJ()) == null) {
                return;
            }
            listLJJLJ2.addAll(listLJJLJ);
        }
    }

    public final void LJIIZILJ(C1AHU c1ahu) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            LJJ(c1ahu);
            return;
        }
        C1758560vkp.LIZ("fetchList", "Called");
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable == null) {
            compositeDisposable = new CompositeDisposable();
        }
        this.a = compositeDisposable;
        Disposable disposableSubscribe = C2181131AHs.LIZ(c1ahu).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS518S0200000_46(this, c1ahu, 5), 15), new AConsumerS125S0100000_38((Function1) new ALambdaS508S0200000_35(this, c1ahu, 18), 15));
        CompositeDisposable compositeDisposable2 = this.a;
        Intrinsics.checkNotNull(compositeDisposable2);
        compositeDisposable2.add(disposableSubscribe);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        FlowType flowType;
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof FlowType) && (flowType = (FlowType) obj) != null) {
            FlowType flowType2 = FlowType.INTERNAL;
            Object obj2 = params[2];
            if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                boolean zBooleanValue = bool.booleanValue();
                PullType pullType = PullType.LOAD_MORE;
                LJJII(pullType);
                if (zBooleanValue && this.b) {
                    z = true;
                } else {
                    z = false;
                }
                LJIIZILJ(new C1AHU(pullType, flowType, 0, "", z, null, 0, null, false, null, 996));
            }
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        FlowType flowType;
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof FlowType) && (flowType = (FlowType) obj) != null) {
            FlowType flowType2 = FlowType.INTERNAL;
            Object obj2 = params[2];
            if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                boolean zBooleanValue = bool.booleanValue();
                LJJII(PullType.REFRESH);
                if (zBooleanValue && this.b) {
                    z = true;
                } else {
                    z = false;
                }
                LJIIZILJ(new C1AHU(null, flowType, 0, "", z, null, 0, null, false, null, 997));
            }
        }
    }

    public static FeedItemList LJIL(C1AHU c1ahu, FeedLearningResponse feedLearningResponse) {
        int type;
        List<Aweme> listLJJLIIIJLJLI = feedLearningResponse.LJJLIIIJLJLI();
        if (((ArrayList) listLJJLIIIJLJLI).isEmpty()) {
            type = Companion.RequestReturnType.REQUEST_FAIL.getType();
        } else {
            type = Companion.RequestReturnType.REQUEST_SUCCESS.getType();
        }
        C2181151AHu.LIZIZ(c1ahu, type);
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setItems(listLJJLIIIJLJLI);
        feedItemList.setLogPb(feedLearningResponse.getLogPB());
        feedItemList.setHasMore(1);
        LJJI(feedLearningResponse.getLogPB(), feedLearningResponse);
        return feedItemList;
    }

    public static void LJJI(LogPbBean logPbBean, FeedLearningResponse feedLearningResponse) {
        if (logPbBean == null || feedLearningResponse == null) {
            return;
        }
        Iterator it = ((ArrayList) feedLearningResponse.LJJLIIIJLJLI()).iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            aweme.setRequestId(logPbBean.getImprId());
            C1972707hK.LIZ.LJII(logPbBean, aweme.getRequestId());
        }
    }
}
