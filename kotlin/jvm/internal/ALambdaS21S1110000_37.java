package kotlin.jvm.internal;

import X.InterfaceC1748260vUD;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class ALambdaS21S1110000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1110000_37 aLambdaS21S1110000_37, Object obj) {
        if (obj instanceof BaseRequestListener) {
            ((BaseRequestListener) obj).onRequestIntermediateResult((ImageRequest) aLambdaS21S1110000_37.l1, aLambdaS21S1110000_37.s0, aLambdaS21S1110000_37.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1110000_37 aLambdaS21S1110000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onRequestSuccess((ImageRequest) aLambdaS21S1110000_37.l1, aLambdaS21S1110000_37.s0, aLambdaS21S1110000_37.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S1110000_37 aLambdaS21S1110000_37, Object obj) {
        final PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) obj;
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        final String str = aLambdaS21S1110000_37.s0;
        final boolean z = aLambdaS21S1110000_37.z2;
        final InterfaceC1748260vUD interfaceC1748260vUD = (InterfaceC1748260vUD) aLambdaS21S1110000_37.l1;
        iOExecutor.execute(new Runnable() { // from class: X.0yqX
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v8, types: [T, android.graphics.Rect] */
            /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.drawable.NinePatchDrawable] */
            @Override // java.lang.Runnable
            public final void run() {
                PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(pooledByteBuffer);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inDensity = 480;
                options.inTargetDensity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(pooledByteBufferInputStream, null, options);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                    byte[] ninePatchChunk = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk();
                    if (ninePatchChunk != null) {
                        ImFrescoHelper.LIZ.getClass();
                        objectRef.element = ImFrescoHelper.LJJIII(ninePatchChunk);
                    }
                    objectRef2.element = new NinePatchDrawable(C1740710vI2.LIZJ().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk(), (Rect) objectRef.element, null);
                }
                final String str2 = str;
                final boolean z2 = z;
                final InterfaceC1748260vUD interfaceC1748260vUD2 = interfaceC1748260vUD;
                C470940ISb.LIZIZ(new Runnable() { // from class: X.0vUC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect;
                        if (objectRef2.element != null && (rect = objectRef.element) != null) {
                            Keva keva = C1748120vTz.LIZ;
                            C1748120vTz.LJ(str2, z2, rect);
                            InterfaceC1748260vUD interfaceC1748260vUD3 = interfaceC1748260vUD2;
                            if (interfaceC1748260vUD3 != null) {
                                interfaceC1748260vUD3.LIZ(objectRef2.element, objectRef.element);
                            }
                            LruCache<String, NinePatchDrawable> lruCache = C1748160vU3.LIZ;
                            String bubbleId = str2;
                            boolean z3 = z2;
                            NinePatchDrawable drawable = objectRef2.element;
                            Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            C1748160vU3.LIZ.put(C1748160vU3.LIZIZ(bubbleId, z3), drawable);
                            return;
                        }
                        InterfaceC1748260vUD interfaceC1748260vUD4 = interfaceC1748260vUD2;
                        if (interfaceC1748260vUD4 == null) {
                            return;
                        }
                        interfaceC1748260vUD4.onFail("bitmap is null");
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1110000_37(ImageRequest imageRequest, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageRequest;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1110000_37(String str, boolean z, InterfaceC1748260vUD interfaceC1748260vUD, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = interfaceC1748260vUD;
    }
}
