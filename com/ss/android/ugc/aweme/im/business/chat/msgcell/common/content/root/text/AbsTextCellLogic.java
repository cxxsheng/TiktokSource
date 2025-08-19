package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C0MXR;
import X.C0MYS;
import X.C1704980uMP;
import X.C1717240ugB;
import X.C1717520ugd;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C20848916bU;
import X.C20861016dR;
import X.C572130MPg;
import X.C574450MYe;
import X.C574460MYf;
import X.C574470MYg;
import X.C576790Md0;
import X.C576840Md5;
import X.InterfaceC1710670uVa;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyCodeSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public abstract class AbsTextCellLogic<H extends InterfaceC1710670uVa<TextOnlyState>> extends AbsCellLogic<TextOnlyState, H> {
    public int currentScreenWidth;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final C0MXR<? extends BaseContent> splitData;
    public final Lazy textOnceViewManager$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.splitData;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final C572130MPg getTextOnceViewManager() {
        return (C572130MPg) this.textOnceViewManager$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TextContent parseContent() {
        TextContent textContent;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof TextContent) {
            textContent = (TextContent) t2;
            if (textContent != null) {
                return textContent;
            }
        } else {
            textContent = null;
        }
        if (getSplitData().LIZIZ instanceof RefContent) {
            T t3 = getSplitData().LIZIZ;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent");
            return ((RefContent) t3).transform2TextContent();
        }
        return textContent;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0074 A[PHI: r13
      0x0074: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String) binds: [B:7:0x0031, B:5:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() {
        /*
            r17 = this;
            r3 = r17
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r4 = r3.parseContent()
            com.bytedance.im.core.model.Message r2 = r3.getCurrentMessage()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r3.getSessionInfo()
            boolean r0 = r3.isSelfMessage()
            boolean r10 = X.C0MW7.LIZ(r2, r0, r1)
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            int r9 = r0.getChatRoomTextLineHeight()
            int r7 = r3.getTextColor(r10)
            if (r4 == 0) goto L2f
            java.lang.String r13 = r4.getText()
            if (r13 != 0) goto L74
        L2f:
            java.lang.String r13 = ""
            if (r4 != 0) goto L74
            r15 = 0
        L34:
            r11 = r3
            r12 = r7
            r14 = r10
            r16 = r9
            java.lang.CharSequence r5 = r11.getTextSpan(r12, r13, r14, r15, r16)
            com.bytedance.im.core.model.Message r2 = r3.getCurrentMessage()
            r0 = 0
            X.0MYS r1 = com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper.LIZ(r0)
            java.lang.String r0 = "otherConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = X.C1709040uSx.LJIILL(r2)
            if (r0 == 0) goto L6c
            int r8 = r1.LIZIZ
        L53:
            boolean r6 = com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView.LIZIZ(r13)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AbsTextCellLogic$asyncUpdateState$1 r2 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AbsTextCellLogic$asyncUpdateState$1
            r2.<init>(r3)
            r3.setState(r2)
            com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeUtils r1 = com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeUtils.LIZ
            com.bytedance.im.core.model.Message r0 = r3.getCurrentMessage()
            r1.getClass()
            com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeUtils.LJ(r0)
            return
        L6c:
            if (r10 == 0) goto L71
            int r8 = r1.LJJIIJ
            goto L53
        L71:
            int r8 = r1.LIZ
            goto L53
        L74:
            java.util.ArrayList r15 = r4.getRichTextInfos()
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AbsTextCellLogic.asyncUpdateState():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScreenWidthChange(C574470MYg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.currentScreenWidth = event.LIZ;
        asyncUpdateState();
    }

    public final void updateTextMaxWidth(boolean z) {
        setState(new ALambdaS23S0010000_13(z, 19));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbsTextCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.splitData = param.LIZIZ;
        this.textOnceViewManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13((AbsTextCellLogic) this, 410));
    }

    private final int getTextColor(boolean z) {
        int i;
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(isSelfBubbleMessage());
        Context context = getContext();
        if (getCurrentMessage().isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else if (!isSelfBubbleMessage() && z) {
            i = c0mysLIZ.LJJIII;
        } else {
            i = c0mysLIZ.LIZLLL;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean needResetBgToParent(com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r4) {
        /*
            r3 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMTextOnlyCellExpandBg.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMTextOnlyCellExpandBg.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            if (r0 != 0) goto L12
            return r2
        L12:
            r1 = 0
            if (r4 == 0) goto L21
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextAppendInfo r0 = r4.getAppendInfo()
            if (r0 != 0) goto L27
            if (r4 == 0) goto L21
            java.lang.String r1 = r4.getCardHint()
        L21:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto L28
        L27:
            r2 = 1
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AbsTextCellLogic.needResetBgToParent(com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CharSequence getTextSpan(int i, String str, boolean z, ArrayList<RichTextInfo> arrayList, int i2) {
        boolean z2;
        SpannableString spannableStringLIZIZ;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String str2;
        String conversationId;
        String str3;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = i;
        boolean zLJIIIZ = C1736770vBg.LJIIIZ(getCurrentMessage(), (BaseContent) getSplitData().LIZIZ);
        long length = str.length();
        if (!isSelfBubbleMessage() && !z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2);
        }
        CharSequence charSequence = "";
        if (C1754270vdu.LIZ().getProxy().getIMSetting().LIZ == 1 && length <= Constants.LIZJ) {
            z2 = true;
            SpannableString spannableString = C20848916bU.LJIIIZ(getContext(), str, String.valueOf(getCurrentMessage().getSender()), zLJIIIZ, getCurrentMessage().getMsgId(), getCurrentMessage(), z, C576790Md0.LIZJ(getCurrentMessage()));
            if (arrayList != null) {
                Iterator<RichTextInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    RichTextInfo next = it.next();
                    boolean zLIZIZ = MsgExtKt.LIZIZ(getCurrentMessage());
                    if (zLIZIZ) {
                        conversationId = MsgExtKt.getMergeShareCardConId(getCurrentMessage());
                        if (conversationId == null) {
                            conversationId = "";
                        }
                    } else {
                        conversationId = getCurrentMessage().getConversationId();
                    }
                    HashMap<String, String> info = next.getInfo();
                    if (info != null) {
                        info.put("con_id", conversationId);
                    }
                    HashMap<String, String> info2 = next.getInfo();
                    if (info2 != null) {
                        if (zLIZIZ) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        info2.put("im_share_merge_scene", str3);
                    }
                }
            }
            Context context = getContext();
            Intrinsics.checkNotNull(spannableString, "null cannot be cast to non-null type android.text.SpannableString");
            Intrinsics.checkNotNullParameter(spannableString, "spannableString");
            C1717520ugd.LIZJ(context, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, spannableString, arrayList);
            spannableStringLIZIZ = spannableString;
        } else {
            z2 = true;
            spannableStringLIZIZ = C1717520ugd.LIZIZ(getContext(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, str, arrayList);
        }
        CharSequence charSequenceLJIIIZ = spannableStringLIZIZ;
        if (length <= Constants.LIZLLL) {
            charSequenceLJIIIZ = spannableStringLIZIZ;
            if (i2 > 0) {
                charSequenceLJIIIZ = EmojiViewHelper.LJIIIZ(getContext(), spannableStringLIZIZ, i2, "TextOnlyCell.getTextSpan", "chat_room_msg");
            }
        }
        TextContent content = parseContent();
        boolean zIsSelf = false;
        CharSequence charSequence2 = charSequenceLJIIIZ;
        if (content != null) {
            charSequence2 = charSequenceLJIIIZ;
            if (content.isDefault() == z2) {
                if (isSelfBubbleMessage()) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06000d);
                }
                C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(isSelfBubbleMessage());
                if (C1736770vBg.LJIIJJI(getCurrentMessage())) {
                    if (C20861016dR.LIZIZ()) {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601da);
                        if (c0mysLIZ != null) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), c0mysLIZ.LJIILL);
                        }
                        String string = getContext().getString(R.string.__res_0x7f114d45);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        Context context2 = getContext();
                        Message currentMessage = getCurrentMessage();
                        SpannableString spannableString2 = new SpannableString(str);
                        if (str.contains(string)) {
                            C574460MYf c574460MYf = new C574460MYf(context2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23, currentMessage);
                            int iIndexOf = str.indexOf(string);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, c574460MYf, iIndexOf, string.length() + iIndexOf, 33);
                        }
                        if (C20861016dR.LIZ(context2)) {
                            str2 = "open";
                        } else {
                            str2 = "install";
                        }
                        C1854550yFe.LLIIII(str2);
                        charSequence2 = spannableString2;
                    } else {
                        charSequence2 = str;
                    }
                } else {
                    if (c0mysLIZ != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), c0mysLIZ.LJIILL);
                    }
                    CharSequence charSequence3 = charSequence;
                    if (!TextUtils.isEmpty(str)) {
                        SpannableString spannableString3 = new SpannableString(str);
                        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e75);
                        charSequence3 = spannableString3;
                        if (str.contains(string2)) {
                            C574450MYe c574450MYe = new C574450MYe(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                            int iIndexOf2 = str.indexOf(string2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, c574450MYe, iIndexOf2, string2.length() + iIndexOf2, 33);
                            charSequence3 = spannableString3;
                        }
                    }
                    charSequence2 = charSequence3;
                }
            }
        }
        if (ImAbMessageModifyCodeSettings.LIZ()) {
            String str4 = C1717240ugB.LIZ;
            if (!C1717240ugB.LIZIZ(getCurrentMessage())) {
                zIsSelf = getCurrentMessage().isSelf();
            }
            C576840Md5 c576840Md5 = MessageEditManager.l;
            Context context3 = getContext();
            Message currentMessage2 = getCurrentMessage();
            c576840Md5.getClass();
            return C576840Md5.LIZIZ(context3, currentMessage2, charSequence2, zIsSelf);
        }
        return charSequence2;
    }
}
