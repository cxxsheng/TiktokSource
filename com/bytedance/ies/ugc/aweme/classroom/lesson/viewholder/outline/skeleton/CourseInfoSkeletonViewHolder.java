package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.skeleton;

import X.AbstractC374180Eez;
import X.C0XNL;
import X.C780490Ucm;
import X.C842420WuT;
import X.C844390Wxe;
import X.C844430Wxi;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes52.dex */
public final class CourseInfoSkeletonViewHolder extends C842420WuT<C780490Ucm> {
    public final ViewModelLazy c;
    public final ViewModelLazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    public CourseInfoSkeletonViewHolder() {
        super(R.layout.__res_0x7f0d06a2);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(83);
        int i = 0;
        this.c = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844390Wxe.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        this.d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844430Wxi.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 249));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 248));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 250));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        C780490Ucm item = (C780490Ucm) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (item.LIZ) {
            View view = (View) this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-loadingView>(...)");
            ViewExtensionsKt.LJIIIIZZ(view);
            View view2 = (View) this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-errorView>(...)");
            ViewExtensionsKt.makeGone(view2);
        } else {
            View view3 = (View) this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "<get-loadingView>(...)");
            ViewExtensionsKt.LJII(view3);
            View view4 = (View) this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(view4, "<get-errorView>(...)");
            ViewExtensionsKt.LJIIIIZZ(view4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.g.getValue(), new View.OnClickListener() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.skeleton.CourseInfoSkeletonViewHolder.onBind.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ViewEventTracker.onViewClick(view5);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view5);
                } else {
                    OperateMonitor.onClick(view5, AnonymousClass1.class.getName());
                    LIZ(this, view5);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view5) {
                String simpleName;
                ((AbstractC374180Eez) CourseInfoSkeletonViewHolder.this.c.getValue()).el1(new ALambdaS851S0100000_20(CourseInfoSkeletonViewHolder.this, 157));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view5 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view5.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.vie.out9.ske.CourseInfoSkeletonViewHolder$onBind$1", "com_bytedance_ies_ugc_aweme_classroom_lesson_viewholder_outline_skeleton_CourseInfoSkeletonViewHolder$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
