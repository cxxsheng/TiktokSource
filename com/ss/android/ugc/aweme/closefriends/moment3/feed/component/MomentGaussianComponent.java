package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1401330mSe;
import X.C1401370mSi;
import X.C1402460mUT;
import X.C849903Dq;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsRouterConstant$EnterMethod;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentGaussianComponent extends MomentBaseFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentGaussianComponent";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        String str = GaussianBlurManager.LIZ;
        GaussianBlurManager.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentGaussianComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1401370mSi c1401370mSiLIZLLL = LJIIIIZZ().LIZLLL();
        if (c1401370mSiLIZLLL != null && (mutableLiveData = c1401370mSiLIZLLL.c) != null) {
            mutableLiveData.observe(lifecycleOwner, new C849903Dq(new ALambdaS913S0100000_29(this, 155)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendChangeEvent(C1402460mUT event) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ.isEmpty()) {
            String str = GaussianBlurManager.LIZ;
            List<String> uidList = event.LIZ;
            Intrinsics.checkNotNullParameter(uidList, "uidList");
            Iterator<T> it = uidList.iterator();
            while (it.hasNext()) {
                GaussianBlurManager.LIZJ().put(it.next(), Boolean.FALSE);
            }
            C1401370mSi c1401370mSiLIZ = C1401330mSe.LIZ(activity());
            if (c1401370mSiLIZ != null && (mutableLiveData = c1401370mSiLIZ.a) != null) {
                mutableLiveData.setValue(0);
            }
        }
        if (!event.LIZIZ.isEmpty()) {
            String str2 = GaussianBlurManager.LIZ;
            List<String> uidList2 = event.LIZIZ;
            Intrinsics.checkNotNullParameter(uidList2, "uidList");
            for (Object obj : uidList2) {
                if (GaussianBlurManager.LIZJ().containsKey(obj)) {
                    GaussianBlurManager.LIZJ().remove(obj);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        MomentFeedPageParam momentFeedPageParamLJIIJ = LJIIJ();
        if (Intrinsics.areEqual(momentFeedPageParamLJIIJ.getEnterFrom(), "chat")) {
            String enterMethodValue = momentFeedPageParamLJIIJ.getEnterMethodValue();
            CloseFriendsRouterConstant$EnterMethod closeFriendsRouterConstant$EnterMethod = CloseFriendsRouterConstant$EnterMethod.IM_CLICK_OLD_CARD;
            if (Intrinsics.areEqual(enterMethodValue, closeFriendsRouterConstant$EnterMethod.getValue())) {
                String str = GaussianBlurManager.LIZ;
                String uid = LJIIJ().getUid();
                if (GaussianBlurManager.LIZ(uid)) {
                    GaussianBlurManager.LIZIZ = uid;
                }
                String enterFrom = LJIIJ().getEnterFrom();
                String enterMethodValue2 = LJIIJ().getEnterMethodValue();
                String insertedAwemeId = LJIIJ().getInsertedAwemeId();
                if (Intrinsics.areEqual(enterFrom, "chat") && insertedAwemeId != null && insertedAwemeId.length() != 0 && Intrinsics.areEqual(enterMethodValue2, closeFriendsRouterConstant$EnterMethod.getValue())) {
                    GaussianBlurManager.LIZ = insertedAwemeId;
                }
            }
        }
    }
}
