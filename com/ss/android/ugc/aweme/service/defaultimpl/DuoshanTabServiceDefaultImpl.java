package com.ss.android.ugc.aweme.service.defaultimpl;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.service.IDuoshanTabService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class DuoshanTabServiceDefaultImpl implements IDuoshanTabService {
    public static volatile DuoshanTabServiceDefaultImpl LIZ;

    public static DuoshanTabServiceDefaultImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DuoshanTabServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuoshanTabServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanTabService
    public final boolean LIZIZ(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanTabService
    public final List<BaseComponent<ViewModel>> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
