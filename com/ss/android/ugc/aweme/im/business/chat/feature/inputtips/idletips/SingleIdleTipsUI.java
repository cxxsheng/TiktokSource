package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips;

import X.C0UTA;
import X.C1712750uYw;
import X.C1712950uZG;
import X.C1712980uZJ;
import X.C1713000uZL;
import X.C1713080uZT;
import X.C1713130uZY;
import X.C1716210ueW;
import X.C3258018b;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMBirthdayEmoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.SingleInputFaqRecommendUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.SinglePigeonDarenTipUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SingleIdleTipsUI extends IdleTipsUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public IdleTipsLogic provideLogic() {
        return new SingleIdleTipsLogic(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI
    public void bindPigeonDaren() {
        SinglePigeonDarenTipUI singlePigeonDarenTipUI = new SinglePigeonDarenTipUI(getRipsContext());
        linkToParent(singlePigeonDarenTipUI);
        getRipsContext().bindInternal(singlePigeonDarenTipUI, R.id.tde, SinglePigeonDarenTipUI.class, PigeonDarenTipLogic.class, C1713080uZT.class);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI
    public void bindInputFaq() {
        C1712750uYw c1712750uYw = InputFaqRecommendLogic.Companion;
        SessionInfo sessionInfo = getSessionInfo();
        c1712750uYw.getClass();
        if (C1712750uYw.LIZ(sessionInfo)) {
            SingleInputFaqRecommendUI singleInputFaqRecommendUI = new SingleInputFaqRecommendUI(getRipsContext());
            linkToParent(singleInputFaqRecommendUI);
            getRipsContext().bindInternal(singleInputFaqRecommendUI, R.id.lxn, SingleInputFaqRecommendUI.class, InputFaqRecommendLogic.class, C1713130uZY.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI
    public void bindGreetEmojiBar() {
        C1716210ueW c1716210ueW = AutoGreetingEmojiBarLogic.Companion;
        SessionInfo sessionInfo = getSessionInfo();
        c1716210ueW.getClass();
        if ((sessionInfo instanceof SingleSessionInfo) && sessionInfo != null && C0UTA.LIZIZ && sessionInfo.getOpenSayHello()) {
            AutoGreetingEmojiBarUI autoGreetingEmojiBarUI = new AutoGreetingEmojiBarUI(getRipsContext());
            linkToParent(autoGreetingEmojiBarUI);
            getRipsContext().bindInternal(autoGreetingEmojiBarUI, R.id.wt9, AutoGreetingEmojiBarUI.class, GreetingEmojiBarLogic.class, C1712980uZJ.class);
        } else {
            boolean z = C3258018b.LIZ;
            if (!C3258018b.LIZ) {
                SayHelloBarUI sayHelloBarUI = new SayHelloBarUI(getRipsContext());
                linkToParent(sayHelloBarUI);
                getRipsContext().bindInternal(sayHelloBarUI, R.id.wt9, SayHelloBarUI.class, SayHelloLogic.class, C1713000uZL.class);
            }
        }
        if (ABIMBirthdayEmoji.LIZ()) {
            BirthdayBarUI birthdayBarUI = new BirthdayBarUI(getRipsContext());
            linkToParent(birthdayBarUI);
            getRipsContext().bindInternal(birthdayBarUI, R.id.bz2, BirthdayBarUI.class, BirthdayLogic.class, C1712950uZG.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleIdleTipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
