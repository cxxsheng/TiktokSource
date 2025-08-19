package com.ss.android.ugc.incentive_social.sendgold.refactor;

import X.C1AWD;
import X.C20273214Ed;
import X.C788130Up6;
import X.InterfaceC1659480tB1;
import Y.AConsumerS133S0100000_46;
import Y.AObserverS270S0100000_40;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.incentive_social.sendgold.SendGoldApi;
import com.ss.android.ugc.incentive_social.sendgold.SendGoldRequest;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SendGoldPresenterV2 extends FeedBottomBtnTemplatePresenter {
    public static final /* synthetic */ int D = 0;
    public Disposable A;
    public Aweme B;
    public boolean C;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        getQuery().LJJ(new ALambdaS877S0100000_46(this, 1021));
    }

    public final boolean LJJLI() {
        boolean z;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if (!(fragmentActivityActivity instanceof FragmentActivity)) {
            fragmentActivityActivity = null;
        }
        if (fragmentActivityActivity == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, fragmentActivityActivity);
        if (interfaceC1659480tB1 != null && interfaceC1659480tB1.LLIIL(fragmentActivityActivity)) {
            z = true;
        } else {
            z = false;
        }
        if (!GoldInteractionDowngradeImpl.LIZ().getFamiliarFromTaskPage() || !z) {
            return false;
        }
        return true;
    }

    public final void LJJL() {
        String str;
        String authorUid;
        AwemeLiteStruct liteInfoV2;
        String str2;
        AwemeLiteStruct liteInfoV22;
        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
        Aweme aweme = this.B;
        String str3 = "";
        if (aweme == null || (liteInfoV22 = aweme.getLiteInfoV2()) == null || (str = liteInfoV22.taskToken) == null) {
            str = "";
        }
        Aweme aweme2 = this.B;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        Aweme aweme3 = this.B;
        if (aweme3 != null && (liteInfoV2 = aweme3.getLiteInfoV2()) != null && (str2 = liteInfoV2.socialLibraInfo) != null) {
            str3 = str2;
        }
        this.A = SendGoldApi.LIZIZ(str, authorUid, str3, false).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 802), 131), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 803), 131));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendGoldPresenterV2(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS270S0100000_40(this, 20));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        VideoItemParams videoItemParams;
        AwemeLiteStruct liteInfoV2;
        Aweme aweme;
        AwemeLiteStruct liteInfoV22;
        super.LJJJJJL(qModel);
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            Aweme aweme2 = videoItemParams.getAweme();
            this.B = aweme2;
            boolean z = true;
            if (aweme2 == null || (liteInfoV2 = aweme2.getLiteInfoV2()) == null || !liteInfoV2.hasInteractionGiftTab || (aweme = this.B) == null || (liteInfoV22 = aweme.getLiteInfoV2()) == null || !liteInfoV22.showInteractionGiftTab) {
                z = false;
            }
            this.C = z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct] */
    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLI(View view, C20273214Ed config) {
        String authorUid;
        String str;
        Aweme aweme;
        String curUserId;
        String str2;
        ?? liteInfoV2;
        AwemeLiteStruct liteInfoV22;
        Aweme aweme2;
        AwemeLiteStruct liteInfoV23;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        String eventType = LJJIZ().getEventType();
        Aweme aweme3 = this.B;
        String aid = null;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme4 = this.B;
        if (aweme4 != null) {
            aid = aweme4.getAid();
        }
        boolean zLJJLI = LJJLI();
        if (this.C) {
            str = "gold_coins";
        } else {
            str = "free_goid_coins";
        }
        C1AWD.LJ(zLJJLI ? 1 : 0, eventType, authorUid, aid, str);
        Aweme aweme5 = this.B;
        boolean z = true;
        if (aweme5 != null && (liteInfoV22 = aweme5.getLiteInfoV2()) != null && liteInfoV22.hasInteractionGiftTab && (aweme2 = this.B) != null && (liteInfoV23 = aweme2.getLiteInfoV2()) != null && liteInfoV23.showInteractionGiftTab) {
            LJJL();
            return;
        }
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if (!(fragmentActivityActivity instanceof FragmentActivity) || fragmentActivityActivity == null || (aweme = this.B) == null) {
            return;
        }
        Intrinsics.checkNotNull(aweme);
        if (TextUtils.isEmpty(aweme.getAid())) {
            return;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, fragmentActivityActivity);
        if (interfaceC1659480tB1 == null || !interfaceC1659480tB1.LLIIL(fragmentActivityActivity)) {
            z = false;
        }
        String sendGoldTaskBizFrom = GoldInteractionDowngradeImpl.LIZ().getSendGoldTaskBizFrom();
        String str3 = "";
        if (!z) {
            sendGoldTaskBizFrom = "";
        }
        this.q.LIZIZ();
        IGoldInteraction iGoldInteractionLIZ = GoldInteractionDowngradeImpl.LIZ();
        Aweme aweme6 = this.B;
        Intrinsics.checkNotNull(aweme6);
        String aid2 = aweme6.getAid();
        Intrinsics.checkNotNull(aid2);
        Aweme aweme7 = this.B;
        Intrinsics.checkNotNull(aweme7);
        String authorUid2 = aweme7.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid2, "getAuthorUid(...)");
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (!iAccountUserServiceUserService.isLogin() || TextUtils.isEmpty(iAccountUserServiceUserService.getCurUserId())) {
            curUserId = "";
        } else {
            curUserId = iAccountUserServiceUserService.getCurUserId();
            Intrinsics.checkNotNull(curUserId);
        }
        Aweme aweme8 = this.B;
        Intrinsics.checkNotNull(aweme8);
        String authorUid3 = aweme8.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid3, "getAuthorUid(...)");
        Aweme aweme9 = this.B;
        Intrinsics.checkNotNull(aweme9);
        AwemeLiteStruct liteInfoV24 = aweme9.getLiteInfoV2();
        if (liteInfoV24 == null || (str2 = liteInfoV24.taskToken) == null) {
            str2 = "";
        }
        this.A = iGoldInteractionLIZ.sendGold(aid2, authorUid2, curUserId, authorUid3, sendGoldTaskBizFrom, str2).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 804), 131), new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, fragmentActivityActivity, 163), 131));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid:");
        Aweme aweme10 = this.B;
        Intrinsics.checkNotNull(aweme10);
        String aid3 = aweme10.getAid();
        if (aid3 == null) {
            aid3 = "";
        }
        sb.append(aid3);
        sb.append(" sendGold, liteInfo:");
        Aweme aweme11 = this.B;
        if (aweme11 != null && (liteInfoV2 = aweme11.getLiteInfoV2()) != null) {
            str3 = liteInfoV2;
        }
        sb.append((Object) str3);
        ALog.i("SendGoldPresenterV2", StringBuilderCache.release(sb));
    }
}
