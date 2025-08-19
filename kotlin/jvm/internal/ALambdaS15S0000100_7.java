package kotlin.jvm.internal;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperienceKt;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfosConfig;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryRecommendResp;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS15S0000100_7 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0000100_7(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        priceBuilder.setPriceDecimalTextSizeRatio(1.0f);
        priceBuilder.setYuanSymbolTextSizeRatio(1.0f);
        priceBuilder.setYuanSymbolMarginRight(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceInFen(Long.valueOf(aLambdaS15S0000100_7.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS15S0000100_7 aLambdaS15S0000100_7, Object obj) {
        List<CKGenericTemplateModel> arrayList;
        DataInfos data_infos;
        GenericTemplateCategoryRecommendResp config = (GenericTemplateCategoryRecommendResp) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getStatus_code() == 0) {
            AppCoverGenericTemplateService.LJII.put(String.valueOf(aLambdaS15S0000100_7.j0), config);
            DataInfosConfig data = config.getData();
            if (data != null && (data_infos = data.getData_infos()) != null) {
                arrayList = data_infos.getTemplate_list();
            } else {
                arrayList = null;
            }
            CoverDiagnoseExperienceKt.recommendCoverTemplateLog("AppCoverGenericTemplateService >>> requestPixelRecommendCoverTemplate >>> new requestTemplateRecommendList");
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            return Observable.just(arrayList);
        }
        return Observable.just(new ArrayList());
    }
}
