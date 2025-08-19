package com.ss.android.ugc.aweme.ai.viewmodel;

import X.AbstractC1183920gnz;
import X.C1171180gTR;
import X.C1181130gjU;
import X.C1181700gkP;
import X.C1183440gnD;
import X.C1183970go4;
import X.C1183980go5;
import X.C1894850zIe;
import X.C2333841GHb;
import X.InterfaceC1181760gkV;
import X.InterfaceC1183310gn0;
import X.InterfaceC1183450gnE;
import Y.AConsumerS113S0100000_26;
import Y.AContinuationS189S0300000_26;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ai.data.ECAiSseData;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.repo.AiSearchRepo;
import com.ss.android.ugc.aweme.ai.repo.ECAiSearchRequestParam;
import com.ss.android.ugc.aweme.ai.repo.IAiSearchAPi;
import com.ss.android.ugc.aweme.ai.request.sse.SearchStreamCore;
import com.ss.android.ugc.aweme.ai.viewmodel.ECAiSearchRequestViewModel;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;

/* loaded from: classes20.dex */
public final class ECAiSearchRequestViewModel extends C1183440gnD implements ByteXGenericLifecycleObserver {
    public static final Gson p = GsonHolder.LIZIZ().getGson();
    public boolean b;
    public final NetworkStateManager c;
    public final C1183980go5 d;
    public ECAiSearchRequestParam e;
    public ECSearchParam f;
    public WeakReference<ECAiSearchResultFragment> g;
    public final AtomicBoolean h;
    public final AtomicBoolean i;
    public Disposable j;
    public C1894850zIe k;
    public InterfaceC1183310gn0 l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1181760gkV f8547m;
    public SearchStreamCore<ECAiSseData> n;
    public C1183970go4 o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onFragmentCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onFragmentDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onFragmentCreate() {
        this.c.registerChangeListener(this.d);
    }

