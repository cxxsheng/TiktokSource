package com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting;

import X.C1092370eQK;
import X.C1092390eQM;
import X.C1093350eRu;
import X.InterfaceC945000aad;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.ugc.aweme.VideoTagStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class NotInterestingCommonFeedReasonAction extends OptionAction {
    public final LongPressNotInterestingReason h;
    public final NotInterestingCommonFeedApi i;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        InterfaceC945000aad interfaceC945000aad;
        Context context;
        String strRelease;
        int i;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(v, "v");
        ActionsManager actionsManager = this.a;
        if (actionsManager.b != null && (interfaceC945000aad = actionsManager.a) != null && (context = interfaceC945000aad.getContext()) != null) {
            C1092390eQM.LIZ(this.h);
            Aweme aweme = this.a.b;
            LongPressNotInterestingReason reason = this.h;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(reason, "reason");
            aweme.getAid();
            String authorUid = aweme.getAuthorUid();
            if (TextUtils.isEmpty(authorUid)) {
                authorUid = null;
            }
            long j = 0;
            switch (C1092370eQK.LIZ[reason.ordinal()]) {
                case 1:
                case 2:
                    i = 2;
                    lValueOf = null;
                    strRelease = null;
                    break;
                case 3:
                case 4:
                    Music music = aweme.getMusic();
                    if (music != null) {
                        lValueOf = Long.valueOf(music.getId());
                    } else {
                        lValueOf = 0L;
                    }
                    i = 3;
                    strRelease = null;
                    break;
                case 5:
                case 6:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[{\"level\": 2, \"tag_id\": ");
                    C1093350eRu.LIZ.getClass();
                    VideoTagStruct videoTagStructLIZJ = C1093350eRu.LIZJ(aweme);
                    if (videoTagStructLIZJ != null) {
                        j = videoTagStructLIZJ.tagId;
                    }
                    sb.append(j);
                    sb.append("}]");
                    strRelease = StringBuilderCache.release(sb);
                    i = 4;
                    lValueOf = null;
                    break;
                default:
                    i = 1;
                    lValueOf = null;
                    strRelease = null;
                    break;
            }
            NotInterestingCommonFeedApi notInterestingCommonFeedApi = this.i;
            String aid = this.a.b.getAid();
            if (aid == null) {
                aid = "";
            }
            notInterestingCommonFeedApi.disLikeAweme(aid, authorUid, lValueOf, strRelease, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS495S0200000_22(context, this, 86), 42), new AConsumerS111S0100000_24(new ALambdaS893S0100000_9(context, 183), 42));
            Lazy lazy = FeedExposureStatusManager.LIZ;
            FeedExposureStatusManager.LIZ(this.a.c, this.b, FeedExposureStatusManager.ExposureStatus.NOT_INTERESTED.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotInterestingCommonFeedReasonAction(ActionsManager actionsManager, LongPressNotInterestingReason reason) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.h = reason;
        this.i = (NotInterestingCommonFeedApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(NotInterestingCommonFeedApi.class);
    }
}
