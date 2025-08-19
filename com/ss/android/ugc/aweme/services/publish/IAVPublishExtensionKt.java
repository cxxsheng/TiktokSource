package com.ss.android.ugc.aweme.services.publish;

import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.PoiInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class IAVPublishExtensionKt {
    public static final PublishComposerBizData toPublishComposerBizData(Creation creation) {
        Map<String, String> passThrough;
        PoiInfo poi;
        String shootWay;
        String enterFrom;
        String enterMethod;
        BizDataSchemaCompat bizDataSchemaCompat;
        Intrinsics.checkNotNullParameter(creation, "<this>");
        BizData bizData = creation.getBizData();
        String rawSchema = null;
        if (bizData == null || bizData.getPassThrough() == null) {
            return null;
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            passThrough = bizData2.getPassThrough();
        } else {
            passThrough = null;
        }
        BizData bizData3 = creation.getBizData();
        if (bizData3 != null) {
            poi = bizData3.getPoi();
        } else {
            poi = null;
        }
        BizData bizData4 = creation.getBizData();
        if (bizData4 != null) {
            shootWay = bizData4.getShootWay();
        } else {
            shootWay = null;
        }
        BizData bizData5 = creation.getBizData();
        if (bizData5 != null) {
            enterFrom = bizData5.getEnterFrom();
        } else {
            enterFrom = null;
        }
        BizData bizData6 = creation.getBizData();
        if (bizData6 != null) {
            enterMethod = bizData6.getEnterMethod();
        } else {
            enterMethod = null;
        }
        BizData bizData7 = creation.getBizData();
        if ((bizData7 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData7) != null) {
            rawSchema = bizDataSchemaCompat.getRawSchema();
        }
        return new PublishComposerBizData(passThrough, poi, shootWay, enterFrom, enterMethod, rawSchema);
    }
}
