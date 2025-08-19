package com.bytedance.ies.ugc.aweme.classroom.ui.adapter;

import X.C847700X7d;
import X.C847730X7g;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes14.dex */
public final class ClassroomListAdapter<Key, Value> extends C847700X7d<Key, Value> {
    public final int n;
    public final Set<Integer> o;
    public RecyclerView p;
    public Job q;
    public final CoroutineScope r;
    public Method s;

    public final Method LLLLLLLZIL() {
        Object objCreateFailure;
        if (this.s == null) {
            try {
                objCreateFailure = Reflect.on((Class<?>) RecyclerView.class).exactMethod("assertNotInLayoutOrScroll", new Class[]{String.class}, new Object[0]);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.ui.ada.cla6", "trref1ass3not1inlayorscr1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            this.s = (Method) objCreateFailure;
        }
        return this.s;
    }

    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.p = recyclerView;
    }

    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        CoroutineScopeKt.cancel$default(this.r, null, 1, null);
    }

    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter
    public final void LLLLLLL(EzListViewModel<Key, Value> newViewModel) {
        Intrinsics.checkNotNullParameter(newViewModel, "newViewModel");
        super.LLLLLLL(newViewModel);
        Job job = this.q;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.q = BuildersKt__Builders_commonKt.launch$default(this.r, null, null, new ClassroomListAdapter$setViewModelInternal$1(this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomListAdapter(EzListConfig<Value> config, LifecycleOwner lifecycleOwner) {
        int i;
        super(config, lifecycleOwner);
        Intrinsics.checkNotNullParameter(config, "config");
        C847730X7g c847730X7g = config.LIZ;
        if (c847730X7g != null) {
            i = c847730X7g.LIZ;
        } else {
            i = 0;
        }
        this.n = i;
        this.o = new LinkedHashSet();
        this.r = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0160  */
    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter, com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder<java.lang.Object> r11, int r12, java.util.List<java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.ui.adapter.ClassroomListAdapter.onBindViewHolder(com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder, int, java.util.List):void");
    }
}
