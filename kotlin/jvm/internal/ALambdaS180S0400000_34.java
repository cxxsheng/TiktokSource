package kotlin.jvm.internal;

import X.C0FF8;
import X.C16ET;
import X.C1726060uuP;
import X.C1AYN;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public class ALambdaS180S0400000_34 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS180S0400000_34 aLambdaS180S0400000_34, Object obj, Object obj2) {
        String groupType;
        boolean z;
        GroupSessionInfo groupSessionInfo;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 0) {
            C16ET c16etLIZ = C1726060uuP.LIZ(((PetFansRedPacketContent) aLambdaS180S0400000_34.l1).getRoomSchema(), "pet_fans_red_packet_card");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
        } else {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = ((PetFansRedPacketContent) aLambdaS180S0400000_34.l1).getRoomOwnerId();
            c0ff8.LIZ.LIZIZ = ((PetFansRedPacketContent) aLambdaS180S0400000_34.l1).getRoomOwnerSecId();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "PetFansRedPacketViewHolgysr-bindCommon";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS507S0200000_34((FragmentActivity) aLambdaS180S0400000_34.l0, (PetFansRedPacketViewHolder) aLambdaS180S0400000_34.l3, 9));
        }
        SessionInfo sessionInfo = ((PetFansRedPacketViewHolder) aLambdaS180S0400000_34.l3).n4;
        if (!(sessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) sessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
            groupType = "";
        }
        Message message = (Message) aLambdaS180S0400000_34.l2;
        PetFansRedPacketContent petFansRedPacketContent = (PetFansRedPacketContent) aLambdaS180S0400000_34.l1;
        if (iIntValue != 0) {
            z = true;
        } else {
            z = false;
        }
        C1AYN.LJIILJJIL(message, petFansRedPacketContent, true, z, groupType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS180S0400000_34 aLambdaS180S0400000_34, Object obj, Object obj2) {
        String groupType;
        boolean z;
        GroupSessionInfo groupSessionInfo;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 0) {
            C16ET c16etLIZ = C1726060uuP.LIZ(((PetFansRedPacketContent) aLambdaS180S0400000_34.l1).getRoomSchema(), "pet_fans_red_packet_card");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
        } else {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = ((PetFansRedPacketContent) aLambdaS180S0400000_34.l1).getRoomOwnerId();
            c0ff8.LIZ.LIZIZ = ((PetFansRedPacketContent) aLambdaS180S0400000_34.l1).getRoomOwnerSecId();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "PetFansRedPacketViewHolgysr-bindCommon";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS507S0200000_34((FragmentActivity) aLambdaS180S0400000_34.l0, (PetFansRedPacketCellUI) aLambdaS180S0400000_34.l3, 102));
        }
        SessionInfo mSessionInfo = ((PetFansRedPacketCellUI) aLambdaS180S0400000_34.l3).getMSessionInfo();
        if (!(mSessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) mSessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
            groupType = "";
        }
        Message message = (Message) aLambdaS180S0400000_34.l2;
        PetFansRedPacketContent petFansRedPacketContent = (PetFansRedPacketContent) aLambdaS180S0400000_34.l1;
        if (iIntValue != 0) {
            z = true;
        } else {
            z = false;
        }
        C1AYN.LJIILJJIL(message, petFansRedPacketContent, true, z, groupType);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0400000_34(PetFansRedPacketContent petFansRedPacketContent, PetFansRedPacketCellUI petFansRedPacketCellUI, Message message, FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l1 = petFansRedPacketContent;
        this.l3 = petFansRedPacketCellUI;
        this.l2 = message;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS180S0400000_34(PetFansRedPacketContent petFansRedPacketContent, PetFansRedPacketViewHolder petFansRedPacketViewHolder, Message message, FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l1 = petFansRedPacketContent;
        this.l3 = petFansRedPacketViewHolder;
        this.l2 = message;
        this.l0 = fragmentActivity;
    }
}
