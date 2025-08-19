package com.ss.android.ugc.gamora.editor.sticker.texttemplate;

import X.C0GU1;
import X.C1383040lz9;
import X.C2268221DjV;
import X.C2301101EvR;
import X.C2301111EvS;
import X.C743850Szs;
import X.C762220ToP;
import X.C762240ToR;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.ALambdaS0S1900000_50;
import kotlin.jvm.internal.ALambdaS195S1200000_50;
import kotlin.jvm.internal.ALambdaS358S0300000_50;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class TextTemplateEffectHelper {
    public static final List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ttf", "otf"});
    public static final HashMap<String, String> LJIIIIZZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("sticker", "new_text_template_sticker_anim"), TuplesKt.to("text", "new_text_template_text_anim"), TuplesKt.to("fonts", "new_text_template_font"), TuplesKt.to("default", "new_text_template_sticker"), TuplesKt.to("flower", "new_text_template_flower"));
    public static final LruCache<String, C2301111EvS> LJIIIZ = new LruCache<>(50);
    public final Context LIZ;
    public final Lazy LIZIZ;
    public final LruCache<String, C2301101EvR> LIZJ;
    public long LIZLLL;
    public final Map<String, Disposable> LJ;
    public final Random LJFF;
    public String LJI;

    public final C0GU1 LJIIIZ() {
        return (C0GU1) this.LIZIZ.getValue();
    }

    public static String LJIIL(String str) {
        File file = (File) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(FilesKt__FileTreeWalkKt.walk$default(new File(str), null, 1, null).maxDepth(1), AFLambdaS406S0000000_47.get$arr$(11)));
        if (file != null) {
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            return path;
        }
        return str;
    }

    public final void LJII(final Function1<? super String, Unit> function1, final Function1<? super PanelInfoModel, Unit> function12) {
        this.LIZLLL = System.currentTimeMillis();
        C0GU1 c0gu1LJIIIZ = LJIIIZ();
        String str = this.LJI;
        if (str == null) {
            str = "dy_text_template";
        }
        c0gu1LJIIIZ.LJIJ(str, true, new IFetchPanelInfoListener() { // from class: X.1F8W
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                if (panelInfoModel != null) {
                    Function1<PanelInfoModel, Unit> function13 = function12;
                    TextTemplateEffectHelper textTemplateEffectHelper = this;
                    if (function13 != null) {
                        function13.invoke(panelInfoModel);
                    }
                    TextTemplateEffectHelper.LJIIJJI(System.currentTimeMillis() - textTemplateEffectHelper.LIZLLL, "text_template_download_panel");
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                String msg2;
                Function1<String, Unit> function13 = function1;
                if (function13 != null) {
                    if (exceptionResult == null || (msg2 = exceptionResult.getMsg()) == null) {
                        msg2 = "";
                    }
                    function13.invoke(msg2);
                }
                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                    msg = "";
                }
                TextTemplateEffectHelper.LJIIJ(System.currentTimeMillis() - this.LIZLLL, msg, "", "text_template_download_panel");
            }
        });
    }

    public TextTemplateEffectHelper(Context context, Function1<? super TextTemplateEffectHelper, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 422));
        this.LIZJ = new LruCache<>(50);
        this.LJ = new LinkedHashMap();
        this.LJFF = new Random();
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    public static void LJIIJJI(long j, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            TerminalMonitor.monitorStatusRate(str, 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.tex14.tex25", "mores4dowsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static Disposable LIZ(final int i, final int i2, final Function1 function1) {
        return Observable.interval(0L, 32L, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper$createRefreshProgressEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                Function1<Integer, Unit> function12;
                int iLongValue = i + (((int) l.longValue()) * 3);
                if (iLongValue <= i2 && (function12 = function1) != null) {
                    function12.invoke(Integer.valueOf(iLongValue));
                }
                return Unit.INSTANCE;
            }
        }, 57));
    }

    public static void LJIIIIZZ(String coverTos, Function1 fail, Function1 success) {
        Intrinsics.checkNotNullParameter(coverTos, "coverTos");
        Intrinsics.checkNotNullParameter(fail, "fail");
        Intrinsics.checkNotNullParameter(success, "success");
        Lazy lazy = TemplatePanelApi.LIZ;
        TemplatePanelApi.LIZLLL().getRecommendTextCoverInfo("142710f02c3a11e8b42429f14557854a", coverTos, "videocover_template_text", TEEffectUtils.getEffectVersion()).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS482S0200000_9(fail, (Function1<? super String, Unit>) success, (Function1<? super PanelInfoModel, Unit>) 263), 57));
    }

    public final void LJ(String effectId, final Function1 function1, final Function4 function4) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        LruCache<String, C2301111EvS> lruCache = LJIIIZ;
        if (C1383040lz9.LIZ(lruCache, effectId)) {
            C2301111EvS c2301111EvS = lruCache.get(effectId);
            if (c2301111EvS != null) {
                function4.invoke(c2301111EvS.LIZ, c2301111EvS.LIZIZ, c2301111EvS.LIZJ, c2301111EvS.LIZLLL);
                return;
            }
            return;
        }
        final ALambdaS195S1200000_50 aLambdaS195S1200000_50 = new ALambdaS195S1200000_50(this, (TextTemplateEffectHelper) effectId, (String) function1, (Function1<? super String, Unit>) 2);
        LJIIIZ().downloadEffect(effectId, new IFetchEffectListener() { // from class: X.1F8T
            public final /* synthetic */ Function1<Integer, Unit> LIZIZ = null;

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                final Effect effect2 = effect;
                if (effect2 == null) {
                    aLambdaS195S1200000_50.invoke("", 1);
                    return;
                }
                String sdkExtra = effect2.getSdkExtra();
                if (sdkExtra == null) {
                    sdkExtra = "";
                }
                List<C762240ToR> listLIZ = C762220ToP.LIZ(sdkExtra);
                if (listLIZ == null) {
                    aLambdaS195S1200000_50.invoke("", 1);
                    return;
                }
                if (listLIZ.isEmpty()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.add("depend_resource_list", new JsonArray());
                    Function1<Integer, Unit> function12 = this.LIZIZ;
                    if (function12 != null) {
                        function12.invoke(100);
                    }
                    Disposable disposableRemove = this.LJ.remove(effect2.getEffectId());
                    if (disposableRemove != null) {
                        disposableRemove.dispose();
                    }
                    String string = jsonObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ArrayList arrayList = new ArrayList();
                    C1383040lz9.LIZIZ(TextTemplateEffectHelper.LJIIIZ, effect2.getEffectId(), new C2301111EvS(effect2, string, arrayList, arrayList));
                    Function4<Effect, String, List<String>, List<String>, Unit> function42 = function4;
                    if (function42 == null) {
                        return;
                    }
                    function42.invoke(effect2, string, arrayList, arrayList);
                    return;
                }
                Disposable disposableRemove2 = this.LJ.remove(effect2.getEffectId());
                if (disposableRemove2 != null) {
                    disposableRemove2.dispose();
                }
                int i = 10;
                this.LJ.put(effect2.getEffectId(), TextTemplateEffectHelper.LIZ(50, (100 - this.LJFF.nextInt(20)) - 10, this.LIZIZ));
                final TextTemplateEffectHelper textTemplateEffectHelper = this;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listLIZ) {
                    String strLIZJ = ((C762240ToR) obj).LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    Object arrayList2 = linkedHashMap.get(strLIZJ);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strLIZJ, arrayList2);
                    }
                    ((List) arrayList2).add(obj);
                }
                final Function2<String, Integer, Unit> function2 = aLambdaS195S1200000_50;
                Function1<Integer, Unit> function13 = this.LIZIZ;
                final Function4<Effect, String, List<String>, List<String>, Unit> function43 = function4;
                textTemplateEffectHelper.getClass();
                final JsonArray jsonArray = new JsonArray();
                final ArrayList arrayList3 = new ArrayList();
                final ArrayList arrayList4 = new ArrayList();
                final AtomicInteger atomicInteger = new AtomicInteger(linkedHashMap.size());
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", "dependence"));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    final String str = (String) entry.getKey();
                    Iterable iterable = (Iterable) entry.getValue();
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, i));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        String strLIZ = ((C762240ToR) it.next()).LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        arrayList5.add(strLIZ);
                    }
                    final Function1<Integer, Unit> function14 = function13;
                    textTemplateEffectHelper.LJIIIZ().LJJLIIIIJ(arrayList5, mapMapOf, new IFetchEffectListByIdsListener() { // from class: X.1F8a
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            Function2<String, Integer, Unit> function22 = function2;
                            if (function22 != null) {
                                String msg = e.getMsg();
                                Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                                function22.invoke(msg, Integer.valueOf(e.getErrorCode()));
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse) {
                            EffectListResponse effectListResponse2 = effectListResponse;
                            if (effectListResponse2 != null) {
                                TextTemplateEffectHelper textTemplateEffectHelper2 = textTemplateEffectHelper;
                                Function2<String, Integer, Unit> function22 = function2;
                                AtomicInteger atomicInteger2 = atomicInteger;
                                Effect effect3 = effect2;
                                ArrayList<String> arrayList6 = arrayList3;
                                ArrayList<String> arrayList7 = arrayList4;
                                Function1<Integer, Unit> function15 = function14;
                                Function4<Effect, String, List<String>, List<String>, Unit> function44 = function43;
                                String str2 = str;
                                JsonArray jsonArray2 = jsonArray;
                                textTemplateEffectHelper2.LJIIIZ().LJJIIZI(effectListResponse2.getData(), new C0G1R(new ALambdaS0S1900000_50(effectListResponse2, (EffectListResponse) atomicInteger2, (AtomicInteger) effect3, (Effect) arrayList6, arrayList7, (ArrayList<String>) textTemplateEffectHelper2, (TextTemplateEffectHelper) function15, (Function1<? super Integer, Unit>) function44, (Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit>) str2, (String) jsonArray2, (JsonArray) 2), function22));
                            }
                        }
                    });
                    function13 = function14;
                    i = 10;
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("");
                }
            }
        });
    }

    public final void LIZLLL(final String effectId, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function12, final Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit> function4) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        final ALambdaS195S1200000_50 aLambdaS195S1200000_50 = new ALambdaS195S1200000_50(this, (TextTemplateEffectHelper) effectId, (String) function1, (Function1<? super String, Unit>) 1);
        LJIIIZ().downloadEffect(effectId, new IFetchEffectListener() { // from class: X.1F8V
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (effect2 == null) {
                    aLambdaS195S1200000_50.invoke("", 1);
                    return;
                }
                String sdkExtra = effect2.getSdkExtra();
                if (sdkExtra == null) {
                    sdkExtra = "";
                }
                List<C762240ToR> listLIZ = C762220ToP.LIZ(sdkExtra);
                if (listLIZ == null) {
                    aLambdaS195S1200000_50.invoke("", 1);
                    return;
                }
                if (listLIZ.isEmpty()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.add("depend_resource_list", new JsonArray());
                    Disposable disposableRemove = this.LJ.remove(effectId);
                    if (disposableRemove != null) {
                        disposableRemove.dispose();
                    }
                    String string = jsonObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ArrayList arrayList = new ArrayList();
                    C1383040lz9.LIZIZ(this.LIZJ, effectId, new C2301101EvR(string, arrayList, arrayList));
                    Function4<Effect, String, List<String>, List<String>, Unit> function42 = function4;
                    if (function42 == null) {
                        return;
                    }
                    function42.invoke(effect2, string, arrayList, arrayList);
                    return;
                }
                Disposable disposableRemove2 = this.LJ.remove(effectId);
                if (disposableRemove2 != null) {
                    disposableRemove2.dispose();
                }
                this.LJ.put(effectId, TextTemplateEffectHelper.LIZ(50, (100 - r0.LJFF.nextInt(20)) - 10, function12));
                TextTemplateEffectHelper textTemplateEffectHelper = this;
                Function2<String, Integer, Unit> function2 = aLambdaS195S1200000_50;
                Function1<Integer, Unit> function13 = function12;
                Function4<Effect, String, List<String>, List<String>, Unit> function43 = function4;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listLIZ) {
                    String strLIZJ = ((C762240ToR) obj).LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    Object arrayList2 = linkedHashMap.get(strLIZJ);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strLIZJ, arrayList2);
                    }
                    ((List) arrayList2).add(obj);
                }
                textTemplateEffectHelper.LJI(effect2, linkedHashMap, function2, function13, function43);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<String, Unit> function13 = function1;
                if (function13 != null) {
                    function13.invoke("");
                }
            }
        });
    }

    public static void LJFF(final TextTemplateEffectHelper textTemplateEffectHelper, String category, final Function1 function1, final Function1 function12) {
        textTemplateEffectHelper.getClass();
        Intrinsics.checkNotNullParameter(category, "category");
        textTemplateEffectHelper.LIZLLL = System.currentTimeMillis();
        C0GU1 c0gu1LJIIIZ = textTemplateEffectHelper.LJIIIZ();
        String str = textTemplateEffectHelper.LJI;
        if (str == null) {
            str = "dy_text_template";
        }
        c0gu1LJIIIZ.LJIILJJIL(str, category, 0, 0, "", new IFetchCategoryEffectListener() { // from class: X.1F8X
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                if (categoryPageModel != null) {
                    Function1<CategoryPageModel, Unit> function13 = function12;
                    TextTemplateEffectHelper textTemplateEffectHelper2 = textTemplateEffectHelper;
                    if (function13 != null) {
                        function13.invoke(categoryPageModel);
                    }
                    TextTemplateEffectHelper.LJIIJJI(System.currentTimeMillis() - textTemplateEffectHelper2.LIZLLL, "text_template_download_panel");
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                String msg2;
                Function1<String, Unit> function13 = function1;
                if (function13 != null) {
                    if (exceptionResult == null || (msg2 = exceptionResult.getMsg()) == null) {
                        msg2 = "";
                    }
                    function13.invoke(msg2);
                }
                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                    msg = "";
                }
                TextTemplateEffectHelper.LJIIJ(System.currentTimeMillis() - textTemplateEffectHelper.LIZLLL, msg, "", "text_template_download_panel");
            }
        });
    }

    public static void LJIIJ(long j, String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorMsg", str);
            jSONObject.put("effect", str2);
            jSONObject.put("duration", j);
            TerminalMonitor.monitorStatusRate(str3, 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.tex14.tex25", "mores4dowfai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZIZ(final Effect effect, Function2<? super String, ? super Integer, Unit> function2, final Function1<? super Integer, Unit> function1, final Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit> function4) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (C1383040lz9.LIZ(this.LIZJ, effect.getEffectId())) {
            C2301101EvR c2301101EvR = this.LIZJ.get(effect.getEffectId());
            if (c2301101EvR != null) {
                if (function1 != null) {
                    function1.invoke(100);
                }
                function4.invoke(effect, c2301101EvR.LIZ, c2301101EvR.LIZIZ, c2301101EvR.LIZJ);
                return;
            }
            return;
        }
        this.LIZLLL = System.currentTimeMillis();
        if (!this.LJ.containsKey(effect.getEffectId())) {
            this.LJ.put(effect.getEffectId(), LIZ(1, 50, function1));
        }
        final ALambdaS358S0300000_50 aLambdaS358S0300000_50 = new ALambdaS358S0300000_50(this, (TextTemplateEffectHelper) effect, (Effect) function2, (Function2<? super String, ? super Integer, Unit>) 3);
        LJIIIZ().LJJJLZIJ(effect, new IFetchEffectListener() { // from class: X.1F8S
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                List<C762240ToR> listLIZ = C762220ToP.LIZ(effect.getSdkExtra());
                if (listLIZ == null) {
                    aLambdaS358S0300000_50.invoke("", 0);
                    return;
                }
                if (listLIZ.isEmpty()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.add("depend_resource_list", new JsonArray());
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(100);
                    }
                    Disposable disposableRemove = this.LJ.remove(effect.getEffectId());
                    if (disposableRemove != null) {
                        disposableRemove.dispose();
                    }
                    String string = jsonObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ArrayList arrayList = new ArrayList();
                    C1383040lz9.LIZIZ(this.LIZJ, effect.getEffectId(), new C2301101EvR(string, arrayList, arrayList));
                    Function4<Effect, String, List<String>, List<String>, Unit> function42 = function4;
                    if (function42 == null) {
                        return;
                    }
                    function42.invoke(effect, string, arrayList, arrayList);
                    return;
                }
                Disposable disposableRemove2 = this.LJ.remove(effect.getEffectId());
                if (disposableRemove2 != null) {
                    disposableRemove2.dispose();
                }
                int i = 10;
                this.LJ.put(effect.getEffectId(), TextTemplateEffectHelper.LIZ(50, (100 - this.LJFF.nextInt(20)) - 10, function1));
                final TextTemplateEffectHelper textTemplateEffectHelper = this;
                final Effect effect3 = effect;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listLIZ) {
                    String strLIZJ = ((C762240ToR) obj).LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    Object arrayList2 = linkedHashMap.get(strLIZJ);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strLIZJ, arrayList2);
                    }
                    ((List) arrayList2).add(obj);
                }
                final Function2<String, Integer, Unit> function22 = aLambdaS358S0300000_50;
                Function1<Integer, Unit> function13 = function1;
                final Function4<Effect, String, List<String>, List<String>, Unit> function43 = function4;
                textTemplateEffectHelper.getClass();
                final JsonArray jsonArray = new JsonArray();
                final ArrayList arrayList3 = new ArrayList();
                final ArrayList arrayList4 = new ArrayList();
                final AtomicInteger atomicInteger = new AtomicInteger(linkedHashMap.size());
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", "dependence"));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    final String str = (String) entry.getKey();
                    Iterable iterable = (Iterable) entry.getValue();
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, i));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        String strLIZ = ((C762240ToR) it.next()).LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        arrayList5.add(strLIZ);
                    }
                    final Function1<Integer, Unit> function14 = function13;
                    textTemplateEffectHelper.LJIIIZ().LJJLIIIIJ(arrayList5, mapMapOf, new IFetchEffectListByIdsListener() { // from class: X.1F8Z
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            Function2<String, Integer, Unit> function23 = function22;
                            if (function23 != null) {
                                String msg = e.getMsg();
                                Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                                function23.invoke(msg, Integer.valueOf(e.getErrorCode()));
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse) {
                            EffectListResponse effectListResponse2 = effectListResponse;
                            if (effectListResponse2 != null) {
                                TextTemplateEffectHelper textTemplateEffectHelper2 = textTemplateEffectHelper;
                                Function2<String, Integer, Unit> function23 = function22;
                                AtomicInteger atomicInteger2 = atomicInteger;
                                Effect effect4 = effect3;
                                ArrayList<String> arrayList6 = arrayList3;
                                ArrayList<String> arrayList7 = arrayList4;
                                Function1<Integer, Unit> function15 = function14;
                                Function4<Effect, String, List<String>, List<String>, Unit> function44 = function43;
                                String str2 = str;
                                JsonArray jsonArray2 = jsonArray;
                                textTemplateEffectHelper2.LJIIIZ().LJJIIZI(effectListResponse2.getData(), new C0G1R(new ALambdaS0S1900000_50(effectListResponse2, (EffectListResponse) atomicInteger2, (AtomicInteger) textTemplateEffectHelper2, (TextTemplateEffectHelper) effect4, (Effect) arrayList6, arrayList7, (ArrayList<String>) function15, (Function1<? super Integer, Unit>) function44, (Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit>) str2, (String) jsonArray2, (JsonArray) 0), function23));
                            }
                        }
                    });
                    function13 = function14;
                    i = 10;
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<String, Integer, Unit> function22 = aLambdaS358S0300000_50;
                String msg = e.getMsg();
                Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                function22.invoke(msg, Integer.valueOf(e.getErrorCode()));
            }
        });
    }

    public final void LIZJ(final Effect effect, Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function12, final Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit> function4) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (C1383040lz9.LIZ(this.LIZJ, effect.getEffectId())) {
            C2301101EvR c2301101EvR = this.LIZJ.get(effect.getEffectId());
            if (c2301101EvR != null) {
                if (function12 != null) {
                    function12.invoke(100);
                }
                if (function4 != null) {
                    function4.invoke(effect, c2301101EvR.LIZ, c2301101EvR.LIZIZ, c2301101EvR.LIZJ);
                }
            }
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(">>> 命中缓存 ");
            sb.append(effect.getName());
            sb.append(" <<<");
            c743850Szs.LJIIL("downloadNewTextTemplateResource", StringBuilderCache.release(sb));
            return;
        }
        this.LIZLLL = System.currentTimeMillis();
        if (!this.LJ.containsKey(effect.getEffectId())) {
            this.LJ.put(effect.getEffectId(), LIZ(1, 50, function12));
        }
        final Function2<? super String, ? super Integer, Unit> aLambdaS358S0300000_50 = new ALambdaS358S0300000_50(this, (TextTemplateEffectHelper) effect, (Effect) function1, (Function1<? super String, Unit>) 4);
        String unzipPath = effect.getUnzipPath();
        if (unzipPath != null && StringsKt__StringsKt.contains$default((CharSequence) unzipPath, (CharSequence) "empty_subtitle_text_template", false, 2, (Object) null)) {
            C743850Szs.LIZJ.LJIIL("downloadNewTextTemplateResource", ">>> 本地资源包 <<<");
            List<C762240ToR> listLIZ = C762220ToP.LIZ(effect.getSdkExtra());
            if (listLIZ == null) {
                aLambdaS358S0300000_50.invoke("", 1);
                return;
            }
            if (listLIZ.isEmpty()) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("depend_resource_list", new JsonArray());
                if (function12 != null) {
                    function12.invoke(100);
                }
                Disposable disposableRemove = this.LJ.remove(effect.getEffectId());
                if (disposableRemove != null) {
                    disposableRemove.dispose();
                }
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ArrayList arrayList = new ArrayList();
                C1383040lz9.LIZIZ(this.LIZJ, effect.getEffectId(), new C2301101EvR(string, arrayList, arrayList));
                if (function4 != null) {
                    function4.invoke(effect, string, arrayList, arrayList);
                    return;
                }
                return;
            }
            Disposable disposableRemove2 = this.LJ.remove(effect.getEffectId());
            if (disposableRemove2 != null) {
                disposableRemove2.dispose();
            }
            this.LJ.put(effect.getEffectId(), LIZ(50, (100 - this.LJFF.nextInt(20)) - 10, function12));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listLIZ) {
                String strLIZJ = ((C762240ToR) obj).LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                Object arrayList2 = linkedHashMap.get(strLIZJ);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(strLIZJ, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            LJI(effect, linkedHashMap, aLambdaS358S0300000_50, function12, function4);
            return;
        }
        LJIIIZ().LJJJLZIJ(effect, new IFetchEffectListener() { // from class: X.1F8U
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                List<C762240ToR> listLIZ2 = C762220ToP.LIZ(effect.getSdkExtra());
                if (listLIZ2 == null) {
                    aLambdaS358S0300000_50.invoke("", 2);
                    return;
                }
                if (listLIZ2.isEmpty()) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.add("depend_resource_list", new JsonArray());
                    Function1<Integer, Unit> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(100);
                    }
                    Disposable disposableRemove3 = this.LJ.remove(effect.getEffectId());
                    if (disposableRemove3 != null) {
                        disposableRemove3.dispose();
                    }
                    String string2 = jsonObject2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    ArrayList arrayList3 = new ArrayList();
                    C1383040lz9.LIZIZ(this.LIZJ, effect.getEffectId(), new C2301101EvR(string2, arrayList3, arrayList3));
                    Function4<Effect, String, List<String>, List<String>, Unit> function42 = function4;
                    if (function42 == null) {
                        return;
                    }
                    function42.invoke(effect, string2, arrayList3, arrayList3);
                    return;
                }
                Disposable disposableRemove4 = this.LJ.remove(effect.getEffectId());
                if (disposableRemove4 != null) {
                    disposableRemove4.dispose();
                }
                this.LJ.put(effect.getEffectId(), TextTemplateEffectHelper.LIZ(50, (100 - this.LJFF.nextInt(20)) - 10, function12));
                TextTemplateEffectHelper textTemplateEffectHelper = this;
                Effect effect3 = effect;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj2 : listLIZ2) {
                    String strLIZJ2 = ((C762240ToR) obj2).LIZJ();
                    if (strLIZJ2 == null) {
                        strLIZJ2 = "";
                    }
                    Object arrayList4 = linkedHashMap2.get(strLIZJ2);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap2.put(strLIZJ2, arrayList4);
                    }
                    ((List) arrayList4).add(obj2);
                }
                textTemplateEffectHelper.LJI(effect3, linkedHashMap2, aLambdaS358S0300000_50, function12, function4);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<String, Integer, Unit> function2 = aLambdaS358S0300000_50;
                String msg = e.getMsg();
                Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                function2.invoke(msg, Integer.valueOf(e.getErrorCode()));
            }
        });
    }

    public final void LJI(Effect effect, Map<String, ? extends List<C762240ToR>> map, final Function2<? super String, ? super Integer, Unit> function2, final Function1<? super Integer, Unit> function1, final Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit> function4) {
        final JsonArray jsonArray = new JsonArray();
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger(map.size());
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(">>> 开始下载资源 ");
        final Effect effect2 = effect;
        sb.append(effect2.getName());
        sb.append(" - ");
        sb.append(effect2.getEffectId());
        sb.append(" count: ");
        sb.append(atomicInteger);
        sb.append(" <<<");
        c743850Szs.LJIIL("fetchNewTextTemplateDependenceInfo", StringBuilderCache.release(sb));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            C743850Szs c743850Szs2 = C743850Szs.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(">>> 下载单个资源 index: ");
            sb2.append(atomicInteger);
            sb2.append(" <<<");
            c743850Szs2.LJIIL("fetchNewTextTemplateDependenceInfo", StringBuilderCache.release(sb2));
            final String str = (String) entry.getKey();
            String str2 = LJIIIIZZ.get(str);
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : iterable) {
                C762240ToR c762240ToR = (C762240ToR) obj;
                Intrinsics.checkNotNullParameter(c762240ToR, "<this>");
                if (Intrinsics.areEqual(c762240ToR.LIZIZ(), "0")) {
                    arrayList3.add(obj);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                C762240ToR c762240ToR2 = (C762240ToR) it.next();
                String strLIZ = c762240ToR2.LIZ();
                if (strLIZ != null && strLIZ.length() > 0) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("resource_id", c762240ToR2.LIZ());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(effect2.getUnzipPath());
                    sb3.append('/');
                    sb3.append(c762240ToR2.LIZ());
                    jsonObject.addProperty(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb3));
                    jsonArray.add(jsonObject);
                    String strLIZ2 = c762240ToR2.LIZ();
                    Intrinsics.checkNotNull(strLIZ2);
                    arrayList.add(strLIZ2);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(effect2.getUnzipPath());
                    sb4.append('/');
                    sb4.append(c762240ToR2.LIZ());
                    arrayList2.add(StringBuilderCache.release(sb4));
                }
            }
            if (str2 == null) {
                if (atomicInteger.decrementAndGet() == 0) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.add("depend_resource_list", jsonArray);
                    String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), (JsonElement) jsonObject2);
                    LruCache<String, C2301101EvR> lruCache = this.LIZJ;
                    String effectId = effect2.getEffectId();
                    Intrinsics.checkNotNull(json);
                    C1383040lz9.LIZIZ(lruCache, effectId, new C2301101EvR(json, arrayList, arrayList2));
                    Disposable disposableRemove = this.LJ.remove(effect2.getEffectId());
                    if (disposableRemove != null) {
                        disposableRemove.dispose();
                    }
                    if (function1 != null) {
                        function1.invoke(100);
                    }
                    if (function4 != null) {
                        function4.invoke(effect2, json, arrayList, arrayList2);
                    }
                }
                C743850Szs.LIZJ.LJIIL("fetchNewTextTemplateDependenceInfo", ">>> panelName == null <<<");
            } else {
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", str2));
                Iterable iterable2 = (Iterable) entry.getValue();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : iterable2) {
                    Intrinsics.checkNotNullParameter((C762240ToR) obj2, "<this>");
                    if (!Intrinsics.areEqual(r0.LIZIZ(), "0")) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    String strLIZ3 = ((C762240ToR) it2.next()).LIZ();
                    if (strLIZ3 == null) {
                        strLIZ3 = "";
                    }
                    arrayList5.add(strLIZ3);
                }
                if (arrayList5.isEmpty()) {
                    if (atomicInteger.decrementAndGet() == 0) {
                        JsonObject jsonObject3 = new JsonObject();
                        jsonObject3.add("depend_resource_list", jsonArray);
                        String json2 = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), (JsonElement) jsonObject3);
                        LruCache<String, C2301101EvR> lruCache2 = this.LIZJ;
                        String effectId2 = effect2.getEffectId();
                        Intrinsics.checkNotNull(json2);
                        C1383040lz9.LIZIZ(lruCache2, effectId2, new C2301101EvR(json2, arrayList, arrayList2));
                        Disposable disposableRemove2 = this.LJ.remove(effect2.getEffectId());
                        if (disposableRemove2 != null) {
                            disposableRemove2.dispose();
                        }
                        if (function1 != null) {
                            function1.invoke(100);
                        }
                        if (function4 != null) {
                            function4.invoke(effect2, json2, arrayList, arrayList2);
                        }
                    }
                    C743850Szs.LIZJ.LJIIL("fetchNewTextTemplateDependenceInfo", ">>> presId?.isEmpty() == true <<<");
                } else {
                    effect2 = effect2;
                    LJIIIZ().LJJLIIIIJ(arrayList5, mapMapOf, new IFetchEffectListByIdsListener() { // from class: X.1F8Y
                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse) {
                            EffectListResponse effectListResponse2 = effectListResponse;
                            if (effectListResponse2 != null) {
                                TextTemplateEffectHelper textTemplateEffectHelper = this.LIZ;
                                Function2<String, Integer, Unit> function22 = function2;
                                AtomicInteger atomicInteger2 = atomicInteger;
                                Effect effect3 = effect2;
                                ArrayList<String> arrayList6 = arrayList;
                                ArrayList<String> arrayList7 = arrayList2;
                                Function1<Integer, Unit> function12 = function1;
                                Function4<Effect, String, List<String>, List<String>, Unit> function42 = function4;
                                String str3 = str;
                                JsonArray jsonArray2 = jsonArray;
                                textTemplateEffectHelper.LJIIIZ().LJJIIZI(effectListResponse2.getData(), new C0G1R(new ALambdaS0S1900000_50(effectListResponse2, (EffectListResponse) atomicInteger2, (AtomicInteger) textTemplateEffectHelper, (TextTemplateEffectHelper) effect3, (Effect) arrayList6, arrayList7, (ArrayList<String>) function12, (Function1<? super Integer, Unit>) function42, (Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit>) str3, (String) jsonArray2, (JsonArray) 1), function22));
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            if (atomicInteger.decrementAndGet() == 0) {
                                JsonObject jsonObject4 = new JsonObject();
                                jsonObject4.add("depend_resource_list", jsonArray);
                                String json3 = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), (JsonElement) jsonObject4);
                                LruCache<String, C2301101EvR> lruCache3 = this.LIZ.LIZJ;
                                String effectId3 = effect2.getEffectId();
                                Intrinsics.checkNotNull(json3);
                                C1383040lz9.LIZIZ(lruCache3, effectId3, new C2301101EvR(json3, arrayList, arrayList2));
                                Disposable disposableRemove3 = this.LIZ.LJ.remove(effect2.getEffectId());
                                if (disposableRemove3 != null) {
                                    disposableRemove3.dispose();
                                }
                                Function1<Integer, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(100);
                                }
                                Function4<Effect, String, List<String>, List<String>, Unit> function42 = function4;
                                if (function42 != null) {
                                    function42.invoke(effect2, json3, arrayList, arrayList2);
                                }
                                TextTemplateEffectHelper textTemplateEffectHelper = this.LIZ;
                                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LIZLLL;
                                textTemplateEffectHelper.getClass();
                                TextTemplateEffectHelper.LJIIJJI(jCurrentTimeMillis, "text_template_download_res");
                                C743850Szs.LIZJ.LJIIL("fetchNewTextTemplateDependenceInfo", ">>>onFail : 下载完了所有资源<<<");
                            }
                            C743850Szs.LIZJ.LJIIL("fetchNewTextTemplateDependenceInfo", ">>>onFail <<<");
                        }
                    });
                }
            }
        }
    }
}
