package com.tt.miniapp.suffixmeta;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SuffixMetaUtil {
    public static final SuffixMetaUtil INSTANCE = new SuffixMetaUtil();

    @JvmStatic
    public static final boolean isBlockShareChannel(BdpAppContext bdpAppContext, String str) {
        if (bdpAppContext != null && bdpAppContext.getAppInfo() != null) {
            SuffixMetaEntity orWait = ((SuffixMetaServiceInterface) bdpAppContext.getService(SuffixMetaServiceInterface.class)).getOrWait(true);
            Intrinsics.checkNotNullExpressionValue(orWait, "suffixMetaService.getOrWait(true)");
            List<String> list = orWait.shareChannelBlockList;
            if (list == null) {
                return ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).isBlockChannelDefault(str, true);
            }
            return list.contains(str);
        }
        return false;
    }
}
