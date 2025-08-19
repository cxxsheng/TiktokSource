package com.bytedance.locallife.host.poi.view.nearby;

import X.C021T;
import X.C167H;
import X.C1910330zhc;
import X.C319820CYv;
import X.C422801dv;
import X.C423601e3;
import X.C423701e4;
import X.C830980Wc1;
import X.C967810bBQ;
import X.C976780bPt;
import X.C977030bQI;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.locallife.aweme.groupon.experiment.LifeMallFeedsLynxTemplatePreloadExp;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel;
import com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel$doPerf$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.TriggerAction;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LifeFeedSaasDitoModel extends BaseDitoModel<C977030bQI> {
    public volatile boolean LJIIIZ;
    public final String LJIIJ;
    public volatile boolean LJIIJJI;
    public volatile GuessLikeDitoResponse LJIIL;
    public JSONObject LJIILIIL;

    public final boolean LJIILIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.LIZIZ);
        sb.append("_view_create");
        Object obj = this.LIZ.A.get(StringBuilderCache.release(sb));
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        return Intrinsics.areEqual(obj, Boolean.TRUE);
    }

    public final void LJIIJ() {
        String strLIZJ;
        C977030bQI c977030bQILIZJ = LIZJ();
        if (c977030bQILIZJ != null && (strLIZJ = c977030bQILIZJ.LIZJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ.LIZIZ);
            sb.append("_pre_request");
            String strRelease = StringBuilderCache.release(sb);
            Object obj = this.LIZ.A.get(strRelease);
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool) && !this.LJIIIZ && !LJIILIIL()) {
                this.LIZ.A.put(strRelease, bool);
                if (!C423601e3.LIZ(strLIZJ)) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LifeFeedSaasDitoModel$doPreload$1(this, strLIZJ, null), 2, null);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.model.BaseDitoModel
    public final void LJI() {
        final String scene;
        Integer num;
        int iIntValue;
        super.LJI();
        C977030bQI c977030bQILIZJ = LIZJ();
        Integer num2 = null;
        if (c977030bQILIZJ != null) {
            scene = c977030bQILIZJ.LIZJ();
        } else {
            scene = null;
        }
        if (StringExtKt.isNotNullOrEmpty(scene)) {
            Intrinsics.checkNotNull(scene);
            Intrinsics.checkNotNullParameter(scene, "scene");
            C422801dv c422801dv = C422801dv.LIZ;
            try {
                C422801dv.LIZ.getClass();
                Map<C423701e4, Object> map = C422801dv.LIZJ;
                if (map.containsKey(new C423701e4(scene, "life_mall_dito_perf_delay_init_config"))) {
                    Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_dito_perf_delay_init_config"));
                    if (!(obj instanceof Integer)) {
                        obj = null;
                    }
                    num = (Integer) obj;
                } else {
                    JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_dito_perf_delay_init_config");
                    if (jsonElementLIZ != null) {
                        Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0bQL
                        }.getType());
                        boolean z = objFromJson instanceof Integer;
                        Object obj2 = objFromJson;
                        if (!z) {
                            obj2 = null;
                        }
                        num2 = (Integer) obj2;
                    }
                    map.put(new C423701e4(scene, "life_mall_dito_perf_delay_init_config"), num2);
                    num = num2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.LifeMallDitoPerfManagerDelayInitExp", "del1ti", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                } else {
                    throw new KotlinNothingValueException();
                }
            }
            if (num != null && (iIntValue = num.intValue()) > 0) {
                ThreadUtils.LIZJ(iIntValue, new Runnable() { // from class: X.0bQH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DitoViewModel ditoViewModel = this.a.LIZ;
                        if (ditoViewModel != null && ditoViewModel.a != null && !ditoViewModel.a.isDetached()) {
                            this.a.LJIIL(scene);
                            if (this.a.LJIIJJI) {
                                LifeFeedSaasDitoModel lifeFeedSaasDitoModel = this.a;
                                if (lifeFeedSaasDitoModel.LJIILIIL()) {
                                    return;
                                }
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LifeFeedSaasDitoModel$doPerf$1(lifeFeedSaasDitoModel, null), 2, null);
                            }
                        }
                    }
                });
            } else {
                LJIIL(scene);
            }
        }
        if (this.LIZ.g.LJJLIIIJJI().getValue() != null) {
            LJIIJ();
        } else {
            ThreadUtils.LIZJ(2000L, new Runnable() { // from class: com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel$modelCreate$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C830980Wc1.LIZIZ(0L, new ALambdaS854S0100000_23(this.a, 168));
                }
            });
            C830980Wc1.LIZIZ(0L, new ALambdaS854S0100000_23(this, 169));
        }
    }

    public final void LJIIL(String str) {
        List<C967810bBQ> listLIZJ;
        if (LJIILIIL()) {
            return;
        }
        Context context = this.LIZ.a.getContext();
        if (context != null) {
            GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
            Lifecycle lifecycle = this.LIZ.a.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            if (guessLikePerfManager.LIZ(lifecycle, str) == null) {
                Lifecycle lifecycle2 = this.LIZ.a.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                guessLikePerfManager.LIZJ(context, lifecycle2, str);
            }
            C976780bPt c976780bPt = C976780bPt.LIZ;
            C976780bPt.LIZ(str);
        }
        C319820CYv c319820CYv = (C319820CYv) LifeMallFeedsLynxTemplatePreloadExp.LIZ.getValue();
        if (c319820CYv != null) {
            listLIZJ = c319820CYv.LIZJ();
        } else {
            listLIZJ = null;
        }
        List<String> listLIZ = LifeMallFeedsLynxTemplatePreloadExp.LIZ(listLIZJ, TriggerAction.COLD_START);
        if (listLIZ != null) {
            for (String str2 : listLIZ) {
                if (str2 != null) {
                    PreloadV2.LIZ.getClass();
                    PreloadV2.LJFF(str2, "");
                }
            }
        }
    }

    public final Map<String, Object> LJIIJJI(DitoViewModel viewModel) {
        Map<String, Object> mapLIZIZ;
        String strLIZJ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = viewModel.z.get("dito_trace_session_id");
        if (StringExtKt.isNotNullOrEmpty(str)) {
            if (this.LJIILIIL == null) {
                Intrinsics.checkNotNull(str);
                this.LJIILIIL = C167H.LJ(str);
            }
            Object obj = this.LJIILIIL;
            if (obj == null) {
                obj = "";
            }
            linkedHashMap.put("session_params", obj);
        }
        linkedHashMap.put("session_id", this.LJIIJ);
        C977030bQI c977030bQILIZJ = LIZJ();
        if (c977030bQILIZJ != null && (strLIZ = c977030bQILIZJ.LIZ()) != null) {
            linkedHashMap.put("enter_from", strLIZ);
        }
        C977030bQI c977030bQILIZJ2 = LIZJ();
        if (c977030bQILIZJ2 != null && (strLIZJ = c977030bQILIZJ2.LIZJ()) != null) {
            linkedHashMap.put(Scene.SCENE_SERVICE, strLIZJ);
        }
        C977030bQI c977030bQILIZJ3 = LIZJ();
        if (c977030bQILIZJ3 != null && (mapLIZIZ = c977030bQILIZJ3.LIZIZ()) != null) {
            for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeFeedSaasDitoModel(DitoViewModel viewModel, C1910330zhc treeNode) {
        String strHexDigest;
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.LIZIZ);
        sb.append("_session_id");
        String strRelease = StringBuilderCache.release(sb);
        Object obj = this.LIZ.A.get(strRelease);
        if (obj instanceof String) {
            strHexDigest = (String) obj;
        } else {
            strHexDigest = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strHexDigest)) {
            this.LJIIIZ = true;
            Intrinsics.checkNotNull(strHexDigest);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(UUID.randomUUID());
            sb2.append(System.currentTimeMillis());
            strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(strHexDigest);
            this.LIZ.A.put(strRelease, strHexDigest);
        }
        this.LJIIJ = strHexDigest;
    }
}
