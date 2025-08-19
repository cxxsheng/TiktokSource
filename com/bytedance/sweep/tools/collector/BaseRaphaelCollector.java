package com.bytedance.sweep.tools.collector;

import X.C1261760ipX;
import X.C1261800ipb;
import X.C1262650iqy;
import X.C1262700ir3;
import X.C1262850irI;
import X.C1262920irP;
import X.C1262940irR;
import X.C1263010irY;
import X.C444900HPx;
import X.C444910HPy;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysmonitor.raphael.Raphael;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes21.dex */
public abstract class BaseRaphaelCollector extends BaseCollector {
    public C1262940irR LJFF;
    public volatile boolean LJI;
    public boolean LJIIIIZZ;
    public int LIZLLL = Raphael.FUNC_ALLOC_MODE | 10240;
    public int LJ = 300;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 77));

    public abstract boolean LJI();

    public abstract void LJII(String str, List list);

    public abstract String LJIIIZ();

    public abstract String LJIIJJI();

    public abstract int LJIIL();

    public abstract String LJIILIIL();

    public abstract void LJIILJJIL(String str);

    public abstract void LJIILL();

    public final File LJIIJ() {
        return (File) this.LJII.getValue();
    }

    public final boolean LJIIZILJ() {
        C1262940irR c1262940irR = this.LJFF;
        if (c1262940irR == null) {
            return false;
        }
        Intrinsics.checkNotNull(c1262940irR);
        if (c1262940irR.LIZLLL() > 0) {
            C1262940irR c1262940irR2 = this.LJFF;
            Intrinsics.checkNotNull(c1262940irR2);
            this.LJ = c1262940irR2.LIZLLL();
        }
        start(null);
        C1262940irR c1262940irR3 = this.LJFF;
        Intrinsics.checkNotNull(c1262940irR3);
        if (c1262940irR3.LIZJ() > 0 && (!(this instanceof C1263010irY))) {
            C1262940irR c1262940irR4 = this.LJFF;
            Intrinsics.checkNotNull(c1262940irR4);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new BaseRaphaelCollector$startPollingCheckThread$1(this, c1262940irR4.LIZJ(), null), 3, null);
        }
        return true;
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final List<C1262700ir3> LIZLLL() {
        Unit unit;
        File[] fileArrListFiles;
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        C1261800ipb c1261800ipb = this.LIZIZ;
        if (c1261800ipb == null) {
            return arrayList;
        }
        try {
            String str = C1262920irP.LIZ;
            Intrinsics.checkNotNull(c1261800ipb);
            File fileLIZLLL = C1262920irP.LIZLLL(c1261800ipb.LIZ, LJIIIZ());
            if (fileLIZLLL != null && (fileArrListFiles = fileLIZLLL.listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    if (!file.equals(LJIIJ())) {
                        String str2 = C1262920irP.LIZ;
                        File fileLJ = C1262920irP.LJ(file);
                        if (!fileLJ.exists()) {
                            C444910HPy.LIZJ(file);
                        } else {
                            File file2 = new File(file, LJIILIIL());
                            if (!file2.exists()) {
                                ArrayList arrayList2 = new ArrayList();
                                if (!(this instanceof C1263010irY)) {
                                    List listLJIIIIZZ = LJIIIIZZ(file, LJIIJJI());
                                    if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    if (z2) {
                                        C444910HPy.LIZJ(file);
                                    } else {
                                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
                                        Iterator it = listLJIIIIZZ.iterator();
                                        while (it.hasNext()) {
                                            arrayList3.add(((File) it.next()).getAbsolutePath());
                                        }
                                        arrayList2.addAll(arrayList3);
                                        String absolutePath = file.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath, "dir.absolutePath");
                                        LJII(absolutePath, arrayList2);
                                    }
                                } else {
                                    File[] fileArrListFiles2 = file.listFiles();
                                    if (fileArrListFiles2 != null) {
                                        for (File file3 : fileArrListFiles2) {
                                            if (file3.isDirectory()) {
                                                List listLJIIIIZZ2 = LJIIIIZZ(file3, LJIIJJI());
                                                if (listLJIIIIZZ2 != null && !listLJIIIIZZ2.isEmpty()) {
                                                    z = false;
                                                } else {
                                                    z = true;
                                                }
                                                if (!z) {
                                                    arrayList2.add(file3.getAbsolutePath());
                                                } else {
                                                    C444910HPy.LIZJ(file3);
                                                }
                                            }
                                        }
                                    }
                                }
                                String absolutePath2 = file.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "dir.absolutePath");
                                C444900HPx.LIZIZ(absolutePath2, LJIILIIL(), arrayList2);
                                if (file2.exists()) {
                                    Iterator it2 = arrayList2.iterator();
                                    while (it2.hasNext()) {
                                        FilesKt__UtilsKt.deleteRecursively(new File((String) it2.next()));
                                    }
                                    arrayList.add(new C1262700ir3(LJIIL(), file2, FilesKt__FileReadWriteKt.readText$default(fileLJ, null, 1, null), file));
                                } else {
                                    C444910HPy.LIZJ(file);
                                }
                            }
                        }
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.BaseRaphaelCollector", "getAllUploadFileInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = C1262920irP.LIZ;
        C1262920irP.LIZ(context, LJIIIZ());
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector
    public final void LJ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LJ(config);
        LIZ(config);
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void stop(String str) {
        if (!C1262650iqy.LIZ() || !this.LIZ) {
            return;
        }
        this.LJI = false;
        LJIILL();
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void start(String str) {
        if (!C1262650iqy.LIZ() || !this.LIZ || this.LJI) {
            return;
        }
        this.LJI = true;
        if (this.LIZIZ == null || this.LJFF == null) {
            return;
        }
        LJIILJJIL(str);
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void LIZ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LIZ(config);
        if (!C1262650iqy.LIZ()) {
            return;
        }
        try {
            if (config.LJI.containsKey(Integer.valueOf(LJIIL()))) {
                Gson gson = C1261760ipX.LIZ;
                C1262940irR c1262940irR = (C1262940irR) C1261760ipX.LIZ.fromJson((String) ((LinkedHashMap) config.LJI).get(Integer.valueOf(LJIIL())), C1262940irR.class);
                if (c1262940irR.LJIIIIZZ()) {
                    this.LIZ = true;
                    LJIILLIIL(c1262940irR);
                }
                this.LJFF = c1262940irR;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.BaseRaphaelCollector", "updateWithConfig", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIILLIIL(C1262940irR c1262940irR) {
        if (LJIIL() == 4 || LJIIL() == 1001) {
            if (c1262940irR.LJI()) {
                this.LIZLLL = (this.LIZLLL & (-15728641)) | Raphael.FUNC_MAP64_MODE;
            }
            if (c1262940irR.LIZIZ()) {
                this.LIZLLL = (this.LIZLLL & (-983041)) | Raphael.ALLOC_LEAK_MODE;
            }
            if (c1262940irR.LJ() > 0) {
                this.LIZLLL = (this.LIZLLL & (-65536)) | c1262940irR.LJ();
            }
            if (c1262940irR.LJII()) {
                this.LIZLLL = (this.LIZLLL & (-251658241)) | Raphael.UNWIND_TYPE_NATIVE_JAVA;
            }
        }
    }

    public final void LJIJ(Map<String, String> map) {
        try {
            if (LJIIJ() != null) {
                String str = C1262920irP.LIZ;
                File fileLJIIJ = LJIIJ();
                Intrinsics.checkNotNull(fileLJIIJ);
                File fileLJ = C1262920irP.LJ(fileLJIIJ);
                if (fileLJ.exists()) {
                    return;
                }
                fileLJ.createNewFile();
                C1261800ipb c1261800ipb = this.LIZIZ;
                Intrinsics.checkNotNull(c1261800ipb);
                String json = C1261760ipX.LIZ.toJson(C1262850irI.LIZ(c1261800ipb.LIZ, map));
                Intrinsics.checkNotNullExpressionValue(json, "GsonUtil.getGson().toJson(baseInfo)");
                FilesKt__FileReadWriteKt.writeText$default(fileLJ, json, null, 2, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.BaseRaphaelCollector", "writeBaseInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static List LJIIIIZZ(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            if (StringsKt__StringsJVMKt.startsWith$default(name, str, false, 2, null) && file2.exists() && file2.length() > 0) {
                arrayList.add(file2);
            }
        }
        return arrayList;
    }
}
