package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.AbstractC576280McB;
import X.C05I4;
import X.C0MN9;
import X.C571770MNw;
import X.C576020Mbl;
import X.C576160Mbz;
import X.C576290McC;
import X.C576300McD;
import X.C576320McF;
import X.C581270MkE;
import X.InterfaceC576170Mc0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.SelfDressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class RefCellUI extends AbsCellUI<RefState> implements InterfaceC576170Mc0 {
    public C576320McF mStub;
    public C576290McC sireHolder;
    public ViewStub viewstub;

    @Override // X.InterfaceC576170Mc0
    public void bindExtraMentionTips(String str, float f) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.yf__res_0x7f0a9fc4;
    }

    @Override // X.InterfaceC576170Mc0
    public View getContentAndSireContainer() {
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public void onDeliverEvent(MotionEvent motionEvent) {
    }

    @Override // X.InterfaceC576170Mc0
    public View provideAllContentWallpaperMaskView() {
        return null;
    }

    public View provideTextBgContainer() {
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public View provideTextContentContainer() {
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public Drawable provideTextDyDrawableBgIfNeed() {
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public View provideTextWallpaperMaskView() {
        return null;
    }

    public void reBindSireCell() {
    }

    @Override // X.InterfaceC576170Mc0
    public View getContentView() {
        return getMHolderContext().getContentView();
    }

    @Override // X.InterfaceC576170Mc0
    public Message getCurrentMsg() {
        RefState mState = getMState();
        if (mState != null) {
            return mState.getMsg();
        }
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public boolean getHighLight() {
        RefState mState = getMState();
        if (mState != null) {
            return mState.isHighLight();
        }
        return false;
    }

    @Override // X.InterfaceC576170Mc0
    public LifecycleOwner getLifecycleOwnerInSire() {
        return getMHolderContext().getLifecycleOwner();
    }

    public final C576290McC getSireHolder() {
        C576290McC c576290McC = this.sireHolder;
        if (c576290McC != null) {
            return c576290McC;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sireHolder");
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public boolean isMsgSender() {
        RefState mState = getMState();
        if (mState != null) {
            return mState.isSender();
        }
        return false;
    }

    @Override // X.InterfaceC576170Mc0, X.C08VK
    public boolean isWallpaperFinalSet() {
        RefState mState = getMState();
        if (mState != null) {
            return mState.isWallpaperSet();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC576280McB abstractC576280McB = getSireHolder().LJII;
        if (abstractC576280McB != null) {
            abstractC576280McB.LJIIIIZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC576280McB abstractC576280McB = getSireHolder().LJII;
        if (abstractC576280McB != null) {
            abstractC576280McB.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        getSireHolder().LIZJ();
    }

    @Override // X.InterfaceC576170Mc0
    public C581270MkE styleConfigOverlay() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.styleConfigOverlay();
        }
        return null;
    }

    @Override // X.InterfaceC576170Mc0
    public SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(RefCellLogic.class)) != null) {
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

    private final Integer getMaxWidth() {
        boolean z;
        boolean z2;
        int iRoundToInt;
        View containerView;
        View containerView2;
        Message msg;
        RefState mState = getMState();
        int measuredWidth = 0;
        if (mState != null && mState.isLimitedWidth()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            RefState mState2 = getMState();
            if (mState2 != null && (msg = mState2.getMsg()) != null && msg.isSelf()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                SelfDressUpCellUI selfDressUpCellUI = (SelfDressUpCellUI) getMHolderContext().LIZJ(SelfDressUpCellUI.class);
                if (selfDressUpCellUI != null && (containerView2 = selfDressUpCellUI.getContainerView()) != null) {
                    measuredWidth = containerView2.getMeasuredWidth();
                }
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                DressUpCellUI dressUpCellUI = (DressUpCellUI) getMHolderContext().LIZJ(DressUpCellUI.class);
                if (dressUpCellUI != null && (containerView = dressUpCellUI.getContainerView()) != null) {
                    measuredWidth = containerView.getMeasuredWidth();
                }
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            int i = measuredWidth + iRoundToInt;
            TextOnlyCellUI textOnlyCellUI = (TextOnlyCellUI) getMHolderContext().LIZJ(TextOnlyCellUI.class);
            if (textOnlyCellUI == null) {
                return null;
            }
            return Integer.valueOf(textOnlyCellUI.getTextMaxWidth(i, true));
        }
        TextOnlyCellUI textOnlyCellUI2 = (TextOnlyCellUI) getMHolderContext().LIZJ(TextOnlyCellUI.class);
        if (textOnlyCellUI2 == null) {
            return null;
        }
        return Integer.valueOf(TextOnlyCellUI.getTextMaxWidth$default(textOnlyCellUI2, 0, false, 3, null));
    }

    public final void setSireHolder(C576290McC c576290McC) {
        Intrinsics.checkNotNullParameter(c576290McC, "<set-?>");
        this.sireHolder = c576290McC;
    }

    @Override // X.InterfaceC576170Mc0
    public boolean doubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            cellInteractLIZ.LJJIIZI(e);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC576170Mc0
    public boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJLL(v);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewStub viewStub = this.viewstub;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewstub");
            viewStub = null;
        }
        C576320McF c576320McF = new C576320McF(viewStub, null);
        this.mStub = c576320McF;
        setSireHolder(new C576290McC(c576320McF, this));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewstub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d19d7);
        ViewStub viewStub2 = this.viewstub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewstub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((RefState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(RefState state, int i, List<? extends Object> payloads) {
        Context context;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        RefMsgHint refHint = state.getRefHint();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        C576320McF c576320McF = null;
        if (refHint == null) {
            C576320McF c576320McF2 = this.mStub;
            if (c576320McF2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStub");
            } else {
                c576320McF = c576320McF2;
            }
            c576320McF.setVisibility(8);
            return;
        }
        if (state.getMsg() == null) {
            return;
        }
        C576290McC sireHolder = getSireHolder();
        Message message = state.getMsg();
        Integer maxWidth = getMaxWidth();
        sireHolder.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            sireHolder.LIZ.setVisibility(0);
            sireHolder.LJIIIIZZ = true;
            if (sireHolder.LIZLLL == null) {
                sireHolder.LIZLLL = (ViewGroup) sireHolder.LIZ.LIZJ(R.id.vty);
            }
            if (sireHolder.LJ == null) {
                sireHolder.LJ = (View) sireHolder.LIZ.LIZJ(R.id.vtz);
            }
            if (sireHolder.LJFF == null) {
                sireHolder.LJFF = (View) sireHolder.LIZ.LIZJ(R.id.vt1);
            }
            if (sireHolder.LIZJ == null) {
                View parentView = sireHolder.LIZ.getParentView();
                if (parentView != null) {
                    context = parentView.getContext();
                } else {
                    context = null;
                }
                Intrinsics.checkNotNull(context);
                sireHolder.LIZJ = context;
            }
            Context context2 = sireHolder.LIZJ;
            if (context2 != null) {
            }
            if (sireHolder.LJI == null) {
                Context context3 = sireHolder.LIZJ;
                Intrinsics.checkNotNull(context3);
                sireHolder.LJI = new C576300McD(context3);
            }
            C576300McD c576300McD = sireHolder.LJI;
            if (c576300McD == null) {
                return;
            }
            ViewGroup viewGroup = sireHolder.LIZLLL;
            Intrinsics.checkNotNull(viewGroup);
            AbstractC576280McB abstractC576280McBLIZ = c576300McD.LIZ(refHint, viewGroup, sireHolder.LJII);
            sireHolder.LJII = abstractC576280McBLIZ;
            boolean zIsMsgSender = sireHolder.LIZIZ.isMsgSender();
            ViewGroup parentView2 = sireHolder.LIZLLL;
            Intrinsics.checkNotNull(parentView2);
            Intrinsics.checkNotNullParameter(parentView2, "parentView");
            abstractC576280McBLIZ.c = parentView2;
            InterfaceC576170Mc0 sireContext = sireHolder.LIZIZ;
            Intrinsics.checkNotNullParameter(sireContext, "sireContext");
            abstractC576280McBLIZ.e = sireContext;
            abstractC576280McBLIZ.LIZ(refHint, null);
            sireHolder.LJFF(abstractC576280McBLIZ);
            sireHolder.LIZLLL(abstractC576280McBLIZ, zIsMsgSender);
            sireHolder.LJ(abstractC576280McBLIZ, zIsMsgSender);
            C576160Mbz.LJ(sireHolder.LIZIZ, abstractC576280McBLIZ.LJIJI(zIsMsgSender));
            C571770MNw c571770MNwLJIIL = abstractC576280McBLIZ.LJIIL();
            if (c571770MNwLJIIL != null) {
                View view = abstractC576280McBLIZ.d;
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, c571770MNwLJIIL.LIZ);
                }
                C0MN9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c571770MNwLJIIL.LIZIZ, c571770MNwLJIIL.LIZJ, message);
            }
            abstractC576280McBLIZ.LJIILLIIL(state.getShowMsgBubble());
            abstractC576280McBLIZ.LJIIZILJ(Boolean.valueOf(state.isLimitedWidth()), maxWidth);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.co.sir1", "bin5", "java/lang/Exception", ProfileManager.VERSION);
            sireHolder.LIZ.setVisibility(8);
            sireHolder.LJIIIIZZ = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SireCellHolder: hide sire e->");
            sb.append(e.getMessage());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            C576020Mbl.LIZ(message2);
        }
    }
}
