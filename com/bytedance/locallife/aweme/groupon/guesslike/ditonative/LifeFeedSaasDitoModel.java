package com.bytedance.locallife.aweme.groupon.guesslike.ditonative;

import X.C1009520cGh;
import X.C1910320zhb;
import X.C423601e3;
import X.C976780bPt;
import X.C977040bQJ;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LifeFeedSaasDitoModel extends BaseDitoModel<C977040bQJ> {
    public volatile boolean LJIIIIZZ;
    public final String LJIIIZ;

    @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
    public final void LJI() {
        String strLIZJ;
        Context context;
        super.LJI();
        C977040bQJ c977040bQJLIZJ = LIZJ();
        if (c977040bQJLIZJ != null) {
            strLIZJ = c977040bQJLIZJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (C1009520cGh.LIZ(strLIZJ) && (context = this.LIZ.a.getContext()) != null) {
            GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
            Lifecycle lifecycle = this.LIZ.a.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            Intrinsics.checkNotNull(strLIZJ);
            guessLikePerfManager.LIZJ(context, lifecycle, strLIZJ);
            C976780bPt c976780bPt = C976780bPt.LIZ;
            C976780bPt.LIZ(strLIZJ);
        }
        if (this.LIZ.g.LJJLIIIJILLIZJL().getValue() != null) {
            LJIIJ();
        } else {
            ThreadUtils.LIZIZ(new Runnable() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.ditonative.LifeFeedSaasDitoModel$modelCreate$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CoroutinesUtilsKt.LJIIJ(new AnonymousClass1(this.a, null));
                }

                @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.ditonative.LifeFeedSaasDitoModel$modelCreate$2$1", f = "LifeFeedSaas.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.bytedance.locallife.aweme.groupon.guesslike.ditonative.LifeFeedSaasDitoModel$modelCreate$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ LifeFeedSaasDitoModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(LifeFeedSaasDitoModel lifeFeedSaasDitoModel, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = lifeFeedSaasDitoModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.this$0.LJIIJ();
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }, 2000L);
            CoroutinesUtilsKt.LJIIJ(new LifeFeedSaasDitoModel$modelCreate$3(this, null));
        }
    }

    public final void LJIIJ() {
        String strLIZJ;
        C977040bQJ c977040bQJLIZJ = LIZJ();
        if (c977040bQJLIZJ != null && (strLIZJ = c977040bQJLIZJ.LIZJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ.LIZIZ);
            sb.append("_pre_request");
            String strRelease = StringBuilderCache.release(sb);
            Object obj = this.LIZ.z.get(strRelease);
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(obj, bool) && !this.LJIIIIZZ) {
                this.LIZ.z.put(strRelease, bool);
                if (!C423601e3.LIZ(strLIZJ)) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LifeFeedSaasDitoModel$doPreload$1(this, null), 2, null);
            }
        }
    }

    public final Map<String, Object> LJIIJJI() {
        Map<String, Object> mapLIZIZ;
        String strLIZJ;
        String strLIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.LIZ.y.get("dito_trace_session_id");
        if (C1009520cGh.LIZ(str)) {
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            Intrinsics.checkNotNull(str);
            JSONObject jSONObjectLIZJ = iPoiServiceLLJJJJLIIL.LIZJ(str);
            if (jSONObjectLIZJ != null) {
                linkedHashMap.put("session_params", jSONObjectLIZJ);
            }
        }
        linkedHashMap.put("session_id", this.LJIIIZ);
        C977040bQJ c977040bQJLIZJ = LIZJ();
        if (c977040bQJLIZJ != null && (strLIZ = c977040bQJLIZJ.LIZ()) != null) {
            linkedHashMap.put("enter_from", strLIZ);
        }
        C977040bQJ c977040bQJLIZJ2 = LIZJ();
        if (c977040bQJLIZJ2 != null && (strLIZJ = c977040bQJLIZJ2.LIZJ()) != null) {
            linkedHashMap.put(Scene.SCENE_SERVICE, strLIZJ);
        }
        C977040bQJ c977040bQJLIZJ3 = LIZJ();
        if (c977040bQJLIZJ3 != null && (mapLIZIZ = c977040bQJLIZJ3.LIZIZ()) != null) {
            for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeFeedSaasDitoModel(DitoViewModel viewModel, C1910320zhb treeNode) {
        String strHexDigest;
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.LIZIZ);
        sb.append("_session_id");
        String strRelease = StringBuilderCache.release(sb);
        Object obj = this.LIZ.z.get(strRelease);
        if (obj instanceof String) {
            strHexDigest = (String) obj;
        } else {
            strHexDigest = null;
        }
        if (C1009520cGh.LIZ(strHexDigest)) {
            this.LJIIIIZZ = true;
            Intrinsics.checkNotNull(strHexDigest);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(UUID.randomUUID());
            sb2.append(System.currentTimeMillis());
            strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(strHexDigest);
            this.LIZ.z.put(strRelease, strHexDigest);
        }
        this.LJIIIZ = strHexDigest;
    }
}
