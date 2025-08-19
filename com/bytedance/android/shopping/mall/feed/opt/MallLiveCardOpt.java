package com.bytedance.android.shopping.mall.feed.opt;

import X.InterfaceC584640Mpf;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECExposureDataDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECTrackDataDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallLiveCardOpt implements InterfaceC584640Mpf {
    public static Bitmap LIZIZ;
    public static Bitmap LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(254));

    @Override // X.InterfaceC584640Mpf
    public final void LIZ(Context context, HomePageDTO homePageDTO) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ(context, homePageDTO);
    }

    @Override // X.InterfaceC584640Mpf
    public final void LIZIZ(Context context, HomePageDTO homePageDTO) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f085aec);
        LIZJ = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f085aed);
        LIZJ(context, homePageDTO);
    }

    public final void LIZJ(Context context, HomePageDTO homePageDTO) {
        HomePageBffDTO bff;
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        ECTrackDataDTO trackData;
        List<ECExposureDataDTO> exposureData;
        String str;
        IHybridLynxHostService iHybridLynxHostService;
        if (homePageDTO != null && (bff = homePageDTO.getBff()) != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
            Iterator<T> it = sections.iterator();
            while (it.hasNext()) {
                ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it.next()).getItems();
                if (items != null) {
                    Iterator<ECHybridListItemDTO> it2 = items.iterator();
                    while (it2.hasNext()) {
                        ECHybridListItemDTO next = it2.next();
                        Integer itemType = next.getItemType();
                        if (itemType != null && itemType.intValue() == 1002 && (trackData = next.getTrackData()) != null && (exposureData = trackData.getExposureData()) != null) {
                            for (ECExposureDataDTO eCExposureDataDTO : exposureData) {
                                if (Intrinsics.areEqual(eCExposureDataDTO.getEventName(), "show_ecom_card")) {
                                    Map<String, Object> params = eCExposureDataDTO.getParams();
                                    Object obj = null;
                                    if (params != null) {
                                        obj = params.get("room_id");
                                    }
                                    if ((obj instanceof String) && (str = (String) obj) != null && (iHybridLynxHostService = (IHybridLynxHostService) this.LIZ.getValue()) != null) {
                                        iHybridLynxHostService.createPlayViewAndSave(context, str);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
