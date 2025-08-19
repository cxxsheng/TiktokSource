package com.ss.android.ugc.aweme.aigc.jumper;

import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS3S3000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecordServiceAIGCJumperBuilder {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040 A[PHI: r1
      0x0040: PHI (r1v12 java.lang.String) = (r1v3 java.lang.String), (r1v13 java.lang.String) binds: [B:10:0x003e, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[PHI: r1
      0x0046: PHI (r1v11 java.lang.String) = (r1v3 java.lang.String), (r1v12 java.lang.String) binds: [B:10:0x003e, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[PHI: r0 r1
      0x0049: PHI (r0v5 java.lang.String) = (r0v13 java.lang.String), (r0v14 java.lang.String) binds: [B:14:0x0047, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r1v4 java.lang.String) = (r1v11 java.lang.String), (r1v12 java.lang.String) binds: [B:14:0x0047, B:12:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0157 A[PHI: r0 r1 r15
      0x0157: PHI (r0v12 java.lang.String) = (r0v5 java.lang.String), (r0v13 java.lang.String) binds: [B:19:0x0054, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r1v10 java.lang.String) = (r1v4 java.lang.String), (r1v11 java.lang.String) binds: [B:19:0x0054, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r15v16 java.lang.String) = (r15v1 java.lang.String), (r15v0 java.lang.String) binds: [B:19:0x0054, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015c A[PHI: r0 r1 r13 r15
      0x015c: PHI (r0v11 java.lang.String) = (r0v6 java.lang.String), (r0v12 java.lang.String) binds: [B:22:0x005e, B:72:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r1v9 java.lang.String) = (r1v5 java.lang.String), (r1v10 java.lang.String) binds: [B:22:0x005e, B:72:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r13v10 java.lang.String) = (r13v1 java.lang.String), (r13v11 java.lang.String) binds: [B:22:0x005e, B:72:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x015c: PHI (r15v15 java.lang.String) = (r15v3 java.lang.String), (r15v16 java.lang.String) binds: [B:22:0x005e, B:72:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0161 A[PHI: r0 r1 r13 r14 r15
      0x0161: PHI (r0v10 java.lang.String) = (r0v7 java.lang.String), (r0v11 java.lang.String) binds: [B:25:0x0068, B:75:0x015d] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r1v8 java.lang.String) = (r1v6 java.lang.String), (r1v9 java.lang.String) binds: [B:25:0x0068, B:75:0x015d] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r13v9 java.lang.String) = (r13v2 java.lang.String), (r13v10 java.lang.String) binds: [B:25:0x0068, B:75:0x015d] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r14v7 java.lang.String) = (r14v1 java.lang.String), (r14v8 java.lang.String) binds: [B:25:0x0068, B:75:0x015d] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r15v14 java.lang.String) = (r15v4 java.lang.String), (r15v15 java.lang.String) binds: [B:25:0x0068, B:75:0x015d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.app.Activity r51, com.ss.android.ugc.aweme.services.composer.common.Creation r52, com.ss.android.ugc.aweme.shortvideo.model.AICreationModel r53, java.lang.String r54, com.ss.ugc.aweme.creative.RecordInspireModel r55, boolean r56, boolean r57, com.ss.android.ugc.aweme.feed.model.Aweme r58, java.util.Map r59, java.util.List r60, java.lang.String r61, java.util.Map r62) {
        /*
            Method dump skipped, instructions count: 1071
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.jumper.RecordServiceAIGCJumperBuilder.LIZ(android.app.Activity, com.ss.android.ugc.aweme.services.composer.common.Creation, com.ss.android.ugc.aweme.shortvideo.model.AICreationModel, java.lang.String, com.ss.ugc.aweme.creative.RecordInspireModel, boolean, boolean, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Map, java.util.List, java.lang.String, java.util.Map):void");
    }

    public static Creation LIZIZ(final String enterFrom, final String shootWay, final String shootEnterFrom, final String str, final String str2, final Integer num, final String str3, final String str4, final String str5, final String str6, final String str7, final InteractStickerStruct interactStickerStruct, final AICreationStickerInfo aICreationStickerInfo) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        return CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.jumper.RecordServiceAIGCJumperBuilder$buildCreationForAIGC$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                Creation creation2 = creation;
                Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                final String str8 = enterFrom;
                final String str9 = shootWay;
                final String str10 = shootEnterFrom;
                final String str11 = str;
                final Integer num2 = num;
                final String str12 = str3;
                final String str13 = str4;
                final InteractStickerStruct interactStickerStruct2 = interactStickerStruct;
                final String str14 = str2;
                creation2.setBizData(CreationDslKt.bizData(new Function1<BizDataDsl, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.jumper.RecordServiceAIGCJumperBuilder$buildCreationForAIGC$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BizDataDsl bizDataDsl) {
                        BizDataDsl bizData = bizDataDsl;
                        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
                        bizData.setEnterFrom(str8);
                        bizData.setShootWay(str9);
                        bizData.setShootEnterFrom(str10);
                        bizData.setShootPreviousPage(str11);
                        bizData.activity(new ALambdaS33S2100000_9(num2, str12, str13, 2));
                        bizData.mainShoot(new ALambdaS153S1100000_28(interactStickerStruct2, str14, 0));
                        return Unit.INSTANCE;
                    }
                }));
                DataConfigCompat dataConfigCompat = new DataConfigCompat();
                dataConfigCompat.setAiCreationStickerInfo(aICreationStickerInfo);
                creation2.setDataConfig(dataConfigCompat);
                creation2.setPublish(CreationDslKt.publish(new ALambdaS3S3000000_12(str7, str6, str5, 0)));
                return Unit.INSTANCE;
            }
        });
    }
}
