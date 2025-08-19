package com.ss.android.ugc.aweme.im.picker.rips.top;

import X.AbstractC1123630fEk;
import X.C0MQH;
import X.C0UIQ;
import X.C1320904zU;
import X.C1366290lY8;
import X.C1366310lYA;
import X.C1708080uRP;
import X.C1839300xr3;
import X.C1841180xu5;
import X.C1841910xvG;
import X.C1843620xy1;
import X.C1843680xy7;
import X.InterfaceC1728110uxi;
import X.InterfaceC572490MQq;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.params.TitleLeftRenderState;
import com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi;
import com.ss.android.ugc.aweme.im.picker.rips.container.root.PickerRootUIApi;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerCellStateServiceLogic;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes31.dex */
public final class PickerTitleUI extends RipsUI<NothingLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1843680xy7 Companion;
    public View bottomLine;
    public ImageView closeIcon;
    public final ReadOnlyProperty pageLogic$delegate;
    public DuxPopover pageSelectPopover;
    public final List<AbstractC1123630fEk> pages;
    public final ReadOnlyProperty panelApi$delegate;
    public final C1841180xu5 pickerParams;
    public TextView rightText;
    public final ReadOnlyProperty rootApi$delegate;
    public View selectIcon;
    public ViewPropertyAnimator selectIconAnimator;
    public final ReadOnlyProperty stateServiceLogic$delegate;
    public ViewGroup subtitleContainer;
    public TextView subtitleView;
    public final C1843620xy1 titleParams;
    public TextView titleView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d174a;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final PickerPageServiceLogic getPageLogic() {
        return (PickerPageServiceLogic) this.pageLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final PickerRootUIApi getRootApi() {
        return (PickerRootUIApi) this.rootApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final PickerCellStateServiceLogic getStateServiceLogic() {
        return (PickerCellStateServiceLogic) this.stateServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        ViewPropertyAnimator viewPropertyAnimator = this.selectIconAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        DuxPopover duxPopover = this.pageSelectPopover;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    public final void animateSelectIconWhenHidePopover() {
        ViewPropertyAnimator viewPropertyAnimator = this.selectIconAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        View view = this.selectIcon;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectIcon");
            view = null;
        }
        ViewPropertyAnimator duration = view.animate().rotation(0.0f).setDuration(300L);
        this.selectIconAnimator = duration;
        if (duration != null) {
            duration.start();
        }
    }

    public final void animateSelectIconWhenShowPopover() {
        ViewPropertyAnimator viewPropertyAnimator = this.selectIconAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        View view = this.selectIcon;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectIcon");
            view = null;
        }
        ViewPropertyAnimator duration = view.animate().rotation(180.0f).setDuration(300L);
        this.selectIconAnimator = duration;
        if (duration != null) {
            duration.start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0xy7] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerTitleUI.class, "pageLogic", "getPageLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PickerTitleUI.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/im/picker/rips/container/root/PickerRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PickerTitleUI.class, "stateServiceLogic", "getStateServiceLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerCellStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PickerTitleUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/picker/rips/container/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0xy7
        };
    }

    public final void showPopover() {
        Activity activity;
        DuxPopover duxPopover = this.pageSelectPopover;
        int i = 0;
        if (duxPopover != null && duxPopover.isShowing()) {
            return;
        }
        View view = this.selectIcon;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectIcon");
            view = null;
        }
        DuxPopover duxPopover2 = this.pageSelectPopover;
        if (duxPopover2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
        }
        Object obj = getInjectionAware().get(Context.class, null);
        if ((obj instanceof Activity) && (activity = (Activity) obj) != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setUseDefaultView(false);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060f8b));
            builder.LJJIIJZLJL = true;
            builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
            C1366310lYA c1366310lYA = new C1366310lYA(activity);
            c1366310lYA.LIZJ = Boolean.TRUE;
            for (AbstractC1123630fEk abstractC1123630fEk : this.pages) {
                C1366310lYA.LIZ(c1366310lYA, abstractC1123630fEk.LIZ, new ALambdaS509S0200000_36(this, abstractC1123630fEk, 38), false, 12);
            }
            C1366290lY8 c1366290lY8LIZIZ = c1366310lYA.LIZIZ();
            c1366290lY8LIZIZ.setElevation(100.0f);
            Iterator<AbstractC1123630fEk> it = this.pages.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), getPageLogic().e.getValue())) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            c1366290lY8LIZIZ.LIZLLL(i);
            builder.setView(c1366290lY8LIZIZ);
            builder.setOutSideTouchable(true);
            builder.LIZ(80);
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0xy6
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    this.LIZ.animateSelectIconWhenHidePopover();
                }
            });
            DuxPopover duxPopoverBuild = builder.build();
            this.pageSelectPopover = duxPopoverBuild;
            if (duxPopoverBuild != null) {
                PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, view, 80, true, 0.0f, 0, (int) UExKt.dp(4), false);
                return;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.CONTACT_PICKER, "ContactPickerTitleUI activity not found when show pageSelectPopover");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView(myView);
        initListener(myView);
    }

    public final void setCurSelectPage(AbstractC1123630fEk abstractC1123630fEk) {
        TextView textView = this.subtitleView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
            textView = null;
        }
        textView.setText(abstractC1123630fEk.LIZ);
        PickerPageServiceLogic pageLogic = getPageLogic();
        CommonExtKt.LIZIZ(pageLogic.e, pageLogic, abstractC1123630fEk);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.pageLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.rootApi$delegate = getInjectionAware().LJIIIZ(this, PickerRootUIApi.class, null);
        this.stateServiceLogic$delegate = getInjectionAware().LJIIIZ(this, PickerCellStateServiceLogic.class, null);
        C1841180xu5 c1841180xu5 = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.pickerParams = c1841180xu5;
        this.titleParams = c1841180xu5.LJ;
        this.pages = c1841180xu5.LIZ.LIZ;
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
    }

    private final void initListener(View view) {
        int i;
        Object value;
        InterfaceC572490MQq interfaceC572490MQq;
        MutableStateFlow style;
        TitleLeftRenderState titleLeftRenderState;
        C1843620xy1 c1843620xy1 = this.titleParams;
        if (c1843620xy1 != null && (titleLeftRenderState = c1843620xy1.LJFF) != null) {
            i = C0UIQ.LIZ[titleLeftRenderState.ordinal()];
        } else {
            i = -1;
        }
        if (i == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp).setVisibility(8);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2637));
        }
        C1843620xy1 c1843620xy12 = this.titleParams;
        if (c1843620xy12 != null && (interfaceC572490MQq = c1843620xy12.LIZIZ) != null && (style = interfaceC572490MQq.getStyle()) != null) {
            value = style.getValue();
        } else {
            value = null;
        }
        if (value instanceof C0MQH) {
            ImageView imageView = this.closeIcon;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
                imageView = null;
            }
            imageView.setVisibility(8);
            InterfaceC572490MQq interfaceC572490MQq2 = this.titleParams.LIZIZ;
            TextView textView = this.rightText;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS26S0200000_13(interfaceC572490MQq2, this, 53));
            CommonExtKt.LIZ(interfaceC572490MQq2.getStyle(), getLifecycleOwner(), new PickerTitleUI$initListener$1$3(this, null));
        } else if (value instanceof C1839300xr3) {
            TextView textView2 = this.rightText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightText");
                textView2 = null;
            }
            textView2.setVisibility(8);
            ImageView imageView2 = this.closeIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            ImageView imageView3 = this.closeIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
                imageView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 2636));
        }
        getStateServiceLogic().h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1320904zU(new ALambdaS897S0100000_13(this, 490)));
    }

    private final void setupLayoutParamsAndSubtitle(List<? extends AbstractC1123630fEk> list) {
        boolean z;
        C1843620xy1 c1843620xy1 = this.titleParams;
        if (c1843620xy1 != null && c1843620xy1.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup viewGroup = null;
        if (!z) {
            ViewGroup viewGroup2 = this.subtitleContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(8);
            return;
        }
        if (list.isEmpty()) {
            ViewGroup viewGroup3 = this.subtitleContainer;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            } else {
                viewGroup = viewGroup3;
            }
            viewGroup.setVisibility(8);
            return;
        }
        if (list.size() == 1) {
            String str = ((AbstractC1123630fEk) CollectionsKt___CollectionsKt.first((List) list)).LIZ;
            if (StringExtKt.isNotNullOrEmpty(str) && str != null) {
                return;
            }
            ViewGroup viewGroup4 = this.subtitleContainer;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            } else {
                viewGroup = viewGroup4;
            }
            viewGroup.setVisibility(8);
            return;
        }
        String str2 = ((AbstractC1123630fEk) CollectionsKt___CollectionsKt.first((List) list)).LIZ;
        TextView textView = this.subtitleView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
            textView = null;
        }
        textView.setText(str2);
        ViewGroup viewGroup5 = this.subtitleContainer;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            viewGroup5 = null;
        }
        viewGroup5.setVisibility(0);
        View view = this.selectIcon;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectIcon");
            view = null;
        }
        view.setVisibility(0);
        ViewGroup viewGroup6 = this.subtitleContainer;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
        } else {
            viewGroup = viewGroup6;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 2638));
    }

    private final void initView(View view) {
        String str;
        int i;
        C1843620xy1 c1843620xy1 = this.titleParams;
        if (c1843620xy1 != null && c1843620xy1.LJI != null) {
            Rect rect = c1843620xy1.LJI;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(rect.left, rect.top, rect.right, rect.bottom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
        C1843620xy1 c1843620xy12 = this.titleParams;
        if (c1843620xy12 != null && c1843620xy12.LJII != null) {
            view.setMinimumHeight(c1843620xy12.LJII.intValue());
        }
        C1843620xy1 c1843620xy13 = this.titleParams;
        if (c1843620xy13 != null && c1843620xy13.LJ != null) {
            view.setBackground(c1843620xy13.LJ.LIZ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.titleView = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView = null;
        }
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zfj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.subtitleContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uwp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.subtitleView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.selectIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r7z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.rightText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.bottomLine = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.closeIcon = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            imageView = null;
        }
        imageView.setImageDrawable(getForceColorDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_dialog_close));
        TextView textView2 = this.titleView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView2 = null;
        }
        C1843620xy1 c1843620xy14 = this.titleParams;
        if (c1843620xy14 == null || (str = c1843620xy14.LIZ) == null) {
            str = "";
        }
        textView2.setText(str);
        View view2 = this.bottomLine;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLine");
            view2 = null;
        }
        C1843620xy1 c1843620xy15 = this.titleParams;
        boolean z = false;
        if (c1843620xy15 != null && c1843620xy15.LIZJ) {
            i = 0;
        } else {
            i = 8;
        }
        view2.setVisibility(i);
        setupLayoutParamsAndSubtitle(this.pages);
        TextView textView3 = this.titleView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView3 = null;
        }
        textView3.setTextColor(getForceColorResult((Context) getInjectionAware().get(Context.class, null), R.color.TextPrimary));
        TextView textView4 = this.subtitleView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleView");
            textView4 = null;
        }
        textView4.setTextColor(getForceColorResult((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060198));
        C1843620xy1 c1843620xy16 = this.titleParams;
        if (c1843620xy16 != null && !c1843620xy16.LJIIIIZZ) {
            z = true;
        }
        ViewExtentionKt.LIZIZ(view, !z);
    }

    private final Drawable getForceColorDrawable(Context context, int i) {
        return C1841910xvG.LIZ(context, i, this.pickerParams.LIZJ.LIZ);
    }

    private final int getForceColorResult(Context context, int i) {
        return C1841910xvG.LIZIZ(context, i, this.pickerParams.LIZJ.LIZ);
    }
}
