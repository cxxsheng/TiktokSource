package com.ss.android.ugc.aweme.scanhandler;

import X.AnonymousClass0283;
import X.C01M2;
import X.C01N0;
import X.C028L;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiMultiClientSetting;
import com.ss.android.ugc.aweme.poi.share.LifeServiceShareReflowUtils;
import com.ss.android.ugc.aweme.poi.share.LocalLifeShareReflow;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

@ScanHandler(desc = "扫描商品二维码将h5链接转native链接跳转native容器商详", owner = "cassie.wang@bytedance.com", priority = 8100, uri = {".*"})
/* loaded from: classes21.dex */
public final class LifeH5ToNativeScanHandler extends AbstractScanResultHandler {
    public boolean isPoiGoodsDetailSchema;

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        if (this.isPoiGoodsDetailSchema) {
            return "product";
        }
        return "life_h5_to_native";
    }

    private final boolean isPoiGoodsDetail(String str) {
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "poi/goodsdetail", false, 2, null)) {
            return false;
        }
        return true;
    }

    private final void mobBackFlow(ScanResult scanResult) {
        String strLJ;
        Uri uri = Uri.parse(scanResult.getResult());
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        Schema schema = new Schema();
        schema.setSchemaType(Integer.parseInt(scanResult.LJFF));
        if (StringUtilsKt.isNonNullOrEmpty(iShareUtilServiceLJJJLIIL.LJ(schema, null))) {
            IShareUtilService iShareUtilServiceLJJJLIIL2 = ShareUtilImpl.LJJJLIIL();
            Schema schema2 = new Schema();
            schema2.setSchemaType(Integer.parseInt(scanResult.LJFF));
            strLJ = iShareUtilServiceLJJJLIIL2.LJ(schema2, null);
        } else {
            strLJ = scanResult.LJFF;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("token_type", strLJ);
        eventMapBuilderNewBuilder.appendParam("token_form", "pic");
        eventMapBuilderNewBuilder.appendParam("enter_method", "scan");
        eventMapBuilderNewBuilder.appendParam("token_from", "scan");
        eventMapBuilderNewBuilder.appendParam("object_id", scanResult.LJI);
        Intrinsics.checkNotNull(uri);
        eventMapBuilderNewBuilder.appendParam("sec_did", RouterServiceKt.getQueryParameterSafely(uri, "did"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_find", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.scanhandler.LifeH5ToNativeScanHandler", "com.ss.android.ugc.aweme.scanhandler.LifeH5ToNativeScanHandler", "mobBackFlow", "(Lcom/ss/android/ugc/aweme/qrcode/handler/ScanResult;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        boolean z;
        List<C01N0> listLIZ;
        Set<String> setKeySet;
        String authority;
        String scheme;
        String path;
        Object objCreateFailure;
        Set<String> setKeySet2;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        try {
            String result = scanResult.getResult();
            String str = "";
            if (result == null) {
                result = "";
            }
            C01M2 c01m2 = (C01M2) PoiMultiClientSetting.LIZ.getValue();
            if (c01m2 != null && (listLIZ = c01m2.LIZ()) != null) {
                for (C01N0 c01n0 : listLIZ) {
                    Map<String, String> mapLIZ = c01n0.LIZ();
                    if (mapLIZ != null && (setKeySet = mapLIZ.keySet()) != null) {
                        for (String str2 : setKeySet) {
                            String str3 = mapLIZ.get(str2);
                            if (str3 != null) {
                                Uri uri = Uri.parse(str3);
                                scheme = uri.getScheme();
                                authority = uri.getAuthority();
                                path = uri.getPath();
                            } else {
                                authority = null;
                                scheme = null;
                                path = null;
                            }
                            if (StringsKt__StringsKt.indexOf$default((CharSequence) result, str2, 0, false, 6, (Object) null) != -1) {
                                Uri uri2 = Uri.parse(result);
                                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                                Uri uriBuild = uri2.buildUpon().scheme(scheme).authority(authority).path(path).build();
                                List<Map<String, String>> listLIZIZ = c01n0.LIZIZ();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (listLIZIZ != null) {
                                    Iterator<T> it = listLIZIZ.iterator();
                                    String string = "";
                                    while (it.hasNext()) {
                                        Map map = (Map) it.next();
                                        if (map != null && (setKeySet2 = map.keySet()) != null) {
                                            for (String str4 : setKeySet2) {
                                                String str5 = (String) map.get(str4);
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                String string2 = uriBuild.toString();
                                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                if (StringsKt__StringsKt.indexOf$default((CharSequence) string2, str4, 0, false, 6, (Object) null) != -1) {
                                                    String queryParameter = uriBuild.getQueryParameter(str4);
                                                    if (queryParameter == null) {
                                                        queryParameter = "";
                                                    }
                                                    linkedHashMap.put(str5, queryParameter);
                                                    Intrinsics.checkNotNull(uriBuild);
                                                    String[] strArr = new String[1];
                                                    try {
                                                        strArr[0] = str4;
                                                        string = AnonymousClass0283.LIZ(uriBuild, CollectionsKt__CollectionsKt.arrayListOf(strArr)).toString();
                                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                    } catch (Exception e) {
                                                        e = e;
                                                        z = false;
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sca1.lif20", "doh", "java/lang/Exception", ProfileManager.VERSION);
                                                        return z;
                                                    }
                                                } else {
                                                    string = uriBuild.toString();
                                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                }
                                            }
                                        }
                                    }
                                    str = string;
                                }
                                if (!TextUtils.isEmpty(scanResult.LJI) && !TextUtils.isEmpty(scanResult.LJFF)) {
                                    mobBackFlow(scanResult);
                                }
                                try {
                                    Uri uri3 = Uri.parse(str);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(uri3.getHost());
                                    sb.append(uri3.getPath());
                                    objCreateFailure = StringBuilderCache.release(sb);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sca1.lif20", "doh", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                boolean zIsPoiGoodsDetail = isPoiGoodsDetail((String) objCreateFailure);
                                this.isPoiGoodsDetailSchema = zIsPoiGoodsDetail;
                                if (zIsPoiGoodsDetail) {
                                    linkedHashMap.put("detail_enter_page", "pic");
                                }
                                String strLIZ = C028L.LIZ(str, linkedHashMap, null, 12);
                                Uri uri4 = Uri.parse(strLIZ);
                                if (zIsPoiGoodsDetail && LifeServiceShareReflowUtils.LJFF("scan") && zIsPoiGoodsDetail) {
                                    LocalLifeShareReflow localLifeShareReflow = LifeServiceShareReflowUtils.LIZ;
                                    Intrinsics.checkNotNull(uri4);
                                    SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), LifeServiceShareReflowUtils.LIZJ(uri4)).buildIntent();
                                    return true;
                                }
                                SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), strLIZ).open();
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
            return false;
        } catch (Exception e2) {
            e = e2;
            z = false;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sca1.lif20", "doh", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }
}
