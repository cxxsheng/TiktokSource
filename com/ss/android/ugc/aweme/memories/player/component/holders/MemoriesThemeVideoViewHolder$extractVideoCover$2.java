package com.ss.android.ugc.aweme.memories.player.component.holders;

import X.C1387700m6f;
import X.C2317371Fga;
import X.InterfaceC1760420vnp;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$extractVideoCover$2", f = "MemoriesThemeVideoViewHolder.kt", i = {0, 0, 0, 1, 1}, l = {340, 159}, m = "invokeSuspend", n = {"it", "$completion$iv", "start", "start", "end"}, s = {"L$3", "L$4", "J$0", "J$0", "J$1"})
/* loaded from: classes5.dex */
public final class MemoriesThemeVideoViewHolder$extractVideoCover$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LocalThemeVideoMemoryAweme $aweme;
    public final /* synthetic */ View $cover;
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ MemoriesThemeVideoViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoViewHolder$extractVideoCover$2(LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme, MemoriesThemeVideoViewHolder memoriesThemeVideoViewHolder, View view, Continuation<? super MemoriesThemeVideoViewHolder$extractVideoCover$2> continuation) {
        super(2, continuation);
        this.$aweme = localThemeVideoMemoryAweme;
        this.this$0 = memoriesThemeVideoViewHolder;
        this.$cover = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesThemeVideoViewHolder$extractVideoCover$2(this.$aweme, this.this$0, this.$cover, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        long jCurrentTimeMillis;
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
        MemoriesThemeVideoViewHolder memoriesThemeVideoViewHolder;
        View view;
        long jCurrentTimeMillis2;
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    jCurrentTimeMillis2 = this.J$1;
                    jCurrentTimeMillis = this.J$0;
                    localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) this.L$0;
                    ResultKt.throwOnFailure(result);
                    MemoriesPlayerMob.LJIILL(jCurrentTimeMillis2, jCurrentTimeMillis, localThemeVideoMemoryAweme);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            view = (View) this.L$2;
            memoriesThemeVideoViewHolder = (MemoriesThemeVideoViewHolder) this.L$1;
            localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) this.L$0;
            ResultKt.throwOnFailure(result);
        } else {
            ResultKt.throwOnFailure(result);
            jCurrentTimeMillis = System.currentTimeMillis();
            C2317371Fga.LJ();
            String path = Uri.parse(this.$aweme.getMemoryInfo().getLocalData().getUri()).getPath();
            if (path != null) {
                localThemeVideoMemoryAweme = this.$aweme;
                memoriesThemeVideoViewHolder = this.this$0;
                view = this.$cover;
                this.L$0 = localThemeVideoMemoryAweme;
                this.L$1 = memoriesThemeVideoViewHolder;
                this.L$2 = view;
                this.L$3 = path;
                this.L$4 = this;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                VEUtils.getVideoFrames(path, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gkw
                    @Override // X.InterfaceC1760420vnp
                    public final boolean processFrame(ByteBuffer byteBuffer, int i2, int i3, int i4) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                        if (cancellableContinuationImpl.isActive()) {
                            CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                            Result.m1866constructorimpl(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            cancellableContinuation.resumeWith(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            return false;
                        }
                        return false;
                    }
                });
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getVideoFrames] cost:");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb.append(" videoTitle: ");
        sb.append(localThemeVideoMemoryAweme.getServerInfo().getTitle());
        C1387700m6f.LIZLLL("MemoriesThemeVideoHolder", StringBuilderCache.release(sb));
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        MemoriesThemeVideoViewHolder$extractVideoCover$2$1$1 memoriesThemeVideoViewHolder$extractVideoCover$2$1$1 = new MemoriesThemeVideoViewHolder$extractVideoCover$2$1$1(memoriesThemeVideoViewHolder, localThemeVideoMemoryAweme, (Bitmap) result, view, null);
        this.L$0 = localThemeVideoMemoryAweme;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.J$0 = jCurrentTimeMillis;
        this.J$1 = jCurrentTimeMillis2;
        this.label = 2;
        if (BuildersKt.withContext(immediate, memoriesThemeVideoViewHolder$extractVideoCover$2$1$1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        MemoriesPlayerMob.LJIILL(jCurrentTimeMillis2, jCurrentTimeMillis, localThemeVideoMemoryAweme);
        return Unit.INSTANCE;
    }
}
