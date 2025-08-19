package com.ss.android.ugc.aweme.im.streak.pet.vh;

import X.AbstractC1747760vTP;
import X.C0XNL;
import X.C1373505Ja;
import X.C1703850uKa;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747740vTN;
import X.C1747770vTQ;
import X.C1748100vTx;
import X.C20433414qf;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FlamePetSynopsisCardArgeeViewHolder extends AbstractC1747760vTP<C1703850uKa> {
    public static final /* synthetic */ int U4 = 0;
    public int T4;

    @Override // X.AbstractC1747760vTP
    public final String o4() {
        return "invite_success";
    }

    @Override // X.AbstractC1747760vTP
    public final void s4() {
    }

    @Override // X.AbstractC1747760vTP
    public final void u4() {
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardArgeeViewHolder$setContentViewClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, FlamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(FlamePetSynopsisCardArgeeViewHolder$setContentViewClick$1 flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1, View view) {
                    String conversationId;
                    String string;
                    String conversationId2;
                    flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.getClass();
                    String simpleName = null;
                    String str = "";
                    if (!C1373505Ja.LIZIZ(view, 500L) && flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.a.T4 != 1) {
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        SessionInfo sessionInfo = flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.a.n4;
                        if (sessionInfo != null) {
                            conversationId = sessionInfo.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("vaild ");
                        sb.append(C1747740vTN.LIZLLL(conversationLJII, 3));
                        String strRelease = StringBuilderCache.release(sb);
                        if (conversationLJII != null) {
                            string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
                        } else {
                            string = null;
                        }
                        IMLog.i(C1748100vTx.LIZ(strRelease, "invite_card", string, String.valueOf(flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.a.Z2().getMsgId()), "FlamePetSynopsisCardArgeeViewHolder.kt", "didClick", "邀请卡片点击", 2));
                        if (C1747740vTN.LIZLLL(conversationLJII, 3)) {
                            DuxToast.showToast(C1740710vI2.LIZJ(), "该功能暂不支持使用", (Drawable) null);
                        } else {
                            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                            SessionInfo sessionInfo2 = flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.a.n4;
                            if (sessionInfo2 != null && (conversationId2 = sessionInfo2.getConversationId()) != null) {
                                str = conversationId2;
                            }
                            ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.a, 879);
                            streakDataFinder.getClass();
                            StreakDataFinder.LIZJ(str, aLambdaS918S0100000_34, false);
                            str = "to_achievement_detail";
                        }
                    }
                    flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.a.q4(str);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(flamePetSynopsisCardArgeeViewHolder$setContentViewClick$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.vh.FlamePetSynopsisCardArgeeViewHolder$setContentViewClick$1", "com_ss_android_ugc_aweme_im_streak_pet_vh_FlamePetSynopsisCardArgeeViewHolder$setContentViewClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1747760vTP
    public final String v4() {
        if (this.u2) {
            return "invitee";
        }
        return "inviter";
    }

    @Override // X.AbstractC1747760vTP
    public final String w4() {
        if (this.T4 == 0) {
            return "accepted";
        }
        return "invalid";
    }

    @Override // X.AbstractC1747760vTP
    public final void r4() {
        String conversationId;
        int i;
        String str = Z2().getExt().get("a:pet_elf_invite_accept");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.n4;
        String string = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        boolean zLIZLLL = C1747740vTN.LIZLLL(conversationLJII, 3);
        boolean zLIZ = C1747770vTQ.LIZ(Z2());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgPetElfInviteAccept");
        sb.append(str);
        sb.append(" isInvaild");
        sb.append(zLIZLLL);
        sb.append(" isSamePet ");
        sb.append(zLIZ);
        String strRelease = StringBuilderCache.release(sb);
        if (conversationLJII != null) {
            string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
        }
        IMLog.i(C1748100vTx.LIZ(strRelease, "invite_card", string, String.valueOf(Z2().getMsgId()), "FlamePetSynopsisCardArgeeViewHolder.kt", "didShow", "邀请卡片展示", 2));
        if (!zLIZLLL && !Intrinsics.areEqual(str, "2") && zLIZ) {
            i = 0;
        } else {
            i = 1;
        }
        this.T4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlamePetSynopsisCardArgeeViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.AbstractC1747760vTP
    public final String p4(FlamePetSynopsisContent flamePetSynopsisContent) {
        DuxImageView duxImageView = this.R4;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        int i = this.T4;
        if (i != 0) {
            if (i != 1) {
                return "";
            }
            View view = this.Q4;
            if (view != null) {
                view.setEnabled(false);
            }
            t4(false);
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114620);
            Intrinsics.checkNotNull(string);
            return string;
        }
        View view2 = this.Q4;
        if (view2 != null) {
            view2.setEnabled(true);
        }
        t4(true);
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114622);
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
