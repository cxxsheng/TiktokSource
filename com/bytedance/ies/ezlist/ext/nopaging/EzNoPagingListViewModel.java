package com.bytedance.ies.ezlist.ext.nopaging;

import X.C374370EfI;
import X.C847670X7a;
import com.bytedance.ies.ezlist.ext.nopaging.EzNoPagingListViewModel;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class EzNoPagingListViewModel<Value> extends EzListViewModel<Unit, Value> {
    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig providePagingConfig() {
        return new EzPagingConfig(-1, -1, new EzPagingSource<Unit, Value>() { // from class: X.0XHR
            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object getKey() {
                return EzPagingSource.DefaultImpls.getKey(this);
            }

            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object loadLatest(C0XH1<Unit> c0xh1, Continuation<? super EzPagingResult<Unit, Value>> continuation) {
                return EzPagingResult.Companion.error(new EzNoPagingListViewModel.NoPagingInvokeMethodException("loadLatest"));
            }

            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object loadMore(C0XH1<Unit> c0xh1, Continuation<? super EzPagingResult<Unit, Value>> continuation) {
                return EzPagingResult.Companion.error(new EzNoPagingListViewModel.NoPagingInvokeMethodException("loadMore"));
            }

            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object refresh(C0XH1<Unit> c0xh1, Continuation<? super EzPagingResult<Unit, Value>> continuation) {
                return EzPagingResult.Companion.error(new EzNoPagingListViewModel.NoPagingInvokeMethodException("refresh"));
            }
        });
    }

    public EzNoPagingListViewModel() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
    }

    public static final class NoPagingInvokeMethodException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public NoPagingInvokeMethodException(String methodName) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no-paging ezlist shouldn't invoke ");
            sb.append(methodName);
            sb.append("() ");
            super(StringBuilderCache.release(sb));
        }
    }
}
