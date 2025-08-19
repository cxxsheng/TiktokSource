package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.transfergroup;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MZ8;
import X.C1749980vWz;
import X.C1865790yXm;
import X.C504670Jjy;
import X.C522410KUa;
import X.C572700MRl;
import X.C572750MRq;
import X.InterfaceC1702290uI4;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class TransferGroupCellUI extends AbsCellUI<TransferGroupState> {
    public static final C572750MRq Companion = new Object() { // from class: X.0MRq
    };
    public LinearLayout amountLayout;
    public LinearLayout amountLayout1;
    public DmtTextView amountTv;
    public DmtTextView amountTv1;
    public View bgCover;
    public TransferGroupContent content;
    public Message currentMessage;
    public DmtTextView hintTv;
    public DuxImageView iconIv;
    public FrameLayout iconLayout;
    public boolean isSelfMessage;
    public C572700MRl itemData;
    public ViewGroup rootLayout;
    public DmtTextView titleDescTv;
    public DuxTextView transferLabel;
    public DmtTextView transferTag;
    public DmtTextView transferTag1;
    public View unableStateBg;
    public final Lazy messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 555));
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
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

    public final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(TransferGroupCellLogic.class);
        }
        return null;
    }

    private final Typeface getTypeface() {
        try {
            return ResourcesCompat.getFont(AppContextManager.INSTANCE.getApplicationContext(), R.font.__res_0x7f090013);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.transfergroup.TransferGroupCellUI", "gtyp", "java/lang/Exception", ProfileManager.VERSION);
            return Typeface.DEFAULT;
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final String getTransferName(String str) {
        return C1749980vWz.LIZ(C522410KUa.LJ(str), getCurrentMessage().getConversationId(), null);
    }

    @Subscribe
    public final void onTransferMsgUpdate(C504670Jjy event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, getCurrentMessage().getUuid())) {
            TransferGroupContent transferGroupContent = this.content;
            if ((transferGroupContent instanceof TransferGroupContent) && transferGroupContent != null) {
                updateTransfer(getCurrentMessage(), transferGroupContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        if (getMHolderContext().getContentView() != null) {
            View contentView = getMHolderContext().getContentView();
            Intrinsics.checkNotNull(contentView);
            initViewRefs(contentView);
        } else {
            initViewRefs(getItemView());
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 66);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    private final void initViewRefs(View view) {
        this.rootLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l___res_0x7f0a5336);
        this.bgCover = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fam);
        this.iconLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k0p);
        this.iconIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.amountTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alk);
        this.amountTv1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alm);
        this.amountLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6);
        this.amountLayout1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alj);
        this.hintTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kod);
        this.titleDescTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0of_res_0x7f0aadab);
        this.unableStateBg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3r3_res_0x7f0ac135);
        this.transferLabel = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gci);
        this.transferTag = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qr_res_0x7f0aae07);
        this.transferTag1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qs_res_0x7f0aae08);
    }

    private final void modifyColorAlpha(Integer num) {
        if (num != null && num.intValue() == 0) {
            for (TextView textView : CollectionsKt__CollectionsKt.listOf((Object[]) new AppCompatTextView[]{this.titleDescTv, this.amountTv, this.transferTag, this.amountTv1, this.transferTag1, this.transferLabel, this.hintTv})) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
                }
            }
            DuxImageView duxImageView = this.iconIv;
            if (duxImageView != null) {
                duxImageView.setColorFilter(Color.argb(255, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        if (C1865790yXm.LJIILJJIL()) {
            DuxImageView duxImageView2 = this.iconIv;
            if (duxImageView2 != null) {
                duxImageView2.setColorFilter(Color.argb(255, 162, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 132), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.iconIv;
        if (duxImageView3 == null) {
            return;
        }
        duxImageView3.setColorFilter(Color.argb(153, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1964, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void updateTransfer(Message message, TransferGroupContent transferGroupContent) throws Resources.NotFoundException {
        String hint;
        Map<String, String> localExt = message.getLocalExt();
        Map<String, String> ext = message.getExt();
        int transferType = transferGroupContent.getTransferType();
        String str = ext.get("a:trans_status");
        String str2 = localExt.get("a:trans_status");
        if (str == null || TextUtils.equals(str, "0")) {
            str = str2;
        }
        adjustTitleAndAmountUI(message, transferGroupContent);
        if (transferType == 1) {
            DuxImageView duxImageView = this.iconIv;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView = this.hintTv;
            if (dmtTextView != null) {
                dmtTextView.setText(getItemView().getContext().getString(R.string.__res_0x7f114c30));
            }
            modifyColorAlpha(null);
            View view = this.bgCover;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view2 = this.unableStateBg;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (TextUtils.equals(str, ProfileManager.VERSION)) {
            DuxImageView duxImageView2 = this.iconIv;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView2 = this.hintTv;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(getItemView().getContext().getString(R.string.__res_0x7f114c2d));
            }
            modifyColorAlpha(null);
            View view3 = this.bgCover;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view4 = this.unableStateBg;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
            return;
        }
        if (transferType == 2) {
            DuxImageView duxImageView3 = this.iconIv;
            if (duxImageView3 != null) {
                duxImageView3.setImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView3 = this.hintTv;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(getItemView().getContext().getString(R.string.__res_0x7f114c31));
            }
            modifyColorAlpha(null);
            View view5 = this.bgCover;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view6 = this.unableStateBg;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(0);
            return;
        }
        if (TextUtils.equals(str, "2")) {
            DuxImageView duxImageView4 = this.iconIv;
            if (duxImageView4 != null) {
                duxImageView4.setImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView4 = this.hintTv;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(getItemView().getContext().getString(R.string.__res_0x7f114c2e));
            }
            modifyColorAlpha(null);
            View view7 = this.bgCover;
            if (view7 != null) {
                view7.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view8 = this.unableStateBg;
            if (view8 == null) {
                return;
            }
            view8.setVisibility(0);
            return;
        }
        if (!TextUtils.equals(str, "3") && !TextUtils.equals(str2, "3")) {
            if (transferType != 0) {
                return;
            }
            DuxImageView duxImageView5 = this.iconIv;
            if (duxImageView5 != null) {
                duxImageView5.setImageResource(R.drawable.im_ic_transfer_wait_receive);
            }
            DmtTextView dmtTextView5 = this.hintTv;
            if (dmtTextView5 != null) {
                if (transferGroupContent.isThirdParty()) {
                    hint = CommonExtKt.LJIIJJI(R.string.__res_0x7f114c33);
                } else {
                    hint = transferGroupContent.getHint();
                }
                dmtTextView5.setText(hint);
            }
            modifyColorAlpha(0);
            View view9 = this.bgCover;
            if (view9 != null) {
                view9.setBackgroundResource(R.drawable.im_bg_transfer_msg);
            }
            View view10 = this.unableStateBg;
            if (view10 == null) {
                return;
            }
            view10.setVisibility(8);
            return;
        }
        DuxImageView duxImageView6 = this.iconIv;
        if (duxImageView6 != null) {
            duxImageView6.setImageResource(R.drawable.im_ic_transfer_over_due_new);
        }
        DmtTextView dmtTextView6 = this.hintTv;
        if (dmtTextView6 != null) {
            dmtTextView6.setText(getItemView().getContext().getString(R.string.__res_0x7f114c2f));
        }
        modifyColorAlpha(null);
        View view11 = this.bgCover;
        if (view11 != null) {
            view11.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
        }
        View view12 = this.unableStateBg;
        if (view12 == null) {
            return;
        }
        view12.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void adjustTitleAndAmountUI(final com.bytedance.im.core.model.Message r14, final com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.transfergroup.TransferGroupCellUI.adjustTitleAndAmountUI(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((TransferGroupState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TransferGroupState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C572700MRl c572700MRl = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C572700MRl) {
            c572700MRl = (C572700MRl) obj;
        }
        this.itemData = c572700MRl;
        Message msg$aweme_fund_impl_release = state.getMsg$aweme_fund_impl_release();
        Intrinsics.checkNotNull(msg$aweme_fund_impl_release);
        setCurrentMessage(msg$aweme_fund_impl_release);
        this.content = state.getContent$aweme_fund_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        TransferGroupContent transferGroupContent = this.content;
        if (transferGroupContent != null) {
            updateTransfer(getCurrentMessage(), transferGroupContent);
        }
    }
}
