package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C1736060vAX;
import X.C1737230vCQ;
import X.C1737240vCR;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19586211dJ;
import X.InterfaceC1737520vCt;
import X.InterfaceC559030LpS;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.download.wrapper.DownloadSceneStub;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.IMLazyDownloadResources;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialKeywordConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes29.dex */
public final class MagicTextResourceDownloadManager {
    public static final ConcurrentHashSet<String> LIZ = new ConcurrentHashSet<>();

    public static void LIZJ(String str, boolean z) {
        String str2;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("status", str2);
        Map<String, String> mapBuilder = c1849320y7D.builder();
        if (C1748690vUu.LIZ(str)) {
            Intrinsics.checkNotNull(str);
            mapBuilder.put("code", str);
        }
        C1866710yZG.LJFF("magic_text_download", mapBuilder);
    }

    public static void LIZ(List list, final boolean z) {
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            return;
        }
        final String str = "cold_launch";
        Iterator it = SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.flatMapIterable(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(list), new Function1<SpecialKeywordConf, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager$downloadMagicTextResources$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(SpecialKeywordConf specialKeywordConf) {
                String strLIZLLL;
                SpecialKeywordConf it2 = specialKeywordConf;
                Intrinsics.checkNotNullParameter(it2, "it");
                ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
                boolean z2 = z;
                String str2 = str;
                boolean z3 = false;
                if (!IMLazyDownloadResources.LIZ() ? !z2 || Intrinsics.areEqual(it2.LIZ(), Boolean.TRUE) : (strLIZLLL = it2.LIZLLL()) == null || strLIZLLL.length() == 0 ? !z2 || Intrinsics.areEqual(it2.LIZ(), Boolean.TRUE) : StringExtKt.isNotNullOrEmpty(it2.LIZLLL()) && Intrinsics.areEqual(it2.LIZLLL(), str2)) {
                    z3 = true;
                }
                IMModuleTag iMModuleTag = IMModuleTag.DISK_OPT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("魔术文字是否能下载 it = ");
                sb.append(z3);
                sb.append(" name = ");
                sb.append(it2.LIZIZ());
                sb.append(" triggerType = ");
                sb.append(str2);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Boolean.valueOf(z3);
            }
        }), AFLambdaS392S0000000_34.get$arr$(237)), AFLambdaS392S0000000_34.get$arr$(238)).iterator();
        while (it.hasNext()) {
            LIZLLL((SpecialInfo) it.next(), null);
        }
    }

    public static void LIZLLL(final SpecialInfo specialInfo, final Function2 function2) {
        Intrinsics.checkNotNullParameter(specialInfo, "specialInfo");
        final String strLIZIZ = specialInfo.LIZIZ();
        if (ABImDiskOptimize.LIZIZ && !specialInfo.LJ()) {
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR.LIZ.LIZ(specialInfo.getName(), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager$tryDownloadSpecialInfoResources$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.valueOf(zBooleanValue), null);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            if (!specialInfo.LJ()) {
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, "specialInfo not Remote");
                    return;
                }
                return;
            }
            ConcurrentHashSet<String> concurrentHashSet = LIZ;
            if (concurrentHashSet.contains(strLIZIZ)) {
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, "inDownload");
                    return;
                }
                return;
            }
            if (C1736060vAX.LIZ(specialInfo, false).length() > 0) {
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, "hasDownload");
                    return;
                }
                return;
            }
            concurrentHashSet.add(strLIZIZ);
            final String strLIZJ = C1737230vCQ.LIZJ("special_magic_text");
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResourcesFatherDir(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1736060vAX.LIZIZ(specialInfo));
            sb.append(".zip");
            final String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZJ);
            sb2.append(C1736060vAX.LIZIZ(specialInfo));
            String strRelease2 = StringBuilderCache.release(sb2);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0vC4
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    MagicTextResourceDownloadManager.LIZJ("cancel", false);
                    MagicTextResourceDownloadManager.LIZIZ(strLIZJ, strRelease, strLIZIZ);
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "onCanceled");
                    }
                    specialInfo.getClass();
                    C531270Klm.LJFF("onCanceled", "magicText download");
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    ConcurrentHashSet<String> concurrentHashSet2 = MagicTextResourceDownloadManager.LIZ;
                    MagicTextResourceDownloadManager.LIZIZ(strLIZJ, strRelease, strLIZIZ);
                    booleanRef.element = true;
                    if (booleanRef2.element) {
                        Function2<Boolean, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.TRUE, "onSuccessed");
                        }
                        specialInfo.getClass();
                        C531270Klm.LJFF("", "magicText download");
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo entity, BaseException e) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(e, "e");
                    ConcurrentHashSet<String> concurrentHashSet2 = MagicTextResourceDownloadManager.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("download error --->");
                    String errorMessage = e.getErrorMessage();
                    if (errorMessage == null) {
                        errorMessage = "";
                    }
                    sb3.append(errorMessage);
                    MagicTextResourceDownloadManager.LIZJ(StringBuilderCache.release(sb3), false);
                    MagicTextResourceDownloadManager.LIZIZ(strLIZJ, strRelease, strLIZIZ);
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "onFailed");
                    }
                    specialInfo.getClass();
                    C531270Klm.LJFF("download error", "magicText download");
                }
            };
            C19586211dJ c19586211dJWith = PlatformAbility.LIZIZ.getDownload().with(strLIZIZ);
            c19586211dJWith.LIZIZ.savePath(strLIZJ);
            c19586211dJWith.LIZIZ.name(strRelease);
            c19586211dJWith.LIZIZ.subThreadListener(absDownloadListener);
            c19586211dJWith.LIZIZ.monitorScene("magic_text_resources_manager");
            c19586211dJWith.LJJIJIIJIL(true, strRelease2, new InterfaceC1737520vCt() { // from class: X.0vC0
                @Override // X.InterfaceC1737520vCt
                public final void unZipFailed() {
                    MagicTextResourceDownloadManager.LIZJ("unZip failed", false);
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "unZipFailed");
                    }
                    specialInfo.getClass();
                    C531270Klm.LJFF("unZipFailed", "magicText Zip");
                }

                @Override // X.InterfaceC1737520vCt
                public final void unZipSucceed(String str) {
                    MagicTextResourceDownloadManager.LIZJ("", true);
                    booleanRef2.element = true;
                    if (booleanRef.element) {
                        Function2<Boolean, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.TRUE, "unZipSucceed");
                        }
                        specialInfo.getClass();
                        C531270Klm.LJFF("", "magicText Zip");
                    }
                }
            });
            c19586211dJWith.LJJIIJZLJL(DownloadSceneStub.ZIP);
            return;
        }
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, "url is null");
        }
    }

    public static void LIZIZ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists() && file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        LIZ.remove(str3);
    }
}
