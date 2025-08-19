package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.C20231413zB;
import X.InterfaceC410620Fwf;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class m extends AbstractC1023460cdB<LandingPageMiniAppInfo, LandingPageMiniAppListResponse> {
    public final int a;
    public final int b;
    public int c;
    public boolean d;
    public long e;
    public int f;
    public boolean g;
    public final ArrayList<LandingPageMiniAppInfo> h;

    public static final class b {
    }

    @Override // X.AbstractC1023460cdB
    public final List<LandingPageMiniAppInfo> getItems() {
        return this.h;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (!this.d && !this.g) {
            return false;
        }
        return true;
    }

    public static final class a implements InterfaceC410620Fwf {
        @Override // X.InterfaceC410620Fwf
        public final void onSuccess() {
        }

        public a() {
        }

        @Override // X.InterfaceC410620Fwf
        public final void onFailed(Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
            m mVar = m.this;
            C20231413zB.LJJII(mVar.e, mVar.b, "https://aweme.snssdk.com/aweme/v2/microapp/record/list/", -1, "", e, 2);
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (p0.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshList,offset = 0 ,count = 40, listType = ");
        sb.append(this.a);
        BdpLogger.d("MiniApp_ListModel", StringBuilderCache.release(sb));
        int i = this.a;
        this.e = System.currentTimeMillis();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new n(0, 0, i, this), 0);
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        LandingPageMiniAppListResponse landingPageMiniAppListResponse = (LandingPageMiniAppListResponse) obj;
        if (landingPageMiniAppListResponse != null && !CollectionUtils.isEmpty(landingPageMiniAppListResponse.getLandingPageMiniAppListData())) {
            C20231413zB.LJJII(this.e, this.b, "https://aweme.snssdk.com/aweme/v2/microapp/record/list/", Integer.valueOf(landingPageMiniAppListResponse.status_code), landingPageMiniAppListResponse.status_msg, null, 2);
            this.c = landingPageMiniAppListResponse.getServerOffset();
            this.f = landingPageMiniAppListResponse.getCloudGameOffset();
            this.g = landingPageMiniAppListResponse.getCloudGameHasMore();
            this.d = landingPageMiniAppListResponse.getHasMore();
            List<LandingPageMiniAppInfo> landingPageMiniAppListData = landingPageMiniAppListResponse.getLandingPageMiniAppListData();
            if (landingPageMiniAppListData != null) {
                if (this.mListQueryType == 1) {
                    this.h.clear();
                }
                this.h.addAll(landingPageMiniAppListData);
                return;
            }
            return;
        }
        BdpLogger.i("MiniApp_ListModel", "response data is null or empty");
        if (this.mListQueryType != 1) {
            return;
        }
        this.c = 0;
        this.d = false;
        this.f = 0;
        this.g = false;
        this.h.clear();
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreList,offset = ");
        sb.append(this.c);
        sb.append(" ,count = 40, listType = ");
        sb.append(this.a);
        BdpLogger.i("MiniApp_ListModel", StringBuilderCache.release(sb));
        if (!this.d) {
            this.c = -1;
        }
        if (!this.g) {
            this.f = -1;
        }
        int i = this.c;
        int i2 = this.f;
        int i3 = this.a;
        this.e = System.currentTimeMillis();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new n(i, i2, i3, this), 0);
    }

    public m(int i, int i2) {
        this.a = i;
        this.b = i2;
        addNotifyListener(new a());
        this.h = new ArrayList<>();
    }
}
