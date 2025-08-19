package com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler;

import X.AbstractC20703515t8;
import X.AbstractC942680aWt;
import X.C022H;
import X.C1344460kyv;
import X.C20703615t9;
import X.C942670aWs;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "热搜榜", owner = "wangxiaobo.hfly@bytedance.com", priority = 11000, uri = {".*://.*/share/billboard.*"})
/* loaded from: classes38.dex */
public final class BillboardParseHandler extends AbstractC20703515t8 {
    public static final C20703615t9 Companion = new Object() { // from class: X.15t9
    };
    public String rankingListId = "";

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "hotsearch";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        List<String> listLIZ = C022H.LIZ(result);
        if (listLIZ.size() == 2 && TextUtils.equals(listLIZ.get(0), "share") && TextUtils.equals(listLIZ.get(1), "billboard")) {
            String strLIZIZ = C022H.LIZIZ(result, "id");
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getQueryParameter(...)");
            this.rankingListId = strLIZIZ;
            if (TextUtils.isEmpty(strLIZIZ)) {
                C942670aWs.LIZIZ("BillboardParseHandler", "the query key which is id in parameter is null or empty", false);
                return false;
            }
            scanResult.LJFF = "10";
            Class<?> cls = C1344460kyv.LIZ.get(10);
            if (cls == null) {
                return false;
            }
            setAction(C1344460kyv.LIZ(cls));
            AbstractC942680aWt action = getAction();
            if (action != null) {
                boolValueOf = Boolean.valueOf(action.LIZIZ(scanResult));
            } else {
                boolValueOf = null;
            }
            return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        C942670aWs.LIZIZ("BillboardParseHandler", "the path size is not 2", false);
        return false;
    }
}
