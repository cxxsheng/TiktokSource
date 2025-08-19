package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1707880uR5;
import X.C1710880uVv;
import X.C1740710vI2;
import X.C2234501CQz;
import X.C581250MkC;
import X.C581450MkW;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class NoticeCellUI extends AbsCellUI<NoticeState> {
    public DmtTextView mBelowMsgNoticeTv;
    public DmtTextView mNoticeTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.b_e_res_0x7f0a12ac;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImThreadManager.LIZLLL().scheduleDirect(new Runnable() { // from class: X.0Mjz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NoticeCellLogic noticeCellLogic;
                CellInteract cellInteractLIZ = this.a.getMHolderContext().LIZ();
                if (cellInteractLIZ != null && (noticeCellLogic = (NoticeCellLogic) cellInteractLIZ.LJIJI(NoticeCellLogic.class)) != null) {
                    noticeCellLogic.reportSpanShow();
                }
            }
        }, 800L, TimeUnit.MILLISECONDS);
    }

    private final void adaptNoticeWallpaperBG() {
        DmtTextView dmtTextView = this.mNoticeTv;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            dmtTextView = null;
        }
        ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = UnitUtils.dp2px(40.0d);
        marginLayoutParams.rightMargin = UnitUtils.dp2px(40.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
        int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 10.0f);
        dmtTextView.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
    }

    private final void setTipsForModify() {
        C581250MkC smartAssistantTipsData;
        NoticeState mState = getMState();
        DmtTextView dmtTextView = null;
        if (mState != null && (smartAssistantTipsData = mState.getSmartAssistantTipsData()) != null) {
            DmtTextView dmtTextView2 = this.mNoticeTv;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
                dmtTextView2 = null;
            }
            C1707880uR5.LJFF(dmtTextView2);
            DmtTextView dmtTextView3 = this.mNoticeTv;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            } else {
                dmtTextView = dmtTextView3;
            }
            C581450MkW.LIZIZ(dmtTextView, smartAssistantTipsData.LIZ, smartAssistantTipsData.LIZIZ, smartAssistantTipsData.LIZJ, smartAssistantTipsData.LIZLLL, smartAssistantTipsData.LJ, smartAssistantTipsData.LJFF);
            return;
        }
        DmtTextView dmtTextView4 = this.mNoticeTv;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
        } else {
            dmtTextView = dmtTextView4;
        }
        C1707880uR5.LIZLLL(dmtTextView);
    }

    private final void modifyNoticeTextColor(NoticeState noticeState) {
        boolean z = false;
        DmtTextView dmtTextView = null;
        if (noticeState.isWallpaperSet()) {
            DmtTextView dmtTextView2 = this.mNoticeTv;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
                dmtTextView2 = null;
            }
            dmtTextView2.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
            DmtTextView dmtTextView3 = this.mNoticeTv;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            } else {
                dmtTextView = dmtTextView3;
            }
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
                z = true;
            }
            MessageViewHelper.LJIILL(getItemView().getContext(), dmtTextView, z);
            return;
        }
        DmtTextView dmtTextView4 = this.mNoticeTv;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            dmtTextView4 = null;
        }
        dmtTextView4.setBackgroundResource(0);
        DmtTextView dmtTextView5 = this.mNoticeTv;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            dmtTextView5 = null;
        }
        DmtTextView dmtTextView6 = this.mNoticeTv;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
        } else {
            dmtTextView = dmtTextView6;
        }
        dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060198));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.sdh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mNoticeTv = dmtTextView;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            dmtTextView = null;
        }
        dmtTextView.setMovementMethod(LinkMovementMethod.getInstance());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bvo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mBelowMsgNoticeTv = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DmtTextView dmtTextView3 = this.mNoticeTv;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setTextSize(1, 12.0f);
    }

    private final void setNoticeTvMarginAndPadding(int i, int i2) {
        DmtTextView dmtTextView = this.mNoticeTv;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            dmtTextView = null;
        }
        IMViewExtKt.setTopMargin(dmtTextView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        DmtTextView dmtTextView3 = this.mNoticeTv;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        IMViewExtKt.setBottomMargin(dmtTextView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1af8, itemView, false, -1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1af8, itemView, false);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = -2;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((NoticeState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState r20, int r21, java.util.List<? extends java.lang.Object> r22) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState, int, java.util.List):void");
    }

    private final void setGroupNotice(String str, String str2, GroupNoticeContent groupNoticeContent, int i, String str3, int i2) {
        Context context = getItemView().getContext();
        DmtTextView dmtTextView = this.mNoticeTv;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNoticeTv");
            dmtTextView = null;
        }
        MessageViewHelper.LJIIL(context, dmtTextView, str, str2, groupNoticeContent, i, str3, i2);
    }
}
