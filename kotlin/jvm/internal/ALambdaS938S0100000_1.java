package kotlin.jvm.internal;

import X.C03B7;
import X.C0UKK;
import X.C1039703vE;
import X.C1068800doJ;
import X.C1107600eot;
import X.C1107610eou;
import X.C970203k1;
import X.InterfaceC1103330ei0;
import X.InterfaceC1107450eoe;
import X.InterfaceC1992507kW;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.feedguide.NewPersonTaskComponentComponent;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelperKt$setScaleValue$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.search.smart.feature.SearchSmartFeatureConfig;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ALambdaS938S0100000_1 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(NewPersonTaskComponentComponent newPersonTaskComponentComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = newPersonTaskComponentComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(SearchSmartFeatureConfig searchSmartFeatureConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchSmartFeatureConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(CoinPendantManager coinPendantManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = coinPendantManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS938S0100000_1(Function1 function1, Function1<? super Integer, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(C03B7 c03b7, int i) {
        super(2);
        this.$t = i;
        this.l0 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(ImageView imageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(DuxImageView duxImageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = duxImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(CoinPendantView coinPendantView, int i) {
        super(2);
        this.$t = i;
        this.l0 = coinPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(C970203k1 c970203k1, int i) {
        super(2);
        this.$t = i;
        this.l0 = c970203k1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS938S0100000_1(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((ImageView) aLambdaS938S0100000_1.l0).setImageBitmap((Bitmap) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((DuxImageView) aLambdaS938S0100000_1.l0).setBackground(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((DuxImageView) aLambdaS938S0100000_1.l0).setBackground(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        DmtToast.makeNegativeToast((Context) aLambdaS938S0100000_1.l0, iIntValue).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        DmtToast.makeNegativeToast((Context) aLambdaS938S0100000_1.l0, R.string.__res_0x7f110288).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((Bundle) aLambdaS938S0100000_1.l0).putString(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((Bundle) aLambdaS938S0100000_1.l0).putString(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((Bundle) aLambdaS938S0100000_1.l0).putString(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        ((Bundle) aLambdaS938S0100000_1.l0).putString(key, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ((NewPersonTaskComponentComponent) aLambdaS938S0100000_1.l0).LJJZ(iIntValue, aweme);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS938S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS938S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS938S0100000_1.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS938S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS938S0100000_1.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        C03B7 c03b7 = (C03B7) aLambdaS938S0100000_1.l0;
        if (str == null) {
            str = "";
        }
        c03b7.LIZJ(str2, str, false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((Bundle) aLambdaS938S0100000_1.l0).putString(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((View) aLambdaS938S0100000_1.l0).setAlpha(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS938S0100000_1.l0, R.id.lal).setBackground(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS938S0100000_1.l0, R.id.n_v_res_0x7f0a5fbb).setBackground(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1068800doJ.LIZ((C03B7) aLambdaS938S0100000_1.l0, key, value, InterfaceC1992507kW.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String businessName = (String) obj;
        List<String> list = (List) obj2;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(list, "list");
        ((SearchSmartFeatureConfig) aLambdaS938S0100000_1.l0).add(businessName, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String businessName = (String) obj;
        List<String> list = (List) obj2;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(list, "list");
        ((SearchSmartFeatureConfig) aLambdaS938S0100000_1.l0).add(businessName, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String businessName = (String) obj;
        List<String> list = (List) obj2;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(list, "list");
        ((SearchSmartFeatureConfig) aLambdaS938S0100000_1.l0).add(businessName, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String businessName = (String) obj;
        List<String> list = (List) obj2;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(list, "list");
        ((SearchSmartFeatureConfig) aLambdaS938S0100000_1.l0).add(businessName, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String businessName = (String) obj;
        List<String> list = (List) obj2;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(list, "list");
        ((SearchSmartFeatureConfig) aLambdaS938S0100000_1.l0).add(businessName, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        View view = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) fFloatValue;
            }
            view.requestLayout();
        }
        Function1 function1 = (Function1) aLambdaS938S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Integer.valueOf((int) fFloatValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        List<View> list = ((C970203k1) aLambdaS938S0100000_1.l0).LIZIZ;
        if (list != null) {
            IMExtKt.LJIJJLI(new ALambdaS27S0100001_1(list, (List<? extends View>) fFloatValue, 0), (ImSharePanelPopoverHelperKt$setScaleValue$1) new Function1<Exception, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelperKt$setScaleValue$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception it = exc;
                    Intrinsics.checkNotNullParameter(it, "it");
                    IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL_REMOVE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setScaleValue, ");
                    sb.append(it.getMessage());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        View view = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) fFloatValue;
            }
            view.requestLayout();
        }
        Function1 function1 = (Function1) aLambdaS938S0100000_1.l0;
        if (function1 != null) {
            function1.invoke(Integer.valueOf((int) fFloatValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String strLJI;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        CoinPendantManager coinPendantManager = (CoinPendantManager) aLambdaS938S0100000_1.l0;
        InterfaceC1107450eoe interfaceC1107450eoe = coinPendantManager.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS832S0100000_1(coinPendantManager, 543));
        }
        C1107600eot c1107600eot = ((CoinPendantManager) aLambdaS938S0100000_1.l0).e;
        if (c1107600eot == null || (strLJI = c1107600eot.LJI()) == null) {
            strLJI = "";
        }
        C1107610eou.LJII(strLJI, "minor");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String strLJI;
        C1107600eot c1107600eot;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((CoinPendantView) aLambdaS938S0100000_1.l0).setAlpha(1.0f);
        Object obj3 = null;
        CoinHideManager.LIZIZ(-1, null, true);
        C1039703vE.LIZ.getClass();
        Object obj4 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj4 == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (obj4 instanceof C0UKK) {
            obj3 = obj4;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj3;
        if (interfaceC1103330ei0 == null || (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) == null || (strLJI = c1107600eot.LJI()) == null) {
            strLJI = "";
        }
        C1107610eou.LJII(strLJI, "major");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS938S0100000_1 aLambdaS938S0100000_1, Object obj, Object obj2) {
        String strLJI;
        C1107600eot c1107600eot;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((CoinPendantView) aLambdaS938S0100000_1.l0).setAlpha(1.0f);
        C1039703vE.LIZ.getClass();
        Object obj3 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj3 == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj3 instanceof C0UKK)) {
            obj3 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj3;
        if (interfaceC1103330ei0 == null || (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) == null || (strLJI = c1107600eot.LJI()) == null) {
            strLJI = "";
        }
        C1107610eou.LJII(strLJI, "minor");
        return Unit.INSTANCE;
    }
}
