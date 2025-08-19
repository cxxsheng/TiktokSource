package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.generalpost;

import X.AbstractC1676830td0;
import X.C1675320taZ;
import X.C8400039v;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.CreationFeedCardMigrate;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class GeneralPostFeedCardComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public final BusinessIdModel c;
    public final Lazy d;
    public String e;
    public GeneralPostCardData f;

    @Override // X.AbstractC1676830td0
    public boolean filterCardOnRecommendRefresh(Aweme aweme) {
        if (!((Boolean) this.d.getValue()).booleanValue() || !Intrinsics.areEqual(CreationFeedCardMigrate.LIZIZ().LIZLLL(), Boolean.TRUE) || CreationFeedCardMigrate.LIZ(this.c.getBusinessId()) == null) {
            return true;
        }
        return C8400039v.LIZ(this.c.getBusinessId());
    }

    @Override // X.AbstractC1676830td0
    public void onCardHide(C1675320taZ cardInfo) {
        String schema;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardHide(cardInfo);
        LIZ(cardInfo);
        GeneralPostCardData generalPostCardData = this.f;
        if (generalPostCardData != null && (schema = generalPostCardData.getSchema()) != null) {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS172S1100000_48(this, schema, 4));
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardInsert(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardInsert(cardInfo);
        if (((Boolean) this.d.getValue()).booleanValue() && ((Boolean) CreationFeedCardGeneralPostPreloadTiming.LIZIZ.getValue()).booleanValue()) {
            LIZ(cardInfo);
            if (this.f != null) {
                IExternalService.Companion.asyncSpi(null).execute(new ALambdaS932S0100000_48(this, 103));
            }
        }
    }

    public final void LIZ(C1675320taZ c1675320taZ) {
        Aweme aweme;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        Object objCreateFailure;
        Object objCreateFailure2;
        if (this.e == null && (aweme = c1675320taZ.LIZIZ) != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            try {
                objCreateFailure = JSONObjectProtectorUtils.getString(new JSONObject(str), "general_post_card_struct");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.st.car.cre2.mig.generalpost.GeneralPostFeedCardComponent", "makeSureCardJson", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Object obj = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str2 = (String) objCreateFailure;
            this.e = str2;
            try {
                objCreateFailure2 = (GeneralPostCardData) GsonUtil.fromJson(str2, GeneralPostCardData.class);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fa.st.car.cre2.mig.generalpost.GeneralPostFeedCardComponent", "makeSureCardJson", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            this.f = (GeneralPostCardData) obj;
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardShow(C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardShow(cardInfo);
        if (!((Boolean) this.d.getValue()).booleanValue()) {
            return;
        }
        LIZ(cardInfo);
        if (this.f != null) {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS932S0100000_48(this, 104));
        }
        if (((Boolean) CreationFeedCardGeneralPostPreloadTiming.LIZJ.getValue()).booleanValue()) {
            LIZ(cardInfo);
            if (this.f != null) {
                IExternalService.Companion.asyncSpi(null).execute(new ALambdaS932S0100000_48(this, 103));
            }
        }
    }

    public GeneralPostFeedCardComponent(InterfaceC1659530tB6 feedContext, BusinessIdModel businessId) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.b = feedContext;
        this.c = businessId;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 182));
    }
}
