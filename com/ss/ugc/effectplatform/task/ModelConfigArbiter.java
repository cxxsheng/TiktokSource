package com.ss.ugc.effectplatform.task;

import X.C2314891Fca;
import X.C2315271FdC;
import X.C2315601Fdj;
import X.C2315741Fdx;
import X.C2315811Fe4;
import X.C2315841Fe7;
import X.C2316101FeX;
import X.C2316561FfH;
import X.C2316701FfV;
import X.C2316971Ffw;
import X.C2317631Fh0;
import X.C2318031Fhe;
import X.InterfaceC2315951FeI;
import bytekn.foundation.concurrent.executor.AsyncExecutor;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.SingleAlgorithmModelResponse;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS185S0101000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class ModelConfigArbiter {
    public static final Companion Companion = new Companion();
    public static final C2316701FfV<String, C2314891Fca> LJII = new C2316701FfV<>(true);
    public static final C2316701FfV<String, ModelInfo> LJIIIIZZ = new C2316701FfV<>(true);
    public static final C2317631Fh0<ModelConfigArbiter> LJIIIZ = new C2317631Fh0<>(null);
    public static boolean LJIIJ;
    public final EffectConfig LIZ;
    public final C2315271FdC LIZIZ;
    public final C2316701FfV<String, Exception> LIZJ = new C2316701FfV<>(true);
    public final C2316701FfV<String, C2315811Fe4> LIZLLL = new C2316701FfV<>(true);
    public final C2316701FfV<String, Integer> LJ = new C2316701FfV<>(true);
    public final C2316701FfV<String, C2315841Fe7> LJFF = new C2316701FfV<>(true);
    public final C2316701FfV<String, Boolean> LJI = new C2316701FfV<>(true);

    public static final class Companion {
        public static ModelConfigArbiter LIZ() {
            ModelConfigArbiter modelConfigArbiter = ModelConfigArbiter.LJIIIZ.LIZ;
            if (modelConfigArbiter != null) {
                Intrinsics.checkNotNull(modelConfigArbiter);
                return modelConfigArbiter;
            }
            throw new RuntimeException("Please initialize AlgorithmRepository first!");
        }

        public final void setSkipRequestAB(boolean z) {
            boolean z2;
            if (!ModelConfigArbiter.LJIIJ && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            ModelConfigArbiter.LJIIJ = z2;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [V, com.ss.ugc.effectplatform.task.ModelConfigArbiter] */
        public static ModelConfigArbiter LIZIZ(EffectConfig effectConfig) {
            Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
            C2317631Fh0<ModelConfigArbiter> c2317631Fh0 = ModelConfigArbiter.LJIIIZ;
            if (c2317631Fh0.LIZ == null) {
                c2317631Fh0.LIZ = new ModelConfigArbiter(effectConfig);
            }
            return LIZ();
        }
    }

    public ModelConfigArbiter(EffectConfig effectConfig) {
        this.LIZ = effectConfig;
        this.LIZIZ = new C2315271FdC(effectConfig.LJJIJIIJI, effectConfig.LJJIJIL, effectConfig.LJJLIIIIJ);
    }

    public static C2314891Fca LIZIZ(ModelConfigArbiter modelConfigArbiter, int i) {
        boolean z;
        modelConfigArbiter.getClass();
        String strStringPlus = Intrinsics.stringPlus("biz_", Integer.valueOf(i));
        C2314891Fca c2314891Fca = LJII.get(strStringPlus);
        if (LJIIJ && Intrinsics.areEqual(modelConfigArbiter.LJI.get(strStringPlus), Boolean.TRUE)) {
            z = false;
        } else {
            z = true;
        }
        if (c2314891Fca == null && z) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZ("JKL", "[ModelListTask][CreateThread]");
            C2316561FfH c2316561FfH = modelConfigArbiter.LIZ.LJJIIZ;
            if (c2316561FfH != null) {
                c2316561FfH.LIZIZ("ModelListTask", new C2315601Fdj(new ALambdaS185S0101000_41(modelConfigArbiter, i, 6)));
            }
        }
        return c2314891Fca;
    }

    public final synchronized ModelInfo LIZJ(final int i, final String str) {
        ModelInfo data = null;
        if (str == null) {
            return null;
        }
        C2316701FfV<String, ModelInfo> c2316701FfV = LJIIIIZZ;
        ModelInfo modelInfo = c2316701FfV.get(str);
        if (modelInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) str);
            sb.append('_');
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            Map map = this.LJFF;
            Object obj = map.get(strRelease);
            if (obj == null) {
                final EffectConfig effectConfig = this.LIZ;
                obj = new BaseTask(effectConfig, str, i) { // from class: X.1Fe7
                    public final EffectConfig LJIIIZ;
                    public final String LJIIJ;
                    public final int LJIIJJI;
                    public final String LJIIL;

                    @Override // com.ss.ugc.effectplatform.task.BaseTask
                    public final void LJFF() {
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseTask
                    public final void LIZLLL() {
                        LJIIJ();
                    }

                    public final SingleAlgorithmModelResponse LJIIJ() {
                        Integer numValueOf;
                        String str2;
                        SingleAlgorithmModelResponse singleAlgorithmModelResponse;
                        Pair[] pairArr = new Pair[5];
                        String str3 = this.LJIIIZ.LIZJ;
                        String str4 = "";
                        if (str3 == null) {
                            str3 = "";
                        }
                        pairArr[0] = TuplesKt.to("sdk_version", str3);
                        String str5 = this.LJIIIZ.LJII;
                        if (str5 != null) {
                            str4 = str5;
                        }
                        pairArr[1] = TuplesKt.to("device_type", str4);
                        pairArr[2] = TuplesKt.to("device_platform", "android");
                        EffectConfig.ModelFileEnv modelFileEnv = this.LJIIIZ.LJJIJL;
                        if (modelFileEnv == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(modelFileEnv.ordinal());
                        }
                        pairArr[3] = TuplesKt.to("status", String.valueOf(numValueOf));
                        pairArr[4] = TuplesKt.to("name", this.LJIIJ);
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        int i2 = this.LJIIJJI;
                        if (i2 > 0) {
                            mapMutableMapOf.put("busi_id", String.valueOf(i2));
                        }
                        if (this.LJIIIZ.LJJJJZ) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        mapMutableMapOf.put("model_mapping", str2);
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIIIZ;
                        effectRequestUtil.getClass();
                        mapMutableMapOf.putAll(EffectRequestUtil.LIZ(effectConfig2, false, true));
                        String str6 = this.LJIIL;
                        if (str6 != null && (!StringsKt__StringsKt.isBlank(str6))) {
                            mapMutableMapOf.put("big_version", str6);
                        }
                        NetRequest netRequest = new NetRequest(C423000GbX.LIZ(mapMutableMapOf, Intrinsics.stringPlus(this.LJIIIZ.LJJIIZI, "/model/api/model")), null, HTTPMethod.GET, null, null, null, null, 250);
                        INetworkClient iNetworkClient = this.LJIIIZ.LJIL.LIZ;
                        if (iNetworkClient == null) {
                            LJIIIZ(new ExceptionResult(10011));
                            return null;
                        }
                        try {
                            String strLIZ = C2315881FeB.LIZ(iNetworkClient.fetchFromNetwork(netRequest).LIZIZ);
                            if (strLIZ.length() == 0) {
                                LJIIIZ(new ExceptionResult(BuildConfig.VERSION_CODE));
                                return null;
                            }
                            IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
                            if (iJsonConverter != null && (singleAlgorithmModelResponse = (SingleAlgorithmModelResponse) iJsonConverter.LIZ.convertJsonToObj(strLIZ, SingleAlgorithmModelResponse.class)) != null) {
                                return singleAlgorithmModelResponse;
                            }
                            LJIIIZ(new ExceptionResult(10008));
                            return null;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelInfoByNameTask", "runDirectly", "java/lang/Exception", ProfileManager.VERSION);
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZIZ("FetchModelInfoByNameTask", "fetch single model info failed!", e);
                            LJIIIZ(new ExceptionResult(e));
                            return null;
                        }
                    }

                    public final void LJIIIZ(ExceptionResult exceptionResult) {
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("fetch single model info failed!, ", exceptionResult.LIZIZ);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("FetchModelInfoByNameTask", strStringPlus, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, effectConfig.LJJJ);
                        Intrinsics.checkNotNullParameter(effectConfig, "config");
                        Intrinsics.checkNotNullParameter(str, "modelName");
                        this.LJIIIZ = effectConfig;
                        this.LJIIJ = str;
                        this.LJIIJJI = i;
                        this.LJIIL = null;
                    }
                };
                map.put(strRelease, obj);
            }
            SingleAlgorithmModelResponse singleAlgorithmModelResponseLJIIJ = ((C2315841Fe7) obj).LJIIJ();
            if (singleAlgorithmModelResponseLJIIJ != null && (data = singleAlgorithmModelResponseLJIIJ.getData()) != null) {
                c2316701FfV.put(str, data);
            }
            this.LJFF.remove(strRelease);
            modelInfo = data;
        }
        return modelInfo;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.1Fcu] */
    public final synchronized C2314891Fca LIZ(int i, boolean z) {
        final String strStringPlus;
        C2316701FfV<String, C2314891Fca> c2316701FfV;
        strStringPlus = Intrinsics.stringPlus("biz_", Integer.valueOf(i));
        c2316701FfV = LJII;
        if (c2316701FfV.get(strStringPlus) == null) {
            this.LJI.put(strStringPlus, Boolean.TRUE);
            C2316701FfV<String, Integer> c2316701FfV2 = this.LJ;
            Integer num = c2316701FfV2.get(strStringPlus);
            if (num == null) {
                num = 0;
                c2316701FfV2.put(strStringPlus, num);
            }
            int iIntValue = num.intValue();
            if (z || iIntValue < this.LIZ.LJIJI) {
                C2316701FfV<String, C2315811Fe4> c2316701FfV3 = this.LIZLLL;
                C2315811Fe4 c2315811Fe4 = c2316701FfV3.get(strStringPlus);
                if (c2315811Fe4 == null) {
                    c2315811Fe4 = new C2315811Fe4(this.LIZ, this.LIZIZ, i, new InterfaceC2315951FeI() { // from class: X.1Fcu
                        @Override // X.InterfaceC2315951FeI
                        public final void onFail(Exception exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            this.LIZJ.put(strStringPlus, exception);
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZIZ("FetchModelListTask", "fetch model list error happens!", exception);
                            this.LIZLLL.remove(strStringPlus);
                            this.LJI.put(strStringPlus, Boolean.FALSE);
                        }

                        @Override // X.InterfaceC2315951FeI
                        public final void LIZ(C2315631Fdm result) {
                            ModelInfo modelInfo;
                            String name;
                            Intrinsics.checkNotNullParameter(result, "result");
                            ModelConfigArbiter.Companion.getClass();
                            C2316701FfV<String, C2314891Fca> c2316701FfV4 = ModelConfigArbiter.LJII;
                            String str = strStringPlus;
                            C2314891Fca c2314891Fca = result.LIZIZ;
                            if (c2314891Fca == null) {
                                HashMap map = new HashMap();
                                Iterator it = ((ArrayList) result.LIZ.LIZIZ()).iterator();
                                while (it.hasNext() && (name = (modelInfo = (ModelInfo) it.next()).getName()) != null) {
                                    if (map.containsKey(name)) {
                                        if (!Intrinsics.areEqual(map.get(name), modelInfo.getVersion())) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("model ");
                                            sb.append(name);
                                            sb.append(" has different versions in ServerTable,Please modify the file to the correct format ");
                                            throw new RuntimeException(StringBuilderCache.release(sb));
                                        }
                                    } else {
                                        map.put(name, modelInfo.getVersion());
                                    }
                                }
                                c2314891Fca = new C2314891Fca();
                                C2315331FdI<String, C2315541Fdd> c2315331FdI = new C2315331FdI<>();
                                for (String str2 : result.LIZ.LIZ.keySet()) {
                                    Collection arrayList = (C212597181o) result.LIZ.LIZ.get(str2);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        c2315331FdI.LIZ(str2, new C2315541Fdd((ModelInfo) it2.next()));
                                    }
                                }
                                c2314891Fca.LIZ = c2315331FdI;
                                c2314891Fca.LIZIZ.clear();
                                Iterator it3 = ((ArrayList) c2315331FdI.LIZIZ()).iterator();
                                while (it3.hasNext()) {
                                    C2315541Fdd c2315541Fdd = (C2315541Fdd) it3.next();
                                    c2314891Fca.LIZIZ.put(c2315541Fdd.LIZ.getName(), c2315541Fdd.LIZ);
                                }
                                result.LIZIZ = c2314891Fca;
                            }
                            c2316701FfV4.put(str, c2314891Fca);
                            this.LIZLLL.remove(strStringPlus);
                        }
                    });
                    c2316701FfV3.put(strStringPlus, c2315811Fe4);
                }
                C2315811Fe4 c2315811Fe42 = c2315811Fe4;
                this.LJ.put(strStringPlus, Integer.valueOf(iIntValue + 1));
                C2315741Fdx c2315741Fdx = C2316101FeX.LIZ;
                c2315741Fdx.LIZ();
                try {
                    if (!c2315811Fe42.LJIILIIL.getValue()) {
                        c2315811Fe42.run();
                        c2315811Fe42.LJIILIIL.setValue(true);
                    }
                    c2315741Fdx.LIZIZ();
                    final C2314891Fca c2314891Fca = c2316701FfV.get(strStringPlus);
                    if (c2314891Fca != null) {
                        new AsyncExecutor().execute(new Runnable() { // from class: X.1Fcc
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:143:0x038d A[Catch: all -> 0x03c4, TryCatch #1 {all -> 0x03c4, blocks: (B:127:0x0331, B:128:0x0339, B:130:0x033f, B:132:0x0353, B:134:0x035b, B:136:0x036b, B:137:0x036f, B:139:0x0375, B:141:0x0389, B:144:0x0399, B:143:0x038d, B:146:0x03ac), top: B:159:0x0331 }] */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 977
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2314911Fcc.run():void");
                            }
                        });
                    }
                } catch (Throwable th) {
                    c2315741Fdx.LIZIZ();
                    throw th;
                }
            }
            if (c2316701FfV.get(strStringPlus) == null) {
                Exception exc = this.LIZJ.get(strStringPlus);
                if (exc == null) {
                    this.LJI.put(strStringPlus, Boolean.FALSE);
                    throw new RuntimeException("error happens when requireDecidedConfig");
                }
                throw exc;
            }
            this.LJI.put(strStringPlus, Boolean.FALSE);
        }
        return c2316701FfV.get(strStringPlus);
    }

    public final ModelInfo LIZLLL(final int i, final String str, boolean z) {
        C2316561FfH c2316561FfH;
        if (str == null) {
            return null;
        }
        ModelInfo modelInfo = LJIIIIZZ.get(str);
        if (modelInfo == null && z && (c2316561FfH = this.LIZ.LJJIIZ) != null) {
            final String strLIZ = C2316971Ffw.LIZ();
            c2316561FfH.LIZ(new BaseTask(strLIZ) { // from class: X.1Fdy
                @Override // com.ss.ugc.effectplatform.task.BaseTask
                public final void LJFF() {
                }

                @Override // com.ss.ugc.effectplatform.task.BaseTask
                public final void LIZLLL() {
                    this.LJIIIZ.LIZJ(i, str);
                }
            });
        }
        return modelInfo;
    }
}
