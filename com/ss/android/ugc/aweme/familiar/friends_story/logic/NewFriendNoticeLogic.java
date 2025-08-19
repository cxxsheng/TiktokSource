package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.C119Z;
import X.C850303Du;
import X.C986003mZ;
import X.C986103ma;
import X.InterfaceC972203kL;
import X.InterfaceC986203mb;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NewFriendNoticeLogic extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;

    public final void LJIIIZ() {
        List<FamiliarFeed> items;
        LiveData<Integer> liveDataZb;
        Integer value;
        int iIntValue;
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        LJIIIIZZ("tryShowNewFriendNotice");
        InterfaceC986203mb interfaceC986203mbLIZIZ2 = this.b.LIZIZ();
        if (interfaceC986203mbLIZIZ2 != null && (items = interfaceC986203mbLIZIZ2.getItems()) != null) {
            if (!items.isEmpty()) {
                if (!(items instanceof Collection) || !items.isEmpty()) {
                    Iterator<T> it = items.iterator();
                    while (it.hasNext()) {
                        Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                        if (aweme == null || aweme.isFromFamiliarCache() != 1) {
                        }
                    }
                }
                LJIIIIZZ("tryShowNewFriendNotice: curlist is cache");
                return;
            }
            if (FamiliarTabService.INSTANCE.getNewFriendDotHelper().LIZIZ(items)) {
                LJIIIIZZ("tryShowNewFriendNotice: has added");
                return;
            }
            LJIIIIZZ("tryShowNewFriendNotice: insert");
            InterfaceC986203mb interfaceC986203mbLIZIZ3 = this.b.LIZIZ();
            if (interfaceC986203mbLIZIZ3 == null || (liveDataZb = interfaceC986203mbLIZIZ3.zb()) == null || (value = liveDataZb.getValue()) == null || (iIntValue = value.intValue()) == 0 || iIntValue == 17 || (interfaceC986203mbLIZIZ = this.b.LIZIZ()) == null) {
                return;
            }
            interfaceC986203mbLIZIZ.R80(0, C986003mZ.LIZ());
            return;
        }
        LJIIIIZZ("tryShowNewFriendNotice: curlist null");
    }

    public final void LJIIIIZZ(String str) {
        C986103ma.LIZ("NewFriendNoticeLogic", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewFriendNoticeLogic(InterfaceC972203kL context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Fragment fragment = this.b.getFragment();
        if (fragment != null) {
            C119Z c119z = C119Z.LIZ;
            C119Z.LIZIZ.observe(fragment, new C850303Du(new ALambdaS885S0100000_1(this, 119)));
        }
    }
}
