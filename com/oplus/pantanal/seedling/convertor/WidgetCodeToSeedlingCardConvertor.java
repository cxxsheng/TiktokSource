package com.oplus.pantanal.seedling.convertor;

import X.C2214691BfM;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingCardSizeEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.bean.SeedlingSubscribeTypeEnum;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class WidgetCodeToSeedlingCardConvertor implements IConvertor<String, SeedlingCard> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final String getValue(List<String> list, int i) {
        if (i < list.size()) {
            return list.get(i);
        }
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index = ");
        sb.append(i);
        sb.append(",size = ");
        sb.append(list.size());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)", StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public SeedlingCard to(String data) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Intrinsics.checkNotNullParameter(data, "data");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("SeedlingCardId(data) = ", data));
        if (StringsKt__StringsJVMKt.startsWith$default(data, "card:", false, 2, null) && data != null) {
            String strSubstring = data.substring(5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
            int iLIZ = 0;
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"&"}, false, 0, 6, (Object) null);
            if (listSplit$default != null) {
                String value = getValue(listSplit$default, 3);
                if (value == null) {
                    value = "";
                }
                String value2 = getValue(listSplit$default, 0);
                int iLIZ2 = value2 == null ? 0 : C2214691BfM.LIZ(value2);
                String value3 = getValue(listSplit$default, 1);
                int iLIZ3 = value3 == null ? 0 : C2214691BfM.LIZ(value3);
                String value4 = getValue(listSplit$default, 2);
                if (value4 != null) {
                    iLIZ = C2214691BfM.LIZ(value4);
                }
                SeedlingHostEnum.Companion companion = SeedlingHostEnum.Companion;
                String value5 = getValue(listSplit$default, 6);
                SeedlingHostEnum seedlingHostEnumCreate = companion.create((value5 == null || (numValueOf3 = Integer.valueOf(C2214691BfM.LIZ(value5))) == null) ? SeedlingHostEnum.Unknown.getHostId() : numValueOf3.intValue());
                SeedlingSubscribeTypeEnum.Companion companion2 = SeedlingSubscribeTypeEnum.Companion;
                String value6 = getValue(listSplit$default, 4);
                SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnumCreate = companion2.create((value6 == null || (numValueOf2 = Integer.valueOf(C2214691BfM.LIZ(value6))) == null) ? SeedlingSubscribeTypeEnum.Unknown.getTypeCode() : numValueOf2.intValue());
                SeedlingCardSizeEnum.Companion companion3 = SeedlingCardSizeEnum.Companion;
                String value7 = getValue(listSplit$default, 5);
                SeedlingCardSizeEnum seedlingCardSizeEnumCreate = companion3.create((value7 == null || (numValueOf = Integer.valueOf(C2214691BfM.LIZ(value7))) == null) ? SeedlingCardSizeEnum.Unknown.getSizeCode() : numValueOf.intValue());
                String value8 = getValue(listSplit$default, 9);
                if (value8 == null) {
                    value8 = "";
                }
                String value9 = getValue(listSplit$default, 7);
                String str = value9 != null ? value9 : "";
                String value10 = getValue(listSplit$default, 8);
                SeedlingCard seedlingCard = new SeedlingCard(value, iLIZ2, iLIZ3, iLIZ, seedlingHostEnumCreate, seedlingSubscribeTypeEnumCreate, seedlingCardSizeEnumCreate, str, value10 == null ? 0L : Long.parseLong(value10));
                seedlingCard.setServiceInstanceId(value8);
                return seedlingCard;
            }
        }
        return new SeedlingCard("", 0, 0, 0, SeedlingHostEnum.Unknown, SeedlingSubscribeTypeEnum.Unknown, SeedlingCardSizeEnum.Unknown, "", 0L);
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public String from(SeedlingCard data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return C2214691BfM.LIZJ("card:", Arrays.copyOf(new Object[]{Integer.valueOf(data.getCardId()), Integer.valueOf(data.getCardIndex()), Integer.valueOf(data.getHostId$seedling_support_liteRelease()), data.getServiceId(), Integer.valueOf(data.getSubscribeType().getTypeCode()), Integer.valueOf(data.getSize().getSizeCode()), Integer.valueOf(data.getHost().getHostId()), data.getPageId(), Long.valueOf(data.getUpkVersionCode()), data.getServiceInstanceId()}, 10));
    }
}
