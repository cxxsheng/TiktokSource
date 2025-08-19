package com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo;

import X.AbstractC1023460cdB;
import X.C1025840ch1;
import X.InterfaceC410620Fwf;
import Y.AConsumerS111S0100000_24;
import Y.AOSubscribeS772S0100000_24;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECKolVideoListModel extends AbstractC1023460cdB<Aweme, ECKolVideoListResponse> {
    public static final /* synthetic */ int g = 0;
    public final C1025840ch1 a;
    public int b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS322S0000000_24.get$arr$(243));
    public ECKolVideoListResponse d;
    public ECKolVideoListResponse e;
    public final String f;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> listLIZLLL = ((ECKolVideoListResponse) this.mData).LIZLLL();
        if (listLIZLLL == null) {
            return new ArrayList();
        }
        return listLIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((ECKolVideoListResponse) t2).LIZ()) {
            return true;
        }
        return false;
    }

    public final void LJIILL() {
        List<Aweme> listLIZLLL;
        List<Aweme> listLIZLLL2;
        ECKolVideoListResponse eCKolVideoListResponse;
        List<Aweme> listLIZLLL3;
        ECKolVideoListResponse eCKolVideoListResponse2 = this.d;
        if (eCKolVideoListResponse2 != null && (listLIZLLL = eCKolVideoListResponse2.LIZLLL()) != null && (!listLIZLLL.isEmpty())) {
            ECKolVideoListResponse eCKolVideoListResponse3 = this.e;
            if (eCKolVideoListResponse3 != null && (listLIZLLL2 = eCKolVideoListResponse3.LIZLLL()) != null && (eCKolVideoListResponse = this.d) != null && (listLIZLLL3 = eCKolVideoListResponse.LIZLLL()) != null) {
                listLIZLLL3.addAll(0, listLIZLLL2);
            }
            handleData(this.d);
        }
        this.mIsLoading = false;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                if (interfaceC410620Fwf != null) {
                    interfaceC410620Fwf.onSuccess();
                }
            }
        }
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
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(new ALambdaS908S0100000_24(this, 352), false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(new ALambdaS908S0100000_24(this, 353), true);
        LJIIJJI(new ALambdaS908S0100000_24(this, 354), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(ECKolVideoListResponse eCKolVideoListResponse) {
        List<Aweme> listLIZLLL;
        List<Aweme> listLIZLLL2;
        if (eCKolVideoListResponse != null && (listLIZLLL = eCKolVideoListResponse.LIZLLL()) != null) {
            this.mIsNewDataEmpty = listLIZLLL.isEmpty();
            ((ECKolVideoListResponse) this.mData).LJ(eCKolVideoListResponse.LIZ());
            int listQueryType = getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType == 4 && (listLIZLLL2 = ((ECKolVideoListResponse) this.mData).LIZLLL()) != null) {
                        listLIZLLL2.addAll(listLIZLLL);
                        return;
                    }
                    return;
                }
                List<Aweme> listLIZLLL3 = ((ECKolVideoListResponse) this.mData).LIZLLL();
                if (listLIZLLL3 == null) {
                    return;
                }
                listLIZLLL3.addAll(listLIZLLL);
                return;
            }
            List<Aweme> listLIZLLL4 = ((ECKolVideoListResponse) this.mData).LIZLLL();
            if (listLIZLLL4 != null) {
                listLIZLLL4.clear();
            }
            List<Aweme> listLIZLLL5 = ((ECKolVideoListResponse) this.mData).LIZLLL();
            if (listLIZLLL5 == null) {
                return;
            }
            listLIZLLL5.addAll(listLIZLLL);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse] */
    public ECKolVideoListModel(C1025840ch1 c1025840ch1) throws JSONException {
        int size;
        this.a = c1025840ch1;
        ?? eCKolVideoListResponse = new ECKolVideoListResponse();
        eCKolVideoListResponse.LJ(true);
        eCKolVideoListResponse.LJFF(new ArrayList());
        this.mData = eCKolVideoListResponse;
        StringBuilder sb = new StringBuilder();
        sb.append(c1025840ch1.LIZ);
        String str = c1025840ch1.LIZ;
        if (str != null && str.length() > 0) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        List<String> list = c1025840ch1.LIZLLL;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb.append((String) obj);
                List<String> list2 = this.a.LIZLLL;
                if (list2 != null && (size = list2.size()) > 2 && i > 0 && i < size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i = i2;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dedup_item_id_list", sb.toString());
        jSONObject.put("is_shop_bind", this.a.LIZJ);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public final void LJIIJJI(final Function1 function1, boolean z) {
        if (z) {
            Observable.create(new AOSubscribeS772S0100000_24(this, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(function1, (Function1<? super GamecpSubscriberJsEvent, Unit>) 351), 26), new AConsumerS111S0100000_24(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListModel$doRequest$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Function1<Object, Unit> function12 = function1;
                    Intrinsics.checkNotNull(th2);
                    function12.invoke(th2);
                    return Unit.INSTANCE;
                }
            }, 26));
            return;
        }
        ECKolVideoListApi eCKolVideoListApi = (ECKolVideoListApi) this.c.getValue();
        C1025840ch1 c1025840ch1 = this.a;
        eCKolVideoListApi.queryVideos(c1025840ch1.LIZIZ, this.f, this.b, 10, c1025840ch1.LJ, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24(this, (ECKolVideoListModel) function1, (Function1<Object, Unit>) 70), 26), new AConsumerS111S0100000_24(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListModel$doRequest$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Object, Unit> function12 = function1;
                Intrinsics.checkNotNull(th2);
                function12.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 26));
    }
}
