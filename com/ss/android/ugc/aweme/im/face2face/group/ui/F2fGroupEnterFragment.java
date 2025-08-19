package com.ss.android.ugc.aweme.im.face2face.group.ui;

import X.C1164104aC;
import X.C1376640lop;
import X.C1376660lor;
import X.C1376710low;
import X.C1376750lp0;
import X.C1376800lp5;
import X.C1376810lp6;
import X.C1376850lpA;
import X.C1388370m7k;
import X.C901003Xh;
import X.InterfaceC817150Vuo;
import X.InterpolatorC699100RNp;
import Y.AObjectS142S0100000_2;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.bean.GroupTaskInfo;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fGroupApiRepo;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceUser;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupCreateLocationViewModel;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fLocationTask;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.LinearSpacingItemDecoration;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class F2fGroupEnterFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int w = 0;
    public C1376640lop s;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 396));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 283));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 400));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 403));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 397));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 405));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 285));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 284));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 401));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10581m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 398));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 399));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 402));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 406));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 407));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 404));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10582t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 408));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 394));
    public final C1388370m7k v = new C1388370m7k(true);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/face2face/group/ui/F2fGroupEnterFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "F2fGroupEnterFragment";
    }

    public final EnterF2fParams wV() {
        return (EnterF2fParams) this.c.getValue();
    }

    public final TextView xV() {
        return (TextView) this.f.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        F2fLocationTask f2fLocationTask = ((F2fGroupCreateLocationViewModel) this.u.getValue()).a;
        if (f2fLocationTask != null) {
            Disposable disposable = f2fLocationTask.h;
            if (disposable != null) {
                disposable.dispose();
            }
            f2fLocationTask.h = null;
        }
    }

    public final void back() {
        FragmentTransaction fragmentTransactionBeginTransaction;
        RelationService.INSTANCE.f2fService().f2fService();
        if (C1376750lp0.LIZ.LIZIZ()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            if (parentFragmentManager != null && (fragmentTransactionBeginTransaction = parentFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    public final void zV() {
        C1376640lop c1376640lop = this.s;
        if (c1376640lop != null && c1376640lop.q) {
            if (System.currentTimeMillis() - 0 > 1000) {
                IMLog.i("group, sendRemove");
                Lazy lazy = F2fGroupApiRepo.LIZ;
                F2fGroupApiRepo.LIZ(uV());
                C1376640lop c1376640lop2 = this.s;
                if (c1376640lop2 != null) {
                    c1376640lop2.q = false;
                    return;
                }
                return;
            }
            return;
        }
        IMLog.i("group, skip sendRemove");
    }

    public final C1376810lp6 uV() {
        double longitude;
        F2fGroupCreateLocationViewModel f2fGroupCreateLocationViewModel = (F2fGroupCreateLocationViewModel) this.u.getValue();
        EnterF2fParams params = wV();
        f2fGroupCreateLocationViewModel.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        LocationResult locationResultZk1 = f2fGroupCreateLocationViewModel.Zk1();
        C1376810lp6 c1376810lp6 = new C1376810lp6(0);
        double latitude = 0.0d;
        if (locationResultZk1 != null) {
            longitude = locationResultZk1.getLongitude();
        } else {
            longitude = 0.0d;
        }
        c1376810lp6.LIZ = longitude;
        if (locationResultZk1 != null) {
            latitude = locationResultZk1.getLatitude();
        }
        c1376810lp6.LIZIZ = latitude;
        c1376810lp6.LIZJ = params.getInputCommand();
        c1376810lp6.LIZLLL = params.getGroupId();
        c1376810lp6.LJ = Integer.valueOf(params.getEnterType());
        String taskId = params.getTaskId();
        if (taskId != null && taskId.length() > 0) {
            c1376810lp6.LJFF = params.getEnterSourceForServer();
            c1376810lp6.LJI = params.getTaskId();
            if (params.isWordUiForHLG()) {
                c1376810lp6.LJIIIIZZ = "text";
            } else {
                c1376810lp6.LJIIIIZZ = "num";
            }
        }
        c1376810lp6.LJII = params.getMango2025TaskInfo();
        return c1376810lp6;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        String str;
        Function0<Unit> function0;
        super.onDetach();
        zV();
        this.v.LIZIZ();
        C1376710low callback = wV().getCallback();
        if (callback != null && (function0 = callback.LIZIZ) != null) {
            function0.invoke();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        EnterF2fParams enterF2fParamsWV = wV();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        enterF2fParamsWV.tryAddMob("params_for_activity", eventMapBuilderNewBuilder);
        wV().tryAddMob("chat_game_type", eventMapBuilderNewBuilder);
        wV().tryAddMob("password_type", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", wV().getEnterFromLog());
        eventMapBuilderNewBuilder.appendParam("enter_method", wV().getEnterMethodLog());
        String leaveMethod = wV().getLeaveMethod();
        if (leaveMethod == null) {
            leaveMethod = "click_back";
        }
        eventMapBuilderNewBuilder.appendParam("leave_method", leaveMethod);
        if (wV().getWasThereFriends()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("was_there_friends", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_face_to_face_panel_leave", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment", "com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment", "onDetach", "()V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.v.LIZ(AFLambdaS327S0000000_29.get$arr$(326), new ALambdaS860S0100000_29(this, 395));
    }

    public final void AV(int i) {
        if (wV().isUiForHLG()) {
            if (wV().groupCountLimitFor2023SpringFestival() > 0 && i < wV().groupCountLimitFor2023SpringFestival()) {
                TextView textViewXV = xV();
                if (textViewXV != null) {
                    textViewXV.setBackgroundResource(R.drawable.__res_0x7f0820ad);
                    return;
                }
                return;
            }
            TextView textViewXV2 = xV();
            if (textViewXV2 == null) {
                return;
            }
            textViewXV2.setBackgroundResource(R.drawable.__res_0x7f0820ac);
        }
    }

    public final void vV(List<Face2FaceUser> list) {
        Face2FaceUser face2FaceUser = new Face2FaceUser();
        face2FaceUser.setUser(AccountProxyService.userService().getCurUser());
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(face2FaceUser);
        if (list != null) {
            listMutableListOf.addAll(list);
        }
        AV(listMutableListOf.size());
        if (list != null && !list.isEmpty()) {
            wV().setWasThereFriends(true);
        } else {
            User user = new User();
            user.setUid("empty_holder");
            Face2FaceUser face2FaceUser2 = new Face2FaceUser();
            face2FaceUser2.setUser(user);
            listMutableListOf.add(face2FaceUser2);
        }
        F2fGroupEnterUserAdapter f2fGroupEnterUserAdapter = (F2fGroupEnterUserAdapter) this.r.getValue();
        ((ArrayList) f2fGroupEnterUserAdapter.b).clear();
        ((ArrayList) f2fGroupEnterUserAdapter.b).addAll(listMutableListOf);
        f2fGroupEnterUserAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        Typeface DEFAULT;
        String subTitle;
        TextView textView;
        String title;
        TextView textView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((C1376800lp5) this.f10582t.getValue()).a = wV();
        NormalTitleBar normalTitleBar = (NormalTitleBar) this.e.getValue();
        if (normalTitleBar != null) {
            C1376660lor.LIZ(normalTitleBar);
            normalTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0loh
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view2) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view2) {
                    this.a.back();
                }
            });
            if (wV().isUiForHLG()) {
                ViewGroup.LayoutParams layoutParams = normalTitleBar.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = ScreenUtils.getStatusBarHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(normalTitleBar, marginLayoutParams);
            } else {
                normalTitleBar.getTitleView().setText("入群暗号");
            }
        }
        TextView textViewXV = xV();
        if (textViewXV != null) {
            ViewExtentionKt.LIZ(textViewXV);
            ViewExtensionFunctionsKt.onDebounceClick(500L, textViewXV, new ALambdaS502S0200000_29(this, textViewXV, 35));
        }
        RecyclerView recyclerView = (RecyclerView) this.g.getValue();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            LinearSpacingItemDecoration linearSpacingItemDecoration = new LinearSpacingItemDecoration();
            linearSpacingItemDecoration.a = UnitUtils.dp2px(1);
            recyclerView.addItemDecoration(linearSpacingItemDecoration);
            ((F2fGroupEnterUserAdapter) this.r.getValue()).c = getActivity();
            recyclerView.setAdapter((RecyclerView.Adapter) this.r.getValue());
        }
        if (wV().isUiForHLG()) {
            EnterF2fParams.HlgParamsFor2023 hlgParamsFor2023 = wV().getHlgParamsFor2023();
            if (hlgParamsFor2023 != null && (title = hlgParamsFor2023.getTitle()) != null && (textView2 = (TextView) this.l.getValue()) != null) {
                textView2.setText(title);
            }
            EnterF2fParams.HlgParamsFor2023 hlgParamsFor20232 = wV().getHlgParamsFor2023();
            if (hlgParamsFor20232 != null && (subTitle = hlgParamsFor20232.getSubTitle()) != null && (textView = (TextView) this.f10581m.getValue()) != null) {
                textView.setText(subTitle);
            }
            Context context = getContext();
            if (context == null) {
                DEFAULT = Typeface.DEFAULT;
                Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            } else {
                DEFAULT = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                if (DEFAULT == null) {
                    DEFAULT = Typeface.DEFAULT;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                }
            }
            TextView textView3 = (TextView) this.l.getValue();
            if (textView3 != null) {
                textView3.setTypeface(DEFAULT);
            }
            TextView textView4 = (TextView) this.f10581m.getValue();
            if (textView4 != null) {
                textView4.setTypeface(DEFAULT);
            }
            RelationService.INSTANCE.f2fService().f2fService();
            C1376750lp0.LIZ.LIZ((View) this.d.getValue(), (RemoteImageView) this.o.getValue(), (DuxTextView) this.l.getValue(), wV());
        }
        AV(1);
        int i = 0;
        wV().setWasThereFriends(false);
        if (wV().isWordUiForHLG()) {
            TextView textView5 = (TextView) this.q.getValue();
            if (textView5 != null) {
                RelationService.INSTANCE.f2fService().f2fService();
                C1376750lp0.LIZ.LJ(textView5, wV().getInputCommand(), wV().getInputCommandNo());
            }
        } else {
            F2fGroupCommandDisplayView f2fGroupCommandDisplayView = (F2fGroupCommandDisplayView) this.p.getValue();
            if (f2fGroupCommandDisplayView != null) {
                f2fGroupCommandDisplayView.LIZ(wV().getInputCommand().length());
            }
            String inputCommand = wV().getInputCommand();
            ArrayList arrayList = new ArrayList(inputCommand.length());
            for (int i2 = 0; i2 < inputCommand.length(); i2++) {
                arrayList.add(String.valueOf(Character.getNumericValue(inputCommand.charAt(i2))));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next;
                F2fGroupCommandDisplayView f2fGroupCommandDisplayView2 = (F2fGroupCommandDisplayView) this.p.getValue();
                if (f2fGroupCommandDisplayView2 != null) {
                    f2fGroupCommandDisplayView2.LIZIZ(i, str);
                }
                i = i3;
            }
        }
        vV(null);
        C1376640lop c1376640lop = new C1376640lop(this, wV(), new ALambdaS860S0100000_29(this, 393));
        String groupId = wV().getGroupId();
        Intrinsics.checkNotNullParameter(groupId, "<set-?>");
        c1376640lop.h = groupId;
        String inputCommand2 = wV().getInputCommand();
        Intrinsics.checkNotNullParameter(inputCommand2, "<set-?>");
        c1376640lop.i = inputCommand2;
        c1376640lop.d.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 148));
        c1376640lop.e.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 149));
        c1376640lop.f.observe(getViewLifecycleOwner(), new AObjectS142S0100000_2(this, 81));
        c1376640lop.g.observe(getViewLifecycleOwner(), new C1164104aC(new ALambdaS911S0100000_27(this, 48)));
        this.s = c1376640lop;
        F2fLocationTask f2fLocationTask = ((F2fGroupCreateLocationViewModel) this.u.getValue()).a;
        if (f2fLocationTask != null) {
            f2fLocationTask.LIZIZ();
        }
        C1376640lop c1376640lop2 = this.s;
        if (c1376640lop2 != null) {
            c1376640lop2.a.getLifecycle().addObserver(c1376640lop2);
            c1376640lop2.p = new C1376850lpA(c1376640lop2.a);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            RelationService.INSTANCE.f2fService().f2fService();
            final boolean zLIZIZ = C1376750lp0.LIZ.LIZIZ();
            onBackPressedDispatcher.addCallback(this, new OnBackPressedCallback(zLIZIZ) { // from class: X.0lR6
                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    this.LIZ.back();
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fac1.gr.ui.F2fGroupEnterFragment$initData$6", "com_ss_android_ugc_aweme_im_face2face_group_ui_F2fGroupEnterFragment$initData$6_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (wV().isNumberUiForHLG()) {
            View view2 = (View) this.g.getValue();
            if (view2 != null) {
                view2.setAlpha(0.0f);
                view2.setTranslationY(C901003Xh.LIZ(60.0f));
                view2.animate().withLayer().alpha(1.0f).translationYBy(-C901003Xh.LIZ(60.0f)).setInterpolator(new InterpolatorC699100RNp(0.25f, 1.0f, 0.25f, 1.0f)).setDuration(300L).start();
            }
        } else {
            View view3 = (View) this.j.getValue();
            if (view3 != null) {
                view3.setAlpha(0.0f);
                view3.setTranslationY(C901003Xh.LIZ(60.0f));
                view3.animate().withLayer().alpha(1.0f).translationYBy(-C901003Xh.LIZ(60.0f)).setInterpolator(new InterpolatorC699100RNp(0.25f, 1.0f, 0.25f, 1.0f)).setDuration(300L).start();
            }
        }
        TextView textViewXV2 = xV();
        if (textViewXV2 != null) {
            textViewXV2.setAlpha(0.0f);
            textViewXV2.animate().alpha(1.0f).setDuration(250L).setStartDelay(50L).start();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (wV().isWordUiForHLG()) {
            i = R.layout.__res_0x7f0d1309;
        } else if (wV().isNumberUiForHLG()) {
            i = R.layout.__res_0x7f0d1308;
        } else {
            i = R.layout.__res_0x7f0d1307;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new Runnable() { // from class: X.0loi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis;
                String first;
                String second;
                String enterFrom;
                Pair<String, String> pairPublicTaskParams;
                String string;
                Long lSafeToLong;
                F2fGroupEnterFragment f2fGroupEnterFragment = this.a;
                HashMap<String, String> extMobParams = f2fGroupEnterFragment.wV().getExtMobParams();
                if (extMobParams != null && (string = FormatExtensionKtKt.getString(extMobParams, "enter_time")) != null && (lSafeToLong = ExtKt.safeToLong(string)) != null) {
                    jCurrentTimeMillis = System.currentTimeMillis() - lSafeToLong.longValue();
                } else {
                    jCurrentTimeMillis = 0;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (jCurrentTimeMillis > 0) {
                    eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                }
                if (f2fGroupEnterFragment.wV().getGroupTaskInfo() != null) {
                    GroupTaskInfo groupTaskInfo = f2fGroupEnterFragment.wV().getGroupTaskInfo();
                    String activityId = null;
                    if (groupTaskInfo != null && (pairPublicTaskParams = groupTaskInfo.publicTaskParams()) != null) {
                        first = pairPublicTaskParams.getFirst();
                        second = pairPublicTaskParams.getSecond();
                    } else {
                        first = null;
                        second = null;
                    }
                    eventMapBuilderNewBuilder.appendParam(first, second);
                    GroupTaskInfo groupTaskInfo2 = f2fGroupEnterFragment.wV().getGroupTaskInfo();
                    if (groupTaskInfo2 != null) {
                        enterFrom = groupTaskInfo2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    GroupTaskInfo groupTaskInfo3 = f2fGroupEnterFragment.wV().getGroupTaskInfo();
                    if (groupTaskInfo3 != null) {
                        activityId = groupTaskInfo3.getActivityId();
                    }
                    eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("group_chat_password_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment", "com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment", "logGroupEnterShow", "()V", "0");
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
