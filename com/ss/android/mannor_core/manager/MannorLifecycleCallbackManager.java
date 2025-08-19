package com.ss.android.mannor_core.manager;

import X.C21502618yj;
import X.C21502818yl;
import X.C21504918z6;
import X.C21505818zF;
import X.C21505918zG;
import X.InterfaceC21504618z3;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor.api.mob.MannorComponentLoadLifecycle;
import com.ss.android.mannor_core.manager.MannorLifecycleCallbackManager;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.ComponentRelation;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorLifecycleCallbackManager {
    public final C21505818zF LIZ;
    public final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public MannorLifecycleCallbackManager(final C21505818zF mannorContextHolder, C21505918zG c21505918zG) {
        String string;
        final InterfaceC21504618z3 interfaceC21504618z3;
        Map<String, ? extends InterfaceC21504618z3> map;
        Set setKeySet;
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        this.LIZ = mannorContextHolder;
        Map<String, ComponentData> map2 = mannorContextHolder.LJI;
        if (map2 != null && (setKeySet = ((LinkedHashMap) map2).keySet()) != null) {
            string = setKeySet.toString();
        } else {
            string = null;
        }
        C21504918z6.LIZLLL("Spider_Mannor_SDK_Info", Intrinsics.stringPlus("register lifecycle, these are: ", string));
        for (final Map.Entry entry : ((LinkedHashMap) mannorContextHolder.LJI).entrySet()) {
            if (c21505918zG != null && (map = c21505918zG.LJIILIIL) != null) {
                interfaceC21504618z3 = map.get(entry.getKey());
            } else {
                interfaceC21504618z3 = null;
            }
            mannorContextHolder.LJIIIZ.put(entry.getKey(), new InterfaceC21504618z3() { // from class: X.18z1
                public long LIZ;

                @Override // X.InterfaceC21504618z3
                public final void LIZIZ(InterfaceC21506818zP mannorComponent) throws JSONException {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LIZIZ(mannorComponent);
                    }
                    C21505818zF c21505818zF = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF.LIZIZ, c21505818zF.LJ);
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "runtime ready", jSONObjectLIZJ));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_runtime_ready");
                }

                @Override // X.InterfaceC21504618z3
                public final void LJII(InterfaceC21506818zP mannorComponent) {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    mannorComponent.setShow(true);
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LJII(mannorComponent);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mannor component id is ");
                    sb.append(mannorComponent.getType());
                    sb.append(", on per show");
                    C21504918z6.LIZLLL("Mannor_SDK_Component", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC21504618z3
                public final void LJIIJ(InterfaceC21506818zP mannorComponent) throws JSONException {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    if (!(mannorComponent instanceof C21509918zu)) {
                        this.LIZIZ.LIZ(entry.getKey(), "default", "close", new JSONObject());
                    }
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LJIIJ(mannorComponent);
                    }
                    C21505818zF c21505818zF = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF.LIZIZ, c21505818zF.LJ);
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "close", jSONObjectLIZJ));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_close");
                }

                @Override // X.InterfaceC21504618z3
                public final void LIZ(InterfaceC21506818zP mannorComponent) throws JSONException {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    JSONObject jSONObject = new JSONObject();
                    MannorLifecycleCallbackManager.LIZIZ(this.LIZIZ, jSONObject, null, null, null, null, null, null, entry.getValue().getUri(), 126);
                    this.LIZIZ.LIZ(entry.getKey(), "default", "destroy", jSONObject);
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LIZ(mannorComponent);
                    }
                    C21505818zF c21505818zF = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF.LIZIZ, c21505818zF.LJ);
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "destroy", jSONObjectLIZJ));
                    C21505818zF c21505818zF2 = mannorContextHolder;
                    Pair[] pairArr = new Pair[2];
                    String uri = entry.getValue().getUri();
                    if (uri == null) {
                        uri = "";
                    }
                    pairArr[0] = TuplesKt.to("uri", uri);
                    pairArr[1] = TuplesKt.to("type", mannorComponent.getType());
                    C21503618yt.LIZIZ(c21505818zF2, "mannor_component_destroy", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_destroy");
                }

                @Override // X.InterfaceC21504618z3
                public final void LJIIIIZZ(InterfaceC21506818zP mannorComponent) throws JSONException {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    JSONObject jSONObject = new JSONObject();
                    MannorLifecycleCallbackManager.LIZIZ(this.LIZIZ, jSONObject, null, null, null, null, null, null, entry.getValue().getUri(), 126);
                    this.LIZIZ.LIZ(entry.getKey(), "default", "init", jSONObject);
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LJIIIIZZ(mannorComponent);
                    }
                    C21505818zF c21505818zF = mannorContextHolder;
                    Pair[] pairArr = new Pair[2];
                    String uri = entry.getValue().getUri();
                    if (uri == null) {
                        uri = "";
                    }
                    pairArr[0] = TuplesKt.to("uri", uri);
                    pairArr[1] = TuplesKt.to("type", mannorComponent.getType());
                    C21503618yt.LIZIZ(c21505818zF, "mannor_component_init", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                    C21505818zF c21505818zF2 = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF2.LIZIZ, c21505818zF2.LJ);
                    jSONObjectLIZJ.put("component_type", entry.getValue().getType());
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "init", jSONObjectLIZJ));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_init");
                }

                @Override // X.InterfaceC21504618z3
                public final void LJIIIZ(InterfaceC21506818zP mannorComponent, JSONObject extra) throws JSONException {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Object value = this.LIZIZ.LIZIZ.getValue();
                    C21505818zF c21505818zF = mannorContextHolder;
                    MannorComponentLoadLifecycle mannorComponentLoadLifecycle = MannorComponentLoadLifecycle.OnShow;
                    value.getClass();
                    C21503218yp.LIZ(c21505818zF, mannorComponent, mannorComponentLoadLifecycle);
                    if (!(mannorComponent instanceof C21509918zu)) {
                        this.LIZIZ.LIZ(entry.getKey(), "default", "show", extra);
                    }
                    mannorComponent.setShow(true);
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LJIIIZ(mannorComponent, new JSONObject());
                    }
                    C21505818zF c21505818zF2 = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF2.LIZIZ, c21505818zF2.LJ);
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "show", jSONObjectLIZJ));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_show_finish");
                }

                @Override // X.InterfaceC21504618z3
                public final void LJFF(InterfaceC21506818zP mannorComponent, JSONObject extra) throws JSONException {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Object value = this.LIZIZ.LIZIZ.getValue();
                    C21505818zF c21505818zF = mannorContextHolder;
                    MannorComponentLoadLifecycle mannorComponentLoadLifecycle = MannorComponentLoadLifecycle.LoadSuccess;
                    value.getClass();
                    C21503218yp.LIZ(c21505818zF, mannorComponent, mannorComponentLoadLifecycle);
                    MannorLifecycleCallbackManager.LIZIZ(this.LIZIZ, extra, 1, null, null, null, Long.valueOf(System.currentTimeMillis() - this.LIZ), null, entry.getValue().getUri(), 92);
                    this.LIZIZ.LIZ(entry.getKey(), "default", TrackLoadSettingsAtom.TYPE, extra);
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LJFF(mannorComponent, new JSONObject());
                    }
                    C21505818zF c21505818zF2 = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF2.LIZIZ, c21505818zF2.LJ);
                    Map.Entry<String, ComponentData> entry2 = entry;
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    String uri = entry2.getValue().getUri();
                    String str = "";
                    if (uri == null) {
                        uri = "";
                    }
                    jSONObjectLIZJ.put("uri", uri);
                    jSONObjectLIZJ.put("load_duration", System.currentTimeMillis() - this.LIZ);
                    jSONObjectLIZJ.put("status", 1);
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "load success", jSONObjectLIZJ));
                    C21505818zF c21505818zF3 = mannorContextHolder;
                    Pair[] pairArr = new Pair[3];
                    String uri2 = entry.getValue().getUri();
                    if (uri2 != null) {
                        str = uri2;
                    }
                    pairArr[0] = TuplesKt.to("uri", str);
                    pairArr[1] = TuplesKt.to("type", mannorComponent.getType());
                    pairArr[2] = TuplesKt.to("load_duration", Long.valueOf(System.currentTimeMillis() - this.LIZ));
                    C21503618yt.LIZIZ(c21505818zF3, "mannor_component_load_success", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_load_success");
                }

                @Override // X.InterfaceC21504618z3
                public final void LJ(InterfaceC21506818zP mannorComponent, JSONObject extra) throws JSONException {
                    Map<String, ? extends Object> map3;
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    this.LIZ = System.currentTimeMillis();
                    MannorLifecycleCallbackManager.LIZIZ(this.LIZIZ, extra, 0, null, null, null, null, null, entry.getValue().getUri(), 124);
                    this.LIZIZ.LIZ(entry.getKey(), "default", TrackLoadSettingsAtom.TYPE, extra);
                    C21505818zF c21505818zF = mannorContextHolder;
                    Pair[] pairArr = new Pair[2];
                    String uri = entry.getValue().getUri();
                    if (uri == null) {
                        uri = "";
                    }
                    pairArr[0] = TuplesKt.to("uri", uri);
                    pairArr[1] = TuplesKt.to("type", mannorComponent.getType());
                    C21503618yt.LIZIZ(c21505818zF, "mannor_component_load_start", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                    Map<String, ? extends Map<String, ? extends Object>> map4 = mannorContextHolder.LJIJI;
                    if (map4 == null) {
                        map3 = null;
                    } else {
                        map3 = map4.get(entry.getKey());
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map.Entry<String, ComponentData> entry2 = entry;
                    linkedHashMap.put("onestop", Boolean.TRUE);
                    linkedHashMap.put("mannor_enable", Boolean.valueOf(entry2.getValue().getMannorEnable()));
                    if (map3 != null) {
                        linkedHashMap.putAll(map3);
                    }
                    linkedHashMap.put("component_id", Long.valueOf(entry2.getValue().getId()));
                    mannorComponent.setGlobalProps(linkedHashMap);
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LJ(mannorComponent, extra);
                    }
                    C21505818zF c21505818zF2 = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF2.LIZIZ, c21505818zF2.LJ);
                    Map.Entry<String, ComponentData> entry3 = entry;
                    jSONObjectLIZJ.put("component_type", entry3.getValue().getType());
                    jSONObjectLIZJ.put("uri", entry3.getValue().getUri());
                    jSONObjectLIZJ.put("status", 0);
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "load start", jSONObjectLIZJ));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_load_start");
                }

                @Override // X.InterfaceC21504618z3
                public final void LJI(InterfaceC21506818zP mannorComponent, JSONObject extra) throws JSONException {
                    Integer numValueOf;
                    InterfaceC877700YOn interfaceC877700YOnLJIIJ;
                    View viewRealView;
                    View viewRealView2;
                    InterfaceC877700YOn interfaceC877700YOnLJIIJ2;
                    View viewRealView3;
                    ComponentRelation.ContainerInfo show2hideContainers;
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Object value = this.LIZIZ.LIZIZ.getValue();
                    C21505818zF c21505818zF = mannorContextHolder;
                    MannorComponentLoadLifecycle mannorComponentLoadLifecycle = MannorComponentLoadLifecycle.RenderSuccess;
                    value.getClass();
                    C21503218yp.LIZ(c21505818zF, mannorComponent, mannorComponentLoadLifecycle);
                    MannorLifecycleCallbackManager.LIZIZ(this.LIZIZ, extra, null, null, null, null, null, Long.valueOf(System.currentTimeMillis() - this.LIZ), entry.getValue().getUri(), 62);
                    MannorLifecycleCallbackManager mannorLifecycleCallbackManager = this.LIZIZ;
                    ComponentRelation componentRelation = (ComponentRelation) ((LinkedHashMap) mannorLifecycleCallbackManager.LIZ.LJII).get(entry.getKey());
                    if (componentRelation != null && (show2hideContainers = componentRelation.getShow2hideContainers()) != null) {
                        numValueOf = Integer.valueOf(show2hideContainers.getAnimationType());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 1) {
                            if (mannorLifecycleCallbackManager.LIZ.LIZ != null && (interfaceC877700YOnLJIIJ2 = mannorComponent.LJIIJ()) != null && (viewRealView3 = interfaceC877700YOnLJIIJ2.realView()) != null) {
                                viewRealView3.setAlpha(0.0f);
                                viewRealView3.setTranslationX(-r2.getResources().getDisplayMetrics().widthPixels);
                            }
                        } else if (numValueOf.intValue() == 2) {
                            InterfaceC877700YOn interfaceC877700YOnLJIIJ3 = mannorComponent.LJIIJ();
                            if (interfaceC877700YOnLJIIJ3 != null && (viewRealView2 = interfaceC877700YOnLJIIJ3.realView()) != null) {
                                viewRealView2.setAlpha(0.0f);
                                viewRealView2.setTranslationY(C04BY.LIZ(viewRealView2.getContext(), 15.0f));
                            }
                        } else if (numValueOf.intValue() == 4 && (interfaceC877700YOnLJIIJ = mannorComponent.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                            viewRealView.setAlpha(0.0f);
                            viewRealView.setTranslationY(-C04BY.LIZ(viewRealView.getContext(), 20.0f));
                        }
                    }
                    this.LIZIZ.LIZ(entry.getKey(), "default", "render", extra);
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LJI(mannorComponent, new JSONObject());
                    }
                    C21505818zF c21505818zF2 = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF2.LIZIZ, c21505818zF2.LJ);
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "renderFirstScreen", jSONObjectLIZJ));
                    C21505818zF c21505818zF3 = mannorContextHolder;
                    Pair[] pairArr = new Pair[3];
                    String uri = entry.getValue().getUri();
                    if (uri == null) {
                        uri = "";
                    }
                    pairArr[0] = TuplesKt.to("uri", uri);
                    pairArr[1] = TuplesKt.to("type", mannorComponent.getType());
                    pairArr[2] = TuplesKt.to("render_duration", Long.valueOf(System.currentTimeMillis() - this.LIZ));
                    C21503618yt.LIZIZ(c21505818zF3, "mannor_component_first_screen", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_first_screen");
                }

                @Override // X.InterfaceC21504618z3
                public final void LIZLLL(InterfaceC21506818zP mannorComponent, String clickPosition, JSONObject extra) throws JSONException {
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    if (!(mannorComponent instanceof C21509918zu)) {
                        this.LIZIZ.LIZ(entry.getKey(), clickPosition, "click", extra);
                    }
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LIZLLL(mannorComponent, clickPosition, extra);
                    }
                    C21505818zF c21505818zF = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF.LIZIZ, c21505818zF.LJ);
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    C21504918z6.LIZLLL("Mannor_SDK_Component", C21504918z6.LIZ("Component", "click", jSONObjectLIZJ));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_click");
                }

                /* JADX WARN: Type inference failed for: r7v1, types: [X.18xS, X.18yu] */
                @Override // X.InterfaceC21504618z3
                public final void LIZJ(InterfaceC21506818zP mannorComponent, int i, int i2, String str, JSONObject extra) throws JSONException {
                    char c;
                    int i3;
                    Intrinsics.checkNotNullParameter(mannorComponent, "mannorComponent");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    mannorComponent.LJJJJZ();
                    if (i2 != 1) {
                        if (i2 != 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Loki call downgrade but type=");
                            sb.append(i2);
                            sb.append(" unknown");
                            C21504918z6.LJ(StringBuilderCache.release(sb));
                            i3 = 2;
                            c = 1;
                        } else {
                            c = 1;
                            MannorLifecycleCallbackManager.LIZIZ(this.LIZIZ, extra, null, Integer.valueOf(i2), Integer.valueOf(i), str, Long.valueOf(System.currentTimeMillis() - this.LIZ), null, entry.getValue().getUri(), 64);
                            this.LIZIZ.LIZ(entry.getKey(), "default", "downgrade", extra);
                            C21505818zF c21505818zF = mannorContextHolder;
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str);
                            String uri = entry.getValue().getUri();
                            if (uri == null) {
                                uri = "";
                            }
                            pairArr[1] = TuplesKt.to("uri", uri);
                            i3 = 2;
                            pairArr[2] = TuplesKt.to("type", mannorComponent.getType());
                            C21503618yt.LIZIZ(c21505818zF, "mannor_component_downgrade", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                        }
                    } else {
                        c = 1;
                        MannorLifecycleCallbackManager.LIZIZ(this.LIZIZ, extra, 2, Integer.valueOf(i2), Integer.valueOf(i), str, Long.valueOf(System.currentTimeMillis() - this.LIZ), null, entry.getValue().getUri(), 64);
                        this.LIZIZ.LIZ(entry.getKey(), "default", TrackLoadSettingsAtom.TYPE, extra);
                        C21505818zF c21505818zF2 = mannorContextHolder;
                        Pair[] pairArr2 = new Pair[4];
                        pairArr2[0] = TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str);
                        String uri2 = entry.getValue().getUri();
                        if (uri2 == null) {
                            uri2 = "";
                        }
                        pairArr2[1] = TuplesKt.to("uri", uri2);
                        i3 = 2;
                        pairArr2[2] = TuplesKt.to("load_duration", Long.valueOf(System.currentTimeMillis() - this.LIZ));
                        pairArr2[3] = TuplesKt.to("type", mannorComponent.getType());
                        C21503618yt.LIZIZ(c21505818zF2, "mannor_component_load_error", new JSONObject(MapsKt__MapsKt.mapOf(pairArr2)));
                    }
                    InterfaceC21504618z3 interfaceC21504618z32 = interfaceC21504618z3;
                    if (interfaceC21504618z32 != null) {
                        interfaceC21504618z32.LIZJ(mannorComponent, i, i2, str, new JSONObject());
                    }
                    ?? r7 = new AbstractC21494718xS() { // from class: X.18yu
                        @Override // X.InterfaceC1519340pWz
                        public final String getName() {
                            return "mannor.broadcastToHost";
                        }

                        @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
                        public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
                            Intrinsics.checkNotNullParameter(component, "component");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                            super.LIZIZ(component, params, iReturn);
                            LIZJ(component.LJIIIZ().getType(), params, iReturn);
                        }

                        public final void LIZJ(String type, JSONObject params, InterfaceC1565110qio iReturn) {
                            InterfaceC21503918yw interfaceC21503918yw;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                            MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
                            if (mannorContextProviderFactory != null && (interfaceC21503918yw = (InterfaceC21503918yw) mannorContextProviderFactory.LIZIZ(InterfaceC21503918yw.class)) != null) {
                                interfaceC21503918yw.LIZ();
                            }
                        }
                    };
                    r7.LIZ(mannorContextHolder.LJIILL.LIZIZ);
                    String type = mannorComponent.getType();
                    Pair[] pairArr3 = new Pair[i3];
                    pairArr3[0] = TuplesKt.to("event", "ad_loading_error");
                    pairArr3[c] = TuplesKt.to("params", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str))));
                    r7.LIZJ(type, new JSONObject(MapsKt__MapsKt.mapOf(pairArr3)), new C21494318xO());
                    C21505818zF c21505818zF3 = mannorContextHolder;
                    JSONObject jSONObjectLIZJ = C21504918z6.LIZJ(c21505818zF3.LIZIZ, c21505818zF3.LJ);
                    jSONObjectLIZJ.put("component_type", mannorComponent.getType());
                    jSONObjectLIZJ.put(PushMessageHelper.ERROR_MESSAGE, str);
                    C21504918z6.LIZIZ("Mannor_SDK_Component", C21504918z6.LIZ("Component", "downgrade", jSONObjectLIZJ));
                    C21504818z5.LIZ(mannorComponent, "mannor_component_downgrade");
                }
            });
        }
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(115));
    }

    public final void LIZ(String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        Long lValueOf;
        String string;
        Long creativeId;
        if (!this.LIZ.LJFF(str, str2, str3)) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"init", TrackLoadSettingsAtom.TYPE, "render", "destroy", "downgrade", "close"}).contains(str3)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObjectOptJSONObject.put("component_type", str);
                jSONObjectOptJSONObject.put("style_id", this.LIZ.LJFF);
                ComponentData componentData = (ComponentData) ((LinkedHashMap) this.LIZ.LJI).get(str);
                if (componentData == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(componentData.getId());
                }
                jSONObjectOptJSONObject.put("component_id", String.valueOf(lValueOf));
                String strStringPlus = Intrinsics.stringPlus("component_", str3);
                AdData adData = this.LIZ.LIZIZ;
                if (adData == null || (creativeId = adData.getCreativeId()) == null || (string = creativeId.toString()) == null) {
                    string = "";
                }
                C21502618yj.LIZ(strStringPlus, "mannor_monitor", null, null, string, this.LIZ.LJ, null, jSONObjectOptJSONObject, null);
                return;
            }
            return;
        }
        C21502818yl.LJI(this.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("key_type", str), TuplesKt.to("key_view", str2), TuplesKt.to("key_life", str3), TuplesKt.to("key_extra", jSONObject)));
    }

    public static void LIZIZ(MannorLifecycleCallbackManager mannorLifecycleCallbackManager, JSONObject jSONObject, Integer num, Integer num2, Integer num3, String str, Long l, Long l2, String str2, int i) throws JSONException {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            l = null;
        }
        if ((i & 64) != 0) {
            l2 = null;
        }
        if ((i & 128) != 0) {
            str2 = null;
        }
        mannorLifecycleCallbackManager.getClass();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            if (num != null) {
                jSONObjectOptJSONObject.put("status", num.intValue());
            }
            if (num2 != null) {
                jSONObjectOptJSONObject.put("type", num2.intValue());
            }
            if (str2 != null) {
                jSONObjectOptJSONObject.put("uri", str2);
            }
            if (num3 != null) {
                jSONObjectOptJSONObject.put("code", num3.intValue());
            }
            if (str != null) {
                jSONObjectOptJSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
            }
            if (l != null) {
                jSONObjectOptJSONObject.put("load_duration", l.longValue());
            }
            if (l2 != null) {
                jSONObjectOptJSONObject.put("render_duration", l2.longValue());
            }
            jSONObject.put("ad_extra_data", jSONObjectOptJSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.mannor_core.man.MannorLifecycleCallbackManager", "supplementAdExtraData", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C21504918z6.LIZIZ("Spider_Mannor_SDK_Crash", message);
        }
    }
}
