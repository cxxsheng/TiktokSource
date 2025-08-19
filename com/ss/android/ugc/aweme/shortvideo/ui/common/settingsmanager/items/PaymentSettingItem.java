package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TAC;
import X.C0TB8;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C0TF3;
import X.C0TGO;
import X.C694510R5y;
import X.C718210Rzc;
import X.C745280T5f;
import X.C746990TBu;
import X.C747570TEa;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.model.ShortVideoPrivilegeInfo;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentEntranceShowUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PaymentSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PaymentSettingItem extends BasePublishButtonSettingItem<C0TAC> implements C0TAC {
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final C0TA9 LJIILLIIL;
    public final PaymentSettingItem LJIIZILJ;
    public final C745280T5f LJIJ;
    public final C0TF3 LJIJI;
    public final C694510R5y<Boolean> LJIJJ;

    @Override // X.C0TAC
    public final C694510R5y LIZJ() {
        return this.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        return LJJIJIIJI();
    }

    public final C0TEY LJJIJIIJI() {
        C747570TEa c747570TEa;
        int i;
        SubscribePrivilegeInfoData data;
        ShortVideoPrivilegeInfo shortVideoInfo;
        SubscribePrivilegeInfoResponse subscribePrivilegeInfoResponse = PaymentEntranceShowUtils.LIZ;
        if (subscribePrivilegeInfoResponse != null && (data = subscribePrivilegeInfoResponse.getData()) != null && (shortVideoInfo = data.getShortVideoInfo()) != null && shortVideoInfo.isVipOpen() && PaymentEntranceShowUtils.LIZJ()) {
            c747570TEa = new C747570TEa(R.string.__res_0x7f116614);
        } else {
            c747570TEa = new C747570TEa(R.string.__res_0x7f116615);
        }
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a44);
        C0TEZ c0tez = new C0TEZ(c747570TEa, null, 6);
        if (LJJIJIL(this.LIZ)) {
            if (this.LIZ.getBusinessType().LIZIZ) {
                i = R.string.__res_0x7f116617;
            } else {
                i = R.string.__res_0x7f1164b7;
            }
        } else {
            i = R.string.__res_0x7f1114a8;
        }
        return new C0TEY(c746990TBu, c0tez, new C0TEZ(new C747570TEa(i), null, 6), c747570TEa);
    }

    public static boolean LJJIJIIJIL(PublishData publishData) {
        if (publishData.getPublishModel().getCoCreatorModel() != null && (!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIL(PublishData publishData) {
        PaymentReeditData paymentReeditData;
        if (publishData.getBusinessType().LIZIZ) {
            ReeditData reeditData = publishData.getReeditData();
            if (reeditData != null && (paymentReeditData = reeditData.e) != null && paymentReeditData.isPaidVideo() && !LJJIJIIJIL(this.LIZ)) {
                return true;
            }
            return false;
        }
        ChargeContentModel chargeInfo = publishData.getPublishModel().getChargeInfo();
        if (chargeInfo != null && ChargeContentModelExtKt.isPaidToWatchEnabled(chargeInfo) && !LJJIJIIJIL(this.LIZ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0T5f] */
    public PaymentSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 265));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 264));
        this.LJIILLIIL = new C0TA9(PublishSettingName.PAYMENT, new C0TB8() { // from class: X.0TBT
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIIZILJ = this;
        this.LJIJ = new SettingUseDataMonitor() { // from class: X.0T5f
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                PaymentSettingItem paymentSettingItem = this.LIZLLL;
                return paymentSettingItem.LJJIJIL(paymentSettingItem.LIZ);
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                PaymentSettingItem paymentSettingItem = this.LIZLLL;
                return TuplesKt.to(Boolean.valueOf(paymentSettingItem.LJJIJIL(paymentSettingItem.LIZ)), null);
            }
        };
        this.LJIJI = new C0TF3("PaymentSettingItem");
        this.LJIJJ = new C694510R5y<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0TBZ] */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.0TBW] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(com.bytedance.als.LogicComponent r25) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PaymentSettingItem.LJJ(com.bytedance.als.LogicComponent):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZI(DisplayPosition position, int i) {
        Intrinsics.checkNotNullParameter(position, "position");
        C0TF3 c0tf3 = this.LJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemClicked, position = ");
        sb.append(position.getUniqueName());
        sb.append(", isReeditMode = ");
        sb.append(this.LIZ.getBusinessType().LIZIZ);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("allow_play_click", new ALambdaS902S0100000_18(this, 350));
        PaymentReeditData paymentReeditData = null;
        if (LJJIJIIJIL(this.LIZ)) {
            this.LIZ.getPublishModel().setChargeInfo(null);
            CreativeStyleToastFactory.LJ(this.LIZIZ.getActivity(), R.string.__res_0x7f116675, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else {
            if (this.LIZ.getBusinessType().LIZIZ) {
                this.LJIJI.LIZJ("onItemClicked, start openReeditPayment");
                C0TGO c0tgo = (C0TGO) this.LJIILJJIL.getValue();
                ReeditData reeditData = this.LIZ.getReeditData();
                if (reeditData != null) {
                    paymentReeditData = reeditData.e;
                }
                c0tgo.LIZLLL(paymentReeditData, C718210Rzc.LIZ(this.LIZ), (HashMap) this.LJIILL.getValue());
                return;
            }
            this.LJIJI.LIZJ("onItemClicked, start checkoutOpenPayment");
            ((C0TGO) this.LJIILJJIL.getValue()).LIZ(C718210Rzc.LIZ(this.LIZ), (HashMap) this.LJIILL.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem, com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        CreativeMonitorExperiment.LJII("allow_play_show", new ALambdaS902S0100000_18(this, 349));
        return super.LJJI(containerLifecycleOwner, position, i);
    }
}
