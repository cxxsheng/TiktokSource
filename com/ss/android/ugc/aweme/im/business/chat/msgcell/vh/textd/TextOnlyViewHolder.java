package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd;

import X.C0FQE;
import X.C0MW7;
import X.C0MXX;
import X.C0MZP;
import X.C1435805cv;
import X.C1702080uHj;
import X.C1723450uqC;
import X.C1723670uqY;
import X.C1729600v07;
import X.C1743720vMt;
import X.C559630LqQ;
import X.C571770MNw;
import X.C573750MVm;
import X.C575070MaE;
import X.C576160Mbz;
import X.C576290McC;
import X.C581450MkW;
import X.C581460MkX;
import X.C581480MkZ;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsg83EnableRenderBubbleSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public class TextOnlyViewHolder extends BasicViewHolder<C573750MVm> {
    public final RecyclerView M4;
    public final Lazy N4;
    public IMMsgTextView O4;
    public View P4;
    public C0MXX Q4;
    public TextContent R4;
    public Message S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I3() {
        return false;
    }

    public int r4() {
        return R.id.content_layout;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final View provideAllContentWallpaperMaskView() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final View provideTextContentContainer() {
        return this.P4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final View provideTextWallpaperMaskView() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMMsgTextView iMMsgTextView = this.O4;
        if (iMMsgTextView != null) {
            iMMsgTextView.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final Drawable provideTextDyDrawableBgIfNeed() {
        return (Drawable) this.N4.getValue();
    }

    public final boolean p4() {
        if (!((Boolean) IMSendMsg83EnableRenderBubbleSetting.LIZ.getValue()).booleanValue() || Z2().getMsgType() != 83) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public C571770MNw O3() {
        int iIntValue;
        BubbleSkinHelper.LIZ.getClass();
        Integer numLJFF = BubbleSkinHelper.LJFF(this);
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = -1;
        }
        return new C571770MNw(iIntValue, Z2().isSelf(), false, 4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        super.s3();
        this.O4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, r4());
        this.P4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0a4_res_0x7f0aab8e);
        IMMsgTextView iMMsgTextView = this.O4;
        if (iMMsgTextView != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iMMsgTextView.setMaxWidthPx(C1743720vMt.LIZ(0, context, true));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void X3(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.p2 = C0MW7.LIZ(msg, this.u2, this.n4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextOnlyViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.N4 = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(this, itemView, 26));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.n4(msg);
        C576160Mbz.LIZJ(this);
        C1723670uqY c1723670uqY = ABIMExperienceOptPart1.LIZ;
        ABIMExperienceOptPart1.LJIJ(this.y);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public boolean handleContentLongClick(View v) {
        String text;
        IMMsgTextView iMMsgTextView;
        Intrinsics.checkNotNullParameter(v, "v");
        TextContent textContent = this.R4;
        if (textContent != null) {
            text = textContent.getText();
        } else {
            text = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(text) && (iMMsgTextView = this.O4) != null) {
            IMMsgTextViewKt.LJIIIIZZ(iMMsgTextView, Z2(), this.R4, this);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void k4(int i) {
        View view;
        if (p4()) {
            View view2 = this.y;
            if (view2 != null) {
                view2.setBackground(null);
            }
            IMMsgTextView iMMsgTextView = this.O4;
            if (iMMsgTextView != null) {
                iMMsgTextView.setTextColor(i);
            }
            IMMsgTextView iMMsgTextView2 = this.O4;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.LJ(0, 0, 0, 0);
            }
            C576290McC c576290McC = this.T1;
            if (c576290McC != null && c576290McC.LIZIZ() && (view = this.z) != null) {
                view.setBackgroundResource(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q4(C573750MVm item) {
        IMMsgTextView iMMsgTextView;
        C1702080uHj c1702080uHj;
        Intrinsics.checkNotNullParameter(item, "item");
        TextContent textContent = (TextContent) item.LIZIZ;
        if (textContent != null && (iMMsgTextView = this.O4) != null) {
            Message messageZ2 = Z2();
            boolean z = this.p2;
            boolean z2 = this.u2;
            T t2 = this.v2;
            C0MZP c0mzp = null;
            if (t2 != 0) {
                c1702080uHj = t2.LIZLLL;
            } else {
                c1702080uHj = null;
            }
            if (c1702080uHj instanceof C0MZP) {
                c0mzp = (C0MZP) c1702080uHj;
            }
            IMMsgTextViewKt.LJII(iMMsgTextView, messageZ2, textContent, z, false, z2, c0mzp, null, 64);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void U3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (p4()) {
            view.setPadding(0, 0, 0, 0);
            IMMsgTextView iMMsgTextView = this.O4;
            if (iMMsgTextView != null) {
                float f = 12;
                float f2 = 8;
                iMMsgTextView.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            i4(Z2());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i4(com.bytedance.im.core.model.Message r6) {
        /*
            r5 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.util.LruCache<java.lang.Long, X.0vU1> r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            java.lang.Integer r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LJI(r0)
            r2 = 0
            if (r0 == 0) goto Lc5
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp.LIZIZ()
            if (r0 == 0) goto Lc5
            boolean r0 = r5.p4()
            if (r0 != 0) goto L2a
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            int r1 = r0.getMsgType()
            r0 = 83
            if (r1 == r0) goto Lc5
        L2a:
            boolean r0 = r5.u2
            X.0MYS r0 = com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper.LIZ(r0)
            if (r0 == 0) goto L3b
            android.view.View r1 = r5.z
            if (r1 == 0) goto L3b
            int r0 = r0.LIZ
            r1.setBackgroundResource(r0)
        L3b:
            T extends com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r0 = r5.v2
            if (r0 == 0) goto Lc2
            X.0uHj r1 = r0.LIZLLL
        L41:
            boolean r0 = r1 instanceof X.C0MZP
            if (r0 == 0) goto L6c
            r2 = r1
            X.0MZP r2 = (X.C0MZP) r2
            if (r2 == 0) goto L6c
            boolean r0 = r2.LJJLIIIIJ
            if (r0 == 0) goto L6c
            int r0 = r2.LJJLIIIJILLIZJL
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            kotlin.jvm.internal.ALambdaS897S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS897S0100000_13
            r0 = 402(0x192, float:5.63E-43)
            r1.<init>(r5, r0)
            X.C0MXT.LIZIZ(r2, r1)
        L5e:
            com.ss.android.ugc.aweme.im.widget.ContentViewContainer r1 = r5.x
            if (r1 == 0) goto L6b
            boolean r0 = r6.isRecalled()
            r0 = r0 ^ 1
            r1.LIZJ(r0)
        L6b:
            return
        L6c:
            boolean r0 = r5.u2
            X.0MYS r4 = com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper.LIZ(r0)
            android.view.View r0 = r5.itemView
            android.content.Context r3 = r0.getContext()
            boolean r0 = r6.isRecalled()
            if (r0 == 0) goto L90
            int r0 = r4.LJFF
        L80:
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r3, r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r0 = r5.O4
            if (r0 == 0) goto L8b
            r0.setTextColor(r1)
        L8b:
            if (r2 == 0) goto L5e
            r2.LJJLIIIJILLIZJL = r1
            goto L5e
        L90:
            boolean r0 = r5.u2
            if (r0 != 0) goto Lbf
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r5.n4
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJLIIIJJI(r1)
            if (r0 == 0) goto Lbf
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIILL(r6)
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = r5.C1
            if (r0 == 0) goto Lbf
            int r1 = r0.getType()
            r0 = 707(0x2c3, float:9.91E-43)
            if (r1 == r0) goto Lbf
            boolean r0 = X.C1729600v07.LJJJJI(r6)
            if (r0 != 0) goto Lbf
            int r0 = r4.LJJIII
            goto L80
        Lbf:
            int r0 = r4.LIZLLL
            goto L80
        Lc2:
            r1 = r2
            goto L41
        Lc5:
            X.0McC r0 = r5.T1
            if (r0 == 0) goto Ldc
            boolean r0 = r0.LIZIZ()
            if (r0 != 0) goto Ldc
            T extends com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r0 = r5.v2
            if (r0 == 0) goto Lda
            X.0uHj r0 = r0.LIZLLL
        Ld5:
            X.C576160Mbz.LIZLLL(r5, r0)
            goto L3b
        Lda:
            r0 = r2
            goto Ld5
        Ldc:
            T extends com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r0 = r5.v2
            if (r0 == 0) goto Le7
            X.0uHj r0 = r0.LIZLLL
        Le2:
            X.C576160Mbz.LIZIZ(r5, r0)
            goto L3b
        Le7:
            r0 = r2
            goto Le2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder.i4(com.bytedance.im.core.model.Message):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MLy
            public final boolean LJIIIZ;
            public final /* synthetic */ Message LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return C1710350uV4.LIZLLL(this.LJIIJ);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                TextContent textContent;
                super(context, message, baseContent, z);
                this.LJIIJ = message;
                Intrinsics.checkNotNull(context);
                if (baseContent instanceof TextContent) {
                    textContent = (TextContent) baseContent;
                } else {
                    textContent = null;
                }
                boolean z2 = true;
                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                    z2 = false;
                }
                this.LJIIIZ = z2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(baseContent, this, context) { // from class: X.0MW6
            public final /* synthetic */ TextOnlyViewHolder LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJJI(View v) {
                String text;
                C0MLN c0mln;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent = this.LJIIJ.R4;
                if (textContent != null) {
                    text = textContent.getText();
                } else {
                    text = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text) && (c0mln = this.LJ) != null) {
                    c0mln.LIZIZ(this.LJIIIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String text;
                Intrinsics.checkNotNullParameter(v, "v");
                TextContent textContent = this.LJIIJ.R4;
                if (textContent != null) {
                    text = textContent.getText();
                } else {
                    text = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                    Intrinsics.checkNotNull(text);
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                Intrinsics.checkNotNullParameter(v, "v");
                TextOnlyViewHolder textOnlyViewHolder = this.LJIIJ;
                IMMsgTextView iMMsgTextView = textOnlyViewHolder.O4;
                if (iMMsgTextView != null) {
                    IMMsgTextViewKt.LIZIZ(iMMsgTextView, textOnlyViewHolder.R4);
                }
                EventBusWrapper.post(new C0MW9(this.LJIIIZ, this.LIZLLL));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent);
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s2(Message message, BaseContent baseContent, boolean z) {
        String strLJIJ;
        TextContent textContent;
        Intrinsics.checkNotNullParameter(message, "message");
        DefaultFlavorService.LIZIZ().LJJIJ();
        if (z && PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
            C581460MkX c581460MkXLJIILL = C1729600v07.LJIILL(message);
            if (c581460MkXLJIILL != null) {
                DmtTextView dmtTextView = this.s;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                }
                DmtTextView dmtTextView2 = this.s;
                String strLJIILLIIL = C1729600v07.LJIILLIIL(message);
                C581480MkZ c581480MkZLJIIZILJ = C1729600v07.LJIIZILJ(message);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                if (conversationLJII == null || (strLJIJ = ConversationExtKt.LJIJ(conversationLJII)) == null) {
                    strLJIJ = "";
                }
                String conversationId = message.getConversationId();
                String text = null;
                if ((baseContent instanceof TextContent) && (textContent = (TextContent) baseContent) != null) {
                    text = textContent.getText();
                }
                C581450MkW.LIZIZ(dmtTextView2, c581460MkXLJIILL, strLJIILLIIL, c581480MkZLJIIZILJ, strLJIJ, conversationId, text);
                return;
            }
            DmtTextView dmtTextView3 = this.s;
            if (dmtTextView3 == null) {
                return;
            }
            dmtTextView3.setVisibility(8);
            return;
        }
        DmtTextView dmtTextView4 = this.s;
        if (dmtTextView4 != null) {
            dmtTextView4.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: o4, reason: merged with bridge method [inline-methods] */
    public void r2(C573750MVm item, int i, List<Object> payloads) {
        FixWidthFrameLayout fixWidthFrameLayout;
        C1702080uHj c1702080uHj;
        C1702080uHj c1702080uHj2;
        C1702080uHj c1702080uHj3;
        C1702080uHj c1702080uHj4;
        C1702080uHj c1702080uHj5;
        C1702080uHj c1702080uHj6;
        C1702080uHj c1702080uHj7;
        C1702080uHj c1702080uHj8;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        this.R4 = (TextContent) item.LIZIZ;
        T t2 = this.v2;
        if (t2 != 0 && (c1702080uHj8 = t2.LIZLLL) != null) {
            c1702080uHj8.LIZ("t0");
        }
        String text = null;
        if (this.n4 != null) {
            T t3 = this.v2;
            if (t3 != 0 && (c1702080uHj7 = t3.LIZLLL) != null) {
                c1702080uHj7.LIZ("t1");
            }
            Message messageZ2 = Z2();
            T t4 = this.v2;
            if (t4 != 0) {
                c1702080uHj3 = t4.LIZLLL;
            } else {
                c1702080uHj3 = null;
            }
            d4(messageZ2, c1702080uHj3);
            T t5 = this.v2;
            if (t5 != 0 && (c1702080uHj6 = t5.LIZLLL) != null) {
                c1702080uHj6.LIZ("t2");
            }
            q4(item);
            T t6 = this.v2;
            if (t6 != 0 && (c1702080uHj5 = t6.LIZLLL) != null) {
                c1702080uHj5.LIZ("t3");
            }
            Message message = item.LIZ;
            DefaultFlavorService.LIZIZ().LJJIJ();
            if (this.u2 && PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
                String strLJIILLIIL = C1729600v07.LJIILLIIL(message);
                if (strLJIILLIIL != null) {
                    if (this.Q4 == null) {
                        this.Q4 = new C0MXX((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lcv));
                    }
                    if (!Intrinsics.areEqual(strLJIILLIIL, "3") && !Intrinsics.areEqual(strLJIILLIIL, ProfileManager.VERSION) && !Intrinsics.areEqual(strLJIILLIIL, "2")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Illegal type: ");
                        sb.append(strLJIILLIIL);
                        C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, false, 12);
                        C0MXX c0mxx = this.Q4;
                        if (c0mxx != null) {
                            c0mxx.setVisibility(8);
                        }
                    }
                    C0MXX c0mxx2 = this.Q4;
                    if (c0mxx2 != null) {
                        c0mxx2.setVisibility(0);
                    }
                    C0MXX c0mxx3 = this.Q4;
                    if (c0mxx3 != null) {
                        c0mxx3.LIZJ(strLJIILLIIL, C1729600v07.LJIIZILJ(message));
                    }
                } else {
                    C0MXX c0mxx4 = this.Q4;
                    if (c0mxx4 != null) {
                        c0mxx4.setVisibility(8);
                    }
                }
            } else {
                C0MXX c0mxx5 = this.Q4;
                if (c0mxx5 != null) {
                    c0mxx5.setVisibility(8);
                }
            }
            T t7 = this.v2;
            if (t7 != 0 && (c1702080uHj4 = t7.LIZLLL) != null) {
                c1702080uHj4.LIZ("t4");
            }
        }
        Intrinsics.areEqual(this.S4, Z2());
        T t8 = this.v2;
        if (t8 != 0 && (c1702080uHj2 = t8.LIZLLL) != null) {
            c1702080uHj2.LIZ("t5");
        }
        this.S4 = Z2();
        View view = this.y;
        TextContent textContent = (TextContent) item.LIZIZ;
        if (textContent != null) {
            text = textContent.getText();
        }
        C1435805cv.LIZIZ(view, text);
        T t9 = this.v2;
        if (t9 != 0 && (c1702080uHj = t9.LIZLLL) != null) {
            c1702080uHj.LIZ("t6");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            fixWidthFrameLayout.setForceDoubleMargin(true);
        }
    }
}
