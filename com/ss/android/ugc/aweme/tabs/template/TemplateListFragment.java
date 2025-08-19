package com.ss.android.ugc.aweme.tabs.template;

import X.AbstractC19287710Rc;
import X.C10P5;
import X.C10S6;
import X.C1324750kT8;
import X.C1324760kT9;
import X.C1324770kTA;
import X.C1325130kTk;
import X.C1326330kVg;
import X.C1326400kVn;
import X.C14HE;
import X.C405120Fnn;
import X.C920003bv;
import X.InterfaceC1512505pI;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tabs.template.TemplateListPanel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TemplateListFragment extends AbstractC19287710Rc implements C10S6 {
    public View l;
    public String n;
    public String o;
    public boolean p;
    public boolean q;

    /* renamed from: t, reason: collision with root package name */
    public TemplateListPanel f12884t;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12883m = true;
    public boolean r = true;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS326S0000000_28.get$arr$(534));

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tabs/template/TemplateListFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TemplateListFragment";
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        IV();
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.f12883m;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        EventBusWrapper.unregister(this);
        super.onDestroyView();
    }

    @Override // X.C10S6
    public final boolean tryRefreshList() {
        return IV();
    }

    public final C1324750kT8 HV() {
        return (C1324750kT8) this.s.getValue();
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        TemplateListPanel templateListPanel = this.f12884t;
        if (templateListPanel != null) {
            return templateListPanel.g;
        }
        return null;
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        TemplateListPanel templateListPanel = this.f12884t;
        if (templateListPanel != null) {
            if (templateListPanel.LIZIZ() != null) {
                C1326330kVg c1326330kVgLIZIZ = templateListPanel.LIZIZ();
                Intrinsics.checkNotNull(c1326330kVgLIZIZ);
                if (c1326330kVgLIZIZ.getItemCount() != 0) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final boolean IV() {
        DmtStatusView dmtStatusView;
        RecyclerView recyclerView;
        if (!isViewValid()) {
            return false;
        }
        TemplateListPanel templateListPanel = this.f12884t;
        if (templateListPanel != null && (recyclerView = templateListPanel.g) != null) {
            recyclerView.setVisibility(4);
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            if (getActivity() != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                DmtToast.makeNegativeToast(activity, R.string.network_unavailable).show();
            }
            TemplateListPanel templateListPanel2 = this.f12884t;
            if (templateListPanel2 != null && (dmtStatusView = templateListPanel2.h) != null) {
                dmtStatusView.showError();
            }
            this.f12883m = true;
            return false;
        }
        C1324750kT8 c1324750kT8HV = HV();
        Intrinsics.checkNotNull(c1324750kT8HV);
        boolean z = !c1324750kT8HV.isLoading();
        C1324750kT8 c1324750kT8HV2 = HV();
        String str = this.n;
        String str2 = this.o;
        C1325130kTk c1325130kTk = (C1325130kTk) c1324750kT8HV2.mModel;
        if (c1325130kTk != null) {
            c1324750kT8HV2.sendRequest(1, c1325130kTk.LJIIZILJ(str, str2));
        }
        this.f12883m = false;
        return z;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLZZZZ(int i) {
        IV();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTemplateManagementEvent(C405120Fnn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IV();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r4) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r4 == 0) goto La
            java.lang.String r1 = r4.getUid()
            if (r1 != 0) goto Ld
        La:
            r1 = r2
            if (r4 == 0) goto L14
        Ld:
            java.lang.String r0 = r4.getSecUid()
            if (r0 == 0) goto L14
            r2 = r0
        L14:
            r3.qF0(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tabs.template.TemplateListFragment.W(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        String str;
        super.setUserVisibleHint(z);
        if (this.q) {
            if (z) {
                if (this.r) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    if (this.p) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    eventMapBuilder.appendParam("enter_from", str);
                    eventMapBuilder.appendParam("from_user_id", AccountProxyService.userService().getCurUserId());
                    eventMapBuilder.appendParam("author_id", this.n);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_template_creator_homepage_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.tabs.template.TemplateListFragment", "com.ss.android.ugc.aweme.tabs.template.TemplateListFragment", "mobTemplateTabShow", "()V", "0");
                    this.r = false;
                    return;
                }
                return;
            }
        } else if (z) {
            return;
        }
        this.r = true;
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        String str3 = this.n;
        if (str3 != null && StringsKt__StringsJVMKt.equals$default(str3, str, false, 2, null)) {
            return;
        }
        this.n = str;
        this.o = str2;
        this.f12883m = true;
        TemplateListPanel templateListPanel = this.f12884t;
        if (templateListPanel != null) {
            templateListPanel.b = str;
            templateListPanel.c = str2;
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String authorUid;
        String secAuthorUid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            authorUid = null;
        }
        qF0(authorUid, secAuthorUid);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        boolean z;
        Context context;
        int i;
        int iLJFF;
        Context context2;
        NextLiveData nextLiveData;
        NextLiveData nextLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f12883m = true;
        Bundle arguments = getArguments();
        DmtStatusView dmtStatusView = null;
        if (arguments != null) {
            string = arguments.getString("userid");
        } else {
            string = null;
        }
        this.n = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("sec_user_id");
        } else {
            string2 = null;
        }
        this.o = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z = arguments3.getBoolean("is_me", false);
        } else {
            z = false;
        }
        this.p = z;
        final TemplateListPanel templateListPanel = new TemplateListPanel(this.p, this.n, this.o, HV(), this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_template_tab_tag");
        sb.append(templateListPanel.b);
        String tag = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1324770kTA c1324770kTA = C1324760kT9.LJ;
        C1324760kT9 c1324760kT9LIZ = c1324770kTA.LIZ(tag);
        C1324760kT9 c1324760kT9 = templateListPanel.k;
        if (c1324760kT9 != null && (nextLiveData2 = c1324760kT9.LIZLLL) != null) {
            nextLiveData2.removeObserver(templateListPanel.l);
        }
        templateListPanel.k = c1324760kT9LIZ;
        if (c1324760kT9LIZ != null && (nextLiveData = c1324760kT9LIZ.LIZLLL) != null) {
            nextLiveData.observe(templateListPanel.e, templateListPanel.l);
        }
        templateListPanel.i = new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0kVj
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C1324750kT8 c1324750kT8HV = this.a.HV();
                TemplateListPanel templateListPanel2 = templateListPanel;
                String str = templateListPanel2.b;
                String str2 = templateListPanel2.c;
                C1325130kTk c1325130kTk = (C1325130kTk) c1324750kT8HV.mModel;
                if (c1325130kTk != null) {
                    c1324750kT8HV.sendRequest(1, c1325130kTk.LJIIZILJ(str, str2));
                }
            }
        };
        templateListPanel.j = new InterfaceC1512505pI() { // from class: X.0kVk
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C1324750kT8 c1324750kT8HV = this.a.HV();
                TemplateListPanel templateListPanel2 = templateListPanel;
                c1324750kT8HV.LJJJJZI(templateListPanel2.b, templateListPanel2.c);
            }
        };
        this.f12884t = templateListPanel;
        this.q = true;
        C1325130kTk c1325130kTk = new C1325130kTk();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("profile_template_tab_tag");
        sb2.append(this.n);
        C1324760kT9 c1324760kT9LIZ2 = c1324770kTA.LIZ(StringBuilderCache.release(sb2));
        if (c1324760kT9LIZ2 != null) {
            c1324760kT9LIZ2.LIZIZ = c1325130kTk;
        }
        HV().bindModel(c1325130kTk);
        TemplateListPanel templateListPanel2 = this.f12884t;
        if (templateListPanel2 != null) {
            templateListPanel2.f = view;
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
            templateListPanel2.g = recyclerView;
            if (recyclerView != null) {
                recyclerView.swapAdapter(templateListPanel2.LIZIZ(), false);
            }
            RecyclerView recyclerView2 = templateListPanel2.g;
            if (recyclerView2 != null) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
                staggeredGridLayoutManager.setGapStrategy(0);
                recyclerView2.setLayoutManager(staggeredGridLayoutManager);
            }
            RecyclerView recyclerView3 = templateListPanel2.g;
            if (recyclerView3 != null) {
                if (templateListPanel2.a) {
                    int i2 = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    View view2 = templateListPanel2.f;
                    if (view2 != null) {
                        context2 = view2.getContext();
                    } else {
                        context2 = null;
                    }
                    c14he.getClass();
                    iLJFF = C14HE.LJFF(context2);
                } else {
                    iLJFF = 0;
                }
                recyclerView3.setPadding(0, 0, 0, iLJFF);
            }
            RecyclerView recyclerView4 = templateListPanel2.g;
            if (recyclerView4 != null) {
                recyclerView4.addOnScrollListener(new ASListenerS18S0100000_28(templateListPanel2, 7));
            }
            View view3 = templateListPanel2.f;
            if (view3 != null && (context = view3.getContext()) != null) {
                View view4 = templateListPanel2.f;
                if (view4 != null) {
                    dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uje);
                }
                templateListPanel2.h = dmtStatusView;
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
                Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
                try {
                    DmtTextView dmtTextViewLIZ = TemplateListPanel.LIZ(R.string.__res_0x7f115413, context);
                    if (templateListPanel2.a) {
                        i = R.string.__res_0x7f112e49;
                    } else {
                        i = R.string.__res_0x7f112e48;
                    }
                    DmtTextView dmtTextViewLIZ2 = TemplateListPanel.LIZ(i, context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLIZ, new ACListenerS42S0100000_4(templateListPanel2, 535));
                    builderCreateDefaultBuilder.setEmptyView(dmtTextViewLIZ2);
                    builderCreateDefaultBuilder.setErrorView(dmtTextViewLIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tab3.tem.tem19", "instav", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                DmtStatusView dmtStatusView2 = templateListPanel2.h;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
                }
            }
        }
        HV().LJJ(this.f12884t);
        if (this.c) {
            IV();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a95, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        EventBusWrapper.register(this);
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        String uid2;
        String secUid;
        String uid3;
        String uid4;
        String secUid2;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.d = data.LIZLLL;
        String secUid3 = null;
        String str = "";
        if (data.LIZ) {
            if (z) {
                int i2 = data.LJII;
                User user = data.LIZIZ;
                if (user == null || (uid4 = user.getUid()) == null) {
                    uid4 = "";
                }
                User user2 = data.LIZIZ;
                if (user2 != null && (secUid2 = user2.getSecUid()) != null) {
                    str = secUid2;
                }
                C1326400kVn.LIZ(this, i2, uid4, str, true, data.LJIIIIZZ, 1);
            }
            User user3 = data.LIZIZ;
            if (user3 != null) {
                uid3 = user3.getUid();
            } else {
                uid3 = null;
            }
            User user4 = data.LIZIZ;
            if (user4 != null) {
                secUid3 = user4.getSecUid();
            }
            qF0(uid3, secUid3);
            this.c = data.LJ;
            return;
        }
        if (!z) {
            return;
        }
        int i3 = data.LJII;
        User user5 = data.LIZIZ;
        if (user5 == null || (uid = user5.getUid()) == null) {
            uid = "";
        }
        User user6 = data.LIZIZ;
        if (user6 != null && (secUid = user6.getSecUid()) != null) {
            str = secUid;
        }
        C1326400kVn.LIZ(this, i3, uid, str, false, data.LJIIIIZZ, data.LJIIJ);
        User user7 = data.LIZIZ;
        if (user7 != null) {
            uid2 = user7.getUid();
        } else {
            uid2 = null;
        }
        User user8 = data.LIZIZ;
        if (user8 != null) {
            secUid3 = user8.getSecUid();
        }
        qF0(uid2, secUid3);
    }
}
