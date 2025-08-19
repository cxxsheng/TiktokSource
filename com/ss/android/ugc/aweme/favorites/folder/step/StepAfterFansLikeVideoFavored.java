package com.ss.android.ugc.aweme.favorites.folder.step;

import X.C09H3;
import X.C10GH;
import X.C368701Oo;
import Y.AConsumerS125S0100000_38;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.favorites.auto_group.IRecommendCollectionFolderService;
import com.ss.android.ugc.aweme.favorites.auto_group.RecommendCollectionFolderContainerRepository;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class StepAfterFansLikeVideoFavored extends C10GH {
    public static final StepAfterFansLikeVideoFavored LJFF = new StepAfterFansLikeVideoFavored();
    public static boolean LJI;

    @Override // X.C10GH
    public final void LJ() {
        String uid = AccountProxyService.userService().getCurUserId();
        if (uid != null && uid.length() != 0 && !StringsKt__StringsKt.isBlank(uid)) {
            Lazy lazy = RecommendCollectionFolderContainerRepository.LIZ;
            String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), new C368701Oo(true));
            Intrinsics.checkNotNullParameter(uid, "uid");
            C09H3.LIZIZ(((IRecommendCollectionFolderService) RecommendCollectionFolderContainerRepository.LIZ.getValue()).getRecommendCollectionFolder(uid, 1, json)).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(172), 45), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(173), 45));
            return;
        }
        this.LIZIZ.LJ();
    }
}
