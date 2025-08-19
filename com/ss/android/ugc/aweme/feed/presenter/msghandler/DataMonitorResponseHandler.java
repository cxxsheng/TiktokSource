package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020680cYh;
import X.C1020750cYo;
import X.C1020890cZ2;
import X.C1020900cZ3;
import X.C1023220ccn;
import X.C1240930iHw;
import X.C1255200iex;
import X.C1699250uDA;
import X.C704302iE;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1024010ce4;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.consumption.MonitorError;
import com.ss.android.ugc.aweme.feed.experiment.AwemeFeedRespDrillExp;
import com.ss.android.ugc.aweme.feed.experiment.DowngradeDrillExp;
import com.ss.android.ugc.aweme.feed.helper.FeedRequestEventData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.presenter.FeedErrorList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillServiceImpl;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class DataMonitorResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public final String TAG;
    public final Lazy feedDataHandleStream$delegate;
    public final Fragment fragment;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    private final InterfaceC1024010ce4 getFeedDataHandleStream() {
        return (InterfaceC1024010ce4) this.feedDataHandleStream$delegate.getValue();
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public DataMonitorResponseHandler(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.TAG = "FeedFetchModel";
        this.feedDataHandleStream$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(557));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.msghandler.DataMonitorResponseHandler$handle$3", f = "DataMonitorResponseHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.msghandler.DataMonitorResponseHandler$handle$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FeedItemList $data;
        public final /* synthetic */ boolean $isDatNull;
        public final /* synthetic */ boolean $isDataEmpty;
        public final /* synthetic */ boolean $isItemsEmpty;
        public final /* synthetic */ boolean $isLogPbNull;
        public final /* synthetic */ int $listQueryType;
        public final /* synthetic */ List<Aweme> $newItems;
        public final /* synthetic */ C1020750cYo<FeedItemList> $response;
        public int label;
        public final /* synthetic */ DataMonitorResponseHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(FeedItemList feedItemList, DataMonitorResponseHandler dataMonitorResponseHandler, C1020750cYo<FeedItemList> c1020750cYo, boolean z, int i, boolean z2, boolean z3, boolean z4, List<Aweme> list, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$data = feedItemList;
            this.this$0 = dataMonitorResponseHandler;
            this.$response = c1020750cYo;
            this.$isLogPbNull = z;
            this.$listQueryType = i;
            this.$isDataEmpty = z2;
            this.$isDatNull = z3;
            this.$isItemsEmpty = z4;
            this.$newItems = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$data, this.this$0, this.$response, this.$isLogPbNull, this.$listQueryType, this.$isDataEmpty, this.$isDatNull, this.$isItemsEmpty, this.$newItems, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            String imprId;
            String imprId2;
            String string;
            List<Aweme> items;
            Aweme aweme;
            String str;
            Context context;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i = 0;
                String str2 = "";
                if (this.$data != null) {
                    if (((Boolean) AwemeFeedRespDrillExp.LIZ.getValue()).booleanValue() && (items = this.$data.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (str = aweme.testForBreakerStr) != null && (context = this.this$0.getFragment().getContext()) != null) {
                        PublishDrillServiceImpl.LIZJ().LIZ(context, str);
                    }
                    Fragment fragment = this.this$0.getFragment();
                    C1020750cYo<FeedItemList> response = this.$response;
                    Intrinsics.checkNotNullParameter(response, "response");
                    FeedRequestEventData.Companion.getClass();
                    FeedRequestEventData feedRequestEventDataLIZ = C1020680cYh.LIZ(response);
                    Bundle bundle = response.LIZJ;
                    if (bundle != null) {
                        string = bundle.getString("resp_source");
                    } else {
                        string = null;
                    }
                    C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("monitorResponse resp source =");
                    sb.append(string);
                    sb.append(" requestEventData = ");
                    sb.append(feedRequestEventDataLIZ);
                    c1240930iHw.i("FeedFetchModelMonitor", StringBuilderCache.release(sb));
                    if (feedRequestEventDataLIZ != null) {
                        FeedItemList feedItemList = response.LIZ;
                        HashMap<String, String> extraMap = feedRequestEventDataLIZ.toExtraMap();
                        if (feedItemList == null) {
                            FeedErrorList feedErrorList = C1023220ccn.LIZ;
                            MonitorError monitorError = MonitorError.RESPONSE_IS_NULL;
                            C1023220ccn.LIZ(monitorError.getCode(), "error_type_resp", -1, monitorError.getMessage(), null, null, extraMap, 176);
                        } else {
                            String str3 = feedItemList.status_msg;
                            if (str3 == null) {
                                str3 = "";
                            }
                            extraMap.put("exception_msg", str3);
                            extraMap.put("resp_size", String.valueOf(feedItemList.size()));
                            extraMap.put("has_more", String.valueOf(feedItemList.getHasMore()));
                            int i2 = feedItemList.status_code;
                            String str4 = feedItemList.status_msg;
                            if (str4 == null) {
                                str4 = "";
                            }
                            String provider = feedItemList.getProvider();
                            C1020890cZ2.LIZ.getClass();
                            String imprId3 = C1020890cZ2.LIZ(response);
                            if (i2 != 0) {
                                if (fragment != null) {
                                    C1255200iex c1255200iex = C1255200iex.LIZ;
                                    FragmentActivity activity = fragment.getActivity();
                                    c1255200iex.getClass();
                                    C1255200iex.LIZIZ(activity, 1001, "status_code != 0");
                                }
                                FeedErrorList feedErrorList2 = C1023220ccn.LIZ;
                                int code = MonitorError.STATUS_CODE_ERROR.getCode();
                                Intrinsics.checkNotNull(provider);
                                C1023220ccn.LIZ(code, "error_type_resp", i2, str4, provider, imprId3, extraMap, 128);
                            } else if (feedItemList.getHasMore() != 1) {
                                if (fragment != null) {
                                    C1255200iex c1255200iex2 = C1255200iex.LIZ;
                                    FragmentActivity activity2 = fragment.getActivity();
                                    c1255200iex2.getClass();
                                    C1255200iex.LIZIZ(activity2, 1003, "response.hasMore != 1");
                                }
                                FeedErrorList feedErrorList3 = C1023220ccn.LIZ;
                                int code2 = MonitorError.LONG_VIDEO_HAS_MORE_IS_ZERO_ERROR.getCode();
                                Intrinsics.checkNotNull(provider);
                                C1023220ccn.LIZ(code2, "error_type_resp", 0, str4, provider, imprId3, extraMap, 128);
                            } else if (feedItemList.size() == 0) {
                                if (fragment != null) {
                                    C1255200iex c1255200iex3 = C1255200iex.LIZ;
                                    FragmentActivity activity3 = fragment.getActivity();
                                    c1255200iex3.getClass();
                                    C1255200iex.LIZIZ(activity3, 1002, "items.isNullOrEmpty");
                                }
                                FeedErrorList feedErrorList4 = C1023220ccn.LIZ;
                                int code3 = MonitorError.EMPTY_LIST_ERROR.getCode();
                                Intrinsics.checkNotNull(provider);
                                C1023220ccn.LIZ(code3, "error_type_resp", 0, str4, provider, imprId3, extraMap, 128);
                            } else if (((Boolean) DowngradeDrillExp.LIZ.getValue()).booleanValue()) {
                                C1020900cZ3 c1020900cZ3 = C1020900cZ3.LIZ;
                                Intrinsics.checkNotNull(provider);
                                c1020900cZ3.getClass();
                                Intrinsics.checkNotNullParameter(imprId3, "imprId");
                                Intrinsics.checkNotNullParameter(provider, "provider");
                                C704302iE c704302iE = C1020900cZ3.LIZLLL;
                                KProperty<Object>[] kPropertyArr = C1020900cZ3.LIZIZ;
                                if (((Boolean) c704302iE.LIZ(kPropertyArr[0])).booleanValue()) {
                                    FeedErrorList feedErrorList5 = C1023220ccn.LIZ;
                                    MonitorError monitorError2 = MonitorError.SUCCESS;
                                    C1023220ccn.LIZ(monitorError2.getCode(), "error_type_demotion", 0, monitorError2.getMessage(), provider, imprId3, null, 192);
                                } else if (Intrinsics.areEqual(provider, "mock_sati")) {
                                    int i3 = C1020900cZ3.LIZJ + 1;
                                    C1020900cZ3.LIZJ = i3;
                                    if (i3 < 3) {
                                        FeedErrorList feedErrorList6 = C1023220ccn.LIZ;
                                        MonitorError monitorError3 = MonitorError.DEMOTION_ERROR;
                                        C1023220ccn.LIZ(monitorError3.getCode(), "error_type_demotion", 0, monitorError3.getMessage(), provider, imprId3, null, 192);
                                    } else {
                                        c704302iE.LIZIZ(c1020900cZ3, kPropertyArr[0], Boolean.TRUE);
                                        Ensure.ensureNotReachHere(new RuntimeException("demotion_failure"), "try three time but all fail");
                                        FeedErrorList feedErrorList7 = C1023220ccn.LIZ;
                                        MonitorError monitorError4 = MonitorError.SUCCESS;
                                        C1023220ccn.LIZ(monitorError4.getCode(), "error_type_demotion", 0, monitorError4.getMessage(), provider, imprId3, null, 192);
                                    }
                                } else if (Intrinsics.areEqual(provider, "personal_id")) {
                                    c704302iE.LIZIZ(c1020900cZ3, kPropertyArr[0], Boolean.TRUE);
                                    FeedErrorList feedErrorList8 = C1023220ccn.LIZ;
                                    MonitorError monitorError5 = MonitorError.SUCCESS;
                                    C1023220ccn.LIZ(monitorError5.getCode(), "error_type_demotion", 0, monitorError5.getMessage(), provider, imprId3, null, 192);
                                } else {
                                    Ensure.ensureNotReachHere(new RuntimeException("demotion_failure"), "try three time but all fail");
                                    c704302iE.LIZIZ(c1020900cZ3, kPropertyArr[0], Boolean.TRUE);
                                    FeedErrorList feedErrorList9 = C1023220ccn.LIZ;
                                    MonitorError monitorError6 = MonitorError.SUCCESS;
                                    C1023220ccn.LIZ(monitorError6.getCode(), "error_type_demotion", 0, monitorError6.getMessage(), provider, imprId3, null, 192);
                                }
                            } else {
                                FeedErrorList feedErrorList10 = C1023220ccn.LIZ;
                                int code4 = MonitorError.SUCCESS.getCode();
                                Intrinsics.checkNotNull(provider);
                                C1023220ccn.LIZ(code4, "error_type_success", 0, str4, provider, imprId3, extraMap, 128);
                            }
                        }
                    }
                }
                if (this.$isLogPbNull) {
                    this.this$0.monitorDataListEmpty("-2", 3, this.$listQueryType);
                }
                if (this.$isDataEmpty) {
                    if (this.$isDatNull) {
                        this.this$0.monitorDataListEmpty(GeckoXAdapter.INVALID_BUCKET_ID, 2, this.$listQueryType);
                    }
                    if (this.$isItemsEmpty) {
                        DataMonitorResponseHandler dataMonitorResponseHandler = this.this$0;
                        FeedItemList feedItemList2 = this.$data;
                        Intrinsics.checkNotNull(feedItemList2);
                        LogPbBean logPb = feedItemList2.getLogPb();
                        if (logPb != null && (imprId2 = logPb.getImprId()) != null) {
                            str2 = imprId2;
                        }
                        dataMonitorResponseHandler.monitorDataListEmpty(str2, 4, this.$listQueryType);
                    }
                } else {
                    int size = this.$newItems.size();
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Aweme aweme2 = this.$newItems.get(i);
                        int iLIZIZ = C1699250uDA.LIZIZ(aweme2, true);
                        if (iLIZIZ != 0 && iLIZIZ != -1) {
                            FeedItemList feedItemList3 = this.$data;
                            Intrinsics.checkNotNull(feedItemList3);
                            if (feedItemList3.getLogPb() != null) {
                                DataMonitorResponseHandler dataMonitorResponseHandler2 = this.this$0;
                                FeedItemList feedItemList4 = this.$data;
                                Intrinsics.checkNotNull(feedItemList4);
                                LogPbBean logPb2 = feedItemList4.getLogPb();
                                if (logPb2 != null && (imprId = logPb2.getImprId()) != null) {
                                    str2 = imprId;
                                }
                                dataMonitorResponseHandler2.monitorAwemeStatus(str2, iLIZIZ, this.$listQueryType, aweme2);
                            }
                        }
                        i++;
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010e  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.DataMonitorResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void monitorDataListEmpty(String str, int i, int i2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("request_id", str);
            jSONObject.put("list_query_type", i2);
            CrashlyticsWrapper.log(4, this.TAG, "recommend_feed_data_empty : requestId = " + str + " , status = " + i + " , list_query_type = " + i2);
            ApmAgent.monitorStatusRate("recommend_feed_data_empty", i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.msg.dat35", "modliemp", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final void monitorAwemeStatus(String str, int i, int i2, Aweme aweme) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("request_id", str);
            jSONObject.put("list_query_type", i2);
            jSONObject.put("error_code", i);
            if (aweme != null) {
                jSONObject.put("aweme_id", aweme.getAid());
                if ((i == 1000021 || i == 1000022 || i == 1000023 || i == 1000024) && aweme.getMixInfo() != null) {
                    MixStruct mixInfo = aweme.getMixInfo();
                    Intrinsics.checkNotNull(mixInfo);
                    jSONObject.put("mix_id", mixInfo.mixId);
                }
            }
            CrashlyticsWrapper.log(4, this.TAG, "recommend_feed_aweme_error : " + jSONObject);
            ApmAgent.monitorStatusRate("recommend_feed_aweme_error", 0, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.msg.dat35", "moawsta", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
