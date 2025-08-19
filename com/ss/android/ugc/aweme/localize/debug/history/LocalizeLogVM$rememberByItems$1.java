package com.ss.android.ugc.aweme.localize.debug.history;

import X.C290400BJr;
import X.C290410BJs;
import X.C374540EfZ;
import X.InterfaceC377530EkO;
import X.InterfaceC377640EkZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.history.LocalizeLogVM$rememberByItems$1", f = "LocalizeLogVM.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeLogVM$rememberByItems$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $action;
    public final /* synthetic */ InterfaceC377640EkZ<Object> $customDao;
    public final /* synthetic */ int $errorCode;
    public final /* synthetic */ List<InterfaceC377530EkO> $item;
    public int label;
    public final /* synthetic */ C374540EfZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LocalizeLogVM$rememberByItems$1(List<? extends InterfaceC377530EkO> list, C374540EfZ c374540EfZ, InterfaceC377640EkZ<Object> interfaceC377640EkZ, String str, int i, Continuation<? super LocalizeLogVM$rememberByItems$1> continuation) {
        super(2, continuation);
        this.$item = list;
        this.this$0 = c374540EfZ;
        this.$customDao = interfaceC377640EkZ;
        this.$action = str;
        this.$errorCode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeLogVM$rememberByItems$1(this.$item, this.this$0, this.$customDao, this.$action, this.$errorCode, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<InterfaceC377530EkO> list = this.$item;
            final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC377530EkO) it.next()).getPrimaryKey());
            }
            MutableSharedFlow<C290400BJr> mutableSharedFlow = this.this$0.LIZ;
            String strTableName = this.$customDao.tableName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.$customDao.LJII());
            sb.append('_');
            sb.append(this.$action);
            String strRelease = StringBuilderCache.release(sb);
            int i2 = this.$errorCode;
            TableDataLoadVM tableDataLoadVM = new TableDataLoadVM(arrayList) { // from class: X.0EfW
                public final List<String> LJI;
                public boolean LJII;

                @Override // com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM
                public final AbstractC377830Eks LIZIZ() {
                    return new C376310EiQ(this.LJI);
                }

                @Override // com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM
                public final void LIZJ() {
                    if (this.LJII) {
                        C374500EfV c374500EfV = this.LIZLLL;
                        if (c374500EfV != null) {
                            LJ(c374500EfV);
                            return;
                        }
                        return;
                    }
                    this.LJII = true;
                    super.LIZJ();
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList, "ids");
                    this.LJI = arrayList;
                    if (!arrayList.isEmpty()) {
                        LIZJ();
                    }
                }
            };
            String strTableName2 = this.$customDao.tableName();
            Intrinsics.checkNotNullParameter(strTableName2, "<set-?>");
            tableDataLoadVM.LIZIZ = strTableName2;
            C290410BJs c290410BJs = new C290410BJs(strTableName, strRelease, i2, arrayList, tableDataLoadVM);
            this.label = 1;
            if (mutableSharedFlow.emit(c290410BJs, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LocalizeLogDatabaseInfoWindowKt.LIZJ();
        return Unit.INSTANCE;
    }
}
