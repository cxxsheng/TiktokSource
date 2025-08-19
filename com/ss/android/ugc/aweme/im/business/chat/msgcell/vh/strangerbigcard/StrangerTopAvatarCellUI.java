package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C05I4;
import X.C0FDZ;
import X.C1710880uVv;
import X.C2234501CQz;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StrangerTopAvatarCellUI extends AbsCellUI<StrangerTopAvatarState> {
    public AvatarImageView avatar;
    public DmtTextView nickName;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.me_;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.avatar = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bck);
        this.nickName = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.r_z_res_0x7f0a7873);
        StrangerTopAvatarState mState = getMState();
        if (mState != null) {
            int iLIZ = C0FDZ.LIZ(mState.getPaddingTop());
            if (parent instanceof LinearLayout) {
                IMViewExtKt.LJII(parent, iLIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19df, itemView, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19df, itemView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((StrangerTopAvatarState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(StrangerTopAvatarState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ImFrescoHelper.LIZ(this.avatar, state.getAvatar(), "ImFrescoHelper.bindAvatar1");
        DmtTextView dmtTextView = this.nickName;
        if (dmtTextView != null) {
            dmtTextView.setText(state.getNickName());
        }
        AvatarImageView avatarImageView = this.avatar;
        if (avatarImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS40S0100000_2(state, 2454));
        }
    }
}
