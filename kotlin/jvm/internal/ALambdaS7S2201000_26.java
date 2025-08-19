package kotlin.jvm.internal;

import X.RunnableC1223930hqW;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import io.reactivex.functions.Consumer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class ALambdaS7S2201000_26 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S2201000_26 aLambdaS7S2201000_26) {
        ScreenshotBitmapEditor screenshotBitmapEditor = ScreenshotBitmapEditor.INSTANCE;
        Context context = (Context) aLambdaS7S2201000_26.l3;
        String str = aLambdaS7S2201000_26.s0;
        String str2 = aLambdaS7S2201000_26.s1;
        Consumer consumer = (Consumer) aLambdaS7S2201000_26.l2;
        int i = aLambdaS7S2201000_26.i4 + 1;
        screenshotBitmapEditor.getClass();
        ScreenshotBitmapEditor.LIZ(context, str, str2, consumer, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S2201000_26 aLambdaS7S2201000_26) throws Throwable {
        ScreenshotBitmapEditor screenshotBitmapEditor = ScreenshotBitmapEditor.INSTANCE;
        String str = aLambdaS7S2201000_26.s1;
        screenshotBitmapEditor.getClass();
        Bitmap bitmapLIZIZ = ScreenshotBitmapEditor.LIZIZ(0, 0, str, false);
        if (bitmapLIZIZ != null && bitmapLIZIZ.getWidth() > 0 && bitmapLIZIZ.getHeight() > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZIZ, 0, 0, bitmapLIZIZ.getWidth(), bitmapLIZIZ.getHeight());
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            QExecutor.INSTANCE.main().post(new RunnableC1223930hqW(new ALambdaS551S0200000_26(bitmapLIZIZ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 26)));
        } else {
            int i = aLambdaS7S2201000_26.i4;
            if (i < 3) {
                ScreenshotBitmapEditor.LIZJ(ScreenshotBitmapEditor.LJ, new ALambdaS7S2201000_26((Context) aLambdaS7S2201000_26.l3, (Context) aLambdaS7S2201000_26.s0, aLambdaS7S2201000_26.s1, (String) aLambdaS7S2201000_26.l2, (Consumer<Pair<Bitmap, Bitmap>>) i, 0));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("origin bitmap is still null after several reads ");
                sb.append(aLambdaS7S2201000_26.i4);
                sb.append(", path: ");
                sb.append(aLambdaS7S2201000_26.s1);
                Exception exc = new Exception(StringBuilderCache.release(sb));
                QExecutor.INSTANCE.main().post(new RunnableC1223930hqW(new ALambdaS857S0100000_26(exc, 291)));
                Ensure.ensureNotReachHere(exc, "ScreenshotBitmap_null");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("获取截屏图片失败，请联系 @hezuogeng。路径: ");
                sb2.append(aLambdaS7S2201000_26.s1);
                String msg = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S2201000_26(Context context, Context context2, String str, String str2, Consumer<Pair<Bitmap, Bitmap>> consumer, int i) {
        super(0);
        this.$t = i;
        this.l3 = context;
        this.s0 = context2;
        this.s1 = str;
        this.l2 = str2;
        this.i4 = consumer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S2201000_26(String str, String str2, int i, Context context, String str3, Consumer<Pair<Bitmap, Bitmap>> consumer) {
        super(0);
        this.$t = consumer;
        this.s1 = str;
        this.i4 = str2;
        this.l3 = i;
        this.s0 = context;
        this.l2 = str3;
    }
}
