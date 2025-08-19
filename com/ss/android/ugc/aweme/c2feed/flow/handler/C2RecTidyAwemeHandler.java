package com.ss.android.ugc.aweme.c2feed.flow.handler;

import X.C0MEF;
import X.C1BH6;
import X.C407720Frz;
import X.C551130Lci;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.flow.handler.C2RecTidyAwemeHandler;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public class C2RecTidyAwemeHandler implements InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(473));
    public final String b = "homepage_square";
    public int c;
    public long d;

    public void LIZ(C0MEF tidyNewData) {
        Intrinsics.checkNotNullParameter(tidyNewData, "tidyNewData");
    }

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
    public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, FeedItemList feedItemList) {
        C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    public final void LIZIZ(final C1BH6 requestParams, final boolean z, final int i) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (i >= 3) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Task.callInBackground(new Callable() { // from class: X.0i3P
            /* JADX WARN: Type inference failed for: r0v80, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Exception, java.lang.Throwable] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                FeedItemList feedItemList;
                String imprId;
                LogPbBean logPb;
                LogPbBean logPb2;
                String str;
                LogPbBean logPb3;
                String imprId2;
                String str2;
                List<Aweme> items;
                int i2;
                List<Aweme> items2;
                try {
                    SsResponse<FeedItemList> ssResponseExecute = C1BH7.LIZJ((C2RecommendApi) this.a.a.getValue(), requestParams, this.a.b).execute();
                    C555740Lk9.LIZ(requestParams, ssResponseExecute);
                    objectRef.element = ssResponseExecute.body();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.flo.ha.C2RecTidyAwemeHandler$updateAwemeList$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    objectRef2.element = e;
                    if (!z) {
                        this.a.LIZIZ(requestParams, false, i + 1);
                    }
                }
                FeedItemList feedItemList2 = objectRef.element;
                String str3 = "";
                Integer numValueOf = null;
                if ((feedItemList2 == null || (imprId = feedItemList2.getRequestId()) == null) && ((feedItemList = objectRef.element) == null || (logPb = feedItemList.getLogPb()) == null || (imprId = logPb.getImprId()) == null)) {
                    imprId = "";
                }
                FeedItemList feedItemList3 = objectRef.element;
                if (feedItemList3 != null && (items2 = feedItemList3.getItems()) != null) {
                    for (Aweme aweme : items2) {
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        if (iAwemeServiceLJIJI != null) {
                            iAwemeServiceLJIJI.LLIIIZ(aweme);
                        }
                        aweme.setRequestId(imprId);
                    }
                }
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                FeedItemList feedItemList4 = objectRef.element;
                if (feedItemList4 != null) {
                    logPb2 = feedItemList4.getLogPb();
                } else {
                    logPb2 = null;
                }
                c882420Ycn.LJII(logPb2, imprId);
                final HashMap map = new HashMap();
                if (objectRef.element != null) {
                    if (z) {
                        str2 = "chunk_retry_success";
                    } else {
                        str2 = "outer_update_success";
                    }
                    map.put("action", str2);
                    map.put("cost_time", String.valueOf(System.currentTimeMillis() - this.a.d));
                    map.put("need_update_count", String.valueOf(this.a.c));
                    FeedItemList feedItemList5 = objectRef.element;
                    if (feedItemList5 != null && (items = feedItemList5.getItems()) != null) {
                        Iterator<T> it = items.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            FallCardStruct fallCardStruct = ((Aweme) it.next()).fallCardStruct;
                            if (fallCardStruct != null && fallCardStruct.isTidy) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            i3 += i2 ^ 1;
                        }
                        numValueOf = Integer.valueOf(i3);
                    }
                    map.put("updated_count", String.valueOf(numValueOf));
                } else {
                    if (z) {
                        str = "chunk_retry_fail";
                    } else {
                        str = "outer_update_fail";
                    }
                    map.put("action", str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error:");
                    Throwable th = objectRef2.element;
                    Intrinsics.checkNotNull(th);
                    sb.append(Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName());
                    sb.append(", sub_status: ");
                    sb.append(C2178211A6m.LIZ(objectRef2.element));
                    map.put("error_msg", StringBuilderCache.release(sb));
                }
                FeedItemList feedItemList6 = objectRef.element;
                if (feedItemList6 != null && (logPb3 = feedItemList6.getLogPb()) != null && (imprId2 = logPb3.getImprId()) != null) {
                    str3 = imprId2;
                }
                map.put("impr_id", str3);
                final C2RecTidyAwemeHandler c2RecTidyAwemeHandler = this.a;
                final C1BH6 c1bh6 = requestParams;
                final Ref.ObjectRef<FeedItemList> objectRef3 = objectRef;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0i3Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2RecTidyAwemeHandler.LIZ(new C0MEF(c1bh6.k, objectRef3.element, map));
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC552180LeP
    public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
        List<Aweme> items;
        int size;
        FeedItemList response = feedItemList;
        C1BH6 requestParams = (C1BH6) interfaceC551120Lch;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Boolean bool = requestParams.T;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(requestParams.N, bool2) && (items = response.getItems()) != null) {
            if ((items instanceof Collection) && items.isEmpty()) {
                return;
            }
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                FallCardStruct fallCardStruct = ((Aweme) it.next()).fallCardStruct;
                if (fallCardStruct != null && fallCardStruct.isTidy) {
                    List<Aweme> items2 = response.getItems();
                    if (items2 != null) {
                        Iterator<T> it2 = items2.iterator();
                        while (it2.hasNext()) {
                            ((Aweme) it2.next()).putOtherParams("pre_item_from", response.getProvider());
                        }
                    }
                    String requestId = response.getRequestId();
                    if (requestId == null) {
                        LogPbBean logPb = response.getLogPb();
                        if (logPb != null) {
                            requestId = logPb.getImprId();
                        } else {
                            requestId = null;
                        }
                    }
                    C1BH6 c1bh6LIZ = C1BH6.LIZ(requestParams, requestId, response.firstItemIds, response.getProvider());
                    this.d = System.currentTimeMillis();
                    List<Aweme> items3 = response.getItems();
                    if (items3 != null) {
                        size = items3.size();
                    } else {
                        size = 0;
                    }
                    this.c = size;
                    LIZIZ(c1bh6LIZ, false, 0);
                    return;
                }
            }
        }
    }
}
