package com.ss.android.ugc.aweme.mix.publish;

import X.AnonymousClass0958;
import X.C090O;
import X.C090Q;
import X.C094Z;
import X.C1225040hsJ;
import X.C1700060uET;
import X.C20840716aA;
import X.C20842916aW;
import X.C20843216aZ;
import X.C553640Lgl;
import X.InterfaceC20843616ad;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.CollectionListFragment;
import com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog;
import com.ss.android.ugc.aweme.mix.publish.ui.CollectionListViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class JxBatchCollectionListDialog extends BottomSheetDialogFragment {
    public static final C20843216aZ Companion = new Object() { // from class: X.16aZ
    };
    public static int collapsedMargin;
    public static int createCompilationBtnHeight;
    public static int expandedHeight;
    public Function4<? super List<String>, ? super List<String>, ? super MixStruct, ? super Boolean, Unit> addCompilationCallback;
    public AddCompilationViewModel addCompilationViewModel;
    public LinearLayout bottomCreateMixBar;
    public FrameLayout collectionListContainer;
    public CollectionListFragment collectionListFragment;
    public DuxButton createCompilationBtn;
    public RelativeLayout.LayoutParams createCompilationBtnLP;
    public BottomSheetBehavior<View> duxBottomSheetBehavior;
    public String enterFrom;
    public Map<String, String> extraMap;
    public C1700060uET feedBottomBarVM;
    public Function0<Unit> startRequestCallback;
    public List<? extends Aweme> awemeList = CollectionsKt__CollectionsKt.emptyList();
    public C20842916aW listener = new InterfaceC20843616ad() { // from class: X.16aW
        @Override // X.InterfaceC20843616ad
        public final void LIZ(View view, MixStruct mix, boolean z) {
            NextLiveData<Unit> nextLiveData;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mix, "mix");
            String str = this.LIZ.enterFrom;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = mix.mixId;
            if (str3 != null) {
                str2 = str3;
            }
            C20840716aA.LIZJ(str, str2);
            if (!z) {
                AddCompilationViewModel addCompilationViewModel = this.LIZ.addCompilationViewModel;
                if (addCompilationViewModel != null && (nextLiveData = addCompilationViewModel.h) != null) {
                    nextLiveData.setValue(Unit.INSTANCE);
                }
                JxBatchCollectionListDialog jxBatchCollectionListDialog = this.LIZ;
                jxBatchCollectionListDialog.addOrMoveMix(jxBatchCollectionListDialog.awemeList, mix);
                this.LIZ.dismissAllowingStateLoss();
            }
        }
    };

    private final boolean enableCreateCompilationInPublish() {
        return false;
    }

    private final boolean isFromAppPanelOneKeyAddMix(String str) {
        return true;
    }

    private final void initFragment() {
        showListFragment();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final void initViewModel() {
        AddCompilationViewModel addCompilationViewModel;
        FragmentActivity activity = getActivity();
        C1700060uET c1700060uET = null;
        if (activity != null) {
            addCompilationViewModel = (AddCompilationViewModel) ViewModelProviders.of(activity).get(AddCompilationViewModel.class);
        } else {
            addCompilationViewModel = null;
        }
        this.addCompilationViewModel = addCompilationViewModel;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            c1700060uET = (C1700060uET) ViewModelProviders.of(activity2).get(C1700060uET.class);
        }
        this.feedBottomBarVM = c1700060uET;
    }

    private final void showListFragment() {
        CollectionListFragment collectionListFragment;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("jx_collection_list_fragment");
        if (!(fragmentFindFragmentByTag instanceof CollectionListFragment) || (collectionListFragment = (CollectionListFragment) fragmentFindFragmentByTag) == null) {
            C20842916aW listener = this.listener;
            String str = this.enterFrom;
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) this.awemeList);
            Intrinsics.checkNotNullParameter(listener, "listener");
            collectionListFragment = new CollectionListFragment();
            collectionListFragment.d = listener;
            collectionListFragment.c = str;
            collectionListFragment.h = aweme;
            collectionListFragment.j = true;
            collectionListFragment.setArguments(new Bundle());
        }
        this.collectionListFragment = collectionListFragment;
        showOrReplaceFragment(collectionListFragment, "jx_collection_list_fragment");
    }

    public final void clickCreateCompilationBtn() {
        String str;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        Context context = getContext();
        if (context != null) {
            String str2 = this.enterFrom;
            boolean z = true;
            if (str2 != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJ(str2, mapEmptyMap, true);
            }
            AddCompilationViewModel addCompilationViewModel = this.addCompilationViewModel;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && ((ArrayList) listNl1).size() != 0) {
                z = false;
            }
            List<? extends Aweme> list = this.awemeList;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid != null) {
                    arrayList.add(aid);
                }
            }
            String strLIZ = AnonymousClass0958.LIZ(AnonymousClass0958.LIZ(AnonymousClass0958.LIZ("https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?route=create&hide_nav_bar=1&create_source=5", "group_id", URLEncoder.encode(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "UTF-8")), "user_id", AccountProxyService.userService().getCurUserId()), "enter_from", this.enterFrom);
            if (z) {
                str = "default";
            } else {
                str = "click_create_btn";
            }
            SmartRouter.buildRoute(context, AnonymousClass0958.LIZ(AnonymousClass0958.LIZ(AnonymousClass0958.LIZ(strLIZ, "enter_method", str), "create_source", "4"), "create_type", "build")).open();
        }
    }

    public final void onBottomBarClick() {
        String str;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        Context context = getContext();
        if (context != null) {
            String str2 = this.enterFrom;
            boolean z = true;
            if (str2 != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJ(str2, mapEmptyMap, true);
            }
            AddCompilationViewModel addCompilationViewModel = this.addCompilationViewModel;
            if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && ((ArrayList) listNl1).size() != 0) {
                z = false;
            }
            List<? extends Aweme> list = this.awemeList;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid != null) {
                    arrayList.add(aid);
                }
            }
            String strLIZ = AnonymousClass0958.LIZ(AnonymousClass0958.LIZ(AnonymousClass0958.LIZ("https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?route=create&hide_nav_bar=1&create_source=5", "group_id", URLEncoder.encode(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "UTF-8")), "user_id", AccountProxyService.userService().getCurUserId()), "enter_from", this.enterFrom);
            if (z) {
                str = "default";
            } else {
                str = "click_create_btn";
            }
            SmartRouter.buildRoute(context, AnonymousClass0958.LIZ(AnonymousClass0958.LIZ(AnonymousClass0958.LIZ(strLIZ, "enter_method", str), "create_source", "8"), "create_type", "build")).open();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.google.android.material.bottomsheet.BottomSheetBehavior] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStart() {
        /*
            r12 = this;
            r8 = r12
            super.onStart()
            android.content.res.Resources r0 = r8.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r6 = r0.heightPixels
            android.app.Dialog r1 = r8.getDialog()
            r4 = 0
            if (r1 == 0) goto Le8
            r0 = 2131370403(0x7f0a21a3, float:1.8360812E38)
            android.view.View r5 = r1.findViewById(r0)
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            boolean r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L2c
            r4 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r4
        L2c:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            boolean r7 = r8.enableCreateCompilationInPublish()
            double r0 = (double) r6
            r2 = 4603579539098121011(0x3fe3333333333333, double:0.6)
            double r0 = r0 * r2
            int r9 = (int) r0
            r1 = 1
            if (r7 == 0) goto Ldb
            com.bytedance.dux.panel.BottomSheetBehavior r0 = new com.bytedance.dux.panel.BottomSheetBehavior
            r0.<init>()
            r0.l = r1
            r0.setPeekHeight(r9)
            r8.duxBottomSheetBehavior = r0
            if (r4 == 0) goto L51
            r4.setBehavior(r0)
        L51:
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            r0.height = r9
            java.lang.String r0 = r8.enterFrom
            boolean r0 = r8.isFromAppPanelOneKeyAddMix(r0)
            if (r0 == 0) goto Lbc
            java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r8.awemeList
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L9e
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9e
        L6e:
            android.widget.LinearLayout r0 = r8.bottomCreateMixBar
            if (r0 == 0) goto L75
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
        L75:
            android.widget.FrameLayout r2 = r8.collectionListContainer
            if (r2 == 0) goto L8f
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            r0 = 72
            int r0 = X.C1501905na.LIZIZ(r0)
            r1.bottomMargin = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        L8f:
            if (r7 == 0) goto L9d
            com.bytedance.dux.panel.BottomSheetBehavior<android.view.View> r1 = r8.duxBottomSheetBehavior
            if (r1 == 0) goto L9d
            X.16aV r0 = new X.16aV
            r0.<init>()
            r1.LJFF(r0)
        L9d:
            return
        L9e:
            java.util.Iterator r1 = r1.iterator()
        La2:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.getMixInfo()
            if (r0 == 0) goto La2
            android.widget.LinearLayout r0 = r8.bottomCreateMixBar
            if (r0 == 0) goto L8f
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
            goto L8f
        Lbc:
            android.widget.LinearLayout r0 = r8.bottomCreateMixBar
            if (r0 == 0) goto Lc3
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        Lc3:
            androidx.fragment.app.FragmentActivity r1 = r8.getActivity()
            if (r1 == 0) goto L8f
            com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel r0 = r8.addCompilationViewModel
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Boolean> r0 = r0.i
            if (r0 == 0) goto L8f
            Y.AObjectS0S0312000_42 r4 = new Y.AObjectS0S0312000_42
            r11 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            X.C979103lS.LIZ(r0, r1, r4)
            goto L8f
        Ldb:
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.from(r5)
            r10.element = r0
            if (r0 == 0) goto L51
            r0.setPeekHeight(r9)
            goto L51
        Le8:
            r5 = r4
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog.onStart():void");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1206f5);
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        boolean z = CollectionListViewHolder.n;
        CollectionListViewHolder.n = false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1", f = "JxBatchCollectionListDialog.kt", i = {0}, l = {320, 330, 336, 337, 341}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $mixId;
        public final /* synthetic */ List<Triple<Aweme, String, Boolean>> $validAwemes;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends Triple<? extends Aweme, String, Boolean>> list, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$validAwemes = list;
            this.$mixId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = JxBatchCollectionListDialog.this.new AnonymousClass1(this.$validAwemes, this.$mixId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1$1", f = "JxBatchCollectionListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ JxBatchCollectionListDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03271(JxBatchCollectionListDialog jxBatchCollectionListDialog, Continuation<? super C03271> continuation) {
                super(2, continuation);
                this.this$0 = jxBatchCollectionListDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03271(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function0<Unit> function0 = this.this$0.startRequestCallback;
                    if (function0 != null) {
                        function0.invoke();
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1$2", f = "JxBatchCollectionListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C090O $result;
            public int label;
            public final /* synthetic */ JxBatchCollectionListDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(JxBatchCollectionListDialog jxBatchCollectionListDialog, C090O c090o, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = jxBatchCollectionListDialog;
                this.$result = c090o;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$result, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function4<? super List<String>, ? super List<String>, ? super MixStruct, ? super Boolean, Unit> function4 = this.this$0.addCompilationCallback;
                    if (function4 != null) {
                        C090O c090o = this.$result;
                        function4.invoke(c090o.LIZ, c090o.LIZIZ, c090o.LIZJ, Boxing.boxBoolean(true));
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1$3", f = "JxBatchCollectionListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ List<Triple<Aweme, String, Boolean>> $validAwemes;
            public int label;
            public final /* synthetic */ JxBatchCollectionListDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass3(JxBatchCollectionListDialog jxBatchCollectionListDialog, List<? extends Triple<? extends Aweme, String, Boolean>> list, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = jxBatchCollectionListDialog;
                this.$validAwemes = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$validAwemes, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function4<? super List<String>, ? super List<String>, ? super MixStruct, ? super Boolean, Unit> function4 = this.this$0.addCompilationCallback;
                    if (function4 == null) {
                        return null;
                    }
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    List<Triple<Aweme, String, Boolean>> list = this.$validAwemes;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Triple) it.next()).getSecond());
                    }
                    function4.invoke(listEmptyList, arrayList, null, Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 233
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void initViews(View view) {
        if (isFromAppPanelOneKeyAddMix(this.enterFrom)) {
            this.collectionListContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5p);
            this.bottomCreateMixBar = linearLayout;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 3165));
            }
            String str = this.enterFrom;
            if (str != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJI(str, mapEmptyMap, true);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (enableCreateCompilationInPublish()) {
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16aY
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    JxBatchCollectionListDialog jxBatchCollectionListDialog = this.a;
                    Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                    jxBatchCollectionListDialog.initCreateCompilationBtn((BottomSheetDialog) dialogInterface);
                }
            });
            return dialogOnCreateDialog;
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16aX
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                View view;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                CollectionListFragment collectionListFragment = this.a.collectionListFragment;
                if (collectionListFragment != null && (view = collectionListFragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6x)) != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = 0;
                        marginLayoutParams2 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
                }
            }
        });
        return dialogOnCreateDialog;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C1225040hsJ event) {
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = event.LIZIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("eventName");
        } else {
            strOptString = null;
        }
        if (!TextUtils.equals(strOptString, "create_mix_in_batch_success")) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C2432751(event, this, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1", f = "JxBatchCollectionListDialog.kt", i = {1}, l = {440, 441, 448}, m = "invokeSuspend", n = {"mixInfo"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2432751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1225040hsJ $event;
        public Object L$0;
        public int label;
        public final /* synthetic */ JxBatchCollectionListDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432751(C1225040hsJ c1225040hsJ, JxBatchCollectionListDialog jxBatchCollectionListDialog, Continuation<? super C2432751> continuation) {
            super(2, continuation);
            this.$event = c1225040hsJ;
            this.this$0 = jxBatchCollectionListDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432751(this.$event, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$1", f = "JxBatchCollectionListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ MixStruct $mixInfo;
            public int label;
            public final /* synthetic */ JxBatchCollectionListDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03281(JxBatchCollectionListDialog jxBatchCollectionListDialog, MixStruct mixStruct, Continuation<? super C03281> continuation) {
                super(2, continuation);
                this.this$0 = jxBatchCollectionListDialog;
                this.$mixInfo = mixStruct;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03281(this.this$0, this.$mixInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C1700060uET c1700060uET;
                QLiveData<C090Q> qLiveData;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    JxBatchCollectionListDialog jxBatchCollectionListDialog = this.this$0;
                    List<? extends Aweme> list = jxBatchCollectionListDialog.awemeList;
                    MixStruct mixStruct = this.$mixInfo;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String aid = ((Aweme) it.next()).getAid();
                        if (aid != null && (c1700060uET = jxBatchCollectionListDialog.feedBottomBarVM) != null && (qLiveData = c1700060uET.c) != null) {
                            qLiveData.postValue(new C090Q(mixStruct, aid));
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$2", f = "JxBatchCollectionListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ MixStruct $mixInfo;
            public int label;
            public final /* synthetic */ JxBatchCollectionListDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(JxBatchCollectionListDialog jxBatchCollectionListDialog, MixStruct mixStruct, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = jxBatchCollectionListDialog;
                this.$mixInfo = mixStruct;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$mixInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    JxBatchCollectionListDialog jxBatchCollectionListDialog = this.this$0;
                    Function4<? super List<String>, ? super List<String>, ? super MixStruct, ? super Boolean, Unit> function4 = jxBatchCollectionListDialog.addCompilationCallback;
                    if (function4 != null) {
                        List<? extends Aweme> list = jxBatchCollectionListDialog.awemeList;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            String aid = ((Aweme) it.next()).getAid();
                            if (aid != null) {
                                arrayList.add(aid);
                            }
                        }
                        function4.invoke(arrayList, CollectionsKt__CollectionsKt.emptyList(), this.$mixInfo, Boxing.boxBoolean(false));
                    }
                    this.this$0.dismissAllowingStateLoss();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                r6 = 3
                r7 = 2
                r2 = 1
                r4 = 0
                if (r0 == 0) goto L18
                if (r0 == r2) goto L44
                if (r0 == r7) goto L62
                if (r0 != r6) goto L7f
                kotlin.ResultKt.throwOnFailure(r9)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r9)
                X.0hsJ r0 = r8.$event
                org.json.JSONObject r1 = r0.LIZIZ
                if (r1 == 0) goto L8a
                java.lang.String r0 = "data"
                org.json.JSONObject r1 = r1.optJSONObject(r0)
                if (r1 == 0) goto L8a
                java.lang.String r0 = "mix_id"
                java.lang.String r1 = r1.optString(r0)
                if (r1 == 0) goto L8a
                com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog r0 = r8.this$0
                com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel r0 = r0.addCompilationViewModel
                if (r0 == 0) goto L87
                com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow r0 = r0.g
                if (r0 == 0) goto L87
                r8.label = r2
                java.lang.Object r9 = r0.Fl1(r1, r8)
                if (r9 != r5) goto L47
                return r5
            L44:
                kotlin.ResultKt.throwOnFailure(r9)
            L47:
                r3 = r9
                com.ss.android.ugc.aweme.feed.model.MixStruct r3 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r3
                if (r3 == 0) goto L87
                kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
                com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$1 r1 = new com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$1
                com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog r0 = r8.this$0
                r1.<init>(r0, r3, r4)
                r8.L$0 = r3
                r8.label = r7
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r8)
                if (r0 != r5) goto L69
                return r5
            L62:
                java.lang.Object r3 = r8.L$0
                com.ss.android.ugc.aweme.feed.model.MixStruct r3 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r3
                kotlin.ResultKt.throwOnFailure(r9)
            L69:
                kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
                com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$2 r1 = new com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$onJsBroadCastEvent$1$2
                com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog r0 = r8.this$0
                r1.<init>(r0, r3, r4)
                r8.L$0 = r4
                r8.label = r6
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r8)
                if (r0 != r5) goto L15
                return r5
            L7f:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L87:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L8a:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog.C2432751.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void initCreateCompilationBtn(BottomSheetDialog bottomSheetDialog) {
        View viewFindViewById;
        CollectionListFragment collectionListFragment;
        View view;
        DuxButton duxButton;
        ViewGroup.LayoutParams layoutParams;
        int peekHeight;
        if (bottomSheetDialog != null && (viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu)) != null && (collectionListFragment = this.collectionListFragment) != null && (view = collectionListFragment.getView()) != null && (duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cgw)) != null) {
            this.createCompilationBtn = duxButton;
            C094Z.LIZLLL(duxButton, 15.0f, 1.15f, 1.3f);
            DuxButton duxButton2 = this.createCompilationBtn;
            int height = 0;
            if (duxButton2 != null) {
                duxButton2.setVisibility(0);
            }
            DuxButton duxButton3 = this.createCompilationBtn;
            if (duxButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS40S0100000_2(this, 3164));
            }
            DuxButton duxButton4 = this.createCompilationBtn;
            RelativeLayout.LayoutParams layoutParams2 = null;
            if (duxButton4 != null) {
                layoutParams = duxButton4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            }
            this.createCompilationBtnLP = layoutParams2;
            if (layoutParams2 != null) {
                height = layoutParams2.height;
            } else {
                DuxButton duxButton5 = this.createCompilationBtn;
                if (duxButton5 != null) {
                    height = duxButton5.getHeight();
                }
            }
            createCompilationBtnHeight = height + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            expandedHeight = viewFindViewById.getLayoutParams().height;
            if (enableCreateCompilationInPublish()) {
                BottomSheetBehavior<View> bottomSheetBehavior = this.duxBottomSheetBehavior;
                if (bottomSheetBehavior != null) {
                    if (bottomSheetBehavior.f) {
                        peekHeight = -1;
                    } else {
                        peekHeight = bottomSheetBehavior.e;
                    }
                } else {
                    AhaUtil.Companion.getClass();
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById.getContext(), "getContext(...)");
                    peekHeight = (int) (C553640Lgl.LIZ(r1) * 0.6d);
                }
            } else {
                peekHeight = com.google.android.material.bottomsheet.BottomSheetBehavior.from(viewFindViewById).getPeekHeight();
            }
            int i = peekHeight - createCompilationBtnHeight;
            collapsedMargin = i;
            RelativeLayout.LayoutParams layoutParams3 = this.createCompilationBtnLP;
            if (layoutParams3 != null) {
                layoutParams3.topMargin = i;
            }
            DuxButton duxButton6 = this.createCompilationBtn;
            if (duxButton6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton6, layoutParams3);
            }
            String str = this.enterFrom;
            if (str != null) {
                Map<String, String> mapEmptyMap = this.extraMap;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C20840716aA.LJI(str, mapEmptyMap, true);
            }
        }
    }

    private final void hideFragment(FragmentTransaction fragmentTransaction, Fragment fragment) {
        if (fragment != null) {
            fragmentTransaction.hide(fragment);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewModel();
        initFragment();
        initViews(view);
    }

    private final void showOrReplaceFragment(Fragment fragment, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (Intrinsics.areEqual(str, "jx_collection_list_fragment")) {
            if (fragment.isAdded()) {
                fragmentTransactionBeginTransaction.show(fragment);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.hkp, fragment, str);
            }
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public final void addOrMoveMix(List<? extends Aweme> list, MixStruct mixStruct) {
        User curUser;
        LifecycleCoroutineScope lifecycleScope;
        boolean z;
        String str = mixStruct.mixId;
        if (str == null || (curUser = AccountProxyService.userService().getCurUser()) == null || curUser.getMixCount() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : list) {
            String aid = aweme.getAid();
            if (aid != null) {
                if (aweme.getMixInfo() == null) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new Triple(aweme, aid, Boolean.valueOf(z)));
            }
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(activity)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AnonymousClass1(arrayList, str, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a0e, viewGroup, false);
    }

    @JvmStatic
    public static final JxBatchCollectionListDialog show(FragmentManager fragmentManager, String enterFrom, List<? extends Aweme> awemeList, Map<String, String> map, Function0<Unit> startRequestCallback, Function4<? super List<String>, ? super List<String>, ? super MixStruct, ? super Boolean, Unit> callback) {
        JxBatchCollectionListDialog jxBatchCollectionListDialog;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(startRequestCallback, "startRequestCallback");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("JxBatchCollListDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof JxBatchCollectionListDialog) || (jxBatchCollectionListDialog = (JxBatchCollectionListDialog) fragmentFindFragmentByTag) == null) {
            jxBatchCollectionListDialog = new JxBatchCollectionListDialog();
            jxBatchCollectionListDialog.enterFrom = enterFrom;
            jxBatchCollectionListDialog.awemeList = awemeList;
            jxBatchCollectionListDialog.extraMap = map;
        }
        jxBatchCollectionListDialog.addCompilationCallback = callback;
        jxBatchCollectionListDialog.startRequestCallback = startRequestCallback;
        try {
            if (!jxBatchCollectionListDialog.isAdded() && fragmentManager != null) {
                C20840716aA.LIZLLL(enterFrom);
                jxBatchCollectionListDialog.show(fragmentManager, "JxBatchCollListDialog");
                return jxBatchCollectionListDialog;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pu.jxb", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return jxBatchCollectionListDialog;
    }
}
