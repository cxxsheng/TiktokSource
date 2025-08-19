package com.ss.android.ugc.aweme.tools.external.anchor;

import X.C21629519e6;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.view.View;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DuetFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile DuetFeedAnchorImpl a;

    public static DuetFeedAnchorImpl LIZJ() {
        if (a == null) {
            synchronized (DuetFeedAnchorImpl.class) {
                if (a == null) {
                    a = new DuetFeedAnchorImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 11003;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    public static HashMap LIZLLL(VideoItemParams videoItemParams) {
        String aid;
        Aweme aweme;
        String aid2;
        HashMap map = new HashMap();
        if (C21629519e6.LJJII(videoItemParams.getAweme())) {
            Aweme aweme2 = videoItemParams.getAweme();
            String str = "";
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            map.put("duet_group_id", aid);
            Aweme aweme3 = videoItemParams.getAweme();
            if ((aweme3 != null && (aid2 = aweme3.duetOriginItemId) != null) || ((aweme = videoItemParams.getAweme()) != null && (aid2 = aweme.getAid()) != null)) {
                str = aid2;
            }
            map.put("duet_original_group_id", str);
            map.put("anchor_type", "duet");
            Integer numValueOf = Integer.valueOf(C21629519e6.LIZJ(videoItemParams.getAweme()));
            if (numValueOf.intValue() != -1) {
                map.put("duet_entr_type", String.valueOf(numValueOf.intValue()));
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZLLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIJJI(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    @Deprecated(message = "推荐使用 onPageSelect with 4 params")
    public final void LJIJI(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJFF(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZLLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String string;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("enter_from", videoItemParams.getEventType());
        pairArr[1] = TuplesKt.to("previous_page", videoItemParams.getEventType());
        Integer num = videoItemParams.getAweme().duration;
        String str = "";
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        pairArr[2] = TuplesKt.to("duration", string);
        String aid = videoItemParams.getAweme().getAid();
        if (aid == null) {
            aid = "";
        }
        pairArr[3] = TuplesKt.to("duet_group_id", aid);
        String str2 = videoItemParams.getAweme().duetOriginItemId;
        if (str2 == null) {
            str2 = "";
        }
        pairArr[4] = TuplesKt.to("duet_original_group_id", str2);
        pairArr[5] = TuplesKt.to("anchor_type", "duet");
        String str3 = videoItemParams.getAweme().originDuetResourceUri;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[6] = TuplesKt.to("origin_duet_resource_uri", str3);
        pairArr[7] = TuplesKt.to("duet_entr_type", String.valueOf(C21629519e6.LIZJ(videoItemParams.getAweme())));
        pairArr[8] = TuplesKt.to("anchor_type_real", String.valueOf(anchorInfo.type));
        String str4 = anchorInfo.id;
        if (str4 != null) {
            str = str4;
        }
        pairArr[9] = TuplesKt.to("anchor_id_real", str);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
