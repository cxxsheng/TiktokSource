package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.AbstractC1754990vf4;
import X.C0FQ7;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754720ved;
import X.C1854550yFe;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes29.dex */
public class SingleChatMuteBlock extends CommonSettingSwitchBlock {
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatMuteBlock$bindItemView$1(this, null), 3, null);
    }

    public SingleChatMuteBlock() {
        super(new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113cc6), null, 0, 62));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 688));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJI() {
        /*
            r7 = this;
            r5 = 0
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService.createIIMInternalServicebyMonsterPlugin(r5)
            boolean r0 = r0.isImReduction()
            java.lang.String r6 = "chat_conversation"
            r4 = 1
            r3 = 0
            if (r0 != 0) goto L29
            X.0xfd r0 = r7.LJIILLIIL()
            java.util.concurrent.ConcurrentHashMap<java.lang.Object, java.lang.Object> r0 = r0.LIZ
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L96
            boolean r0 = r1 instanceof com.bytedance.im.core.model.Conversation
            if (r0 == 0) goto L96
        L1f:
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1
            if (r1 == 0) goto L94
            boolean r0 = r1.isStranger()
            if (r0 != r4) goto L94
        L29:
            r0 = 8
        L2b:
            r7.LJJIIJ(r0)
            androidx.appcompat.widget.SwitchCompat r2 = r7.LJJIJL()
            X.0xfd r0 = r7.LJIILLIIL()
            java.util.concurrent.ConcurrentHashMap<java.lang.Object, java.lang.Object> r0 = r0.LIZ
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L43
            boolean r0 = r1 instanceof com.bytedance.im.core.model.Conversation
            if (r0 == 0) goto L43
            r3 = r1
        L43:
            com.bytedance.im.core.model.Conversation r3 = (com.bytedance.im.core.model.Conversation) r3
            if (r3 == 0) goto L4e
            boolean r0 = r3.isMute()
            if (r0 != r4) goto L4e
            r5 = 1
        L4e:
            r2.setChecked(r5)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting.LIZ()
            if (r0 == 0) goto L98
            android.view.View r2 = r7.LJIILJJIL()
            androidx.appcompat.widget.SwitchCompat r0 = r7.LJJIJL()
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L7e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            X.0FQ7 r0 = r7.s
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = "已开启"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L7a:
            X.C1435805cv.LIZIZ(r2, r0)
            return
        L7e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            X.0FQ7 r0 = r7.s
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = "已关闭"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L7a
        L94:
            r0 = 0
            goto L2b
        L96:
            r1 = r3
            goto L1f
        L98:
            android.view.View r2 = r7.LJIILJJIL()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.bytedance.dux.text.DuxTextView r0 = r7.LJJIL()
            java.lang.CharSequence r0 = r0.getText()
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            r0 = 2131835536(0x7f113a90, float:1.9304213E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            X.C1435805cv.LIZIZ(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatMuteBlock.LJJJI():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(boolean z) {
        if (NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            LJJJ(z);
            ((AbstractC1754990vf4) this.y.getValue()).LJ(z, new IRequestListener<Conversation>() { // from class: X.0FSd
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    this.a.LJJJI();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    C398470Fd4.LIZJ(this.a.LJJI(), iMError, true);
                    this.a.LJJJI();
                }
            });
        } else {
            C1745020vOz.LJII(LJJI(), R.string.__res_0x7f116154, 0, 12);
            LJJJI();
        }
    }

    public void LJJJ(boolean z) {
        String str;
        if (ImAbNewReportV2Experiment.LIZ()) {
            C1754720ved c1754720ved = new C1754720ved(this.f3733t);
            c1754720ved.LJII();
            c1754720ved.LJIIJ(z);
            c1754720ved.report();
            return;
        }
        new C1854550yFe();
        String str2 = this.f3733t;
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        C1854550yFe.LLILLJJLI(str2, "private", str, "chat_mute_click", "chat_setting", "click", "", new HashMap());
    }
}
