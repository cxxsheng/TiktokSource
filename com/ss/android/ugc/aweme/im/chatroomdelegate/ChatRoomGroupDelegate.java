package com.ss.android.ugc.aweme.im.chatroomdelegate;

import X.C1708080uRP;
import X.C1720120ukp;
import X.C1720900um5;
import X.C1720940um9;
import X.C1720970umC;
import X.C1721370umq;
import X.C1721420umv;
import X.InterfaceC1728110uxi;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.GroupActionBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatAvatarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatTitleUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatRoomGroupDelegate implements IChatRoomGroupDelegate {
    public static volatile ChatRoomGroupDelegate LIZ;

    public static ChatRoomGroupDelegate LJFF() {
        if (LIZ == null) {
            synchronized (ChatRoomGroupDelegate.class) {
                if (LIZ == null) {
                    LIZ = new ChatRoomGroupDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZLLL(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        GroupChatAvatarUI groupChatAvatarUI = new GroupChatAvatarUI(ripsContext);
        nestedRipsUI.linkToParent(groupChatAvatarUI);
        nestedRipsUI.getRipsContext().bindInternal(groupChatAvatarUI, R.id.avatar, GroupChatAvatarUI.class, ChatAvatarLogical.class, C1721370umq.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LJ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        GroupChatHintUI groupChatHintUI = new GroupChatHintUI(ripsContext);
        nestedRipsUI.linkToParent(groupChatHintUI);
        nestedRipsUI.getRipsContext().bindInternal(groupChatHintUI, R.id.dfr, GroupChatHintUI.class, ChatHintLogical.class, C1721420umv.class);
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZIZ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        GroupChatTitleUI groupChatTitleUI = new GroupChatTitleUI(ripsContext);
        nestedRipsUI.linkToParent(groupChatTitleUI);
        int iGenerateViewId = View.generateViewId();
        nestedRipsUI.getRipsContext().LJFF(new C1720940um9(nestedRipsUI, iGenerateViewId), groupChatTitleUI, GroupChatTitleUI.class, ChatTitleLogical.class, C1720970umC.class);
        Map<Integer, List<C1720900um5>> slotMap = nestedRipsUI.getSlotMap();
        Integer numValueOf = Integer.valueOf(R.id.dgy);
        List<C1720900um5> arrayList = slotMap.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            slotMap.put(numValueOf, arrayList);
        }
        arrayList.add(new C1720900um5(groupChatTitleUI, iGenerateViewId));
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZJ(BaseSlotRipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        GroupChatCallUI groupChatCallUI = new GroupChatCallUI(ripsContext);
        nestedRipsUI.linkToParent(groupChatCallUI);
        int iGenerateViewId = View.generateViewId();
        nestedRipsUI.getRipsContext().LJFF(new C1720940um9(nestedRipsUI, iGenerateViewId), groupChatCallUI, GroupChatCallUI.class, ChatCallLogical.class, C1708080uRP.class);
        Map<Integer, List<C1720900um5>> slotMap = nestedRipsUI.getSlotMap();
        Integer numValueOf = Integer.valueOf(R.id.jpg);
        List<C1720900um5> arrayList = slotMap.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            slotMap.put(numValueOf, arrayList);
        }
        arrayList.add(new C1720900um5(groupChatCallUI, iGenerateViewId));
    }

    @Override // com.ss.android.ugc.aweme.im.chatroomdelegate.IChatRoomGroupDelegate
    public final void LIZ(IdleTipsUI nestedRipsUI, InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        Intrinsics.checkNotNullParameter(nestedRipsUI, "nestedRipsUI");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        GroupActionBarUI groupActionBarUI = new GroupActionBarUI(ripsContext, displayTiming);
        nestedRipsUI.linkToParent(groupActionBarUI);
        nestedRipsUI.getRipsContext().bindInternal(groupActionBarUI, R.id.sw, GroupActionBarUI.class, ActionBarLogic.class, C1720120ukp.class);
    }
}
