package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline;

import X.C398420Fcz;
import X.C842420WuT;
import X.C844120WxD;
import X.C844320WxX;
import X.C844350Wxa;
import X.C845180Wyv;
import X.C845590Wza;
import Y.ACListenerS13S0400000_20;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntranceType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomVipServiceEntranceModel;
import com.bytedance.ies.ugc.aweme.classroom.outline.OutlineOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.FlowLayout;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class CourseServiceViewHolder extends C842420WuT<C844320WxX> {
    public final Lazy c;
    public final ViewModelLazy d;
    public final ViewModelLazy e;
    public final ViewModelLazy f;
    public final ViewModelLazy g;

    public final FlowLayout h2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlowLayout) value;
    }

    public CourseServiceViewHolder() {
        super(R.layout.__res_0x7f0d06a3);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 153));
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(83);
        int i = 0;
        this.d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        this.e = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        this.f = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        this.g = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomVipServiceEntranceModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        new ViewModelLazy(Reflection.getOrCreateKotlinClass(OutlineOperationViewModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
    }

    public final boolean i2(ServiceEntrance serviceEntrance) {
        String schema = serviceEntrance.getSchema();
        if (!SmartRouter.canOpen(schema)) {
            return false;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), schema);
        for (Map.Entry<String, String> entry : getRootViewModel().Zk1().entrySet()) {
            smartRouteBuildRoute.withParam(entry.getKey(), entry.getValue());
        }
        smartRouteBuildRoute.open();
        return true;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        int i2;
        C844350Wxa c844350Wxa;
        C844320WxX item = (C844320WxX) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        int size = item.LIZ.size();
        int childCount = h2().getChildCount();
        while (true) {
            i2 = 0;
            if (childCount >= size) {
                break;
            }
            FlowLayout flowLayoutH2 = h2();
            C844350Wxa c844350Wxa2 = new C844350Wxa(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c844350Wxa2, new ViewGroup.MarginLayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            flowLayoutH2.addView(c844350Wxa2);
            childCount++;
        }
        int i3 = 3;
        if (size <= 3) {
            i3 = size;
        } else if (size == 4) {
            i3 = 2;
        }
        int iLIZIZ = C845590Wza.LIZIZ(getContext());
        if (PadUtils.LIZJ()) {
            iLIZIZ = MathKt__MathJVMKt.roundToInt(iLIZIZ * 0.6f);
        }
        int iRoundToInt = ((iLIZIZ - ((i3 - 1) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / i3;
        FlowLayout flowLayoutH22 = h2();
        int childCount2 = flowLayoutH22.getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            View childAt = flowLayoutH22.getChildAt(i4);
            if (i4 < size) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iRoundToInt;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
                    ViewExtensionsKt.LJIIIIZZ(childAt);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                ViewExtensionsKt.makeGone(childAt);
            }
        }
        for (Object obj2 : item.LIZ) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ServiceEntrance serviceEntrance = (ServiceEntrance) obj2;
            View childAt2 = h2().getChildAt(i2);
            if ((childAt2 instanceof C844350Wxa) && (c844350Wxa = (C844350Wxa) childAt2) != null) {
                String iconUrl = serviceEntrance.getIconUrl();
                if (iconUrl != null) {
                    c844350Wxa.setLeftIcon(iconUrl);
                } else {
                    Integer iconResourceId = serviceEntrance.getIconResourceId();
                    if (iconResourceId != null) {
                        c844350Wxa.setLeftIcon(iconResourceId.intValue());
                    }
                }
                String title = serviceEntrance.getTitle();
                if (title != null) {
                    c844350Wxa.setServiceTitle(title);
                }
                if (serviceEntrance.getBadgeNumber() != null && !Intrinsics.areEqual(serviceEntrance.getServiceType(), ServiceEntranceType.IM.getValue())) {
                    c844350Wxa.setNumberText(serviceEntrance.getBadgeNumber());
                } else {
                    c844350Wxa.setNumberText(null);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c844350Wxa, new ACListenerS13S0400000_20(c844350Wxa, this, c844350Wxa, serviceEntrance, 0));
                C844120WxD.LIZJ("show", serviceEntrance, getRootViewModel().Zk1());
                if (Intrinsics.areEqual(serviceEntrance.getServiceType(), ServiceEntranceType.NOTE.getValue())) {
                    C398420Fcz.LIZ("show", getRootViewModel().Zk1());
                }
            }
            i2 = i5;
        }
    }
}
