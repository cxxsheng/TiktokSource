package com.ss.android.ugc.aweme.im.utils.message;

import X.C0MIN;
import X.C1740710vI2;
import X.C1747070vSI;
import X.C1747140vSP;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20861016dR;
import X.C558280LoF;
import X.C574450MYe;
import X.C574460MYf;
import X.C581230MkA;
import X.InterfaceC1747250vSa;
import X.ViewOnLongClickListenerC1720850um0;
import X.ViewOnTouchListenerC1747270vSc;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoEnterFrom;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoShowType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessageContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MessageViewHelper {

    public static class EmptySpan extends BackgroundColorSpan {
    }

    public static boolean LJIIIZ(int i) {
        return i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 7 || i == 8 || i == 9 || i == 10 || i == 11 || i == 12 || i == 14 || i == 13 || i == 15 || i == 16 || i == 17 || i == 18 || i == 19 || i == 22 || i == 24 || i == 25 || i == 20 || i == 30 || i == 32 || i == 26 || i == 28 || i == 29 || i == 31 || i == 100001 || i == 35 || i == 34 || i == 40 || i == 100004 || i == 37 || i == 36 || i == 39 || i == 41 || i == 42 || i == 43;
    }

    public static int LJI(Context context, boolean z) {
        int i;
        if (z) {
            i = R.color.Secondary;
        } else {
            i = R.color.__res_0x7f0601f2;
        }
        if (context == null) {
            context = C1740710vI2.LIZJ();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public static int LJII(Message message, Context context) {
        if (message != null) {
            return LJI(context, C558280LoF.LJFF(message.getConversationId()));
        }
        return LJI(context, false);
    }

    public static Boolean LJ(SystemContent systemContent, Map<String, String> map) {
        boolean z;
        String str = map.get("consecutive_chat_level");
        if (str != null && !str.isEmpty() && LJFF(systemContent, map).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static Boolean LJFF(SystemContent systemContent, Map<String, String> map) {
        boolean z;
        if (map != null && ProfileManager.VERSION.equals(map.get("prefer_icon")) && (systemContent.getType() == 137 || systemContent.getType() == 189 || systemContent.getType() == 116 || systemContent.getType() == 139 || systemContent.getType() == 140 || systemContent.getType() == 158 || systemContent.getType() == 154)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static void LJIIJJI(TextView textView, String str, Serializable serializable) {
        Bundle bundle;
        if (textView == null) {
            return;
        }
        Object tag = textView.getTag();
        boolean z = tag instanceof Bundle;
        if (z) {
            bundle = (Bundle) tag;
        } else {
            bundle = new Bundle();
        }
        bundle.putSerializable(str, serializable);
        if (!z) {
            textView.setTag(bundle);
        }
    }

    public static void LJIILL(Context context, TextView textView, boolean z) {
        if (z && textView != null && context != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060f4e));
        }
    }

    public static CharSequence LJIJ(TextView textView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
            return "";
        }
        SpannableString spannableString = new SpannableString(str);
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e75);
        if (str.contains(string)) {
            C574450MYe c574450MYe = new C574450MYe(i);
            int iIndexOf = str.indexOf(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c574450MYe, iIndexOf, string.length() + iIndexOf, 33);
        }
        textView.setText(spannableString);
        return spannableString;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C581230MkA LJIIIIZZ(com.bytedance.im.core.model.Message r16, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIIIIZZ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent, boolean):X.0MkA");
    }

    public static void LIZ(Context context, View view, TextView textView, boolean z) {
        if (textView != null && view != null) {
            if (z) {
                view.setBackgroundResource(R.drawable.im_bg_new_notice_msg_wallpaper);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            } else {
                view.setBackgroundResource(R.drawable.im_bginput_corners_12dp);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary));
            }
        }
    }

    public static void LJIILIIL(TextView textView, CharSequence charSequence, Message message, boolean z) {
        textView.setVisibility(8);
        if (charSequence != null && !TextUtils.isEmpty(charSequence)) {
            textView.setText(charSequence);
            textView.setVisibility(0);
            if (z) {
                LJIIJJI(textView, "msg", message);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new ViewOnLongClickListenerC1720850um0());
                textView.setHighlightColor(-16776961);
            }
        }
    }

    public static void LIZIZ(Context context, ViewGroup viewGroup, DuxTextView duxTextView, boolean z) {
        if (duxTextView != null && viewGroup != null) {
            if (z) {
                duxTextView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            } else {
                duxTextView.setBackgroundResource(0);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
            marginLayoutParams.leftMargin = ZoomUtils.LJ(context, 40.0d);
            marginLayoutParams.rightMargin = ZoomUtils.LJ(context, 40.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            duxTextView.setMaxWidth(UIUtils.getScreenWidth(context) - ZoomUtils.LJI(context, 130));
            duxTextView.setEllipsize(TextUtils.TruncateAt.END);
            int iLJ = ZoomUtils.LJ(context, 4.0d);
            viewGroup.setPadding(0, iLJ, 0, iLJ);
        }
    }

    public static void LIZJ(TextView textView, Context context, boolean z, int i) {
        if (textView == null) {
            return;
        }
        if (z) {
            textView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        } else {
            textView.setBackgroundResource(0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.leftMargin = ZoomUtils.LJ(context, 40.0d);
        marginLayoutParams.rightMargin = ZoomUtils.LJ(context, 40.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        int iLJ = ZoomUtils.LJ(context, 4.0d);
        int iLJ2 = ZoomUtils.LJ(context, 10.0d);
        textView.setPadding(iLJ2, iLJ, iLJ2, iLJ);
    }

    public static void LJIIJ(SystemContent systemContent, int i, String str, SessionInfo sessionInfo) {
        if (systemContent != null && systemContent.getTemplate() != null && systemContent.getTemplate().length > 0) {
            if (i != 0) {
                SystemContent.Key key = systemContent.getTemplate()[0];
                if (SystemContent.LinkTypeExtra.isSafeWarningLink(key)) {
                    HashMap map = new HashMap();
                    map.put("action_type", "show");
                    C1866710yZG.LJFF("im_official_alert", map);
                }
                if (key.getAction() != 3 && key.getAction() != 7) {
                    if (key.getAction() == 4 && i == 7398) {
                        C1854550yFe.LJJJJJ(String.valueOf(i), str, sessionInfo, null);
                    }
                } else if (key.getExtra() != null) {
                    C1854550yFe.LJJJJJ(key.getExtra().get(Scene.SCENE_SERVICE), str, sessionInfo, null);
                }
                if (systemContent instanceof CheckMessageContent) {
                    CheckMessageContent checkMessageContent = (CheckMessageContent) systemContent;
                    if (checkMessageContent.getImBeenBan() != null && checkMessageContent.getImBeenBan().booleanValue()) {
                        String enterFrom = ImBanInfoEnterFrom.CHAT.getValue();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        C1747070vSI c1747070vSI = new C1747070vSI(enterFrom, "im_message_block_notice_show");
                        c1747070vSI.LIZIZ(ImBanInfoShowType.MSG_NOTICE);
                        c1747070vSI.LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 7815) {
            C1854550yFe.LJJJJJ("share_self_video_fail", str, sessionInfo, null);
        }
    }

    public static void LJIILLIIL(DmtTextView dmtTextView, String str, String str2, C0MIN c0min, InterfaceC1747250vSa interfaceC1747250vSa) {
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf < 0) {
            dmtTextView.setText(str);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c0min, iIndexOf, str2.length() + iIndexOf, 33);
        dmtTextView.setText(spannableString);
        dmtTextView.setMovementMethod(LinkMovementMethod.getInstance());
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, new ViewOnTouchListenerC1747270vSc(interfaceC1747250vSa, dmtTextView));
        dmtTextView.setVisibility(0);
    }

    public static void LJIIZILJ(Message message, SystemContent systemContent, TextView textView, String str, Function1 function1) {
        textView.setVisibility(8);
        boolean z = true;
        C581230MkA c581230MkALJIIIIZZ = LJIIIIZZ(message, systemContent, true);
        if (c581230MkALJIIIIZZ != null && !TextUtils.isEmpty(c581230MkALJIIIIZZ.LIZ)) {
            LJIJI(textView.getContext(), c581230MkALJIIIIZZ, message, systemContent, textView, str, function1);
            CharSequence charSequence = c581230MkALJIIIIZZ.LIZ;
            if (!(charSequence instanceof SpannableString) || c581230MkALJIIIIZZ.LIZJ == null || c581230MkALJIIIIZZ.LIZLLL == null) {
                z = false;
            }
            LJIILIIL(textView, charSequence, message, z);
        }
    }

    public static CharSequence LJIILJJIL(Context context, TextView textView, String str, String str2, int i, Message message) {
        String str3;
        SpannableString spannableString = new SpannableString(str);
        if (str.contains(str2)) {
            C574460MYf c574460MYf = new C574460MYf(context, i, message);
            int iIndexOf = str.indexOf(str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c574460MYf, iIndexOf, str2.length() + iIndexOf, 33);
        }
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        if (C20861016dR.LIZ(context)) {
            str3 = "open";
        } else {
            str3 = "install";
        }
        C1854550yFe.LLIIII(str3);
        return spannableString;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(android.content.Context r20, X.C581230MkA r21, com.bytedance.im.core.model.Message r22, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r23, android.widget.TextView r24, java.lang.String r25, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key, kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIJI(android.content.Context, X.0MkA, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, android.widget.TextView, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    public static void LJIIL(Context context, TextView textView, String str, String str2, GroupNoticeContent groupNoticeContent, int i, String str3, int i2) {
        int i3;
        String key;
        SpannableString spannableString = new SpannableString(str);
        if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
            C1747140vSP c1747140vSP = new C1747140vSP(context, i2, i);
            int iIndexOf = str.indexOf(str2);
            if (i == 100121 || i == 100122 || i == 100127 || i == 100131 || i == 100123) {
                c1747140vSP.d = str3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1747140vSP, iIndexOf, str2.length() + iIndexOf, 33);
        }
        if (str2 == null && groupNoticeContent.getTemplate() != null) {
            for (int i4 = 0; i4 < groupNoticeContent.getTemplate().length; i4++) {
                SystemContent.Key key2 = groupNoticeContent.getTemplate()[i4];
                if (key2 != null && key2.getExtra() != null && TextUtils.equals(key2.getExtra().get("is_full_text_match"), ProfileManager.VERSION) && (key = key2.getKey()) != null && str.contains(key)) {
                    int iIndexOf2 = str.indexOf(key);
                    C1747140vSP c1747140vSP2 = new C1747140vSP(context, i2, i);
                    c1747140vSP2.e = key2.getLink();
                    c1747140vSP2.d = str3;
                    c1747140vSP2.g = key2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1747140vSP2, iIndexOf2, key.length() + iIndexOf2, 33);
                }
            }
        }
        if (groupNoticeContent.isNormalOrder()) {
            i3 = 0;
            LIZLLL(context, spannableString, str, groupNoticeContent.getPassiveText(str3, groupNoticeContent.isDefinedType()), groupNoticeContent.getPassiveUsers(), groupNoticeContent, i, LIZLLL(context, spannableString, str, groupNoticeContent.getActiveText(str3, groupNoticeContent.isDefinedType()), groupNoticeContent.getActiveUsers(), groupNoticeContent, i, 0, str3, i2), str3, i2);
        } else {
            i3 = 0;
            spannableString = spannableString;
            LIZLLL(context, spannableString, str, groupNoticeContent.getActiveText(str3, groupNoticeContent.isDefinedType()), groupNoticeContent.getActiveUsers(), groupNoticeContent, i, LIZLLL(context, spannableString, str, groupNoticeContent.getPassiveText(str3, groupNoticeContent.isDefinedType()), groupNoticeContent.getPassiveUsers(), groupNoticeContent, i, 0, str3, i2), str3, i2);
        }
        if (!TextUtils.isEmpty(spannableString)) {
            textView.setVisibility(i3);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(android.content.Context r11, android.text.SpannableString r12, java.lang.String r13, java.lang.String r14, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> r15, com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent r16, int r17, int r18, java.lang.String r19, int r20) {
        /*
            r3 = r18
            if (r15 == 0) goto L9a
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto L9a
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 != 0) goto L9a
            int r3 = r13.indexOf(r14, r3)
            r0 = -1
            if (r3 == r0) goto L9a
            int r3 = r3 + 1
            r5 = 0
            r4 = 0
        L1b:
            int r0 = r15.size()
            if (r4 >= r0) goto L9a
            java.lang.Object r6 = r15.get(r4)
            com.ss.android.ugc.aweme.im.service.model.IMUser r6 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r6
            boolean r0 = r16.isDefinedType()
            if (r0 == 0) goto L41
            java.lang.String r1 = r6.getUid()
            java.lang.String r0 = X.C0FQE.LIZ()
            r0.toString()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L41
        L3e:
            int r4 = r4 + 1
            goto L1b
        L41:
            r7 = r19
            java.lang.String r0 = X.C1729700v0H.LIZIZ(r6, r7)
            int r10 = r0.length()
            int r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting.LIZ()
            r2 = 16
            r0 = r0 & 16
            r1 = 1
            r8 = r20
            if (r0 != r2) goto L77
            boolean r0 = X.C1748700vUv.LJIILIIL(r6)
            if (r0 == 0) goto L77
            r0 = 12
            com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan r9 = X.C1747050vSG.LIZ(r11, r8, r0, r1, r5)
            if (r9 == 0) goto L77
            int r2 = r3 + r10
            char r1 = r12.charAt(r2)
            r0 = 32
            if (r1 != r0) goto L94
            int r1 = r2 + 1
            r0 = 33
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r12, r9, r2, r1, r0)
        L77:
            X.0vSP r2 = new X.0vSP
            r0 = r17
            r2.<init>(r11, r8, r0)
            java.lang.String r0 = r6.getUid()
            r2.f = r0
            r2.d = r7
            int r1 = r3 + r10
            r0 = 17
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r12, r2, r3, r1, r0)
            int r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent.getSpaceCount()
            int r10 = r10 + r0
            int r3 = r3 + r10
            goto L3e
        L94:
            java.lang.String r0 = "ai分身 名字aitag index计算错误， 不展示"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            goto L77
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LIZLLL(android.content.Context, android.text.SpannableString, java.lang.String, java.lang.String, java.util.List, com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent, int, int, java.lang.String, int):int");
    }
}
