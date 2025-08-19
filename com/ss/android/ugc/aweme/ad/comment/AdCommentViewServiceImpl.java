package com.ss.android.ugc.aweme.ad.comment;

import X.C0YVN;
import X.C1044600dBH;
import X.C1060660dbB;
import X.C1060670dbC;
import X.C1066270dkE;
import X.C1069200dox;
import X.C1069210doy;
import X.C197L;
import X.C19818112Zc;
import X.C21615119bm;
import X.InterfaceC1564960qiZ;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdCommentViewServiceImpl implements IAdCommentViewService {
    public static volatile AdCommentViewServiceImpl LIZ;

    public static AdCommentViewServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (AdCommentViewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdCommentViewServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdCommentViewService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCommentViewService.class, false);
        if (serviceFromMap != null) {
            return (IAdCommentViewService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService
    public final CommentAdWidget LJ(C1044600dBH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new CommentAdWidget(params);
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService
    public final C1060660dbB LIZJ(Context context, C0YVN params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1060660dbB c1060660dbB = new C1060660dbB(new C1069210doy(context), params.LJIIIIZZ);
        c1060660dbB.a.setEventType(params.LIZLLL);
        return c1060660dbB;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService
    public final C1060660dbB LIZLLL(Context context, C0YVN params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1060660dbB c1060660dbB = new C1060660dbB(new C1069200dox(context, 0), params.LJIIIIZZ);
        c1060660dbB.a.setEventType(params.LIZLLL);
        return c1060660dbB;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService
    public final C197L LIZ(ViewGroup rootView, Fragment fragment, Aweme aweme) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return new C197L(rootView, fragment, aweme);
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService
    public final void LJFF(Context context, Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        HashMap map = new HashMap();
        map.put("comment_id", str);
        C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("comment_ad", "comment_ad_link_show", awemeRawAdLIZIZ, "new_comment");
        c19818112ZcOnAdEventWithRefer.LIZ(map);
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService
    public final void LIZIZ(Context context, Aweme aweme, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null) {
            return;
        }
        C21615119bm c21615119bm = new C21615119bm();
        c21615119bm.LJIIIIZZ(context, aweme, str2);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        HashMap map = new HashMap();
        map.put("comment_id", str);
        C19818112Zc c19818112ZcLIZIZ = AdLogService.LJI().LIZIZ("comment_ad", "click", awemeRawAdLIZIZ, null, Boolean.TRUE, null);
        c19818112ZcLIZIZ.LIZLLL("ad_comment_link", "refer");
        c19818112ZcLIZIZ.LIZ(map);
        c19818112ZcLIZIZ.LJIIIZ();
        AdCommentDependImpl adCommentDependImpl = C1066270dkE.LIZ;
        C1060670dbC c1060670dbC = new InterfaceC1564960qiZ() { // from class: X.0dbC
            @Override // X.InterfaceC1564960qiZ
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1564960qiZ
            public final /* synthetic */ void LIZIZ() {
            }
        };
        adCommentDependImpl.getClass();
        AdCommentDependImpl.LJIILLIIL(context, aweme, c21615119bm, 4, null, c1060670dbC);
    }
}
