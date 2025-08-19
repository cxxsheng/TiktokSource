package com.bytedance.kmp.live.ug.livetab.skylight.operation.vm;

import X.C370440EXn;
import X.C384480Evb;
import X.C384540Evh;
import X.C384960EwN;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public interface ICommonOperationViewModel {
    MutableStateFlow<C384540Evh> t2();

    Function0<Unit> u2();

    void v2(int i, int i2);

    void w2(int i);

    void x2(C384960EwN c384960EwN);

    boolean y2();

    void z2();

    public static final class DefaultImpls {
        public static void LIZIZ(ICommonOperationViewModel iCommonOperationViewModel) {
            IntRange intRange;
            int first;
            int last;
            if (iCommonOperationViewModel.y2() || (first = (intRange = iCommonOperationViewModel.t2().getValue().LIZIZ).getFirst()) > (last = intRange.getLast())) {
                return;
            }
            while (true) {
                iCommonOperationViewModel.w2(first);
                if (first != last) {
                    first++;
                } else {
                    return;
                }
            }
        }

        public static void LJ(C384480Evb params) {
            Intrinsics.checkNotNullParameter(params, "params");
            String enterMethod = params.LIZ;
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            KMPLiveTabMobHelper.LIZ = enterMethod;
            String guideScene = params.LIZIZ;
            Intrinsics.checkNotNullParameter(guideScene, "guideScene");
            KMPLiveTabMobHelper.LIZIZ = guideScene;
            String guideType = params.LIZJ;
            Intrinsics.checkNotNullParameter(guideType, "guideType");
            KMPLiveTabMobHelper.LIZJ = guideType;
            String guideContent = params.LIZLLL;
            Intrinsics.checkNotNullParameter(guideContent, "guideContent");
            KMPLiveTabMobHelper.LIZLLL = guideContent;
            String preEnterFrom = params.LJ;
            Intrinsics.checkNotNullParameter(preEnterFrom, "preEnterFrom");
            KMPLiveTabMobHelper.LJ = preEnterFrom;
        }

        public static void LIZ(ICommonOperationViewModel iCommonOperationViewModel, C384960EwN info) {
            Intrinsics.checkNotNullParameter(info, "info");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new ICommonOperationViewModel$enterLandingPage$1(info, iCommonOperationViewModel, null), 3, null);
            Map<String, String> map = info.LJI;
            if (map != null) {
                KMPLiveTabMobHelper.LJIIJ("livesdk_tab_module_click", map);
            }
        }

        public static void LIZJ(ICommonOperationViewModel iCommonOperationViewModel, int i) {
            Map<String, String> map;
            if (!iCommonOperationViewModel.y2() && i >= 0 && i < iCommonOperationViewModel.t2().getValue().LIZ.size() && !iCommonOperationViewModel.y2() && (map = iCommonOperationViewModel.t2().getValue().LIZ.get(i).LJI) != null) {
                KMPLiveTabMobHelper.LJIIJ("livesdk_tab_module_show", map);
            }
        }

        public static void LIZLLL(List itemList, ICommonOperationViewModel iCommonOperationViewModel) {
            C384540Evh value;
            IntRange indexRange;
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            MutableStateFlow<C384540Evh> mutableStateFlowT2 = iCommonOperationViewModel.t2();
            do {
                value = mutableStateFlowT2.getValue();
                indexRange = iCommonOperationViewModel.t2().getValue().LIZIZ;
                Intrinsics.checkNotNullParameter(indexRange, "indexRange");
            } while (!mutableStateFlowT2.compareAndSet(value, new C384540Evh(itemList, indexRange)));
        }

        public static void LJFF(ICommonOperationViewModel iCommonOperationViewModel, int i, int i2) {
            if (!iCommonOperationViewModel.y2()) {
                Iterator it = CollectionsKt___CollectionsKt.subtract(CollectionsKt___CollectionsKt.toSet(new IntRange(i, i2)), CollectionsKt___CollectionsKt.toSet(iCommonOperationViewModel.t2().getValue().LIZIZ)).iterator();
                while (it.hasNext()) {
                    iCommonOperationViewModel.w2(((Number) it.next()).intValue());
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("old: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(iCommonOperationViewModel.t2().getValue().LIZIZ), null, null, null, 0, null, null, 63, null));
            sb.append(" --- new: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(new IntRange(i, i2)), null, null, null, 0, null, null, 63, null));
            C370440EXn.LIZ("SkylightOperationComponent", StringBuilderCache.release(sb));
            C384540Evh value = iCommonOperationViewModel.t2().getValue();
            IntRange intRange = new IntRange(i, i2);
            value.getClass();
            value.LIZIZ = intRange;
        }
    }
}
