package com.ss.android.ugc.effectmanager;

import X.C2314831FcU;
import X.C2314851FcW;
import X.C2314871FcY;
import X.C2315021Fcn;
import X.C2315261FdB;
import X.C2315271FdC;
import X.C2315641Fdn;
import X.C2316001FeN;
import X.C2316561FfH;
import X.C2316971Ffw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportLibraryLoader;
import com.ss.android.ugc.effectmanager.algorithm.AlgorithmModelManager;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.ugc.effectmanager.effect.bridge.EffectFetcher;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.knadapt.KNLibraryLoader;
import com.ss.android.ugc.effectmanager.knadapt.ModelListenerAdaptKt;
import com.ss.android.ugc.effectmanager.model.LocalModelInfo;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.task.algorithm.FetchModelTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DownloadableModelSupport {
    public static DownloadableModelSupport INSTANCE;
    public static DownloadableModelSupportLibraryLoader sLibraryLoader = new DownloadableModelSupportLibraryLoader.SystemLoader();
    public DownloadableModelConfig config;
    public DownloadableModelSupportResourceFinder knResourceFinder;
    public DownloadableModelSupportEffectFetcher mEffectFetcher;

    public interface EventListener extends ModelEventListener {
    }

    private DownloadableModelSupportResourceFinder getOrCreateResourceFinder() {
        return getOrCreateKNResourceFinder();
    }

    public static boolean isInitialized() {
        return AlgorithmResourceManager.Companion.isInitialized();
    }

    public static void loadSo() {
        C2315641Fdn.LIZ.LIZ();
    }

    public DownloadableModelSupportResourceFinder getResourceFinder() {
        return getOrCreateResourceFinder();
    }

    public static DownloadableModelSupport getInstance() {
        DownloadableModelSupport downloadableModelSupport = INSTANCE;
        if (downloadableModelSupport != null) {
            return downloadableModelSupport;
        }
        throw new IllegalStateException("downloadableModelSupport not initialize");
    }

    public EffectFetcher getEffectFetcher() {
        if (this.mEffectFetcher == null) {
            this.mEffectFetcher = new DownloadableModelSupportEffectFetcher();
        }
        return this.mEffectFetcher;
    }

    private DownloadableModelSupportResourceFinder getOrCreateKNResourceFinder() {
        if (this.knResourceFinder == null) {
            synchronized (DownloadableModelSupportResourceFinder.class) {
                if (this.knResourceFinder == null) {
                    this.knResourceFinder = new DownloadableModelSupportResourceFinder();
                }
            }
        }
        return this.knResourceFinder;
    }

    public void removeNotInLRU() {
        if (!AlgorithmModelManager.isInitialized()) {
            AlgorithmModelManager.initialize(this.config);
        }
        AlgorithmModelManager.getInstance().removeNotInLRU();
    }

    public void requestModelInfoBackGround() {
        C2316561FfH c2316561FfH;
        AlgorithmResourceManager.Companion companion = AlgorithmResourceManager.Companion;
        companion.getClass();
        ModelConfigArbiter.Companion.getClass();
        if (ModelConfigArbiter.LJII.get(Intrinsics.stringPlus("biz_", 0)) == null && (c2316561FfH = companion.getInstance().LIZ.LJJIIZ) != null) {
            final String strLIZ = C2316971Ffw.LIZ();
            c2316561FfH.LIZ(new BaseTask(strLIZ) { // from class: X.1Fcy
                public final /* synthetic */ int LJIIIZ = 0;

                @Override // com.ss.ugc.effectplatform.task.BaseTask
                public final void LJFF() {
                }

                @Override // com.ss.ugc.effectplatform.task.BaseTask
                public final void LIZLLL() {
                    try {
                        ModelConfigArbiter.Companion companion2 = ModelConfigArbiter.Companion;
                        EffectConfig effectConfig = AlgorithmResourceManager.Companion.getInstance().LIZ;
                        companion2.getClass();
                        ModelConfigArbiter.Companion.LIZIZ(effectConfig).LIZ(this.LJIIIZ, false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.AlgorithmResourceManager$Companion$fetchModelList$1", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void setLibraryLoader(DownloadableModelSupportLibraryLoader downloadableModelSupportLibraryLoader) {
        AlgorithmResourceManager.Companion companion = AlgorithmResourceManager.Companion;
        KNLibraryLoader kNLibraryLoader = new KNLibraryLoader(downloadableModelSupportLibraryLoader);
        companion.getClass();
        C2315641Fdn.LIZIZ = kNLibraryLoader;
    }

    public static void initialize(DownloadableModelConfig downloadableModelConfig) {
        EffectConfig kNEffectConfig = downloadableModelConfig.getKNEffectConfig();
        synchronized (AlgorithmResourceManager.class) {
            AlgorithmResourceManager.Companion.initialize(kNEffectConfig);
        }
        DownloadableModelSupport downloadableModelSupport = new DownloadableModelSupport();
        INSTANCE = downloadableModelSupport;
        downloadableModelSupport.config = downloadableModelConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<LocalModelInfo> getLocalModelInfo(List<String> list) throws NumberFormatException {
        ArrayList arrayList;
        AlgorithmRepository algorithmRepository = AlgorithmResourceManager.getInstance().LJFF;
        algorithmRepository.getClass();
        int i = 0;
        if (list != null && !list.isEmpty()) {
            Object[] array = list.toArray(new String[0]);
            if (array != null) {
                EffectConfig effectConfig = algorithmRepository.LIZ;
                String[] strArrLIZLLL = C2315261FdB.LIZLLL((String[]) array, effectConfig.LJIJJLI, effectConfig.LJJIJIIJI);
                C2314851FcW c2314851FcW = algorithmRepository.LIZLLL().LJ;
                c2314851FcW.getClass();
                FetchModelTask fetchModelTask = new FetchModelTask(c2314851FcW.LJIIIIZZ, c2314851FcW.LJFF, c2314851FcW.LJI, c2314851FcW.LJII, null, i, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2032);
                if (strArrLIZLLL != null && strArrLIZLLL.length != 0) {
                    arrayList = new ArrayList();
                    int length = strArrLIZLLL.length;
                    while (i < length) {
                        String fileName = strArrLIZLLL[i];
                        i++;
                        C2314871FcY c2314871FcYLJIIL = fetchModelTask.LJIIL.LJIIL(C2314831FcU.LIZLLL(fileName));
                        if (c2314871FcYLJIIL != null) {
                            arrayList.add(c2314871FcYLJIIL);
                        } else if (fetchModelTask.LJIILL(fileName)) {
                            C2315271FdC c2315271FdC = fetchModelTask.LJIIJJI;
                            c2315271FdC.getClass();
                            Intrinsics.checkNotNullParameter(fileName, "fileName");
                            C2314871FcY c2314871FcYLIZ = C2316001FeN.LIZ(Intrinsics.stringPlus("file:///android_", Intrinsics.stringPlus("asset://model/", c2315271FdC.LIZ(fileName))));
                            String version = C2314831FcU.LJFF(fileName);
                            int iLJ = C2314831FcU.LJ(fileName);
                            Intrinsics.checkNotNullParameter(version, "version");
                            c2314871FcYLIZ.LIZJ = version;
                            c2314871FcYLIZ.LJ = iLJ;
                            arrayList.add(c2314871FcYLIZ);
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2314871FcY c2314871FcY = (C2314871FcY) it.next();
            LocalModelInfo localModelInfoFromFile = LocalModelInfo.fromFile(c2314871FcY.LIZ);
            localModelInfoFromFile.setSize(c2314871FcY.LIZJ());
            localModelInfoFromFile.setName(c2314871FcY.LIZIZ());
            localModelInfoFromFile.setVersion(c2314871FcY.LIZLLL());
            arrayList2.add(localModelInfoFromFile);
        }
        return arrayList2;
    }

    public void fetchResourcesNeededByRequirements(List<String> list, IFetchModelListener iFetchModelListener) {
        AlgorithmResourceManager.getInstance().LIZIZ(ModelListenerAdaptKt.toKNListener(iFetchModelListener), list);
    }

    public boolean areRequirementsReady(EffectManager effectManager, Effect effect) {
        AlgorithmResourceManager algorithmResourceManager = AlgorithmResourceManager.getInstance();
        algorithmResourceManager.getClass();
        Intrinsics.checkNotNullParameter(effect, "effect");
        return algorithmResourceManager.LJFF.LIZ(effect);
    }

    public Effect createEffectByModel(List<String> list, Map<String, List<String>> map) {
        AlgorithmResourceManager algorithmResourceManager = AlgorithmResourceManager.getInstance();
        algorithmResourceManager.getClass();
        return new Effect(C2315021Fcn.LIZ(algorithmResourceManager.LIZ, list, map));
    }

    public void fetchResourcesNeededByRequirements(String[] strArr, IFetchModelListener iFetchModelListener) {
        AlgorithmResourceManager.getInstance().LIZIZ(ModelListenerAdaptKt.toKNListener(iFetchModelListener), Arrays.asList(strArr));
    }

    public boolean isEffectReady(EffectManager effectManager, Effect effect) {
        AlgorithmResourceManager algorithmResourceManager = AlgorithmResourceManager.getInstance();
        EffectPlatform effectPlatform = effectManager.getEffectPlatform();
        algorithmResourceManager.getClass();
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return effectPlatform.LJIILL(effect);
    }

    public boolean isEffectReadyLite(EffectManager effectManager, Effect effect) {
        AlgorithmResourceManager algorithmResourceManager = AlgorithmResourceManager.getInstance();
        EffectPlatform effectPlatform = effectManager.getEffectPlatform();
        algorithmResourceManager.getClass();
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return effectPlatform.LJIIZILJ(effect);
    }

    public Effect createEffectByModel(List<String> list, String str) {
        AlgorithmResourceManager.getInstance().getClass();
        return new Effect(C2315021Fcn.LIZIZ(list, str));
    }

    public void fetchResourcesByRequirementsAndModelNames(String[] strArr, Map<String, List<String>> map, IFetchResourceListener iFetchResourceListener) {
        AlgorithmResourceManager.getInstance().LIZ(strArr, map, IFetchResourceListenerKt.toKNListener(iFetchResourceListener));
    }

    public void fetchResourcesWithModelNames(int i, String[] strArr, FetchResourcesListener fetchResourcesListener) {
        if (!AlgorithmModelManager.isInitialized()) {
            AlgorithmModelManager.initialize(this.config);
        }
        AlgorithmModelManager.getInstance().fetchResourcesWithModelNames(i, strArr, fetchResourcesListener);
    }

    public boolean isEffectReady(EffectManager effectManager, Effect effect, boolean z) {
        AlgorithmResourceManager algorithmResourceManager = AlgorithmResourceManager.getInstance();
        EffectPlatform effectPlatform = effectManager.getEffectPlatform();
        algorithmResourceManager.getClass();
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return effectPlatform.LJIILLIIL(effect, z, false);
    }
}
