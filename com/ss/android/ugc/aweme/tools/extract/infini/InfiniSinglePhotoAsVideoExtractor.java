package com.ss.android.ugc.aweme.tools.extract.infini;

import X.C0TRS;
import X.C751570TTk;
import X.InterfaceC732090Sgu;
import android.app.Application;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSinglePhotoAsVideoExtractor extends InfiniBaseExtractor {
    public final Lazy LJIIIIZZ;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_movie";
    }

    public final ArrayList<String> LJJ() {
        return (ArrayList) this.LJIIIIZZ.getValue();
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        List<InterfaceC732090Sgu> listLLJ = ((PackEditor) CollectionsKt___CollectionsKt.first((List) LJIILL())).LJIIJ().LLJ();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC732090Sgu interfaceC732090Sgu : listLLJ) {
            if (!linkedHashSet.contains(interfaceC732090Sgu.getResourceInfo().getFirst())) {
                linkedHashSet.add(interfaceC732090Sgu.getResourceInfo().getFirst());
                C0TRS c0trs = new C0TRS();
                c0trs.LIZ = interfaceC732090Sgu.getResourceInfo().getFirst();
                interfaceC732090Sgu.LJJIJ().getStartTimeInTrack();
                c0trs.LIZIZ = interfaceC732090Sgu.LJJIJ().getTrimDuration();
                arrayList.add(c0trs);
            }
        }
        LJIL();
        List listLIZ = C751570TTk.LIZ(LJJ());
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        arrayList2.addAll(listLIZ);
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.infini.InfiniSinglePhotoAsVideoExtractor.LJIIIZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.extract.infini.InfiniSinglePhotoAsVideoExtractor.LJIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSinglePhotoAsVideoExtractor(Application application, CreationData creationData) {
        super(application, creationData);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(959));
        this.LIZLLL = 10;
    }
}
