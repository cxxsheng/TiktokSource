package com.ss.android.ugc.aweme.aweme_luckydog_impl.diff.bridge;

import X.C1147990fs2;
import android.webkit.WebView;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes12.dex */
public final class LuckyHostBridgeConfigDefaultImpl implements ILuckyHostBridgeConfig {
    public static volatile LuckyHostBridgeConfigDefaultImpl LIZIZ;
    public final String LIZ = "LuckyHostBridgeConfig";

    public static LuckyHostBridgeConfigDefaultImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LuckyHostBridgeConfigDefaultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LuckyHostBridgeConfigDefaultImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig
    public final void LIZ(WebView webView) {
    }

    @Override // com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig
    public final List getXBridge() {
        List<Class<? extends XBridgeMethod>> listLIZ;
        List mutableList;
        ICampaignBaseService iCampaignBaseServiceLJFF = CampaignBaseServiceImpl.LJFF();
        Integer numValueOf = null;
        if (iCampaignBaseServiceLJFF != null) {
            listLIZ = iCampaignBaseServiceLJFF.LIZ();
        } else {
            listLIZ = null;
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getXBridge() called; list.size = ");
        if (listLIZ != null) {
            numValueOf = Integer.valueOf(listLIZ.size());
        }
        sb.append(numValueOf);
        C1147990fs2.LIZLLL(str, StringBuilderCache.release(sb));
        if (listLIZ == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }
}
