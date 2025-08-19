package com.ss.android.ugc.aweme.discover.lynx.mob;

import O.O;
import X.C0YD0;
import X.C876030YIc;
import X.C895250YxU;
import Y.ACallableS408S0100000_21;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchLynxDurationTraceRefactor;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public final class LynxCardLoadDurationHelper {
    public static final Lazy<Set<String>> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(238));
    public Map<String, String> LIZLLL;
    public long LJ;
    public JSONObject LJFF;
    public JSONObject LJI;
    public String LJII;
    public int LIZ = -1;
    public final HashMap<String, Long> LIZIZ = new HashMap<>();
    public C895250YxU LIZJ = new C895250YxU();
    public JSONObject LJIIIIZZ = new JSONObject();

    public static boolean LIZLLL() {
        return ((Boolean) SearchLynxDurationTraceRefactor.LIZ.getValue()).booleanValue();
    }

    public final void LIZIZ() {
        this.LIZIZ.clear();
        this.LIZJ = new C895250YxU();
        this.LJFF = null;
        this.LJI = null;
    }

    public final void LJI() {
        if (this.LIZJ.LIZJ() == null && this.LIZJ.LIZ() == null) {
            return;
        }
        this.LIZJ.LJIILJJIL("Bullet");
        Task.call(new ACallableS408S0100000_21(this, 3), Task.BACKGROUND_EXECUTOR);
    }

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZJ.LJ());
        jSONObject.put("origin_type", this.LIZJ.LIZLLL());
        jSONObject.put("is_first_load", this.LIZJ.LJJIL());
        jSONObject.put("is_reuse", this.LIZJ.LJJJIL());
        jSONObject.put("ssr_template_key", this.LIZJ.LJI());
        jSONObject.put("ssr_version", this.LIZJ.LJII());
        jSONObject.put("channel", this.LIZJ.LIZJ());
        jSONObject.put("bundle", this.LIZJ.LIZ());
        jSONObject.put("is_success", this.LIZJ.LJJIZ());
        jSONObject.put("error_desc", this.LIZJ.LJJIJLIJ());
        jSONObject.put("card_type_name", this.LIZJ.LIZIZ());
        return jSONObject;
    }

    public final void LJ(JSONObject jSONObject) {
        Unit unit;
        try {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.LIZ);
            if (c0yd0LIZIZ != null) {
                for (String str : ((LinkedHashMap) c0yd0LIZIZ.LJIILLIIL).keySet()) {
                    new StringBuilder();
                    jSONObject.put(O.C("_lynx_data_", str), ((LinkedHashMap) c0yd0LIZIZ.LJIILLIIL).get(str));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.mob.lyn10", "prcusmet2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJII(DynamicPatch dynamicPatch) {
        String schema;
        int i;
        SearchDynamicPatch searchDynamicPatch;
        if (dynamicPatch != null && (schema = dynamicPatch.getSchema()) != null) {
            Uri uri = Uri.parse(schema);
            this.LIZJ.LJIL(schema);
            this.LIZJ.LJIILIIL(uri.getQueryParameter("channel"));
            this.LIZJ.LJIIIZ(uri.getQueryParameter("bundle"));
            this.LIZJ.LJIIZILJ(dynamicPatch.getOriginType());
            this.LIZJ.LJIIL(dynamicPatch.getCardTypeName());
            this.LIZJ.LJJI(dynamicPatch.ssrVersion);
            this.LIZJ.LJJ(dynamicPatch.ssrTemplateKey);
            String str = dynamicPatch.templateSource;
            if (str != null) {
                this.LIZJ.LJLIIIL(Integer.valueOf(str.length()));
            }
            this.LIZJ.LJIILL(dynamicPatch.getHydrateType());
            C895250YxU c895250YxU = this.LIZJ;
            if ((dynamicPatch instanceof SearchDynamicPatch) && (searchDynamicPatch = (SearchDynamicPatch) dynamicPatch) != null) {
                i = searchDynamicPatch.realShowTimes;
            } else {
                i = 0;
            }
            c895250YxU.LJJZZI(i);
            if (SearchAdMonitorSetting.INSTANCE.isOpen() && AdEventUtil.INSTANCE.getLynxAwemeRawAd(dynamicPatch) != null) {
                this.LIZLLL = ISearchAdDataService.DefaultImpls.extractPerformanceEventData$default(SearchAdDataService.LJI(), schema, dynamicPatch, Integer.valueOf(dynamicPatch.getOriginType()), 0, 8, null);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJIIIZ(String state) {
        long jLongValue;
        Long l;
        long jValueOf;
        Long l2;
        Long l3;
        long jLongValue2;
        Long l4;
        Long l5;
        Long l6;
        Long l7;
        Long l8;
        Intrinsics.checkNotNullParameter(state, "state");
        if (LIZLLL()) {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LJIIJ(state);
        }
        this.LIZIZ.put(state, Long.valueOf(System.currentTimeMillis()));
        Long lValueOf = null;
        long jLongValue3 = -1;
        switch (state.hashCode()) {
            case -1877114794:
                if (state.equals("onLoadBusinessEnd") && (l8 = this.LIZIZ.get("onLoadBusinessStart")) != null) {
                    long jLongValue4 = l8.longValue();
                    C895250YxU c895250YxU = this.LIZJ;
                    Long l9 = this.LIZIZ.get("onLoadBusinessEnd");
                    if (l9 != null) {
                        jLongValue3 = l9.longValue() - jLongValue4;
                    }
                    c895250YxU.LJJJJIZL(jLongValue3);
                    if (!LIZLLL()) {
                        C895250YxU c895250YxU2 = this.LIZJ;
                        c895250YxU2.LJJJLL((c895250YxU2.LJJII() - this.LIZJ.LJJIII()) - this.LIZJ.LJJIIJ());
                    }
                    if (this.LIZJ.LJIIIIZZ() == 1) {
                        C895250YxU c895250YxU3 = this.LIZJ;
                        c895250YxU3.LJJLIIIJILLIZJL(Long.valueOf(c895250YxU3.LJJIJIIJI()));
                        Long lLJJIJL = this.LIZJ.LJJIJL();
                        if (lLJJIJL != null) {
                            long jLongValue5 = lLJJIJL.longValue();
                            if (jLongValue5 >= 0) {
                                C895250YxU c895250YxU4 = this.LIZJ;
                                c895250YxU4.LJJLIIIJILLIZJL(Long.valueOf(c895250YxU4.LJJIJIIJI() - jLongValue5));
                            }
                        }
                    }
                    if (LIZLLL() && this.LIZJ.LJJJIL() == 1) {
                        LJI();
                        break;
                    }
                }
                break;
            case -1805645626:
                if (state.equals("onReuseEnd")) {
                    Long l10 = this.LIZIZ.get("onReuseStart");
                    if (l10 != null || (l10 = this.LIZIZ.get("onLoadBusinessStart")) != null) {
                        long jLongValue6 = l10.longValue();
                        this.LIZJ.LJJZZIII(1);
                        this.LIZJ.LJJLIIIJLLLLLLLZ(0);
                        this.LIZJ.LJLIIL(1);
                        if (LIZLLL()) {
                            C895250YxU c895250YxU5 = this.LIZJ;
                            Long l11 = this.LIZIZ.get("onReuseEnd");
                            if (l11 != null) {
                                jLongValue3 = l11.longValue() - jLongValue6;
                            }
                            c895250YxU5.LJJJLL(jLongValue3);
                            break;
                        } else {
                            C895250YxU c895250YxU6 = this.LIZJ;
                            Long l12 = this.LIZIZ.get("onReuseEnd");
                            if (l12 != null) {
                                jLongValue3 = l12.longValue() - jLongValue6;
                            }
                            c895250YxU6.LJJJJIZL(jLongValue3);
                            LJI();
                            break;
                        }
                    }
                }
                break;
            case -1744359303:
                if (state.equals("onHydrateDecodeEnd") && (l7 = this.LIZIZ.get("onHydrateDecodeStart")) != null) {
                    long jLongValue7 = l7.longValue();
                    C895250YxU c895250YxU7 = this.LIZJ;
                    Long l13 = this.LIZIZ.get("onHydrateDecodeEnd");
                    if (l13 != null) {
                        lValueOf = Long.valueOf(l13.longValue() - jLongValue7);
                    }
                    c895250YxU7.LJJJZ(lValueOf);
                    break;
                }
                break;
            case -1663747331:
                if (state.equals("onFlushStart")) {
                    this.LIZJ.LJJJLIIL(null);
                    break;
                }
                break;
            case -1278935936:
                state.equals("onHydrateDecodeStart");
                break;
            case -1032595820:
                if (state.equals("onLoadBulletEnd") && (l6 = this.LIZIZ.get("onLoadBulletStart")) != null) {
                    long jLongValue8 = l6.longValue();
                    C895250YxU c895250YxU8 = this.LIZJ;
                    Long l14 = this.LIZIZ.get("onLoadBulletEnd");
                    if (l14 != null) {
                        jLongValue3 = l14.longValue() - jLongValue8;
                    }
                    c895250YxU8.LJJJJJ(jLongValue3);
                    break;
                }
                break;
            case -404788665:
                if (state.equals("onHydrateEnd")) {
                    this.LIZJ.LJJLJLI(1);
                    Long l15 = this.LIZIZ.get("onHydrateStart");
                    if (l15 != null) {
                        long jLongValue9 = l15.longValue();
                        Long l16 = this.LIZIZ.get("onHydrateEnd");
                        if (l16 != null) {
                            long jLongValue10 = l16.longValue() - jLongValue9;
                            if (jLongValue10 > -1) {
                                this.LIZJ.LJJLIIIIJ(Long.valueOf(jLongValue10));
                                break;
                            }
                        }
                    }
                }
                break;
            case -174028837:
                if (state.equals("onLoadBulletStart") && (l5 = this.LIZIZ.get("onLoadBusinessStart")) != null) {
                    long jLongValue11 = l5.longValue();
                    C895250YxU c895250YxU9 = this.LIZJ;
                    Long l17 = this.LIZIZ.get("onLoadBulletStart");
                    if (l17 != null) {
                        jLongValue3 = l17.longValue() - jLongValue11;
                    }
                    c895250YxU9.LJJJJJL(jLongValue3);
                    break;
                }
                break;
            case -45550195:
                if (state.equals("onReuseStart") && !LIZLLL()) {
                    LIZIZ();
                    this.LIZIZ.put(state, Long.valueOf(System.currentTimeMillis()));
                    if (this.LJ > 0) {
                        this.LIZJ.LJJLIIIJLLLLLLLZ(0);
                    }
                    this.LJ = System.currentTimeMillis();
                    break;
                }
                break;
            case -7943907:
                if (state.equals("onLoadBusinessStart")) {
                    LIZIZ();
                    this.LIZIZ.put(state, Long.valueOf(System.currentTimeMillis()));
                    if (this.LJ > 0) {
                        this.LIZJ.LJJLIIIJLLLLLLLZ(0);
                    }
                    this.LJ = System.currentTimeMillis();
                    break;
                }
                break;
            case 98776474:
                if (state.equals("onSSRDecodeEnd") && (l4 = this.LIZIZ.get("onSSRDecodeStart")) != null) {
                    long jLongValue12 = l4.longValue();
                    C895250YxU c895250YxU10 = this.LIZJ;
                    Long l18 = this.LIZIZ.get("onSSRDecodeEnd");
                    if (l18 != null) {
                        lValueOf = Long.valueOf(l18.longValue() - jLongValue12);
                    }
                    c895250YxU10.LJJLI(lValueOf);
                    break;
                }
                break;
            case 320163875:
                if (state.equals("onLoadFail")) {
                    this.LIZJ.LJLIIL(0);
                    LJI();
                    break;
                }
                break;
            case 385908599:
                state.equals("onPageUpdate");
                break;
            case 448019809:
                state.equals("onSSRDecodeStart");
                break;
            case 673114678:
                if (state.equals("onFlushEnd") && (l3 = this.LIZIZ.get("onFlushStart")) != null) {
                    long jLongValue13 = l3.longValue();
                    Long l19 = this.LIZIZ.get("onFlushEnd");
                    if (l19 != null) {
                        jLongValue2 = l19.longValue() - jLongValue13;
                    } else {
                        jLongValue2 = -1;
                    }
                    C895250YxU c895250YxU11 = this.LIZJ;
                    if (jLongValue2 > -1) {
                        lValueOf = Long.valueOf(jLongValue2);
                    }
                    c895250YxU11.LJJJLIIL(lValueOf);
                    break;
                }
                break;
            case 1053975925:
                if (state.equals("onDrawFromCache") && (l2 = this.LIZIZ.get("onLoadBusinessStart")) != null) {
                    long jLongValue14 = l2.longValue();
                    C895250YxU c895250YxU12 = this.LIZJ;
                    Long l20 = this.LIZIZ.get("onDrawFromCache");
                    if (l20 != null) {
                        jLongValue3 = l20.longValue() - jLongValue14;
                    }
                    c895250YxU12.LJJJJIZL(jLongValue3);
                    this.LIZJ.LJJZZIII(0);
                    this.LIZJ.LJJLIIIJLLLLLLLZ(0);
                    this.LIZJ.LJJJJI();
                    this.LIZJ.LJLIIL(1);
                    LJI();
                    break;
                }
                break;
            case 1539066211:
                if (state.equals("onFirstLoadPerfReady")) {
                    if (this.LIZJ.LJJII() > 0 && (l = this.LIZIZ.get("onLoadBusinessStart")) != null) {
                        long jLongValue15 = l.longValue();
                        C895250YxU c895250YxU13 = this.LIZJ;
                        Long l21 = this.LIZIZ.get("onFirstLoadPerfReady");
                        if (l21 != null) {
                            jValueOf = Long.valueOf(l21.longValue() - jLongValue15);
                        } else {
                            jValueOf = -1L;
                        }
                        c895250YxU13.LJJJJZI(jValueOf);
                    }
                    this.LIZJ.LJLIIL(1);
                    LJI();
                    break;
                }
                break;
            case 1853225678:
                if (state.equals("onHydrateStart")) {
                    this.LIZJ.LJJLJLI(0);
                    Long l22 = this.LIZIZ.get("onSSRRenderEnd");
                    if (l22 != null) {
                        jLongValue = l22.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    Long l23 = this.LIZIZ.get("onHydrateStart");
                    if (l23 != null) {
                        jLongValue3 = l23.longValue();
                    }
                    if (jLongValue >= 0 && jLongValue3 >= 0) {
                        this.LIZJ.LJJLIIIJJI(Long.valueOf(jLongValue3 - jLongValue));
                        break;
                    }
                }
                break;
        }
    }

    public final void LIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JSONObject jSONObject = this.LJIIIIZZ;
            jSONObject.put(key, j + jSONObject.optLong(key, 0L));
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.mob.lyn10", "aexlonmet2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIIIIZZ(Uri uri, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C895250YxU c895250YxU = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(" , uri: ");
        sb.append(uri);
        c895250YxU.LJJLIIIJLJLI(StringBuilderCache.release(sb));
    }

    public static void LJFF(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("duration")) != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (((objOpt instanceof Long) || (objOpt instanceof Double) || (objOpt instanceof Float) || (objOpt instanceof String) || (objOpt instanceof Boolean) || (objOpt instanceof Integer)) && !LJIIIZ.getValue().contains(next)) {
                        jSONObject2.put(next, objOpt);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.mob.lyn10", "prsdkper2met2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
