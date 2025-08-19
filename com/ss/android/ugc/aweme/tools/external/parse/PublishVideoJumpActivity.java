package com.ss.android.ugc.aweme.tools.external.parse;

import O.O;
import X.C0UJI;
import X.C1234080i6t;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1348890l64;
import X.C1348950l6A;
import X.C1349060l6L;
import X.C1349080l6N;
import X.C1776250wDM;
import X.C542250L8i;
import X.InterfaceC1655406Tl;
import X.RunnableC1348980l6D;
import Y.ACallableS12S1000000_28;
import Y.ACallableS60S0300000_28;
import Y.AConsumerS115S0100000_28;
import Y.AContinuationS57S0110000_12;
import Y.AObjectS196S0200000_28;
import Y.AObjectS300S0100000_9;
import Y.AObjectS319S0100000_28;
import Y.AObjectS327S0200000_12;
import Y.AObjectS507S0100000_28;
import Y.AObjectS62S1100000_28;
import Y.ARunnableS161S0200000_28;
import Y.ARunnableS18S1300000_28;
import Y.ARunnableS348S0100000_12;
import Y.ARunnableS364S0100000_28;
import Y.ARunnableS49S1100000_28;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.publish.JumpType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.SchemaCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.download.OnCancelListener;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CommonAnchor;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesInfo;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.LiveResponseModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.AnchorInteractionType;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class PublishVideoJumpActivity extends AmeSSActivity {
    public static final /* synthetic */ int P0 = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public Boolean H;
    public String H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f13113J;
    public Boolean K;
    public String L;
    public UnModifyPublishParams L0;
    public long M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f13114O;
    public String P;
    public String Q;
    public String R;
    public boolean S;
    public boolean T;
    public int U;
    public String V;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f13115X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f13116Y;
    public String Z;
    public String a;
    public int b;
    public int c;
    public int d;
    public ProgressDialog e;
    public final TransmitHandler f;
    public Effect g;
    public Disposable h;
    public boolean i;
    public final TransmitHandler j;
    public int k;
    public final RunnableC1348980l6D l;

    /* renamed from: m, reason: collision with root package name */
    public Uri f13117m;
    public String n;
    public String o;
    public String p;
    public JumpType q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f13118t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public int z;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strC4;
        Aweme awemeQueryAweme;
        String strC42;
        String path;
        Uri uri;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.transparent);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        if (getIntent() == null) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "intent null");
            finish();
            return;
        }
        this.M = System.currentTimeMillis();
        this.q = (JumpType) getIntent().getSerializableExtra("jump_type");
        String stringExtra = getIntent().getStringExtra("route_uri");
        if (TextUtils.isEmpty(stringExtra) && getIntent().hasExtra("extra_uri_data") && (uri = (Uri) getIntent().getParcelableExtra("extra_uri_data")) != null) {
            this.f13117m = uri;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f13117m = Uri.parse(stringExtra);
        }
        this.f13118t = c4(getIntent(), this.f13117m, "type");
        this.G = c4(getIntent(), this.f13117m, "shoot_way");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate: videType:");
        sb.append(this.f13118t);
        sb.append(", mRouteUri=");
        sb.append(this.f13117m);
        sb.append(", uri:");
        sb.append(stringExtra);
        CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
        String str = this.G;
        String str2 = this.f13118t;
        Uri data = getIntent().getData();
        boolean zEquals = "studio/composer".equals(data.getHost() + data.getPath());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", "");
        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
        eventMapBuilderNewBuilder.appendParam("acc_type", zEquals ? ProfileManager.VERSION : "0");
        eventMapBuilderNewBuilder.appendParam("start_page", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("custom_shoot_scheme", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity", "com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity", "mobCustomShootScheme", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        Uri data2 = getIntent().getData();
        if (data2 != null && "aweme".equals(data2.getHost()) && (path = data2.getPath()) != null && path.startsWith("/reedit")) {
            this.i = true;
            this.R = getIntent().getStringExtra("id");
        }
        if (this.i) {
            t4();
            try {
                String str3 = this.R;
                C1349060l6L c1349060l6L = new C1349060l6L(this);
                this.h = Single.fromCallable(new ACallableS12S1000000_28(str3, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28(c1349060l6L, 131), new AConsumerS115S0100000_28(c1349060l6L, 132));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if ("original_text".equals(this.f13118t)) {
            EditConfig.Builder builder = new EditConfig.Builder();
            this.F = c4(getIntent(), this.f13117m, "enter_from");
            this.Q = c4(getIntent(), this.f13117m, "react_id");
            String strC43 = c4(getIntent(), this.f13117m, "activity_video_type");
            if (!TextUtils.isEmpty(strC43)) {
                try {
                    this.z = Integer.parseInt(strC43);
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
            this.y = c4(getIntent(), this.f13117m, "activity_extra_json");
            ArrayList arrayList = new ArrayList();
            String stringExtra2 = getIntent().getStringExtra("hash_tags");
            if (!TextUtils.isEmpty(stringExtra2)) {
                try {
                    ArrayList arrayList2 = (ArrayList) new Gson().fromJson(stringExtra2, ArrayList.class);
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (next instanceof String) {
                                arrayList.add((String) next);
                            }
                        }
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            String stringExtra3 = getIntent().getStringExtra("effect_id");
            boolean zEqualsIgnoreCase = "true".equalsIgnoreCase(c4(getIntent(), this.f13117m, "open_new"));
            if (!TextUtils.isEmpty(this.G)) {
                builder.shootWay(this.G);
            }
            if (!TextUtils.isEmpty(this.F)) {
                builder.enterFrom(this.F);
            }
            if (!TextUtils.isEmpty(this.Q)) {
                builder.reactId(this.Q);
            }
            int i = this.z;
            if (i > 0) {
                builder.activityVideoType(Integer.valueOf(i));
            }
            builder.activityExtraJson(this.y);
            if (!TextUtils.isEmpty(stringExtra3)) {
                builder.originTextEffectId(stringExtra3);
            }
            String strC44 = c4(getIntent(), this.f13117m, "anchor");
            if (TextUtils.isEmpty(strC44)) {
                strC44 = c4(getIntent(), this.f13117m, "commerce_data_in_tools_line");
            }
            if (!TextUtils.isEmpty(strC44)) {
                Anchor anchor = new Anchor();
                PublishExtensionModel publishExtensionModelFromString = PublishExtensionModel.fromString(URLDecoder.decode(strC44));
                anchor.setId(publishExtensionModelFromString.anchorId);
                anchor.setContent(publishExtensionModelFromString.anchorContent);
                anchor.setType(publishExtensionModelFromString.anchorBusinessType);
                anchor.setIcon(publishExtensionModelFromString.anchorIcon);
                anchor.setTag(publishExtensionModelFromString.anchorTag);
                anchor.setTitle(publishExtensionModelFromString.anchorTitle);
                anchor.setMpUrl(publishExtensionModelFromString.mpUrl);
                anchor.setOpenUrl(publishExtensionModelFromString.openUrl);
                anchor.setSource(publishExtensionModelFromString.source);
                anchor.setWebUrl(publishExtensionModelFromString.webUrl);
                anchor.setFrom("outer_add");
                builder.nonCommerceAnchor(anchor);
            }
            builder.originTextOpenNew(zEqualsIgnoreCase);
            builder.textHashtagList(arrayList);
            String strC45 = c4(getIntent(), this.f13117m, "hash_tag_for_placeholder");
            if (!TextUtils.isEmpty(strC45)) {
                builder.hashTagForPlaceholder(strC45);
            }
            String strC46 = c4(getIntent(), this.f13117m, "placeholder");
            if (!TextUtils.isEmpty(strC46)) {
                builder.placeholder(strC46);
            }
            String strC47 = c4(getIntent(), this.f13117m, "shoot_enter_from");
            if (!TextUtils.isEmpty(strC47)) {
                builder.shootEnterFrom(strC47);
            }
            try {
                strC42 = c4(getIntent(), this.f13117m, "init_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            int i2 = strC42 != null ? Integer.parseInt(strC42) : 0;
            builder.initType(i2);
            IExternalService.Companion.getOrDefault().asyncService(this, "review_video", new C1348950l6A(this, builder.build()));
            finish();
            return;
        }
        if (!"published_draft_edit".equals(this.f13118t)) {
            if ("memories_edit".equals(this.f13118t)) {
                try {
                    final LaunchConfig launchConfig = (LaunchConfig) GsonUtil.fromJson(c4(getIntent(), this.f13117m, "launch_config"), LaunchConfig.class);
                    if (launchConfig != null) {
                        try {
                            String strC48 = c4(getIntent(), this.f13117m, "memories_info");
                            if (!TextUtils.isEmpty(strC48)) {
                                launchConfig.setMemoriesInfo((MemoriesInfo) GsonUtil.fromJson(strC48, MemoriesInfo.class));
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        final String strC49 = c4(getIntent(), this.f13117m, "composer_config");
                        if (strC49 == null || strC49.isEmpty()) {
                            finish();
                            return;
                        } else {
                            final String strC410 = c4(getIntent(), this.f13117m, "composer_feature");
                            IExternalService.Companion.asyncSpi().execute(new Function1() { // from class: X.0m6g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    PublishVideoJumpActivity publishVideoJumpActivity = this.a;
                                    LaunchConfig launchConfig2 = launchConfig;
                                    String str4 = strC49;
                                    String str5 = strC410;
                                    publishVideoJumpActivity.getClass();
                                    ((IExternalService) obj).memoriesService().launchService().startEditPage(publishVideoJumpActivity, launchConfig2, str4, str5, new C1387720m6h(publishVideoJumpActivity));
                                    return null;
                                }
                            });
                            return;
                        }
                    }
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, "MemoLog", Log.getStackTraceString(e5));
                }
                finish();
                return;
            }
            Uri data3 = getIntent().getData();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(data3.getHost());
            sb2.append(data3.getPath());
            if ("studio/composer".equals(StringBuilderCache.release(sb2))) {
                if (data3.getBooleanQueryParameter("open_auto_test", false)) {
                    LocalTestApi localTestApi = (LocalTestApi) ServiceManagerExt.getOrNull(LocalTestApi.class);
                    if (localTestApi != null) {
                        localTestApi.openComposerAutoTestActivity(this);
                        finish();
                        return;
                    }
                    return;
                }
                if (IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
                    IExternalService.Companion.getOrDefault().composerSchemaService().schemaParser(this, data3.getQueryParameter("config"), data3.getQueryParameter("feature"), data3.getBooleanQueryParameter("auto_test", false), data3.getQueryParameter("auto_test_id"), data3.toString(), new SchemaCallback() { // from class: X.0l6J
                        @Override // com.ss.android.ugc.aweme.services.composer.SchemaCallback
                        public final void finish() {
                            this.LIZ.finish();
                        }
                    });
                    return;
                }
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
                asyncServiceAsyncSpi.withDialog(this);
                asyncServiceAsyncSpi.execute(new AObjectS196S0200000_28(this, data3, 5));
                return;
            }
            if ("share_image_to_story".equals(this.f13118t)) {
                Uri uri2 = this.f13117m;
                Intent intent = getIntent();
                final C1234080i6t c1234080i6t = new C1234080i6t();
                String strC411 = c4(intent, uri2, "image");
                String strC412 = c4(intent, uri2, "commerce_data_in_tools_line");
                String strC413 = c4(intent, uri2, "need_image_icon");
                final Ref.LongRef longRef = new Ref.LongRef();
                VideoShareToDailyListener videoShareToDailyListener = new VideoShareToDailyListener() { // from class: X.0iVi
                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onStart() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final boolean onAllReady() {
                        C1234080i6t c1234080i6t2 = c1234080i6t;
                        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", 0));
                        c1234080i6t2.getClass();
                        C1234080i6t.LIZ(mapMapOf);
                        return c1234080i6t.b.get();
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onAnyFail() {
                        C1234080i6t c1234080i6t2 = c1234080i6t;
                        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", -1));
                        c1234080i6t2.getClass();
                        C1234080i6t.LIZ(mapMapOf);
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onBeforeCompose(Object obj) {
                        VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj);
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onProgress(int i3) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Ref.LongRef longRef2 = longRef;
                        if (jCurrentTimeMillis - longRef2.element > 100) {
                            longRef2.element = jCurrentTimeMillis;
                        }
                    }
                };
                IExternalService.Companion companion = IExternalService.Companion;
                if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().isPublishing() && !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().getPublishParallelAB()) {
                    DmtToast.makeNeutralToast(c1234080i6t.a.getApplicationContext(), R.string.__res_0x7f1119aa).show();
                    C1234080i6t.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", -1)));
                } else {
                    Activity context = c1234080i6t.a;
                    AtomicBoolean canceled = c1234080i6t.b;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(canceled, "canceled");
                    if (strC411 == null) {
                        C542250L8i.LIZJ(false);
                        videoShareToDailyListener.onAnyFail();
                    } else {
                        try {
                            ImageUrlStruct imageUrlStruct = (ImageUrlStruct) GsonUtil.fromJson(strC411, ImageUrlStruct.class);
                            try {
                                CommonAnchor commonAnchor = (CommonAnchor) GsonUtil.fromJson(strC412, CommonAnchor.class);
                                String str4 = RangesKt___RangesKt.random(new IntRange(0, 1), Random.Default) == 0 ? "7104759901850699806" : "6817306094176569346";
                                List<String> list = imageUrlStruct.urlList;
                                if (list == null || imageUrlStruct.uri == null) {
                                    C542250L8i.LIZJ(false);
                                    videoShareToDailyListener.onAnyFail();
                                } else {
                                    Intrinsics.checkNotNull(list);
                                    String str5 = imageUrlStruct.uri;
                                    Intrinsics.checkNotNull(str5);
                                    LandingStrategy landingStrategy = new LandingStrategy(false, null, null);
                                    landingStrategy.setNoLanding(true);
                                    PhotosShareSingleImageComposerKt.LJIIIIZZ(context, new ShareImageToStoryModel(list, str5, "4", "ecommerce_list_h5_share", false, new LinkedHashMap(), landingStrategy, new ArrayList(), null, null, null, null, null, null, str4, new ArrayList(), new com.ss.ugc.aweme.creation.publish.Anchor(commonAnchor.getType(), null, null, commonAnchor.getId(), null, null, null, true, null, AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DEFAULT, new LinkedHashMap(), new LinkedHashMap()), null, null, Boolean.valueOf(Intrinsics.areEqual(strC413, ProfileManager.VERSION)), Float.valueOf(imageUrlStruct.width), Float.valueOf(imageUrlStruct.height), new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList()), canceled, videoShareToDailyListener, "ecommerce_list_h5_share", "click", false, null);
                                }
                            } catch (Exception e6) {
                                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.ext.for1.ph.pho16", "sth5shpho1", "java/lang/Exception", ProfileManager.VERSION);
                                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("startH5SharePhotos:CommonAnchor");
                                sb3.append(e6.getMessage());
                                ToolsLogUtil.e(c1776250wDM, StringBuilderCache.release(sb3));
                                C542250L8i.LIZJ(false);
                                videoShareToDailyListener.onAnyFail();
                            }
                        } catch (Exception e7) {
                            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.ext.for1.ph.pho16", "sth5shpho1", "java/lang/Exception", ProfileManager.VERSION);
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("startH5SharePhotos:imageUrlStruct");
                            sb4.append(e7.getMessage());
                            ToolsLogUtil.e(c1776250wDM2, StringBuilderCache.release(sb4));
                            C542250L8i.LIZJ(false);
                            videoShareToDailyListener.onAnyFail();
                        }
                    }
                }
                finish();
                return;
            }
            if (this.q == null && j4()) {
                this.q = JumpType.LOCAL_VIDEO;
            }
            if (this.q == null) {
                CrashlyticsWrapper.log("PublishVideoJumpActivity", "type null");
                finish();
                return;
            }
            if ("text_mv_template".equals(this.f13118t)) {
                try {
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null) {
                        orNull.downloadVideoService().downloadLoadingResources();
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            int i3 = C0UJI.LIZ[this.q.ordinal()];
            if (i3 == 1) {
                strC4 = c4(getIntent(), this.f13117m, "video_url");
                if (!"highlight".equals(this.f13118t)) {
                    if (j4()) {
                        String strC414 = c4(getIntent(), this.f13117m, "unmodifiable_publish_params");
                        if (!TextUtils.isEmpty(strC414)) {
                            try {
                                this.L0 = (UnModifyPublishParams) new Gson().fromJson(strC414, UnModifyPublishParams.class);
                            } catch (Exception e8) {
                                CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        this.B = c4(getIntent(), this.f13117m, "publishTitle");
                        this.C = c4(getIntent(), this.f13117m, "uid");
                        this.D = c4(getIntent(), this.f13117m, "nickname");
                        this.A = c4(getIntent(), this.f13117m, "image_url");
                        this.E = c4(getIntent(), this.f13117m, "challenge_ids");
                        String strC415 = c4(getIntent(), this.f13117m, "challenge_id");
                        if (TextUtils.isEmpty(this.E) && !TextUtils.isEmpty(strC415)) {
                            this.E = strC415;
                        } else if (!TextUtils.isEmpty(this.E) && !TextUtils.isEmpty(strC415) && !this.E.contains(strC415)) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(this.E);
                            sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb5.append(strC415);
                            this.E = StringBuilderCache.release(sb5);
                        }
                        this.L = c4(getIntent(), this.f13117m, "import_music_id");
                        this.o = c4(getIntent(), this.f13117m, "music_id");
                        this.F = c4(getIntent(), this.f13117m, "enter_from");
                        this.G = c4(getIntent(), this.f13117m, "shoot_way");
                        this.x = c4(getIntent(), this.f13117m, "activity_mob_json");
                        this.y = c4(getIntent(), this.f13117m, "activity_extra_json");
                        this.P = c4(getIntent(), this.f13117m, "diary_activity");
                        this.H0 = c4(getIntent(), this.f13117m, "input_image_resource");
                        this.S = ProfileManager.VERSION.equals(c4(getIntent(), this.f13117m, "open_editing_thumbnail"));
                        this.T = ProfileManager.VERSION.equals(c4(getIntent(), this.f13117m, "disable_add_images"));
                        AwemePaasTargetUtilsKt.call(new AObjectS319S0100000_28(this, 10));
                        String strC416 = c4(getIntent(), this.f13117m, "activity_video_type");
                        if (!TextUtils.isEmpty(strC416)) {
                            try {
                                this.z = Integer.parseInt(strC416);
                            } catch (NumberFormatException e9) {
                                CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            }
                        }
                        String strC417 = c4(getIntent(), this.f13117m, "local_video");
                        String strC418 = c4(getIntent(), this.f13117m, "local_pic");
                        this.I = c4(getIntent(), this.f13117m, "uri");
                        this.f13113J = Boolean.valueOf("true".equalsIgnoreCase(c4(getIntent(), this.f13117m, "disable_music_module")));
                        this.K = Boolean.valueOf("true".equalsIgnoreCase(c4(getIntent(), this.f13117m, "not_add_hash_sticker")));
                        this.W = c4(getIntent(), this.f13117m, "video_id");
                        this.f13115X = "true".equalsIgnoreCase(c4(getIntent(), this.f13117m, "allow_skip_upload"));
                        String strC419 = c4(getIntent(), this.f13117m, "publish_no_landing");
                        this.f13116Y = "true".equalsIgnoreCase(strC419) || ProfileManager.VERSION.equalsIgnoreCase(strC419);
                        this.Z = c4(getIntent(), this.f13117m, "publish_no_landing_schema");
                        this.H = Boolean.valueOf(!(k4() && "true".equalsIgnoreCase(strC418)) && (k4() || !"true".equalsIgnoreCase(strC417)));
                        String strC420 = c4(getIntent(), this.f13117m, "anchor");
                        this.N = strC420;
                        if (TextUtils.isEmpty(strC420)) {
                            this.N = c4(getIntent(), this.f13117m, "commerce_data_in_tools_line");
                        }
                        this.f13114O = c4(getIntent(), this.f13117m, "mv_id");
                        this.Q = c4(getIntent(), this.f13117m, "react_id");
                    }
                } else {
                    this.r = getIntent().getStringExtra("room_time");
                    this.s = getIntent().getStringExtra("room_id");
                    this.u = getIntent().getStringExtra("fragment_id");
                    this.v = getIntent().getStringExtra("shopping_extras");
                    this.w = getIntent().getStringExtra("promotion_id");
                    this.I = Md5Utils.hexDigest(strC4);
                }
            } else if (i3 != 2) {
                strC4 = null;
            } else {
                strC4 = this.f13117m.getQueryParameter("video_url");
                this.n = this.f13117m.getQueryParameter("video_id");
                this.o = this.f13117m.getQueryParameter("music_id");
                this.p = this.f13117m.getQueryParameter("challenge_id");
                if (TextUtils.isEmpty(this.n) || TextUtils.isEmpty(this.o)) {
                    finish();
                    return;
                }
            }
            if (k4()) {
                strC4 = this.A;
            }
            if (AccountProxyService.userService().isLogin() || !AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
                Y3(strC4);
                return;
            } else {
                TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS49S1100000_28(this, strC4, 1));
                return;
            }
        }
        this.R = getIntent().getStringExtra("aweme_id");
        String stringExtra4 = getIntent().getStringExtra("shoot_way");
        this.F = c4(getIntent(), this.f13117m, "enter_from");
        if (!TextUtils.isEmpty(this.R)) {
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 == null || !orNull2.publishService().draftEdit(this.R, this, stringExtra4, this.F)) {
                if ("re_edit_after_publish".equals(this.F)) {
                    DuxToast.showText(getApplicationContext(), "作品草稿丢失，无法修改");
                } else {
                    d4(stringExtra4);
                }
            }
            this.f.postDelayed(new ARunnableS364S0100000_28(this, 26), 1000L);
            return;
        }
        try {
            awemeQueryAweme = DetailFeedServiceImpl.LIZ().queryAweme(this.R, "");
        } catch (Exception e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            awemeQueryAweme = null;
        }
        if ("re_edit_after_publish".equals(this.F) && awemeQueryAweme == null) {
            DuxToast.showText(getApplicationContext(), "作品草稿丢失，无法修改");
        } else {
            d4(stringExtra4);
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        overridePendingTransition(0, 0);
        super.finish();
    }

    public final boolean k4() {
        return "download_pic".equals(this.f13118t);
    }

    public final void Z3() {
        ProgressDialog progressDialog = this.e;
        if (progressDialog != null) {
            try {
                progressDialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.pub2", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.e = null;
        }
    }

    public final void h4() {
        if (isFinishing()) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS364S0100000_28(this, 31));
    }

    public final boolean l4() {
        if ("text_mv_template".equals(this.f13118t) && !TextUtils.isEmpty(this.f13114O) && TextUtils.isDigitsOnly(this.f13114O)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final boolean j4() {
        if (!"download_video".equals(this.f13118t) && !"download_pic".equals(this.f13118t) && !"text_mv_template".equals(this.f13118t) && !"images".equals(this.f13118t)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.h;
        if (disposable != null && !disposable.isDisposed()) {
            this.h.dispose();
        }
        Z3();
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ext.par3.pub2", "com_ss_android_ugc_aweme_tools_external_parse_PublishVideoJumpActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0l6D] */
    public PublishVideoJumpActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PublishVideoJumpActivity_<init>_mHandler");
        this.f = transmitHandler;
        this.i = false;
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "PublishVideoJumpActivity_<init>_mainHandler");
        this.j = transmitHandler2;
        this.l = new Runnable() { // from class: X.0l6D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PublishVideoJumpActivity publishVideoJumpActivity = this.a;
                ProgressDialog progressDialog = publishVideoJumpActivity.e;
                if (progressDialog != null) {
                    progressDialog.setProgress(Math.min(100, Math.max(publishVideoJumpActivity.b, 0)));
                }
            }
        };
        this.H = Boolean.TRUE;
        this.M = -1L;
        this.U = 0;
        this.f13115X = false;
        this.f13116Y = false;
        this.L0 = null;
    }

    public final void t4() {
        long jShowLoadingTimeOut;
        if (isFinishing()) {
            return;
        }
        if (l4()) {
            jShowLoadingTimeOut = 8000;
        } else {
            jShowLoadingTimeOut = 60000;
        }
        if (this.e == null) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                this.e = orNull.downloadVideoService().showLoading(this, new OnCancelListener() { // from class: X.0l6H
                    @Override // com.ss.android.ugc.aweme.services.download.OnCancelListener
                    public final void onCancel() {
                        PublishVideoJumpActivity publishVideoJumpActivity = this.LIZ;
                        publishVideoJumpActivity.Z3();
                        publishVideoJumpActivity.finish();
                    }
                });
                jShowLoadingTimeOut = orNull.downloadVideoService().showLoadingTimeOut();
            } else {
                this.e = DoubleBallLoadingDialog.show(this, DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S, new InterfaceC1655406Tl() { // from class: X.0l6I
                    @Override // X.InterfaceC1655406Tl
                    public final void LIZ() {
                        PublishVideoJumpActivity publishVideoJumpActivity = this.LIZ;
                        publishVideoJumpActivity.Z3();
                        publishVideoJumpActivity.finish();
                    }
                });
            }
        }
        this.e.setIndeterminate(false);
        this.e.setMessage(getResources().getString(R.string.__res_0x7f11263e));
        this.e.setProgress(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.e);
        this.k = 0;
        this.f.postDelayed(new ARunnableS364S0100000_28(this, 29), jShowLoadingTimeOut);
    }

    public final List<Object> B4(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objE4 = jSONArray.get(i);
            if (objE4 instanceof JSONArray) {
                objE4 = B4((JSONArray) objE4);
            } else if (objE4 instanceof JSONObject) {
                objE4 = E4((JSONObject) objE4);
            }
            arrayList.add(objE4);
        }
        return arrayList;
    }

    public final Map<String, Object> E4(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objE4 = jSONObject.get(next);
            if (objE4 instanceof JSONArray) {
                objE4 = B4((JSONArray) objE4);
            } else if (objE4 instanceof JSONObject) {
                objE4 = E4((JSONObject) objE4);
            }
            map.put(next, objE4);
        }
        return map;
    }

    public final void d4(String str) {
        BizData bizData = new BizData();
        bizData.setShootWay(str);
        IExternalService.Companion.getOrDefault().composerService().startCamera(this, new CameraComposer(), new EditComposerCompat(), null, bizData, null, null, null, null);
    }

    public final void Y3(String str) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS348S0100000_12(this, 3));
            finish();
        } else if (l4()) {
            t4();
            a4(true);
        } else {
            if ("images".equals(this.f13118t)) {
                a4(true);
                return;
            }
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi.withDialog(this);
            asyncServiceAsyncSpi.execute(new AObjectS62S1100000_28(this, str, 1));
        }
    }

    public final void a4(boolean z) {
        if (isFinishing()) {
            return;
        }
        if (TextUtils.isEmpty(this.E)) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "no need fetch challenge");
            o4(null, z);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.E.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(Task.callInBackground(new ACallableS12S1000000_28(str, 4)));
            }
        }
        Task.whenAllResult(arrayList).continueWith(new AContinuationS57S0110000_12(this, z, 2), Task.BACKGROUND_EXECUTOR);
    }

    public final void n4(EditConfig editConfig) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", editConfig.getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", editConfig.getShootway());
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", editConfig.getShootEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_from", editConfig.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("activity_video_type", editConfig.getActivityVideoType());
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        String activityMobJson = editConfig.getActivityMobJson();
        if (!TextUtils.isEmpty(activityMobJson)) {
            try {
                for (Map.Entry entry : ((HashMap) E4(new JSONObject(activityMobJson))).entrySet()) {
                    if (entry != null && entry.getKey() != null) {
                        if (entry.getValue() instanceof String) {
                            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        } else {
                            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.pub2", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        IExternalService.Companion.asyncSpi().execute(new AObjectS300S0100000_9(eventMapBuilderNewBuilder, 4));
    }

    public final void q4(final List<AVChallenge> list) {
        int i = C0UJI.LIZ[this.q.ordinal()];
        if (i != 1) {
            if (i == 2) {
                TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS364S0100000_28(this, 25));
                IExternalService.Companion.getOrDefault().asyncService(this, "review_video", new C1349080l6N(this));
                return;
            }
            return;
        }
        if ("images".equals(this.f13118t)) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi.withDialog(this);
            asyncServiceAsyncSpi.execute(new AObjectS196S0200000_28(this, list, 4));
            return;
        }
        if (isFinishing()) {
            return;
        }
        if (!TextUtils.isEmpty(this.o) && TextUtils.isDigitsOnly(this.o)) {
            try {
                final IMusicServiceV2 iMusicServiceV2LIZJ = MusicServiceV2Impl.LIZJ();
                iMusicServiceV2LIZJ.queryMusicById(this.o).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.0l6C
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        final PublishVideoJumpActivity publishVideoJumpActivity = this.a;
                        final List list2 = list;
                        IMusicServiceV2 iMusicServiceV2 = iMusicServiceV2LIZJ;
                        final MusicBuzModel musicBuzModel = (MusicBuzModel) obj;
                        publishVideoJumpActivity.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetch music success:");
                        sb.append(publishVideoJumpActivity.o);
                        CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
                        InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
                        if (interfaceC2259851DQmLJ != null && interfaceC2259851DQmLJ.LIZLLL() && musicBuzModel.music.getPlayUrl() != null && musicBuzModel.music.getPlayUrl().getUrlList() != null) {
                            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === PublishVideoJumpActivity.fetchMusic : start stream download ===");
                            interfaceC2259851DQmLJ.LIZJ(musicBuzModel.music.getPlayUrl(), "PublishVideoJumpActivity", new InterfaceC722480SFn() { // from class: X.0l6B
                                @Override // X.InterfaceC722480SFn
                                public final void onFinish(String str) {
                                }

                                @Override // X.InterfaceC722480SFn
                                public final void onStart() {
                                }

                                @Override // X.InterfaceC722480SFn
                                public final void LIZ(String str) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("stream download music success:");
                                    sb2.append(publishVideoJumpActivity.o);
                                    CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
                                    if (publishVideoJumpActivity.l4()) {
                                        PublishVideoJumpActivity publishVideoJumpActivity2 = publishVideoJumpActivity;
                                        publishVideoJumpActivity2.X3(publishVideoJumpActivity2.c, 100);
                                    }
                                    publishVideoJumpActivity.w4(list2, str, musicBuzModel);
                                }

                                @Override // X.InterfaceC722480SFn
                                public final void onError(String str, String str2) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("stream download music failed:");
                                    sb2.append(publishVideoJumpActivity.o);
                                    CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
                                    if (publishVideoJumpActivity.l4()) {
                                        publishVideoJumpActivity.h4();
                                    } else {
                                        publishVideoJumpActivity.w4(list2, null, null);
                                    }
                                }
                            });
                            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === PublishVideoJumpActivity.fetchMusic : emd stream download ===");
                            return;
                        }
                        C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
                        ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === PublishVideoJumpActivity.fetchMusic : start normal download ===");
                        iMusicServiceV2.LJJII(musicBuzModel, false, new InterfaceC20148213ll() { // from class: X.0l67
                            @Override // X.InterfaceC20148213ll
                            public final void onStart() {
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void onCancel() {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("download music cancel:");
                                sb2.append(publishVideoJumpActivity.o);
                                CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
                                if (publishVideoJumpActivity.l4()) {
                                    publishVideoJumpActivity.h4();
                                } else {
                                    publishVideoJumpActivity.w4(list2, null, null);
                                }
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void onProgress(int i2) {
                                if (publishVideoJumpActivity.l4()) {
                                    PublishVideoJumpActivity publishVideoJumpActivity2 = publishVideoJumpActivity;
                                    publishVideoJumpActivity2.X3(publishVideoJumpActivity2.c, i2);
                                }
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void LIZIZ(DownloadException downloadException) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("download music failed:");
                                sb2.append(publishVideoJumpActivity.o);
                                CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
                                CrashlyticsWrapper.logException(downloadException);
                                if (publishVideoJumpActivity.l4()) {
                                    publishVideoJumpActivity.h4();
                                } else {
                                    publishVideoJumpActivity.w4(list2, null, null);
                                }
                            }

                            @Override // X.InterfaceC20148213ll
                            public final void LIZ(String str, MusicWaveBean musicWaveBean) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("download music success:");
                                sb2.append(publishVideoJumpActivity.o);
                                CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
                                if (publishVideoJumpActivity.l4()) {
                                    PublishVideoJumpActivity publishVideoJumpActivity2 = publishVideoJumpActivity;
                                    publishVideoJumpActivity2.X3(publishVideoJumpActivity2.c, 100);
                                }
                                publishVideoJumpActivity.w4(list2, str, musicBuzModel);
                            }
                        });
                        ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === PublishVideoJumpActivity.fetchMusic : end normal download ===");
                    }
                }, new Consumer() { // from class: X.0l69
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        PublishVideoJumpActivity publishVideoJumpActivity = this.a;
                        List<AVChallenge> list2 = list;
                        publishVideoJumpActivity.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetch music failed:");
                        sb.append(publishVideoJumpActivity.o);
                        CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
                        CrashlyticsWrapper.logException((Throwable) obj);
                        publishVideoJumpActivity.w4(list2, null, null);
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.par3.pub2", "fetmu", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("PublishVideoJumpActivity", O.C("fetch music failed:", this.o));
                CrashlyticsWrapper.logException(e);
                w4(list, null, null);
                return;
            }
        }
        CrashlyticsWrapper.log("PublishVideoJumpActivity", O.C("no need fetch music musicID:", this.o));
        if (l4()) {
            h4();
        } else {
            v4(list, null, null);
        }
    }

    public final void r4(final List<AVChallenge> list) {
        final IExternalService orDefault = IExternalService.Companion.getOrDefault();
        final Uri data = getIntent().getData();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(data.getHost());
        sb.append(data.getPath());
        final String strRelease = StringBuilderCache.release(sb);
        String str = this.G;
        String string = data.toString();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
        eventMapBuilderNewBuilder.appendParam("acc_url", string);
        eventMapBuilderNewBuilder.appendParam("acc_path", strRelease);
        eventMapBuilderNewBuilder.appendParam("type", this.f13118t);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("acc_studio_schema_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity", "com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity", "accStudioSchemaSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        Runnable runnable = new Runnable() { // from class: X.0JYT
            @Override // java.lang.Runnable
            public final void run() {
                PublishVideoJumpActivity publishVideoJumpActivity = this.a;
                IExternalService iExternalService = orDefault;
                String str2 = strRelease;
                Uri uri = data;
                List<AVChallenge> list2 = list;
                publishVideoJumpActivity.getClass();
                if (iExternalService.composerService().getOldSchemaCheckService().needCheckSchema(str2, uri)) {
                    iExternalService.composerService().getOldSchemaCheckService().showCheckDialog(publishVideoJumpActivity, new AObjectS327S0200000_12(publishVideoJumpActivity, list2, 0));
                } else {
                    publishVideoJumpActivity.q4(list2);
                }
            }
        };
        if (orDefault.composerService().getComposerSafeCheckService().needCheck()) {
            orDefault.composerService().getComposerSafeCheckService().check(strRelease, this.G, new AObjectS507S0100000_28(runnable, 16));
        } else {
            runnable.run();
        }
    }

    public final void X3(int i, int i2) {
        int iRound = Math.round((i * 0.75f) + (i2 * 0.25f));
        this.c = i;
        this.d = i2;
        this.k = iRound;
        this.b = iRound;
        Worker.postMain(this.l);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void o4(List<AVChallenge> list, boolean z) {
        if (!z) {
            r4(list);
            return;
        }
        if (!TextUtils.isEmpty(this.f13114O)) {
            if (isFinishing()) {
                return;
            }
            if (!TextUtils.isEmpty(this.f13114O) && TextUtils.isDigitsOnly(this.f13114O)) {
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
                asyncServiceAsyncSpi.withDialog(this);
                asyncServiceAsyncSpi.execute(new AObjectS196S0200000_28(this, list, 6));
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("no need fetchEffect mvId:");
                sb.append(this.f13114O);
                CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
                r4(list);
                return;
            }
        }
        this.f.post(new ARunnableS161S0200000_28(list, this, 6));
    }

    public static String c4(Intent intent, Uri uri, String str) {
        if (intent != null && intent.hasExtra(str)) {
            return intent.getStringExtra(str);
        }
        if (uri != null) {
            return uri.getQueryParameter(str);
        }
        return null;
    }

    public final void w4(List<AVChallenge> list, String str, MusicBuzModel musicBuzModel) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS18S1300000_28(this, list, musicBuzModel, str, 1));
        } else {
            v4(list, str, musicBuzModel);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        LiveResponseModel liveResponseModel;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 8 && i2 == 9) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", " onActivityResult: return finish");
            if (intent != null && (liveResponseModel = (LiveResponseModel) intent.getSerializableExtra("live_highlight_responce")) != null) {
                IExternalService.Companion.getOrDefault().legacyService().legacyRouterService().provideRouterIntentParser().liveCallBack(liveResponseModel.getCode(), liveResponseModel.getType(), liveResponseModel.getStatus());
            }
            finish();
        }
        SceneContextTracker.pop(zPush);
    }

    public final void v4(final List<AVChallenge> list, final String str, final MusicBuzModel musicBuzModel) {
        final IExternalService orDefault = IExternalService.Companion.getOrDefault();
        if (!l4() && !"images".equals(this.f13118t)) {
            IAVInfoService iAVInfoServiceInfoService = orDefault.abilityService().infoService();
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "toEditPage");
            Task.callInBackground(new ACallableS60S0300000_28(this, iAVInfoServiceInfoService, orDefault, 1)).continueWith(new Continuation() { // from class: X.0l68
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    PublishVideoJumpActivity publishVideoJumpActivity = this;
                    IExternalService iExternalService = orDefault;
                    List list2 = list;
                    String str2 = str;
                    MusicBuzModel musicBuzModel2 = musicBuzModel;
                    publishVideoJumpActivity.getClass();
                    if (((Boolean) task.getResult()).booleanValue()) {
                        CrashlyticsWrapper.log("PublishVideoJumpActivity", "realJumpEditPage");
                        iExternalService.asyncService(publishVideoJumpActivity, EnterInfiniBlockUtil.LIVE_HIGHLIGHT, new C1348890l64(musicBuzModel2, iExternalService, publishVideoJumpActivity, str2, list2));
                        return null;
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } else if (!isFinishing()) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "realJumpEditPage");
            orDefault.asyncService(this, EnterInfiniBlockUtil.LIVE_HIGHLIGHT, new C1348890l64(musicBuzModel, orDefault, this, str, list));
        }
    }
}
