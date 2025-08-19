package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import X.C0FQ7;
import X.C1435805cv;
import X.C1740710vI2;
import X.C1752820vbZ;
import X.C1854550yFe;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes29.dex */
public class SingleChatStickTopBlock extends CommonSettingSwitchBlock {
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatStickTopBlock$bindItemView$1(this, null), 3, null);
        LJJJI();
    }

    public SingleChatStickTopBlock() {
        super(new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113cb7), null, 0, 62));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 690));
    }

    public final void LJJJI() {
        int i;
        String string;
        boolean z = true;
        if (!Intrinsics.areEqual(LJIILLIIL().LIZ("is_stranger"), Boolean.TRUE)) {
            i = 0;
        } else {
            i = 8;
        }
        LJJIIJ(i);
        SwitchCompat switchCompatLJJIJL = LJJIJL();
        Object obj = LJIILLIIL().LIZ.get("chat_conversation");
        Object obj2 = null;
        if (obj != null) {
            if (!(obj instanceof Conversation)) {
                obj = null;
            }
            obj2 = obj;
        }
        Conversation conversation = (Conversation) obj2;
        if (conversation == null || !conversation.isStickTop()) {
            z = false;
        }
        switchCompatLJJIJL.setChecked(z);
        View viewLJIILJJIL = LJIILJJIL();
        if (LJJIJL().isChecked()) {
            string = LJJI().getString(R.string.__res_0x7f113ab3);
        } else {
            string = LJJI().getString(R.string.__res_0x7f113ab2);
        }
        C1435805cv.LIZIZ(viewLJIILJJIL, string);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        LJJJ(z);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1754990vf4 abstractC1754990vf4 = (AbstractC1754990vf4) this.y.getValue();
        final String str = this.f3733t;
        abstractC1754990vf4.LJIIJJI(z, new AbstractC1834280xix<Conversation>(str) { // from class: X.0xir
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                String str2;
                if (z) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                return new C1834290xiy("v1/conversation/set_setting_info", jCurrentTimeMillis, "stick_top", "ChatProfileSingleChatStickTopAction", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str2)));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                super.onSuccess(obj);
                this.b.LJJJI();
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                C398470Fd4.LIZJ(this.b.LJJI(), iMError, true);
                this.b.LJJJI();
            }
        });
    }

    public void LJJJ(boolean z) {
        String str = "on";
        if (ImAbNewReportV2Experiment.LIZ()) {
            C1752820vbZ c1752820vbZ = new C1752820vbZ(this.f3733t);
            c1752820vbZ.LJII();
            if (!z) {
                str = "off";
            }
            c1752820vbZ.LIZJ("to_status", str);
            c1752820vbZ.report();
            return;
        }
        new C1854550yFe();
        String str2 = this.f3733t;
        if (!z) {
            str = "off";
        }
        C1854550yFe.LLILLJJLI(str2, "private", str, "chat_top_click", "chat_setting", "click", "", new HashMap());
    }
}
