package com.bytedance.gamecp.cloudgame_impl.helper.performance;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.AnonymousClass1260;
import X.AnonymousClass1263;
import X.C1921690zzw;
import X.C197408125j;
import X.C197415125q;
import X.C197424125z;
import X.C19758012Bz;
import X.C19759212Cl;
import X.C912820Zkj;
import X.InterfaceC197421125w;
import X.InterfaceC197469127s;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.ResolutionInfoContext;
import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugComponent;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class FeatureHelper extends AbstractC197420125v {
    public static final IFeatureService h;
    public static final Set<String> i;
    public static boolean j;
    public static final JSONObject k;
    public final ConcurrentHashMap<String, Integer> c;
    public volatile boolean d;
    public volatile boolean e;
    public int f;
    public long g;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        LJIIJ();
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        LJIIJ();
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIIZZ() {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, 253));
    }

    static {
        C912820Zkj c912820ZkjLIZIZ;
        new C197424125z();
        InterfaceC197469127s interfaceC197469127sLLIILII = HostProxy.getHostService().getCloudGameService().LLIILII();
        if (interfaceC197469127sLLIILII != null) {
            c912820ZkjLIZIZ = interfaceC197469127sLLIILII.LIZIZ();
        } else {
            c912820ZkjLIZIZ = null;
        }
        h = c912820ZkjLIZIZ;
        i = Collections.synchronizedSet(new LinkedHashSet());
        k = new JSONObject();
    }

    public final void LJIIJ() {
        Set<String> featureNames = i;
        Intrinsics.checkNotNullExpressionValue(featureNames, "featureNames");
        for (String str : featureNames) {
            IFeatureService iFeatureService = h;
            if (iFeatureService != null) {
                Intrinsics.checkNotNull(str);
                iFeatureService.removeFeature(str);
            }
        }
        i.clear();
        this.g = 0L;
        this.f = 0;
        this.d = false;
        this.e = false;
        j = false;
        this.c.clear();
    }

    public final int LJIIJJI() {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C19759212Cl c19759212ClLIZLLL;
        C19758012Bz c19758012BzLJJJJLI;
        C197408125j c197408125j;
        XplayDebugComponent xplayDebugComponent;
        Integer num;
        int i2 = this.f;
        if (i2 > 0) {
            return i2;
        }
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (c197408125j = (C197408125j) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(C197408125j.class))) != null && (xplayDebugComponent = c197408125j.b) != null && (num = xplayDebugComponent.LIZLLL) != null) {
            return num.intValue();
        }
        Integer numValueOf = Integer.valueOf(AnonymousClass1260.LIZIZ.optInt("expect_fps", 0));
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w2.LJFF()) != null && (c19759212ClLIZLLL = iXPlayApiForLiveLJFF.LIZLLL()) != null) {
            return c19759212ClLIZLLL.LIZ();
        }
        return 30;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new ConcurrentHashMap<>();
    }

    @DebugMetadata(c = "com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper$onPerformanceEvent$1", f = "FeatureHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper$onPerformanceEvent$1, reason: invalid class name */
    /* loaded from: classes16.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Map<String, Object> $params;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Map<String, ? extends Object> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeatureHelper.this.new AnonymousClass1(this.$params, continuation);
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
                FeatureHelper featureHelper = FeatureHelper.this;
                Map<String, Object> map = this.$params;
                featureHelper.getClass();
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    IFeatureService iFeatureService = FeatureHelper.h;
                    if (zHasNext) {
                        Map.Entry<String, Object> next = it.next();
                        String strLIZIZ = C197424125z.LIZIZ(next.getKey());
                        IFeatureService iFeatureService2 = FeatureHelper.h;
                        if (iFeatureService2 != null) {
                            iFeatureService2.qi(strLIZIZ, next.getValue(), IFeatureService.FeatureType.MONITOR);
                        }
                    } else {
                        C197424125z.LJFF("xplay_game_id", featureHelper.a.LJJII, IFeatureService.FeatureType.DYNAMIC_MONITOR);
                        return Unit.INSTANCE;
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // X.AbstractC197420125v
    public void onPerformanceEvent(C197415125q c197415125q) {
        InterfaceC197421125w interfaceC197421125w;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        ResolutionInfoContext resolutionInfoContext;
        Map mapEmptyMap;
        InterfaceC197421125w interfaceC197421125w2;
        if (C1921690zzw.LIZ.getValue().booleanValue() && (interfaceC197421125w = this.a.LIZ) != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null && (resolutionInfoContext = iXPlayApiForLiveLJFF.getResolutionInfoContext()) != null && resolutionInfoContext.getVirtualType() == 1) {
            if (c197415125q != null && c197415125q.LJIJJ() != null && c197415125q.LJIILL() != null && c197415125q.LJFF() != null && c197415125q.LJI() != null && c197415125q.LJIILL().intValue() >= 100 && c197415125q.LJIJJ().intValue() >= 100 && c197415125q.LJI().intValue() >= 1000 && (interfaceC197421125w2 = this.a.LIZ) != null && interfaceC197421125w2.isShowing()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("loss_rate", c197415125q.LJIIZILJ());
                linkedHashMap.put("rtt", c197415125q.LJIJI());
                linkedHashMap.put("sei", Long.valueOf(this.g));
                linkedHashMap.put("stutter", Float.valueOf(c197415125q.LJFF().intValue() / c197415125q.LJI().intValue()));
                linkedHashMap.put("audio_bitrate", c197415125q.LIZ());
                linkedHashMap.put("audio_lost_rate", c197415125q.LIZJ());
                linkedHashMap.put("audio_rtt", c197415125q.LIZLLL());
                linkedHashMap.put("video_bitrate", c197415125q.LJIILIIL());
                linkedHashMap.put("block_count", c197415125q.LJ());
                linkedHashMap.put("block_duration", c197415125q.LJFF());
                linkedHashMap.put("block_statistic_duration", c197415125q.LJI());
                linkedHashMap.put("video_decode_frame_rate", c197415125q.LJIILJJIL());
                linkedHashMap.put("video_render_frame_rate", c197415125q.LJIJ());
                linkedHashMap.put("net_quality", c197415125q.LJIIIIZZ());
                linkedHashMap.put("codec_type", c197415125q.LJII());
                linkedHashMap.put("video_jitter", c197415125q.LJIILLIIL());
                linkedHashMap.put("audio_jitter", c197415125q.LIZIZ());
                linkedHashMap.put("video_width", c197415125q.LJIJJ());
                linkedHashMap.put("video_height", c197415125q.LJIILL());
                linkedHashMap.put("received_video_bitrate", c197415125q.LJIIJ());
                linkedHashMap.put("received_audio_bitrate", c197415125q.LJIIIZ());
                linkedHashMap.put("rx_cellular_k_bitrate", c197415125q.LJIIJJI());
                linkedHashMap.put("tx_cellular_k_bitrate", c197415125q.LJIIL());
                mapEmptyMap = linkedHashMap;
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            AnonymousClass1263.LIZIZ(this.a, new AnonymousClass1(mapEmptyMap, null));
        }
    }

    public final void LJIIL(String key, String str, IFeatureService.FeatureType type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        if ((type == IFeatureService.FeatureType.DYNAMIC_MONITOR || type == IFeatureService.FeatureType.MONITOR) && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            AnonymousClass1263.LIZIZ(this.a, new FeatureHelper$injectParam2FC$1(key, str, type, null));
        } else {
            C197424125z.LJFF(key, str, type);
        }
    }
}
