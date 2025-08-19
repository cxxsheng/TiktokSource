package com.bytedance.android.shopping.anchorv4.perf;

import X.AbstractC328880Co7;
import X.C332600Cu7;
import X.C335350CyY;
import X.C337140D3l;
import X.InterfaceC328340CnF;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes53.dex */
public final class PdpPerfOptManager {
    public InterfaceC328340CnF LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(317));
    public Function0<Unit> LIZJ;

    static {
        if (C337140D3l.LIZ() && C335350CyY.LIZJ == 1) {
            ECFontHelper.LIZ.LIZLLL(true);
        }
    }

    public final void LIZ(RecyclerView recyclerView, int i, int i2, boolean z) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int i3;
        int i4;
        ISlcAdapterItem iSlcAdapterItem;
        final ISlice iSlice;
        String sliceId;
        AbstractC328880Co7 abstractC328880Co7;
        List currentList;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            if (i > 0) {
                int[] iArr = C332600Cu7.LIZ;
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr);
                i3 = iArr[0];
            } else if (i < 0) {
                int[] iArr2 = C332600Cu7.LIZ;
                staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr2);
                i3 = iArr2[0];
            } else {
                return;
            }
            if (i3 >= 0) {
                for (int i5 = 0; i5 < i2; i5++) {
                    if (i > 0) {
                        i4 = i3 + i5 + 1;
                    } else {
                        i4 = (i3 - i5) - 1;
                    }
                    if (!((Set) this.LIZIZ.getValue()).contains(Integer.valueOf(i4))) {
                        ((Set) this.LIZIZ.getValue()).add(Integer.valueOf(i4));
                        RecyclerView.Adapter adapter = recyclerView.getAdapter();
                        if ((adapter instanceof AnchorV4Adapter) && (abstractC328880Co7 = (AbstractC328880Co7) adapter) != null && (currentList = abstractC328880Co7.getCurrentList()) != null) {
                            iSlcAdapterItem = (ISlcAdapterItem) CollectionsKt___CollectionsKt.getOrNull(currentList, i4);
                        } else {
                            iSlcAdapterItem = null;
                        }
                        if ((iSlcAdapterItem instanceof ISlice) && (iSlice = (ISlice) iSlcAdapterItem) != null && (sliceId = iSlice.getSliceId()) != null && StringsKt__StringsJVMKt.startsWith$default(sliceId, "detail_image", false, 2, null)) {
                            Runnable runnable = new Runnable() { // from class: X.0Cnh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Object obj;
                                    String string;
                                    Map<String, Object> data = iSlice.getData();
                                    if (data != null && (obj = data.get("url")) != null && (string = obj.toString()) != null) {
                                        C1886380z4z.LJII.getClass();
                                        ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZ("ec_product_detail_image"), string, null, Priority.MEDIUM, null, null, true);
                                    }
                                }
                            };
                            if (z) {
                                PdpTaskManager.LJIIJ.post(runnable);
                            } else {
                                runnable.run();
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }
}
