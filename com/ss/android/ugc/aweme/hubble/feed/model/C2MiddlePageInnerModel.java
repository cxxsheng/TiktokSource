package com.ss.android.ugc.aweme.hubble.feed.model;

import X.AbstractC1023460cdB;
import X.C0G0D;
import X.C1224760hrr;
import X.C1224800hrv;
import X.C1230240i0h;
import X.InterfaceC410620Fwf;
import Y.AConsumerS113S0100000_26;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.fe.method.feeds.pojo.FeedsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.network.HubbleSearchFeedApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS3S0210100_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class C2MiddlePageInnerModel extends AbstractC1023460cdB<Aweme, FeedsResponse> {
    public static int d;
    public int a;
    public int b;
    public final String c;

    @Override // X.AbstractC1023460cdB
    public final boolean isPreHasMore() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return C0G0D.LIZIZ(((FeedsResponse) this.mData).getList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedsResponse) t2).getHasMore()) {
            return true;
        }
        return false;
    }

    public final void LJIIZILJ() {
        this.mIsLoading = false;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                if (interfaceC410620Fwf != null) {
                    interfaceC410620Fwf.onFailed(new Exception());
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
        LJIILIIL(RequestType.LOAD_MORE);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILIIL(RequestType.REFRESH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2MiddlePageInnerModel(FeedsResponse data) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = data;
        List<Aweme> list = data.getList();
        if (list != null && (aweme = list.get(0)) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        this.c = aid;
    }

    public final Map<String, Object> LJIIJJI(RequestType requestType) {
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = C1224800hrv.LIZLLL;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("page_id", str);
        linkedHashMap.put("inner_offset", Integer.valueOf(this.b));
        linkedHashMap.put("offset", Integer.valueOf(C1224800hrv.LJFF));
        RequestType requestType2 = RequestType.REFRESH;
        int i2 = 2;
        if (requestType == requestType2) {
            i = 1;
        } else {
            i = 2;
        }
        linkedHashMap.put("pull_type", Integer.valueOf(i));
        linkedHashMap.put("inner_request", 1);
        linkedHashMap.put("inner_request_count", Integer.valueOf(this.a));
        linkedHashMap.put("request_count", Integer.valueOf(C1224800hrv.LJI));
        linkedHashMap.put("enter_inner_doc_id", String.valueOf(this.c));
        if (requestType == requestType2) {
            i2 = 1;
        }
        linkedHashMap.put("pull_type", Integer.valueOf(i2));
        linkedHashMap.put("inner_offset", Integer.valueOf(this.b));
        return linkedHashMap;
    }

    public final void LJIILIIL(RequestType requestType) {
        boolean z;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (requestType == RequestType.REFRESH) {
                z = true;
            } else {
                z = false;
            }
            Map<String, Object> extra = LJIIJJI(requestType);
            Intrinsics.checkNotNullParameter(extra, "extra");
            HubbleSearchFeedApi.LIZ.getClass();
            C1224760hrr.LIZIZ.getPageFeedV2(extra).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS3S0210100_26(jCurrentTimeMillis, this, z, requestType, 0), 28), new AConsumerS113S0100000_26(new ALambdaS3S0210100_26(jCurrentTimeMillis, z, this, requestType, 1), 28));
            this.a++;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.mo.C2MiddlePageInnerModel", "dore", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to refresh feeds ");
            sb.append(e.getMessage());
            C1230240i0h.LJ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(List<? extends Aweme> feeds, boolean z) {
        Intrinsics.checkNotNullParameter(feeds, "feeds");
        FeedsResponse data = getData();
        if (data != null) {
            this.mIsNewDataEmpty = C0G0D.LIZIZ(data.getList()).isEmpty();
            ((FeedsResponse) this.mData).setHasMore(z);
            C0G0D.LIZIZ(((FeedsResponse) this.mData).getList()).addAll(feeds);
        }
        this.mIsLoading = false;
        if (feeds.isEmpty() && z) {
            LJIIZILJ();
            return;
        }
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                if (interfaceC410620Fwf != null) {
                    interfaceC410620Fwf.onSuccess();
                }
            }
        }
    }
}
