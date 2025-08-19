package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui;

import X.AbstractC1023460cdB;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.innerflow.di.IProductFlowCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.api.FeedProduct;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.api.FullProductFlowResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FullProductFlowModel extends AbstractC1023460cdB<Aweme, FullProductFlowResponse> {
    public IProductFlowCallback a;
    public final List<String> b;
    public int c;
    public Boolean d;
    public boolean e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((FullProductFlowResponse) t2).getCustomList();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (this.mData != 0 && Intrinsics.areEqual(this.d, Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL() {
        IProductFlowCallback iProductFlowCallback = this.a;
        if (iProductFlowCallback != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("filters", CollectionsKt___CollectionsKt.joinToString$default(this.b, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            linkedHashMap.put("cursor", "0");
            int i = this.c;
            this.c = i + 1;
            linkedHashMap.put("page_num", Integer.valueOf(i));
            iProductFlowCallback.getPromotionApi(1, linkedHashMap, new ALambdaS893S0100000_9(this, 133));
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.loadLatestList(Arrays.copyOf(params, params.length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        T t2 = this.mData;
        if (t2 != 0 && list != null) {
            ((FullProductFlowResponse) t2).setCustomList(list);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.api.FullProductFlowResponse] */
    public FullProductFlowModel(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = 1;
        this.d = Boolean.FALSE;
        ?? fullProductFlowResponse = new FullProductFlowResponse();
        ArrayList arrayList = new ArrayList();
        Aweme aweme = new Aweme();
        aweme.setAid("0");
        aweme.setAwemeType(157);
        arrayList.add(0, aweme);
        fullProductFlowResponse.setCustomList(arrayList);
        this.mData = fullProductFlowResponse;
        this.b = new ArrayList();
    }

    public final void LJIIJJI(Aweme aweme) {
        List<String> list = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getAwemeType());
        sb.append('_');
        sb.append(aweme.getAid());
        ((ArrayList) list).add(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IProductFlowCallback iProductFlowCallback = this.a;
        if (iProductFlowCallback != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cursor", "0");
            iProductFlowCallback.getPromotionApi(0, linkedHashMap, new ALambdaS893S0100000_9(this, 134));
        }
        this.d = Boolean.TRUE;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int size;
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("filters", CollectionsKt___CollectionsKt.joinToString$default(this.b, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        List<Aweme> items = getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        linkedHashMap.put("cursor", String.valueOf(Math.max(size - 1, 0)));
        int i = this.c;
        this.c = i + 1;
        linkedHashMap.put("page_num", Integer.valueOf(i));
        IProductFlowCallback iProductFlowCallback = this.a;
        if (iProductFlowCallback != null) {
            iProductFlowCallback.getPromotionApi(1, linkedHashMap, new ALambdaS893S0100000_9(this, 132));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.api.FullProductFlowResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        FeedProduct feedProduct;
        Object objCreateFailure;
        List<Aweme> customList;
        ?? r6 = (FullProductFlowResponse) obj;
        if (r6 != 0) {
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    if (this.mData == 0) {
                        this.mData = r6;
                        return;
                    }
                    List<FeedProduct> feedData = r6.getFeedData();
                    if (feedData == null || (customList = ((FullProductFlowResponse) this.mData).getCustomList()) == null) {
                        return;
                    }
                    Iterator<FeedProduct> it = feedData.iterator();
                    while (it.hasNext()) {
                        Aweme aweme = (Aweme) GsonProtectorUtils.fromJson(new Gson(), it.next().getAwemeString(), Aweme.class);
                        Intrinsics.checkNotNull(aweme);
                        LJIIJJI(aweme);
                        customList.add(aweme);
                    }
                    return;
                }
                return;
            }
            if (this.mData == 0 || !this.f) {
                this.mData = r6;
            }
            List<FeedProduct> anchorProducts = r6.getAnchorProducts();
            if (anchorProducts == null || (feedProduct = anchorProducts.get(0)) == null) {
                return;
            }
            try {
                ((FullProductFlowResponse) this.mData).getCustomList().add(0, (Aweme) new Gson().fromJson(feedProduct.getAwemeString(), Aweme.class));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ful4.ui.ful13", "hd", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }
}
