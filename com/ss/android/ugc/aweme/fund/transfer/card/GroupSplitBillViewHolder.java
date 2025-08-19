package com.ss.android.ugc.aweme.fund.transfer.card;

import X.C0LYZ;
import X.C0MRV;
import X.C23435090c;
import X.C575070MaE;
import X.InterfaceC1702290uI4;
import X.InterfaceC1709500uTh;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class GroupSplitBillViewHolder extends BasicViewHolder<C0MRV> {
    public View M4;
    public DuxImageView N4;
    public DuxTextView O4;
    public DuxTextView P4;
    public final InterfaceC1702290uI4 Q4;
    public Job R4;
    public final Lazy S4;
    public final GroupSplitBillViewHolder$updateSubscriber$1 T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventCenter.unregisterJsEventSubscriber("AWEMsgLocalUpdate", this.T4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        Job job = this.R4;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            p4(view);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            p4(itemView);
        }
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 99));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        GroupSplitBillContent groupSplitBillContent;
        super.onAttachedToWindow();
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof GroupSplitBillContent) && (groupSplitBillContent = (GroupSplitBillContent) baseContent) != null && !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2}).contains(Integer.valueOf(IMExtKt.LJIIZILJ(0, Z2().getExt().get("a:group_split_bill_status")))) && StringExtKt.isNotNullOrEmpty(groupSplitBillContent.getOrderNo())) {
            this.R4 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this.S4.getValue()), new C0LYZ(CoroutineExceptionHandler.Key), null, new GroupSplitBillViewHolder$onAttachedToWindow$1$2(this, groupSplitBillContent, null), 2, null);
        }
        EventCenter.registerJsEventSubscriber("AWEMsgLocalUpdate", this.T4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder$updateSubscriber$1] */
    public GroupSplitBillViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.Q4 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
        this.S4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 284));
        this.T4 = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder$updateSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                IMExtKt.LJIJJLI(new ALambdaS573S0200000_48(jsEvent, this.a, 20), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                        Exception e = exc;
                        Intrinsics.checkNotNullParameter(e, "e");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return Unit.INSTANCE;
                    }
                });
                IMExtKt.LJIJJLI(new ALambdaS875S0100000_44(jsEvent, 362), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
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
    }

    public final void p4(View view) {
        this.M4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_9_res_0x7f0a5335);
        this.N4 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kod);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d A[PHI: r10
      0x007d: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v0 java.lang.String) binds: [B:27:0x007b, B:22:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q4(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder.q4(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFT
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
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        if (item.LIZIZ != 0) {
            q4(null);
        }
    }

    public final String o4(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        GroupSplitBillContent groupSplitBillContent;
        String strLIZLLL;
        String strLIZLLL2;
        String strLIZLLL3;
        String strLIZLLL4;
        BaseContent baseContent = this.C1;
        if (baseContent instanceof GroupSplitBillContent) {
            groupSplitBillContent = (GroupSplitBillContent) baseContent;
        } else {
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
