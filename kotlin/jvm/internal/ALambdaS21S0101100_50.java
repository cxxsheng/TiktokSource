package kotlin.jvm.internal;

import X.C0G3E;
import X.C2315211Fd6;
import X.C2315741Fdx;
import X.InterfaceC2315761Fdz;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import com.ss.ugc.effectplatform.task.DownloadEffectTask;
import com.ss.ugc.effectplatform.task.DownloadInfoProviderEffectTask;
import com.ss.ugc.effectplatform.task.DownloadProviderEffectTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes47.dex */
public class ALambdaS21S0101100_50 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0101100_50 aLambdaS21S0101100_50) {
        C0G3E c0g3e;
        DownloadProviderEffectTask downloadProviderEffectTask = (DownloadProviderEffectTask) aLambdaS21S0101100_50.l0;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadProviderEffectTask.LJIIIZ.LJJJ.LIZ(downloadProviderEffectTask.LJIIJJI);
        if ((iEffectPlatformBaseListenerLIZ instanceof C0G3E) && (c0g3e = (C0G3E) iEffectPlatformBaseListenerLIZ) != null) {
            c0g3e.onProgress(((DownloadProviderEffectTask) aLambdaS21S0101100_50.l0).LJIIJ, aLambdaS21S0101100_50.i1, aLambdaS21S0101100_50.j2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0101100_50 aLambdaS21S0101100_50) {
        InterfaceC2315761Fdz interfaceC2315761Fdz;
        String strExpectedMd5;
        C2315211Fd6<InterfaceC2315761Fdz> c2315211Fd6;
        DownloadEffectTask downloadEffectTask = (DownloadEffectTask) aLambdaS21S0101100_50.l0;
        EffectDownloadManager effectDownloadManager = downloadEffectTask.LJIIJ.LJJIZ;
        Effect effect = downloadEffectTask.LJIIIZ;
        int i = aLambdaS21S0101100_50.i1;
        long j = aLambdaS21S0101100_50.j2;
        effectDownloadManager.getClass();
        if (effect != null && (strExpectedMd5 = EffectKt.expectedMd5(effect)) != null && (c2315211Fd6 = EffectDownloadManager.LIZJ.get(strExpectedMd5)) != null) {
            Iterator<InterfaceC2315761Fdz> it = c2315211Fd6.iterator();
            while (it.hasNext()) {
                it.next().onProgress(effect, i, j);
            }
        }
        DownloadEffectTask downloadEffectTask2 = (DownloadEffectTask) aLambdaS21S0101100_50.l0;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadEffectTask2.LJIIJ.LJJJ.LIZ(downloadEffectTask2.LJIIJJI);
        if ((iEffectPlatformBaseListenerLIZ instanceof InterfaceC2315761Fdz) && (interfaceC2315761Fdz = (InterfaceC2315761Fdz) iEffectPlatformBaseListenerLIZ) != null) {
            interfaceC2315761Fdz.onProgress(((DownloadEffectTask) aLambdaS21S0101100_50.l0).LJIIIZ, aLambdaS21S0101100_50.i1, aLambdaS21S0101100_50.j2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0101100_50 aLambdaS21S0101100_50) {
        C0G3E c0g3e;
        DownloadInfoProviderEffectTask downloadInfoProviderEffectTask = (DownloadInfoProviderEffectTask) aLambdaS21S0101100_50.l0;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadInfoProviderEffectTask.LJIIIZ.LJJJ.LIZ(downloadInfoProviderEffectTask.LJIIJJI);
        List mutableList = null;
        if ((iEffectPlatformBaseListenerLIZ instanceof C0G3E) && (c0g3e = (C0G3E) iEffectPlatformBaseListenerLIZ) != null) {
            c0g3e.onProgress(((DownloadInfoProviderEffectTask) aLambdaS21S0101100_50.l0).LJIIJ, aLambdaS21S0101100_50.i1, aLambdaS21S0101100_50.j2);
        }
        C2315741Fdx c2315741Fdx = DownloadInfoProviderEffectTask.LJIIL;
        DownloadInfoProviderEffectTask downloadInfoProviderEffectTask2 = (DownloadInfoProviderEffectTask) aLambdaS21S0101100_50.l0;
        c2315741Fdx.LIZ();
        try {
            ArrayList<C0G3E> arrayList = DownloadInfoProviderEffectTask.LJIILIIL.get(downloadInfoProviderEffectTask2.LJIIJ.getId());
            if (arrayList != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            }
            if (mutableList != null) {
                DownloadInfoProviderEffectTask downloadInfoProviderEffectTask3 = (DownloadInfoProviderEffectTask) aLambdaS21S0101100_50.l0;
                int i = aLambdaS21S0101100_50.i1;
                long j = aLambdaS21S0101100_50.j2;
                Iterator it = mutableList.iterator();
                while (it.hasNext()) {
                    ((C0G3E) it.next()).onProgress(downloadInfoProviderEffectTask3.LJIIJ, i, j);
                }
            }
            return Unit.INSTANCE;
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0101100_50(DownloadProviderEffectTask downloadProviderEffectTask, int i, long j, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = downloadProviderEffectTask;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0101100_50(DownloadInfoProviderEffectTask downloadInfoProviderEffectTask, int i, long j, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = downloadInfoProviderEffectTask;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0101100_50(DownloadEffectTask downloadEffectTask, int i, long j, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = downloadEffectTask;
        this.i1 = i;
        this.j2 = j;
    }
}
