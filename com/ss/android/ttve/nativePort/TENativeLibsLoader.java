package com.ss.android.ttve.nativePort;

import X.C1757360vit;
import X.C1765960vwl;
import X.C1766440vxX;
import X.C1766490vxc;
import X.C1766500vxd;
import X.C1766510vxe;
import X.C1766550vxi;
import X.InterfaceC1765970vwm;
import X.InterfaceC765360TtT;
import Y.AObjectS325S0100000_35;
import android.content.Context;
import com.bef.effectsdk.EffectSDKBuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import com.ss.android.tecommonenvinitializer.MultiMediaEnvContext;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.ttffmpeg.FFmpegLibLoaderWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes30.dex */
public class TENativeLibsLoader {
    public static Context sContext;
    public static boolean sIsSegmentalLoad;
    public static volatile LoadStatus sLibraryLoadStatus = LoadStatus.NOT_LOAD;
    public static final String TAG = "TENativeLibsLoader";
    public static InterfaceC1765970vwm mLibraryLoader = null;
    public static InterfaceC765360TtT mLibraryHooker = null;
    public static InterfaceC1765970vwm sDefaultLibraryLoader = new C1765960vwl();
    public static InterfaceC765360TtT sDefaultLibraryHooker = new InterfaceC765360TtT() { // from class: X.0vxh
        @Override // X.InterfaceC765360TtT
        public final void LIZ(String[] strArr) {
        }
    };
    public static ArrayList<C1766550vxi> sLibraryReferenceList = new ArrayList<>();
    public static List<String> sEffectLibs = EffectSDKBuildConfig.getEffectLibs();
    public static boolean isLibraryLoadedOpt = false;
    public static boolean sLoadOptLibrary = false;

    /* loaded from: classes9.dex */
    public enum LoadStatus {
        NOT_LOAD,
        LOADING,
        LOADED
    }

    public static LoadStatus getLibraryLoadStatus() {
        return sLibraryLoadStatus;
    }

    public static boolean isSegmentalLoadEnable() {
        return sIsSegmentalLoad;
    }

    public static int getLibraryLoadedVersion() {
        if (sLibraryLoadStatus != LoadStatus.LOADED) {
            return -1;
        }
        if (isLibraryLoadedOpt) {
            return 1;
        }
        return 0;
    }

    public static synchronized void loadBase() {
        loadLibrary();
    }

    public static synchronized void loadEditor() {
        loadLibrary();
    }

    public static synchronized void loadImage() {
        loadLibrary();
    }

    public static synchronized void loadOldEditor() {
        loadLibrary();
    }

    public static synchronized void loadRecorder() {
        loadLibrary();
    }

    public static synchronized void loadByteBench() {
        if (!sIsSegmentalLoad) {
            loadAllLibs();
        } else {
            segmentalLoad("bytebench");
        }
    }

    public static void initLibReferenceList() {
        List<String> allLibsList = getAllLibsList();
        Collections.reverse(allLibsList);
        Iterator<String> it = allLibsList.iterator();
        while (it.hasNext()) {
            sLibraryReferenceList.add(new C1766550vxi(it.next()));
        }
    }

