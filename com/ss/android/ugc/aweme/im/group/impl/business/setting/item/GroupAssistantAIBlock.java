package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1722940upN;
import X.C1723450uqC;
import X.C397460FbR;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.FoldAvatarView;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupAssistantAIBlock extends AbstractC1755130vfI<GroupAssistantAIBlock> {
    public boolean v;
    public List<Long> w;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d169e;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        ArrayList arrayList;
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII == null) {
            return;
        }
        this.v = C397460FbR.LIZIZ(this.f3733t);
        List<ChatBot> chatBots = conversationLJII.getChatBots();
        if (chatBots != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chatBots, 10));
            Iterator<T> it = chatBots.iterator();
            while (it.hasNext()) {
                arrayList.add(((ChatBot) it.next()).getUid());
            }
        } else {
            arrayList = null;
        }
        this.w = arrayList;
        Conversation conversationLJJIJIIJI = LJJIJIIJI();
        if (this.v) {
            str = "on";
        } else {
            str = "off";
        }
        C1722940upN.LIZLLL("group_setting_item_show", conversationLJJIJIIJI, "group_ai", str);
        LJJIJLIJ(this.v);
        LJJIJL(this.v);
        ViewExtensionFunctionsKt.onDebounceClick(500L, LJIILJJIL(), new ALambdaS892S0100000_8(this, 197));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAssistantAIBlock(C0FQ7 itemData) {
        super(itemData);
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.v = C397460FbR.LIZIZ(this.f3733t);
    }

    public final void LJJIJL(boolean z) {
        FoldAvatarView foldAvatarView = (FoldAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.jaz);
        if (z) {
            foldAvatarView.setVisibility(0);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
            if (conversationLJII == null) {
                return;
            }
            ConversationExtKt.LJJII(conversationLJII, Boolean.FALSE, new ALambdaS481S0200000_8(foldAvatarView, this, 66));
            return;
        }
        foldAvatarView.setVisibility(8);
    }

    public final void LJJIJLIJ(boolean z) {
        String strLJIIJJI;
        if (z) {
            strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f1140a0);
        } else {
            strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f11409f);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.r7z);
        textView.setVisibility(0);
        textView.setText(strLJIIJJI);
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!Intrinsics.areEqual(conversation.getConversationId(), this.f3733t)) {
            return;
        }
        List<ChatBot> chatBots = conversation.getChatBots();
        if (chatBots != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chatBots, 10));
            Iterator<T> it = chatBots.iterator();
            while (it.hasNext()) {
                arrayList.add(((ChatBot) it.next()).getUid());
            }
        } else {
            arrayList = null;
        }
        boolean zLIZIZ = C397460FbR.LIZIZ(this.f3733t);
        if (!Intrinsics.areEqual(this.w, arrayList) || this.v != zLIZIZ) {
            this.v = zLIZIZ;
            this.w = arrayList;
            LJJIJLIJ(zLIZIZ);
            LJJIJL(this.v);
        }
    }
}
