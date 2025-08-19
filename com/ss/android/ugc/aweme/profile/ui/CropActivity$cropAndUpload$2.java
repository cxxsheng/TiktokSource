package com.ss.android.ugc.aweme.profile.ui;

import X.C536530KuG;
import X.C537320KvX;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.profile.panda.utils.ErrorToastException;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
import java.io.File;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.CropActivity$cropAndUpload$2", f = "CropActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CropActivity$cropAndUpload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $cropAndSaveSecureFrameSuccess;
    public final /* synthetic */ Ref.ObjectRef<File> $file;
    public final /* synthetic */ Ref.BooleanRef $saveSuccess;
    public int label;
    public final /* synthetic */ CropActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropActivity$cropAndUpload$2(Ref.ObjectRef<File> objectRef, CropActivity cropActivity, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Continuation<? super CropActivity$cropAndUpload$2> continuation) {
        super(2, continuation);
        this.$file = objectRef;
        this.this$0 = cropActivity;
        this.$saveSuccess = booleanRef;
        this.$cropAndSaveSecureFrameSuccess = booleanRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CropActivity$cropAndUpload$2(this.$file, this.this$0, this.$saveSuccess, this.$cropAndSaveSecureFrameSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, bytedance.io.BdFile, java.io.File] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C536530KuG.LIZ("y+6X0OzqfIqkZDbYHfFiN/8XI5fyqrwX5cyGZWpH2Ctl7L3w6lo=");
            ?? LIZIZ = C536530KuG.LIZIZ("y+6X0OzqfIqkZDbYHfFiN/8XI5fyqrwX5cyGZWpH2Ctl7L3w6lo=");
            this.$file.element = LIZIZ;
            CropActivity cropActivity = this.this$0;
            PinchImageView pinchImageView = cropActivity.c;
            Bitmap bitmap = null;
            if (pinchImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
                pinchImageView = null;
            }
            Bitmap bitmap2 = this.this$0.q;
            if (bitmap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("originalBitmap");
            } else {
                bitmap = bitmap2;
            }
            Pair<Bitmap, Integer> pairJ4 = cropActivity.j4(pinchImageView, bitmap);
            Bitmap first = pairJ4.getFirst();
            if (first != null) {
                CropActivity cropActivity2 = this.this$0;
                cropActivity2.r = first;
                cropActivity2.l = LIZIZ.getAbsolutePath();
                Ref.BooleanRef booleanRef = this.$saveSuccess;
                String parent = LIZIZ.getParent();
                String name = LIZIZ.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                booleanRef.element = C537320KvX.LIZ(parent, name, first);
                this.$cropAndSaveSecureFrameSuccess.element = this.this$0.Z3().getFirst().booleanValue();
                return Unit.INSTANCE;
            }
            String string = this.this$0.getString(pairJ4.getSecond().intValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            throw new ErrorToastException(string);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
