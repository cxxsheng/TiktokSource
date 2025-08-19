package com.ss.android.ugc.aweme.commerce.sdk.feed.followstore;

import X.AbstractC1023460cdB;
import X.InterfaceC410620Fwf;
import Y.AConsumerS111S0100000_24;
import Y.AOSubscribeS772S0100000_24;
import android.text.TextUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class FollowStoreVideoListModel extends AbstractC1023460cdB<Aweme, FollowStoreVideosResponse> {
    public static final /* synthetic */ int h = 0;
    public final FollowStoreVideosRequest a;
    public int b = 1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS322S0000000_24.get$arr$(242));
    public FollowStoreVideosResponse d;
    public FollowStoreVideosResponse e;
    public final String f;
    public String g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return ((FollowStoreVideosResponse) this.mData).LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FollowStoreVideosResponse) t2).LIZJ()) {
            return true;
        }
        return false;
    }

    public final void LJIILL() {
        List<Aweme> listLIZLLL;
        FollowStoreVideosResponse followStoreVideosResponse;
        List<String> listLJII;
        List<Aweme> listLIZLLL2;
        FollowStoreVideosResponse followStoreVideosResponse2 = this.d;
        if (followStoreVideosResponse2 != null) {
            listLIZLLL = followStoreVideosResponse2.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
            FollowStoreVideosResponse followStoreVideosResponse3 = this.d;
            if (followStoreVideosResponse3 != null && (listLIZLLL2 = followStoreVideosResponse3.LIZLLL()) != null) {
                FollowStoreVideosResponse followStoreVideosResponse4 = this.e;
                Intrinsics.checkNotNull(followStoreVideosResponse4);
                listLIZLLL2.addAll(0, followStoreVideosResponse4.LIZLLL());
            }
            String str = this.f;
            if (str != null && (followStoreVideosResponse = this.d) != null && (listLJII = followStoreVideosResponse.LJII()) != null) {
                listLJII.add(0, str);
            }
        }
        this.mIsLoading = false;
        handleData(this.d);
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
        LJIIJJI(new ALambdaS908S0100000_24(this, 348), false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(new ALambdaS908S0100000_24(this, 349), true);
        LJIIJJI(new ALambdaS908S0100000_24(this, 350), false);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.commerce.sdk.feed.followstore.FollowStoreVideosResponse] */
    public FollowStoreVideoListModel(FollowStoreVideosRequest followStoreVideosRequest) {
        String strOptString;
        String str;
        List listSplit$default;
        this.a = followStoreVideosRequest;
        ?? followStoreVideosResponse = new FollowStoreVideosResponse();
        followStoreVideosResponse.LJIIIZ(true);
        this.mData = followStoreVideosResponse;
        String str2 = followStoreVideosRequest.a;
        String strOptString2 = null;
        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null) && (str = followStoreVideosRequest.a) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            listSplit$default.get(0);
        }
        String str3 = followStoreVideosRequest.d;
        if (str3 != null) {
            try {
                strOptString = new JSONObject(str3).optString("request_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.fol26.fol27", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            strOptString = null;
        }
        this.g = strOptString;
        String str4 = this.a.d;
        if (str4 != null) {
            try {
                strOptString2 = new JSONObject(str4).optString("recommend_info");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.fol26.fol27", "<i", "java/lang/Exception", ProfileManager.VERSION);
                strOptString2 = "";
            }
        }
        this.f = strOptString2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(FollowStoreVideosResponse followStoreVideosResponse) {
        String requestId;
        String imprId;
        String str;
        IECStoreService iECStoreService;
        if (followStoreVideosResponse != null) {
            if (Intrinsics.areEqual(followStoreVideosResponse.LIZIZ(), Boolean.TRUE) && (iECStoreService = (IECStoreService) ECSdk.INSTANCE.getService(IECStoreService.class)) != null) {
                iECStoreService.notifyFollowStoreVideoMiss(followStoreVideosResponse.LJFF(), followStoreVideosResponse.LJI());
            }
            int size = followStoreVideosResponse.LIZLLL().size();
            for (int i = 0; i < size; i++) {
                Aweme aweme = followStoreVideosResponse.LIZLLL().get(i);
                if (followStoreVideosResponse.LJII().size() > i) {
                    aweme.recommendInfo = followStoreVideosResponse.LJII().get(i);
                }
                String str2 = "";
                if (i != 0 || (str = this.g) == null || str.length() == 0 ? (requestId = followStoreVideosResponse.getRequestId()) == null : (requestId = this.g) == null) {
                    requestId = "";
                }
                this.g = null;
                if (TextUtils.isEmpty(requestId) && followStoreVideosResponse.LJ() != null) {
                    LogPbBean logPbBeanLJ = followStoreVideosResponse.LJ();
                    if (logPbBeanLJ != null && (imprId = logPbBeanLJ.getImprId()) != null) {
                        str2 = imprId;
                    }
                    requestId = str2;
                }
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append("30303");
                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
                followStoreVideosResponse.LIZLLL().set(i, aweme);
            }
            this.mIsNewDataEmpty = followStoreVideosResponse.LIZLLL().isEmpty();
            ((FollowStoreVideosResponse) this.mData).LJIIIZ(followStoreVideosResponse.LIZJ());
            ((FollowStoreVideosResponse) this.mData).LJIIIIZZ(followStoreVideosResponse.LIZ());
            int listQueryType = getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType == 4) {
                        ((FollowStoreVideosResponse) this.mData).LIZLLL().addAll(followStoreVideosResponse.LIZLLL());
                        return;
                    }
                    return;
                }
                ((FollowStoreVideosResponse) this.mData).LIZLLL().addAll(followStoreVideosResponse.LIZLLL());
                return;
            }
            ((FollowStoreVideosResponse) this.mData).LIZLLL().clear();
            ((FollowStoreVideosResponse) this.mData).LIZLLL().addAll(followStoreVideosResponse.LIZLLL());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI(final Function1 function1, boolean z) {
        if (z) {
            Observable.create(new AOSubscribeS772S0100000_24(this, 3)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(function1, (Function1<? super GamecpSubscriberJsEvent, Unit>) 347), 24), new AConsumerS111S0100000_24(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.followstore.FollowStoreVideoListModel$doRequest$3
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
            }, 24));
            return;
        }
        FollowStoreVideosApi followStoreVideosApi = (FollowStoreVideosApi) this.c.getValue();
        int iLIZ = ((FollowStoreVideosResponse) this.mData).LIZ();
        FollowStoreVideosRequest followStoreVideosRequest = this.a;
        followStoreVideosApi.queryVideos(iLIZ, followStoreVideosRequest.b, followStoreVideosRequest.c, this.b).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24(this, (FollowStoreVideoListModel) function1, (Function1<Object, Unit>) 69), 24), new AConsumerS111S0100000_24(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.followstore.FollowStoreVideoListModel$doRequest$5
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
        }, 24));
    }
}
