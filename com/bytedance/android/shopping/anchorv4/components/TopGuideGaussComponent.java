package com.bytedance.android.shopping.anchorv4.components;

import X.AbstractC333690Cvs;
import X.C333680Cvr;
import X.C334280Cwp;
import X.C335340CyX;
import X.InterfaceC328350CnG;
import X.InterfaceC331900Csz;
import android.graphics.Bitmap;
import android.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.components.TopGuideGaussComponent;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussRecyclerView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopGuideGaussComponent extends AbstractC333690Cvs implements InterfaceC331900Csz {
    public static final Lazy<Boolean> e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(291));
    public final HeadGaussRecyclerView c;
    public final AnchorV4VM d;

    @Override // X.InterfaceC331900Csz
    public final void LJJJJL() {
        C335340CyX c335340CyX;
        Pair<String, Boolean> pair;
        Object obj;
        HeadGaussRecyclerView headGaussRecyclerView = this.c;
        if (headGaussRecyclerView != null) {
            headGaussRecyclerView.LJIJJLI();
        }
        ((ArrayList) this.d.H1).add(new InterfaceC328350CnG() { // from class: X.0CsC
            @Override // X.InterfaceC328350CnG
            public final void j3(int i, Bitmap bitmap) {
            }

            @Override // X.InterfaceC328350CnG
            public final void k3(boolean z) {
            }

            @Override // X.InterfaceC328350CnG
            public final void l3(int i) {
            }

            @Override // X.InterfaceC328350CnG
            public final void i3() {
                AnchorV4HeadV2VO anchorV4HeadV2VORS;
                String str;
                ECUrlModel imageUrl;
                List<String> urlList;
                TopGuideGaussComponent topGuideGaussComponent = this.LIZ;
                InterfaceC330420Cqb interfaceC330420CqbMl1 = topGuideGaussComponent.d.ml1();
                if (interfaceC330420CqbMl1 != null) {
                    anchorV4HeadV2VORS = interfaceC330420CqbMl1.rS();
                } else {
                    anchorV4HeadV2VORS = null;
                }
                if (topGuideGaussComponent.d.M && anchorV4HeadV2VORS != null) {
                    List<HeaderContentModel> cells = anchorV4HeadV2VORS.getCells();
                    if (cells != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cells, 10));
                        Iterator<T> it = cells.iterator();
                        while (it.hasNext()) {
                            HeaderMediaModel media = ((HeaderContentModel) it.next()).getMedia();
                            if (media == null || (imageUrl = media.getImageUrl()) == null || (urlList = imageUrl.getUrlList()) == null || (str = urlList.get(0)) == null) {
                                str = "";
                            }
                            arrayList.add(str);
                        }
                        HeadGaussRecyclerView headGaussRecyclerView2 = topGuideGaussComponent.c;
                        if (headGaussRecyclerView2 != null) {
                            headGaussRecyclerView2.setGaussItem(arrayList);
                        }
                    }
                    HeadGaussRecyclerView headGaussRecyclerView3 = topGuideGaussComponent.c;
                    if (headGaussRecyclerView3 != null) {
                        ExtensionsKt.visible(headGaussRecyclerView3);
                    }
                }
            }

            @Override // X.InterfaceC328350CnG
            public final void h3(int i, Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            }

            @Override // X.InterfaceC328350CnG
            public final void m3(boolean z, boolean z2, Integer num, Integer num2) {
                LinearLayoutManager linearLayoutManager;
                int iIntValue;
                HeadGaussRecyclerView headGaussRecyclerView2 = this.LIZ.c;
                RecyclerView.LayoutManager layoutManager = null;
                if (headGaussRecyclerView2 != null) {
                    layoutManager = headGaussRecyclerView2.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    int iIntValue2 = 0;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    }
                    linearLayoutManager.scrollToPositionWithOffset(iIntValue, iIntValue2);
                }
            }
        });
        C334280Cwp c334280CwpLIZ = C333680Cvr.LIZ(this.d.c);
        if (c334280CwpLIZ != null && (c335340CyX = c334280CwpLIZ.LIZIZ) != null && (pair = c335340CyX.LIZ) != null && (obj = pair.first) != null) {
            HeadGaussRecyclerView headGaussRecyclerView2 = this.c;
            if (headGaussRecyclerView2 != null) {
                headGaussRecyclerView2.setGaussItem(CollectionsKt__CollectionsJVMKt.listOf(obj));
            }
            HeadGaussRecyclerView headGaussRecyclerView3 = this.c;
            if (headGaussRecyclerView3 != null) {
                headGaussRecyclerView3.setVisibility(4);
            }
        }
    }

    public TopGuideGaussComponent(HeadGaussRecyclerView headGaussRecyclerView, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = headGaussRecyclerView;
        this.d = anchorV4VM;
    }
}
