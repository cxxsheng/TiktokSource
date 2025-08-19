package com.ss.android.ugc.aweme.tools.cutsamemv;

import X.C424720GeJ;
import com.ss.android.ugc.aweme.services.NewMvItemService;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NewMvItemServiceImpl implements NewMvItemService {
    public static volatile NewMvItemServiceImpl LIZ;

    public static NewMvItemServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (NewMvItemServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NewMvItemServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.NewMvItemService
    public final NewMvItem toNewMvItem(MvEffect effect, List<String> urlPrefixList) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        return C424720GeJ.LIZJ(effect, urlPrefixList);
    }
}
