package com.ss.android.ugc.aweme.feed.cache.loader.store.inspector;

import X.C02AJ;
import com.ss.android.ugc.aweme.experiment.FeedCacheSupportMdl;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRefactorAB;
import com.ss.android.ugc.aweme.feed.cache.loader.store.inspector.MDLDownloadRecorder;
import com.ss.android.ugc.aweme.video.preload.CacheHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class CombineDataInspector implements C02AJ {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CombineDataInspector$inspectors$2) new Function0<List<C02AJ>>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.inspector.CombineDataInspector$inspectors$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<C02AJ> invoke() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C02AJ() { // from class: X.02iJ
                @Override // X.C02AJ
                public final boolean LIZ(String str) {
                    if (str == null) {
                        return false;
                    }
                    if (FeedCacheRefactorAB.LIZ(16)) {
                        return true;
                    }
                    String strLIZ = CacheHelper.LIZ(str);
                    if (strLIZ == null || strLIZ.length() <= 0 || !new File(strLIZ).exists()) {
                        return false;
                    }
                    return true;
                }
            });
            arrayList.add(new C02AJ() { // from class: X.02AG
                @Override // X.C02AJ
                public final boolean LIZ(String str) {
                    boolean zLIZ = false;
                    if (str == null) {
                        return false;
                    }
                    MDLDownloadRecorder mDLDownloadRecorder = MDLDownloadRecorder.LIZ;
                    synchronized (mDLDownloadRecorder) {
                        if (MDLDownloadRecorder.LIZJ.contains(str)) {
                            return true;
                        }
                        int i = mDLDownloadRecorder.LIZIZ().getInt(str, 0);
                        if (i == 1) {
                            zLIZ = FeedCacheSupportMdl.LIZ(1);
                        } else if (i == 2) {
                            zLIZ = true;
                        }
                        return zLIZ;
                    }
                }
            });
            return arrayList;
        }
    });

    @Override // X.C02AJ
    public final boolean LIZ(String str) {
        List list = (List) this.LIZ.getValue();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C02AJ) it.next()).LIZ(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
