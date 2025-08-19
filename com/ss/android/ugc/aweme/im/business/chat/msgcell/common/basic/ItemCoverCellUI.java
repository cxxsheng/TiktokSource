package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ItemCoverCellUI extends AbsCellUI<ItemCoverState> {
    public View selectMsgClickAreaView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.og6;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        View view = this.selectMsgClickAreaView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMsgClickAreaView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2399));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View view = new View(context);
        this.selectMsgClickAreaView = view;
        return view;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ItemCoverState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ItemCoverState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        View view = null;
        if (state.getShow()) {
            if (state.getBackgroundResId() != null) {
                View view2 = this.selectMsgClickAreaView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectMsgClickAreaView");
                    view2 = null;
                }
                view2.setBackgroundColor(state.getBackgroundResId().intValue());
            } else {
                View view3 = this.selectMsgClickAreaView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectMsgClickAreaView");
                    view3 = null;
                }
                view3.setBackgroundColor(0);
            }
            View view4 = this.selectMsgClickAreaView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectMsgClickAreaView");
            } else {
                view = view4;
            }
            view.setVisibility(0);
            return;
        }
        View view5 = this.selectMsgClickAreaView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMsgClickAreaView");
        } else {
            view = view5;
        }
        view.setVisibility(8);
    }
}
