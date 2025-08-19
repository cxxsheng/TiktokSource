package kotlin.jvm.internal;

import X.C0NY8;
import X.C0OP7;
import X.C0OQ0;
import X.C358950DvW;
import X.C589380MxJ;
import X.C623070OPe;
import X.InterfaceC607170Nku;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.hybrid.ECHybridMonitorHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.window.base.utils.taskmanager.ECWindowTaskManager;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardPriceComponent;
import com.bytedance.android.window.shop.home.presenter.ECWindowFloatLayerPresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.WindowTabHybridDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S1200100_14;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class ALambdaS29S0200100_14 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0200100_14 aLambdaS29S0200100_14, Object obj) {
        IECLiveHybridComponent it = (IECLiveHybridComponent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final ECWindowViewModel viewModel = ((ECWindowFloatLayerPresenter) aLambdaS29S0200100_14.l1).a0();
        final String strLIZJ = ((C0NY8) aLambdaS29S0200100_14.l0).LIZJ();
        final long j = aLambdaS29S0200100_14.j2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        LynxViewClient lynxViewClient = new LynxViewClient() { // from class: com.bytedance.android.window.shop.lifecycle.WindowBusinessMonitor$doWindowFloatMonitor$1
            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadFailed(final String str) {
                Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
                ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
                final ECWindowViewModel eCWindowViewModel = viewModel;
                final long j2 = j;
                final String str2 = strLIZJ;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.window.shop.lifecycle.WindowBusinessMonitor$doWindowFloatMonitor$1$onLoadFailed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        eCWindowViewModel.doEventAction("ec_shop_float_info", TuplesKt.to("window_open_time", String.valueOf(j2)), TuplesKt.to("schema", str2), TuplesKt.to("error_code", "0"), TuplesKt.to(MiPushMessage.KEY_DESC, str));
                        return Unit.INSTANCE;
                    }
                };
                eCWindowTaskManagerLIZ.getClass();
                ECWindowTaskManager.LIZ(function0);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onTimingSetup(Map<String, Object> map) {
                Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
                ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
                ALambdaS17S1200100_14 aLambdaS17S1200100_14 = new ALambdaS17S1200100_14(viewModel, (ECWindowViewModel) map, (Map<String, Object>) j, (long) strLIZJ, (String) 1);
                eCWindowTaskManagerLIZ.getClass();
                ECWindowTaskManager.LIZ(aLambdaS17S1200100_14);
            }
        };
        ECHybridMonitorHelper.INSTANCE.getClass();
        View implView = it.getImplView();
        if (implView instanceof LynxView) {
            ((LynxView) implView).addLynxViewClient(lynxViewClient);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS29S0200100_14 aLambdaS29S0200100_14, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        ((WindowTabHybridDataSource) aLambdaS29S0200100_14.l1).LJFF = Long.valueOf(aLambdaS29S0200100_14.j2);
        ((WindowTabHybridDataSource) aLambdaS29S0200100_14.l1).LJ.LIZ = false;
        ((InterfaceC607170Nku) aLambdaS29S0200100_14.l0).LJJIIZ(null);
        ((InterfaceC607170Nku) aLambdaS29S0200100_14.l0).onError("");
        ((WindowTabHybridDataSource) aLambdaS29S0200100_14.l1).LJ.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0200100_14 aLambdaS29S0200100_14, Object obj) throws JSONException {
        ((ECHybridNetworkTask) aLambdaS29S0200100_14.l0).LIZJ();
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS29S0200100_14.j2;
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute network task on error, duration = ");
        sb.append(jCurrentTimeMillis);
        sb.append(", repeatCount = ");
        sb.append(((Ref.IntRef) aLambdaS29S0200100_14.l1).element);
        sb.append(", url = ");
        sb.append(((ECHybridNetworkTask) aLambdaS29S0200100_14.l0).LIZIZ.LIZ);
        sb.append(", error = ");
        sb.append((Throwable) obj);
        ECMallLogUtil.LIZIZ(c589380MxJ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0200100_14 aLambdaS29S0200100_14, Object obj) {
        boolean zBooleanValue;
        Boolean boolLIZIZ;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJIIIIZZ = C0OP7.LJIIIIZZ(aLambdaS29S0200100_14.j2);
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        it.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(strLJIIIIZZ)));
        C0OQ0 c0oq0LIZJ = ((C623070OPe) aLambdaS29S0200100_14.l0).LIZJ();
        if (c0oq0LIZJ != null && (boolLIZIZ = c0oq0LIZJ.LIZIZ()) != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        it.setShowStrikeThrough(zBooleanValue);
        Context context = ((PromotionCardPriceComponent) aLambdaS29S0200100_14.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        it.setPriceTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a50));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS29S0200100_14 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS29S0200100_14.invoke$3(kotlin.jvm.internal.ALambdaS29S0200100_14, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0200100_14(InterfaceC607170Nku interfaceC607170Nku, long j, WindowTabHybridDataSource windowTabHybridDataSource, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC607170Nku;
        this.j2 = j;
        this.l1 = windowTabHybridDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0200100_14(ECWindowFloatLayerPresenter eCWindowFloatLayerPresenter, C0NY8 c0ny8, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCWindowFloatLayerPresenter;
        this.l0 = c0ny8;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0200100_14(WindowTabHybridDataSource windowTabHybridDataSource, long j, InterfaceC607170Nku interfaceC607170Nku, int i) {
        super(1);
        this.$t = i;
        this.l1 = windowTabHybridDataSource;
        this.j2 = j;
        this.l0 = interfaceC607170Nku;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0200100_14(ECHybridNetworkTask eCHybridNetworkTask, long j, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCHybridNetworkTask;
        this.j2 = j;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0200100_14(long j, C623070OPe c623070OPe, PromotionCardPriceComponent promotionCardPriceComponent, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = c623070OPe;
        this.l1 = promotionCardPriceComponent;
    }
}
