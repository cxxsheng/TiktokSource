package kotlin.jvm.internal;

import X.C0DU9;
import X.C0DUQ;
import X.C0E27;
import X.C0E2C;
import X.C344860DXd;
import X.C353740Dn7;
import X.InterfaceC330490Cqi;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer;
import com.bytedance.android.shopping.buynow.controller.CheckPayStatusController;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.viewmodel.CartState;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.android.shopping.store.slicecard.viewmanager.ShopPriceViewManager;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.IListState;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.ListViewModel;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiInDoorBottomBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.ObservableEmitter;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ALambdaS112S0101000_7 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(int i, View view, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(int i, AnchorV4VM anchorV4VM, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = anchorV4VM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(int i, NewCartActivity newCartActivity, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = newCartActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S0101000_7(int i, int i2, ListMiddleware<S, T, P> listMiddleware) {
        super(1);
        this.$t = listMiddleware;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(int i, Boolean bool, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(ECHotAtmosphereView eCHotAtmosphereView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = eCHotAtmosphereView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(CartViewModel cartViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = cartViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(SearchSuggestWord searchSuggestWord, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = searchSuggestWord;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(ShopPriceViewManager shopPriceViewManager, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = shopPriceViewManager;
        this.i1 = i;
    }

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CartViewModel) aLambdaS112S0101000_7.l0).setState(new ALambdaS22S0001000_7(aLambdaS112S0101000_7.i1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        Function2<? super Integer, ? super Float, Unit> function2 = ((VideoHolderBuilder) aLambdaS112S0101000_7.l0).l;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aLambdaS112S0101000_7.i1), Float.valueOf(fFloatValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIJI(aLambdaS112S0101000_7.i1, (Boolean) aLambdaS112S0101000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((HeadVideoView) aLambdaS112S0101000_7.l0).b.h3(aLambdaS112S0101000_7.i1, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ItemMediaLayer) aLambdaS112S0101000_7.l0).a.h3(aLambdaS112S0101000_7.i1, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        C344860DXd c344860DXd;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0E2C c0e2cLIZJ = ((C0E27) aLambdaS112S0101000_7.l0).LIZ.LIZJ(aLambdaS112S0101000_7.i1);
        if (c0e2cLIZJ != null && (c344860DXd = c0e2cLIZJ.LIZIZ) != null) {
            C0DU9.LJII(c344860DXd.d, true);
        }
        ((C0E27) aLambdaS112S0101000_7.l0).LIZLLL.setVisibility(4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        ListState it = (ListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS112S0101000_7.i1 >= 0) {
            it.getList().size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it.getList());
        mutableList.remove(aLambdaS112S0101000_7.i1);
        ListMiddleware listMiddleware = (ListMiddleware) aLambdaS112S0101000_7.l0;
        listMiddleware.getClass();
        listMiddleware.setSubstate(new ALambdaS480S0200000_7(mutableList, (List<Object>) listMiddleware, (ListMiddleware<State, Object, Payload>) 179));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!((ObservableEmitter) aLambdaS112S0101000_7.l0).isDisposed()) {
            if (bitmap == null) {
                ((ObservableEmitter) aLambdaS112S0101000_7.l0).onError(new Throwable("load remote url fails"));
            } else {
                ((ObservableEmitter) aLambdaS112S0101000_7.l0).onNext(new C0DUQ(aLambdaS112S0101000_7.i1, bitmap));
                ((ObservableEmitter) aLambdaS112S0101000_7.l0).onComplete();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setCornerRadius(DimensUtilKt.getDp(12));
        shapeDrawable.stroke(new ALambdaS22S0001000_7(aLambdaS112S0101000_7.i1, 5));
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PoiInDoorBottomBar) aLambdaS112S0101000_7.l0).getContext(), R.color.__res_0x7f060226));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CartDialogFragment,");
        sb.append(aLambdaS112S0101000_7.i1);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS112S0101000_7.l0, R.id.fp9);
        if (textView != null) {
            textView.setText(strRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CartFragment,");
        sb.append(aLambdaS112S0101000_7.i1);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS112S0101000_7.l0, R.id.fp9);
        if (textView != null) {
            textView.setText(strRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        CartState it = (CartState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CartActivity,");
        sb.append(aLambdaS112S0101000_7.i1);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = (TextView) ((NewCartActivity) aLambdaS112S0101000_7.l0).findViewById(R.id.fp9);
        if (textView != null) {
            textView.setText(strRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        int iDoubleValue;
        Object obj2;
        String string;
        Double doubleOrNull;
        Map map = (Map) obj;
        int i = 0;
        if (map != null && (obj2 = map.get("cart_num")) != null && (string = obj2.toString()) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(string)) != null) {
            iDoubleValue = (int) doubleOrNull.doubleValue();
        } else {
            iDoubleValue = 0;
        }
        if (aLambdaS112S0101000_7.i1 != iDoubleValue) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (iDoubleValue == 0) {
                if (aLambdaS112S0101000_7.i1 > 0) {
                    i = 1;
                }
            } else if (iDoubleValue > 0 && aLambdaS112S0101000_7.i1 == 0) {
                i = 2;
            }
            linkedHashMap.put("cart_num", Integer.valueOf(aLambdaS112S0101000_7.i1));
            linkedHashMap.put("animation_type", Integer.valueOf(i));
            ((AnchorV4VM) aLambdaS112S0101000_7.l0).setState(new ALambdaS891S0100000_7(linkedHashMap, (Map<String, ?>) 204));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        IListState setState = (IListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = setState.getSubstate().getList();
        if (aLambdaS112S0101000_7.i1 >= 0) {
            list.size();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.remove(aLambdaS112S0101000_7.i1);
        ListState substate = setState.getSubstate();
        Object objNewSubstate = setState.newSubstate(substate.copy(substate.payload, mutableList, substate.refresh, substate.loadMore, ((ListViewModel) aLambdaS112S0101000_7.l0).createEmpty(setState.getSubstate(), mutableList)));
        Intrinsics.checkNotNull(objNewSubstate, "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel");
        return (IListState) objNewSubstate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        int i;
        String strValueOf;
        SpannableStringBuilderEnv size = (SpannableStringBuilderEnv) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) aLambdaS112S0101000_7.l0;
        long j = aLambdaS112S0101000_7.i1;
        eCHotAtmosphereView.getClass();
        if (j >= 1000000) {
            i = 10000;
        } else {
            i = 1;
        }
        long j2 = i * 100;
        if (j % j2 == 0) {
            strValueOf = String.valueOf(j / j2);
        } else if (j % (i * 10) == 0) {
            strValueOf = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / (i * 100.0d))}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        } else {
            strValueOf = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / (i * 100.0d))}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        }
        size.append(strValueOf);
        if (aLambdaS112S0101000_7.i1 >= 1000000) {
            Context context = ((ECHotAtmosphereView) aLambdaS112S0101000_7.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            size.append(PluginResourcesKt.string(context, R.string.__res_0x7f118343));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        View itemLayout = (View) obj;
        Intrinsics.checkNotNullParameter(itemLayout, "itemLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemLayout, new ViewGroup.LayoutParams(-2, -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemLayout, R.id.y65);
        SearchSuggestWord searchSuggestWord = (SearchSuggestWord) aLambdaS112S0101000_7.l0;
        int i = aLambdaS112S0101000_7.i1;
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String trimWord = searchSuggestWord.getTrimWord();
        if (trimWord == null) {
            trimWord = searchSuggestWord.getWord();
        }
        textView.setText(trimWord);
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1089071069);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxWidth(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemLayout, R.id.g9c);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(ExtensionsKt.LIZ(10), ExtensionsKt.LIZ(6), ExtensionsKt.LIZ(10), ExtensionsKt.LIZ(6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ViewGroup.LayoutParams(-2, -2));
        final CardView cardView = new CardView(itemLayout.getContext());
        cardView.setCardBackgroundColor(219551779);
        cardView.setCardElevation(0.0f);
        TimonTransmit.android_view_View_post(cardView, new Runnable() { // from class: X.0E4P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                cardView.setRadius(r2.getHeight() / 2.0f);
            }
        });
        cardView.addView(itemLayout);
        return cardView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setBasePriceTextSize(Math.round(SlcDimensExtensionsKt.slcSpFloat((Number) 18, ((ShopPriceViewManager) aLambdaS112S0101000_7.l0).getTemplateContext().getTemplateDisplayMetrics())));
        it.setYuanSymbolTextSizeRatio(0.7222222f);
        it.setPriceDecimalTextSizeRatio(0.7222222f);
        it.setYuanSymbolMarginRight(SlcDimensExtensionsKt.slcDp((Number) 1, ((ShopPriceViewManager) aLambdaS112S0101000_7.l0).getTemplateContext().getTemplateDisplayMetrics()));
        it.setYuanSymbolBold(true);
        it.setPrefixAlignOffset(0.0f);
        it.setSuffixTextBold(false);
        it.setSuffixTextSizeRatio(0.6111111f);
        it.setSuffixTextMarginLeft(SlcDimensExtensionsKt.slcDp((Number) 2, ((ShopPriceViewManager) aLambdaS112S0101000_7.l0).getTemplateContext().getTemplateDisplayMetrics()));
        it.setSuffixAlignOffset(1.0f);
        it.setPriceTypeface((Typeface) ((ShopPriceViewManager) aLambdaS112S0101000_7.l0).L4.getValue());
        it.setHideYuanSymbol(false);
        it.setPrefixMarginRight(SlcDimensExtensionsKt.slcDp((Number) 4, ((ShopPriceViewManager) aLambdaS112S0101000_7.l0).getTemplateContext().getTemplateDisplayMetrics()));
        it.setPrefixTextBold(false);
        it.setPrefixTextColor(aLambdaS112S0101000_7.i1);
        it.setPrefixTextSizeRatio(0.647f);
        it.setPriceBold(true);
        it.setPriceTextColor(aLambdaS112S0101000_7.i1);
        it.setSuffixTextColor(aLambdaS112S0101000_7.i1);
        it.setYuanSymbolBold(false);
        it.setYuanSymbolMarginRight(SlcDimensExtensionsKt.slcDp((Number) 1, ((ShopPriceViewManager) aLambdaS112S0101000_7.l0).getTemplateContext().getTemplateDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS112S0101000_7 aLambdaS112S0101000_7, Object obj) {
        String logId;
        Object objCreateFailure;
        Object obj2;
        Object obj3;
        Map map;
        Map map2;
        CheckPayStatusController.QueryPayStatusException queryPayStatusException;
        Throwable th = (Throwable) obj;
        BuyNowLog.LIZLLL("selfPayAndCheck", "check pay status api request fails completely, triggering onError");
        Object obj4 = null;
        if ((th instanceof CheckPayStatusController.QueryPayStatusException) && (queryPayStatusException = (CheckPayStatusController.QueryPayStatusException) th) != null) {
            logId = queryPayStatusException.getLogId();
        } else {
            logId = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPayResult request success logID: ");
        sb.append(logId);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            ECLogService eCLogService = ECLogService.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buynow_");
            sb2.append("CheckPayStatusController");
            ILogger.DefaultImpls.w$default(eCLogService.tag(StringBuilderCache.release(sb2)), msg, null, 2, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.buy.tra8.buy1", "w", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        BuyNowViewModel buyNowViewModelXV = ((CheckPayStatusController) aLambdaS112S0101000_7.l0).LIZIZ.xV();
        buyNowViewModelXV.getClass();
        buyNowViewModelXV.h = "Fail";
        Map<String, ? extends Object> map3 = ((CheckPayStatusController) aLambdaS112S0101000_7.l0).LJI;
        if (map3 != null) {
            obj2 = map3.get("pay_params");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
            obj3 = map2.get("sdk_info");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Map) {
            map = (Map) obj3;
        } else {
            map = null;
        }
        C353740Dn7 c353740Dn7 = ((CheckPayStatusController) aLambdaS112S0101000_7.l0).LIZIZ.xV().c;
        if (map != null) {
            obj4 = map.get(MiPushMessage.KEY_EXTRA);
        }
        String strValueOf = String.valueOf(obj4);
        c353740Dn7.getClass();
        c353740Dn7.LIZ("wallet_cashier_ds_callback_sdk", MapsKt__MapsKt.mapOf(TuplesKt.to("result", 0), TuplesKt.to(MiPushMessage.KEY_EXTRA, strValueOf)));
        ((CheckPayStatusController) aLambdaS112S0101000_7.l0).LIZLLL(aLambdaS112S0101000_7.i1, false);
        BuyNowViewModel buyNowViewModelXV2 = ((CheckPayStatusController) aLambdaS112S0101000_7.l0).LIZIZ.xV();
        buyNowViewModelXV2.getClass();
        buyNowViewModelXV2.j = "PayFail";
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S0101000_7(ObservableEmitter observableEmitter, ObservableEmitter<C0DUQ> observableEmitter2, int i) {
        super(1);
        this.$t = i;
        this.l0 = observableEmitter;
        this.i1 = observableEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(ItemMediaLayer itemMediaLayer, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = itemMediaLayer;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(VideoHolderBuilder videoHolderBuilder, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = videoHolderBuilder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(C0E27 c0e27, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0e27;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(HeadVideoView headVideoView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = headVideoView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(PoiInDoorBottomBar poiInDoorBottomBar, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = poiInDoorBottomBar;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(CheckPayStatusController checkPayStatusController, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = checkPayStatusController;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0101000_7(ListViewModel listViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = listViewModel;
        this.i1 = i;
    }
}
