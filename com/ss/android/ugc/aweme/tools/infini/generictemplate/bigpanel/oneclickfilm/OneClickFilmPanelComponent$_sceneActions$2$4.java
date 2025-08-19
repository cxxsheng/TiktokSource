package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import X.C708970Rki;
import X.C709000Rkl;
import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.generic.extension.GenericEffectDataManagerExtKt;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$4 extends FunctionReferenceImpl implements Function1<C709000Rkl<GenericEffectPanelModel>, Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$4(Object obj) {
        super(1, obj, OneClickFilmPanelComponent.class, "selectEffect", "selectEffect(Lcom/ss/android/ugc/aweme/sticker/view/internal/viewmodels/StickerSelectRequest;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C709000Rkl<GenericEffectPanelModel> c709000Rkl) {
        invoke2(c709000Rkl);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C709000Rkl<GenericEffectPanelModel> p0) {
        ?? EmptyList;
        Long id;
        Effect effect;
        Effect effect2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        oneClickFilmPanelComponent.getClass();
        Effect effect3 = GenericEffectPanelModelKt.getEffect(p0.LIZ);
        if (effect3 != null) {
            oneClickFilmPanelComponent.w = effect3;
            int i = p0.LIZIZ;
            RequestSource requestSource = RequestSource.UI_CLICK;
            String name = null;
            if (p0.LJFF) {
                int i2 = p0.LIZJ;
                int i3 = oneClickFilmPanelComponent.z0().getConfigure().LJ;
                List<GenericEffectCategoryModel> categoryList = oneClickFilmPanelComponent.z0().getCategoryList();
                if (categoryList == null) {
                    categoryList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (i2 > 0 && categoryList.size() > i2 && (id = categoryList.get(i2).getId()) != null) {
                    List<GenericEffectPanelModel> panelListInfo = oneClickFilmPanelComponent.z0().getPanelListInfo(String.valueOf(id.longValue()));
                    if (panelListInfo != null && !panelListInfo.isEmpty()) {
                        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(oneClickFilmPanelComponent, 552);
                        if (i3 == 1) {
                            GenericEffectPanelModel genericEffectPanelModelFindFirstNotDownload = GenericEffectDataManagerExtKt.findFirstNotDownload(oneClickFilmPanelComponent.z0(), panelListInfo, i, aLambdaS920S0100000_36);
                            if (genericEffectPanelModelFindFirstNotDownload != null) {
                                effect2 = GenericEffectPanelModelKt.getEffect(genericEffectPanelModelFindFirstNotDownload);
                            } else {
                                effect2 = null;
                            }
                            EmptyList = CollectionsKt__CollectionsJVMKt.listOf(effect2);
                        } else {
                            List<GenericEffectPanelModel> listFindNextNCountNotDownload = GenericEffectDataManagerExtKt.findNextNCountNotDownload(oneClickFilmPanelComponent.z0(), panelListInfo, i, i3, aLambdaS920S0100000_36);
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFindNextNCountNotDownload, 10));
                            for (GenericEffectPanelModel genericEffectPanelModel : listFindNextNCountNotDownload) {
                                if (genericEffectPanelModel != null) {
                                    effect = GenericEffectPanelModelKt.getEffect(genericEffectPanelModel);
                                } else {
                                    effect = null;
                                }
                                EmptyList.add(effect);
                            }
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Bundle bundle = p0.LJI;
            int i4 = p0.LIZJ;
            GenericEffectCategoryModel currentCategoryModel = oneClickFilmPanelComponent.z0().getCurrentCategoryModel();
            if (currentCategoryModel != null) {
                name = currentCategoryModel.getName();
            }
            oneClickFilmPanelComponent.u0(effect3, C708970Rki.LIZIZ(effect3, i, requestSource, EmptyList, bundle, oneClickFilmPanelComponent.Z, p0.LJII, i4, name, true, false, false, null, 3584));
        }
    }
}
