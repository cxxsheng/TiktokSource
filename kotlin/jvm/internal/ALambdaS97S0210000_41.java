package kotlin.jvm.internal;

import X.AnonymousClass1561;
import X.C20460314v0;
import X.C20461214v9;
import android.os.SystemClock;
import com.bytedance.im.core.label.LabelManager;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS97S0210000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS97S0210000_41 aLambdaS97S0210000_41) {
        return Integer.valueOf(((LabelManager) aLambdaS97S0210000_41.l1).getIMConversationDaoDelegate().o((List) aLambdaS97S0210000_41.l0, aLambdaS97S0210000_41.z2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS97S0210000_41 aLambdaS97S0210000_41) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        GeneralNoticeCacheManager generalNoticeCacheManager = (GeneralNoticeCacheManager) aLambdaS97S0210000_41.l1;
        List list = (List) aLambdaS97S0210000_41.l0;
        boolean z = aLambdaS97S0210000_41.z2;
        synchronized (generalNoticeCacheManager) {
            Set<Integer> set = GeneralNoticeDiskCache.LIZIZ;
            Intrinsics.checkNotNullParameter(list, "<this>");
            AFLambdaS399S0000000_41 aFLambdaS399S0000000_41 = AFLambdaS399S0000000_41.get$arr$(74);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Boolean) aFLambdaS399S0000000_41.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            AFLambdaS399S0000000_41 aFLambdaS399S0000000_412 = AFLambdaS399S0000000_41.get$arr$(75);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((Boolean) aFLambdaS399S0000000_412.invoke(next)).booleanValue()) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                AnonymousClass1561 anonymousClass1561 = (AnonymousClass1561) it2.next();
                C20460314v0 c20460314v0 = C20460314v0.LJIIIIZZ;
                C20460314v0 c20460314v0LIZJ = C20461214v9.LIZJ(anonymousClass1561.LJ(), anonymousClass1561);
                if (c20460314v0LIZJ != null) {
                    arrayList3.add(c20460314v0LIZJ);
                }
            }
            if (z) {
                generalNoticeCacheManager.LIZIZ().LIZ.getWritableDatabase().delete("GENERAL_NOTICE", null, null);
                generalNoticeCacheManager.LIZJ().LIZ.clear();
            }
            generalNoticeCacheManager.LJ(jElapsedRealtime, arrayList3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0210000_41(GeneralNoticeCacheManager generalNoticeCacheManager, GeneralNoticeCacheManager generalNoticeCacheManager2, List<AnonymousClass1561> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = generalNoticeCacheManager;
        this.l0 = generalNoticeCacheManager2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS97S0210000_41(LabelManager labelManager, LabelManager labelManager2, List<String> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = labelManager;
        this.l0 = labelManager2;
        this.z2 = list;
    }
}
