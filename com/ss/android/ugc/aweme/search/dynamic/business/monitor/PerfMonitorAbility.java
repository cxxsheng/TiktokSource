package com.ss.android.ugc.aweme.search.dynamic.business.monitor;

import X.AbstractC894190Yvm;
import X.C0YD0;
import X.C1182980gmT;
import X.C1183050gma;
import X.C2380391I0c;
import X.C2380421I0f;
import X.C876030YIc;
import X.C877980YPp;
import X.C887920Ylf;
import X.C889660YoT;
import X.C889670YoU;
import X.C890430Ypi;
import X.C893570Yum;
import X.C893680Yux;
import X.C893960YvP;
import X.C894160Yvj;
import X.C895210YxQ;
import X.C895260YxV;
import X.C895320Yxb;
import X.C898700Z7h;
import X.C898790Z7q;
import X.C898820Z7t;
import X.C899040Z8p;
import X.C899350Z9u;
import X.InterfaceC889820Yoj;
import X.InterfaceC889950Yow;
import X.InterfaceC894070Yva;
import Y.ACallableS1S1400000_21;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseMethod;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseRenderLoader;
import com.ss.android.ugc.aweme.search.dynamic.experiment.SearchDynamicMonitorSampleDrop;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.settings.EcSearchResultCostOptV3;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class PerfMonitorAbility extends AbstractC894190Yvm implements InterfaceC889950Yow {
    public int d;
    public boolean g;
    public int i;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(515));
    public final C893680Yux e = new C893680Yux();
    public C895210YxQ f = new C895210YxQ();
    public JSONObject h = new JSONObject();

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "PerfMonitorAbility";
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
    }

    @Override // X.AbstractC894190Yvm
    public final void LJIILLIIL() {
        this.f.LJJJJI();
    }

    @Override // X.AbstractC894190Yvm
    public final void LJIJ() {
        this.e.LIZIZ("on_flush_end");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJIJI() {
        this.e.LIZIZ("on_flush_start");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJIJJ() {
        this.e.LIZIZ("on_ssr_hydrate_end");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJIJJLI() {
        this.e.LIZIZ("on_ssr_hydrate_start");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJIL() {
        this.e.LIZIZ("on_load_bullet_end");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJI() {
        this.e.LIZIZ("on_load_bullet_start");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIFFI() {
        this.e.LIZIZ("on_reuse_end");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJII() {
        this.e.LIZIZ("on_reuse_start");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIII() {
        this.e.LIZIZ("on_ssr_end");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIIJ() {
        this.e.LIZIZ("on_ssr_start");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIIZI() throws JSONException {
        Intrinsics.checkNotNullParameter(1, "value");
        this.h.put("is_sync_reuse", (Object) 1);
    }

    public final InterfaceC894070Yva LJJIZ() {
        C894160Yvj c894160YvjLJFF;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null && (c894160YvjLJFF = interfaceC889820YojLJIIJ.LJFF()) != null) {
            return c894160YvjLJFF.i;
        }
        return null;
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIJIL() {
        this.e.LIZ.clear();
        this.e.LIZIZ("on_view_holder_bind_start");
        C895210YxQ c895210YxQ = new C895210YxQ();
        c895210YxQ.LJJZ(this.i);
        this.f = c895210YxQ;
        this.i = 0;
        this.g = false;
        this.h = new JSONObject();
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LIZLLL++;
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIIJZLJL() {
        JSONObject jSONObject;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "PerfMonitorAbility:reportSSR");
        }
        try {
            LJJIJLIJ();
            C895210YxQ c895210YxQ = this.f;
            c895210YxQ.getClass();
            try {
                jSONObject = FastJSONObject.anyToJSONObject(c895210YxQ);
                Intrinsics.checkNotNull(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.co.mon.def36", "tjson", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            if (DynamicTool.LIZIZ()) {
                TraceEvent.enableTrace();
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_lynx_card_load_duration_ssr", jSONObject, "com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility", "com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility", "reportSSR", "()V", "0");
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "PerfMonitorAbility:reportSSR");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    @Override // X.AbstractC894190Yvm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL() {
        /*
            r5 = this;
            kotlin.Lazy r0 = r5.c
            java.lang.Object r0 = r0.getValue()
            X.0YPp r0 = (X.C877980YPp) r0
            if (r0 == 0) goto Ld
            r0.LIZ()
        Ld:
            X.0Yux r0 = r5.e
            java.lang.String r3 = "on_view_holder_bind_end"
            r0.LIZIZ(r3)
            X.0YxQ r0 = r5.f
            int r1 = r0.LJJIFFI()
            r0 = 1
            r4 = 7
            r2 = 0
            if (r1 != r0) goto L60
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r0 = r5.LJIIJJI()
            if (r0 == 0) goto L5e
            java.lang.String r1 = r0.d
        L27:
            java.lang.String r0 = "general"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            LJJJI(r5, r2, r2, r2, r4)
        L32:
            X.0YvP r0 = r5.b
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r2 = X.C889660YoT.LJ(r0)
            if (r2 == 0) goto L5a
            X.0gmT r0 = X.C1182980gmT.LIZ
            X.0gma r1 = new X.0gma
            int r0 = r2.LIZJ
            r1.<init>(r0)
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r2 = X.C1182980gmT.LJIIIZ(r1)
            X.0Yux r1 = r5.e
            java.lang.String r0 = "on_view_holder_bind_start"
            java.lang.Long r0 = r1.LIZ(r0, r3)
            if (r0 == 0) goto L5b
            long r0 = r0.longValue()
        L57:
            r2.LJJIZ(r0)
        L5a:
            return
        L5b:
            r0 = 0
            goto L57
        L5e:
            r1 = r2
            goto L27
        L60:
            X.0Yva r0 = r5.LJJIZ()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseRenderLoader
            if (r0 == 0) goto L32
            LJJJI(r5, r2, r2, r2, r4)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility.LJJIJIIJIL():void");
    }

    public final void LJJIJLIJ() {
        String str;
        Integer num;
        C890430Ypi c890430YpiLJII;
        Integer numValueOf;
        int i;
        int i2;
        C893570Yum c893570Yum;
        C893570Yum c893570Yum2;
        ReuseRenderLoader reuseRenderLoader;
        ReuseMethod reuseMethod;
        DynamicCardData dynamicCardDataLIZ;
        Integer numValueOf2;
        String imprId;
        int length;
        AnnieXLynxModel annieXLynxModel;
        this.f.LJIILJJIL("AnineX");
        C895210YxQ c895210YxQ = this.f;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        String value = null;
        if (dynamicCardContextLJIIJJI != null) {
            str = dynamicCardContextLJIIJJI.d;
        } else {
            str = null;
        }
        c895210YxQ.LJIJJLI(str);
        C895210YxQ c895210YxQ2 = this.f;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            num = (Integer) C889670YoU.LIZIZ(c893960YvP, "position");
        } else {
            num = null;
        }
        c895210YxQ2.LJIJ(num);
        C893960YvP c893960YvP2 = this.b;
        if (c893960YvP2 != null && (annieXLynxModel = c893960YvP2.LIZ) != null) {
            this.f.LJIL(annieXLynxModel.getOriginalUri().toString());
            this.f.LJIILIIL(annieXLynxModel.getOriginalUri().getQueryParameter("channel"));
            this.f.LJIIIZ(annieXLynxModel.getOriginalUri().getQueryParameter("bundle"));
            this.f.LJIILLIIL(annieXLynxModel.getOriginalUri().getQueryParameter("group"));
        }
        C893960YvP c893960YvP3 = this.b;
        int i3 = 0;
        if (c893960YvP3 != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP3)) != null) {
            this.f.LJIIZILJ(dynamicCardDataLIZ.getOriginType());
            this.f.LJIIL(dynamicCardDataLIZ.getCardTypeName());
            this.f.LJIJJ(dynamicCardDataLIZ.getIsSSR() ? 1 : 0);
            this.f.LJJI(dynamicCardDataLIZ.ssrVersion);
            this.f.LJJ(dynamicCardDataLIZ.ssrTemplateKey);
            C895210YxQ c895210YxQ3 = this.f;
            String str2 = dynamicCardDataLIZ.templateSource;
            if (str2 != null) {
                numValueOf2 = Integer.valueOf(str2.length());
            } else {
                numValueOf2 = null;
            }
            c895210YxQ3.LJLIIIL(numValueOf2);
            this.f.LJIILL(dynamicCardDataLIZ.getHydrateType());
            this.f.LJJZZI(dynamicCardDataLIZ.realShowTimes);
            C895210YxQ c895210YxQ4 = this.f;
            LogPbBean logPbBean = dynamicCardDataLIZ.getLogPbBean();
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            c895210YxQ4.LJL(imprId);
            this.f.LJIIJJI(C887920Ylf.LIZ(dynamicCardDataLIZ, null));
            C895210YxQ c895210YxQ5 = this.f;
            String rawData = dynamicCardDataLIZ.getRawData();
            if (rawData != null) {
                length = rawData.length();
            } else {
                length = 0;
            }
            c895210YxQ5.LJLI(length);
        }
        C895210YxQ c895210YxQ6 = this.f;
        StringBuilder sb = StringBuilderCache.get();
        Lazy lazy = SearchTools.LIZ;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            c890430YpiLJII = interfaceC889820YojLJIIJ.LJII();
        } else {
            c890430YpiLJII = null;
        }
        FragmentActivity fragmentActivityLJIIIZ = SearchTools.LJIIIZ(c890430YpiLJII);
        if (fragmentActivityLJIIIZ != null) {
            numValueOf = Integer.valueOf(fragmentActivityLJIIIZ.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('-');
        sb.append(this.f.LIZJ());
        sb.append('-');
        sb.append(this.f.LJFF());
        c895210YxQ6.LJJLL(C899040Z8p.LIZIZ(StringBuilderCache.release(sb)));
        C895210YxQ c895210YxQ7 = this.f;
        if (this.d == 1) {
            i = 1;
        } else {
            i = 0;
        }
        c895210YxQ7.LJJLIIIJLLLLLLLZ(i);
        this.f.LJJZZIII(LJJIZ() instanceof ReuseRenderLoader ? 1 : 0);
        C895210YxQ c895210YxQ8 = this.f;
        InterfaceC894070Yva interfaceC894070YvaLJJIZ = LJJIZ();
        if ((interfaceC894070YvaLJJIZ instanceof ReuseRenderLoader) && (reuseRenderLoader = (ReuseRenderLoader) interfaceC894070YvaLJJIZ) != null && (reuseMethod = reuseRenderLoader.d) != null) {
            value = reuseMethod.getValue();
        }
        c895210YxQ8.LJIJI(value);
        C895210YxQ c895210YxQ9 = this.f;
        DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
        if (dynamicCardContextLJIIJJI2 != null && (c893570Yum2 = dynamicCardContextLJIIJJI2.j) != null && c893570Yum2.LJIIIIZZ) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c895210YxQ9.LJIIJ(i2);
        C895210YxQ c895210YxQ10 = this.f;
        DynamicCardContext dynamicCardContextLJIIJJI3 = LJIIJJI();
        if (dynamicCardContextLJIIJJI3 != null && (c893570Yum = dynamicCardContextLJIIJJI3.j) != null && c893570Yum.LIZLLL) {
            i3 = 1;
        }
        c895210YxQ10.LJJLIIJ(i3);
    }

    @Override // X.InterfaceC889950Yow
    public final void LIZ(long j) {
        LJJIJL(j, "duration_measure");
    }

    @Override // X.InterfaceC889950Yow
    public final void LJI(long j) {
        LJJIJL(j, "duration_layout");
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIJ(String resFrom) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        this.f.LJLIL(resFrom);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        ItemMobParam itemMobParamLJ;
        Intrinsics.checkNotNullParameter(v, "v");
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (itemMobParamLJ = C889660YoT.LJ(c893960YvP)) != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LJIIIZ(new C1183050gma(itemMobParamLJ.LIZJ)).LJJIL();
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        DynamicDocument dynamicDocument;
        String str;
        C890430Ypi c890430YpiLJII;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null && (c890430YpiLJII = interfaceC889820YojLJIIJ.LJII()) != null) {
            c890430YpiLJII.setLayoutCostInspect(this);
        }
        SearchDynamicPatch searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(cardData);
        if (searchDynamicPatchLIZIZ != null) {
            searchDynamicPatchLIZIZ.realShowTimes++;
            C877980YPp c877980YPp = (C877980YPp) this.c.getValue();
            if (c877980YPp != null) {
                c877980YPp.LIZIZ(searchDynamicPatchLIZIZ);
            }
        }
        C877980YPp c877980YPp2 = (C877980YPp) this.c.getValue();
        C2380391I0c c2380391I0c = null;
        if (c877980YPp2 != null) {
            DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
            if (dynamicCardContextLJIIJJI != null) {
                str = dynamicCardContextLJIIJJI.d;
            } else {
                str = null;
            }
            c877980YPp2.LIZ.LJFF(str);
        }
        DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
        if (dynamicCardContextLJIIJJI2 != null) {
            int iLIZLLL = dynamicCardContextLJIIJJI2.LIZLLL();
            C877980YPp c877980YPp3 = (C877980YPp) this.c.getValue();
            if (c877980YPp3 != null) {
                c877980YPp3.LIZIZ = iLIZLLL;
            }
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(iLIZLLL);
            if (c0yd0LIZIZ != null) {
                DynamicCardContext dynamicCardContextLJIIJJI3 = LJIIJJI();
                if (dynamicCardContextLJIIJJI3 != null && (dynamicDocument = dynamicCardContextLJIIJJI3.c) != null) {
                    c2380391I0c = (C2380391I0c) dynamicDocument.LIZ("traceCollector");
                }
                c0yd0LIZIZ.LJIJJ = c2380391I0c;
            }
        }
        C877980YPp c877980YPp4 = (C877980YPp) this.c.getValue();
        if (c877980YPp4 != null) {
            c877980YPp4.LIZJ();
        }
        this.f.LJJJJ(!SearchTool.LJIIJ() ? 1 : 0);
        this.d++;
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIIZ(JSONObject engineMetrics, JSONObject bulletMetrics) {
        Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
        Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        this.e.LIZIZ("on_setup");
        LJJJI(this, engineMetrics, bulletMetrics, null, 4);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message: ");
        sb.append(str);
        LJJJI(this, null, null, StringBuilderCache.release(sb), 3);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        if (lynxError != null && lynxError.isFatal()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("message: ");
            sb.append(lynxError);
            LJJJI(this, null, null, StringBuilderCache.release(sb), 3);
        }
    }

    public static void LJJJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("duration")) != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectOptJSONObject.opt(next);
                if ((objOpt instanceof Long) || (objOpt instanceof Double) || (objOpt instanceof Float) || (objOpt instanceof String) || (objOpt instanceof Boolean) || (objOpt instanceof Integer)) {
                    jSONObject2.put(next, objOpt);
                }
            }
        }
    }

    public final void LJJIJL(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JSONObject jSONObject = this.h;
            jSONObject.put(key, j + jSONObject.optLong(key, 0L));
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.dy.bu.mon.per25", "aexlonmet2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.AbstractC894190Yvm
    public final void LJIILL(String hashCode, String searchResultId, String str) {
        C898700Z7h c898700Z7hLIZ;
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        if (str == null || (c898700Z7hLIZ = C898820Z7t.LIZ(str)) == null) {
            return;
        }
        if (c898700Z7hLIZ.LIZJ.containsKey(hashCode)) {
            this.i = 1;
            C898790Z7q c898790Z7q = c898700Z7hLIZ.LIZJ.get(hashCode);
            if (c898790Z7q != null) {
                Iterator<ConcurrentHashSet<C895260YxV>> it = c898700Z7hLIZ.LIZLLL.iterator();
                int i = 0;
                int i2 = 0;
                while (it.hasNext()) {
                    ConcurrentHashSet<C895260YxV> next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ConcurrentHashSet<C895260YxV> concurrentHashSet = next;
                    Intrinsics.checkNotNull(concurrentHashSet);
                    Iterator<C895260YxV> it2 = concurrentHashSet.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next().LIZ, searchResultId)) {
                            HashSet<String> hashSet = c898790Z7q.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("forecast_chunk_");
                            sb.append(i2);
                            hashSet.add(StringBuilderCache.release(sb));
                        }
                    }
                    i2 = i3;
                }
                Iterator<ConcurrentHashSet<C895260YxV>> it3 = c898700Z7hLIZ.LJ.iterator();
                while (it3.hasNext()) {
                    ConcurrentHashSet<C895260YxV> next2 = it3.next();
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ConcurrentHashSet<C895260YxV> concurrentHashSet2 = next2;
                    Intrinsics.checkNotNull(concurrentHashSet2);
                    Iterator<C895260YxV> it4 = concurrentHashSet2.iterator();
                    while (it4.hasNext()) {
                        if (Intrinsics.areEqual(it4.next().LIZ, searchResultId)) {
                            HashSet<String> hashSet2 = c898790Z7q.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("real_data_chunk_");
                            sb2.append(i);
                            hashSet2.add(StringBuilderCache.release(sb2));
                        }
                    }
                    i = i4;
                }
                Iterator<C895260YxV> it5 = c898700Z7hLIZ.LJFF.iterator();
                while (it5.hasNext()) {
                    if (Intrinsics.areEqual(it5.next().LIZ, searchResultId)) {
                        c898790Z7q.LIZIZ.add("first_chunk");
                    }
                }
            }
        }
        boolean z = LJJIZ() instanceof ReuseRenderLoader;
        Iterator<C895260YxV> it6 = c898700Z7hLIZ.LJFF.iterator();
        while (it6.hasNext()) {
            C895260YxV next3 = it6.next();
            if (Intrinsics.areEqual(next3.LIZ, searchResultId)) {
                next3.LIZIZ = z;
            }
        }
    }

    @Override // X.AbstractC894190Yvm
    public final void LJJIJIIJI(Map<String, Object> map, Map<String, Long> map2, String str) throws JSONException {
        DynamicDocument dynamicDocument;
        C2380391I0c c2380391I0c;
        Object obj;
        Object obj2;
        boolean z;
        long jLongValue;
        long jLongValue2;
        Object next;
        Object next2;
        Long l;
        Long l2;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null && (c2380391I0c = (C2380391I0c) dynamicDocument.LIZ("traceCollector")) != null && str != null && str.length() != 0 && map2 != null) {
            JSONArray jSONArray = new JSONArray();
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                obj2 = listSplit$default.get(0);
                obj = listSplit$default.get(1);
            } else {
                obj = null;
                obj2 = null;
            }
            if (this.f.LJJJI() == 1) {
                z = true;
            } else {
                z = false;
            }
            Long l3 = map2.get("ui_operation_flush_start");
            if (l3 != null) {
                jLongValue = l3.longValue();
            } else {
                jLongValue = 0;
            }
            Long l4 = map2.get("ui_operation_flush_end");
            if (l4 != null) {
                jLongValue2 = l4.longValue();
            } else {
                jLongValue2 = 0;
            }
            long j = jLongValue2 - jLongValue;
            if (j > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("card", obj2);
                jSONObject.put("sub_type", obj);
                jSONObject.put("sub_stage", "flush");
                jSONObject.put("value", j);
                jSONArray.put(jSONObject);
            }
            if (z) {
                c2380391I0c.Yk1(new C899350Z9u(new C2380421I0f(j, SystemClock.uptimeMillis() - (System.currentTimeMillis() - jLongValue)), jLongValue, z, jSONArray));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Long> entry : map2.entrySet()) {
                if (entry.getValue() instanceof Number) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    Object value = ((Map.Entry) next).getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue3 = ((Long) value).longValue();
                    do {
                        Object next3 = it.next();
                        Object value2 = ((Map.Entry) next3).getValue();
                        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Long");
                        long jLongValue4 = ((Long) value2).longValue();
                        if (jLongValue3 < jLongValue4) {
                            next = next3;
                            jLongValue3 = jLongValue4;
                        }
                    } while (it.hasNext());
                }
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 == null) {
                return;
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            if (!it2.hasNext()) {
                next2 = null;
            } else {
                next2 = it2.next();
                if (it2.hasNext()) {
                    Object value3 = ((Map.Entry) next2).getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Long");
                    long jLongValue5 = ((Long) value3).longValue();
                    do {
                        Object next4 = it2.next();
                        Object value4 = ((Map.Entry) next4).getValue();
                        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Long");
                        long jLongValue6 = ((Long) value4).longValue();
                        if (jLongValue5 > jLongValue6) {
                            next2 = next4;
                            jLongValue5 = jLongValue6;
                        }
                    } while (it2.hasNext());
                }
            }
            Map.Entry entry3 = (Map.Entry) next2;
            if (entry3 == null) {
                return;
            }
            Object value5 = entry2.getValue();
            if (!(value5 instanceof Long) || (l = (Long) value5) == null) {
                return;
            }
            long jLongValue7 = l.longValue();
            Object value6 = entry3.getValue();
            if (!(value6 instanceof Long) || (l2 = (Long) value6) == null) {
                return;
            }
            long jLongValue8 = l2.longValue();
            Long l5 = (Long) linkedHashMap.get("create_vdom_start");
            if (l5 != null) {
                long jLongValue9 = l5.longValue();
                long j2 = jLongValue - jLongValue9;
                if (jLongValue9 > 0 && j2 > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("card", obj2);
                    jSONObject2.put("sub_type", obj);
                    jSONObject2.put("sub_stage", "updateData");
                    jSONObject2.put("value", j2);
                    jSONArray.put(jSONObject2);
                }
            }
            c2380391I0c.Yk1(new C899350Z9u(new C2380421I0f(jLongValue7 - jLongValue8, SystemClock.uptimeMillis() - (System.currentTimeMillis() - jLongValue8)), jLongValue8, z, jSONArray));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0234  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJIL(java.lang.String r25, org.json.JSONObject r26, org.json.JSONObject r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility.LJJIL(java.lang.String, org.json.JSONObject, org.json.JSONObject):org.json.JSONObject");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [T, org.json.JSONObject] */
    public static void LJJJI(PerfMonitorAbility perfMonitorAbility, JSONObject jSONObject, JSONObject jSONObject2, String str, int i) {
        String str2 = null;
        if ((i & 1) != 0) {
            jSONObject = null;
        }
        if ((i & 2) != 0) {
            jSONObject2 = null;
        }
        if ((i & 4) == 0) {
            str2 = str;
        }
        perfMonitorAbility.getClass();
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "PerfMonitorAbility:report");
        }
        try {
            if (!perfMonitorAbility.g && !SearchDynamicMonitorSampleDrop.LIZ("search_lynx_card_load_duration")) {
                perfMonitorAbility.g = true;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (!((C895320Yxb) EcSearchResultCostOptV3.LIZIZ.getValue()).LIZIZ()) {
                    objectRef.element = perfMonitorAbility.LJJIL(str2, jSONObject, jSONObject2);
                }
                Task.callInBackground(new ACallableS1S1400000_21(objectRef, str2, perfMonitorAbility, jSONObject, jSONObject2, 1));
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "PerfMonitorAbility:report");
            }
        }
    }
}
