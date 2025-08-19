package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend;

import X.C0FF8;
import X.C0MKW;
import X.C1720800ulv;
import X.C1730050v0q;
import X.C1746200vQt;
import X.C1848800y6N;
import X.C20433714qi;
import X.C575070MaE;
import X.C577040MdP;
import X.C579980Mi9;
import X.C580190MiU;
import X.InterfaceC1709500uTh;
import X.InterfaceC1851510yAk;
import Y.ACListenerS4S0310000_48;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.CloseFriendApplyExpireTime;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ApplyCloseFriendViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ApplyCloseFriendCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class ApplyCloseFriendViewHolder extends BasicViewHolder<C0MKW> {
    public RemoteImageView M4;
    public RemoteImageView N4;
    public DuxImageView O4;
    public FrameLayout P4;
    public DuxTextView Q4;
    public DuxTextView R4;
    public DuxTextView S4;
    public DuxImageView T4;
    public final Lazy U4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return true;
    }

    public final String q4() {
        if (this.g2) {
            return m3();
        }
        return this.b2.getUid();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        ApplyCloseFriendCardContent applyCloseFriendCardContent;
        super.onAttachedToWindow();
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof ApplyCloseFriendCardContent) && (applyCloseFriendCardContent = (ApplyCloseFriendCardContent) baseContent) != null) {
            boolean zR4 = r4(applyCloseFriendCardContent, Z2());
            if (applyCloseFriendCardContent.isApplyComplete()) {
                String str = C1848800y6N.LIZ;
                C1848800y6N.LJJIIZ("complete", this.Z, q4(), zR4);
            } else if (this.g2) {
                String str2 = C1848800y6N.LIZ;
                C1848800y6N.LJJIIZ("send", this.Z, q4(), zR4);
            } else {
                String str3 = C1848800y6N.LIZ;
                C1848800y6N.LJJIIZ("receive", this.Z, q4(), zR4);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.onc);
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_g_res_0x7f0a918d);
        this.O4 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ljx);
        this.P4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c_t);
        this.Q4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2s);
        this.R4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2r);
        this.T4 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tgh);
        this.S4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2q);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(R.drawable.im_close_friend_bg_msg_card);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplyCloseFriendViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.U4 = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(228));
    }

    public final void p4(String str) {
        if (this.g2) {
            Object value = this.U4.getValue();
            String strM3 = m3();
            value.getClass();
            C580190MiU.LIZ(strM3, "close_friends_accepttance");
            String str2 = C1848800y6N.LIZ;
            C1848800y6N.LJJIIJZLJL("complete", "inner_feed", this.Z, q4());
            return;
        }
        this.U4.getValue().getClass();
        InterfaceC1851510yAk moment = PlatformAbility.LIZIZ.getMoment();
        Boolean bool = Boolean.FALSE;
        moment.LJJIII("close_friends_accepttance", null, null, null, bool, bool);
        String str3 = C1848800y6N.LIZ;
        C1848800y6N.LJJIIJZLJL("complete", "camera", this.Z, q4());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0Mi7
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                ApplyCloseFriendCardContent applyCloseFriendCardContent;
                if (!C579980Mi9.LIZ(this.LJIIIZ)) {
                    BaseContent baseContent2 = this.LJIIJ;
                    if ((baseContent2 instanceof ApplyCloseFriendCardContent) && (applyCloseFriendCardContent = (ApplyCloseFriendCardContent) baseContent2) != null && !applyCloseFriendCardContent.isApplyComplete()) {
                        return super.LJIL();
                    }
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                this.LJIIIZ = message;
                this.LJIIJ = baseContent;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public static boolean r4(ApplyCloseFriendCardContent applyCloseFriendCardContent, Message message) {
        long jLongValue;
        if (applyCloseFriendCardContent.isApplyComplete() || C579980Mi9.LIZ(message)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        if (message.getCreatedAt() + ((Number) CloseFriendApplyExpireTime.LIZ.getValue()).longValue() >= jCurrentTimeMillis + jLongValue) {
            return false;
        }
        return true;
    }

    public final void o4(RemoteImageView remoteImageView, String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "ApplyCloseFriendViewHolder-bindAvatar";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS918S0100000_34((SimpleDraweeView) remoteImageView, 641));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Drawable background;
        GradientDrawable gradientDrawable;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        Drawable background2;
        GradientDrawable gradientDrawable2;
        DuxTextView duxTextView;
        C1746200vQt c1746200vQt;
        C1746200vQt c1746200vQt2;
        String strReplace$default;
        int i2;
        IMUser singleChatFromUser;
        List<C1746200vQt> listLJIIJJI;
        List<C1746200vQt> listLJIIJJI2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        ApplyCloseFriendCardContent applyCloseFriendCardContent = (ApplyCloseFriendCardContent) item.LIZIZ;
        if (applyCloseFriendCardContent != null) {
            final boolean zIsApplyComplete = applyCloseFriendCardContent.isApplyComplete();
            Context applicationContext = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
            C1720800ulv.LIZIZ(this.S4);
            DuxTextView duxTextView2 = this.S4;
            if (duxTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS4S0310000_48(duxTextView2, zIsApplyComplete, this, applicationContext, 1));
            }
            this.V1.LJIIL(this.x);
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: X.1Cd8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC2238791Cd8.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC2238791Cd8 viewOnClickListenerC2238791Cd8, View view) {
                        String simpleName;
                        if (zIsApplyComplete) {
                            this.p4("close_friends_accepttance");
                        } else {
                            ApplyCloseFriendViewHolder applyCloseFriendViewHolder = this;
                            if (applyCloseFriendViewHolder.g2) {
                                Object value = applyCloseFriendViewHolder.U4.getValue();
                                String strM3 = this.m3();
                                value.getClass();
                                C580190MiU.LIZ(strM3, "close_friends_invitation");
                                String str = C1848800y6N.LIZ;
                                ApplyCloseFriendViewHolder applyCloseFriendViewHolder2 = this;
                                C1848800y6N.LJJIIJZLJL("send", "inner_feed", applyCloseFriendViewHolder2.Z, applyCloseFriendViewHolder2.q4());
                            } else {
                                Object value2 = applyCloseFriendViewHolder.U4.getValue();
                                String strM32 = this.m3();
                                value2.getClass();
                                C580190MiU.LIZ(strM32, "close_friends_invitation");
                                String str2 = C1848800y6N.LIZ;
                                ApplyCloseFriendViewHolder applyCloseFriendViewHolder3 = this;
                                C1848800y6N.LJJIIJZLJL("receive", "inner_feed", applyCloseFriendViewHolder3.Z, applyCloseFriendViewHolder3.q4());
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC2238791Cd8.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.clo36.ApplyCloseFriendViewHolder$bindCommon$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_closeFriend_ApplyCloseFriendViewHolder$bindCommon$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            DuxTextView duxTextView3 = this.S4;
            if (duxTextView3 != null) {
                background = duxTextView3.getBackground();
            } else {
                background = null;
            }
            if (background instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) background;
            } else {
                gradientDrawable = null;
            }
            if (gradientDrawable != null) {
                boolean zLIZ = C579980Mi9.LIZ(Z2());
                if (zIsApplyComplete) {
                    i3 = R.color.__res_0x7f060152;
                } else {
                    if (!this.g2 && !zLIZ) {
                        i3 = R.color.__res_0x7f060156;
                    } else {
                        i3 = R.color.__res_0x7f060f10;
                    }
                    if (this.g2 || zLIZ) {
                        i4 = R.color.__res_0x7f060198;
                    }
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), i3));
                    duxTextView3.setBackground(gradientDrawable);
                    duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), i4));
                }
                i4 = R.color.ConstTextInverse;
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), i3));
                duxTextView3.setBackground(gradientDrawable);
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), i4));
            }
            DuxTextView duxTextView4 = this.Q4;
            if (duxTextView4 != null) {
                layoutParams = duxTextView4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            if (zIsApplyComplete) {
                if (layoutParams2 != null) {
                    layoutParams2.topToBottom = R.id.c_t;
                }
                FrameLayout frameLayout = this.P4;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                DuxImageView duxImageView = this.O4;
                if (duxImageView != null) {
                    duxImageView.setVisibility(8);
                }
                DuxImageView duxImageView2 = this.T4;
                if (duxImageView2 != null) {
                    duxImageView2.setVisibility(8);
                }
                C577040MdP c577040MdP = (C577040MdP) this.v2;
                if (c577040MdP != null && (listLJIIJJI2 = c577040MdP.LJIIJJI()) != null) {
                    c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI2);
                } else {
                    c1746200vQt = null;
                }
                C577040MdP c577040MdP2 = (C577040MdP) this.v2;
                if (c577040MdP2 != null && (listLJIIJJI = c577040MdP2.LJIIJJI()) != null) {
                    c1746200vQt2 = (C1746200vQt) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, 1);
                } else {
                    c1746200vQt2 = null;
                }
                if (c1746200vQt != null) {
                    ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, null, null, false);
                } else {
                    o4(this.M4, m3(), ConversationExtKt.LJIJI(Z2().getConversationId()));
                }
                if (c1746200vQt2 != null) {
                    ImFrescoHelper.LJIIIZ(c1746200vQt2, this.N4, null, null, null, false);
                } else {
                    o4(this.N4, this.b2.getUid(), this.b2.getSecUid());
                }
                if (this.g2) {
                    DuxTextView duxTextView5 = this.Q4;
                    if (duxTextView5 != null) {
                        duxTextView5.setText(applyCloseFriendCardContent.getSenderTitle());
                    }
                    DuxTextView duxTextView6 = this.R4;
                    if (duxTextView6 != null) {
                        String senderSubTitle = applyCloseFriendCardContent.getSenderSubTitle();
                        if (senderSubTitle != null) {
                            SessionInfo sessionInfo = this.n4;
                            if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getGender() == 2) {
                                i2 = R.string.__res_0x7f113ff6;
                            } else {
                                i2 = R.string.__res_0x7f113ffa;
                            }
                            String string = applicationContext.getString(i2);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(senderSubTitle, "{1}", string, false, 4, (Object) null);
                        } else {
                            strReplace$default = null;
                        }
                        duxTextView6.setText(strReplace$default);
                    }
                    DuxTextView duxTextView7 = this.S4;
                    if (duxTextView7 != null) {
                        duxTextView7.setText(applyCloseFriendCardContent.getSenderBtnText());
                    }
                } else {
                    DuxTextView duxTextView8 = this.Q4;
                    if (duxTextView8 != null) {
                        duxTextView8.setText(applyCloseFriendCardContent.getReceiverTitle());
                    }
                    DuxTextView duxTextView9 = this.R4;
                    if (duxTextView9 != null) {
                        duxTextView9.setText(applyCloseFriendCardContent.getReceiverSubTitle());
                    }
                    DuxTextView duxTextView10 = this.S4;
                    if (duxTextView10 != null) {
                        duxTextView10.setText(applyCloseFriendCardContent.getReceiverBtnText());
                    }
                }
            } else {
                if (layoutParams2 != null) {
                    layoutParams2.topToBottom = R.id.ljx;
                }
                FrameLayout frameLayout2 = this.P4;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                DuxImageView duxImageView3 = this.O4;
                if (duxImageView3 != null) {
                    duxImageView3.setVisibility(0);
                }
                DuxImageView duxImageView4 = this.T4;
                if (duxImageView4 != null) {
                    duxImageView4.setVisibility(0);
                }
                boolean zLIZ2 = C579980Mi9.LIZ(Z2());
                if (this.g2) {
                    DuxTextView duxTextView11 = this.Q4;
                    if (duxTextView11 != null) {
                        duxTextView11.setText(applyCloseFriendCardContent.getSenderTitle());
                    }
                    DuxTextView duxTextView12 = this.R4;
                    if (duxTextView12 != null) {
                        duxTextView12.setText(applyCloseFriendCardContent.getSenderSubTitle());
                    }
                    if (zLIZ2) {
                        DuxTextView duxTextView13 = this.S4;
                        if (duxTextView13 != null) {
                            duxTextView13.setText(applyCloseFriendCardContent.getSenderBtnTextAfter());
                        }
                    } else {
                        DuxTextView duxTextView14 = this.S4;
                        if (duxTextView14 != null) {
                            duxTextView14.setText(applyCloseFriendCardContent.getSenderBtnTextBefore());
                        }
                    }
                } else {
                    DuxTextView duxTextView15 = this.Q4;
                    if (duxTextView15 != null) {
                        duxTextView15.setText(applyCloseFriendCardContent.getReceiverTitle());
                    }
                    DuxTextView duxTextView16 = this.R4;
                    if (duxTextView16 != null) {
                        duxTextView16.setText(applyCloseFriendCardContent.getReceiverSubTitle());
                    }
                    if (zLIZ2) {
                        DuxTextView duxTextView17 = this.S4;
                        if (duxTextView17 != null) {
                            duxTextView17.setText(applyCloseFriendCardContent.getReceiverBtnTextAfter());
                        }
                    } else {
                        DuxTextView duxTextView18 = this.S4;
                        if (duxTextView18 != null) {
                            duxTextView18.setText(applyCloseFriendCardContent.getReceiverBtnTextBefore());
                        }
                    }
                }
            }
            if (layoutParams2 != null && (duxTextView = this.Q4) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
            }
            if (r4(applyCloseFriendCardContent, item.LIZ)) {
                DuxTextView duxTextView19 = this.R4;
                if (duxTextView19 != null) {
                    duxTextView19.setEnabled(false);
                }
                DuxTextView duxTextView20 = this.R4;
                if (duxTextView20 != null) {
                    duxTextView20.setText(R.string.__res_0x7f113d17);
                }
                DuxImageView duxImageView5 = this.T4;
                if (duxImageView5 != null) {
                    duxImageView5.setVisibility(8);
                }
                DuxTextView duxTextView21 = this.S4;
                if (duxTextView21 != null) {
                    duxTextView21.setEnabled(false);
                }
                DuxTextView duxTextView22 = this.S4;
                if (duxTextView22 != null) {
                    duxTextView22.setText(R.string.__res_0x7f113d18);
                }
                DuxTextView duxTextView23 = this.S4;
                if (duxTextView23 != null) {
                    duxTextView23.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
                }
                DuxTextView duxTextView24 = this.S4;
                if (duxTextView24 != null) {
                    background2 = duxTextView24.getBackground();
                } else {
                    background2 = null;
                }
                if ((background2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background2) != null) {
                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f10));
                }
                ContentViewContainer contentViewContainer2 = this.x;
                if (contentViewContainer2 != null) {
                    contentViewContainer2.LIZLLL(null);
                    return;
                }
                return;
            }
            DuxTextView duxTextView25 = this.R4;
            if (duxTextView25 != null) {
                duxTextView25.setEnabled(true);
            }
            DuxTextView duxTextView26 = this.S4;
            if (duxTextView26 == null) {
                return;
            }
            duxTextView26.setEnabled(true);
        }
    }
}
