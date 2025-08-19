package com.ss.android.ugc.aweme.im.streak.pet.vh;

import X.C1720800ulv;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C1865690yXc;
import X.C558280LoF;
import X.C577040MdP;
import X.InterfaceC1709500uTh;
import Y.ACListenerS46S0200000_34;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS95S1200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@Deprecated(message = "will not consumed!")
/* loaded from: classes29.dex */
public abstract class BaseNoticeCardViewHolder<T extends C577040MdP<? extends SystemContent>> extends BasicViewHolder<T> {
    public ConstraintLayout M4;
    public ImageView N4;
    public TextView O4;
    public TextView P4;
    public TextView Q4;
    public String R4;
    public final InterceptTouchLinearLayout S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        C1754270vdu.LJFF().LJJIIJ();
        return false;
    }

    public void q4() {
        TextView textView = this.Q4;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS46S0200000_34(textView, this, 18));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        int iK3 = k3();
        AhaUtil.Companion.getClass();
        int iLIZ = iK3 - C1865690yXc.LIZ(112.0f);
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dn5);
        this.M4 = constraintLayout;
        if (constraintLayout != null) {
            constraintLayout.setMinWidth(iLIZ);
        }
        this.N4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nj8);
        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_title);
        this.P4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yb6);
        this.Q4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1lv_res_0x7f0ab39c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, null);
        C1720800ulv.LIZIZ(this.Q4);
        q4();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        SystemContent systemContent;
        String str;
        SystemContent.Key key;
        Map<String, String> extra;
        SystemContent.Key[] template;
        SystemContent.Key key2;
        Map<String, String> extra2;
        super.onAttachedToWindow();
        BaseContent baseContent = this.C1;
        Boolean boolValueOf = null;
        if ((baseContent instanceof SystemContent) && (systemContent = (SystemContent) baseContent) != null) {
            SystemContent.Key[] template2 = systemContent.getTemplate();
            if (template2 != null && template2.length != 0 && (template = systemContent.getTemplate()) != null && (key2 = template[0]) != null && (extra2 = key2.getExtra()) != null) {
                C1854550yFe.LJJJJJ(extra2.get(Scene.SCENE_SERVICE), Z2().getConversationId(), this.n4, null);
            }
            int type = systemContent.getType();
            if (type != 116) {
                if (type != 137) {
                    if (type != 139) {
                        if (type != 189) {
                            if (type != 186) {
                                if (type == 187) {
                                    SessionInfo sessionInfo = this.n4;
                                    if (sessionInfo != null) {
                                        boolValueOf = Boolean.valueOf(sessionInfo.isGroupChat());
                                    }
                                    p4(boolValueOf, "streak_monster_mature");
                                    return;
                                }
                                return;
                            }
                            SessionInfo sessionInfo2 = this.n4;
                            if (sessionInfo2 != null) {
                                boolValueOf = Boolean.valueOf(sessionInfo2.isGroupChat());
                            }
                            p4(boolValueOf, "streak_monster_invite");
                            return;
                        }
                        SessionInfo sessionInfo3 = this.n4;
                        if (sessionInfo3 != null) {
                            boolValueOf = Boolean.valueOf(sessionInfo3.isGroupChat());
                        }
                        p4(boolValueOf, "closeFriend");
                        return;
                    }
                    SessionInfo sessionInfo4 = this.n4;
                    if (sessionInfo4 != null) {
                        boolValueOf = Boolean.valueOf(sessionInfo4.isGroupChat());
                    }
                    p4(boolValueOf, "chat_failed");
                    return;
                }
                SystemContent.Key[] template3 = systemContent.getTemplate();
                if (template3 == null || (key = (SystemContent.Key) ArraysKt___ArraysKt.getOrNull(template3, 0)) == null || (extra = key.getExtra()) == null || (str = extra.get("consecutive_chat_level")) == null) {
                    str = "";
                }
                SessionInfo sessionInfo5 = this.n4;
                if (sessionInfo5 != null) {
                    boolValueOf = Boolean.valueOf(sessionInfo5.isGroupChat());
                }
                p4(boolValueOf, str);
                return;
            }
            SessionInfo sessionInfo6 = this.n4;
            if (sessionInfo6 != null) {
                boolValueOf = Boolean.valueOf(sessionInfo6.isGroupChat());
            }
            p4(boolValueOf, LiveAudienceAvatarConfig.DEFAULT);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseNoticeCardViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.S4 = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.S4;
        if (interceptTouchLinearLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C558280LoF.LJFF(msg.getConversationId()) && !isWallpaperFinalSet()) {
            ConstraintLayout constraintLayout = this.M4;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(R.drawable.im_bginput_corners_12dp);
            }
            TextView textView = this.Q4;
            if (textView != null) {
                textView.setBackgroundResource(R.drawable.im_bgprimary_corners_8dp);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.M4;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundResource(R.drawable.im_bg_msg_notice_card_wallpaper);
        }
        TextView textView2 = this.Q4;
        if (textView2 == null) {
            return;
        }
        textView2.setBackgroundResource(R.drawable.im_bgpaneltoneios_corners_8dp);
    }

    public void r4(SystemContent content) {
        boolean zIsGroupChat;
        String str;
        String str2;
        Map mapLIZLLL;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(content, "content");
        SessionInfo sessionInfo = this.n4;
        int i = 0;
        if (sessionInfo != null) {
            zIsGroupChat = sessionInfo.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        String str5 = "";
        if (content.getType() == 139) {
            this.R4 = "recovery";
            Map<String, String> map = ChatMilestoneUIManager.LIZ;
            ChatMilestoneUIManager.LIZ("disable", "", true, new ALambdaS918S0100000_34((BaseNoticeCardViewHolder) this, 875));
            Map<String, Object> map2 = IMChatMilestoneSetting.LIZ;
            String strLIZJ = IMChatMilestoneSetting.LIZJ(this.R4, zIsGroupChat, false);
            SystemContent.Key[] template = content.getTemplate();
            if (template != null) {
                int length = template.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Map<String, String> extra = template[i].getExtra();
                    if (extra != null) {
                        str4 = extra.get("recover_to_days");
                    } else {
                        str4 = null;
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(str4)) {
                        TextView textView = this.O4;
                        if (textView != null) {
                            textView.setText(StringsKt__StringsJVMKt.replace$default(strLIZJ, "{day}", String.valueOf(str4), false, 4, (Object) null));
                        }
                    } else {
                        i++;
                    }
                }
            }
        } else if (content.getType() == 189) {
            this.R4 = "closeFriend";
            Map<String, String> map3 = ChatMilestoneUIManager.LIZ;
            ChatMilestoneUIManager.LIZ("closeFriend", "", true, new ALambdaS918S0100000_34((BaseNoticeCardViewHolder) this, 876));
            TextView textView2 = this.O4;
            if (textView2 != null) {
                Map<String, Object> map4 = IMChatMilestoneSetting.LIZ;
                textView2.setText(IMChatMilestoneSetting.LIZJ(this.R4, zIsGroupChat, true));
            }
        } else {
            SystemContent.Key[] template2 = content.getTemplate();
            if (template2 != null) {
                int length2 = template2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    SystemContent.Key key = template2[i2];
                    Map<String, String> extra2 = key.getExtra();
                    if (extra2 != null && (str2 = extra2.get("consecutive_chat_level")) != null) {
                        this.R4 = str2;
                    }
                    if (MessageViewHelper.LJFF(content, key.getExtra()).booleanValue()) {
                        Map<String, String> extra3 = key.getExtra();
                        if (extra3 != null && (str = extra3.get("consecutive_chat_level")) != null) {
                            Map<String, String> map5 = ChatMilestoneUIManager.LIZ;
                            ChatMilestoneUIManager.LIZ(str, "", true, new ALambdaS918S0100000_34((BaseNoticeCardViewHolder) this, 877));
                        }
                    } else {
                        i2++;
                    }
                }
            }
            TextView textView3 = this.O4;
            if (textView3 != null) {
                Map<String, Object> map6 = IMChatMilestoneSetting.LIZ;
                textView3.setText(IMChatMilestoneSetting.LIZJ(this.R4, zIsGroupChat, false));
            }
        }
        TextView textView4 = this.P4;
        if (textView4 != null) {
            Map<String, Object> map7 = IMChatMilestoneSetting.LIZ;
            String str6 = this.R4;
            if (str6 != null && (mapLIZLLL = IMChatMilestoneSetting.LIZLLL(str6, zIsGroupChat, true)) != null && (str3 = (String) mapLIZLLL.get("subtitle")) != null) {
                str5 = str3;
            }
            textView4.setText(str5);
        }
        TextView textView5 = this.Q4;
        if (textView5 != null) {
            Map<String, Object> map8 = IMChatMilestoneSetting.LIZ;
            textView5.setText(IMChatMilestoneSetting.LIZIZ(this.R4, zIsGroupChat));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1754270vdu.LJFF().LJJIIJ();
        return super.P3(message, baseContent);
    }

    public final void p4(Boolean bool, String str) {
        SystemContent systemContent;
        Message messageZ2 = Z2();
        BaseContent baseContent = this.C1;
        if (baseContent instanceof SystemContent) {
            systemContent = (SystemContent) baseContent;
        } else {
            systemContent = null;
        }
        SystemNoticeMobHelper.LJFF(messageZ2, systemContent, new ALambdaS95S1200000_13(str, (String) this, (BaseNoticeCardViewHolder<C577040MdP<? extends SystemContent>>) bool, (Boolean) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: o4, reason: merged with bridge method [inline-methods] */
    public void r2(T item, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        SystemContent systemContent = (SystemContent) item.LIZIZ;
        if (systemContent == null) {
            return;
        }
        r4(systemContent);
    }
}
