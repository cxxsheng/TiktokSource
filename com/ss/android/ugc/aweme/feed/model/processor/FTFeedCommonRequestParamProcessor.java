package com.ss.android.ugc.aweme.feed.model.processor;

import X.C018Z;
import X.C0G0D;
import X.C1023310ccw;
import X.C1023330ccy;
import X.C1023340ccz;
import X.C1023350cd0;
import X.C1023360cd1;
import X.C1023680cdX;
import X.C1024850cfQ;
import X.C1024940cfZ;
import X.C1025020cfh;
import X.C1025110cfq;
import X.C19929112rW;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import com.ss.android.ugc.aweme.familiar.story.exp.FriendsStoryStyleExp;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedProcessorEnum;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedCommonRequestParamProcessor implements IFTFeedProcessor {
    public static volatile FTFeedCommonRequestParamProcessor singletonServiceImplInstanceOfSPI;

    public static FTFeedCommonRequestParamProcessor LJIIIZ() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FTFeedCommonRequestParamProcessor.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FTFeedCommonRequestParamProcessor();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Object LJ(C1023310ccw c1023310ccw, Continuation<? super Pair<? extends List<C1023360cd1>, ? extends Function1<? super Aweme, Boolean>>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final FTFeedProcessorEnum LJII() {
        return FTFeedProcessorEnum.FT_FEED_COMMON_REQUEST_PARAM_PROCESSOR;
    }

    public static C1025020cfh LJIIJ() {
        Fragment fragment;
        Object objLIZIZ = C1025110cfq.LIZIZ();
        if (!(objLIZIZ instanceof Fragment) || (fragment = (Fragment) objLIZIZ) == null || fragment.getActivity() == null || !C0G0D.LIZLLL(Boolean.valueOf(fragment.isAdded()))) {
            return null;
        }
        return (C1025020cfh) ViewModelProviders.of(fragment).get(C1025020cfh.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Pair<String, FTFeedRequestInsertAidPriority> LIZ() {
        String str;
        QArchLiveData<C1024850cfQ> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<C1024850cfQ> qArchLiveData3;
        C1024850cfQ value;
        C1025020cfh c1025020cfhLJIIJ = LJIIJ();
        if (c1025020cfhLJIIJ == null || (qArchLiveData3 = c1025020cfhLJIIJ.f) == null || (value = qArchLiveData3.getValue()) == null || (str = value.LIZ) == null) {
            str = "";
        }
        if (C1024940cfZ.LIZ() && str.length() > 0) {
            FamiliarFeedModelUtils.INSTANCE.getClass();
            FamiliarFeedModelUtils.LIZJ(true);
            C1025020cfh c1025020cfhLJIIJ2 = LJIIJ();
            if (c1025020cfhLJIIJ2 != null && (qArchLiveData2 = c1025020cfhLJIIJ2.e) != null) {
                qArchLiveData2.setValue(null);
            }
            C1025020cfh c1025020cfhLJIIJ3 = LJIIJ();
            if (c1025020cfhLJIIJ3 != null && (qArchLiveData = c1025020cfhLJIIJ3.f) != null) {
                qArchLiveData.setValue(null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mForceInsertAwemeIds = ");
            sb.append(str);
            sb.append(" from unread avatar");
            C1023340ccz.LJI(this, StringBuilderCache.release(sb));
            return TuplesKt.to(str, FTFeedRequestInsertAidPriority.INSERT_AID_FOR_UNREAD_AVATAR);
        }
        FamiliarFeedModelUtils.INSTANCE.getClass();
        return TuplesKt.to(FamiliarFeedModelUtils.LIZJ(true), FTFeedRequestInsertAidPriority.INSERT_AID_FOR_PUSH);
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LIZJ(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJFF(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJIIIIZZ(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Map<String, String> LJI(C1023350cd0 context) {
        Integer num;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = StoryExpManager.LIZ;
        Integer num2 = 1;
        String str2 = null;
        if (!((Boolean) FriendsStoryStyleExp.LIZ.getValue()).booleanValue()) {
            num = num2;
        } else {
            num = null;
        }
        PortraitCenterService.LJIIJ.getClass();
        String strLIZJ = C19929112rW.LIZ().LIZJ("m_gender_3");
        if (!Intrinsics.areEqual(strLIZJ, "male")) {
            if (Intrinsics.areEqual(strLIZJ, "female")) {
                num2 = 2;
            } else {
                num2 = null;
            }
        }
        if (GoldInteractionDowngradeImpl.LIZ().getFamiliarFromTaskPage()) {
            str = "task_page";
        } else {
            str = "";
        }
        C1023680cdX c1023680cdX = context.LIZIZ;
        if (c1023680cdX != null) {
            str2 = c1023680cdX.LIZIZ;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", str);
        if (str2 != null) {
            linkedHashMap.put("preload_ids", str2);
        }
        String strLIZ = C1023330ccy.LIZ();
        if (strLIZ != null) {
            linkedHashMap.put("client_filtered_gids", strLIZ);
        }
        int i = C018Z.LIZ;
        String strLJII = VideoRecordDataSource.LJII(i);
        if (strLJII != null) {
            linkedHashMap.put("recent_stories", strLJII);
        }
        String strLJFF = VideoRecordDataSource.LJFF(i);
        if (strLJFF != null) {
            linkedHashMap.put("recent_cfs", strLJFF);
        }
        if (num != null) {
            linkedHashMap.put("story2_style", String.valueOf(num.intValue()));
        }
        if (num2 != null) {
            linkedHashMap.put("effect_icon_type", String.valueOf(num2.intValue()));
        }
        return linkedHashMap;
    }
}
