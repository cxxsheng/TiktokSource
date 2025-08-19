package com.bytedance.android.shopping.anchorv4.perf.preload;

import X.C02B3;
import X.C335380Cyb;
import X.C335780CzF;
import X.InterfaceC335600Cyx;
import X.InterfaceC335770CzE;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadDataManager;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaProcessor;
import com.bytedance.android.shopping.api.anchorv3.ECUIParamKt;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PdpPreloadDataManager implements InterfaceC335770CzE {
    public static final PdpPreloadDataManager LIZJ;
    public final RenamedLruCache<C02B3, PackParsedDTO> LIZ;
    public final Set<C02B3> LIZIZ;

    static {
        PdpPreloadDataManager pdpPreloadDataManager;
        C335380Cyb c335380Cyb = C335380Cyb.LJII;
        if (c335380Cyb != null && c335380Cyb.LIZ()) {
            pdpPreloadDataManager = new PdpPreloadDataManager();
        } else {
            pdpPreloadDataManager = null;
        }
        LIZJ = pdpPreloadDataManager;
    }

    public PdpPreloadDataManager() {
        int iIntValue;
        Integer numLIZLLL;
        String str = C335380Cyb.LJI;
        C335380Cyb c335380Cyb = C335380Cyb.LJII;
        if (c335380Cyb != null && (numLIZLLL = c335380Cyb.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 10;
        }
        this.LIZ = new RenamedLruCache<>(iIntValue);
        this.LIZIZ = new LinkedHashSet();
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            applicationContext.registerComponentCallbacks(new ComponentCallbacks2() { // from class: X.0Cz8
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration newConfig) {
                    Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                    PdpPreloadDataManager pdpPreloadDataManager = this.a;
                    int iMaxSize = pdpPreloadDataManager.LIZ.maxSize() / 2;
                    synchronized (pdpPreloadDataManager) {
                        pdpPreloadDataManager.LIZ.trimToSize(iMaxSize);
                    }
                }

                @Override // android.content.ComponentCallbacks2
                public final void onTrimMemory(int i) {
                    PdpPreloadDataManager pdpPreloadDataManager = this.a;
                    int iMaxSize = pdpPreloadDataManager.LIZ.maxSize() / 2;
                    synchronized (pdpPreloadDataManager) {
                        pdpPreloadDataManager.LIZ.trimToSize(iMaxSize);
                    }
                }
            });
        }
    }

    public static InterfaceC335600Cyx LIZJ(String str) {
        InterfaceC335600Cyx interfaceC335600Cyx = null;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://ec_goods_pdp", false, 2, null)) {
            interfaceC335600Cyx = new InterfaceC335600Cyx() { // from class: X.0CyE
                public PdpSchemaProcessor LIZ;

                @Override // X.InterfaceC335600Cyx
                public final String LIZ() {
                    C335170CyG c335170CyGLJIIL;
                    PdpSchemaProcessor pdpSchemaProcessor = this.LIZ;
                    if (pdpSchemaProcessor != null && (c335170CyGLJIIL = pdpSchemaProcessor.LJIIL()) != null) {
                        return c335170CyGLJIIL.LJ;
                    }
                    return null;
                }

                @Override // X.InterfaceC335600Cyx
                public final Boolean LIZIZ() {
                    C335320CyV c335320CyVLJII;
                    PdpSchemaProcessor pdpSchemaProcessor = this.LIZ;
                    if (pdpSchemaProcessor != null && (c335320CyVLJII = pdpSchemaProcessor.LJII()) != null) {
                        return c335320CyVLJII.LIZLLL;
                    }
                    return null;
                }

                @Override // X.InterfaceC335600Cyx
                public final String getProductId() {
                    C335170CyG c335170CyGLJIIL;
                    PdpSchemaProcessor pdpSchemaProcessor = this.LIZ;
                    if (pdpSchemaProcessor != null && (c335170CyGLJIIL = pdpSchemaProcessor.LJIIL()) != null) {
                        return c335170CyGLJIIL.LIZLLL;
                    }
                    return null;
                }

                @Override // X.InterfaceC335600Cyx
                public final Map<String, String> LIZJ() throws JSONException {
                    String str2;
                    boolean zBooleanValue;
                    boolean zBooleanValue2;
                    List listSplit$default;
                    PdpSchemaProcessor pdpSchemaProcessor = this.LIZ;
                    Integer intOrNull = null;
                    if (pdpSchemaProcessor == null) {
                        return null;
                    }
                    C335340CyX c335340CyX = new C335340CyX();
                    String str3 = pdpSchemaProcessor.LJI().LJIILL;
                    if (str3 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                        str2 = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default);
                    } else {
                        str2 = null;
                    }
                    C335170CyG c335170CyGLJIIL = pdpSchemaProcessor.LJIIL();
                    String str4 = pdpSchemaProcessor.LJIIL().LJFF;
                    WireFrameSchemaInfo wireFrameSchemaInfo = pdpSchemaProcessor.LJIIL().LJIIIIZZ;
                    if (str2 != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                    }
                    String str5 = pdpSchemaProcessor.LJII().LJIJI;
                    Boolean bool = pdpSchemaProcessor.LJII().LIZLLL;
                    int iIntValue = 0;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    c335170CyGLJIIL.LJIIIIZZ = c335340CyX.LIZ(str4, wireFrameSchemaInfo, intOrNull, str5, zBooleanValue);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("product_id", pdpSchemaProcessor.LJIIL().LIZLLL);
                    linkedHashMap.put("promotion_id", pdpSchemaProcessor.LJIIL().LJ);
                    linkedHashMap.put("product_pre_info", ECHybridGsonUtilKt.toJSONString(pdpSchemaProcessor.LJIIL().LJIIIIZZ));
                    String str6 = pdpSchemaProcessor.LJI().LJIIZILJ;
                    String str7 = "";
                    if (str6 == null) {
                        str6 = "";
                    }
                    linkedHashMap.put("header_config", str6);
                    String str8 = pdpSchemaProcessor.LJI().LJIILL;
                    if (str8 == null) {
                        str8 = "";
                    }
                    linkedHashMap.put("ecom_scene_id", str8);
                    Boolean bool2 = pdpSchemaProcessor.LJII().LIZLLL;
                    if (bool2 != null) {
                        zBooleanValue2 = bool2.booleanValue();
                    } else {
                        zBooleanValue2 = true;
                    }
                    linkedHashMap.put("full_mode", String.valueOf(zBooleanValue2));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("search_product_card_type", pdpSchemaProcessor.LJI().LJIJ);
                    jSONObject.put("channel_id", pdpSchemaProcessor.LJI().LJIJI);
                    Integer num = pdpSchemaProcessor.LJI().LJIJJ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    jSONObject.put("channel_type", iIntValue);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    linkedHashMap.put("ui_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    String str9 = pdpSchemaProcessor.LJII().LJIJJLI;
                    if (str9 != null) {
                        str7 = str9;
                    }
                    linkedHashMap.put("preload_extra", str7);
                    return linkedHashMap;
                }

                @Override // X.InterfaceC335600Cyx
                public final void parse(String schema) {
                    C335320CyV c335320CyVLJII;
                    C335160CyF c335160CyFLJI;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                    if (applicationContext != null) {
                        Uri uri = Uri.parse(schema);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        PdpSchemaProcessor pdpSchemaProcessor = new PdpSchemaProcessor(applicationContext, uri);
                        this.LIZ = pdpSchemaProcessor;
                        C335170CyG c335170CyGLJIIL = pdpSchemaProcessor.LJIIL();
                        if (c335170CyGLJIIL != null) {
                            c335170CyGLJIIL.LJ();
                        }
                        PdpSchemaProcessor pdpSchemaProcessor2 = this.LIZ;
                        if (pdpSchemaProcessor2 != null && (c335160CyFLJI = pdpSchemaProcessor2.LJI()) != null) {
                            c335160CyFLJI.LJ();
                        }
                        PdpSchemaProcessor pdpSchemaProcessor3 = this.LIZ;
                        if (pdpSchemaProcessor3 != null && (c335320CyVLJII = pdpSchemaProcessor3.LJII()) != null) {
                            c335320CyVLJII.LJ();
                        }
                    }
                }
            };
        } else {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://ec_goods_detail", false, 2, null)) {
                interfaceC335600Cyx = new InterfaceC335600Cyx() { // from class: X.0CyW
                    public String LIZ;
                    public String LIZIZ;
                    public Uri LIZJ;
                    public Boolean LIZLLL;

                    @Override // X.InterfaceC335600Cyx
                    public final String LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC335600Cyx
                    public final Boolean LIZIZ() {
                        return this.LIZLLL;
                    }

                    @Override // X.InterfaceC335600Cyx
                    public final String getProductId() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC335600Cyx
                    public final Map<String, String> LIZJ() throws JSONException {
                        String strOptString;
                        List listSplit$default;
                        String str2;
                        Uri uri = this.LIZJ;
                        LinkedHashMap linkedHashMap = null;
                        intOrNull = null;
                        intOrNull = null;
                        intOrNull = null;
                        Integer intOrNull = null;
                        if (uri != null) {
                            WireFrameSchemaInfo wireFrameSchemaInfo = (WireFrameSchemaInfo) ECUIParamKt.toObjectOrNull(uri.getQueryParameter("product_pre_info"), WireFrameSchemaInfo.class);
                            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(uri.getQueryParameter("request_additions"));
                            String queryParameter = uri.getQueryParameter("cover_img");
                            String queryParameter2 = uri.getQueryParameter("first_cid");
                            boolean zLJIIJJI = C337620D5h.LJIIJJI(uri.getQueryParameter("fullscreen"), true);
                            String queryParameter3 = uri.getQueryParameter("header_config");
                            if (queryParameter3 == null) {
                                queryParameter3 = "";
                            }
                            String queryParameter4 = uri.getQueryParameter("preload_extra");
                            if (queryParameter4 == null) {
                                queryParameter4 = "";
                            }
                            JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(uri.getQueryParameter("meta_params"));
                            if (jSONObjectOrNull2 == null) {
                                jSONObjectOrNull2 = new JSONObject();
                            }
                            this.LIZLLL = Boolean.valueOf(zLJIIJJI);
                            if (jSONObjectOrNull != null) {
                                strOptString = jSONObjectOrNull.optString("ecom_scene_id");
                                if (strOptString != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (str2 = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default)) != null) {
                                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                                }
                            } else {
                                strOptString = null;
                            }
                            WireFrameSchemaInfo wireFrameSchemaInfoLIZ = new C335340CyX().LIZ(queryParameter, wireFrameSchemaInfo, intOrNull, queryParameter2, zLJIIJJI);
                            linkedHashMap = new LinkedHashMap();
                            String str3 = this.LIZ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            linkedHashMap.put("product_id", str3);
                            String str4 = this.LIZIZ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            linkedHashMap.put("promotion_id", str4);
                            linkedHashMap.put("product_pre_info", ECHybridGsonUtilKt.toJSONString(wireFrameSchemaInfoLIZ));
                            linkedHashMap.put("header_config", queryParameter3);
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            linkedHashMap.put("ecom_scene_id", strOptString);
                            linkedHashMap.put("full_mode", String.valueOf(zLJIIJJI));
                            JSONObject jSONObject = new JSONObject();
                            String queryParameter5 = uri.getQueryParameter("channel_id");
                            if (!C337620D5h.LIZJ(queryParameter5)) {
                                queryParameter5 = jSONObjectOrNull2.optString("channel_id");
                            }
                            jSONObject.put("channel_id", queryParameter5);
                            int iLJIILJJIL = C337620D5h.LJIILJJIL(uri.getQueryParameter("channel_type"), 0);
                            if (iLJIILJJIL == 0) {
                                iLJIILJJIL = C337620D5h.LJIILJJIL(jSONObjectOrNull2.optString("channel_type"), 0);
                            }
                            jSONObject.put("channel_type", iLJIILJJIL);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            linkedHashMap.put("ui_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            linkedHashMap.put("preload_extra", queryParameter4);
                        }
                        return linkedHashMap;
                    }

                    @Override // X.InterfaceC335600Cyx
                    public final void parse(String schema) {
                        Uri uri;
                        String queryParameter;
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        String queryParameter2 = null;
                        try {
                            uri = Uri.parse(schema);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.per1.pre1.OldSchemaParser", "pa", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                            uri = null;
                        }
                        this.LIZJ = uri;
                        if (uri != null) {
                            queryParameter = uri.getQueryParameter("promotion_id");
                        } else {
                            queryParameter = null;
                        }
                        this.LIZ = queryParameter;
                        Uri uri2 = this.LIZJ;
                        if (uri2 != null) {
                            queryParameter2 = uri2.getQueryParameter("product_id");
                        }
                        this.LIZIZ = queryParameter2;
                    }
                };
            }
            return interfaceC335600Cyx;
        }
        interfaceC335600Cyx.parse(str);
        return interfaceC335600Cyx;
    }

    @Override // X.InterfaceC335770CzE
    public final void LIZ(String scene, List<C335780CzF> list) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(list, "list");
        Lazy lazy = UIUtils.LIZ;
        if (UIUtils.LIZJ()) {
            ThreadUtilKt.LIZIZ(new ALambdaS136S1200000_7(this, (PdpPreloadDataManager) scene, (String) list, (List<C335780CzF>) 8));
        } else {
            LJ(scene, list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[PHI: r7 r8 r10
      0x0036: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v0 java.lang.String), (r7v2 java.lang.String), (r7v2 java.lang.String) binds: [B:8:0x001b, B:9:0x001d, B:13:0x002f, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r8v1 X.0Cyx) = (r8v0 X.0Cyx), (r8v0 X.0Cyx), (r8v4 X.0Cyx), (r8v4 X.0Cyx) binds: [B:8:0x001b, B:9:0x001d, B:13:0x002f, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v0 java.lang.String), (r10v2 java.lang.String), (r10v2 java.lang.String) binds: [B:8:0x001b, B:9:0x001d, B:13:0x002f, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r12, java.util.List<X.C335780CzF> r13) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadDataManager.LJ(java.lang.String, java.util.List):void");
    }

    public final synchronized PackParsedDTO LIZIZ(String scene, String str, String str2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if ((str2 != null && str2.length() != 0) || (str != null && str.length() != 0)) {
            return this.LIZ.get(new C02B3(str2, str, scene));
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0007, code lost:
    
        if (r4.length() == 0) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZLLL(java.lang.String r3, java.lang.String r4, java.lang.String r5, com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r4 == 0) goto L9
            int r0 = r4.length()     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L12
        L9:
            if (r5 == 0) goto L23
            int r0 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L12
            goto L23
        L12:
            if (r6 == 0) goto L23
            androidx.collection.RenamedLruCache<X.02B3, com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO> r1 = r2.LIZ     // Catch: java.lang.Throwable -> L20
            X.02B3 r0 = new X.02B3     // Catch: java.lang.Throwable -> L20
            r0.<init>(r5, r4, r3)     // Catch: java.lang.Throwable -> L20
            r1.put(r0, r6)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)
            return
        L20:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L23:
            monitor-exit(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadDataManager.LIZLLL(java.lang.String, java.lang.String, java.lang.String, com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO):void");
    }
}
