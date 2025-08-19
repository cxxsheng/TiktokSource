package com.ixigua.create.publish.video.coverpick.other;

import X.C0LW5;
import X.C0LW6;
import X.C2317371Fga;
import X.C548230LVi;
import X.C548290LVo;
import X.C548330LVs;
import X.InterfaceC1760420vnp;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.VideoFrameCache$executeLoadFromVideo$1", f = "VideoFrameCache.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VideoFrameCache$executeLoadFromVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ VideoFrameCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFrameCache$executeLoadFromVideo$1(VideoFrameCache videoFrameCache, Continuation<? super VideoFrameCache$executeLoadFromVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = videoFrameCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoFrameCache$executeLoadFromVideo$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [X.0LVk] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        List<C548230LVi> list;
        Object orThrow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (true) {
            VideoFrameCache videoFrameCache = this.this$0;
            synchronized (videoFrameCache.g) {
                List<C548230LVi> listPoll = videoFrameCache.g.poll();
                if (listPoll == null) {
                    videoFrameCache.h--;
                }
                list = listPoll;
            }
            if (list == null) {
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                C548230LVi c548230LVi = (C548230LVi) obj2;
                int i2 = C548290LVo.LIZ;
                String str = c548230LVi.LIZ;
                int i3 = c548230LVi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('#');
                sb.append(i3);
                String key = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(key, "key");
                arrayList.add(obj2);
            }
            if (!arrayList.isEmpty()) {
                final String path = ((C548230LVi) CollectionsKt___CollectionsKt.first((List) list)).LIZ;
                final VideoFrameCache videoFrameCache2 = this.this$0;
                this.label = 1;
                if (arrayList.isEmpty()) {
                    orThrow = Unit.INSTANCE;
                } else {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Boxing.boxInt(((C548230LVi) it.next()).LIZIZ));
                    }
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    final C548330LVs c548330LVsLIZ = C0LW6.LIZ();
                    if (c548330LVsLIZ != null) {
                        final Application application = C2317371Fga.LIZ;
                        final ?? r7 = new C0LW5() { // from class: X.0LVk
                            @Override // X.C0LW5
                            public final boolean LIZIZ() {
                                return videoFrameCache2.LIZIZ();
                            }

                            @Override // X.C0LW5
                            public final void LIZ() {
                                Continuation<Object> continuation = safeContinuation;
                                Result.m1866constructorimpl(null);
                                continuation.resumeWith(null);
                            }

                            @Override // X.C0LW5
                            public final void LIZLLL(Bitmap bitmap, String key2) {
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                int i4 = C548290LVo.LIZ;
                                new Object() { // from class: X.0LVp
                                };
                            }

                            @Override // X.C0LW5
                            public final void LIZJ(int i4, String path2, Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(path2, "path");
                                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                videoFrameCache2.LIZ(new C548310LVq(path2, i4), bitmap);
                            }
                        };
                        Intrinsics.checkNotNullParameter(path, "path");
                        if (!arrayList2.isEmpty()) {
                            int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                            final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                            VEUtils.getVideoFrames2(path, intArray, c548330LVsLIZ.LIZ, c548330LVsLIZ.LIZIZ, false, new InterfaceC1760420vnp() { // from class: X.0LW4
                                @Override // X.InterfaceC1760420vnp
                                public final boolean processFrame(ByteBuffer byteBuffer, int i4, int i5, int i6) {
                                    float width;
                                    float height;
                                    if (byteBuffer != null) {
                                        C548330LVs c548330LVs = c548330LVsLIZ;
                                        Context context = application;
                                        String str2 = path;
                                        C0LW5 c0lw5 = r7;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(str2);
                                        sb2.append('#');
                                        sb2.append(i6);
                                        String strRelease = StringBuilderCache.release(sb2);
                                        if (context != null) {
                                            if (c548330LVs.LIZ != 0 && c548330LVs.LIZIZ != 0) {
                                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                                                String str3 = C0LW6.LIZIZ;
                                                int i7 = (int) (i5 * 1.5d);
                                                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() != i4 || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() != i7) {
                                                    Matrix matrix = new Matrix();
                                                    float width2 = 0.0f;
                                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() * i7 > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() * i4) {
                                                        width = i7 / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                                                        width2 = (i4 - (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() * width)) * 0.5f;
                                                        height = 0.0f;
                                                    } else {
                                                        width = i4 / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                                                        height = (i7 - (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() * width)) * 0.5f;
                                                    }
                                                    matrix.setScale(width, width);
                                                    matrix.postTranslate(width2 + 0.5f, height + 0.5f);
                                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i7, Bitmap.Config.ARGB_8888);
                                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.setHasAlpha(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.hasAlpha());
                                                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                                                    canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, matrix, C0LW6.LIZJ);
                                                    canvas.setBitmap(null);
                                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                                                }
                                                c0lw5.LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease);
                                                r7.LIZJ(i6, path, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                            }
                                        } else {
                                            c548330LVs.getClass();
                                        }
                                    }
                                    mutableList.remove(Integer.valueOf(i6));
                                    if (mutableList.isEmpty()) {
                                        r7.LIZ();
                                    }
                                    if (!r7.LIZIZ() && (!mutableList.isEmpty())) {
                                        return true;
                                    }
                                    return false;
                                }
                            });
                        }
                    }
                    orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        orThrow = Unit.INSTANCE;
                    }
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
    }
}
