package com.ss.android.ugc.aweme.tools.infini.erase;

import X.C04GP;
import X.C1375850lnY;
import X.C1375880lnb;
import X.C1375910lne;
import X.C1375920lnf;
import X.C500380Jd3;
import X.C540660L2f;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent$sceneActions$1$21$1", f = "EditEraseComponent.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class EditEraseComponent$sceneActions$1$21$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $it;
    public final /* synthetic */ long $startTime;
    public int label;
    public final /* synthetic */ EditEraseComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditEraseComponent$sceneActions$1$21$1(EditEraseComponent editEraseComponent, Bitmap bitmap, long j, Continuation<? super EditEraseComponent$sceneActions$1$21$1> continuation) {
        super(2, continuation);
        this.this$0 = editEraseComponent;
        this.$it = bitmap;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditEraseComponent$sceneActions$1$21$1(this.this$0, this.$it, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent$sceneActions$1$21$1$1", f = "EditEraseComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent$sceneActions$1$21$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bitmap $mosaicBitmap;
        public final /* synthetic */ String $mosaicPath;
        public int label;
        public final /* synthetic */ EditEraseComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EditEraseComponent editEraseComponent, String str, Bitmap bitmap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = editEraseComponent;
            this.$mosaicPath = str;
            this.$mosaicBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$mosaicPath, this.$mosaicBitmap, continuation);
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
                EditEraseComponent editEraseComponent = this.this$0;
                String str = this.$mosaicPath;
                Bitmap bitmap = this.$mosaicBitmap;
                C1375920lnf c1375920lnf = editEraseComponent.n;
                if (c1375920lnf != null) {
                    editEraseComponent.postState(new ALambdaS913S0100000_29(new C1375910lne(C1375880lnb.LIZ(c1375920lnf), str, new WeakReference(bitmap)), 775));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int mosaicBlockSize;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                EditEraseComponent editEraseComponent = this.this$0;
                Bitmap bitmap = this.$it;
                editEraseComponent.getClass();
                Bitmap bitmapS0 = EditEraseComponent.s0(bitmap);
                if (EditEraseSwitch.LIZ().getMosaicBlockSize() >= 0) {
                    mosaicBlockSize = EditEraseSwitch.LIZ().getMosaicBlockSize();
                } else {
                    mosaicBlockSize = 9;
                }
                Bitmap bitmapLIZ = C04GP.LIZ(bitmapS0, mosaicBlockSize, Bitmap.Config.RGB_565);
                String creationId = this.this$0.getCreationData().getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                String strLIZIZ = C1375850lnY.LIZIZ(creationId, String.valueOf(System.currentTimeMillis()));
                C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, strLIZIZ, bitmapLIZ, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.era.EditEraseComponent$sceneActions$1$21$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }
}
