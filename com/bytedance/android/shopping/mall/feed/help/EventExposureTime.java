package com.bytedance.android.shopping.mall.feed.help;

import X.C588420Mvl;
import X.C588490Mvs;
import X.InterfaceC582780Mmf;
import X.InterfaceC587640MuV;
import X.InterfaceC587650MuW;
import X.InterfaceC588430Mvm;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.CardBusinessType;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class EventExposureTime implements InterfaceC587640MuV, InterfaceC587650MuW, InterfaceC582780Mmf {
    public static final /* synthetic */ int LJIILL = 0;
    public final C588420Mvl LIZ;
    public final Function0<String> LIZIZ;
    public final Set<BaseViewHolder> LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public final Map<BaseViewHolder, Boolean> LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public final Rect LJIILJJIL;

    @Override // X.InterfaceC582780Mmf
    public final void LJFF(boolean z) {
    }

    @Override // X.InterfaceC587640MuV
    public final void LIZ() {
        LJIILL();
    }

    @Override // X.InterfaceC587650MuW
    public final void LIZIZ() {
        LJIILL();
    }

    @Override // X.InterfaceC587640MuV
    public final void LIZJ() {
        LJI();
    }

    @Override // X.InterfaceC587650MuW
    public final void LIZLLL() {
        LJI();
    }

    public final void LJI() {
        Iterator<BaseViewHolder> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ECHybridListItemVO itemData = it.next().getItemData();
            if (itemData != null) {
                itemData.K = System.currentTimeMillis();
                itemData.H++;
            }
        }
    }

    public final String LJIIIIZZ() {
        boolean z;
        if (this.LIZ.LIZIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZIZ);
            sb.append("c0.d0");
            return StringBuilderCache.release(sb);
        }
        C588420Mvl c588420Mvl = this.LIZ;
        String strInvoke = this.LIZIZ.invoke();
        c588420Mvl.getClass();
        Intrinsics.checkNotNullParameter(strInvoke, "<set-?>");
        c588420Mvl.LIZIZ = strInvoke;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ.LIZIZ);
        sb2.append("c0.d0");
        return StringBuilderCache.release(sb2);
    }

    public final void LJIILL() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LIZJ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LJIIJJI);
        for (BaseViewHolder baseViewHolder : this.LIZJ) {
            if (this.LJIIJJI.containsKey(baseViewHolder)) {
                this.LJIIJJI.put(baseViewHolder, Boolean.FALSE);
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZ.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EventExposureTime$reportAllCardExposure$2(arrayList, linkedHashMap, this, null), 2, null);
    }

    public static boolean LJIIJ(ECHybridListItemVO eCHybridListItemVO) {
        CardBusinessType cardBusinessType;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ = eCHybridListItemVO.LIZJ();
        if (eCNAMallCardExtraLIZJ != null && (cardBusinessType = eCNAMallCardExtraLIZJ.getCardBusinessType()) != null) {
            return Intrinsics.areEqual(cardBusinessType.isAd(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LJIIJJI(ECHybridListItemVO eCHybridListItemVO) {
        CardBusinessType cardBusinessType;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ = eCHybridListItemVO.LIZJ();
        if (eCNAMallCardExtraLIZJ != null && (cardBusinessType = eCNAMallCardExtraLIZJ.getCardBusinessType()) != null) {
            return Intrinsics.areEqual(cardBusinessType.isLife(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LJIIL(ECHybridListItemVO eCHybridListItemVO) {
        CardBusinessType cardBusinessType;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ = eCHybridListItemVO.LIZJ();
        if (eCNAMallCardExtraLIZJ != null && (cardBusinessType = eCNAMallCardExtraLIZJ.getCardBusinessType()) != null) {
            return Intrinsics.areEqual(cardBusinessType.isLive(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC582780Mmf
    public final void LJ(boolean z) {
        if (z) {
            LJI();
            if (!this.LIZJ.isEmpty()) {
                this.LIZLLL = System.currentTimeMillis();
                return;
            }
            return;
        }
        LJIILL();
        LJIIIZ(this.LIZLLL, System.currentTimeMillis());
    }

    public final void LJIILJJIL(BaseViewHolder baseViewHolder) {
        if (baseViewHolder instanceof C588490Mvs) {
            return;
        }
        this.LIZJ.remove(baseViewHolder);
        if (baseViewHolder.getAdapterPosition() <= this.LJFF) {
            this.LJFF = baseViewHolder.getAdapterPosition() - 1;
        }
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null) {
            itemData.L = System.currentTimeMillis();
        }
        if (baseViewHolder.getItemData() != null) {
            ECHybridListItemVO itemData2 = baseViewHolder.getItemData();
            if (itemData2 != null && itemData2.v) {
                return;
            }
            JSONObject jSONObjectLJII = LJII(baseViewHolder);
            if (jSONObjectLJII != null) {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("show_ecom_card_time", jSONObjectLJII, "com.bytedance.android.shopping.mall.feed.help.EventExposureTime", "com.bytedance.android.shopping.mall.feed.help.EventExposureTime", "onCardDetach", "(Lcom/bytedance/android/ec/hybrid/list/holder/BaseViewHolder;)V", "0");
            }
            if (!this.LIZJ.isEmpty() || !this.LIZ.LJFF) {
                return;
            }
            LJIIIZ(this.LIZLLL, System.currentTimeMillis());
        }
    }

    public final JSONObject LJII(BaseViewHolder baseViewHolder) {
        String str;
        List<ECExposureDataVO> exposureData;
        Object obj;
        Object obj2;
        boolean z;
        Object obj3;
        try {
            if (baseViewHolder.getItemData() == null || baseViewHolder.getAdapterPosition() < 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            ECHybridListItemVO itemData = baseViewHolder.getItemData();
            if (itemData != null) {
                ECTrackDataVO trackData = itemData.getTrackData();
                boolean z2 = true;
                String str2 = "";
                if (trackData == null || (exposureData = trackData.getExposureData()) == null) {
                    str = "";
                } else {
                    String str3 = "";
                    str = "";
                    for (ECExposureDataVO eCExposureDataVO : exposureData) {
                        if (Intrinsics.areEqual(eCExposureDataVO.getEventName(), "show_ecom_card")) {
                            Map<String, Object> params = eCExposureDataVO.getParams();
                            if (params != null) {
                                obj = params.get("ecom_type");
                            } else {
                                obj = null;
                            }
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "";
                            }
                            Map<String, Object> params2 = eCExposureDataVO.getParams();
                            if (params2 != null) {
                                obj2 = params2.get("btm");
                            } else {
                                obj2 = null;
                            }
                            if (obj2 instanceof String) {
                                str3 = (String) obj2;
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "";
                            }
                            if (str3.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                Map<String, Object> extra = eCExposureDataVO.getExtra();
                                if (extra != null) {
                                    obj3 = extra.get("btm");
                                } else {
                                    obj3 = null;
                                }
                                if (obj3 instanceof String) {
                                    str3 = (String) obj3;
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null) {
                                    str3 = "";
                                }
                            }
                        }
                    }
                    str2 = str3;
                }
                if (this.LIZ.LIZIZ.length() != 0) {
                    z2 = false;
                }
                if (z2) {
                    C588420Mvl c588420Mvl = this.LIZ;
                    String strInvoke = this.LIZIZ.invoke();
                    c588420Mvl.getClass();
                    Intrinsics.checkNotNullParameter(strInvoke, "<set-?>");
                    c588420Mvl.LIZIZ = strInvoke;
                }
                jSONObject.putOpt("page_name", this.LIZ.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZIZ);
                sb.append(str2);
                jSONObject.putOpt("btm", StringBuilderCache.release(sb));
                jSONObject.putOpt("item_type", itemData.getItemType());
                jSONObject.putOpt("ecom_type", str);
                jSONObject.putOpt("index", Integer.valueOf(baseViewHolder.getAdapterPosition() + this.LJIILIIL));
                jSONObject.putOpt("exposure_num", Integer.valueOf(itemData.H));
                jSONObject.putOpt("exposure_start", Long.valueOf(itemData.K));
                jSONObject.putOpt("exposure_end", Long.valueOf(itemData.L));
                jSONObject.putOpt("exposure_time", Long.valueOf(itemData.L - itemData.K));
                jSONObject.putOpt("recommend_info", itemData.LIZIZ());
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.eve31", "con6ep", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final void LJIILIIL(BaseViewHolder baseViewHolder) {
        String str;
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        String str2;
        ECTrackDataVO trackData2;
        HashMap<String, Object> trackCommonData2;
        EventExposureTime eventExposureTime = this;
        if (baseViewHolder instanceof C588490Mvs) {
            eventExposureTime.LJIILIIL = -1;
            return;
        }
        if (eventExposureTime.LIZJ.isEmpty()) {
            eventExposureTime.LIZLLL = System.currentTimeMillis();
        }
        eventExposureTime.LIZJ.add(baseViewHolder);
        eventExposureTime.LJFF = RangesKt___RangesKt.coerceAtLeast(eventExposureTime.LJFF, baseViewHolder.getAdapterPosition());
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null) {
            itemData.K = System.currentTimeMillis();
            itemData.H++;
        }
        if (baseViewHolder.getAdapterPosition() > eventExposureTime.LJI) {
            eventExposureTime.LJI = baseViewHolder.getAdapterPosition();
            ECHybridListItemVO itemData2 = baseViewHolder.getItemData();
            if (itemData2 != null) {
                String str3 = "";
                Object obj = null;
                if (!LJIIJ(itemData2) && !LJIIL(itemData2) && !LJIIJJI(itemData2)) {
                    if (eventExposureTime.LJIIIZ <= 1 && eventExposureTime.LJIIIIZZ <= 1 && eventExposureTime.LJII <= 1) {
                        eventExposureTime.LJIIIZ = 0;
                        eventExposureTime.LJIIIIZZ = 0;
                        eventExposureTime.LJII = 0;
                        eventExposureTime.LJIIJ = "";
                        return;
                    }
                    int adapterPosition = baseViewHolder.getAdapterPosition() + eventExposureTime.LJIILIIL;
                    ECHybridListItemVO itemData3 = baseViewHolder.getItemData();
                    if (itemData3 != null && (trackData2 = itemData3.getTrackData()) != null && (trackCommonData2 = trackData2.getTrackCommonData()) != null) {
                        obj = trackCommonData2.get("request_id");
                    }
                    if (!(obj instanceof String) || (str2 = (String) obj) == null) {
                        str2 = "";
                    }
                    int i = eventExposureTime.LJIIIZ;
                    if (i > 1) {
                        eventExposureTime.LJIILLIIL(i, adapterPosition, "ad", eventExposureTime.LJIIJ, str2);
                    }
                    int i2 = eventExposureTime.LJIIIIZZ;
                    if (i2 > 1) {
                        eventExposureTime.LJIILLIIL(i2, adapterPosition, "life", eventExposureTime.LJIIJ, str2);
                    }
                    int i3 = eventExposureTime.LJII;
                    if (i3 > 1) {
                        eventExposureTime.LJIILLIIL(i3, adapterPosition, "live", eventExposureTime.LJIIJ, str2);
                    }
                    eventExposureTime.LJIIIZ = 0;
                    eventExposureTime.LJIIIIZZ = 0;
                    eventExposureTime.LJII = 0;
                    eventExposureTime.LJIIJ = "";
                    return;
                }
                if (!LJIIJ(itemData2) && !LJIIL(itemData2) && !LJIIJJI(itemData2)) {
                    return;
                }
                ECHybridListItemVO itemData4 = baseViewHolder.getItemData();
                if (itemData4 != null && (trackData = itemData4.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
                    obj = trackCommonData.get("request_id");
                }
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    str3 = str;
                }
                int adapterPosition2 = baseViewHolder.getAdapterPosition() + eventExposureTime.LJIILIIL;
                if (LJIIJ(itemData2)) {
                    eventExposureTime.LJIIIZ++;
                }
                if (LJIIJJI(itemData2)) {
                    eventExposureTime.LJIIIIZZ++;
                }
                if (LJIIL(itemData2)) {
                    eventExposureTime.LJII++;
                }
                if (!LJIIJ(itemData2)) {
                    int i4 = eventExposureTime.LJIIIZ;
                    if (i4 > 1) {
                        String str4 = eventExposureTime.LJIIJ;
                        eventExposureTime = eventExposureTime;
                        eventExposureTime.LJIILLIIL(i4, adapterPosition2, "ad", str4, str3);
                    }
                    eventExposureTime.LJIIIZ = 0;
                }
                if (!LJIIJJI(itemData2)) {
                    int i5 = eventExposureTime.LJIIIIZZ;
                    if (i5 > 1) {
                        String str5 = eventExposureTime.LJIIJ;
                        eventExposureTime = eventExposureTime;
                        eventExposureTime.LJIILLIIL(i5, adapterPosition2, "life", str5, str3);
                    }
                    eventExposureTime.LJIIIIZZ = 0;
                }
                if (!LJIIL(itemData2)) {
                    int i6 = eventExposureTime.LJII;
                    if (i6 > 1) {
                        String str6 = eventExposureTime.LJIIJ;
                        eventExposureTime = eventExposureTime;
                        eventExposureTime.LJIILLIIL(i6, adapterPosition2, "live", str6, str3);
                    }
                    eventExposureTime.LJII = 0;
                }
                eventExposureTime.LJIIJ = str3;
            }
        }
    }

    public final void LJIIIZ(long j, long j2) {
        this.LIZLLL = 0L;
        if (j <= 0 || j2 <= 0 || j2 - j < 100) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZ.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EventExposureTime$gulShowReport$1(this, j, j2, null), 2, null);
    }

    public EventExposureTime(C588420Mvl ctx, Function0<String> getBtm) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(getBtm, "getBtm");
        this.LIZ = ctx;
        this.LIZIZ = getBtm;
        this.LIZJ = new LinkedHashSet();
        this.LJFF = -1;
        this.LJI = -1;
        this.LJIIJ = "";
        this.LJIIJJI = new LinkedHashMap();
        this.LJIILJJIL = new Rect();
        InterfaceC588430Mvm interfaceC588430Mvm = ctx.LIZLLL;
        if (interfaceC588430Mvm != null) {
            interfaceC588430Mvm.LIZIZ(this);
        }
        InterfaceC588430Mvm interfaceC588430Mvm2 = ctx.LIZLLL;
        if (interfaceC588430Mvm2 != null) {
            interfaceC588430Mvm2.LJI(this);
        }
        if (Intrinsics.areEqual(ctx.LIZ, "xtab_homepage") || Intrinsics.areEqual(ctx.LIZ, "order_homepage")) {
            this.LJIILIIL = -1;
        }
    }

    public final void LJIILLIIL(int i, int i2, String str, String str2, String str3) {
        BuildersKt__Builders_commonKt.launch$default(this.LIZ.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EventExposureTime$reportRepeat$1(this, i, i2, str2, str3, str, null), 2, null);
    }
}
