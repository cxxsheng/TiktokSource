package com.ss.android.ugc.aweme.horizon.utils;

import X.C1259950imc;
import X.C1889150z9S;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotoLaunchUnconsumedCache;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotosLaunchRequestCache;
import com.ss.android.ugc.aweme.horizon.experiment.ExpData;
import com.ss.android.ugc.aweme.horizon.experiment.PhotoSRAppMemoryThresholdAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotoSRFrescoMemoryThresholdAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosSharpAB;
import com.ss.android.ugc.aweme.horizon.experiment.PhotosSrLaunchOpt;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSRExperiment;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class CommonHorizonUtils {
    public static final CommonHorizonUtils INSTANCE = new CommonHorizonUtils();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(448));

    public final boolean isHorizonSearchCommodityEnable() {
        return ((ExpData) LIZ.getValue()).getSearchCommodityEnable();
    }

    public final boolean isHorizonSearchEnable() {
        return ((ExpData) LIZ.getValue()).getSearchEnable();
    }

    public static boolean LIZJ() {
        if (!SlidesSRExperiment.LIZ()) {
            return false;
        }
        if (!C1259950imc.LJJIIZI && ((Boolean) PhotosSrLaunchOpt.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (PhotoSRAppMemoryThresholdAB.LIZIZ && !LIZ(((Number) PhotoSRAppMemoryThresholdAB.LIZ.getValue()).floatValue())) {
            return false;
        }
        if (PhotoSRFrescoMemoryThresholdAB.LIZIZ && !LIZIZ(((Number) PhotoSRFrescoMemoryThresholdAB.LIZ.getValue()).floatValue())) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(float f) {
        float maxSizeHardCap = C1889150z9S.getMaxSizeHardCap();
        float usedBytes = C1889150z9S.getUsedBytes();
        if (usedBytes <= maxSizeHardCap && maxSizeHardCap > 0.0f && usedBytes > 0.0f && usedBytes / maxSizeHardCap > f) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Aweme aweme) {
        String authorUid;
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            return authorUid.equals(AccountProxyService.userService().getCurUserId());
        }
        return false;
    }

    public static boolean LIZ(float f) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        float f2 = DeviceInfo.LJIIL(appContextManager.getApplicationContext()).LIZIZ;
        float f3 = DeviceInfo.LJIIL(appContextManager.getApplicationContext()).LIZ;
        float f4 = f3 - f2;
        if (f2 > 0.0f && f3 > 0.0f && f4 > 0.0f && f4 / f3 > f) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (!ABPhotoLaunchUnconsumedCache.LIZ().getEnable() && !ABPhotosLaunchRequestCache.LIZ().getEnable()) {
            return false;
        }
        Object otherParam = null;
        if (aweme != null) {
            otherParam = aweme.getOtherParam("photo_provider_data_channel");
        }
        if (!(otherParam instanceof String) || otherParam == null) {
            return false;
        }
        if (!Intrinsics.areEqual(otherParam, "cache_request") && !Intrinsics.areEqual(otherParam, "unconsumed_data")) {
            return false;
        }
        return true;
    }

    public static int LJFF(ImageUrlStruct imageUrlStruct, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(imageUrlStruct, "imageUrlStruct");
        List<String> list = HorizonModelHelper.LIZ(imageUrlStruct).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(list, "getUrls(...)");
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (str == null || str.length() == 0 || !PhotosSharpAB.LIZJ || PhotosSharpAB.LIZ().getSharpTemplateLevel() <= 0) {
            return 0;
        }
        PhotosSharpAB.Config configLIZ = PhotosSharpAB.LIZ();
        if (z2 && !configLIZ.isPreloadSharp()) {
            return 0;
        }
        List<String> serverSrUrl = configLIZ.getServerSrUrl();
        if (serverSrUrl != null) {
            Iterator<T> it = serverSrUrl.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return 0;
                }
            }
        }
        if (configLIZ.getAppMemoryThreshold() > 0.0f && !LIZ(configLIZ.getAppMemoryThreshold())) {
            return 0;
        }
        if (configLIZ.getFrescoMemoryThreshold() > 0.0f && !LIZIZ(configLIZ.getFrescoMemoryThreshold())) {
            return 0;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(imageUrlStruct.height, imageUrlStruct.width);
        if (configLIZ.getLimitLengthMin() > 0.0f && iCoerceAtMost < configLIZ.getLimitLengthMin()) {
            return 0;
        }
        if (configLIZ.getLimitLengthMax() > 0.0f && iCoerceAtMost > configLIZ.getLimitLengthMax()) {
            return 0;
        }
        if (z) {
            if (!configLIZ.getEnableSelf()) {
                return 0;
            }
        } else if (!configLIZ.getEnableOthers()) {
            return 0;
        }
        return PhotosSharpAB.LIZ().getSharpTemplateLevel();
    }
}
