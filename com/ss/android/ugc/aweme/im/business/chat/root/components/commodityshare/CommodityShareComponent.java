package com.ss.android.ugc.aweme.im.business.chat.root.components.commodityshare;

import X.C0FEA;
import X.C1717350ugM;
import X.C1717400ugR;
import X.C1754050vdY;
import X.InterfaceC1719600ujz;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.ChatPopStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CommodityShareComponent extends BaseImComponent implements Observer<InfoOtherResponse>, InterfaceC1719600ujz {
    public final GroupSessionInfo g;
    public final GroupChatPanelApiAdapter h;
    public final Lazy i;
    public int j;

    @Override // X.InterfaceC1719600ujz
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1719600ujz
    public final AnchorType LIZLLL() {
        return AnchorType.MoreView;
    }

    @Override // X.InterfaceC1719600ujz
    public final int getPriority() {
        return ChatPopStrategy.ShareCommodity.getPriority();
    }

    @Override // X.InterfaceC1719600ujz
    public final String LJII() {
        if (this.g.getShowWindowShareEntrance()) {
            return C0FEA.LIZ(R.string.__res_0x7f113f81);
        }
        return C0FEA.LIZ(R.string.__res_0x7f113f33);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJJ(this);
        }
    }

    @Override // X.InterfaceC1719600ujz
    public final void LJIIJJI() {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("key_last_show_commotidy_share_bubble_time", System.currentTimeMillis());
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        int i = this.j + 1;
        this.j = i;
        c1754050vdYLJ2.LIZ.storeInt("key_show_commodity_share_count", i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJI(this);
        }
        ((LiveData) this.i.getValue()).observe(this, new AObjectS171S0100000_34(this, 92));
        this.h.LIZ(this, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    @Override // X.InterfaceC1719600ujz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1717330ugK canShow() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = r8.g
            boolean r0 = r0.getShowCommodityShareEntrance()
            r5 = 0
            if (r0 == 0) goto L74
            java.util.Map<java.lang.String, X.0uMr> r0 = X.C1705250uMq.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r2 = r8.g
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r1 = r2.getGroupRole()
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r0 = r0.getValue()
            r7 = -1
            if (r1 != r0) goto L4e
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJLIIIIJ(r2)
            if (r0 == 0) goto L4e
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "key_show_commodity_share_count"
            int r6 = r1.getInt(r0, r5)
            r0 = 2
            if (r6 >= r0) goto L4e
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r3 = r0.LIZ
            java.lang.String r2 = "key_last_show_commotidy_share_bubble_time"
            r0 = 0
            long r0 = r3.getLong(r2, r0)
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4f
        L4e:
            r6 = -1
        L4f:
            r8.j = r6
            if (r6 == r7) goto L5c
            X.0ugK r2 = new X.0ugK
            r1 = 1
            java.lang.String r0 = ""
            r2.<init>(r1, r0)
            return r2
        L5c:
            X.0ugK r2 = new X.0ugK
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cnt = "
            r1.append(r0)
            int r0 = r8.j
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r5, r0)
            return r2
        L74:
            X.0ugK r1 = new X.0ugK
            java.lang.String r0 = "showCommodityShareEntrance is false"
            r1.<init>(r5, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.components.commodityshare.CommodityShareComponent.canShow():X.0ugK");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        InfoOtherResponse infoOtherResponse = (InfoOtherResponse) obj;
        if (infoOtherResponse != null) {
            C1717350ugM c1717350ugMLJJLIIIJLLLLLLLZ = infoOtherResponse.LJJLIIIJLLLLLLLZ();
            if (c1717350ugMLJJLIIIJLLLLLLLZ != null && this.g.getGroupRole() == GroupRole.OWNER.getValue()) {
                GroupSessionInfo groupSessionInfo = this.g;
                Boolean boolLIZJ = c1717350ugMLJJLIIIJLLLLLLLZ.LIZJ();
                boolean zBooleanValue3 = false;
                if (boolLIZJ != null) {
                    zBooleanValue = boolLIZJ.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                groupSessionInfo.setShowWindowShareEntrance(zBooleanValue);
                GroupSessionInfo groupSessionInfo2 = this.g;
                Boolean boolLIZIZ = c1717350ugMLJJLIIIJLLLLLLLZ.LIZIZ();
                if (boolLIZIZ != null) {
                    zBooleanValue2 = boolLIZIZ.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                groupSessionInfo2.setShowCommodityShareEntrance(zBooleanValue2);
                GroupSessionInfo groupSessionInfo3 = this.g;
                Boolean boolLIZ = c1717350ugMLJJLIIIJLLLLLLLZ.LIZ();
                if (boolLIZ != null) {
                    zBooleanValue3 = boolLIZ.booleanValue();
                }
                groupSessionInfo3.setReachCommodityShareFreq(zBooleanValue3);
            }
            C1717400ugR c1717400ugRLJLLILLLL = infoOtherResponse.LJLLILLLL();
            if (c1717400ugRLJLLILLLL != null) {
                LiveData liveData = (LiveData) this.i.getValue();
                long jLIZ = c1717400ugRLJLLILLLL.LIZ();
                if (jLIZ == null) {
                    jLIZ = 0L;
                }
                liveData.setValue(jLIZ);
            }
        }
    }

    public CommodityShareComponent(GroupSessionInfo groupSessionInfo, GroupChatPanelApiAdapter chatPanelApiAdapter) {
        Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
        Intrinsics.checkNotNullParameter(chatPanelApiAdapter, "chatPanelApiAdapter");
        this.g = groupSessionInfo;
        this.h = chatPanelApiAdapter;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.j = -1;
    }
}
