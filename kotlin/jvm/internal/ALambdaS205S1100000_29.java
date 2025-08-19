package kotlin.jvm.internal;

import X.C1365630lX4;
import X.C732290ShE;
import X.C733600SjL;
import X.InterfaceC1659530tB6;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.impl.schema.SchemaUtils$registerPageBtmWithSchemaAsync$1;
import com.bytedance.android.xr.business.floatwindow.FlowerFloatWidget;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS205S1100000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(SchemaUtils$registerPageBtmWithSchemaAsync$1 schemaUtils$registerPageBtmWithSchemaAsync$1, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = schemaUtils$registerPageBtmWithSchemaAsync$1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(FlowerFloatWidget flowerFloatWidget, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = flowerFloatWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(String str, XReadableMap xReadableMap, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = xReadableMap;
    }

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        ((TextStickerInputLayoutV3.Template) aLambdaS205S1100000_29.l1).LIZIZ(aLambdaS205S1100000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        ((StickerPanelUIComponent) aLambdaS205S1100000_29.l1).F0(aLambdaS205S1100000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        ((StickerPanelUIComponent) aLambdaS205S1100000_29.l1).F0(aLambdaS205S1100000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        ((TextView) aLambdaS205S1100000_29.l1).setText(aLambdaS205S1100000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        ((TextStickerInputLayoutV3.Template) aLambdaS205S1100000_29.l1).LIZIZ(aLambdaS205S1100000_29.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm: ");
        sb.append(aLambdaS205S1100000_29.s0);
        sb.append(", bcm: ");
        sb.append((XReadableMap) aLambdaS205S1100000_29.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        TextView textView = ((FlowerFloatWidget) aLambdaS205S1100000_29.l1).f7364t;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipView");
            textView = null;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS205S1100000_29.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        DmtStatusView dmtStatusView = ((SeriesVideoPlayDetailPageFragment) aLambdaS205S1100000_29.l1).c;
        Intrinsics.checkNotNullExpressionValue(dmtStatusView, "access$getMStatusView$p$s-153223032(...)");
        return SeriesVideoPlayDetailPageFragment.tW(dmtStatusView, aLambdaS205S1100000_29.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        String str;
        PaymentSettingEnterParam paymentSettingEnterParam = ((PaymentInfoSettingActivity) aLambdaS205S1100000_29.l1).e;
        if (paymentSettingEnterParam != null) {
            str = paymentSettingEnterParam.f;
        } else {
            str = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(str, aLambdaS205S1100000_29.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        String str;
        PaymentSettingEnterParam paymentSettingEnterParam = ((PaymentInfoSettingActivity) aLambdaS205S1100000_29.l1).e;
        if (paymentSettingEnterParam != null) {
            str = paymentSettingEnterParam.d;
        } else {
            str = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(str, aLambdaS205S1100000_29.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        String str;
        PaymentSettingEnterParam paymentSettingEnterParam = ((PaymentInfoSettingActivity) aLambdaS205S1100000_29.l1).e;
        if (paymentSettingEnterParam != null) {
            str = paymentSettingEnterParam.b;
        } else {
            str = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(str, aLambdaS205S1100000_29.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("neither view nor fragment\n");
        sb.append("schema: ");
        sb.append(((SchemaUtils$registerPageBtmWithSchemaAsync$1) aLambdaS205S1100000_29.l1).LIZIZ);
        sb.append('\n');
        sb.append("page: ");
        sb.append(aLambdaS205S1100000_29.s0);
        sb.append('\n');
        sb.append("defaultPageBtm: ");
        sb.append(((SchemaUtils$registerPageBtmWithSchemaAsync$1) aLambdaS205S1100000_29.l1).LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        String effectID;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        C733600SjL c733600SjL = ((CoverTextRootComponent) aLambdaS205S1100000_29.l1).r;
        if (c733600SjL != null && (c732290ShE = c733600SjL.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            effectID = textTemplateStickerModel.getEffectID();
        } else {
            effectID = null;
        }
        if (Intrinsics.areEqual(effectID, aLambdaS205S1100000_29.s0)) {
            ((CoverTextRootComponent) aLambdaS205S1100000_29.l1).u0(aLambdaS205S1100000_29.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        IFeedDataContext iFeedDataContextFeedDataContext;
        DuxToast.showText(((C1365630lX4) aLambdaS205S1100000_29.l1).getView().getContext(), R.string.__res_0x7f112d51);
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((C1365630lX4) aLambdaS205S1100000_29.l1).d.mFeedContext;
        if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            iFeedDataContextFeedDataContext.LJIIJ(aLambdaS205S1100000_29.s0, "none");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS205S1100000_29 aLambdaS205S1100000_29) {
        if (((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).p && Intrinsics.areEqual(aLambdaS205S1100000_29.s0, "default") && ((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).V0()) {
            ((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).P0().LLLLLLLLL();
        } else if (((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).F0().LIZIZ(((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).O0().Ae().getData().getAudioData(), ((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).O0().r5().getData()) && ((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).V0()) {
            ((NewInfiniSubtitleViewComponent) aLambdaS205S1100000_29.l1).P0().LLLLLLLLL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = seriesVideoPlayDetailPageFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(TextView textView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = textView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(TextStickerInputLayoutV3.Template template, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = template;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(C1365630lX4 c1365630lX4, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1365630lX4;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = newInfiniSubtitleViewComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(StickerPanelUIComponent stickerPanelUIComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = stickerPanelUIComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(CoverTextRootComponent coverTextRootComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = coverTextRootComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S1100000_29(PaymentInfoSettingActivity paymentInfoSettingActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = paymentInfoSettingActivity;
        this.s0 = str;
    }
}