    @Override // X.C1183440gnD, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Zk1(1);
        Zk1(2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestroy() {
        this.c.unRegisterChangeListener(this.d);
        onCleared();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0go5] */
    public ECAiSearchRequestViewModel() {
        super(0);
        this.b = true;
        this.c = NetworkStateManager.getInstance();
        this.d = new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0go5
            /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
            
                if (r2 != false) goto L18;
             */
            /* JADX WARN: Type inference failed for: r0v3, types: [X.0go7] */
            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChange(com.bytedance.common.utility.NetworkUtils.NetworkType r6) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.ai.viewmodel.ECAiSearchRequestViewModel r0 = r5.a
                    X.0go4 r4 = r0.o
                    if (r4 == 0) goto L36
                    r3 = 1
                    if (r6 == 0) goto L6d
                    boolean r0 = r6.isAvailable()
                    if (r0 != r3) goto L6d
                    r2 = 1
                L10:
                    boolean r0 = r4.LJIIL
                    java.lang.String r1 = "ECSseDataCallback"
                    if (r2 == r0) goto L4a
                    r4.LJIIL = r2
                    if (r2 == 0) goto L4d
                    boolean r0 = r4.LJIILIIL
                    if (r0 == 0) goto L2c
                    boolean r0 = r4.LIZIZ()
                    if (r0 == 0) goto L37
                    java.lang.String r0 = "onNetworkChange, start retryRequest"
                    X.C1181120gjT.LIZLLL(r1, r0)
                    r4.LIZLLL(r3)
                L2c:
                    X.0go7 r0 = r4.LJIILJJIL
                    if (r0 == 0) goto L36
                    com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZ(r0)
                    r0 = 0
                    r4.LJIILJJIL = r0
                L36:
                    return
                L37:
                    java.lang.String r0 = "onNetworkChange, not need retryRequest"
                    X.C1181120gjT.LIZLLL(r1, r0)
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = new com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    r1.<init>(r3)
                    java.lang.String r0 = "network error"
                    r1.setErrorMsg(r0)
                    r4.LIZJ(r1)
                    goto L2c
                L4a:
                    if (r2 == 0) goto L4d
                    goto L2c
                L4d:
                    int r0 = r4.LIZLLL
                    if (r0 != 0) goto L36
                    X.0go7 r0 = new X.0go7
                    r0.<init>()
                    r4.LJIILJJIL = r0
                    java.lang.String r0 = "onChange -- ThreadUtils.runOnUiThreadDelayed"
                    X.C1181120gjT.LIZLLL(r1, r0)
                    X.0ISI r0 = X.C0ISH.LIZIZ
                    int r0 = r0.LIZIZ()
                    long r2 = (long) r0
                    r0 = 1000(0x3e8, double:4.94E-321)
                    long r2 = r2 * r0
                    X.0go7 r0 = r4.LJIILJJIL
                    com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZJ(r2, r0)
                    return
                L6d:
                    r2 = 0
                    goto L10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1183980go5.onChange(com.bytedance.common.utility.NetworkUtils$NetworkType):void");
            }
        };
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
    }

    public final void Yk1(int i) {
        String level;
        ECAiSearchRequestParam eCAiSearchRequestParam = null;
        if (i == 0) {
            ECAiSearchRequestParam eCAiSearchRequestParam2 = this.e;
            if (eCAiSearchRequestParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            } else {
                eCAiSearchRequestParam = eCAiSearchRequestParam2;
            }
            eCAiSearchRequestParam.level = "";
            return;
        }
        InterfaceC1181760gkV interfaceC1181760gkV = this.f8547m;
        if (interfaceC1181760gkV == null || (level = interfaceC1181760gkV.getLevel()) == null) {
            return;
        }
        ECAiSearchRequestParam eCAiSearchRequestParam3 = this.e;
        if (eCAiSearchRequestParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
        } else {
            eCAiSearchRequestParam = eCAiSearchRequestParam3;
        }
        eCAiSearchRequestParam.level = level;
    }

    public final void Zk1(int i) {
        C2333841GHb c2333841GHb;
        if (i != 1) {
            if (i == 2) {
                Disposable disposable = this.j;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.j = null;
                this.i.set(false);
                return;
            }
            return;
        }
        C1894850zIe c1894850zIe = this.k;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        SearchStreamCore<ECAiSseData> searchStreamCore = this.n;
        if (searchStreamCore != null && (c2333841GHb = searchStreamCore.LIZJ) != null) {
            c2333841GHb.LJ = true;
            try {
                c2333841GHb.LIZ.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.req1.sse.ser36", "sto", "java/lang/Exception", ProfileManager.VERSION);
                SearchTool.LJIIL("SearchCommonCustomCrash", e);
            }
        }
        SearchStreamCore<ECAiSseData> searchStreamCore2 = this.n;
        if (searchStreamCore2 != null) {
            AbstractC1183920gnz<ECAiSseData> abstractC1183920gnz = searchStreamCore2.LIZIZ;
            abstractC1183920gnz.LIZ.clear();
            abstractC1183920gnz.LIZIZ.clear();
            abstractC1183920gnz.LIZLLL.addAll(abstractC1183920gnz.LJ);
            abstractC1183920gnz.LJ.clear();
        }
        this.k = null;
        this.n = null;
        this.o = null;
        this.h.set(false);
    }

    public final void bl1(int i, Integer num) {
        SearchResultParam searchResultParam;
        int iHashCode;
        Observable<ECSearchCommodityResponse> observableError;
        ECAiSearchResultFragment eCAiSearchResultFragment;
        ECAiSearchResultFragment eCAiSearchResultFragment2;
        Context context;
        if (i == 2 && (this.h.get() || this.i.get())) {
            return;
        }
        WeakReference<ECAiSearchResultFragment> weakReference = this.g;
        if (weakReference != null && (eCAiSearchResultFragment2 = weakReference.get()) != null && (context = eCAiSearchResultFragment2.getContext()) != null && !NetworkUtils.isNetworkAvailable(context)) {
            InterfaceC1183310gn0 interfaceC1183310gn0 = this.l;
            if (interfaceC1183310gn0 != null) {
                interfaceC1183310gn0.LIZLLL(i);
                return;
            }
            return;
        }
        if (this.b) {
            this.b = false;
        }
        ECAiSearchRequestParam eCAiSearchRequestParam = null;
        if (i != 1) {
            if (i == 2) {
                this.i.set(true);
                ECAiSearchRequestParam eCAiSearchRequestParam2 = this.e;
                if (eCAiSearchRequestParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                    eCAiSearchRequestParam2 = null;
                }
                if (eCAiSearchRequestParam2.getHasMore()) {
                    ECSearchParam eCSearchParam = this.f;
                    if (eCSearchParam != null) {
                        searchResultParam = eCSearchParam.getSearchResultParam();
                    } else {
                        searchResultParam = null;
                    }
                    WeakReference<ECAiSearchResultFragment> weakReference2 = this.g;
                    if (weakReference2 != null && (eCAiSearchResultFragment = weakReference2.get()) != null) {
                        iHashCode = eCAiSearchResultFragment.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    String strLIZIZ = C1171180gTR.LIZIZ(iHashCode);
                    ECAiSearchRequestParam eCAiSearchRequestParam3 = this.e;
                    if (eCAiSearchRequestParam3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                        eCAiSearchRequestParam3 = null;
                    }
                    if (eCAiSearchRequestParam3.cursor > 0 && strLIZIZ.length() != 0) {
                        InterfaceC1183310gn0 interfaceC1183310gn02 = this.l;
                        if (interfaceC1183310gn02 != null) {
                            interfaceC1183310gn02.LJ(2);
                        }
                        ECAiSearchRequestParam eCAiSearchRequestParam4 = this.e;
                        if (eCAiSearchRequestParam4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                            eCAiSearchRequestParam4 = null;
                        }
                        int i2 = eCAiSearchRequestParam4.cursor;
                        InterfaceC1183310gn0 interfaceC1183310gn03 = this.l;
                        if (interfaceC1183310gn03 != null) {
                            interfaceC1183310gn03.LIZJ();
                        }
                        Yk1(i2);
                        float f = C1181700gkP.LIZ;
                        ECAiSearchRequestParam eCAiSearchRequestParam5 = this.e;
                        if (eCAiSearchRequestParam5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
                        } else {
                            eCAiSearchRequestParam = eCAiSearchRequestParam5;
                        }
                        Map<String, Object> mapLIZ = C1181700gkP.LIZ(eCAiSearchRequestParam, i2, strLIZIZ);
                        if (num != null) {
                            mapLIZ.put("count", Integer.valueOf(num.intValue()));
                        }
                        InterfaceC1183310gn0 interfaceC1183310gn04 = this.l;
                        if (interfaceC1183310gn04 != null) {
                            interfaceC1183310gn04.LIZIZ();
                        }
                        String.valueOf(mapLIZ.get("search_channel"));
                        IAiSearchAPi iAiSearchAPi = AiSearchRepo.LIZIZ;
                        if (iAiSearchAPi == null || (observableError = iAiSearchAPi.searchObservableV3(mapLIZ, new LinkedHashMap())) == null) {
                            observableError = Observable.error(new Throwable("network error"));
                            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                        }
                        this.j = observableError.subscribeOn(Schedulers.io()).subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(this, searchResultParam, 6), 0), new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(this, searchResultParam, 7), 0));
                        return;
                    }
                    this.i.set(false);
                    return;
                }
                InterfaceC1183310gn0 interfaceC1183310gn05 = this.l;
                if (interfaceC1183310gn05 != null) {
                    interfaceC1183310gn05.LIZ();
                }
                this.i.set(false);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new refresh request, keyword: ");
        ECAiSearchRequestParam eCAiSearchRequestParam6 = this.e;
        if (eCAiSearchRequestParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            eCAiSearchRequestParam6 = null;
        }
        sb.append(eCAiSearchRequestParam6.keyword);
        sb.append(", ");
        C1181130gjU.LIZJ("ECAiSearchRequestViewModel", StringBuilderCache.release(sb));
        Zk1(1);
        Zk1(2);
        al1(0, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0gnC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0gnz, X.0go1] */
    public final void al1(int i, String str, String str2, String str3) {
        final Task<TypedInput> taskSearchAiSseDataTask;
        SearchResultParam searchResultParam;
        InterfaceC1183310gn0 interfaceC1183310gn0;
        String string = str3;
        this.h.set(true);
        if (i == 0 && (interfaceC1183310gn0 = this.l) != null) {
            interfaceC1183310gn0.LJ(1);
        }
        InterfaceC1183310gn0 interfaceC1183310gn02 = this.l;
        if (interfaceC1183310gn02 != null) {
            interfaceC1183310gn02.LIZJ();
        }
        Yk1(0);
        InterfaceC1183310gn0 interfaceC1183310gn03 = this.l;
        if (interfaceC1183310gn03 != null) {
            interfaceC1183310gn03.LIZIZ();
        }
        float f = C1181700gkP.LIZ;
        ECAiSearchRequestParam eCAiSearchRequestParam = this.e;
        String str4 = null;
        if (eCAiSearchRequestParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestParam");
            eCAiSearchRequestParam = null;
        }
        Map<String, Object> mapLIZ = C1181700gkP.LIZ(eCAiSearchRequestParam, 0, null);
        if (str != null) {
            mapLIZ.put("search_id", str);
        }
        if (str2 != null) {
            mapLIZ.put("next_key", str2);
        }
        if (string != null) {
            mapLIZ.put("search_unique_id", string);
        } else {
            string = UUID.randomUUID().toString();
            mapLIZ.put("search_unique_id", string);
        }
        IAiSearchAPi iAiSearchAPi = AiSearchRepo.LIZIZ;
        if (iAiSearchAPi != null) {
            taskSearchAiSseDataTask = iAiSearchAPi.searchAiSseDataTask(mapLIZ);
        } else {
            taskSearchAiSseDataTask = null;
        }
        this.k = new C1894850zIe();
        ECSearchParam eCSearchParam = this.f;
        if (eCSearchParam != null) {
            searchResultParam = eCSearchParam.getSearchResultParam();
        } else {
            searchResultParam = null;
        }
        Object obj = mapLIZ.get("next_key");
        if (obj instanceof String) {
            str4 = (String) obj;
        }
        C1183970go4 c1183970go4 = new C1183970go4(this, searchResultParam, i, str, str4, string);
        this.o = c1183970go4;
        c1183970go4.LJII = this.k;
        c1183970go4.LJIIIIZZ = taskSearchAiSseDataTask;
        ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 12);
        final ?? r3 = new AbstractC1183920gnz<ECAiSseData>() { // from class: X.0go1
            @Override // X.AbstractC1183920gnz
            public final ECAiSseData LIZ(String string2) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(string2, "string");
                try {
                    ECAiSseData eCAiSseData = (ECAiSseData) ECAiSearchRequestViewModel.p.fromJson(string2, ECAiSseData.class);
                    if (eCAiSseData != null) {
                        if (eCAiSseData.isError()) {
                            Integer statusCode = eCAiSseData.getStatusCode();
                            if (statusCode != null) {
                                iIntValue = statusCode.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            ApiServerException apiServerException = new ApiServerException(iIntValue);
                            String statusMessage = eCAiSseData.getStatusMessage();
                            if (statusMessage == null) {
                                statusMessage = "unknown";
                            }
                            apiServerException.setErrorMsg(statusMessage);
                            LIZIZ(apiServerException);
                        } else {
                            return eCAiSseData;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.req1.sse.ECAiSearchStreamRepo", "con1mod", "java/lang/Exception", ProfileManager.VERSION);
                    LIZIZ(e);
                }
                return null;
            }
        };
        Intrinsics.checkNotNull(taskSearchAiSseDataTask, "null cannot be cast to non-null type bolts.Task<*>");
        Object callback = aLambdaS910S0100000_26.invoke(taskSearchAiSseDataTask);
        Intrinsics.checkNotNullParameter(callback, "callback");
        r3.LIZ.add(callback);
        SearchStreamCore<ECAiSseData> searchStreamCore = new SearchStreamCore<>(new InterfaceC1183450gnE() { // from class: X.0gnC
            @Override // X.InterfaceC1183450gnE
            public final void LIZ(Function1<? super BufferedSource, Unit> onStreamOpen) {
                C1894860zIf c1894860zIfLIZ;
                Intrinsics.checkNotNullParameter(onStreamOpen, "onStreamOpen");
                Task<TypedInput> task = taskSearchAiSseDataTask;
                AContinuationS189S0300000_26 aContinuationS189S0300000_26 = new AContinuationS189S0300000_26(r3, task, onStreamOpen, 0);
                ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
                C1894850zIe c1894850zIe = this.k;
                if (c1894850zIe != null) {
                    c1894860zIfLIZ = c1894850zIe.LIZ();
                } else {
                    c1894860zIfLIZ = null;
                }
                task.continueWith(aContinuationS189S0300000_26, executorService, c1894860zIfLIZ);
            }
        }, r3);
        this.n = searchStreamCore;
        ((LinkedHashMap) searchStreamCore.LJ).clear();
        searchStreamCore.LJ.putAll(mapLIZ);
        SearchStreamCore<ECAiSseData> searchStreamCore2 = this.n;
        if (searchStreamCore2 != null) {
            searchStreamCore2.LIZ();
        }
    }
}
