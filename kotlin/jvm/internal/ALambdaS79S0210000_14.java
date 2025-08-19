package kotlin.jvm.internal;

import X.C5643021u;
import X.C583200MnL;
import X.C585240Mqd;
import X.C587350Mu2;
import X.C589380MxJ;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.room.coupon.ReferralCoupon;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.api.mall.model.SingleCardData;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.impl.ECMallHomepageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.Priority;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public class ALambdaS79S0210000_14 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S0210000_14 aLambdaS79S0210000_14) {
        ((ECMallFragment) aLambdaS79S0210000_14.l1).showErrorView();
        Function1 function1 = (Function1) aLambdaS79S0210000_14.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS79S0210000_14.l1;
        eCMallFragment.p4 = false;
        Lazy<String> lazy = ECMallHomepageService.LJIIIZ;
        C583200MnL.LIZIZ(eCMallFragment, aLambdaS79S0210000_14.z2, false);
        IECNativeHomeHost iECNativeHomeHost = ((ECMallFragment) aLambdaS79S0210000_14.l1).V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.Jw();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S0210000_14 aLambdaS79S0210000_14) {
        ECMallFeed eCMallFeed;
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS79S0210000_14.l1;
        if (!eCMallFragment.x2 && (eCMallFeed = eCMallFragment.e) != null) {
            eCMallFeed.LJJJJJ();
        }
        ECMallFragment eCMallFragment2 = (ECMallFragment) aLambdaS79S0210000_14.l1;
        eCMallFragment2.zV(null, new ALambdaS42S0210000_14((Function1) aLambdaS79S0210000_14.l0, (Function1<? super Boolean, Unit>) eCMallFragment2, (ECMallFragment) aLambdaS79S0210000_14.z2, true), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS79S0210000_14 aLambdaS79S0210000_14) {
        ((ECMallFragment) aLambdaS79S0210000_14.l1).showErrorView();
        Function1 function1 = (Function1) aLambdaS79S0210000_14.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS79S0210000_14.l1;
        eCMallFragment.p4 = false;
        Lazy<String> lazy = ECMallHomepageService.LJIIIZ;
        C583200MnL.LIZIZ(eCMallFragment, aLambdaS79S0210000_14.z2, false);
        IECNativeHomeHost iECNativeHomeHost = ((ECMallFragment) aLambdaS79S0210000_14.l1).V0;
        if (iECNativeHomeHost != null) {
            iECNativeHomeHost.Jw();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S0210000_14 aLambdaS79S0210000_14) {
        IAdapterService iAdapterService;
        String str;
        ECRoomState eCRoomState = (ECRoomState) aLambdaS79S0210000_14.l1;
        Context context = (Context) aLambdaS79S0210000_14.l0;
        boolean z = aLambdaS79S0210000_14.z2;
        String str2 = eCRoomState.getEnterRoomParams().get("item_id");
        String str3 = eCRoomState.getEnterRoomParams().get("share_token");
        if (str2 != null && str3 != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            Uri.Builder builderLIZ = ReferralCoupon.LIZ(eCRoomState, EComABUtils.getLynxUrlConfig().LIZIZ(), str2, null);
            builderLIZ.appendQueryParameter("share_token", str3);
            if (z) {
                str = "end";
            } else {
                str = "live";
            }
            builderLIZ.appendQueryParameter("room_status", str);
            Uri uri = Uri.parse(builderLIZ.toString());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            IAdapterService.DefaultImpls.handleSchemaWithLive$default(iAdapterService, context, uri, false, null, 12, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS79S0210000_14 aLambdaS79S0210000_14) {
        String extra;
        String extra2;
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        int iLIZIZ;
        int size;
        int iLIZIZ2;
        ECHybridListItemDTO eCHybridListItemDTO;
        ECNAMallCardExtra extra3;
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#prefetchFirstScreenImagesFrom()@");
        sb.append(((DataEngineWrapper) aLambdaS79S0210000_14.l1).hashCode());
        sb.append(", start");
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HomePageBffDTO bff = ((HomePageDTO) aLambdaS79S0210000_14.l0).getBff();
        int iIntValue = 0;
        if (bff != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null) {
            DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) aLambdaS79S0210000_14.l1;
            boolean z = aLambdaS79S0210000_14.z2;
            iIntValue = 0;
            for (ECHybridListSectionDTO eCHybridListSectionDTO : sections) {
                if (Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "multi_in_one_section")) {
                    ArrayList<ECHybridListItemDTO> items = eCHybridListSectionDTO.getItems();
                    if (items != null) {
                        Iterator<ECHybridListItemDTO> it = items.iterator();
                        while (it.hasNext()) {
                            ECHybridListItemDTO next = it.next();
                            Integer itemType = next.getItemType();
                            int type = ECHybridListItemType.LYNX_CHIP_AREA_CARD.getType();
                            if (itemType != null && itemType.intValue() == type) {
                                ECNAMallCardExtra extra4 = next.getExtra();
                                if (extra4 != null) {
                                    iLIZIZ = C585240Mqd.LIZIZ(extra4, Priority.IMMEDIATE, dataEngineWrapper.LJIJJLI(), true);
                                } else {
                                    iLIZIZ = 0;
                                }
                                iIntValue += iLIZIZ;
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "favorite_section")) {
                    ArrayList<ECHybridListItemDTO> items2 = eCHybridListSectionDTO.getItems();
                    if (items2 != null) {
                        size = items2.size();
                    } else {
                        size = 0;
                    }
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(4, size);
                    for (int i = 0; i < iCoerceAtMost; i++) {
                        ArrayList<ECHybridListItemDTO> items3 = eCHybridListSectionDTO.getItems();
                        if (items3 != null && (eCHybridListItemDTO = items3.get(i)) != null && (extra3 = eCHybridListItemDTO.getExtra()) != null) {
                            iLIZIZ2 = C585240Mqd.LIZIZ(extra3, Priority.IMMEDIATE, dataEngineWrapper.LJIJJLI(), z);
                        } else {
                            iLIZIZ2 = 0;
                        }
                        iIntValue += iLIZIZ2;
                    }
                }
            }
        }
        HomePageBffDTO bff2 = ((HomePageDTO) aLambdaS79S0210000_14.l0).getBff();
        if (bff2 != null) {
            DataEngineWrapper dataEngineWrapper2 = (DataEngineWrapper) aLambdaS79S0210000_14.l1;
            SingleCardData popup = bff2.getPopup();
            if (popup != null && (extra2 = popup.getExtra()) != null) {
                iIntValue += ((Number) C5643021u.LIZ(0, new ALambdaS190S1100000_14(extra2, (String) dataEngineWrapper2.LJIJJLI(), (C587350Mu2<String>) 29))).intValue();
            }
            SingleCardData topBar = bff2.getTopBar();
            if (topBar != null && (extra = topBar.getExtra()) != null) {
                iIntValue += ((Number) C5643021u.LIZ(0, new ALambdaS190S1100000_14(extra, (String) dataEngineWrapper2.LJIJJLI(), (C587350Mu2<String>) 29))).intValue();
            }
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataEngineWrapper#prefetchFirstScreenImagesFrom()@");
        sb2.append(((DataEngineWrapper) aLambdaS79S0210000_14.l1).hashCode());
        sb2.append(", end, prefetchedCount = ");
        sb2.append(iIntValue);
        sb2.append(", duration = ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ECMallLogUtil.LIZLLL(c589380MxJ2, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S0210000_14(ECMallFragment eCMallFragment, ECMallFragment eCMallFragment2, Function1<? super Boolean, Unit> function1, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = eCMallFragment;
        this.l0 = eCMallFragment2;
        this.z2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0210000_14(DataEngineWrapper dataEngineWrapper, HomePageDTO homePageDTO, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = dataEngineWrapper;
        this.l0 = homePageDTO;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0210000_14(ECRoomState eCRoomState, Context context, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCRoomState;
        this.l0 = context;
        this.z2 = z;
    }
}
