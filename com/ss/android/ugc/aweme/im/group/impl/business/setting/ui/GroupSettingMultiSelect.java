package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0XNL;
import X.C1832960xgp;
import X.C1833040xgx;
import X.C1833070xh0;
import X.C397450FbQ;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS612S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupSettingMultiSelect extends GroupSettingDialog {
    public String i;
    public Map<String, String> j;
    public boolean k;
    public int l;

    public final void setHalfScreen(boolean z) {
        this.k = z;
    }

    public final void setParentHeight(int i) {
        this.l = i;
    }

    public GroupSettingMultiSelect(Context context) {
        super(context, null, 0);
    }

    public final void setEntryLimitMapChange(Map<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.j = value;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog, X.AbstractC678040Qbv, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupSettingMultiSelect", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupSettingMultiSelect_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog
    public final void H1(C1832960xgp c1832960xgp, C397450FbQ c397450FbQ) {
        String strLIZJ;
        String strLJI;
        String strLIZIZ = null;
        if (c397450FbQ != null) {
            strLIZJ = c397450FbQ.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, "0")) {
            getSelectedValueTextView().setText(c397450FbQ.LIZIZ());
            return;
        }
        DmtTextView selectedValueTextView = getSelectedValueTextView();
        StringBuilder sb = StringBuilderCache.get();
        if (c1832960xgp != null) {
            strLJI = c1832960xgp.LJI();
        } else {
            strLJI = null;
        }
        sb.append(strLJI);
        sb.append("  ");
        if (c397450FbQ != null) {
            strLIZIZ = c397450FbQ.LIZIZ();
        }
        sb.append(strLIZIZ);
        selectedValueTextView.setText(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog, X.AbstractC678040Qbv
    public final void D1(final C1832960xgp currentMenu, final String conversationId, Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> valueModifyListener, Function1<? super String, String> currentValueProvider, final Function0<String> limitJsonStringProvider) {
        List<C1832960xgp> listLJ;
        List<C397450FbQ> listLJIIIIZZ;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(currentMenu, "currentMenu");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(valueModifyListener, "valueModifyListener");
        Intrinsics.checkNotNullParameter(currentValueProvider, "currentValueProvider");
        Intrinsics.checkNotNullParameter(limitJsonStringProvider, "limitJsonStringProvider");
        getTitleTv().setText(currentMenu.LJI());
        getHintTitleTv().setText(currentMenu.LIZLLL());
        this.i = currentMenu.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the bindData currentSelectValue  ");
        sb.append(this.i);
        sb.append(" menuKey  ");
        sb.append(currentMenu.LJ());
        IMLog.i(StringBuilderCache.release(sb));
        C1833040xgx c1833040xgxLJIIIZ = currentMenu.LJIIIZ();
        if (c1833040xgxLJIIIZ != null && (listLJ = c1833040xgxLJIIIZ.LJ()) != null) {
            for (C1832960xgp c1832960xgp : listLJ) {
                if (Intrinsics.areEqual(c1832960xgp.LJ(), currentMenu.LJ()) && (listLJIIIIZZ = c1832960xgp.LJIIIIZZ()) != null) {
                    for (C397450FbQ c397450FbQ : listLJIIIIZZ) {
                        if (c397450FbQ != null) {
                            strLIZJ = c397450FbQ.LIZJ();
                        } else {
                            strLIZJ = null;
                        }
                        if (Intrinsics.areEqual(strLIZJ, this.i)) {
                            H1(c1832960xgp, c397450FbQ);
                        }
                    }
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRootLayout(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupSettingMultiSelect$bindData$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, GroupSettingMultiSelect$bindData$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(GroupSettingMultiSelect$bindData$2 groupSettingMultiSelect$bindData$2, View view) {
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                Context context = groupSettingMultiSelect$bindData$2.a.getContext();
                String simpleName = null;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                C1833070xh0 c1833070xh0 = GroupEntryLimitMultiSelectFragment.Companion;
                if (fragmentActivity != null) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                } else {
                    supportFragmentManager = null;
                }
                C1833040xgx c1833040xgxLJIIIZ2 = currentMenu.LJIIIZ();
                String strLJ = currentMenu.LJ();
                GroupSettingMultiSelect groupSettingMultiSelect = groupSettingMultiSelect$bindData$2.a;
                String str = groupSettingMultiSelect.i;
                String cid = conversationId;
                Function0<String> limitJsonStringProvider2 = limitJsonStringProvider;
                boolean z = groupSettingMultiSelect.k;
                int i = groupSettingMultiSelect.l;
                ALambdaS612S0200000_36 aLambdaS612S0200000_36 = new ALambdaS612S0200000_36(currentMenu, groupSettingMultiSelect, 2);
                c1833070xh0.getClass();
                Intrinsics.checkNotNullParameter(cid, "cid");
                Intrinsics.checkNotNullParameter(limitJsonStringProvider2, "limitJsonStringProvider");
                if (supportFragmentManager != null) {
                    if (supportFragmentManager.findFragmentByTag("GroupEntryLimitMultiSelectFragment") != null) {
                        IMLog.LIZJ("the fragment already has in fm");
                    } else {
                        GroupEntryLimitMultiSelectFragment groupEntryLimitMultiSelectFragment = new GroupEntryLimitMultiSelectFragment(c1833040xgxLJIIIZ2, strLJ, str, cid, limitJsonStringProvider2, z, i, aLambdaS612S0200000_36);
                        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.add(groupEntryLimitMultiSelectFragment, "GroupEntryLimitMultiSelectFragment");
                        fragmentTransactionBeginTransaction.commit();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(groupSettingMultiSelect$bindData$2.toString());
                        sb2.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupSettingMultiSelect$bindData$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupSettingMultiSelect$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
