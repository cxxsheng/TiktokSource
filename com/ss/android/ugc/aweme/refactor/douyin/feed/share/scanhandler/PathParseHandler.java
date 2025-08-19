package com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler;

import X.AbstractC20703515t8;
import X.AbstractC942680aWt;
import X.C0UXX;
import X.C1344460kyv;
import X.C20703815tB;
import X.C942670aWs;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@ScanHandler(desc = "分享相关:https://bytedance.feishu.cn/sheets/shtcnrlJHPA7ozZKWAAOM2yRKzc", owner = "wangxiaobo.hfly@bytedance.com", priority = 13000, uri = {".*://.*amemv.com.*/share.*", ".*://.*douyin.com.*/share.*"})
/* loaded from: classes38.dex */
public final class PathParseHandler extends AbstractC20703515t8 {
    public static final C20703815tB Companion = new Object() { // from class: X.15tB
    };
    public String objectId = "";
    public int schemaType;

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        String strLIZJ;
        AbstractC942680aWt action = getAction();
        if (action == null || (strLIZJ = action.LIZJ()) == null) {
            return "others";
        }
        return strLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        Uri uri = Uri.parse(scanResult.getResult());
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            C942670aWs.LIZIZ("PathParseHandler", "the host is null or empty", false);
            return false;
        }
        if (C0UXX.LIZ(host)) {
            List<String> pathSegments = uri.getPathSegments();
            if (!CollectionUtils.isEmpty(pathSegments) && pathSegments.size() >= 3 && TextUtils.equals("share", pathSegments.get(0))) {
                String str = pathSegments.get(1);
                String str2 = pathSegments.get(2);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                this.objectId = str2;
                int iLIZLLL = QrCodeImpl.LJIIJJI().LIZLLL(str);
                this.schemaType = iLIZLLL;
                String strValueOf = String.valueOf(iLIZLLL);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                scanResult.LJFF = strValueOf;
                String str3 = this.objectId;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                scanResult.LJI = str3;
                Class<?> cls = C1344460kyv.LIZ.get(Integer.valueOf(this.schemaType));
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
        }
        C942670aWs.LIZIZ("PathParseHandler", "the host is not in host list", false);
        return false;
    }
}
