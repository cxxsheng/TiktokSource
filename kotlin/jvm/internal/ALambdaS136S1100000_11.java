package kotlin.jvm.internal;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.plugin.PrefetchResult;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.page.AppbrandHomePageViewWindow;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS136S1100000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS136S1100000_11 aLambdaS136S1100000_11, Object obj) {
        BdpAppInstanceEventListener it = (BdpAppInstanceEventListener) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onEvent(aLambdaS136S1100000_11.s0, (Bundle) aLambdaS136S1100000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS136S1100000_11 aLambdaS136S1100000_11, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Boolean) ((Function1) aLambdaS136S1100000_11.l1).invoke(aLambdaS136S1100000_11.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS136S1100000_11 aLambdaS136S1100000_11, Object obj) throws JSONException {
        BaseRenderView renderView;
        String routeId;
        AppbrandSinglePage it = (AppbrandSinglePage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((AppbrandHomePageViewWindow) aLambdaS136S1100000_11.l1).mPageContainer, it);
        if (((AppbrandHomePageViewWindow) aLambdaS136S1100000_11.l1).isResumed() && it == ((AppbrandHomePageViewWindow) aLambdaS136S1100000_11.l1).currentPage) {
            it.onViewPause(1);
        }
        if (aLambdaS136S1100000_11.s0 != null && (renderView = it.getRenderView()) != null && (routeId = renderView.getRouteId()) != null) {
            PageTimeline pageTimeline = (PageTimeline) ((AppbrandHomePageViewWindow) aLambdaS136S1100000_11.l1).getAppContext().getService(PageTimeline.class);
            CollectEndType.Route route = CollectEndType.Route.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS136S1100000_11.s0);
            sb.append("_cleanUp");
            pageTimeline.collectEnd(routeId, route, StringBuilderCache.release(sb));
        }
        it.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS136S1100000_11 aLambdaS136S1100000_11, Object obj) {
        PrefetchResult prefetchResult;
        PrefetchResult[] resultList = (PrefetchResult[]) obj;
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        String str = aLambdaS136S1100000_11.s0;
        int length = resultList.length;
        int i = 0;
        while (true) {
            if (i < length) {
                prefetchResult = resultList[i];
                if (Intrinsics.areEqual(prefetchResult.id, str)) {
                    break;
                }
                i++;
            } else {
                prefetchResult = null;
                break;
            }
        }
        if (prefetchResult == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveDebugPlugin pluginGroup download xPluginId=");
            sb.append(aLambdaS136S1100000_11.s0);
            sb.append(" result==null");
            BdpLogger.i("PluginManager", StringBuilderCache.release(sb));
            ((PuppetValue) aLambdaS136S1100000_11.l1).resume(Boolean.FALSE);
        } else if (prefetchResult.errMsg != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveDebugPlugin pluginGroup download xPluginId=");
            sb2.append(aLambdaS136S1100000_11.s0);
            sb2.append(" errMsg==");
            sb2.append(prefetchResult.errMsg);
            BdpLogger.i("PluginManager", StringBuilderCache.release(sb2));
            ((PuppetValue) aLambdaS136S1100000_11.l1).resume(Boolean.FALSE);
        } else {
            ((PuppetValue) aLambdaS136S1100000_11.l1).resume(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS136S1100000_11 aLambdaS136S1100000_11, Object obj) throws JSONException {
        JSONObject extraObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extraObj, "extraObj");
        JSONObject jSONObjectOptJSONObject = extraObj.optJSONObject("_preload_record_");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            extraObj.put("_preload_record_", jSONObjectOptJSONObject);
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject2 == null) {
                itKeys.remove();
            } else {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                boolean z = true;
                while (itKeys2.hasNext()) {
                    String next = itKeys2.next();
                    if (jSONObjectOptJSONObject2.optLong("used_ts") == 0) {
                        if (new File(PluginManager.getXPluginPkgDir(), next).exists()) {
                            z = false;
                        } else {
                            itKeys2.remove();
                        }
                    }
                }
                if (jSONObjectOptJSONObject2.length() == 0 || z) {
                    itKeys.remove();
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObjectOptJSONObject.put(aLambdaS136S1100000_11.s0, jSONObject);
        for (XPluginPkgInfo xPluginPkgInfo : (List) aLambdaS136S1100000_11.l1) {
            if (PluginManager.isXPluginPkgExist(xPluginPkgInfo.LIZ())) {
                String xPluginFileName = PluginManager.getXPluginFileName(xPluginPkgInfo.LIZ());
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(xPluginFileName);
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                }
                jSONObjectOptJSONObject3.put("preload_ts", jCurrentTimeMillis);
                jSONObjectOptJSONObject3.put("xplugin_id", xPluginPkgInfo.LIZ().id);
                jSONObjectOptJSONObject3.put("version", xPluginPkgInfo.LIZ().version);
                jSONObjectOptJSONObject3.put("used_ts", 0L);
                jSONObject.put(xPluginFileName, jSONObjectOptJSONObject3);
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1100000_11(Function1 function1, Function1<? super String, Boolean> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1100000_11(AppbrandHomePageViewWindow appbrandHomePageViewWindow, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = appbrandHomePageViewWindow;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1100000_11(String str, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1100000_11(String str, String str2, PuppetValue<Boolean> puppetValue) {
        super(1);
        this.$t = puppetValue;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS136S1100000_11(String str, String str2, List<XPluginPkgInfo> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l1 = str2;
    }
}
