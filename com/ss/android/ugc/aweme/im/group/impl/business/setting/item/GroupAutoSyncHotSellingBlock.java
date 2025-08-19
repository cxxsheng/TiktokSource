package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C0FQ7;
import X.C0FQE;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C394710FSw;
import X.C398730FdU;
import X.C399500Fej;
import X.C399510Fek;
import X.C522410KUa;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupAutoSyncHotSellingBlock extends CommonSettingSwitchBlock {
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        GroupManageSettingsInfo value = ((C398730FdU) this.y.getValue()).c.getValue();
        if (value != null) {
            SwitchCompat switchCompatLJJIJL = LJJIJL();
            int i = value.LJI;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            switchCompatLJJIJL.setChecked(z);
        }
        ((C398730FdU) this.y.getValue()).c.observe(this, new C394710FSw(new ALambdaS892S0100000_8(this, 199)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAutoSyncHotSellingBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 179));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(boolean z) {
        String str;
        long conversationShortId;
        boolean zIsChecked = LJJIJL().isChecked();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("author_id", C0FQE.LIZ());
        c1849320y7D.LJJIFFI("store_type", "window");
        c1849320y7D.LJJIFFI("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str2 = ProfileManager.VERSION;
        if (!zIsChecked) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("click_status", str);
        C1866710yZG.LJFF("live_top_tips_click", c1849320y7D.builder());
        if (!z) {
            str2 = "0";
        }
        GroupManageSettingsInfo.Builder builder = new GroupManageSettingsInfo.Builder();
        builder.LJI = C522410KUa.LIZIZ(-1, str2);
        GroupManageSettingsInfo groupManageSettingsInfoLIZ = builder.LIZ();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        Intrinsics.checkNotNull(groupManageSettingsInfoLIZ);
        c399500FejLIZ.LIZIZ(conversationShortId, 10, str2, groupManageSettingsInfoLIZ, new IRequestListener<Object>() { // from class: X.0FSv
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the error auto sync hot selling  is ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                this.a.LJJIJL().setChecked(!this.a.LJJIJL().isChecked());
            }
        });
    }
}
