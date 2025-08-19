package com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter;

import X.C0Z4V;
import X.C0Z4X;
import X.C1200500hEj;
import X.C1205060hM5;
import X.C1205140hMD;
import X.C1208520hRf;
import X.C897690Z3k;
import X.InterfaceC1197140h9J;
import X.InterfaceC1208750hS2;
import X.InterfaceC1208960hSN;
import Y.ACListenerS27S0300000_26;
import Y.AObjectS164S0100000_26;
import Y.AObserverS256S0100000_26;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.SwitchButtonConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.SwitchButtonTabConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes20.dex */
public final class AiCanvasSwitchPresenter<S> extends BaseAiComponentPresenter<S, C1208520hRf> {
    public final Lazy e;
    public final Lazy f;
    public final AObserverS256S0100000_26 g;
    public final AObjectS164S0100000_26 h;
    public boolean i;
    public final AObserverS256S0100000_26 j;

    /* JADX WARN: Multi-variable type inference failed */
    public final String V() {
        InterfaceC1208960hSN interfaceC1208960hSN;
        C1208520hRf c1208520hRf = (C1208520hRf) this.b;
        if (c1208520hRf != null && (interfaceC1208960hSN = c1208520hRf.LIZJ) != null) {
            return interfaceC1208960hSN.LIZ();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final SwitchButtonTabConfig W() {
        InterfaceC1208960hSN interfaceC1208960hSN;
        C1208520hRf c1208520hRf = (C1208520hRf) this.b;
        if (c1208520hRf != null && (interfaceC1208960hSN = c1208520hRf.LIZJ) != null) {
            return interfaceC1208960hSN.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<C1205060hM5> mutableLiveData;
        super.onUnBind();
        C1200500hEj.LIZIZ("AiCanvasSwitchPresenter", "onUnBind");
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.f.getValue();
        if (searchAiStreamControlManageVM != null && (mutableLiveData = searchAiStreamControlManageVM.f) != null) {
            mutableLiveData.removeObserver(this.j);
        }
    }

    public final void X() {
        NextLiveData<String> nextLiveData;
        List<SwitchButtonConfig> switcherButtons;
        TextView textView;
        List<SwitchButtonConfig> switcherButtons2;
        TextView textView2;
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.zrw).viewNullable();
        if (viewGroup != null) {
            int i = 0;
            if (viewGroup.getChildCount() <= 0) {
                SwitchButtonTabConfig switchButtonTabConfigW = W();
                if (switchButtonTabConfigW != null && (switcherButtons2 = switchButtonTabConfigW.getSwitcherButtons()) != null) {
                    for (SwitchButtonConfig switchButtonConfig : switcherButtons2) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getQContext().context()), R.layout.__res_0x7f0d0200, viewGroup, false);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof TextView) {
                            textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            if (textView2 != null) {
                                textView2.setText(switchButtonConfig.getName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS27S0300000_26(textView2, this, textView2, 4));
                            }
                        } else {
                            textView2 = null;
                        }
                        viewGroup.addView(textView2);
                    }
                }
            } else {
                SwitchButtonTabConfig switchButtonTabConfigW2 = W();
                if (switchButtonTabConfigW2 != null && (switcherButtons = switchButtonTabConfigW2.getSwitcherButtons()) != null) {
                    for (Object obj : switcherButtons) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        SwitchButtonConfig switchButtonConfig2 = (SwitchButtonConfig) obj;
                        Object objElementAtOrNull = SequencesKt___SequencesKt.elementAtOrNull(ViewGroupKt.getChildren(viewGroup), i);
                        if ((objElementAtOrNull instanceof TextView) && (textView = (TextView) objElementAtOrNull) != null) {
                            textView.setText(switchButtonConfig2.getName());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS27S0300000_26(textView, this, textView, 5));
                        }
                        i = i2;
                    }
                }
            }
        }
        C897690Z3k c897690Z3k = (C897690Z3k) this.e.getValue();
        if (c897690Z3k != null && (nextLiveData = c897690Z3k.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), this.g);
        }
        C897690Z3k c897690Z3k2 = (C897690Z3k) this.e.getValue();
        if (c897690Z3k2 != null) {
            c897690Z3k2.a.setValue(V());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiCanvasSwitchPresenter(InterfaceC1208750hS2<S, C1208520hRf> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiCanvasSwitchPresenter) this, 465));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiCanvasSwitchPresenter) this, 466));
        this.g = new AObserverS256S0100000_26(this, 34);
        this.h = new AObjectS164S0100000_26(this, 102);
        this.j = new AObserverS256S0100000_26(this, 33);
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    public final void U(C1208520hRf moduleModel) {
        MutableLiveData<C1205060hM5> mutableLiveData;
        C0Z4V c0z4vLIZ;
        C1205140hMD c1205140hMD;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C1200500hEj.LIZIZ("AiCanvasSwitchPresenter", "onBind");
        if (W() == null) {
            getQuery().gone();
        }
        X();
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null && (c0z4vLIZ = C0Z4X.LIZ(fragment)) != null && (c1205140hMD = c0z4vLIZ.b) != null && (interfaceC1197140h9JLJIILL = c1205140hMD.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL.LLJJJ(fragment, this.h);
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.f.getValue();
        if (searchAiStreamControlManageVM != null && (mutableLiveData = searchAiStreamControlManageVM.f) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), this.j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00df A[PHI: r10
      0x00df: PHI (r10v1 java.lang.Object) = (r10v0 java.lang.Object), (r10v9 java.lang.Object) binds: [B:60:0x00db, B:13:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e4 A[PHI: r8 r10
      0x00e4: PHI (r8v1 java.lang.Object) = (r8v0 java.lang.Object), (r8v7 java.lang.Object) binds: [B:63:0x00e0, B:16:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r10v2 java.lang.Object) = (r10v1 java.lang.Object), (r10v8 java.lang.Object) binds: [B:63:0x00e0, B:16:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e9 A[PHI: r7 r8 r10
      0x00e9: PHI (r7v1 java.lang.Object) = (r7v0 java.lang.Object), (r7v5 java.lang.Object) binds: [B:66:0x00e5, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r8v2 java.lang.Object) = (r8v1 java.lang.Object), (r8v6 java.lang.Object) binds: [B:66:0x00e5, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r10v3 java.lang.Object) = (r10v2 java.lang.Object), (r10v7 java.lang.Object) binds: [B:66:0x00e5, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ee A[PHI: r6 r7 r8 r10
      0x00ee: PHI (r6v1 java.lang.Object) = (r6v0 java.lang.Object), (r6v3 java.lang.Object) binds: [B:69:0x00ea, B:22:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r7v2 java.lang.Object) = (r7v1 java.lang.Object), (r7v4 java.lang.Object) binds: [B:69:0x00ea, B:22:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r8v3 java.lang.Object) = (r8v2 java.lang.Object), (r8v5 java.lang.Object) binds: [B:69:0x00ea, B:22:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r10v4 java.lang.Object) = (r10v3 java.lang.Object), (r10v6 java.lang.Object) binds: [B:69:0x00ea, B:22:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(boolean r20) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter.Y(boolean):void");
    }

    public final void Z(String str) {
        List<SwitchButtonConfig> switcherButtons;
        Object next;
        String name;
        AppCompatTextView appCompatTextView;
        SwitchButtonTabConfig switchButtonTabConfigW = W();
        if (switchButtonTabConfigW != null && (switcherButtons = switchButtonTabConfigW.getSwitcherButtons()) != null) {
            Iterator<T> it = switcherButtons.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SwitchButtonConfig) next).getFoldId(), V())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SwitchButtonConfig switchButtonConfig = (SwitchButtonConfig) next;
            if (switchButtonConfig != null && (name = switchButtonConfig.getName()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateUI: id ");
                sb.append(str);
                C1200500hEj.LIZIZ("AiCanvasSwitchPresenter", StringBuilderCache.release(sb));
                ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.zrw).viewNullable();
                if (viewGroup != null) {
                    for (View view : ViewGroupKt.getChildren(viewGroup)) {
                        if ((view instanceof DuxTextView) && (appCompatTextView = (AppCompatTextView) view) != null) {
                            if (Intrinsics.areEqual(appCompatTextView.getText(), name)) {
                                appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f080a29);
                                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.TextPrimary));
                                appCompatTextView.setTypeface(Typeface.DEFAULT_BOLD);
                            } else {
                                appCompatTextView.setBackground(null);
                                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060198));
                                appCompatTextView.setTypeface(Typeface.DEFAULT);
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }
}
