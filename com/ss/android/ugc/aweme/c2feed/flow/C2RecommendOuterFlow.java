package com.ss.android.ugc.aweme.c2feed.flow;

import X.C0ME3;
import X.C0MEL;
import X.C1290650ja8;
import X.C1B4T;
import X.C1BH4;
import X.C1BH6;
import X.C1BH7;
import X.C1BH8;
import X.C1BH9;
import X.C1BHF;
import X.C407720Frz;
import X.C552230LeU;
import X.C552270LeY;
import X.C554320Lhr;
import X.C555760LkB;
import X.C555770LkC;
import X.C565840M1b;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.ability.IC2FeedMobService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.exp.C2ChunkAutoRetryExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2CoverPreloadAdaptionExp;
import com.ss.android.ugc.aweme.c2feed.flow.handler.C2CoverPreloadHandlerV2;
import com.ss.android.ugc.aweme.c2feed.flow.handler.C2RecTidyAwemeHandler;
import com.ss.android.ugc.aweme.c2feed.helper.AbsVideoCoverShrinkUtil;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.service.C2FeedMobServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RefreshMobExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class C2RecommendOuterFlow extends C2RecommendAbsFlow implements C1B4T, C0MEL {
    public static final Lazy<C2RecommendApi> W;
    public final int Q;
    public C0ME3 R;
    public final Lazy S;
    public volatile int T;
    public Call<C1290650ja8> U;
    public final C1BH8 V;

    public C2RecommendOuterFlow() {
        this(null, 7);
    }

    @Override // X.C1B4T
    public final void Gd0() {
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final void em1() {
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final int dm1() {
        return this.Q;
    }

    static {
        new C1BH4();
        W = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(472));
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final void Zl1() {
        Call<C1290650ja8> call;
        super.Zl1();
        Call<C1290650ja8> call2 = this.U;
        if (call2 != null && !call2.isCanceled() && (call = this.U) != null) {
            call.cancel();
        }
        this.U = null;
    }

    @Override // X.C1B4T
    public final void Hm0(HashMap<String, Object> map) {
        rl1(map);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final /* bridge */ /* synthetic */ FeedItemList Pl1(InterfaceC551120Lch interfaceC551120Lch) {
        return Pl1((C1BH6) interfaceC551120Lch);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.AbstractC552260LeX
    public final void Fl1(List newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        super.Fl1(newData);
        C2FeedMobServiceImpl.LIZLLL().LIZJ(newData.size(), 1);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Ll1(HashMap<String, Object> map) {
        boolean z;
        super.Ll1(map);
        if (map == null) {
            map = new HashMap<>();
        }
        if (this.D == 0) {
            z = true;
        } else {
            z = false;
        }
        map.put("is_outer_first_req", Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        HashMap<String, Object> map2;
        boolean z;
        if (map == null) {
            map2 = new HashMap<>();
        } else {
            map2 = map;
        }
        if (this.D == 0) {
            z = true;
        } else {
            z = false;
        }
        map2.put("is_outer_first_req", Boolean.valueOf(z));
        super.kl1(map);
    }

    @Override // X.C0MEL
    public final void sY0(C2ComposerImpl archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        this.R = archContext;
        C2ImageRequestOpt.LIZ.getClass();
        if (C2ImageRequestOpt.LIZ()) {
            ((C2CoverPreloadHandlerV2) this.S.getValue()).a = archContext;
        }
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final C1BH6 am1(HashMap<String, Object> map) {
        C1BH6 c1bh6Am1 = super.am1(map);
        c1bh6Am1.b = "homepage_square";
        c1bh6Am1.A = AbsVideoCoverShrinkUtil.LIZ(C565840M1b.LIZJ);
        Boolean bool = c1bh6Am1.G;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && this.A.LIZLLL) {
            c1bh6Am1.N = bool2;
        }
        return c1bh6Am1;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    public final SsResponse<FeedItemList> cm1(C1BH6 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (this.A.LJ) {
            Call<C1290650ja8> callLIZIZ = C1BH7.LIZIZ((C2RecommendApi) this.K.getValue(), requestParams, "homepage_square");
            this.U = callLIZIZ;
            Intrinsics.checkNotNull(callLIZIZ);
            C1BH8 c1bh8 = this.V;
            Intrinsics.checkNotNullParameter(callLIZIZ, "<this>");
            SsResponse<FeedItemList> ssResponseLIZ = C1BH7.LIZ(callLIZIZ, requestParams, c1bh8);
            this.U = null;
            return ssResponseLIZ;
        }
        return super.cm1(requestParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0112  */
    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    /* renamed from: bm1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.FeedItemList Pl1(X.C1BH6 r14) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow.Pl1(X.1BH6):com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final /* bridge */ /* synthetic */ void Jl1(InterfaceC551120Lch interfaceC551120Lch, FeedItemList feedItemList) {
        Jl1((C1BH6) interfaceC551120Lch, feedItemList);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    /* renamed from: Yl1 */
    public final void Jl1(C1BH6 requestParams, FeedItemList feedItemList) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Jl1(requestParams, feedItemList);
        C2VariableStore.INSTANCE.getClass();
        C2VariableStore.LJIIIZ("homepage_square").LJIIIZ = false;
    }

    @Override // X.AbstractC555750LkA
    /* renamed from: gm1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void Xl1(C1BH6 requestParams, FeedItemList response) {
        int size;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Xl1(response, requestParams);
        IC2FeedMobService iC2FeedMobServiceLIZLLL = C2FeedMobServiceImpl.LIZLLL();
        List<Aweme> items = response.getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        iC2FeedMobServiceLIZLLL.LIZJ(size, 0);
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.1BH8] */
    public C2RecommendOuterFlow(C555760LkB c555760LkB, int i) {
        C554320Lhr config;
        C555760LkB c2Config = c555760LkB;
        if ((i & 2) != 0) {
            config = new C554320Lhr(true, true, false, false, 16);
        } else {
            config = null;
        }
        c2Config = (i & 4) != 0 ? new C555760LkB(new C552230LeU(5, true, 12), new C552270LeY(true, 0, 0L, false, 14), new C555770LkC(false), false, false, 24) : c2Config;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(c2Config, "c2Config");
        super(null, config, c2Config);
        this.Q = 1;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(94));
        this.S = lazy;
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0LtF
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "C2RecommendOuterFlow";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i2, boolean z, int i3, User user) {
                C554370Lhw c554370Lhw;
                if (i2 == 2 && z && (c554370Lhw = (C554370Lhw) this.a.ol1().getValue()) != null) {
                    c554370Lhw.LIZIZ(new C554440Li3(), "flow_unknown");
                }
            }
        });
        C2ImageRequestOpt.LIZ.getClass();
        if (C2ImageRequestOpt.LIZ()) {
            Il1((C2CoverPreloadHandlerV2) lazy.getValue());
        } else {
            IC2CardService.LIZ.getClass();
            if (!IC2CardService.Companion.LIZ().LJIIIZ() || !((Boolean) C2CoverPreloadAdaptionExp.LIZ.getValue()).booleanValue()) {
                Il1(new C1BH9());
            }
        }
        Il1(new InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>() { // from class: X.0Lcj
            @Override // X.InterfaceC552180LeP
            public final void onRequestFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow flow, FeedItemList feedItemList) {
                List<Aweme> items;
                C1BH6 requestParams = (C1BH6) interfaceC551120Lch;
                FeedItemList feedItemList2 = feedItemList;
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                Intrinsics.checkNotNullParameter(flow, "flow");
                C551130Lci.LIZ(flow, requestParams);
                if (Intrinsics.areEqual(requestParams.K, Boolean.TRUE) && feedItemList2 != null && (items = feedItemList2.getItems()) != null) {
                    for (Aweme aweme : items) {
                        Intrinsics.checkNotNull(aweme);
                        Intrinsics.checkNotNullParameter(aweme, "<this>");
                        aweme.putOtherParams("IS_OUT_OF_TIME", Boolean.TRUE);
                    }
                }
            }
        });
        if (C2RefreshMobExp.LIZ()) {
            Il1(new InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>() { // from class: X.14Lb
                public int a;
                public int b;
                public int c;
                public boolean d;
                public int e;
                public int f;
                public int g;
                public boolean h;
                public int i;

                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    boolean z;
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    if (C2RefreshMobExp.LIZ()) {
                        this.i++;
                        Log log = Log.INSTANCE;
                        StringBuilder sb = new StringBuilder("beforeRefreshSuccess -> index = ");
                        sb.append(this.i);
                        sb.append(", isFirstRefresh = ");
                        if (this.i == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        sb.append(", dataSize = ");
                        sb.append(((ArrayList) flow.nl1()).size());
                        sb.append(", refreshListSize = ");
                        Integer numValueOf2 = null;
                        if (list != null) {
                            numValueOf = Integer.valueOf(list.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        log.d("C2RefreshMob", sb.toString());
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("event_type", flow.getEventType());
                        eventMapBuilderNewBuilder.appendParam("refresh_success_index", this.i);
                        eventMapBuilderNewBuilder.appendParam("data_size", ((ArrayList) flow.nl1()).size());
                        if (list != null) {
                            numValueOf2 = Integer.valueOf(list.size());
                        }
                        eventMapBuilderNewBuilder.appendParam("refresh_list_size", numValueOf2);
                        if (this.i == 1) {
                            eventMapBuilderNewBuilder.appendParam("is_first_refresh", Boolean.TRUE);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_outer_refresh_success_statistics", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2feed.flow.handler.C2RefreshMobHandler", "com.ss.android.ugc.aweme.c2feed.flow.handler.C2RefreshMobHandler", "beforeRefreshSuccess", "(Lcom/ss/android/ugc/aweme/c2page/common/flow/C2FeedAbsFlow;Ljava/util/List;)V", "0");
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
                    boolean z;
                    C1BH6 param = (C1BH6) interfaceC551120Lch;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (C2RefreshMobExp.LIZ()) {
                        Integer num = param.k;
                        if (num != null && num.intValue() == 1) {
                            this.b++;
                        } else {
                            Integer num2 = param.k;
                            if (num2 != null && num2.intValue() == 2) {
                                this.c++;
                            }
                        }
                        this.a++;
                        Log log = Log.INSTANCE;
                        StringBuilder sb = new StringBuilder("beforeRequest -> index = ");
                        sb.append(this.a);
                        sb.append(", refreshIndex = ");
                        sb.append(this.b);
                        sb.append(", loadMoreIndex = ");
                        sb.append(this.c);
                        sb.append(", isFirstRefresh = ");
                        if (this.b == 1 && !this.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        sb.append(", dataSize = ");
                        sb.append(((ArrayList) flow.nl1()).size());
                        log.d("C2RefreshMob", sb.toString());
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("event_type", flow.getEventType());
                        eventMapBuilderNewBuilder.appendParam("request_index", this.a);
                        eventMapBuilderNewBuilder.appendParam("refresh_index", this.b);
                        eventMapBuilderNewBuilder.appendParam("loadmore_index", this.c);
                        eventMapBuilderNewBuilder.appendParam("data_size", ((ArrayList) flow.nl1()).size());
                        if (this.b == 1 && !this.d) {
                            eventMapBuilderNewBuilder.appendParam("is_first_refresh", Boolean.TRUE);
                            this.d = true;
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_outer_request_statistics", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2feed.flow.handler.C2RefreshMobHandler", "com.ss.android.ugc.aweme.c2feed.flow.handler.C2RefreshMobHandler", "beforeRequest", "(Lcom/ss/android/ugc/aweme/c2page/common/flow/C2FeedAbsFlow;Lcom/ss/android/ugc/aweme/c2feed/flow/RequestParams;)V", "0");
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                    C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow flow, FeedItemList feedItemList) {
                    boolean z;
                    Integer numValueOf;
                    List<Aweme> items;
                    List<Aweme> items2;
                    C1BH6 requestParams = (C1BH6) interfaceC551120Lch;
                    FeedItemList feedItemList2 = feedItemList;
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    if (C2RefreshMobExp.LIZ()) {
                        Integer num = requestParams.k;
                        if (num != null && num.intValue() == 1) {
                            this.f++;
                        } else {
                            Integer num2 = requestParams.k;
                            if (num2 != null && num2.intValue() == 2) {
                                this.g++;
                            }
                        }
                        this.e++;
                        Log log = Log.INSTANCE;
                        StringBuilder sb = new StringBuilder("afterRequest -> index = ");
                        sb.append(this.e);
                        sb.append(", refreshIndex = ");
                        sb.append(this.f);
                        sb.append(", loadMoreIndex = ");
                        sb.append(this.g);
                        sb.append(", isFirstRefresh = ");
                        if (this.f == 1 && !this.h) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        sb.append(", dataSize = ");
                        sb.append(((ArrayList) flow.nl1()).size());
                        sb.append(", responseSize = ");
                        Integer numValueOf2 = null;
                        if (feedItemList2 != null && (items2 = feedItemList2.getItems()) != null) {
                            numValueOf = Integer.valueOf(items2.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        log.d("C2RefreshMob", sb.toString());
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("event_type", flow.getEventType());
                        eventMapBuilderNewBuilder.appendParam("response_index", this.e);
                        eventMapBuilderNewBuilder.appendParam("refresh_index", this.f);
                        eventMapBuilderNewBuilder.appendParam("loadmore_index", this.g);
                        eventMapBuilderNewBuilder.appendParam("data_size", ((ArrayList) flow.nl1()).size());
                        if (feedItemList2 != null && (items = feedItemList2.getItems()) != null) {
                            numValueOf2 = Integer.valueOf(items.size());
                        }
                        eventMapBuilderNewBuilder.appendParam("response_size", numValueOf2);
                        if (this.f == 1 && !this.h) {
                            eventMapBuilderNewBuilder.appendParam("is_first_refresh", Boolean.TRUE);
                            this.h = true;
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_outer_response_statistics", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2feed.flow.handler.C2RefreshMobHandler", "com.ss.android.ugc.aweme.c2feed.flow.handler.C2RefreshMobHandler", "afterRequest", "(Lcom/ss/android/ugc/aweme/c2feed/flow/RequestParams;Lcom/ss/android/ugc/aweme/c2page/common/flow/C2FeedAbsFlow;Lcom/ss/android/ugc/aweme/feed/model/FeedItemList;)V", "0");
                    }
                }
            });
        }
        Il1(new InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>() { // from class: X.0LdU
            public boolean a = true;

            @Override // X.InterfaceC552180LeP
            public final void onRequestFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
                if (this.a) {
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C1BCM.LJJII((Aweme) it.next(), true);
                        }
                    }
                    this.a = false;
                }
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
                if (this.a) {
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C1BCM.LJJII((Aweme) it.next(), true);
                        }
                    }
                    this.a = false;
                }
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, FeedItemList feedItemList) {
                C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
            }
        });
        if (C2CommonParamExp.LIZ()) {
            Il1(new InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>() { // from class: X.0LrT
                public final String a = "homepage_square";

                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
                    C1BH6 param = (C1BH6) interfaceC551120Lch;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(param, "param");
                    C551130Lci.LIZIZ(flow, param);
                    Integer num = param.k;
                    if (num != null && num.intValue() == 1) {
                        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                        String eventType = this.a;
                        c2VariableStore.getClass();
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        C2VariableStore.LJIIIZ(eventType).LJIILLIIL = 0;
                        String eventType2 = this.a;
                        Intrinsics.checkNotNullParameter(eventType2, "eventType");
                        C2VariableStore.LJIIIZ(eventType2).LJIIZILJ = 0;
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                    String str = this.a;
                    Integer numValueOf2 = null;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(numValueOf);
                    c2VariableStore.getClass();
                    C2VariableStore.LIZJ(iAtLeastZeroInt, str);
                    C2VariableStore.LIZ(this.a);
                    C2VariableStore.LJFF(this.a);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("afterLoadMoreSuccess ");
                    if (list != null) {
                        numValueOf2 = Integer.valueOf(list.size());
                    }
                    sb.append(numValueOf2);
                    sb.append(' ');
                    StringBuilderCache.release(sb);
                    int iLJIIZILJ = C2VariableStore.LJIIZILJ(this.a);
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C1BCM.LJIJJ(iLJIIZILJ, (Aweme) it.next());
                        }
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, FeedItemList feedItemList) {
                    C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
                    Integer numValueOf;
                    FeedItemList response = feedItemList;
                    C1BH6 requestParams = (C1BH6) interfaceC551120Lch;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    C551130Lci.LIZJ(flow, requestParams);
                    Integer num = requestParams.k;
                    if (num != null && num.intValue() == 1) {
                        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                        String str = this.a;
                        c2VariableStore.getClass();
                        C2VariableStore.LJFF(str);
                        String str2 = this.a;
                        List<Aweme> items = response.getItems();
                        if (items != null) {
                            numValueOf = Integer.valueOf(items.size());
                        } else {
                            numValueOf = null;
                        }
                        C2VariableStore.LIZJ(NullableExtensionsKt.atLeastZeroInt(numValueOf), str2);
                        C2VariableStore.LIZ(this.a);
                        int iLJIIZILJ = C2VariableStore.LJIIZILJ(this.a);
                        List<Aweme> items2 = response.getItems();
                        if (items2 != null) {
                            for (Aweme aweme : items2) {
                                Intrinsics.checkNotNull(aweme);
                                C1BCM.LJIJJ(iLJIIZILJ, aweme);
                            }
                        }
                    }
                }
            });
        }
        Il1(new InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>() { // from class: X.14La
            public Integer a;

            @Override // X.InterfaceC552180LeP
            public final void onRequestFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC552180LeP
            public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRequest(C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
                C1BH6 param = (C1BH6) interfaceC551120Lch;
                Intrinsics.checkNotNullParameter(flow, "flow");
                Intrinsics.checkNotNullParameter(param, "param");
                C551130Lci.LIZIZ(flow, param);
                Integer num = param.k;
                if (num != null && num.intValue() == 1) {
                    this.a = null;
                }
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRequest(InterfaceC551120Lch requestParams, C2FeedAbsFlow flow, FeedItemList feedItemList) throws JSONException {
                List<Aweme> items;
                FeedEventCardInfo feedEventCardInfo;
                String str;
                FeedEventCardInfo feedEventCardInfo2;
                FeedCardTemplateInfo feedCardTemplateInfo;
                String str2;
                FeedEventCardInfo feedEventCardInfo3;
                FeedCardTemplateInfo feedCardTemplateInfo2;
                FeedItemList feedItemList2 = feedItemList;
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                Intrinsics.checkNotNullParameter(flow, "flow");
                C551130Lci.LIZ(flow, requestParams);
                if (feedItemList2 != null && (items = feedItemList2.getItems()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : items) {
                        if (((Aweme) obj).getAwemeType() == 145) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Aweme aweme = (Aweme) it.next();
                        String str3 = null;
                        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (str = feedEventCardInfo.schema) != null && str.length() != 0 && aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) != null && (str2 = feedCardTemplateInfo.serverData) != null && str2.length() != 0) {
                            String str4 = feedEventCardInfo.schema;
                            JSONObject jSONObject = new JSONObject();
                            if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null) {
                                str3 = feedCardTemplateInfo2.serverData;
                            }
                            jSONObject.put("server_data", str3);
                            Schedulers.io().scheduleDirect(new RunnableC2124308Du(str4, jSONObject));
                        }
                    }
                }
            }

            @Override // X.InterfaceC552180LeP
            public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow flow, InterfaceC551120Lch requestParams) {
                Integer numValueOf;
                FeedItemList response = feedItemList;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(flow, "flow");
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                C551130Lci.LIZJ(flow, requestParams);
                ArrayList arrayList = new ArrayList();
                try {
                    List<Aweme> items = response.getItems();
                    int size = 0;
                    if (items != null) {
                        int i2 = 0;
                        for (Object obj : items) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Aweme aweme = (Aweme) obj;
                            if (aweme.getAwemeType() == 145) {
                                Integer num = this.a;
                                if (num != null) {
                                    if ((i2 - arrayList.size()) - num.intValue() < 6) {
                                        Intrinsics.checkNotNull(aweme);
                                        arrayList.add(aweme);
                                    } else {
                                        this.a = Integer.valueOf(i2 - arrayList.size());
                                    }
                                    num.intValue();
                                } else {
                                    this.a = Integer.valueOf(i2);
                                }
                            }
                            i2 = i3;
                        }
                    }
                    Integer num2 = this.a;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        List<Aweme> items2 = response.getItems();
                        if (items2 != null) {
                            size = items2.size();
                        }
                        int size2 = ((size - arrayList.size()) - iIntValue) - 1;
                        if (size2 >= 6) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(-size2);
                        }
                        this.a = numValueOf;
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Aweme aweme2 = (Aweme) it.next();
                            IC2CardService.LIZ.getClass();
                            IC2CardService.Companion.LIZ().LJIIIIZZ(aweme2, flow.getEventType());
                        }
                        List<Aweme> items3 = response.getItems();
                        if (items3 != null) {
                            items3.removeAll(arrayList);
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2.flo.ha.c2l1", "prneres1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                String eventType = flow.getEventType();
                c2VariableStore.getClass();
                C2VariableStore.LIZIZ(eventType);
                C2VariableStore.LIZLLL(response.size(), flow.getEventType());
            }
        });
        if (c2Config.LIZLLL) {
            Il1(new C2RecTidyAwemeHandler() { // from class: X.1BHD
                @Override // com.ss.android.ugc.aweme.c2feed.flow.handler.C2RecTidyAwemeHandler
                public final void LIZ(C0MEF tidyNewData) {
                    Intrinsics.checkNotNullParameter(tidyNewData, "tidyNewData");
                    this.e.H.setValue(tidyNewData);
                }
            });
        }
        this.V = new C1BHF() { // from class: X.1BH8
            @Override // X.InterfaceC1291400jbL
            /* renamed from: LIZ */
            public final void LIZIZ(C1BH6 request, C1231910i3O chunkData) {
                List<Aweme> items;
                FeedItemList feedItemList;
                Object next;
                C2RecTidyAwemeHandler c2RecTidyAwemeHandler;
                List<Aweme> items2;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(chunkData, "chunkData");
                this.a.H.setValue(new C0MEF(request.k, chunkData.LJ, chunkData.LIZ()));
                if (((Boolean) C2ChunkAutoRetryExp.LIZ.getValue()).booleanValue()) {
                    FeedItemList feedItemList2 = chunkData.LIZLLL;
                    String imprId = null;
                    if (feedItemList2 != null && (items = feedItemList2.getItems()) != null && !items.isEmpty() && ((feedItemList = chunkData.LJ) == null || (items2 = feedItemList.getItems()) == null || items2.isEmpty())) {
                        Iterator it = ((ArrayList) this.a.C).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C2RecTidyAwemeHandler) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next instanceof C2RecTidyAwemeHandler) {
                            c2RecTidyAwemeHandler = (C2RecTidyAwemeHandler) next;
                        } else {
                            c2RecTidyAwemeHandler = null;
                        }
                        FeedItemList feedItemList3 = chunkData.LIZLLL;
                        Intrinsics.checkNotNull(feedItemList3);
                        String requestId = feedItemList3.getRequestId();
                        if (requestId == null) {
                            LogPbBean logPb = feedItemList3.getLogPb();
                            if (logPb != null) {
                                imprId = logPb.getImprId();
                            }
                            requestId = imprId;
                        }
                        C1BH6 request2 = C1BH6.LIZ(request, requestId, feedItemList3.firstItemIds, feedItemList3.getProvider());
                        if (c2RecTidyAwemeHandler != null) {
                            Intrinsics.checkNotNullParameter(request2, "request");
                            c2RecTidyAwemeHandler.LIZIZ(request2, true, 0);
                        }
                    }
                }
                C2ImageRequestOpt.LIZ.getClass();
                if (C2ImageRequestOpt.LIZ()) {
                    ((C2CoverPreloadHandlerV2) this.a.S.getValue()).LIZIZ(request, chunkData);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final /* bridge */ /* synthetic */ void Ul1(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, Object obj) {
        Ul1((C1BH6) interfaceC551120Lch, c2FeedAbsFlow, (FeedItemList) obj);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow
    /* renamed from: fm1 */
    public final void Ul1(C1BH6 requestParams, C2FeedAbsFlow flow, FeedItemList response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Ul1(requestParams, flow, response);
        C0ME3 c0me3 = this.R;
        if (c0me3 != null) {
            LayoutStrategy layoutStrategy = c0me3.getArguments().LIZ.LIZ.LJI.LIZJ;
            List<Aweme> items = response.getItems();
            if (items == null) {
                items = CollectionsKt__CollectionsKt.emptyList();
            }
            response.setItems(layoutStrategy.LIZ(items));
        }
    }
}
