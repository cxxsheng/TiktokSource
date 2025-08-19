package kotlin.jvm.internal;

import X.C0ODW;
import X.C0OKJ;
import X.C0OL1;
import X.InterfaceC620130ODw;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UIConfigFactory;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS29S0001000_14 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0001000_14(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceTextColor(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPriceTextColor(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        InterfaceC620130ODw it = (InterfaceC620130ODw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setMargin(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        C0OKJ it = (C0OKJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setMargin(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        design.fontSize(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.height(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        C0OL1 putImageFinalSetParam = (C0OL1) obj;
        Intrinsics.checkNotNullParameter(putImageFinalSetParam, "$this$putImageFinalSetParam");
        putImageFinalSetParam.LIZJ = Integer.valueOf(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        int i;
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        if (aLambdaS29S0001000_14.i0 == 1) {
            i = 46;
        } else {
            i = 59;
        }
        layout.width(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        int i;
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(38);
        if (aLambdaS29S0001000_14.i0 == 1) {
            i = 26;
        } else {
            i = 30;
        }
        layout.height(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 15));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) throws JSONException {
        ECShopHeadInfoBlock it = (ECShopHeadInfoBlock) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECMonitorService.Companion companion = ECMonitorService.Companion;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("preload_request", aLambdaS29S0001000_14.i0);
        companion.monitorEvent("ec_shop_info_request", jSONObject, null, null);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) throws JSONException {
        ECShopHeadInfoBlock it = (ECShopHeadInfoBlock) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECMonitorService.Companion companion = ECMonitorService.Companion;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("preload_request", aLambdaS29S0001000_14.i0);
        companion.monitorEvent("ec_shop_info_request", jSONObject, null, null);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        int i;
        C0ODW sectionInfo = (C0ODW) obj;
        Intrinsics.checkNotNullParameter(sectionInfo, "sectionInfo");
        int i2 = aLambdaS29S0001000_14.i0;
        if (i2 < sectionInfo.LIZ) {
            i = 1;
        } else if (i2 > sectionInfo.LIZIZ) {
            i = -1;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.design(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory module = (UIConfigFactory.StyleFactory) obj;
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.layout(new ALambdaS29S0001000_14(aLambdaS29S0001000_14.i0, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        layout.width(38);
        layout.height(aLambdaS29S0001000_14.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        int i = aLambdaS29S0001000_14.i0;
        design.radius(new float[]{i, i, i, i});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        int i;
        int i2;
        UIConfigFactory.StyleFactory.LayoutFactory layout = (UIConfigFactory.StyleFactory.LayoutFactory) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        if (aLambdaS29S0001000_14.i0 == 1) {
            i = 46;
        } else {
            i = 59;
        }
        layout.width(i);
        if (aLambdaS29S0001000_14.i0 == 1) {
            i2 = 26;
        } else {
            i2 = 30;
        }
        layout.height(i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS29S0001000_14 aLambdaS29S0001000_14, Object obj) {
        UIConfigFactory.StyleFactory.DesignFactory design = (UIConfigFactory.StyleFactory.DesignFactory) obj;
        Intrinsics.checkNotNullParameter(design, "$this$design");
        int i = aLambdaS29S0001000_14.i0;
        design.radius(new float[]{i, i, i, i});
        return Unit.INSTANCE;
    }
}
