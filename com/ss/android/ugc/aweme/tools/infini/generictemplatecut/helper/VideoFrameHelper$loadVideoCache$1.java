package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper;

import X.C1098190eZi;
import X.C974180bLh;
import X.C974200bLj;
import X.InterfaceC1760420vnp;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper$loadVideoCache$1", f = "VideoFrameHelper.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class VideoFrameHelper$loadVideoCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ VideoFrameHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFrameHelper$loadVideoCache$1(VideoFrameHelper videoFrameHelper, Continuation<? super VideoFrameHelper$loadVideoCache$1> continuation) {
        super(2, continuation);
        this.this$0 = videoFrameHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoFrameHelper$loadVideoCache$1 videoFrameHelper$loadVideoCache$1 = new VideoFrameHelper$loadVideoCache$1(this.this$0, continuation);
        videoFrameHelper$loadVideoCache$1.L$0 = obj;
        return videoFrameHelper$loadVideoCache$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper$loadVideoCache$1$1", f = "VideoFrameHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper$loadVideoCache$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ VideoFrameHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VideoFrameHelper videoFrameHelper, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = videoFrameHelper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.h.invoke(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ToolsLogUtil.d(C1098190eZi.LIZIZ, "VideoFrameHelper", "loadVideoCache: begin");
            final ArrayList arrayList = new ArrayList();
            VideoFrameHelper videoFrameHelper = this.this$0;
            int i2 = videoFrameHelper.d;
            int i3 = C974200bLj.LIZ[videoFrameHelper.j.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    for (int i4 = i2; i4 < videoFrameHelper.b; i4++) {
                        int i5 = videoFrameHelper.c * i4;
                        C974180bLh c974180bLh = videoFrameHelper.g;
                        String str = videoFrameHelper.a;
                        c974180bLh.getClass();
                        if (videoFrameHelper.g.LIZ(C974180bLh.LIZIZ(i5, str)) == null) {
                            arrayList.add(Integer.valueOf(i5));
                        }
                    }
                    while (i2 >= 0) {
                        int i6 = videoFrameHelper.c * i2;
                        C974180bLh c974180bLh2 = videoFrameHelper.g;
                        String str2 = videoFrameHelper.a;
                        c974180bLh2.getClass();
                        if (videoFrameHelper.g.LIZ(C974180bLh.LIZIZ(i6, str2)) == null) {
                            arrayList.add(Integer.valueOf(i6));
                        }
                        i2--;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                boolean z = true;
                boolean z2 = true;
                int i7 = i2;
                while (true) {
                    if (i2 >= 0) {
                        int i8 = videoFrameHelper.c * i2;
                        C974180bLh c974180bLh3 = videoFrameHelper.g;
                        String str3 = videoFrameHelper.a;
                        c974180bLh3.getClass();
                        if (videoFrameHelper.g.LIZ(C974180bLh.LIZIZ(i8, str3)) == null) {
                            arrayList.add(Integer.valueOf(i8));
                        }
                        i2--;
                    } else {
                        z = false;
                    }
                    if (i7 < videoFrameHelper.b) {
                        int i9 = videoFrameHelper.c * i7;
                        C974180bLh c974180bLh4 = videoFrameHelper.g;
                        String str4 = videoFrameHelper.a;
                        c974180bLh4.getClass();
                        if (videoFrameHelper.g.LIZ(C974180bLh.LIZIZ(i9, str4)) == null) {
                            arrayList.add(Integer.valueOf(i9));
                        }
                        i7++;
                    } else {
                        z2 = false;
                    }
                    if (!z && !z2) {
                        break;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                ToolsLogUtil.d(C1098190eZi.LIZIZ, "VideoFrameHelper", "loadVideoCache: pts empty");
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                final Ref.IntRef intRef = new Ref.IntRef();
                ToolsLogUtil.d(C1098190eZi.LIZIZ, "VideoFrameHelper", "loadVideoCache: get frames");
                VideoFrameHelper videoFrameHelper2 = this.this$0;
                Point point = videoFrameHelper2.e;
                Point point2 = videoFrameHelper2.f;
                float f = point.x / point.y;
                float f2 = point2.x / point2.y;
                Point point3 = new Point(point2.x, point2.y);
                if (f < f2) {
                    int i10 = point.y;
                    point3.y = i10;
                    point3.x = (int) (i10 * f2);
                } else {
                    int i11 = point.x;
                    point3.x = i11;
                    point3.y = (int) (i11 / f2);
                }
                String str5 = this.this$0.a;
                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                int i12 = point3.x;
                final VideoFrameHelper videoFrameHelper3 = this.this$0;
                Boxing.boxInt(VEUtils.getVideoFrames2(str5, intArray, i12, -1, false, new InterfaceC1760420vnp() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper$loadVideoCache$1.2

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper$loadVideoCache$1$2$2", f = "VideoFrameHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper$loadVideoCache$1$2$2, reason: invalid class name and collision with other inner class name */
                    public static final class C03882 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
                        public final /* synthetic */ String $cacheKey;
                        public final /* synthetic */ Ref.IntRef $loadCount;
                        public final /* synthetic */ List<Integer> $ptsList;
                        public int label;
                        public final /* synthetic */ VideoFrameHelper this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C03882(Ref.IntRef intRef, VideoFrameHelper videoFrameHelper, String str, Ref.ObjectRef<Bitmap> objectRef, List<Integer> list, Continuation<? super C03882> continuation) {
                            super(2, continuation);
                            this.$loadCount = intRef;
                            this.this$0 = videoFrameHelper;
                            this.$cacheKey = str;
                            this.$bitmap = objectRef;
                            this.$ptsList = list;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C03882(this.$loadCount, this.this$0, this.$cacheKey, this.$bitmap, this.$ptsList, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label == 0) {
                                ResultKt.throwOnFailure(obj);
                                boolean z = true;
                                this.$loadCount.element++;
                                C974180bLh c974180bLh = this.this$0.g;
                                String key = this.$cacheKey;
                                Bitmap bitmap = this.$bitmap.element;
                                c974180bLh.getClass();
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                if (c974180bLh.LIZJ) {
                                    c974180bLh.LIZ.put(key, bitmap);
                                }
                                int i = this.$loadCount.element;
                                if (i < 15 || i % 5 == 0 || i == this.$ptsList.size() - 1) {
                                    ToolsLogUtil.d(C1098190eZi.LIZIZ, "VideoFrameHelper", "loadVideoCache: refresh");
                                    Function1<Boolean, Unit> function1 = this.this$0.h;
                                    if (this.$loadCount.element != this.$ptsList.size() - 1) {
                                        z = false;
                                    }
                                    function1.invoke(Boxing.boxBoolean(z));
                                }
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.Bitmap, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r4v1, types: [android.graphics.Bitmap, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r4v2 */
                    @Override // X.InterfaceC1760420vnp
                    public final boolean processFrame(ByteBuffer byteBuffer, int i13, int i14, int i15) {
                        int iRoundToInt;
                        int iRoundToInt2;
                        float f3;
                        float f4;
                        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                        ToolsLogUtil.d(c1098190eZi, "VideoFrameHelper", "loadVideoCache: frame callback");
                        if (byteBuffer == null) {
                            ToolsLogUtil.e(c1098190eZi, "VideoFrameHelper", "loadVideoCache: frame is null");
                        }
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                        T oriBitmap = (Bitmap) objectRef.element;
                        Intrinsics.checkNotNullParameter(oriBitmap, "oriBitmap");
                        int width = oriBitmap.getWidth();
                        int height = oriBitmap.getHeight();
                        if (width / height > 0.5625f) {
                            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(height * 0.5625f);
                            iRoundToInt = height;
                        } else {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(width / 0.5625f);
                            iRoundToInt2 = width;
                        }
                        if (width != iRoundToInt2 || height != iRoundToInt) {
                            float f5 = 0.0f;
                            if (width * iRoundToInt > height * iRoundToInt2) {
                                f3 = iRoundToInt / height;
                                f5 = (iRoundToInt2 - (width * f3)) * 0.5f;
                                f4 = 0.0f;
                            } else {
                                f3 = iRoundToInt2 / width;
                                float f6 = iRoundToInt;
                                f4 = (f6 - (f6 * f3)) * 0.5f;
                            }
                            Matrix matrix = new Matrix();
                            matrix.setScale(f3, f3);
                            matrix.postTranslate(MathKt__MathJVMKt.roundToInt(f5), MathKt__MathJVMKt.roundToInt(f4));
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRoundToInt2, iRoundToInt, oriBitmap.getConfig());
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            canvas.drawBitmap(oriBitmap, matrix, null);
                            canvas.setBitmap(null);
                            oriBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        }
                        objectRef.element = oriBitmap;
                        VideoFrameHelper videoFrameHelper4 = videoFrameHelper3;
                        C974180bLh c974180bLh5 = videoFrameHelper4.g;
                        String str6 = videoFrameHelper4.a;
                        c974180bLh5.getClass();
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C03882(intRef, videoFrameHelper3, C974180bLh.LIZIZ(i15, str6), objectRef, arrayList, null), 2, null);
                        return videoFrameHelper3.g.LIZJ;
                    }
                }));
            }
        }
        return Unit.INSTANCE;
    }
}
