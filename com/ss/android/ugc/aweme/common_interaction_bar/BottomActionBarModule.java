package com.ss.android.ugc.aweme.common_interaction_bar;

import X.C1074730dxs;
import X.C1345930l1I;
import X.C14KU;
import X.C14KW;
import X.C14L0;
import X.C20288614Kb;
import X.C20288914Ke;
import X.C20289014Kf;
import X.C20289114Kg;
import X.C21620319cc;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggOrientation;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import com.ss.android.ugc.aweme.o.collect.iconstyle.IconCollectOrientation;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentOrientation;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class BottomActionBarModule extends QUIModule {
    public final C20288614Kb a;
    public Context b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BottomActionBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        C20288614Kb c20288614Kb = this.a;
        qGroupPresenter2.add(c20288614Kb.LJI, new BottomActionSharePresenter(c20288614Kb));
        this.a.getClass();
        this.a.getClass();
        return qGroupPresenter2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule[] qUIModuleArr = new QUIModule[3];
        C20288614Kb c20288614Kb = this.a;
        C14KU c14kuLIZ = new C20288914Ke(c20288614Kb.LIZ, c20288614Kb.LIZLLL).LIZ();
        this.a.getClass();
        IconDiggOrientation orientation = IconDiggOrientation.VERTICAL;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        c14kuLIZ.LJIIJ = orientation;
        String enterMethod = this.a.LJIIIZ;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        c14kuLIZ.LIZJ = enterMethod;
        c14kuLIZ.LJII = new ALambdaS924S0100000_40(this, 47);
        c14kuLIZ.LJIIJJI = new Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.common_interaction_bar.BottomActionBarModule$buildDiggModule$2
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Integer] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, ImageView imageView, DuxTextView duxTextView) {
                QModel qModel2 = qModel;
                ConstraintLayout constraintLayout2 = constraintLayout;
                ImageView imageView2 = imageView;
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel2, "qModel");
                Intrinsics.checkNotNullParameter(constraintLayout2, "constraintLayout");
                Intrinsics.checkNotNullParameter(imageView2, "imageView");
                Intrinsics.checkNotNullParameter(duxTextView2, "duxTextView");
                BottomActionBarModule bottomActionBarModule = this.this$0;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                Context context = null;
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    Context context2 = bottomActionBarModule.b;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    callResult.value = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060156));
                }
                int iIntValue = ((Number) callScope.getCallResult().value).intValue();
                Context context3 = this.this$0.b;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                imageView2.setImageTintList(C1074730dxs.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, this.this$0.a.LJIIL), iIntValue));
                Context context4 = this.this$0.b;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context4;
                }
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, this.this$0.a.LJIIL));
                int i = this.this$0.a.LJIIJJI;
                if (i > 0) {
                    ViewExtensionFunctionsKt.updateLayoutSize(i, i, imageView2);
                }
                return Unit.INSTANCE;
            }
        };
        c14kuLIZ.LIZ(new C20289014Kf());
        this.a.getClass();
        qUIModuleArr[0] = c14kuLIZ.LIZIZ();
        C20288614Kb c20288614Kb2 = this.a;
        String host = c20288614Kb2.LIZ;
        int i = c20288614Kb2.LJ;
        String enterMethod2 = c20288614Kb2.LJIIIZ;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
        C1345930l1I c1345930l1I = new C1345930l1I(host, i, enterMethod2);
        this.a.getClass();
        IconCollectOrientation orientation2 = IconCollectOrientation.VERTICAL;
        Intrinsics.checkNotNullParameter(orientation2, "orientation");
        c1345930l1I.LIZLLL = orientation2;
        c1345930l1I.LJ = new ALambdaS924S0100000_40(this, 45);
        c1345930l1I.LJI = new ALambdaS961S0100000_24(this, 46);
        c1345930l1I.LJIIIZ = true;
        c1345930l1I.LJIIJ = false;
        c1345930l1I.LIZ(new BaseCollectPresenter(this) { // from class: X.0kue
            public final C1341800kud j;

            @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
            public final InterfaceC1341570kuG LJJIJ() {
                return this.j;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0kud] */
            {
                this.j = new InterfaceC1341570kuG() { // from class: X.0kud
                    @Override // X.InterfaceC1341570kuG
                    public final void LIZ(CollectAction action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                    }

                    @Override // X.InterfaceC1341570kuG
                    public final void LIZJ(CollectAction action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                    }

                    @Override // X.InterfaceC1341570kuG
                    public final void LIZLLL(CollectAction action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                    }

                    @Override // X.InterfaceC1341570kuG
                    public final void LJ(Map<String, String> mobExtra) {
                        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
                    }

                    @Override // X.InterfaceC1341570kuG
                    public final void LJFF(CollectAction action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                    }

                    @Override // X.InterfaceC1341570kuG
                    public final void LIZIZ(Aweme aweme, CollectAction collectAction) {
                        C1341590kuI.LIZ(aweme, collectAction);
                    }

                    @Override // X.InterfaceC1341570kuG
                    public final void LJI(CollectAction action, Aweme aweme, InterfaceC1319840kLD params, EventMapBuilder builder) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        builder.appendParam("enter_method", this.a.LJIIIZ);
                        builder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                    }
                };
            }
        });
        this.a.getClass();
        qUIModuleArr[1] = c1345930l1I.LIZIZ();
        C20288614Kb c20288614Kb3 = this.a;
        C14KW c14kwLIZ = C20289114Kg.LIZ(c20288614Kb3.LJFF, c20288614Kb3.LIZ);
        this.a.getClass();
        IconCommentOrientation orientation3 = IconCommentOrientation.VERTICAL;
        Intrinsics.checkNotNullParameter(orientation3, "orientation");
        c14kwLIZ.LIZJ = orientation3;
        c14kwLIZ.LJFF = new ALambdaS924S0100000_40(this, 46);
        c14kwLIZ.LJI = new Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.common_interaction_bar.BottomActionBarModule$buildCommentModule$2
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, DuxImageView duxImageView, DuxTextView duxTextView) {
                QModel qModel2 = qModel;
                DuxImageView duxImageView2 = duxImageView;
                DuxTextView duxTextView2 = duxTextView;
                Intrinsics.checkNotNullParameter(qModel2, "qModel");
                Context context = null;
                if (duxTextView2 != null) {
                    Context context2 = this.this$0.b;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, this.this$0.a.LJIIL));
                }
                if (duxImageView2 != null) {
                    Context context3 = this.this$0.b;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    } else {
                        context = context3;
                    }
                    duxImageView2.setImageTintList(ContextCompat.getColorStateList(context, this.this$0.a.LJIIL));
                }
                int i2 = this.this$0.a.LJIIJJI;
                if (i2 > 0 && duxImageView2 != null) {
                    ViewExtensionFunctionsKt.updateLayoutSize(i2, i2, duxImageView2);
                }
                return Unit.INSTANCE;
            }
        };
        c14kwLIZ.LIZ(new BaseCommentPresenter(this) { // from class: X.14Kd
            public final C14KZ j;

            @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
            public final InterfaceC20290214Kr LJJIJ() {
                return this.j;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.14KZ] */
            {
                this.j = new InterfaceC20290214Kr() { // from class: X.14KZ
                    @Override // X.InterfaceC20290214Kr
                    public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                        return false;
                    }

                    @Override // X.InterfaceC20290214Kr
                    public final void LIZLLL(QModel qModel, C14C6 commentParam) {
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    }

                    @Override // X.InterfaceC20290214Kr
                    public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    }

                    @Override // X.InterfaceC20290214Kr
                    public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
                        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                        Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
                        commentDialogParam.setEnterMethod(this.a.LJIIIZ);
                        commentDialogParam.getMobExtra().put("enter_method", this.a.LJIIIZ);
                    }
                };
            }
        });
        List<? extends BaseCommentPresenter> list = this.a.LJIILJJIL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                c14kwLIZ.LIZ((BaseCommentPresenter) it.next());
            }
        }
        qUIModuleArr[2] = c14kwLIZ.LIZIZ();
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(qUIModuleArr);
        List<? extends QUIModule> list2 = this.a.LJIILIIL;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                listMutableListOf.add(it2.next());
            }
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomActionBarModule(C20288614Kb config) {
        super(config.LIZIZ, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
        this.b = context;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
        if (feedFontModeLIZIZ == FeedFontMode.SCALE_115) {
            LJIIZILJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        } else {
            if (feedFontModeLIZIZ != FeedFontMode.SCALE_130) {
                return;
            }
            LJIIZILJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZIZ(context, this.a.LIZJ, viewGroup);
    }

    public final void LJIIZILJ(int i, int i2, int i3, View view) {
        ViewExtensionFunctionsKt.updateLayoutSize(-1, i, view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.a.LIZLLL);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(i2, i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.a.LJFF);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(i2, i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.a.LJ);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(i2, i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, this.a.LJI);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            ViewExtensionFunctionsKt.updateLayoutSize(i2, i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
    }
}
