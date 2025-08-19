package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component;

import X.C0BM3;
import X.C1748690vUu;
import X.C1835930xlc;
import X.C1836180xm1;
import X.C1860190yOk;
import X.C1860330yOy;
import X.C398500Fd7;
import X.InterfaceC1835920xlb;
import Y.AObjectS173S0100000_36;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.components.common.ViewComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel;
import com.ss.android.ugc.aweme.im.sdk.group.interestgroup.view.LoadingPopWindow;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class FilteredChatListComponent extends ViewComponent<RecyclerView> {
    public final PrivateSessionsManageLiveDatas i;
    public final boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10716m;
    public final Lazy n;
    public MutableLiveData<Map<String, List<Object>>> o;
    public boolean p;
    public boolean q;
    public boolean r;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.ViewComponent, com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent, X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onPause() {
        super.onPause();
        C1860190yOk.LIZ();
    }

    public final C1836180xm1 LJIJJ() {
        return (C1836180xm1) this.l.getValue();
    }

    @Override // X.InterfaceC2386981IPl
    public final int getVisibility() {
        RecyclerView recyclerViewLJIJI = LJIJI();
        if (recyclerViewLJIJI != null) {
            return recyclerViewLJIJI.getVisibility();
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onResume() {
        C1836180xm1 c1836180xm1LJIJJ;
        super.onResume();
        if (!this.q && (c1836180xm1LJIJJ = LJIJJ()) != null) {
            c1836180xm1LJIJJ.notifyDataSetChanged();
        }
        this.q = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        Object value = this.k.getValue();
        value.getClass();
        C1860330yOy.LIZ().getClass();
        ((CopyOnWriteArraySet) StrangerBoxModelImpl.c.getValue()).remove(value);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        this.q = true;
        this.r = true;
        RecyclerView recyclerViewLJIJI = LJIJI();
        if (recyclerViewLJIJI != null) {
            recyclerViewLJIJI.addItemDecoration(new C0BM3(0, DuxUnitExtensionKt.LIZJ(getActivity(), 16)));
            recyclerViewLJIJI.setLayoutManager(new LinearLayoutManager(getActivity()));
            LJIJJ().LLLLZLLIL(recyclerViewLJIJI);
            LJIJJ().LLLLL();
            LJIJJ().LLLLLLLLLL();
            recyclerViewLJIJI.setItemViewCacheSize(-1);
            recyclerViewLJIJI.setAdapter(LJIJJ());
        }
        Lazy<WeakHashMap<Activity, LoadingPopWindow>> lazy = LoadingPopWindow.c;
        C398500Fd7.LIZIZ(getActivity());
        if (this.j) {
            this.p = true;
        } else {
            ((FilteredSessionDataModel) this.k.getValue()).al1(new ALambdaS920S0100000_36(this, 251));
        }
        this.i.LIZ().observe(this, new AObjectS173S0100000_36(this, 39));
        if (this.j) {
            this.i.LIZ().setValue(new C1835930xlc("key_important", "重要"));
        }
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(ChatRoomEvent event) {
        C1836180xm1 c1836180xm1LJIJJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getEvent(), "event_closed") && !this.q && (c1836180xm1LJIJJ = LJIJJ()) != null) {
            c1836180xm1LJIJJ.notifyDataSetChanged();
        }
    }

    public final void LJIJJLI(List<? extends Object> list) {
        String strLIZIZ;
        Lazy<WeakHashMap<Activity, LoadingPopWindow>> lazy = LoadingPopWindow.c;
        C398500Fd7.LIZ(getActivity());
        if (list.isEmpty()) {
            RecyclerView recyclerViewLJIJI = LJIJI();
            if (recyclerViewLJIJI != null) {
                recyclerViewLJIJI.setVisibility(8);
            }
            View view = (View) this.f10716m.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            InterfaceC1835920xlb value = this.i.LIZ().getValue();
            String strLIZIZ2 = null;
            if (value != null) {
                strLIZIZ = value.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (C1748690vUu.LIZ(strLIZIZ)) {
                View view2 = (View) this.n.getValue();
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                TextView textView = (TextView) this.n.getValue();
                if (textView != null) {
                    String string = getActivity().getString(R.string.__res_0x7f113fd4);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Object[] objArr = new Object[1];
                    InterfaceC1835920xlb value2 = this.i.LIZ().getValue();
                    if (value2 != null) {
                        strLIZIZ2 = value2.LIZIZ();
                    }
                    objArr[0] = strLIZIZ2;
                    String str = String.format(string, Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
            } else {
                View view3 = (View) this.n.getValue();
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
        } else {
            View view4 = (View) this.f10716m.getValue();
            if (view4 != null) {
                view4.setVisibility(8);
            }
            RecyclerView recyclerViewLJIJI2 = LJIJI();
            if (recyclerViewLJIJI2 != null) {
                recyclerViewLJIJI2.setVisibility(0);
            }
        }
        LJIJJ().setData(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilteredChatListComponent(RecyclerView chatsRecyclerView, PrivateSessionsManageLiveDatas sessionLiveDatas, boolean z, String enterFrom, String pageEntrance) {
        super(chatsRecyclerView);
        Intrinsics.checkNotNullParameter(chatsRecyclerView, "chatsRecyclerView");
        Intrinsics.checkNotNullParameter(sessionLiveDatas, "sessionLiveDatas");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pageEntrance, "pageEntrance");
        this.i = sessionLiveDatas;
        this.j = z;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 502));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 503));
        this.f10716m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 501));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, LivePhotoEditExperiments.DEFAULT));
        this.q = true;
        this.r = true;
    }
}
