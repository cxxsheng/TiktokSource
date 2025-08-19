package com.ss.android.ugc.aweme.qrcode.data;

import X.C019Y;
import X.C1224460hrN;
import X.C1224480hrP;
import X.C1565250qj2;
import X.C2360451HLk;
import X.C2401111IsM;
import X.C405970FpA;
import X.C969480bE7;
import Y.AComparatorS807S0100000_26;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS439S0000000_26;

/* loaded from: classes20.dex */
public final class BusinessInfoConfig {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;
    public static final Set<String> LIZJ;
    public static boolean LIZLLL;
    public static final List<C1224480hrP> LJ;
    public static final List<C1224460hrN> LJFF;

    static {
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.commerce.sdk.scanhandler.ECQRScanHandler", "com.ss.android.ugc.aweme.miniapp_impl.scanhandler.UrlToMicroAppSchemaHandler", "com.ss.android.ugc.aweme.miniapp_impl.scanhandler.LowPriorityUrlToMicroAppSchemaHandler", "com.ss.android.ugc.aweme.qrcode.handler.GoldBoosterHandler", "com.ss.android.ugc.aweme.qrcode.handler.PolarisHandler", "com.ss.android.ugc.aweme.scanhandler.OneCardDebugHandler", "com.ss.android.ugc.aweme.compliance.protection.scanhandler.ParentalPlatformHandler", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.BillboardParseHandler", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.ParamsParseHandler", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.PathParseHandler", "com.bytedance.livesdk.impl.scanhandler.VSShowCenterParseHandler", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.ReflowLinkHandler", "com.ss.android.ugc.aweme.qrcode.handler.OpenSubjectiveEvaluationHandler", "com.ss.android.ugc.aweme.miniapp_impl.scanhandler.MicroAppUrlHandler", "com.ss.android.ugc.aweme.minigame_impl.merge.scanhandler.MicroGameFeedTestHandler", "com.ss.android.ugc.aweme.ad.container.scanhandler.AdContainerParseHandler", "com.ss.android.ugc.aweme.playable.feed.scanhandler.AdPlayablePreviewJumpHandler", "com.ss.android.ugc.aweme.qrcode.handler.SchemaParseHandler", "com.ss.android.ugc.aweme.scanhandler.OpenAuthorizeParseHandler", "com.ss.android.ugc.aweme.scanhandler.OpenDYAuthorizeHandler", "com.ss.android.ugc.aweme.scanhandler.OpenDYJumpThirdHandler", "com.ss.android.ugc.aweme.qrcode.handler.pastmemory.PastMemorySchemaHandler", "com.ss.android.ugc.aweme.scanhandler.RecordSchemaHandler", "com.ss.android.ugc.aweme.qrcode.handler.DeepLinkPageHandler", "com.ss.android.ugc.aweme.qrcode.handler.StarkPrecisePageHandler", "com.ss.android.ugc.aweme.qrcode.handler.SmartRouterHandler", "com.ss.android.ugc.aweme.compliance.protection.scanhandler.TeenagerManagerHandler", "com.ss.android.ugc.aweme.account.scanhandler.CertHandler", "com.ss.android.ugc.aweme.scanhandler.LifeServiceScanRedirectHandler", "com.ss.android.ugc.aweme.im.sdk.group.entergroup.qr.JoinGroupHandler", "com.ss.android.ugc.aweme.scanhandler.LifeH5ToNativeScanHandler", "com.ss.android.ugc.aweme.scanhandler.LifeOfflineGeckoPreloadHandler", "com.ss.android.ugc.aweme.qrcode.handler.WebViewHandler", "com.ss.android.ugc.aweme.commerce.sdk.scanhandler.ShoppingScanSourceHandler", "com.ss.android.ugc.aweme.qrcode.handler.TextViewHandler", "com.ss.android.ugc.aweme.miniapp_impl.scanhandler.OpenPlatformHandler", "com.ss.android.ugc.aweme.cjpay.CJScanResultHandler", "com.ss.android.ugc.aweme.cjpay.CJWebScanResultHandler", "com.ss.android.ugc.aweme.qrcode.handler.MvDetailPageHandler");
        String strLJFF = C2401111IsM.LIZIZ.LJFF();
        if (strLJFF != null) {
            listMutableListOf.add(strLJFF);
        }
        LIZ = listMutableListOf;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeFragment", "com.ss.android.ugc.aweme.discover.commodity.vision.ScanCommodityFragment", "com.ss.android.ugc.aweme.scan.ScanPatternFragment"});
        LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"scan_qr_code", "scan_pattern"});
        LJ = new ArrayList();
        LJFF = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.util.List] */
    public static void LIZ() {
        ScanFragment scanFragment;
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) LJFF;
        int size = arrayList2.size();
        List<String> list = LIZIZ;
        if (size == list.size()) {
            C2360451HLk c2360451HLk = C2360451HLk.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scan_config, reflectBuildFragmentClassList skip, all fragment build, size=");
            sb.append(arrayList2.size());
            c2360451HLk.LIZ(StringBuilderCache.release(sb));
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (String str : list) {
                try {
                    scanFragment = (ScanFragment) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getAnnotation(ScanFragment.class);
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.dat.bus9", "ref1bufrclali", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    C2360451HLk c2360451HLk2 = C2360451HLk.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("scan_config, ");
                    sb2.append(str);
                    sb2.append(" class not found, please check have you already install plugin");
                    c2360451HLk2.LIZ(StringBuilderCache.release(sb2));
                }
                if (scanFragment != null) {
                    C405970FpA c405970FpA = new C405970FpA(scanFragment.owner(), scanFragment.desc(), scanFragment.priority());
                    C2360451HLk c2360451HLk3 = C2360451HLk.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("scan_config, reflectBuildFragmentClassList, add {");
                    sb3.append(str);
                    sb3.append('}');
                    c2360451HLk3.LIZ(StringBuilderCache.release(sb3));
                    arrayList3.add(new C1224460hrN(str, c405970FpA));
                } else {
                    throw new IllegalArgumentException("Please sure your fragment has @ScanFragment Annotation.");
                }
            }
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new AComparatorS807S0100000_26(AFLambdaS439S0000000_26.get$arr$(5), 0));
            C2360451HLk c2360451HLk4 = C2360451HLk.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("scan_config, reflectBuildFragmentClassList finish, before_size=");
            ArrayList arrayList4 = (ArrayList) LJFF;
            sb4.append(arrayList4.size());
            sb4.append(",new_size=");
            sb4.append(arrayList3.size());
            sb4.append(", targetSize=");
            sb4.append(LIZIZ.size());
            c2360451HLk4.LIZ(StringBuilderCache.release(sb4));
            arrayList4.clear();
            arrayList4.addAll(arrayList3);
        }
        if (LIZLLL) {
            C2360451HLk.LIZIZ.LIZ("scan_config, checkConflictAndInit skip");
            return;
        }
        LIZLLL = true;
        C2360451HLk.LIZIZ.LIZ("scan_config, checkConflictAndInit start");
        for (String str2 : LIZ) {
            try {
                ScanHandler scanHandler = (ScanHandler) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2).getAnnotation(ScanHandler.class);
                if (scanHandler != null && !scanHandler.isDebug()) {
                    if (TextUtils.equals(str2, "com.ss.android.ugc.aweme.qrcode.handler.SmartRouterHandler")) {
                        String[] strArrLIZ = C1565250qj2.LIZ();
                        arrayList = new ArrayList(strArrLIZ.length);
                        for (String str3 : strArrLIZ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(".*://");
                            sb5.append(str3);
                            sb5.append(".*");
                            arrayList.add(StringBuilderCache.release(sb5));
                        }
                    } else {
                        arrayList = null;
                    }
                    ArrayList arrayListListOf = arrayList;
                    if (TextUtils.equals(str2, "com.bytedance.livesdk.impl.scanhandler.VSShowCenterParseHandler")) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(".*://.*");
                        sb6.append(C019Y.LIZ().LIZ());
                        sb6.append(".*");
                        arrayListListOf = CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb6));
                    }
                    String strOwner = scanHandler.owner();
                    ArrayList list2 = arrayListListOf;
                    if (arrayListListOf == null) {
                        list2 = ArraysKt___ArraysKt.toList(scanHandler.uri());
                    }
                    ((ArrayList) LJ).add(new C1224480hrP(str2, new C969480bE7(scanHandler.priority(), strOwner, scanHandler.desc(), scanHandler.isDebug(), scanHandler.regexFlag(), list2)));
                }
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.qr.dat.bus9", "chcon54andin", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Handler解析类扫不到，扫码可能无法跳转！");
                sb7.append(e2.getMessage());
                StringBuilderCache.release(sb7);
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(LJ, new AComparatorS807S0100000_26(AFLambdaS439S0000000_26.get$arr$(4), 0));
        C2360451HLk.LIZIZ.LIZ("scan_config, checkConflictAndInit end");
    }
}
