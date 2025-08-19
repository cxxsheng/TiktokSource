package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.C1729700v0H;
import X.C576840Md5;
import X.C580020MiD;
import X.C581270MkE;
import X.InterfaceC576170Mc0;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgNameOptHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS95S1200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SireUtils$Text {
    public static final SireUtils$Text LIZ = new SireUtils$Text();

    public final String LIZIZ(Message msg, RefMsgHint refMsgHint, InterfaceC576170Mc0 sireContext, Function1<? super String, Unit> refreshCallback) {
        boolean z;
        String conversationId;
        boolean z2;
        String conversationId2;
        C580020MiD c580020MiD;
        C580020MiD c580020MiD2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        Intrinsics.checkNotNullParameter(refreshCallback, "refreshCallback");
        C581270MkE c581270MkEStyleConfigOverlay = sireContext.styleConfigOverlay();
        if (c581270MkEStyleConfigOverlay != null && (c580020MiD2 = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD2.LIZLLL.invoke(refMsgHint.getRefMsgUid()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String refMsgUid = refMsgHint.getRefMsgUid();
        if (refMsgUid != null && refMsgUid.length() != 0 && !msg.isConsultChat().booleanValue()) {
            if (MessageExtKt.LJI(msg)) {
                msg.getConversationId();
                return IMUserExtKt.LIZ(C1729700v0H.LJ(refMsgHint), z);
            }
            String refMsgUid2 = refMsgHint.getRefMsgUid();
            String refMsgSecUid = refMsgHint.getRefMsgSecUid();
            boolean zLJI = MessageExtKt.LJI(msg);
            ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12((Function1) refreshCallback, (Function1<? super String, Unit>) msg, (Message) 34);
            Message currentMsg = sireContext.getCurrentMsg();
            if (currentMsg != null) {
                conversationId = currentMsg.getConversationId();
            } else {
                conversationId = null;
            }
            C581270MkE c581270MkEStyleConfigOverlay2 = sireContext.styleConfigOverlay();
            if (c581270MkEStyleConfigOverlay2 != null && (c580020MiD = c581270MkEStyleConfigOverlay2.LIZJ) != null && c580020MiD.LIZLLL.invoke(refMsgUid2).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String strLIZJ = IMUserExtKt.LIZJ(conversationId, refMsgUid2, refMsgSecUid, z2, zLJI, new ALambdaS95S1200000_13(refMsgUid2, (String) sireContext, (InterfaceC576170Mc0) aLambdaS537S0200000_12, (Function0<Unit>) 1));
            if (strLIZJ == null) {
                Lazy lazy = RefMsgNameOptHelper.LIZ;
                SessionInfo sessionInfo = sireContext.getSessionInfo();
                if (sessionInfo == null || (conversationId2 = sessionInfo.getConversationId()) == null) {
                    conversationId2 = msg.getConversationId();
                }
                return RefMsgNameOptHelper.LIZ(refMsgHint, this, msg, conversationId2, z, new ALambdaS588S0200000_12((Function1) refreshCallback, (Function1<? super String, Unit>) msg, (Message) 7));
            }
            return strLIZJ;
        }
        String nickname = refMsgHint.getNickname();
        if (nickname != null) {
            return IMUserExtKt.LIZ(nickname, z);
        }
        return "";
    }

    public final CharSequence LIZ(InterfaceC576170Mc0 interfaceC576170Mc0, RefMsgHint refMsgHint, Context context, boolean z, boolean z2, Function1<? super String, Unit> refreshCallback) {
        Message currentMsg;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refreshCallback, "refreshCallback");
        String strRelease = "";
        if (interfaceC576170Mc0 == null || (currentMsg = interfaceC576170Mc0.getCurrentMsg()) == null || refMsgHint == null) {
            return "";
        }
        String strLIZIZ = LIZIZ(currentMsg, refMsgHint, interfaceC576170Mc0, refreshCallback);
        String content = refMsgHint.getContent();
        if (content != null) {
            strRelease = content;
        }
        if (strLIZIZ.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append((char) 65306);
            sb.append(strRelease);
            strRelease = StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(refMsgHint.isEdit(), Boolean.TRUE)) {
            if (z) {
                C576840Md5 c576840Md5 = MessageEditManager.l;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
                c576840Md5.getClass();
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                String string = context.getString(R.string.__res_0x7f1144cf);
                if (z2) {
                    i = R.style.__res_0x7f1208d0;
                } else {
                    i = R.style.__res_0x7f1208cf;
                }
                return new SpannableString(spannableStringBuilder2.append(string, new TextAppearanceSpan(context, i), 33));
            }
            C576840Md5 c576840Md52 = MessageEditManager.l;
            boolean zIsSelf = currentMsg.isSelf();
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strRelease);
            c576840Md52.getClass();
            return C576840Md5.LIZ(context, spannableStringBuilder3, zIsSelf);
        }
        return strRelease;
    }
}
