package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemerge;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C1729600v07;
import X.C1743720vMt;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C571770MNw;
import X.C573610MUy;
import X.C574760MZj;
import X.InterfaceC1702450uIK;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.text.DynamicLayout;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeCoverItem;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class ShareMergeCellUI extends AbsCellUI<ShareMergeState> implements InterfaceC1702450uIK {
    public ShareMergeContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C573610MUy itemData;
    public final Lazy maxWidth$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 373));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final int getMaxWidth() {
        return ((Number) this.maxWidth$delegate.getValue()).intValue();
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.ohi, false, false, 6);
    }

    private final C573610MUy getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share.ShareMergeData");
        return (C573610MUy) c0mxr;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareMergeCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ShareMergeDataManager.LIZLLL;
        if (C574760MZj.LIZ(getCurrentMessage())) {
            NoticeSessionUtilsKt.LIZJ("preload share merge", new ALambdaS844S0100000_13(this, 374), true);
        }
        mob("show");
    }

    private final String getSubTitle() {
        List<ShareMergeCoverItem> coverItem;
        String strLJIILJJIL = C1729600v07.LJIILJJIL(getCurrentMessage());
        if (strLJIILJJIL.length() == 0) {
            ShareMergeContent shareMergeContent = this.content;
            if ((shareMergeContent instanceof ShareMergeContent) && shareMergeContent != null && (coverItem = shareMergeContent.getCoverItem()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(coverItem, 10));
                for (ShareMergeCoverItem shareMergeCoverItem : coverItem) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(shareMergeCoverItem.getNickName());
                    sb.append(": ");
                    sb.append(shareMergeCoverItem.getText());
                    arrayList.add(StringBuilderCache.release(sb));
                }
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
                if (strJoinToString$default != null) {
                    return strJoinToString$default;
                }
            }
            return "";
        }
        return strLJIILJJIL;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    public final void mob(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", str);
        C1866710yZG.LJFF("message_share_card", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 40);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ohi);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IMViewExtKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1743720vMt.LIZ(0, context, false));
    }

    private final void modifyMsgCountTxtViews(ShareMergeContent shareMergeContent) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._02__res_0x7f0ab013);
        String string = getItemView().getContext().getString(R.string.__res_0x7f114a3e, Integer.valueOf(shareMergeContent.getMsgids().size()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._02__res_0x7f0ab013).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.a7l).setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19bd, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final String handlerSubTitle(TextView textView, String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'\n'}, false, 0, 6, (Object) null);
        StringBuilder sb = new StringBuilder();
        int maxWidth = (getMaxWidth() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ohi).getPaddingStart()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ohi).getPaddingEnd();
        int size = listSplit$default.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append((String) listSplit$default.get(i));
            if (new DynamicLayout(EmojiViewHelper.LJIIIZ(textView.getContext(), sb, textView.getLineHeight(), "ShareMergeViewHolder.handlerSubTitle", "chat_room_msg"), textView.getPaint(), maxWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() >= 3) {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareMergeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareMergeState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C573610MUy c573610MUy;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C573610MUy) {
            c573610MUy = (C573610MUy) c0mxr;
        } else {
            c573610MUy = null;
        }
        this.itemData = c573610MUy;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ShareMergeContent shareMergeContent = this.content;
        if ((shareMergeContent instanceof ShareMergeContent) && shareMergeContent != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.x4i)).setText(shareMergeContent.getTitle());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.x4h);
            String subTitle = getSubTitle();
            try {
                subTitle = handlerSubTitle(textView, subTitle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sha5.ShareMergeCellUI", "obista1", "java/lang/Exception", ProfileManager.VERSION);
            }
            textView.setText(subTitle);
            EmojiViewHelper.LJII(textView, "ShareMergeViewHolder.bindCommon", "chat_room_msg");
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.x4h)).setLineSpacing(UIUtils.dip2Px(getItemView().getContext(), 2.0f), 1.0f);
            modifyMsgCountTxtViews(shareMergeContent);
        }
    }
}
