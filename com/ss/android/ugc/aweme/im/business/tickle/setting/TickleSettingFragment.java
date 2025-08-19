package com.ss.android.ugc.aweme.im.business.tickle.setting;

import X.AbstractC397400FbL;
import X.C0FXB;
import X.C1847520y4J;
import X.C1849150y6w;
import X.C1849180y6z;
import X.C1849200y71;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C561100Lsn;
import X.C561120Lsp;
import X.C959900ayf;
import X.InterfaceC1739370vFs;
import X.InterfaceC1834940xk1;
import X.InterfaceC1847080y3b;
import X.InterfaceC559030LpS;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExpGroup;
import com.ss.android.ugc.aweme.im.business.tickle.setting.vm.TickleSettingVM;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.Regex;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class TickleSettingFragment extends AbstractC397400FbL implements InterfaceC1834940xk1 {
    public final Lazy g = ViewExtentionKt.LIZJ(R.id._01e_res_0x7f0aafca, this);
    public final Lazy h = ViewExtentionKt.LIZJ(R.id.title_bar, this);
    public final Lazy j = ViewExtentionKt.LIZJ(R.id._3ew_res_0x7f0abf1c, this);
    public final Lazy k = ViewExtentionKt.LIZJ(R.id.hyg, this);
    public final Lazy l = ViewExtentionKt.LIZJ(R.id.i8b, this);

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10559m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 296));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 349));
    public C1849150y6w o;
    public boolean p;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "tickle_setting";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/tickle/setting/TickleSettingFragment";
    }

    @Override // X.AbstractC397400FbL, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TickleSettingFragment";
    }

    public final TickleSettingVM JV() {
        return (TickleSettingVM) this.n.getValue();
    }

    public final TextView KV() {
        return (TextView) this.j.getValue();
    }

    public final ViewGroup MV() {
        return (ViewGroup) this.g.getValue();
    }

    public final EditText getEditText() {
        return (EditText) this.k.getValue();
    }

    @Override // X.InterfaceC1834940xk1
    public final boolean jN() {
        C1849150y6w c1849150y6w = this.o;
        if (c1849150y6w != null && c1849150y6w.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1849150y6w c1849150y6w = this.o;
        if (c1849150y6w != null && c1849150y6w.LJIIIZ) {
            TimonTransmit.android_view_View_postDelayed(getEditText(), new Runnable() { // from class: X.0kCr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getEditText().requestFocus();
                    KeyboardUtils.dismissKeyboard(this.a.getEditText());
                }
            }, 100L);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1849150y6w c1849150y6w = this.o;
        if (c1849150y6w != null && c1849150y6w.LJIIIZ) {
            getEditText().clearFocus();
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy  isConfigChange: ");
        sb.append(this.p);
        sb.append("  isLargeScreen: ");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getPad().LJFF());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (platformAbility.getPad().LJFF() && this.p) {
            KeyboardUtils.dismissKeyboard(getEditText());
        }
        super.onDestroy();
        C1849150y6w c1849150y6w = this.o;
        if (c1849150y6w != null) {
            c1849150y6w.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.p = true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1847520y4J> mutableLiveData2;
        MutableLiveData<C959900ayf> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.p = false;
        ((ImTextTitleBar) this.h.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0y4K
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                MutableLiveData<C1847520y4J> mutableLiveData4;
                MutableLiveData<C959900ayf> mutableLiveData5;
                if (NoDoubleClickUtils.isDoubleClick(((ImTextTitleBar) this.LIZ.h.getValue()).getRightTexView())) {
                    return;
                }
                C1847540y4L c1847540y4L = (C1847540y4L) this.LIZ.f10559m.getValue();
                if (c1847540y4L.LJI == null) {
                    View viewInflate = LayoutInflater.from(c1847540y4L.LIZ).inflate(R.layout.__res_0x7f0d1c92, (ViewGroup) null);
                    c1847540y4L.LJ = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zpa);
                    c1847540y4L.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.npq);
                    if (viewInflate != null) {
                        ViewExtensionFunctionsKt.onDebounceClick(500L, viewInflate, new ALambdaS920S0100000_36(c1847540y4L, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                    }
                    Intrinsics.checkNotNull(viewInflate);
                    TickleSettingVM tickleSettingVM = c1847540y4L.LIZIZ;
                    if (tickleSettingVM != null && (mutableLiveData5 = tickleSettingVM.a) != null) {
                        mutableLiveData5.observe(c1847540y4L.LIZLLL, new C0K1E(new ALambdaS920S0100000_36(c1847540y4L, 148)));
                    }
                    TickleSettingVM tickleSettingVM2 = c1847540y4L.LIZIZ;
                    if (tickleSettingVM2 != null && (mutableLiveData4 = tickleSettingVM2.b) != null) {
                        mutableLiveData4.observe(c1847540y4L.LIZLLL, new C0K1E(new ALambdaS920S0100000_36(c1847540y4L, 149)));
                    }
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    builder.header(new C831970Wdc(c1847540y4L.LIZ, true));
                    builder.content(viewInflate);
                    builder.autoSwitchDayNight(true);
                    builder.useToneBg(true);
                    builder.adaptNavBarColor(true, null);
                    c1847540y4L.LJI = builder.build();
                }
                if (!ViewExtentionKt.LIZIZ(c1847540y4L.LJI)) {
                    TickleSettingVM tickleSettingVM3 = c1847540y4L.LIZIZ;
                    if (tickleSettingVM3 != null) {
                        C1725450utQ.LIZLLL("show", tickleSettingVM3.g, tickleSettingVM3.h);
                    }
                    DuxBasicPanel duxBasicPanel = c1847540y4L.LJI;
                    if (duxBasicPanel != null) {
                        duxBasicPanel.show(c1847540y4L.LIZJ, "tickle_allow_switch_dialog");
                    }
                }
            }
        });
        C1849200y71 c1849200y71 = new C1849200y71(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.Transparent), 10);
        ViewGroup viewGroup = (ViewGroup) this.l.getValue();
        EditText editText = getEditText();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.o = new C1849150y6w(new C1849180y6z(viewGroup, editText, null, null, contextRequireContext, new InterfaceC1739370vFs() { // from class: X.0xdq
            @Override // X.InterfaceC1739370vFs
            public final void LIZ(int i, boolean z) {
            }

            @Override // X.InterfaceC1739370vFs
            public final void LIZIZ(int i, boolean z) {
                int iRoundToInt;
                if (z) {
                    TextView textViewKV = this.LIZ.KV();
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (!platformAbility.getPad().isPad() && !platformAbility.getPad().isFold()) {
                        iRoundToInt = (-i) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = -i;
                    }
                    textViewKV.setTranslationY(iRoundToInt);
                    if (this.LIZ.MV().getY() + this.LIZ.MV().getHeight() > this.LIZ.KV().getY()) {
                        this.LIZ.MV().setTranslationY((-((this.LIZ.MV().getY() + this.LIZ.MV().getHeight()) - this.LIZ.KV().getY())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        return;
                    } else {
                        this.LIZ.MV().setTranslationY(0.0f);
                        return;
                    }
                }
                this.LIZ.KV().setTranslationY(0.0f);
                this.LIZ.MV().setTranslationY(0.0f);
            }
        }, 0, c1849200y71, null, null, 1868));
        final EditText editText2 = getEditText();
        editText2.setFilters(new InputFilter[]{new InputFilter() { // from class: X.0BBn
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                String string = charSequence.toString();
                Intrinsics.checkNotNull(charSequence);
                String strReplace = new Regex("[ \\n\\r]").replace(charSequence, "");
                if (Intrinsics.areEqual(string, strReplace)) {
                    return null;
                }
                return strReplace;
            }
        }});
        editText2.addTextChangedListener(new TextWatcher() { // from class: X.0y2d
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TickleSettingVM tickleSettingVMJV = this.a.JV();
                if (tickleSettingVMJV != null) {
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    String string = charSequence.toString();
                    boolean z = !Intrinsics.areEqual(string, tickleSettingVMJV.f);
                    IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTextChanged text:");
                    sb.append(string);
                    sb.append("<< origin:");
                    sb.append(tickleSettingVMJV.f);
                    sb.append("<< enable: ");
                    sb.append(z);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                    tickleSettingVMJV.c.setValue(Boolean.valueOf(z));
                }
            }
        });
        if (bundle == null || !this.p) {
            TimonTransmit.android_view_View_postDelayed(editText2, new Runnable() { // from class: X.0gGO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    editText2.requestFocus();
                    KeyboardUtils.openKeyboardImplicit(editText2);
                }
            }, 100L);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(KV(), new ACListenerS65S0100000_28(this, 44));
        TickleSettingVM tickleSettingVMJV = JV();
        if (tickleSettingVMJV != null && (mutableLiveData3 = tickleSettingVMJV.a) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C0FXB(new ALambdaS920S0100000_36(this, 150)));
        }
        TickleSettingVM tickleSettingVMJV2 = JV();
        if (tickleSettingVMJV2 != null && (mutableLiveData2 = tickleSettingVMJV2.b) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new C0FXB(new ALambdaS920S0100000_36(this, 151)));
        }
        TickleSettingVM tickleSettingVMJV3 = JV();
        if (tickleSettingVMJV3 != null && (mutableLiveData = tickleSettingVMJV3.c) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C0FXB(new ALambdaS920S0100000_36(this, 152)));
        }
        TickleSettingVM tickleSettingVMJV4 = JV();
        if (tickleSettingVMJV4 != null) {
            tickleSettingVMJV4.a.postValue(tickleSettingVMJV4.e);
            String str = tickleSettingVMJV4.g;
            String str2 = tickleSettingVMJV4.h;
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str);
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("enter_method", str2);
            c1849320y7D.LJJIFFI("exp_group", IMTickleExpGroup.LIZ());
            C561100Lsn.LIZ(c1849320y7D, "tanyitan_setting_page_show");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c91, viewGroup, false);
    }
}
