package com.ss.android.ugc.aweme.sticker.generic.repository;

import X.AbstractC413940G4v;
import X.C0G6P;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public interface IGenericEffectRepository {
    Observable<AbstractC413940G4v<?>> LJ();

    Observable<AbstractC413940G4v<?>> LJI();

    void LJII(C0G6P c0g6p);

    void LJIIIIZZ(int i, long j, String str);

    void LJIIIZ();

    void LJIIJ(String str);

    Observable<AbstractC413940G4v<?>> LJIIJJI();

    Observable<Pair<String, AbstractC413940G4v<?>>> LJIIL();

    void LJIILIIL();

    void LJIILJJIL(GenericEffectPanelModel genericEffectPanelModel, boolean z, Function1<? super CKTemplateUpdateFavoriteData, Unit> function1, Function1<? super ExceptionResult, Unit> function12);

    Observable<AbstractC413940G4v<?>> LJIILL();

    Observable<AbstractC413940G4v<?>> LJIILLIIL();

    void LJIIZILJ(String str);

    void dispose();

    void setHotGategoryList(boolean z, List<? extends GenericEffectPanelModel> list);

    void setPanelInfoList(String str, List<? extends GenericEffectPanelModel> list);

    void setSearchResultList(GenericEffectSearchModel genericEffectSearchModel);
}
