package com.ss.android.ugc.aweme.notification.general.view.rips;

import X.C1264704qQ;
import X.C1264804qR;
import X.C1291504uk;
import X.C1350505Ae;
import X.C1449205f5;
import X.C15AD;
import X.C15AJ;
import X.C870003Lj;
import X.C969770bEa;
import X.InterfaceC1728110uxi;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeBottomTabUILogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes37.dex */
public final class GeneralNoticeBottomTabUI extends NestedRipsUI<GeneralNoticeBottomTabUILogic, C969770bEa> {
    public View divider;
    public C15AD generalNoticeParams;
    public LinearLayout tabContainerView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d22b0;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C969770bEa initialState() {
        return new C969770bEa(null, null);
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LJ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeBottomTabUI.observeUIState.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969770bEa) obj).a;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C969770bEa) obj).a = (List) obj2;
            }
        }, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeBottomTabUI.observeUIState.2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969770bEa) obj).b;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C969770bEa) obj).b = (String) obj2;
            }
        }).observe(getLifecycleOwner(), new C870003Lj(new ALambdaS907S0100000_23(this, 436)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GeneralNoticeBottomTabUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
        this.generalNoticeParams = (C15AD) getInjectionAware().get(C15AD.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object obj = getInjectionAware().get(Context.class, null);
        if (!(obj instanceof FragmentActivity)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context != null) {
            boolean z = C15AJ.LIZ;
            View viewLIZ = C15AJ.LIZ((Activity) context, layoutResource(), new ALambdaS566S0200000_41(parent, this, 75));
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.tabContainerView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ptf);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.pth);
        observeUIState();
    }

    public final void bindBottomTabLogic(List<C1449205f5> list, String str) {
        LinearLayout linearLayout;
        String string;
        LinearLayout linearLayout2;
        FragmentActivity fragmentActivity = this.generalNoticeParams.LJIILJJIL;
        if (!CollectionUtils.isEmpty(list) && fragmentActivity != null) {
            LinearLayout linearLayout3 = this.tabContainerView;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            if (!TiktokSkinHelper.isNightMode() && (linearLayout2 = this.tabContainerView) != null) {
                linearLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.BGCard));
            }
            LinearLayout linearLayout4 = this.tabContainerView;
            if (linearLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout4);
            }
            View view = this.divider;
            if (view != null) {
                view.setVisibility(0);
            }
            if (list != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1449205f5 c1449205f5 = (C1449205f5) obj;
                    if (c1449205f5 != null) {
                        LinearLayout linearLayout5 = this.tabContainerView;
                        if (linearLayout5 != null) {
                            C1264804qR c1264804qR = new C1264804qR(fragmentActivity, str);
                            C1264704qQ tabIconView = c1264804qR.getTabIconView();
                            tabIconView.getClass();
                            tabIconView.setText(c1449205f5.LIZ());
                            List<C1449205f5> listLIZJ = c1449205f5.LIZJ();
                            if (listLIZJ != null && (!listLIZJ.isEmpty())) {
                                Drawable drawable = ContextCompat.getDrawable(tabIconView.getContext(), R.drawable.__res_0x7f080951);
                                if (drawable != null) {
                                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, (float) 7.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                } else {
                                    drawable = null;
                                }
                                string = null;
                                tabIconView.setCompoundDrawables(drawable, null, null, null);
                                tabIconView.setCompoundDrawablePadding(C1291504uk.LIZ(4));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tabIconView, new ACListenerS16S0200000_2(tabIconView, listLIZJ, 837));
                            } else {
                                string = null;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tabIconView, new ACListenerS16S0200000_2(tabIconView, c1449205f5, 838));
                            }
                            CharSequence text = tabIconView.getText();
                            if (text != null) {
                                string = text.toString();
                            }
                            C1350505Ae.LIZIZ(tabIconView, string);
                            linearLayout5.addView(c1264804qR, new LinearLayout.LayoutParams(0, -1, 1.0f));
                        }
                        if (i != list.size() - 1 && (linearLayout = this.tabContainerView) != null) {
                            View view2 = new View(fragmentActivity);
                            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060188));
                            linearLayout.addView(view2, new LinearLayout.LayoutParams(C1291504uk.LIZ(Double.valueOf(0.5d)), C1291504uk.LIZ(17)));
                        }
                    }
                    i = i2;
                }
                return;
            }
            return;
        }
        LinearLayout linearLayout6 = this.tabContainerView;
        if (linearLayout6 != null) {
            linearLayout6.setVisibility(8);
        }
        LinearLayout linearLayout7 = this.tabContainerView;
        if (linearLayout7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout7);
        }
    }
}
