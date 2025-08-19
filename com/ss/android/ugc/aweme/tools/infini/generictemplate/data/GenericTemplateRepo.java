package com.ss.android.ugc.aweme.tools.infini.generictemplate.data;

import X.C0T8Q;
import X.C0UCT;
import X.C0UCY;
import X.C0UCZ;
import X.C1098190eZi;
import X.C1875260yn3;
import X.C1875430ynK;
import X.C2268221DjV;
import X.C772670UCo;
import X.C772700UCr;
import X.InterfaceC1373650lk0;
import X.InterfaceC1875220ymz;
import X.InterfaceC1875680ynj;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.AlbumAutoFilmEditPanelNoneConfig;
import com.ss.android.ugc.aweme.property.SwitchTemplateNoRefreshPanel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.AlbumOneClickFilmSlideEnableSupportCancel;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.aweme.pixelplastic.GenericFeatureMobParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class GenericTemplateRepo implements C0UCZ {
    public ArrayList<Asset> LIZ;
    public final C1875260yn3 LIZIZ;
    public final CreationData LIZJ;
    public final InterfaceC1875680ynj LIZLLL;
    public final LifecycleOwner LJ;
    public final LiveData<C1875430ynK> LJFF;
    public final Function1<InterfaceC1373650lk0, C0UCY> LJI;
    public final Function0<Boolean> LJII;
    public final Function2<String, C1875260yn3, C1875260yn3> LJIIIIZZ;
    public final List<InterfaceC1373650lk0> LJIIIZ;
    public final MutableLiveData<CommonUiState> LJIIJ;
    public final MutableLiveData<C772670UCo> LJIIJJI;
    public InterfaceC1373650lk0 LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.C0UCZ
    public final MutableLiveData LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.C0UCZ
    public final MutableLiveData getDataSource() {
        return this.LJIIJJI;
    }

    @Override // X.C0UCZ
    public final void LJJ() {
        LJIIIIZZ(null);
    }

    public final String LJIIIZ() {
        return (String) this.LJIILIIL.getValue();
    }

    @Override // X.C0UCZ
    public final void LJFF() {
        this.LJIIJJI.setValue(new C772670UCo(new ArrayList(), false));
    }

    @Override // X.C0UCZ
    public final InterfaceC1373650lk0 LJ() {
        InterfaceC1373650lk0 next;
        Iterator<InterfaceC1373650lk0> it = this.LJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1373650lk0 interfaceC1373650lk0 = next;
        if (interfaceC1373650lk0 == null) {
            return C772700UCr.LIZ;
        }
        return interfaceC1373650lk0;
    }

    @Override // X.C0UCZ
    public final void LIZ(ArrayList<Asset> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }

    @Override // X.C0UCZ
    public final void LJI(InterfaceC1373650lk0 choose) {
        Intrinsics.checkNotNullParameter(choose, "choose");
        this.LJIIL = choose;
        if (((ArrayList) this.LJIIIZ).size() > 0) {
            LJII(choose, this.LJIIIZ);
            this.LJIIJJI.setValue(new C772670UCo(this.LJIIIZ, false));
        }
    }

    @Override // X.C0UCZ
    public final List<C0T8Q> LIZIZ(InterfaceC1373650lk0 choose) {
        Intrinsics.checkNotNullParameter(choose, "choose");
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC1373650lk0 interfaceC1373650lk0 = (InterfaceC1373650lk0) next;
            if (interfaceC1373650lk0.LIZIZ()) {
                i = i3;
            }
            if (Intrinsics.areEqual(interfaceC1373650lk0.getId(), choose.getId())) {
                interfaceC1373650lk0.LIZ(true);
                i2 = i3;
            } else {
                interfaceC1373650lk0.LIZ(false);
            }
            i3 = i4;
        }
        if (((Boolean) SwitchTemplateNoRefreshPanel.LIZ.getValue()).booleanValue()) {
            this.LJIIJJI.setValue(new C772670UCo(this.LJIIIZ, true));
        } else {
            this.LJIIJJI.setValue(new C772670UCo(this.LJIIIZ, false));
        }
        if (i != i2) {
            ArrayList arrayList = new ArrayList();
            InterfaceC1373650lk0 interfaceC1373650lk02 = (InterfaceC1373650lk0) CollectionsKt___CollectionsKt.getOrNull(this.LJIIIZ, i);
            if (interfaceC1373650lk02 != null) {
                arrayList.add(new C0T8Q(interfaceC1373650lk02, i));
            }
            InterfaceC1373650lk0 interfaceC1373650lk03 = (InterfaceC1373650lk0) CollectionsKt___CollectionsKt.getOrNull(this.LJIIIZ, i2);
            if (interfaceC1373650lk03 != null) {
                arrayList.add(new C0T8Q(interfaceC1373650lk03, i2));
            }
            return arrayList;
        }
        return null;
    }

    public final void LJIIJ(List<? extends InterfaceC1373650lk0> list) {
        C0UCY c0ucyInvoke;
        C0UCT c0uct;
        ArrayList arrayList = new ArrayList();
        if ((!CreationReviewerExtKt.LIZIZ(this.LIZJ) && !CreationReviewerExtKt.LLLILZJ(this.LIZJ)) || ((Boolean) AlbumAutoFilmEditPanelNoneConfig.LIZ.getValue()).booleanValue() || AlbumOneClickFilmSlideEnableSupportCancel.LIZ(this.LIZJ)) {
            arrayList.add(C772700UCr.LIZ);
        }
        arrayList.addAll(list);
        InterfaceC1373650lk0 interfaceC1373650lk0 = this.LJIIL;
        if (interfaceC1373650lk0 != null) {
            LJII(interfaceC1373650lk0, arrayList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1373650lk0 interfaceC1373650lk02 = (InterfaceC1373650lk0) it.next();
            Function1<InterfaceC1373650lk0, C0UCY> function1 = this.LJI;
            if (function1 != null && (c0ucyInvoke = function1.invoke(interfaceC1373650lk02)) != null) {
                interfaceC1373650lk02.LJFF(c0ucyInvoke.LIZJ);
                if ((interfaceC1373650lk02 instanceof C0UCT) && (c0uct = (C0UCT) interfaceC1373650lk02) != null) {
                    c0uct.LJFF = c0ucyInvoke.LIZLLL;
                    c0uct.LJI = c0ucyInvoke.LIZIZ;
                }
            }
        }
        ((ArrayList) this.LJIIIZ).clear();
        ((ArrayList) this.LJIIIZ).addAll(arrayList);
        this.LJIIJJI.setValue(new C772670UCo(arrayList, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, X.0yn3] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Object] */
    public final void LJIIIIZZ(String str) {
        Function2<String, C1875260yn3, C1875260yn3> function2;
        ?? Invoke;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[fetchRecommendPanel] musicId:");
        sb.append(str);
        sb.append(" dataStatus:");
        sb.append(this.LJIIJ.getValue());
        sb.append(" updateRequestModel = ");
        sb.append(this.LJIIIIZZ);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        CommonUiState value = this.LJIIJ.getValue();
        CommonUiState commonUiState = CommonUiState.LOADING;
        if (value == commonUiState) {
            return;
        }
        this.LJIIJ.setValue(commonUiState);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fetchRecommendPanel start ");
        sb2.append(this.LIZIZ.LIZIZ.LIZ);
        ToolsLogUtil.d(c1098190eZi, "GenericTemplateRepo", StringBuilderCache.release(sb2));
        StringBuilder sb3 = new StringBuilder("fetchRecommendPanel materials = ");
        sb3.append(this.LIZ.size());
        sb3.append(' ');
        ArrayList<Asset> arrayList = this.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<Asset> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getLocalId());
        }
        sb3.append(arrayList2);
        sb3.append(' ');
        ToolsLogUtil.d(c1098190eZi, "GenericTemplateRepo", sb3.toString());
        this.LIZLLL.LIZIZ(this.LIZ);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.LIZIZ;
        C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[fetchRecommendPanel] musicId:");
        sb4.append(str);
        ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb4));
        if (str != null && (function2 = this.LJIIIIZZ) != null && (Invoke = function2.invoke(str, this.LIZIZ)) != 0) {
            objectRef.element = Invoke;
        }
        ToolsLogUtil.d(c1098190eZi2, "[fetchRecommendPanel] " + ((C1875260yn3) objectRef.element).LIZIZ.LIZ + " music_id_list:" + ((C1875260yn3) objectRef.element).LIZIZ.LJFF.get("music_id_list"));
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJ(this.LIZ, (C1875260yn3) objectRef.element, new InterfaceC1875220ymz() { // from class: X.0ynp
            public final long LIZ = System.currentTimeMillis();
            public long LIZIZ;
            public GenericFeatureMobParams LIZJ;

            @Override // X.InterfaceC1875150yms
            public final void LIZIZ() {
                C1098190eZi c1098190eZi3 = C1098190eZi.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetchRecommendPanel ");
                sb5.append(objectRef.element.LIZIZ.LIZ);
                sb5.append(" onAllAssetsExtractStart");
                ToolsLogUtil.d(c1098190eZi3, "GenericTemplateRepo", StringBuilderCache.release(sb5));
            }

            @Override // X.InterfaceC1875210ymy
            public final void LIZJ() {
                C1098190eZi c1098190eZi3 = C1098190eZi.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetchRecommendPanel ");
                sb5.append(objectRef.element.LIZIZ.LIZ);
                sb5.append(" onRecommendRequestStart");
                ToolsLogUtil.d(c1098190eZi3, "GenericTemplateRepo", StringBuilderCache.release(sb5));
            }

            @Override // X.InterfaceC1875150yms
            public final void onCancel() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.LJIIJ.setValue(CommonUiState.ERROR);
                C1098190eZi c1098190eZi3 = C1098190eZi.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetchRecommendPanel ");
                sb5.append(objectRef.element.LIZIZ.LIZ);
                sb5.append(" cancel");
                ToolsLogUtil.w(c1098190eZi3, "GenericTemplateRepo", StringBuilderCache.release(sb5));
                long j = this.LIZIZ;
                long j2 = this.LIZ;
                EditSlideGenericPerfMonitor.LJIIIIZZ(j - j2, jCurrentTimeMillis - j2, this.LJIIIZ(), false, 0, this.LIZJ, MaterialFeatureSource.Preset, null, "fetch list on cancel");
            }

            @Override // X.InterfaceC1875150yms
            public final void LIZLLL(List<MaterialFeatureBean> featureList) {
                Intrinsics.checkNotNullParameter(featureList, "featureList");
                C1098190eZi c1098190eZi3 = C1098190eZi.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetchRecommendPanel ");
                sb5.append(objectRef.element.LIZIZ.LIZ);
                sb5.append(" onAllAssetsExtractFinish");
                ToolsLogUtil.d(c1098190eZi3, "GenericTemplateRepo", StringBuilderCache.release(sb5));
                this.LIZIZ = System.currentTimeMillis();
                this.LIZJ = C1875580ynZ.LIZIZ(featureList);
                this.LIZLLL.LIZ(featureList);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.tools.infini.generictemplate.data.GenericTemplateRepo] */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.util.List] */
            /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
            @Override // X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                ?? EmptyList;
                CommonUiState commonUiState2;
                Intrinsics.checkNotNullParameter(response, "response");
                long jCurrentTimeMillis = System.currentTimeMillis();
                ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplateRepo", "fetchRecommendList onRecommendFinish");
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                if (data_map != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<Map.Entry<String, CKGenericTemplateRecommendList>> it2 = data_map.entrySet().iterator();
                    while (it2.hasNext()) {
                        List<CKGenericTemplateModel> template = it2.next().getValue().getTemplate();
                        if (template == null) {
                            template = CollectionsKt__CollectionsKt.emptyList();
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList3, template);
                    }
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        EmptyList.add(new C0UCT((CKGenericTemplateModel) it3.next()));
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                int size = EmptyList.size();
                long j = this.LIZIZ;
                long j2 = this.LIZ;
                EditSlideGenericPerfMonitor.LJIIIIZZ(j - j2, jCurrentTimeMillis - j2, this.LJIIIZ(), true, size, this.LIZJ, MaterialFeatureSource.Preset, null, null);
                MutableLiveData<CommonUiState> mutableLiveData = this.LJIIJ;
                if (!EmptyList.isEmpty()) {
                    this.LJIIJ(EmptyList);
                    commonUiState2 = CommonUiState.NONE;
                } else {
                    commonUiState2 = CommonUiState.EMPTY;
                }
                mutableLiveData.setValue(commonUiState2);
            }

            @Override // X.InterfaceC1875150yms
            public final void LJ(Asset asset, boolean z) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                C1098190eZi c1098190eZi3 = C1098190eZi.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetchRecommendPanel onExtractFinish: asset=");
                sb5.append(asset.getResourcePath());
                sb5.append(" fromCache=");
                sb5.append(z);
                ToolsLogUtil.d(c1098190eZi3, "GenericTemplateRepo", StringBuilderCache.release(sb5));
            }

            @Override // X.InterfaceC1875150yms
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.LJIIJ.setValue(CommonUiState.ERROR);
                C1098190eZi c1098190eZi3 = C1098190eZi.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetchRecommendPanel ");
                sb5.append(objectRef.element.LIZIZ.LIZ);
                sb5.append(" onError: errorCode=");
                sb5.append(i);
                sb5.append(", errorMsg=");
                sb5.append(errorMsg);
                ToolsLogUtil.e(c1098190eZi3, "GenericTemplateRepo", StringBuilderCache.release(sb5));
                long j = this.LIZIZ;
                long j2 = this.LIZ;
                EditSlideGenericPerfMonitor.LJIIIIZZ(j - j2, jCurrentTimeMillis - j2, this.LJIIIZ(), false, 0, this.LIZJ, MaterialFeatureSource.Preset, Integer.valueOf(i), errorMsg);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021a  */
    @Override // X.C0UCZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.MutableLiveData LIZJ(final java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.data.GenericTemplateRepo.LIZJ(java.lang.String):androidx.lifecycle.MutableLiveData");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        r2 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.InterfaceC1373650lk0 r5, java.util.List r6) {
        /*
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r6)
            boolean r4 = r0 instanceof X.C772700UCr
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto L36
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L36
        L10:
            r0 = r6
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r4, r5)
        L16:
            java.util.Iterator r3 = r6.iterator()
        L1a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r2 = r3.next()
            X.0lk0 r2 = (X.InterfaceC1373650lk0) r2
            java.lang.String r1 = r2.getId()
            java.lang.String r0 = r5.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2.LIZ(r0)
            goto L1a
        L36:
            java.util.Iterator r2 = r6.iterator()
        L3a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L10
            java.lang.Object r0 = r2.next()
            X.0lk0 r0 = (X.InterfaceC1373650lk0) r0
            java.lang.String r1 = r0.getId()
            java.lang.String r0 = r5.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3a
            java.util.Iterator r3 = r6.iterator()
        L58:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0lk0 r0 = (X.InterfaceC1373650lk0) r0
            java.lang.String r1 = r0.getId()
            java.lang.String r0 = r5.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L58
            if (r2 != 0) goto L76
        L75:
            r2 = r5
        L76:
            kotlin.jvm.internal.ALambdaS913S0100000_29 r1 = new kotlin.jvm.internal.ALambdaS913S0100000_29
            r0 = 884(0x374, float:1.239E-42)
            r1.<init>(r5, r0)
            kotlin.collections.CollectionsKt.removeAll(r6, r1)
            r0 = r6
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r4, r2)
            goto L16
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.data.GenericTemplateRepo.LJII(X.0lk0, java.util.List):void");
    }

    public GenericTemplateRepo(ArrayList materials, C1875260yn3 requestModel, CreationData creationData, InterfaceC1875680ynj action, LogicComponent lifecycleOwner, LiveData liveData, Function1 function1, Function0 function0, Function2 function2) {
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = materials;
        this.LIZIZ = requestModel;
        this.LIZJ = creationData;
        this.LIZLLL = action;
        this.LJ = lifecycleOwner;
        this.LJFF = liveData;
        this.LJI = function1;
        this.LJII = function0;
        this.LJIIIIZZ = function2;
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new MutableLiveData<>();
        this.LJIIJJI = new MutableLiveData<>();
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 457));
    }
}
