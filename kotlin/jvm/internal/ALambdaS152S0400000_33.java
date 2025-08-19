package kotlin.jvm.internal;

import X.C1655100t3x;
import X.C1670080tS7;
import X.C1674170tYi;
import X.C299240BhP;
import X.InterfaceC1652780t0D;
import android.os.Trace;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.SlidePhase;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagContainerTemplate;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.ContainerStyle;
import com.ss.ugc.aweme.LabelContainer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public class ALambdaS152S0400000_33 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS152S0400000_33 aLambdaS152S0400000_33) {
        QIPresenter qIPresenter = (QIPresenter) aLambdaS152S0400000_33.l1;
        if (qIPresenter != null) {
            QModel qModel = (QModel) aLambdaS152S0400000_33.l0;
            View view = ((QUIModule) aLambdaS152S0400000_33.l2).getView();
            Intrinsics.checkNotNull(view);
            qIPresenter.bind(qModel, view, (QUIManager) aLambdaS152S0400000_33.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS152S0400000_33 aLambdaS152S0400000_33) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QUIManager:bindInner ");
        sb.append(((Class) aLambdaS152S0400000_33.l1).getSimpleName());
        Trace.beginSection(StringBuilderCache.release(sb));
        InterfaceC1652780t0D prefMonitor = ((QUIManager) aLambdaS152S0400000_33.l3).getPrefMonitor();
        if (prefMonitor != null) {
            ((C1655100t3x) prefMonitor).LIZ("onBindInner");
        }
        ((QUIManager) aLambdaS152S0400000_33.l3).bindInner((QUIModule) aLambdaS152S0400000_33.l2, (QModel) aLambdaS152S0400000_33.l0);
        Trace.endSection();
        QUIManager qUIManager = (QUIManager) aLambdaS152S0400000_33.l3;
        qUIManager.postBind(new ALambdaS864S0100000_33(qUIManager, 479));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS152S0400000_33 aLambdaS152S0400000_33) {
        Object obj;
        Object objCreateFailure;
        int iIntValue;
        TemplateTagContainer templateTagContainer = (TemplateTagContainer) aLambdaS152S0400000_33.l2;
        Object obj2 = aLambdaS152S0400000_33.l1;
        templateTagContainer.getClass();
        if (obj2 instanceof LabelContainer) {
            LabelContainer labelContainer = (LabelContainer) obj2;
            templateTagContainer.a = labelContainer;
            C1674170tYi c1674170tYi = TemplateTagContainerTemplate.Companion;
            int i = labelContainer.template;
            c1674170tYi.getClass();
            TemplateTagContainerTemplate[] templateTagContainerTemplateArrValues = TemplateTagContainerTemplate.values();
            int length = templateTagContainerTemplateArrValues.length;
            int i2 = 0;
            while (true) {
                obj = null;
                if (i2 < length) {
                    if (templateTagContainerTemplateArrValues[i2].getValue() == i) {
                        break;
                    }
                    i2++;
                } else {
                    C1674170tYi c1674170tYi2 = TemplateTagContainerTemplate.Companion;
                    break;
                }
            }
            templateTagContainer.setOrientation(0);
            templateTagContainer.setGravity(16);
            ContainerStyle containerStyle = labelContainer.style;
            if (containerStyle != null) {
                int i3 = containerStyle.height;
                if (i3 <= 0) {
                    i3 = 20;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(templateTagContainer, new ViewGroup.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C1670080tS7.LIZ(i3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                String str = containerStyle.color;
                if (str == null || str.length() == 0) {
                    str = "#FFFFFF";
                }
                try {
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.tag.tem.el.tem11", "app1sty", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                float fApplyDimension = TypedValue.applyDimension(1, containerStyle.borderRadius, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                if (fApplyDimension <= 0.0f) {
                    fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
                templateTagContainer.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(iIntValue), null, null, Float.valueOf(fApplyDimension), null, null));
            }
        }
        ((Function1) aLambdaS152S0400000_33.l0).invoke((TemplateTagContainer) aLambdaS152S0400000_33.l2);
        ((TemplateTagView) aLambdaS152S0400000_33.l3).addView((TemplateTagContainer) aLambdaS152S0400000_33.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS152S0400000_33 aLambdaS152S0400000_33) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QUIManager:bindInner ");
        sb.append(((Class) aLambdaS152S0400000_33.l1).getSimpleName());
        Trace.beginSection(StringBuilderCache.release(sb));
        InterfaceC1652780t0D prefMonitor = ((QUIManager) aLambdaS152S0400000_33.l3).getPrefMonitor();
        if (prefMonitor != null) {
            ((C1655100t3x) prefMonitor).LIZ("onBindInner");
        }
        ((QUIManager) aLambdaS152S0400000_33.l3).bindInner((QUIModule) aLambdaS152S0400000_33.l2, (QModel) aLambdaS152S0400000_33.l0);
        Trace.endSection();
        QIManagerBindListener bindListener = ((QUIManager) aLambdaS152S0400000_33.l3).getBindListener();
        if (bindListener != null) {
            bindListener.onBindInnerFinish();
        }
        QIManagerBindListener bindListener2 = ((QUIManager) aLambdaS152S0400000_33.l3).getBindListener2();
        if (bindListener2 != null) {
            bindListener2.onBindInnerFinish();
        }
        CopyOnWriteArrayList<QIManagerBindListener> copyOnWriteArrayList = ((QUIManager) aLambdaS152S0400000_33.l3).bindFinishListeners;
        if (copyOnWriteArrayList != null) {
            Iterator<QIManagerBindListener> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().onBindInnerFinish();
            }
        }
        InterfaceC1652780t0D prefMonitor2 = ((QUIManager) aLambdaS152S0400000_33.l3).getPrefMonitor();
        if (prefMonitor2 != null) {
            C1655100t3x c1655100t3x = (C1655100t3x) prefMonitor2;
            c1655100t3x.LIZ("onBindFinish");
            c1655100t3x.LIZ.LIZJ(SlidePhase.BIND_INNER);
        }
        ((QUIManager) aLambdaS152S0400000_33.l3).notifyAllModuleVisibilityChanged();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS152S0400000_33(Class cls, Class<T> cls2, QUIManager qUIManager, QUIModule qUIModule, QModel qModel) {
        super(0);
        this.$t = qModel;
        this.l1 = cls;
        this.l3 = cls2;
        this.l2 = qUIManager;
        this.l0 = qUIModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS152S0400000_33(TemplateTagContainer templateTagContainer, TemplateTagContainer templateTagContainer2, Object obj, Function1<? super TemplateTagContainer, Unit> function1, TemplateTagView templateTagView) {
        super(0);
        this.$t = templateTagView;
        this.l2 = templateTagContainer;
        this.l1 = templateTagContainer2;
        this.l0 = obj;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS152S0400000_33(QIPresenter qIPresenter, QModel qModel, QUIModule qUIModule, QUIManager qUIManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = qIPresenter;
        this.l0 = qModel;
        this.l2 = qUIModule;
        this.l3 = qUIManager;
    }
}
