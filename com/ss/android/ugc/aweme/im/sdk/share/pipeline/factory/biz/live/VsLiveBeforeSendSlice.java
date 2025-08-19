package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C579520MhP;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.sharer.ui.SerializableMap;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VsLiveBeforeSendSlice extends AbstractC1845090y0O<ShareVsLiveContent> {
    public static volatile VsLiveBeforeSendSlice LIZIZ;

    public static VsLiveBeforeSendSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (VsLiveBeforeSendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new VsLiveBeforeSendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("live_episode", shareContext.LIZJ.getItemType());
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<ShareVsLiveContent> input, C1847130y3g shareContext) {
        SerializableMap serializableMap;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        SharePackage sharePackage = shareContext.LIZJ;
        C1724620us5 c1724620us5 = shareContext.LIZ;
        Object obj = sharePackage.getExtras().get("vs_log_map");
        if ((obj instanceof SerializableMap) && (serializableMap = (SerializableMap) obj) != null && serializableMap.getMap() != null) {
            Map<String, String> map = c1724620us5.LJIJI;
            if (map == null) {
                map = new HashMap<>();
            }
            Map<String, String> map2 = serializableMap.getMap();
            Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
            map.putAll(map2);
            c1724620us5.LJIJI = map;
        }
    }
}
