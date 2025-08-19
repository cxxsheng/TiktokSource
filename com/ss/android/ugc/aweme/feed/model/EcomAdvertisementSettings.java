package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("non_closed_ecom")
/* loaded from: classes2.dex */
public final class EcomAdvertisementSettings {
    public static final EcomAdvertisementSettings INSTANCE = new EcomAdvertisementSettings();

    @Group(isDefault = true)
    public static final NonClosedEcomConfig DEFAULT = new NonClosedEcomConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{14561L, 1383140L, 614517642L, 618005842L, 619859386L, 616037807L, 465869L, 182609L, 629528019L, 600674646L, 3569671L, 628191403L, 617706069L, 629207589L, 4368L, 609940406L, 1000631L, 617547378L, 614251259L, 1027535L, 112715L, 615232230L, 586169L, 2354018L, 620886897L, 601830332L, 615288413L, 112738L, 4648187L, 2651072L, 6568160L, 603112832L, 613498883L, 5906501L, 606044669L, 4355958L, 707467L, 6011952L, 5745349L, 614169482L, 626967984L, 4071550L, 5562196L, 614567473L, 643872745L, 4670666L, 3125595L, 4942583L, 615307384L, 1561578L, 623118337L, 3573454L, 267715L, 282353L, 445266L, 627704986L, 710593L, 5581L, 410275L, 623112804L, 632458166L, 6610984L, 541561L, 5613965L, 607739362L, 231537L, 5539560L, 1337124L, 396958L, 16893L, 146358L, 635200601L, 26817L, 5744501L, 3188231L, 2311286L, 621878526L, 630973762L, 601708780L, 551466L, 3569174L, 600738512L, 632358874L, 627651643L, 447700L, 1104192L, 645207058L, 5669388L, 636088053L, 603877309L, 628283056L, 634334135L, 3572649L, 3621756L, 602270903L, 6192496L, 459920L, 1121988L, 628705292L, 231210L, 633019083L, 1209244L, 11702L, 603543067L, 1960951L, 3101785L, 2170438L, 6579712L, 3576725L, 1384828L, 234132L, 601888804L, 3625723L, 633434217L, 98008L, 629666138L, 638427851L, 619544918L, 6267851L, 602630423L, 633283694L, 644292360L, 611188299L, 5837691L, 630702621L, 624864721L, 601925958L, 610780713L, 2705093L, 606373082L, 1138954L, 625207038L, 637113441L, 601113665L, 4653753L, 613486430L, 845106L, 638762009L, 601498898L, 600770495L, 2177014L, 1135950L, 622732696L, 4152210L, 600772459L, 2593571L, 613343982L, 604721512L, 3037L, 602739476L, 1892686L, 5480777L, 626690722L, 801969L, 614099529L, 630965564L, 620900013L, 3287794L, 611160535L, 635429489L, 623386764L, 606336993L, 603910901L, 615430835L, 601139761L, 646592027L, 620690449L, 623585341L, 622712878L, 644626445L, 646576748L, 646556400L, 646576636L, 646554194L, 633234614L, 612960983L, 5684250L, 184144L, 646574558L, 625630692L, 646573326L, 633791653L, 646592097L, 5459852L, 467159L, 646606798L, 631091831L, 635408025L, 646574275L, 637605350L, 646593047L, 646554590L, 610348275L, 1862156L, 610243475L, 646554389L, 640526153L, 822490L, 623007491L, 825298L, 622740390L, 3291763L, 797591L, 625622165L, 1895194L, 643887374L, 646576931L, 646676180L, 646633185L, 1530215L, 3563821L, 1874417L, 1555810L, 627246285L, 1025238L, 639376640L, 1729090L, 645927701L, 626915898L, 601939190L, 270685L, 643164254L, 619078539L, 4653063L, 606910102L, 646696589L, 621569419L, 641868000L, 601856943L, 623868432L, 616810527L, 600541285L, 615265661L, 4950715L, 602967853L, 602151275L, 626651116L, 646555192L, 616766858L, 646591132L, 607138788L, 626164387L, 600569440L, 639505017L, 629313598L, 626972822L, 3088L, 613425591L, 639088874L, 4871836L, 606950958L, 620603251L, 632203287L}), CollectionsKt__CollectionsJVMKt.listOf(20), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pddopen", "pinduoduo", "taobao", "taobaolite", "taobaoliveshare", "taobaosdk", "taobaotravel", "taojiji", "taott", "taoumaimai", "tbopen", "tmall", "openapp.jdmobile", "oppenapp.jdmobile", "openapp.jdpingou", "openjd", "openjdlite", "openjx"}), 1);
    public static final Lazy nonClosedEcomConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(238));

    public static NonClosedEcomConfig LIZ() {
        return (NonClosedEcomConfig) nonClosedEcomConfig$delegate.getValue();
    }

    public static boolean LIZJ(String str) {
        NonClosedEcomConfig nonClosedEcomConfigLIZ;
        List<String> openUrlIdentificationList;
        if (str != null && str.length() != 0 && (nonClosedEcomConfigLIZ = LIZ()) != null && (openUrlIdentificationList = nonClosedEcomConfigLIZ.getOpenUrlIdentificationList()) != null) {
            for (String str2 : openUrlIdentificationList) {
                if (str2 != null && str2.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r6) {
        /*
            int r0 = r6.getExternalAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r5 = 1
            if (r1 == 0) goto L21
            r1.intValue()
            com.ss.android.ugc.aweme.feed.model.NonClosedEcomConfig r0 = LIZ()
            if (r0 == 0) goto L21
            java.util.List r0 = r0.getExternalActionList()
            if (r0 == 0) goto L21
            boolean r0 = r0.contains(r1)
            if (r0 != r5) goto L21
        L20:
            return r5
        L21:
            java.lang.Long r1 = r6.getCustomerId()
            if (r1 == 0) goto L3d
            r1.longValue()
            com.ss.android.ugc.aweme.feed.model.NonClosedEcomConfig r0 = LIZ()
            if (r0 == 0) goto L3d
            java.util.List r0 = r0.getCustomerIdList()
            if (r0 == 0) goto L3d
            boolean r0 = r0.contains(r1)
            if (r0 != r5) goto L3d
            return r5
        L3d:
            java.lang.String r0 = r6.getOpenUrl()
            boolean r0 = LIZJ(r0)
            if (r0 != 0) goto L20
            java.util.Map r0 = r6.getCardInfos()
            if (r0 == 0) goto L7f
            java.util.Collection r0 = r0.values()
            if (r0 == 0) goto L7f
            java.util.Iterator r4 = r0.iterator()
        L57:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r4.next()
            com.ss.android.ugc.aweme.feed.model.CardStruct r0 = (com.ss.android.ugc.aweme.feed.model.CardStruct) r0
            com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings r3 = com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings.INSTANCE
            org.json.JSONObject r2 = r0.getCardData()
            if (r2 == 0) goto L7d
            java.lang.String r1 = "open_url"
            java.lang.String r0 = ""
            java.lang.String r0 = r2.optString(r1, r0)
        L73:
            r3.getClass()
            boolean r0 = LIZJ(r0)
            if (r0 == 0) goto L57
            return r5
        L7d:
            r0 = 0
            goto L73
        L7f:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings.LIZIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd):boolean");
    }
}
