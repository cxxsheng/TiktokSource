package com.ss.android.ugc.aweme.search.generalabstract;

import X.C0ZIC;
import X.C1191580h0L;
import X.C1193060h2j;
import X.C1201010hFY;
import X.C1201090hFg;
import X.C898510Z6o;
import X.C901110ZGo;
import X.InterfaceC884120YfX;
import X.InterfaceC891850Ys0;
import android.os.Bundle;
import androidx.collection.RenamedArrayMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCard;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCardUnion;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.VerticalCachalotDynamicCard;
import com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchGeneralAbstractFragment extends TabSearchModuleFeedFragment {
    public boolean E;
    public boolean G;
    public C1201090hFg I;

    /* renamed from: J, reason: collision with root package name */
    public String f12132J;
    public C0ZIC K;
    public final List<C1193060h2j> C = new ArrayList();
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 905));
    public long F = -1;
    public String H = "general_abstract";

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/generalabstract/SearchGeneralAbstractFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment, X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchGeneralAbstractFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.InterfaceC897950Z4k
    public final String getSearchScene() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
    }

    public final VideoItemParams getVideoItemParams() {
        C1201010hFY c1201010hFY = (C1201010hFY) this.D.getValue();
        if (c1201010hFY != null) {
            return c1201010hFY.a;
        }
        return null;
    }

    public SearchGeneralAbstractFragment() {
        if (!((Boolean) SearchAbstractDialogInitConfigExp.LIZ.getValue()).booleanValue()) {
            this.y = 0;
            this.r = false;
            uV(C901110ZGo.LIZ("general_abstract"));
        }
    }

    public final RenamedArrayMap EV() {
        RenamedArrayMap<String, String> renamedArrayMap;
        String strLIZJ;
        C1201090hFg c1201090hFg = this.I;
        if (c1201090hFg == null || (renamedArrayMap = c1201090hFg.LIZ()) == null) {
            renamedArrayMap = new RenamedArrayMap<>();
        }
        if (SearchAbstractPanelVlmExp.LIZ()) {
            C0ZIC c0zic = this.K;
            if (c0zic == null || (strLIZJ = c0zic.LIZJ()) == null) {
                strLIZJ = "";
            }
            renamedArrayMap.put("tab_name", strLIZJ);
        }
        return renamedArrayMap;
    }

    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!SearchAbstractPanelVlmExp.LIZ() && !this.E) {
            this.E = true;
            this.F = System.currentTimeMillis();
            C1191580h0L.LIZIZ(EV(), getVideoItemParams(), this.f12132J);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        super.onDestroy();
        this.E = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.F;
        this.F = -1L;
        C1201010hFY c1201010hFY = (C1201010hFY) this.D.getValue();
        if (c1201010hFY == null || (str = c1201010hFY.d) == null) {
            str = "";
        }
        if (!SearchAbstractPanelVlmExp.LIZ()) {
            C1201010hFY c1201010hFY2 = (C1201010hFY) this.D.getValue();
            if (c1201010hFY2 != null) {
                c1201010hFY2.d = "click_video";
            }
            C1191580h0L.LIZ(jCurrentTimeMillis, EV(), getVideoItemParams(), str, this.f12132J);
            return;
        }
        if (!this.f) {
            return;
        }
        C1191580h0L.LIZJ(jCurrentTimeMillis, EV(), getVideoItemParams(), this.f12132J);
    }

    public final void CV(InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0) {
        Integer num;
        int iIntValue;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        Integer docRank;
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            obj = arguments.get("scroll_to_rank");
        }
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            int iIntValue2 = num.intValue();
            VideoItemParams videoItemParams = getVideoItemParams();
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (docRank = searchExtraStruct.getDocRank()) != null) {
                iIntValue = docRank.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue2 + iIntValue;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[scrollToPosition]: ");
            sb.append(i);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
            if (interfaceC884120YfXLJJLIIIJJIZ != null) {
                interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(i, 0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String str;
        if (((Boolean) SearchAbstractDialogInitConfigExp.LIZ.getValue()).booleanValue()) {
            this.y = 0;
            this.r = false;
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("abstract_panel_tab_type", "");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "text")) {
                str = "general_abstract_text";
            } else if (Intrinsics.areEqual(string, "graphic")) {
                str = "general_abstract_graphic";
            } else {
                str = "general_abstract";
            }
            uV(C901110ZGo.LIZ(str));
        }
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (SearchAbstractPanelVlmExp.LIZ()) {
            if (z) {
                if (!this.E) {
                    this.E = true;
                    this.F = System.currentTimeMillis();
                    C1191580h0L.LIZIZ(EV(), getVideoItemParams(), this.f12132J);
                    return;
                }
                return;
            }
            if (!this.E) {
                return;
            }
            this.E = false;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.F;
            this.F = -1L;
            C1191580h0L.LIZJ(jCurrentTimeMillis, EV(), getVideoItemParams(), this.f12132J);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment$onViewCreated$1", f = "SearchGeneralAbstractFragment.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes20.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $generalAbstract;
        public final /* synthetic */ InterfaceC891850Ys0<C898510Z6o> $viewModule;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$viewModule = interfaceC891850Ys0;
            this.$generalAbstract = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchGeneralAbstractFragment.this.new AnonymousClass1(this.$viewModule, this.$generalAbstract, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0148  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 352
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static void FV(InterfaceC891850Ys0 interfaceC891850Ys0, long j) {
        Iterator<T> it = interfaceC891850Ys0.LLZZZZ().iterator();
        while (it.hasNext()) {
            CachalotCard cachalotCard = (CachalotCard) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", j);
            if (cachalotCard instanceof CachalotDynamicCard) {
                ((CachalotDynamicCard) cachalotCard).LJLILLLLZI().sendEvent("timeStamp", jSONObject);
            } else if (cachalotCard instanceof VerticalCachalotDynamicCard) {
                ((VerticalCachalotDynamicCard) cachalotCard).LJLILLLLZI().sendEvent("timeStamp", jSONObject);
            } else if (cachalotCard instanceof CachalotDynamicCardUnion) {
                ((CachalotDynamicCardUnion) cachalotCard).LJLILLLLZI().sendEvent("timeStamp", jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment, X.C900290ZDk, X.C0ZHI, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r12, android.os.Bundle r13) {
        /*
            r11 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            super.onViewCreated(r12, r13)
            boolean r0 = com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp.LIZ()
            r2 = 0
            if (r0 == 0) goto L8c
            android.os.Bundle r3 = r11.getArguments()
            if (r3 == 0) goto L8a
            java.lang.String r1 = "abstract_panel_tab_type"
            java.lang.String r0 = ""
            java.lang.String r4 = r3.getString(r1, r0)
        L1d:
            kotlin.Lazy r0 = r11.D
            java.lang.Object r0 = r0.getValue()
            X.0hFY r0 = (X.C1201010hFY) r0
            if (r0 == 0) goto L88
            X.0h0M r0 = r0.b
            if (r0 == 0) goto L88
            java.util.ArrayList r0 = r0.LIZJ()
            if (r0 == 0) goto L88
            java.util.Iterator r3 = r0.iterator()
        L35:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r1 = r3.next()
            r0 = r1
            X.0ZIC r0 = (X.C0ZIC) r0
            java.lang.String r0 = r0.LIZJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L35
        L4c:
            X.0ZIC r1 = (X.C0ZIC) r1
        L4e:
            r11.K = r1
            if (r1 == 0) goto La3
            java.lang.String r4 = r1.LIZ()
        L56:
            X.0ZHL r0 = r11.e
            if (r0 == 0) goto L84
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L84
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r1 = r0.iterator()
        L66:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r3 = r1.next()
            boolean r0 = r3 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L66
        L74:
            boolean r0 = r3 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L79
            r3 = r2
        L79:
            X.0Ys0 r3 = (X.InterfaceC891850Ys0) r3
        L7b:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto La5
            return
        L82:
            r3 = r2
            goto L74
        L84:
            r3 = r2
            goto L7b
        L86:
            r1 = r2
            goto L4c
        L88:
            r1 = r2
            goto L4e
        L8a:
            r4 = r2
            goto L1d
        L8c:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r11.getVideoItemParams()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct r0 = r0.getSearchExtraStruct()
            if (r0 == 0) goto La3
            java.lang.String r4 = r0.getGeneralAbstract()
            goto L56
        La3:
            r4 = r2
            goto L56
        La5:
            if (r3 != 0) goto La8
            return
        La8:
            boolean r0 = com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp.LIZ()
            if (r0 == 0) goto Lc6
            android.view.View r1 = r3.LJJIJL()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto Lc6
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0 = 0
            if (r1 == 0) goto Lc6
            r1.setFocusable(r0)
            r1.setFocusableInTouchMode(r0)
            r0 = 393216(0x60000, float:5.51013E-40)
            r1.setDescendantFocusability(r0)
        Lc6:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.CoroutineScope r5 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            r6 = 0
            com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment$onViewCreated$1 r8 = new com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment$onViewCreated$1
            r8.<init>(r3, r4, r2)
            r9 = 3
            r7 = r6
            r10 = r6
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
