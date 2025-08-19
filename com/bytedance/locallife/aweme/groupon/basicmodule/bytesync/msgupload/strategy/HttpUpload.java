package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy;

import X.C02HL;
import X.C0LSL;
import X.C0LSV;
import X.C0LSW;
import X.C547560LSt;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class HttpUpload implements C0LSW, NetworkStateManager.NetworkStateChangeListener, C0LSL {
    public final ISpecActUtil a = SpecActUtilImpl.LIZIZ();
    public final Random.Default b = Random.Default;
    public final CopyOnWriteArrayList<UploadRequest> c = new CopyOnWriteArrayList<>();

    public HttpUpload() {
        NetworkStateManager.getInstance().registerChangeListener(this);
    }

    @Override // X.C0LSL
    public final void LIZIZ(UploadRequest uploadRequest) {
        this.c.remove(uploadRequest);
    }

    @Override // X.C0LSW
    public final void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HttpUpload$coldStartUpload$1(this, context, null), 2, null);
    }

    @Override // X.C0LSL
    public final synchronized void LIZ(Map<String, Pair<Boolean, String>> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        List<UploadMsgData> listLIZ = C02HL.LIZ.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            HashMap map = (HashMap) result;
            if (!map.isEmpty()) {
                HashSet hashSet = new HashSet(listLIZ);
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (C547560LSt.LIZLLL((Boolean) ((Pair) entry.getValue()).getFirst(), false) && str != null) {
                        hashSet.remove(new UploadMsgData(0, "", str, 0L, Boolean.FALSE));
                    }
                }
                C02HL.LIZ.LIZIZ(hashSet);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
    public final void onChange(NetworkUtils.NetworkType networkType) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange:");
        if (networkType != null) {
            boolValueOf = Boolean.valueOf(networkType.isAvailable());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        Iterator<UploadRequest> it = this.c.iterator();
        while (it.hasNext()) {
            UploadRequest next = it.next();
            if (networkType != null) {
                boolValueOf2 = Boolean.valueOf(networkType.isAvailable());
            } else {
                boolValueOf2 = null;
            }
            boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf2, true);
            List<UploadMsgData> list = next.LJ;
            if (list != null && !next.LJII && zLIZLLL && !next.LJI) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UploadRequest$onNetWorkChange$1$1(next, list, null), 2, null);
            }
        }
    }

    @Override // X.C0LSW
    public final void LIZJ(Context context, C0LSV rawData, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HttpUpload$upload$1(this, rawData, context, map, null), 2, null);
    }
}
