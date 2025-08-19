package com.ss.android.ugc.aweme.detail.arch;

import X.C0M2K;
import X.C0UUW;
import X.C0WV9;
import X.C0Y1L;
import X.C20073913Zm;
import X.C20123413hl;
import X.C20123513hm;
import X.C554210Lhg;
import X.InterfaceC20123613hn;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DetailFeedRouter extends SmartRoute {
    public static final Companion Companion = new Companion();
    public final Context LIZ;
    public DetailFeedParam LIZIZ;

    @JvmStatic
    public static final DetailFeedRouter buildRoute(Context context) {
        return Companion.buildRoute(context);
    }

    @Override // com.bytedance.router.SmartRoute
    public void open() {
        String detailEventType;
        DetailFeedParam detailFeedParam = this.LIZIZ;
        if (detailFeedParam != null && (detailEventType = detailFeedParam.getDetailEventType()) != null) {
            C20123413hl.LJ(detailEventType);
        }
        preloadView();
        tryPrerenderVideo();
        super.open();
    }

    public final void preloadView() {
        Activity activityLIZ;
        if (C554210Lhg.LIZ && (activityLIZ = C0WV9.LIZ(this.LIZ)) != null) {
            if (VideoDetailNitaPreloadV4.LIZ()) {
                NitaOptInflate.LJFF(false);
            } else {
                DetailFeedManager.LIZJ(activityLIZ);
            }
        }
    }

    public final void tryPrerenderVideo() {
        C0UUW videoClickPrerenderParams;
        String aid;
        String enterFrom;
        ISimPlayer iSimPlayerLLIIJLIL;
        DetailFeedParam detailFeedParam = this.LIZIZ;
        if (detailFeedParam != null && (videoClickPrerenderParams = detailFeedParam.getVideoClickPrerenderParams()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPrerenderVideo aid ");
            DetailFeedParam detailFeedParam2 = this.LIZIZ;
            if (detailFeedParam2 != null) {
                aid = detailFeedParam2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            StringBuilderCache.release(sb);
            Aweme aweme = videoClickPrerenderParams.LIZ;
            if (aweme == null) {
                return;
            }
            DetailFeedParam detailFeedParam3 = this.LIZIZ;
            if (detailFeedParam3 != null) {
                enterFrom = detailFeedParam3.getEnterFrom();
            } else {
                enterFrom = null;
            }
            IPlayerManager iPlayerManager = videoClickPrerenderParams.LIZIZ;
            if (iPlayerManager != null) {
                iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL();
            } else {
                iSimPlayerLLIIJLIL = null;
            }
            C20073913Zm.LIZJ(aweme, enterFrom, null, iSimPlayerLLIIJLIL);
        }
    }

    public final DetailFeedRouter saveDataWhenRebuild(boolean z) {
        withParam("EZ_SINGLETON_NOT_RELEASE_WHEN_REBUILD", z);
        return this;
    }

    /* loaded from: classes26.dex */
    public static final class Companion {
        @JvmStatic
        public final DetailFeedRouter buildRoute(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new DetailFeedRouter(context);
        }
    }

    public DetailFeedRouter(Context context) {
        super(context);
        this.LIZ = context;
        withUrl("//detail");
    }

    public final DetailFeedRouter animExtension(Class<? extends DetailFeedAnimExtension<? extends FeedParam>> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        withParam(DetailFeedAnimExtension.class.getCanonicalName(), clazz);
        return this;
    }

    public final DetailFeedRouter componentExtension(Class<? extends DetailFeedComponentExtension<? extends FeedParam>> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        withParam(DetailFeedComponentExtension.class.getCanonicalName(), clazz);
        return this;
    }

    public final DetailFeedRouter feedParam(DetailFeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.LIZIZ = feedParam;
        withParam("key_detail_feed_param", feedParam);
        return this;
    }

    public final DetailFeedRouter mobExtension(Class<? extends DetailFeedMobExtension<? extends FeedParam>> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        withParam(DetailFeedMobExtension.class.getCanonicalName(), clazz);
        return this;
    }

    public final DetailFeedRouter uiExtension(Class<? extends DetailFeedUIExtension<? extends FeedParam>> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        withParam(DetailFeedUIExtension.class.getCanonicalName(), clazz);
        return this;
    }

    public final void open(Class<? extends Activity> targetActivity) {
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        preloadView();
        tryPrerenderVideo();
        Intent intentBuildIntent = buildIntent();
        intentBuildIntent.setComponent(new ComponentName(this.LIZ.getPackageName(), targetActivity.getName()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intentBuildIntent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x02ae, code lost:
    
        if (r1 != false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter animConfig(com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimConfig r21) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter.animConfig(com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimConfig):com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter");
    }

    public final DetailFeedRouter continuePlay(IPlayerManager playerManger, long j) {
        Intrinsics.checkNotNullParameter(playerManger, "playerManger");
        C0Y1L.LIZIZ().LIZLLL(playerManger);
        C0Y1L.LIZIZ().LIZJ = j;
        return this;
    }

    public final <T> DetailFeedRouter dataExtension(Class<? extends DetailFeedDataExtension<? extends FeedParam, T>> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        withParam(DetailFeedDataExtension.class.getCanonicalName(), clazz);
        if (t2 != null) {
            C0M2K.LIZJ(this, "key_detail_feed_data_inject", t2);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter listener(com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener r3, androidx.lifecycle.LifecycleOwner r4) {
        /*
            r2 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 != 0) goto L15
            android.content.Context r4 = r2.LIZ
            boolean r0 = r4 instanceof android.app.Activity
            r1 = 0
            if (r0 == 0) goto L20
            android.app.Activity r4 = (android.app.Activity) r4
        L10:
            boolean r0 = r4 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 != 0) goto L15
            r4 = r1
        L15:
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r3, r4)
            java.lang.String r0 = "key_detail_feed_listener"
            X.C0M2K.LIZJ(r2, r0, r1)
            return r2
        L20:
            boolean r0 = r4 instanceof android.view.ContextThemeWrapper
            if (r0 == 0) goto L39
            android.content.ContextWrapper r4 = (android.content.ContextWrapper) r4
            android.content.Context r0 = r4.getBaseContext()
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L39
            android.content.Context r4 = r4.getBaseContext()
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 == 0) goto L39
            android.app.Activity r4 = (android.app.Activity) r4
            goto L10
        L39:
            r4 = r1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter.listener(com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener, androidx.lifecycle.LifecycleOwner):com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter");
    }

    public final DetailFeedRouter addDetailPageReporter(String str, String str2, Map<String, Object> map) {
        InterfaceC20123613hn interfaceC20123613hnLIZJ;
        if (str != null && (((interfaceC20123613hnLIZJ = C20123513hm.LJJIJLIJ.get(str)) != null || (interfaceC20123613hnLIZJ = C20123413hl.LIZJ(str, str2)) != null) && map != null)) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                interfaceC20123613hnLIZJ.LIZJ(entry.getValue(), entry.getKey());
            }
        }
        return this;
    }

    public final void openForResult(int i, Class targetActivity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        preloadView();
        tryPrerenderVideo();
        Intent intentBuildIntent = buildIntent();
        intentBuildIntent.setComponent(new ComponentName(this.LIZ.getPackageName(), targetActivity.getName()));
        Activity activityLIZ = C0WV9.LIZ(this.LIZ);
        if (activityLIZ != null) {
            activityLIZ.startActivityForResult(intentBuildIntent, i, bundle);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intentBuildIntent);
        }
    }
}
