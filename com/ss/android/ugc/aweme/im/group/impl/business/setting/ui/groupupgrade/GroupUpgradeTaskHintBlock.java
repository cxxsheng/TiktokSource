package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade;

import X.AbstractC1832210xfc;
import X.AbstractC1832320xfn;
import X.C1832200xfb;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade.GroupUpgradeTaskHintBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.HintNotice;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupUpgradeTaskHintBlock extends AbstractC1832320xfn<GroupUpgradeTaskHintBlock> {
    public final String s;
    public GroupUpgradeInfoResponse u;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10632t = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 385));
    public final C1832200xfb v = new AbstractC1832210xfc<GroupUpgradeInfoResponse>() { // from class: X.0xfb
        {
            super(true);
        }

        @Override // X.AbstractC1832210xfc
        public final void LIZIZ(GroupUpgradeInfoResponse groupUpgradeInfoResponse) {
            HintNotice taskHintMsg;
            GroupUpgradeTaskHintBlock groupUpgradeTaskHintBlock = this.LIZIZ;
            groupUpgradeTaskHintBlock.u = groupUpgradeInfoResponse;
            groupUpgradeTaskHintBlock.LJJIIJ(0);
            GroupUpgradeTaskHintBlock groupUpgradeTaskHintBlock2 = this.LIZIZ;
            GroupUpgradeInfoResponse groupUpgradeInfoResponse2 = groupUpgradeTaskHintBlock2.u;
            if (groupUpgradeInfoResponse2 != null && (taskHintMsg = groupUpgradeInfoResponse2.getTaskHintMsg()) != null) {
                groupUpgradeTaskHintBlock2.LJJIIJ(0);
                DuxTextView duxTextView = (DuxTextView) groupUpgradeTaskHintBlock2.f10632t.getValue();
                String str = groupUpgradeTaskHintBlock2.s;
                if (str == null) {
                    str = "";
                }
                C1832380xft.LIZ(duxTextView, str, taskHintMsg);
                return;
            }
            groupUpgradeTaskHintBlock2.LJJIIJ(8);
        }
    };

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        LJIILLIIL().LJII("group_upgrade_info_response", this.v);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        LJJIIJ(8);
        LJIILLIIL().LJFF("group_upgrade_info_response", this.v);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xfb] */
    public GroupUpgradeTaskHintBlock(String str) {
        this.s = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1826, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
