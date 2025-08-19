package com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer;

import X.C329240Coh;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PendantContainerVO implements Serializable {
    public static final C329240Coh Companion = new C329240Coh();
    public final List<LynxElementVO> leftBottom;
    public final List<LynxElementVO> rightBottom;
    public final List<LynxElementVO> topLeft;
    public final List<LynxElementVO> topRight;

    public final PendantContainerVO copy(List<LynxElementVO> list, List<LynxElementVO> list2, List<LynxElementVO> list3, List<LynxElementVO> list4) {
        return new PendantContainerVO(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendantContainerVO)) {
            return false;
        }
        PendantContainerVO pendantContainerVO = (PendantContainerVO) obj;
        return Intrinsics.areEqual(this.leftBottom, pendantContainerVO.leftBottom) && Intrinsics.areEqual(this.rightBottom, pendantContainerVO.rightBottom) && Intrinsics.areEqual(this.topRight, pendantContainerVO.topRight) && Intrinsics.areEqual(this.topLeft, pendantContainerVO.topLeft);
    }

    public int hashCode() {
        List<LynxElementVO> list = this.leftBottom;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<LynxElementVO> list2 = this.rightBottom;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<LynxElementVO> list3 = this.topRight;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<LynxElementVO> list4 = this.topLeft;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantContainerVO(leftBottom=");
        sb.append(this.leftBottom);
        sb.append(", rightBottom=");
        sb.append(this.rightBottom);
        sb.append(", topRight=");
        sb.append(this.topRight);
        sb.append(", topLeft=");
        sb.append(this.topLeft);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<LynxElementVO> getLeftBottom() {
        return this.leftBottom;
    }

    public final List<LynxElementVO> getRightBottom() {
        return this.rightBottom;
    }

    public final List<LynxElementVO> getTopLeft() {
        return this.topLeft;
    }

    public final List<LynxElementVO> getTopRight() {
        return this.topRight;
    }

    public PendantContainerVO() {
        this(null, null, null, null);
    }

    public final List<String> getComponentCacheKey() {
        String schema;
        String schema2;
        String schema3;
        String schema4;
        ArrayList arrayList = new ArrayList();
        List<LynxElementVO> list = this.leftBottom;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (LynxElementVO lynxElementVO : list) {
                if (lynxElementVO != null && (schema4 = lynxElementVO.getSchema()) != null) {
                    arrayList2.add(schema4);
                }
            }
            arrayList.addAll(arrayList2);
        }
        List<LynxElementVO> list2 = this.rightBottom;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (LynxElementVO lynxElementVO2 : list2) {
                if (lynxElementVO2 != null && (schema3 = lynxElementVO2.getSchema()) != null) {
                    arrayList3.add(schema3);
                }
            }
            arrayList.addAll(arrayList3);
        }
        List<LynxElementVO> list3 = this.topRight;
        if (list3 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (LynxElementVO lynxElementVO3 : list3) {
                if (lynxElementVO3 != null && (schema2 = lynxElementVO3.getSchema()) != null) {
                    arrayList4.add(schema2);
                }
            }
            arrayList.addAll(arrayList4);
        }
        List<LynxElementVO> list4 = this.topLeft;
        if (list4 != null) {
            ArrayList arrayList5 = new ArrayList();
            for (LynxElementVO lynxElementVO4 : list4) {
                if (lynxElementVO4 != null && (schema = lynxElementVO4.getSchema()) != null) {
                    arrayList5.add(schema);
                }
            }
            arrayList.addAll(arrayList5);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO merge(com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L3
            return r6
        L3:
            com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO r5 = new com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r1 = r6.leftBottom
            if (r1 == 0) goto L17
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r0 = r7.leftBottom
            if (r0 != 0) goto L11
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L11:
            java.util.List r4 = kotlin.collections.CollectionsKt.plus(r1, r0)
            if (r4 != 0) goto L19
        L17:
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r4 = r7.leftBottom
        L19:
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r1 = r6.rightBottom
            if (r1 == 0) goto L2b
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r0 = r7.rightBottom
            if (r0 != 0) goto L25
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L25:
            java.util.List r3 = kotlin.collections.CollectionsKt.plus(r1, r0)
            if (r3 != 0) goto L2d
        L2b:
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r3 = r7.rightBottom
        L2d:
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r1 = r6.topRight
            if (r1 == 0) goto L3f
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r0 = r7.topRight
            if (r0 != 0) goto L39
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L39:
            java.util.List r2 = kotlin.collections.CollectionsKt.plus(r1, r0)
            if (r2 != 0) goto L41
        L3f:
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r2 = r7.topRight
        L41:
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r1 = r6.topLeft
            if (r1 == 0) goto L53
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r0 = r7.topLeft
            if (r0 != 0) goto L4d
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L4d:
            java.util.List r0 = kotlin.collections.CollectionsKt.plus(r1, r0)
            if (r0 != 0) goto L55
        L53:
            java.util.List<com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.LynxElementVO> r0 = r7.topLeft
        L55:
            r5.<init>(r4, r3, r2, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO.merge(com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO):com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO");
    }

    public PendantContainerVO(List<LynxElementVO> list, List<LynxElementVO> list2, List<LynxElementVO> list3, List<LynxElementVO> list4) {
        this.leftBottom = list;
        this.rightBottom = list2;
        this.topRight = list3;
        this.topLeft = list4;
    }
}
