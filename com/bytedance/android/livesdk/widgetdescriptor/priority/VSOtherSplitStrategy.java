package com.bytedance.android.livesdk.widgetdescriptor.priority;

import X.C068D;
import X.C068F;
import X.C1532505sW;
import X.C1571905ys;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSOtherSplitStrategy implements C068F {
    public final Map<String, Double> LIZ;
    public final C068D LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZ() {
        return this.LIZIZ.LJFF;
    }

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZIZ() {
        return this.LIZIZ.LJI;
    }

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZJ() {
        return this.LIZIZ.LJII;
    }

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZLLL() {
        return this.LIZIZ.LJ;
    }

    @Override // X.C068F
    public final void release() {
        this.LIZIZ.release();
    }

    public final List<Double> LJFF() {
        return (List) this.LIZJ.getValue();
    }

    @Override // X.C068F
    public final void LJ() {
        Object objCreateFailure;
        this.LIZIZ.LJ();
        try {
            LJI();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.wid1.pri7.vso1", "cal2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1571905ys.LIZ("error : " + thM1869exceptionOrNullimpl.getMessage() + ' ');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() {
        DescriptorContainer descriptorContainer;
        int size;
        int size2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start split p3 for vs live,otherSubGroupCount = ");
        sb.append(LJFF().size());
        sb.append(", priority list = ");
        sb.append(LJFF());
        sb.append(' ');
        C1571905ys.LIZ(StringBuilderCache.release(sb));
        TreeMap<Double, DescriptorContainer> treeMap = this.LIZIZ.LJII;
        treeMap.size();
        Set<Map.Entry> setEntrySet = treeMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        int i = 0;
        for (Map.Entry entry : setEntrySet) {
            LayerDescriptorList fontDescriptorList = ((DescriptorContainer) entry.getValue()).getFontDescriptorList();
            if (fontDescriptorList != null) {
                size = fontDescriptorList.size();
            } else {
                size = 0;
            }
            int i2 = i + size;
            LayerDescriptorList otherDescriptorList = ((DescriptorContainer) entry.getValue()).getOtherDescriptorList();
            if (otherDescriptorList != null) {
                size2 = otherDescriptorList.size();
            } else {
                size2 = 0;
            }
            i = i2 + size2;
        }
        int size3 = i / LJFF().size();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("split p3 for vs live,allComponentCount = ");
        sb2.append(i);
        sb2.append(", eachSubGroupComponentCount = ");
        sb2.append(size3);
        sb2.append(' ');
        C1571905ys.LIZ(StringBuilderCache.release(sb2));
        TreeMap treeMap2 = new TreeMap();
        Iterator<T> it = LJFF().iterator();
        while (it.hasNext()) {
            treeMap2.put(Double.valueOf(((Number) it.next()).doubleValue()), new DescriptorContainer(new LayerDescriptorList(), new LayerDescriptorList()));
        }
        Double d = (Double) CollectionsKt___CollectionsKt.getOrNull(LJFF(), 0);
        if (d == null || (descriptorContainer = (DescriptorContainer) treeMap2.get(Double.valueOf(d.doubleValue()))) == null) {
            return;
        }
        Set<Map.Entry> setEntrySet2 = treeMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
        int i3 = 0;
        for (Map.Entry entry2 : setEntrySet2) {
            LayerDescriptorList fontDescriptorList2 = ((DescriptorContainer) entry2.getValue()).getFontDescriptorList();
            if (fontDescriptorList2 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it2 = fontDescriptorList2.iterator();
                while (it2.hasNext()) {
                    LayerDescriptor<LayerContext> layerDescriptor = (LayerDescriptor) it2.next();
                    if (i3 < LJFF().size() - 1 && descriptorContainer.getSize() >= size3) {
                        i3++;
                        Double d2 = (Double) CollectionsKt___CollectionsKt.getOrNull(LJFF(), i3);
                        if (d2 == null || (descriptorContainer = (DescriptorContainer) treeMap2.get(Double.valueOf(d2.doubleValue()))) == null) {
                            return;
                        }
                    }
                    Intrinsics.checkNotNull(layerDescriptor, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>");
                    descriptorContainer.put(true, layerDescriptor);
                }
            }
            LayerDescriptorList otherDescriptorList2 = ((DescriptorContainer) entry2.getValue()).getOtherDescriptorList();
            if (otherDescriptorList2 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it3 = otherDescriptorList2.iterator();
                while (it3.hasNext()) {
                    LayerDescriptor<LayerContext> layerDescriptor2 = (LayerDescriptor) it3.next();
                    if (i3 < LJFF().size() - 1 && descriptorContainer.getSize() >= size3) {
                        i3++;
                        Double d3 = (Double) CollectionsKt___CollectionsKt.getOrNull(LJFF(), i3);
                        if (d3 == null || (descriptorContainer = (DescriptorContainer) treeMap2.get(Double.valueOf(d3.doubleValue()))) == null) {
                            return;
                        }
                    }
                    Intrinsics.checkNotNull(layerDescriptor2, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>");
                    descriptorContainer.put(false, layerDescriptor2);
                }
            }
        }
        treeMap.clear();
        Set<Map.Entry> setEntrySet3 = treeMap2.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet3, "<get-entries>(...)");
        for (Map.Entry entry3 : setEntrySet3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("end split p3 for vs live, new group priority = ");
            sb3.append(((Number) entry3.getKey()).doubleValue());
            sb3.append("  size = ");
            sb3.append(((DescriptorContainer) entry3.getValue()).getSize());
            C1571905ys.LIZ(StringBuilderCache.release(sb3));
            treeMap.put(entry3.getKey(), entry3.getValue());
        }
    }

    public VSOtherSplitStrategy(Map<String, Double> map, C1532505sW c1532505sW, DataCenter dataCenter, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZ = map;
        this.LIZIZ = new C068D(map, c1532505sW, dataCenter, layerContext);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(409));
    }
}
