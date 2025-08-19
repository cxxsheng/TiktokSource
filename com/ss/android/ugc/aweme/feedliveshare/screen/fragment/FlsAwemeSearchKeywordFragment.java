package com.ss.android.ugc.aweme.feedliveshare.screen.fragment;

import X.C0R1V;
import X.C0WDV;
import X.C19270810Kp;
import X.C19273510Lq;
import X.C414110G5m;
import X.InterfaceC830090Waa;
import Y.AConsumerS125S0100000_38;
import Y.ASListenerS9S0100000_16;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS163S1100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlsAwemeSearchKeywordFragment extends AmeBaseFragment {
    public final AwemeListPanelParams c;
    public final InterfaceC830090Waa d;
    public C19270810Kp e;
    public RecyclerView f;
    public final CompositeDisposable g;
    public boolean h;
    public String j;
    public String k;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsAwemeSearchKeywordFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsAwemeSearchKeywordFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.h = false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.g.dispose();
    }

    public final void uV(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length() == 0) {
            this.g.clear();
            C19270810Kp c19270810Kp = this.e;
            if (c19270810Kp != null) {
                List<C0WDV> list = CollectionsKt__CollectionsKt.emptyList();
                Intrinsics.checkNotNullParameter(list, "list");
                c19270810Kp.f = "";
                c19270810Kp.d = list;
                c19270810Kp.e = input;
                c19270810Kp.notifyDataSetChanged();
                return;
            }
            return;
        }
        this.j = input;
        if (this.h) {
            return;
        }
        this.h = true;
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        this.g.add(C414110G5m.LIZ.getAwemeSearchSugList(input, "aweme_video", "friend_room_search").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS163S1100000_38(this, input, 7), 62), new AConsumerS125S0100000_38((Function1) new ALambdaS163S1100000_38(this, input, 8), 62)));
    }

    public FlsAwemeSearchKeywordFragment(AwemeListPanelParams params, C0R1V searchListener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(searchListener, "searchListener");
        this.c = params;
        this.d = searchListener;
        this.g = new CompositeDisposable();
        this.j = "";
        this.k = "";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp5);
        String curUserId = AccountProxyService.userService().getCurUserId();
        C19273510Lq c19273510Lq = this.c.LJ;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZJ;
        } else {
            str = null;
        }
        if (TextUtils.equals(curUserId, str)) {
            str2 = "anchor";
        } else {
            str2 = "guest";
        }
        this.e = new C19270810Kp(str2, this.c, this.d);
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getContext(), 1);
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setAdapter(this.e);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS9S0100000_16(this, 2));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11ab, viewGroup, false);
    }
}
