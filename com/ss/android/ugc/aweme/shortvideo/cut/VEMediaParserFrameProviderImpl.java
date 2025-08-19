package com.ss.android.ugc.aweme.shortvideo.cut;

import X.C0R66;
import X.C1295790jiQ;
import X.InterfaceC1885990z4M;
import X.InterfaceC2182391AMo;
import X.RunnableC1295870jiY;
import Y.ACallableS17S1100000_27;
import Y.ACallableS414S0100000_27;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.vesdk.VEMediaParser;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class VEMediaParserFrameProviderImpl implements InterfaceC2182391AMo, ByteXGenericLifecycleObserver {
    public final Context a;
    public boolean b;
    public final Map<String, VEMediaParser> c;
    public final ExecutorService d;
    public int e;
    public final Lazy f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            releaseFrames();
        }
    }

    @Override // X.InterfaceC2182391AMo
    public final void LJJIFFI() {
        this.d.submit(new Runnable() { // from class: X.0bG4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl = this.a;
                Iterator it = ((LinkedHashMap) vEMediaParserFrameProviderImpl.c).entrySet().iterator();
                while (it.hasNext()) {
                    vEMediaParserFrameProviderImpl.LIZIZ((String) ((Map.Entry) it.next()).getKey());
                }
            }
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void releaseFrames() {
        Task.callInBackground(new ACallableS414S0100000_27(this, 29));
    }

    @Override // X.InterfaceC2182391AMo
    public final void LIZ(int i) {
        this.e = i;
    }

    @Override // X.InterfaceC2182391AMo
    public final void LIZIZ(final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.d.submit(new Runnable() { // from class: X.0bG5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VEMediaParser vEMediaParser = (VEMediaParser) ((LinkedHashMap) this.a.c).get(path);
                if (vEMediaParser != null) {
                    VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl = this.a;
                    String str = path;
                    vEMediaParser.release();
                    vEMediaParserFrameProviderImpl.c.put(str, null);
                }
            }
        });
    }

    public VEMediaParserFrameProviderImpl(Context context, ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = context;
        this.c = new LinkedHashMap();
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.e = (int) UIUtils.dip2Px(context, 60.0f);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 218));
        if (context instanceof AppCompatActivity) {
            C0R66.LIZLLL(parentView, (ComponentActivity) context).getLifecycle().addObserver(this);
        }
    }

    @Override // X.InterfaceC2182391AMo
    public final void LIZJ(int i, String path, int i2, InterfaceC1885990z4M onGetBitmap) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onGetBitmap, "onGetBitmap");
        LIZLLL(i, path, i2, onGetBitmap, true);
    }

    public final void LIZLLL(final int i, final String str, final int i2, final InterfaceC1885990z4M interfaceC1885990z4M, final boolean z) {
        Task task;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        if (((C1295790jiQ) this.f.getValue()).LJ(strRelease)) {
            task = Task.callInBackground(new ACallableS17S1100000_27(this, strRelease, 3));
            Intrinsics.checkNotNullExpressionValue(task, "callInBackground(...)");
        } else {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.d.execute(new RunnableC1295870jiY(str, this, i2, taskCompletionSource, strRelease));
            task = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        }
        task.continueWith(new Continuation() { // from class: X.0z4L
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                if (task2.isFaulted() && z) {
                    this.LIZLLL(i, str, i2, interfaceC1885990z4M, false);
                } else {
                    Bitmap bitmap = (Bitmap) task2.getResult();
                    if (bitmap != null && (!bitmap.isRecycled())) {
                        VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl = this;
                        InterfaceC1885990z4M interfaceC1885990z4M2 = interfaceC1885990z4M;
                        vEMediaParserFrameProviderImpl.getClass();
                        CloseableReference closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(bitmap, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0));
                        if (closeableReferenceOf != null && closeableReferenceOf.isValid()) {
                            CloseableReference<CloseableBitmap> closeableReferenceM680clone = closeableReferenceOf.m680clone();
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceM680clone, "clone(...)");
                            interfaceC1885990z4M2.LIZ(closeableReferenceM680clone);
                            CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceOf);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
