package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public final class RecommendFansLoader extends Loader<RecommendFans, IMContact> {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Function1<RecommendFans, IMContact> LJIIIIZZ = new RecommendFansLoader$converter$1(this);
    public int LJIIIZ;

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<RecommendFans, IMContact> LJ() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<RecommendFans> LJII() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<RecommendFans> LJI() throws ExecutionException, InterruptedException {
        List<RecommendFans> listEmptyList;
        List<RecommendFans> listLJJLIIIJLJLI;
        int iIntValue;
        Integer numLJJLIIIJLLLLLLLZ;
        Integer numLJJLIIIJLLLLLLLZ2;
        ArrayList arrayList = new ArrayList();
        try {
            CreatorFansGroupApi.LIZ.getClass();
            RecommendFansResponse recommendFansResponse = CreatorFansGroupApi.Companion.LIZ().getRecommendFansGroupList(20, 4).get();
            if (recommendFansResponse == null || (listEmptyList = recommendFansResponse.LJJLIIIJLJLI()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList);
            StringBuilder sb = new StringBuilder("RecommendFansLoader recommendFans list size ");
            if (recommendFansResponse == null) {
                listLJJLIIIJLJLI = null;
            } else {
                listLJJLIIIJLJLI = recommendFansResponse.LJJLIIIJLJLI();
            }
            sb.append(listLJJLIIIJLJLI);
            IMLog.i("RecommendFansLoader", sb.toString());
            int iIntValue2 = 0;
            if (recommendFansResponse == null || (numLJJLIIIJLLLLLLLZ2 = recommendFansResponse.LJJLIIIJLLLLLLLZ()) == null) {
                iIntValue = 0;
            } else {
                iIntValue = numLJJLIIIJLLLLLLLZ2.intValue();
            }
            this.LJIIIZ = iIntValue;
            StringBuilder sb2 = new StringBuilder("RecommendFansLoader inviteNumLeft ");
            if (recommendFansResponse != null && (numLJJLIIIJLLLLLLLZ = recommendFansResponse.LJJLIIIJLLLLLLLZ()) != null) {
                iIntValue2 = numLJJLIIIJLLLLLLLZ.intValue();
            }
            sb2.append(iIntValue2);
            IMLog.i("RecommendFansLoader", sb2.toString());
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.co.rec127", "loint1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("RecommendFansLoader", "exception: " + e.getMessage());
            return arrayList;
        }
    }
}
