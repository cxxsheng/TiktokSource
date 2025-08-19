package com.example.nlecomponent.component;

import X.C404560Fmt;
import X.C428710Gkk;
import X.C762850TpQ;
import X.InterfaceC1760420vnp;
import X.InterfaceC762690TpA;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.example.nlecomponent.component.NLEGetFramesComponent$execute$job$1", f = "NLEGetFramesComponent.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class NLEGetFramesComponent$execute$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<List<Bitmap>> $frameBitmapList;
    public final /* synthetic */ Ref.ObjectRef<List<String>> $framePathLst;
    public final /* synthetic */ HashMap<String, Object> $input;
    public final /* synthetic */ Ref.ObjectRef<HashMap<String, Object>> $result;
    public final /* synthetic */ Ref.ObjectRef<List<Float>> $scoreList;
    public Object L$0;
    public int label;
    public final /* synthetic */ NLEGetFramesComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEGetFramesComponent$execute$job$1(NLEGetFramesComponent nLEGetFramesComponent, Ref.ObjectRef<List<Bitmap>> objectRef, Ref.ObjectRef<List<String>> objectRef2, Ref.ObjectRef<List<Float>> objectRef3, HashMap<String, Object> map, Ref.ObjectRef<HashMap<String, Object>> objectRef4, Continuation<? super NLEGetFramesComponent$execute$job$1> continuation) {
        super(2, continuation);
        this.this$0 = nLEGetFramesComponent;
        this.$frameBitmapList = objectRef;
        this.$framePathLst = objectRef2;
        this.$scoreList = objectRef3;
        this.$input = map;
        this.$result = objectRef4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NLEGetFramesComponent$execute$job$1(this.this$0, this.$frameBitmapList, this.$framePathLst, this.$scoreList, this.$input, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        Pair pair;
        Context context;
        List<Float> list;
        String absolutePath;
        Bitmap.CompressFormat compressFormat;
        List<Float> list2;
        List<Float> list3;
        Ref.ObjectRef<HashMap<String, Object>> objectRef;
        T t2;
        Object obj2 = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj2);
                t2 = obj2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj2);
            Function1<? super HashMap<String, Object>, ? extends HashMap<String, Object>> function1 = this.this$0.LJII;
            if (function1 != null) {
                function1.invoke(null);
            }
            NLEGetFramesComponent nLEGetFramesComponent = this.this$0;
            List list4 = this.$frameBitmapList.element;
            List<String> list5 = this.$framePathLst.element;
            List list6 = this.$scoreList.element;
            if (nLEGetFramesComponent.LJI != null && nLEGetFramesComponent.LJIIJ != null) {
                Object value = nLEGetFramesComponent.LJIIIZ.getValue();
                String path = nLEGetFramesComponent.LJI;
                ArrayList<Long> timeStamp = nLEGetFramesComponent.LJIIJ;
                Intrinsics.checkNotNull(timeStamp);
                int i2 = nLEGetFramesComponent.LIZJ;
                int i3 = nLEGetFramesComponent.LIZLLL;
                value.getClass();
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
                final ArrayList arrayList = new ArrayList();
                int[] iArr = new int[timeStamp.size()];
                int size = timeStamp.size();
                for (int i4 = 0; i4 < size; i4++) {
                    iArr[i4] = (int) (timeStamp.get(i4).longValue() / 1000);
                }
                VEUtils.getVideoFrames(path, iArr, i2, i3, false, new InterfaceC1760420vnp() { // from class: X.0Gl4
                    @Override // X.InterfaceC1760420vnp
                    public final boolean processFrame(ByteBuffer byteBuffer, int i5, int i6, int i7) {
                        List bitmapLst = arrayList;
                        Intrinsics.checkNotNullParameter(bitmapLst, "$bitmapLst");
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                        bitmapLst.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        return true;
                    }
                });
                list4.addAll(0, arrayList);
            } else {
                int i5 = nLEGetFramesComponent.LIZJ;
                FrameSizeOption frameSizeOption = FrameSizeOption.DEFAULT;
                if (i5 == frameSizeOption.getValue() && nLEGetFramesComponent.LIZLLL == frameSizeOption.getValue()) {
                    int i6 = nLEGetFramesComponent.LIZJ;
                    if (i6 > 0 && nLEGetFramesComponent.LIZLLL > 0) {
                        pair = new Pair(Integer.valueOf(i6), Integer.valueOf(nLEGetFramesComponent.LIZLLL));
                    } else {
                        Pair<Integer, Integer> canvasSize = nLEGetFramesComponent.LIZIZ.LJI().getCanvasSize();
                        Integer first = canvasSize.getFirst();
                        Integer canvasH = canvasSize.getSecond();
                        float fIntValue = first.intValue();
                        Intrinsics.checkNotNullExpressionValue(canvasH, "canvasH");
                        float fIntValue2 = fIntValue / canvasH.intValue();
                        if (first.intValue() > canvasH.intValue()) {
                            pair = new Pair(Integer.valueOf((int) (fIntValue2 * 256)), 256);
                        } else {
                            pair = new Pair(256, Integer.valueOf((int) (256 / fIntValue2)));
                        }
                    }
                } else {
                    pair = new Pair(Integer.valueOf(nLEGetFramesComponent.LIZJ), Integer.valueOf(nLEGetFramesComponent.LIZLLL));
                }
                C762850TpQ c762850TpQ = (C762850TpQ) nLEGetFramesComponent.LJIIIZ.getValue();
                ArrayList<Long> t3 = nLEGetFramesComponent.LJIIJ;
                Intrinsics.checkNotNull(t3);
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                NLE_GET_FRAME_FLAGS flag = nLEGetFramesComponent.LJ;
                if (nLEGetFramesComponent.LJFF) {
                    context = null;
                    list5 = null;
                } else {
                    list4 = null;
                    context = nLEGetFramesComponent.LIZ;
                }
                c762850TpQ.getClass();
                Intrinsics.checkNotNullParameter(t3, "t");
                Intrinsics.checkNotNullParameter(flag, "flag");
                System.currentTimeMillis();
                final ArrayList arrayList2 = new ArrayList();
                final ArrayList arrayList3 = new ArrayList();
                final CountDownLatch countDownLatch = new CountDownLatch(t3.size());
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = System.currentTimeMillis();
                c762850TpQ.LIZ.LJI().LJJLI(t3, iIntValue, iIntValue2, flag, false, new INLEListenerGetImage() { // from class: X.0Gko
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
                    public final int LIZ(byte[] bArr, int i7, int i8, int i9, float f) {
                        Ref.LongRef veGetSingleFrameStartTime = longRef;
                        List resBmp = arrayList2;
                        List resScore = arrayList3;
                        CountDownLatch countDownLatch2 = countDownLatch;
                        Intrinsics.checkNotNullParameter(veGetSingleFrameStartTime, "$veGetSingleFrameStartTime");
                        Intrinsics.checkNotNullParameter(resBmp, "$resBmp");
                        Intrinsics.checkNotNullParameter(resScore, "$resScore");
                        Intrinsics.checkNotNullParameter(countDownLatch2, "$countDownLatch");
                        if (bArr != null) {
                            veGetSingleFrameStartTime.element = System.currentTimeMillis();
                            System.currentTimeMillis();
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                            resBmp.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            resScore.add(Float.valueOf(f));
                            countDownLatch2.countDown();
                            return 0;
                        }
                        return 0;
                    }
                });
                countDownLatch.await();
                Pair pair2 = new Pair(arrayList2, arrayList3);
                List list7 = (List) pair2.getFirst();
                List list8 = (List) pair2.getSecond();
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list7);
                int size2 = copyOnWriteArrayList.size();
                int i7 = 1;
                int i8 = 0;
                while (i8 < size2) {
                    int i9 = i8 + 1;
                    if (list6 != null) {
                        list6.add(list8.get(i8));
                    }
                    Bitmap _bmp = (Bitmap) copyOnWriteArrayList.get(i8);
                    if (list4 != null) {
                        Intrinsics.checkNotNull(list4);
                        Intrinsics.checkNotNullExpressionValue(_bmp, "_bmp");
                        list4.add(_bmp);
                    }
                    if (list5 != null && context != null) {
                        String strValueOf = String.valueOf(i7);
                        if (i7 < 10) {
                            strValueOf = Intrinsics.stringPlus("0", strValueOf);
                        }
                        String strStringPlus = Intrinsics.stringPlus(strValueOf, ".png");
                        Intrinsics.checkNotNull(context);
                        list = null;
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath()) == null) {
                            break;
                        }
                        String str = absolutePath + '/' + strStringPlus;
                        i7++;
                        File file = new File(str);
                        if (Intrinsics.areEqual("png", "png")) {
                            compressFormat = Bitmap.CompressFormat.PNG;
                        } else {
                            compressFormat = Bitmap.CompressFormat.JPEG;
                        }
                        if (C428710Gkk.LIZ(compressFormat, _bmp, file)) {
                            Intrinsics.checkNotNull(list5);
                            list5.add(str);
                        }
                        _bmp.recycle();
                    }
                    i8 = i9;
                }
            }
            list = null;
            ArrayList<Long> arrayList4 = this.this$0.LJIIJ;
            if (this.$framePathLst.element.size() > 0) {
                list2 = (List) this.$framePathLst.element;
            } else {
                list2 = list;
            }
            if (this.$frameBitmapList.element.size() > 0) {
                list3 = (List) this.$frameBitmapList.element;
            } else {
                list3 = list;
            }
            if (this.$scoreList.element.size() > 0) {
                list = this.$scoreList.element;
            }
            C404560Fmt c404560Fmt = new C404560Fmt(arrayList4, list2, list3, list);
            this.$input.put("get_frame_result", c404560Fmt);
            Function1<? super HashMap<String, Object>, ? extends HashMap<String, Object>> function12 = this.this$0.LJIIIIZZ;
            if (function12 != null) {
                function12.invoke(MapsKt__MapsKt.hashMapOf(TuplesKt.to("result", c404560Fmt)));
            }
            objectRef = this.$result;
            InterfaceC762690TpA interfaceC762690TpA = this.this$0.LJIIJJI;
            if (interfaceC762690TpA != null) {
                HashMap<String, Object> map = this.$input;
                this.L$0 = objectRef;
                this.label = 1;
                Object objLIZIZ = interfaceC762690TpA.LIZIZ(map, this);
                t2 = objLIZIZ;
                if (objLIZIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                t2 = this.$input;
            }
        }
        objectRef.element = t2;
        return Unit.INSTANCE;
    }
}
