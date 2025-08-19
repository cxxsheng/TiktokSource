package com.ss.android.ugc.aweme.tools.external.recentdelete;

import X.C0FWK;
import X.C0XNL;
import X.C2261301DWb;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment;
import com.ss.android.ugc.aweme.tools.external.recentdelete.feed.RemoveAwemeFromRecentDeleteEvent;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteNetworkState;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteRequestUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS329S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes54.dex */
public final class RecentDeleteFragment extends AmeBaseFragment {
    public View d;
    public View e;
    public RecentDeleteViewModel f;
    public ImageView g;
    public TextView h;
    public CheckBox j;
    public TextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f13119m;
    public TextView n;
    public int o;
    public int p;
    public PopupToast s;

    /* renamed from: t, reason: collision with root package name */
    public View f13120t;
    public View u;
    public View v;
    public final int c = 3;
    public RecentDeleteNetworkState q = RecentDeleteNetworkState.Initial;
    public int r = RecentDeleteManagementMode.PREVIEW.getMode();
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 403));
    public final Function0<Unit> x = new ALambdaS839S0100000_8(this, 402);
    public final Function1<Aweme, Unit> y = new ALambdaS892S0100000_8(this, 378);
    public final Function2<Aweme, Boolean, Unit> z = new ALambdaS945S0100000_8(this, 76);
    public final Function2<Integer, Boolean, Unit> A = new ALambdaS945S0100000_8(this, 74);
    public final Function2<Integer, Integer, Unit> B = new ALambdaS945S0100000_8(this, 75);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/external/recentdelete/RecentDeleteFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RecentDeleteFragment";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036 A[PHI: r5
      0x0036: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:19:0x002e, B:21:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroyView() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel r0 = r6.f
            if (r0 == 0) goto L4c
            androidx.lifecycle.MutableLiveData<java.lang.Long> r0 = r0.j
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L4c
            long r1 = r0.longValue()
        L14:
            com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel r0 = r6.f
            r5 = 0
            if (r0 == 0) goto L4a
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList> r0 = r0.e
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList r0 = (com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList) r0
            if (r0 == 0) goto L4a
            int r0 = r0.getTotalCount()
            if (r0 != 0) goto L4a
            r4 = 1
        L2c:
            com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel r0 = r6.f
            if (r0 == 0) goto L36
            boolean r5 = r0.n
            java.util.Set<java.lang.Integer> r3 = r0.o
            if (r3 != 0) goto L3b
        L36:
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
        L3b:
            X.0FWQ r0 = new X.0FWQ
            r0.<init>(r1, r3, r4, r5)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            super.onDestroyView()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r6)
            return
        L4a:
            r4 = 0
            goto L2c
        L4c:
            r1 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment.onDestroyView():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTitle() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel r0 = r8.f
            r7 = 1
            r5 = 0
            if (r0 == 0) goto L8b
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.g
            if (r0 == 0) goto L8b
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode r0 = com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode.PREVIEW
            int r1 = r0.getMode()
            if (r2 == 0) goto L8b
            int r0 = r2.intValue()
            if (r0 != r1) goto L8b
            r0 = 1
        L1f:
            java.lang.String r4 = "format(...)"
            java.lang.String r6 = "getString(...)"
            if (r0 == 0) goto L64
            int r1 = r8.p
            r0 = 2131850154(0x7f1173aa, float:1.9333862E38)
            if (r1 != 0) goto L41
            android.widget.TextView r1 = r8.k
            if (r1 == 0) goto L37
            java.lang.String r0 = r8.getString(r0)
            r1.setText(r0)
        L37:
            android.widget.TextView r1 = r8.h
            if (r1 == 0) goto L40
            r0 = 8
            r1.setVisibility(r0)
        L40:
            return
        L41:
            android.widget.TextView r2 = r8.k
            if (r2 == 0) goto L5c
            java.lang.String r1 = r8.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r5)
            java.lang.String r0 = java.lang.String.format(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r2.setText(r0)
        L5c:
            android.widget.TextView r0 = r8.h
            if (r0 == 0) goto L40
            r0.setVisibility(r5)
            return
        L64:
            android.widget.TextView r3 = r8.k
            if (r3 == 0) goto L40
            r0 = 2131850152(0x7f1173a8, float:1.9333858E38)
            java.lang.String r2 = r8.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            int r0 = r8.o
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r5] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r7)
            java.lang.String r0 = java.lang.String.format(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r3.setText(r0)
            return
        L8b:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment.setTitle():void");
    }

    @Subscribe
    public final void observeRemoveAwemeFromRecentDeleteEvent(RemoveAwemeFromRecentDeleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RecentDeleteViewModel recentDeleteViewModel = this.f;
        if (recentDeleteViewModel != null) {
            recentDeleteViewModel.Zk1(event.getAction(), event.getAid(), null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof ViewModelStoreOwner) {
            this.f = (RecentDeleteViewModel) ((ViewModelProvider) this.w.getValue()).get(RecentDeleteViewModel.class);
        }
    }

    public final void uV(int i) {
        if (i > 0) {
            TextView textView = this.f13119m;
            if (textView != null) {
                textView.setEnabled(true);
            }
            TextView textView2 = this.n;
            if (textView2 != null) {
                textView2.setEnabled(true);
                return;
            }
            return;
        }
        TextView textView3 = this.f13119m;
        if (textView3 != null) {
            textView3.setEnabled(false);
        }
        TextView textView4 = this.n;
        if (textView4 == null) {
            return;
        }
        textView4.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<List<String>> mutableLiveData;
        MutableLiveData<RecentDeleteNetworkState> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (NetworkUtils.isNetworkAvailable(getActivity())) {
            View view2 = this.v;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            RecentDeleteViewModel recentDeleteViewModel = this.f;
            if (recentDeleteViewModel != null) {
                recentDeleteViewModel.al1(false);
            }
        } else {
            View view3 = this.v;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
        RecentDeleteViewModel recentDeleteViewModel2 = this.f;
        if (recentDeleteViewModel2 != null && (mutableLiveData4 = recentDeleteViewModel2.g) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new C0FWK(new ALambdaS892S0100000_8(this, 379)));
        }
        RecentDeleteViewModel recentDeleteViewModel3 = this.f;
        if (recentDeleteViewModel3 != null && (mutableLiveData3 = recentDeleteViewModel3.k) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C0FWK(new ALambdaS892S0100000_8(this, 380)));
        }
        RecentDeleteViewModel recentDeleteViewModel4 = this.f;
        if (recentDeleteViewModel4 != null && (mutableLiveData2 = recentDeleteViewModel4.f) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new C0FWK(new ALambdaS892S0100000_8(this, 381)));
        }
        RecentDeleteViewModel recentDeleteViewModel5 = this.f;
        if (recentDeleteViewModel5 != null && (mutableLiveData = recentDeleteViewModel5.h) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C0FWK(new ALambdaS892S0100000_8(this, 382)));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View view;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12aa, viewGroup, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjl);
        this.f13120t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjs);
        this.j = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjq);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjp);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjr);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjo);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjb);
        this.f13119m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._23u_res_0x7f0abcbe);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._23t_res_0x7f0abcbd);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjg);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vji);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fl3);
        if (imageView != null) {
            DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f0602aa));
        }
        ImageView imageView2 = this.g;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS45S0100000_8(this, 76));
        }
        TextView textView = this.h;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS45S0100000_8(this, 77));
        }
        CheckBox checkBox = this.j;
        if (checkBox != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkBox, new ACListenerS45S0100000_8(this, 78));
        }
        TextView textView2 = this.f13119m;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment$initClickListener$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, RecentDeleteFragment$initClickListener$4.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(RecentDeleteFragment$initClickListener$4 recentDeleteFragment$initClickListener$4, View view2) {
                    List<String> arrayList;
                    List list;
                    Integer value;
                    MutableLiveData<Integer> mutableLiveData;
                    MutableLiveData<RecentDeleteAwemeList> mutableLiveData2;
                    RecentDeleteAwemeList value2;
                    List<Aweme> awemeList;
                    MutableLiveData<List<String>> mutableLiveData3;
                    RecentDeleteViewModel recentDeleteViewModel = recentDeleteFragment$initClickListener$4.a.f;
                    if (recentDeleteViewModel == null || (mutableLiveData3 = recentDeleteViewModel.h) == null || (arrayList = mutableLiveData3.getValue()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    RecentDeleteViewModel recentDeleteViewModel2 = recentDeleteFragment$initClickListener$4.a.f;
                    String simpleName = null;
                    if (recentDeleteViewModel2 != null && (mutableLiveData2 = recentDeleteViewModel2.e) != null && (value2 = mutableLiveData2.getValue()) != null && (awemeList = value2.getAwemeList()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : awemeList) {
                            if (CollectionsKt___CollectionsKt.contains(arrayList, ((Aweme) obj).getAid())) {
                                arrayList2.add(obj);
                            }
                        }
                        list = CollectionsKt___CollectionsKt.toList(arrayList2);
                    } else {
                        list = null;
                    }
                    DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                    RecentDeleteFragment recentDeleteFragment = recentDeleteFragment$initClickListener$4.a;
                    DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                    String string = recentDeleteFragment.getString(R.string.__res_0x7f11738e);
                    duxActionSheetBuilder.LIZ = null;
                    duxActionSheetBuilder.LIZIZ = string;
                    String string2 = recentDeleteFragment.getString(R.string.__res_0x7f11738d);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(recentDeleteFragment.o)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    duxActionSheetBuilder.addAction(str, null, new ALambdaS329S0300000_8(recentDeleteFragment, (RecentDeleteFragment) arrayList, (List<String>) list, (List<? extends Aweme>) 8));
                    duxActionSheetBuilder.build().show(recentDeleteFragment$initClickListener$4.a.getChildFragmentManager(), (String) null);
                    Lazy lazy = RecentDeleteMobUtils.LIZ;
                    RecentDeleteViewModel recentDeleteViewModel3 = recentDeleteFragment$initClickListener$4.a.f;
                    if (recentDeleteViewModel3 != null && (mutableLiveData = recentDeleteViewModel3.g) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    RecentDeleteMobUtils.LIZLLL(value, list);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(recentDeleteFragment$initClickListener$4.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.recentdelete.RecentDeleteFragment$initClickListener$4", "com_ss_android_ugc_aweme_tools_external_recentdelete_RecentDeleteFragment$initClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment$initClickListener$5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, RecentDeleteFragment$initClickListener$5.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(RecentDeleteFragment$initClickListener$5 recentDeleteFragment$initClickListener$5, View view2) {
                    List<String> arrayList;
                    List list;
                    Integer value;
                    MutableLiveData<Integer> mutableLiveData;
                    MutableLiveData<RecentDeleteAwemeList> mutableLiveData2;
                    RecentDeleteAwemeList value2;
                    List<Aweme> awemeList;
                    MutableLiveData<List<String>> mutableLiveData3;
                    RecentDeleteViewModel recentDeleteViewModel = recentDeleteFragment$initClickListener$5.a.f;
                    if (recentDeleteViewModel == null || (mutableLiveData3 = recentDeleteViewModel.h) == null || (arrayList = mutableLiveData3.getValue()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    RecentDeleteViewModel recentDeleteViewModel2 = recentDeleteFragment$initClickListener$5.a.f;
                    String simpleName = null;
                    if (recentDeleteViewModel2 != null && (mutableLiveData2 = recentDeleteViewModel2.e) != null && (value2 = mutableLiveData2.getValue()) != null && (awemeList = value2.getAwemeList()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : awemeList) {
                            if (CollectionsKt___CollectionsKt.contains(arrayList, ((Aweme) obj).getAid())) {
                                arrayList2.add(obj);
                            }
                        }
                        list = CollectionsKt___CollectionsKt.toList(arrayList2);
                    } else {
                        list = null;
                    }
                    DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                    RecentDeleteFragment recentDeleteFragment = recentDeleteFragment$initClickListener$5.a;
                    DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                    String string = recentDeleteFragment.getString(R.string.__res_0x7f11738c);
                    duxActionSheetBuilder.LIZ = null;
                    duxActionSheetBuilder.LIZIZ = string;
                    String string2 = recentDeleteFragment.getString(R.string.__res_0x7f11738b);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(recentDeleteFragment.o)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    duxActionSheetBuilder.addHighlightAction(str, new ALambdaS329S0300000_8(recentDeleteFragment, (RecentDeleteFragment) arrayList, (List<String>) list, (List<? extends Aweme>) 9));
                    duxActionSheetBuilder.build().show(recentDeleteFragment$initClickListener$5.a.getChildFragmentManager(), (String) null);
                    Lazy lazy = RecentDeleteMobUtils.LIZ;
                    RecentDeleteViewModel recentDeleteViewModel3 = recentDeleteFragment$initClickListener$5.a.f;
                    if (recentDeleteViewModel3 != null && (mutableLiveData = recentDeleteViewModel3.g) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    RecentDeleteMobUtils.LIZIZ(value, list);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(recentDeleteFragment$initClickListener$5.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.recentdelete.RecentDeleteFragment$initClickListener$5", "com_ss_android_ugc_aweme_tools_external_recentdelete_RecentDeleteFragment$initClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (!RecentDeleteRequestUtils.LIZIZ && (view = this.f13120t) != null) {
            view.setVisibility(0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vjj);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ImageView imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            DrawableCompat.setTint(imageView3.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(view, 4216));
        }
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vjl);
        if (recyclerView != null) {
            final GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), this.c);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0FWM
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null && adapter.getItemViewType(i) == 0) {
                        return 1;
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
            IPadUIService.Companion companion = IPadUIService.LIZ;
            if (companion.getInstance().LJIILJJIL()) {
                companion.getInstance().LIZLLL(recyclerView, false);
            }
            final int iDip2Px = (int) UIUtils.dip2Px(recyclerView.getContext(), 1.0f);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.0Dwa
                public final int a;

                {
                    this.a = iDip2Px;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    GridLayoutManager gridLayoutManager2;
                    GridLayoutManager.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager2 = (GridLayoutManager) layoutManager) != null) {
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
                            int spanCount = gridLayoutManager2.getSpanCount();
                            int childAdapterPosition = parent.getChildAdapterPosition(view2);
                            if (1 == layoutParams.getSpanSize()) {
                                int spanIndex = layoutParams.getSpanIndex();
                                int i = this.a;
                                outRect.left = (spanIndex * i) / spanCount;
                                outRect.right = i - (((spanIndex + 1) * i) / spanCount);
                                if (childAdapterPosition < spanCount) {
                                    i = 0;
                                }
                                outRect.top = i;
                            }
                        }
                    }
                }
            });
            ViewModelProvider viewModelProvider = (ViewModelProvider) this.w.getValue();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            recyclerView.setAdapter(new C2261301DWb(viewModelProvider, fragmentActivityRequireActivity, this.x, this.y, this.z, gridLayoutManager.getSpanCount()));
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0FWL
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                    int height;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, i, i2);
                    int iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, 0);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                    } else {
                        height = 0;
                    }
                    int iComputeVerticalScrollRange = recyclerView2.computeVerticalScrollRange();
                    int iDp2px = UnitUtils.dp2px(recyclerView.getContext(), 100.0d);
                    if (this.q == RecentDeleteNetworkState.HasMore && iComputeVerticalScrollOffset + recyclerView2.getHeight() + (height * 2) > iComputeVerticalScrollRange + iDp2px) {
                        RecentDeleteViewModel recentDeleteViewModel = this.f;
                        if (recentDeleteViewModel != null) {
                            recentDeleteViewModel.al1(true);
                        }
                        if (this.r == RecentDeleteManagementMode.MANAGE.getMode()) {
                            CheckBox checkBox2 = this.j;
                            if (checkBox2 != null) {
                                checkBox2.setChecked(false);
                            }
                            RecentDeleteFragment recentDeleteFragment = this;
                            CheckBox checkBox3 = recentDeleteFragment.j;
                            if (checkBox3 != null) {
                                checkBox3.setText(recentDeleteFragment.getString(R.string.__res_0x7f1173a7));
                            }
                        }
                    }
                }
            });
        }
        EventBusWrapper.register(this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
