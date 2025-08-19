package com.ss.android.ugc.aweme.tag.widget.pagerview;

import X.C05L2;
import X.C05L3;
import X.C0XNL;
import X.C1396660mL7;
import X.C1G48;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CustomTagContainerView extends FrameLayout implements View.OnClickListener, C05L2, C1G48 {
    public final TagStickerController a;
    public Map<Integer, View> b;
    public final Lazy c;
    public ArrayList<C1396660mL7> d;

    @Override // X.C1G48
    public final boolean LJJJZ() {
        return true;
    }

    public void setLazyMode(boolean z) {
    }

    private final C05L3 getMAdapter() {
        return (C05L3) this.c.getValue();
    }

    @Override // X.C1G48
    public final void LJIILLIIL() {
        this.d = CustomTagModel.LIZIZ();
        getMAdapter().setData(this.d);
        LJFF();
    }

    public final void LJFF() {
        if (this.d.isEmpty()) {
            LIZJ(R.id.php).setVisibility(0);
            LIZJ(R.id.dn6).setVisibility(8);
        } else {
            LIZJ(R.id.php).setVisibility(8);
            LIZJ(R.id.dn6).setVisibility(0);
        }
    }

    @Override // X.C05L2
    public final void LIZ(C1396660mL7 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.a.LJIJJLI().LJ(user.LJFF(), true, true);
    }

    @Override // X.C05L2
    public final void LIZIZ(C1396660mL7 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.d.remove(user);
        CustomTagModel.LIZJ(this.d);
        getMAdapter().notifyDataSetChanged();
        LJFF();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, CustomTagContainerView.class.getName());
            LIZLLL(this, view);
        }
    }

    public final View LIZJ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJ(C1396660mL7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C05L3 mAdapter = getMAdapter();
        if (mAdapter.f3277m == null) {
            mAdapter.f3277m = new ArrayList();
        }
        mAdapter.f3277m.add(0, it);
        mAdapter.notifyItemInserted(0);
        CustomTagModel.LIZJ(this.d);
        LJFF();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.pag9.CustomTagContainerView", "com_ss_android_ugc_aweme_tag_widget_pagerview_CustomTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTagContainerView(Context context, TagStickerController mTagStickerController) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mTagStickerController, "mTagStickerController");
        this.a = mTagStickerController;
        this.b = new LinkedHashMap();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 416));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35ca, this);
        ((RecyclerView) LIZJ(R.id.rou)).setAdapter(getMAdapter());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        ((RecyclerView) LIZJ(R.id.rou)).setLayoutManager(linearLayoutManager);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(R.id.few), new ACListenerS40S0100000_2(this, 4090));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(R.id.wad), new ACListenerS40S0100000_2(this, 4091));
        this.d = new ArrayList<>();
    }

    public static void LIZLLL(CustomTagContainerView customTagContainerView, View view) {
        String simpleName;
        customTagContainerView.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(customTagContainerView.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.pag9.CustomTagContainerView", "com_ss_android_ugc_aweme_tag_widget_pagerview_CustomTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
