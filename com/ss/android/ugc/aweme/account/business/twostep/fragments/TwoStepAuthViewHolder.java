package com.ss.android.ugc.aweme.account.business.twostep.fragments;

import X.AbstractC800750VMo;
import X.C0V3T;
import X.C0XNL;
import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TwoStepAuthViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final C0V3T a;
    public final Activity b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public AbstractC800750VMo g;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, TwoStepAuthViewHolder.class.getName());
            h2(this, view);
        }
    }

    public static void h2(TwoStepAuthViewHolder twoStepAuthViewHolder, View view) {
        String simpleName;
        AbstractC800750VMo abstractC800750VMo;
        twoStepAuthViewHolder.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (abstractC800750VMo = twoStepAuthViewHolder.g) != null) {
            twoStepAuthViewHolder.a.NG(abstractC800750VMo);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(twoStepAuthViewHolder.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.fra15.TwoStepAuthViewHolder", "com_ss_android_ugc_aweme_account_business_twostep_fragments_TwoStepAuthViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoStepAuthViewHolder(View itemView, C0V3T clickListener, Activity activity) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = clickListener;
        this.b = activity;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 358));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 360));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 357));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 359));
    }
}
