package kotlin.jvm.internal;

import X.C0OHO;
import X.C2330211G3c;
import X.C585240Mqd;
import X.C589380MxJ;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.livesdk.livecommerce.livereplay.module.ECContainerUIModule;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECScrollProductCardPresenter;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.Priority;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public class ALambdaS8S0211000_14 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0211000_14 aLambdaS8S0211000_14) {
        if (aLambdaS8S0211000_14.z2) {
            ((ECScrollProductCardPresenter) aLambdaS8S0211000_14.l1).getQContext().getUiManager().setVisibility(ECContainerUIModule.class, aLambdaS8S0211000_14.i3);
        }
        C2330211G3c.LIZLLL((AbsECScrollProductCardBaseVideModel) aLambdaS8S0211000_14.l0, new C0OHO(false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0211000_14 aLambdaS8S0211000_14) {
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        ECHybridListSectionDTO eCHybridListSectionDTO;
        int size;
        int iLIZIZ;
        ECHybridListItemDTO eCHybridListItemDTO;
        ECNAMallCardExtra extra;
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEngineWrapper#prefetchImagesFrom()@");
        sb.append(((DataEngineWrapper) aLambdaS8S0211000_14.l1).hashCode());
        sb.append(", start, limit = ");
        sb.append(aLambdaS8S0211000_14.i3);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HomePageBffDTO bff = ((HomePageDTO) aLambdaS8S0211000_14.l0).getBff();
        int i = 0;
        if (bff != null && (feed = bff.getFeed()) != null && (sections = feed.getSections()) != null && (eCHybridListSectionDTO = (ECHybridListSectionDTO) CollectionsKt___CollectionsKt.firstOrNull((List) sections)) != null) {
            int i2 = aLambdaS8S0211000_14.i3;
            DataEngineWrapper dataEngineWrapper = (DataEngineWrapper) aLambdaS8S0211000_14.l1;
            boolean z = aLambdaS8S0211000_14.z2;
            ArrayList<ECHybridListItemDTO> items = eCHybridListSectionDTO.getItems();
            if (items != null) {
                size = items.size();
            } else {
                size = 0;
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, size);
            i = 0;
            for (int i3 = 0; i3 < iCoerceAtMost; i3++) {
                ArrayList<ECHybridListItemDTO> items2 = eCHybridListSectionDTO.getItems();
                if (items2 != null && (eCHybridListItemDTO = items2.get(i3)) != null && (extra = eCHybridListItemDTO.getExtra()) != null) {
                    iLIZIZ = C585240Mqd.LIZIZ(extra, Priority.IMMEDIATE, dataEngineWrapper.LJIJJLI(), z);
                } else {
                    iLIZIZ = 0;
                }
                i += iLIZIZ;
            }
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DataEngineWrapper#prefetchImagesFrom()@");
        sb2.append(((DataEngineWrapper) aLambdaS8S0211000_14.l1).hashCode());
        sb2.append(", end, limit = ");
        sb2.append(aLambdaS8S0211000_14.i3);
        sb2.append(", prefetchedCount = ");
        sb2.append(i);
        sb2.append(", duration = ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ECMallLogUtil.LIZLLL(c589380MxJ2, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0211000_14(DataEngineWrapper dataEngineWrapper, int i, HomePageDTO homePageDTO, boolean z, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = dataEngineWrapper;
        this.i3 = i;
        this.l0 = homePageDTO;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0211000_14(boolean z, ECScrollProductCardPresenter eCScrollProductCardPresenter, int i, AbsECScrollProductCardBaseVideModel absECScrollProductCardBaseVideModel, int i2) {
        super(0);
        this.$t = i2;
        this.z2 = z;
        this.l1 = eCScrollProductCardPresenter;
        this.i3 = i;
        this.l0 = absECScrollProductCardBaseVideModel;
    }
}
