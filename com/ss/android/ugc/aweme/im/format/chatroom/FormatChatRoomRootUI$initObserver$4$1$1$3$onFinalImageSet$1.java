package com.ss.android.ugc.aweme.im.format.chatroom;

import X.C553500LgX;
import X.C557490Lmy;
import X.C557600Ln9;
import X.C557620LnB;
import Y.ACallableS51S0101000_13;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceOtherSettings;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1", f = "FormatChatRoomRootUI.kt", i = {}, l = {519}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Animatable $animatable;
    public final /* synthetic */ ChatWallpaperHelper $chatWallpaperHelper;
    public final /* synthetic */ String $id;
    public final /* synthetic */ ImageInfo $imageInfo;
    public final /* synthetic */ Ref.BooleanRef $isDarkImage;
    public final /* synthetic */ C553500LgX $it;
    public final /* synthetic */ Ref.ObjectRef<Bitmap> $placeHolderBitmap;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C557490Lmy this$0;
    public final /* synthetic */ FormatChatRoomRootUI this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1(Ref.BooleanRef booleanRef, C557490Lmy c557490Lmy, String str, ImageInfo imageInfo, Animatable animatable, FormatChatRoomRootUI formatChatRoomRootUI, Ref.ObjectRef<Bitmap> objectRef, C553500LgX c553500LgX, ChatWallpaperHelper chatWallpaperHelper, Continuation<? super FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1> continuation) {
        super(2, continuation);
        this.$isDarkImage = booleanRef;
        this.this$0 = c557490Lmy;
        this.$id = str;
        this.$imageInfo = imageInfo;
        this.$animatable = animatable;
        this.this$1 = formatChatRoomRootUI;
        this.$placeHolderBitmap = objectRef;
        this.$it = c553500LgX;
        this.$chatWallpaperHelper = chatWallpaperHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1 formatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1 = new FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1(this.$isDarkImage, this.this$0, this.$id, this.$imageInfo, this.$animatable, this.this$1, this.$placeHolderBitmap, this.$it, this.$chatWallpaperHelper, continuation);
        formatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1.L$0 = obj;
        return formatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1$1", f = "FormatChatRoomRootUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public final /* synthetic */ ChatWallpaperHelper $chatWallpaperHelper;
        public final /* synthetic */ ImageInfo $imageInfo;
        public final /* synthetic */ Ref.BooleanRef $isDarkImage;
        public final /* synthetic */ C553500LgX $it;
        public final /* synthetic */ Ref.ObjectRef<Bitmap> $placeHolderBitmap;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageInfo imageInfo, Ref.ObjectRef<Bitmap> objectRef, C553500LgX c553500LgX, ChatWallpaperHelper chatWallpaperHelper, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageInfo = imageInfo;
            this.$placeHolderBitmap = objectRef;
            this.$it = c553500LgX;
            this.$chatWallpaperHelper = chatWallpaperHelper;
            this.$isDarkImage = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageInfo, this.$placeHolderBitmap, this.$it, this.$chatWallpaperHelper, this.$isDarkImage, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v34, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objCreateFailure;
            boolean zLJ;
            T t2;
            T tCopy;
            boolean zLJ2;
            Bitmap.Config config;
            Integer numBoxInt;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ImageInfo imageInfo = this.$imageInfo;
                if (imageInfo instanceof CloseableBitmap) {
                    objectRef.element = ((CloseableBitmap) imageInfo).getUnderlyingBitmap();
                }
                Ref.ObjectRef<Bitmap> objectRef2 = this.$placeHolderBitmap;
                C553500LgX c553500LgX = this.$it;
                ChatWallpaperHelper chatWallpaperHelper = this.$chatWallpaperHelper;
                Ref.BooleanRef booleanRef = this.$isDarkImage;
                try {
                    T t3 = objectRef.element;
                    Bitmap bitmap = (Bitmap) t3;
                    if (bitmap != null) {
                        tCopy = bitmap.copy(((Bitmap) t3).getConfig(), true);
                    } else {
                        tCopy = 0;
                    }
                    objectRef2.element = tCopy;
                    if (objectRef.element != 0) {
                        IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("post bitmap ");
                        sb.append(c553500LgX);
                        sb.append(' ');
                        Bitmap bitmap2 = (Bitmap) objectRef.element;
                        if (bitmap2 != null) {
                            config = bitmap2.getConfig();
                        } else {
                            config = null;
                        }
                        sb.append(config);
                        sb.append(' ');
                        Bitmap bitmap3 = (Bitmap) objectRef.element;
                        if (bitmap3 != null) {
                            numBoxInt = Boxing.boxInt(bitmap3.getWidth());
                        } else {
                            numBoxInt = null;
                        }
                        sb.append(numBoxInt);
                        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                        zLJ2 = chatWallpaperHelper.LJ(new C557620LnB(), (Bitmap) objectRef.element);
                    } else {
                        zLJ2 = booleanRef.element;
                    }
                    objCreateFailure = Boxing.boxBoolean(zLJ2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ch.FormatChatRoomRootUI$initObserver$4$1$1$3$onFinalImageSet$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                ChatWallpaperHelper chatWallpaperHelper2 = this.$chatWallpaperHelper;
                Ref.BooleanRef booleanRef2 = this.$isDarkImage;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    if ((thM1869exceptionOrNullimpl instanceof OutOfMemoryError) && (t2 = objectRef.element) != 0) {
                        zLJ = chatWallpaperHelper2.LJ(new C557620LnB(), (Bitmap) t2);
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        CoroutineContext coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO;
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
            if (((Boolean) IMChatThemeEntranceOtherSettings.LIZ.getValue()).booleanValue()) {
                coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            } else {
                coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = EmptyCoroutineContext.INSTANCE;
            }
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, null, new AnonymousClass1(this.$imageInfo, this.$placeHolderBitmap, this.$it, this.$chatWallpaperHelper, this.$isDarkImage, null), 2, null);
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
}