    public static synchronized void loadEffectSDK() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("bytenn");
        for (String str : sEffectLibs) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        sDefaultLibraryLoader.LIZ(arrayList);
    }

    public static List<String> getAllLibsList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("c++_shared");
        arrayList.add("iesapplogger");
        arrayList.add("bytevc0");
        arrayList.add("ByteVC1_dec");
        arrayList.add("bvcparser");
        arrayList.add("fdk-aac");
        arrayList.add("sscronet");
        arrayList.addAll(FFmpegLibLoaderWrapper.LIZ());
        arrayList.add("yuv");
        arrayList.add("bytenn");
        arrayList.add("audioeffect");
        arrayList.add("ttheif_dec");
        arrayList.add("ttheif_enc");
        for (String str : sEffectLibs) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        arrayList.add("fastcv");
        arrayList.add("lens");
        arrayList.add("ttvesdk");
        arrayList.add("bytebench");
        return arrayList;
    }

    public static synchronized void loadLibrary() {
        final InterfaceC1765970vwm interfaceC1765970vwm = mLibraryLoader;
        MultiMediaEnvContext.HostBuildType hostBuildType = MultiMediaEnv.LJFF;
        MultiMediaEnvContext.HostBuildType hostBuildType2 = MultiMediaEnvContext.HostBuildType.INTERNAL;
        if (hostBuildType == hostBuildType2 && C1766490vxc.LIZIZ().LIZ) {
            setLibraryLoad(new InterfaceC1765970vwm() { // from class: X.0vxj
                @Override // X.InterfaceC1765970vwm
                public final boolean LIZ(List list) {
                    return TENativeLibsLoader.lambda$loadLibrary$1(interfaceC1765970vwm, list);
                }
            });
        }
        if (!sIsSegmentalLoad) {
            loadAllLibs();
        } else {
            segmentalLoad("ttvesdk");
        }
        mLibraryLoader = interfaceC1765970vwm;
        if (MultiMediaEnv.LJFF == hostBuildType2 && C1766490vxc.LIZIZ().LIZIZ) {
            String[] strArr = (String[]) getAllLibsList().toArray(new String[0]);
            boolean z = C1766510vxe.LIZ;
            C1766500vxd.LIZ(strArr);
        }
    }

    public static void loadAllLibs() {
        if (sLibraryLoadStatus == LoadStatus.LOADED) {
            return;
        }
        List<String> allLibsList = getAllLibsList();
        allLibsList.size();
        for (int i = 0; i < allLibsList.size(); i++) {
            if (!allLibsList.get(i).contentEquals("c++_shared") && !allLibsList.get(i).contentEquals("ttboringssl") && !allLibsList.get(i).contentEquals("ttcrypto")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib");
                sb.append(allLibsList.get(i));
                sb.append(".so");
                StringBuilderCache.release(sb);
            }
        }
        sLibraryLoadStatus = LoadStatus.LOADING;
        InterfaceC1765970vwm interfaceC1765970vwm = mLibraryLoader;
        if (interfaceC1765970vwm != null) {
            if (!interfaceC1765970vwm.LIZ(allLibsList)) {
                sLibraryLoadStatus = LoadStatus.NOT_LOAD;
                return;
            }
        } else if (!sDefaultLibraryLoader.LIZ(allLibsList)) {
            sLibraryLoadStatus = LoadStatus.NOT_LOAD;
            return;
        }
        sLibraryLoadStatus = LoadStatus.LOADED;
    }

    public static void enableLoadOptLibrary(boolean z) {
        sLoadOptLibrary = z;
    }

    public static void enableSegmentalLoading(boolean z) {
        sIsSegmentalLoad = z;
    }

    public static void setLibraryHooker(InterfaceC765360TtT interfaceC765360TtT) {
        mLibraryHooker = interfaceC765360TtT;
    }

    public static void setLibraryLoad(InterfaceC1765970vwm interfaceC1765970vwm) {
        mLibraryLoader = interfaceC1765970vwm;
    }

    public static synchronized void setContext(Context context) {
        sContext = context;
    }

    public static void segmentalLoad(String str) {
        if (sLibraryReferenceList.size() <= 0) {
            initLibReferenceList();
        }
        LinkedList linkedList = new LinkedList();
        Iterator<C1766550vxi> it = sLibraryReferenceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1766550vxi next = it.next();
            if (str == next.LIZ) {
                if (next.LIZIZ) {
                    return;
                }
                next.LIZIZ = true;
                linkedList.add(next.LIZ);
            }
        }
        while (it.hasNext()) {
            C1766550vxi next2 = it.next();
            if (next2.LIZIZ) {
                break;
            }
            next2.LIZIZ = true;
            linkedList.add(next2.LIZ);
        }
        Collections.reverse(linkedList);
        String[] strArr = new String[linkedList.size()];
        for (int i = 0; i < linkedList.size(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lib");
            sb.append((String) linkedList.get(i));
            sb.append(".so");
            strArr[i] = StringBuilderCache.release(sb);
        }
        sLibraryLoadStatus = LoadStatus.LOADING;
        InterfaceC1765970vwm interfaceC1765970vwm = mLibraryLoader;
        if (interfaceC1765970vwm != null) {
            if (!interfaceC1765970vwm.LIZ(linkedList)) {
                sLibraryLoadStatus = LoadStatus.NOT_LOAD;
                return;
            }
        } else if (!sDefaultLibraryLoader.LIZ(linkedList)) {
            sLibraryLoadStatus = LoadStatus.NOT_LOAD;
            return;
        }
        sLibraryLoadStatus = LoadStatus.LOADED;
        InterfaceC765360TtT interfaceC765360TtT = mLibraryHooker;
        if (interfaceC765360TtT != null) {
            interfaceC765360TtT.LIZ(strArr);
        }
    }

    public static /* synthetic */ Boolean lambda$loadLibrary$0(InterfaceC1765970vwm interfaceC1765970vwm, List list) {
        if (interfaceC1765970vwm != null) {
            return Boolean.valueOf(interfaceC1765970vwm.LIZ(list));
        }
        return Boolean.valueOf(sDefaultLibraryLoader.LIZ(list));
    }

    public static boolean lambda$loadLibrary$1(InterfaceC1765970vwm interfaceC1765970vwm, List list) {
        boolean zLIZIZ;
        AObjectS325S0100000_35 aObjectS325S0100000_35 = new AObjectS325S0100000_35(interfaceC1765970vwm, 1);
        C1766440vxX c1766440vxX = C1757360vit.LIZ;
        synchronized (C1757360vit.class) {
            zLIZIZ = C1757360vit.LIZ.LIZIZ(list, aObjectS325S0100000_35);
        }
        return zLIZIZ;
    }
}
