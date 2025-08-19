package com.ss.android.ugc.aweme.services.share_story.tasks;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class ShareStoryFlowsKt {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt$downloadImageFlow$1", f = "ShareStoryFlows.kt", i = {1}, l = {MotionEventCompat.AXIS_BRAKE, 80, 56}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt$downloadImageFlow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super ImageInfo>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ List<String> $urls;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$urls = list;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$urls, this.$context, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super ImageInfo> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0078 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r6 = 3
                r8 = 2
                r7 = 1
                if (r0 == 0) goto L17
                if (r0 == r7) goto L91
                if (r0 == r8) goto L62
                if (r0 != r6) goto L79
                kotlin.ResultKt.throwOnFailure(r10)
            L14:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L17:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r5 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.util.List<java.lang.String> r0 = r9.$urls
                r2 = 0
                if (r0 == 0) goto L81
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L81
                java.util.List<java.lang.String> r1 = r9.$urls
                android.content.Context r3 = r9.$context
                r9.L$0 = r5
                r9.L$1 = r1
                r9.L$2 = r3
                r9.label = r8
                kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
                kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r9)
                r2.<init>(r0, r7)
                r2.initCancellability()
                com.bytedance.lighten.core.converter.BaseImageUrlModel r0 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
                r0.<init>(r1)
                com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
                com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt$downloadImageFlow$1$path$1$1 r0 = new com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt$downloadImageFlow$1$path$1$1
                r0.<init>()
                r1.loadBitmap(r0)
                java.lang.Object r10 = r2.getResult()
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r10 != r0) goto L5f
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r9)
            L5f:
                if (r10 != r4) goto L69
                return r4
            L62:
                java.lang.Object r5 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                kotlin.ResultKt.throwOnFailure(r10)
            L69:
                r0 = 0
                r9.L$0 = r0
                r9.L$1 = r0
                r9.L$2 = r0
                r9.label = r6
                java.lang.Object r0 = r5.emit(r10, r9)
                if (r0 != r4) goto L14
                return r4
            L79:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L81:
                com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo r1 = new com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo
                java.lang.String r0 = ""
                r1.<init>(r0, r2, r2)
                r9.label = r7
                java.lang.Object r0 = r5.emit(r1, r9)
                if (r0 != r4) goto L94
                return r4
            L91:
                kotlin.ResultKt.throwOnFailure(r10)
            L94:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt$saveDrawableFlow$1", f = "ShareStoryFlows.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt$saveDrawableFlow$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2433461 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ int $res;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433461(Context context, int i, Continuation<? super C2433461> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$res = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2433461 c2433461 = new C2433461(this.$context, this.$res, continuation);
            c2433461.L$0 = obj;
            return c2433461;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super String> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException, IOException {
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
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Drawable drawable = this.$context.getResources().getDrawable(this.$res, null);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.$context).getPath());
                sb.append("/cache/share_story");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    file.mkdirs();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(UUID.randomUUID());
                sb2.append(".png");
                String absolutePath = new File(file, StringBuilderCache.release(sb2)).getAbsolutePath();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(absolutePath);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.sha76.tas.ShareStoryFlowsKt$saveDrawableFlow$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.label = 1;
                if (flowCollector.emit(absolutePath, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final Flow<ImageInfo> downloadImageFlow(Context context, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FlowKt.flow(new AnonymousClass1(list, context, null));
    }

    public static final Flow<String> saveDrawableFlow(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FlowKt.flowOn(FlowKt.flow(new C2433461(context, i, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }
}
