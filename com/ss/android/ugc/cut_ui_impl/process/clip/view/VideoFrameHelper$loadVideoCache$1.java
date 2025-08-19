package com.ss.android.ugc.cut_ui_impl.process.clip.view;

import X.C0MDV;
import X.C1113830eyw;
import X.C974170bLg;
import X.C974220bLl;
import X.InterfaceC1760420vnp;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.util.VEUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.cut_ui_impl.process.clip.view.VideoFrameHelper$loadVideoCache$1", f = "VideoFrameHelper.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class VideoFrameHelper$loadVideoCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C974220bLl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFrameHelper$loadVideoCache$1(C974220bLl c974220bLl, Continuation<? super VideoFrameHelper$loadVideoCache$1> continuation) {
        super(2, continuation);
        this.this$0 = c974220bLl;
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

    @DebugMetadata(c = "com.ss.android.ugc.cut_ui_impl.process.clip.view.VideoFrameHelper$loadVideoCache$1$1", f = "VideoFrameHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.cut_ui_impl.process.clip.view.VideoFrameHelper$loadVideoCache$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C974220bLl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C974220bLl c974220bLl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c974220bLl;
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
    public final Object invokeSuspend(Object obj) throws JSONException {
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C1113830eyw.LIZ("VideoFrameHelper", "loadVideoCache: begin");
            final ArrayList arrayList = new ArrayList();
            int i3 = this.this$0.d;
            int i4 = i3 + 1;
            boolean z = true;
            boolean z2 = true;
            while (true) {
                if (i3 >= 0) {
                    C974220bLl c974220bLl = this.this$0;
                    int i5 = c974220bLl.c * i3;
                    C974170bLg c974170bLg = c974220bLl.g;
                    String str = c974220bLl.a;
                    c974170bLg.getClass();
                    if (this.this$0.g.LIZ(C974170bLg.LIZIZ(i5, str)) == null) {
                        arrayList.add(Boxing.boxInt(i5));
                    }
                    i3--;
                } else {
                    z = false;
                }
                C974220bLl c974220bLl2 = this.this$0;
                if (i4 < c974220bLl2.b) {
                    int i6 = c974220bLl2.c * i4;
                    C974170bLg c974170bLg2 = c974220bLl2.g;
                    String str2 = c974220bLl2.a;
                    c974170bLg2.getClass();
                    if (this.this$0.g.LIZ(C974170bLg.LIZIZ(i6, str2)) == null) {
                        arrayList.add(Boxing.boxInt(i6));
                    }
                    i4++;
                } else {
                    z2 = false;
                }
                i = 0;
                if (!z && !z2) {
                    break;
                }
            }
            int i7 = this.this$0.b;
            while (i < i7) {
                int i8 = i + 1;
                C974220bLl c974220bLl3 = this.this$0;
                int i9 = i * c974220bLl3.c;
                C974170bLg c974170bLg3 = c974220bLl3.g;
                String str3 = c974220bLl3.a;
                c974170bLg3.getClass();
                if (this.this$0.g.LIZ(C974170bLg.LIZIZ(i9, str3)) == null) {
                    arrayList.add(Boxing.boxInt(i9));
                }
                i = i8;
            }
            if (arrayList.isEmpty()) {
                C1113830eyw.LIZ("VideoFrameHelper", "loadVideoCache: pts empty");
                HandlerDispatcher handlerDispatcher = C0MDV.LIZ;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                final Ref.IntRef intRef = new Ref.IntRef();
                C1113830eyw.LIZ("VideoFrameHelper", "loadVideoCache: get frames");
                C974220bLl c974220bLl4 = this.this$0;
                Point point = c974220bLl4.e;
                Point point2 = c974220bLl4.f;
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
                VEUtils vEUtils = VEUtils.LIZ;
                String strMediaFile = this.this$0.a;
                int[] ptsMs = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                int i12 = point3.x;
                final C974220bLl c974220bLl5 = this.this$0;
                final Function4<ByteBuffer, Integer, Integer, Integer, Boolean> function4 = new Function4<ByteBuffer, Integer, Integer, Integer, Boolean>() { // from class: com.ss.android.ugc.cut_ui_impl.process.clip.view.VideoFrameHelper$loadVideoCache$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @DebugMetadata(c = "com.ss.android.ugc.cut_ui_impl.process.clip.view.VideoFrameHelper$loadVideoCache$1$2$1", f = "VideoFrameHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.cut_ui_impl.process.clip.view.VideoFrameHelper$loadVideoCache$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
                        public final /* synthetic */ String $cacheKey;
                        public final /* synthetic */ Ref.IntRef $loadCount;
                        public final /* synthetic */ List<Integer> $ptsList;
                        public int label;
                        public final /* synthetic */ C974220bLl this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(Ref.IntRef intRef, C974220bLl c974220bLl, String str, Ref.ObjectRef<Bitmap> objectRef, List<Integer> list, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$loadCount = intRef;
                            this.this$0 = c974220bLl;
                            this.$cacheKey = str;
                            this.$bitmap = objectRef;
                            this.$ptsList = list;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$loadCount, this.this$0, this.$cacheKey, this.$bitmap, this.$ptsList, continuation);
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
                                C974170bLg c974170bLg = this.this$0.g;
                                String key = this.$cacheKey;
                                Bitmap bitmap = this.$bitmap.element;
                                Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
                                c974170bLg.getClass();
                                Intrinsics.checkNotNullParameter(key, "key");
                                if (c974170bLg.LIZJ) {
                                    c974170bLg.LIZ.put(key, bitmap);
                                }
                                int i = this.$loadCount.element;
                                if (i < 15 || i % 15 == 0 || i == this.$ptsList.size() - 1) {
                                    C1113830eyw.LIZ("VideoFrameHelper", "loadVideoCache: refresh");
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
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, android.graphics.Bitmap] */
                    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.Bitmap, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r5v2 */
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Boolean invoke(ByteBuffer byteBuffer, Integer num, Integer num2, Integer num3) {
                        int iRoundToInt;
                        int iRoundToInt2;
                        float f3;
                        float f4;
                        ByteBuffer frame = byteBuffer;
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        int iIntValue3 = num3.intValue();
                        Intrinsics.checkNotNullParameter(frame, "frame");
                        C1113830eyw.LIZ("VideoFrameHelper", "loadVideoCache: frame callback");
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iIntValue, iIntValue2, Bitmap.Config.ARGB_8888);
                        objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(frame.position(0));
                        T bitmap = objectRef.element;
                        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
                        T oriBitmap = (Bitmap) bitmap;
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
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            canvas.drawBitmap(oriBitmap, matrix, null);
                            canvas.setBitmap(null);
                            oriBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        }
                        objectRef.element = oriBitmap;
                        C974220bLl c974220bLl6 = c974220bLl5;
                        C974170bLg c974170bLg4 = c974220bLl6.g;
                        String str4 = c974220bLl6.a;
                        c974170bLg4.getClass();
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDV.LIZ, null, new AnonymousClass1(intRef, c974220bLl5, C974170bLg.LIZIZ(iIntValue3, str4), objectRef, arrayList, null), 2, null);
                        return Boolean.valueOf(c974220bLl5.g.LIZJ);
                    }
                };
                vEUtils.getClass();
                Intrinsics.checkNotNullParameter(strMediaFile, "strMediaFile");
                Intrinsics.checkNotNullParameter(ptsMs, "ptsMs");
                com.ss.android.vesdk.VEUtils.getVideoFrames2(strMediaFile, ptsMs, i12, -1, false, new InterfaceC1760420vnp() { // from class: X.0bLm
                    @Override // X.InterfaceC1760420vnp
                    public final boolean processFrame(ByteBuffer byteBuffer, int i13, int i14, int i15) {
                        Function4 tmp0 = function4;
                        VEUtils vEUtils2 = VEUtils.LIZ;
                        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                        return ((Boolean) tmp0.invoke(byteBuffer, Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15))).booleanValue();
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
