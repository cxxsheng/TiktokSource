package com.ss.android.ugc.aweme.privacy.story;

import O.O;
import X.C19362310iI;
import X.C375030EgM;
import X.C375060EgP;
import X.C390930FEi;
import X.C941150aUQ;
import X.C956103hk;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.experminent.PermissionPanelPCEntranceExperiment;
import com.ss.android.ugc.aweme.privacy.model.PanelPerformanceStep;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes54.dex */
public final class StoryFriendsPermissionDialog extends BottomSheetDialogFragment {
    public static final C390930FEi Companion = new C390930FEi();
    public IUserActiveViewModel mUserActiveStatusViewModel;
    public PermissionDialogConfig permissionDialogConfig;
    public C375060EgP userSelectCombineViewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean firstLoadData = true;
    public final Lazy adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 385));

    @JvmStatic
    public static final StoryFriendsPermissionDialog show(FragmentManager fragmentManager, PermissionDialogConfig permissionDialogConfig) {
        Companion.getClass();
        return C390930FEi.LIZ(fragmentManager, permissionDialogConfig);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final boolean hasBottomEntrance() {
        if (isVideoConsumerScene() && PermissionPanelPCEntranceExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    public final StoryFriendsPermissionAdapter getAdapter() {
        return (StoryFriendsPermissionAdapter) this.adapter$delegate.getValue();
    }

    private final boolean isVideoConsumerScene() {
        PermissionDialogConfig permissionDialogConfig = this.permissionDialogConfig;
        if (permissionDialogConfig != null) {
            if (permissionDialogConfig.LJIJ == 2 || permissionDialogConfig.LJIJ == 3 || permissionDialogConfig.LJIJ == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void mobEmptyPageShow() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mate_limited_empty_page_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog", "com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog", "mobEmptyPageShow", "()V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        setPeekHeight();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
    }

    private final void initViewModel() {
        C375060EgP c375060EgP;
        IImUserActiveService userActiveStatusService;
        final PermissionDialogConfig permissionDialogConfig = this.permissionDialogConfig;
        IUserActiveViewModel iUserActiveViewModelLIZJ = null;
        if (permissionDialogConfig != null) {
            c375060EgP = (C375060EgP) ViewModelProviders.of(this, new ViewModelProvider.Factory(permissionDialogConfig) { // from class: X.0F60
                public final PermissionDialogConfig a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                {
                    Intrinsics.checkNotNullParameter(permissionDialogConfig, "permissionDialogConfig");
                    this.a = permissionDialogConfig;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new C375060EgP(this.a);
                }
            }).get(C375060EgP.class);
        } else {
            c375060EgP = null;
        }
        this.userSelectCombineViewModel = c375060EgP;
        if (this.mUserActiveStatusViewModel == null) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(getActivity(), UserActiveFetchScene.FOLLOWING_LIST_PULL);
            }
            this.mUserActiveStatusViewModel = iUserActiveViewModelLIZJ;
        }
    }

    public final void hideSoftKeyboard() {
        InputMethodManager inputMethodManager;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Object systemService = null;
        if (currentActivity != null) {
            systemService = currentActivity.getSystemService("input_method");
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            inputMethodManager.hideSoftInputFromWindow(_$_findCachedViewById(R.id.w98).getWindowToken(), 0);
        }
    }

    private final void initObservers() {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec);
        final Context context = getContext();
        recyclerView.addOnScrollListener(new C941150aUQ(context) { // from class: X.0FEj
            @Override // X.C941150aUQ, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                this.b._$_findCachedViewById(R.id.w98).clearFocus();
                this.b.hideSoftKeyboard();
            }
        });
        C375060EgP c375060EgP = this.userSelectCombineViewModel;
        if (c375060EgP != null && (mutableLiveData4 = c375060EgP.f) != null) {
            mutableLiveData4.observe(this, new C956103hk(new ALambdaS892S0100000_8(this, 346)));
        }
        C375060EgP c375060EgP2 = this.userSelectCombineViewModel;
        if (c375060EgP2 != null && (mutableLiveData3 = c375060EgP2.d) != null) {
            mutableLiveData3.observe(this, new C956103hk(new ALambdaS892S0100000_8(this, 347)));
        }
        C375060EgP c375060EgP3 = this.userSelectCombineViewModel;
        if (c375060EgP3 != null && (mutableLiveData2 = c375060EgP3.k) != null) {
            mutableLiveData2.observe(this, new C956103hk(new ALambdaS892S0100000_8(this, 348)));
        }
        C375060EgP c375060EgP4 = this.userSelectCombineViewModel;
        if (c375060EgP4 != null && (mutableLiveData = c375060EgP4.n) != null) {
            mutableLiveData.observe(this, new C956103hk(new ALambdaS885S0100000_1(this, 249)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPeekHeight() {
        /*
            r6 = this;
            android.view.View r0 = r6.getView()
            r5 = 0
            if (r0 == 0) goto L62
            android.view.ViewParent r1 = r0.getParent()
        Lb:
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L60
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L60
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
        L17:
            boolean r0 = r4 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L5d
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r4
            if (r4 == 0) goto L5e
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r1 = r4.getBehavior()
        L23:
            boolean r0 = r1 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
            if (r0 == 0) goto L2a
            r5 = r1
            com.google.android.material.bottomsheet.BottomSheetBehavior r5 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r5
        L2a:
            r2 = 4648154620097462272(0x4081900000000000, double:562.0)
            if (r5 == 0) goto L43
            boolean r0 = r6.hasBottomEntrance()
            if (r0 == 0) goto L57
            r0 = 4648154620097462272(0x4081900000000000, double:562.0)
        L3c:
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            r5.setPeekHeight(r0)
        L43:
            if (r4 == 0) goto L56
            boolean r0 = r6.hasBottomEntrance()
            if (r0 != 0) goto L50
            r2 = 4648022678702129152(0x4081180000000000, double:547.0)
        L50:
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r2)
            r4.height = r0
        L56:
            return
        L57:
            r0 = 4648022678702129152(0x4081180000000000, double:547.0)
            goto L3c
        L5d:
            r4 = r5
        L5e:
            r1 = r5
            goto L23
        L60:
            r4 = r5
            goto L17
        L62:
            r1 = r5
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog.setPeekHeight():void");
    }

    public final void initData() {
        Function1<PanelPerformanceStep, Unit> function1;
        if (this.permissionDialogConfig == null) {
            ThreadExtensionKt.postOnUiThread(new ALambdaS839S0100000_8(this, 386));
            return;
        }
        if (NetworkUtils.isNetworkAvailable(getContext())) {
            PermissionDialogConfig permissionDialogConfig = this.permissionDialogConfig;
            if (permissionDialogConfig != null && (function1 = permissionDialogConfig.LJIILL) != null) {
                function1.invoke(PanelPerformanceStep.LOAD_FRIENDS_DATA_START);
            }
            C375060EgP c375060EgP = this.userSelectCombineViewModel;
            if (c375060EgP == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(c375060EgP.b, Dispatchers.getMain(), null, new StoryFriendsPermissionViewModel$loadData$1(c375060EgP, null), 2, null);
            return;
        }
        C375060EgP c375060EgP2 = this.userSelectCombineViewModel;
        if (c375060EgP2 == null) {
            return;
        }
        c375060EgP2.c.postValue(new C375030EgM("net error"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViews() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        String str2;
        int iIntValue;
        MutableLiveData mutableLiveData;
        Integer num;
        String str3;
        int iIntValue2;
        MutableLiveData mutableLiveData2;
        Integer num2;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ccd);
        PermissionDialogConfig permissionDialogConfig = this.permissionDialogConfig;
        if (permissionDialogConfig != null && permissionDialogConfig.LJFF) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        PermissionDialogConfig permissionDialogConfig2 = this.permissionDialogConfig;
        if (permissionDialogConfig2 != null && (str3 = permissionDialogConfig2.LJI) != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.ccd);
            C375060EgP c375060EgP = this.userSelectCombineViewModel;
            if (c375060EgP != null && (mutableLiveData2 = c375060EgP.k) != null && (num2 = (Integer) mutableLiveData2.getValue()) != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            textView.setText(buildConfirmButtonText(str3, Integer.valueOf(iIntValue2)));
        }
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setAdapter(getAdapter());
        String str4 = null;
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id._32z_res_0x7f0ac2ec)).setNestedScrollingEnabled(true);
        PermissionDialogConfig permissionDialogConfig3 = this.permissionDialogConfig;
        if (permissionDialogConfig3 != null && (str2 = permissionDialogConfig3.LIZ) != null) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.o3h);
            C375060EgP c375060EgP2 = this.userSelectCombineViewModel;
            if (c375060EgP2 != null && (mutableLiveData = c375060EgP2.k) != null && (num = (Integer) mutableLiveData.getValue()) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            textView2.setText(buildTitleText(str2, null, Integer.valueOf(iIntValue)));
        }
        final View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ccd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new View.OnClickListener() { // from class: X.04sC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1275704sC.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC1275704sC r6, android.view.View r7) {
                /*
                    android.view.View r0 = r1
                    boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r0)
                    r4 = 0
                    if (r0 != 0) goto La0
                    com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog r0 = r2
                    X.0EgP r0 = r0.userSelectCombineViewModel
                    if (r0 == 0) goto L81
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.Map<java.lang.String, java.lang.Boolean> r0 = r0.h
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r2 = r0.iterator()
                L25:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L4d
                    java.lang.Object r1 = r2.next()
                    java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                    java.lang.Object r0 = r1.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L45
                    java.lang.Object r0 = r1.getKey()
                    r5.add(r0)
                    goto L25
                L45:
                    java.lang.Object r0 = r1.getKey()
                    r3.add(r0)
                    goto L25
                L4d:
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r3)
                    java.lang.Object r5 = r0.getFirst()
                    java.util.List r5 = (java.util.List) r5
                    java.lang.Object r3 = r0.getSecond()
                    java.util.List r3 = (java.util.List) r3
                    com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog r0 = r2
                    com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig r0 = r0.permissionDialogConfig
                    if (r0 == 0) goto L81
                    kotlin.jvm.functions.Function3<java.util.List<java.lang.String>, java.util.List<java.lang.String>, java.lang.Boolean, kotlin.Unit> r2 = r0.LJII
                    if (r2 == 0) goto L81
                    boolean r0 = r3.isEmpty()
                    if (r0 == 0) goto L9e
                    boolean r0 = r5.isEmpty()
                    r1 = 1
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L9e
                L76:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    r2.invoke(r5, r3, r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    if (r0 != 0) goto L98
                L81:
                    com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog r0 = r2
                    com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig r0 = r0.permissionDialogConfig
                    if (r0 == 0) goto L98
                    kotlin.jvm.functions.Function3<java.util.List<java.lang.String>, java.util.List<java.lang.String>, java.lang.Boolean, kotlin.Unit> r3 = r0.LJII
                    if (r3 == 0) goto L98
                    java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                    java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r3.invoke(r2, r1, r0)
                L98:
                    com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog r0 = r2
                    r0.dismiss()
                    goto La0
                L9e:
                    r1 = 0
                    goto L76
                La0:
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lec
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lec
                    if (r0 == 0) goto Lf8
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lec
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lec
                    if (r0 == 0) goto Lf8
                    java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lec
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lec
                    r2.<init>()     // Catch: java.lang.Exception -> Lec
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lec
                    r2.append(r0)     // Catch: java.lang.Exception -> Lec
                    java.lang.String r0 = ",2,"
                    r2.append(r0)     // Catch: java.lang.Exception -> Lec
                    java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lec
                    r2.append(r0)     // Catch: java.lang.Exception -> Lec
                    r1 = 44
                    r2.append(r1)     // Catch: java.lang.Exception -> Lec
                    if (r7 == 0) goto Ld9
                    java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lec
                    java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lec
                Ld9:
                    r2.append(r4)     // Catch: java.lang.Exception -> Lec
                    r2.append(r1)     // Catch: java.lang.Exception -> Lec
                    r2.append(r3)     // Catch: java.lang.Exception -> Lec
                    java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lec
                    X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lec
                    r0.LIZ(r1)     // Catch: java.lang.Exception -> Lec
                    return
                Lec:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.pri.sto2.StoryFriendsPermissionDialog$initViews$$inlined$setDebounceClickListener$1"
                    java.lang.String r2 = "com_ss_android_ugc_aweme_privacy_story_StoryFriendsPermissionDialog$initViews$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                Lf8:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1275704sC.LIZ(X.04sC, android.view.View):void");
            }
        });
        ((TextView) _$_findCachedViewById(R.id.w98)).addTextChangedListener(new TextWatcher() { // from class: com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog.initViews.4
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void afterTextChanged(android.text.Editable r4) {
                /*
                    r3 = this;
                    kotlin.jvm.internal.ALambdaS533S0200000_8 r2 = new kotlin.jvm.internal.ALambdaS533S0200000_8
                    com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog r1 = com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog.this
                    r0 = 56
                    r2.<init>(r1, r4, r0)
                    r0 = 200(0xc8, double:9.9E-322)
                    com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r3, r0, r2)
                    com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog r1 = com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog.this
                    r0 = 2131369184(0x7f0a1ce0, float:1.835834E38)
                    android.view.View r2 = r1._$_findCachedViewById(r0)
                    android.widget.ImageView r2 = (android.widget.ImageView) r2
                    if (r4 == 0) goto L28
                    java.lang.String r0 = r4.toString()
                    r1 = 0
                    if (r0 == 0) goto L28
                    int r0 = r0.length()
                    if (r0 != 0) goto L2a
                L28:
                    r1 = 8
                L2a:
                    r2.setVisibility(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog.AnonymousClass4.afterTextChanged(android.text.Editable):void");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 3457));
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.v4m);
        PermissionDialogConfig permissionDialogConfig4 = this.permissionDialogConfig;
        if (permissionDialogConfig4 != null && permissionDialogConfig4.LJ) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view_$_findCachedViewById3.setVisibility(i2);
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.c_x_res_0x7f0a19ab);
        PermissionDialogConfig permissionDialogConfig5 = this.permissionDialogConfig;
        if (permissionDialogConfig5 != null && permissionDialogConfig5.LIZLLL) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        view_$_findCachedViewById4.setVisibility(i3);
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.yqj);
        PermissionDialogConfig permissionDialogConfig6 = this.permissionDialogConfig;
        if (permissionDialogConfig6 != null && permissionDialogConfig6.LIZLLL) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        view_$_findCachedViewById5.setVisibility(i4);
        PermissionDialogConfig permissionDialogConfig7 = this.permissionDialogConfig;
        if (permissionDialogConfig7 != null) {
            str = permissionDialogConfig7.LIZIZ;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            _$_findCachedViewById(R.id.s2b).setVisibility(0);
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.s2b);
            PermissionDialogConfig permissionDialogConfig8 = this.permissionDialogConfig;
            if (permissionDialogConfig8 != null) {
                str4 = permissionDialogConfig8.LIZIZ;
            }
            textView3.setText(str4);
        } else {
            _$_findCachedViewById(R.id.s2b).setVisibility(8);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id._320_res_0x7f0ac2ed);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LJFF("当前可选列表为空");
        builder.LIZJ("暂时无法勾选");
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3458));
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.LJFF("搜索结果为空");
        builder2.LIZJ("没有找到相关内容");
        builderCreateDefaultBuilder.LJI(builder2.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dtd), new ACListenerS40S0100000_2(this, 3459));
    }

    public final void setPermissionDialogConfig(PermissionDialogConfig permissionDialogConfig) {
        this.permissionDialogConfig = permissionDialogConfig;
        setPeekHeight();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1204e0);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IUserActiveViewModel iUserActiveViewModel = this.mUserActiveStatusViewModel;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        String string;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById.getContext();
            if (context == null || (string = context.getString(R.string.__res_0x7f11864c)) == null) {
                Context context2 = viewFindViewById.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f11864c);
                } else {
                    string = null;
                }
            }
            viewFindViewById.setContentDescription(string);
            viewFindViewById.setImportantForAccessibility(1);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    public final String buildConfirmButtonText(String str, Integer num) {
        int iIntValue;
        Object[] objArr = new Object[1];
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        objArr[0] = Integer.valueOf(iIntValue);
        String str2 = String.format(str, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewModel();
        initObservers();
        initData();
        initViews();
    }

    public final void mobFriendsLoadState(String str, boolean z) {
        String str2;
        Map<? extends String, ? extends String> linkedHashMap;
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            return;
        }
        if (str == null) {
            if (!z) {
                return;
            } else {
                str2 = "afd_select_user_list_empty_page_show";
            }
        } else {
            str2 = "afd_select_user_list_error_page_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PermissionDialogConfig permissionDialogConfig = this.permissionDialogConfig;
        if (permissionDialogConfig == null || (linkedHashMap = permissionDialogConfig.LJIIZILJ) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        eventMapBuilderNewBuilder.appendParam(linkedHashMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog", "com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog", "mobFriendsLoadState", "(Ljava/lang/String;Z)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d103f, viewGroup, false);
    }

    public final String buildTitleText(String str, String str2, Integer num) {
        String str3;
        int iIntValue;
        new StringBuilder();
        if (str2 != null) {
            Object[] objArr = new Object[1];
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            objArr[0] = Integer.valueOf(iIntValue);
            str3 = String.format(str2, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        } else {
            str3 = "";
        }
        return O.C(str, str3);
    }
}
