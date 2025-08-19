package com.ss.android.ugc.aweme.im.consult.fragment;

import X.C0FF8;
import X.C0W7P;
import X.C1408230mdm;
import X.C1720520ulT;
import X.C1740710vI2;
import X.C1749930vWu;
import X.C1754270vdu;
import X.C1754680veZ;
import X.C1858460yLx;
import X.C1858470yLy;
import X.C1858710yMM;
import X.C1866710yZG;
import X.C20433614qh;
import X.InterfaceC10946049t;
import X.InterfaceC1512505pI;
import X.InterfaceC1858480yLz;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS423S0100000_36;
import Y.AObjectS173S0100000_36;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.consult.event.IMConsultHalfChatCloseEvent;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.im.consult.fragment.IMConsultListFragment;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.consult.viewmodel.IMConsultListViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.model.UserStruct;
import com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings;
import com.ss.android.ugc.aweme.im.sdk.view.DragDownFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.widget.IMTitleBarA;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class IMConsultListFragment extends Fragment implements WeakHandler.IHandler, SceneInterface {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10564t = 0;
    public final WeakHandler c;
    public IMConsultListViewModel d;
    public View e;
    public DragDownFrameLayout f;
    public LinearLayout g;
    public View h;
    public IMTitleBarA j;
    public RecyclerView k;
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10565m;
    public int n;
    public String o;
    public String p;
    public HashMap<String, String> q;
    public C1754680veZ r;
    public int s;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/consult/fragment/IMConsultListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMConsultListFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        EventBusWrapper.unregister(this);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1754680veZ c1754680veZ = this.r;
        if (c1754680veZ != null) {
            c1754680veZ.LLLLJI();
        }
    }

    public IMConsultListFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "IMConsultListFragment_<init>_weakHandler");
        this.c = weakHandler;
        this.n = -1;
        this.s = -1;
    }

    public final void uV() {
        C1754680veZ c1754680veZ = this.r;
        if (c1754680veZ != null && c1754680veZ.getBasicItemCount() > 0) {
            RecyclerView recyclerView = this.k;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
                recyclerView = null;
            }
            recyclerView.setVisibility(0);
            return;
        }
        showEmptyView();
    }

    public final void closePage() {
        View view = this.h;
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getSupportFragmentManager().popBackStack();
        }
    }

    public final void loadMore() {
        C1754680veZ c1754680veZ = this.r;
        if (c1754680veZ != null) {
            c1754680veZ.showLoadMoreLoading();
        }
        if (this.d != null) {
            int i = this.n;
            if (i == C1858710yMM.LIZ) {
                C1858460yLx.LIZ().getClass();
                C20433614qh.LJIILL().loadMore();
            } else {
                if (i == C1858710yMM.LIZIZ) {
                    C1858470yLy.LIZ().getClass();
                    C20433614qh.LJIILLIIL().loadMore();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("role=");
                sb.append(i);
                sb.append(" is invalid");
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        }
    }

    public final void showEmptyView() {
        RecyclerView recyclerView = this.k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        if (this.l == null && getActivity() != null && !isDetached()) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.l = new DmtStatusView(activity);
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(activity2);
            builder.title(R.string.__res_0x7f113d81);
            builder.desc(R.string.__res_0x7f113d80);
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            DmtDefaultView dmtDefaultView = new DmtDefaultView(activity3, null);
            dmtDefaultView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1740710vI2.LIZIZ().getResources(), R.color.BGPrimary));
            builder.LIZLLL(R.drawable.__res_0x7f0840be);
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                FragmentActivity activity4 = getActivity();
                Intrinsics.checkNotNull(activity4);
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(activity4);
                builderCreateDefaultBuilder.setEmptyView(dmtDefaultView);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        }
        DmtStatusView dmtStatusView2 = this.l;
        if (dmtStatusView2 != null) {
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                linearLayout.addView(dmtStatusView2, new ViewGroup.LayoutParams(-1, -1));
            }
            dmtStatusView2.showEmpty();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMLiveRoomCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        closePage();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMConsultHalfChatCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        closePage();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        HashMap<String, String> map;
        super.onCreate(bundle);
        C1754270vdu.LIZ().LJI();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f10565m = arguments.getBoolean("key_half_mode");
            this.n = arguments.getInt("key_role");
            this.o = arguments.getString("key_sp_uid");
            this.p = arguments.getString("key_sp_sec_uid");
            Serializable serializable = arguments.getSerializable("log_map");
            if (serializable instanceof HashMap) {
                map = (HashMap) serializable;
            } else {
                map = null;
            }
            this.q = map;
        }
        int i = C1858710yMM.LIZ;
        if (!C1858710yMM.LIZIZ(this.n)) {
            IMLog.LIZJ("role is invalid");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        Object obj;
        WebcastSpInfo webcastSpInfo;
        String spName = null;
        if (message == null || (numValueOf = Integer.valueOf(message.what)) == null || numValueOf.intValue() != 1 || (obj = message.obj) == null) {
            return;
        }
        if (obj instanceof IMUser) {
            IMTitleBarA iMTitleBarA = this.j;
            if (iMTitleBarA != null) {
                WebcastSpInfo webcastSpInfo2 = ((IMUser) obj).getWebcastSpInfo();
                if (webcastSpInfo2 != null) {
                    spName = webcastSpInfo2.getSpName();
                }
                iMTitleBarA.setTitle(spName);
            }
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                ImTask.callInBackground("IMConsultListFragment_handleMsg", new ACallableS423S0100000_36(obj, 4));
                return;
            }
            if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "consult-list-SPUser";
                userRequestParam.LIZ = this.o;
                userRequestParam.LIZIZ = this.p;
                boolean z = !ImFetchUserCheckUidFixSettings.LIZ();
                UserRequestParam userRequestParam2 = c0ff8.LIZ;
                userRequestParam2.LJII = z;
                userRequestParam2.LJFF = true;
                IMUserRepository.LJIILJJIL(userRequestParam2, AFLambdaS394S0000000_36.get$arr$(54));
                return;
            }
            return;
        }
        if (obj instanceof UserStruct) {
            User user = ((UserStruct) obj).getUser();
            if (user == null) {
                CrashlyticsWrapper.log("IM Query User is null");
                return;
            }
            IMUser iMUserFromUser = IMUser.Companion.fromUser(user);
            IMTitleBarA iMTitleBarA2 = this.j;
            if (iMTitleBarA2 != null) {
                if (iMUserFromUser != null && (webcastSpInfo = iMUserFromUser.getWebcastSpInfo()) != null) {
                    spName = webcastSpInfo.getSpName();
                }
                iMTitleBarA2.setTitle(spName);
            }
            ImTask.callInBackground("IMConsultListFragment_handleMsg", new ACallableS423S0100000_36(iMUserFromUser, 5));
            return;
        }
        try {
            if (obj instanceof CronetIOException) {
                IMLog.LIZJ("WHAT_QUERY_USER: " + obj);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.con27.fra.imc31", "hms", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("WHAT_QUERY_USER: error=" + e.getMessage());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        String str;
        LiveData liveData;
        LiveData liveData2;
        LiveData liveData3;
        LiveData liveData4;
        String spName;
        WebcastSpInfo webcastSpInfo;
        IMTitleBarA iMTitleBarA;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        View view2 = this.e;
        final IMConsultListViewModel iMConsultListViewModel = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        this.f = (DragDownFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jp4);
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ggv);
        View view4 = this.e;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        this.j = (IMTitleBarA) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.title_bar);
        View view5 = this.e;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.wp8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.f10565m) {
            DragDownFrameLayout dragDownFrameLayout = this.f;
            if (dragDownFrameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dragDownFrameLayout, null);
            }
            DragDownFrameLayout dragDownFrameLayout2 = this.f;
            if (dragDownFrameLayout2 != null) {
                dragDownFrameLayout2.setCloseListener(new InterfaceC10946049t() { // from class: X.0yLL
                    @Override // X.InterfaceC10946049t
                    public final void LIZ() {
                        this.LIZ.closePage();
                    }
                });
            }
            View view6 = this.e;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view6 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._35e_res_0x7f0ac34f);
            this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2547));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
            }
            View view7 = this.e;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view7 = null;
            }
            view7.setFocusableInTouchMode(true);
            View view8 = this.e;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view8 = null;
            }
            view8.requestFocus();
            View view9 = this.e;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view9 = null;
            }
            view9.setOnKeyListener(new View.OnKeyListener() { // from class: X.0yLK
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View v, int i, KeyEvent event) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (i == 4 && event.getAction() == 0) {
                        this.a.closePage();
                        return true;
                    }
                    return false;
                }
            });
        }
        int i = C1858710yMM.LIZ;
        if (C1858710yMM.LIZ(this.n) && (iMTitleBarA = this.j) != null) {
            iMTitleBarA.setTitle(getString(R.string.__res_0x7f113d82));
        }
        if (this.f10565m) {
            DragDownFrameLayout dragDownFrameLayout3 = this.f;
            if (dragDownFrameLayout3 != null) {
                int screenHeight = UIUtils.getScreenHeight(dragDownFrameLayout3.getContext());
                Context context = dragDownFrameLayout3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.s = screenHeight - ((int) C1749930vWu.LIZIZ(context, 70.0f));
                dragDownFrameLayout3.getLayoutParams().height = this.s;
                dragDownFrameLayout3.setEnableDrag(true);
            }
            IMTitleBarA iMTitleBarA2 = this.j;
            if (iMTitleBarA2 != null) {
                iMTitleBarA2.setRightIcon(R.drawable.im_half_chat_title_close);
            }
            IMTitleBarA iMTitleBarA3 = this.j;
            if (iMTitleBarA3 != null) {
                iMTitleBarA3.setBackgroundResource(R.drawable.im_bgprimary_solid_top_corner_8dp);
            }
            String str2 = C1720520ulT.LIZ;
            C1720520ulT.LIZJ(this.j);
        } else {
            IMTitleBarA iMTitleBarA4 = this.j;
            if (iMTitleBarA4 != null) {
                iMTitleBarA4.setLeftIcon(R.drawable.__res_0x7f0873d2);
            }
            IMTitleBarA iMTitleBarA5 = this.j;
            if (iMTitleBarA5 != null) {
                if (C1720520ulT.LIZJ) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = C1720520ulT.LIZLLL;
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
                }
                iMTitleBarA5.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
        }
        IMTitleBarA iMTitleBarA6 = this.j;
        if (iMTitleBarA6 != null) {
            iMTitleBarA6.setListener(new C0W7P() { // from class: X.0yLH
                @Override // X.C0W7P
                public final void LIZ() {
                    IMConsultListFragment iMConsultListFragment = this.LIZ;
                    if (iMConsultListFragment.f10565m) {
                        iMConsultListFragment.closePage();
                        return;
                    }
                    FragmentActivity activity = iMConsultListFragment.getActivity();
                    if (activity == null) {
                        return;
                    }
                    activity.finish();
                }

                @Override // X.C0W7P
                public final void LIZIZ() {
                    FragmentActivity activity = this.LIZ.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                    HashMap<String, String> map = this.LIZ.q;
                    if (map != null) {
                        map.put("enter_from", "live_im");
                        map.put("page_name", "live_im_aggr_page");
                        String str3 = map.get("entrance_from");
                        if (str3 == null) {
                            str3 = "";
                        }
                        map.put("enter_method", str3);
                        C1866710yZG.LJFF("livesdk_im_back_previous_page", map);
                    }
                }
            });
        }
        RecyclerView recyclerView = this.k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        boolean z = this.f10565m;
        int i2 = this.s;
        RecyclerView recyclerView2 = this.k;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
            recyclerView2 = null;
        }
        this.r = new C1754680veZ(z, i2, recyclerView2, this.q, this);
        new C1408230mdm();
        C1754680veZ c1754680veZ = this.r;
        if (c1754680veZ != null) {
            c1754680veZ.getClass();
            c1754680veZ.setShowFooter(true);
        }
        C1754680veZ c1754680veZ2 = this.r;
        if (c1754680veZ2 != null) {
            c1754680veZ2.o = new InterfaceC1512505pI() { // from class: X.0yLM
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    this.a.loadMore();
                }
            };
        }
        RecyclerView recyclerView3 = this.k;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView4 = this.k;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
            recyclerView4 = null;
        }
        recyclerView4.setAdapter(this.r);
        String str3 = C1720520ulT.LIZ;
        RecyclerView recyclerView5 = this.k;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
            recyclerView5 = null;
        }
        C1720520ulT.LIZIZ(recyclerView5);
        if (C1858710yMM.LIZJ(this.n)) {
            C0FF8 c0ff8 = new C0FF8();
            String str4 = this.o;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = str4;
            userRequestParam.LIZIZ = this.p;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "consult-list-SPUser";
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam2);
            IMTitleBarA iMTitleBarA7 = this.j;
            if (iMTitleBarA7 != null) {
                if (iMUserLJJ != null && (webcastSpInfo = iMUserLJJ.getWebcastSpInfo()) != null) {
                    spName = webcastSpInfo.getSpName();
                } else {
                    spName = null;
                }
                iMTitleBarA7.setTitle(spName);
            }
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZIZ(UserRequestParam.Scene.NET);
            UserRequestParam userRequestParam3 = c0ff82.LIZ;
            userRequestParam3.LJ = "consult-list-SPUser";
            userRequestParam3.LIZ = this.o;
            userRequestParam3.LIZIZ = this.p;
            boolean z2 = !ImFetchUserCheckUidFixSettings.LIZ();
            UserRequestParam userRequestParam4 = c0ff82.LIZ;
            userRequestParam4.LJII = z2;
            IMUserRepository.LJIILJJIL(userRequestParam4, new ALambdaS920S0100000_36(this, 155));
        }
        if (getActivity() != null && !isDetached()) {
            iMConsultListViewModel = (IMConsultListViewModel) ViewModelProviders.of(this).get(IMConsultListViewModel.class);
        } else {
            IMLog.LIZJ("detached");
        }
        this.d = iMConsultListViewModel;
        if (iMConsultListViewModel != null) {
            int i3 = this.n;
            InterfaceC1858480yLz interfaceC1858480yLz = new InterfaceC1858480yLz() { // from class: X.0yLI
                @Override // X.InterfaceC1858480yLz
                public final void LIZ(IMConsultSession session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    ((LiveData) iMConsultListViewModel.b.getValue()).postValue(session);
                }

                @Override // X.InterfaceC1858480yLz
                public final void LIZIZ(IMConsultSession session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    ((LiveData) iMConsultListViewModel.a.getValue()).postValue(session);
                }

                @Override // X.InterfaceC1858480yLz
                public final void LIZJ(C1858110yLO data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    ((LiveData) iMConsultListViewModel.c.getValue()).postValue(data);
                }

                @Override // X.InterfaceC1858480yLz
                public final void LIZLLL(C1858110yLO data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    ((LiveData) iMConsultListViewModel.d.getValue()).postValue(data);
                }
            };
            if (C1858710yMM.LIZ(i3)) {
                IMConsultMsgManager.LJ = interfaceC1858480yLz;
            } else if (C1858710yMM.LIZJ(i3)) {
                IMConsultMsgManager.LJFF = interfaceC1858480yLz;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("role=");
                sb.append(i3);
                sb.append(" is invalid");
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        }
        IMConsultListViewModel iMConsultListViewModel2 = this.d;
        if (iMConsultListViewModel2 != null && (liveData4 = (LiveData) iMConsultListViewModel2.a.getValue()) != null) {
            liveData4.observe(this, new AObjectS173S0100000_36(this, 20));
        }
        IMConsultListViewModel iMConsultListViewModel3 = this.d;
        if (iMConsultListViewModel3 != null && (liveData3 = (LiveData) iMConsultListViewModel3.b.getValue()) != null) {
            liveData3.observe(this, new AObjectS173S0100000_36(this, 21));
        }
        IMConsultListViewModel iMConsultListViewModel4 = this.d;
        if (iMConsultListViewModel4 != null && (liveData2 = (LiveData) iMConsultListViewModel4.c.getValue()) != null) {
            liveData2.observe(this, new AObjectS173S0100000_36(this, 22));
        }
        IMConsultListViewModel iMConsultListViewModel5 = this.d;
        if (iMConsultListViewModel5 != null && (liveData = (LiveData) iMConsultListViewModel5.d.getValue()) != null) {
            liveData.observe(this, new AObjectS173S0100000_36(this, 23));
        }
        if (this.d != null) {
            int i4 = this.n;
            if (i4 == C1858710yMM.LIZ) {
                C1858460yLx.LIZ().getClass();
                C20433614qh.LJIILL().refresh();
            } else if (i4 == C1858710yMM.LIZIZ) {
                C1858470yLy.LIZ().getClass();
                C20433614qh.LJIILLIIL().refresh();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("role=");
                sb2.append(i4);
                sb2.append(" is invalid");
                IMLog.LIZJ(StringBuilderCache.release(sb2));
            }
        }
        HashMap<String, String> map = this.q;
        if (map != null) {
            int i5 = this.n;
            if (i5 == C1858710yMM.LIZIZ) {
                str = "manager";
            } else if (i5 == C1858710yMM.LIZ) {
                str = "audience";
            } else {
                str = "";
            }
            map.put("user_role", str);
            C1866710yZG.LJFF("livesdk_im_aggr_page_show", this.q);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1803, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
