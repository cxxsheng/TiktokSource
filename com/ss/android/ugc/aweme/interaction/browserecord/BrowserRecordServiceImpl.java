package com.ss.android.ugc.aweme.interaction.browserecord;

import X.AnonymousClass1147;
import X.AnonymousClass1148;
import X.C112O;
import X.C114B;
import X.InterfaceC1402090mTs;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BrowserRecordServiceImpl implements IBrowseRecordService {
    public static volatile BrowserRecordServiceImpl LIZ;

    public static BrowserRecordServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (BrowserRecordServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BrowserRecordServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final boolean LJII() {
        return !C112O.LIZJ.getDisableBrowserRecord();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final Fragment LIZJ(BrowseRecordListDialogParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        BrowseRecordListDialogFragment.Companion.getClass();
        return AnonymousClass1148.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final InterfaceC1402090mTs LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (InterfaceC1402090mTs) ViewModelProviders.of(activity).get(BrowseRecordViewModel.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(java.lang.String r5) {
        /*
            r4 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r3 = 0
            if (r0 != 0) goto L74
            java.lang.String r0 = "personal_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "trends"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "collection_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "privacy_album"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "message"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "video_reply"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "push"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "system_message"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "close_friends_moment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L73
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService r2 = com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService.INSTANCE
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L75
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
        L63:
            boolean r0 = r2.isStoryFlowDetailPage(r1)
            if (r0 != 0) goto L73
        L69:
            if (r5 == 0) goto L74
            com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService r0 = X.C1301950jsM.LIZ
            boolean r0 = r0.LJII(r5)
            if (r0 == 0) goto L74
        L73:
            r3 = 1
        L74:
            return r3
        L75:
            r1 = 0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.BrowserRecordServiceImpl.LJFF(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final InterfaceC1402090mTs LIZ(FragmentActivity activity, C114B view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        return AnonymousClass1147.LIZ(activity, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.Integer r8, java.lang.String r9) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.familiar.setting.PrivacyMapConfig r0 = X.C112O.LIZJ
            boolean r0 = r0.getDisableBrowserRecord()
            r5 = 1
            r4 = r0 ^ 1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isBrowseRecordEnabled "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " awemeFromPage "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " aid "
            r1.append(r0)
            r3 = 0
            if (r7 == 0) goto Lbd
            java.lang.String r0 = r7.getAid()
        L29:
            r1.append(r0)
            java.lang.String r0 = " eventType "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 3
            java.lang.String r0 = "browse_record"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            if (r4 == 0) goto Lc0
            boolean r2 = X.C21629519e6.LJJJJLL(r7)
            if (r8 == 0) goto Lc0
            int r1 = r8.intValue()
            r0 = 2
            if (r1 != r0) goto Lc0
            if (r2 == 0) goto Lc0
            java.lang.String r0 = "personal_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "trends"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "collection_video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "privacy_album"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "message"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "video_reply"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "push"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "system_message"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService r2 = com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService.INSTANCE
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto La4
            r3 = r1
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
        La4:
            boolean r0 = r2.isStoryFlowDetailPage(r3)
            if (r0 != 0) goto Lbc
        Laa:
            java.lang.String r0 = "close_friends_moment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 != 0) goto Lbc
            if (r9 == 0) goto Lc0
            com.ss.android.ugc.aweme.following.fans.IRelationFansToolsService r0 = X.C1301950jsM.LIZ
            boolean r0 = r0.LJII(r9)
            if (r0 == 0) goto Lc0
        Lbc:
            return r5
        Lbd:
            r0 = r3
            goto L29
        Lc0:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.BrowserRecordServiceImpl.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17) {
        /*
            r12 = this;
            r3 = r16
            java.lang.String r5 = "enter_video_play_list"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r4.appendParam(r0, r15)
            java.lang.String r2 = ""
            if (r13 == 0) goto L17
            java.lang.String r1 = r13.getAuthorUid()
            if (r1 != 0) goto L18
        L17:
            r1 = r2
        L18:
            java.lang.String r0 = "author_id"
            r4.appendParam(r0, r1)
            if (r13 == 0) goto L25
            java.lang.String r1 = r13.getAid()
            if (r1 != 0) goto L26
        L25:
            r1 = r2
        L26:
            java.lang.String r0 = "group_id"
            r4.appendParam(r0, r1)
            java.lang.String r1 = "rec_uid"
            java.lang.String r0 = X.C16EO.LJIIJJI(r13)
            r4.appendParam(r1, r0)
            if (r3 != 0) goto L37
            r3 = r2
        L37:
            java.lang.String r0 = "enter_method"
            r4.appendParam(r0, r3)
            java.lang.String r0 = "status"
            r4.appendParam(r0, r14)
            java.lang.String r0 = "previous_page"
            r1 = r17
            r4.appendParam(r0, r1)
            java.lang.String r1 = X.C21629519e6.LJI(r13)
            java.lang.String r0 = "moment_type"
            r4.appendParam(r0, r1)
            if (r13 == 0) goto L86
            boolean r1 = r13.isStory()
            r0 = 1
            if (r1 != r0) goto L86
        L5a:
            java.lang.String r3 = "1"
            java.lang.String r2 = "0"
            if (r0 == 0) goto L84
            r1 = r3
        L61:
            java.lang.String r0 = "is_story"
            r4.appendParam(r0, r1)
            boolean r0 = X.C21629519e6.LJJL(r13)
            if (r0 != 0) goto L6d
            r3 = r2
        L6d:
            java.lang.String r0 = "is_new_story"
            r4.appendParam(r0, r3)
            java.util.Map r6 = r4.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics"
            java.lang.String r8 = "com.ss.android.ugc.aweme.interaction.browserecord.utils.BrowseRecordStatistics"
            java.lang.String r9 = "mobShowBrowseRecordListDialog"
            java.lang.String r10 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r11 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L84:
            r1 = r2
            goto L61
        L86:
            r0 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.BrowserRecordServiceImpl.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.browserecord.IBrowseRecordService
    public final Fragment LIZIZ(String aid, long j, String str, String str2, boolean z, String str3, String str4, String str5, boolean z2) {
        String str6 = str;
        Intrinsics.checkNotNullParameter(aid, "aid");
        AnonymousClass1148 anonymousClass1148 = BrowseRecordListDialogFragment.Companion;
        String str7 = "";
        if (str6 == null) {
            str6 = "";
        } else {
            str7 = str6;
        }
        BrowseRecordListDialogParams browseRecordListDialogParams = new BrowseRecordListDialogParams(aid, j, str2, str7, false, z, str3, str4, str6, false, 0L, Boolean.FALSE, Boolean.valueOf(z2), Boolean.FALSE, str5);
        anonymousClass1148.getClass();
        return AnonymousClass1148.LIZ(browseRecordListDialogParams);
    }
}
