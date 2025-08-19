package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate;

import X.C0FF8;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUI$loadBitmap$2", f = "ReadStateUI.kt", i = {0}, l = {335}, m = "invokeSuspend", n = {"realUsers"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ReadStateUI$loadBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Long> $sortedUser;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ReadStateUI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadStateUI$loadBitmap$2(ReadStateUI readStateUI, List<Long> list, Continuation<? super ReadStateUI$loadBitmap$2> continuation) {
        super(2, continuation);
        this.this$0 = readStateUI;
        this.$sortedUser = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReadStateUI$loadBitmap$2 readStateUI$loadBitmap$2 = new ReadStateUI$loadBitmap$2(this.this$0, this.$sortedUser, continuation);
        readStateUI$loadBitmap$2.L$0 = obj;
        return readStateUI$loadBitmap$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUI$loadBitmap$2$1", f = "ReadStateUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateUI$loadBitmap$2$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ArrayList<IMUser> $realUsers;
        public final /* synthetic */ List<Long> $sortedUser;
        public int label;
        public final /* synthetic */ ReadStateUI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Long> list, ReadStateUI readStateUI, ArrayList<IMUser> arrayList, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sortedUser = list;
            this.this$0 = readStateUI;
            this.$realUsers = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$sortedUser, this.this$0, this.$realUsers, continuation);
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
                List listTake = CollectionsKt___CollectionsKt.take(this.$sortedUser, this.this$0.q);
                ArrayList<IMUser> arrayList = this.$realUsers;
                Iterator it = listTake.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(jLongValue);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ReadStateController-getIMUser-uid-secuid";
                    IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                    if (iMUserLJJ != null) {
                        arrayList.add(iMUserLJJ);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                arrayList = (ArrayList) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            arrayList = new ArrayList();
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, ImThreadManager.LJ(), null, new AnonymousClass1(this.$sortedUser, this.this$0, arrayList, null), 2, null);
            this.L$0 = arrayList;
            this.label = 1;
            if (jobLaunch$default.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int size = arrayList.size();
        final Bitmap[] bitmapArr = new Bitmap[size];
        ReadStateUI readStateUI = this.this$0;
        final int iLJ = ZoomUtils.LJ(readStateUI.i, readStateUI.r) * 2;
        final AtomicInteger atomicInteger = new AtomicInteger(size);
        for (final int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
            UrlModel avatarThumb = ((IMUser) obj2).getAvatarThumb();
            final ReadStateUI readStateUI2 = this.this$0;
            ConsumerC consumerC = new ConsumerC() { // from class: X.0LkW
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj3) {
                    int width;
                    Bitmap bitmap = (Bitmap) obj3;
                    if (bitmap != null) {
                        bitmapArr[i2] = bitmap;
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        ImageView imageView = readStateUI2.n;
                        if (imageView != null) {
                            C1707880uR5.LJFF(imageView);
                        }
                        Bitmap[] bitmapArr2 = bitmapArr;
                        if (bitmap != null) {
                            width = bitmap.getWidth();
                        } else {
                            width = 0;
                        }
                        Bitmap bitmapLIZ = C555960LkV.LIZ(bitmapArr2, Math.max(width, iLJ));
                        ImageView imageView2 = readStateUI2.n;
                        if (imageView2 != null) {
                            imageView2.setImageBitmap(bitmapLIZ);
                        }
                    }
                }
            };
            imFrescoUtils.getClass();
            ImFrescoUtils.LJ(iLJ, iLJ, consumerC, avatarThumb, "ReadStateController0");
        }
        return Unit.INSTANCE;
    }
}
