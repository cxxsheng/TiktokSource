package com.ss.android.ugc.aweme.album.als.search;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent$checkCanShowSearchPage$1", f = "AlbumSearchEntranceComponent.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AlbumSearchEntranceComponent$checkCanShowSearchPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ String $query;
    public final /* synthetic */ String $tag;
    public int label;
    public final /* synthetic */ AlbumSearchEntranceComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchEntranceComponent$checkCanShowSearchPage$1(AlbumSearchEntranceComponent albumSearchEntranceComponent, FragmentActivity fragmentActivity, String str, String str2, Continuation<? super AlbumSearchEntranceComponent$checkCanShowSearchPage$1> continuation) {
        super(2, continuation);
        this.this$0 = albumSearchEntranceComponent;
        this.$activity = fragmentActivity;
        this.$tag = str;
        this.$query = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumSearchEntranceComponent$checkCanShowSearchPage$1(this.this$0, this.$activity, this.$tag, this.$query, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<Boolean> mutableSharedFlow = AlbumAuthorityDataCenter.LIZ;
            MutableSharedFlow<Boolean> mutableSharedFlow2 = AlbumAuthorityDataCenter.LIZ;
            final AlbumSearchEntranceComponent albumSearchEntranceComponent = this.this$0;
            final FragmentActivity fragmentActivity = this.$activity;
            final String str = this.$tag;
            final String str2 = this.$query;
            FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0980
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    DialogFragment dialogFragment;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    C1868270ybm.LIZJ.LIZIZ("AlbumAuthorityFragment", "status: it");
                    if (zBooleanValue) {
                        Job job = albumSearchEntranceComponent.d.element;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("AlbumAuthorityFragment");
                        if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                            dialogFragment.dismiss();
                        }
                        AlbumSearchEntranceComponent albumSearchEntranceComponent2 = albumSearchEntranceComponent;
                        ((InterfaceC526250Kdg) albumSearchEntranceComponent2.b.getValue(albumSearchEntranceComponent2, AlbumSearchEntranceComponent.l[0])).fQ0(str, str2);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow2.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
