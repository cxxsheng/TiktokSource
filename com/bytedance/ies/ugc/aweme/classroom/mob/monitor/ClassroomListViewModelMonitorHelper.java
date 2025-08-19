package com.bytedance.ies.ugc.aweme.classroom.mob.monitor;

import X.C0X35;
import X.C373940Eeb;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class ClassroomListViewModelMonitorHelper<Event extends C0X35> {
    public final EzListViewModel<?, ?> LIZ;
    public final Function0<Event> LIZIZ;
    public final Function1<Event, Unit> LIZJ;
    public final ConcurrentHashMap<EzPagingLoadType, Event> LIZLLL;

    public final void LIZIZ() {
        C373940Eeb.LIZ(ViewModelKt.getViewModelScope(this.LIZ), EmptyCoroutineContext.INSTANCE, null, new ClassroomListViewModelMonitorHelper$monitor$1(this, null), 6);
    }

    public final Event LIZ(EzPagingLoadType ezPagingLoadType, boolean z) throws JSONException {
        Event eventInvoke;
        if (z) {
            Event event = this.LIZLLL.get(ezPagingLoadType);
            if (event != null && event.LIZIZ && !event.LIZJ) {
                event.LIZ("cancel request");
                this.LIZLLL.remove(ezPagingLoadType);
            }
            eventInvoke = this.LIZIZ.invoke();
            this.LIZLLL.put(ezPagingLoadType, eventInvoke);
        } else {
            eventInvoke = this.LIZLLL.get(ezPagingLoadType);
            if (eventInvoke == null || !(!eventInvoke.LIZJ)) {
                eventInvoke = this.LIZIZ.invoke();
                this.LIZLLL.put(ezPagingLoadType, eventInvoke);
            }
        }
        Function1<Event, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(eventInvoke);
        }
        return eventInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClassroomListViewModelMonitorHelper(EzListViewModel<?, ?> viewModel, Function0<? extends Event> factory, Function1<? super Event, Unit> function1) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = viewModel;
        this.LIZIZ = factory;
        this.LIZJ = function1;
        this.LIZLLL = new ConcurrentHashMap<>();
    }
}
