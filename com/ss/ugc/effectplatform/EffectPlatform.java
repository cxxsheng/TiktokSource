package com.ss.ugc.effectplatform;

import X.C0G3E;
import X.C1020003s3;
import X.C1394630mHq;
import X.C1394680mHv;
import X.C2314371Fbk;
import X.C2314401Fbn;
import X.C2314671FcE;
import X.C2314941Fcf;
import X.C2315251FdA;
import X.C2315291FdE;
import X.C2315321FdH;
import X.C2315471FdW;
import X.C2315601Fdj;
import X.C2315661Fdp;
import X.C2315771Fe0;
import X.C2315941FeH;
import X.C2315971FeK;
import X.C2316291Feq;
import X.C2316561FfH;
import X.C2316661FfR;
import X.C2316701FfV;
import X.C2316711FfW;
import X.C2316971Ffw;
import X.C2317341FgX;
import X.C2317631Fh0;
import X.C2318031Fhe;
import X.InterfaceC1379040lsh;
import X.InterfaceC1394640mHr;
import X.InterfaceC2314641FcB;
import X.InterfaceC2315181Fd3;
import X.InterfaceC2315761Fdz;
import X.InterfaceC2316841Ffj;
import X.InterfaceC965670b7y;
import bytekn.foundation.concurrent.CurrentThreadKt;
import bytekn.foundation.io.file.FileManager;
import bytekn.foundation.io.file.IOException;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.DownloadEffectExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.cache.KNCKCacheManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectResponse;
import com.ss.ugc.effectplatform.model.net.ConvertOidToUrlResponse;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import com.ss.ugc.effectplatform.model.net.PanelInfoCheckedResponse;
import com.ss.ugc.effectplatform.model.net.PanelInfoPagingCheckedResponse;
import com.ss.ugc.effectplatform.model.net.ResourceUrl;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import com.ss.ugc.effectplatform.repository.EffectRepository;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.DownloadInfoProviderEffectTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoPagingCheckedCacheTask;
import com.ss.ugc.effectplatform.util.EffectPlatformAES;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class EffectPlatform {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final EffectConfig LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final C2316701FfV<String, Pair<Long, Boolean>> LJII;

    public final C2316661FfR LJIIL() {
        return (C2316661FfR) this.LIZJ.getValue();
    }

    public final EffectRepository LJIILIIL() {
        return (EffectRepository) this.LIZIZ.getValue();
    }

    public final boolean LJIILL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return LJIILLIIL(effect, false, false);
    }

    public final void LJJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!C2314671FcE.LIZLLL) {
            return;
        }
        this.LIZ.LJJIIZ.LIZIZ("EnterScene", new C2315601Fdj(new ALambdaS224S1100000_50(scene, this, 13)));
    }

    public final boolean LJIIZILJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        EpABConfig.INSTANCE.getClass();
        if (!EpABConfig.LIZJ) {
            return LJIILL(effect);
        }
        boolean zLIZ = false;
        if (LJIJ(effect, false)) {
            return true;
        }
        System.currentTimeMillis();
        if (LJIILJJIL(effect, true, EpABConfig.LJI)) {
            System.currentTimeMillis();
            zLIZ = ((AlgorithmRepository) this.LJ.getValue()).LIZ(effect);
            if (zLIZ) {
                this.LJII.put(effect.getEffect_id(), new Pair<>(Long.valueOf(System.currentTimeMillis()), Boolean.FALSE));
            }
        }
        return zLIZ;
    }

    public final void LJIJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZ.LJJJLIIL) {
            if (!CurrentThreadKt.LIZ()) {
                LJIJJ(effect);
            } else {
                C2316561FfH c2316561FfH = this.LIZ.LJJIIZ;
                if (c2316561FfH != null) {
                    final String strLIZ = C2316971Ffw.LIZ();
                    final ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(this, effect, 82);
                    c2316561FfH.LIZ(new BaseTask(strLIZ, aLambdaS575S0200000_50) { // from class: X.1Fc9
                        public final Function0<Unit> LJIIIZ;

                        @Override // com.ss.ugc.effectplatform.task.BaseTask
                        public final void LJFF() {
                        }

                        @Override // com.ss.ugc.effectplatform.task.BaseTask
                        public final void LIZLLL() {
                            this.LJIIIZ.invoke();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(strLIZ, null);
                            Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                            Intrinsics.checkNotNullParameter(aLambdaS575S0200000_50, "task");
                            this.LJIIIZ = aLambdaS575S0200000_50;
                        }
                    });
                }
            }
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus("markEffectUsedAsync, time cost: ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL-markEffectUsed", strStringPlus);
            return;
        }
        LJIJJ(effect);
        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
        String strStringPlus2 = Intrinsics.stringPlus("markEffectUsedSync, time cost: ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        c2318031Fhe2.getClass();
        C2318031Fhe.LIZ("JKL-markEffectUsed", strStringPlus2);
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [V] */
    public EffectPlatform(EffectConfig effectConfig) {
        Object obj;
        InterfaceC2315181Fd3 interfaceC2315181Fd3LIZ;
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZ = effectConfig;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 456));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 455));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 458));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 454));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 457));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(715));
        if (effectConfig.LJJIIZI != null) {
            if (effectConfig.LJIJJLI != null) {
                if (!C1020003s3.LIZIZ(effectConfig.LJIIIZ)) {
                    FileManager fileManager = FileManager.LIZ;
                    String str = effectConfig.LJIIIZ;
                    fileManager.getClass();
                    if (!FileManager.LIZLLL(str)) {
                        FileManager.LJIIIIZZ(effectConfig.LJIIIZ);
                        if (!FileManager.LIZLLL(effectConfig.LJIIIZ)) {
                            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                            String strStringPlus = Intrinsics.stringPlus("Cache directory error", effectConfig.LJIIIZ);
                            c2318031Fhe.getClass();
                            C2318031Fhe.LIZIZ("EffectPlatform", strStringPlus, null);
                        }
                    }
                    if (!FileManager.LIZLLL(effectConfig.LJJIJLIJ)) {
                        FileManager.LJIIIIZZ(effectConfig.LJJIJLIJ);
                    }
                    String dirPath = effectConfig.LJIIIZ;
                    if (!FileManager.LIZLLL(dirPath)) {
                        FileManager.LJIIIIZZ(effectConfig.LJIIIZ);
                        if (!FileManager.LIZLLL(effectConfig.LJIIIZ)) {
                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                            String strStringPlus2 = Intrinsics.stringPlus("Cache directory error", effectConfig.LJIIIZ);
                            c2318031Fhe2.getClass();
                            C2318031Fhe.LIZIZ("EffectPlatform", strStringPlus2, null);
                        }
                    }
                    C2317631Fh0<InterfaceC2315181Fd3> c2317631Fh0 = effectConfig.LJJIII;
                    if (c2317631Fh0.LIZ == null) {
                        if (C2315471FdW.LIZ(dirPath) == null) {
                            C2314941Fcf c2314941Fcf = new C2314941Fcf(effectConfig);
                            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
                            C2315471FdW.LIZ.put(dirPath, c2314941Fcf);
                        }
                        List<String> list = effectConfig.LJJIJ;
                        if (list != null && (interfaceC2315181Fd3LIZ = C2315471FdW.LIZ(dirPath)) != null) {
                            interfaceC2315181Fd3LIZ.LJ(list);
                        }
                        C2317341FgX.LIZIZ(effectConfig.LJJIII, C2315471FdW.LIZ(dirPath));
                    } else {
                        InterfaceC2315181Fd3 interfaceC2315181Fd3 = c2317631Fh0.LIZ;
                        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
                        C2315471FdW.LIZ.put(dirPath, interfaceC2315181Fd3);
                    }
                    if (effectConfig.LJJJJJ && (obj = effectConfig.LJJIJIIJI) != null) {
                        C2315971FeK.LIZ(obj);
                    }
                    EffectPlatformAES.LIZIZ.LIZ = effectConfig.LJJ.LIZ;
                    C1394630mHq.LIZ = new InterfaceC1394640mHr() { // from class: X.1FdO
                        @Override // X.InterfaceC1394640mHr
                        public final String LIZ(String str2) {
                            return EffectPlatformAES.LIZ(str2, (byte[]) EffectPlatformAES.LIZJ.getValue());
                        }

                        @Override // X.InterfaceC1394640mHr
                        public final String decrypt(String str2, String cryptKey) {
                            Intrinsics.checkNotNullParameter(cryptKey, "cryptKey");
                            String str3 = EffectPlatformAES.LIZ;
                            if (StringsKt__StringsKt.isBlank(cryptKey)) {
                                return EffectPlatformAES.LIZ(str2, (byte[]) EffectPlatformAES.LIZJ.getValue());
                            }
                            String strSubstring = C1104620ek5.LIZ(C2315561Fdf.LIZ(C2315411FdQ.LIZ(Intrinsics.stringPlus(cryptKey, ":android")))).substring(8, 24);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            return EffectPlatformAES.LIZ(str2, C2315411FdQ.LIZ(strSubstring));
                        }
                    };
                    C2315661Fdp.LJI = effectConfig;
                    C2315661Fdp.LJII = effectConfig.LJIIIZ;
                    EpABConfig.INSTANCE.getClass();
                    if (EpABConfig.LJIILIIL) {
                        C2318031Fhe.LIZ.getClass();
                        C2318031Fhe.LIZJ("JKL", "[UnzipNative][注入SoLoader][EffectPlatform]");
                        FileManager.LIZIZ = AFLambdaS348S0000000_50.get$arr$(716);
                    }
                    this.LJII = new C2316701FfV<>(true);
                    return;
                }
                throw new IllegalArgumentException("EffectConfiguration Error! Cache directory error");
            }
            throw new IllegalArgumentException("EffectConfiguration Error! Not set json convert");
        }
        throw new IllegalArgumentException("EffectConfiguration Error! Not set host !!!");
    }

    public final void LJIJJ(Effect effect) {
        KNCKCacheManager kNCKCacheManagerLIZ;
        InterfaceC2315181Fd3 interfaceC2315181Fd3;
        EffectRepository effectRepositoryLJIILIIL = LJIILIIL();
        effectRepositoryLJIILIIL.getClass();
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (effectRepositoryLJIILIIL.LIZ.LJJIII.LIZ != null && !StringsKt__StringsKt.isBlank(effect.getUnzipPath())) {
            FileManager fileManager = FileManager.LIZ;
            String unzipPath = effect.getUnzipPath();
            fileManager.getClass();
            String strLJ = FileManager.LJ(unzipPath);
            if (strLJ != null && (interfaceC2315181Fd3 = effectRepositoryLJIILIIL.LIZ.LJJIII.LIZ) != null) {
                Regex regex = C2315251FdA.LJIJJLI;
                interfaceC2315181Fd3.LJFF(C2315291FdE.LIZJ(strLJ));
            }
            EffectConfig effectConfig = effectRepositoryLJIILIIL.LIZ;
            if (effectConfig.LJJJLZIJ && effectConfig.LJJL && (kNCKCacheManagerLIZ = C2314371Fbk.LIZ(effectConfig.LJJIJIIJI)) != null) {
                C2314401Fbn c2314401Fbn = new C2314401Fbn(effect);
                CKCacheManager cKCacheManagerLIZIZ = kNCKCacheManagerLIZ.LIZIZ();
                if (cKCacheManagerLIZIZ != null) {
                    cKCacheManagerLIZIZ.markUsed(KNCKCacheManager.LJ(c2314401Fbn));
                }
            }
        }
        AlgorithmRepository algorithmRepository = (AlgorithmRepository) this.LJ.getValue();
        algorithmRepository.getClass();
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effect: ");
        sb.append(effect.getEffect_id());
        sb.append(", name: ");
        sb.append(effect.getName());
        sb.append(" markModelUsed");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("AlgorithmRepository", strRelease);
        if (C1394680mHv.LIZIZ(effect)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("decrypt error effect: ");
            sb2.append(effect.getEffect_id());
            sb2.append(", name: ");
            sb2.append(effect.getName());
            sb2.append(", requirements_sec: ");
            sb2.append(effect.getRequirements_sec());
            C2318031Fhe.LIZIZ("AlgorithmRepository", StringBuilderCache.release(sb2), null);
        } else {
            EffectConfig effectConfig2 = algorithmRepository.LIZ;
            String[] strArrLIZ = C1394680mHv.LIZ(effect, effectConfig2.LJIJJLI, effectConfig2.LJJIJIIJI);
            if (strArrLIZ != null && strArrLIZ.length != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[模型][标记][EffectId: ");
                sb3.append(effect.getEffect_id());
                sb3.append("][Name: ");
                sb3.append(effect.getName());
                sb3.append("][依赖: ");
                sb3.append(ArraysKt___ArraysKt.toList(strArrLIZ));
                sb3.append(']');
                C2318031Fhe.LIZ("JKL", StringBuilderCache.release(sb3));
                algorithmRepository.LIZLLL.LJI();
                Iterator it = ArrayIteratorKt.iterator(strArrLIZ);
                while (it.hasNext()) {
                    String str = (String) it.next();
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    String strStringPlus = Intrinsics.stringPlus("markModelUsed: resourceName: ", str);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZ("AlgorithmRepository", strStringPlus);
                    algorithmRepository.LJ().markModelUsed(str);
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("effect: ");
                sb4.append(effect.getEffect_id());
                sb4.append(", name: ");
                sb4.append(effect.getName());
                sb4.append(" returned empty resourceNameArrayOfEffect");
                C2318031Fhe.LIZ("AlgorithmRepository", StringBuilderCache.release(sb4));
            }
        }
        C2315661Fdp c2315661Fdp = C2315661Fdp.LIZ;
        EpABConfig.INSTANCE.getClass();
        if (EpABConfig.LJIIL) {
            EffectConfig effectConfig3 = C2315661Fdp.LJI;
            if (effectConfig3 == null) {
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZIZ("JKL", "[RemoteAsset][Fetch][EffectConfig not set]", null);
                return;
            }
            Intrinsics.checkNotNull(effectConfig3);
            List<RemoteAssetModel> remote_asset_list = effect.getRemote_asset_list();
            if (remote_asset_list == null) {
                return;
            }
            for (RemoteAssetModel remoteAssetModel : remote_asset_list) {
                KNCKCacheManager kNCKCacheManagerLIZ2 = C2314371Fbk.LIZ(effectConfig3.LJJIJIIJI);
                if (kNCKCacheManagerLIZ2 != null) {
                    C2314401Fbn c2314401Fbn2 = new C2314401Fbn();
                    c2314401Fbn2.LIZIZ = 6;
                    String id = remoteAssetModel.getId();
                    Intrinsics.checkNotNullParameter(id, "<set-?>");
                    c2314401Fbn2.LIZ = id;
                    KNCKCacheManager.LIZJ(kNCKCacheManagerLIZ2, c2314401Fbn2);
                }
            }
        }
    }

    public final void LJII(Effect effect, InterfaceC2315761Fdz interfaceC2315761Fdz) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C2315771Fe0 c2315771Fe0 = new C2315771Fe0();
        c2315771Fe0.LIZ = false;
        c2315771Fe0.LIZIZ = false;
        c2315771Fe0.LIZJ = false;
        LJIILIIL().LIZJ(effect, c2315771Fe0, interfaceC2315761Fdz);
    }

    public final void LIZLLL(final InterfaceC1379040lsh interfaceC1379040lsh, final InfoStickerEffect sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        EffectRepository effectRepositoryLJIILIIL = LJIILIIL();
        effectRepositoryLJIILIIL.getClass();
        Integer source = sticker.getSource();
        if (source != null) {
            if (source.intValue() == 1) {
                Effect loki_effect = sticker.getLoki_effect();
                C2315771Fe0 c2315771Fe0 = new C2315771Fe0();
                c2315771Fe0.LIZ = false;
                effectRepositoryLJIILIIL.LIZJ(loki_effect, c2315771Fe0, new InterfaceC2315761Fdz() { // from class: X.1Fda
                    @Override // X.InterfaceC2315761Fdz
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        InterfaceC1379040lsh interfaceC1379040lsh2 = interfaceC1379040lsh;
                        if (interfaceC1379040lsh2 != null) {
                            interfaceC1379040lsh2.onSuccess(sticker);
                        }
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(Effect effect, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        InterfaceC1379040lsh interfaceC1379040lsh2 = interfaceC1379040lsh;
                        if (interfaceC1379040lsh2 != null) {
                            interfaceC1379040lsh2.onFail(sticker, exception);
                        }
                    }

                    @Override // X.InterfaceC2315761Fdz
                    public final void onProgress(Effect effect, int i, long j) {
                        InterfaceC1379040lsh interfaceC1379040lsh2 = interfaceC1379040lsh;
                        if (interfaceC1379040lsh2 != null) {
                            interfaceC1379040lsh2.onProgress(i);
                        }
                    }
                });
                return;
            }
            if (source.intValue() == 2) {
                ProviderEffect sticker2 = sticker.getSticker();
                C0G3E c0g3e = new C0G3E() { // from class: X.1Fdb
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(ProviderEffect response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        InterfaceC1379040lsh interfaceC1379040lsh2 = interfaceC1379040lsh;
                        if (interfaceC1379040lsh2 != null) {
                            interfaceC1379040lsh2.onSuccess(sticker);
                        }
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(ProviderEffect providerEffect, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        InterfaceC1379040lsh interfaceC1379040lsh2 = interfaceC1379040lsh;
                        if (interfaceC1379040lsh2 != null) {
                            interfaceC1379040lsh2.onFail(sticker, exception);
                        }
                    }

                    @Override // X.C0G3E
                    public final void onProgress(ProviderEffect providerEffect, int i, long j) {
                        InterfaceC1379040lsh interfaceC1379040lsh2 = interfaceC1379040lsh;
                        if (interfaceC1379040lsh2 != null) {
                            interfaceC1379040lsh2.onProgress(i);
                        }
                    }
                };
                String strLIZ = C2316971Ffw.LIZ();
                effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, c0g3e);
                DownloadInfoProviderEffectTask downloadInfoProviderEffectTask = new DownloadInfoProviderEffectTask(effectRepositoryLJIILIIL.LIZ, sticker2, strLIZ);
                C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
                if (c2316561FfH == null) {
                    return;
                }
                c2316561FfH.LIZ(downloadInfoProviderEffectTask);
                return;
            }
        }
        interfaceC1379040lsh.onFail(sticker, new ExceptionResult(new IllegalArgumentException("sticker source illegal")));
    }

    public final boolean LJIJ(Effect effect, boolean z) {
        Long first;
        System.currentTimeMillis();
        EpABConfig epABConfig = EpABConfig.INSTANCE;
        epABConfig.getClass();
        if (!EpABConfig.LIZ) {
            return false;
        }
        String effect_id = effect.getEffect_id();
        if (StringsKt__StringsKt.isBlank(effect_id)) {
            return false;
        }
        Pair<Long, Boolean> pair = this.LJII.get(effect_id);
        Boolean second = null;
        if (pair != null && (first = pair.getFirst()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - first.longValue();
            epABConfig.getClass();
            if (jCurrentTimeMillis <= EpABConfig.LIZIZ) {
                Pair<Long, Boolean> pair2 = this.LJII.get(effect_id);
                if (pair2 != null) {
                    second = pair2.getSecond();
                }
                if (z && Intrinsics.areEqual(second, Boolean.FALSE)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJIL(final boolean z, final Effect effect, final String scene) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LJJIIZ.LIZIZ("EffectUsed", new C2315601Fdj(new Function0<Unit>() { // from class: com.ss.ugc.effectplatform.EffectPlatform$onEffectUsed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strLIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                FileManager fileManager = FileManager.LIZ;
                String path = effect.getUnzipPath();
                fileManager.getClass();
                Intrinsics.checkNotNullParameter(path, "path");
                long jLastModified = (jCurrentTimeMillis - new File(path).lastModified()) / 86400000;
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("effect_id", effect.getEffect_id());
                pairArr[1] = TuplesKt.to("panel", effect.getPanel());
                String strExpectedMd5 = EffectKt.expectedMd5(effect);
                String str = "";
                if (strExpectedMd5 == null) {
                    strExpectedMd5 = "";
                }
                pairArr[2] = TuplesKt.to("md5", strExpectedMd5);
                pairArr[3] = TuplesKt.to("create_date_diff", Long.valueOf(jLastModified));
                pairArr[4] = TuplesKt.to(Scene.SCENE_SERVICE, scene);
                Map<? extends String, ? extends Object> extraMap = MapsKt__MapsKt.mapOf(pairArr);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Mob][EffectUsed][");
                sb.append(extraMap);
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease);
                EffectConfig effectConfig = this.LIZ;
                InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
                if (interfaceC965670b7y != null) {
                    boolean z2 = z;
                    Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                    Pair[] pairArr2 = new Pair[3];
                    String str2 = effectConfig.LJIILJJIL;
                    if (str2 == null) {
                        str2 = "";
                    }
                    pairArr2[0] = TuplesKt.to(Constants.APP_ID, str2);
                    String str3 = effectConfig.LIZIZ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    pairArr2[1] = TuplesKt.to("access_key", str3);
                    InterfaceC2314641FcB interfaceC2314641FcB = effectConfig.LJJJJLI;
                    if (interfaceC2314641FcB != null && (strLIZ = interfaceC2314641FcB.LIZ()) != null) {
                        str = strLIZ;
                    }
                    pairArr2[2] = TuplesKt.to("connect_type", str);
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                    mapMutableMapOf.putAll(extraMap);
                    interfaceC965670b7y.monitorStatusRate("ep_effect_apply_message", !z2 ? 1 : 0, mapMutableMapOf);
                }
                return Unit.INSTANCE;
            }
        }));
    }

    public final void LJIIIZ(String panel, Map<String, String> map, final IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener2 = new IEffectPlatformBaseListener<EffectChannelResponse>() { // from class: X.1Fd4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                ((C2316141Feb) this.LIZ.LJI.getValue()).LIZ.LIZ = response;
                IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener;
                if (iEffectPlatformBaseListener3 != null) {
                    iEffectPlatformBaseListener3.onSuccess(response);
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(EffectChannelResponse effectChannelResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener;
                if (iEffectPlatformBaseListener3 != null) {
                    iEffectPlatformBaseListener3.onFail(effectChannelResponse, exception);
                }
            }
        };
        if (!C1020003s3.LIZIZ(panel)) {
            LJIIL().LJFF(panel, true, map, iEffectPlatformBaseListener2);
        } else {
            LJIIL().LJFF("default", true, map, iEffectPlatformBaseListener2);
        }
    }

    public final void LJIIJ(final String str, final Map<String, String> map, IEffectPlatformBaseListener<FetchFavoriteListResponse> iEffectPlatformBaseListener) {
        C2316711FfW c2316711FfW = (C2316711FfW) this.LIZLLL.getValue();
        c2316711FfW.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            c2316711FfW.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        final EffectConfig effectConfig = c2316711FfW.LIZ;
        BaseNetworkTask<FetchFavoriteListResponse, FetchFavoriteListResponse> baseNetworkTask = new BaseNetworkTask<FetchFavoriteListResponse, FetchFavoriteListResponse>(effectConfig, str, strLIZ, map) { // from class: X.1Fe8
            public final EffectConfig LJIILLIIL;
            public final String LJIIZILJ;
            public final Map<String, String> LJIJ;

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final int LJIIL() {
                return this.LJIILLIIL.LJIJ;
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final NetRequest LJIIIZ() {
                EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                EffectConfig effectConfig2 = this.LJIILLIIL;
                effectRequestUtil.getClass();
                HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                String str2 = this.LJIIZILJ;
                if (str2 != null) {
                    mapLIZ.put("panel", str2);
                }
                Map<String, String> map2 = this.LJIJ;
                if (map2 != null) {
                    mapLIZ.putAll(map2);
                }
                C2314561Fc3.LIZ(mapLIZ);
                return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/v3/effect/my"), null, HTTPMethod.GET, null, null, null, null, 250);
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                Intrinsics.checkNotNullParameter(responseString, "responseString");
                return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, FetchFavoriteListResponse.class);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                this.LJIILLIIL = effectConfig;
                this.LJIIZILJ = str;
                this.LJIJ = map;
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                FetchFavoriteListResponse result = (FetchFavoriteListResponse) abstractC2317351FgY;
                Intrinsics.checkNotNullParameter(result, "result");
                for (Effect effect : result.getEffect_list()) {
                    effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                }
                for (Effect effect2 : result.getCollection_effects()) {
                    effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
                }
                C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                String str2 = this.LJIILLIIL.LJIIIZ;
                List<Effect> effect_list = result.getEffect_list();
                c2314821FcT.getClass();
                C2314821FcT.LJ(str2, effect_list);
                C2314821FcT.LJ(this.LJIILLIIL.LJIIIZ, result.getCollection_effects());
                ArrayList arrayList = new ArrayList();
                for (FetchFavoriteListResponse.Data data : result.getData()) {
                    arrayList.addAll(data.getEffects());
                    arrayList.addAll(data.getCollection());
                    arrayList.addAll(data.getBind_effects());
                }
                C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, result.getUrlPrefix());
                super.LJIIZILJ(j, j2, j3, result);
            }
        };
        C2316561FfH c2316561FfH = c2316711FfW.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(baseNetworkTask);
        }
    }

    public final boolean LJIILLIIL(Effect effect, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(effect, "effect");
        EpABConfig.INSTANCE.getClass();
        if (LJIJ(effect, !EpABConfig.LJ)) {
            return true;
        }
        System.currentTimeMillis();
        boolean zLIZ = false;
        if (z2) {
            z3 = false;
        } else {
            z3 = EpABConfig.LJ;
        }
        if (LJIILJJIL(effect, z3, z)) {
            System.currentTimeMillis();
            zLIZ = ((AlgorithmRepository) this.LJ.getValue()).LIZ(effect);
            if (zLIZ) {
                this.LJII.put(effect.getEffect_id(), new Pair<>(Long.valueOf(System.currentTimeMillis()), Boolean.TRUE));
            }
        }
        return zLIZ;
    }

    public final void LIZJ(final DownloadEffectExtra downloadEffectExtra, final IEffectPlatformBaseListener iEffectPlatformBaseListener, final List effectList) {
        String uri;
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        final EffectRepository effectRepositoryLJIILIIL = LJIILIIL();
        effectRepositoryLJIILIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : effectList) {
            Effect effect = (Effect) obj;
            Integer url_type = effect.getFile_url().getUrl_type();
            if (url_type != null && url_type.intValue() == 1 && (uri = effect.getFile_url().getUri()) != null && !StringsKt__StringsKt.isBlank(uri)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Effect) it.next()).getFile_url().getUri());
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
        C2316291Feq c2316291Feq = effectRepositoryLJIILIIL.LIZ.LJJJJJL;
        if (c2316291Feq != null) {
            String str = c2316291Feq.LIZIZ;
            String str2 = c2316291Feq.LIZ;
            if (str != null && str2 != null && listFilterNotNull != null && !listFilterNotNull.isEmpty()) {
                effectRepositoryLJIILIIL.LIZIZ(str2, str, listFilterNotNull, new IEffectPlatformBaseListener<ConvertOidToUrlResponse>() { // from class: X.0G8U
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(ConvertOidToUrlResponse convertOidToUrlResponse) {
                        List<ResourceUrl> url_list;
                        ConvertOidToUrlResponse convertOidToUrlResponse2 = convertOidToUrlResponse;
                        if (convertOidToUrlResponse2 != null && (url_list = convertOidToUrlResponse2.getUrl_list()) != null) {
                            List<Effect> list = effectList;
                            for (ResourceUrl resourceUrl : url_list) {
                                for (Effect effect2 : list) {
                                    if (Intrinsics.areEqual(effect2.getFile_url().getUri(), resourceUrl.getOid())) {
                                        effect2.getFile_url().setUrl_list(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new String[]{resourceUrl.getMain_url(), resourceUrl.getBackup_url()}));
                                    }
                                }
                            }
                        }
                        IEffectPlatformBaseListener<List<Effect>> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                        if (iEffectPlatformBaseListener2 != null) {
                            effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener2);
                        }
                        C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
                        if (c2316561FfH != null) {
                            c2316561FfH.LIZ(new C2315321FdH(effectRepositoryLJIILIIL.LIZ, effectList, strLIZ, downloadEffectExtra));
                        }
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(ConvertOidToUrlResponse convertOidToUrlResponse, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        IEffectPlatformBaseListener<List<Effect>> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                        if (iEffectPlatformBaseListener2 != null) {
                            iEffectPlatformBaseListener2.onFail(effectList, exception);
                        }
                    }
                });
                return;
            }
        }
        if (iEffectPlatformBaseListener != null) {
            effectRepositoryLJIILIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316561FfH c2316561FfH = effectRepositoryLJIILIIL.LIZ.LJJIIZ;
        if (c2316561FfH == null) {
            return;
        }
        c2316561FfH.LIZ(new C2315321FdH(effectRepositoryLJIILIIL.LIZ, effectList, strLIZ, downloadEffectExtra));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(com.ss.android.ugc.effectmanager.effect.model.Effect r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.EffectPlatform.LJIILJJIL(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(com.ss.ugc.effectplatform.model.net.PreloadedEffectsRecord r17, java.util.List<java.lang.String> r18, java.util.List<java.lang.String> r19) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.EffectPlatform.LJJIFFI(com.ss.ugc.effectplatform.model.net.PreloadedEffectsRecord, java.util.List, java.util.List):void");
    }

    public final void LJIIIIZZ(String panel, final boolean z, Map<String, String> map, final IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener2 = new IEffectPlatformBaseListener<EffectChannelResponse>() { // from class: X.1Fd5
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v1, types: [V, com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse, java.lang.Object] */
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                final EffectChannelResponse response = effectChannelResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                ((C2316141Feb) this.LIZ.LJI.getValue()).LIZ.LIZ = response;
                if (z) {
                    EffectPlatform effectPlatform = this.LIZ;
                    List<Effect> all_category_effects = response.getAll_category_effects();
                    effectPlatform.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Effect effect : all_category_effects) {
                        EffectDownloadManager effectDownloadManager = effectPlatform.LIZ.LJJIZ;
                        String strExpectedMd5 = EffectKt.expectedMd5(effect);
                        effectDownloadManager.getClass();
                        if (!EffectDownloadManager.LJ(strExpectedMd5)) {
                            arrayList.add(effect);
                        }
                    }
                    final EffectPlatform effectPlatform2 = this.LIZ;
                    final IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener;
                    effectPlatform2.LIZJ(null, new InterfaceC2316891Ffo<List<? extends Effect>>() { // from class: X.1Fec
                        public final C2317631Fh0<String> LIZ = new C2317631Fh0<>(null);

                        @Override // X.InterfaceC2316891Ffo
                        public final void onFinally() {
                            String str = this.LIZ.LIZ;
                            if (str != null) {
                                EffectPlatform effectPlatform3 = effectPlatform2;
                                EffectChannelResponse effectChannelResponse2 = response;
                                InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform3.LIZ.LJJIII);
                                if (interfaceC2315181Fd3 != null) {
                                    interfaceC2315181Fd3.save(C2317171FgG.LJIIJ(effectPlatform3.LIZ.LJFF, effectChannelResponse2.getPanel()), str);
                                }
                            }
                        }

                        @Override // X.InterfaceC2316891Ffo
                        public final void onStart() {
                            String strQueryToValue;
                            String strLJIIJ = C2317171FgG.LJIIJ(effectPlatform2.LIZ.LJFF, response.getPanel());
                            InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform2.LIZ.LJJIII);
                            if (interfaceC2315181Fd3 == null) {
                                strQueryToValue = null;
                            } else {
                                strQueryToValue = interfaceC2315181Fd3.queryToValue(strLJIIJ);
                            }
                            C2317341FgX.LIZIZ(this.LIZ, strQueryToValue);
                            InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectPlatform2.LIZ.LJJIII);
                            if (interfaceC2315181Fd32 != null) {
                                interfaceC2315181Fd32.remove(strLJIIJ);
                            }
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(Object obj) {
                            List<? extends Effect> responseEffect = (List) obj;
                            Intrinsics.checkNotNullParameter(responseEffect, "responseEffect");
                            EffectChannelResponse effectChannelResponse2 = response;
                            effectChannelResponse2.setAll_category_effects(responseEffect);
                            for (EffectCategoryResponse effectCategoryResponse : effectChannelResponse2.getCategory_responses()) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Effect effect2 : effectCategoryResponse.getTotal_effects()) {
                                    if (responseEffect.contains(effect2)) {
                                        arrayList2.add(effect2);
                                    }
                                }
                                effectCategoryResponse.setTotal_effects(arrayList2);
                            }
                            IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener4 = iEffectPlatformBaseListener3;
                            if (iEffectPlatformBaseListener4 != null) {
                                iEffectPlatformBaseListener4.onSuccess(effectChannelResponse2);
                            }
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(Object obj, ExceptionResult exception) {
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener4 = iEffectPlatformBaseListener3;
                            if (iEffectPlatformBaseListener4 != null) {
                                iEffectPlatformBaseListener4.onFail(null, exception);
                            }
                        }
                    }, arrayList);
                    return;
                }
                IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener4 = iEffectPlatformBaseListener;
                if (iEffectPlatformBaseListener4 != 0) {
                    iEffectPlatformBaseListener4.onSuccess(response);
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(EffectChannelResponse effectChannelResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener;
                if (iEffectPlatformBaseListener3 != null) {
                    iEffectPlatformBaseListener3.onFail(effectChannelResponse, exception);
                }
            }
        };
        if (!C1020003s3.LIZIZ(panel)) {
            LJIIL().LJFF(panel, false, map, iEffectPlatformBaseListener2);
        } else {
            LJIIL().LJFF("default", false, map, iEffectPlatformBaseListener2);
        }
    }

    public final void LJIJJLI(String str, List effectIds, boolean z, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        C2316711FfW c2316711FfW = (C2316711FfW) this.LIZLLL.getValue();
        c2316711FfW.getClass();
        String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            c2316711FfW.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2315941FeH c2315941FeH = new C2315941FeH(c2316711FfW.LIZ, str, strLIZ, effectIds, z);
        C2316561FfH c2316561FfH = c2316711FfW.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(c2315941FeH);
        }
    }

    public final void LIZIZ(String checkKey, String str, int i, Map<String, String> map, IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(checkKey, "checkKey");
        LJIIL().LIZ(checkKey, str, i, map, iEffectPlatformBaseListener);
    }

    public final void LJJII(final String creationId, final String imageUri, final String word, final Integer num, final Integer num2, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(word, "word");
        C2316661FfR c2316661FfRLJIIL = LJIIL();
        c2316661FfRLJIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
        BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse> baseNetworkTask = new BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse>(effectConfig, creationId, imageUri, word, num, num2, strLIZ) { // from class: X.1FgO
            public final EffectConfig LJIILLIIL;
            public final String LJIIZILJ;
            public final String LJIJ;
            public final String LJIJI;
            public final Integer LJIJJ;
            public final Integer LJIJJLI;
            public final String LJIL;
            public final Map<String, String> LJJ;

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final NetRequest LJIIIZ() {
                EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                EffectConfig effectConfig2 = this.LJIILLIIL;
                effectRequestUtil.getClass();
                HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                mapLIZ.put("creation_id", this.LJIIZILJ);
                mapLIZ.put("image_uri", this.LJIJ);
                mapLIZ.put("word", this.LJIJI);
                Integer num3 = this.LJIJJ;
                if (num3 != null) {
                    mapLIZ.put("count", String.valueOf(num3.intValue()));
                }
                Integer num4 = this.LJIJJLI;
                if (num4 != null) {
                    mapLIZ.put("cursor", String.valueOf(num4.intValue()));
                }
                String str = this.LJIL;
                if (str != null) {
                    mapLIZ.put("library", str);
                }
                Map<String, String> map = this.LJJ;
                if (map != null && !map.isEmpty()) {
                    mapLIZ.putAll(this.LJJ);
                }
                return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/sticker/search"), null, HTTPMethod.GET, null, null, null, null, 250);
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                Intrinsics.checkNotNullParameter(responseString, "responseString");
                return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, InfoStickerListResponse.class);
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                List<InfoStickerEffect> sticker_list;
                InfoStickerListResponse result = (InfoStickerListResponse) abstractC2317351FgY;
                Intrinsics.checkNotNullParameter(result, "result");
                C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                String str = this.LJIILLIIL.LJIIIZ;
                InfoStickerListModel data = result.getData();
                if (data == null) {
                    sticker_list = null;
                } else {
                    sticker_list = data.getSticker_list();
                }
                c2314821FcT.getClass();
                C2314821FcT.LJI(str, sticker_list);
                super.LJIIZILJ(j, j2, j3, result);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                Intrinsics.checkNotNullParameter(word, "word");
                Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                this.LJIILLIIL = effectConfig;
                this.LJIIZILJ = creationId;
                this.LJIJ = imageUri;
                this.LJIJI = word;
                this.LJIJJ = num;
                this.LJIJJLI = num2;
                this.LJIL = null;
                this.LJJ = null;
            }
        };
        C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(baseNetworkTask);
        }
    }

    public final void LJFF(String panel, String str, int i, int i2, int i3, String str2, IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LJIIL().LIZIZ(panel, str, i, i2, i3, str2, true, null, iEffectPlatformBaseListener);
    }

    public final void LJJI(final int i, final String creationId, final String imageUri, final Integer num, final Integer num2, final String str, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        C2316661FfR c2316661FfRLJIIL = LJIIL();
        c2316661FfRLJIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
        BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse> baseNetworkTask = new BaseNetworkTask<InfoStickerListResponse, InfoStickerListResponse>(effectConfig, i, creationId, imageUri, num, num2, str, strLIZ) { // from class: X.1FgN
            public final EffectConfig LJIILLIIL;
            public final int LJIIZILJ;
            public final String LJIJ;
            public final String LJIJI;
            public final Integer LJIJJ;
            public final Integer LJIJJLI;
            public final String LJIL;
            public final Map<String, String> LJJ;

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final NetRequest LJIIIZ() {
                EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                EffectConfig effectConfig2 = this.LJIILLIIL;
                effectRequestUtil.getClass();
                HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                mapLIZ.put("creation_id", this.LJIJ);
                mapLIZ.put("source", String.valueOf(this.LJIIZILJ));
                mapLIZ.put("image_uri", this.LJIJI);
                Integer num3 = this.LJIJJ;
                if (num3 != null) {
                    mapLIZ.put("count", String.valueOf(num3.intValue()));
                }
                Integer num4 = this.LJIJJLI;
                if (num4 != null) {
                    mapLIZ.put("cursor", String.valueOf(num4.intValue()));
                }
                String str2 = this.LJIL;
                if (str2 != null) {
                    mapLIZ.put("library", str2);
                }
                Map<String, String> map = this.LJJ;
                if (map != null && !map.isEmpty()) {
                    mapLIZ.putAll(this.LJJ);
                }
                return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/sticker/recommend"), null, HTTPMethod.GET, null, null, null, null, 250);
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                Intrinsics.checkNotNullParameter(responseString, "responseString");
                return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, InfoStickerListResponse.class);
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                List<InfoStickerEffect> sticker_list;
                InfoStickerListResponse result = (InfoStickerListResponse) abstractC2317351FgY;
                Intrinsics.checkNotNullParameter(result, "result");
                C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                String str2 = this.LJIILLIIL.LJIIIZ;
                InfoStickerListModel data = result.getData();
                if (data == null) {
                    sticker_list = null;
                } else {
                    sticker_list = data.getSticker_list();
                }
                c2314821FcT.getClass();
                C2314821FcT.LJI(str2, sticker_list);
                super.LJIIZILJ(j, j2, j3, result);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(imageUri, "imageUri");
                Intrinsics.checkNotNullParameter(strLIZ, "taskId");
                this.LJIILLIIL = effectConfig;
                this.LJIIZILJ = i;
                this.LJIJ = creationId;
                this.LJIJI = imageUri;
                this.LJIJJ = num;
                this.LJIJJLI = num2;
                this.LJIL = str;
                this.LJJ = null;
            }
        };
        C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(baseNetworkTask);
        }
    }

    public final void LJ(String panel, String str, int i, int i2, int i3, String str2, Map<String, String> map, IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LJIIL().LIZIZ(panel, str, i, i2, i3, str2, false, map, iEffectPlatformBaseListener);
    }

    public final void LJI(String panel, String str, int i, int i2, int i3, String str2, Map<String, String> map, IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LJIIL().LIZLLL(panel, str, i, i2, i3, str2, false, map, iEffectPlatformBaseListener);
    }

    public final void LJIIJJI(final String panel, final String str, final int i, final int i2, final int i3, final String str2, boolean z, final Map<String, String> map, IEffectPlatformBaseListener<PanelInfoModel> iEffectPlatformBaseListener) {
        InterfaceC2316841Ffj fetchPanelInfoPagingCheckedCacheTask;
        Intrinsics.checkNotNullParameter(panel, "panel");
        C2316661FfR c2316661FfRLJIIL = LJIIL();
        c2316661FfRLJIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        if (z) {
            fetchPanelInfoPagingCheckedCacheTask = new FetchPanelInfoPagingCheckedCacheTask(c2316661FfRLJIIL.LIZ, panel, strLIZ, str, i, i2, i3, str2);
        } else {
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            fetchPanelInfoPagingCheckedCacheTask = new BaseNetworkTask<PanelInfoModel, PanelInfoPagingCheckedResponse>(effectConfig, panel, strLIZ, str, i, i2, i3, str2, map) { // from class: X.1FgI
                public final EffectConfig LJIILLIIL;
                public final String LJIIZILJ;
                public final String LJIJ;
                public final int LJIJI;
                public final int LJIJJ;
                public final int LJIJJLI;
                public final String LJIL;
                public final Map<String, String> LJJ;
                public PanelInfoPagingCheckedResponse LJJI;
                public final C2317631Fh0<Long> LJJIFFI;
                public final boolean LJJII;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    PanelInfoCheckedResponse panelInfoResponse;
                    PanelInfoModel data;
                    String version;
                    PanelInfoPagingCheckedResponse panelInfoPagingCheckedResponse;
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                    mapLIZ.put("panel", this.LJIIZILJ);
                    InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                    PanelInfoPagingCheckedResponse panelInfoPagingCheckedResponse2 = null;
                    if (interfaceC2315181Fd3 != null) {
                        C2315491FdY c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LJII(this.LJIILLIIL.LJFF, this.LJIIZILJ, this.LJIJJ, this.LJIJI, this.LJIJJLI, this.LJIJ, this.LJIL, this.LJJII));
                        if (c2315491FdYQueryToStream != null) {
                            try {
                                String strLJII = FileManager.LJII(FileManager.LIZ, c2315491FdYQueryToStream);
                                IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                                if (iJsonConverter != null) {
                                    panelInfoPagingCheckedResponse = (PanelInfoPagingCheckedResponse) iJsonConverter.LIZ.convertJsonToObj(strLJII, PanelInfoPagingCheckedResponse.class);
                                } else {
                                    panelInfoPagingCheckedResponse = null;
                                }
                                FileManager.LIZIZ(c2315491FdYQueryToStream);
                                if (panelInfoPagingCheckedResponse != null && panelInfoPagingCheckedResponse.checkValue() && (!this.LJIILLIIL.LJJJIL || panelInfoPagingCheckedResponse.verifySign())) {
                                    panelInfoPagingCheckedResponse2 = panelInfoPagingCheckedResponse;
                                }
                            } catch (Throwable th) {
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.u.eff1.ta.FetchPanelInfoPagingCheckedTask", "loadEffectList", "java/lang/Throwable", ProfileManager.VERSION);
                                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                    String strStringPlus = Intrinsics.stringPlus("Json Parse Exception: ", th);
                                    c2318031Fhe.getClass();
                                    C2318031Fhe.LIZIZ("FetchPanelInfoPagingCheckedTask", strStringPlus, null);
                                } finally {
                                    FileManager.LIZ.getClass();
                                    FileManager.LIZIZ(c2315491FdYQueryToStream);
                                }
                            }
                        }
                    }
                    this.LJJI = panelInfoPagingCheckedResponse2;
                    if (panelInfoPagingCheckedResponse2 != null && (panelInfoResponse = panelInfoPagingCheckedResponse2.getPanelInfoResponse()) != null && (data = panelInfoResponse.getData()) != null && (version = data.getVersion()) != null) {
                        mapLIZ.put("panel_version", version);
                    }
                    String str3 = this.LJIJ;
                    if (str3 == null) {
                        str3 = "all";
                    }
                    mapLIZ.put("category", str3);
                    mapLIZ.put("cursor", String.valueOf(this.LJIJJ));
                    mapLIZ.put("count", String.valueOf(this.LJIJI));
                    mapLIZ.put("sorting_position", String.valueOf(this.LJIJJLI));
                    String str4 = this.LJIL;
                    if (str4 == null) {
                        str4 = "0";
                    }
                    mapLIZ.put("version", str4);
                    String str5 = this.LJIILLIIL.LJJIIJZLJL;
                    if (str5 != null) {
                        mapLIZ.put("test_status", str5);
                    }
                    C2314561Fc3.LIZ(mapLIZ);
                    Map<String, String> map2 = this.LJJ;
                    if (map2 != null) {
                        mapLIZ.putAll(map2);
                    }
                    mapLIZ.remove("is_on_success_current_thread");
                    return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/panel/infoAndCategoryEffectsPaged"), null, HTTPMethod.GET, null, null, null, null, 250);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(stream, "stream");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, PanelInfoPagingCheckedResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, PanelInfoPagingCheckedResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str3, String str4, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str3, this.LJIILLIIL.LJJIIZI, str4);
                    super.LJIILL(str3, str4, exceptionResult);
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                    if (interfaceC965670b7y != null) {
                        C2314631FcA.LIZIZ(interfaceC965670b7y, false, "panel_paged", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
                    }
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
                    boolean zAreEqual;
                    String strConvertObjToJson;
                    long jSave;
                    String rec_id;
                    PanelInfoPagingCheckedResponse result = (PanelInfoPagingCheckedResponse) abstractC2317351FgY;
                    Intrinsics.checkNotNullParameter(result, "result");
                    PanelInfoCheckedResponse panelInfoResponse = result.getPanelInfoResponse();
                    if (panelInfoResponse == null) {
                        zAreEqual = false;
                    } else {
                        zAreEqual = Intrinsics.areEqual(panelInfoResponse.getUpdated(), Boolean.FALSE);
                    }
                    if (zAreEqual) {
                        if (this.LJJI != null) {
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZ("FetchPanelInfoPagingCheckedTask", "Suc: load data from cache");
                            PanelInfoPagingCheckedResponse panelInfoPagingCheckedResponse = this.LJJI;
                            Intrinsics.checkNotNull(panelInfoPagingCheckedResponse);
                            super.LJIIZILJ(j, j2, j3, panelInfoPagingCheckedResponse);
                            return;
                        }
                        C2318031Fhe.LIZ.getClass();
                        C2318031Fhe.LIZIZ("FetchPanelInfoPagingCheckedTask", "Failed: Local Data dismiss", null);
                        super.LJIILL(null, null, new ExceptionResult(10012, new IOException("Local Data dismiss")));
                        return;
                    }
                    C2318031Fhe.LIZ.getClass();
                    C2318031Fhe.LIZ("FetchPanelInfoPagingCheckedTask", "Suc: load data from server");
                    PanelInfoModel responseData = result.getResponseData();
                    if (responseData == null) {
                        return;
                    }
                    CategoryEffectModel category_effects = responseData.getCategory_effects();
                    if (category_effects != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(category_effects.getCategory_effects());
                        arrayList.addAll(category_effects.getCollection());
                        arrayList.addAll(category_effects.getCategory_effects());
                        C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, responseData.getUrl_prefix());
                        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                        String str3 = this.LJIILLIIL.LJIIIZ;
                        String str4 = this.LJIIZILJ;
                        List<Effect> category_effects2 = category_effects.getCategory_effects();
                        c2314821FcT.getClass();
                        C2314821FcT.LIZLLL(str3, str4, category_effects2);
                        C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, category_effects.getCollection());
                        C2314821FcT.LIZLLL(this.LJIILLIIL.LJIIIZ, this.LJIIZILJ, category_effects.getBind_effects());
                        if (this.LJIILLIIL.LJIJJ == 2) {
                            C2314821FcT.LJIIIIZZ(responseData.getUrl_prefix(), category_effects.getCategory_effects());
                            C2314821FcT.LJIIIIZZ(responseData.getUrl_prefix(), category_effects.getCollection());
                            C2314821FcT.LJIIIIZZ(responseData.getUrl_prefix(), category_effects.getBind_effects());
                            PanelInfoModel.Extra extra = responseData.getExtra();
                            if (extra != null && (rec_id = extra.getRec_id()) != null) {
                                C2314821FcT.LJFF(rec_id, category_effects.getCategory_effects());
                                C2314821FcT.LJFF(rec_id, category_effects.getCollection());
                                C2314821FcT.LJFF(rec_id, category_effects.getBind_effects());
                            }
                        }
                        String strLJII = C2317171FgG.LJII(this.LJIILLIIL.LJFF, this.LJIIZILJ, this.LJIJJ, this.LJIJI, this.LJIJJLI, this.LJIJ, this.LJIL, this.LJJII);
                        try {
                            IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                            if (iJsonConverter != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(result)) != null) {
                                C2317631Fh0<Long> c2317631Fh0 = this.LJJIFFI;
                                InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                                if (interfaceC2315181Fd3 == null) {
                                    jSave = 0;
                                } else {
                                    jSave = interfaceC2315181Fd3.save(strLJII, strConvertObjToJson);
                                }
                                C2317341FgX.LIZIZ(c2317631Fh0, Long.valueOf(jSave / 1024));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchPanelInfoPagingCheckedTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                            String strStringPlus = Intrinsics.stringPlus("Exception: ", e);
                            c2318031Fhe.getClass();
                            C2318031Fhe.LIZIZ("NewFetchPanelInfoTask", strStringPlus, null);
                        }
                        Map<String, String> map2 = this.LJJ;
                        if (map2 != null && Intrinsics.areEqual(map2.get("is_on_success_current_thread"), ProfileManager.VERSION)) {
                            LJIJI(result);
                        } else {
                            super.LJIIZILJ(j, j2, j3, result);
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                    if (interfaceC965670b7y == null) {
                        return;
                    }
                    C2314631FcA.LIZIZ(interfaceC965670b7y, true, "panel_paged", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(j3 - j2)), TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3)), TuplesKt.to("size", this.LJJIFFI.LIZ)), "");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL, effectConfig.LJJJJZI);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(panel, "panel");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = panel;
                    this.LJIJ = str;
                    this.LJIJI = i;
                    this.LJIJJ = i2;
                    this.LJIJJLI = i3;
                    this.LJIL = str2;
                    this.LJJ = map;
                    this.LJJIFFI = new C2317631Fh0<>(0L);
                    this.LJJII = true;
                }
            };
        }
        C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(fetchPanelInfoPagingCheckedCacheTask);
        }
    }

    public final void LIZ(final long j, final String effectId, final String effectSourceId, final int i, final String effectFile, final String fileMd5, final int i2, final String str, final String str2, final Map<String, ? extends Object> map, IEffectPlatformBaseListener<AddCustomizedEffectResponse> iEffectPlatformBaseListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectSourceId, "effectSourceId");
        Intrinsics.checkNotNullParameter(effectFile, "effectFile");
        Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
        C2316661FfR c2316661FfRLJIIL = LJIIL();
        c2316661FfRLJIIL.getClass();
        final String strLIZ = C2316971Ffw.LIZ();
        if (iEffectPlatformBaseListener != null) {
            c2316661FfRLJIIL.LIZ.LJJJ.LIZIZ(strLIZ, iEffectPlatformBaseListener);
        }
        C2316561FfH c2316561FfH = c2316661FfRLJIIL.LIZ.LJJIIZ;
        if (c2316561FfH != null) {
            final EffectConfig effectConfig = c2316661FfRLJIIL.LIZ;
            c2316561FfH.LIZ(new BaseNetworkTask<AddCustomizedEffectResponse, AddCustomizedEffectResponse>(effectConfig, j, effectId, effectSourceId, i, effectFile, fileMd5, i2, str, str2, strLIZ, map) { // from class: X.1FeA
                public final EffectConfig LJIILLIIL;
                public final long LJIIZILJ;
                public final String LJIJ;
                public final String LJIJI;
                public final int LJIJJ;
                public final String LJIJJLI;
                public final String LJIL;
                public final int LJJ;
                public final String LJJI;
                public final String LJJIFFI;
                public final Map<String, Object> LJJII;

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIJJI() {
                    return BuildConfig.VERSION_CODE;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final int LJIIL() {
                    return this.LJIILLIIL.LJIJ;
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final NetRequest LJIIIZ() {
                    HashMap map2 = new HashMap();
                    EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                    EffectConfig effectConfig2 = this.LJIILLIIL;
                    effectRequestUtil.getClass();
                    map2.putAll(EffectRequestUtil.LIZ(effectConfig2, true, true));
                    map2.remove("aid");
                    map2.put("aid", Long.valueOf(this.LJIIZILJ));
                    map2.put("effect_id", this.LJIJ);
                    map2.put("effect_source_id", this.LJIJI);
                    map2.put("effect_file", this.LJIJJLI);
                    String str3 = this.LJJI;
                    if (str3 != null) {
                        map2.put("icon", str3);
                    }
                    map2.put("file_url_type", Integer.valueOf(this.LJIJJ));
                    map2.put("file_md5", this.LJIL);
                    map2.put("icon_url_type", Integer.valueOf(this.LJJ));
                    String str4 = this.LJJIFFI;
                    if (str4 != null) {
                        map2.put("effect_description", str4);
                    }
                    Map<String, Object> map3 = this.LJJII;
                    if (map3 != null) {
                        map2.putAll(map3);
                    }
                    return new NetRequest(((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/customized/add", null, HTTPMethod.POST, null, map2, "application/json", null, 202);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                    Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                    return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, AddCustomizedEffectResponse.class);
                }

                @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                public final void LJIILL(String str3, String str4, ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                    exceptionResult.LIZ(str3, this.LJIILLIIL.LJJIIZI, str4);
                    super.LJIILL(str3, str4, exceptionResult);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                    Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                    Intrinsics.checkNotNullParameter(effectSourceId, "effectSourceId");
                    Intrinsics.checkNotNullParameter(effectFile, "effectFile");
                    Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
                    Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                    this.LJIILLIIL = effectConfig;
                    this.LJIIZILJ = j;
                    this.LJIJ = effectId;
                    this.LJIJI = effectSourceId;
                    this.LJIJJ = i;
                    this.LJIJJLI = effectFile;
                    this.LJIL = fileMd5;
                    this.LJJ = i2;
                    this.LJJI = str;
                    this.LJJIFFI = str2;
                    this.LJJII = map;
                }
            });
        }
    }
}
