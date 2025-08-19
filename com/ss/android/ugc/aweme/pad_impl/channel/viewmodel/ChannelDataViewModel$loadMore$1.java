package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import X.AnonymousClass1090;
import X.C10BH;
import X.C10BJ;
import X.C19244710Ao;
import X.C19244810Ap;
import X.C19244910Aq;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.ss.android.ugc.aweme.pad_impl.mob.PadMobNetHelperKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadMore$1", f = "ChannelDataViewModel.kt", i = {0, 0, 0}, l = {331}, m = "invokeSuspend", n = {"$this$launch", "sections", "sectionId"}, s = {"L$0", "L$2", "L$3"})
/* loaded from: classes33.dex */
public final class ChannelDataViewModel$loadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, Boolean, Unit> $callback;
    public final /* synthetic */ String $filterMap;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ ChannelDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelDataViewModel$loadMore$1(ChannelDataViewModel channelDataViewModel, String str, Function2<? super Boolean, ? super Boolean, Unit> function2, Continuation<? super ChannelDataViewModel$loadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = channelDataViewModel;
        this.$filterMap = str;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelDataViewModel$loadMore$1 channelDataViewModel$loadMore$1 = new ChannelDataViewModel$loadMore$1(this.this$0, this.$filterMap, this.$callback, continuation);
        channelDataViewModel$loadMore$1.L$0 = obj;
        return channelDataViewModel$loadMore$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadMore$1$2", f = "ChannelDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadMore$1$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<Boolean, Boolean, Unit> $callback;
        public int label;
        public final /* synthetic */ ChannelDataViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function2<? super Boolean, ? super Boolean, Unit> function2, ChannelDataViewModel channelDataViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function2;
            this.this$0 = channelDataViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.this$0, continuation);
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
                this.$callback.invoke(Boxing.boxBoolean(true), Boxing.boxBoolean(this.this$0.k));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadMore$1$3", f = "ChannelDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadMore$1$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<Boolean, Boolean, Unit> $callback;
        public int label;
        public final /* synthetic */ ChannelDataViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function2<? super Boolean, ? super Boolean, Unit> function2, ChannelDataViewModel channelDataViewModel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$callback = function2;
            this.this$0 = channelDataViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$callback, this.this$0, continuation);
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
                this.$callback.invoke(Boxing.boxBoolean(false), Boxing.boxBoolean(this.this$0.k));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        C10BJ c10bj;
        ChannelPageResponse channelPageResponseLIZ;
        ArrayList<C19244910Aq> sectionList;
        ChannelDataViewModel channelDataViewModel;
        Object objLJIIIZ;
        int iLIZ;
        C10BJ c10bj2;
        ChannelPageResponse channelPageResponseLIZ2;
        boolean hasMore;
        C19244910Aq c19244910Aq;
        C19244710Ao orDefault;
        ArrayList<C19244810Ap> arrayListLIZJ;
        C19244910Aq next;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.vie1.ChannelDataViewModel$loadMore$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.$callback, this.this$0, null), 2, null);
            }
            if (i != 0) {
                if (i == 1) {
                    objLJIIIZ = this.L$3;
                    sectionList = (ArrayList) this.L$2;
                    channelDataViewModel = (ChannelDataViewModel) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(objLIZ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLIZ);
                coroutineScope = (CoroutineScope) this.L$0;
                this.this$0.p = true;
                C10BH value = this.this$0.e.getValue();
                if (value != null && (c10bj = value.LIZ) != null && (channelPageResponseLIZ = c10bj.LIZ()) != null && (sectionList = channelPageResponseLIZ.getSectionList()) != null) {
                    channelDataViewModel = this.this$0;
                    String str = this.$filterMap;
                    C19244910Aq c19244910Aq2 = sectionList.get(sectionList.size() - 1);
                    Intrinsics.checkNotNullExpressionValue(c19244910Aq2, "get(...)");
                    objLJIIIZ = c19244910Aq2.LJIIIZ();
                    int iLIZ2 = AnonymousClass1090.LIZ(channelDataViewModel.a);
                    C10BH value2 = channelDataViewModel.e.getValue();
                    if (value2 != null && (c10bj2 = value2.LIZ) != null && (channelPageResponseLIZ2 = c10bj2.LIZ()) != null) {
                        iLIZ = channelPageResponseLIZ2.getOffset();
                    } else {
                        iLIZ = AnonymousClass1090.LIZ(channelDataViewModel.a);
                    }
                    String str2 = channelDataViewModel.a;
                    ChannelDataViewModel$loadMore$1$1$newData$1 channelDataViewModel$loadMore$1$1$newData$1 = new ChannelDataViewModel$loadMore$1$1$newData$1(channelDataViewModel, iLIZ, iLIZ2, str, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = channelDataViewModel;
                    this.L$2 = sectionList;
                    this.L$3 = objLJIIIZ;
                    this.label = 1;
                    objLIZ = PadMobNetHelperKt.LIZ("/aweme/v1/pad/common/tab/", "load_more", str2, channelDataViewModel$loadMore$1$1$newData$1, this);
                    if (objLIZ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.$callback, this.this$0, null), 2, null);
                this.this$0.p = false;
                return Unit.INSTANCE;
            }
            C10BJ c10bj3 = (C10BJ) objLIZ;
            ChannelPageResponse channelPageResponseLIZ3 = c10bj3.LIZ();
            if (channelPageResponseLIZ3 != null) {
                hasMore = channelPageResponseLIZ3.getHasMore();
            } else {
                hasMore = true;
            }
            channelDataViewModel.k = hasMore;
            ChannelPageResponse channelPageResponseLIZ4 = c10bj3.LIZ();
            if (channelPageResponseLIZ4 != null) {
                ArrayList<C19244910Aq> sectionList2 = c10bj3.LIZ().getSectionList();
                if (sectionList2 != null) {
                    Iterator<C19244910Aq> it = sectionList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.LJIIIZ(), objLJIIIZ)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c19244910Aq = next;
                } else {
                    c19244910Aq = null;
                }
                ArrayList<C19244910Aq> arrayList = new ArrayList<>();
                Iterator<C19244910Aq> it2 = sectionList.iterator();
                while (it2.hasNext()) {
                    C19244910Aq next2 = it2.next();
                    ChannelDataViewModel.fl1(channelPageResponseLIZ4.getPageKey(), next2, c10bj3);
                    if (Intrinsics.areEqual(next2.LJIIIZ(), objLJIIIZ)) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<C19244810Ap> arrayListLIZJ2 = next2.LIZJ();
                        if (arrayListLIZJ2 != null) {
                            Boxing.boxBoolean(arrayList2.addAll(arrayListLIZJ2));
                        }
                        if (c19244910Aq != null && (arrayListLIZJ = c19244910Aq.LIZJ()) != null) {
                            Boxing.boxBoolean(arrayList2.addAll(arrayListLIZJ));
                        }
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            C19244810Ap c19244810Ap = (C19244810Ap) it3.next();
                            c19244810Ap.LJIILIIL(Boxing.boxInt(next2.LJFF()));
                            HashMap<String, C19244710Ao> mapLIZIZ = next2.LIZIZ();
                            if (mapLIZIZ != null && (orDefault = mapLIZIZ.getOrDefault(String.valueOf(c19244810Ap.LJII()), null)) != null) {
                                c19244810Ap.LJIIJ(orDefault.LIZIZ());
                                c19244810Ap.LJIIL(orDefault.LIZ());
                                c19244810Ap.LJIIJJI(orDefault.LIZJ());
                            }
                        }
                        arrayList.add(new C19244910Aq(next2.LJIIJJI(), next2.LJIIJ(), next2.LIZLLL(), next2.LJIIIIZZ(), arrayList2, next2.LJIIIZ(), next2.LJ(), next2.LJI(), false, false, next2.LJII(), next2.LJFF(), next2.LIZIZ()));
                    } else {
                        arrayList.add(next2);
                    }
                }
                c10bj3.LIZ().setSectionList(arrayList);
                channelDataViewModel.e.postValue(new C10BH(c10bj3, false, arrayList.size() - 1));
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.$callback, this.this$0, null), 2, null);
            this.this$0.p = false;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.p = false;
            throw th;
        }
    }
}
