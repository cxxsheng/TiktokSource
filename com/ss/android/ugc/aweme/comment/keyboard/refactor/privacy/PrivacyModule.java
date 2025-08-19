package com.ss.android.ugc.aweme.comment.keyboard.refactor.privacy;

import X.C1049400dJ1;
import X.C1049460dJ7;
import X.C1049470dJ8;
import X.C1055130dSG;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1285404tl;
import X.InterfaceC1049520dJD;
import X.InterfaceC1058210dXE;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CustomExtensionConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationExtraConfig;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.EvaluationKeyboardHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.privacy.PrivacyModule;
import com.ss.android.ugc.aweme.comment.model.EvaluationContent;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class PrivacyModule extends C1049400dJ1 implements InterfaceC1058210dXE {
    public ViewGroup p;
    public boolean q;
    public boolean r;
    public final List<C1285404tl> s;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // X.InterfaceC1058210dXE
    public final List<Integer> CI() {
        int iIsChecked;
        if (((ArrayList) this.s).isEmpty()) {
            return null;
        }
        List<C1285404tl> list = this.s;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C1285404tl> it = list.iterator();
        while (it.hasNext()) {
            DuxCheckBox duxCheckBox = it.next().a;
            if (duxCheckBox != null) {
                iIsChecked = duxCheckBox.isChecked();
            } else {
                iIsChecked = 0;
            }
            arrayList.add(Integer.valueOf(iIsChecked));
        }
        return arrayList;
    }

    @Override // X.C1049400dJ1
    public final void LJJIJ() {
        boolean z;
        InputFunctionConfig inputFunctionConfig;
        C1055130dSG c1055130dSGYd;
        CommentInputParam commentInputParam;
        BravoInputConfig bravoInputConfig;
        EvaluationExtraConfig evaluationExtraConfig;
        EvaluationContent evaluationContent;
        List<Integer> customExtensionSelect;
        boolean z2;
        List<CustomExtensionConfig> customExtensions;
        boolean z3;
        InputFunctionConfig inputFunctionConfig2;
        View view;
        View viewInflate;
        ViewGroup viewGroup;
        ViewStub viewStub;
        InputFunctionConfig inputFunctionConfig3;
        InputFunctionConfig inputFunctionConfig4;
        super.LJJIJ();
        C1055690dTA c1055690dTA = this.e;
        boolean z4 = true;
        if (!c1055690dTA.f && (((inputFunctionConfig3 = c1055690dTA.A) != null && !inputFunctionConfig3.isAnonymousDisabled()) || ((inputFunctionConfig4 = this.e.A) != null && !inputFunctionConfig4.isCustomExtensionDisabled()))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC675100QTh interfaceC675100QTh = null;
            if (this.p == null) {
                View view2 = this.d;
                if (view2 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4r6_res_0x7f0ac782)) != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                if (viewInflate instanceof LinearLayout) {
                    viewGroup = (ViewGroup) viewInflate;
                } else {
                    viewGroup = null;
                }
                this.p = viewGroup;
            }
            if (!this.q && (inputFunctionConfig2 = this.e.A) != null && !inputFunctionConfig2.isAnonymousDisabled() && (view = this.d) != null) {
                this.q = true;
                if (!this.e.f) {
                    this.f2853m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unl);
                    this.n = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unm);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unn);
                    if (textView != null) {
                        textView.setTextColor(CommentColorUtil.LIZ(LJJ(), R.color.TextPrimary, this.e.g));
                    }
                    if (this.e.g == CommentColorMode.MODE_DARK) {
                        DuxCheckBox duxCheckBox = this.n;
                        if (duxCheckBox != null) {
                            duxCheckBox.setAlwaysLight(false);
                        }
                    } else {
                        DuxCheckBox duxCheckBox2 = this.n;
                        if (duxCheckBox2 != null) {
                            duxCheckBox2.setAlwaysLight(true);
                        }
                    }
                }
                LinearLayout linearLayout = this.f2853m;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 1617));
                }
                DuxCheckBox duxCheckBox3 = this.n;
                if (duxCheckBox3 != null) {
                    duxCheckBox3.setOnCheckedChangeListener(new InterfaceC675100QTh(this) { // from class: X.0dJ2
                        public final /* synthetic */ C1049400dJ1 LIZ;

                        {
                            this.LIZ = this;
                        }

                        @Override // X.InterfaceC675100QTh
                        public final void LIZ(DuxCheckBox buttonView, boolean z5) {
                            Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                            this.LIZ.e.G = Integer.valueOf(z5 ? 1 : 0);
                            if (C0M0Z.LIZ) {
                                C1049400dJ1 c1049400dJ1 = this.LIZ;
                                c1049400dJ1.getClass();
                                FragmentActivity activity = c1049400dJ1.e.b;
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                ((C1049420dJ3) ViewModelProviders.of(activity).get("CommentInputAnonymousViewModel", C1049420dJ3.class)).a = z5;
                            }
                        }
                    });
                }
            }
            if (!this.r && (inputFunctionConfig = this.e.A) != null && !inputFunctionConfig.isCustomExtensionDisabled() && this.d != null) {
                this.r = true;
                InputFunctionConfig inputFunctionConfig5 = this.e.A;
                if (inputFunctionConfig5 != null && (customExtensions = inputFunctionConfig5.getCustomExtensions()) != null) {
                    if (this.e.F != null) {
                        interfaceC675100QTh = new InterfaceC675100QTh() { // from class: X.0dJ5
                            @Override // X.InterfaceC675100QTh
                            public final void LIZ(DuxCheckBox buttonView, boolean z5) {
                                String strJoinToString$default;
                                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                                PrivacyModule privacyModule = this.LIZ;
                                Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = privacyModule.e.F;
                                List<Integer> listCI = privacyModule.CI();
                                if (listCI != null) {
                                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listCI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                } else {
                                    strJoinToString$default = null;
                                }
                                EvaluationKeyboardHelper.LJ(6, "expansionevent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected", strJoinToString$default)), function2);
                            }
                        };
                    }
                    for (CustomExtensionConfig customExtensionConfig : customExtensions) {
                        C1285404tl c1285404tl = new C1285404tl(LJJ());
                        Context context = c1285404tl.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        CommentColorMode commentColorMode = this.e.g;
                        if (commentColorMode == null) {
                            commentColorMode = CommentColorMode.MODE_LIGHT;
                        }
                        c1285404tl.setTexColor(CommentColorUtil.LIZ(context, R.color.TextPrimary, commentColorMode));
                        if (this.e.g == CommentColorMode.MODE_DARK) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c1285404tl.setCheckBoxColorMode(z3);
                        String title = customExtensionConfig.getTitle();
                        boolean zIsSelected = customExtensionConfig.isSelected();
                        DuxCheckBox duxCheckBox4 = c1285404tl.a;
                        if (duxCheckBox4 != null) {
                            duxCheckBox4.setChecked(zIsSelected);
                        }
                        DuxTextView duxTextView = c1285404tl.b;
                        if (duxTextView != null) {
                            duxTextView.setText(title);
                        }
                        c1285404tl.setCheckBoxClickListener(interfaceC675100QTh);
                        ((ArrayList) this.s).add(c1285404tl);
                        ViewGroup viewGroup2 = this.p;
                        if (viewGroup2 != null) {
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                            layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            viewGroup2.addView(c1285404tl, layoutParams);
                        }
                    }
                }
                InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
                if (interfaceC1049520dJD != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null && (commentInputParam = c1055130dSGYd.h) != null && (bravoInputConfig = commentInputParam.LJIIJ) != null && (evaluationExtraConfig = bravoInputConfig.getEvaluationExtraConfig()) != null && (evaluationContent = evaluationExtraConfig.getEvaluationContent()) != null && (customExtensionSelect = evaluationContent.getCustomExtensionSelect()) != null && customExtensionSelect.size() == ((ArrayList) this.s).size()) {
                    Iterator it = ((ArrayList) this.s).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1285404tl c1285404tl2 = (C1285404tl) next;
                        if (customExtensionSelect.get(i).intValue() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1285404tl2.setChecked(z2);
                        i = i2;
                    }
                }
            }
            ViewGroup viewGroup3 = this.p;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            super.LJJIJ();
            InputFunctionConfig inputFunctionConfig6 = this.e.A;
            if (inputFunctionConfig6 == null || inputFunctionConfig6.isCustomExtensionDisabled()) {
                z4 = false;
            }
            Iterator it2 = ((ArrayList) this.s).iterator();
            while (it2.hasNext()) {
                View view3 = (View) it2.next();
                if (z4) {
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                } else if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            return;
        }
        ViewGroup viewGroup4 = this.p;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
    }

    @Override // X.C1049400dJ1, com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.privacy.PrivacyModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1049470dJ8) obj).LIZ;
            }
        }, new PrivacyModule$initView$2(this, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyModule(C1055690dTA inputContext, C1049460dJ7 viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.s = new ArrayList();
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1058210dXE.class, this, fragment);
        }
    }
}
