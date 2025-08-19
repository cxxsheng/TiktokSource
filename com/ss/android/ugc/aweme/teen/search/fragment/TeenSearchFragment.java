package com.ss.android.ugc.aweme.teen.search.fragment;

import X.C0BKD;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1311210k7I;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1972707hK;
import X.ViewTreeObserverOnGlobalLayoutListenerC1311220k7J;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.api.ISearchService;
import com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog;
import com.ss.android.ugc.aweme.teen.search.util.KeyboardHeightProvider;
import com.ss.android.ugc.aweme.teen.search.util.SearchFragmentAudioViewHelper;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenSearchFragment extends TeenAmeBaseFragment {
    public static final /* synthetic */ int o = 0;
    public Map<Integer, View> g = new LinkedHashMap();
    public final List<TeenAmeBaseFragment> h = new ArrayList();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 894));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 893));
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public HashMap<String, String> f13002m;
    public SearchFragmentAudioViewHelper n;

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/search/fragment/TeenSearchFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenSearchFragment";
    }

    /* renamed from: com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchFragment$onViewCreated$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, TeenSearchFragment.class, "openKeyboard", "openKeyboard()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((TeenSearchFragment) this.receiver).FV();
        }
    }

    public final TeenSearchViewModel AV() {
        return (TeenSearchViewModel) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        SearchFragmentAudioViewHelper searchFragmentAudioViewHelper = this.n;
        if (searchFragmentAudioViewHelper != null) {
            searchFragmentAudioViewHelper.LIZIZ();
        }
    }

    public final void FV() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z5j);
        if (view_$_findCachedViewById != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0k7E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.isViewValid()) {
                        ((TextView) this.a._$_findCachedViewById(R.id.z5j)).setCursorVisible(true);
                        View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.z5j);
                        if (view_$_findCachedViewById2 != null) {
                            view_$_findCachedViewById2.requestFocus();
                        }
                        KeyboardUtils.openKeyboardImplicit(this.a._$_findCachedViewById(R.id.z5j));
                    }
                }
            }, 200L);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        SearchFragmentAudioViewHelper searchFragmentAudioViewHelper = this.n;
        if (searchFragmentAudioViewHelper != null) {
            KeyboardHeightProvider keyboardHeightProvider = searchFragmentAudioViewHelper.LIZLLL;
            if (keyboardHeightProvider != null) {
                keyboardHeightProvider.LJIIJJI.clear();
            }
            KeyboardHeightProvider keyboardHeightProvider2 = searchFragmentAudioViewHelper.LIZLLL;
            if (keyboardHeightProvider2 != null) {
                ArrayList<Function0<Unit>> arrayList = KeyboardHeightProvider.LJIILJJIL;
                TypeIntrinsics.asMutableCollection(arrayList).remove(keyboardHeightProvider2.LJIIL);
                keyboardHeightProvider2.LJIIL = null;
            }
        }
        super.onDestroyView();
        ((LinkedHashMap) this.g).clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        SearchFragmentAudioViewHelper searchFragmentAudioViewHelper = this.n;
        if (searchFragmentAudioViewHelper != null) {
            searchFragmentAudioViewHelper.LJIIIZ.setVisibility(8);
            KeyboardHeightProvider keyboardHeightProvider = searchFragmentAudioViewHelper.LIZLLL;
            if (keyboardHeightProvider != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(keyboardHeightProvider.LIZJ.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1311220k7J(keyboardHeightProvider));
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(keyboardHeightProvider);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.sea.uti.KeyboardHeightProvider", "opau", "java/lang/Throwable", ProfileManager.VERSION);
                }
                keyboardHeightProvider.LIZIZ = true;
            }
            VoiceInputDialog voiceInputDialog = searchFragmentAudioViewHelper.LJ;
            if (voiceInputDialog != null) {
                voiceInputDialog.dismiss();
            }
            searchFragmentAudioViewHelper.LJ = null;
        }
    }

    public final void GV() {
        C1311210k7I c1311210k7I = (C1311210k7I) this.k.getValue();
        Integer value = c1311210k7I.LIZ.AV().e.getValue();
        if (value != null && value.intValue() == 1) {
            return;
        }
        if (c1311210k7I.LIZ.getChildFragmentManager().findFragmentByTag("tag_teen_search_middle") == null) {
            TeenSearchMiddleFragment teenSearchMiddleFragment = new TeenSearchMiddleFragment();
            FragmentTransaction fragmentTransactionBeginTransaction = c1311210k7I.LIZ.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.jit, teenSearchMiddleFragment, "tag_teen_search_middle");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        c1311210k7I.LIZ.AV().e.setValue(1);
    }

    public final boolean handleBackPressed() {
        Integer value;
        Bundle arguments = getArguments();
        if ((arguments == null || !arguments.getBoolean("key_search_from_bottom_bar")) && (value = AV().e.getValue()) != null) {
            if (value.intValue() == 3 || value.intValue() == 5) {
                ((TextView) _$_findCachedViewById(R.id.z5j)).setText("");
                FV();
                return true;
            }
            return false;
        }
        return false;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void zV(boolean z) {
        boolean z2;
        UiExtKt.LJJIFFI(_$_findCachedViewById(R.id.z5i), z);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z5o);
        if (ISearchService.Companion.isVoiceSearchEnabled() && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        UiExtKt.LJJIFFI(view_$_findCachedViewById, z2);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        String str;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (C1295300jhd.LIZ() && isActive()) {
            if (newConfig.orientation == 2) {
                str = "pad_enter_landscape_mode";
            } else {
                str = "pad_quit_landscape_mode";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Integer value = AV().e.getValue();
            if (value != null && value.intValue() == 3) {
                linkedHashMap.put("enter_from", "search_result");
            } else {
                linkedHashMap.put("enter_from", "enter_search");
            }
            C1298460jmj.LIZ.onEvent(str, linkedHashMap);
        }
    }

    public final void CV(C0BKD c0bkd, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("impr_id", AV().k);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(AV().k));
        eventMapBuilderNewBuilder.appendParam("words_source", "search_bar_outer");
        eventMapBuilderNewBuilder.appendParam("words_position", 0);
        eventMapBuilderNewBuilder.appendParam("words_content", c0bkd.LIZJ());
        eventMapBuilderNewBuilder.appendParam("group_id", c0bkd.LIZ());
        eventMapBuilderNewBuilder.appendParam("search_position", AV().b);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent(str, mapBuilder);
    }

    public final void BV(String str, boolean z) {
        boolean z2;
        String string;
        String str2;
        String string2;
        C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
        c1311270k7OLJFF.LIZIZ = "Search";
        AV().f13015m = c1311270k7OLJFF.LIZ;
        String string3 = ((TextView) _$_findCachedViewById(R.id.z5j)).getHint().toString();
        if ((str == null || str.length() == 0) && !TextUtils.equals(string3, getString(R.string.__res_0x7f118a09))) {
            str = string3;
            z2 = true;
        } else {
            z2 = false;
        }
        String string4 = null;
        if (str != null && (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) != null && string.length() != 0) {
            if (z2) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    string2 = arguments.getString("key_out_guess_word");
                } else {
                    string2 = null;
                }
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    string4 = arguments2.getString("key_out_guess_id");
                }
                if (string2 == null) {
                    List list = (List) AV().j.getValue();
                    if (list != null && (!list.isEmpty()) && ((C0BKD) list.get(0)).LIZJ().length() > 0) {
                        CV((C0BKD) list.get(0), "trending_words_click");
                    }
                } else {
                    EV(string2, string4, "trending_words_click");
                }
                str2 = "default_search_keyword";
            } else {
                str2 = "normal_search";
            }
            if (z) {
                str2 = "voice_search";
            }
            AV().al1(str2, str2, string);
            UiExtKt.LJJIFFI(_$_findCachedViewById(R.id.jiu), true);
            return;
        }
        DmtToast.makeNeutralToast(getContext(), getString(R.string.__res_0x7f118a0d)).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36dc, viewGroup, false);
    }

    public final void EV(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "search_bar_outer");
        eventMapBuilderNewBuilder.appendParam("words_position", 0);
        eventMapBuilderNewBuilder.appendParam("words_content", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("search_position", AV().b);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent(str3, mapBuilder);
    }
}
