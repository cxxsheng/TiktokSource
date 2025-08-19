package com.ss.android.ugc.aweme.teen.profile.subscribe.list;

import X.C2200608cz;
import X.C2258008mF;
import X.C2259108mQ;
import X.InterfaceC1512505pI;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.profile.subscribe.list.SubscribeUserListFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class SubscribeUserListFragment extends Fragment implements SceneInterface {
    public C2200608cz d;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 683));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/subscribe/list/SubscribeUserListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SubscribeUserListFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        this.c.clear();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C2200608cz c2200608cz = this.d;
        if (c2200608cz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2200608cz = null;
        }
        c2200608cz.onSubscribeEvent(event);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        Context context = getContext();
        if (context != null) {
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(context, new ACListenerS42S0100000_4(this, 557));
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            builder.title(R.string.__res_0x7f1189db);
            builder.desc(R.string.__res_0x7f1189da);
            builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
            ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).setBuilder(builderCreateDefaultBuilder);
            ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showLoading();
        }
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
        wrapLinearLayoutManager.setOrientation(1);
        ((RecyclerView) _$_findCachedViewById(R.id.rou)).setLayoutManager(wrapLinearLayoutManager);
        C2200608cz c2200608cz = new C2200608cz();
        this.d = c2200608cz;
        c2200608cz.o = new InterfaceC1512505pI() { // from class: X.08m9
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                SubscribeUserListFragment subscribeUserListFragment = this.a;
                C2200608cz c2200608cz2 = subscribeUserListFragment.d;
                if (c2200608cz2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c2200608cz2 = null;
                }
                c2200608cz2.showLoadMoreLoading();
                ((C2259108mQ) subscribeUserListFragment.e.getValue()).LJLIL();
            }
        };
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rou);
        C2200608cz c2200608cz2 = this.d;
        if (c2200608cz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c2200608cz2 = null;
        }
        recyclerView.setAdapter(c2200608cz2);
        ((C2259108mQ) this.e.getValue()).a.observe(this, new AObjectS144S0100000_4(this, 268));
        ((C2259108mQ) this.e.getValue()).LJLIL();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36bc, viewGroup, false);
    }
}
