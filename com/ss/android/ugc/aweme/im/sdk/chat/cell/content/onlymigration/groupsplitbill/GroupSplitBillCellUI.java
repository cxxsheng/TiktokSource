package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MRV;
import X.C0MRX;
import X.C0MRZ;
import X.C0MXR;
import X.C0MZ8;
import X.C1736770vBg;
import X.C23435090c;
import X.C548930LYa;
import X.InterfaceC1702290uI4;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.transfer.model.GroupSplitBillInfoResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.SplitBillDetailInfo;
import com.ss.android.ugc.aweme.fund.transfer.model.SplitBillStatusEnum;
import com.ss.android.ugc.aweme.fund.transfer.model.UserRoleEnum;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.GroupSplitBillViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class GroupSplitBillCellUI extends AbsCellUI<GroupSplitBillState> {
    public static final C0MRX Companion = new Object() { // from class: X.0MRX
    };
    public GroupSplitBillContent content;
    public Message currentMessage;
    public DuxTextView hintTv;
    public DuxImageView iconIv;
    public boolean isSelfMessage;
    public C0MRV itemData;
    public Job queryJob;
    public View rootLayout;
    public DuxTextView titleTv;
    public final Lazy messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 538));
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 539));
    public final GroupSplitBillCellUI$updateSubscriber$1 updateSubscriber = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill.GroupSplitBillCellUI$updateSubscriber$1
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            IMExtKt.LJIJJLI(new ALambdaS573S0200000_48(jsEvent, this.a, 29), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
            IMExtKt.LJIJJLI(new ALambdaS875S0100000_44(jsEvent, 402), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
        }
    };
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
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

    public final GroupSplitBillViewModel getViewModel() {
        return (GroupSplitBillViewModel) this.viewModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventCenter.unregisterJsEventSubscriber("AWEMsgLocalUpdate", this.updateSubscriber);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        Job job = this.queryJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(GroupSplitBillCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        GroupSplitBillContent groupSplitBillContent = this.content;
        if ((groupSplitBillContent instanceof GroupSplitBillContent) && groupSplitBillContent != null && !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2}).contains(Integer.valueOf(IMExtKt.LJIIZILJ(0, getCurrentMessage().getExt().get("a:group_split_bill_status")))) && StringExtKt.isNotNullOrEmpty(groupSplitBillContent.getOrderNo())) {
            this.queryJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(getViewModel()), new C548930LYa(CoroutineExceptionHandler.Key), null, new GroupSplitBillCellUI$onAttachedToWindow$1$2(this, groupSplitBillContent, null), 2, null);
        }
        EventCenter.registerJsEventSubscriber("AWEMsgLocalUpdate", this.updateSubscriber);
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

    private final void initViewRefs(View view) {
        this.rootLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_9_res_0x7f0a5335);
        this.iconIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.hintTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kod);
    }

    private final void setHintText(String str) {
        DuxTextView duxTextView = this.hintTv;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
        Map<String, String> localExt = getCurrentMessage().getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("a:hint_text", str);
        C1736770vBg.LJJII(getCurrentMessage());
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
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 62);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c A[PHI: r9
      0x007c: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v0 java.lang.String) binds: [B:27:0x007a, B:22:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateUI(java.lang.String r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            com.bytedance.im.core.model.Message r0 = r8.getCurrentMessage()
            java.util.Map r5 = r0.getLocalExt()
            com.bytedance.im.core.model.Message r0 = r8.getCurrentMessage()
            java.util.Map r7 = r0.getExt()
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent r4 = r8.content
            boolean r1 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent
            r0 = 0
            if (r1 != 0) goto L18
            r4 = r0
        L18:
            com.bytedance.dux.text.DuxTextView r6 = r8.titleTv
            r3 = 1
            r2 = 0
            if (r6 == 0) goto L36
            if (r4 == 0) goto L2c
            java.lang.String r1 = r4.getTitle()
            if (r1 == 0) goto L2c
            int r0 = r1.length()
            if (r0 != 0) goto L33
        L2c:
            r0 = 2131837449(0x7f114209, float:1.9308093E38)
            java.lang.String r1 = X.C23435090c.LIZJ(r0)
        L33:
            r6.setText(r1)
        L36:
            com.bytedance.dux.text.DuxTextView r0 = r8.titleTv
            if (r0 == 0) goto L43
            android.text.TextPaint r0 = r0.getPaint()
            if (r0 == 0) goto L43
            r0.setFakeBoldText(r3)
        L43:
            java.lang.String r0 = "a:group_split_bill_status"
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            int r3 = com.im.infra.utils.IMExtKt.LJIIZILJ(r2, r0)
            java.lang.String r0 = "a:user_status"
            java.lang.Object r0 = r5.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2 = -1
            int r1 = com.im.infra.utils.IMExtKt.LJIIZILJ(r2, r0)
            if (r9 == 0) goto L64
            int r0 = r9.length()
            if (r0 != 0) goto L7c
        L64:
            java.lang.String r0 = "a:unpay_user_count"
            java.lang.Object r0 = r5.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r4 == 0) goto L72
            int r2 = r4.getPayAmount()
        L72:
            int r0 = com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt.toIntSafely(r0)
            java.lang.String r9 = r8.getHintText(r3, r1, r2, r0)
            if (r9 == 0) goto L88
        L7c:
            int r0 = r9.length()
            if (r0 == 0) goto L88
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r8.setHintText(r9)
        L88:
            r8.setIconAndMask(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill.GroupSplitBillCellUI.updateUI(java.lang.String):void");
    }

    public final void updateUIWithResponse(GroupSplitBillInfoResponse groupSplitBillInfoResponse) throws Resources.NotFoundException {
        int unPayCount;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUIWithResponse: ");
        sb.append(groupSplitBillInfoResponse);
        C0MRZ.LIZJ("GroupSplitBillViewHolder", StringBuilderCache.release(sb));
        if (!groupSplitBillInfoResponse.isSuccess()) {
            return;
        }
        SplitBillDetailInfo splitBillDetail = groupSplitBillInfoResponse.getSplitBillDetail();
        boolean z = false;
        if (splitBillDetail != null) {
            unPayCount = (int) splitBillDetail.getUnPayCount();
        } else {
            unPayCount = 0;
        }
        if (groupSplitBillInfoResponse.getUserRole() == UserRoleEnum.PAYER.getValue() && groupSplitBillInfoResponse.getUserRoleStatus() == SplitBillStatusEnum.SUCCESS.getValue()) {
            i = 1;
        } else {
            i = 0;
        }
        String hintText = getHintText(groupSplitBillInfoResponse.getSplitBillStatus(), groupSplitBillInfoResponse.getUserRoleStatus(), (int) groupSplitBillInfoResponse.getUserRoleAmount(), unPayCount);
        if (hintText == null || hintText.length() == 0) {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNull(hintText);
            Map<String, String> localExt = getCurrentMessage().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("a:hint_text", hintText);
        }
        Map<String, String> localExt2 = getCurrentMessage().getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
        localExt2.put("a:user_status", String.valueOf(i));
        Map<String, String> localExt3 = getCurrentMessage().getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt3, "getLocalExt(...)");
        localExt3.put("a:unpay_user_count", String.valueOf(unPayCount));
        C1736770vBg.LJJII(getCurrentMessage());
        updateUI(hintText);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1963, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void setIconAndMask(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        GroupSplitBillContent groupSplitBillContent = this.content;
        if (!(groupSplitBillContent instanceof GroupSplitBillContent)) {
            groupSplitBillContent = null;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int i3 = R.drawable.im_ic_transfer_received;
        float f = 0.6f;
        if (i != 1) {
            if (i != 2) {
                if (groupSplitBillContent != null && groupSplitBillContent.isPayer() && i2 == 1) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    f = 1.0f;
                    i3 = R.drawable.__res_0x7f08310f;
                }
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (groupSplitBillContent == null || !groupSplitBillContent.isPayer() || i2 != 1) {
                    i3 = R.drawable.im_ic_transfer_over_due_new;
                }
            }
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        View view = this.rootLayout;
        if (view != null) {
            view.setAlpha(f);
        }
        DuxImageView duxImageView = this.iconIv;
        if (duxImageView != null && (layoutParams = duxImageView.getLayoutParams()) != null) {
            layoutParams.width = iRoundToInt;
            layoutParams.height = iRoundToInt;
        }
        DuxImageView duxImageView2 = this.iconIv;
        if (duxImageView2 != null) {
            duxImageView2.setImageResource(i3);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((GroupSplitBillState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupSplitBillState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        C0MXR<?> c0mxr;
        C0MRV c0mrv;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MRV) {
            c0mrv = (C0MRV) c0mxr;
        } else {
            c0mrv = null;
        }
        this.itemData = c0mrv;
        Message msg$aweme_fund_impl_release = state.getMsg$aweme_fund_impl_release();
        Intrinsics.checkNotNull(msg$aweme_fund_impl_release);
        setCurrentMessage(msg$aweme_fund_impl_release);
        this.content = state.getContent$aweme_fund_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        if (this.content != null) {
            updateUI$default(this, null, 1, null);
        }
    }

    public static /* synthetic */ void updateUI$default(GroupSplitBillCellUI groupSplitBillCellUI, String str, int i, Object obj) throws Resources.NotFoundException {
        if ((i & 1) != 0) {
            str = null;
        }
        groupSplitBillCellUI.updateUI(str);
    }

    private final String getHintText(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        String strLIZLLL;
        String strLIZLLL2;
        String strLIZLLL3;
        String strLIZLLL4;
        GroupSplitBillContent groupSplitBillContent = this.content;
        if (!(groupSplitBillContent instanceof GroupSplitBillContent)) {
            groupSplitBillContent = null;
        }
        String str = "";
        if (groupSplitBillContent == null) {
            return "";
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (numValueOf.intValue() > 0) {
            numValueOf.intValue();
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            Long lValueOf = Long.valueOf(i3);
            redPacketUtils.getClass();
            String strLIZJ = RedPacketUtils.LIZJ(lValueOf);
            if (strLIZJ != null) {
                str = strLIZJ;
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (groupSplitBillContent.isSender()) {
                    if (1 <= i4 && i4 < groupSplitBillContent.getTotalPayCount()) {
                        return C23435090c.LIZLLL(R.string.__res_0x7f11420a, Integer.valueOf(i4));
                    }
                    return C23435090c.LIZJ(R.string.__res_0x7f114204);
                }
                if (groupSplitBillContent.isPayer()) {
                    if (i2 == 1) {
                        if (StringExtKt.isNotNullOrEmpty(str) && (strLIZLLL4 = C23435090c.LIZLLL(R.string.__res_0x7f114203, str)) != null) {
                            return strLIZLLL4;
                        }
                        return C23435090c.LIZJ(R.string.__res_0x7f114202);
                    }
                    if (StringExtKt.isNotNullOrEmpty(str) && (strLIZLLL3 = C23435090c.LIZLLL(R.string.__res_0x7f114206, str)) != null) {
                        return strLIZLLL3;
                    }
                    return C23435090c.LIZJ(R.string.__res_0x7f114205);
                }
                return C23435090c.LIZJ(R.string.__res_0x7f114208);
            }
            if (groupSplitBillContent.isSender()) {
                return C23435090c.LIZJ(R.string.__res_0x7f114207);
            }
            if (groupSplitBillContent.isPayer()) {
                if (i2 == 1) {
                    if (StringExtKt.isNotNullOrEmpty(str) && (strLIZLLL2 = C23435090c.LIZLLL(R.string.__res_0x7f114203, str)) != null) {
                        return strLIZLLL2;
                    }
                    return C23435090c.LIZJ(R.string.__res_0x7f114202);
                }
                return C23435090c.LIZJ(R.string.__res_0x7f114207);
            }
            return C23435090c.LIZJ(R.string.__res_0x7f114208);
        }
        if (groupSplitBillContent.isSender()) {
            return C23435090c.LIZJ(R.string.__res_0x7f114201);
        }
        if (groupSplitBillContent.isPayer()) {
            if (StringExtKt.isNotNullOrEmpty(str) && (strLIZLLL = C23435090c.LIZLLL(R.string.__res_0x7f114203, str)) != null) {
                return strLIZLLL;
            }
            return C23435090c.LIZJ(R.string.__res_0x7f114202);
        }
        return C23435090c.LIZJ(R.string.__res_0x7f114208);
    }
}
