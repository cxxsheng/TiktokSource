package com.ss.android.ugc.aweme.interaction.api.mention;

import X.C2238541Ccj;
import X.InterfaceC1062900den;
import X.InterfaceC2238521Cch;
import X.InterfaceC2243931ClQ;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.mention.InteractionMentionServiceImpl;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MentionService implements IInteractionMentionService {
    public static final MentionService INSTANCE = new MentionService();
    public final /* synthetic */ IInteractionMentionService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final SummonFriendList LIZ(String str, List list) {
        return this.LIZ.LIZ(str, list);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final Observable<SummonFriendList> LIZIZ(boolean z, String str, SummonFriendList summonFriendList, long j) {
        return this.LIZ.LIZIZ(z, str, summonFriendList, j);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final InterfaceC1062900den LIZJ(int i, int i2, String groupId, IMentionView view) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(view, "view");
        return this.LIZ.LIZJ(i, i2, groupId, view);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final Observable<SummonFriendList> LIZLLL(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return this.LIZ.LIZLLL(keyword);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public final InterfaceC2238521Cch LJ(Context context, C2238541Ccj param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.LJ(context, param);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IInteractionMentionService
    public InterfaceC2243931ClQ getMentionPresenterForPublish(int i, String groupId, IMentionView view) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(view, "view");
        return this.LIZ.getMentionPresenterForPublish(i, groupId, view);
    }

    public MentionService() {
        IInteractionMentionService iInteractionMentionServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInteractionMentionService.class, false);
        if (serviceFromMap != null) {
            iInteractionMentionServiceLJFF = (IInteractionMentionService) serviceFromMap;
        } else {
            iInteractionMentionServiceLJFF = InteractionMentionServiceImpl.LJFF();
        }
        this.LIZ = iInteractionMentionServiceLJFF;
    }
}
