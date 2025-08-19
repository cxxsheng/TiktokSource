package kotlin.jvm.internal;

import X.AbstractC567930M9c;
import X.C0M9M;
import X.C0MAW;
import X.C2376091Ht6;
import androidx.collection.RenamedArraySet;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.api.MimeType;
import com.bytedance.creativex.mediaimport.repository.api.QueryParamFunctionsKt;
import com.bytedance.creativex.mediaimport.repository.api.UnaryOperator;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultQueryParamsKt;
import com.ss.android.ugc.aweme.album.repo.MediaRepoManager;
import com.ss.android.ugc.aweme.album.repo.QueryMediaTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class ALambdaS59S0010000_13 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0010000_13 aLambdaS59S0010000_13) {
        QueryMediaTypes queryMediaTypes = MediaRepoManager.e;
        return MediaRepoManager.Companion.LIZIZ(aLambdaS59S0010000_13.z0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0010000_13 aLambdaS59S0010000_13) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = aLambdaS59S0010000_13.z0;
        AbstractC567930M9c abstractC567930M9cLIZ = null;
        if (z) {
            if (linkedHashSet.isEmpty()) {
                return (C0M9M) DefaultQueryParamsKt.LIZIZ.getValue();
            }
            MimeType.Companion.getClass();
            RenamedArraySet renamedArraySetLIZ = C2376091Ht6.LIZ(true);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(renamedArraySetLIZ, 10));
            Iterator it = renamedArraySetLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(((MimeType) it.next()).getMimeType());
            }
            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
            mutableSet.addAll(linkedHashSet);
            for (String str : mutableSet) {
                if (abstractC567930M9cLIZ != null) {
                    abstractC567930M9cLIZ = C0MAW.LIZ(abstractC567930M9cLIZ, QueryParamFunctionsKt.mimeType(str, UnaryOperator.EQUAL));
                } else {
                    abstractC567930M9cLIZ = QueryParamFunctionsKt.mimeType(str, UnaryOperator.EQUAL);
                }
            }
            return new C0M9M(MediaType.IMAGE, DefaultQueryParamsKt.LIZIZ(), abstractC567930M9cLIZ, ((C0M9M) DefaultQueryParamsKt.LIZIZ.getValue()).LIZLLL);
        }
        if (!z) {
            if (linkedHashSet.isEmpty()) {
                return DefaultQueryParamsKt.LIZ();
            }
            MimeType.Companion.getClass();
            RenamedArraySet renamedArraySetLIZ2 = C2376091Ht6.LIZ(false);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(renamedArraySetLIZ2, 10));
            Iterator it2 = renamedArraySetLIZ2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((MimeType) it2.next()).getMimeType());
            }
            Set<String> mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
            mutableSet2.addAll(linkedHashSet);
            for (String str2 : mutableSet2) {
                if (abstractC567930M9cLIZ != null) {
                    abstractC567930M9cLIZ = C0MAW.LIZ(abstractC567930M9cLIZ, QueryParamFunctionsKt.mimeType(str2, UnaryOperator.EQUAL));
                } else {
                    abstractC567930M9cLIZ = QueryParamFunctionsKt.mimeType(str2, UnaryOperator.EQUAL);
                }
            }
            return new C0M9M(MediaType.IMAGE, DefaultQueryParamsKt.LIZIZ(), abstractC567930M9cLIZ, DefaultQueryParamsKt.LIZ().LIZLLL);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0010000_13(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
