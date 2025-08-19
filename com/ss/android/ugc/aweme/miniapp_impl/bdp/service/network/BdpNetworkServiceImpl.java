package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.network;

import X.C19885012kP;
import X.C1C4H;
import Y.ARunnableS348S0100000_12;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.serviceapi.defaults.network.BdpCancelExecutor;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest;
import com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.lang.ref.WeakReference;

/* loaded from: classes35.dex */
public final class BdpNetworkServiceImpl extends C1C4H {

    public class a implements BdpCancelExecutor {
        public final /* synthetic */ WeakReference LIZ;

        @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpCancelExecutor
        public final void doCancel() {
            Call call = (Call) this.LIZ.get();
            if (call != null) {
                call.cancel();
            }
        }

        public a(WeakReference weakReference) {
            this.LIZ = weakReference;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final Pair<String, String> getDyeRequestTagHeader(final boolean z) {
        return BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.network.BdpNetworkServiceImpl.2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !z ? 1 : 0;
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final void observeNetworkState(Observer<kotlin.Pair<Integer, Integer>> observer) {
        BdpPool.runOnMain(new ARunnableS348S0100000_12(observer, 0));
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final void removeObserveNetworkState(Observer<kotlin.Pair<Integer, Integer>> observer) {
        BdpPool.runOnMain(new ARunnableS348S0100000_12(observer, 1));
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final IBdpHostNetCall newCall(BdpHostRequest bdpHostRequest) {
        if (TextUtils.equals("raw", bdpHostRequest.getHeaders().getHeaderString("bdp_ttnet_request_type"))) {
            return new C19885012kP(bdpHostRequest);
        }
        return new BdpAwemeRetrofitCall(bdpHostRequest);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final Pair<String, String> getDyeRequestTagHeader(final boolean z, final boolean z2) {
        return BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.network.BdpNetworkServiceImpl.3
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public boolean markAsNewUser() {
                return z2;
            }

            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !z ? 1 : 0;
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0418 A[Catch: all -> 0x0421, TRY_LEAVE, TryCatch #1 {all -> 0x0421, blocks: (B:130:0x040c, B:132:0x0418), top: B:145:0x040c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x034e A[Catch: CronetIOException -> 0x03bc, HttpResponseException -> 0x03be, Exception -> 0x03c1, TRY_ENTER, TryCatch #21 {Exception -> 0x03c1, blocks: (B:85:0x0336, B:87:0x034e, B:89:0x0354, B:91:0x0359, B:93:0x0361, B:95:0x0386, B:97:0x038c, B:99:0x0391, B:101:0x0399), top: B:165:0x0336 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0386 A[Catch: CronetIOException -> 0x03bc, HttpResponseException -> 0x03be, Exception -> 0x03c1, TryCatch #21 {Exception -> 0x03c1, blocks: (B:85:0x0336, B:87:0x034e, B:89:0x0354, B:91:0x0359, B:93:0x0361, B:95:0x0386, B:97:0x038c, B:99:0x0391, B:101:0x0399), top: B:165:0x0336 }] */
    @Override // X.C1C4H, com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.serviceapi.defaults.network.BdpResponse request(android.content.Context r31, com.bytedance.bdp.serviceapi.defaults.network.BdpRequest r32) {
        /*
            Method dump skipped, instructions count: 1268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.network.BdpNetworkServiceImpl.request(android.content.Context, com.bytedance.bdp.serviceapi.defaults.network.BdpRequest):com.bytedance.bdp.serviceapi.defaults.network.BdpResponse");
    }
}
