package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C0GDR;
import X.C1392130mDo;
import X.C1393170mFU;
import X.C1FSY;
import androidx.collection.RenamedArrayMap;
import bytekn.foundation.io.file.FileManager;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class BeautyDownloadManager {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C0GDR LIZ;
    public final RenamedArrayMap<String, Boolean> LIZIZ;
    public final Lazy LIZJ;

    public final PrioritySerialTaskScheduler<C1392130mDo, Void> LIZLLL() {
        return (PrioritySerialTaskScheduler) this.LIZJ.getValue();
    }

    public BeautyDownloadManager(C0GDR effectDownloader) {
        Intrinsics.checkNotNullParameter(effectDownloader, "effectDownloader");
        this.LIZ = effectDownloader;
        this.LIZIZ = new RenamedArrayMap<>();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 769));
    }

    public final synchronized void LIZ(ComposerBeauty composerBeauty) {
        this.LIZIZ.put(composerBeauty.getEffect().getEffectId(), Boolean.TRUE);
    }

    public final boolean LJFF(ComposerBeauty beautyBean) {
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        if (C1393170mFU.LJIIJJI(beautyBean.getEffect().getEffectId()) >= 0 && !beautyBean.isLocalItem()) {
            return this.LIZ.LJIJJ(beautyBean.getEffect());
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(List<ComposerBeauty> beautyBeans) {
        Intrinsics.checkNotNullParameter(beautyBeans, "beautyBeans");
        if (!beautyBeans.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(beautyBeans, 10));
            Iterator<T> it = beautyBeans.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1392130mDo((ComposerBeauty) it.next()));
            }
            PrioritySerialTaskScheduler<C1392130mDo, Void> prioritySerialTaskSchedulerLIZLLL = LIZLLL();
            prioritySerialTaskSchedulerLIZLLL.getClass();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next != null) {
                    prioritySerialTaskSchedulerLIZLLL.LJIILIIL.add(next);
                }
            }
        }
    }

    public final boolean LJ(ComposerBeauty beautyBean, boolean z) {
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        if (4 == LIZJ(beautyBean, z)) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(BeautyDownloadManager beautyDownloadManager, C1392130mDo beautyDownload) {
        beautyDownloadManager.getClass();
        Intrinsics.checkNotNullParameter(beautyDownload, "beautyDownload");
        beautyDownloadManager.LIZLLL().LIZLLL(beautyDownload, null);
    }

    public final void LJII(C1392130mDo beautyDownload, C1FSY<C1392130mDo, Void> callback) {
        Intrinsics.checkNotNullParameter(beautyDownload, "beautyDownload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PrioritySerialTaskScheduler.LJIIIIZZ(LIZLLL(), beautyDownload, callback);
    }

    public final int LIZJ(ComposerBeauty beautyBean, boolean z) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        if (C1393170mFU.LJIIJJI(beautyBean.getEffect().getEffectId()) >= 0) {
            synchronized (this) {
                zAreEqual = Intrinsics.areEqual(this.LIZIZ.get(beautyBean.getEffect().getEffectId()), Boolean.TRUE);
            }
            if (!zAreEqual) {
                if (z) {
                    if (!StringsKt__StringsKt.isBlank(beautyBean.getEffect().getUnzipPath())) {
                        FileManager fileManager = FileManager.LIZ;
                        String unzipPath = beautyBean.getEffect().getUnzipPath();
                        fileManager.getClass();
                        if (FileManager.LIZLLL(unzipPath)) {
                            return 4;
                        }
                    }
                } else if (this.LIZ.LJIJJ(beautyBean.getEffect())) {
                    LIZ(beautyBean);
                    return 4;
                }
                if (!LIZLLL().LJI(new C1392130mDo(beautyBean)) && !LIZLLL().LJFF(new C1392130mDo(beautyBean))) {
                    return 2;
                }
                return 8;
            }
            return 4;
        }
        return 4;
    }
}
