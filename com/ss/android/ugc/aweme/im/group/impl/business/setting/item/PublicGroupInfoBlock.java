package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1835070xkE;
import X.C1839270xr0;
import X.C1858640yMF;
import X.C817760Vvn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImGroupAvatarOptimize;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublicGroupInfoBlock extends AbstractC1755130vfI<PublicGroupInfoBlock> {
    public final Lazy A;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
    }

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f5;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        super.LJIIJJI();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII != null) {
            String strLJJJJLL = ConversationExtKt.LJJJJLL(conversationLJII);
            if (strLJJJJLL == null || strLJJJJLL.length() == 0) {
                C1839270xr0.LIZIZ.LJIILL(this.f3733t, new ALambdaS920S0100000_36(this, 195));
            }
        }
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        LJJIJLIJ();
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, new ACListenerS40S0100000_2(this, 2592));
        Object value2 = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value2, new ACListenerS45S0100000_8(this, 30));
        Object value3 = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS45S0100000_8(this, 31));
        Object value4 = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value4, new ACListenerS45S0100000_8(this, 33));
    }

    public final void LJJIJL() {
        boolean zLIZIZ = C1835070xkE.LIZIZ(LJJIJIIJI());
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ViewExtentionKt.LIZIZ((View) value, zLIZIZ);
        Object value2 = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        TextView textView = (TextView) value2;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1141b2);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        Object[] objArr = new Object[1];
        String strLJJJJLL = ConversationExtKt.LJJJJLL(LJJIJIIJI());
        if (strLJJJJLL == null) {
            strLJJJJLL = "";
        }
        objArr[0] = strLJJJJLL;
        String str = String.format(strLJFF, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    public final void LJJIJLIJ() {
        String name;
        ConversationCoreInfo coreInfo;
        LJJIJL();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJI) {
            Object value = this.z.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            C1707880uR5.LIZLLL((View) value);
        } else {
            Object value2 = this.z.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ViewExtentionKt.LIZIZ((View) value2, C1835070xkE.LIZ(LJJIJIIJI()));
        }
        Conversation conversationLJJIJIIJI = LJJIJIIJI();
        if (conversationLJJIJIIJI != null) {
            ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
            Object value3 = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            boolean zLIZ = ABImGroupAvatarOptimize.LIZ();
            imFrescoHelper.getClass();
            ImFrescoHelper.LJIIIIZZ(conversationLJJIJIIJI, (AvatarImageView) value3, "GroupPublicInfoBlock", zLIZ);
        }
        Object value4 = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        TextView textView = (TextView) value4;
        Conversation conversationLJJIJIIJI2 = LJJIJIIJI();
        if (conversationLJJIJIIJI2 != null && (coreInfo = conversationLJJIJIIJI2.getCoreInfo()) != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        textView.setText(name);
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJ) {
            Object value5 = this.A.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            C1707880uR5.LIZLLL((View) value5);
            return;
        }
        Object value6 = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        View view = (View) value6;
        Conversation conversationLJJIJIIJI3 = LJJIJIIJI();
        boolean zLLILLIZIL = true;
        if (!ConversationExtKt.LLILL(conversationLJJIJIIJI3)) {
            int iLJJIIJZLJL = ConversationExtKt.LJJIIJZLJL(conversationLJJIJIIJI3);
            if (iLJJIIJZLJL != 1) {
                if (iLJJIIJZLJL == 2) {
                    zLLILLIZIL = ConversationExtKt.LLILL(conversationLJJIJIIJI3);
                }
            } else {
                zLLILLIZIL = ConversationExtKt.LLILLIZIL(conversationLJJIJIIJI3);
            }
        }
        ViewExtentionKt.LIZIZ(view, zLLILLIZIL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupInfoBlock(C0FQ7 itemData) {
        super(itemData);
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 336));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 337));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 338));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 339));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 340));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 341));
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJIJLIJ();
    }
}
