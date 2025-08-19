package com.ss.android.ugc.aweme.anchor;

import X.AnonymousClass1066;
import X.C0XH9;
import X.C1017930cUG;
import X.C106I;
import X.C106W;
import X.C108W;
import X.C1321660kO9;
import X.C19262910Ho;
import X.C833740WgT;
import X.C849740XEz;
import X.InterfaceC1017920cUF;
import X.InterfaceC1419505aI;
import X.InterfaceC833770WgW;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.AnchorSearchFragment;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorAdapterService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class AnchorSearchFragment extends C19262910Ho implements C0XH9<AnchorCell>, InterfaceC1017920cUF {
    public BaseListPresenter<C108W> f;
    public C108W g;
    public C833740WgT h;
    public C849740XEz j;
    public C849740XEz k;
    public LoadMoreAdapter<RecyclerView.ViewHolder> l;
    public Map<Integer, View> e = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8599m = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(40));

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/anchor/AnchorSearchFragment";
    }

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorSearchFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<AnchorCell> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
        boolean z = false;
        if (loadMoreAdapter != null && loadMoreAdapter.a == 0) {
            z = true;
        }
        return !z;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        BaseListPresenter<C108W> baseListPresenter = this.f;
        if (baseListPresenter != null) {
            baseListPresenter.unBindView();
            baseListPresenter.unBindModel();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(1);
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pyb)).setVisibility(0);
    }

    public final IAnchorAdapterService uV() {
        Object value = this.f8599m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAnchorAdapterService) value;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        String string = StringsKt__StringsKt.trim((CharSequence) ((EditText) _$_findCachedViewById(R.id.w8e)).getText().toString()).toString();
        BaseListPresenter<C108W> baseListPresenter = this.f;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4, string);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        _$_findCachedViewById(R.id._3pq_res_0x7f0ac0d6).setVisibility(0);
        _$_findCachedViewById(R.id._3pp_res_0x7f0ac0d5).setVisibility(0);
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pyb)).setVisibility(8);
        _$_findCachedViewById(R.id.vqn).setVisibility(8);
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    public final void vV() {
        _$_findCachedViewById(R.id._3pq_res_0x7f0ac0d6).setVisibility(8);
        _$_findCachedViewById(R.id._3pp_res_0x7f0ac0d5).setVisibility(8);
        _$_findCachedViewById(R.id.vqn).setVisibility(8);
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pyb)).setVisibility(8);
        C833740WgT c833740WgT = this.h;
        if (c833740WgT != null) {
            String[] stringArray = c833740WgT.LIZIZ.getStringArray(c833740WgT.LIZ, new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            List<?> mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
            if (mutableList != null) {
                C849740XEz c849740XEz = this.j;
                if (c849740XEz == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHistoryAdapter");
                } else {
                    c849740XEz.setItems(mutableList);
                }
                C849740XEz c849740XEz2 = this.j;
                if (c849740XEz2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mHistoryAdapter");
                } else {
                    c849740XEz2.notifyDataSetChanged();
                }
                if (mutableList.size() > 2) {
                    _$_findCachedViewById(R.id.dux).setVisibility(0);
                }
            }
        }
    }

    public final void wV() {
        BaseListPresenter<C108W> baseListPresenter = this.f;
        if (baseListPresenter != null) {
            String history = StringsKt__StringsKt.trim((CharSequence) ((EditText) _$_findCachedViewById(R.id.w8e)).getText().toString()).toString();
            if (!TextUtils.isEmpty(history)) {
                baseListPresenter.sendRequest(1, history);
                _$_findCachedViewById(R.id.vqm).setVisibility(8);
                _$_findCachedViewById(R.id.dux).setVisibility(8);
                C1321660kO9.LIZ(getContext(), _$_findCachedViewById(R.id.w8e));
                C833740WgT c833740WgT = this.h;
                if (c833740WgT != null) {
                    Intrinsics.checkNotNullParameter(history, "history");
                    String[] stringArray = c833740WgT.LIZIZ.getStringArray(c833740WgT.LIZ, new String[0]);
                    Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                    c833740WgT.LIZIZ.storeStringArray(c833740WgT.LIZ, (String[]) CollectionsKt___CollectionsKt.take(ArraysKt___ArraysKt.distinct(ArraysKt___ArraysJvmKt.plus((Object[]) new String[]{history}, (Object[]) stringArray)), 10).toArray(new String[0]));
                }
            }
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(z ? 1 : 0);
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(2);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            ((EditText) _$_findCachedViewById(R.id.w8e)).getText().clear();
            C1321660kO9.LIZ(getContext(), _$_findCachedViewById(R.id.w8e));
        }
    }

    @Override // X.C19262910Ho, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        C849740XEz c849740XEzLIZJ;
        String string;
        super.onActivityCreated(bundle);
        final C849740XEz c849740XEz = new C849740XEz();
        KeyEventDispatcher.Component activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.anchor.IFragmentNavigation");
        AnonymousClass1066 anonymousClass1066 = new AnonymousClass1066((C106W) activity);
        anonymousClass1066.c = new InterfaceC833770WgW<String>() { // from class: X.0Wsb
            @Override // X.InterfaceC833770WgW
            public final void LIZ(View view, String str) {
                String item = str;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                AnchorSearchFragment anchorSearchFragment = this.LIZ;
                ((TextView) anchorSearchFragment._$_findCachedViewById(R.id.w8e)).setText(item);
                ((EditText) anchorSearchFragment._$_findCachedViewById(R.id.w8e)).setSelection(item.length());
                anchorSearchFragment.wV();
            }
        };
        anonymousClass1066.d = new InterfaceC1419505aI() { // from class: X.0WgU
            /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
            @Override // X.InterfaceC1419505aI
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.lang.String r11) {
                /*
                    r10 = this;
                    java.lang.String r0 = "keyWord"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    X.0XEz r3 = r1
                    com.ss.android.ugc.aweme.anchor.AnchorSearchFragment r5 = r2
                    X.0WgT r8 = r5.h
                    if (r8 == 0) goto L36
                    com.bytedance.keva.Keva r2 = r8.LIZIZ
                    java.lang.String r1 = r8.LIZ
                    r9 = 0
                    java.lang.String[] r0 = new java.lang.String[r9]
                    java.lang.String[] r7 = r2.getStringArray(r1, r0)
                    java.lang.String r0 = "getStringArray(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r6.<init>()
                    int r4 = r7.length
                    r2 = 0
                L24:
                    if (r2 >= r4) goto L3c
                    r1 = r7[r2]
                    boolean r0 = android.text.TextUtils.equals(r1, r11)
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L33
                    r6.add(r1)
                L33:
                    int r2 = r2 + 1
                    goto L24
                L36:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    goto L61
                L3c:
                    java.lang.String[] r0 = new java.lang.String[r9]
                    java.lang.Object[] r2 = r6.toArray(r0)
                    java.lang.String[] r2 = (java.lang.String[]) r2
                    com.bytedance.keva.Keva r1 = r8.LIZIZ
                    java.lang.String r0 = r8.LIZ
                    r1.storeStringArray(r0, r2)
                    if (r2 == 0) goto L36
                    int r1 = r2.length
                    r0 = 2
                    if (r1 > r0) goto L5d
                    r0 = 2131369244(0x7f0a1d1c, float:1.835846E38)
                    android.view.View r1 = r5._$_findCachedViewById(r0)
                    r0 = 8
                    r1.setVisibility(r0)
                L5d:
                    java.util.List r0 = kotlin.collections.ArraysKt.toMutableList(r2)
                L61:
                    r3.setItems(r0)
                    X.0XEz r0 = r1
                    r0.notifyDataSetChanged()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C833750WgU.LIZIZ(java.lang.String):void");
            }
        };
        c849740XEz.LLLLJI(String.class, anonymousClass1066);
        this.j = c849740XEz;
        C106I c106iLIZIZ = uV().LIZIZ(C19262910Ho.d, (C106W) getActivity());
        C849740XEz c849740XEz2 = null;
        if (c106iLIZIZ != null) {
            c849740XEzLIZJ = c106iLIZIZ.LIZJ();
        } else {
            c849740XEzLIZJ = null;
        }
        this.k = c849740XEzLIZJ;
        this.f = new BaseListPresenter<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor_search_history");
        sb.append(C19262910Ho.d.name());
        this.h = new C833740WgT(StringBuilderCache.release(sb));
        this.g = new C108W(C19262910Ho.d.getTYPE());
        BaseListPresenter<C108W> baseListPresenter = this.f;
        if (baseListPresenter != null) {
            baseListPresenter.LJJ(this);
        }
        BaseListPresenter<C108W> baseListPresenter2 = this.f;
        if (baseListPresenter2 != null) {
            baseListPresenter2.bindModel(this.g);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c2o), new ACListenerS40S0100000_2(this, 1435));
        TextView textView = (TextView) _$_findCachedViewById(R.id.w8e);
        Context context = getContext();
        if (context != null) {
            string = context.getString(uV().LIZJ(C19262910Ho.d).LIZ());
        } else {
            string = null;
        }
        textView.setHint(string);
        ((TextView) _$_findCachedViewById(R.id.w8e)).setImeOptions(3);
        ((TextView) _$_findCachedViewById(R.id.w8e)).setInputType(1);
        ((TextView) _$_findCachedViewById(R.id.w8e)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Wsc
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                if (i != 3 && i != 4 && (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return false;
                }
                this.a.wV();
                return true;
            }
        });
        ((TextView) _$_findCachedViewById(R.id.w8e)).addTextChangedListener(new TextWatcher() { // from class: X.0WgV
            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ((ImageView) this.a._$_findCachedViewById(R.id.w6s)).setVisibility(4);
                } else {
                    ((ImageView) this.a._$_findCachedViewById(R.id.w6s)).setVisibility(0);
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                this.a._$_findCachedViewById(R.id.vqm).setVisibility(0);
                this.a.vV();
            }
        });
        _$_findCachedViewById(R.id.w8e).setFocusable(true);
        _$_findCachedViewById(R.id.w8e).setFocusableInTouchMode(true);
        _$_findCachedViewById(R.id.w8e).requestFocus();
        Context context2 = getContext();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w8e);
        if (context2 != null && view_$_findCachedViewById != null) {
            try {
                view_$_findCachedViewById.requestFocus();
                Object systemService = context2.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).showSoftInput(view_$_findCachedViewById, 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adk", "skboa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.w6s), new ACListenerS40S0100000_2(this, 1436));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dux), new ACListenerS57S0100000_20(this, 61));
        this.l = LoadMoreAdapter.LLLLIL(this.k, null);
        ((RecyclerView) _$_findCachedViewById(R.id.vqn)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.vqn)).setAdapter(this.l);
        ((RecyclerView) _$_findCachedViewById(R.id.vqn)).setOnFlingListener(new C1017930cUG((RecyclerView) _$_findCachedViewById(R.id.vqn), this));
        ((RecyclerView) _$_findCachedViewById(R.id.vqm)).setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.vqm);
        C849740XEz c849740XEz3 = this.j;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHistoryAdapter");
        } else {
            c849740XEz2 = c849740XEz3;
        }
        recyclerView.setAdapter(c849740XEz2);
        vV();
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<AnchorCell> list, boolean z) {
        C849740XEz c849740XEz;
        if (list != null && !list.isEmpty() && (c849740XEz = this.k) != null) {
            c849740XEz.setItems(list);
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(z ? 1 : 0);
        }
        C849740XEz c849740XEz2 = this.k;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        uV().LIZ(C19262910Ho.d).LIZIZ();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<AnchorCell> list, boolean z) {
        _$_findCachedViewById(R.id._3pq_res_0x7f0ac0d6).setVisibility(8);
        _$_findCachedViewById(R.id._3pp_res_0x7f0ac0d5).setVisibility(8);
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pyb)).setVisibility(8);
        _$_findCachedViewById(R.id.vqn).setVisibility(0);
        if (list != null && !list.isEmpty()) {
            C849740XEz c849740XEz = this.k;
            if (c849740XEz != null) {
                c849740XEz.setItems(list);
            }
            LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.l;
            if (loadMoreAdapter != null) {
                loadMoreAdapter.LLLLJI(z ? 1 : 0);
            }
            C849740XEz c849740XEz2 = this.k;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyDataSetChanged();
            }
            uV().LIZ(C19262910Ho.d).LIZIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d00cf, viewGroup, false);
    }
}
