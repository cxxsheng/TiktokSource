package kotlin.jvm.internal;

import X.C425330GfI;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedMobParam;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS8S0501000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0501000_9 aLambdaS8S0501000_9) {
        ((RecordInspireBottomPresenterLogic) aLambdaS8S0501000_9.l4).LIZ((TmpMaterialDetail) aLambdaS8S0501000_9.l2, (ICategory) aLambdaS8S0501000_9.l1, (Aweme) aLambdaS8S0501000_9.l0, aLambdaS8S0501000_9.i5, (RecordInspireDetailFeedMobParam) aLambdaS8S0501000_9.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0501000_9 aLambdaS8S0501000_9) {
        ((RecordInspireBottomPresenterLogic) aLambdaS8S0501000_9.l4).LIZ((TmpMaterialDetail) aLambdaS8S0501000_9.l2, (ICategory) aLambdaS8S0501000_9.l1, (Aweme) aLambdaS8S0501000_9.l0, aLambdaS8S0501000_9.i5, (RecordInspireDetailFeedMobParam) aLambdaS8S0501000_9.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0501000_9 aLambdaS8S0501000_9) {
        CreativeRecommendEffectMobModel effectRecommendMobModel;
        String str;
        ((RecordInspireBottomPresenterLogic) aLambdaS8S0501000_9.l4).LIZ((TmpMaterialDetail) aLambdaS8S0501000_9.l2, (ICategory) aLambdaS8S0501000_9.l1, (Aweme) aLambdaS8S0501000_9.l0, aLambdaS8S0501000_9.i5, (RecordInspireDetailFeedMobParam) aLambdaS8S0501000_9.l3);
        if (((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getType() == InspirationMaterialType.AigcEffect.getType()) {
            RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam = (RecordInspireDetailFeedMobParam) aLambdaS8S0501000_9.l3;
            String str2 = null;
            if (recordInspireDetailFeedMobParam != null) {
                effectRecommendMobModel = recordInspireDetailFeedMobParam.getEffectRecommendMobModel();
            } else {
                effectRecommendMobModel = null;
            }
            NewFaceStickerBean effect = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getEffect();
            if (effect != null) {
                str = effect.id;
            } else {
                str = null;
            }
            NewFaceStickerBean effect2 = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getEffect();
            if (effect2 != null) {
                str2 = effect2.bizExtra;
            }
            C425330GfI.LIZLLL(effectRecommendMobModel, str, str2, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0501000_9 aLambdaS8S0501000_9) {
        CreativeRecommendEffectMobModel effectRecommendMobModel;
        Long lValueOf;
        ((RecordInspireBottomPresenterLogic) aLambdaS8S0501000_9.l4).LIZJ((TmpMaterialDetail) aLambdaS8S0501000_9.l2, (ICategory) aLambdaS8S0501000_9.l1, aLambdaS8S0501000_9.i5);
        RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam = (RecordInspireDetailFeedMobParam) aLambdaS8S0501000_9.l3;
        String bizExtra = null;
        if (recordInspireDetailFeedMobParam != null) {
            effectRecommendMobModel = recordInspireDetailFeedMobParam.getEffectRecommendMobModel();
        } else {
            effectRecommendMobModel = null;
        }
        TemplateResponseItem template = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getTemplate();
        if (template != null) {
            lValueOf = Long.valueOf(template.getId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        TemplateResponseItem template2 = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getTemplate();
        if (template2 != null) {
            bizExtra = template2.getBizExtra();
        }
        C425330GfI.LIZJ(strValueOf, bizExtra, effectRecommendMobModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S0501000_9 aLambdaS8S0501000_9) {
        CreativeRecommendEffectMobModel effectRecommendMobModel;
        Long lValueOf;
        ((RecordInspireBottomPresenterLogic) aLambdaS8S0501000_9.l4).LIZJ((TmpMaterialDetail) aLambdaS8S0501000_9.l2, (ICategory) aLambdaS8S0501000_9.l1, aLambdaS8S0501000_9.i5);
        RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam = (RecordInspireDetailFeedMobParam) aLambdaS8S0501000_9.l3;
        String bizExtra = null;
        if (recordInspireDetailFeedMobParam != null) {
            effectRecommendMobModel = recordInspireDetailFeedMobParam.getEffectRecommendMobModel();
        } else {
            effectRecommendMobModel = null;
        }
        TemplateResponseItem template = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getTemplate();
        if (template != null) {
            lValueOf = Long.valueOf(template.getId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        TemplateResponseItem template2 = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getTemplate();
        if (template2 != null) {
            bizExtra = template2.getBizExtra();
        }
        C425330GfI.LIZJ(strValueOf, bizExtra, effectRecommendMobModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S0501000_9 aLambdaS8S0501000_9) {
        CreativeRecommendEffectMobModel effectRecommendMobModel;
        String string;
        ((RecordInspireBottomPresenterLogic) aLambdaS8S0501000_9.l4).LIZJ((TmpMaterialDetail) aLambdaS8S0501000_9.l2, (ICategory) aLambdaS8S0501000_9.l1, aLambdaS8S0501000_9.i5);
        RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam = (RecordInspireDetailFeedMobParam) aLambdaS8S0501000_9.l3;
        String bizExtra = null;
        if (recordInspireDetailFeedMobParam != null) {
            effectRecommendMobModel = recordInspireDetailFeedMobParam.getEffectRecommendMobModel();
        } else {
            effectRecommendMobModel = null;
        }
        TemplateResponseItem template = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getTemplate();
        if (template != null) {
            string = Long.valueOf(template.getId()).toString();
        } else {
            string = null;
        }
        TemplateResponseItem template2 = ((TmpMaterialDetail) aLambdaS8S0501000_9.l2).getTemplate();
        if (template2 != null) {
            bizExtra = template2.getBizExtra();
        }
        C425330GfI.LIZJ(string, bizExtra, effectRecommendMobModel);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0501000_9(RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, TmpMaterialDetail tmpMaterialDetail, ICategory iCategory, int i, Aweme aweme, RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam, int i2) {
        super(0);
        this.$t = i2;
        this.l4 = recordInspireBottomPresenterLogic;
        this.l2 = tmpMaterialDetail;
        this.l1 = iCategory;
        this.i5 = i;
        this.l0 = aweme;
        this.l3 = recordInspireDetailFeedMobParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0501000_9(RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, TmpMaterialDetail tmpMaterialDetail, ICategory iCategory, Aweme aweme, int i, RecordInspireDetailFeedMobParam recordInspireDetailFeedMobParam, int i2) {
        super(0);
        this.$t = i2;
        this.l4 = recordInspireBottomPresenterLogic;
        this.l2 = tmpMaterialDetail;
        this.l1 = iCategory;
        this.l0 = aweme;
        this.i5 = i;
        this.l3 = recordInspireDetailFeedMobParam;
    }
}
