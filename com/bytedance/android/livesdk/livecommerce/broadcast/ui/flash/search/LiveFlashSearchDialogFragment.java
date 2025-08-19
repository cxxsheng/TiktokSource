package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search;

import X.C20579115Xu;
import X.C20579215Xv;
import X.C20579615Xz;
import X.C287000B6p;
import X.C548130LUy;
import X.InterfaceC533050Koe;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.ui.ec.widget.searchbar.ECSearchBar;
import com.bytedance.android.ui.ec.widget.titlebar.ECTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes38.dex */
public final class LiveFlashSearchDialogFragment extends ECBaseDialogFragment<C20579115Xu> {
    public static final C20579215Xv Companion = new Object() { // from class: X.15Xv
    };
    public C287000B6p adapter;
    public Function1<? super String, Unit> callback;
    public C20579615Xz eventHelper;
    public InterfaceC533050Koe searchRepository;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String property = "";
    public String title = "";
    public String searchHint = "";

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getAnimationType() {
        return 3;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0dcf;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/broadcast/ui/flash/search/LiveFlashSearchDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveFlashSearchDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ECDisplayUtils.LIZ(getContext()) * getContentHeightRatio()));
        layoutParams.gravity = 80;
        return layoutParams;
    }

    private final void configSearchBar() {
        final ECSearchBar eCSearchBar = (ECSearchBar) _$_findCachedViewById(R.id.sv9);
        if (eCSearchBar != null) {
            eCSearchBar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05JS
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    if (i == 3) {
                        this.a.searchInputText();
                        ECSearchBar eCSearchBar2 = eCSearchBar;
                        eCSearchBar2.hideSoftInput(eCSearchBar2);
                        return true;
                    }
                    return false;
                }
            });
            eCSearchBar.hideTextAction();
            eCSearchBar.setHint(this.searchHint);
            eCSearchBar.addTextChangedListener(new TextWatcher() { // from class: X.05JT
                public boolean a;

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    boolean z;
                    C20579115Xu viewModel;
                    if (editable != null && editable.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        View view_$_findCachedViewById = this.b._$_findCachedViewById(R.id.ldx);
                        if (view_$_findCachedViewById != null) {
                            view_$_findCachedViewById.setVisibility(0);
                        }
                        eCSearchBar.hideClear();
                        C20579115Xu viewModel2 = this.b.getViewModel();
                        if (viewModel2 != null) {
                            viewModel2.Yk1();
                        }
                        this.a = false;
                        return;
                    }
                    if (!this.a && (viewModel = this.b.getViewModel()) != null) {
                        viewModel.f.setValue(new ArrayList());
                    }
                    View view_$_findCachedViewById2 = this.b._$_findCachedViewById(R.id.ldx);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setVisibility(4);
                    }
                    eCSearchBar.showClear();
                    this.b.searchInputText();
                    this.a = true;
                }
            });
            eCSearchBar.setTextActionClickListener(new ACListenerS40S0100000_2(eCSearchBar, 808));
        }
    }

    private final void configTitleBar() {
        ECTitleBar eCTitleBar = (ECTitleBar) _$_findCachedViewById(R.id.title_bar);
        if (eCTitleBar != null) {
            eCTitleBar.setTitleText(this.title);
        }
        ECTitleBar eCTitleBar2 = (ECTitleBar) _$_findCachedViewById(R.id.title_bar);
        if (eCTitleBar2 != null) {
            eCTitleBar2.setLeftIconClickListener(new ACListenerS40S0100000_2(this, 809));
        }
    }

    private final void initObservers() {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        C20579115Xu viewModel = getViewModel();
        if (viewModel != null && (mutableLiveData3 = viewModel.g) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObjectS146S0100000_6(this, 104));
        }
        C20579115Xu viewModel2 = getViewModel();
        if (viewModel2 != null && (mutableLiveData2 = viewModel2.i) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS142S0100000_2(this, 50));
        }
        C20579115Xu viewModel3 = getViewModel();
        if (viewModel3 != null && (mutableLiveData = viewModel3.k) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS146S0100000_6(this, 105));
        }
    }

    public final void searchInputText() {
        String text;
        C20579115Xu viewModel;
        ECSearchBar eCSearchBar = (ECSearchBar) _$_findCachedViewById(R.id.sv9);
        if (eCSearchBar != null && (text = eCSearchBar.getText()) != null && (viewModel = getViewModel()) != null) {
            String searchText = StringsKt__StringsKt.trim((CharSequence) text).toString();
            Intrinsics.checkNotNullParameter(searchText, "searchText");
            Job job = viewModel.l;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            viewModel.l = BuildersKt__Builders_commonKt.launch$default(C548130LUy.LIZ(viewModel), Dispatchers.getMain().getImmediate(), null, new LiveFlashSearchViewModel$startSearch$1(viewModel, searchText, null), 2, null);
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveFlashSearchViewModel");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search:");
            sb.append(searchText);
            eCLoggerTag.i(StringBuilderCache.release(sb));
        }
    }

    public final void hideSoftInput(View view) {
        InputMethodManager inputMethodManager;
        Context context = getContext();
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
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

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Object value;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super String, Unit> function1 = this.callback;
        if (function1 != null) {
            C20579115Xu viewModel = getViewModel();
            if (viewModel == null || (mutableLiveData = viewModel.e) == null || (value = mutableLiveData.getValue()) == null) {
                value = "";
            }
            function1.invoke(value);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0159, code lost:
    
        ((java.util.ArrayList) r5.c).add(0, new X.C287020B6r(r3, "", kotlin.jvm.internal.Intrinsics.areEqual(r5.d.getValue(), r3)));
     */
    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityCreated(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashSearchDialogFragment.onActivityCreated(android.os.Bundle):void");
    }
}
