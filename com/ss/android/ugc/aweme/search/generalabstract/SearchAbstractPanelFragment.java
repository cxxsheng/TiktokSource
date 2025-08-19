package com.ss.android.ugc.aweme.search.generalabstract;

import X.C0ZIC;
import X.C1191030gzS;
import X.C1191580h0L;
import X.C1191590h0M;
import X.C1201010hFY;
import X.C1201090hFg;
import X.C470530IQm;
import X.InterfaceC1214170ham;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchAbstractPanelFragment extends Fragment implements SceneInterface {
    public DmtTabLayout c;
    public CanSetDragLazyRtlViewPager d;
    public C1191030gzS e;
    public C1191590h0M f;
    public C1201090hFg j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12131m;
    public String n;
    public long g = -1;
    public String h = "general_abstract";
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 900));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/generalabstract/SearchAbstractPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchAbstractPanelFragment";
    }

    public final VideoItemParams getVideoItemParams() {
        C1201010hFY viewModel = getViewModel();
        if (viewModel != null) {
            return viewModel.a;
        }
        return null;
    }

    public final C1201010hFY getViewModel() {
        return (C1201010hFY) this.l.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        RenamedArrayMap<String, String> renamedArrayMap;
        String strOptString;
        JSONObject jSONObjectLJJIJIIJIL;
        super.onDestroy();
        if (SearchAbstractPanelVlmExp.LIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            this.g = -1L;
            C1201010hFY viewModel = getViewModel();
            if (viewModel == null || (str = viewModel.d) == null) {
                str = "";
            }
            C1201010hFY viewModel2 = getViewModel();
            if (viewModel2 != null) {
                viewModel2.d = "click_video";
            }
            C1201090hFg c1201090hFg = this.j;
            if (c1201090hFg == null || (renamedArrayMap = c1201090hFg.LIZ()) == null) {
                renamedArrayMap = new RenamedArrayMap<>();
            }
            VideoItemParams videoItemParams = getVideoItemParams();
            VideoItemParams videoItemParams2 = getVideoItemParams();
            if (videoItemParams2 != null && (jSONObjectLJJIJIIJIL = videoItemParams2.LJJIJIIJIL()) != null) {
                strOptString = jSONObjectLJJIJIIJIL.optString("request_id");
            } else {
                strOptString = null;
            }
            C1191580h0L.LIZ(jCurrentTimeMillis, renamedArrayMap, videoItemParams, str, strOptString);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        RenamedArrayMap<String, String> renamedArrayMap;
        String strOptString;
        JSONObject jSONObjectLJJIJIIJIL;
        super.onResume();
        this.g = System.currentTimeMillis();
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        if (SearchAbstractPanelVlmExp.LIZ()) {
            C1201090hFg c1201090hFg = this.j;
            if (c1201090hFg == null || (renamedArrayMap = c1201090hFg.LIZ()) == null) {
                renamedArrayMap = new RenamedArrayMap<>();
            }
            VideoItemParams videoItemParams = getVideoItemParams();
            VideoItemParams videoItemParams2 = getVideoItemParams();
            if (videoItemParams2 != null && (jSONObjectLJJIJIIJIL = videoItemParams2.LJJIJIIJIL()) != null) {
                strOptString = jSONObjectLJJIJIIJIL.optString("request_id");
            } else {
                strOptString = null;
            }
            C1191580h0L.LIZIZ(renamedArrayMap, videoItemParams, strOptString);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment$onViewCreated$1", f = "SearchAbstractPanelFragment.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment$onViewCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchAbstractPanelFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment$onViewCreated$1$1", f = "SearchAbstractPanelFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C03541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
            public int label;
            public final /* synthetic */ SearchAbstractPanelFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03541(SearchAbstractPanelFragment searchAbstractPanelFragment, Continuation<? super C03541> continuation) {
                super(2, continuation);
                this.this$0 = searchAbstractPanelFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03541(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
                return invoke2(coroutineScope, (Continuation<Object>) continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        SearchAbstractPanelFragment searchAbstractPanelFragment = this.this$0;
                        searchAbstractPanelFragment.f = (C1191590h0M) GsonUtil.fromJson(searchAbstractPanelFragment.n, C1191590h0M.class);
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.generalabstract.SearchAbstractPanelFragment$onViewCreated$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        e.getMessage();
                        return Boxing.boxInt(0);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            FragmentActivity activity;
            ArrayList<C0ZIC> arrayListLIZJ;
            ArrayList<C0ZIC> arrayListLIZJ2;
            ArrayList<C0ZIC> arrayListLIZJ3;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String strLIZIZ = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                C03541 c03541 = new C03541(SearchAbstractPanelFragment.this, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, c03541, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SearchAbstractPanelFragment searchAbstractPanelFragment = SearchAbstractPanelFragment.this;
            if (searchAbstractPanelFragment.f == null) {
                return Unit.INSTANCE;
            }
            if (!searchAbstractPanelFragment.isDetached() && SearchAbstractPanelFragment.this.isAdded() && SearchAbstractPanelFragment.this.getActivity() != null) {
                FragmentActivity activity2 = SearchAbstractPanelFragment.this.getActivity();
                int i2 = 0;
                if ((activity2 == null || !activity2.isFinishing()) && ((activity = SearchAbstractPanelFragment.this.getActivity()) == null || !activity.isDestroyed())) {
                    C1191590h0M c1191590h0M = SearchAbstractPanelFragment.this.f;
                    if (c1191590h0M != null && c1191590h0M.LIZ()) {
                        DmtTabLayout dmtTabLayout = SearchAbstractPanelFragment.this.c;
                        if (dmtTabLayout != null) {
                            dmtTabLayout.setVisibility(0);
                        }
                    } else {
                        DmtTabLayout dmtTabLayout2 = SearchAbstractPanelFragment.this.c;
                        if (dmtTabLayout2 != null) {
                            dmtTabLayout2.setVisibility(8);
                        }
                    }
                    C1191590h0M c1191590h0M2 = SearchAbstractPanelFragment.this.f;
                    if (c1191590h0M2 != null && (arrayListLIZJ = c1191590h0M2.LIZJ()) != null && !arrayListLIZJ.isEmpty()) {
                        C1201010hFY viewModel = SearchAbstractPanelFragment.this.getViewModel();
                        if (viewModel != null) {
                            viewModel.b = SearchAbstractPanelFragment.this.f;
                        }
                        SearchAbstractPanelFragment searchAbstractPanelFragment2 = SearchAbstractPanelFragment.this;
                        FragmentManager childFragmentManager = searchAbstractPanelFragment2.getChildFragmentManager();
                        C1191590h0M c1191590h0M3 = SearchAbstractPanelFragment.this.f;
                        if (c1191590h0M3 != null) {
                            arrayListLIZJ2 = c1191590h0M3.LIZJ();
                        } else {
                            arrayListLIZJ2 = null;
                        }
                        Intrinsics.checkNotNull(arrayListLIZJ2);
                        Bundle arguments = SearchAbstractPanelFragment.this.getArguments();
                        SearchAbstractPanelFragment searchAbstractPanelFragment3 = SearchAbstractPanelFragment.this;
                        searchAbstractPanelFragment2.e = new C1191030gzS(childFragmentManager, arrayListLIZJ2, arguments, searchAbstractPanelFragment3.h, searchAbstractPanelFragment3.j, searchAbstractPanelFragment3.k);
                        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager = SearchAbstractPanelFragment.this.d;
                        if (canSetDragLazyRtlViewPager != null) {
                            canSetDragLazyRtlViewPager.setOffscreenPageLimit(0);
                        }
                        SearchAbstractPanelFragment searchAbstractPanelFragment4 = SearchAbstractPanelFragment.this;
                        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager2 = searchAbstractPanelFragment4.d;
                        if (canSetDragLazyRtlViewPager2 != null) {
                            canSetDragLazyRtlViewPager2.setAdapter(searchAbstractPanelFragment4.e);
                        }
                        SearchAbstractPanelFragment searchAbstractPanelFragment5 = SearchAbstractPanelFragment.this;
                        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager3 = searchAbstractPanelFragment5.d;
                        if (canSetDragLazyRtlViewPager3 != null) {
                            C1191590h0M c1191590h0M4 = searchAbstractPanelFragment5.f;
                            if (c1191590h0M4 != null) {
                                arrayListLIZJ3 = c1191590h0M4.LIZJ();
                            } else {
                                arrayListLIZJ3 = null;
                            }
                            C1191590h0M c1191590h0M5 = SearchAbstractPanelFragment.this.f;
                            if (c1191590h0M5 != null) {
                                strLIZIZ = c1191590h0M5.LIZIZ();
                            }
                            searchAbstractPanelFragment5.getClass();
                            if (arrayListLIZJ3 != null && strLIZIZ != null) {
                                int size = arrayListLIZJ3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= size) {
                                        break;
                                    }
                                    if (Intrinsics.areEqual(arrayListLIZJ3.get(i3).LIZJ(), strLIZIZ)) {
                                        i2 = i3;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                            canSetDragLazyRtlViewPager3.setCurrentItem(i2);
                        }
                        SearchAbstractPanelFragment searchAbstractPanelFragment6 = SearchAbstractPanelFragment.this;
                        DmtTabLayout dmtTabLayout3 = searchAbstractPanelFragment6.c;
                        if (dmtTabLayout3 != null) {
                            dmtTabLayout3.setupWithViewPager(searchAbstractPanelFragment6.d);
                        }
                        final SearchAbstractPanelFragment searchAbstractPanelFragment7 = SearchAbstractPanelFragment.this;
                        DmtTabLayout dmtTabLayout4 = searchAbstractPanelFragment7.c;
                        if (dmtTabLayout4 != null) {
                            dmtTabLayout4.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0h0K
                                /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
                                /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
                                /* JADX WARN: Removed duplicated region for block: B:53:0x00c8  */
                                @Override // X.InterfaceC1214170ham
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LIZ(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab r10) {
                                    /*
                                        r9 = this;
                                        com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment r0 = r1
                                        com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager r0 = r0.d
                                        r2 = 1
                                        if (r0 == 0) goto L12
                                        int r1 = r0.getCurrentItem()
                                        int r0 = r10.getPosition()
                                        if (r1 != r0) goto L12
                                        return
                                    L12:
                                        com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment r0 = r1
                                        com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r0.c
                                        if (r0 == 0) goto L1b
                                        r0.LJIIZILJ(r10, r2)
                                    L1b:
                                        com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment r0 = r1
                                        X.0h0M r0 = r0.f
                                        r5 = 0
                                        if (r0 == 0) goto Lca
                                        java.util.ArrayList r2 = r0.LIZJ()
                                        if (r2 == 0) goto Lcb
                                        int r1 = r2.size()
                                    L2c:
                                        int r0 = r10.getPosition()
                                        java.lang.String r6 = ""
                                        if (r1 < r0) goto L48
                                        if (r2 == 0) goto L48
                                        int r0 = r10.getPosition()
                                        java.lang.Object r0 = r2.get(r0)
                                        X.0ZIC r0 = (X.C0ZIC) r0
                                        if (r0 == 0) goto L48
                                        java.lang.String r4 = r0.LIZJ()
                                        if (r4 != 0) goto L49
                                    L48:
                                        r4 = r6
                                    L49:
                                        com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment r0 = r1
                                        X.0hFg r0 = r0.j
                                        if (r0 == 0) goto L55
                                        androidx.collection.RenamedArrayMap r7 = r0.LIZ()
                                        if (r7 != 0) goto L5a
                                    L55:
                                        androidx.collection.RenamedArrayMap r7 = new androidx.collection.RenamedArrayMap
                                        r7.<init>()
                                    L5a:
                                        com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment r0 = r1
                                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r8 = r0.getVideoItemParams()
                                        com.ss.android.ugc.aweme.search.generalabstract.mob.SearchGeneralAbstractEvent r3 = new com.ss.android.ugc.aweme.search.generalabstract.mob.SearchGeneralAbstractEvent
                                        java.lang.String r0 = "abstract_inner_panel_click"
                                        r3.<init>(r0)
                                        if (r8 == 0) goto Lc8
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
                                        if (r0 == 0) goto Lc8
                                        java.lang.String r1 = r0.getAuthorUid()
                                    L73:
                                        X.039t r2 = X.InterfaceC1992507kW.LIZ
                                        java.lang.String r0 = "author_id"
                                        r3.LJ(r0, r1, r2)
                                        java.lang.String r1 = "click_type"
                                        java.lang.String r0 = "click_tab"
                                        r3.LJ(r1, r0, r2)
                                        java.lang.String r1 = "request_id"
                                        if (r8 == 0) goto L92
                                        org.json.JSONObject r0 = r8.LJJIJIIJIL()
                                        if (r0 == 0) goto L92
                                        java.lang.String r0 = r0.optString(r1)
                                        if (r0 == 0) goto L92
                                        r6 = r0
                                    L92:
                                        r3.LJ(r1, r6, r2)
                                        r3.appendExtraParams(r7)
                                        if (r8 == 0) goto Lc6
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
                                        if (r0 == 0) goto Lc6
                                        java.lang.String r1 = r0.getAid()
                                    La4:
                                        r3.getClass()
                                        java.lang.String r0 = "group_id"
                                        r3.LJ(r0, r1, r2)
                                        if (r8 == 0) goto Lb8
                                        com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r8.LJJ()
                                        if (r0 == 0) goto Lb8
                                        java.lang.String r5 = r0.getSearchParams()
                                    Lb8:
                                        java.lang.String r0 = "search_params"
                                        r3.LJ(r0, r5, r2)
                                        java.lang.String r0 = "tab_name"
                                        r3.LJ(r0, r4, r2)
                                        r3.post()
                                        return
                                    Lc6:
                                        r1 = r5
                                        goto La4
                                    Lc8:
                                        r1 = r5
                                        goto L73
                                    Lca:
                                        r2 = r5
                                    Lcb:
                                        r1 = -2
                                        goto L2c
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1191570h0K.LIZ(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab):void");
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSwitchTabEvent(C470530IQm params) throws Resources.NotFoundException {
        ArrayList<C0ZIC> arrayListLIZJ;
        int iIntValue;
        ArrayList<C0ZIC> arrayListLIZJ2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isResumed()) {
            return;
        }
        String str = params.LIZ;
        C1191590h0M c1191590h0M = this.f;
        Integer numValueOf = null;
        if (c1191590h0M != null && (arrayListLIZJ = c1191590h0M.LIZJ()) != null) {
            Iterator<C0ZIC> it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                C0ZIC next = it.next();
                if (Intrinsics.areEqual(next.LIZJ(), str)) {
                    if (next != null) {
                        C1191590h0M c1191590h0M2 = this.f;
                        if (c1191590h0M2 != null && (arrayListLIZJ2 = c1191590h0M2.LIZJ()) != null) {
                            numValueOf = Integer.valueOf(arrayListLIZJ2.indexOf(next));
                        }
                        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager = this.d;
                        if (canSetDragLazyRtlViewPager != null) {
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            canSetDragLazyRtlViewPager.setCurrentItem(iIntValue);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.onViewCreated(r7, r8)
            android.os.Bundle r2 = r6.getArguments()
            r1 = 0
            if (r2 == 0) goto L15
            java.lang.String r0 = "abstract_panel_is_injection_model"
            boolean r1 = r2.getBoolean(r0, r1)
        L15:
            r6.f12131m = r1
            r0 = 2131399765(0x7f0a9455, float:1.8420365E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = (com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout) r0
            r6.c = r0
            r0 = 2131412937(0x7f0ac7c9, float:1.844708E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager r0 = (com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager) r0
            r6.d = r0
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r1 = r6.c
            if (r1 == 0) goto L3a
            r0 = 1
            float r0 = X.C850710XIs.LIZIZ(r0)
            int r0 = (int) r0
            r1.setSelectedTabIndicatorRadius(r0)
        L3a:
            boolean r0 = r6.f12131m
            r1 = 0
            if (r0 == 0) goto L6f
            X.0hFY r0 = r6.getViewModel()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.a
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r0.getSearchExtraStruct()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getCaptionGeneralAbstract()
        L59:
            r6.n = r0
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment$onViewCreated$1 r3 = new com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment$onViewCreated$1
            r3.<init>(r1)
            r4 = 3
            r2 = r1
            r5 = r1
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            return
        L6f:
            X.0hFY r0 = r6.getViewModel()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.a
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r0.getSearchExtraStruct()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getGeneralAbstract()
            goto L59
        L8a:
            r0 = r1
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractPanelFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff0, null, false);
    }
}
