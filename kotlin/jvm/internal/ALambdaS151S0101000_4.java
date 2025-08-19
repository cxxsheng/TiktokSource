package kotlin.jvm.internal;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.view.DitoLoadMoreModel;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper$logSkyLightShow$1$1;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper$logSkyLightShow$2$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreeModule;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ChatDiggLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public class ALambdaS151S0101000_4 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS151S0101000_4 aLambdaS151S0101000_4) {
        ((DitoLoadMoreModel) aLambdaS151S0101000_4.l0).LJIIIIZZ.setValue(Integer.valueOf(aLambdaS151S0101000_4.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS151S0101000_4 aLambdaS151S0101000_4) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new KMPLiveTabMobHelper$logSkyLightShow$1$1(aLambdaS151S0101000_4.i1, (FeedItem) aLambdaS151S0101000_4.l0, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS151S0101000_4 aLambdaS151S0101000_4) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new KMPLiveTabMobHelper$logSkyLightShow$2$1(aLambdaS151S0101000_4.i1, (FeedItem) aLambdaS151S0101000_4.l0, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS151S0101000_4 aLambdaS151S0101000_4) {
        ((FeedCocreatorsNewStyleThreePresenter) aLambdaS151S0101000_4.l0).getQContext().getUiManager().setVisibility(FeedCocreatorsNewStyleThreeModule.class, aLambdaS151S0101000_4.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS151S0101000_4 aLambdaS151S0101000_4) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) ((Function0) aLambdaS151S0101000_4.l0).invoke(), aLambdaS151S0101000_4.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS151S0101000_4 aLambdaS151S0101000_4) {
        ChatDiggLayout chatDiggLayout = (ChatDiggLayout) aLambdaS151S0101000_4.l0;
        if (chatDiggLayout != null) {
            int i = aLambdaS151S0101000_4.i1;
            for (View view : chatDiggLayout.d) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    int i2 = layoutParams2.topMargin - i;
                    layoutParams2.setMargins(layoutParams2.leftMargin, i2, 0, 0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("滑动，调整布局:");
                    sb.append(i2);
                    IMLog.i(StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0101000_4(ChatDiggLayout chatDiggLayout, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = chatDiggLayout;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0101000_4(FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = feedCocreatorsNewStyleThreePresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S0101000_4(Function0 function0, Function0<? extends View> function02, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
        this.i1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0101000_4(DitoLoadMoreModel ditoLoadMoreModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = ditoLoadMoreModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0101000_4(int i, FeedItem feedItem, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = feedItem;
    }
}
