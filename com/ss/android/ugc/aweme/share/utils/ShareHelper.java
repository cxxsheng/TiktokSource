package com.ss.android.ugc.aweme.share.utils;

import X.C08LK;
import X.C20670715nq;
import X.InterfaceC1094210eTI;
import X.InterfaceC1147480frD;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes38.dex */
public class ShareHelper {
    public static List<C20670715nq> LIZLLL() {
        List<C20670715nq> list = ShareManager.inst().LIZ;
        if (list == null) {
            return new ArrayList();
        }
        OldPluginService.createIPluginServicebyMonsterPlugin(false);
        for (int size = list.size() - 1; size >= 0; size--) {
            C20670715nq c20670715nq = list.get(size);
            if (c20670715nq.LIZLLL() == 4) {
                list.remove(size);
            }
            if (TextUtils.equals("chat_merge", c20670715nq.LIZJ()) && !IMProxy.get().canIm()) {
                list.remove(size);
            }
        }
        return list;
    }

    public static List<String> LJ() {
        ArrayList arrayList = new ArrayList();
        LIZLLL();
        if (LIZLLL().size() == 0) {
            arrayList.add("chat_merge");
            arrayList.add("qq");
            arrayList.add("qzone");
            arrayList.add("weixin");
            arrayList.add("weixin_moments");
            arrayList.add("duoshan");
            arrayList.add("toutiao");
            arrayList.add("weibo");
            arrayList.add("more");
        } else {
            Iterator<C20670715nq> it = LIZLLL().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().LIZJ());
            }
        }
        return arrayList;
    }

    public static boolean LJFF(String str) {
        if (!TextUtils.equals(str, "weixin") && !TextUtils.equals(str, "qq") && !TextUtils.equals(str, "qzone") && !TextUtils.equals(str, "weixin_moments")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(int i, String str) {
        C20670715nq c20670715nqLIZJ = LIZJ(str, LIZLLL());
        if (c20670715nqLIZJ == null || c20670715nqLIZJ.LIZLLL() != i) {
            return false;
        }
        return true;
    }

    public static C20670715nq LIZJ(String str, List<C20670715nq> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C20670715nq c20670715nq = list.get(i);
            if (TextUtils.equals(str, c20670715nq.LIZJ())) {
                return c20670715nq;
            }
        }
        return null;
    }

    public static void goShareChannelMainPage(InterfaceC1147480frD interfaceC1147480frD, Context context) {
        if (interfaceC1147480frD != null) {
            if (ToolUtils.isInstalledApp(context, interfaceC1147480frD.getPackageName())) {
                ToolUtils.openInstalledApp(context, interfaceC1147480frD.getPackageName());
            } else {
                DmtToast.makeNeutralToast(context, interfaceC1147480frD.LIZ(context)).show();
            }
        }
    }

    public static C08LK LIZ(final Activity activity, InterfaceC1094210eTI interfaceC1094210eTI, View.OnClickListener onClickListener) {
        if (TextUtils.equals(interfaceC1094210eTI.key(), "chat_merge") && IMProxy.get().getXPlanService().LIZIZ()) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            int iDip2Px = (int) UIUtils.dip2Px(activity, 10.0f);
            layoutParams.leftMargin = iDip2Px;
            layoutParams.setMarginStart(iDip2Px);
            C08LK c08lk = new C08LK(activity) { // from class: X.08LJ
                public static final /* synthetic */ int d = 0;

                @Override // X.C08LL
                public int getLayoutResource() {
                    return R.layout.__res_0x7f0d3357;
                }

                @Override // X.C08LK, X.C08LL, android.view.View
                public boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.XPlanIMShareItem", "com_ss_android_ugc_aweme_share_XPlanIMShareItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08lk, onClickListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08lk, layoutParams);
            IMProxy.get().getXPlanService().LJIIIIZZ(c08lk.getShareTextView());
            IMProxy.get().getXPlanService().LJFF(activity, (RemoteImageView) c08lk.getShareImageView());
            return c08lk;
        }
        return C08LK.LIZ(activity, interfaceC1094210eTI.label(), interfaceC1094210eTI.LJIIJ(), onClickListener);
    }
}
