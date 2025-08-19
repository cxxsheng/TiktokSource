package com.ss.android.ugc.aweme.shortvideo.edit.draft;

import X.C0TDB;
import X.C1339120kqJ;
import X.C2268221DjV;
import X.C745360T5n;
import X.C748930TJg;
import X.InterfaceC749250TKm;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.shortvideo.FriendsReportModifyStack;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class QuickStoryDraftDataParser implements InterfaceC749250TKm<QuickStoryModel> {
    public final VideoPublishEditModel LIZ;

    public QuickStoryDraftDataParser(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void LJ(QuickStoryModel quickStoryModel) {
        Object next;
        if (quickStoryModel == null) {
            return;
        }
        C2268221DjV.LIZ().LJ().LIZ();
        Iterator it = new ArrayList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Number) ((Pair) next).getFirst()).intValue() == quickStoryModel.getStoryTtlMinute()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (FriendsReportModifyStack.INSTANCE.isOpen()) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storyModel: 24Story:");
            sb.append(quickStoryModel.is24Story());
            sb.append("permission:");
            AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.BIZ_LOG;
            sb.append(C748930TJg.LJFF(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(this.LIZ).LIZ), quickStoryModel));
            sb.append("dontShareList: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(C748930TJg.LIZJ(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(this.LIZ).LIZ), quickStoryModel), null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(569), 31, null));
            sb.append(Log.getStackTraceString(new Exception()));
            ToolsLogUtil.i(c1339120kqJ, "QuickStoryDraftDataParser convertFromDraft", StringBuilderCache.release(sb));
        }
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (next == null) {
            videoPublishEditModel.getEditContextModel().getCreationId();
            quickStoryModel.setStoryTtlMinute(1440);
        }
        videoPublishEditModel.setQuickStoryModel(quickStoryModel, AwemePermissionModifierTag.OLD_STORY_DRAFT_INIT);
    }
}
