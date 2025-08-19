package com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler;

import X.AbstractC20703515t8;
import X.AbstractC942680aWt;
import X.C0UXX;
import X.C1344460kyv;
import X.C20703915tC;
import X.C942670aWs;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ScanHandler(desc = "分享相关:https://bytedance.feishu.cn/sheets/shtcnrlJHPA7ozZKWAAOM2yRKzc", owner = "wangxiaobo.hfly@bytedance.com", priority = 15000, uri = {".*://amemv.com/v/.*", ".*://douyin.com/v/.*", ".*://douyin.com/.*/video.*", ".*://amemv.com/.*/video.*"})
/* loaded from: classes38.dex */
public final class ReflowLinkHandler extends AbstractC20703515t8 {
    public static final C20703915tC Companion = new Object() { // from class: X.15tC
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "ReflowLinkHandler ";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (TextUtils.isEmpty(result)) {
            C942670aWs.LIZIZ("ReflowLinkHandler", "the result is null or empty", false);
            return false;
        }
        Uri uri = Uri.parse(result);
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            C942670aWs.LIZIZ("ReflowLinkHandler", "the host is null or empty", false);
            return false;
        }
        if (C0UXX.LIZ(host)) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() > 1 && Intrinsics.areEqual(pathSegments.get(0), "v")) {
                String str = pathSegments.get(1);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null));
                if (str2 == null) {
                    str2 = "";
                }
                scanResult.LJI = str2;
            }
            if (pathSegments.size() >= 4 && Intrinsics.areEqual(pathSegments.get(2), UGCMonitor.TYPE_VIDEO)) {
                String str3 = pathSegments.get(3);
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                String str4 = str3;
                Intrinsics.checkNotNullParameter(str4, "<set-?>");
                scanResult.LJI = str4;
            }
            scanResult.LJFF = ProfileManager.VERSION;
            Class<?> cls = C1344460kyv.LIZ.get(1);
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
        C942670aWs.LIZIZ("ReflowLinkHandler", "the host is not in host list", false);
        return false;
    }
}
