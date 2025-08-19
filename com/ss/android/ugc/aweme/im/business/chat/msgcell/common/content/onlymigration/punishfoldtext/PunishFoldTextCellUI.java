package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldtext;

import X.C05I4;
import X.C1743720vMt;
import X.C577270Mdm;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMfixFoldMsgTextUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class PunishFoldTextCellUI extends TextOnlyCellUI {
    public View contentcontainer;
    public final Runnable ensureFullShowTask = new Runnable() { // from class: X.0MD5
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = (RecyclerView) this.a.getItemView().getParent();
            if (recyclerView == null) {
                return;
            }
            int height = recyclerView.getHeight();
            int bottom = this.a.getItemView().getBottom() - height;
            if (height > 0 && bottom > 0) {
                recyclerView.scrollBy(0, bottom);
            }
        }
    };
    public View moreBtnTv;
    public boolean savedNotClickedMore;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public int textContainerResId() {
        return R.layout.__res_0x7f0d199f;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public int textViewResId() {
        return R.id.k8c;
    }

    public final void ensureFullShow() {
        TimonTransmit.android_view_View_removeCallbacks(getItemView(), this.ensureFullShowTask);
        TimonTransmit.android_view_View_postDelayed(getItemView(), this.ensureFullShowTask, 50L);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        View view = this.moreBtnTv;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, getOnLongClickListener());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k8b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.moreBtnTv = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.contentcontainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.moreBtnTv;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS26S0200000_13(view, this, 32));
        updateClickMoreStatus(true);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void resetItemViewLayoutParams(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (IMfixFoldMsgTextUI.LIZ()) {
            View view2 = this.moreBtnTv;
            View view3 = null;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
                view2 = null;
            }
            float f = 8;
            IMViewExtKt.LJI(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View view4 = this.contentcontainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentcontainer");
            } else {
                view3 = view4;
            }
            IMViewExtKt.LJI(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void setItemViewLayoutParams(int i) {
        if (IMfixFoldMsgTextUI.LIZ()) {
            View view = this.moreBtnTv;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
                view = null;
            }
            float f = 0;
            IMViewExtKt.LJI(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View view3 = this.moreBtnTv;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
                view3 = null;
            }
            IMViewExtKt.LJFF(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View view4 = this.contentcontainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentcontainer");
            } else {
                view2 = view4;
            }
            IMViewExtKt.LJI(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public final void updateClickMoreStatus(boolean z) {
        NoticeCellLogic noticeCellLogic;
        if (this.savedNotClickedMore == z) {
            return;
        }
        this.savedNotClickedMore = z;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (noticeCellLogic = (NoticeCellLogic) cellInteractLIZ.LJIJI(NoticeCellLogic.class)) != null) {
            noticeCellLogic.setBelowInfo(z);
        }
        View view = null;
        if (z) {
            View view2 = this.moreBtnTv;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            IMMsgTextView textView = getTextView();
            if (textView != null) {
                textView.setForceSingleLine(true);
            }
            IMMsgTextView textView2 = getTextView();
            if (textView2 != null) {
                textView2.setMaxWidthPx(DuxUnitExtensionKt.dp2px(80));
                return;
            }
            return;
        }
        View view3 = this.moreBtnTv;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
        } else {
            view = view3;
        }
        view.setVisibility(8);
        IMMsgTextView textView3 = getTextView();
        if (textView3 != null) {
            textView3.setForceSingleLine(false);
        }
        IMMsgTextView textView4 = getTextView();
        if (textView4 == null) {
            return;
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView4.setMaxWidthPx(C1743720vMt.LIZ(0, context, false));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public int getTextMaxWidth(int i, boolean z) {
        Message msg;
        if (IMfixFoldMsgTextUI.LIZ()) {
            TextOnlyState mState = getMState();
            if (mState != null && (msg = mState.getMsg()) != null) {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (C577270Mdm.LIZ(msg, context)) {
                    return DuxUnitExtensionKt.dp2px(80);
                }
                return super.getTextMaxWidth(i, z);
            }
            return super.getTextMaxWidth(i, z);
        }
        return super.getTextMaxWidth(i, z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void onBindState(TextOnlyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg = state.getMsg();
        if (msg == null) {
            return;
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        updateClickMoreStatus(C577270Mdm.LIZ(msg, context));
        super.onBindState(state, i, payloads);
    }
}
