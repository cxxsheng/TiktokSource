package com.ss.android.ugc.aweme.detail.model;

import X.C0Z3G;
import X.C1321460kNp;
import X.C888750Yn0;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DetailSearchLynxUserModel extends C0Z3G<Aweme, BatchDetailList> {
    public int pageType = 9;
    public final Lazy mAwemeService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(179));
    public final Lazy mRequestIdService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(180));
    public Aweme firstLiveAweme = C1321460kNp.LIZ;

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> items;
        BatchDetailList batchDetailList = (BatchDetailList) this.mData;
        if (batchDetailList == null || (items = batchDetailList.getItems()) == null) {
            return new ArrayList();
        }
        return items;
    }

    public DetailSearchLynxUserModel() {
        C1321460kNp.LIZ = null;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 4) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final String str = (String) params[1];
        final String str2 = (String) params[2];
        final String str3 = (String) params[3];
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.detail.model.DetailSearchLynxUserModel.refreshList.1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str4 = str;
                String str5 = str2;
                String str6 = str3;
                DetailFeedManager.LIZ.getClass();
                return DetailFeedManager.LIZ().queryBatchAweme(str4, str5, str6, null);
            }
        }, ThreadPoolHelper.getIOExecutor()).continueWith(new C888750Yn0(this.mHandler, 0));
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!checkParams(Arrays.copyOf(params, params.length))) {
            return false;
        }
        if (needCheckEmptyForQueryType() && isDataEmpty()) {
            iIntValue = 1;
        } else {
            Object obj = params[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) obj).intValue();
        }
        this.mListQueryType = iIntValue;
        if (iIntValue == 1) {
            this.mIsLoading = true;
            refreshList(Arrays.copyOf(params, params.length));
        }
        if (this.mListQueryType != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.ss.android.ugc.aweme.detail.model.BatchDetailList, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        ?? r11 = (BatchDetailList) obj;
        super.handleData(r11);
        String imprId = null;
        if (r11 != 0) {
            List<Aweme> items = r11.getItems();
            int i = 0;
            if (items != null && !items.isEmpty()) {
                String requestId = r11.getRequestId();
                if (requestId != null && requestId.length() != 0) {
                    imprId = r11.getRequestId();
                } else {
                    LogPbBean logPbBean = r11.getLogPbBean();
                    if (logPbBean != null) {
                        imprId = logPbBean.getImprId();
                    }
                }
                Aweme aweme = this.firstLiveAweme;
                if (aweme != null) {
                    items.add(0, aweme);
                }
                for (Object obj2 : items) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) obj2;
                    Aweme awemeLLIIIZ = ((IAwemeService) this.mAwemeService$delegate.getValue()).LLIIIZ(aweme2);
                    IRequestIdService iRequestIdService = (IRequestIdService) this.mRequestIdService$delegate.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme2.getAid());
                    sb.append(this.pageType);
                    iRequestIdService.LIZJ(i, StringBuilderCache.release(sb), imprId);
                    List<Aweme> items2 = r11.getItems();
                    Intrinsics.checkNotNull(items2);
                    items2.set(i, awemeLLIIIZ);
                    i = i2;
                }
                this.mData = r11;
                r11.setItems(items);
            }
        }
    }
}
