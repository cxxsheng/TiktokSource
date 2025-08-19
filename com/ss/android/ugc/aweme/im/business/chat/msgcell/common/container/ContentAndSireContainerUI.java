package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container;

import X.C0MNR;
import X.C0MW4;
import X.C1720520ulT;
import X.C1740710vI2;
import X.C1748140vU1;
import X.C571850MOe;
import X.C576020Mbl;
import X.InterfaceC581890MlE;
import android.content.Context;
import android.content.res.Resources;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImSireContentLongTabEventFix;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ContentAndSireContainerUI extends AbsContainerUI {
    public LinearLayout contentAndSireContainer;
    public FixWidthFrameLayout contentView;
    public View.OnLongClickListener longClickListenerDetector = new View.OnLongClickListener() { // from class: X.0BDg
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288730BDg.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(ViewOnLongClickListenerC288730BDg viewOnLongClickListenerC288730BDg, View view) {
            boolean zLJJJJJ;
            CellInteract cellInteract;
            String simpleName = null;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(viewOnLongClickListenerC288730BDg.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con.ContentAndSireContainerUI$longClickListenerDetector$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_container_ContentAndSireContainerUI$longClickListenerDetector$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            InterfaceC581890MlE interact = viewOnLongClickListenerC288730BDg.a.getInteract();
            if ((interact instanceof CellInteract) && (cellInteract = (CellInteract) interact) != null) {
                Intrinsics.checkNotNull(view);
                zLJJJJJ = cellInteract.LJJJJJ(view);
            } else {
                zLJJJJJ = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zLJJJJJ);
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };

    @Override // X.InterfaceC1710680uVb
    public int getContainerId() {
        return R.id.e3k;
    }

    public View getContainerView() {
        LinearLayout linearLayout = this.contentAndSireContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
            return null;
        }
        return linearLayout;
    }

    private final void bindAlignMergeXML(InterfaceC581890MlE interfaceC581890MlE) {
        int i;
        if (interfaceC581890MlE.LIZIZ()) {
            i = 8388613;
        } else {
            i = 8388611;
        }
        LinearLayout linearLayout = this.contentAndSireContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
            linearLayout = null;
        }
        updateViewHolderContentViewGravity(linearLayout, i);
    }

    private final void resetContent(InterfaceC581890MlE interfaceC581890MlE) {
        if (interfaceC581890MlE instanceof C0MW4) {
            resetTextContent((C0MW4) interfaceC581890MlE);
        } else if (interfaceC581890MlE instanceof C571850MOe) {
            resetGroupChainsContent((C571850MOe) interfaceC581890MlE);
        } else {
            if (!(interfaceC581890MlE instanceof C0MNR)) {
                return;
            }
            resetRecallCellContent((C0MNR) interfaceC581890MlE);
        }
    }

    private final void resetRecallCellContent(C0MNR c0mnr) {
        LinearLayout linearLayout = this.contentAndSireContainer;
        FixWidthFrameLayout fixWidthFrameLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(0);
        FixWidthFrameLayout fixWidthFrameLayout2 = this.contentView;
        if (fixWidthFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            fixWidthFrameLayout = fixWidthFrameLayout2;
        }
        ViewExtensionsKt.setEnable(fixWidthFrameLayout, false);
    }

    private final void mayaBlockClick(Message message) {
        DefaultFlavorService.LIZIZ().LJIJ();
        FixWidthFrameLayout fixWidthFrameLayout = this.contentView;
        if (fixWidthFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            fixWidthFrameLayout = null;
        }
        fixWidthFrameLayout.setShouldBlockTouch(false);
        FixWidthFrameLayout fixWidthFrameLayout2 = this.contentView;
        if (fixWidthFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            fixWidthFrameLayout2 = null;
        }
        fixWidthFrameLayout2.setRunOnBlockedTouch(null);
    }

    private final void resetGroupChainsContent(C571850MOe c571850MOe) {
        LinearLayout linearLayout = this.contentAndSireContainer;
        FixWidthFrameLayout fixWidthFrameLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(0);
        FixWidthFrameLayout fixWidthFrameLayout2 = this.contentView;
        if (fixWidthFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            fixWidthFrameLayout = fixWidthFrameLayout2;
        }
        ViewExtensionsKt.setEnable(fixWidthFrameLayout, !c571850MOe.LJJIL().isRecalled());
    }

    private final void resetTextContent(C0MW4 c0mw4) {
        LinearLayout linearLayout = this.contentAndSireContainer;
        FixWidthFrameLayout fixWidthFrameLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(0);
        FixWidthFrameLayout fixWidthFrameLayout2 = this.contentView;
        if (fixWidthFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            fixWidthFrameLayout = fixWidthFrameLayout2;
        }
        ViewExtensionsKt.setEnable(fixWidthFrameLayout, !c0mw4.LJJIL().isRecalled());
    }

    private final void setContentAndSireContainerBgIfNeed(InterfaceC581890MlE interfaceC581890MlE) {
        Message messageLIZLLL;
        FixWidthFrameLayout fixWidthFrameLayout = null;
        if (!interfaceC581890MlE.LJFF()) {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            InterfaceC581890MlE interact = getInteract();
            if (interact != null) {
                messageLIZLLL = interact.LIZLLL();
            } else {
                messageLIZLLL = null;
            }
            if (!ChatBubbleHelper.LIZIZ(messageLIZLLL)) {
                return;
            }
        }
        FixWidthFrameLayout fixWidthFrameLayout2 = this.contentView;
        if (fixWidthFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            fixWidthFrameLayout = fixWidthFrameLayout2;
        }
        fixWidthFrameLayout.setBackgroundResource(0);
    }

    private final void resetContentView(InterfaceC581890MlE interfaceC581890MlE) {
        Message messageLIZLLL;
        FixWidthFrameLayout fixWidthFrameLayout = null;
        if (interfaceC581890MlE.LJII(interfaceC581890MlE.isWallpaperFinalSet())) {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            InterfaceC581890MlE interact = getInteract();
            if (interact != null) {
                messageLIZLLL = interact.LIZLLL();
            } else {
                messageLIZLLL = null;
            }
            if (!ChatBubbleHelper.LIZIZ(messageLIZLLL)) {
                FixWidthFrameLayout fixWidthFrameLayout2 = this.contentView;
                if (fixWidthFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    fixWidthFrameLayout2 = null;
                }
                fixWidthFrameLayout2.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
            }
            String str = C1720520ulT.LIZ;
            FixWidthFrameLayout fixWidthFrameLayout3 = this.contentView;
            if (fixWidthFrameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                fixWidthFrameLayout = fixWidthFrameLayout3;
            }
            C1720520ulT.LIZJ(fixWidthFrameLayout);
            return;
        }
        FixWidthFrameLayout fixWidthFrameLayout4 = this.contentView;
        if (fixWidthFrameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            fixWidthFrameLayout = fixWidthFrameLayout4;
        }
        fixWidthFrameLayout.setBackgroundResource(0);
        View mContainerView = getMContainerView();
        if (mContainerView == null) {
            return;
        }
        mContainerView.setBackgroundResource(0);
    }

    private final void setContentMatchParentMergeXML(InterfaceC581890MlE interfaceC581890MlE) throws Resources.NotFoundException {
        ConstraintLayout.LayoutParams layoutParams;
        if (interfaceC581890MlE.LJIIIZ()) {
            FixWidthFrameLayout fixWidthFrameLayout = this.contentView;
            FixWidthFrameLayout fixWidthFrameLayout2 = null;
            if (fixWidthFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                fixWidthFrameLayout = null;
            }
            ViewGroup.LayoutParams layoutParams2 = fixWidthFrameLayout.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                int dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070646);
                ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                layoutParams.matchConstraintMaxWidth = dimensionPixelSize;
                layoutParams.matchConstraintDefaultWidth = 0;
                FixWidthFrameLayout fixWidthFrameLayout3 = this.contentView;
                if (fixWidthFrameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                } else {
                    fixWidthFrameLayout2 = fixWidthFrameLayout3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fixWidthFrameLayout2, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        setContentAndSireContainerBgIfNeed(state);
    }

    private final void updateViewHolderContentViewGravity(LinearLayout linearLayout, int i) {
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = i;
        } else {
            C576020Mbl.LIZ("contentView is not in LinearLayout! when updateContentViewGravity.");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public void onBeforeBind(InterfaceC581890MlE state, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(state, "state");
        bindAlignMergeXML(state);
        resetContentView(state);
        resetContent(state);
        setContentMatchParentMergeXML(state);
        mayaBlockClick(state.LIZLLL());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.AbsContainerUI
    public View onCreateView(Context context, ViewGroup parent) throws Throwable {
        LinearLayout linearLayout;
        FixWidthFrameLayout fixWidthFrameLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (ImCellUseOpt2Settings.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1978, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d197a, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.widget.LinearLayout");
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        }
        this.contentAndSireContainer = linearLayout;
        if (ImCellUseOpt2Settings.LIZ()) {
            LinearLayout linearLayout2 = this.contentAndSireContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
                linearLayout2 = null;
            }
            fixWidthFrameLayout = (FixWidthFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.c_b_res_0x7f0a1945);
        } else {
            LinearLayout linearLayout3 = this.contentAndSireContainer;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
                linearLayout3 = null;
            }
            fixWidthFrameLayout = (FixWidthFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.content);
        }
        Intrinsics.checkNotNull(fixWidthFrameLayout);
        this.contentView = fixWidthFrameLayout;
        Lazy lazy = ImSireContentLongTabEventFix.LIZ;
        if (((Boolean) ImSireContentLongTabEventFix.LIZ.getValue()).booleanValue()) {
            LinearLayout linearLayout4 = this.contentAndSireContainer;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
                linearLayout4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout4, this.longClickListenerDetector);
        }
        LinearLayout linearLayout5 = this.contentAndSireContainer;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAndSireContainer");
            return null;
        }
        return linearLayout5;
    }
}
