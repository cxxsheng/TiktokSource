package com.ss.android.ugc.aweme.face2face.v2;

import X.C0K58;
import X.C0W6H;
import X.C1355310lGQ;
import X.C1362140lRR;
import X.C1381410lwW;
import X.C1383170lzM;
import X.C505440JlD;
import X.C548770LXk;
import X.C848003Cx;
import X.C906603Zl;
import X.C988403mx;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.F2fMob;
import com.ss.android.ugc.aweme.face2face.experiment.F2fDiceEntranceExp;
import com.ss.android.ugc.aweme.face2face.experiment.F2fEmptyTextOptExp;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.PageState;
import com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2fOnboardingGuideDialog;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS173S0101000_29;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS55S0301000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class F2FFragmentV2 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int y = 0;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9723m;
    public int n;
    public int o;
    public float p;
    public String q;
    public PageState r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9724t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/v2/F2FFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "F2FFragmentV2";
    }

    public final F2FUserViewModel getVm() {
        return (F2FUserViewModel) this.v.getValue();
    }

    public final C988403mx uV() {
        return (C988403mx) this.l.getValue();
    }

    public final TextView vV() {
        return (TextView) this.j.getValue();
    }

    public final LottieAnimationView wV() {
        return (LottieAnimationView) this.c.getValue();
    }

    public final TextView xV() {
        return (TextView) this.e.getValue();
    }

    public F2FFragmentV2() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 167));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 168));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 169));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 247));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 246));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 245));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 166));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 164));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 165));
        this.r = PageState.LOADING;
        this.s = true;
        this.f9724t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 286));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 248));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 249));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 87));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 287));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIMCloseEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.q;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(IMProxy.get().getConversationService().LJIJJLI(event.getSessionId()), this.q)) {
            getVm().bl1();
            this.q = "";
        }
    }

    public final void AV(List<? extends Face2FaceUser> list) {
        String uid;
        String uid2;
        TextView textViewXV;
        int i = 0;
        if ((!list.isEmpty()) && (textViewXV = xV()) != null) {
            String strLIZJ = C0W6H.LIZIZ().LIZJ();
            if (strLIZJ == null || strLIZJ.length() <= 0) {
                strLIZJ = "已发现 %d 人，持续发现中";
            }
            String str = String.format(strLIZJ, Arrays.copyOf(new Object[]{Integer.valueOf(list.size())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textViewXV.setText(str);
        }
        F2FUserViewModel vm = getVm();
        User userCl1 = vm.cl1();
        List<? extends Face2FaceUser> list2 = vm.e;
        if ((true ^ list2.isEmpty()) && userCl1 != null && !Intrinsics.areEqual(userCl1, vm.f)) {
            Iterator<? extends Face2FaceUser> it = list2.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                User user = it.next().user;
                if (user != null) {
                    uid2 = user.getUid();
                } else {
                    uid2 = null;
                }
                if (Intrinsics.areEqual(uid2, userCl1.getUid())) {
                    if (i2 >= 0) {
                        i = i2;
                    }
                } else {
                    i2++;
                }
            }
        }
        C988403mx c988403mxUV = uV();
        ALambdaS173S0101000_29 aLambdaS173S0101000_29 = new ALambdaS173S0101000_29(i, this, 2);
        c988403mxUV.getClass();
        c988403mxUV.f = c988403mxUV.d.size();
        Set<String> set = c988403mxUV.e;
        List<? extends Face2FaceUser> list3 = c988403mxUV.d;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            User user2 = ((Face2FaceUser) it2.next()).user;
            if (user2 != null && (uid = user2.getUid()) != null) {
                arrayList.add(uid);
            }
        }
        set.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new F2FAdapter$doAnimate$1(c988403mxUV, c988403mxUV.d, list, new ALambdaS55S0301000_1((Function0) aLambdaS173S0101000_29, (Function0<Unit>) c988403mxUV, (C988403mx) list, (List<? extends Face2FaceUser>) i, 1), null), 2, null);
    }

    public final void zV(Function1 function1, boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112cae);
            String strLJ = C0W6H.LIZIZ().LJ();
            if (strLJ == null || strLJ.length() <= 0) {
                strLJ = "开启后，面对面和身边的抖音朋友分享或接收视频";
            }
            new C1383170lzM(activity, string, strLJ, function1, z).LIZIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        boolean z = true;
        C1381410lwW.LIZLLL(true);
        EventBusWrapper.safeRegisterOnCreate(this, this);
        C548770LXk.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ALambdaS885S0100000_1(this, 102));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ALambdaS886S0100000_2(this, 206));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v30);
        String strLJII = C0W6H.LIZIZ().LJII();
        if (strLJII == null || strLJII.length() <= 0) {
            strLJII = "获取地理位置授权";
        }
        textView2.setText(strLJII);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        if (textView3 != null) {
            String strLJIILLIIL = C0W6H.LIZIZ().LJIILLIIL();
            if (strLJIILLIIL == null || strLJIILLIIL.length() <= 0) {
                strLJIILLIIL = "面对面分享";
            }
            textView3.setText(strLJIILLIIL);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v3y);
        String strLJI = C0W6H.LIZIZ().LJI();
        if (strLJI == null || strLJI.length() <= 0) {
            strLJI = "打开位置授权，面对面和身边的抖音朋友分享或接收视频";
        }
        textView4.setText(strLJI);
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v3x);
        String strLJFF = C0W6H.LIZIZ().LJFF();
        if (strLJFF == null || strLJFF.length() <= 0) {
            strLJFF = "打开位置授权";
        }
        textView5.setText(strLJFF);
        Intrinsics.checkNotNull(textView5);
        ViewExtensionFunctionsKt.onDebounceClick(500L, textView5, new ALambdaS913S0100000_29(this, 310));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ALambdaS910S0100000_26(this, 112));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ALambdaS913S0100000_29(this, 311));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "f2f");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_face_to_face_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2", "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2", "initView", "(Landroid/view/View;)V", "0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.um);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ALambdaS922S0100000_38(this, 276));
        if (((Boolean) F2fDiceEntranceExp.LIZ.getValue()).booleanValue()) {
            final C505440JlD c505440JlD = (C505440JlD) this.w.getValue();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            c505440JlD.getClass();
            c505440JlD.a = fragmentActivityRequireActivity;
            c505440JlD.b = (C848003Cx) new ViewModelProvider(fragmentActivityRequireActivity).get(C848003Cx.class);
            c505440JlD.c = C0K58.LIZ(fragmentActivityRequireActivity, fragmentActivityRequireActivity);
            FragmentActivity fragmentActivity = c505440JlD.a;
            if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0JlF
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onLifeDestroy();
                        } else if (event == Lifecycle.Event.ON_CREATE) {
                            onLifeCreate();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onLifeDestroy() {
                        c505440JlD.e = true;
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                    public final void onLifeCreate() {
                        FragmentActivity fragmentActivity2;
                        C0GCY c0gcy;
                        C848003Cx c848003Cx;
                        C505440JlD c505440JlD2 = c505440JlD;
                        c505440JlD2.getClass();
                        if (((Boolean) F2fDiceEntranceExp.LIZ.getValue()).booleanValue() && (fragmentActivity2 = c505440JlD2.a) != null && (c0gcy = c505440JlD2.c) != null && (c848003Cx = c505440JlD2.b) != null) {
                            RelationLog.i("F2fOnboardingGuideVM", "start fetch effect plugin");
                            c848003Cx.Yk1();
                            c848003Cx.a.observe(fragmentActivity2, new C505400Jl9(new ALambdaS485S0200000_12(c505440JlD2, c0gcy, 101)));
                        }
                    }
                });
            }
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tk)) != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ALambdaS896S0100000_12(this, 312));
                IMExtKt.LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            View view3 = getView();
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.um)) != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View view4 = getView();
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.tq)) != null) {
                layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        if (((Boolean) F2fEmptyTextOptExp.LIZ.getValue()).booleanValue() && (textView = (TextView) this.d.getValue()) != null) {
            IMExtKt.LJJ(textView);
            String strLIZIZ = C0W6H.LIZIZ().LIZIZ();
            if (strLIZIZ == null || strLIZIZ.length() <= 0) {
                strLIZIZ = "和朋友抖一抖\n找到彼此分享视频";
            }
            textView.setText(strLIZIZ);
        }
        C906603Zl.LIZIZ.adaptLoadingAnimation(getContext(), wV());
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new F2FFragmentV2$observePageState$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new F2FFragmentV2$observeCurrentUser$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new F2FFragmentV2$observeAllUser$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), null, null, new F2FFragmentV2$observeReceivingState$1(this, null), 3, null);
        final F2FUserViewModel vm = getVm();
        final FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        vm.getClass();
        fragmentActivityRequireActivity2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0lQ3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                if (!companion.isLocationEnabled()) {
                    PageState value = vm.k.getValue();
                    PageState pageState = PageState.NO_PERMISSION;
                    if (value != pageState) {
                        F2FUserViewModel f2FUserViewModel = vm;
                        f2FUserViewModel.al1(f2FUserViewModel.k, pageState);
                        f2FUserViewModel.gl1();
                        return;
                    }
                }
                if (!companion.isLocationEnabled() || vm.k.getValue() != PageState.NO_PERMISSION) {
                    return;
                }
                vm.hl1(fragmentActivityRequireActivity2);
                vm.dl1();
            }
        });
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0lQ4
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z2) {
                    if (z2) {
                        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                        if (!companion.isLocationEnabled()) {
                            PageState value = vm.k.getValue();
                            PageState pageState = PageState.NO_PERMISSION;
                            if (value != pageState) {
                                F2FUserViewModel f2FUserViewModel = vm;
                                f2FUserViewModel.al1(f2FUserViewModel.k, pageState);
                                f2FUserViewModel.gl1();
                                return;
                            }
                        }
                        if (!companion.isLocationEnabled() || vm.k.getValue() != PageState.NO_PERMISSION) {
                            return;
                        }
                        vm.hl1(fragmentActivityRequireActivity2);
                        vm.dl1();
                    }
                }
            });
        }
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            vm.al1(vm.k, PageState.NO_PERMISSION);
            vm.gl1();
            z = false;
            zV(new ALambdaS913S0100000_29(this, 312), false);
        } else {
            C1362140lRR c1362140lRR = F2fOnboardingGuideDialog.Companion;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            C1355310lGQ c1355310lGQ = (C1355310lGQ) this.x.getValue();
            c1362140lRR.getClass();
            C1362140lRR.LIZ(childFragmentManager, c1355310lGQ);
            getVm().hl1(this);
            getVm().dl1();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", (String) this.k.getValue());
        eventMapBuilderNewBuilder.appendParam("enter_method", F2fMob.LIZ.get(Integer.valueOf(((Number) this.f9724t.getValue()).intValue())));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("authorized", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_f2f_video_share", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2", "com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d128a, viewGroup, false);
    }
}
