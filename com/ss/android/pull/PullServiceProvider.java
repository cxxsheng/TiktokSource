package com.ss.android.pull;

import X.C450450Hei;
import X.C450470Hek;
import android.content.Context;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.pull.PullConfiguration;
import com.bytedance.android.service.manager.pull.PullExternalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.pull.PullScene;
import com.ss.android.pull.constants.PullVersion;

/* loaded from: classes3.dex */
public class PullServiceProvider implements PullExternalService {
    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public void initOnApplication() {
        ((C450450Hei) C450450Hei.LIZ()).LIZLLL().initOnApplication();
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean isUseNewAllianceLocalPushApi() {
        return ((C450450Hei) C450450Hei.LIZ()).LJ().isUseNewAllianceLocalPushApi();
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean isUseNewAllianceRedBadgeApi() {
        return ((C450450Hei) C450450Hei.LIZ()).LJ().isUseNewAllianceRedBadgeApi();
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean isUseNewApi() {
        return ((C450450Hei) C450450Hei.LIZ()).LJ().isUseNewApi();
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean isUseNewOnlineLocalPushApi() {
        return ((C450450Hei) C450450Hei.LIZ()).LJ().isUseNewOnlineLocalPushApi();
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean isUseNewOnlineRedBadgeApi() {
        return ((C450450Hei) C450450Hei.LIZ()).LJ().isUseNewOnlineRedBadgeApi();
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean allowAutoDismissBadge() {
        if (((C450450Hei) C450450Hei.LIZ()).LJI() != PullVersion.V0 && ((C450450Hei) C450450Hei.LIZ()).LJI() != PullVersion.V1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean isNeedRequestOldComposeApi(int i) {
        return ((C450450Hei) C450450Hei.LIZ()).LJ().isNeedRequestOldComposeApi(i);
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public void requestAndShowContent(String str) {
        ((C450450Hei) C450450Hei.LIZ()).LIZLLL().requestAndShowContent(str);
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public void start(PullConfiguration pullConfiguration) {
        ((C450450Hei) C450450Hei.LIZ()).LIZLLL().start(pullConfiguration);
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public boolean isUseNewApi(int i) {
        return ((C450450Hei) C450450Hei.LIZ()).LJ().isUseNewApi(i);
    }

    @Override // com.bytedance.android.service.manager.pull.PullExternalService
    public void setBadgeNumberToPushSdk(Context context, int i, PullScene pullScene) {
        PullVersion pullVersionLJI = ((C450450Hei) C450450Hei.LIZ()).LJI();
        if (pullVersionLJI != PullVersion.V0 && pullVersionLJI != PullVersion.V1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[setBadgeNumberToPushSdk]cur pullVersion is ");
            sb.append(pullVersionLJI);
            sb.append(",show badge by pull service，scene:");
            sb.append(pullScene);
            sb.append(" badgeNumber:");
            sb.append(i);
            C450470Hek.LIZIZ("PullServiceProvider", StringBuilderCache.release(sb));
            ((C450450Hei) C450450Hei.LIZ()).LIZLLL().LIZLLL(context, i, pullScene);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[setBadgeNumberToPushSdk]cur pullVersion is ");
        sb2.append(pullVersionLJI);
        sb2.append(",show badge directly，scene:");
        sb2.append(pullScene);
        sb2.append(" badgeNumber:");
        sb2.append(i);
        C450470Hek.LIZIZ("PullServiceProvider", StringBuilderCache.release(sb2));
        PushServiceManager.get().getIRedBadgeExternalService().applyCount(context, i);
    }
}
