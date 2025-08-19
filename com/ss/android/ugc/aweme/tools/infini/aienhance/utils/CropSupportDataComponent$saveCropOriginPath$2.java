package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import X.C0TWZ;
import X.C2268221DjV;
import X.C680150QfK;
import X.C760580Tll;
import X.C767610Tx6;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.utils.CropSupportDataComponent$saveCropOriginPath$2", f = "CropSupportDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CropSupportDataComponent$saveCropOriginPath$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC741680SwN $pack;
    public final /* synthetic */ C767610Tx6 $state;
    public int label;
    public final /* synthetic */ CropSupportDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropSupportDataComponent$saveCropOriginPath$2(CropSupportDataComponent cropSupportDataComponent, InterfaceC741680SwN interfaceC741680SwN, C767610Tx6 c767610Tx6, Continuation<? super CropSupportDataComponent$saveCropOriginPath$2> continuation) {
        super(2, continuation);
        this.this$0 = cropSupportDataComponent;
        this.$pack = interfaceC741680SwN;
        this.$state = c767610Tx6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CropSupportDataComponent$saveCropOriginPath$2(this.this$0, this.$pack, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v77, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair<String, Integer> resourceInfo;
        ?? first;
        ?? draftDirFilePath;
        Object next;
        Pair<String, Integer> resourceInfo2;
        ?? first2;
        Object next2;
        ?? draftDirFilePath2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            File file = new File(((File) this.this$0.c.getValue()).getAbsolutePath());
            if (!file.exists()) {
                file.mkdirs();
            }
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.$pack.getData().getOriginDataList());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = infiniClipOriginalData.getDraftDirFilePath();
            CropSupportDataComponent cropSupportDataComponent = this.this$0;
            C680150QfK c680150QfK = cropSupportDataComponent.b;
            KProperty<?>[] kPropertyArr = CropSupportDataComponent.f;
            Object obj2 = null;
            if (C0TWZ.LIZJ(((CreationData) c680150QfK.getValue(cropSupportDataComponent, kPropertyArr[0])).getLivePhotoModel())) {
                CropSupportDataComponent cropSupportDataComponent2 = this.this$0;
                LivePhotoDraftModel livePhotoModel = ((CreationData) cropSupportDataComponent2.b.getValue(cropSupportDataComponent2, kPropertyArr[0])).getLivePhotoModel();
                if (livePhotoModel != null && livePhotoModel.getMode() == 2) {
                    Iterator<T> it = this.$pack.getData().getOriginDataList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (((InfiniClipOriginalData) next2).getType() == InfiniResourceMode.IMAGE) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) next2;
                    if (infiniClipOriginalData2 != null && (draftDirFilePath2 = infiniClipOriginalData2.getDraftDirFilePath()) != 0) {
                        objectRef.element = draftDirFilePath2;
                    }
                } else {
                    Iterator<T> it2 = this.$pack.getEditor().LJIIJ().LLJ().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
                    if (interfaceC732090Sgu != null && (resourceInfo2 = interfaceC732090Sgu.getResourceInfo()) != null && (first2 = resourceInfo2.getFirst()) != 0) {
                        objectRef.element = first2;
                    }
                }
            }
            if (C760580Tll.LJI(this.$pack)) {
                InterfaceC741680SwN interfaceC741680SwN = this.$pack;
                Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
                if (InfiniPackDataReviewerExtKt.LJJJJZ(interfaceC741680SwN.getData())) {
                    Iterator<T> it3 = this.$pack.getData().getOriginDataList().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (((InfiniClipOriginalData) next3).getType() == InfiniResourceMode.IMAGE) {
                            obj2 = next3;
                            break;
                        }
                    }
                    InfiniClipOriginalData infiniClipOriginalData3 = (InfiniClipOriginalData) obj2;
                    if (infiniClipOriginalData3 != null && (draftDirFilePath = infiniClipOriginalData3.getDraftDirFilePath()) != 0) {
                        objectRef.element = draftDirFilePath;
                    }
                } else {
                    Iterator<T> it4 = this.$pack.getEditor().LJIIJ().LLJ().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next4 = it4.next();
                        if (((InterfaceC732090Sgu) next4).getResourceInfo().getSecond().intValue() == 1) {
                            obj2 = next4;
                            break;
                        }
                    }
                    InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) obj2;
                    if (interfaceC732090Sgu2 != null && (resourceInfo = interfaceC732090Sgu2.getResourceInfo()) != null && (first = resourceInfo.getFirst()) != 0) {
                        objectRef.element = first;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getAbsolutePath());
            sb.append(File.separator);
            sb.append("crop_");
            sb.append(System.currentTimeMillis());
            sb.append(".jpeg");
            final File file2 = new File(StringBuilderCache.release(sb));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File((String) objectRef.element));
            lightenImageRequestBuilderLoad.with(C2268221DjV.LIZIZ());
            final C767610Tx6 c767610Tx6 = this.$state;
            final InterfaceC741680SwN interfaceC741680SwN2 = this.$pack;
            final CropSupportDataComponent cropSupportDataComponent3 = this.this$0;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0Tlz
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("saveCropOriginPath onFailed: ");
                    sb2.append(Log.getStackTraceString(th));
                    sb2.append(' ');
                    C1G59.LJI(c530450KkS, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    boolean z;
                    C1275970jCS.LIZ(bitmap);
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("saveCropOriginPath onCompleted: ");
                    if (bitmap != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    sb2.append(' ');
                    C1G59.LJI(c530450KkS, StringBuilderCache.release(sb2));
                    if (bitmap != null) {
                        RectF rectF = c767610Tx6.LIZIZ;
                        Bitmap bitmapLIZJ = C540660L2f.LIZJ(bitmap, rectF.left, rectF.top, rectF.right, rectF.bottom);
                        Intrinsics.checkNotNullExpressionValue(bitmapLIZJ, "cropBitmap(...)");
                        Matrix matrix = new Matrix();
                        float f = c767610Tx6.LIZJ;
                        if (f != 0.0f) {
                            matrix.postRotate(360 - f);
                        }
                        Pair<Boolean, Boolean> pair = c767610Tx6.LJ;
                        if (pair != null) {
                            if (pair.getFirst().booleanValue()) {
                                matrix.preScale(-1.0f, 1.0f);
                            }
                            if (c767610Tx6.LJ.getSecond().booleanValue()) {
                                matrix.preScale(1.0f, -1.0f);
                            }
                        }
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZJ, 0, 0, bitmapLIZJ.getWidth(), bitmapLIZJ.getHeight(), matrix, true);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, file2);
                        interfaceC741680SwN2.getData().getAiCommonData().setCropMainTrackPath(objectRef.element);
                        interfaceC741680SwN2.getData().getAiCommonData().setCropTargetPath(file2.getAbsolutePath());
                        MutableLiveData<C760730Tm0> mutableLiveData = cropSupportDataComponent3.d;
                        String str = objectRef.element;
                        String absolutePath = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        mutableLiveData.setValue(new C760730Tm0(str, absolutePath));
                    }
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
