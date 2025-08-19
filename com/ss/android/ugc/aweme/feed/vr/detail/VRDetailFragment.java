package com.ss.android.ugc.aweme.feed.vr.detail;

import X.C0LZ0;
import X.C0LZ1;
import X.C0LZ2;
import X.C0LZ4;
import X.C0X5J;
import X.C112J;
import X.C112K;
import X.C1399320mPP;
import X.C549180LYz;
import X.InterfaceC2340408zX;
import X.InterfaceC2340508zY;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.vr.detail.quick.VRDetailRootModule;
import com.ss.android.ugc.aweme.feed.vr.detail.view.SupportVRGestureFrameLayout;
import com.ss.android.ugc.aweme.feed.vr.detail.view.VRDetailHeadPoseView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class VRDetailFragment extends Fragment implements SceneInterface {
    public Job g;
    public Job h;
    public Job j;
    public long k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f10133m;
    public View n;
    public VRDetailHeadPoseView o;
    public C0LZ2 p;
    public final QUIManager c = new QUIManager();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 276));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 275));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 274));
    public final C0LZ4 q = new InterfaceC2340508zY() { // from class: X.0LZ4
        @Override // X.InterfaceC2340508zY
        public final void LIZ() {
            FragmentActivity activity = this.LIZ.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // X.InterfaceC2340508zY
        public final void LIZLLL() {
            C0LZ8 c0lz8LJI;
            InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.LIZ.c);
            if (interfaceC1684230towLIZIZ != null && (c0lz8LJI = interfaceC1684230towLIZIZ.LJI()) != null) {
                c0lz8LJI.LJJJLZIJ();
            }
            DmtToast.makeNeutralToast(this.LIZ.getContext(), R.string.__res_0x7f111c85).show();
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/vr/detail/VRDetailFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VRDetailFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C0LZ2 c0lz2 = this.p;
        if (c0lz2 != null) {
            c0lz2.onPause();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C0LZ2 c0lz2 = this.p;
        if (c0lz2 != null) {
            c0lz2.onResume();
        }
    }

    public final C0LZ1 uV() {
        return (C0LZ1) this.f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        Aweme aweme;
        String str;
        String groupIdForMob;
        String str2;
        MutableStateFlow<Boolean> mutableStateFlow;
        C1399320mPP c1399320mPP;
        Surface surface;
        C0LZ1 c0lz1UV;
        ISimPlayer iSimPlayer;
        C0LZ1 c0lz1UV2 = uV();
        if (c0lz1UV2 != null && (surface = c0lz1UV2.LJII) != null && (c0lz1UV = uV()) != null && (iSimPlayer = c0lz1UV.LJIIIIZZ) != null) {
            iSimPlayer.setSurface(surface);
        }
        super.onDestroy();
        C0LZ1 c0lz1UV3 = uV();
        String authorUid = null;
        if (c0lz1UV3 != null && (c1399320mPP = c0lz1UV3.LIZ) != null) {
            aweme = c1399320mPP.a;
        } else {
            aweme = null;
        }
        C0LZ1 c0lz1UV4 = uV();
        if (c0lz1UV4 != null) {
            str = c0lz1UV4.LIZIZ;
        } else {
            str = null;
        }
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
            authorUid = aweme.getAuthorUid();
        } else {
            groupIdForMob = null;
        }
        C0LZ1 c0lz1UV5 = uV();
        if (c0lz1UV5 != null && (mutableStateFlow = c0lz1UV5.LIZJ) != null && mutableStateFlow.getValue().booleanValue()) {
            str2 = "default";
        } else {
            str2 = "lock";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        if (groupIdForMob == null) {
            groupIdForMob = "";
        }
        eventMapBuilder.appendParam("group_id", groupIdForMob);
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        eventMapBuilder.appendParam("view_type", str2);
        eventMapBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quit_vr_mode", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.vr.mob.VRVideoMobHelper", "com.ss.android.ugc.aweme.feed.vr.mob.VRVideoMobHelper", "mobExitVRDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "0");
        this.c.unbind(VRDetailRootModule.class);
    }

    public final void vV() {
        Context context;
        FragmentActivity activity;
        Context context2;
        FragmentActivity activity2;
        Context context3;
        FragmentActivity activity3;
        if (C0LZ0.b.getInt("vr_swipe_left_guide_show_times", 0) < 1 && (context3 = getContext()) != null && (activity3 = getActivity()) != null) {
            this.j = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity3), null, null, new VRDetailFragment$tryShowSwipeLeftGuide$1$1$1(activity3, this, 2, C112K.LIZ(C112J.LIZJ, context3, activity3), null), 3, null);
        }
        if (C549180LYz.b.getInt("vr_double_click_guide_show_times", 0) < 1 && (context2 = getContext()) != null && (activity2 = getActivity()) != null) {
            this.h = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity2), null, null, new VRDetailFragment$tryShowDoubleClickGuide$1$1$1(activity2, this, 17, C112K.LIZ(C112J.LIZJ, context2, activity2), null), 3, null);
        }
        if (C0X5J.b.getInt("head_pose_guide_show_times", 0) < 1 && (context = getContext()) != null && (activity = getActivity()) != null) {
            this.g = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new VRDetailFragment$tryShowHeadPoseGuide$1$1$1(activity, this, 22, C112K.LIZ(C112J.LIZJ, context, activity), null), 3, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.k = System.currentTimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1399320mPP c1399320mPP;
        C1399320mPP c1399320mPP2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42i_res_0x7f0ac925);
        this.f10133m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42m_res_0x7f0ac929);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.er__res_0x7f0a2344);
        this.o = (VRDetailHeadPoseView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42l_res_0x7f0ac928);
        QUIManager qUIManager = this.c;
        C0LZ1 c0lz1UV = uV();
        Aweme aweme = null;
        if (c0lz1UV != null) {
            c1399320mPP = c0lz1UV.LIZ;
        } else {
            c1399320mPP = null;
        }
        qUIManager.bind(VRDetailRootModule.class, c1399320mPP);
        View view2 = this.l;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2167));
        }
        C0LZ1 c0lz1UV2 = uV();
        if (c0lz1UV2 != null && (c1399320mPP2 = c0lz1UV2.LIZ) != null) {
            aweme = c1399320mPP2.a;
        }
        VRDetailHeadPoseView vRDetailHeadPoseView = this.o;
        if (vRDetailHeadPoseView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vRDetailHeadPoseView, new ACListenerS26S0200000_13(this, aweme, 24));
        }
        SupportVRGestureFrameLayout supportVRGestureFrameLayout = (SupportVRGestureFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.er_);
        if (supportVRGestureFrameLayout != null) {
            supportVRGestureFrameLayout.setEventListener(this.q);
            supportVRGestureFrameLayout.setTouchDispatcher(new InterfaceC2340408zX() { // from class: X.0LZ5
                @Override // X.InterfaceC2340408zX
                public final void LIZ(MotionEvent motionEvent) {
                    InterfaceC1684230tow interfaceC1684230towLIZIZ;
                    C0LZ8 c0lz8LJI;
                    if (motionEvent != null && (interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.LIZ.c)) != null && (c0lz8LJI = interfaceC1684230towLIZIZ.LJI()) != null) {
                        c0lz8LJI.LJLLI(motionEvent);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            this.c.init((QUIModule) this.d.getValue(), context);
        }
        return ((QUIModule) this.d.getValue()).getView();
    }
}
