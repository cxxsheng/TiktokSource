package com.bytedance.ies.ugc.aweme.evil.view.css;

import X.C1528710pm6;
import X.C838570WoG;
import X.InterfaceC838590WoI;
import android.graphics.Typeface;
import android.util.Pair;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.view.css.FontManager$loadTypeface$1", f = "FontManager.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FontManager$loadTypeface$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ File $fontFile;
    public final /* synthetic */ InterfaceC838590WoI $listener;
    public final /* synthetic */ LogMonitor $lohMonitor;
    public final /* synthetic */ String $uri;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontManager$loadTypeface$1(String str, File file, LogMonitor logMonitor, InterfaceC838590WoI interfaceC838590WoI, Continuation continuation) {
        super(2, continuation);
        this.$uri = str;
        this.$fontFile = file;
        this.$lohMonitor = logMonitor;
        this.$listener = interfaceC838590WoI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new FontManager$loadTypeface$1(this.$uri, this.$fontFile, this.$lohMonitor, this.$listener, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.view.css.FontManager$loadTypeface$1$1", f = "FontManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.evil.view.css.FontManager$loadTypeface$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef $typeface;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef objectRef, Continuation continuation) {
            super(2, continuation);
            this.$typeface = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return FontManager$loadTypeface$1.this.new AnonymousClass1(this.$typeface, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RenamedLruCache<String, Typeface> renamedLruCache = C838570WoG.LIZ;
                C838570WoG.LIZ.put(FontManager$loadTypeface$1.this.$uri, this.$typeface.element);
                FontManager$loadTypeface$1.this.$listener.LIZ((Typeface) this.$typeface.element);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, android.graphics.Typeface] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        ?? LIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Throwable th = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineSync coroutineSync = CoroutineSync.LIZJ;
            String str3 = this.$uri;
            FontManager$loadTypeface$1$loaderData$1 fontManager$loadTypeface$1$loaderData$1 = new FontManager$loadTypeface$1$loaderData$1(this, null);
            this.label = 1;
            obj = coroutineSync.LIZ(str3, fontManager$loadTypeface$1$loaderData$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1528710pm6 c1528710pm6 = (C1528710pm6) obj;
        if (c1528710pm6 != null && c1528710pm6.LJII) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            synchronized (C838570WoG.LIZIZ) {
                if (!this.$fontFile.exists()) {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.$fontFile);
                    try {
                        fileOutputStream.write(c1528710pm6.LJI);
                        CloseableKt.closeFinally(fileOutputStream, null);
                    } finally {
                    }
                }
                LIZIZ = C838570WoG.LIZIZ(this.$uri, this.$fontFile, this.$lohMonitor);
            }
            objectRef.element = LIZIZ;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(objectRef, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            LogMonitor logMonitor = this.$lohMonitor;
            if (logMonitor != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("字体资源[");
                sb.append(this.$uri);
                sb.append("]下载失败，原因是");
                if (c1528710pm6 == null || (str = c1528710pm6.LJIIIZ) == null) {
                    str = "null";
                }
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                Pair<String, String>[] pairArr = new Pair[2];
                pairArr[0] = new Pair<>("name", this.$uri);
                if (c1528710pm6 == null || (str2 = c1528710pm6.LJIIIZ) == null) {
                    str2 = "null";
                }
                pairArr[1] = new Pair<>(MiPushCommandMessage.KEY_REASON, str2);
                logMonitor.logLoadWarn(-510, strRelease, pairArr);
            }
            this.$listener.fail();
        }
        return Unit.INSTANCE;
    }
}
