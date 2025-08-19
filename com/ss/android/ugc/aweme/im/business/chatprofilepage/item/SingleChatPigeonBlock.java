package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.AbstractC1754990vf4;
import X.C0FQ7;
import X.C1740710vI2;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleChatPigeonBlock extends CommonSettingSwitchBlock {
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ();
    }

    public SingleChatPigeonBlock() {
        super(new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114647), null, 0, 62));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 689));
    }

    public final void LJJJ() {
        String pigeonDarenStatus;
        int i;
        Map<String, String> ext;
        Object obj = LJIILLIIL().LIZ.get("init_chat_profile");
        String str = null;
        if (obj == null || !(obj instanceof IMUser)) {
            obj = null;
        }
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            pigeonDarenStatus = iMUser.getPigeonDarenStatus();
        } else {
            pigeonDarenStatus = null;
        }
        boolean z = false;
        if (Intrinsics.areEqual(pigeonDarenStatus, ProfileManager.VERSION) && !Intrinsics.areEqual(LJIILLIIL().LIZ("is_stranger"), Boolean.TRUE)) {
            i = 0;
        } else {
            i = 8;
        }
        LJJIIJ(i);
        SwitchCompat switchCompatLJJIJL = LJJIJL();
        Conversation conversationLIZIZ = ((AbstractC1754990vf4) this.y.getValue()).LIZIZ();
        if (conversationLIZIZ != null) {
            ConversationSettingInfo settingInfo = conversationLIZIZ.getSettingInfo();
            if (settingInfo != null && (ext = settingInfo.getExt()) != null) {
                str = ext.get("a:enable_pigeon_sync");
            }
            z = !Intrinsics.areEqual(str, "0");
        }
        switchCompatLJJIJL.setChecked(z);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        Map<String, String> mapEmptyMap;
        String str;
        Conversation conversationLIZIZ = ((AbstractC1754990vf4) this.y.getValue()).LIZIZ();
        if (conversationLIZIZ == null) {
            LJJJ();
            return;
        }
        ConversationSettingInfo settingInfo = conversationLIZIZ.getSettingInfo();
        if (settingInfo == null || (mapEmptyMap = settingInfo.getExt()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(mapEmptyMap);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mutableMap.put("a:enable_pigeon_sync", str);
        ConversationSettingInfo settingInfo2 = conversationLIZIZ.getSettingInfo();
        if (settingInfo2 != null) {
            settingInfo2.setExt(mutableMap);
        }
        ((AbstractC1754990vf4) this.y.getValue()).LJIILLIIL(mutableMap, new IRequestListener<Conversation>() { // from class: X.0vf1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                C398470Fd4.LIZJ(this.a.LJJI(), iMError, true);
                this.a.LJJJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSettingExt fail enable=");
                sb.append(z);
                IMLog.i("pigeon_sync", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                String conversationId;
                Conversation conversation2 = conversation;
                this.a.LJJJ();
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                if (conversation2 != null) {
                    conversationId = conversation2.getConversationId();
                } else {
                    conversationId = null;
                }
                c1754050vdYLJ.LJJLIIJ(conversationId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSettingExt success enable=");
                sb.append(z);
                IMLog.i("pigeon_sync", StringBuilderCache.release(sb));
            }
        });
    }
}
