package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0GHI;
import X.C0TMY;
import X.C1487205lD;
import X.C2325508x8;
import X.C749630TLy;
import Y.AConsumerS105S0100000_18;
import android.util.Base64;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$AIGCInfo;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$TemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.util.AIGCInfo;
import com.ss.android.ugc.aweme.shortvideo.util.DescriptionData;
import com.ss.android.ugc.aweme.shortvideo.util.DescriptionDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.util.TemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class MetadataCacheManagerImpl {
    public static final C749630TLy LIZJ = new C749630TLy(null, null, null, null, null, 0, null);
    public final LruCache<String, C749630TLy> LIZ = new LruCache<>(100);
    public final Object LIZIZ = new Object();

    public static void LIZJ(String str) {
        ToolsLogUtil.i(C0GHI.LIZIZ, "MetadataCacheManager", str);
    }

    public final void LIZLLL(List<C0TMY> mediasInfo) {
        Intrinsics.checkNotNullParameter(mediasInfo, "mediasInfo");
        LJI(new ALambdaS543S0200000_18(this, (MetadataCacheManagerImpl) mediasInfo, (List<C0TMY>) 22));
    }

    public final void LJ(C0TMY mediaInfo) {
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        LJI(new ALambdaS543S0200000_18(this, mediaInfo, 21));
    }

    public final C749630TLy LIZ(C0TMY mediaInfo) {
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        C749630TLy c749630TLyLIZIZ = LIZIZ(mediaInfo.LIZ);
        if (c749630TLyLIZIZ != null) {
            return c749630TLyLIZIZ;
        }
        C749630TLy c749630TLyLJFF = LJFF(mediaInfo);
        if (c749630TLyLJFF != null) {
            this.LIZ.put(mediaInfo.LIZ, c749630TLyLJFF);
        }
        return c749630TLyLJFF;
    }

    public static void LJI(final Function0 function0) {
        Single.create(new SingleOnSubscribe() { // from class: X.0Bdd
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                function0.invoke();
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(150), 28), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(151), 28));
    }

    public final C749630TLy LIZIZ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C749630TLy c749630TLy = this.LIZ.get(uniqueKey);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get metadata ");
        sb.append(c749630TLy);
        LIZJ(StringBuilderCache.release(sb));
        if (!(!Intrinsics.areEqual(c749630TLy, LIZJ))) {
            return null;
        }
        return c749630TLy;
    }

    public static C749630TLy LJFF(C0TMY c0tmy) {
        DescriptionData data;
        DescriptionData data2;
        Object obj = null;
        try {
            int i = C1487205lD.LIZ[c0tmy.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                LIZJ("read video metadata 1");
                String strLJIIIZ = FileMetaInfoQueryManager.LJIIIZ(c0tmy.LIZJ, "com.apple.quicktime.artwork");
                if ((strLJIIIZ == null || StringsKt__StringsKt.isBlank(strLJIIIZ)) && (strLJIIIZ = FileMetaInfoQueryManager.LJIIIZ(c0tmy.LIZJ, "LvMetaInfo")) == null) {
                    return null;
                }
                LIZJ("read video metadata 2");
                DescriptionDataWrapper descriptionDataWrapper = (DescriptionDataWrapper) C2325508x8.LIZ(strLJIIIZ, DescriptionDataWrapper.class);
                if (descriptionDataWrapper == null || (data2 = descriptionDataWrapper.getData()) == null) {
                    return null;
                }
                LIZJ("read video metadata 3");
                return LJII(data2, strLJIIIZ);
            }
            LIZJ("read image metadata 1");
            String strLIZ = FileMetaInfoQueryManager.LIZ(c0tmy.LIZJ, "UserComment");
            if (strLIZ == null) {
                return null;
            }
            LIZJ("read image metadata 2");
            DescriptionDataWrapper descriptionDataWrapper2 = (DescriptionDataWrapper) C2325508x8.LIZ(strLIZ, DescriptionDataWrapper.class);
            if (descriptionDataWrapper2 == null || (data = descriptionDataWrapper2.getData()) == null) {
                return null;
            }
            LIZJ("read image metadata 3");
            return LJII(data, strLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.met25", "reafimet4", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C749630TLy) obj;
        }
    }

    public static C749630TLy LJII(DescriptionData descriptionData, String str) {
        IMetadataCacheManager$AIGCInfo iMetadataCacheManager$AIGCInfo;
        IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfo;
        String propList = descriptionData.getPropList();
        AIGCInfo aigcInfo = descriptionData.getAigcInfo();
        String str2 = null;
        if (aigcInfo != null) {
            iMetadataCacheManager$AIGCInfo = new IMetadataCacheManager$AIGCInfo(aigcInfo.isAIGC(), aigcInfo.getAigcType(), aigcInfo.getStickerId());
        } else {
            iMetadataCacheManager$AIGCInfo = null;
        }
        TemplateInfo templateInfo = descriptionData.getTemplateInfo();
        if (templateInfo != null) {
            String id = templateInfo.getId();
            int type = templateInfo.getType();
            String name = templateInfo.getName();
            if (name != null) {
                byte[] bArrDecode = Base64.decode(name, 2);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                str2 = new String(bArrDecode, Charsets.UTF_8);
            }
            iMetadataCacheManager$TemplateInfo = new IMetadataCacheManager$TemplateInfo(id, type, str2, templateInfo.isImageTemplate());
        } else {
            iMetadataCacheManager$TemplateInfo = null;
        }
        return new C749630TLy(null, propList, iMetadataCacheManager$AIGCInfo, iMetadataCacheManager$TemplateInfo, str, descriptionData.getEditInfo(), descriptionData.getAiGeneratedMusic());
    }
}
