package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C0MYS;
import X.C1722340uoP;
import X.C1748140vU1;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMBubbleCellFixUIRepeatSetting;
import com.ss.android.ugc.aweme.im.abtest.IMBubbleCellFixUIRepeatSetting2;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.IMMshShareCommentFix;
import com.ss.android.ugc.aweme.im.abtest.IMfixMsgBubblePostSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare.CommentShareCellUI;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS333S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class BgContentCellUI extends AbsCellUI<BGCellState> implements InterfaceC1702450uIK {
    public ImImageView bgContentView;
    public final Set<ViewGroup> bubbleContainerSet = new LinkedHashSet();
    public C1722340uoP dynamicGradientDrawable;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.e3q;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    @Override // X.InterfaceC1702450uIK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C571770MNw provideBackgroundConfig() {
        /*
            r5 = this;
            X.0MNw r4 = new X.0MNw
            X.05I4 r0 = r5.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState) r0
            r3 = 0
            if (r0 == 0) goto L20
            com.bytedance.im.core.model.Message r0 = r0.getMsg()
            if (r0 == 0) goto L20
            boolean r0 = r0.isSelf()
            r2 = 1
            if (r0 != r2) goto L20
        L18:
            r1 = 4
            r0 = 2131371282(0x7f0a2512, float:1.8362594E38)
            r4.<init>(r0, r2, r3, r1)
            return r4
        L20:
            r2 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI.provideBackgroundConfig():X.0MNw");
    }

    public final void setBgContentViewVisibility(int i) {
        ImImageView imImageView = this.bgContentView;
        if (imImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgContentView");
            imImageView = null;
        }
        imImageView.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewReuse(View newItemView) {
        Intrinsics.checkNotNullParameter(newItemView, "newItemView");
        super.onViewReuse(newItemView);
        C1722340uoP c1722340uoP = this.dynamicGradientDrawable;
        if (c1722340uoP != null) {
            c1722340uoP.LIZ = newItemView;
            c1722340uoP.LIZIZ = newItemView;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View itemView = getItemView();
        ImImageView imImageView = this.bgContentView;
        if (imImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgContentView");
            imImageView = null;
        }
        this.dynamicGradientDrawable = new C1722340uoP(getMHolderContext().getRecyclerView(), itemView, imImageView);
    }

    public final void renderMsgBubble(ViewGroup viewGroup) {
        Message msg;
        BGCellState mState = getMState();
        Message msg2 = null;
        if (mState != null && (msg = mState.getMsg()) != null) {
            boolean zIsSelf = msg.isSelf();
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            BGCellState mState2 = getMState();
            if (mState2 != null) {
                msg2 = mState2.getMsg();
            }
            ChatBubbleHelper.LJIILJJIL(viewGroup, ChatBubbleHelper.LJII(msg2), new ALambdaS333S0300000_13(this, msg, viewGroup, 2), zIsSelf);
        }
    }

    public final void resetItemViewLayoutParams(ViewGroup viewGroup) {
        boolean z;
        WallpaperMaskCellLogic wallpaperMaskCellLogic;
        setBgContentViewVisibility(0);
        if (((Boolean) IMBubbleCellFixUIRepeatSetting.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ImImageView imImageView = this.bgContentView;
            if (imImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgContentView");
                imImageView = null;
            }
            imImageView.setBackground(this.dynamicGradientDrawable);
        }
        if (((Boolean) IMBubbleCellFixUIRepeatSetting2.LIZ.getValue()).booleanValue()) {
            viewGroup.setBackground(null);
        }
        viewGroup.setPadding(0, 0, 0, 0);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (wallpaperMaskCellLogic = (WallpaperMaskCellLogic) cellInteractLIZ.LJIJI(WallpaperMaskCellLogic.class)) != null) {
            wallpaperMaskCellLogic.setMaskViewVisiblity(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void renderBubbleByThemeData(boolean r14) {
        /*
            r13 = this;
            X.0MlK r0 = r13.getMHolderContext()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
            if (r0 == 0) goto L88
            boolean r0 = r0.LJJLI()
            r10 = 1
            if (r0 != r10) goto L88
        L11:
            int r4 = r13.getContainerId()
            X.0MlK r1 = r13.getMHolderContext()
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI> r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI.class
            X.0uVb r0 = r1.LJFF(r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI) r0
            r7 = 0
            if (r0 == 0) goto L86
            android.view.View r0 = r0.getContainerView()
            if (r0 == 0) goto L86
            android.view.ViewParent r1 = r0.getParent()
        L2e:
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r0 == 0) goto L84
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L84
            android.view.ViewParent r2 = r1.getParent()
        L3a:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto L8b
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto L8b
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r4)
            if (r0 == 0) goto L82
            android.view.ViewParent r3 = r0.getParent()
        L4c:
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 == 0) goto L8a
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 == 0) goto L8a
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper r1 = com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LIZ
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r0 = 2131371328(0x7f0a2540, float:1.8362688E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            X.05I4 r0 = r13.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState) r0
            if (r0 == 0) goto L6d
            com.bytedance.im.core.model.Message r7 = r0.getMsg()
        L6d:
            X.0MlK r0 = r13.getMHolderContext()
            androidx.recyclerview.widget.RecyclerView r8 = r0.getRecyclerView()
            android.view.View r9 = r13.getItemView()
            r11 = 0
            r1.getClass()
            r12 = r14
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper.LJIIJJI(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        L82:
            r3 = r7
            goto L4c
        L84:
            r2 = r7
            goto L3a
        L86:
            r1 = r7
            goto L2e
        L88:
            r10 = 0
            goto L11
        L8a:
            return
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI.renderBubbleByThemeData(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ImImageView imImageView = new ImImageView(context);
        this.bgContentView = imImageView;
        return imImageView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BGCellState) c05i4, i, (List<? extends Object>) list);
    }

    private final void renderBubbleByConv(final ViewGroup viewGroup, final View view, final ViewGroup viewGroup2) {
        boolean z;
        Message msg;
        Object objCreateFailure;
        final Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final int containerId = getContainerId();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LJJLI()) {
            z = true;
        } else {
            z = false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        BGCellState mState = getMState();
        Message msg2 = null;
        if (mState != null) {
            msg = mState.getMsg();
        } else {
            msg = null;
        }
        if (ChatBubbleHelper.LIZ(msg)) {
            booleanRef.element = true;
        }
        try {
            if (!(viewGroup instanceof ViewGroup) || viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, containerId)) == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
            }
            BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
            Integer numValueOf2 = Integer.valueOf(containerId);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4w);
            BGCellState mState2 = getMState();
            if (mState2 != null) {
                msg2 = mState2.getMsg();
            }
            RecyclerView recyclerView = getMHolderContext().getRecyclerView();
            View itemView = getItemView();
            boolean z2 = booleanRef.element;
            bubbleSkinHelper.getClass();
            BubbleSkinHelper.LJIIJJI(viewGroup, containerId, numValueOf2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, msg2, recyclerView, itemView, z, null, z2);
            final boolean z3 = z;
            objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0MNK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf3;
                    Message msg3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    ViewGroup viewGroup3 = viewGroup;
                    Message msg4 = null;
                    if ((viewGroup3 instanceof ViewGroup) && viewGroup3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, containerId)) != null) {
                        numValueOf3 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight());
                    } else {
                        numValueOf3 = null;
                    }
                    if (!Intrinsics.areEqual(numValueOf3, numValueOf)) {
                        LruCache<Long, C1748140vU1> lruCache2 = ChatBubbleHelper.LIZ;
                        BGCellState mState3 = this.getMState();
                        if (mState3 != null) {
                            msg3 = mState3.getMsg();
                        } else {
                            msg3 = null;
                        }
                        if (ChatBubbleHelper.LIZIZ(msg3) && ((Boolean) IMfixMsgBubblePostSetting.LIZ.getValue()).booleanValue()) {
                            this.renderMsgBubble(viewGroup2);
                            return;
                        }
                        BubbleSkinHelper bubbleSkinHelper2 = BubbleSkinHelper.LIZ;
                        ViewGroup viewGroup4 = viewGroup;
                        int i = containerId;
                        Integer numValueOf4 = Integer.valueOf(i);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4w);
                        BGCellState mState4 = this.getMState();
                        if (mState4 != null) {
                            msg4 = mState4.getMsg();
                        }
                        RecyclerView recyclerView2 = this.getMHolderContext().getRecyclerView();
                        View itemView2 = this.getItemView();
                        boolean z4 = z3;
                        C571770MNw c571770MNwProvideBackgroundConfig = this.provideBackgroundConfig();
                        boolean z5 = booleanRef.element;
                        bubbleSkinHelper2.getClass();
                        BubbleSkinHelper.LJIIJJI(viewGroup4, i, numValueOf4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, msg4, recyclerView2, itemView2, z4, c571770MNwProvideBackgroundConfig, z5);
                    }
                }
            }));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.BgContentCellUI", "renderBubbleByConv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render bubble error ");
            sb.append(thM1869exceptionOrNullimpl);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
    }

    public void onBindState(BGCellState state, int i, List<? extends Object> payloads) {
        boolean z;
        Object parent;
        Object parent2;
        View view;
        ViewParent parent3;
        ViewGroup viewGroup;
        ViewGroup commentTextContainerView;
        Message msg;
        ViewGroup viewGroup2;
        View view2;
        View containerView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LJJLI()) {
            z = true;
        } else {
            z = false;
        }
        Message msg2 = state.getMsg();
        if (msg2 != null) {
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg2.isSelf());
            if (this.dynamicGradientDrawable != null && msg2.isSelf()) {
                if (!IMChatThemeEntranceSettings.LIZ()) {
                    ImImageView imImageView = this.bgContentView;
                    if (imImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bgContentView");
                        imImageView = null;
                    }
                    imImageView.setBackground(this.dynamicGradientDrawable);
                }
            } else if (z) {
                ImImageView imImageView2 = this.bgContentView;
                if (imImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgContentView");
                    imImageView2 = null;
                }
                imImageView2.setBackgroundResource(c0mysLIZ.LJJIIJ);
            } else {
                ImImageView imImageView3 = this.bgContentView;
                if (imImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgContentView");
                    imImageView3 = null;
                }
                imImageView3.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
        if (IMChatThemeEntranceSettings.LIZ()) {
            int containerId = getContainerId();
            ContentAndSireContainerUI contentAndSireContainerUI = (ContentAndSireContainerUI) getMHolderContext().LJFF(ContentAndSireContainerUI.class);
            if (contentAndSireContainerUI != null && (containerView = contentAndSireContainerUI.getContainerView()) != null) {
                parent = containerView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ConstraintLayout) && (view2 = (View) parent) != null) {
                parent2 = view2.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (view = (View) parent2) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, containerId);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    parent3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                } else {
                    parent3 = null;
                }
                if ((parent3 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent3) != null) {
                    this.bubbleContainerSet.add(viewGroup);
                    for (ViewGroup viewGroup3 : this.bubbleContainerSet) {
                        BubbleSkinHelper.LIZ.getClass();
                        BubbleSkinHelper.LJII(viewGroup3);
                    }
                    if (!Intrinsics.areEqual(viewGroup, view)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, containerId);
                        while (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, view)) {
                            Object parent4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                            if (parent4 instanceof View) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = (View) parent4;
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            }
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                                viewGroup2.setClipChildren(false);
                            }
                        }
                    }
                    ViewParent parent5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, containerId).getParent();
                    if ((parent5 instanceof ViewGroup) && (commentTextContainerView = (ViewGroup) parent5) != null) {
                        if (IMMsgSupportBubbleExp.LIZIZ()) {
                            resetItemViewLayoutParams(commentTextContainerView);
                            if (((Boolean) IMMshShareCommentFix.LIZ.getValue()).booleanValue() && (msg = state.getMsg()) != null && msg.getMsgType() == 105) {
                                CommentShareCellUI commentShareCellUI = (CommentShareCellUI) getMHolderContext().LIZJ(CommentShareCellUI.class);
                                if (commentShareCellUI != null && (commentTextContainerView = commentShareCellUI.getCommentTextContainerView()) != null) {
                                    if (((Boolean) IMBubbleCellFixUIRepeatSetting.LIZ.getValue()).booleanValue()) {
                                        commentTextContainerView.setBackground(null);
                                    }
                                } else {
                                    return;
                                }
                            }
                        }
                        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                        if (ChatBubbleHelper.LIZIZ(state.getMsg())) {
                            renderMsgBubble(commentTextContainerView);
                        } else {
                            renderBubbleByConv(viewGroup, view, commentTextContainerView);
                        }
                    }
                }
            }
        }
    }
}
