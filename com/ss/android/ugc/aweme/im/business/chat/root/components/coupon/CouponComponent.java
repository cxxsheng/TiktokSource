package com.ss.android.ugc.aweme.im.business.chat.root.components.coupon;

import X.C0FEA;
import X.C1717320ugJ;
import X.C1719490ujo;
import X.C1754050vdY;
import X.InterfaceC1719600ujz;
import Y.AObjectS165S0100000_28;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.ChatPopStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CouponComponent extends BaseImComponent implements Observer<InfoOtherResponse>, InterfaceC1719600ujz {
    public final GroupSessionInfo g;
    public final GroupChatPanelApiAdapter h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public int l;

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
    public final String LJII() {
        return C0FEA.LIZ(R.string.__res_0x7f113f35);
    }

    @Override // X.InterfaceC1719600ujz
    public final int getPriority() {
        return ChatPopStrategy.Coupon.getPriority();
    }

    @Override // X.InterfaceC1719600ujz
    public final void LJIIJJI() {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("key_last_show_fans_group_coupon_time", System.currentTimeMillis());
        C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
        int i = this.l + 1;
        this.l = i;
        c1754050vdYLJ2.LIZ.storeInt("key_show_fans_group_count", i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJJ(this);
        }
        ((LiveData) this.i.getValue()).postValue(0L);
        LiveData liveData = (LiveData) this.j.getValue();
        Boolean bool = Boolean.FALSE;
        liveData.setValue(bool);
        ((LiveData) this.k.getValue()).setValue(bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    @Override // X.InterfaceC1719600ujz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1717330ugK canShow() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = r8.g
            boolean r0 = r0.getShowCouponEntrance()
            r5 = 0
            if (r0 == 0) goto L8f
            java.util.Map<java.lang.String, X.0uMr> r0 = X.C1705250uMq.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r3 = r8.g
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r1 = r3.getGroupRole()
            com.bytedance.im.core.proto.GroupRole r0 = com.bytedance.im.core.proto.GroupRole.OWNER
            int r0 = r0.getValue()
            r7 = -1
            java.lang.String r2 = "IM_CHAT_MANAGER"
            if (r1 != r0) goto L71
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJLIIIJILLIZJL(r3)
            if (r0 == 0) goto L71
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "key_show_fans_group_count"
            int r6 = r1.getInt(r0, r5)
            r0 = 3
            if (r6 >= r0) goto L63
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "count is "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r3 = r0.LIZ
            java.lang.String r2 = "key_last_show_fans_group_coupon_time"
            r0 = 0
            long r0 = r3.getLong(r2, r0)
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L64
        L63:
            r6 = -1
        L64:
            r8.l = r6
            if (r6 == r7) goto L77
            X.0ugK r2 = new X.0ugK
            r1 = 1
            java.lang.String r0 = ""
            r2.<init>(r1, r0)
            return r2
        L71:
            java.lang.String r0 = "not fans Group owner"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r2, r0)
            goto L63
        L77:
            X.0ugK r2 = new X.0ugK
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cnt = "
            r1.append(r0)
            int r0 = r8.l
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r5, r0)
            return r2
        L8f:
            X.0ugK r1 = new X.0ugK
            java.lang.String r0 = "showCouponEntrance is false"
            r1.<init>(r5, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.components.coupon.CouponComponent.canShow():X.0ugK");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        C1719490ujo c1719490ujoLJIIZILJ;
        C1719490ujo c1719490ujoLJIIZILJ2;
        super.onCreate();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJI(this);
        }
        long j = 0;
        if (this.g.getGroupRole() == GroupRole.OWNER.getValue()) {
            GroupChatBusinessServiceLogic groupChatBusinessServiceLogic = this.h.LIZIZ;
            if (groupChatBusinessServiceLogic != null && (c1719490ujoLJIIZILJ2 = groupChatBusinessServiceLogic.LJIIZILJ()) != null) {
                c1719490ujoLJIIZILJ2.LJFF = 0L;
                c1719490ujoLJIIZILJ2.LJI = true;
            }
            ((LiveData) this.j.getValue()).observe(this, new AObjectS165S0100000_28(this, 78));
            ((LiveData) this.k.getValue()).observe(this, new AObjectS165S0100000_28(this, 79));
        } else {
            GroupChatPanelApiAdapter groupChatPanelApiAdapter = this.h;
            ConversationInfoServiceLogic conversationInfoServiceLogic = groupChatPanelApiAdapter.LIZJ;
            if (conversationInfoServiceLogic != null) {
                j = conversationInfoServiceLogic.e;
            }
            GroupChatBusinessServiceLogic groupChatBusinessServiceLogic2 = groupChatPanelApiAdapter.LIZIZ;
            if (groupChatBusinessServiceLogic2 != null && (c1719490ujoLJIIZILJ = groupChatBusinessServiceLogic2.LJIIZILJ()) != null) {
                c1719490ujoLJIIZILJ.LJFF = j;
                c1719490ujoLJIIZILJ.LJI = true;
            }
            ((LiveData) this.i.getValue()).observe(this, new AObjectS171S0100000_34(this, 93));
        }
        this.h.LIZ(this, this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Boolean boolLIZJ;
        Boolean boolLIZIZ;
        InfoOtherResponse infoOtherResponse = (InfoOtherResponse) obj;
        if (infoOtherResponse != null) {
            if (infoOtherResponse.status_code == 0 && infoOtherResponse.LJJLJLI() != null) {
                ((LiveData) this.i.getValue()).postValue(Long.valueOf(infoOtherResponse.LJLLI()));
                LiveData liveData = (LiveData) this.j.getValue();
                C1717320ugJ c1717320ugJLJJLJLI = infoOtherResponse.LJJLJLI();
                if (c1717320ugJLJJLJLI == null || (boolLIZJ = c1717320ugJLJJLJLI.LIZJ()) == null) {
                    boolLIZJ = Boolean.FALSE;
                }
                liveData.setValue(boolLIZJ);
                LiveData liveData2 = (LiveData) this.k.getValue();
                C1717320ugJ c1717320ugJLJJLJLI2 = infoOtherResponse.LJJLJLI();
                if (c1717320ugJLJJLJLI2 == null || (boolLIZIZ = c1717320ugJLJJLJLI2.LIZIZ()) == null) {
                    boolLIZIZ = Boolean.FALSE;
                }
                liveData2.setValue(boolLIZIZ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("coupon response ");
            sb.append(infoOtherResponse.LJJLJLI());
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    public CouponComponent(GroupSessionInfo groupSessionInfo, GroupChatPanelApiAdapter groupApiAdapter) {
        Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
        Intrinsics.checkNotNullParameter(groupApiAdapter, "groupApiAdapter");
        this.g = groupSessionInfo;
        this.h = groupApiAdapter;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(517));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(515));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(516));
        this.l = -1;
    }
}
