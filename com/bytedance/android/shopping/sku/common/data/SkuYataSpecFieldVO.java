package com.bytedance.android.shopping.sku.common.data;

import X.C353150DmA;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SkuYataSpecFieldVO {

    @SerializedName("specs")
    public final List<Spec> LIZ;

    @SerializedName("specs_state")
    public final Map<String, SpecState> LIZIZ;

    @SerializedName("spec_items_state")
    public final Map<String, C353150DmA> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final Map<String, C353150DmA> LJFF() {
        return this.LIZJ;
    }

    public final List<Spec> LJI() {
        return this.LIZ;
    }

    public final Map<String, SpecState> LJII() {
        return this.LIZIZ;
    }

    public SkuYataSpecFieldVO() {
        this(CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public final String LIZIZ() {
        String selectedSpecItemId;
        for (Spec spec : this.LIZ) {
            Boolean canShowBigPic = spec.getCanShowBigPic();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(canShowBigPic, bool) || Intrinsics.areEqual(spec.getCanShowSmallPic(), bool)) {
                SpecState specState = this.LIZIZ.get(spec.getSpecIndex());
                if (specState == null || (selectedSpecItemId = specState.getSelectedSpecItemId()) == null) {
                    return "";
                }
                return selectedSpecItemId;
            }
        }
        return "";
    }

    public final String LIZ() {
        String selectedSpecItemId;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : this.LIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SpecState specState = this.LIZIZ.get(((Spec) obj).getSpecIndex());
            if (specState != null) {
                selectedSpecItemId = specState.getSelectedSpecItemId();
            } else {
                selectedSpecItemId = null;
            }
            if (i != 0) {
                sb.append("_");
            }
            if (selectedSpecItemId != null && !StringsKt__StringsKt.isBlank(selectedSpecItemId)) {
                selectedSpecItemId.toString();
                sb.append(selectedSpecItemId);
            } else {
                sb.append("null");
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String LIZJ() {
        List<SpecItem> specItemList;
        Object next;
        String smallPic;
        String specIndex;
        String selectedSpecItemId;
        Spec spec = (Spec) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ);
        if (spec != null && (specItemList = spec.getSpecItemList()) != null) {
            Iterator<T> it = specItemList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String specItemId = ((SpecItem) next).getSpecItemId();
                    Map<String, SpecState> map = this.LIZIZ;
                    Spec spec2 = (Spec) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ);
                    if (spec2 != null) {
                        specIndex = spec2.getSpecIndex();
                    } else {
                        specIndex = null;
                    }
                    SpecState specState = map.get(specIndex);
                    if (specState != null) {
                        selectedSpecItemId = specState.getSelectedSpecItemId();
                    } else {
                        selectedSpecItemId = null;
                    }
                    if (Intrinsics.areEqual(specItemId, selectedSpecItemId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SpecItem specItem = (SpecItem) next;
            if (specItem != null) {
                String bigPic = specItem.getBigPic();
                if (bigPic != null && !StringsKt__StringsKt.isBlank(bigPic)) {
                    if (specItem == null) {
                        return null;
                    }
                    return specItem.getBigPic();
                }
                if (specItem != null && (smallPic = specItem.getSmallPic()) != null && !StringsKt__StringsKt.isBlank(smallPic)) {
                    if (specItem == null) {
                        return null;
                    }
                    return specItem.getSmallPic();
                }
                return "";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL() {
        /*
            r10 = this;
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.util.List<com.bytedance.android.shopping.sku.common.data.Spec> r0 = r10.LIZ
            java.util.Iterator r9 = r0.iterator()
            r4 = 0
        L11:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r6 = r9.next()
            com.bytedance.android.shopping.sku.common.data.Spec r6 = (com.bytedance.android.shopping.sku.common.data.Spec) r6
            java.util.Map<java.lang.String, com.bytedance.android.shopping.sku.common.data.SpecState> r1 = r10.LIZIZ
            java.lang.String r0 = r6.getSpecIndex()
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.shopping.sku.common.data.SpecState r0 = (com.bytedance.android.shopping.sku.common.data.SpecState) r0
            r8 = 0
            if (r0 == 0) goto L92
            java.lang.String r7 = r0.getSelectedSpecItemId()
            if (r7 == 0) goto L93
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L93
            r0 = 0
        L39:
            r5 = 32
            if (r0 != 0) goto L79
            java.util.List r0 = r6.getSpecItemList()
            java.util.Iterator r4 = r0.iterator()
        L45:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r1 = r4.next()
            r0 = r1
            com.bytedance.android.shopping.sku.common.data.SpecItem r0 = (com.bytedance.android.shopping.sku.common.data.SpecItem) r0
            java.lang.String r0 = r0.getSpecItemId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L45
            r8 = r1
        L5d:
            com.bytedance.android.shopping.sku.common.data.SpecItem r8 = (com.bytedance.android.shopping.sku.common.data.SpecItem) r8
            if (r8 == 0) goto L8f
            java.lang.String r1 = r8.getName()
            if (r1 == 0) goto L8f
        L67:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.append(r0)
            r4 = 1
        L79:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = r6.getName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.append(r0)
            goto L11
        L8f:
            java.lang.String r1 = ""
            goto L67
        L92:
            r7 = r8
        L93:
            r0 = 1
            goto L39
        L95:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r4 == 0) goto Lb1
            java.lang.String r0 = "已选择"
        L9e:
            r1.append(r0)
            if (r4 == 0) goto La4
            r3 = r2
        La4:
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Lb1:
            java.lang.String r0 = "请选择"
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.data.SkuYataSpecFieldVO.LIZLLL():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ() {
        /*
            r10 = this;
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.util.List<com.bytedance.android.shopping.sku.common.data.Spec> r0 = r10.LIZ
            java.util.Iterator r9 = r0.iterator()
            r4 = 0
        L11:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r6 = r9.next()
            com.bytedance.android.shopping.sku.common.data.Spec r6 = (com.bytedance.android.shopping.sku.common.data.Spec) r6
            java.util.Map<java.lang.String, com.bytedance.android.shopping.sku.common.data.SpecState> r1 = r10.LIZIZ
            java.lang.String r0 = r6.getSpecIndex()
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.shopping.sku.common.data.SpecState r0 = (com.bytedance.android.shopping.sku.common.data.SpecState) r0
            r8 = 0
            if (r0 == 0) goto L92
            java.lang.String r7 = r0.getSelectedSpecItemId()
            if (r7 == 0) goto L93
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L93
            r0 = 0
        L39:
            r5 = 32
            if (r0 != 0) goto L79
            java.util.List r0 = r6.getSpecItemList()
            java.util.Iterator r4 = r0.iterator()
        L45:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r1 = r4.next()
            r0 = r1
            com.bytedance.android.shopping.sku.common.data.SpecItem r0 = (com.bytedance.android.shopping.sku.common.data.SpecItem) r0
            java.lang.String r0 = r0.getSpecItemId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L45
            r8 = r1
        L5d:
            com.bytedance.android.shopping.sku.common.data.SpecItem r8 = (com.bytedance.android.shopping.sku.common.data.SpecItem) r8
            if (r8 == 0) goto L8f
            java.lang.String r1 = r8.getName()
            if (r1 == 0) goto L8f
        L67:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r5)
            r0.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r2.append(r0)
            r4 = 1
        L79:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = r6.getName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.append(r0)
            goto L11
        L8f:
            java.lang.String r1 = ""
            goto L67
        L92:
            r7 = r8
        L93:
            r0 = 1
            goto L39
        L95:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r4 == 0) goto Lb1
            java.lang.String r0 = "已选"
        L9e:
            r1.append(r0)
            if (r4 == 0) goto La4
            r3 = r2
        La4:
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Lb1:
            java.lang.String r0 = "请选"
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.data.SkuYataSpecFieldVO.LJ():java.lang.String");
    }

    public SkuYataSpecFieldVO(List<Spec> specs, Map<String, SpecState> specsState, Map<String, C353150DmA> specItemsState) {
        Intrinsics.checkNotNullParameter(specs, "specs");
        Intrinsics.checkNotNullParameter(specsState, "specsState");
        Intrinsics.checkNotNullParameter(specItemsState, "specItemsState");
        this.LIZ = specs;
        this.LIZIZ = specsState;
        this.LIZJ = specItemsState;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 940));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 941));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 942));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 938));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 939));
    }
}
