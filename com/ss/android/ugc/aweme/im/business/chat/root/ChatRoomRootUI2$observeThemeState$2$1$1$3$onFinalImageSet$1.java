package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1993007kb;
import X.C557500Lmz;
import X.C557600Ln9;
import X.C557620LnB;
import Y.ACallableS51S0101000_13;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeBgJumpExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1", f = "ChatRoomRootUI2.kt", i = {}, l = {423}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Animatable $animatable;
    public final /* synthetic */ String $id;
    public final /* synthetic */ ImageInfo $imageInfo;
    public final /* synthetic */ Ref.BooleanRef $isDarkImage;
    public final /* synthetic */ Ref.ObjectRef<Bitmap> $placeHolderBitmap;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C557500Lmz this$0;
    public final /* synthetic */ ChatRoomRootUI2 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1(Ref.BooleanRef booleanRef, C557500Lmz c557500Lmz, String str, ImageInfo imageInfo, Animatable animatable, ChatRoomRootUI2 chatRoomRootUI2, Ref.ObjectRef<Bitmap> objectRef, Continuation<? super ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1> continuation) {
        super(2, continuation);
        this.$isDarkImage = booleanRef;
        this.this$0 = c557500Lmz;
        this.$id = str;
        this.$imageInfo = imageInfo;
        this.$animatable = animatable;
        this.this$1 = chatRoomRootUI2;
        this.$placeHolderBitmap = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1 chatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1 = new ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1(this.$isDarkImage, this.this$0, this.$id, this.$imageInfo, this.$animatable, this.this$1, this.$placeHolderBitmap, continuation);
        chatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1.L$0 = obj;
        return chatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                booleanRef = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(objAwait);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwait);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            booleanRef = this.$isDarkImage;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.$imageInfo, this.$placeHolderBitmap, this.this$1, this.$isDarkImage, null), 2, null);
            this.L$0 = booleanRef;
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        booleanRef.element = ((Boolean) objAwait).booleanValue();
        super/*com.facebook.drawee.controller.BaseControllerListener*/.onFinalImageSet(this.$id, this.$imageInfo, this.$animatable);
        C557600Ln9.LJI = Boxing.boxLong(System.currentTimeMillis());
        Conversation conversation = this.this$1.getConversation();
        if (conversation != null) {
            ImTask.callInBackground("LoadMobReporter_report", new ACallableS51S0101000_13(conversation, 0, 0));
        }
        this.this$1.dispatchThemeChanged(true, this.$isDarkImage.element);
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1$1", f = "ChatRoomRootUI2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public final /* synthetic */ ImageInfo $imageInfo;
        public final /* synthetic */ Ref.BooleanRef $isDarkImage;
        public final /* synthetic */ Ref.ObjectRef<Bitmap> $placeHolderBitmap;
        public int label;
        public final /* synthetic */ ChatRoomRootUI2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageInfo imageInfo, Ref.ObjectRef<Bitmap> objectRef, ChatRoomRootUI2 chatRoomRootUI2, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageInfo = imageInfo;
            this.$placeHolderBitmap = objectRef;
            this.this$0 = chatRoomRootUI2;
            this.$isDarkImage = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageInfo, this.$placeHolderBitmap, this.this$0, this.$isDarkImage, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v45, types: [T, android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            Integer numBoxInt2;
            Object objCreateFailure;
            boolean zLJ;
            boolean zLJ2;
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ImageInfo imageInfo = this.$imageInfo;
                if (imageInfo instanceof CloseableBitmap) {
                    objectRef.element = ((CloseableBitmap) imageInfo).getUnderlyingBitmap();
                }
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load fresco succeess bitmap is ");
                Bitmap bitmap = (Bitmap) objectRef.element;
                ?? ResizeBitmap = 0;
                if (bitmap != null) {
                    numBoxInt = Boxing.boxInt(bitmap.getWidth());
                } else {
                    numBoxInt = null;
                }
                sb.append(numBoxInt);
                sb.append(' ');
                Bitmap bitmap2 = (Bitmap) objectRef.element;
                if (bitmap2 != null) {
                    numBoxInt2 = Boxing.boxInt(bitmap2.getHeight());
                } else {
                    numBoxInt2 = null;
                }
                sb.append(numBoxInt2);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                Ref.ObjectRef<Bitmap> objectRef2 = this.$placeHolderBitmap;
                ChatRoomRootUI2 chatRoomRootUI2 = this.this$0;
                Ref.BooleanRef booleanRef = this.$isDarkImage;
                try {
                    Bitmap bitmap3 = (Bitmap) objectRef.element;
                    if (bitmap3 != null) {
                        Lazy lazy = IMChatThemeBgJumpExp.LIZIZ;
                        if (((C1993007kb) lazy.getValue()).LIZIZ() != 1.0d) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            ResizeBitmap = BitmapUtils.resizeBitmap(bitmap3, (int) (bitmap3.getWidth() * ((C1993007kb) lazy.getValue()).LIZIZ()), (int) (bitmap3.getHeight() * ((C1993007kb) lazy.getValue()).LIZIZ()));
                        } else {
                            ResizeBitmap = bitmap3.copy(bitmap3.getConfig(), true);
                        }
                    }
                    objectRef2.element = ResizeBitmap;
                    if (ResizeBitmap == 0) {
                        zLJ2 = booleanRef.element;
                    } else {
                        zLJ2 = chatRoomRootUI2.getMChatWallpaperHelper().LJ(new C557620LnB(), ResizeBitmap);
                    }
                    objCreateFailure = Boxing.boxBoolean(zLJ2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.ChatRoomRootUI2$observeThemeState$2$1$1$3$onFinalImageSet$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                ChatRoomRootUI2 chatRoomRootUI22 = this.this$0;
                Ref.BooleanRef booleanRef2 = this.$isDarkImage;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    if ((thM1869exceptionOrNullimpl instanceof OutOfMemoryError) && objectRef.element != 0) {
                        zLJ = chatRoomRootUI22.getMChatWallpaperHelper().LJ(new C557620LnB(), (Bitmap) objectRef.element);
                    } else {
                        zLJ = booleanRef2.element;
                    }
                    return Boxing.boxBoolean(zLJ);
                }
                return objCreateFailure;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
