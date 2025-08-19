package com.ss.android.ugc.aweme.im.search.ui;

import X.C0FEA;
import X.C1435805cv;
import X.C1717550ugg;
import X.C1740710vI2;
import X.C1857220yJx;
import X.C509650Js0;
import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImRecentSearchDeleteNotInGroup;
import com.ss.android.ugc.aweme.im.search.ui.SearchHistoryListVH;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class SearchHistoryListVH extends RecyclerView.ViewHolder implements ByteXGenericLifecycleObserver {
    public static final int g = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final ImSearchViewModel d;
    public final ImSearchHistoryViewModel e;
    public final C1857220yJx f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onActivityResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onActivityPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onActivityPause() {
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onActivityResume() {
        EventBusWrapper.register(this);
    }

    public final Group h2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Group) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind() {
        /*
            r3 = this;
            androidx.constraintlayout.widget.Group r2 = r3.h2()
            com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel r0 = r3.d
            java.lang.String r0 = r0.e
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L20
            X.0yJx r0 = r3.f
            int r1 = r0.getItemCount()
            r0 = 0
            if (r1 <= 0) goto L20
        L17:
            r2.setVisibility(r0)
            X.0yJx r0 = r3.f
            r0.notifyDataSetChanged()
            return
        L20:
            r0 = 8
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.ui.SearchHistoryListVH.bind():void");
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onUiRefreshEvent(C1717550ugg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.removeStickyEvent(event);
        bind();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHistoryListVH(View itemView) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 795));
        this.a = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 797));
        this.b = lazy2;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 796));
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ImSearchViewModel imSearchViewModel = (ImSearchViewModel) ViewModelProviders.of((FragmentActivity) context).get(ImSearchViewModel.class);
        this.d = imSearchViewModel;
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ImSearchHistoryViewModel imSearchHistoryViewModel = (ImSearchHistoryViewModel) ViewModelProviders.of((FragmentActivity) context2).get(ImSearchHistoryViewModel.class);
        this.e = imSearchHistoryViewModel;
        Object value = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        RecyclerView recyclerView = (RecyclerView) value;
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
        C1857220yJx c1857220yJx = new C1857220yJx(imSearchHistoryViewModel, this);
        this.f = c1857220yJx;
        recyclerView.setAdapter(c1857220yJx);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0yJs
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = SearchHistoryListVH.g;
                } else {
                    if (parent.getChildAdapterPosition(view) != this.a.f.getItemCount() - 1) {
                        return;
                    }
                    outRect.right = SearchHistoryListVH.g;
                }
            }
        });
        MutableLiveData<Boolean> mutableLiveData = imSearchViewModel.c;
        Object context3 = itemView.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveData.observe((LifecycleOwner) context3, new C509650Js0(new ALambdaS920S0100000_36(this, 439)));
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value2, new ACListenerS73S0100000_36(this, 62));
        if (ImRecentSearchDeleteNotInGroup.LIZ()) {
            Object context4 = itemView.getContext();
            if ((context4 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context4) != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
                lifecycle2.addObserver(this);
            }
        } else {
            Context context5 = itemView.getContext();
            if ((context5 instanceof ImSearchActivity) && (componentActivity = (ComponentActivity) context5) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
        Object value3 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        Object value4 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        sb.append((Object) ((DmtTextView) value4).getText());
        sb.append(", ");
        sb.append(C0FEA.LIZ(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ((View) value3, StringBuilderCache.release(sb));
    }
}
