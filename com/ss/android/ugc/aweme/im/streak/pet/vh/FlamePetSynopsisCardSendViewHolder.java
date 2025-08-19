package com.ss.android.ugc.aweme.im.streak.pet.vh;

import X.AbstractC1747760vTP;
import X.C0XNL;
import X.C1703850uKa;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747740vTN;
import X.C1748100vTx;
import X.C20433414qf;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS6S0201100_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FlamePetSynopsisCardSendViewHolder extends AbstractC1747760vTP<C1703850uKa> {
    public int T4;
    public boolean U4;

    @Override // X.AbstractC1747760vTP
    public final String o4() {
        return "invite";
    }

    @Override // X.AbstractC1747760vTP
    public final void s4() {
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder$setActionBarClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, FlamePetSynopsisCardSendViewHolder$setActionBarClick$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(FlamePetSynopsisCardSendViewHolder$setActionBarClick$1 flamePetSynopsisCardSendViewHolder$setActionBarClick$1, View view) {
                    String conversationId;
                    String string;
                    String string2;
                    int petId;
                    String conversationId2;
                    FlamePetSynopsisContent flamePetSynopsisContent;
                    flamePetSynopsisCardSendViewHolder$setActionBarClick$1.getClass();
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    SessionInfo sessionInfo = flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.n4;
                    String simpleName = null;
                    if (sessionInfo != null) {
                        conversationId = sessionInfo.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                    if (!flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.U4) {
                        IMLog.i("zyh ttt isCanclick actionTv false");
                    } else if (!NoDoubleClickUtils.isDoubleClick(view) && flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.T4 != 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("valid ");
                        flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.getClass();
                        sb.append(C1747740vTN.LIZLLL(conversationLJII, 1));
                        String strRelease = StringBuilderCache.release(sb);
                        if (conversationLJII != null) {
                            string2 = Long.valueOf(conversationLJII.getConversationShortId()).toString();
                        } else {
                            string2 = null;
                        }
                        IMLog.i(C1748100vTx.LIZ(strRelease, "invite_card", string2, String.valueOf(flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.Z2().getMsgId()), "FlamePetSynopsisCardViewHolder.kt", "didClick", "邀请卡片点击", 2));
                        flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.getClass();
                        String str = "";
                        if (C1747740vTN.LIZLLL(conversationLJII, 1)) {
                            DuxToast.showToast(C1740710vI2.LIZJ(), "该功能暂不支持使用", (Drawable) null);
                        } else {
                            FlamePetSynopsisCardSendViewHolder flamePetSynopsisCardSendViewHolder = flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a;
                            flamePetSynopsisCardSendViewHolder.U4 = false;
                            BaseContent baseContent = flamePetSynopsisCardSendViewHolder.C1;
                            if ((baseContent instanceof FlamePetSynopsisContent) && (flamePetSynopsisContent = (FlamePetSynopsisContent) baseContent) != null) {
                                petId = flamePetSynopsisContent.getPetId();
                            } else {
                                petId = 0;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                            SessionInfo sessionInfo2 = flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.n4;
                            if (sessionInfo2 != null && (conversationId2 = sessionInfo2.getConversationId()) != null) {
                                str = conversationId2;
                            }
                            ALambdaS6S0201100_34 aLambdaS6S0201100_34 = new ALambdaS6S0201100_34(flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a, conversationLJII, petId, jCurrentTimeMillis, 2);
                            streakDataFinder.getClass();
                            StreakDataFinder.LIZLLL(str, aLambdaS6S0201100_34, false);
                            str = "to_accept_directly";
                        }
                        flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.q4(str);
                    } else {
                        if (conversationLJII != null) {
                            string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
                        } else {
                            string = null;
                        }
                        IMLog.i(C1748100vTx.LIZ("按钮点击 双击无效拦截", "invite_card", string, String.valueOf(flamePetSynopsisCardSendViewHolder$setActionBarClick$1.a.Z2().getMsgId()), "FlamePetSynopsisCardViewHolder.kt", "didClick", "邀请卡片点击", 2));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(flamePetSynopsisCardSendViewHolder$setActionBarClick$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.vh.FlamePetSynopsisCardSendViewHolder$setActionBarClick$1", "com_ss_android_ugc_aweme_im_streak_pet_vh_FlamePetSynopsisCardSendViewHolder$setActionBarClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1747760vTP
    public final void u4() {
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder$setContentViewClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, FlamePetSynopsisCardSendViewHolder$setContentViewClick$1.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder$setContentViewClick$1 r13, android.view.View r14) {
                    /*
                        r13.getClass()
                        X.14qf r1 = X.C1723450uqC.LIZ()
                        com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder r0 = r13.a
                        com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.n4
                        r2 = 0
                        if (r0 == 0) goto L44
                        java.lang.String r0 = r0.getConversationId()
                    L12:
                        com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
                        r0 = 500(0x1f4, double:2.47E-321)
                        boolean r0 = X.C1373505Ja.LIZIZ(r14, r0)
                        if (r0 != 0) goto L46
                        com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder r3 = r13.a
                        int r1 = r3.T4
                        r0 = 2
                        if (r1 == r0) goto L46
                        com.ss.android.ugc.aweme.im.streak.StreakDataFinder r5 = com.ss.android.ugc.aweme.im.streak.StreakDataFinder.LIZ
                        com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r3.n4
                        if (r0 == 0) goto L31
                        java.lang.String r4 = r0.getConversationId()
                        if (r4 != 0) goto L33
                    L31:
                        java.lang.String r4 = ""
                    L33:
                        kotlin.jvm.internal.ALambdaS918S0100000_34 r3 = new kotlin.jvm.internal.ALambdaS918S0100000_34
                        com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder r1 = r13.a
                        r0 = 880(0x370, float:1.233E-42)
                        r3.<init>(r1, r0)
                        r5.getClass()
                        r0 = 0
                        com.ss.android.ugc.aweme.im.streak.StreakDataFinder.LIZJ(r4, r3, r0)
                        goto L77
                    L44:
                        r0 = r2
                        goto L12
                    L46:
                        java.lang.String r5 = "content 点击 双击无效拦截"
                        java.lang.String r6 = "invite_card"
                        if (r4 == 0) goto L75
                        long r0 = r4.getConversationShortId()
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        java.lang.String r7 = r0.toString()
                    L58:
                        com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder r0 = r13.a
                        com.bytedance.im.core.model.Message r0 = r0.Z2()
                        long r0 = r0.getMsgId()
                        java.lang.String r8 = java.lang.String.valueOf(r0)
                        java.lang.String r9 = "FlamePetSynopsisCardViewHolder.kt"
                        java.lang.String r10 = "didClick"
                        java.lang.String r11 = "邀请卡片点击"
                        r12 = 2
                        java.lang.String r0 = X.C1748100vTx.LIZ(r5, r6, r7, r8, r9, r10, r11, r12)
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
                        goto L77
                    L75:
                        r7 = r2
                        goto L58
                    L77:
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc3
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc3
                        if (r0 == 0) goto Lcf
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc3
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc3
                        if (r0 == 0) goto Lcf
                        java.lang.String r4 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lc3
                        java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc3
                        r3.<init>()     // Catch: java.lang.Exception -> Lc3
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lc3
                        r3.append(r0)     // Catch: java.lang.Exception -> Lc3
                        java.lang.String r0 = ",2,"
                        r3.append(r0)     // Catch: java.lang.Exception -> Lc3
                        java.lang.String r0 = r13.toString()     // Catch: java.lang.Exception -> Lc3
                        r3.append(r0)     // Catch: java.lang.Exception -> Lc3
                        r1 = 44
                        r3.append(r1)     // Catch: java.lang.Exception -> Lc3
                        if (r14 == 0) goto Lb0
                        java.lang.Class r0 = r14.getClass()     // Catch: java.lang.Exception -> Lc3
                        java.lang.String r2 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lc3
                    Lb0:
                        r3.append(r2)     // Catch: java.lang.Exception -> Lc3
                        r3.append(r1)     // Catch: java.lang.Exception -> Lc3
                        r3.append(r4)     // Catch: java.lang.Exception -> Lc3
                        java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> Lc3
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lc3
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> Lc3
                        return
                    Lc3:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.i.str4.pet.vh.FlamePetSynopsisCardSendViewHolder$setContentViewClick$1"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_im_streak_pet_vh_FlamePetSynopsisCardSendViewHolder$setContentViewClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    Lcf:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder$setContentViewClick$1.LIZ(com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder$setContentViewClick$1, android.view.View):void");
                }
            });
        }
    }

    @Override // X.AbstractC1747760vTP
    public final String v4() {
        if (this.u2) {
            return "inviter";
        }
        return "invitee";
    }

    @Override // X.AbstractC1747760vTP
    public final String w4() {
        int i = this.T4;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                return "invalid";
            }
            return "accepted";
        }
        return "to_be_accepted";
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0117  */
    @Override // X.AbstractC1747760vTP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r4() {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder.r4():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlamePetSynopsisCardSendViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.U4 = true;
    }

    @Override // X.AbstractC1747760vTP
    public final String p4(FlamePetSynopsisContent flamePetSynopsisContent) {
        DuxImageView duxImageView = this.R4;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        int i = this.T4;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                t4(false);
                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114620);
                Intrinsics.checkNotNull(string);
                return string;
            }
            t4(false);
            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11461f);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (this.u2) {
            t4(false);
            String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114623);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        t4(true);
        String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114621);
        Intrinsics.checkNotNull(string4);
        return string4;
    }
}
