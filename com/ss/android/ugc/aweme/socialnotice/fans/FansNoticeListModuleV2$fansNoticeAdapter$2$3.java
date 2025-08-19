package com.ss.android.ugc.aweme.socialnotice.fans;

import X.C0WV9;
import X.C110S;
import X.C19315810an;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS86S0201000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public /* synthetic */ class FansNoticeListModuleV2$fansNoticeAdapter$2$3 extends FunctionReferenceImpl implements Function2<Integer, View, Unit> {
    public FansNoticeListModuleV2$fansNoticeAdapter$2$3(Object obj) {
        super(2, obj, FansNoticeListModuleV2.class, "showDeleteDialog", "showDeleteDialog(ILandroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, View view) throws Throwable {
        invoke(num.intValue(), view);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.bytedance.dux.popover.DuxPopover] */
    public final void invoke(int i, View view) throws Throwable {
        User user;
        BaseNotice baseNotice;
        FollowNotice followNotice;
        FansNoticeListModuleV2 fansNoticeListModuleV2 = (FansNoticeListModuleV2) this.receiver;
        if (view == null) {
            fansNoticeListModuleV2.getClass();
            return;
        }
        Object objLLLLZLLIL = fansNoticeListModuleV2.LJ().LLLLZLLIL(i);
        Object obj = null;
        if ((objLLLLZLLIL instanceof BaseNotice) && (baseNotice = (BaseNotice) objLLLLZLLIL) != null && (followNotice = baseNotice.getFollowNotice()) != null) {
            user = followNotice.getUser();
        } else {
            user = null;
        }
        ArrayList arrayList = new ArrayList();
        if (user != null && C19315810an.LJIIJ(user)) {
            arrayList.add(new C110S(R.drawable.__res_0x7f080964, "移除粉丝", new ALambdaS86S0201000_38(fansNoticeListModuleV2, i, user, 5), false));
        }
        arrayList.add(new C110S(R.drawable.__res_0x7f082f61, "删除通知", new ALambdaS137S0101000_38(fansNoticeListModuleV2, i, 14), true));
        new Object() { // from class: X.110X
        }.getClass();
        Context context = view.getContext();
        Activity activityLIZ = C0WV9.LIZ(context);
        if (activityLIZ != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(objectRef, (Ref.ObjectRef<DuxPopover>) 434);
            DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
            builder.setUseDefaultView(false);
            builder.LIZIZ = true;
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06012a));
            builder.LJJIIJZLJL = true;
            builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
            Intrinsics.checkNotNull(context);
            DuxPopoverEntranceMenuView.Builder builder2 = new DuxPopoverEntranceMenuView.Builder(context);
            builder2.LJ = Boolean.TRUE;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C110S c110s = (C110S) it.next();
                if (c110s.LIZJ) {
                    builder2.LIZ(c110s.LIZ, Integer.valueOf(c110s.LIZIZ), new ALambdaS511S0200000_38(c110s, (C110S) aLambdaS854S0100000_23, (Function0<Unit>) 156));
                } else {
                    builder2.LIZIZ(c110s.LIZ, Integer.valueOf(c110s.LIZIZ), new ALambdaS511S0200000_38(c110s, (C110S) aLambdaS854S0100000_23, (Function0<Unit>) 157));
                }
            }
            DuxPopoverEntranceMenuView duxPopoverEntranceMenuViewLIZJ = builder2.LIZJ();
            duxPopoverEntranceMenuViewLIZJ.setElevation(100.0f);
            builder.setView(duxPopoverEntranceMenuViewLIZJ);
            builder.LIZ(80);
            ?? Build = builder.build();
            objectRef.element = Build;
            PopoverHelper.LIZ.showPopoverSmartly(Build, view, 48, true, 0.0f, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
            obj = objectRef.element;
        }
        fansNoticeListModuleV2.w = new WeakReference<>(obj);
    }
}
