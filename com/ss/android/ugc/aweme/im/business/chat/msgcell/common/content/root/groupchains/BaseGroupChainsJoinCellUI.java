package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C05I4;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.crossplatform.HunterPosition;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.lang.reflect.GenericDeclaration;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes29.dex */
public abstract class BaseGroupChainsJoinCellUI extends AbsCellUI<GroupChainsJoinState> implements InterfaceC1702450uIK {
    public static void com_bytedance_dux_text_DuxTextView_fork_by_sceneContext_setId(DuxTextView duxTextView, int i) {
        duxTextView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.BaseGroupChainsJoinCellUI.onCreateView()");
    }

    public abstract boolean isSender();

    private final BaseGroupChainsJoinCellLogic<?> getGroupChainsCell() {
        GenericDeclaration genericDeclaration;
        if (isSender()) {
            genericDeclaration = GroupChainsJoinSenderCellLogic.class;
        } else {
            genericDeclaration = GroupChainsJoinReceiverCellLogic.class;
        }
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return (BaseGroupChainsJoinCellLogic) cellInteractLIZ.LJIJI(genericDeclaration);
        }
        return null;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(getMMyView().getId(), false, true, 2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        GroupChainsJoinState mState = getMState();
        if (mState != null && mState.getShow()) {
            PlatformAbility.LIZIZ.getHunter().LJ(HunterPosition.GROUP_CHAINS);
            BaseGroupChainsJoinCellLogic<?> groupChainsCell = getGroupChainsCell();
            if (groupChainsCell != null) {
                groupChainsCell.reportJoinShow();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        View mMyView = getMMyView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mMyView, new ACListenerS16S0200000_2(mMyView, this, 631));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setGravity(17);
        duxTextView.setBackgroundResource(R.drawable.im_bg_back_quick_reply_icon);
        duxTextView.setText(R.string.__res_0x7f1140b7);
        duxTextView.setTextSize(2, 14.0f);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
        com_bytedance_dux_text_DuxTextView_fork_by_sceneContext_setId(duxTextView, View.generateViewId());
        return duxTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupChainsJoinState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupChainsJoinState state, int i, List<? extends Object> payloads) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        View mMyView = getMMyView();
        if (state.isWallpaperSet()) {
            i2 = R.drawable.im_bg_back_quick_reply_icon_wallpaper;
        } else {
            i2 = R.drawable.im_bg_back_quick_reply_icon;
        }
        mMyView.setBackgroundResource(i2);
        ViewExtentionKt.LIZIZ(getMMyView(), state.getShow());
    }
}
