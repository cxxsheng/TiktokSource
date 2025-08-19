package com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike;

import X.AbstractC1023460cdB;
import X.C0G0D;
import X.InterfaceC410620Fwf;
import Y.AConsumerS111S0100000_24;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class GuessYouLikeVideoListModel extends AbstractC1023460cdB<Aweme, GuessYouLikeVideosResponse> {
    public static final /* synthetic */ int j = 0;
    public final GuessYouLikeVideosRequest a;
    public int b = 1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<GuessYouLikeVideosApi>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel$service$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ GuessYouLikeVideosApi invoke() {
            GuessYouLikeVideosApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(GuessYouLikeVideosApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (GuessYouLikeVideosApi) objCreate;
        }
    });
    public final String d;
    public GuessYouLikeVideosResponse e;
    public GuessYouLikeVideosResponse f;
    public final String g;
    public String h;
    public final int i;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return ((GuessYouLikeVideosResponse) this.mData).LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((GuessYouLikeVideosResponse) t2).LIZIZ()) {
            return true;
        }
        return false;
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
        LJIIJJI(new Function1<Object, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel.loadMoreList.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object it) {
                Exception exc;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof GuessYouLikeVideosResponse) {
                    GuessYouLikeVideoListModel guessYouLikeVideoListModel = GuessYouLikeVideoListModel.this;
                    guessYouLikeVideoListModel.mIsLoading = false;
                    guessYouLikeVideoListModel.handleData((GuessYouLikeVideosResponse) it);
                    List<InterfaceC410620Fwf> list = GuessYouLikeVideoListModel.this.mNotifyListeners;
                    if (list != null) {
                        for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                            if (interfaceC410620Fwf != null) {
                                interfaceC410620Fwf.onSuccess();
                            }
                        }
                    }
                } else {
                    GuessYouLikeVideoListModel guessYouLikeVideoListModel2 = GuessYouLikeVideoListModel.this;
                    guessYouLikeVideoListModel2.mIsLoading = false;
                    List<InterfaceC410620Fwf> list2 = guessYouLikeVideoListModel2.mNotifyListeners;
                    if (list2 != null) {
                        for (InterfaceC410620Fwf interfaceC410620Fwf2 : list2) {
                            if (interfaceC410620Fwf2 != null) {
                                if (it instanceof Exception) {
                                    exc = (Exception) it;
                                } else {
                                    exc = null;
                                }
                                interfaceC410620Fwf2.onFailed(exc);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        final boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.i == 1) {
            z = true;
        } else {
            z = false;
        }
        LJIIJJI(new Function1<Object, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel.refreshList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object it) {
                Exception exc;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof GuessYouLikeVideosResponse) {
                    GuessYouLikeVideoListModel guessYouLikeVideoListModel = GuessYouLikeVideoListModel.this;
                    guessYouLikeVideoListModel.f = (GuessYouLikeVideosResponse) it;
                    if (guessYouLikeVideoListModel.e != null) {
                        guessYouLikeVideoListModel.LJIILL(z);
                    }
                } else {
                    GuessYouLikeVideoListModel guessYouLikeVideoListModel2 = GuessYouLikeVideoListModel.this;
                    guessYouLikeVideoListModel2.mIsLoading = false;
                    List<InterfaceC410620Fwf> list = guessYouLikeVideoListModel2.mNotifyListeners;
                    if (list != null) {
                        for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                            if (interfaceC410620Fwf != null) {
                                if (it instanceof Exception) {
                                    exc = (Exception) it;
                                } else {
                                    exc = null;
                                }
                                interfaceC410620Fwf.onFailed(exc);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, true);
        LJIIJJI(new Function1<Object, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel.refreshList.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object it) {
                GuessYouLikeVideosResponse guessYouLikeVideosResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                GuessYouLikeVideoListModel guessYouLikeVideoListModel = GuessYouLikeVideoListModel.this;
                if (it instanceof GuessYouLikeVideosResponse) {
                    guessYouLikeVideosResponse = (GuessYouLikeVideosResponse) it;
                } else {
                    guessYouLikeVideosResponse = new GuessYouLikeVideosResponse();
                }
                guessYouLikeVideoListModel.e = guessYouLikeVideosResponse;
                GuessYouLikeVideoListModel guessYouLikeVideoListModel2 = GuessYouLikeVideoListModel.this;
                if (guessYouLikeVideoListModel2.f != null) {
                    guessYouLikeVideoListModel2.LJIILL(z);
                }
                return Unit.INSTANCE;
            }
        }, false);
    }

    public final void LJIILL(boolean z) {
        List<Aweme> listLIZJ;
        GuessYouLikeVideosResponse guessYouLikeVideosResponse;
        List<String> listLJ;
        List<Aweme> listLIZJ2;
        GuessYouLikeVideosResponse guessYouLikeVideosResponse2 = this.e;
        if (guessYouLikeVideosResponse2 != null) {
            listLIZJ = guessYouLikeVideosResponse2.LIZJ();
        } else {
            listLIZJ = null;
        }
        if ((listLIZJ != null && !listLIZJ.isEmpty()) || z) {
            GuessYouLikeVideosResponse guessYouLikeVideosResponse3 = this.e;
            if (guessYouLikeVideosResponse3 != null && (listLIZJ2 = guessYouLikeVideosResponse3.LIZJ()) != null) {
                GuessYouLikeVideosResponse guessYouLikeVideosResponse4 = this.f;
                Intrinsics.checkNotNull(guessYouLikeVideosResponse4);
                listLIZJ2.addAll(0, guessYouLikeVideosResponse4.LIZJ());
            }
            String str = this.g;
            if (str != null && (guessYouLikeVideosResponse = this.e) != null && (listLJ = guessYouLikeVideosResponse.LJ()) != null) {
                listLJ.add(0, str);
            }
        }
        this.mIsLoading = false;
        handleData(this.e);
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                if (interfaceC410620Fwf != null) {
                    interfaceC410620Fwf.onSuccess();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideosResponse] */
    public GuessYouLikeVideoListModel(GuessYouLikeVideosRequest guessYouLikeVideosRequest) {
        Object value;
        String str;
        String strOptString;
        List listSplit$default;
        Object value2;
        this.a = guessYouLikeVideosRequest;
        Object hostSettings = 1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            hostSettings = OptSettingManager.getHostSettings("ec_mall_video_fix", (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_mall_video_fix", hostSettings, true)) == null) ? hostSettings : value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_mall_video_fix", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        this.i = ((Number) hostSettings).intValue();
        ?? guessYouLikeVideosResponse = new GuessYouLikeVideosResponse();
        guessYouLikeVideosResponse.LJI(true);
        this.mData = guessYouLikeVideosResponse;
        String str2 = guessYouLikeVideosRequest.a;
        String strOptString2 = null;
        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            String str3 = guessYouLikeVideosRequest.a;
            if (str3 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                str = (String) listSplit$default.get(0);
            } else {
                str = null;
            }
        } else {
            str = guessYouLikeVideosRequest.a;
        }
        this.d = str;
        String str4 = guessYouLikeVideosRequest.c;
        if (str4 != null) {
            try {
                strOptString = new JSONObject(str4).optString("request_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.gue10.gue11", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            strOptString = null;
        }
        this.h = strOptString;
        String str5 = this.a.c;
        if (str5 != null) {
            try {
                strOptString2 = new JSONObject(str5).optString("recommend_info");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.gue10.gue11", "<i", "java/lang/Exception", ProfileManager.VERSION);
                strOptString2 = "";
            }
        }
        this.g = strOptString2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(GuessYouLikeVideosResponse guessYouLikeVideosResponse) {
        int size;
        String requestId;
        String imprId;
        String str;
        String str2;
        if (guessYouLikeVideosResponse != null) {
            int size2 = guessYouLikeVideosResponse.LIZJ().size();
            for (int i = 0; i < size2; i++) {
                Aweme aweme = guessYouLikeVideosResponse.LIZJ().get(i);
                List<String> listLJ = guessYouLikeVideosResponse.LJ();
                if (listLJ != null) {
                    size = listLJ.size();
                } else {
                    size = 0;
                }
                if (size > i) {
                    List<String> listLJ2 = guessYouLikeVideosResponse.LJ();
                    if (listLJ2 != null) {
                        str2 = listLJ2.get(i);
                    } else {
                        str2 = null;
                    }
                    aweme.recommendInfo = str2;
                }
                String str3 = "";
                if (i != 0 || (str = this.h) == null || str.length() == 0 ? (requestId = guessYouLikeVideosResponse.getRequestId()) == null : (requestId = this.h) == null) {
                    requestId = "";
                }
                this.h = null;
                if (TextUtils.isEmpty(requestId) && guessYouLikeVideosResponse.LIZLLL() != null) {
                    LogPbBean logPbBeanLIZLLL = guessYouLikeVideosResponse.LIZLLL();
                    if (logPbBeanLIZLLL != null && (imprId = logPbBeanLIZLLL.getImprId()) != null) {
                        str3 = imprId;
                    }
                    requestId = str3;
                }
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append("30303");
                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
                guessYouLikeVideosResponse.LIZJ().set(i, aweme);
            }
            this.mIsNewDataEmpty = guessYouLikeVideosResponse.LIZJ().isEmpty();
            ((GuessYouLikeVideosResponse) this.mData).LJI(guessYouLikeVideosResponse.LIZIZ());
            ((GuessYouLikeVideosResponse) this.mData).LJFF(guessYouLikeVideosResponse.LIZ());
            int listQueryType = getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType == 4) {
                        ((GuessYouLikeVideosResponse) this.mData).LIZJ().addAll(guessYouLikeVideosResponse.LIZJ());
                        return;
                    }
                    return;
                }
                ((GuessYouLikeVideosResponse) this.mData).LIZJ().addAll(guessYouLikeVideosResponse.LIZJ());
                return;
            }
            ((GuessYouLikeVideosResponse) this.mData).LIZJ().clear();
            ((GuessYouLikeVideosResponse) this.mData).LIZJ().addAll(guessYouLikeVideosResponse.LIZJ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI(final Function1 function1, boolean z) {
        if (z) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0cos
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<BatchDetailList> it) {
                    String str;
                    String strOptString;
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        if (TextUtils.isEmpty(this.LIZ.a.a)) {
                            str = "";
                        } else {
                            str = "[" + this.LIZ.a.a + ']';
                        }
                        String str2 = this.LIZ.a.c;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        if (str2 != null) {
                            try {
                                strOptString = new JSONObject(str2).optString("enter_from");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.gue10.GuessYouLikeVideoListModel$doRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            strOptString = null;
                        }
                        if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                            try {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("enter_from", strOptString));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.gue10.GuessYouLikeVideoListModel$doRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        DetailFeedManager.LIZ.getClass();
                        it.onNext(DetailFeedManager.LIZ().queryBatchAwemeWithMetaParams(str, "", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "", ""));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.f.gue10.GuessYouLikeVideoListModel$doRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        it.onError(e3);
                    }
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS111S0100000_24(new Function1<BatchDetailList, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel$doRequest$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BatchDetailList batchDetailList) {
                    BatchDetailList batchDetailList2 = batchDetailList;
                    GuessYouLikeVideosResponse guessYouLikeVideosResponse = new GuessYouLikeVideosResponse();
                    guessYouLikeVideosResponse.LJII(C0G0D.LIZIZ(batchDetailList2.getItems()));
                    guessYouLikeVideosResponse.LJI(true);
                    guessYouLikeVideosResponse.LJFF(0);
                    guessYouLikeVideosResponse.setRequestId(batchDetailList2.getRequestId());
                    guessYouLikeVideosResponse.LJIIIIZZ(batchDetailList2.getLogPbBean());
                    function1.invoke(guessYouLikeVideosResponse);
                    return Unit.INSTANCE;
                }
            }, 25), new AConsumerS111S0100000_24(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel$doRequest$3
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
            }, 25));
        } else {
            ((GuessYouLikeVideosApi) this.c.getValue()).queryVideos(((GuessYouLikeVideosResponse) this.mData).LIZ(), this.d, this.a.b, this.b).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new Function1<GuessYouLikeVideosResponse, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel$doRequest$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GuessYouLikeVideosResponse guessYouLikeVideosResponse) {
                    GuessYouLikeVideosResponse guessYouLikeVideosResponse2 = guessYouLikeVideosResponse;
                    this.this$0.b++;
                    Function1<Object, Unit> function12 = function1;
                    Intrinsics.checkNotNull(guessYouLikeVideosResponse2);
                    function12.invoke(guessYouLikeVideosResponse2);
                    return Unit.INSTANCE;
                }
            }, 25), new AConsumerS111S0100000_24(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.guessyoulike.GuessYouLikeVideoListModel$doRequest$5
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
            }, 25));
        }
    }
}
