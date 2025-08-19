package com.ss.android.ugc.aweme.feed.utils;

import X.C0G0D;
import X.C0KW4;
import X.C1386670m50;
import X.C13NO;
import X.C1776250wDM;
import X.C20737715ye;
import Y.AFunctionS462S0100000_29;
import Y.AOSubscribeS12S2000000_12;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.session.SessionManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS57S1300000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes24.dex */
public final class ShareVideoDownloader {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(153));

    public static List LIZJ(Aweme aweme, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strLIZ = C20737715ye.LIZ(aweme, (String) it.next());
            if (strLIZ != null) {
                arrayList.add(strLIZ);
            }
        }
        return arrayList;
    }

    public final void LIZLLL(String str, C1386670m50 c1386670m50) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[realStreamDownload] begin use stream download , url is ");
        sb.append(c1386670m50.LIZLLL);
        sb.append(" , cache size is  ");
        sb.append(c1386670m50.LIZIZ);
        sb.append(" , total size is ");
        sb.append(c1386670m50.LIZJ);
        ToolsLogUtil.i(c1776250wDM, "ShareVideoDownloader", StringBuilderCache.release(sb));
        IStoryService iStoryService = (IStoryService) this.LIZ.getValue();
        String str2 = c1386670m50.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        iStoryService.createFileDownloader(str2, str, c1386670m50.LIZIZ, c1386670m50.LIZJ);
    }

    public static Observable LIZ(ShareVideoDownloader shareVideoDownloader, final String str, final String str2) {
        final long j = 0;
        final String str3 = "";
        shareVideoDownloader.getClass();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0m51
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1386670m50> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNext(new C1386670m50(str, j, j, str3, str2, null, 32));
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final Observable<C1386670m50> LIZIZ(String str, String str2, VideoUrlModel playModel, Aweme aweme) {
        boolean z;
        String strRelease;
        List<String> listLIZJ;
        boolean z2;
        File parentFile;
        Intrinsics.checkNotNullParameter(playModel, "playModel");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[downloadStreamVideo] start download filePath:");
        sb.append(str);
        sb.append(" fileName:");
        sb.append(str2);
        sb.append(" isMain:: ");
        boolean z3 = true;
        if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ToolsLogUtil.i(c1776250wDM, "ShareVideoDownloader", StringBuilderCache.release(sb));
        String str3 = null;
        if (str != null && StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(File.separator);
            sb3.append(str2);
            strRelease = StringBuilderCache.release(sb3);
        }
        C13NO c13noLJIILLIIL = SessionManager.LJJIIZ.LJIILLIIL(aweme.getAid());
        if (c13noLJIILLIIL == null || (listLIZJ = c13noLJIILLIIL.urlList()) == null) {
            listLIZJ = LIZJ(aweme, C0G0D.LIZIZ(playModel.getUrlList()));
        }
        List listLIZJ2 = LIZJ(aweme, listLIZJ);
        File file = new File(strRelease);
        if (!file.exists()) {
            File parentFile2 = file.getParentFile();
            if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
                parentFile.mkdirs();
            }
            try {
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.sha52", "cdowfi", "java/io/IOException", ProfileManager.VERSION);
            }
            if (!file.createNewFile()) {
                ToolsLogUtil.i(c1776250wDM, "ShareVideoDownloader", "[streamDownload] create out file failed fullFilePath:" + strRelease);
                z2 = false;
            }
            z2 = true;
        } else {
            z2 = true;
        }
        if (!z2) {
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[downloadStreamVideo] create download file failed isMain:: ");
            if (ThreadMethodProxy.currentThread().getId() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
                z3 = false;
            }
            sb4.append(z3);
            ToolsLogUtil.e(c1776250wDM2, "ShareVideoDownloader", StringBuilderCache.release(sb4));
            Observable<C1386670m50> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.025K
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C1386670m50> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onError(new Throwable("create download file failed"));
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        if (C0KW4.LIZIZ(playModel.getUrlList())) {
            try {
                List<String> urlList = playModel.getUrlList();
                if (urlList != null) {
                    str3 = (String) CollectionsKt___CollectionsKt.first((List) urlList);
                }
                if (C0KW4.LIZ(str3, strRelease).exists()) {
                    C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[downloadStreamVideo] url is isLocalVideo isMain:: ");
                    if (ThreadMethodProxy.currentThread().getId() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
                        z3 = false;
                    }
                    sb5.append(z3);
                    ToolsLogUtil.i(c1776250wDM3, "ShareVideoDownloader", StringBuilderCache.release(sb5));
                    return LIZ(this, strRelease, strRelease);
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ut.sha52", "islocvi", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        Observable observableCreate2 = Observable.create(new AOSubscribeS12S2000000_12(aweme.getAid(), strRelease, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        Observable<C1386670m50> observableFlatMap = observableCreate2.flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS57S1300000_29(this, (ShareVideoDownloader) listLIZJ2, (List<String>) strRelease, (String) aweme, (Aweme) 2), 8));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
