package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C05BR;
import X.C05BS;
import X.C0T3C;
import X.C0XNL;
import X.C1370950lfe;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1376050lns;
import X.C1CUO;
import X.C693630R2o;
import X.C741000SvH;
import X.C769860U1t;
import X.C770900U5t;
import X.InterfaceC1229990i0I;
import X.InterfaceC1360450lOi;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import X.InterfaceC2220008g7;
import X.InterfaceC950203gn;
import X.ViewTreeObserverOnDrawListenerC1370920lfb;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.transition.Slide;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.dmt.ui.widget.NoScrollViewPager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.VideoCoverEditTextTemplateHistoryAB;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.TextInputDialog;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.CoverNewTextStyleEditLayout;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewTextTemplateAdapter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes24.dex */
public final class NewCoverTextRootScene extends UIScene<C1370950lfe, C770900U5t> implements View.OnClickListener, ViewTreeObserver.OnGlobalLayoutListener, InterfaceC1360450lOi {
    public NoScrollViewPager a;
    public NoScrollViewPager b;
    public TextView c;
    public View d;
    public EditText e;
    public TextInputDialog f;
    public View g;
    public View h;
    public DuxTabLayout i;
    public DuxTabLayout j;
    public RecyclerView k;

    /* renamed from: m, reason: collision with root package name */
    public DuxTabLayout.Tab f13250m;
    public TextView n;
    public TextView o;
    public ColorSelectLayout p;
    public C1371290lgC q;
    public C05BR r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public NewTextTemplateAdapter f13251t;
    public InputMethodManager u;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;
    public final MutableLiveData<Pair<Integer, Integer>> l = new MutableLiveData<>(new Pair(-1, -1));
    public final C769860U1t v = new C769860U1t();
    public final MutableLiveData<Integer> A = new MutableLiveData<>(-1);
    public final Map<Integer, InterfaceC950203gn> B = new HashMap();
    public final ViewTreeObserverOnDrawListenerC1370920lfb C = new ViewTreeObserver.OnDrawListener() { // from class: X.0lfb
        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            NewCoverTextRootScene newCoverTextRootScene = this.a;
            if (!newCoverTextRootScene.w) {
                newCoverTextRootScene.w = true;
                newCoverTextRootScene.getUiActions().LIZ.invoke();
                newCoverTextRootScene.getUiActions().LIZIZ.invoke();
            }
        }
    };
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 483));

    @Override // X.InterfaceC1360450lOi
    public final void LLIZ() {
        getUiActions().LJFF.invoke();
    }

    public final float LLJJJ() {
        return ((Number) this.D.getValue()).floatValue();
    }

    public final View LLJJJIL() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogContentView");
        return null;
    }

    @Override // X.InterfaceC1360450lOi
    public final int getCount() {
        DuxTabLayout duxTabLayout = this.j;
        if (duxTabLayout != null) {
            return duxTabLayout.getTabCount();
        }
        return 0;
    }

    public final void LLJJL() {
        IBinder windowToken;
        this.x = false;
        InputMethodManager inputMethodManager = this.u;
        if (inputMethodManager != null) {
            View viewLLJJJIL = LLJJJIL();
            if (viewLLJJJIL != null) {
                windowToken = viewLLJJJIL.getWindowToken();
            } else {
                windowToken = null;
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        TextInputDialog textInputDialog = this.f;
        if (textInputDialog != null) {
            textInputDialog.dismiss();
        }
    }

    public final void LLJLLL() {
        ViewGroup viewGroup;
        View viewLLJJJIL = LLJJJIL();
        if ((viewLLJJJIL instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLLJJJIL) != null) {
            TransitionManager.beginDelayedTransition(viewGroup, new Slide(5));
        }
    }

    public final void LLL() {
        C1371290lgC c1371290lgC;
        NoScrollViewPager noScrollViewPager = this.a;
        if (noScrollViewPager != null && (c1371290lgC = (C1371290lgC) noScrollViewPager.findViewWithTag("tag_font_view")) != null) {
            c1371290lgC.LJFF();
        }
        C1371290lgC c1371290lgC2 = this.q;
        if (c1371290lgC2 != null) {
            c1371290lgC2.LJFF();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        NoScrollViewPager noScrollViewPager = this.a;
        if (noScrollViewPager != null && (viewTreeObserver = noScrollViewPager.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, this.C);
        }
    }

    public final void showDialog() {
        TextInputDialog textInputDialog = this.f;
        if (textInputDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(textInputDialog);
        }
        EditText editText = this.e;
        if (editText != null) {
            editText.setFocusable(true);
        }
        EditText editText2 = this.e;
        if (editText2 != null) {
            editText2.setFocusableInTouchMode(true);
        }
        EditText editText3 = this.e;
        if (editText3 != null) {
            editText3.requestFocus();
        }
        this.x = true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Rect rect = new Rect();
        View viewLLJJJIL = LLJJJIL();
        if (viewLLJJJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewLLJJJIL, rect);
        }
        if (rect.bottom == this.z + rect.top) {
            if (this.x) {
                LLJJL();
                return;
            }
            return;
        }
        this.x = true;
    }

    @Override // X.InterfaceC1360450lOi
    public final void LJJIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        getUiActions().LJ.invoke(effect);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, NewCoverTextRootScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public final void LLJZIJLIL(Boolean bool) {
        TextInputDialog textInputDialog;
        View contentView;
        EditText editText = this.e;
        if (editText != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                showDialog();
                TextInputDialog textInputDialog2 = this.f;
                if (textInputDialog2 != null && textInputDialog2.isShowing() && (textInputDialog = this.f) != null && (contentView = textInputDialog.getContentView()) != null) {
                    contentView.setVisibility(0);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return;
            }
            LLJJL();
            KeyboardUtils.dismissKeyboard(editText);
        }
    }

    public final String LLJLIL(String inputString) {
        float fMeasureText;
        int iIntValue;
        TextPaint paint;
        TextPaint paint2;
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        int iIntValue2 = 0;
        if (inputString.length() == 0) {
            return inputString;
        }
        String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) inputString, new String[]{"\n"}, false, 0, 6, (Object) null));
        TextView textView = this.o;
        if (textView != null && (paint2 = textView.getPaint()) != null) {
            fMeasureText = paint2.measureText(str);
        } else {
            fMeasureText = 0.0f;
        }
        if (fMeasureText <= LLJJJ() || str.length() == 0) {
            return inputString;
        }
        TextView textView2 = this.o;
        Integer numValueOf = null;
        if (textView2 != null && (paint = textView2.getPaint()) != null) {
            numValueOf = Integer.valueOf(paint.breakText(inputString, true, LLJJJ(), null));
        }
        StringBuilder sb = StringBuilderCache.get();
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        String strSubstring = inputString.substring(0, iIntValue);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append('\n');
        if (numValueOf != null) {
            iIntValue2 = numValueOf.intValue();
        }
        String strSubstring2 = inputString.substring(iIntValue2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return StringBuilderCache.release(sb);
    }

    public static int LLJJIJIL(DuxTabLayout duxTabLayout, int i) {
        Integer num;
        if (duxTabLayout == null) {
            return -1;
        }
        int tabCount = duxTabLayout.getTabCount();
        for (int i2 = 0; i2 < tabCount; i2++) {
            DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(i2);
            Object tag = null;
            if (tabLJIIJ != null) {
                tag = tabLJIIJ.getTag();
            }
            if ((tag instanceof Integer) && (num = (Integer) tag) != null && num.intValue() == i) {
                return i2;
            }
        }
        return -1;
    }

    public static void LLJJIJIIJIL(NewCoverTextRootScene newCoverTextRootScene, View view) {
        boolean z;
        String string;
        Editable text;
        TextView textView;
        CharSequence text2;
        Object objCreateFailure;
        CharSequence text3;
        String string2;
        CharSequence text4;
        CharSequence text5;
        newCoverTextRootScene.getClass();
        int length = 0;
        if (view != null && view.getId() == R.id._0b3_res_0x7f0aabb5) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            String string3 = newCoverTextRootScene.getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            C741000SvH.LIZ = "default";
            C741000SvH.LIZIZ = "default";
            TextView textView2 = newCoverTextRootScene.c;
            if (textView2 != null && (text5 = textView2.getText()) != null) {
                string = text5.toString();
            } else {
                string = null;
            }
            if (!TextUtils.equals(string, string3) && (textView = newCoverTextRootScene.c) != null && (text2 = textView.getText()) != null && text2.length() > 0) {
                EditText editText = newCoverTextRootScene.e;
                if (editText != null) {
                    TextView textView3 = newCoverTextRootScene.c;
                    if (textView3 != null && (text4 = textView3.getText()) != null) {
                        string2 = text4.toString();
                    } else {
                        string2 = null;
                    }
                    editText.setText(string2);
                }
                try {
                    EditText editText2 = newCoverTextRootScene.e;
                    if (editText2 != null) {
                        TextView textView4 = newCoverTextRootScene.c;
                        if (textView4 != null && (text3 = textView4.getText()) != null) {
                            length = text3.length();
                        }
                        editText2.setSelection(length);
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.new23.new79", "aandsdi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            } else {
                EditText editText3 = newCoverTextRootScene.e;
                if (editText3 != null && (text = editText3.getText()) != null) {
                    text.clear();
                }
            }
            newCoverTextRootScene.showDialog();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(newCoverTextRootScene.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.new79", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_NewCoverTextRootScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r1v134, types: [X.0lSj] */
    /* JADX WARN: Type inference failed for: r6v11, types: [X.0lfd] */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        TextStickerEditText.FillMode fillModePeekContent;
        Integer numPeekContent;
        Integer numPeekContent2;
        C1371380lgL c1371380lgLPeekContent;
        Flow flowOnEach;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        NoScrollViewPager noScrollViewPager = this.a;
        if (noScrollViewPager != null && (viewTreeObserver = noScrollViewPager.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, this.C);
        }
        this.z = UIUtils.getScreenHeight(view.getContext());
        this.i = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0d__res_0x7f0aac0e);
        this.a = (NoScrollViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ct_res_0x7f0aabd4);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0b3_res_0x7f0aabb5);
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d2d6c, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.d = viewInflate;
        this.e = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id._0b2_res_0x7f0aabb4);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = new TextInputDialog(context, LLJJJIL(), new ALambdaS860S0100000_29(this, 890));
        this.k = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ee_res_0x7f0aac16);
        this.j = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r9w);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r9x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (NoScrollViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (VideoCoverEditTextTemplateHistoryAB.LIZ()) {
            DuxTabLayout duxTabLayout = this.j;
            if (duxTabLayout != null) {
                duxTabLayout.setVisibility(0);
            }
            NoScrollViewPager noScrollViewPager2 = this.b;
            if (noScrollViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textTabViewPager");
                noScrollViewPager2 = null;
            }
            noScrollViewPager2.setVisibility(0);
            RecyclerView recyclerView = this.k;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
        }
        if (CoverFusionExperiment.INSTANCE.coverEditEnable() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0dd_res_0x7f0aabed)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f080ae1);
        }
        EditText editText = this.e;
        if (editText != null) {
            editText.setFilters(new C769860U1t[]{this.v});
        }
        Object systemService = getView().getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.u = (InputMethodManager) systemService;
        TextView textView = this.c;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        EditText editText2 = this.e;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.0lfT
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string;
                    CharSequence hint;
                    int length;
                    EditText editText3;
                    int paddingStart;
                    int paddingRight;
                    float fMeasureText;
                    float fMeasureText2;
                    TextPaint paint;
                    TextPaint paint2;
                    int selectionStart;
                    int i4;
                    String content = String.valueOf(charSequence);
                    NewCoverTextRootScene newCoverTextRootScene = this.a;
                    newCoverTextRootScene.getClass();
                    Intrinsics.checkNotNullParameter(content, "content");
                    if (content.length() == 0) {
                        TextView textView2 = newCoverTextRootScene.n;
                        if (textView2 != null) {
                            textView2.setText("0/20");
                        }
                    } else {
                        TextView textView3 = newCoverTextRootScene.n;
                        if (textView3 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(C769870U1u.LIZ(content));
                            sb.append("/20");
                            textView3.setText(StringBuilderCache.release(sb));
                        }
                    }
                    C05BR c05br = newCoverTextRootScene.r;
                    if (c05br != null && (i4 = c05br.e) != -1) {
                        c05br.e = -1;
                        c05br.notifyItemChanged(i4);
                    }
                    if (charSequence != null && charSequence.length() > 0) {
                        string = charSequence.toString();
                    } else {
                        EditText editText4 = this.a.e;
                        if (editText4 == null || (hint = editText4.getHint()) == null || (string = hint.toString()) == null) {
                            string = "";
                        }
                    }
                    NewCoverTextRootScene newCoverTextRootScene2 = this.a;
                    Integer numValueOf = null;
                    if (!newCoverTextRootScene2.y) {
                        if (charSequence != null && charSequence.length() > 0) {
                            Function4<String, String, Integer, Integer, Unit> function4 = this.a.getUiActions().LJIIIIZZ;
                            String strLLJLIL = this.a.LLJLIL(string);
                            NewCoverTextRootScene newCoverTextRootScene3 = this.a;
                            EditText editText5 = newCoverTextRootScene3.e;
                            if (editText5 != null) {
                                selectionStart = editText5.getSelectionStart();
                            } else {
                                selectionStart = 0;
                            }
                            newCoverTextRootScene3.getClass();
                            int i5 = i3 - i2;
                            if (i5 >= 0) {
                                selectionStart -= i3;
                            }
                            Integer numValueOf2 = Integer.valueOf(selectionStart);
                            this.a.getClass();
                            function4.invoke(string, strLLJLIL, numValueOf2, Integer.valueOf(i5));
                        } else {
                            this.a.getUiActions().LJIIIIZZ.invoke(string, this.a.LLJLIL(string), null, null);
                        }
                    } else {
                        newCoverTextRootScene2.getUiActions().LJIIJ.invoke(string);
                    }
                    NewCoverTextRootScene newCoverTextRootScene4 = this.a;
                    EditText editText6 = newCoverTextRootScene4.e;
                    if (editText6 != null && Integer.valueOf(editText6.getWidth()) != null && ((editText3 = newCoverTextRootScene4.e) == null || editText3.getWidth() != 0)) {
                        EditText editText7 = newCoverTextRootScene4.e;
                        if (editText7 != null) {
                            numValueOf = Integer.valueOf(editText7.getWidth());
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        int iIntValue = numValueOf.intValue();
                        EditText editText8 = newCoverTextRootScene4.e;
                        if (editText8 != null) {
                            paddingStart = editText8.getPaddingStart();
                        } else {
                            paddingStart = 0;
                        }
                        int i6 = iIntValue - paddingStart;
                        EditText editText9 = newCoverTextRootScene4.e;
                        if (editText9 != null) {
                            paddingRight = editText9.getPaddingRight();
                        } else {
                            paddingRight = 0;
                        }
                        int i7 = i6 - paddingRight;
                        TextView textView4 = newCoverTextRootScene4.o;
                        float f = 13.0f;
                        if (textView4 != null) {
                            textView4.setTextSize(1, 13.0f);
                        }
                        TextView textView5 = newCoverTextRootScene4.o;
                        if (textView5 != null && (paint2 = textView5.getPaint()) != null) {
                            fMeasureText = paint2.measureText(string);
                        } else {
                            fMeasureText = 0.0f;
                        }
                        float f2 = i7;
                        if (fMeasureText <= f2) {
                            TextView textView6 = newCoverTextRootScene4.c;
                            if (textView6 != null) {
                                textView6.setTextSize(1, 13.0f);
                            }
                            EditText editText10 = newCoverTextRootScene4.e;
                            if (editText10 != null) {
                                editText10.setTextSize(1, 13.0f);
                            }
                        } else {
                            while (true) {
                                TextView textView7 = newCoverTextRootScene4.o;
                                if (textView7 != null && (paint = textView7.getPaint()) != null) {
                                    fMeasureText2 = paint.measureText(string);
                                } else {
                                    fMeasureText2 = 0.0f;
                                }
                                if (fMeasureText2 <= f2) {
                                    break;
                                }
                                f -= 1.0f;
                                TextView textView8 = newCoverTextRootScene4.o;
                                if (textView8 != null) {
                                    textView8.setTextSize(1, f);
                                }
                            }
                            TextView textView9 = newCoverTextRootScene4.c;
                            if (textView9 != null) {
                                textView9.setTextSize(1, f);
                            }
                            EditText editText11 = newCoverTextRootScene4.e;
                            if (editText11 != null) {
                                editText11.setTextSize(1, f);
                            }
                        }
                        TextView textView10 = newCoverTextRootScene4.o;
                        if (textView10 != null) {
                            textView10.setTextSize(1, 18.0f);
                        }
                    }
                    EditText editText12 = this.a.e;
                    if (editText12 != null) {
                        if (charSequence != null) {
                            length = charSequence.length();
                        } else {
                            length = 0;
                        }
                        editText12.setSelection(length);
                    }
                    TextView textView11 = this.a.c;
                    if (textView11 != null) {
                        textView11.setText(string);
                    }
                    if (charSequence != null && charSequence.length() != 0) {
                        EditText editText13 = this.a.e;
                        if (editText13 != null) {
                            int currentTextColor = editText13.getCurrentTextColor();
                            TextView textView12 = this.a.c;
                            if (textView12 != null) {
                                textView12.setTextColor(currentTextColor);
                            }
                        }
                    } else {
                        EditText editText14 = this.a.e;
                        if (editText14 != null) {
                            int currentHintTextColor = editText14.getCurrentHintTextColor();
                            TextView textView13 = this.a.c;
                            if (textView13 != null) {
                                textView13.setTextColor(currentHintTextColor);
                            }
                        }
                    }
                    this.a.y = false;
                }
            });
        }
        TextView textView2 = new TextView(getActivity());
        this.o = textView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new ViewGroup.LayoutParams((int) LLJJJ(), -2));
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setTextSize(1, 18.0f);
        }
        TextView textView4 = this.o;
        if (textView4 != null) {
            textView4.setSingleLine(false);
        }
        TextView textView5 = this.o;
        if (textView5 != null) {
            textView5.setEllipsize(null);
        }
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id._0a7_res_0x7f0aab91);
        this.n = textView6;
        if (textView6 != null) {
            textView6.setText("0/20");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.z_t_res_0x7f0aab32);
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.vmx);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        Context context2 = recyclerView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C05BR c05br = new C05BR(context2, new C05BS() { // from class: X.0lfc
            @Override // X.C05BS
            public final void LIZ(long j, String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.LIZ.LLJLLIL(j, "click_input_text", text);
            }
        });
        recyclerView2.setAdapter(c05br);
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05XW
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                Context context3 = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                outRect.left = (int) com.ss.android.ugc.tools.utils.UIUtils.dip2Px(context3, 12.0f);
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && childAdapterPosition == itemCount) {
                    outRect.right = C0SOF.LIZ(16);
                }
                outRect.top = C0SOF.LIZ(6);
            }
        });
        this.r = c05br;
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initDialogContent$1$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LIZLLL;
            }
        }, null, new ALambdaS475S0200000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 60), 2, null);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.d8b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.d7_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 4242));
        }
        ColorSelectLayout colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.d7__res_0x7f0a1f80);
        this.p = colorSelectLayout;
        if (colorSelectLayout != null) {
            colorSelectLayout.setDefault(-1);
        }
        ColorSelectLayout colorSelectLayout2 = this.p;
        if (colorSelectLayout2 != null) {
            colorSelectLayout2.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lfV
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    ColorSelectLayout colorSelectLayout3;
                    NewCoverTextRootScene newCoverTextRootScene = this.LIZ;
                    newCoverTextRootScene.getUiActions().LJII.invoke(null, null, Integer.valueOf(i), null, null, null);
                    NoScrollViewPager noScrollViewPager3 = newCoverTextRootScene.a;
                    if (noScrollViewPager3 != null && (colorSelectLayout3 = (ColorSelectLayout) noScrollViewPager3.findViewWithTag("tag_text_color_view")) != null) {
                        colorSelectLayout3.setSelectColorView(i);
                    }
                    ColorSelectLayout colorSelectLayout4 = newCoverTextRootScene.p;
                    if (colorSelectLayout4 != null) {
                        colorSelectLayout4.setSelectColorView(i);
                    }
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.d79);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 4243));
        }
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.jft);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.jfs);
        C1371290lgC c1371290lgCLIZ = C1371290lgC.LIZ(3, getActivity());
        this.q = c1371290lgCLIZ;
        Lazy lazy = UtilsKt.LIZ;
        int iDp2px = UnitUtils.dp2px(68);
        int iDp2px2 = UnitUtils.dp2px(32);
        double d = 2;
        int iDp2px3 = UnitUtils.dp2px(d);
        double d2 = 8;
        c1371290lgCLIZ.setFontUIConfig(new TextFontTypeLayoutConfig(iDp2px, iDp2px2, new TextFontDrawableConfig(-1, 436207615, iDp2px3, UnitUtils.dp2px(d2), -1), new TextFontDrawableConfig(889192447, 436207615, 0, UnitUtils.dp2px(d2), -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        C1371290lgC c1371290lgC = this.q;
        if (c1371290lgC != null) {
            c1371290lgC.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: X.0lfX
                @Override // X.InterfaceC1371310lgE
                public final void LIZ(C1371380lgL c1371380lgL) {
                    C0T36.LJIIIIZZ().LJIJ(3, c1371380lgL.LJ);
                    NewCoverTextRootScene newCoverTextRootScene = this.LIZ;
                    Intrinsics.checkNotNull(c1371380lgL);
                    newCoverTextRootScene.getUiActions().LJII.invoke(null, null, null, c1371380lgL.LJ, c1371380lgL.LIZ, c1371380lgL.LJIILIIL.getEffectId());
                    newCoverTextRootScene.LLL();
                }
            });
        }
        if (viewGroup != null) {
            viewGroup.addView(this.q);
        }
        MutableSharedFlow<Unit> mutableSharedFlow = C0T3C.LIZIZ().LIZIZ;
        if (mutableSharedFlow != null && (flowOnEach = FlowKt.onEach(mutableSharedFlow, new NewCoverTextRootScene$initDialogContent$6(this, null))) != null) {
            FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(this));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.jfp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS40S0100000_2(this, 4244));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id.jfq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS40S0100000_2(this, 4245));
        }
        Map<Integer, InterfaceC950203gn> map = this.B;
        C693630R2o<TextStickerEditText.FillMode> c693630R2o = getUiStates().getState().LJ;
        if (c693630R2o != null) {
            fillModePeekContent = c693630R2o.peekContent();
        } else {
            fillModePeekContent = null;
        }
        C693630R2o<Integer> c693630R2o2 = getUiStates().getState().LJFF;
        if (c693630R2o2 != null) {
            numPeekContent = c693630R2o2.peekContent();
        } else {
            numPeekContent = null;
        }
        C693630R2o<Integer> c693630R2o3 = getUiStates().getState().LJI;
        if (c693630R2o3 != null) {
            numPeekContent2 = c693630R2o3.peekContent();
        } else {
            numPeekContent2 = null;
        }
        C693630R2o<C1371380lgL> c693630R2o4 = getUiStates().getState().LJII;
        if (c693630R2o4 != null) {
            c1371380lgLPeekContent = c693630R2o4.peekContent();
        } else {
            c1371380lgLPeekContent = null;
        }
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 730);
        final ALambdaS966S0100000_29 aLambdaS966S0100000_29 = new ALambdaS966S0100000_29(this, 63);
        final ALambdaS913S0100000_29 aLambdaS913S0100000_292 = new ALambdaS913S0100000_29(this, 731);
        final ALambdaS913S0100000_29 aLambdaS913S0100000_293 = new ALambdaS913S0100000_29(this, 732);
        final Integer num = numPeekContent;
        final Integer num2 = numPeekContent2;
        final C1371380lgL c1371380lgL = c1371380lgLPeekContent;
        final TextStickerEditText.FillMode fillMode = fillModePeekContent;
        ((HashMap) map).put(0, new InterfaceC950203gn() { // from class: X.0lfY
            @Override // X.InterfaceC950203gn
            public final View createView(Context context3) throws Throwable {
                Intrinsics.checkNotNullParameter(context3, "context");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context3), R.layout.__res_0x7f0d1f36, null, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                viewGroup2.setTag("tag_style_view");
                if (viewGroup2 instanceof CoverNewTextStyleEditLayout) {
                    final Function1<Integer, Unit> function1 = aLambdaS913S0100000_292;
                    final Function1<C1371380lgL, Unit> function12 = aLambdaS913S0100000_293;
                    final Function2<Integer, Integer, Unit> function2 = aLambdaS966S0100000_29;
                    final Function1<Integer, Unit> function13 = aLambdaS913S0100000_29;
                    ((CoverNewTextStyleEditLayout) viewGroup2).setTextStyleChangeListener(new InterfaceC1371090lfs() { // from class: X.0lfa
                        @Override // X.InterfaceC1371090lfs
                        public final void LIZ(C1371380lgL fontType) {
                            Intrinsics.checkNotNullParameter(fontType, "fontType");
                            function12.invoke(fontType);
                        }

                        @Override // X.InterfaceC1371090lfs
                        public final void LIZJ(int i) {
                            function13.invoke(Integer.valueOf(i));
                        }

                        @Override // X.InterfaceC1371090lfs
                        public final void LIZLLL(int i) {
                            function1.invoke(Integer.valueOf(i));
                        }

                        @Override // X.InterfaceC1371090lfs
                        public final void LIZIZ(int i, int i2) {
                            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
                        }
                    });
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.d7__res_0x7f0a1f80);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setTag("tag_text_color_view");
                if (fillMode != null) {
                    aLambdaS913S0100000_29.invoke(0);
                }
                Integer num3 = num;
                if (num3 != null) {
                    aLambdaS966S0100000_29.invoke(0, Integer.valueOf(num3.intValue()));
                }
                Integer num4 = num2;
                if (num4 != null) {
                    aLambdaS913S0100000_292.invoke(Integer.valueOf(num4.intValue()));
                }
                C1371380lgL c1371380lgL2 = c1371380lgL;
                if (c1371380lgL2 != null) {
                    aLambdaS913S0100000_293.invoke(c1371380lgL2);
                }
                return viewGroup2;
            }
        });
        Map<Integer, InterfaceC950203gn> map2 = this.B;
        final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 888);
        final ?? r6 = new C05BS() { // from class: X.0lfd
            @Override // X.C05BS
            public final void LIZ(long j, String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.LIZ.LLJLLIL(j, "recommend_text_tab", text);
            }
        };
        final ALambdaS860S0100000_29 aLambdaS860S0100000_292 = new ALambdaS860S0100000_29(this, 889);
        ((HashMap) map2).put(1, new InterfaceC950203gn() { // from class: X.05XT
            /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
            @Override // X.InterfaceC950203gn
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.view.View createView(android.content.Context r10) throws java.lang.Throwable {
                /*
                    r9 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r10)
                    r1 = 2131566389(0x7f0d1f35, float:1.8758318E38)
                    r0 = 0
                    r7 = 0
                    android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r1, r0, r7)
                    java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
                    r0 = 2131405618(0x7f0aab32, float:1.8432236E38)
                    android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
                    if (r5 == 0) goto L25
                    java.lang.String r0 = "recommendTitleLoading"
                    r5.setTag(r0)
                L25:
                    r0 = 2131405616(0x7f0aab30, float:1.8432232E38)
                    android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
                    if (r4 == 0) goto L33
                    java.lang.String r0 = "recommendErrorView"
                    r4.setTag(r0)
                L33:
                    r0 = 2131405622(0x7f0aab36, float:1.8432244E38)
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
                    if (r3 == 0) goto L48
                    Y.ACListenerS40S0100000_2 r2 = new Y.ACListenerS40S0100000_2
                    kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r3
                    r0 = 4241(0x1091, float:5.943E-42)
                    r2.<init>(r1, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r2)
                L48:
                    r0 = 2131397916(0x7f0a8d1c, float:1.8416615E38)
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
                    androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
                    if (r3 == 0) goto L76
                    android.widget.RelativeLayout$LayoutParams r2 = new android.widget.RelativeLayout$LayoutParams
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt.LIZ
                    r0 = 102(0x66, float:1.43E-43)
                    double r0 = (double) r0
                    int r1 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
                    r0 = -1
                    r2.<init>(r0, r1)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
                    androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = new androidx.recyclerview.widget.StaggeredGridLayoutManager
                    r0 = 2
                    r1.<init>(r0, r7)
                    r3.setLayoutManager(r1)
                    X.05XU r0 = new X.05XU
                    r0.<init>()
                    r3.addItemDecoration(r0)
                L76:
                    r0 = 2131370910(0x7f0a239e, float:1.836184E38)
                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
                    if (r0 == 0) goto L82
                    com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
                L82:
                    X.05BR r8 = new X.05BR
                    X.05BS r0 = r1
                    r8.<init>(r10, r0)
                    kotlin.jvm.functions.Function0<java.util.List<com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean>> r0 = r2
                    java.lang.Object r2 = r0.invoke()
                    java.util.List r2 = (java.util.List) r2
                    if (r2 == 0) goto Lae
                    boolean r0 = r2.isEmpty()
                    r1 = 1
                    r0 = r0 ^ 1
                    if (r0 != r1) goto Lae
                L9c:
                    r0 = 8
                    if (r1 == 0) goto Lb0
                    r8.LLLLIL(r2)
                    if (r5 == 0) goto La8
                    r5.setVisibility(r0)
                La8:
                    if (r4 == 0) goto Lad
                    r4.setVisibility(r0)
                Lad:
                    return r6
                Lae:
                    r1 = 0
                    goto L9c
                Lb0:
                    if (r4 == 0) goto Lb5
                    r4.setVisibility(r7)
                Lb5:
                    if (r5 == 0) goto Lba
                    r5.setVisibility(r0)
                Lba:
                    if (r3 == 0) goto Lbf
                    r3.setAdapter(r8)
                Lbf:
                    if (r5 == 0) goto Lc4
                    r5.setVisibility(r7)
                Lc4:
                    if (r4 == 0) goto Lc9
                    r4.setVisibility(r0)
                Lc9:
                    if (r3 == 0) goto Ld0
                    java.lang.String r0 = "recommendTitle"
                    r3.setTag(r0)
                Ld0:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C05XT.createView(android.content.Context):android.view.View");
            }
        });
        RecyclerView recyclerView3 = this.k;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
            NewTextTemplateAdapter newTextTemplateAdapter = new NewTextTemplateAdapter(this.A, new InterfaceC2220008g7() { // from class: X.0lSj
                @Override // X.InterfaceC2220008g7
                public final void LIZ(int i) {
                    Integer value = this.LIZ.A.getValue();
                    if (value == null || value.intValue() != i) {
                        this.LIZ.A.postValue(Integer.valueOf(i));
                    }
                    this.LIZ.getUiActions().LJFF.invoke();
                }

                @Override // X.InterfaceC2220008g7
                public final void LIZIZ(int i, Effect effect) {
                    Intrinsics.checkNotNullParameter(effect, "effect");
                    Integer value = this.LIZ.A.getValue();
                    if (value == null || value.intValue() != i) {
                        this.LIZ.A.postValue(Integer.valueOf(i));
                    }
                    this.LIZ.getUiActions().LJ.invoke(effect);
                }
            });
            this.f13251t = newTextTemplateAdapter;
            recyclerView3.setAdapter(newTextTemplateAdapter);
            recyclerView3.setItemViewCacheSize(5);
            recyclerView3.setRecycledViewPool(new RecyclerView.RecycledViewPool());
            recyclerView3.setHasFixedSize(true);
        }
        NoScrollViewPager noScrollViewPager3 = this.a;
        if (noScrollViewPager3 != null) {
            noScrollViewPager3.setOffscreenPageLimit(2);
        }
        NoScrollViewPager noScrollViewPager4 = this.a;
        if (noScrollViewPager4 != null) {
            final Map<Integer, InterfaceC950203gn> map3 = this.B;
            noScrollViewPager4.setAdapter(new PagerAdapter(map3) { // from class: X.03gm
                public final Map<Integer, InterfaceC950203gn> a;
                public final HashMap<Integer, View> b;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final boolean isViewFromObject(View view2, Object object) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(object, "object");
                    return view2 == object;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(map3, "viewsCreator");
                    this.a = map3;
                    this.b = new HashMap<>();
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i) {
                    ViewParent parent;
                    ViewGroup viewGroup2;
                    Intrinsics.checkNotNullParameter(container, "container");
                    View viewCreateView = null;
                    if (this.b.get(Integer.valueOf(i)) != null) {
                        viewCreateView = this.b.get(Integer.valueOf(i));
                    } else {
                        InterfaceC950203gn interfaceC950203gn = this.a.get(Integer.valueOf(i));
                        if (interfaceC950203gn != null) {
                            Context context3 = container.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            viewCreateView = interfaceC950203gn.createView(context3);
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        HashMap<Integer, View> map4 = this.b;
                        Intrinsics.checkNotNull(viewCreateView);
                        map4.put(numValueOf, viewCreateView);
                    }
                    if (viewCreateView != null && (parent = viewCreateView.getParent()) != null && (parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewCreateView);
                    }
                    container.addView(viewCreateView);
                    Intrinsics.checkNotNull(viewCreateView);
                    return viewCreateView;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup container, int i, Object object) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(object, "object");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
                }
            });
        }
        NoScrollViewPager noScrollViewPager5 = this.a;
        if (noScrollViewPager5 != null) {
            noScrollViewPager5.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0lfU
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    RecyclerView.Adapter adapter;
                    C1371290lgC c1371290lgC2;
                    RecyclerView recyclerView4;
                    RecyclerView recyclerView5;
                    NewCoverTextRootScene newCoverTextRootScene = this.a;
                    NoScrollViewPager noScrollViewPager6 = newCoverTextRootScene.a;
                    RecyclerView.Adapter adapter2 = null;
                    if (noScrollViewPager6 != null && (recyclerView5 = (RecyclerView) noScrollViewPager6.findViewWithTag("textTemplate")) != null) {
                        adapter = recyclerView5.getAdapter();
                    } else {
                        adapter = null;
                    }
                    if ((adapter instanceof NewTextTemplateAdapter) && adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                    if (i != 0) {
                        if (i == 1) {
                            NoScrollViewPager noScrollViewPager7 = newCoverTextRootScene.a;
                            if (noScrollViewPager7 != null && (recyclerView4 = (RecyclerView) noScrollViewPager7.findViewWithTag("recommendTitle")) != null) {
                                adapter2 = recyclerView4.getAdapter();
                            }
                            if ((adapter2 instanceof C05BR) && adapter2 != null) {
                                adapter2.notifyDataSetChanged();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (C0T36.LJIIIIZZ().LJIIL(3)) {
                        NoScrollViewPager noScrollViewPager8 = newCoverTextRootScene.a;
                        if (noScrollViewPager8 == null || (c1371290lgC2 = (C1371290lgC) noScrollViewPager8.findViewWithTag("tag_font_view")) == null) {
                            return;
                        }
                        c1371290lgC2.LJ();
                        return;
                    }
                    if (!newCoverTextRootScene.s) {
                        return;
                    }
                    newCoverTextRootScene.s = false;
                    newCoverTextRootScene.LLL();
                }
            });
        }
        DuxTabLayout duxTabLayout2 = this.i;
        if (duxTabLayout2 != null) {
            C1376050lns.LIZIZ(UnitUtils.dp2px(d), duxTabLayout2);
            DuxTabLayout.Tab tabLJIIJJI = duxTabLayout2.LJIIJJI(-1);
            tabLJIIJJI.setTag(0);
            tabLJIIJJI.LIZIZ(R.string.__res_0x7f11719f);
            duxTabLayout2.LIZJ(tabLJIIJJI, 0, true);
            DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout2.LJIIJJI(-1);
            tabLJIIJJI2.setTag(1);
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                tabLJIIJJI2.LIZIZ(R.string.__res_0x7f11719c);
            } else {
                tabLJIIJJI2.LIZIZ(R.string.__res_0x7f11719d);
            }
            duxTabLayout2.LIZJ(tabLJIIJJI2, 1, false);
            duxTabLayout2.LIZIZ(new C1CUO() { // from class: X.0lfZ
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) throws Resources.NotFoundException {
                    int iIntValue;
                    Integer num3;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    NoScrollViewPager noScrollViewPager6 = this.LIZ.a;
                    if (noScrollViewPager6 != null) {
                        Object tag = tab.getTag();
                        if ((tag instanceof Integer) && (num3 = (Integer) tag) != null) {
                            iIntValue = num3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        noScrollViewPager6.setCurrentItem(iIntValue);
                    }
                }
            });
            duxTabLayout2.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.0lfK
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab) {
                    if (!Intrinsics.areEqual(this.LIZ.f13250m, tab) && tab != null) {
                        tab.LIZ();
                    }
                }
            });
            duxTabLayout2.LIZIZ(new C1CUO() { // from class: X.0lfL
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    this.LIZ.f13250m = tab;
                }
            });
        }
        TextView textView7 = new TextView(getActivity());
        this.o = textView7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView7, new ViewGroup.LayoutParams((int) LLJJJ(), -2));
        TextView textView8 = this.o;
        if (textView8 != null) {
            textView8.setTextSize(1, 18.0f);
        }
        TextView textView9 = this.o;
        if (textView9 != null) {
            textView9.setSingleLine(false);
        }
        TextView textView10 = this.o;
        if (textView10 != null) {
            textView10.setEllipsize(null);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 728), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 729), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LIZLLL;
            }
        }, null, new ALambdaS886S0100000_2(this, 400), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LJIIJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1010), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1009), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 723), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 724), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LJIIIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 725), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 726), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene$initEvent$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1370950lfe) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 727), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d93, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJLLIL(long j, String str, String str2) {
        C741000SvH.LIZ = "recommend";
        String strValueOf = String.valueOf(j);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        C741000SvH.LIZIZ = strValueOf;
        getUiActions().LJIIIZ.invoke(str, str2);
        EditText editText = this.e;
        if (editText != null) {
            editText.setText(str2);
        }
    }
}
