package com.ss.android.ugc.aweme.ecommerce.im.edit;

import X.C2268221DjV;
import X.C428810Gku;
import X.C431150Gog;
import X.C431270Gos;
import X.InterfaceC679930Qey;
import android.content.Intent;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ecommerce.im.edit.preview.ECommerceIMPreviewSavePermissionHelper;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS107S1000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity$onCompileVideoDone$1", f = "ECommerceIMVideoPreviewActivity.kt", i = {0, 0}, l = {238, 241}, m = "invokeSuspend", n = {"mediaFile", "coverFile"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class ECommerceIMVideoPreviewActivity$onCompileVideoDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $imageDir;
    public final /* synthetic */ String $recordFilePath;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ECommerceIMVideoPreviewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceIMVideoPreviewActivity$onCompileVideoDone$1(ECommerceIMVideoPreviewActivity eCommerceIMVideoPreviewActivity, String str, String str2, Continuation<? super ECommerceIMVideoPreviewActivity$onCompileVideoDone$1> continuation) {
        super(2, continuation);
        this.this$0 = eCommerceIMVideoPreviewActivity;
        this.$recordFilePath = str;
        this.$imageDir = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECommerceIMVideoPreviewActivity$onCompileVideoDone$1(this.this$0, this.$recordFilePath, this.$imageDir, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity$onCompileVideoDone$1$3", f = "ECommerceIMVideoPreviewActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity$onCompileVideoDone$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C431150Gog $mediaFile;
        public int label;
        public final /* synthetic */ ECommerceIMVideoPreviewActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ECommerceIMVideoPreviewActivity eCommerceIMVideoPreviewActivity, C431150Gog c431150Gog, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = eCommerceIMVideoPreviewActivity;
            this.$mediaFile = c431150Gog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$mediaFile, continuation);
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
                InterfaceC679930Qey interfaceC679930Qey = this.this$0.f9657m;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                ECommerceIMVideoPreviewActivity eCommerceIMVideoPreviewActivity = this.this$0;
                Intent intent = new Intent();
                intent.putExtra("key.media.choose.result", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), new C431150Gog[]{this.$mediaFile}));
                eCommerceIMVideoPreviewActivity.setResult(-1, intent);
                this.this$0.finish();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C431150Gog c431150Gog;
        File file;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) this.L$1;
            c431150Gog = (C431150Gog) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            ECommerceIMVideoPreviewActivity eCommerceIMVideoPreviewActivity = this.this$0;
            if (eCommerceIMVideoPreviewActivity.r) {
                ((ECommerceIMPreviewSavePermissionHelper) eCommerceIMVideoPreviewActivity.f9658t.getValue()).LIZ(new ALambdaS107S1000000_9(this.$recordFilePath, 3), new ALambdaS840S0100000_9(this.this$0, 54));
            }
            c431150Gog = new C431150Gog(this.$recordFilePath, new File(this.$recordFilePath).length(), UGCMonitor.TYPE_VIDEO, "");
            file = new File(this.$imageDir, C431270Gos.LIZ(".jpg"));
            String str = this.$recordFilePath;
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            this.L$0 = c431150Gog;
            this.L$1 = file;
            this.label = 1;
            obj = C428810Gku.LIZ(str, absolutePath, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            String absolutePath2 = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            c431150Gog.LIZJ(absolutePath2);
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, c431150Gog, null);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
