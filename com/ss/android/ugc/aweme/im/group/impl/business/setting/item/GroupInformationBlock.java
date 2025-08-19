package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FEA;
import X.C0FQ7;
import X.C1723450uqC;
import X.C1754270vdu;
import Y.ACListenerS45S0100000_8;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImGroupAvatarOptimize;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class GroupInformationBlock extends AbstractC1755130vfI<GroupInformationBlock> {
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f1;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public String LJJIL() {
        return C0FEA.LIZ(R.string.__res_0x7f114114);
    }

    public String LJJIZ() {
        return C0FEA.LIZ(R.string.__res_0x7f114115);
    }

    public final AvatarImageView LJJIJL() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AvatarImageView) value;
    }

    public final DuxTextView LJJIJLIJ() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        String icon;
        ConversationCoreInfo coreInfo;
        LJJJ();
        if (!TextUtils.isEmpty(this.s.LIZ)) {
            Object value = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(this.s.LIZ);
        } else {
            Object value2 = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText(LJJIL());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS45S0100000_8(this, 26));
        if (ABImGroupAvatarOptimize.LIZ()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
            UrlModel urlModel = new UrlModel();
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
                icon = coreInfo.getIcon();
            } else {
                icon = null;
            }
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(icon));
            ImFrescoHelper.LJJIJIL(urlModel, Bitmap.Config.RGB_565, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), false, false, "ImFrescoHelper.loadUrlModelWithPreCache");
        }
    }

    public final void LJJJ() {
        String name;
        ConversationCoreInfo coreInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (ConversationExtKt.LLLFF(conversationLJII) && ConversationExtKt.LLLFFI(conversationLJII)) {
            LJJIJL().setVisibility(8);
            LJJIJLIJ().setText(LJJI().getString(R.string.__res_0x7f11455f));
            LJJIJLIJ().setVisibility(0);
            return;
        }
        if (ConversationExtKt.LLLFF(conversationLJII)) {
            LJJIJL().setVisibility(8);
        } else if (conversationLJII != null) {
            LJJIJL().setVisibility(0);
            ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
            AvatarImageView avatarImageViewLJJIJL = LJJIJL();
            imFrescoHelper.getClass();
            ImFrescoHelper.LJIIIIZZ(conversationLJII, avatarImageViewLJJIJL, "GroupInformationFragment", false);
        }
        if (ConversationExtKt.LLLFFI(conversationLJII)) {
            LJJIJLIJ().setVisibility(8);
            return;
        }
        DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        duxTextViewLJJIJLIJ.setText(name);
        LJJIJLIJ().setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupInformationBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 328));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 326));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 327));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 325));
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ();
    }
}
