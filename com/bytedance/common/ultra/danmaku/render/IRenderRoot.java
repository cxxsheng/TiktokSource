package com.bytedance.common.ultra.danmaku.render;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.render.IRenderRoot;
import com.bytedance.common.ultra.danmaku.render.mask.IMaskRenderer;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes14.dex */
public interface IRenderRoot extends IRender {
    StateFlow<Boolean> getAnimatorStateFlow();

    IMaskRenderer getMaskRenderer();

    int renderDanmakusCount();

    void setRenderDanmakus(List<? extends IDanmakuItem> list, IDanmakuItem iDanmakuItem, Function1<? super IDanmakuItem, Boolean> function1);

    boolean viewVisible();

    public static final class DefaultImpls {
        public static void setRenderDanmakus(IRenderRoot iRenderRoot, List<? extends IDanmakuItem> runningDanmakus, IDanmakuItem iDanmakuItem, Function1<? super IDanmakuItem, Boolean> filter) {
            Intrinsics.checkNotNullParameter(runningDanmakus, "runningDanmakus");
            Intrinsics.checkNotNullParameter(filter, "filter");
        }

        public static boolean setRenderDanmakus$lambda$0(IDanmakuItem iDanmakuItem) {
            Intrinsics.checkNotNullParameter(iDanmakuItem, "<this>");
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void setRenderDanmakus$default(IRenderRoot iRenderRoot, List list, IDanmakuItem iDanmakuItem, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    iDanmakuItem = null;
                }
                if ((i & 4) != 0) {
                    function1 = new Function1() { // from class: X.0XCi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(IRenderRoot.DefaultImpls.setRenderDanmakus$lambda$0((IDanmakuItem) obj2));
                        }
                    };
                }
                iRenderRoot.setRenderDanmakus(list, iDanmakuItem, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRenderDanmakus");
        }
    }
}
