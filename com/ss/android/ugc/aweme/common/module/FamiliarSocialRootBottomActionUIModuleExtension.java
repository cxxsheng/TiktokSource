package com.ss.android.ugc.aweme.common.module;

import X.C1020003s3;
import X.InterfaceC19423310s8;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.aggregation.story.module.LightningBottomRecordGuideActionModule;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension;
import com.ss.android.ugc.aweme.feed.uimodule.RecommendMateVideoButtonModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.widget.genericbtn.duet.DuetShootGuideActionModule;
import com.ss.android.ugc.aweme.widget.genericbtn.push.FeedBottomPushGuideButtonModule;
import com.ss.android.ugc.aweme.widget.genericbtn.school.FeedBottomSchoolButtonModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarSocialRootBottomActionUIModuleExtension implements IExtendBottomActionUIModuleExtension {
    public static volatile FamiliarSocialRootBottomActionUIModuleExtension LIZ;

    public static FamiliarSocialRootBottomActionUIModuleExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (FamiliarSocialRootBottomActionUIModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarSocialRootBottomActionUIModuleExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZIZ(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        if (C1020003s3.LIZ(str, "homepage_hot") || C1020003s3.LIZ(str, "homepage_familiar")) {
            InterfaceC19423310s8 interfaceC19423310s8FeedService = RelationService.INSTANCE.feedService();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            arrayList.add(interfaceC19423310s8FeedService.LJIIIIZZ(str2));
        }
        InterfaceC19423310s8 interfaceC19423310s8FeedService2 = RelationService.INSTANCE.feedService();
        if (str == null) {
            str = "";
        }
        RecommendMateVideoButtonModule recommendMateVideoButtonModuleLIZLLL = interfaceC19423310s8FeedService2.LIZLLL(str);
        if (recommendMateVideoButtonModuleLIZLLL != null) {
            arrayList.add(recommendMateVideoButtonModuleLIZLLL);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZ(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        RelationService relationService = RelationService.INSTANCE;
        if (relationService.abService().LJIJ(str) || C1020003s3.LIZ(str, "others_homepage") || C1020003s3.LIZ(str, "from_rec_large_card")) {
            arrayList.add(relationService.feedService().LJIIIZ());
        }
        if (C1020003s3.LIZ(str, "homepage_hot") || C1020003s3.LIZ(str, "homepage_familiar")) {
            InterfaceC19423310s8 interfaceC19423310s8FeedService = relationService.feedService();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            arrayList.add(interfaceC19423310s8FeedService.LJIIIIZZ(str2));
        }
        InterfaceC19423310s8 interfaceC19423310s8FeedService2 = relationService.feedService();
        if (str == null) {
            str = "";
        }
        RecommendMateVideoButtonModule recommendMateVideoButtonModuleLIZLLL = interfaceC19423310s8FeedService2.LIZLLL(str);
        if (recommendMateVideoButtonModuleLIZLLL != null) {
            arrayList.add(recommendMateVideoButtonModuleLIZLLL);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZJ(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        RelationService relationService = RelationService.INSTANCE;
        if (relationService.abService().LJIJ(str) || C1020003s3.LIZ(str, "others_homepage") || C1020003s3.LIZ(str, "from_rec_large_card")) {
            arrayList.add(relationService.feedService().LJIIIZ());
        }
        String str3 = "";
        if (C1020003s3.LIZ(str, "homepage_hot") || C1020003s3.LIZ(str, "homepage_familiar")) {
            InterfaceC19423310s8 interfaceC19423310s8FeedService = relationService.feedService();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            arrayList.add(interfaceC19423310s8FeedService.LJIIIIZZ(str2));
        }
        InterfaceC19423310s8 interfaceC19423310s8FeedService2 = relationService.feedService();
        if (str != null) {
            str3 = str;
        }
        RecommendMateVideoButtonModule recommendMateVideoButtonModuleLIZLLL = interfaceC19423310s8FeedService2.LIZLLL(str3);
        if (recommendMateVideoButtonModuleLIZLLL != null) {
            arrayList.add(recommendMateVideoButtonModuleLIZLLL);
        }
        if (Intrinsics.areEqual("homepage_follow", str)) {
            CommentService.LIZ.getClass();
            QUIModule qUIModuleLJLJLJ = CommentServiceImpl.LLLL().LJLJLJ();
            if (qUIModuleLJLJLJ != null) {
                arrayList.add(qUIModuleLJLJLJ);
            }
        }
        if (C1020003s3.LIZ(str, "homepage_hot") || C1020003s3.LIZ(str, "homepage_familiar")) {
            arrayList.add(NunkiKt.LJ(new FeedBottomSchoolButtonModule(), "FeedBottomSchoolButtonModule"));
        }
        if (C1020003s3.LIZ(str, "homepage_hot")) {
            arrayList.add(NunkiKt.LJ(new FeedBottomPushGuideButtonModule(), "FeedBottomPushGuideButtonModule"));
        }
        if (C1020003s3.LIZ(str, "homepage_hot")) {
            arrayList.add(NunkiKt.LJ(new DuetShootGuideActionModule(), "DuetShootGuideActionModule"));
        }
        arrayList.add(NunkiKt.LJ(new LightningBottomRecordGuideActionModule(), "LightningBottomRecordGuideActionModule"));
        return arrayList;
    }
}
