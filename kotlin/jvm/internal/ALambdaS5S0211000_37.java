package kotlin.jvm.internal;

import X.C1898100zNt;
import X.C1898240zO7;
import X.C1898250zO8;
import X.C1898260zO9;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessUIComponent;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS5S0211000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0211000_37 aLambdaS5S0211000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898260zO9.LIZ(postState, false, null, new C1898240zO7((ChapterDetail) aLambdaS5S0211000_37.l0, aLambdaS5S0211000_37.i3, Boolean.valueOf(aLambdaS5S0211000_37.z2), C1898100zNt.LIZ((ChapterDetail) aLambdaS5S0211000_37.l0, ((ChapterDetailProcessUIComponent) aLambdaS5S0211000_37.l1).s0())), null, null, false, null, 247);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0211000_37 aLambdaS5S0211000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        C1898240zO7 c1898240zO7 = new C1898240zO7((ChapterDetail) aLambdaS5S0211000_37.l0, aLambdaS5S0211000_37.i3, Boolean.valueOf(aLambdaS5S0211000_37.z2), C1898100zNt.LIZ((ChapterDetail) aLambdaS5S0211000_37.l0, ((ChapterProcessUIComponent) aLambdaS5S0211000_37.l1).s0()));
        List<ChapterDetail> listLJIIIZ = ((ChapterProcessUIComponent) aLambdaS5S0211000_37.l1).t0().LJIIIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
        Iterator<T> it = listLJIIIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ChapterDetail) it.next()).getTimestamp()));
        }
        return C1898250zO8.LIZ(postState, false, arrayList, null, c1898240zO7, null, null, false, null, 3963);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0211000_37(ChapterDetail chapterDetail, int i, boolean z, ChapterProcessUIComponent chapterProcessUIComponent, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = chapterDetail;
        this.i3 = i;
        this.z2 = z;
        this.l1 = chapterProcessUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0211000_37(ChapterDetail chapterDetail, int i, boolean z, ChapterDetailProcessUIComponent chapterDetailProcessUIComponent, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = chapterDetail;
        this.i3 = i;
        this.z2 = z;
        this.l1 = chapterDetailProcessUIComponent;
    }
}
