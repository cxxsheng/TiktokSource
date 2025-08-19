package com.ss.android.ugc.aweme.feed.preload.refactor;

import X.C098S;
import X.C1024140ceH;
import X.C1024150ceI;
import X.C175100f4;
import X.InterfaceC1024300ceX;
import Y.AConsumerS110S0100000_23;
import android.text.TextUtils;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.ALambdaS199S1100000_23;
import kotlin.jvm.internal.ALambdaS50S0100100_23;

/* loaded from: classes17.dex */
public abstract class FamiliarFeedCacheBaseManager extends FamiliarFeedStashBaseManager {
    public Disposable f;
    public String g;

    @Override // X.InterfaceC1024260ceT
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1024260ceT
    public final FamiliarFeedStashType LJIIIZ() {
        return FamiliarFeedStashType.CACHE;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final boolean LJJIIJZLJL() {
        return C175100f4.LIZ;
    }

    @Override // X.InterfaceC1024260ceT
    public final void LIZ() {
        this.a = null;
        this.g = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final boolean LJIJJLI() {
        if (FamiliarFeedStashBaseManager.LJIL()) {
            return false;
        }
        return super.LJIJJLI();
    }

    @Override // X.InterfaceC1024260ceT
    public final long LJFF() {
        TimeUnit timeUnit = TimeUnit.DAYS;
        C1024140ceH c1024140ceH = C1024150ceI.LIZ;
        int iLIZIZ = C1024150ceI.LIZ.LIZIZ();
        if (iLIZIZ <= 0) {
            iLIZIZ = 999999;
        }
        return timeUnit.toMillis(iLIZIZ);
    }

    public final void LJJIJL(String str) {
        LJJIJ(new ALambdaS199S1100000_23(this, str, 3));
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIILLIIL(FamiliarFeedList familiarFeedList) {
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1;
        super.LJIILLIIL(familiarFeedList);
        if (SettingsManager.getInstance().getBooleanValue("familiar_cache_not_filter_story24", false)) {
            aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(269);
        } else {
            aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(270);
        }
        familiarFeedList.LJLIIL(aFLambdaS353S0000000_1);
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager
    public final void LJIILL(FamiliarFeedList familiarFeedList) {
        List<FamiliarFeed> items;
        Boolean boolValueOf;
        Aweme aweme;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            for (BaseFlowFeed baseFlowFeed : items) {
                Aweme aweme2 = baseFlowFeed.getAweme();
                if (aweme2 != null) {
                    boolValueOf = Boolean.valueOf(aweme2.isFamiliarGroup());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf) && (aweme = baseFlowFeed.getAweme()) != null) {
                    aweme.setFamiliarGroup(0);
                    aweme.setFamiliarGroupStruct(null);
                    aweme.setStoryGroup(null);
                }
            }
        }
        super.LJIILL(familiarFeedList);
    }

    @Override // com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager, X.InterfaceC1024260ceT
    public final FamiliarFeedList LJ(boolean z) throws Throwable {
        Aweme aweme;
        String aid;
        FamiliarDownloaderCache familiarDownloaderCache;
        String strLJIILJJIL;
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        if (LJIJJLI()) {
            LJIIL();
            LJJIJL(AccountProxyService.userService().getCurUserId());
            if (z) {
                LJJII(1);
            }
            return null;
        }
        LJJIJIL("getFeedListData");
        FamiliarFeedList familiarFeedList = this.a;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            aweme = baseFlowFeed.getAweme();
        } else {
            aweme = null;
        }
        InterfaceC1024300ceX interfaceC1024300ceXLJII = LJII();
        if ((interfaceC1024300ceXLJII instanceof FamiliarDownloaderCache) && (familiarDownloaderCache = (FamiliarDownloaderCache) interfaceC1024300ceXLJII) != null && (strLJIILJJIL = FamiliarDownloaderCache.LJIILJJIL(aweme)) != null && strLJIILJJIL.length() != 0 && familiarDownloaderCache.LJIILIIL().length() != 0 && familiarDownloaderCache.LJIIL().length() != 0) {
            BdFile bdFile = new BdFile("y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5c+baWVP2GFL6LH940HpM7zcbGmHdDg2LtpV6a/S");
            if (bdFile.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(FamiliarFeedStashType.CACHE);
                sb.append(" - move entire video back to stash cache: ");
                sb.append(familiarDownloaderCache.LJIIL());
                sb.append(" -> ");
                sb.append(familiarDownloaderCache.LJIILIIL());
                familiarDownloaderCache.LJIIJ(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(familiarDownloaderCache.LJIIL());
                sb2.append(".mdl");
                BdFile bdFile2 = new BdFile(bdFile, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(familiarDownloaderCache.LJIILIIL());
                sb3.append(".mdl");
                File file = new File(StringBuilderCache.release(sb3));
                if (bdFile2.exists() && !file.exists()) {
                    try {
                        BdFileSystem.LIZJ(bdFile2, file);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre1.re.fam1", "copsta21vifitvica", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("move ");
                        sb4.append(familiarDownloaderCache.LJIIL());
                        sb4.append(".mdl back to ");
                        sb4.append(familiarDownloaderCache.LJIILIIL());
                        sb4.append(".mdl error: ");
                        sb4.append(e.getMessage());
                        familiarDownloaderCache.LJIIJ(StringBuilderCache.release(sb4));
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(familiarDownloaderCache.LJIIL());
                sb5.append(".mdlnodeconf");
                BdFile bdFile3 = new BdFile(bdFile, StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(familiarDownloaderCache.LJIILIIL());
                sb6.append(".mdlnodeconf");
                File file2 = new File(StringBuilderCache.release(sb6));
                if (bdFile3.exists() && !file2.exists()) {
                    try {
                        BdFileSystem.LIZJ(bdFile3, file2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pre1.re.fam1", "copsta21vifitvica", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("move ");
                        sb7.append(familiarDownloaderCache.LJIIL());
                        sb7.append(".mdlnodeconf back to ");
                        sb7.append(familiarDownloaderCache.LJIILIIL());
                        sb7.append(".mdlnodeconf error: ");
                        sb7.append(e2.getMessage());
                        familiarDownloaderCache.LJIIJ(StringBuilderCache.release(sb7));
                    }
                }
            }
        }
        FamiliarFeedList familiarFeedListLJ = super.LJ(z);
        if (FamiliarFeedStashBaseManager.LJIL()) {
            Map<String, InteractiveInfo> map = Story2DiskCache.LIZJ;
            List<FamiliarFeed> items2 = familiarFeedListLJ.getItems();
            if (items2 != null) {
                for (FamiliarFeed familiarFeed : items2) {
                    Aweme aweme2 = familiarFeed.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    InteractiveInfo interactiveInfo = (InteractiveInfo) ((LinkedHashMap) map).get(aid);
                    if (interactiveInfo != null) {
                        familiarFeed.LJJLL(interactiveInfo);
                    }
                }
            }
        }
        return familiarFeedListLJ;
    }

    public final void LJJIJLIJ(long j, String str) {
        Aweme aweme;
        Video video;
        List<BitRate> bitRate;
        List<BitRate> mutableList;
        String urlKey;
        if (this.b != null && str != null && str.length() != 0 && (aweme = this.b) != null && (video = aweme.getVideo()) != null && (bitRate = video.getBitRate()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) bitRate)) != null) {
            if ((mutableList instanceof Collection) && mutableList.isEmpty()) {
                return;
            }
            for (BitRate bitRate2 : mutableList) {
                if (bitRate2 != null) {
                    urlKey = bitRate2.getUrlKey();
                } else {
                    urlKey = null;
                }
                if (TextUtils.equals(urlKey, str)) {
                    Disposable disposable = this.f;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.f = Observable.just(str).subscribeOn(Schedulers.io()).doOnNext(new AConsumerS110S0100000_23((Function1) new ALambdaS148S1100000_23(this, str, 8), 55)).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS50S0100100_23(this, j, 3), 55));
                    return;
                }
            }
        }
    }
}
