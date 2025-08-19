package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.enterprisePlatform;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1722340uoP;
import X.C571050MLc;
import X.C571090MLg;
import X.C574680MZb;
import X.InterfaceC574540MYn;
import X.InterfaceC581950MlK;
import Y.ACallableS7S1100000_13;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EPlatformCardContent;
import com.ss.android.ugc.aweme.im.sdk.widget.EPlatformSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EPlatFormCellUI extends AbsCellUI<EPlatFormState> {
    public EPlatformCardContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C571050MLc itemData;
    public TextView msgTv;
    public C1722340uoP textBg;
    public boolean asReceiveMessage = true;
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 416));
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final boolean getAsReceiveMessage() {
        return this.asReceiveMessage;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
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

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(EPlatFormCellLogic.class);
        }
        return null;
    }

    public final C571050MLc getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.enterprisePlatform.EPlatFormData");
        return (C571050MLc) c0mxr;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        AFLambdaS425S0000000_12 aFLambdaS425S0000000_12 = AFLambdaS425S0000000_12.get$arr$(15);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aFLambdaS425S0000000_12));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    public final void setAsReceiveMessage(boolean z) {
        this.asReceiveMessage = z;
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        this.msgTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.rm0);
        this.textBg = new C1722340uoP(getRecyclerView(), getItemView(), getMHolderContext().getContentView());
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        if (this.textBg != null && this.isSelfMessage) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                C1722340uoP c1722340uoP = this.textBg;
                Intrinsics.checkNotNull(c1722340uoP);
                contentView.setBackground(c1722340uoP);
            }
        } else {
            View contentView2 = getMHolderContext().getContentView();
            if (contentView2 != null) {
                contentView2.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
        TextView textView = this.msgTv;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LIZLLL));
        }
    }

    private final int getColorWithAlpha(float f, int i) {
        return (Math.min(255, Math.max(0, (int) (f * 255))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1950, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((EPlatFormState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(EPlatFormState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C571050MLc c571050MLc;
        EPlatformSpanInterceptNoTextView ePlatformSpanInterceptNoTextView;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        Map<String, EPlatformCardContent.LinkItem> map = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C571050MLc) {
            c571050MLc = (C571050MLc) c0mxr;
        } else {
            c571050MLc = null;
        }
        this.itemData = c571050MLc;
        Message msg$im_single_impl_release = state.getMsg$im_single_impl_release();
        Intrinsics.checkNotNull(msg$im_single_impl_release);
        setCurrentMessage(msg$im_single_impl_release);
        this.content = state.getContent$im_single_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        updateContentBg(getCurrentMessage());
        if (this.isSelfMessage) {
            this.asReceiveMessage = true;
        }
        if (getItem().LIZIZ == 0) {
            return;
        }
        InterfaceC574540MYn interfaceC574540MYn = new InterfaceC574540MYn() { // from class: X.0MLY
            @Override // X.InterfaceC574540MYn
            public final boolean LIZ(String str2) {
                Message message = this.LIZ.getItem().LIZ;
                Set<Integer> set = C571090MLg.LIZ;
                if (message != null) {
                    ImTask.callInBackground("IMEnterpriseMobHelper_mobClickCompanyMessage", new ACallableS7S1100000_13(message, str2, 2));
                    return false;
                }
                return false;
            }
        };
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        EPlatformCardContent ePlatformCardContent = (EPlatformCardContent) getItem().LIZIZ;
        try {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LIZLLL);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), c0mysLIZ.LJIJI);
            TextView textView = this.msgTv;
            if (textView != null) {
                SessionInfo mSessionInfo = getMSessionInfo();
                if (ePlatformCardContent == null || (str = ePlatformCardContent.content) == null) {
                    str = "";
                }
                if (ePlatformCardContent != null) {
                    map = ePlatformCardContent.actions;
                }
                C574680MZb.LIZ(mSessionInfo, textView, str, map, this.uid, getItem().LIZ.getMsgId(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, interfaceC574540MYn, getItem().LIZ);
            }
            TextView textView2 = this.msgTv;
            if ((textView2 instanceof EPlatformSpanInterceptNoTextView) && (ePlatformSpanInterceptNoTextView = (EPlatformSpanInterceptNoTextView) textView2) != null) {
                ePlatformSpanInterceptNoTextView.c = getColorWithAlpha(0.75f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ent33.EPlatFormCellUI", "obista1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TextView textView3 = this.msgTv;
        Intrinsics.checkNotNull(textView3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.widget.EPlatformSpanInterceptNoTextView");
        ((EPlatformSpanInterceptNoTextView) textView3).setContentArea(getMHolderContext().getContentView());
        C571090MLg.LJII(getItem().LIZ);
        setOnClickListener();
    }
}
