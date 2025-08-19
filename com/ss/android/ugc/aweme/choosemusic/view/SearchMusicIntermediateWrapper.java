package com.ss.android.ugc.aweme.choosemusic.view;

import X.AbstractC2239811Cem;
import X.C0R66;
import X.C0XNL;
import X.C1234190i74;
import X.C1307004xF;
import X.C1882510yyk;
import X.C1DMG;
import X.C1DNW;
import X.C21420018lP;
import X.C2259101DNp;
import X.C817760Vvn;
import X.InterfaceC2258711DMc;
import X.InterfaceC2258751DMg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class SearchMusicIntermediateWrapper extends FrameLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f8906t = 0;
    public FragmentActivity a;
    public Scene b;
    public Fragment c;
    public InterfaceC2258751DMg d;
    public EditText e;
    public boolean f;
    public boolean g;
    public boolean h;
    public SearchMusicIntermediateView i;
    public SearchMusicSugView j;
    public ImageView k;
    public InterfaceC2258711DMc l;

    /* renamed from: m, reason: collision with root package name */
    public String f8907m;
    public boolean n;
    public boolean o;
    public C1DMG p;
    public boolean q;
    public final Lazy r;
    public boolean s;

    public final FragmentActivity getActivity() {
        return this.a;
    }

    public final boolean getCheckForOnCancel() {
        return this.h;
    }

    public final boolean getDarkMode() {
        return this.f;
    }

    public final EditText getEditText() {
        return this.e;
    }

    public final Fragment getFragment() {
        return this.c;
    }

    public final String getLastKeyWordInEditText() {
        return this.f8907m;
    }

    public final boolean getOpenSearchSug() {
        return this.g;
    }

    public final Scene getParentScene() {
        return this.b;
    }

    public final void LIZIZ() {
        EditText editText = this.e;
        if (editText != null) {
            KeyboardUtils.dismissKeyboard(editText);
            editText.clearFocus();
        }
    }

    public final ChooseMusicDataModel getViewModel() {
        return (ChooseMusicDataModel) this.r.getValue();
    }

    public final void LJFF() {
        String string;
        Editable text;
        setVisibility(8);
        LIZIZ();
        EditText editText = this.e;
        if (editText != null && (text = editText.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        LIZJ(string);
        InterfaceC2258711DMc interfaceC2258711DMc = this.l;
        if (interfaceC2258711DMc != null) {
            interfaceC2258711DMc.tz();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r4 = this;
            boolean r0 = r4.h
            r3 = 0
            if (r0 != 0) goto L5d
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r0 = r4.getViewModel()
            if (r0 == 0) goto L5b
            androidx.lifecycle.MutableLiveData r0 = r0.el1()
            if (r0 == 0) goto L5b
            java.lang.Object r1 = r0.getValue()
        L15:
            com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$SearchState r0 = com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.SearchState.SearchIntermediateHistoryState
            if (r1 == r0) goto L5d
            r2 = 1
        L1a:
            android.widget.EditText r1 = r4.e
            if (r1 == 0) goto L23
            java.lang.String r0 = ""
            r1.setText(r0)
        L23:
            com.ss.android.ugc.aweme.choosemusic.view.SearchMusicSugView r0 = r4.j
            if (r0 == 0) goto L2a
            r0.D1()
        L2a:
            if (r2 == 0) goto L3c
            X.1DMc r0 = r4.l
            if (r0 == 0) goto L33
            r0.onClear()
        L33:
            r4.setVisibility(r3)
        L36:
            android.widget.EditText r0 = r4.e
            com.ss.android.ugc.aweme.base.utils.KeyboardUtils.dismissKeyboard(r0)
            return
        L3c:
            boolean r0 = r4.s
            if (r0 != 0) goto L4c
            boolean r0 = r4.h
            if (r0 != 0) goto L4c
            X.1DMc r0 = r4.l
            if (r0 == 0) goto L36
            r0.onExit()
            goto L36
        L4c:
            r4.h = r3
            r0 = 8
            r4.setVisibility(r0)
            X.1DMc r0 = r4.l
            if (r0 == 0) goto L36
            r0.onCancel()
            goto L36
        L5b:
            r1 = 0
            goto L15
        L5d:
            r2 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper.LIZ():void");
    }

    public final void LJ() {
        String str;
        SearchMusicIntermediateView searchMusicIntermediateView;
        EditText editText = this.e;
        if (editText != null) {
            int i = 8;
            if (getVisibility() == 8) {
                C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                C1DMG c1dmg = this.p;
                String str2 = null;
                if (c1dmg != null) {
                    str = c1dmg.LIZ;
                    str2 = c1dmg.LIZJ;
                } else {
                    str = null;
                }
                c1dnwLJFF.LJJJJJL(str, str2);
                if (IMusicExternalServiceKt.LIZ().LJIIIZ().LIZJ()) {
                    CharSequence hint = editText.getHint();
                    if (hint == null) {
                        hint = "";
                    }
                    if (Intrinsics.areEqual(hint.toString(), C817760Vvn.LJ().getString(R.string.__res_0x7f1160ba)) && (searchMusicIntermediateView = this.i) != null) {
                        boolean z = this.n;
                        boolean z2 = this.o;
                        if (z || z2) {
                            searchMusicIntermediateView.getModel().fl1(z, z2);
                        }
                    }
                }
            }
            LJII(editText.getText().toString());
            KeyboardUtils.openKeyboardImplicit(editText);
            InterfaceC2258711DMc interfaceC2258711DMc = this.l;
            if (interfaceC2258711DMc != null) {
                interfaceC2258711DMc.DR();
            }
            setVisibility(0);
            ImageView imageView = this.k;
            if (imageView != null) {
                String str3 = this.f8907m;
                if (str3 != null && str3.length() > 0) {
                    i = 0;
                }
                imageView.setVisibility(i);
            }
        }
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void setCheckForOnCancel(boolean z) {
        this.h = z;
    }

    public final void setDarkMode(boolean z) {
        this.f = z;
    }

    public final void setEditText(EditText editText) {
        this.e = editText;
    }

    public final void setFragment(Fragment fragment) {
        this.c = fragment;
    }

    public final void setFromChooseMusicPage(boolean z) {
        this.s = z;
    }

    public final void setLastKeyWordInEditText(String str) {
        this.f8907m = str;
    }

    public final void setOpenSearchSug(boolean z) {
        this.g = z;
    }

    public final void setParentScene(Scene scene) {
        this.b = scene;
    }

    public final void setEditHint(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditText editText = this.e;
        if (editText != null) {
            editText.setHint(text);
        }
    }

    public final boolean LIZJ(String str) {
        String string;
        if (str != null && (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) != null && string.length() == 0) {
            EditText editText = this.e;
            if (editText != null) {
                editText.setText("");
            }
            return true;
        }
        return false;
    }

    public final void setEditText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditText editText = this.e;
        if (editText != null) {
            editText.setText(text);
        }
        EditText editText2 = this.e;
        if (editText2 != null) {
            editText2.setSelection(text.length());
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.v.SearchMusicIntermediateWrapper", "com_ss_android_ugc_aweme_choosemusic_view_SearchMusicIntermediateWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(String searchText) {
        CharSequence hint;
        MutableLiveData<Boolean> mutableLiveDataJl1;
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        if (StringUtils.isEmpty(searchText)) {
            EditText editText = this.e;
            if (editText == null || (hint = editText.getHint()) == null) {
                hint = "";
            }
            String string = hint.toString();
            boolean zAreEqual = false;
            if (Intrinsics.areEqual(string, C817760Vvn.LJ().getString(R.string.__res_0x7f1160ba))) {
                InterfaceC2258711DMc interfaceC2258711DMc = this.l;
                if (interfaceC2258711DMc != null) {
                    interfaceC2258711DMc.onClear();
                }
                setVisibility(0);
                LIZIZ();
                return;
            }
            ChooseMusicDataModel viewModel = getViewModel();
            if (viewModel != null && (mutableLiveDataJl1 = viewModel.jl1()) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveDataJl1.getValue(), Boolean.TRUE);
            }
            this.h = zAreEqual;
            EditText editText2 = this.e;
            if (editText2 != null) {
                editText2.setText(string);
            }
            LJI(string, "default_search_keyword");
            return;
        }
        LJI(searchText, "normal_search");
    }

    public final void LJII(String str) {
        if (this.g && StringsKt__StringsKt.trim((CharSequence) str).toString().length() != 0) {
            SearchMusicIntermediateView searchMusicIntermediateView = this.i;
            if (searchMusicIntermediateView != null) {
                searchMusicIntermediateView.setVisibility(8);
            }
            SearchMusicSugView searchMusicSugView = this.j;
            if (searchMusicSugView != null) {
                searchMusicSugView.setVisibility(0);
            }
            SearchMusicSugView searchMusicSugView2 = this.j;
            if (searchMusicSugView2 != null) {
                searchMusicSugView2.E1(str);
            }
            ChooseMusicDataModel viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.ml1(ChooseMusicDataModel.SearchState.SearchIntermediateSugState);
            }
        } else {
            SearchMusicSugView searchMusicSugView3 = this.j;
            if (searchMusicSugView3 != null) {
                searchMusicSugView3.setVisibility(8);
            }
            SearchMusicIntermediateView searchMusicIntermediateView2 = this.i;
            if (searchMusicIntermediateView2 != null) {
                searchMusicIntermediateView2.setVisibility(0);
            }
            SearchMusicIntermediateView searchMusicIntermediateView3 = this.i;
            if (searchMusicIntermediateView3 != null) {
                searchMusicIntermediateView3.E1();
            }
            SearchMusicIntermediateView searchMusicIntermediateView4 = this.i;
            if (searchMusicIntermediateView4 != null) {
                SearchMusicDataModel model = searchMusicIntermediateView4.getModel();
                if (!model.f8900m) {
                    model.f8900m = true;
                    model.il1();
                }
            }
            ChooseMusicDataModel viewModel2 = getViewModel();
            if (viewModel2 != null) {
                viewModel2.ml1(ChooseMusicDataModel.SearchState.SearchIntermediateHistoryState);
            }
        }
        if (C2259101DNp.LIZIZ(this.d) && !this.q) {
            ChooseMusicDataModel viewModel3 = getViewModel();
            if (viewModel3 != null) {
                viewModel3.bl1();
            }
            ChooseMusicDataModel viewModel4 = getViewModel();
            if (viewModel4 != null) {
                viewModel4.Zk1();
            }
            this.q = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMusicIntermediateWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 69));
        this.s = true;
    }

    public final void LJI(String text, String searchType) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        if (Intrinsics.areEqual(text, "") || StringsKt__StringsKt.trim((CharSequence) text).toString().length() != 0) {
            LIZIZ();
        }
        if (LIZJ(text)) {
            return;
        }
        setVisibility(8);
        SearchMusicIntermediateView searchMusicIntermediateView = this.i;
        if (searchMusicIntermediateView != null) {
            AbstractC2239811Cem searchHistoryManager = searchMusicIntermediateView.getSearchHistoryManager();
            MusicSearchHistory musicSearchHistory = new MusicSearchHistory(StringsKt__StringsKt.trim((CharSequence) text).toString());
            ((ArrayList) searchHistoryManager.LJFF).remove(musicSearchHistory);
            ((ArrayList) searchHistoryManager.LJFF).add(0, musicSearchHistory);
            if (searchHistoryManager.LIZ > 0 && ((ArrayList) searchHistoryManager.LJFF).size() > searchHistoryManager.LIZ) {
                ((ArrayList) searchHistoryManager.LJFF).remove(r1.size() - 1);
            }
            searchHistoryManager.LJI();
        }
        InterfaceC2258711DMc interfaceC2258711DMc = this.l;
        if (interfaceC2258711DMc != null) {
            interfaceC2258711DMc.D5(text, searchType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [androidx.lifecycle.LifecycleOwner] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.view.ViewGroup, com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper, java.lang.Object] */
    public final void LIZLLL(FragmentActivity activity, Scene scene, Fragment fragment, final EditText editText, final ImageView clearImageView, DuxTextView cancelTextView, boolean z, boolean z2, boolean z3, InterfaceC2258711DMc interfaceC2258711DMc, C1DMG c1dmg, boolean z4, InterfaceC2258751DMg interfaceC2258751DMg) {
        LiveData liveData;
        LiveData liveData2;
        View view;
        ?? LIZLLL;
        LifecycleOwner lifecycleOwnerLIZLLL;
        MutableLiveData<ChooseMusicDataModel.SearchState> mutableLiveDataEl1;
        View view2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(clearImageView, "clearImageView");
        Intrinsics.checkNotNullParameter(cancelTextView, "cancelTextView");
        this.a = activity;
        this.b = scene;
        this.c = fragment;
        this.d = interfaceC2258751DMg;
        this.e = editText;
        this.f = z;
        this.g = z2;
        this.l = interfaceC2258711DMc;
        this.o = z4;
        if (this.i == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SearchMusicIntermediateView searchMusicIntermediateView = new SearchMusicIntermediateView(context, null);
            if (c1dmg != null) {
                this.p = c1dmg;
                searchMusicIntermediateView.setPageDate(c1dmg);
            }
            this.n = z3;
            searchMusicIntermediateView.e = activity;
            searchMusicIntermediateView.h = scene;
            if (scene == null || (view2 = scene.getView()) == null || (lifecycleOwnerLIZLLL = C0R66.LIZLLL(view2, activity)) == null) {
                lifecycleOwnerLIZLLL = activity;
            }
            searchMusicIntermediateView.f = lifecycleOwnerLIZLLL;
            searchMusicIntermediateView.b = this;
            searchMusicIntermediateView.g = z3;
            searchMusicIntermediateView.n = interfaceC2258751DMg;
            searchMusicIntermediateView.c.setSearchMusicMiddlePageLynxHandler(interfaceC2258751DMg);
            Scene scene2 = searchMusicIntermediateView.h;
            FragmentActivity fragmentActivity = searchMusicIntermediateView.e;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                fragmentActivity = null;
            }
            ChooseMusicDataModel chooseMusicDataModelLIZIZ = C21420018lP.LIZIZ(fragmentActivity, scene2);
            searchMusicIntermediateView.f8905m = chooseMusicDataModelLIZIZ;
            if (chooseMusicDataModelLIZIZ != null && (mutableLiveDataEl1 = chooseMusicDataModelLIZIZ.el1()) != null) {
                LifecycleOwner lifecycleOwner = searchMusicIntermediateView.f;
                if (lifecycleOwner == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                    lifecycleOwner = null;
                }
                mutableLiveDataEl1.observe(lifecycleOwner, new C1882510yyk(new ALambdaS932S0100000_48(searchMusicIntermediateView, 72)));
            }
            addView(searchMusicIntermediateView);
            this.i = searchMusicIntermediateView;
        }
        if (this.j == null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            SearchMusicSugView searchMusicSugView = new SearchMusicSugView(context2, null);
            searchMusicSugView.c = activity;
            searchMusicSugView.f = scene;
            if (scene != null && (view = scene.getView()) != null && (LIZLLL = C0R66.LIZLLL(view, activity)) != 0) {
                activity = LIZLLL;
            }
            searchMusicSugView.d = activity;
            searchMusicSugView.e = this;
            addView(searchMusicSugView);
            this.j = searchMusicSugView;
        }
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Qe6
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 3) {
                    ChooseMusicDataModel viewModel = this.a.getViewModel();
                    if (viewModel != null) {
                        viewModel.L = "click_keyboard";
                    }
                    SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.a;
                    Object text = editText.getText();
                    if (text == null) {
                        text = "";
                    }
                    searchMusicIntermediateWrapper.LJIIIIZZ(text.toString());
                    return true;
                }
                return false;
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: X.1DMb
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strValueOf = String.valueOf(editable);
                ImageView imageView = clearImageView;
                SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this;
                searchMusicIntermediateWrapper.getClass();
                int i = 0;
                if (strValueOf.length() == 0 || 0 != 0 || searchMusicIntermediateWrapper.getVisibility() == 8) {
                    i = 8;
                }
                imageView.setVisibility(i);
                if (Intrinsics.areEqual(this.getLastKeyWordInEditText(), strValueOf)) {
                    return;
                }
                this.setLastKeyWordInEditText(strValueOf);
                this.LJII(strValueOf);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(clearImageView, new ACListenerS7S0300000_6(editText, this, interfaceC2258711DMc, 23));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelTextView, new ACListenerS40S0100000_2((Object) this, 1549));
        this.k = clearImageView;
        Fragment fragment2 = this.c;
        if (fragment2 != null) {
            ChooseMusicDataModel viewModel = getViewModel();
            if (viewModel != null && (liveData2 = (LiveData) viewModel.F.getValue()) != null) {
                liveData2.observe(fragment2, new C1307004xF(new ALambdaS932S0100000_48((SearchMusicIntermediateWrapper) this, 73)));
            }
            ChooseMusicDataModel viewModel2 = getViewModel();
            if (viewModel2 != null && (liveData = (LiveData) viewModel2.G.getValue()) != null) {
                liveData.observe(fragment2, new C1307004xF(new ALambdaS922S0100000_38((SearchMusicIntermediateWrapper) this, 132)));
            }
        }
    }
}
