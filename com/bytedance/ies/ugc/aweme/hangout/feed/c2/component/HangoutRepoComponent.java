package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C02TX;
import X.C03HO;
import X.C14LA;
import X.C14LB;
import X.C1B4T;
import X.C1B8J;
import X.C20292414Ln;
import X.C20293114Lu;
import X.InterfaceC552180LeP;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutColdStartPlaceholderAB;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutFeedHistoryManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponseKt;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.InitFetchAction;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class HangoutRepoComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 16));

    public final void LJJIIJZLJL(C20292414Ln c20292414Ln) {
        if (LJIILIIL().getArguments().LIZ.LIZIZ.LIZJ.LIZLLL) {
            c20292414Ln.Hl1(InitFetchAction.RefreshByCacheReq);
        } else {
            if (!LJIILIIL().getArguments().LIZ.LIZIZ.LIZJ.LJ) {
                return;
            }
            c20292414Ln.Hl1(InitFetchAction.LoadMore);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B4T c1b4tVl0 = LJIILIIL().vl0();
        if (c1b4tVl0 instanceof C20292414Ln) {
            C20292414Ln c2Flow = (C20292414Ln) c1b4tVl0;
            Fragment fragment = LJIILIIL().getFragment();
            HangoutRepoComponent$onViewCreated$1$1 hangoutRepoComponent$onViewCreated$1$1 = new HangoutRepoComponent$onViewCreated$1$1(this);
            Intrinsics.checkNotNullParameter(c2Flow, "c2Flow");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            List<? extends Aweme> list = HangoutFeedHistoryManager.LJIIJ;
            HangoutFeedHistoryManager.LJIIJ = null;
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (HangoutColdStartPlaceholderAB.LIZ.getType() == 1 && HangoutUtilsKt.LIZ().contains("hangout_feed_history")) {
                    LJJIIJZLJL(c2Flow);
                    HangoutFeedRequestParam.Companion.getClass();
                    HangoutFeedRequestParam hangoutFeedRequestParam = new HangoutFeedRequestParam();
                    hangoutFeedRequestParam.sourceType(6);
                    hangoutFeedRequestParam.updateNetFlag(false);
                    if (C2CommonParamExp.LIZ()) {
                        hangoutFeedRequestParam.addUseCacheType(2);
                    }
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(c2Flow), new C14LA(CoroutineExceptionHandler.Key, hangoutFeedRequestParam), null, new HangoutRepoComponent$tryLoadHistory$1$1(hangoutFeedRequestParam, c2Flow, this, null), 2, null);
                }
            } else {
                LogLevel logLevel = LogLevel.VERBOSE;
                hangoutRepoComponent$onViewCreated$1$1.invoke(c2Flow);
                HangoutFeedRequestParam.Companion.getClass();
                HangoutFeedRequestParam hangoutFeedRequestParam2 = new HangoutFeedRequestParam();
                hangoutFeedRequestParam2.sourceType(6);
                hangoutFeedRequestParam2.updateNetFlag(false);
                if (C2CommonParamExp.LIZ()) {
                    hangoutFeedRequestParam2.addUseCacheType(2);
                }
                hangoutFeedRequestParam2.setWidgetCache(true);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(c2Flow), new C14LB(CoroutineExceptionHandler.Key, hangoutFeedRequestParam2), null, new HangoutWidgetRepoComponent$loadWidgetData$2$1(hangoutFeedRequestParam2, list, c2Flow, (C20293114Lu) CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, fragment), null), 2, null);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                BaseDataFlowViewModel.this.n.observe(fragment, new C03HO(new ALambdaS909S0100000_25(booleanRef, 21)));
                BaseDataFlowViewModel.this.j.observe(fragment, new C03HO(new ALambdaS909S0100000_25(booleanRef, 22)));
                c2Flow.Ql1(new ALambdaS474S0200000_1(booleanRef, (Ref.BooleanRef) list, (List<? extends Aweme>) 6));
            }
            final Fragment fragment2 = LJIILIIL().getFragment();
            c2Flow.Il1(new InterfaceC552180LeP<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX>(fragment2) { // from class: X.14LX
                public final boolean a;
                public final C20293114Lu b;
                public int c;
                public int d;
                public final List<Aweme> e;
                public final Function1<Aweme, Boolean> f;

                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                {
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    this.a = true;
                    this.b = (C20293114Lu) CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, fragment2);
                    this.e = new ArrayList();
                    this.f = HangoutFeedListResponseKt.LIZIZ;
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                    C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, HangoutFeedListResponse hangoutFeedListResponse) {
                    C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
                }

                /* JADX WARN: Removed duplicated region for block: B:80:0x018e  */
                @Override // X.InterfaceC552180LeP
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void processNewResponse(com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse r23, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow r24, X.InterfaceC551120Lch r25) {
                    /*
                        Method dump skipped, instructions count: 629
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C14LX.processNewResponse(java.lang.Object, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.0Lch):void");
                }
            });
            c2Flow.Il1(new InterfaceC552180LeP<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX>() { // from class: X.14LZ
                public Integer a;

                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list2) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
                    HangoutFeedRequestParam param = (HangoutFeedRequestParam) interfaceC551120Lch;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(param, "param");
                    C551130Lci.LIZIZ(flow, param);
                    if (param.getPullType() == HangoutFeedRequestParam.PullType.REFRESH) {
                        this.a = null;
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch requestParams, C2FeedAbsFlow flow, HangoutFeedListResponse hangoutFeedListResponse) throws JSONException {
                    List<Aweme> feedList;
                    FeedEventCardInfo feedEventCardInfo;
                    String str;
                    FeedEventCardInfo feedEventCardInfo2;
                    FeedCardTemplateInfo feedCardTemplateInfo;
                    String str2;
                    FeedEventCardInfo feedEventCardInfo3;
                    FeedCardTemplateInfo feedCardTemplateInfo2;
                    HangoutFeedListResponse hangoutFeedListResponse2 = hangoutFeedListResponse;
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    C551130Lci.LIZ(flow, requestParams);
                    if (hangoutFeedListResponse2 != null && (feedList = hangoutFeedListResponse2.getFeedList()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : feedList) {
                            Aweme aweme = (Aweme) obj;
                            if (aweme.getAwemeType() == 145 || HangoutUtilsKt.LIZJ(aweme)) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Aweme aweme2 = (Aweme) it.next();
                            String str3 = null;
                            if (aweme2 != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null && (str = feedEventCardInfo.schema) != null && str.length() != 0 && aweme2 != null && (feedEventCardInfo2 = aweme2.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) != null && (str2 = feedCardTemplateInfo.serverData) != null && str2.length() != 0) {
                                String str4 = feedEventCardInfo.schema;
                                JSONObject jSONObject = new JSONObject();
                                if (aweme2 != null && (feedEventCardInfo3 = aweme2.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null) {
                                    str3 = feedCardTemplateInfo2.serverData;
                                }
                                jSONObject.put("server_data", str3);
                                Schedulers.io().scheduleDirect(new RunnableC2124308Du(str4, jSONObject));
                            }
                        }
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void processNewResponse(HangoutFeedListResponse hangoutFeedListResponse, C2FeedAbsFlow flow, InterfaceC551120Lch requestParams) {
                    int size;
                    Integer numValueOf;
                    HangoutFeedListResponse response = hangoutFeedListResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    C551130Lci.LIZJ(flow, requestParams);
                    ArrayList arrayList = new ArrayList();
                    int size2 = 0;
                    try {
                        List<Aweme> feedList = response.getFeedList();
                        if (feedList != null) {
                            int i = 0;
                            for (Object obj : feedList) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                Aweme aweme = (Aweme) obj;
                                if (aweme.getAwemeType() == 145 || HangoutUtilsKt.LIZJ(aweme)) {
                                    Integer num = this.a;
                                    if (num != null) {
                                        if ((i - arrayList.size()) - num.intValue() < 6) {
                                            arrayList.add(aweme);
                                        } else {
                                            this.a = Integer.valueOf(i - arrayList.size());
                                        }
                                        num.intValue();
                                    } else {
                                        this.a = Integer.valueOf(i);
                                    }
                                }
                                i = i2;
                            }
                        }
                        Integer num2 = this.a;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            List<Aweme> feedList2 = response.getFeedList();
                            if (feedList2 != null) {
                                size = feedList2.size();
                            } else {
                                size = 0;
                            }
                            int size3 = ((size - arrayList.size()) - iIntValue) - 1;
                            if (size3 >= 6) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf(-size3);
                            }
                            this.a = numValueOf;
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Aweme aweme2 = (Aweme) it.next();
                                String aid = aweme2.getAid();
                                if (aid == null || aid.length() == 0) {
                                    aweme2.setAid(String.valueOf(aweme2.hashCode()));
                                }
                            }
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Aweme aweme3 = (Aweme) it2.next();
                                IC2CardService.LIZ.getClass();
                                IC2CardService.Companion.LIZ().LJIIIIZZ(aweme3, flow.getEventType());
                            }
                            List<Aweme> feedList3 = response.getFeedList();
                            if (feedList3 != null) {
                                feedList3.removeAll(arrayList);
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.f.c2.flo.ha.han19", "prneres1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                    String eventType = flow.getEventType();
                    c2VariableStore.getClass();
                    C2VariableStore.LIZIZ(eventType);
                    String eventType2 = flow.getEventType();
                    List<Aweme> feedList4 = response.getFeedList();
                    if (feedList4 != null) {
                        size2 = feedList4.size();
                    }
                    C2VariableStore.LIZLLL(size2, eventType2);
                }
            });
        }
    }
}
