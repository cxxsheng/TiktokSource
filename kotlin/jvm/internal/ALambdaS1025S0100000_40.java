package kotlin.jvm.internal;

import X.C13J7;
import X.C1909360zg3;
import X.C1914620zoX;
import X.C860380XiL;
import X.InterfaceC20148213ll;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.video.simkit.MdlCacheHook;
import java.io.File;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public class ALambdaS1025S0100000_40 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1025S0100000_40(PoiUgcFlowFeedView poiUgcFlowFeedView, int i) {
        super(3);
        this.$t = i;
        this.l0 = poiUgcFlowFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1025S0100000_40(TTMusicFileLoader tTMusicFileLoader, int i) {
        super(3);
        this.$t = i;
        this.l0 = tTMusicFileLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1025S0100000_40(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2) {
        super(3);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1025S0100000_40 aLambdaS1025S0100000_40, Object obj, Object obj2, Object obj3) {
        String key = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        long jLongValue2 = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(key, "key");
        int i = (int) ((jLongValue2 * 100) / jLongValue);
        Iterator<Pair<String, InterfaceC20148213ll>> it = ((TTMusicFileLoader) aLambdaS1025S0100000_40.l0).LIZJ(key).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Pair<String, InterfaceC20148213ll> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.getSecond().onProgress(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1025S0100000_40 aLambdaS1025S0100000_40, Object obj, Object obj2, Object obj3) {
        boolean z;
        String urlKey = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        String from = (String) obj3;
        Intrinsics.checkNotNullParameter(urlKey, "urlKey");
        Intrinsics.checkNotNullParameter(from, "from");
        MdlCacheHook mdlCacheHook = MdlCacheHook.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C13J7.LIZ().getCacheDir().getAbsolutePath());
        sb.append(File.separator);
        sb.append(urlKey);
        sb.append(".mdl");
        ?? Release = StringBuilderCache.release(sb);
        File file = new File((String) Release);
        if (file.exists() && file.length() == jLongValue) {
            ((Ref.ObjectRef) aLambdaS1025S0100000_40.l0).element = Release;
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1025S0100000_40 aLambdaS1025S0100000_40, Object obj, Object obj2, Object obj3) {
        boolean z;
        int i;
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        PoiUgcFlowFeedView poiUgcFlowFeedView = (PoiUgcFlowFeedView) aLambdaS1025S0100000_40.l0;
        poiUgcFlowFeedView.getClass();
        int[] iArr = new int[2];
        int screenWidth = UIUtils.getScreenWidth(view.getContext());
        int screenHeight = UIUtils.getScreenHeight(view.getContext());
        if (C860380XiL.LIZ()) {
            screenHeight = C860380XiL.LIZIZ();
            screenWidth = C860380XiL.LIZJ();
        }
        C1909360zg3 c1909360zg3 = poiUgcFlowFeedView.M;
        if (c1909360zg3 != null && c1909360zg3.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        int i2 = 8;
        if (z) {
            C1909360zg3 c1909360zg32 = poiUgcFlowFeedView.M;
            if (c1909360zg32 != null && c1909360zg32.LIZ()) {
                i = 54;
            } else {
                i = 16;
            }
            int dp = DimensUtilKt.getDp(i);
            int dp2 = DimensUtilKt.getDp(16);
            C1909360zg3 c1909360zg33 = poiUgcFlowFeedView.M;
            if (c1909360zg33 != null && c1909360zg33.LIZIZ()) {
                i2 = 4;
            }
            int dp3 = DimensUtilKt.getDp(Integer.valueOf(i2));
            int i3 = (((screenWidth - dp) - dp2) - (dp3 * 2)) / 3;
            if (iIntValue2 > iIntValue) {
                iArr[0] = i3;
                iArr[1] = (int) (i3 * 1.3333334f);
            } else {
                int i4 = (i3 * 2) + dp3;
                iArr[0] = i4;
                iArr[1] = (int) (i4 * 0.5625f);
            }
        } else {
            PoiBundle poiBundle = poiUgcFlowFeedView.K;
            if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue() && !C1914620zoX.LIZ()) {
                if (iIntValue2 > iIntValue) {
                    int dp4 = (int) ((screenWidth - DimensUtilKt.getDp(32)) * 0.66f);
                    iArr[0] = dp4;
                    iArr[1] = (int) (dp4 * 1.3333334f);
                } else {
                    int dp5 = (int) ((screenWidth - DimensUtilKt.getDp(32)) * 0.6f * 1.3333334f);
                    iArr[0] = dp5;
                    iArr[1] = (int) (dp5 * 0.5625f);
                }
                float f = screenHeight * 0.66f;
                if (iArr[1] > f) {
                    int i5 = (int) f;
                    iArr[1] = i5;
                    iArr[0] = (int) (i5 * 1.3333334f);
                }
            } else if (iIntValue2 > iIntValue) {
                int i6 = (int) (screenWidth * 0.45866665f);
                iArr[0] = i6;
                iArr[1] = (int) (i6 * 1.3333334f);
            } else {
                int dp6 = (int) ((((screenWidth - (DimensUtilKt.getDp(16) * 2)) - (DimensUtilKt.getDp(8) * 2)) / 3.0f) * 2);
                iArr[0] = dp6;
                iArr[1] = (int) (dp6 * 0.5625f);
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = iArr[0];
        layoutParams.height = iArr[1];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return Unit.INSTANCE;
    }
}
