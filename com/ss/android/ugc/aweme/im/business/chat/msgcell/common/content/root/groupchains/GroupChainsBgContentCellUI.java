package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C05I4;
import X.C0MYS;
import X.C1722340uoP;
import X.InterfaceC1702450uIK;
import android.content.Context;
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
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupBGCellState;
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
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class GroupChainsBgContentCellUI extends AbsCellUI<GroupBGCellState> implements InterfaceC1702450uIK {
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
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupBGCellState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupBGCellState) r0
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsBgContentCellUI.provideBackgroundConfig():X.0MNw");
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
        onBindState((GroupBGCellState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupBGCellState state, int i, List<? extends Object> payloads) {
        Object parent;
        ViewParent parent2;
        final ViewGroup viewGroup;
        ViewParent parent3;
        final ViewGroup viewGroup2;
        Object objCreateFailure;
        boolean z;
        final Integer numValueOf;
        ViewGroup viewGroup3;
        View view;
        View containerView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg = state.getMsg();
        Message msg2 = null;
        if (msg != null) {
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
            if (this.dynamicGradientDrawable != null && msg.isSelf()) {
                if (!IMChatThemeEntranceSettings.LIZ()) {
                    ImImageView imImageView = this.bgContentView;
                    if (imImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bgContentView");
                        imImageView = null;
                    }
                    imImageView.setBackground(this.dynamicGradientDrawable);
                }
            } else if (state.getSupportCreatorMsgHighLight()) {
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
            final int containerId = getContainerId();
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
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, containerId);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    parent3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                } else {
                    parent3 = null;
                }
                if ((parent3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent3) != null) {
                    this.bubbleContainerSet.add(viewGroup2);
                    for (ViewGroup viewGroup4 : this.bubbleContainerSet) {
                        BubbleSkinHelper.LIZ.getClass();
                        BubbleSkinHelper.LJII(viewGroup4);
                    }
                    if (!Intrinsics.areEqual(viewGroup2, viewGroup)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, containerId);
                        while (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewGroup)) {
                            Object parent4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                            if (parent4 instanceof View) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = (View) parent4;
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
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, containerId);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight());
                        } else {
                            numValueOf = null;
                        }
                        BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
                        Integer numValueOf2 = Integer.valueOf(containerId);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e4w);
                        GroupBGCellState mState = getMState();
                        if (mState != null) {
                            msg2 = mState.getMsg();
                        }
                        RecyclerView recyclerView = getMHolderContext().getRecyclerView();
                        View itemView = getItemView();
                        bubbleSkinHelper.getClass();
                        BubbleSkinHelper.LJIIJJI(viewGroup2, containerId, numValueOf2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, msg2, recyclerView, itemView, z, null, false);
                        final boolean z2 = z;
                        objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0MNJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Integer numValueOf3;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                ViewGroup viewGroup5 = viewGroup2;
                                Message msg3 = null;
                                if ((viewGroup5 instanceof ViewGroup) && viewGroup5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, containerId)) != null) {
                                    numValueOf3 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getHeight());
                                } else {
                                    numValueOf3 = null;
                                }
                                if (!Intrinsics.areEqual(numValueOf3, numValueOf)) {
                                    BubbleSkinHelper bubbleSkinHelper2 = BubbleSkinHelper.LIZ;
                                    ViewGroup viewGroup6 = viewGroup2;
                                    int i2 = containerId;
                                    Integer numValueOf4 = Integer.valueOf(i2);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e4w);
                                    GroupBGCellState mState2 = this.getMState();
                                    if (mState2 != null) {
                                        msg3 = mState2.getMsg();
                                    }
                                    RecyclerView recyclerView2 = this.getMHolderContext().getRecyclerView();
                                    View itemView2 = this.getItemView();
                                    boolean z3 = z2;
                                    C571770MNw c571770MNwProvideBackgroundConfig = this.provideBackgroundConfig();
                                    bubbleSkinHelper2.getClass();
                                    BubbleSkinHelper.LJIIJJI(viewGroup6, i2, numValueOf4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, msg3, recyclerView2, itemView2, z3, c571770MNwProvideBackgroundConfig, false);
                                }
                            }
                        }));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.gro68.GroupChainsBgContentCellUI", "obista1", "java/lang/Throwable", ProfileManager.VERSION);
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
