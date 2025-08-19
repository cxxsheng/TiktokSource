package com.ss.android.ugc.aweme.challenge.recommend;

import X.C18QV;
import X.C18QW;
import X.C18QY;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HashTagServiceImpl implements IHashTagService {
    public static volatile HashTagServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(284));

    public static HashTagServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (HashTagServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HashTagServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IHashTagService
    public final void LIZ(String hashTag, boolean z) {
        if (!TextUtils.isEmpty(hashTag)) {
            LocalHashTagDataSource localHashTagDataSource = (LocalHashTagDataSource) this.LIZ.getValue();
            Intrinsics.checkNotNull(hashTag);
            localHashTagDataSource.getClass();
            Intrinsics.checkNotNullParameter(hashTag, "hashTag");
            String strLIZIZ = localHashTagDataSource.LIZIZ();
            Lazy<LocalHashTagProvider> lazy = LocalHashTagDataSource.LJ;
            C18QY.LIZ().LJ(new C18QV(strLIZIZ, Boolean.valueOf(z)), new C18QW(hashTag, true));
            List<C18QW> listLIZ = C18QY.LIZ().LIZ(new C18QV(strLIZIZ, null));
            if (listLIZ.size() > localHashTagDataSource.LIZ) {
                LocalHashTagProvider localHashTagProviderLIZ = C18QY.LIZ();
                C18QV c18qv = new C18QV(strLIZIZ, null);
                C18QW data = listLIZ.get(listLIZ.size() - 1);
                localHashTagProviderLIZ.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                List<C18QW> listLIZ2 = localHashTagProviderLIZ.LIZ(c18qv);
                if (listLIZ2.contains(data)) {
                    List<C18QW> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ2);
                    mutableList.remove(data);
                    String strLIZ = c18qv.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    localHashTagProviderLIZ.LIZLLL(strLIZ, mutableList);
                }
            }
        }
    }
}
