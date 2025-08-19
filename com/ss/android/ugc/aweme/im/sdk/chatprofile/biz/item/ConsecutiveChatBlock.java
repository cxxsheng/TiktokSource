package com.ss.android.ugc.aweme.im.sdk.chatprofile.biz.item;

import X.C0FQ7;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1755000vf5;
import X.C20553215Nv;
import X.InterfaceC1755020vf7;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.streak.settings.ImStreakSwitchTextConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConsecutiveChatBlock extends CommonSettingSwitchBlock implements InterfaceC1755020vf7 {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        boolean zLIZ;
        String strLIZ;
        String strRelease;
        super.LJJIIZI();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        SwitchCompat switchCompatLJJIJL = LJJIJL();
        if (conversationLJII != null) {
            zLIZ = C1755000vf5.LIZ(conversationLJII);
        } else {
            zLIZ = false;
        }
        switchCompatLJJIJL.setChecked(zLIZ);
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.f3733t);
        DuxTextView duxTextViewLJJIL = LJJIL();
        if (conversationLJII2 != null && conversationLJII2.isSingleChat()) {
            strLIZ = ImStreakSwitchTextConfig.LIZ().LIZLLL();
        } else {
            strLIZ = ImStreakSwitchTextConfig.LIZ().LIZ();
        }
        duxTextViewLJJIL.setText(strLIZ);
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            View viewLJIILJJIL = LJIILJJIL();
            if (LJJIJL().isChecked()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) LJJIL().getText());
                sb.append("已开启");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) LJJIL().getText());
                sb2.append("已关闭");
                strRelease = StringBuilderCache.release(sb2);
            }
            C1435805cv.LIZIZ(viewLJIILJJIL, strRelease);
        }
    }

    public ConsecutiveChatBlock(C0FQ7 c0fq7) {
        super(c0fq7 == null ? new C0FQ7(null, null, 0, 63) : c0fq7);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(boolean z) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII == null) {
            return;
        }
        C20553215Nv.LIZIZ.LJJIIJZLJL().LIZ(new WeakReference(LJJIJL()), conversationLJII, z, new ALambdaS918S0100000_34(this, 833));
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJIJL().setChecked(C1755000vf5.LIZ(conversation));
    }
}
