package com.ss.android.ugc.aweme.ad.comment.depend;

import X.C1050820dLJ;
import X.C1060630db8;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdCommentTabServiceImpl implements IAdCommentTabService {
    public static volatile AdCommentTabServiceImpl LIZ;

    public static AdCommentTabServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AdCommentTabServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdCommentTabServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentTabService
    public final boolean LIZIZ(Aweme aweme) {
        AdConvertCommentModel adConvertCommentModelLIZ;
        if (aweme == null || (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme)) == null || !adConvertCommentModelLIZ.getShowConvertFeedbackTag()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentTabService
    public final BaseAdCommentFragment LIZ(Aweme aweme, String str) {
        BaseAdCommentFragment c1060630db8;
        AdConvertCommentModel adConvertCommentModelLIZ;
        if (aweme != null && (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme)) != null && adConvertCommentModelLIZ.getType() == 3) {
            c1060630db8 = new BaseAdCommentFragment() { // from class: X.0db2
                public InterfaceC1050640dL1 x;

                @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/ad/comment/fragment/AdProductCommentFragment";
                }

                @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "AdProductCommentFragment";
                }

                @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment
                public final void doLoadMore() {
                    InterfaceC1050640dL1 interfaceC1050640dL1 = this.x;
                    if (interfaceC1050640dL1 != null && interfaceC1050640dL1.Kv0()) {
                        HV(2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment
                public final Map<String, Object> AV() {
                    AdConvertCommentModel adConvertCommentModelLIZ2;
                    Aweme aweme2 = this.c;
                    if (aweme2 != null && (adConvertCommentModelLIZ2 = AwemeExtensionsKt.LIZ(aweme2)) != null) {
                        long productId = adConvertCommentModelLIZ2.getProductId();
                        HashMap map = new HashMap();
                        map.put("product_id", Long.valueOf(productId));
                        return map;
                    }
                    return null;
                }

                @Override // X.AbstractC1060640db9
                public final void refresh() {
                    String authorUid;
                    String string;
                    AdConvertCommentModel adConvertCommentModelLIZ2;
                    HV(1);
                    Bundle bundle = new Bundle();
                    Aweme aweme2 = this.c;
                    String groupIdForMob = null;
                    if (aweme2 != null) {
                        authorUid = aweme2.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    bundle.putString("author_id", authorUid);
                    Aweme aweme3 = this.c;
                    if (aweme3 != null) {
                        groupIdForMob = aweme3.getGroupIdForMob();
                    }
                    bundle.putString("group_id", groupIdForMob);
                    Aweme aweme4 = this.c;
                    if (aweme4 == null || (adConvertCommentModelLIZ2 = AwemeExtensionsKt.LIZ(aweme4)) == null || (string = Long.valueOf(adConvertCommentModelLIZ2.getProductId()).toString()) == null) {
                        string = "";
                    }
                    bundle.putString("product_id", string);
                    bundle.putString("enter_from", this.o);
                    CommerceService.createICommerceServicebyMonsterPlugin(false).getProductCommentService().LIZ(getContext(), bundle);
                }

                public final void HV(int i) {
                    AdConvertCommentModel adConvertCommentModelLIZ2;
                    InterfaceC1050640dL1 interfaceC1050640dL1;
                    Aweme aweme2 = this.c;
                    if (aweme2 != null && (adConvertCommentModelLIZ2 = AwemeExtensionsKt.LIZ(aweme2)) != null && (interfaceC1050640dL1 = this.x) != null) {
                        if (i == 1) {
                            GV(true);
                            interfaceC1050640dL1.jJ(new C1050590dKw(adConvertCommentModelLIZ2.getProductId(), 0L, null, null, null, 2044));
                        } else {
                            xV().LLLLLILLIL(true);
                            interfaceC1050640dL1.hD(new C1050590dKw(adConvertCommentModelLIZ2.getProductId(), interfaceC1050640dL1.hi(), null, null, null, 2044));
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                public final void onViewCreated(View view, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    super.onViewCreated(view, bundle);
                    InterfaceC1050640dL1 interfaceC1050640dL1LIZIZ = CommerceService.createICommerceServicebyMonsterPlugin(false).getProductCommentService().LIZIZ(this);
                    this.x = interfaceC1050640dL1LIZIZ;
                    if (interfaceC1050640dL1LIZIZ != null) {
                        interfaceC1050640dL1LIZIZ.p01().observe(getViewLifecycleOwner(), new C03L0(new ALambdaS497S0200000_24(this, interfaceC1050640dL1LIZIZ, 10)));
                        interfaceC1050640dL1LIZIZ.Wk0().observe(getViewLifecycleOwner(), new C03L0(new ALambdaS497S0200000_24(interfaceC1050640dL1LIZIZ, this, 11)));
                    }
                    xV().h = this.x;
                }
            };
        } else {
            c1060630db8 = new C1060630db8();
        }
        c1060630db8.o = str;
        c1060630db8.onCommentRootChange(C1050820dLJ.LIZ(aweme));
        return c1060630db8;
    }
}
