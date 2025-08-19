package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream;

import X.C01G4;
import X.C0MWX;
import X.C1706310uOY;
import X.C1708980uSr;
import X.C408150Fsg;
import X.C573750MVm;
import X.C575070MaE;
import X.InterfaceC1702180uHt;
import X.InterfaceC1709500uTh;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AITextStreamViewHolder extends TextOnlyViewHolder {
    public final Lazy T4;
    public final Lazy U4;
    public Disposable V4;
    public String W4;
    public boolean X4;
    public Message Y4;
    public boolean Z4;
    public final String a5;
    public boolean b5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return false;
    }

    public void t4() {
    }

    public void u4() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public InterfaceC1702180uHt U2() {
        final View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return new C1706310uOY(this, itemView) { // from class: X.0uOh
            public final /* synthetic */ AITextStreamViewHolder c;

            @Override // X.C1706310uOY, X.InterfaceC1702180uHt
            public final void LIZIZ(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (C1708980uSr.LJIIJ(msg) && this.c.X4) {
                    super.LIZIZ(msg);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.c = this;
            }
        };
    }

    public final StreamDotSpanAppender s4() {
        return (StreamDotSpanAppender) this.T4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        super.s3();
        IMMsgTextView iMMsgTextView = this.O4;
        if (iMMsgTextView != null) {
            iMMsgTextView.setForceSystemTextView(true);
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 78));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        StreamDotSpanAppender streamDotSpanAppenderS4;
        super.unbind();
        Disposable disposable = this.V4;
        if (disposable != null) {
            disposable.dispose();
        }
        if (C01G4.LIZ(4) && (streamDotSpanAppenderS4 = s4()) != null) {
            streamDotSpanAppenderS4.LIZLLL();
        }
        this.V4 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C571770MNw O3() {
        /*
            r5 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.AIStreamCellBgFix.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 2131405710(0x7f0aab8e, float:1.8432423E38)
            r3 = 0
            if (r0 == 0) goto L26
            X.0MNw r2 = new X.0MNw
            com.bytedance.im.core.model.Message r0 = r5.Y4
            if (r0 == 0) goto L24
            boolean r0 = r0.isSelf()
            r1 = 1
            if (r0 != r1) goto L24
        L1f:
            r0 = 4
            r2.<init>(r4, r1, r3, r0)
            return r2
        L24:
            r1 = 0
            goto L1f
        L26:
            X.0MNw r2 = new X.0MNw
            r0 = 6
            r2.<init>(r4, r3, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder.O3():X.0MNw");
    }

    public final void v4() {
        CharSequence text;
        if (((Boolean) IMAbStreamDisturbedLocalSettings.LIZ.getValue()).booleanValue()) {
            Integer numLJI = C1708980uSr.LJI(Z2());
            IMMsgTextView iMMsgTextView = this.O4;
            if (iMMsgTextView == null || (text = iMMsgTextView.getText()) == null) {
                text = "";
            }
            if (numLJI != null && numLJI.intValue() <= text.length()) {
                Message message = this.Y4;
                if (message != null) {
                    StreamRepository.LJIIIIZZ.add(message);
                }
                IMMsgTextView iMMsgTextView2 = this.O4;
                if (iMMsgTextView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) text.subSequence(0, numLJI.intValue()));
                    sb.append("...");
                    iMMsgTextView2.setText(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final void w4() {
        int length;
        String conversationId;
        Message message;
        String conversationId2;
        Message message2;
        Long lLIZJ;
        CharSequence text;
        this.Z4 = true;
        IMMsgTextView iMMsgTextView = this.O4;
        if (iMMsgTextView != null && (text = iMMsgTextView.getText()) != null) {
            length = text.length();
        } else {
            length = 0;
        }
        List<String> list = StreamRepository.LIZLLL;
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        StreamRepository.LIZIZ(length, conversationId, null);
        Message message3 = this.Y4;
        if ((message3 == null || C1708980uSr.LJI(message3) == null) && length > 0 && (message = this.Y4) != null) {
            C1708980uSr.LJIILIIL(length, message);
            StreamRepository.LJIIIIZZ.add(message);
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic != null && !chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) {
            t2();
        }
        Message message4 = this.Y4;
        if (message4 != null && (conversationId2 = message4.getConversationId()) != null && (message2 = this.Y4) != null && (lLIZJ = C1708980uSr.LIZJ(message2)) != null) {
            ChatRoomApiUtil.LIZ.requestStreamInterrupt(new C408150Fsg(C1708980uSr.LJIIIIZZ(this.Y4), conversationId2, Long.valueOf(lLIZJ.longValue()))).onErrorResumeNext(Observable.empty()).subscribeOn(Schedulers.io()).subscribe();
            t4();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AITextStreamViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.T4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 523));
        this.U4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 524));
        this.X4 = true;
        this.a5 = CommonExtKt.LJIIJJI(R.string.__res_0x7f114baf);
        this.b5 = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean A3(Message message) {
        if (message == null) {
            return false;
        }
        int msgType = message.getMsgType();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic == null || !chatRoomStateServiceLogic.LJIJI(ChatRoomState.MULTI_CHOOSE)) {
            return true;
        }
        if (this.H0.LJIJJ(Z2())) {
            return false;
        }
        String[] strArr = C0MWX.LIZ;
        String[] strArr2 = C0MWX.LIZ;
        if (strArr2 == null || strArr2.length == 0) {
            return true;
        }
        return !ArraysKt___ArraysKt.contains(strArr2, String.valueOf(msgType));
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x029d, code lost:
    
        if (r3 == false) goto L135;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q4(X.C573750MVm r21) {
        /*
            Method dump skipped, instructions count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder.q4(X.0MVm):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0Mi5
            public final /* synthetic */ Message LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                return LJJII();
            }

            public final boolean LJJII() {
                return C1708980uSr.LJIIJ(this.LJIIIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean x0() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && LJJII()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                if (!LJJII() && !CommonExtKt.LJJJJI(this.LJIIIZ)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                this.LJIIIZ = message;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i, List list) {
        r2((C573750MVm) splitDataEx, i, list);
    }
}
