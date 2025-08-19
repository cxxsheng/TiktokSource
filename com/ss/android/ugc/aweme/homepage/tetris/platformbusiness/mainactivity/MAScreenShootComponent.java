package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C039G;
import X.C03CW;
import X.C0O4K;
import X.C207627166k;
import X.C207628166l;
import X.C2320431FlW;
import X.C500380Jd3;
import X.InterfaceC1490310omA;
import Y.AComparatorS64S0000000_10;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.ScreenShootCommentMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.ScreenShootQrUploadSetting;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAScreenShootComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.external.IQrCodeService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS39S0000100_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes38.dex */
public final class MAScreenShootComponent extends BaseComponent<ViewModel> {
    public static final List<String> g;
    public static final /* synthetic */ Collection h;
    public long a;
    public IQrCodeService b;
    public String c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(117));
    public final C207628166l e = new InterfaceC1490310omA() { // from class: X.166l
        @Override // X.InterfaceC1490310omA
        public final void LIZIZ(int i, long j, String relativePath) {
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        }

        @Override // X.InterfaceC1490310omA
        public final void LIZ(final int i, final long j, final String absolutePath, String relativePath) {
            Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            C1490320omB.LIZ(this, absolutePath, relativePath, j, i);
            if ((i & 2) == 0) {
                final MAScreenShootComponent mAScreenShootComponent = this.a;
                mAScreenShootComponent.getClass();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (((Boolean) ScreenShootQrUploadSetting.LIZ.getValue()).booleanValue()) {
                    AwemeAdRankUtilsKt.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAScreenShootComponent$onScreenshot$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            String str;
                            List listScanPicture$default;
                            C207627166k c207627166k;
                            boolean zLJJLIIIJLLLLLLLZ;
                            boolean z;
                            int i2 = 0;
                            if ((i & 1) != 0) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                MAScreenShootComponent mAScreenShootComponent2 = mAScreenShootComponent;
                                String str2 = absolutePath;
                                mAScreenShootComponent2.getClass();
                                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                List<BdMediaItem> images = BdMediaFileSystem.getImages(applicationContext, null, null, "date_added", -1, -1);
                                Intrinsics.checkNotNullExpressionValue(images, "getImages(...)");
                                BdMediaItem bdMediaItem = (BdMediaItem) CollectionsKt___CollectionsKt.firstOrNull(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(images), new ALambdaS39S0000100_42(jCurrentTimeMillis2, 3)), new AComparatorS64S0000000_10(15)), 10)));
                                if (bdMediaItem != null) {
                                    String strConvertUriToPath = BdFileUtils.convertUriToPath(applicationContext, bdMediaItem.getUri());
                                    if (strConvertUriToPath == null) {
                                        strConvertUriToPath = "";
                                    }
                                    if (Intrinsics.areEqual(mAScreenShootComponent2.c, strConvertUriToPath)) {
                                        CrashlyticsWrapper.log(6, "MAScreenShootComponent", "same path");
                                        c207627166k = new C207627166k("", false);
                                    } else {
                                        IPoiService iPoiService = (IPoiService) mAScreenShootComponent2.d.getValue();
                                        if (iPoiService != null) {
                                            zLJJLIIIJLLLLLLLZ = iPoiService.LJJLIIIJLLLLLLLZ(strConvertUriToPath);
                                        } else {
                                            zLJJLIIIJLLLLLLLZ = false;
                                        }
                                        long j2 = jCurrentTimeMillis2 - bdMediaItem.f5104m;
                                        if (j2 < 8000) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("tryRefreshData, pathAvailable: ");
                                        sb.append(zLJJLIIIJLLLLLLLZ);
                                        sb.append(", realInterval: ");
                                        sb.append(j2);
                                        sb.append(", timeAvailable: ");
                                        sb.append(z);
                                        sb.append(", pathRefresh=");
                                        sb.append(Intrinsics.areEqual(strConvertUriToPath, str2));
                                        CrashlyticsWrapper.log(4, "MAScreenShootComponent", StringBuilderCache.release(sb));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("tryRefreshData: newPath: ");
                                        sb2.append(strConvertUriToPath);
                                        sb2.append(", oldPath: ");
                                        sb2.append(str2);
                                        ALog.d("MAScreenShootComponent", StringBuilderCache.release(sb2));
                                        if (zLJJLIIIJLLLLLLLZ && z) {
                                            mAScreenShootComponent2.c = strConvertUriToPath;
                                            c207627166k = new C207627166k(strConvertUriToPath, true);
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("tryRefreshData but verify failed, interval: ");
                                            sb3.append(j2);
                                            sb3.append(", path: ");
                                            sb3.append(strConvertUriToPath);
                                            sb3.append(", oldPath: ");
                                            sb3.append(str2);
                                            CrashlyticsWrapper.log(6, "MAScreenShootComponent", StringBuilderCache.release(sb3));
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("tryRefreshData but verify failed, interval: ");
                                            sb4.append(j2);
                                            sb4.append(", path: ");
                                            sb4.append(strConvertUriToPath);
                                            sb4.append(", oldPath: ");
                                            sb4.append(str2);
                                            Ensure.ensureNotReachHere(new Exception(StringBuilderCache.release(sb4)), "MAScreenShootComponent_VERIFY_FAILED");
                                            c207627166k = new C207627166k("", false);
                                        }
                                    }
                                } else {
                                    c207627166k = new C207627166k("", false);
                                }
                                if (c207627166k.LIZIZ) {
                                    str = c207627166k.LIZ;
                                }
                                return Unit.INSTANCE;
                            }
                            str = absolutePath;
                            IQrCodeService iQrCodeService = mAScreenShootComponent.b;
                            if (iQrCodeService != null) {
                                listScanPicture$default = IQrCodeService.DefaultImpls.scanPicture$default(iQrCodeService, str, true, false, 4, null);
                            } else {
                                listScanPicture$default = null;
                            }
                            StringBuilder sb5 = new StringBuilder();
                            if (listScanPicture$default != null) {
                                for (Object obj : listScanPicture$default) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    sb5.append((String) obj);
                                    if (i2 != CollectionsKt__CollectionsKt.getLastIndex(listScanPicture$default)) {
                                        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    }
                                    i2 = i3;
                                }
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("onScreenshot: scan result = ");
                            sb6.append((Object) sb5);
                            CrashlyticsWrapper.log(4, "MAScreenShootComponent", StringBuilderCache.release(sb6));
                            MAScreenShootComponent mAScreenShootComponent3 = mAScreenShootComponent;
                            long j3 = jCurrentTimeMillis;
                            long j4 = j;
                            String string = sb5.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            mAScreenShootComponent3.LLI(j3, j4, string);
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    mAScreenShootComponent.LLI(jCurrentTimeMillis, j, "");
                }
            }
        }
    };
    public Function0<Unit> f;

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAScreenShootComponent";
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
        g = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLI(long r9, long r11, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAScreenShootComponent.LLI(long, long, java.lang.String):void");
    }

    public static void LLFZ(EventMapBuilder eventMapBuilder, FragmentActivity fragmentActivity, Aweme aweme, String str) {
        Integer numValueOf;
        Long lValueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        Display defaultDisplay;
        int rotation;
        LVideoHighLight lVideoHighLight;
        String str6;
        LVideoHighLight lVideoHighLight2;
        EpisodeInfoStructNew episodeInfoStructNew;
        AlbumInfoStruct albumInfoStruct;
        EpisodeInfoStructNew episodeInfoStructNew2;
        AlbumInfoStruct albumInfoStruct2;
        int i = 1;
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            eventMapBuilder.appendParam("enter_from", str);
            eventMapBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            String str7 = "";
            if (lVideoBriefStruct == null || (albumInfoStruct2 = lVideoBriefStruct.albumInfo) == null) {
                numValueOf = "";
            } else {
                numValueOf = Integer.valueOf(albumInfoStruct2.groupSource);
            }
            eventMapBuilder.appendParam("group_source", numValueOf);
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 == null || (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) == null) {
                lValueOf = "";
            } else {
                lValueOf = Long.valueOf(episodeInfoStructNew2.episodeType);
            }
            eventMapBuilder.appendParam("episode_type", lValueOf);
            LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
            if (lVideoBriefStruct3 == null || (albumInfoStruct = lVideoBriefStruct3.albumInfo) == null || (str2 = albumInfoStruct.albumId) == null) {
                str2 = "";
            }
            eventMapBuilder.appendParam("album_id", str2);
            LVideoBriefStruct lVideoBriefStruct4 = aweme.lvideoBrief;
            if (lVideoBriefStruct4 == null || (episodeInfoStructNew = lVideoBriefStruct4.episodeInfo) == null || (str3 = episodeInfoStructNew.episodeId) == null) {
                str3 = "";
            }
            eventMapBuilder.appendParam("episode_id", str3);
            LVideoBriefStruct lVideoBriefStruct5 = aweme.lvideoBrief;
            if (lVideoBriefStruct5 == null || (lVideoHighLight2 = lVideoBriefStruct5.highLightInfo) == null || (str4 = lVideoHighLight2.highlightEpisodeId) == null) {
                str4 = "";
            }
            eventMapBuilder.appendParam("highlight_id", str4);
            LVideoBriefStruct lVideoBriefStruct6 = aweme.lvideoBrief;
            if (lVideoBriefStruct6 != null && (lVideoHighLight = lVideoBriefStruct6.highLightInfo) != null && (str6 = lVideoHighLight.highlightItemId) != null) {
                str7 = str6;
            }
            eventMapBuilder.appendParam("highlight_item_id", str7);
            WindowManager windowManager = fragmentActivity.getWindowManager();
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && ((rotation = defaultDisplay.getRotation()) == 1 || rotation == 3)) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            eventMapBuilder.appendParam("is_landscape_status", str5);
        }
        String strLIZ = C500380Jd3.LIZ();
        eventMapBuilder.appendParam("ss_id", strLIZ);
        boolean zIsPersonalRecommendOn = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        if (zIsPersonalRecommendOn) {
            eventMapBuilder.appendParam("is_personal_recommand_on", String.valueOf(zIsPersonalRecommendOn));
            if (aweme == null) {
                i = 0;
            } else if (aweme.getAwemeType() == 68) {
                i = 37;
            }
            eventMapBuilder.appendParam("schema_type", i);
            TrackerAttributionWrapper.LJFF("screenshoot_click", eventMapBuilder.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, str)), "com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAScreenShootComponent", "com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAScreenShootComponent", "mobScreenShoot", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V");
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLLIIII(fragmentActivity, new ScreenShootCommentMobParam(0, aweme, str, strLIZ, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                CrashlyticsWrapper.log(5, "MAScreenShootComponent", "onCreate: user not agree privacy policy");
                this.f = new ALambdaS873S0100000_42(this, 282);
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).addUserAgreePrivacyListener(this.f);
                return;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.TRUE;
            }
            boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            if (((Boolean) ScreenShootQrUploadSetting.LIZ.getValue()).booleanValue()) {
                C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IExternalService.class).LIZIZ(zBooleanValue);
                c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.166m
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                    public final void onSuccess(Object obj, String str) {
                        IQrCodeService iQrCodeServiceQrCodeService;
                        IExternalService iExternalService = (IExternalService) obj;
                        MAScreenShootComponent mAScreenShootComponent = this.LIZ;
                        if (iExternalService != null) {
                            iQrCodeServiceQrCodeService = iExternalService.qrCodeService();
                        } else {
                            iQrCodeServiceQrCodeService = null;
                        }
                        mAScreenShootComponent.b = iQrCodeServiceQrCodeService;
                    }
                });
                c2320431FlWLIZIZ.justPrepare("MAScreenShootComponent");
            }
            LegoExecutor.INSTANCE.requestExecutor(RequestType.IDLE).execute(new Runnable() { // from class: X.166n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MAScreenShootComponent mAScreenShootComponent = this.a;
                    mAScreenShootComponent.getClass();
                    PoiServiceImpl.LLJJJJLIIL().LJJJI(mAScreenShootComponent.e);
                }
            });
            return;
        }
        if (i == 102) {
            PoiServiceImpl.LLJJJJLIIL().LJJIJ(this.e);
            Function0<Unit> function0 = this.f;
            if (function0 != null) {
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).removeUserAgreePrivacyCallback(function0);
            }
            this.f = null;
        }
    }
}
