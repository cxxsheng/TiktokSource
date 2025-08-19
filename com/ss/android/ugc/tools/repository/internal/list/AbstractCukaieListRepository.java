package com.ss.android.ugc.tools.repository.internal.list;

import X.C1354750lFW;
import X.C1354800lFb;
import X.C1357290lJc;
import X.C416230GDq;
import X.InterfaceC1354230lEg;
import X.InterfaceC1354250lEi;
import X.InterfaceC413950G4w;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class AbstractCukaieListRepository<CATEGORY, DOWNLOAD_EVENT> implements InterfaceC1354230lEg<CATEGORY, DOWNLOAD_EVENT> {
    public final InterfaceC413950G4w LIZ;
    public final InterfaceC1354250lEi<Effect> LIZIZ;
    public final ConcurrentHashMap<String, CATEGORY> LIZJ;

    public final ConcurrentHashMap<String, CATEGORY> getCategoryMap() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1354230lEg
    public final ICukaieRawDataFixedIterator<Effect, CategoryEffectModel> LIZIZ(C1354750lFW listMeta) {
        Intrinsics.checkNotNullParameter(listMeta, "listMeta");
        return this.LIZIZ.LIZ(listMeta);
    }

    public AbstractCukaieListRepository(InterfaceC413950G4w listMetaFetcher, C1354800lFb panelFetcher, C416230GDq listIterableSource, C1357290lJc stateFetcher) {
        Intrinsics.checkNotNullParameter(listMetaFetcher, "listMetaFetcher");
        Intrinsics.checkNotNullParameter(panelFetcher, "panelFetcher");
        Intrinsics.checkNotNullParameter(listIterableSource, "listIterableSource");
        Intrinsics.checkNotNullParameter(stateFetcher, "stateFetcher");
        this.LIZ = listMetaFetcher;
        this.LIZIZ = listIterableSource;
        this.LIZJ = new ConcurrentHashMap<>();
    }
}
