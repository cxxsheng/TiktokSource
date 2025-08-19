package com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.album;

import X.C1875260yn3;
import X.C2268221DjV;
import X.C756170Tee;
import X.InterfaceC1875210ymy;
import X.InterfaceC1875220ymz;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AlbumAutoFilmDataRepo {
    public final List<C756170Tee> LIZ;
    public final C1875260yn3 LIZIZ;
    public final Lazy LIZJ;

    public AlbumAutoFilmDataRepo(List<C756170Tee> data, C1875260yn3 requestModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        this.LIZ = data;
        this.LIZIZ = requestModel;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 36));
    }

    public final void LIZ(FragmentActivity activity, final AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob, final Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(albumAutoFilmPerformanceMob, "albumAutoFilmPerformanceMob");
        Intrinsics.checkNotNullParameter(callback, "callback");
        albumAutoFilmPerformanceMob.setTimestampStartListAllStart(System.currentTimeMillis());
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJ((ArrayList) this.LIZJ.getValue(), this.LIZIZ, new InterfaceC1875220ymz() { // from class: X.0yo6
            @Override // X.InterfaceC1875150yms
            public final void LIZIZ() {
                albumAutoFilmPerformanceMob.setTimestampStartFetchListFeatureStart(System.currentTimeMillis());
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanel onAllAssetsExtractStart");
            }

            @Override // X.InterfaceC1875210ymy
            public final void LIZJ() {
                albumAutoFilmPerformanceMob.setTimestampStartFetchListStart(System.currentTimeMillis());
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanel onRecommendRequestStart");
            }

            @Override // X.InterfaceC1875150yms
            public final void onCancel() {
                callback.invoke(new C1875930yo8(2, "cancel..", 0, new ArrayList(), (ArrayList) this.LIZJ.getValue()));
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanel onCancel");
            }

            @Override // X.InterfaceC1875150yms
            public final void LIZLLL(List<MaterialFeatureBean> featureList) {
                Intrinsics.checkNotNullParameter(featureList, "featureList");
                albumAutoFilmPerformanceMob.setTimestampStartFetchListFeatureEnd(System.currentTimeMillis());
                albumAutoFilmPerformanceMob.setGenericFeatureMobParams(C1875580ynZ.LIZIZ(featureList));
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanel onAllAssetsExtractFinish");
            }

            @Override // X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                List listEmptyList;
                C1875930yo8 c1875930yo8;
                Intrinsics.checkNotNullParameter(response, "response");
                albumAutoFilmPerformanceMob.setTimestampStartFetchListEnd(System.currentTimeMillis());
                albumAutoFilmPerformanceMob.setTimestampStartListAllEnd(System.currentTimeMillis());
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                if (data_map != null) {
                    listEmptyList = new ArrayList();
                    Iterator<Map.Entry<String, CKGenericTemplateRecommendList>> it = data_map.entrySet().iterator();
                    while (it.hasNext()) {
                        List<CKGenericTemplateModel> template = it.next().getValue().getTemplate();
                        if (template == null) {
                            template = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(listEmptyList, template);
                    }
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Function1<C1875930yo8, Unit> function1 = callback;
                if (listEmptyList.isEmpty()) {
                    c1875930yo8 = new C1875930yo8(0, "success, but data is zero", 0, CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList), (ArrayList) this.LIZJ.getValue());
                } else {
                    c1875930yo8 = new C1875930yo8(0, "success", 0, CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList), (ArrayList) this.LIZJ.getValue());
                }
                function1.invoke(c1875930yo8);
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanel onRecommendFinish");
            }

            @Override // X.InterfaceC1875150yms
            public final void LJ(Asset asset, boolean z) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanel onSingleExtractFinish");
            }

            @Override // X.InterfaceC1875150yms
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                Function1<C1875930yo8, Unit> function1 = callback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(errorMsg);
                function1.invoke(new C1875930yo8(1, StringBuilderCache.release(sb), i, new ArrayList(), (ArrayList) this.LIZJ.getValue()));
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanel onError");
            }
        });
    }

    public final void LIZIZ(List featureBeanList, FragmentActivity activity, String str, final AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob, final Function1 callback) {
        Intrinsics.checkNotNullParameter(featureBeanList, "featureBeanList");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(albumAutoFilmPerformanceMob, "albumAutoFilmPerformanceMob");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(featureBeanList, 10));
        Iterator it = featureBeanList.iterator();
        while (it.hasNext()) {
            arrayList.add(((MaterialFeatureBean) it.next()).getAsset());
        }
        InterfaceC1875210ymy interfaceC1875210ymy = new InterfaceC1875210ymy() { // from class: X.0yo7
            @Override // X.InterfaceC1875210ymy
            public final void LIZJ() {
                albumAutoFilmPerformanceMob.setTimestampStartFetchListStart(System.currentTimeMillis());
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanelWithFeatures onRecommendRequestStart");
            }

            @Override // X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                List listEmptyList;
                C1875930yo8 c1875930yo8;
                Intrinsics.checkNotNullParameter(response, "response");
                albumAutoFilmPerformanceMob.setTimestampStartFetchListEnd(System.currentTimeMillis());
                albumAutoFilmPerformanceMob.setTimestampStartListAllEnd(System.currentTimeMillis());
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                if (data_map != null) {
                    listEmptyList = new ArrayList();
                    Iterator<Map.Entry<String, CKGenericTemplateRecommendList>> it2 = data_map.entrySet().iterator();
                    while (it2.hasNext()) {
                        List<CKGenericTemplateModel> template = it2.next().getValue().getTemplate();
                        if (template == null) {
                            template = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(listEmptyList, template);
                    }
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Function1<C1875930yo8, Unit> function1 = callback;
                if (listEmptyList.isEmpty()) {
                    c1875930yo8 = new C1875930yo8(0, "success, but data is zero", 0, CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList), arrayList);
                } else {
                    c1875930yo8 = new C1875930yo8(0, "success", 0, CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList), arrayList);
                }
                function1.invoke(c1875930yo8);
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanelWithFeatures onRecommendFinish");
            }

            @Override // X.InterfaceC1875210ymy
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                Function1<C1875930yo8, Unit> function1 = callback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(errorMsg);
                function1.invoke(new C1875930yo8(1, StringBuilderCache.release(sb), i, new ArrayList(), arrayList));
                C545170LJo.LIZ("SmartVideoDataRepo fetchRecommendPanelWithFeatures onError");
            }
        };
        if (StringExtKt.isNotNullOrEmpty(str)) {
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            Intrinsics.checkNotNull(str);
            appGenericTemplateService.LJJI(str, this.LIZIZ, interfaceC1875210ymy);
            return;
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJIFFI(featureBeanList, this.LIZIZ, interfaceC1875210ymy);
    }
}
