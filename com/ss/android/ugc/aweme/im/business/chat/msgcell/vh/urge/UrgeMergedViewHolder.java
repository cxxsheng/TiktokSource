package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge;

import O.O;
import X.C0MYS;
import X.C1705480uND;
import X.C1717520ugd;
import X.C1722340uoP;
import X.C573420MUf;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class UrgeMergedViewHolder extends BasicViewHolder<C573420MUf> {
    public final String M4;
    public RichTextSpanInterceptNoTextView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public UrgeInfoViewModel Q4;
    public boolean R4;
    public final RecyclerView S4;
    public final Lazy T4;
    public final AObjectS171S0100000_34 U4;
    public final AObjectS171S0100000_34 V4;
    public final AObjectS171S0100000_34 W4;
    public final AObjectS171S0100000_34 X4;

    public final void o4() {
        UrgeLeaveContent urgeLeaveContent;
        DmtTextView dmtTextView = this.P4;
        if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
            DmtTextView dmtTextView2 = this.P4;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(4);
            }
            DmtTextView dmtTextView3 = this.O4;
            if (dmtTextView3 != null) {
                BaseContent baseContent = this.C1;
                String indexText = null;
                if ((baseContent instanceof UrgeLeaveContent) && (urgeLeaveContent = (UrgeLeaveContent) baseContent) != null) {
                    indexText = urgeLeaveContent.getIndexText();
                }
                dmtTextView3.setText(indexText);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        UrgeInfoViewModel urgeInfoViewModel;
        MutableLiveData<Boolean> mutableLiveDataZk1;
        MutableLiveData<Long> mutableLiveDataYk1;
        MutableLiveData<Integer> mutableLiveDataAl1;
        MutableLiveData<String> mutableLiveDataBl1;
        UrgeInfoViewModel urgeInfoViewModel2 = this.Q4;
        if (urgeInfoViewModel2 != null && (mutableLiveDataBl1 = urgeInfoViewModel2.bl1()) != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataBl1.observe((ComponentActivity) context, this.V4);
        }
        UrgeInfoViewModel urgeInfoViewModel3 = this.Q4;
        if (urgeInfoViewModel3 != null && (mutableLiveDataAl1 = urgeInfoViewModel3.al1()) != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataAl1.observe((ComponentActivity) context2, this.U4);
        }
        UrgeInfoViewModel urgeInfoViewModel4 = this.Q4;
        if (urgeInfoViewModel4 != null && (mutableLiveDataYk1 = urgeInfoViewModel4.Yk1()) != null) {
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataYk1.observe((ComponentActivity) context3, this.W4);
        }
        if (!this.R4 && (urgeInfoViewModel = this.Q4) != null && (mutableLiveDataZk1 = urgeInfoViewModel.Zk1()) != null) {
            Context context4 = this.itemView.getContext();
            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveDataZk1.observe((ComponentActivity) context4, this.X4);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        UrgeInfoViewModel urgeInfoViewModel;
        MutableLiveData<Boolean> mutableLiveDataZk1;
        MutableLiveData<Long> mutableLiveDataYk1;
        MutableLiveData<Integer> mutableLiveDataAl1;
        MutableLiveData<String> mutableLiveDataBl1;
        UrgeInfoViewModel urgeInfoViewModel2 = this.Q4;
        if (urgeInfoViewModel2 != null && (mutableLiveDataBl1 = urgeInfoViewModel2.bl1()) != null) {
            mutableLiveDataBl1.removeObserver(this.V4);
        }
        UrgeInfoViewModel urgeInfoViewModel3 = this.Q4;
        if (urgeInfoViewModel3 != null && (mutableLiveDataAl1 = urgeInfoViewModel3.al1()) != null) {
            mutableLiveDataAl1.removeObserver(this.U4);
        }
        UrgeInfoViewModel urgeInfoViewModel4 = this.Q4;
        if (urgeInfoViewModel4 != null && (mutableLiveDataYk1 = urgeInfoViewModel4.Yk1()) != null) {
            mutableLiveDataYk1.removeObserver(this.W4);
        }
        if (!this.R4 && (urgeInfoViewModel = this.Q4) != null && (mutableLiveDataZk1 = urgeInfoViewModel.Zk1()) != null) {
            mutableLiveDataZk1.removeObserver(this.X4);
        }
    }

    public final void q4() {
        String indexText;
        UrgeLeaveContent urgeLeaveContent;
        new StringBuilder();
        BaseContent baseContent = this.C1;
        String string = null;
        if ((baseContent instanceof UrgeLeaveContent) && (urgeLeaveContent = (UrgeLeaveContent) baseContent) != null) {
            indexText = urgeLeaveContent.getIndexText();
        } else {
            indexText = null;
        }
        DmtTextView dmtTextView = this.O4;
        if (dmtTextView != null) {
            dmtTextView.setText(O.C(indexText, " ·"));
        }
        DmtTextView dmtTextView2 = this.P4;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        if (!this.R4) {
            DmtTextView dmtTextView3 = this.P4;
            if (dmtTextView3 != null) {
                Context context = this.itemView.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f114c7d);
                }
                dmtTextView3.setText(string);
            }
        } else {
            DmtTextView dmtTextView4 = this.P4;
            if (dmtTextView4 != null) {
                Context context2 = this.itemView.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f114c94);
                }
                dmtTextView4.setText(string);
            }
        }
        UrgeInfoViewModel urgeInfoViewModel = this.Q4;
        if (urgeInfoViewModel != null) {
            urgeInfoViewModel.dl1(Z2().getMsgId(), this.R4);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView;
        super.s3();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.Q4 = C1705480uND.LIZ((FragmentActivity) context);
        View view = this.y;
        DmtTextView dmtTextView = null;
        if (view != null) {
            richTextSpanInterceptNoTextView = (RichTextSpanInterceptNoTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_0_res_0x7f0a2066);
        } else {
            richTextSpanInterceptNoTextView = null;
        }
        this.N4 = richTextSpanInterceptNoTextView;
        View view2 = this.y;
        if (view2 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vz6);
        }
        this.O4 = dmtTextView;
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u0);
    }

    public final void p4() {
        boolean zBooleanValue;
        Long lValueOf;
        Long lValueOf2;
        UrgeInfoViewModel urgeInfoViewModel;
        String urgeCycleId;
        MutableLiveData<Long> mutableLiveDataYk1;
        MutableLiveData<Long> mutableLiveDataYk12;
        Long value;
        MutableLiveData<Long> mutableLiveDataYk13;
        UrgeLeaveContent urgeLeaveContent;
        Message messageZ2;
        MutableLiveData<Boolean> mutableLiveDataZk1;
        Boolean value2;
        UrgeInfoViewModel urgeInfoViewModel2 = this.Q4;
        if (urgeInfoViewModel2 != null && (mutableLiveDataZk1 = urgeInfoViewModel2.Zk1()) != null && (value2 = mutableLiveDataZk1.getValue()) != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!this.R4) {
            if (zBooleanValue) {
                return;
            }
            if ((this.n4 instanceof GroupSessionInfo) && (messageZ2 = Z2()) != null) {
                SessionInfo sessionInfo = this.n4;
                Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
                if (((GroupSessionInfo) sessionInfo).getGroupOwnerId() == messageZ2.getSender()) {
                    return;
                }
            }
        }
        UrgeInfoViewModel urgeInfoViewModel3 = this.Q4;
        Long lValueOf3 = null;
        if (urgeInfoViewModel3 != null) {
            lValueOf = Long.valueOf(urgeInfoViewModel3.a);
        } else {
            lValueOf = null;
        }
        Message messageZ22 = Z2();
        if (messageZ22 != null) {
            lValueOf2 = Long.valueOf(messageZ22.getMsgId());
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2) && (urgeInfoViewModel = this.Q4) != null) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof UrgeLeaveContent) && (urgeLeaveContent = (UrgeLeaveContent) baseContent) != null) {
                urgeCycleId = urgeLeaveContent.getUrgeCycleId();
            } else {
                urgeCycleId = null;
            }
            if (urgeInfoViewModel.cl1(urgeCycleId)) {
                DmtTextView dmtTextView = this.P4;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(8);
                }
                UrgeInfoViewModel urgeInfoViewModel4 = this.Q4;
                long createdAt = 0;
                if (urgeInfoViewModel4 != null && (mutableLiveDataYk12 = urgeInfoViewModel4.Yk1()) != null && (value = mutableLiveDataYk12.getValue()) != null) {
                    long jLongValue = value.longValue();
                    if (jLongValue != 0) {
                        Message messageZ23 = Z2();
                        if (messageZ23 != null && messageZ23.getCreatedAt() == jLongValue) {
                            q4();
                            return;
                        }
                        Message messageZ24 = Z2();
                        if (messageZ24 != null) {
                            createdAt = messageZ24.getCreatedAt();
                        }
                        if (createdAt > jLongValue) {
                            q4();
                            UrgeInfoViewModel urgeInfoViewModel5 = this.Q4;
                            if (urgeInfoViewModel5 == null || (mutableLiveDataYk13 = urgeInfoViewModel5.Yk1()) == null) {
                                return;
                            }
                            Message messageZ25 = Z2();
                            if (messageZ25 != null) {
                                lValueOf3 = Long.valueOf(messageZ25.getCreatedAt());
                            }
                            mutableLiveDataYk13.setValue(lValueOf3);
                            return;
                        }
                        o4();
                        return;
                    }
                }
                q4();
                UrgeInfoViewModel urgeInfoViewModel6 = this.Q4;
                if (urgeInfoViewModel6 == null || (mutableLiveDataYk1 = urgeInfoViewModel6.Yk1()) == null) {
                    return;
                }
                Message messageZ26 = Z2();
                if (messageZ26 != null) {
                    lValueOf3 = Long.valueOf(messageZ26.getCreatedAt());
                }
                mutableLiveDataYk1.setValue(lValueOf3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrgeMergedViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = "UrgeMergedViewHolder";
        this.S4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.T4 = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34(itemView, this, 46));
        this.U4 = new AObjectS171S0100000_34(this, 89);
        this.V4 = new AObjectS171S0100000_34(this, 90);
        this.W4 = new AObjectS171S0100000_34(this, 87);
        this.X4 = new AObjectS171S0100000_34(this, 88);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
        T t2 = this.v2;
        if (t2 != 0 && t2.LIZIZ()) {
            if (this.T4.getValue() != null) {
                ContentViewContainer contentViewContainer = this.x;
                if (contentViewContainer != null) {
                    contentViewContainer.LIZ((C1722340uoP) this.T4.getValue());
                }
            } else {
                ContentViewContainer contentViewContainer2 = this.x;
                if (contentViewContainer2 != null) {
                    contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
                }
            }
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.N4;
            if (richTextSpanInterceptNoTextView != null) {
                richTextSpanInterceptNoTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL));
            }
            DmtTextView dmtTextView = this.O4;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJ));
                return;
            }
            return;
        }
        if (CommonExtKt.LJIILL(msg)) {
            ContentViewContainer contentViewContainer3 = this.x;
            if (contentViewContainer3 != null) {
                contentViewContainer3.LIZIZ(c0mysLIZ.LJJIIJ);
            }
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.N4;
            if (richTextSpanInterceptNoTextView2 != null) {
                richTextSpanInterceptNoTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJJIII));
            }
            DmtTextView dmtTextView2 = this.O4;
            if (dmtTextView2 == null) {
                return;
            }
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJJIIJZLJL));
            return;
        }
        ContentViewContainer contentViewContainer4 = this.x;
        if (contentViewContainer4 != null) {
            contentViewContainer4.LIZIZ(c0mysLIZ.LIZ);
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.N4;
        if (richTextSpanInterceptNoTextView3 != null) {
            richTextSpanInterceptNoTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LIZLLL));
        }
        DmtTextView dmtTextView3 = this.O4;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJ));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIZ
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        UrgeLeaveContent urgeLeaveContent = (UrgeLeaveContent) item.LIZIZ;
        if (urgeLeaveContent != null) {
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.N4;
            if (richTextSpanInterceptNoTextView != null && Integer.valueOf(richTextSpanInterceptNoTextView.getCurrentTextColor()) != null) {
                if (item.LIZIZ()) {
                    RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.N4;
                    if (richTextSpanInterceptNoTextView2 != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = richTextSpanInterceptNoTextView2.getCurrentTextColor();
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = -1;
                    }
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601f2);
                }
                SpannableString spannableStringLIZIZ = C1717520ugd.LIZIZ(this.itemView.getContext(), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, urgeLeaveContent.getText(), urgeLeaveContent.getRichTextInfos());
                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.N4;
                if (richTextSpanInterceptNoTextView3 != null) {
                    richTextSpanInterceptNoTextView3.setText(spannableStringLIZIZ);
                }
            }
            String text = urgeLeaveContent.getText();
            if (text == null) {
                text = "";
            }
            if (text.length() < Constants.LIZLLL) {
                EmojiViewHelper.LJII(this.N4, "UrgeViewHolder.bindCommon", "chat_room_msg");
            }
            DmtTextView dmtTextView = this.O4;
            if (dmtTextView != null) {
                dmtTextView.setText(urgeLeaveContent.getIndexText());
            }
        }
        if (!item.LIZIZ()) {
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo instanceof GroupSessionInfo) {
                Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
                if (((GroupSessionInfo) sessionInfo).getGroupRole() == GroupRole.OWNER.getValue()) {
                    z = true;
                } else {
                    z = false;
                }
                this.R4 = z;
            }
            p4();
            return;
        }
        DmtTextView dmtTextView2 = this.P4;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(4);
    }
}
