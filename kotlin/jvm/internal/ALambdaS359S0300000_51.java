package kotlin.jvm.internal;

import X.C1GMA;
import X.C2347041GnL;
import X.C2349571GrQ;
import X.C2349611GrU;
import X.C2349701Grd;
import X.C622090OLk;
import X.InterfaceC2200501AxZ;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView;
import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.bytedance.ies.xelement.audiott.transform.ResourceLoaderTTTransformer;
import com.bytedance.ies.xelement.defaultimpl.player.impl.ResourceLoaderPlayableTransformer;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class ALambdaS359S0300000_51 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS359S0300000_51 aLambdaS359S0300000_51, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super/*X.1GrS*/.LIZ((XAudioSrc) aLambdaS359S0300000_51.l1, (Function1) aLambdaS359S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS359S0300000_51 aLambdaS359S0300000_51, Object obj, Object obj2) {
        String url = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(url, "url");
        IronPromotionListBackgroundView ironPromotionListBackgroundView = (IronPromotionListBackgroundView) aLambdaS359S0300000_51.l2;
        C1GMA c1gmaLIZJ = ((C2347041GnL) aLambdaS359S0300000_51.l0).LIZJ();
        ECCustomizedElementView eCCustomizedElementView = ((IronPromotionListBackgroundView) aLambdaS359S0300000_51.l2).k;
        if (eCCustomizedElementView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftElementBlockView");
            eCCustomizedElementView = null;
        }
        ironPromotionListBackgroundView.LIZJ(url, str, c1gmaLIZJ, eCCustomizedElementView.getShowContent(), (C622090OLk) aLambdaS359S0300000_51.l1, -1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS359S0300000_51 aLambdaS359S0300000_51, Object obj, Object obj2) {
        String url = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(url, "url");
        IronPromotionListBackgroundView ironPromotionListBackgroundView = (IronPromotionListBackgroundView) aLambdaS359S0300000_51.l2;
        C1GMA c1gmaLIZJ = ((C2347041GnL) aLambdaS359S0300000_51.l0).LIZJ();
        ECCustomizedElementView eCCustomizedElementView = ((IronPromotionListBackgroundView) aLambdaS359S0300000_51.l2).j;
        if (eCCustomizedElementView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightInterestView");
            eCCustomizedElementView = null;
        }
        ironPromotionListBackgroundView.LIZJ(url, str, c1gmaLIZJ, eCCustomizedElementView.getShowContent(), (C622090OLk) aLambdaS359S0300000_51.l1, ((IronPromotionListBackgroundView) aLambdaS359S0300000_51.l2).p);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS359S0300000_51 aLambdaS359S0300000_51, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super/*X.1GrV*/.transformAsync((InterfaceC2200501AxZ) aLambdaS359S0300000_51.l1, (Function1<? super C2349611GrU, Unit>) aLambdaS359S0300000_51.l0);
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String tag = ((ResourceLoaderPlayableTransformer) aLambdaS359S0300000_51.l2).getTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceLoader::reject::url=");
        sb.append(((InterfaceC2200501AxZ) aLambdaS359S0300000_51.l1).getPlayUrl());
        sb.append(", msg=");
        sb.append(throwable.getMessage());
        c2349701Grd.LIZIZ(tag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS359S0300000_51(IronPromotionListBackgroundView ironPromotionListBackgroundView, C2347041GnL c2347041GnL, C622090OLk c622090OLk, int i) {
        super(2);
        this.$t = i;
        this.l2 = ironPromotionListBackgroundView;
        this.l0 = c2347041GnL;
        this.l1 = c622090OLk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS359S0300000_51(ResourceLoaderPlayableTransformer resourceLoaderPlayableTransformer, ResourceLoaderPlayableTransformer resourceLoaderPlayableTransformer2, InterfaceC2200501AxZ interfaceC2200501AxZ, Function1<? super C2349611GrU, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = resourceLoaderPlayableTransformer;
        this.l1 = resourceLoaderPlayableTransformer2;
        this.l0 = interfaceC2200501AxZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS359S0300000_51(ResourceLoaderTTTransformer resourceLoaderTTTransformer, ResourceLoaderTTTransformer resourceLoaderTTTransformer2, XAudioSrc xAudioSrc, Function1<? super C2349571GrQ, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l2 = resourceLoaderTTTransformer;
        this.l1 = resourceLoaderTTTransformer2;
        this.l0 = xAudioSrc;
    }
}
