package com.ss.android.ugc.aweme.social;

import X.C677060QaL;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAlbumWithCreation$action$1$1", f = "ComposerServiceImpl.kt", i = {}, l = {1449, 1450, 1451, 1453}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ComposerServiceImpl$startAlbumWithCreation$action$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $bundle;
    public final /* synthetic */ Object $context;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ Context $realContext;
    public int label;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$startAlbumWithCreation$action$1$1(ComposerServiceImpl composerServiceImpl, Context context, Creation creation, Object obj, Bundle bundle, Continuation<? super ComposerServiceImpl$startAlbumWithCreation$action$1$1> continuation) {
        super(2, continuation);
        this.this$0 = composerServiceImpl;
        this.$realContext = context;
        this.$creation = creation;
        this.$context = obj;
        this.$bundle = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$startAlbumWithCreation$action$1$1(this.this$0, this.$realContext, this.$creation, this.$context, this.$bundle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAlbumWithCreation$action$1$1$1", f = "ComposerServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAlbumWithCreation$action$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bundle $bundle;
        public final /* synthetic */ Object $context;
        public final /* synthetic */ Creation $creation;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Object obj, Bundle bundle, Creation creation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = obj;
            this.$bundle = bundle;
            this.$creation = creation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$bundle, this.$creation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AlbumComposerCompat albumComposerCompat;
            AlbumComposerCompat albumComposerCompat2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.$context;
                int requestCode = -1;
                if (obj2 instanceof Activity) {
                    Activity activity = (Activity) obj2;
                    Bundle bundle = this.$bundle;
                    AlbumComposer album = this.$creation.getAlbum();
                    if ((album instanceof AlbumComposerCompat) && (albumComposerCompat2 = (AlbumComposerCompat) album) != null) {
                        requestCode = albumComposerCompat2.getRequestCode();
                    }
                    C677060QaL.LIZJ(activity, bundle, requestCode);
                } else if (obj2 instanceof Fragment) {
                    Fragment fragment = (Fragment) obj2;
                    Bundle bundle2 = this.$bundle;
                    AlbumComposer album2 = this.$creation.getAlbum();
                    if ((album2 instanceof AlbumComposerCompat) && (albumComposerCompat = (AlbumComposerCompat) album2) != null) {
                        requestCode = albumComposerCompat.getRequestCode();
                    }
                    C677060QaL.LIZLLL(fragment, bundle2, requestCode);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl$startAlbumWithCreation$action$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
