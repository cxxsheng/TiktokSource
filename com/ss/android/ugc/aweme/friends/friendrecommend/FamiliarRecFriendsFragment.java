package com.ss.android.ugc.aweme.friends.friendrecommend;

import X.C19330210d7;
import X.C19330710dC;
import X.C19343610fH;
import X.C19363210iR;
import X.C2015907oI;
import X.InterfaceC19329010cv;
import X.InterfaceC19333710dg;
import X.InterfaceC933860aIf;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.contact.ui.BigContactGuideView;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class FamiliarRecFriendsFragment extends AmeBaseFragment implements InterfaceC933860aIf {
    public Map<Integer, View> c = new LinkedHashMap();
    public final String d = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
    public View e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10258m;
    public boolean n;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/friends/friendrecommend/FamiliarRecFriendsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FamiliarRecFriendsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void jC() {
        this.n = false;
        ((InterfaceC19329010cv) this.f.getValue()).LJIIIIZZ((C19330210d7) this.l.getValue(), false, false);
    }

    public FamiliarRecFriendsFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 346));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 345));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 347));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 344));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 350));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 351));
        this.f10258m = true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b67171", (String) null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRecommendPush(C2015907oI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "recommend_push")) {
            jC();
        }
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

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        if (r5 != false) goto L19;
     */
    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r5) {
        /*
            r4 = this;
            super.setUserVisibleHint(r5)
            boolean r0 = r4.isViewValid()
            r3 = 0
            if (r0 == 0) goto L4c
            if (r5 == 0) goto L4f
            android.os.Bundle r1 = r4.getArguments()
            if (r1 == 0) goto L4a
            java.lang.String r0 = "need_refresh"
            boolean r2 = r1.getBoolean(r0)
        L18:
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            if (r0 == 0) goto L48
            android.content.Intent r1 = r0.getIntent()
            if (r1 == 0) goto L48
            java.lang.String r0 = "top_user_ids"
            java.lang.String r1 = r1.getStringExtra(r0)
        L2a:
            if (r2 != 0) goto L36
            boolean r0 = r4.f10258m
            if (r0 != 0) goto L36
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L39
        L36:
            r4.jC()
        L39:
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageShowParams r1 = new com.bytedance.android.btm.api.model.PageShowParams
            r1.<init>()
            r0 = 1
            r1.setReuse(r0)
            r2.onPageShow(r4, r3, r1)
            return
        L48:
            r1 = r3
            goto L2a
        L4a:
            r2 = 0
            goto L18
        L4c:
            if (r5 == 0) goto L4f
            goto L39
        L4f:
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            r0.onPageHide(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.friendrecommend.FamiliarRecFriendsFragment.setUserVisibleHint(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                i = arguments.getInt("top_space");
            } else {
                i = 0;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                i2 = arguments2.getInt("bottom_space");
            } else {
                i2 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, i, 0, i2);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2257));
        InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BigContactGuideView bigContactGuideViewLJFF = interfaceC19333710dgLIZ.LJFF(contextRequireContext, new C19330710dC("friend_recommend_tab"));
        Intrinsics.checkNotNull(bigContactGuideViewLJFF, "null cannot be cast to non-null type android.view.View");
        this.e = bigContactGuideViewLJFF;
        if (bigContactGuideViewLJFF != null) {
            builderCreateDefaultBuilder.setEmptyView(bigContactGuideViewLJFF);
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(builderCreateDefaultBuilder);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wpk);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            C19363210iR c19363210iR = C19363210iR.LIZIZ;
            itemAnimator.setAddDuration(c19363210iR.LJIIJ());
            itemAnimator.setRemoveDuration(c19363210iR.LJIIJ());
        }
        recyclerView.setAdapter(((InterfaceC19329010cv) this.f.getValue()).adapter());
        if (getUserVisibleHint()) {
            jC();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d130f, viewGroup, false);
    }
}
