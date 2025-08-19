package com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.biz;

import X.C1213740ha5;
import android.app.Activity;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.EditorComposer;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.biz.SSPPublishItemModel$saveBitmap$1", f = "SSPPublishItemModel.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SSPPublishItemModel$saveBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public int label;
    public final /* synthetic */ C1213740ha5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSPPublishItemModel$saveBitmap$1(C1213740ha5 c1213740ha5, Bitmap bitmap, Continuation<? super SSPPublishItemModel$saveBitmap$1> continuation) {
        super(2, continuation);
        this.this$0 = c1213740ha5;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SSPPublishItemModel$saveBitmap$1(this.this$0, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.biz.SSPPublishItemModel$saveBitmap$1$1", f = "SSPPublishItemModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.biz.SSPPublishItemModel$saveBitmap$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $path;
        public int label;
        public final /* synthetic */ C1213740ha5 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, C1213740ha5 c1213740ha5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$path = str;
            this.this$0 = c1213740ha5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$path, this.this$0, continuation);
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
                if (this.$path.length() > 0) {
                    C1213740ha5 c1213740ha5 = this.this$0;
                    String str = this.$path;
                    c1213740ha5.getClass();
                    Creation creation = CreationDslKt.creation(new ALambdaS137S1100000_12(str, c1213740ha5, 23));
                    IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                    Activity activity = c1213740ha5.LIZ.LIZ;
                    EditorComposer infiniEditor = creation.getInfiniEditor();
                    Intrinsics.checkNotNull(infiniEditor);
                    IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, infiniEditor, creation.getPublish(), creation.getBizData(), null, null, null, null, null, 400, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.this$0.LIZ.LIZ).getPath());
            sb.append("/comment/cache/images");
            sb.append(File.separator);
            sb.append("screen_shot_cropped.png");
            String strRelease = StringBuilderCache.release(sb);
            UGFileUtilsKt.saveBitmap(this.$bitmap, strRelease, Bitmap.CompressFormat.PNG, UGPermissionsCert.LIZ.getProviderQrcodeCert());
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(strRelease, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
