package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySDKLazyLoadAB;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.tt.miniapp.report.timeline.LoadTimeLine;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapp.report.timeline.TLPointCache;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapp.view.webcore.WebPageCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public class ALambdaS120S1300000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS120S1300000_11 aLambdaS120S1300000_11, Object obj, Object obj2, Object obj3) {
        Flow foldJoin = (Flow) obj;
        List preloadList = (List) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(preloadList, "preloadList");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (((Number) acc.acc).intValue() >= preloadList.size()) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        BdpPreloadTimelineUtil.preStartSubPageWeb(BdpPreloadTimelineUtil.createPreloadId(PreloadEntryType.SubPageWeb.INSTANCE), ((MiniAppFileDao) aLambdaS120S1300000_11.l3).metaInfo.appId);
        return WebPageCache.preloadAppWeb((String) ((Pair) preloadList.get(((Number) acc.acc).intValue())).getFirst(), (MiniAppFileDao) aLambdaS120S1300000_11.l3, aLambdaS120S1300000_11.s0, (PreloadEntryType) aLambdaS120S1300000_11.l2, true, (BaseBundleModel) aLambdaS120S1300000_11.l1).map(new ALambdaS587S0200000_11(acc, (Accumulate<Integer>) preloadList, (List<String>) 59));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS120S1300000_11 aLambdaS120S1300000_11, Object obj, Object obj2, Object obj3) {
        Chain<ErrorCodeEvent> chainSimple;
        Flow foldJoin = (Flow) obj;
        ArrayList list = (ArrayList) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (list.size() > ((Number) acc.acc).intValue()) {
            Object obj4 = list.get(((Number) acc.acc).intValue());
            Intrinsics.checkNotNullExpressionValue(obj4, "list[acc.acc]");
            PkgFileData pkgFileData = (PkgFileData) obj4;
            String str = pkgFileData.LIZIZ;
            StringBuilder sb = new StringBuilder(1024);
            sb.append(((NestWebView) aLambdaS120S1300000_11.l3).concatJsFileName((String) pkgFileData.LJ.getValue()));
            String str2 = aLambdaS120S1300000_11.s0;
            if (((Number) acc.acc).intValue() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("const ");
                sb2.append(str2);
                sb2.append(" = Date.now();\n");
                sb.append(StringBuilderCache.release(sb2));
            }
            sb.append(new String(pkgFileData.LIZJ, Charsets.UTF_8));
            ((NestWebView) aLambdaS120S1300000_11.l3).addNewJsFile(str);
            NestWebView nestWebView = (NestWebView) aLambdaS120S1300000_11.l3;
            if (nestWebView.isInPreloadStatus && pkgFileData.LJI) {
                nestWebView.getPreloadXPluginSet().add(pkgFileData.LIZLLL);
            }
            NestWebView nestWebView2 = (NestWebView) aLambdaS120S1300000_11.l3;
            String str3 = nestWebView2.TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" triggerPageFrameReady eval:");
            sb3.append(str);
            nestWebView2.logInfo(str3, StringBuilderCache.release(sb3));
            NestWebView nestWebView3 = (NestWebView) aLambdaS120S1300000_11.l3;
            TLPointCache tLPointCache = nestWebView3.tlPointCache;
            TLPoint tLPointBuildWxEvalJsPoint = LoadTimeLine.buildWxEvalJsPoint("webview_evaluateJavascript_begin", str, nestWebView3.webviewId);
            Intrinsics.checkNotNullExpressionValue(tLPointBuildWxEvalJsPoint, "buildWxEvalJsPoint(\n    …                        )");
            tLPointCache.addPoint(tLPointBuildWxEvalJsPoint);
            if (((Number) acc.acc).intValue() == list.size() - 1) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(";\nif (typeof ttJSCore === 'object' && typeof ttJSCore.onDocumentReady === 'function') {ttJSCore.onDocumentReady(\"page_frame_ready|\"+ ");
                sb4.append(aLambdaS120S1300000_11.s0);
                sb4.append(");}");
                sb.append(StringBuilderCache.release(sb4));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsSb.toString()");
            if (PluginFileManager.LJI(str) && !IndustrySDKLazyLoadAB.LIZ(((MiniAppFileDao) aLambdaS120S1300000_11.l1).metaInfo.appId)) {
                chainSimple = ((NestWebView) aLambdaS120S1300000_11.l3).triggerIndustryReady();
            } else {
                chainSimple = Chain.Companion.simple(null);
            }
            return chainSimple.join(new ALambdaS85S2100000_11((NestWebView) aLambdaS120S1300000_11.l3, str, string, 19)).map(new ALambdaS331S0300000_11(acc, (Accumulate<Integer>) aLambdaS120S1300000_11.l2, (WebJsFileResult) list, (ArrayList<PkgFileData>) 175));
        }
        return Chain.Companion.simple(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS120S1300000_11 aLambdaS120S1300000_11, Object obj, Object obj2, Object obj3) {
        Chain<ErrorCodeEvent> chainSimple;
        Flow foldJoin = (Flow) obj;
        ArrayList list = (ArrayList) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (list.size() > ((Number) acc.acc).intValue()) {
            Object obj4 = list.get(((Number) acc.acc).intValue());
            Intrinsics.checkNotNullExpressionValue(obj4, "list[acc.acc]");
            PkgFileData pkgFileData = (PkgFileData) obj4;
            String str = pkgFileData.LIZIZ;
            StringBuilder sb = new StringBuilder(1024);
            sb.append(((NestWebView) aLambdaS120S1300000_11.l3).concatJsFileName((String) pkgFileData.LJ.getValue()));
            String str2 = aLambdaS120S1300000_11.s0;
            if (((Number) acc.acc).intValue() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("const ");
                sb2.append(str2);
                sb2.append(" = Date.now();\n");
                sb.append(StringBuilderCache.release(sb2));
            }
            sb.append(new String(pkgFileData.LIZJ, Charsets.UTF_8));
            ((NestWebView) aLambdaS120S1300000_11.l3).addNewJsFile(str);
            NestWebView nestWebView = (NestWebView) aLambdaS120S1300000_11.l3;
            String str3 = nestWebView.TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" triggerPathFrameReady eval:");
            sb3.append(str);
            nestWebView.logInfo(str3, StringBuilderCache.release(sb3));
            NestWebView nestWebView2 = (NestWebView) aLambdaS120S1300000_11.l3;
            TLPointCache tLPointCache = nestWebView2.tlPointCache;
            TLPoint tLPointBuildWxEvalJsPoint = LoadTimeLine.buildWxEvalJsPoint("webview_evaluateJavascript_begin", str, nestWebView2.webviewId);
            Intrinsics.checkNotNullExpressionValue(tLPointBuildWxEvalJsPoint, "buildWxEvalJsPoint(\n    …                        )");
            tLPointCache.addPoint(tLPointBuildWxEvalJsPoint);
            if (((Number) acc.acc).intValue() == list.size() - 1) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(";\nif (typeof ttJSCore === 'object' && typeof ttJSCore.onDocumentReady === 'function') {ttJSCore.onDocumentReady(\"path_frame_ready|\"+ ");
                sb4.append(aLambdaS120S1300000_11.s0);
                sb4.append(");}");
                sb.append(StringBuilderCache.release(sb4));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsSb.toString()");
            if (PluginFileManager.LJI(str) && !IndustrySDKLazyLoadAB.LIZ(((MiniAppFileDao) aLambdaS120S1300000_11.l1).metaInfo.appId)) {
                chainSimple = ((NestWebView) aLambdaS120S1300000_11.l3).triggerIndustryReady();
            } else {
                chainSimple = Chain.Companion.simple(null);
            }
            AbsentValue absentValueCheckIndustryReadyResult = ((NestWebView) aLambdaS120S1300000_11.l3).checkIndustryReadyResult((MiniAppFileDao) aLambdaS120S1300000_11.l1);
            if (absentValueCheckIndustryReadyResult != null) {
                chainSimple.waitIfAbsent(absentValueCheckIndustryReadyResult);
            }
            return chainSimple.join(new ALambdaS85S2100000_11((NestWebView) aLambdaS120S1300000_11.l3, str, string, 20)).map(new ALambdaS331S0300000_11(acc, (Accumulate<Integer>) aLambdaS120S1300000_11.l2, (WebJsFileResult) list, (ArrayList<PkgFileData>) 176));
        }
        return Chain.Companion.simple(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1300000_11(NestWebView nestWebView, String str, MiniAppFileDao miniAppFileDao, WebJsFileResult webJsFileResult, int i) {
        super(3);
        this.$t = i;
        this.l3 = nestWebView;
        this.s0 = str;
        this.l1 = miniAppFileDao;
        this.l2 = webJsFileResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1300000_11(MiniAppFileDao miniAppFileDao, String str, PreloadEntryType preloadEntryType, BaseBundleModel baseBundleModel, int i) {
        super(3);
        this.$t = i;
        this.l3 = miniAppFileDao;
        this.s0 = str;
        this.l2 = preloadEntryType;
        this.l1 = baseBundleModel;
    }
}
