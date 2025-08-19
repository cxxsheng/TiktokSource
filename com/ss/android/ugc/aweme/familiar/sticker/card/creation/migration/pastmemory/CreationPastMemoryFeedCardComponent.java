package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.pastmemory;

import X.AbstractC1676830td0;
import X.C1675320taZ;
import X.C8400039v;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.CreationFeedCardMigrate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CreationPastMemoryFeedCardComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public final String c;
    public final Lazy d;

    @Override // X.AbstractC1676830td0
    public boolean filterCardOnRecommendRefresh(Aweme aweme) {
        IMemoriesService iMemoriesServiceMemoriesService;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper;
        if (!((Boolean) this.d.getValue()).booleanValue() || !Intrinsics.areEqual(CreationFeedCardMigrate.LIZIZ().LIZLLL(), Boolean.TRUE) || CreationFeedCardMigrate.LIZ(this.c) == null) {
            return true;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService.localMemoryHelper()) != null && !iLocalMemoryHelperLocalMemoryHelper.isMemoriesEntranceOpen()) {
            return true;
        }
        return C8400039v.LIZ(this.c);
    }

    @Override // X.AbstractC1676830td0
    public void onCardShow(C1675320taZ cardInfo) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String string;
        PastMemoryCardData pastMemoryCardData;
        int iIntValue;
        long jLongValue;
        String schema;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardShow(cardInfo);
        if (!((Boolean) this.d.getValue()).booleanValue()) {
            return;
        }
        try {
            Aweme aweme = cardInfo.LIZIZ;
            Unit unit = null;
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null && (string = JSONObjectProtectorUtils.getString(new JSONObject(str), "past_memory_card_struct")) != null && (pastMemoryCardData = (PastMemoryCardData) GsonUtil.fromJson(string, PastMemoryCardData.class)) != null) {
                IMemoriesService iMemoriesServiceMemoriesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService();
                Integer subType = pastMemoryCardData.getSubType();
                if (subType != null) {
                    iIntValue = subType.intValue();
                } else {
                    iIntValue = 0;
                }
                Long version = pastMemoryCardData.getVersion();
                if (version != null) {
                    jLongValue = version.longValue();
                } else {
                    jLongValue = 0;
                }
                IMemoriesService.DefaultImpls.pastMemoryShowRecord$default(iMemoriesServiceMemoriesService, iIntValue, 2, jLongValue, null, 8, null);
                Integer subType2 = pastMemoryCardData.getSubType();
                if (subType2 != null && subType2.intValue() == 7 && (schema = pastMemoryCardData.getSchema()) != null) {
                    iMemoriesServiceMemoriesService.dataService().preloadRemoteVideo(schema);
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.st.car.cre2.mig.pas.cre53", "ocars", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public CreationPastMemoryFeedCardComponent(InterfaceC1659530tB6 feedContext, String scene) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = feedContext;
        this.c = scene;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 184));
    }
}
