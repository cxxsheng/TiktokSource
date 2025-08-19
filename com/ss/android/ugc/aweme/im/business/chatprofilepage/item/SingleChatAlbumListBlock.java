package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1755140vfJ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgListView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public class SingleChatAlbumListBlock extends AbstractC1755130vfI<SingleChatAlbumListBlock> {
    public final Lazy v;
    public final Lazy w;
    public boolean x;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16ee;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SingleChatAlbumListBlock$bindItemView$1(this, null), 3, null);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        if (this.x) {
            Object value = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((SpecificMsgListView) value).LIZIZ();
        }
    }

    public SingleChatAlbumListBlock() {
        super(new C0FQ7(null, null, 0, 63));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 163));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 162));
    }

    public boolean LJJIJL(IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        if (imUser.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("up1 reson = ");
        sb.append(i);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void LIZLLL(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1755140vfJ.LIZ(this, conversation, updateConversationInfo);
        IMModuleTag iMModuleTag = IMModuleTag.CLEAR_MSG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("up2 reson = ");
        sb.append(updateConversationInfo);
        sb.append("?.reason");
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
