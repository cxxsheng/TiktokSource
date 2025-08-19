package com.ss.android.ugc.aweme;

import X.AbstractC547890LUa;
import X.BinderC280170Ark;
import X.C05MC;
import X.C0LOM;
import X.C0LUW;
import X.C0M3A;
import X.C1280360jJX;
import X.C1341100ktV;
import X.C19435610u7;
import X.C19QF;
import X.C21580619Qz;
import X.C2255431D9m;
import X.C276370Alc;
import X.C445490HSe;
import X.C454070HkY;
import X.C542300L8n;
import X.C556250Lky;
import X.C556470LlK;
import X.C556480LlL;
import X.C782090UfM;
import X.InterfaceC1296520jjb;
import X.InterfaceC1655306Tk;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.PrivacySettingParam;
import com.ss.android.ugc.aweme.detail.model.QueryAwemeDetailParam;
import com.ss.android.ugc.aweme.detail.ui.CreatorAcademyCollectDialog;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity;
import com.ss.android.ugc.aweme.detail.ui.SingleTaskDetailActivity;
import com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.nita.inflate.DetailInflateCommitter;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarSetting;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class DetailFeedServiceImpl implements DetailFeedService {
    public static volatile DetailFeedServiceImpl LIZ;

    public static DetailFeedServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final int getTopBarLayoutId() {
        return R.id.ji__res_0x7f0a4143;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean shouldShowLabelInDetailPageAB() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Class<? extends FragmentActivity> getDetailActivityClass() {
        return DetailActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Class<? extends Activity> getSingleTaskDetailActivity() {
        return SingleTaskDetailActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Class<? extends FragmentActivity> getUltraDetailActivityClass() {
        return UltraDetailActivity.class;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isNeedInterceptShakePushInDetail() {
        return DetailActivity.v1;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean showCreatorAcademyCollectDialog() {
        CreatorAcademyCollectDialog.Companion.getClass();
        return C05MC.LIZ();
    }

    public static DetailFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DetailFeedService.class, false);
        if (serviceFromMap != null) {
            return (DetailFeedService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Object getPersonalBottomNavigation() {
        return new C0LUW(CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new C19QF(), new C21580619Qz(false)}), CollectionsKt__CollectionsJVMKt.listOf(new C19QF()), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new C556480LlL(), new C21580619Qz(false)}), CollectionsKt__CollectionsJVMKt.listOf(new C21580619Qz(false)), CollectionsKt__CollectionsJVMKt.listOf(new C556480LlL())}));
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isBtnCollectView(Object obj) {
        return obj instanceof C1341100ktV;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isLiveDetailActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context instanceof LiveDetailActivity;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Boolean getIsRedBgInCollectView(Object obj) {
        C1341100ktV c1341100ktV;
        if (!(obj instanceof C1341100ktV) || (c1341100ktV = (C1341100ktV) obj) == null) {
            return null;
        }
        return Boolean.valueOf(c1341100ktV.LJ);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final String getTabNameInCollectView(Object obj) {
        C1341100ktV c1341100ktV;
        if (!(obj instanceof C1341100ktV) || (c1341100ktV = (C1341100ktV) obj) == null) {
            return null;
        }
        return c1341100ktV.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void setGeneratedId(int i) {
        DetailActivity.y1.add(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void setReplayGeneratedId(int i) {
        DetailActivity.C1.add(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void showPrivacySettingDialog(PrivacySettingParam privacySettingParam) {
        Intrinsics.checkNotNullParameter(privacySettingParam, "privacySettingParam");
        C2255431D9m.LIZ(privacySettingParam);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void trackDetailPageLaunch(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C556250Lky.LIZ = System.currentTimeMillis();
        C556250Lky.LIZIZ = from;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isCoinPendantDisabled(Activity activity) {
        DetailActivity detailActivity;
        C0M3A c0m3aQ4;
        if ((activity instanceof DetailActivity) && (detailActivity = (DetailActivity) activity) != null && (c0m3aQ4 = detailActivity.q4()) != null && c0m3aQ4.LJJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isDetailActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof DetailActivity) && !(context instanceof UltraDetailActivity)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isDetailActivity(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        if (!Intrinsics.areEqual(DetailActivity.class.getName(), className) && !Intrinsics.areEqual(UltraDetailActivity.class.getName(), className)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(QueryAwemeDetailParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String str = DetailApi.LIZ;
        boolean zIsLocationEnabled = SimpleLocationHelper.isLocationEnabled();
        BatchDetailList batchDetailListBody = DetailApi.LIZIZ.queryBatchAweme(param.LIZJ(), param.LJFF(), param.LJI(), param.LJ(), param.LIZ(), param.LJII(), zIsLocationEnabled ? 1 : 0, param.LIZIZ(), param.LIZLLL()).execute().body();
        Intrinsics.checkNotNullExpressionValue(batchDetailListBody, "queryBatchAwemeWithDetailParam(...)");
        return batchDetailListBody;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2) {
        Aweme awemeLIZIZ = DetailApi.LIZIZ(str, str2);
        Intrinsics.checkNotNullExpressionValue(awemeLIZIZ, "queryAweme(...)");
        return awemeLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void exitDislikeMode(Context context, boolean z) {
        DetailActivity detailActivity;
        C0M3A c0m3aQ4;
        Activity activityLIZJ = null;
        if (context != null) {
            activityLIZJ = C1280360jJX.LIZJ(context);
        }
        if ((activityLIZJ instanceof DetailActivity) && (detailActivity = (DetailActivity) activityLIZJ) != null && (c0m3aQ4 = detailActivity.q4()) != null) {
            c0m3aQ4.LJJLIIIJJI(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean getIsAutoNext(Fragment fragment, Aweme aweme) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return C782090UfM.LIZ(activity).a;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isVideoAnalyzeShown(FeedParam feedParam, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (feedParam != null && C0LOM.LIZ(feedParam)) {
            C556470LlK.LIZ(aweme, feedParam);
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isTopSearchBarShown(Context context, String str) {
        DetailActivity detailActivity;
        C0M3A c0m3aQ4;
        Boolean boolLJIL;
        Activity activityLIZJ = null;
        if (context != null) {
            activityLIZJ = C1280360jJX.LIZJ(context);
        }
        if ((activityLIZJ instanceof DetailActivity) && (detailActivity = (DetailActivity) activityLIZJ) != null && (c0m3aQ4 = detailActivity.q4()) != null && (boolLJIL = c0m3aQ4.LJIL()) != null) {
            return boolLJIL.booleanValue();
        }
        return FeedSearchBarSetting.LIZ(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.DetailFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void moveBottomProgressBarView(android.view.View r5, float r6) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L2a
            r0 = 2131412509(0x7f0ac61d, float:1.8446213E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            if (r2 == 0) goto L2b
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
        L10:
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L24
            r3 = r1
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            if (r3 == 0) goto L24
            android.content.Context r0 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r6)
            int r0 = (int) r0
            r3.bottomMargin = r0
        L24:
            if (r2 == 0) goto L29
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r3)
        L29:
            return
        L2a:
            r2 = r3
        L2b:
            r1 = r3
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.DetailFeedServiceImpl.moveBottomProgressBarView(android.view.View, float):void");
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void handleFilterAwemeInDetail(ViewGroup viewGroup, Aweme aweme) throws Throwable {
        FilterDetail filterDetail;
        boolean z;
        if (viewGroup != null && aweme != null && (filterDetail = aweme.filterDetail) != null) {
            if (filterDetail.authorSecretInfo != null && Intrinsics.areEqual("author_secret", filterDetail.filterReason)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0b45, null, false);
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                C19435610u7 c19435610u7 = new C19435610u7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                FilterDetail filterDetail2 = aweme.filterDetail;
                Intrinsics.checkNotNullExpressionValue(filterDetail2, "filterDetail");
                c19435610u7.LIZ(filterDetail2);
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0866, null, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.in__res_0x7f0a3bc5);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.ioa);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.in__res_0x7f0a3bc6);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            if (!TextUtils.isEmpty(aweme.filterDetail.notice) && !TextUtils.isEmpty(aweme.filterDetail.detailMsg) && !TextUtils.isEmpty(aweme.filterDetail.icon)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) aweme.filterDetail.icon);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                textView.setText(aweme.filterDetail.notice);
                textView2.setText(aweme.filterDetail.detailMsg);
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0813c4);
            lightenImageRequestBuilderLoad2.into(smartImageView);
            lightenImageRequestBuilderLoad2.display();
            textView.setText(R.string.__res_0x7f111a83);
            textView2.setText(R.string.__res_0x7f111a82);
        }
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean preloadView(Activity activity, int i, int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return DetailInflateCommitter.LIZ().preLoadView(activity, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAwemeWithGroupId(String str, String str2, String str3) {
        return DetailApi.LIZ(str, 0, -1, str2, "", str3);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void launchDetailActivity(Context context, Bundle bundle, InterfaceC1296520jjb onDetailViewHolderExitListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(onDetailViewHolderExitListener, "onDetailViewHolderExitListener");
        String strLIZJ = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_SHARE_URL");
        if (!TextUtils.isEmpty(strLIZJ)) {
            bundle.remove("live.intent.extra.PULL_SHARE_URL");
            C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_SHARE_URL", new BinderC280170Ark(strLIZJ));
        }
        Intent intent = new Intent(context, (Class<?>) DetailActivity.class);
        intent.putExtras(bundle);
        DetailActivity.U4(context, intent, null);
        DetailActivity.x1 = onDetailViewHolderExitListener;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void launchActivityUseScaleAnimForLive(Activity activity, Bundle bundle, View view) {
        int i = LiveDetailActivity.L1;
        if (activity != null) {
            if (bundle != null) {
                String strLIZJ = C276370Alc.LIZJ(bundle, "live.intent.extra.PULL_SHARE_URL");
                if (!TextUtils.isEmpty(strLIZJ)) {
                    bundle.remove("live.intent.extra.PULL_SHARE_URL");
                    C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_SHARE_URL", new BinderC280170Ark(strLIZJ));
                }
            }
            Intent intent = new Intent(activity, (Class<?>) LiveDetailActivity.class);
            intent.putExtras(bundle);
            if (view != null) {
                ContextCompat.startActivity(activity, intent, ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight()).toBundle());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2, boolean z) {
        return DetailApi.LIZJ(str, ProfileManager.VERSION, str2, 0, "", -1, z, 0, "", null, 0, "", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0l5Z] */
    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void enterShareEditPage(Context context, Aweme aweme, C542300L8n noticeData) {
        VideoUrlModel playAddrH264;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(noticeData, "noticeData");
        final WeakReference weakReference = new WeakReference(context);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new AtomicBoolean(false);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final ?? r5 = new InterfaceC1655306Tk() { // from class: X.0l5Z
            @Override // X.InterfaceC1655306Tk
            public final void LIZ() {
                objectRef2.element = null;
                objectRef.element.set(true);
            }
        };
        IExternalService.Companion companion = IExternalService.Companion;
        String strCacheDir = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).configService().cacheConfig().cacheDir();
        if (!new File(strCacheDir).exists()) {
            new File(strCacheDir).mkdirs();
        }
        Video video = aweme.getVideo();
        if (video != null && (playAddrH264 = video.getPlayAddrH264()) != null && !CollectionUtils.isEmpty(playAddrH264.getUrlList())) {
            DigestUtils.md5Hex(playAddrH264.getBitRatedRatioUri());
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService();
            VideoShareToDailyListener videoShareToDailyListener = new VideoShareToDailyListener() { // from class: X.0LlT
                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onProgress(int i) {
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final boolean onAllReady() {
                    DoubleBallLoadingDialog doubleBallLoadingDialog = objectRef3.element;
                    if (doubleBallLoadingDialog != null) {
                        doubleBallLoadingDialog.dismiss();
                        return true;
                    }
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onAnyFail() {
                    DoubleBallLoadingDialog doubleBallLoadingDialog = objectRef3.element;
                    if (doubleBallLoadingDialog != null) {
                        doubleBallLoadingDialog.dismiss();
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onBeforeCompose(Object obj) {
                    VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj);
                }
            };
            Object obj = weakReference.get();
            if ((obj instanceof Activity) && (activity = (Activity) obj) != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0ky1
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = weakReference.get();
                        if (context2 != null) {
                            Ref.ObjectRef<DoubleBallLoadingDialog> objectRef4 = objectRef3;
                            C1348580l5Z c1348580l5Z = r5;
                            C1343890ky0 c1343890ky0 = DoubleBallLoadingDialog.Companion;
                            DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
                            c1343890ky0.getClass();
                            ?? LIZIZ = C1343890ky0.LIZIZ(context2, cancelType, c1348580l5Z);
                            objectRef4.element = LIZIZ;
                            LIZIZ.setMessage(ResUtilKt.getString(R.string.__res_0x7f112414));
                        }
                    }
                });
            }
            if (aweme.getAwemeType() == 68) {
                Context context2 = (Context) weakReference.get();
                if (context2 != null) {
                    ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJIL(context2, aweme, aweme.getShareLocalData().getDailyPhotosSharePos(), (AtomicBoolean) objectRef.element, videoShareToDailyListener, "", "", false, noticeData);
                    return;
                }
                return;
            }
            Context context3 = (Context) weakReference.get();
            if (context3 == null) {
                return;
            }
            ToolsExternalBusinessServiceImpl.LJJJJZI().LJIIJJI(context3, aweme, (AtomicBoolean) objectRef.element, videoShareToDailyListener, "", "", false, noticeData);
        }
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String awemeType, String originType) {
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(originType, "originType");
        boolean z = C454070HkY.LIZ().getDislikeBarData().LIZ;
        C454070HkY.LIZ().removePushDislikeBarData();
        return DetailApi.LIZJ(str, awemeType, originType, 0, "0", -1, false, z ? 1 : 0, "", null, 0, "", "");
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2, int i, String tabIndex) {
        Intrinsics.checkNotNullParameter(tabIndex, "tabIndex");
        return DetailApi.LIZ(str, i, 0, str2, tabIndex, "");
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4) {
        boolean z = C454070HkY.LIZ().getDislikeBarData().LIZ;
        C454070HkY.LIZ().removePushDislikeBarData();
        BatchDetailList batchDetailListLIZLLL = DetailApi.LIZLLL(z ? 1 : 0, str, str2, "", str3, str4, "");
        Intrinsics.checkNotNullExpressionValue(batchDetailListLIZLLL, "queryBatchAweme(...)");
        return batchDetailListLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4, boolean z) {
        BatchDetailList batchDetailListLIZLLL = DetailApi.LIZLLL(z ? 1 : 0, str, str2, "", str3, str4, "");
        Intrinsics.checkNotNullExpressionValue(batchDetailListLIZLLL, "queryBatchAweme(...)");
        return batchDetailListLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAwemeWithMetaParams(String str, String str2, String str3, String str4, String str5) {
        boolean z = C454070HkY.LIZ().getDislikeBarData().LIZ;
        C454070HkY.LIZ().removePushDislikeBarData();
        BatchDetailList batchDetailListLIZLLL = DetailApi.LIZLLL(z ? 1 : 0, str, str2, str3, str4, str5, "");
        Intrinsics.checkNotNullExpressionValue(batchDetailListLIZLLL, "queryBatchAweme(...)");
        return batchDetailListLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4, String str5) {
        boolean z = C454070HkY.LIZ().getDislikeBarData().LIZ;
        C454070HkY.LIZ().removePushDislikeBarData();
        BatchDetailList batchDetailListLIZLLL = DetailApi.LIZLLL(z ? 1 : 0, str, str2, "", str3, str4, str5);
        Intrinsics.checkNotNullExpressionValue(batchDetailListLIZLLL, "queryBatchAweme(...)");
        return batchDetailListLIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[Catch: Exception -> 0x0080, TRY_ENTER, TryCatch #0 {Exception -> 0x0080, blocks: (B:21:0x005c, B:24:0x0064, B:25:0x0072), top: B:35:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072 A[Catch: Exception -> 0x0080, TRY_LEAVE, TryCatch #0 {Exception -> 0x0080, blocks: (B:21:0x005c, B:24:0x0064, B:25:0x0072), top: B:35:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0081 -> B:34:0x008c). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.DetailFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.detail.model.BatchDetailList queryBatchAwemeWithPushIds(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18) {
        /*
            r13 = this;
            com.ss.android.ugc.awemepushapi.IPushApi r0 = X.C454070HkY.LIZ()
            X.0HkU r0 = r0.getDislikeBarData()
            boolean r11 = r0.LIZ
            com.ss.android.ugc.awemepushapi.IPushApi r0 = X.C454070HkY.LIZ()
            r0.removePushDislikeBarData()
            java.lang.String r0 = com.ss.android.ugc.aweme.detail.api.DetailApi.LIZ
            java.lang.String r0 = "chat"
            r5 = r17
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L32
            r9 = 3
        L1e:
            r12 = 0
        L1f:
            java.lang.String r0 = "co_publish"
            boolean r0 = r0.equals(r5)
            java.lang.String r7 = ""
            if (r0 != 0) goto L5c
            java.lang.String r0 = "message"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L8c
            goto L5c
        L32:
            java.lang.String r0 = "anti_addiction_aweme"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L41
            boolean r12 = com.ss.android.ugc.aweme.experiment.AddictionAwemeOptimizationAB.LIZ()
            r9 = 20
            goto L1f
        L41:
            java.lang.String r0 = "anti_addiction_aweme_preview"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L50
            boolean r12 = com.ss.android.ugc.aweme.experiment.AddictionAwemeOptimizationAB.LIZ()
            r9 = 21
            goto L1f
        L50:
            boolean r0 = com.ss.android.ugc.aweme.creator.config.CreatorClassSettings.LIZ(r5)
            if (r0 == 0) goto L59
            r9 = 430(0x1ae, float:6.03E-43)
            goto L1e
        L59:
            r9 = 0
            r12 = 0
            goto L1f
        L5c:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L80
            java.lang.String r1 = "accept_cocreate_source"
            if (r0 != 0) goto L72
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L80
            r0.<init>(r7)     // Catch: java.lang.Exception -> L80
            org.json.JSONObject r0 = r0.put(r1, r5)     // Catch: java.lang.Exception -> L80
            java.lang.String r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L80
            goto L8c
        L72:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L80
            r0.<init>()     // Catch: java.lang.Exception -> L80
            org.json.JSONObject r0 = r0.put(r1, r5)     // Catch: java.lang.Exception -> L80
            java.lang.String r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L80
            goto L8c
        L80:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.de.api.det8"
            java.lang.String r0 = "queryBatchAwemeWithPushIds"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L8c:
            boolean r10 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.isLocationEnabled()
            boolean r0 = com.ss.android.ugc.awemepushapi.settings.PushLandingMonitorExperiment.LIZ()
            r8 = r18
            r6 = r16
            r3 = r14
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.detail.api.DetailApi$IDetailApi r0 = com.ss.android.ugc.aweme.detail.api.DetailApi.LIZIZ
            r1 = r3
            r2 = r5
            r3 = r6
            r4 = r7
            r5 = r8
            r6 = r9
            r7 = r10
            r8 = r11
            r9 = r12
            com.bytedance.retrofit2.Call r0 = r0.queryBatchAweme(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            com.bytedance.retrofit2.SsResponse r0 = r0.execute()
            java.lang.Object r1 = r0.body()
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r1 = (com.ss.android.ugc.aweme.detail.model.BatchDetailList) r1
            com.ss.android.ugc.aweme.detail.api.DetailApi.LJI(r1)
        Lb7:
            java.lang.String r0 = "queryBatchAwemeWithPushIds(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Lbd:
            com.ss.android.ugc.aweme.detail.api.DetailApi$IDetailApi r2 = com.ss.android.ugc.aweme.detail.api.DetailApi.LIZIZ
            r4 = r15
            com.bytedance.retrofit2.Call r0 = r2.queryBatchAwemeWithPushIds(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            com.bytedance.retrofit2.SsResponse r0 = r0.execute()
            java.lang.Object r1 = r0.body()
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r1 = (com.ss.android.ugc.aweme.detail.model.BatchDetailList) r1
            goto Lb7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.DetailFeedServiceImpl.queryBatchAwemeWithPushIds(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.detail.model.BatchDetailList");
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2, int i, String tabIndex, boolean z, String awemeType, String sceneFrom) {
        Intrinsics.checkNotNullParameter(tabIndex, "tabIndex");
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(sceneFrom, "sceneFrom");
        return DetailApi.LIZJ(str, awemeType, str2, i, tabIndex, 0, false, z ? 1 : 0, sceneFrom, "", 0, "", "");
    }
}
