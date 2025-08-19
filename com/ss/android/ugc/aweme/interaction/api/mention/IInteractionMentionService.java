package com.ss.android.ugc.aweme.interaction.api.mention;

import X.C2238541Ccj;
import X.InterfaceC1062900den;
import X.InterfaceC2238521Cch;
import X.InterfaceC2243931ClQ;
import android.content.Context;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes44.dex */
public interface IInteractionMentionService {
    SummonFriendList LIZ(String str, List list);

    Observable<SummonFriendList> LIZIZ(boolean z, String str, SummonFriendList summonFriendList, long j);

    InterfaceC1062900den LIZJ(int i, int i2, String str, IMentionView iMentionView);

    Observable<SummonFriendList> LIZLLL(String str);

    InterfaceC2238521Cch LJ(Context context, C2238541Ccj c2238541Ccj);

    InterfaceC2243931ClQ getMentionPresenterForPublish(int i, String str, IMentionView iMentionView);
}
