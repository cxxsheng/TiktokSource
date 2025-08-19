package com.bytedance.android.xr.utils;

import O.O;
import X.C1816190xFm;
import X.C1822360xPj;
import X.C556000LkZ;
import X.C567970M9g;
import android.graphics.Bitmap;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.avatar.DuxAvatarQueueShape;
import com.bytedance.dux.avatar.DuxAvatarQueueViewV2WithClip;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.android.xr.utils.XrViewUtils$loadUserListAvatar$1", f = "XrViewUtils.kt", i = {}, l = {100, 101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class XrViewUtils$loadUserListAvatar$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C1816190xFm> $userDataList;
    public final /* synthetic */ DuxAvatarQueueViewV2WithClip $view;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrViewUtils$loadUserListAvatar$1(List<C1816190xFm> list, DuxAvatarQueueViewV2WithClip duxAvatarQueueViewV2WithClip, Continuation<? super XrViewUtils$loadUserListAvatar$1> continuation) {
        super(2, continuation);
        this.$userDataList = list;
        this.$view = duxAvatarQueueViewV2WithClip;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrViewUtils$loadUserListAvatar$1 xrViewUtils$loadUserListAvatar$1 = new XrViewUtils$loadUserListAvatar$1(this.$userDataList, this.$view, continuation);
        xrViewUtils$loadUserListAvatar$1.L$0 = obj;
        return xrViewUtils$loadUserListAvatar$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<C1816190xFm> list = this.$userDataList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new XrViewUtils$loadUserListAvatar$1$bitmapList$1$1((C1816190xFm) it.next(), null), 3, null));
            }
            this.label = 1;
            obj = AwaitKt.awaitAll(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, (List) obj, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.android.xr.utils.XrViewUtils$loadUserListAvatar$1$1", f = "XrViewUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.utils.XrViewUtils$loadUserListAvatar$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Bitmap> $bitmapList;
        public final /* synthetic */ DuxAvatarQueueViewV2WithClip $view;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DuxAvatarQueueViewV2WithClip duxAvatarQueueViewV2WithClip, List<Bitmap> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$view = duxAvatarQueueViewV2WithClip;
            this.$bitmapList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$view, this.$bitmapList, continuation);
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
                DuxAvatarQueueViewV2WithClip duxAvatarQueueViewV2WithClip = this.$view;
                DuxAvatar.AvatarSize avatarSize = DuxAvatar.AvatarSize.DP_36;
                ArrayList arrayListLIZ = C567970M9g.LIZ(CollectionsKt___CollectionsKt.filterNotNull(this.$bitmapList));
                if (arrayListLIZ == null) {
                    arrayListLIZ = new ArrayList();
                }
                C556000LkZ c556000LkZ = new C556000LkZ(avatarSize, arrayListLIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 2);
                duxAvatarQueueViewV2WithClip.b = c556000LkZ;
                if (!c556000LkZ.LIZJ.isEmpty()) {
                    try {
                        if (!((ArrayList) duxAvatarQueueViewV2WithClip.c).isEmpty()) {
                            Iterator it = ((ArrayList) duxAvatarQueueViewV2WithClip.c).iterator();
                            while (it.hasNext()) {
                                Bitmap bitmap = (Bitmap) it.next();
                                if (!bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                            }
                            ((ArrayList) duxAvatarQueueViewV2WithClip.c).clear();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.du.ava.dux23", "rec14avqubit", "java/lang/Exception", ProfileManager.VERSION);
                        ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
                    }
                    C556000LkZ c556000LkZ2 = duxAvatarQueueViewV2WithClip.b;
                    if (c556000LkZ2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inParam");
                        c556000LkZ2 = null;
                    }
                    int size = c556000LkZ2.LIZJ.size();
                    for (int i = 0; i < size; i++) {
                        if (i == 0) {
                            List<Bitmap> list = duxAvatarQueueViewV2WithClip.c;
                            C556000LkZ c556000LkZ3 = duxAvatarQueueViewV2WithClip.b;
                            if (c556000LkZ3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inParam");
                                c556000LkZ3 = null;
                            }
                            Bitmap bitmap2 = c556000LkZ3.LIZJ.get(i);
                            Intrinsics.checkNotNullExpressionValue(bitmap2, "get(...)");
                            Bitmap bitmap3 = bitmap2;
                            C556000LkZ c556000LkZ4 = duxAvatarQueueViewV2WithClip.b;
                            if (c556000LkZ4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inParam");
                                c556000LkZ4 = null;
                            }
                            ((ArrayList) list).add(i, DuxAvatarQueueViewV2WithClip.LIZIZ(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c556000LkZ4.LIZ.getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), bitmap3, 0, DuxAvatarQueueShape.Queue));
                        } else {
                            List<Bitmap> list2 = duxAvatarQueueViewV2WithClip.c;
                            C556000LkZ c556000LkZ5 = duxAvatarQueueViewV2WithClip.b;
                            if (c556000LkZ5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inParam");
                                c556000LkZ5 = null;
                            }
                            Bitmap bitmap4 = c556000LkZ5.LIZJ.get(i);
                            Intrinsics.checkNotNullExpressionValue(bitmap4, "get(...)");
                            Bitmap bitmap5 = bitmap4;
                            C556000LkZ c556000LkZ6 = duxAvatarQueueViewV2WithClip.b;
                            if (c556000LkZ6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inParam");
                                c556000LkZ6 = null;
                            }
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c556000LkZ6.LIZ.getDpValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            C556000LkZ c556000LkZ7 = duxAvatarQueueViewV2WithClip.b;
                            if (c556000LkZ7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inParam");
                                c556000LkZ7 = null;
                            }
                            DuxAvatarQueueShape duxAvatarQueueShape = c556000LkZ7.LIZIZ;
                            C556000LkZ c556000LkZ8 = duxAvatarQueueViewV2WithClip.b;
                            if (c556000LkZ8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("inParam");
                                c556000LkZ8 = null;
                            }
                            ((ArrayList) list2).add(i, DuxAvatarQueueViewV2WithClip.LIZIZ(1, iRoundToInt, bitmap5, c556000LkZ8.LIZLLL, duxAvatarQueueShape));
                        }
                    }
                    duxAvatarQueueViewV2WithClip.invalidate();
                }
                C1822360xPj.LJI(this.$view);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
