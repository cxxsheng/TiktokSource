package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson;

import X.AbstractC845430WzK;
import X.C845180Wyv;
import X.C845360WzD;
import X.C847700X7d;
import X.InterfaceC844280WxT;
import X.InterfaceC845240Wz1;
import X.InterfaceC845510WzS;
import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public abstract class AbsLessonCellViewHolder<State extends InterfaceC844280WxT, ComponentView extends InterfaceC845510WzS, Binder extends InterfaceC845240Wz1<State, ComponentView>> extends AbstractC845430WzK<InterfaceC844280WxT> {
    public static final C845360WzD Companion = new Object() { // from class: X.0WzD
    };
    public Binder binder;
    public final int courseType;
    public final boolean inFullScreen;
    public final boolean inHorizontal;
    public final boolean inLandscape;
    public final Lazy operationViewModel$delegate;
    public final Lazy pageViewModel$delegate;
    public final Lazy sourceType$delegate;

    public abstract void bind(Binder binder);

    public abstract Binder createBinder(View view, State state);

    public abstract State getDefaultState();

    public abstract int layoutId();

    public State newState(State data, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    public void onClick(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public boolean tryReuseBinder(State state, State newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        return true;
    }

    public final Binder getBinder() {
        return this.binder;
    }

    public final int getCourseType() {
        return this.courseType;
    }

    public final boolean getInFullScreen() {
        return this.inFullScreen;
    }

    public final boolean getInHorizontal() {
        return this.inHorizontal;
    }

    public final boolean getInLandscape() {
        return this.inLandscape;
    }

    public final ClassroomLessonOperationViewModel getOperationViewModel() {
        return (ClassroomLessonOperationViewModel) this.operationViewModel$delegate.getValue();
    }

    public final C845180Wyv getPageViewModel() {
        return (C845180Wyv) this.pageViewModel$delegate.getValue();
    }

    public final LessonListSourceType getSourceType() {
        return (LessonListSourceType) this.sourceType$delegate.getValue();
    }

    public final State getState() {
        Binder binder = this.binder;
        if (binder != null) {
            return (State) binder.getState();
        }
        return null;
    }

    public final /* synthetic */ <T> T hostAbility() {
        C847700X7d c847700X7d;
        EzListAdapter<Object, InterfaceC844280WxT> adapter = getAdapter();
        if (!(adapter instanceof C847700X7d) || (c847700X7d = (C847700X7d) adapter) == null) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) c847700X7d.LLLLLLLLLL(Object.class);
    }

    public final void setBinder(Binder binder) {
        this.binder = binder;
    }

    public void refreshState(Binder binder, State state) {
        Intrinsics.checkNotNullParameter(binder, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        binder.LJFF(state);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i, List list) {
        onBind((InterfaceC844280WxT) obj, i, (List<? extends Object>) list);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, layoutId(), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public void onBind(InterfaceC844280WxT item, int i, List<? extends Object> list) {
        Binder binder;
        Intrinsics.checkNotNullParameter(item, "item");
        Binder binder2 = this.binder;
        if (binder2 != null && tryReuseBinder(binder2.getState(), item)) {
            binder = this.binder;
            Intrinsics.checkNotNull(binder);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            binder = (Binder) createBinder(itemView, item);
            this.binder = binder;
        }
        if (list != null && !list.isEmpty()) {
            newState(item, list);
        } else {
            newState$default(this, item, null, 2, null);
        }
        refreshState(binder, item);
        bind(binder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS33S0200000_20(binder, this, 19));
        super.onBind((AbsLessonCellViewHolder<State, ComponentView, Binder>) item, i, list);
    }

    public AbsLessonCellViewHolder(int i, boolean z, boolean z2, boolean z3) {
        this.courseType = i;
        this.inHorizontal = z;
        this.inLandscape = z2;
        this.inFullScreen = z3;
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(83);
        int i2 = 0;
        this.pageViewModel$delegate = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i2);
        this.operationViewModel$delegate = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomLessonOperationViewModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i2);
        this.sourceType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20((AbsLessonCellViewHolder) this, 148));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC844280WxT newState$default(AbsLessonCellViewHolder absLessonCellViewHolder, InterfaceC844280WxT interfaceC844280WxT, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                list = null;
            }
            absLessonCellViewHolder.newState(interfaceC844280WxT, list);
            return interfaceC844280WxT;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newState");
    }
}
