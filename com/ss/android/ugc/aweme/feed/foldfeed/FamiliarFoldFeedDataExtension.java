package com.ss.android.ugc.aweme.feed.foldfeed;

import X.C08CP;
import X.C0LO5;
import X.C0M0H;
import X.C0M38;
import X.C1023860cdp;
import X.C1024740cfF;
import X.C1024750cfG;
import X.C1050920dLT;
import X.C1232420i4D;
import X.C556160Lkp;
import X.InterfaceC2264641Ddj;
import Y.AObjectS161S0100000_23;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class FamiliarFoldFeedDataExtension extends CommonDataExtension<FamiliarFoldFeedParam, List<? extends Aweme>> {
    public static final C1024750cfG Companion = new Object() { // from class: X.0cfG
    };
    public final Lazy fetcher$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 365));

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean enableWhenNoNet() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    private final FamiliarFoldFeedFetcher getFetcher() {
        return (FamiliarFoldFeedFetcher) this.fetcher$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return getFetcher().LIZLLL.get();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        unregisterListeners();
        EventBusWrapper.unregister(this);
    }

    private final void unregisterListeners() {
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIILL(new AObjectS161S0100000_23(this, 61));
        iUserService.LJI(new AObjectS161S0100000_23(this, 62));
    }

    private final void registerListeners() {
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJII(C08CP.LIZ(new ALambdaS907S0100000_23(this, 371)), new AObjectS161S0100000_23(this, 59));
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS907S0100000_23(this, 372)), new AObjectS161S0100000_23(this, 60));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return getFetcher().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        registerListeners();
        EventBusWrapper.register(this);
        return super.onInit(view);
    }

    public final void onBlockUser(C1050920dLT c1050920dLT) {
        if (!TextUtils.isEmpty(c1050920dLT.LIZ) && c1050920dLT.LIZJ == 1) {
            findAndDelete(c1050920dLT.LIZ, "block user");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStatus(FollowStatus event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getFollowStatus() != 0) {
            return;
        }
        String userId = event.getUserId();
        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
        findAndDelete(userId, "follow changed");
    }

    public final void onFriendChange(C1024740cfF c1024740cfF) {
        if (TextUtils.isEmpty(c1024740cfF.LIZ)) {
            return;
        }
        findAndDelete(c1024740cfF.LIZ, "remove friend");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotSeeHimEvent(C1232420i4D event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 2 && event.LIZJ == 1) {
            findAndDelete(event.LIZ, "not see him");
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        FamiliarFoldFeedFetcher fetcher = getFetcher();
        return fetcher.LIZIZ(new C1023860cdp(2, fetcher.LIZIZ, fetcher.LIZJ, null, null, null, fetcher.LJ.get(), null, 0, null, null, null, false, null, null, 1048312));
    }

    private final void findAndDelete(String str, String str2) {
        C0M38 c0m38DataOperationInterceptor = dataOperationInterceptor();
        if (c0m38DataOperationInterceptor != null) {
            c0m38DataOperationInterceptor.LIZIZ(new C0LO5(str), str2);
        }
    }
}
