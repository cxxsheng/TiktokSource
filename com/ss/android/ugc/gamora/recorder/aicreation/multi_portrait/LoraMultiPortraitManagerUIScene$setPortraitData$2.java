package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C0GIK;
import X.C0GPB;
import X.C419350GPq;
import X.C419900GRt;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIScene$setPortraitData$2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LoraMultiPortraitManagerUIScene a;
    public final /* synthetic */ List<AiPortraitModelStruct> b;

    public LoraMultiPortraitManagerUIScene$setPortraitData$2(LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene, List<AiPortraitModelStruct> list) {
        this.a = loraMultiPortraitManagerUIScene;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.d == null) {
            ToolsLogUtil.e(C0GIK.LIZIZ, "MultiLoraPortraitManagerUIScene", "recyclerViewContainer has not been initialized yet.");
        }
        LoraMultiPortraitManagerUIScene loraMultiPortraitManagerUIScene = this.a;
        if (loraMultiPortraitManagerUIScene.d != null) {
            View view = loraMultiPortraitManagerUIScene.g;
            if (view != null) {
                view.setVisibility(8);
            }
            RecyclerView recyclerView = this.a.d;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerViewContainer");
                recyclerView = null;
            }
            recyclerView.setVisibility(0);
            List<AiPortraitModelStruct> list = this.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C419350GPq((AiPortraitModelStruct) it.next(), null, 6));
            }
            List list2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            int iIntValue = ((Number) this.a.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene$setPortraitData$2$remainingTimes$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C0GPB) obj).LIZIZ);
                }
            }).getValue()).intValue();
            if (iIntValue > 0) {
                list2.add(new C419350GPq(null, AiPortraitCellEnum.TYPE_ADD, 3));
            }
            C419900GRt c419900GRt = this.a.h;
            if (c419900GRt != null) {
                Intrinsics.checkNotNullParameter(list2, "list");
                ((ArrayList) c419900GRt.e).clear();
                ((ArrayList) c419900GRt.e).addAll(list2);
                c419900GRt.notifyDataSetChanged();
            }
            C419900GRt c419900GRt2 = this.a.h;
            if (c419900GRt2 != null) {
                c419900GRt2.d = iIntValue;
                c419900GRt2.notifyDataSetChanged();
            }
        }
    }
}
