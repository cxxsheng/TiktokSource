package com.bytedance.android.shopping.mall.feed.opt;

import X.InterfaceC584640Mpf;
import android.content.Context;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.list.entity.dto.ChipData;
import com.bytedance.android.ec.hybrid.list.entity.dto.ChipViewConfig;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.opt.ImageRequestOpt;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallRequestEndManager implements InterfaceC584640Mpf {
    public static final Lazy<ArrayList<String>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(256));
    public static final Lazy<ArrayList<String>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(255));
    public final List<InterfaceC584640Mpf> LIZ;

    public MallRequestEndManager(String str) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        if (LIZIZ.getValue().contains(str)) {
            arrayList.add(new MallLiveCardOpt());
        }
        if (LIZJ.getValue().contains(str)) {
            arrayList.add(new InterfaceC584640Mpf() { // from class: X.0Mpg
                public static void LIZJ(HomePageDTO homePageDTO) {
                    ECHybridListDTO feed;
                    List<ECHybridListSectionDTO> sections;
                    ChipViewConfig chipViewConfig;
                    if (homePageDTO == null) {
                        return;
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    HomePageBffDTO bff = homePageDTO.getBff();
                    if (bff != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
                        Iterator<T> it = sections.iterator();
                        while (it.hasNext()) {
                            ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it.next()).getItems();
                            if (items != null) {
                                Iterator<ECHybridListItemDTO> it2 = items.iterator();
                                while (it2.hasNext()) {
                                    ECNAMallCardExtra extra = it2.next().getExtra();
                                    if (extra != null && (chipViewConfig = extra.getChipViewConfig()) != null) {
                                        arrayList2.add(chipViewConfig);
                                    }
                                }
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ECHybrid.INSTANCE.getClass();
                        ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Mz7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator<T> it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    ChipData chipData = ((ChipViewConfig) it3.next()).getChipData();
                                    if (chipData != null) {
                                        WeakHashMap<String, C590490Mz6> weakHashMap = ImageRequestOpt.LIZ;
                                        ImageRequestOpt.LIZ(chipData.getImageUrl(), chipData.getBizTag(), chipData.getSceneTag());
                                    }
                                }
                            }
                        });
                    }
                }

                @Override // X.InterfaceC584640Mpf
                public final void LIZ(Context context, HomePageDTO homePageDTO) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZJ(homePageDTO);
                }

                @Override // X.InterfaceC584640Mpf
                public final void LIZIZ(Context context, HomePageDTO homePageDTO) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZJ(homePageDTO);
                }
            });
        }
    }

    @Override // X.InterfaceC584640Mpf
    public final void LIZ(Context context, HomePageDTO homePageDTO) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<InterfaceC584640Mpf> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(context, homePageDTO);
        }
    }

    @Override // X.InterfaceC584640Mpf
    public final void LIZIZ(Context context, HomePageDTO homePageDTO) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<InterfaceC584640Mpf> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(context, homePageDTO);
        }
    }
}
