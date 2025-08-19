package com.ss.android.ugc.aweme.im.picker.rips;

import X.C1844630xze;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class RipsDynamicChildContainerUI<L extends NestedRipsLogic<S>, S extends State> extends NestedRipsUI<L, S> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public final int layoutResource() {
        return -1;
    }

    public void onChildViewInstalled(View childView, RipsUI<?, ?> ui) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(ui, "ui");
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public final View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new FrameLayout(parent.getContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RipsDynamicChildContainerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    public final void dispatchChildViewCreated(RipsUI<?, ?> ui) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Iterator<T> it = getChildren().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next, ui)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        RipsUI ripsUI = (RipsUI) next;
        if (ripsUI == null || !ripsUI.getViewInstalled()) {
            obj = next;
        }
        RipsUI ripsUI2 = (RipsUI) obj;
        if (ripsUI2 != null) {
            ripsUI2.onViewCreated(ripsUI2.getMyView());
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ViewGroup viewGroup = (ViewGroup) myView;
        Iterator<T> it = getChildren().iterator();
        while (it.hasNext()) {
            viewGroup.addView(((RipsUI) it.next()).getMyView(), -1, -1);
        }
    }

    public final /* synthetic */ <L extends BasicRipsLogic<S>, S extends State> void bind(RipsUI<L, S> ui, boolean z) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        linkToParent(ui);
        InterfaceC1728110uxi ripsContext = getRipsContext();
        Class<?> cls = ui.getClass();
        Intrinsics.reifiedOperationMarker(4, "L");
        Intrinsics.reifiedOperationMarker(4, "S");
        ripsContext.LJFF(new C1844630xze(this, z), ui, cls, BasicRipsLogic.class, State.class);
    }
}
