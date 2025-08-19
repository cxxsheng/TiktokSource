package com.ss.android.ugc.aweme.favorites.ui.video.misc;

import X.InterfaceC553750Lgw;
import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FavoritesFolderDetailOperatorImpl implements IDetailPageOperatorService {
    public static volatile FavoritesFolderDetailOperatorImpl LIZ;

    public static FavoritesFolderDetailOperatorImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FavoritesFolderDetailOperatorImpl.class) {
                if (LIZ == null) {
                    LIZ = new FavoritesFolderDetailOperatorImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        HashMap<String, InterfaceC553750Lgw> map = new HashMap<>();
        InterfaceC553750Lgw interfaceC553750Lgw = new InterfaceC553750Lgw() { // from class: X.0LhG
            @Override // X.InterfaceC553750Lgw
            public final InterfaceC1351250l9s LIZ(FeedParam param, AbstractC1023460cdB<?, ?> abstractC1023460cdB, JediViewModel<?> jediViewModel) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (abstractC1023460cdB == null) {
                    return null;
                }
                return new C20213113wE(abstractC1023460cdB, param);
            }
        };
        map.put("folder_page", interfaceC553750Lgw);
        map.put("follow_folder_page", interfaceC553750Lgw);
        map.put("folder_other_page", interfaceC553750Lgw);
        return map;
    }
}
