package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0DWW;
import X.C2264001Dch;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.jedi.aweme.AwemeListApi;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS18S1400000_13;
import kotlin.jvm.internal.ALambdaS35S2100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MediaMixListViewModel extends JediBaseViewModel<MediaMixListState> {
    public static AwemeListApi b;
    public final Set<String> a = new LinkedHashSet();

    static {
        new C2264001Dch();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MediaMixListState("", "", "", new ArrayList(), new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), false);
    }

    public final void Zk1(MixStruct item, Integer num) {
        Intrinsics.checkNotNullParameter(item, "item");
        withState(new ALambdaS18S1400000_13(this, item, num, (String) null, (Long) null, 1));
    }

    public final void Yk1(MixStruct item, String actionType) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (item.mixType != 2) {
            return;
        }
        withState(new ALambdaS35S2100000_13(AccountProxyService.userService().getCurUserId(), item, actionType, 6));
    }
}
