package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask;

import X.C0R93;
import X.C0REJ;
import X.C0REL;
import X.C0T42;
import X.C1748690vUu;
import X.C1875200ymx;
import X.C1875260yn3;
import X.C1875430ynK;
import X.C1875790ynu;
import X.C2268221DjV;
import X.C541840L6t;
import X.InterfaceC771310U7i;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.utils.FunExtKt;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RecommendListFetchNodeTask extends C0REJ {
    public final String a;
    public final Creation b;
    public final C0REL c;
    public final CreationData d;
    public final Lazy e;
    public InterfaceC771310U7i f;

    @Override // X.C0REJ
    public final void LIZLLL(C0T42 args) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC771310U7i)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC771310U7i) {
            obj = next;
        }
        this.f = (InterfaceC771310U7i) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0ymx, X.0ynu] */
    @Override // X.C0REJ, X.AbstractC753930Tb2
    public final void LIZJ(final C0T42 args, C0R93 nodeCallback) {
        Object next;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        super.LIZJ(args, nodeCallback);
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C1875430ynK) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C1875430ynK)) {
            next = null;
        }
        final C1875430ynK c1875430ynK = (C1875430ynK) next;
        if (c1875430ynK != null) {
            FunExtKt.LIZIZ(c1875430ynK, (C1875260yn3) this.e.getValue());
        }
        final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
        ?? r4 = new C1875200ymx() { // from class: X.0ynu
            @Override // X.C1875200ymx, X.InterfaceC1875210ymy
            public final void LIZJ() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
            @Override // X.C1875200ymx, X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                Object obj;
                Object next2;
                boolean z;
                List listEmptyList;
                ?? EmptyList;
                List<MaterialFeatureBean> list;
                ?? EmptyList2;
                Intrinsics.checkNotNullParameter(response, "response");
                Iterator it2 = args.LIZ.iterator();
                while (true) {
                    obj = null;
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof C405850Foy) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (next2 instanceof C405850Foy) {
                    obj = next2;
                }
                C405850Foy c405850Foy = (C405850Foy) obj;
                if (c405850Foy != null && c405850Foy.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                if (data_map != null) {
                    listEmptyList = new ArrayList();
                    Iterator<Map.Entry<String, CKGenericTemplateRecommendList>> it3 = data_map.entrySet().iterator();
                    while (it3.hasNext()) {
                        List<CKGenericTemplateModel> template = it3.next().getValue().getTemplate();
                        if (template == null) {
                            template = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(listEmptyList, template);
                    }
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (z) {
                    this.getClass();
                    if (listEmptyList != null) {
                        EmptyList2 = new ArrayList();
                        boolean z2 = false;
                        for (Object obj2 : listEmptyList) {
                            if (z2) {
                                EmptyList2.add(obj2);
                            } else {
                                CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) obj2;
                                Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
                                List<PixelRequireMaterial> listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(cKGenericTemplateModel, false);
                                if (listLIZJ != null && !listLIZJ.isEmpty() && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
                                    Iterator it4 = listLIZJ.iterator();
                                    while (it4.hasNext()) {
                                        if (((PixelRequireMaterial) it4.next()).isAigc()) {
                                            break;
                                        }
                                    }
                                }
                                EmptyList2.add(obj2);
                                z2 = true;
                            }
                        }
                    } else {
                        EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    listEmptyList = EmptyList2;
                }
                if (!listEmptyList.isEmpty()) {
                    C1875430ynK c1875430ynK2 = c1875430ynK;
                    if (c1875430ynK2 != null && (list = c1875430ynK2.LIZIZ) != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            EmptyList.add(((MaterialFeatureBean) it5.next()).getAsset());
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C1875800ynv c1875800ynv = new C1875800ynv(listEmptyList, EmptyList);
                    InterfaceC771310U7i interfaceC771310U7i = this.f;
                    if (interfaceC771310U7i != null) {
                        interfaceC771310U7i.LIZLLL(c1875800ynv);
                    }
                    startNodeCallback.LIZIZ(c1875800ynv, false);
                    return;
                }
                startNodeCallback.LIZJ(-5, new Exception("recommend list fetch data is empty"));
            }

            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                startNodeCallback.LIZJ(i, new Exception(errorMsg));
            }
        };
        if (c1875430ynK != null) {
            if (c1875430ynK.LIZ) {
                LJ(c1875430ynK.LIZJ, c1875430ynK.LIZIZ, r4);
                return;
            } else if (StringExtKt.isNotNullOrEmpty(c1875430ynK.LIZJ) || C1748690vUu.LIZIZ(c1875430ynK.LIZIZ)) {
                LJ(c1875430ynK.LIZJ, c1875430ynK.LIZIZ, r4);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (MediaModel mediaModel : this.c.LIZ) {
            Asset assetLIZ = C541840L6t.LIZ(mediaModel.getFileLocalUriPath(), mediaModel.getFileLocalUriPath(), null, null, 28);
            assetLIZ.setIsUploadType(true);
            arrayList.add(assetLIZ);
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJIL(arrayList, (C1875260yn3) this.e.getValue(), r4);
    }

    public final void LJ(String str, List list, C1875790ynu c1875790ynu) {
        if (StringExtKt.isNotNullOrEmpty(str)) {
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            Intrinsics.checkNotNull(str);
            appGenericTemplateService.LJJI(str, (C1875260yn3) this.e.getValue(), c1875790ynu);
            return;
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJIFFI(list, (C1875260yn3) this.e.getValue(), c1875790ynu);
    }

    public RecommendListFetchNodeTask(String str, Creation creation, C0REL materials, CreationData creationData) {
        Intrinsics.checkNotNullParameter(materials, "materials");
        this.a = str;
        this.b = creation;
        this.c = materials;
        this.d = creationData;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 472));
    }
}
