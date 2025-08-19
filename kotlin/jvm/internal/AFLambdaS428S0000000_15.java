package kotlin.jvm.internal;

import X.C21223317um;
import X.C652710PcA;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public class AFLambdaS428S0000000_15 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(6);
    public final int $t;

    public static AFLambdaS428S0000000_15 get$arr$(int i) {
        AFLambdaS428S0000000_15 aFLambdaS428S0000000_15 = (AFLambdaS428S0000000_15) arr$.get(i);
        if (aFLambdaS428S0000000_15 != null) {
            return aFLambdaS428S0000000_15;
        }
        arr$.compareAndSet(i, null, new AFLambdaS428S0000000_15(i));
        return (AFLambdaS428S0000000_15) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS428S0000000_15(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS428S0000000_15 aFLambdaS428S0000000_15, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page load start, isOffline = ");
        sb.append(zBooleanValue);
        C21223317um.LIZ("LivePet/Instance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS428S0000000_15 aFLambdaS428S0000000_15, Object obj, Object obj2) {
        ((Number) obj).intValue();
        KtvMVInfo info = (KtvMVInfo) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        C652710PcA.LJJJJJ("mv", null, 5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS428S0000000_15 aFLambdaS428S0000000_15, Object obj, Object obj2) {
        boolean z;
        Boolean xplyStartMessageRecived = (Boolean) obj;
        Boolean isRtcClientInitialized = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(xplyStartMessageRecived, "xplyStartMessageRecived");
        Intrinsics.checkNotNullParameter(isRtcClientInitialized, "isRtcClientInitialized");
        if (xplyStartMessageRecived.booleanValue() && isRtcClientInitialized.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS428S0000000_15 aFLambdaS428S0000000_15, Object obj, Object obj2) {
        View view = (View) obj;
        final Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ulh);
        if (imageView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0OwL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(BitmapTranslateUtils.LIZJ(bitmap));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS428S0000000_15 aFLambdaS428S0000000_15, Object obj, Object obj2) {
        View view = (View) obj;
        final Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ulh);
        if (imageView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0OwM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(BitmapTranslateUtils.LIZJ(bitmap));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS428S0000000_15 aFLambdaS428S0000000_15, Object obj, Object obj2) {
        View view = (View) obj;
        final Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ulh);
        if (imageView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0OwN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(BitmapTranslateUtils.LIZJ(bitmap));
                }
            });
        }
        return Unit.INSTANCE;
    }
}
