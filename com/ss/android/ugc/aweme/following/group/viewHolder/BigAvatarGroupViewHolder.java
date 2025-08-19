package com.ss.android.ugc.aweme.following.group.viewHolder;

import X.C851060XKb;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BigAvatarGroupViewHolder extends RecyclerView.ViewHolder {
    public final String a;
    public final String b;
    public final TextView c;
    public final TextView d;
    public final RecyclerView e;
    public FollowGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigAvatarGroupViewHolder(View view, String groupType, String secUserId) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.a = groupType;
        this.b = secUserId;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hyd);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_u);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpe);
        this.e = recyclerView;
        recyclerView.setAdapter(new C851060XKb(groupType, secUserId));
        final Context context = view.getContext();
        recyclerView.setLayoutManager(new WrapGridLayoutManager(context) { // from class: com.ss.android.ugc.aweme.following.group.viewHolder.BigAvatarGroupViewHolder$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        final int iDp2px = UnitUtils.dp2px(14.0d) / 6;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iDp2px) { // from class: X.05XA
            public final int a;

            {
                this.a = iDp2px;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.left = this.a * parent.getChildAdapterPosition(view2);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS57S0100000_20(this, 113));
    }
}
