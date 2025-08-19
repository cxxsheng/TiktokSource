package com.bytedance.android.shopping.sku.common.function;

import X.C0DS8;
import X.C0E62;
import X.C0E6Y;
import X.C291590BOg;
import X.C337620D5h;
import X.C352950Dlq;
import X.C353130Dm8;
import X.C353150DmA;
import X.InterfaceC291580BOf;
import X.InterfaceC351700Djp;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.gallery2.opt.GalleryViewerV2;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.sku.common.data.SkuYataSpecFieldVO;
import com.bytedance.android.shopping.sku.common.data.SpecState;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonOnceInTimeHelper;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S2200000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SkuCommonPreviewImgFunction {
    public final IDisposableScope LIZ;
    public final Activity LIZIZ;
    public final InterfaceC291580BOf LIZJ;
    public final YaTaInstance LIZLLL;
    public final C0E62 LJ;
    public final View LJFF;
    public final Function1<Integer, Unit> LJI;
    public final InterfaceC351700Djp LJII;
    public final SkuCommonOnceInTimeHelper LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v53, types: [T, java.lang.String] */
    public final void LIZ() {
        Map<String, Object> mapEmptyMap;
        List list;
        Object obj;
        Object obj2;
        String str;
        Object obj3;
        String str2;
        Object obj4;
        String str3;
        Map map;
        Map map2;
        Map map3;
        Map map4;
        ?? selectedSpecItemId;
        C0E6Y c0e6y;
        SkuCommonLog.LIZJ("SkuCommonPreviewImgFunction", "doAction");
        List<C0E6Y> listLJIJ = this.LIZLLL.LJIJ("specs");
        if (listLJIJ == null || (c0e6y = (C0E6Y) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIJ)) == null || (mapEmptyMap = c0e6y.LJIILLIIL()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        SkuYataSpecFieldVO skuYataSpecFieldVOLIZ = C352950Dlq.LIZ(mapEmptyMap);
        final Map<String, C353150DmA> mapLJFF = skuYataSpecFieldVOLIZ.LJFF();
        Map<String, SpecState> mapLJII = skuYataSpecFieldVOLIZ.LJII();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        SpecState specState = mapLJII.get("0");
        if (specState != null && (selectedSpecItemId = specState.getSelectedSpecItemId()) != 0) {
            objectRef.element = selectedSpecItemId;
        }
        YaTaInstance yataInstance = this.LIZLLL;
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        final ArrayList arrayList = new ArrayList();
        Object objLJIIIIZZ = yataInstance.LJIIIIZZ("preview_img_list");
        Object obj5 = null;
        if ((objLJIIIIZZ instanceof List) && (list = (List) objLJIIIIZZ) != null) {
            for (Object obj6 : list) {
                boolean z = obj6 instanceof Map;
                if (z && (map4 = (Map) obj6) != null) {
                    obj = map4.get("img");
                } else {
                    obj = null;
                }
                if ((obj instanceof Map) && (map3 = (Map) obj) != null) {
                    obj2 = map3.get("url");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                if (z && (map2 = (Map) obj6) != null) {
                    obj3 = map2.get("spec_name");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof String) {
                    str2 = (String) obj3;
                } else {
                    str2 = null;
                }
                if (z && (map = (Map) obj6) != null) {
                    obj4 = map.get("spec_item_id");
                } else {
                    obj4 = null;
                }
                if (obj4 instanceof String) {
                    str3 = (String) obj4;
                } else {
                    str3 = null;
                }
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                if (str3 == null) {
                    str3 = "";
                }
                arrayList.add(new C353130Dm8(str, str2, str3));
            }
        }
        Object obj7 = this.LJ.LJIIIIZZ().get("cur_pic_spec_item_id");
        if (!(obj7 instanceof String)) {
            obj7 = null;
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = objectRef.element;
        Iterator it = arrayList.iterator();
        int iIntValue = 0;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((C353130Dm8) it.next()).LIZJ, obj7)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            iIntValue = numValueOf.intValue();
        }
        Object objLJJIFFI = this.LJ.LJJIFFI("next_trigger", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        final String str4 = (String) objLJJIFFI;
        Object objLJJIFFI2 = this.LJ.LJJIFFI("render_node_key", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI2 instanceof String)) {
            objLJJIFFI2 = null;
        }
        final String str5 = (String) objLJJIFFI2;
        Activity activity = this.LIZIZ;
        InterfaceC291580BOf interfaceC291580BOf = this.LIZJ;
        Object objLJJIFFI3 = this.LJ.LJJIFFI("show_detail_entrance", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (objLJJIFFI3 instanceof Boolean) {
            obj5 = objLJJIFFI3;
        }
        GalleryViewerV2 galleryViewerV2 = new GalleryViewerV2(activity, interfaceC291580BOf, C337620D5h.LJIIIIZZ((Boolean) obj5), new C0DS8());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C353130Dm8 c353130Dm8 = (C353130Dm8) it2.next();
            GalleryMediaModel galleryMediaModel = new GalleryMediaModel();
            galleryMediaModel.setUrl(c353130Dm8.LIZ);
            arrayList2.add(galleryMediaModel);
        }
        galleryViewerV2.setMedias(arrayList2);
        C291590BOg titleIndicator = galleryViewerV2.getTitleIndicator();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((C353130Dm8) it3.next()).LIZIZ);
        }
        titleIndicator.setData(arrayList3);
        galleryViewerV2.getIndexIndicator().setOnClickDetailButton(new ALambdaS532S0200000_7(galleryViewerV2, this, 184));
        galleryViewerV2.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: com.bytedance.android.shopping.sku.common.function.SkuCommonPreviewImgFunction$doAction$2$4
            /* JADX WARN: Type inference failed for: r0v20 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.CharSequence] */
            /* JADX WARN: Type inference failed for: r0v8, types: [T] */
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
            public final void onPageSelected(int i2) {
                ?? r0;
                C353150DmA c353150DmA;
                this.LIZ.LJI.invoke(Integer.valueOf(i2));
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                C353130Dm8 c353130Dm82 = (C353130Dm8) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                if (c353130Dm82 != null) {
                    r0 = c353130Dm82.LIZJ;
                } else {
                    r0 = 0;
                }
                objectRef3.element = r0;
                if (r0 == 0 || StringsKt__StringsKt.isBlank(r0) || ((c353150DmA = mapLJFF.get(objectRef3.element)) != null && !c353150DmA.LIZ())) {
                    objectRef3.element = objectRef.element;
                }
                if (!Intrinsics.areEqual(objectRef3.element, objectRef2.element)) {
                    objectRef2.element = objectRef3.element;
                    SkuCommonPreviewImgFunction skuCommonPreviewImgFunction = this.LIZ;
                    skuCommonPreviewImgFunction.LJIIIIZZ.LIZ(new ALambdaS34S2200000_7(objectRef3, (Ref.ObjectRef<String>) skuCommonPreviewImgFunction, (SkuCommonPreviewImgFunction) str5, str4, (String) 1));
                }
            }
        });
        galleryViewerV2.show(iIntValue);
    }

    public SkuCommonPreviewImgFunction(IDisposableScope disposableScope, FragmentActivity activity, InterfaceC291580BOf galleryAbilityProvider, YaTaInstance yataInstance, C0E62 input, View anchorView, Function1 onPageSelectedListener, InterfaceC351700Djp skuService) {
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(galleryAbilityProvider, "galleryAbilityProvider");
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(onPageSelectedListener, "onPageSelectedListener");
        Intrinsics.checkNotNullParameter(skuService, "skuService");
        this.LIZ = disposableScope;
        this.LIZIZ = activity;
        this.LIZJ = galleryAbilityProvider;
        this.LIZLLL = yataInstance;
        this.LJ = input;
        this.LJFF = anchorView;
        this.LJI = onPageSelectedListener;
        this.LJII = skuService;
        this.LJIIIIZZ = new SkuCommonOnceInTimeHelper(disposableScope, 1000L);
    }
}
