package com.ss.android.ugc.aweme.bizlogic.lightinteraction;

import X.C0HQ8;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenHelper;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader$display$1", f = "RemoteImageSpanLoader.kt", i = {}, l = {79, 86}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RemoteImageSpanLoader$display$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ RemoteImageSpanLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteImageSpanLoader$display$1(RemoteImageSpanLoader remoteImageSpanLoader, Continuation<? super RemoteImageSpanLoader$display$1> continuation) {
        super(2, continuation);
        this.this$0 = remoteImageSpanLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteImageSpanLoader$display$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader$display$1$1", f = "RemoteImageSpanLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader$display$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $localPath;
        public int label;
        public final /* synthetic */ RemoteImageSpanLoader this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RemoteImageSpanLoader remoteImageSpanLoader, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = remoteImageSpanLoader;
            this.$localPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$localPath, continuation);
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
                if (!this.this$0.LIZLLL) {
                    return Unit.INSTANCE;
                }
                RelationLog.i("relation_interaction", "showButtonText, with img cache");
                RemoteImageSpanLoader remoteImageSpanLoader = this.this$0;
                TextView textView = remoteImageSpanLoader.LIZ;
                Context context = this.this$0.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Uri uriFromFile = Uri.fromFile(new File(this.$localPath));
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                textView.setText(remoteImageSpanLoader.LIZJ(new CenterImageSpan(context, uriFromFile)));
                RemoteImageSpanLoader remoteImageSpanLoader2 = this.this$0;
                TextView textView2 = remoteImageSpanLoader2.LIZ;
                final String string = remoteImageSpanLoader2.LIZIZ.toString();
                remoteImageSpanLoader2.getClass();
                if (textView2 != null && string != null) {
                    ViewCompat.setAccessibilityDelegate(textView2, new AccessibilityDelegateCompat() { // from class: X.05AB
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            if (!TextUtils.isEmpty(string)) {
                                host.setContentDescription(string);
                            }
                            info.setClassName(Button.class.getName());
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader$display$1$2", f = "RemoteImageSpanLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader$display$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ RemoteImageSpanLoader this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RemoteImageSpanLoader remoteImageSpanLoader, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = remoteImageSpanLoader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                RemoteImageSpanLoader remoteImageSpanLoader = this.this$0;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(remoteImageSpanLoader.LJ, remoteImageSpanLoader.LJFF, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                TextView textView = remoteImageSpanLoader.LIZ;
                Context context = remoteImageSpanLoader.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(remoteImageSpanLoader.LIZJ(new CenterImageSpan(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap)));
                RelationLog.i("relation_interaction", "showButtonText, start load img");
                String str = remoteImageSpanLoader.LIZJ;
                final ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(remoteImageSpanLoader, 118);
                Lighten.LIZJ(Uri.parse(str)).loadBitmap(new ImageLoadListener() { // from class: X.0FWl
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCanceled() {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        C1275970jCS.LIZ(bitmap);
                        aLambdaS892S0100000_8.invoke(bitmap);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showButtonText, load img failed, ");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        RelationLog.i("relation_interaction", StringBuilderCache.release(sb));
                        aLambdaS892S0100000_8.invoke(null);
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            try {
                objCreateFailure = LightenHelper.getImageFilePath(this.this$0.LIZJ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.lig2.RemoteImageSpanLoader$display$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                str = "";
            }
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && C0HQ8.LJIILL(str)) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, str, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                this.label = 2;
                if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
