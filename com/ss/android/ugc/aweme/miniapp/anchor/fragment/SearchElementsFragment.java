package com.ss.android.ugc.aweme.miniapp.anchor.fragment;

import X.C0XH9;
import X.C0XNL;
import X.C1017930cUG;
import X.InterfaceC1017920cUF;
import android.content.SharedPreferences;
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
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.miniapp.anchor.MoreElementsActivity;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.HistoryAdapter;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.MediumSearchAdapter;
import com.ss.android.ugc.aweme.miniapp.anchor.model.ElementSearchModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes22.dex */
public class SearchElementsFragment<E, VH extends RecyclerView.ViewHolder> extends Fragment implements C0XH9<E>, InterfaceC1017920cUF, SceneInterface {
    public String c;
    public String d;
    public EditText e;
    public RecyclerView f;
    public MediumSearchAdapter g;
    public LoadMoreAdapter h;
    public DmtLoadingLayout j;
    public DmtTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f11241m;
    public HistoryAdapter n;
    public DmtTextView o;
    public BaseListPresenter p;
    public ElementSearchModel q;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp/anchor/fragment/SearchElementsFragment";
    }

    public String getSceneSimpleName() {
        return "SearchElementsFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<E> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.h.LLLLJI(1);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.j.setVisibility(0);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        if (this.h.a != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        BaseListPresenter baseListPresenter = this.p;
        if (baseListPresenter != null) {
            baseListPresenter.unBindModel();
            this.p.unBindView();
        }
        super.onDestroy();
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        BaseListPresenter baseListPresenter = this.p;
        if (baseListPresenter == null) {
            return;
        }
        baseListPresenter.sendRequest(4);
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        this.j.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void uV() {
        this.f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.h = LoadMoreAdapter.LLLLIL(this.g, null);
        RecyclerView recyclerView = this.f;
        recyclerView.setOnFlingListener(new C1017930cUG(recyclerView, this));
        this.f.setAdapter(this.h);
        this.f.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment.6
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                SearchElementsFragment searchElementsFragment;
                ElementSearchModel elementSearchModel;
                super.onScrollStateChanged(recyclerView2, i);
                if (i == 0 && (elementSearchModel = (searchElementsFragment = SearchElementsFragment.this).q) != null && searchElementsFragment.f != null && searchElementsFragment.p != null && searchElementsFragment.h != null) {
                    if (elementSearchModel.isHasMore() && !SearchElementsFragment.this.q.isNewDataEmpty()) {
                        if (!SearchElementsFragment.this.f.canScrollVertically(1)) {
                            SearchElementsFragment.this.p.sendRequest(4, SearchElementsFragment.this.d);
                            return;
                        }
                        return;
                    }
                    SearchElementsFragment.this.h.LLLLJI(3);
                }
            }
        });
        this.h.LLLLJI(0);
    }

    public final void vV() {
        String string = KevaSpAopHook.getSharedPreferences(getContext(), this.c, 0).getString(this.c, "");
        if (string.equals("")) {
            return;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        HistoryAdapter historyAdapter = this.n;
        ((ArrayList) historyAdapter.a).clear();
        ((ArrayList) historyAdapter.a).addAll(arrayList);
        historyAdapter.notifyDataSetChanged();
        if (arrayList.size() > 2) {
            this.o.setVisibility(0);
        }
    }

    public void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c2o), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, getClass().getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                MoreElementsActivity moreElementsActivity = (MoreElementsActivity) SearchElementsFragment.this.getActivity();
                Fragment fragment = this;
                FragmentTransaction fragmentTransactionBeginTransaction = moreElementsActivity.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                if (moreElementsActivity.getCurrentFocus() != null) {
                    ((InputMethodManager) moreElementsActivity.getSystemService("input_method")).hideSoftInputFromWindow(moreElementsActivity.getCurrentFocus().getWindowToken(), 0);
                }
                moreElementsActivity.b.pop();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.fra.SearchElementsFragment$1", "com_ss_android_ugc_aweme_miniapp_anchor_fragment_SearchElementsFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        EditText editText = (EditText) findViewById(R.id.w8e);
        this.e = editText;
        editText.setImeOptions(3);
        this.e.setInputType(1);
        this.e.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment.2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 3 || i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
                    SearchElementsFragment.this.wV();
                    return false;
                }
                return false;
            }
        });
        this.e.addTextChangedListener(new TextWatcher() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment.3
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                SearchElementsFragment.this.f11241m.setVisibility(0);
                SearchElementsFragment searchElementsFragment = SearchElementsFragment.this;
                searchElementsFragment.k.setVisibility(8);
                searchElementsFragment.l.setVisibility(8);
                searchElementsFragment.j.setVisibility(8);
                searchElementsFragment.f.setVisibility(8);
                SearchElementsFragment.this.vV();
            }
        });
        EditText editText2 = this.e;
        editText2.setFocusable(true);
        editText2.setFocusableInTouchMode(true);
        editText2.requestFocus();
        ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(editText2, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.w6s), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, getClass().getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                SearchElementsFragment.this.e.setText("");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.fra.SearchElementsFragment$4", "com_ss_android_ugc_aweme_miniapp_anchor_fragment_SearchElementsFragment$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.j = (DmtLoadingLayout) findViewById(R.id.pyb);
        this.f = (RecyclerView) findViewById(R.id.vqn);
        this.k = (DmtTextView) findViewById(R.id._3pq_res_0x7f0ac0d6);
        this.l = (DmtTextView) findViewById(R.id._3pp_res_0x7f0ac0d5);
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.dux);
        this.o = dmtTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.SearchElementsFragment.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, getClass().getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view) {
                String simpleName;
                SearchElementsFragment searchElementsFragment = SearchElementsFragment.this;
                KevaSpAopHook.getSharedPreferences(searchElementsFragment.getContext(), searchElementsFragment.c, 0).edit().clear().apply();
                searchElementsFragment.o.setVisibility(0);
                HistoryAdapter historyAdapter = SearchElementsFragment.this.n;
                ((ArrayList) historyAdapter.a).clear();
                historyAdapter.notifyDataSetChanged();
                SearchElementsFragment.this.o.setVisibility(8);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.fra.SearchElementsFragment$5", "com_ss_android_ugc_aweme_miniapp_anchor_fragment_SearchElementsFragment$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.f11241m = (RecyclerView) findViewById(R.id.vqm);
        uV();
        this.f11241m.setLayoutManager(new LinearLayoutManager(getContext()));
        HistoryAdapter historyAdapter = new HistoryAdapter(this);
        this.n = historyAdapter;
        this.f11241m.setAdapter(historyAdapter);
    }

    public final void wV() {
        if (this.p != null) {
            String strTrim = this.e.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            this.d = strTrim;
            this.p.sendRequest(1, strTrim);
            this.f11241m.setVisibility(8);
            FragmentActivity activity = getActivity();
            if (activity.getCurrentFocus() != null) {
                ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 0);
            }
            if (strTrim.length() >= 1) {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(getContext(), this.c, 0);
                ArrayList arrayList = new ArrayList(Arrays.asList(sharedPreferences.getString(this.c, "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
                if (arrayList.size() > 0) {
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (strTrim.equals(arrayList.get(i))) {
                            arrayList.remove(i);
                            break;
                        }
                        i++;
                    }
                    arrayList.add(0, strTrim);
                    if (arrayList.size() > 10) {
                        arrayList.remove(10);
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((String) arrayList.get(i2));
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(StringBuilderCache.release(sb2));
                    }
                    sharedPreferences.edit().putString(this.c, sb.toString()).apply();
                } else {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    String str = this.c;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strTrim);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    editorEdit.putString(str, StringBuilderCache.release(sb3)).apply();
                }
            }
            this.o.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.h.LLLLJI(z ? 1 : 0);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.j.setVisibility(8);
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.h.LLLLJI(2);
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getArguments().getString("page_from");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        BaseListPresenter baseListPresenter = new BaseListPresenter();
        this.p = baseListPresenter;
        baseListPresenter.bindModel(this.q);
        this.p.LJJ(this);
        initView();
        vV();
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<E> list, boolean z) {
        if (!CollectionUtils.isEmpty(list)) {
            this.g.setData(list);
        }
        this.h.LLLLJI(z ? 1 : 0);
    }

    public void onRefreshResult(List<E> list, boolean z) {
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.j.setVisibility(8);
        this.f.setVisibility(0);
        this.g.setData(list);
        this.h.LLLLJI(z ? 1 : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d12b7, viewGroup, false);
    }
}
