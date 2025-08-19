package com.ss.android.ugc.aweme.feed.bottombar.operation;

import X.AbstractC550300LbN;
import X.C0LMC;
import X.C1170140gRl;
import X.C21594219Wf;
import X.C21594319Wg;
import X.C21594519Wi;
import X.C21594619Wj;
import X.C788130Up6;
import X.InterfaceC1057950dWo;
import X.InterfaceC1191310gzu;
import X.InterfaceC1296560jjf;
import X.InterfaceC550250LbI;
import Y.ACallableS389S0100000_1;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newhubble.ab.SearchKeyboardInVideoPageThemeModeExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.HubbleInnerBottomVoiceExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchHubbleVideoDetailSearchIconBlacklist;
import com.ss.android.ugc.aweme.search.input.model.ContentDeleteActionType;
import com.ss.android.ugc.aweme.search.input.model.LeftActionType;
import com.ss.android.ugc.aweme.search.input.model.SearchInputCommandType;
import com.ss.android.ugc.aweme.search.input.model.SearchInputMode;
import com.ss.android.ugc.aweme.search.input.model.SearchInputTheme;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SearchInputComponentOperation extends BaseDetailBottomOperation implements InterfaceC1191310gzu {
    public final InterfaceC1296560jjf LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;

    @Override // X.C0LUY
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0b1a;
    }

    @Override // X.C0LUY
    public final String getTag() {
        return "SearchInputComponentOperation";
    }

    public final FragmentActivity LJIIJ() {
        Fragment fragment = this.LIZ.getFragment();
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final Aweme LJIIJJI() {
        C0LMC c0lmcR2 = this.LIZ.r2();
        if (c0lmcR2 != null) {
            return c0lmcR2.getAweme();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final AbstractC550300LbN LIZLLL() {
        final View view = this.LIZIZ;
        if (view == null) {
            return null;
        }
        final InterfaceC550250LbI interfaceC550250LbI = this.LIZ;
        AbstractC550300LbN abstractC550300LbN = new AbstractC550300LbN(view, interfaceC550250LbI) { // from class: X.0Lbr
            @Override // X.AbstractC550510Lbi
            public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
            }

            @Override // X.AbstractC550510Lbi
            public final void LJIIIZ() {
            }

            @Override // X.AbstractC550510Lbi
            public final void LJII(View view2) {
                if (view2 != null) {
                    this.k = view2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view, interfaceC550250LbI);
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(interfaceC550250LbI, "managerContext");
            }
        };
        InterfaceC1296560jjf interfaceC1296560jjf = this.LJI;
        if (interfaceC1296560jjf != null) {
            interfaceC1296560jjf.onViewCreated(view, null);
        }
        LJIILJJIL();
        return abstractC550300LbN;
    }

    public final C21594219Wf LJIIL() {
        List<String> list = C21594219Wf.g;
        FragmentActivity fragmentActivityLJIIJ = LJIIJ();
        if (fragmentActivityLJIIJ == null) {
            return null;
        }
        return (C21594219Wf) ViewModelProviders.of(fragmentActivityLJIIJ).get(C21594219Wf.class);
    }

    public final void LJIILJJIL() {
        C1170140gRl c1170140gRl;
        C21594219Wf c21594219WfLJIIL = LJIIL();
        if (c21594219WfLJIIL != null && (c1170140gRl = c21594219WfLJIIL.e) != null) {
            InterfaceC1296560jjf interfaceC1296560jjf = this.LJI;
            if (interfaceC1296560jjf != null) {
                new C21594619Wj(SearchInputCommandType.SET_IDLE_TEXT, new C21594519Wi(c1170140gRl.LIZ));
                interfaceC1296560jjf.sD();
                return;
            }
            return;
        }
        InterfaceC1296560jjf interfaceC1296560jjf2 = this.LJI;
        if (interfaceC1296560jjf2 == null) {
            return;
        }
        new C21594619Wj(SearchInputCommandType.SET_IDLE_TEXT, new C21594519Wi());
        interfaceC1296560jjf2.sD();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void destroy() {
        super.destroy();
        InterfaceC1296560jjf interfaceC1296560jjf = this.LJI;
        if (interfaceC1296560jjf != null) {
            interfaceC1296560jjf.onDestroy();
        }
        if (this.LJIIIIZZ) {
            InterfaceC1296560jjf interfaceC1296560jjf2 = this.LJI;
            if (interfaceC1296560jjf2 != null) {
                new C21594619Wj(SearchInputCommandType.SET_SLIPPERY_COLOR_ANIM_WITHOUT_SHADOW, Boolean.FALSE);
                interfaceC1296560jjf2.sD();
            }
            ALog.d("SearchInputComponentOperation", "stopInputColorAnim");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final void LJII() {
        super.LJII();
        Aweme awemeLJIIJJI = LJIIJJI();
        if (awemeLJIIJJI != null) {
            FragmentActivity fragmentActivityLJIIJ = LJIIJ();
            if (fragmentActivityLJIIJ == null) {
                return;
            }
            C788130Up6.LIZ.getClass();
            InterfaceC1057950dWo interfaceC1057950dWo = (InterfaceC1057950dWo) C788130Up6.LJFF(InterfaceC1057950dWo.class, fragmentActivityLJIIJ);
            if (interfaceC1057950dWo == null) {
                return;
            }
            int awemeType = awemeLJIIJJI.getAwemeType();
            List<Integer> awemeTypeBlacklist = ((SearchHubbleVideoDetailSearchIconBlacklist.Config) SearchHubbleVideoDetailSearchIconBlacklist.LIZIZ.getValue()).getAwemeTypeBlacklist();
            if (awemeTypeBlacklist == null) {
                awemeTypeBlacklist = CollectionsKt__CollectionsKt.emptyList();
            }
            if (awemeTypeBlacklist.contains(Integer.valueOf(awemeType))) {
                View viewKx = interfaceC1057950dWo.kx();
                if (viewKx != null) {
                    ViewExtensionsKt.makeGone(viewKx);
                }
                HashMap<String, String> extra = this.LIZ.LJJIL().getExtra();
                if (extra != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hubble_ai_hide_search_");
                    sb.append(awemeLJIIJJI.getAid());
                    extra.put(StringBuilderCache.release(sb), "onHide");
                }
            }
        }
        C21594219Wf c21594219WfLJIIL = LJIIL();
        if (c21594219WfLJIIL != null) {
            c21594219WfLJIIL.e = null;
        }
        InterfaceC1296560jjf interfaceC1296560jjf = this.LJI;
        if (interfaceC1296560jjf != null) {
            new C21594619Wj(SearchInputCommandType.CHANGE_VOICE_ENABLED, Boolean.FALSE);
            interfaceC1296560jjf.sD();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final void LJIIIIZZ() {
        Aweme value;
        super.LJIIIIZZ();
        FragmentActivity fragmentActivityLJIIJ = LJIIJ();
        if (fragmentActivityLJIIJ == null) {
            return;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1057950dWo interfaceC1057950dWo = (InterfaceC1057950dWo) C788130Up6.LJFF(InterfaceC1057950dWo.class, fragmentActivityLJIIJ);
        if (interfaceC1057950dWo == null || (value = this.LIZ.getViewModel().f.getValue()) == null) {
            return;
        }
        View viewKx = interfaceC1057950dWo.kx();
        if (viewKx != null) {
            ViewExtensionsKt.makeGone(viewKx);
        }
        HashMap<String, String> extra = this.LIZ.LJJIL().getExtra();
        if (extra != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hubble_ai_hide_search_");
            sb.append(value.getAid());
            extra.put(StringBuilderCache.release(sb), "onShow");
        }
        List<Integer> list = HubbleInnerBottomVoiceExp.LIZ;
        boolean z = !((List) HubbleInnerBottomVoiceExp.LIZIZ.getValue()).contains(Integer.valueOf(value.getAwemeType()));
        InterfaceC1296560jjf interfaceC1296560jjf = this.LJI;
        if (interfaceC1296560jjf != null) {
            new C21594619Wj(SearchInputCommandType.CHANGE_VOICE_ENABLED, Boolean.valueOf(z));
            interfaceC1296560jjf.sD();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final View LJI(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.LIZIZ == null) {
            ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.height = -1;
            InterfaceC1296560jjf interfaceC1296560jjf = this.LJI;
            View viewOnCreateView = null;
            if (interfaceC1296560jjf != null) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(container.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                viewOnCreateView = interfaceC1296560jjf.onCreateView(layoutInflaterFrom, container, null);
            }
            this.LIZIZ = viewOnCreateView;
            if (!((Keva) this.LJII.getValue()).getBoolean("is_show_anim", false)) {
                IMExtKt.LJIIJJI(LJIIJ(), new ALambdaS875S0100000_44(this, 287), 1000L);
                ((Keva) this.LJII.getValue()).storeBoolean("is_show_anim", true);
            }
        }
        return super.LJI(container);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[PHI: r2
      0x003f: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:21:0x003d, B:19:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = this;
            com.ss.ugc.aweme.SuggestWords r0 = r6.getSuggestWords()
            r4 = 0
            if (r0 == 0) goto L65
            java.util.List<com.ss.ugc.aweme.SuggestWord> r0 = r0.suggestWords
            if (r0 == 0) goto L65
            java.util.Iterator r3 = r0.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.ugc.aweme.SuggestWord r0 = (com.ss.ugc.aweme.SuggestWord) r0
            java.lang.String r1 = r0.scene
            java.lang.String r0 = "search_app_inbox"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lf
        L26:
            com.ss.ugc.aweme.SuggestWord r2 = (com.ss.ugc.aweme.SuggestWord) r2
            if (r2 == 0) goto L65
            java.util.List<com.ss.ugc.aweme.SuggestOneWord> r0 = r2.words
            if (r0 == 0) goto L65
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.SuggestOneWord r0 = (com.ss.ugc.aweme.SuggestOneWord) r0
        L34:
            java.lang.String r3 = ""
            if (r0 == 0) goto L3c
            java.lang.String r2 = r0.word
            if (r2 != 0) goto L3f
        L3c:
            r2 = r3
            if (r0 == 0) goto L44
        L3f:
            java.lang.String r0 = r0.wordId
            if (r0 == 0) goto L44
            r3 = r0
        L44:
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            r0 = r0 ^ 1
            if (r0 == 0) goto L5a
            X.19Wf r1 = r5.LJIIL()
            if (r1 == 0) goto L59
            X.0gRl r0 = new X.0gRl
            r0.<init>(r2, r3)
            r1.e = r0
        L59:
            return
        L5a:
            X.19Wf r0 = r5.LJIIL()
            if (r0 == 0) goto L59
            r0.e = r4
            return
        L63:
            r2 = r4
            goto L26
        L65:
            r0 = r4
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.operation.SearchInputComponentOperation.LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchInputComponentOperation(InterfaceC550250LbI managerContext) {
        C21594219Wf c21594219Wf;
        super(managerContext);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        SearchInputTheme searchInputTheme = SearchInputTheme.DARK;
        LeftActionType leftActionType = LeftActionType.HIDE;
        ContentDeleteActionType[] contentDeleteActionTypeArr = {ContentDeleteActionType.QUERY, ContentDeleteActionType.IMAGE_UPLOAD, ContentDeleteActionType.TIMEOUT, ContentDeleteActionType.KEYBOARD_CLOSE};
        Intrinsics.areEqual(SearchKeyboardInVideoPageThemeModeExp.LIZ.getValue(), "auto");
        ABManager.getInstance().getBooleanValue(true, "search_keyboard_hide_on_back_navigation_enabled", 31744, false);
        new C21594319Wg(searchInputTheme, leftActionType, contentDeleteActionTypeArr, 994);
        InterfaceC1296560jjf interfaceC1296560jjfS = SearchServiceDelegate.LIZIZ.s(this);
        if (interfaceC1296560jjfS != null) {
            interfaceC1296560jjfS.onCreate(null);
        }
        List<String> list = C21594219Wf.g;
        FragmentActivity fragmentActivityLJIIJ = LJIIJ();
        if (fragmentActivityLJIIJ != null && (c21594219Wf = (C21594219Wf) ViewModelProviders.of(fragmentActivityLJIIJ).get(C21594219Wf.class)) != null) {
            c21594219Wf.a = "video_detail";
            String eventType = managerContext.LJJIL().getEventType();
            c21594219Wf.b = eventType == null ? "" : eventType;
            Aweme awemeLJIIJJI = LJIIJJI();
            if (awemeLJIIJJI != null) {
                LJIILIIL(awemeLJIIJJI);
            }
        }
        if (interfaceC1296560jjfS != null) {
            SearchInputMode searchInputMode = SearchInputMode.InputPanel;
            interfaceC1296560jjfS.fZ();
        }
        this.LJI = interfaceC1296560jjfS;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(527));
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void onPageSelected(int i) {
        String str;
        String aid;
        String uid;
        super.onPageSelected(i);
        C21594219Wf c21594219WfLJIIL = LJIIL();
        if (c21594219WfLJIIL != null) {
            Aweme awemeLJIIJJI = LJIIJJI();
            String str2 = "";
            if (awemeLJIIJJI == null || (aid = awemeLJIIJJI.getAid()) == null) {
                aid = "";
            }
            c21594219WfLJIIL.c = aid;
            if (awemeLJIIJJI != null) {
                awemeLJIIJJI.getAid();
                User author = awemeLJIIJJI.getAuthor();
                if (author != null && (uid = author.getUid()) != null) {
                    str2 = uid;
                }
            }
            c21594219WfLJIIL.d = str2;
        }
        Aweme awemeLJIIJJI2 = LJIIJJI();
        if (awemeLJIIJJI2 != null) {
            LJIILIIL(awemeLJIIJJI2);
        }
        LJIILJJIL();
        InterfaceC1296560jjf interfaceC1296560jjf = this.LJI;
        if (interfaceC1296560jjf != null) {
            SearchInputMode searchInputMode = SearchInputMode.InputPanel;
            interfaceC1296560jjf.fZ();
        }
        C21594219Wf c21594219WfLJIIL2 = LJIIL();
        if (c21594219WfLJIIL2 != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("enter_from", c21594219WfLJIIL2.a);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("previous_page", c21594219WfLJIIL2.b);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("from_group_id", c21594219WfLJIIL2.c);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("from_author_id", c21594219WfLJIIL2.d);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("group_id", c21594219WfLJIIL2.c);
            if (c21594219WfLJIIL2.e != null) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_has_default_keyword", str);
            eventMapBuilderNewBuilder.appendParam("search_entrance_style", "bottom_bar");
            Iterator<Function1<String, Map<String, String>>> it = c21594219WfLJIIL2.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Function1<String, Map<String, String>> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                for (Map.Entry<String, String> entry : next.invoke("show_search").entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            Task.callInBackground(new ACallableS389S0100000_1(eventMapBuilderNewBuilder, 45));
        }
    }
}
