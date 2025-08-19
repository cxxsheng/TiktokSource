package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell;

import X.C05I4;
import X.C0MPV;
import X.C1435805cv;
import X.C1710880uVv;
import X.C1722340uoP;
import X.C1743720vMt;
import X.C2234501CQz;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.RecallCellBgFix;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class RecallTextCellUI extends AbsCellUI<RecallTextState> implements InterfaceC1702450uIK {
    public final Set<ViewGroup> bubbleContainerSet = new LinkedHashSet();
    public ViewGroup textContentContainer;
    public C1722340uoP textDyDrawableBg;
    public IMMsgTextView textView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(RecallTextCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        ReferenceInfo referenceInfo;
        int i;
        Message msg;
        RecallTextState mState;
        Message msg2;
        if (((Boolean) RecallCellBgFix.LIZ.getValue()).booleanValue()) {
            RecallTextState mState2 = getMState();
            if (mState2 != null && (msg2 = mState2.getMsg()) != null) {
                referenceInfo = msg2.getReferenceInfo();
            } else {
                referenceInfo = null;
            }
            boolean z = true;
            if (referenceInfo != null && (mState = getMState()) != null && mState.getRefCellNeedResetBg()) {
                i = R.id.e3j;
            } else {
                i = R.id._0a4_res_0x7f0aab8e;
            }
            RecallTextState mState3 = getMState();
            if (mState3 == null || (msg = mState3.getMsg()) == null || !msg.isSelf()) {
                z = false;
            }
            return new C571770MNw(i, z, false, 4);
        }
        return new C571770MNw(R.id.content_layout, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewReuse(View newItemView) {
        Intrinsics.checkNotNullParameter(newItemView, "newItemView");
        super.onViewReuse(newItemView);
        C1722340uoP c1722340uoP = this.textDyDrawableBg;
        C1722340uoP c1722340uoP2 = null;
        if (c1722340uoP == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textDyDrawableBg");
            c1722340uoP = null;
        }
        c1722340uoP.LIZ = newItemView;
        C1722340uoP c1722340uoP3 = this.textDyDrawableBg;
        if (c1722340uoP3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textDyDrawableBg");
        } else {
            c1722340uoP2 = c1722340uoP3;
        }
        c1722340uoP2.LIZIZ = newItemView;
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.r = false;
            iMMsgTextView.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewGroup viewGroup = this.textContentContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textContentContainer");
            viewGroup = null;
        }
        IMMsgTextView iMMsgTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.content_layout);
        this.textView = iMMsgTextView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setMaxWidthPx(C1743720vMt.LIZ(0, getMHolderContext().getContext(), true));
        }
        this.textDyDrawableBg = new C1722340uoP(getMHolderContext().getRecyclerView(), getItemView(), getItemView());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateContentBg(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextState r7) {
        /*
            r6 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.im.core.model.Message r0 = r7.getMsg()
            r3 = 0
            if (r0 == 0) goto L6b
            boolean r1 = r0.isSelf()
            r0 = 1
            if (r1 != r0) goto L6b
        L13:
            r2 = 0
            if (r0 == 0) goto L54
            X.0uoP r5 = r6.textDyDrawableBg
            if (r5 != 0) goto L20
            java.lang.String r0 = "textDyDrawableBg"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L1f:
            r5 = r2
        L20:
            boolean r0 = r7.getRefCellNeedResetBg()
            java.lang.String r4 = "textContentContainer"
            if (r0 == 0) goto L6d
            android.view.ViewGroup r0 = r6.textContentContainer
            if (r0 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r2
        L30:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L52
            android.view.ViewParent r1 = r0.getParent()
        L3a:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L45
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L45
            r1.setBackground(r5)
        L45:
            android.view.ViewGroup r0 = r6.textContentContainer
            if (r0 != 0) goto L50
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L4c:
            r2.setBackgroundResource(r3)
            return
        L50:
            r2 = r0
            goto L4c
        L52:
            r1 = r2
            goto L3a
        L54:
            java.lang.Integer r0 = r7.getTextBackgroundDrawable()
            if (r0 == 0) goto L1f
            int r1 = r0.intValue()
            X.0MlK r0 = r6.getMHolderContext()
            android.content.Context r0 = r0.getContext()
            android.graphics.drawable.Drawable r5 = androidx.core.content.ContextCompat.getDrawable(r0, r1)
            goto L20
        L6b:
            r0 = 0
            goto L13
        L6d:
            android.view.ViewGroup r0 = r6.textContentContainer
            if (r0 != 0) goto L75
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r2
        L75:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L97
            android.view.ViewParent r1 = r0.getParent()
        L7f:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L8a
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L8a
            r1.setBackgroundResource(r3)
        L8a:
            android.view.ViewGroup r0 = r6.textContentContainer
            if (r0 != 0) goto L95
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L91:
            r2.setBackground(r5)
            return
        L95:
            r2 = r0
            goto L91
        L97:
            r1 = r2
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextCellUI.updateContentBg(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextState):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19a0, itemView, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLIZIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19a0, itemView, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.textContentContainer = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textContentContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((RecallTextState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(RecallTextState state, int i, List<? extends Object> payloads) {
        FixWidthFrameLayout fixWidthFrameLayout;
        int i2;
        Object parent;
        ViewParent parent2;
        final ViewGroup viewGroup;
        ViewParent parent3;
        final ViewGroup viewGroup2;
        Object objCreateFailure;
        boolean z;
        final Integer numValueOf;
        Message msg;
        ViewGroup viewGroup3;
        View view;
        View containerView;
        View view2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        IMMsgTextView iMMsgTextView = this.textView;
        if (iMMsgTextView != null) {
            iMMsgTextView.setText(state.getText());
        }
        IMMsgTextView iMMsgTextView2 = this.textView;
        if (iMMsgTextView2 != null) {
            iMMsgTextView2.setTextColor(state.getTextColor());
        }
        C0MPV.LIZ("CellPerf/RecallTextCellHolder/bindState/text", "3->", new ALambdaS538S0200000_13(this, state, 19));
        ViewGroup viewGroup4 = this.textContentContainer;
        C571770MNw c571770MNwProvideBackgroundConfig = null;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textContentContainer");
            viewGroup4 = null;
        }
        Object parent4 = viewGroup4.getParent();
        if ((parent4 instanceof View) && (view2 = (View) parent4) != null) {
            C1435805cv.LIZIZ(view2, String.valueOf(state.getText()));
        }
        View contentView = getMHolderContext().getContentView();
        if (contentView instanceof FixWidthFrameLayout) {
            fixWidthFrameLayout = (FixWidthFrameLayout) contentView;
        } else {
            fixWidthFrameLayout = null;
        }
        if (fixWidthFrameLayout != null) {
            fixWidthFrameLayout.setForceDoubleMargin(true);
        }
        if (IMChatThemeEntranceSettings.LIZ()) {
            Message msg2 = state.getMsg();
            if (msg2 != null && msg2.getReferenceInfo() != null && state.getRefCellNeedResetBg()) {
                i2 = R.id.e3j;
            } else {
                i2 = R.id._0a4_res_0x7f0aab8e;
            }
            ContentAndSireContainerUI contentAndSireContainerUI = (ContentAndSireContainerUI) getMHolderContext().LJFF(ContentAndSireContainerUI.class);
            if (contentAndSireContainerUI != null && (containerView = contentAndSireContainerUI.getContainerView()) != null) {
                parent = containerView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ConstraintLayout) && (view = (View) parent) != null) {
                parent2 = view.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    parent3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                } else {
                    parent3 = null;
                }
                if ((parent3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent3) != null) {
                    this.bubbleContainerSet.add(viewGroup2);
                    for (ViewGroup viewGroup5 : this.bubbleContainerSet) {
                        BubbleSkinHelper.LIZ.getClass();
                        BubbleSkinHelper.LJII(viewGroup5);
                    }
                    if (!Intrinsics.areEqual(viewGroup2, viewGroup)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i2);
                        while (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewGroup)) {
                            Object parent5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                            if (parent5 instanceof View) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = (View) parent5;
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            }
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                                viewGroup3.setClipChildren(false);
                            }
                        }
                    }
                    try {
                        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
                        if (cellInteractLIZ != null && cellInteractLIZ.LJJLI()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, i2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight());
                        } else {
                            numValueOf = null;
                        }
                        BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
                        Integer numValueOf2 = Integer.valueOf(i2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e4w);
                        RecallTextState mState = getMState();
                        if (mState != null) {
                            msg = mState.getMsg();
                        } else {
                            msg = null;
                        }
                        RecyclerView recyclerView = getMHolderContext().getRecyclerView();
                        View itemView = getItemView();
                        if (((Boolean) RecallCellBgFix.LIZ.getValue()).booleanValue()) {
                            c571770MNwProvideBackgroundConfig = provideBackgroundConfig();
                        }
                        bubbleSkinHelper.getClass();
                        BubbleSkinHelper.LJIIJJI(viewGroup2, i2, numValueOf2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, msg, recyclerView, itemView, z, c571770MNwProvideBackgroundConfig, false);
                        final boolean z2 = z;
                        final int i3 = i2;
                        objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0MNP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Integer numValueOf3;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                ViewGroup viewGroup6 = viewGroup2;
                                Message msg3 = null;
                                if ((viewGroup6 instanceof ViewGroup) && viewGroup6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, i3)) != null) {
                                    numValueOf3 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getHeight());
                                } else {
                                    numValueOf3 = null;
                                }
                                if (!Intrinsics.areEqual(numValueOf3, numValueOf)) {
                                    BubbleSkinHelper bubbleSkinHelper2 = BubbleSkinHelper.LIZ;
                                    ViewGroup viewGroup7 = viewGroup2;
                                    int i4 = i3;
                                    Integer numValueOf4 = Integer.valueOf(i4);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e4w);
                                    RecallTextState mState2 = this.getMState();
                                    if (mState2 != null) {
                                        msg3 = mState2.getMsg();
                                    }
                                    RecyclerView recyclerView2 = this.getMHolderContext().getRecyclerView();
                                    View itemView2 = this.getItemView();
                                    boolean z3 = z2;
                                    C571770MNw c571770MNwProvideBackgroundConfig2 = this.provideBackgroundConfig();
                                    bubbleSkinHelper2.getClass();
                                    BubbleSkinHelper.LJIIJJI(viewGroup7, i4, numValueOf4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, msg3, recyclerView2, itemView2, z3, c571770MNwProvideBackgroundConfig2, false);
                                }
                            }
                        }));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.rec164.RecallTextCellUI", "obista1", "java/lang/Throwable", ProfileManager.VERSION);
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
            }
        }
    }
}
