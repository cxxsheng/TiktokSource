package com.ss.android.ugc.aweme.feed.model.biz;

import X.AnonymousClass0340;
import X.C1020750cYo;
import X.C1023690cdY;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import android.app.Application;
import android.content.Context;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "瀑布流逻辑,暂不迁移", imports = {}))
/* loaded from: classes17.dex */
public final class CustomLiveCardHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>, IAnnieXRedirectProcessor.RedirectCallback {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
    public void onFail(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
    public void onSuccess(String finalSchema) {
        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final void handleFlowLiveCard(FamiliarFeed familiarFeed) {
        Long lValueOf;
        IRoom iRoom;
        IRoom iRoom2;
        if (familiarFeed.getAweme() == null) {
            C1023690cdY c1023690cdY = new C1023690cdY(familiarFeed);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle: liveCardHandler ");
            RoomFeedCellStruct roomFeedCellStructLIZJ = c1023690cdY.LIZJ();
            String title = null;
            if (roomFeedCellStructLIZJ != null && (iRoom2 = roomFeedCellStructLIZJ.rawRoom) != null) {
                lValueOf = Long.valueOf(iRoom2.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            ALog.d("StoryFlow", StringBuilderCache.release(sb));
            Aweme awemeLJJIIZI = LiveOuterService.LLLLLLIL().LJJIIZI(c1023690cdY);
            if (awemeLJJIIZI != null) {
                RoomFeedCellStruct roomFeedCellStructLIZJ2 = c1023690cdY.LIZJ();
                if (roomFeedCellStructLIZJ2 != null && (iRoom = roomFeedCellStructLIZJ2.rawRoom) != null) {
                    title = iRoom.getTitle();
                }
                awemeLJJIIZI.setTitle(title);
                familiarFeed.setAweme(awemeLJJIIZI);
            }
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items;
        String strLIZIZ;
        if (StoryExpService.INSTANCE.isNewStoryListEnable() && (familiarFeedList = interfaceC1020340cY9.request().LIZ) != null && (items = familiarFeedList.getItems()) != null) {
            for (FamiliarFeed familiarFeed : items) {
                if (familiarFeed.getFeedType() == 65298) {
                    handleFlowLiveCard(familiarFeed);
                }
                AnonymousClass0340 anonymousClass0340LJJLIIJ = familiarFeed.LJJLIIJ();
                if (anonymousClass0340LJJLIIJ != null && (strLIZIZ = anonymousClass0340LJJLIIJ.LIZIZ()) != null) {
                    AnnieX annieX = AnnieX.INSTANCE;
                    Context applicationContext = UGFileUtilsKt.getContext().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    annieX.getClass();
                    AnnieX.LJFF((Application) applicationContext).redirect(strLIZIZ, this);
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
