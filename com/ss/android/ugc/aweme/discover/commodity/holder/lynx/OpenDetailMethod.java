package com.ss.android.ugc.aweme.discover.commodity.holder.lynx;

import X.C0YDN;
import X.C1192580h1x;
import X.C874530YCi;
import X.C892520Yt5;
import X.InterfaceC537170KvI;
import X.InterfaceC874540YCj;
import android.os.Bundle;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.settings.SearchCommodityLynxGsonSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class OpenDetailMethod implements InterfaceC874540YCj {
    public final ContextProviderFactory LIZ;
    public final XContextProviderFactory LIZIZ;

    @Override // X.InterfaceC874540YCj
    public final XContextProviderFactory LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final ContextProviderFactory getContextProviderFactory() {
        return this.LIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final C892520Yt5 LIZ() {
        return C874530YCi.LIZLLL(this);
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock) {
        C874530YCi.LJI(interfaceC537170KvI, completionBlock);
    }

    public OpenDetailMethod(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        this.LIZ = contextProviderFactory;
        this.LIZIZ = xContextProviderFactory;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return "from_search_photo";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(java.lang.String r4, boolean r5) {
        /*
            java.lang.String r3 = "from_ec_search_commodity"
            java.lang.String r2 = "from_search_commodity"
            if (r4 == 0) goto L3a
            int r1 = r4.hashCode()
            r0 = -1617189999(0xffffffff9f9ba391, float:-6.591565E-20)
            if (r1 == r0) goto L2f
            r0 = -258875601(0xfffffffff091df2f, float:-3.611611E29)
            if (r1 == r0) goto L24
            r0 = 1484834676(0x5880c774, float:1.13275306E15)
            if (r1 != r0) goto L21
            java.lang.String r0 = "general_scan"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2c
        L21:
            if (r5 == 0) goto L2e
            return r3
        L24:
            java.lang.String r0 = "ecom_photo"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
        L2c:
            java.lang.String r2 = "from_search_photo"
        L2e:
            return r2
        L2f:
            java.lang.String r0 = "vision_general"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "from_search_module_detail"
            return r2
        L3a:
            if (r5 == 0) goto L3d
            return r3
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.lynx.OpenDetailMethod.LJI(java.lang.String, boolean):java.lang.String");
    }

    public final void LJFF(Bundle bundle, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                bundle.putString(str, (String) value);
            } else if (value instanceof Integer) {
                bundle.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                bundle.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Float) {
                bundle.putFloat(str, ((Number) value).floatValue());
            } else if (value instanceof Long) {
                bundle.putLong(str, ((Number) value).longValue());
            } else if (value instanceof LinkedTreeMap) {
                try {
                    if (((Boolean) SearchCommodityLynxGsonSettings.LIZ.getValue()).booleanValue()) {
                        bundle.putString(str, GsonUtil.toJson(value));
                    } else {
                        bundle.putString(str, C1192580h1x.LIZIZ.toJson(value));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.ly.ope56", "apptbun", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else if (value instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) value);
            } else if (value instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) value);
            }
        }
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZJ(String str, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock) {
        C874530YCi.LJ(str, interfaceC537170KvI, completionBlock);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016f A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0177 A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a8 A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c7 A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01fe A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x021f A[Catch: Exception -> 0x0428, TRY_ENTER, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x022b A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x027c A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0373 A[Catch: Exception -> 0x0428, TryCatch #2 {Exception -> 0x0428, blocks: (B:48:0x009a, B:53:0x00b2, B:57:0x00c8, B:62:0x00e2, B:64:0x00e8, B:67:0x00fa, B:83:0x0132, B:89:0x0141, B:91:0x0147, B:95:0x014e, B:97:0x0152, B:102:0x0160, B:104:0x016f, B:105:0x0171, B:107:0x0177, B:109:0x0184, B:110:0x0187, B:111:0x018d, B:113:0x0193, B:114:0x019b, B:116:0x01a8, B:117:0x01aa, B:123:0x01b7, B:124:0x01c3, B:126:0x01c7, B:127:0x01ca, B:129:0x01fe, B:130:0x0202, B:141:0x022b, B:143:0x0231, B:145:0x0237, B:147:0x024d, B:153:0x0260, B:154:0x0264, B:156:0x027c, B:159:0x0283, B:164:0x028d, B:168:0x02a9, B:169:0x02ab, B:173:0x02b5, B:174:0x02b7, B:176:0x02dc, B:178:0x02e0, B:181:0x02e7, B:183:0x02ec, B:185:0x02f0, B:187:0x030b, B:194:0x031a, B:197:0x0322, B:199:0x0326, B:202:0x032e, B:205:0x0336, B:207:0x033c, B:210:0x0344, B:212:0x0365, B:214:0x036c, B:216:0x0373, B:217:0x0378, B:220:0x0380, B:221:0x0385, B:139:0x021f), top: B:268:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03a1 A[Catch: Exception -> 0x042c, TryCatch #0 {Exception -> 0x042c, blocks: (B:223:0x0398, B:224:0x039b, B:226:0x03a1, B:228:0x03aa, B:230:0x03b3, B:232:0x03ba, B:236:0x03c4, B:237:0x03c6, B:239:0x03d5, B:240:0x03d9, B:249:0x0408, B:251:0x040f, B:255:0x0417, B:256:0x041b, B:244:0x03e2, B:246:0x03ea, B:248:0x03ee), top: B:265:0x0398 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03d5 A[Catch: Exception -> 0x042c, TryCatch #0 {Exception -> 0x042c, blocks: (B:223:0x0398, B:224:0x039b, B:226:0x03a1, B:228:0x03aa, B:230:0x03b3, B:232:0x03ba, B:236:0x03c4, B:237:0x03c6, B:239:0x03d5, B:240:0x03d9, B:249:0x0408, B:251:0x040f, B:255:0x0417, B:256:0x041b, B:244:0x03e2, B:246:0x03ea, B:248:0x03ee), top: B:265:0x0398 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0398 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b A[Catch: Exception -> 0x042a, TryCatch #1 {Exception -> 0x042a, blocks: (B:5:0x0005, B:7:0x000b, B:9:0x0017, B:11:0x001b, B:12:0x0021, B:20:0x0031, B:22:0x0035, B:24:0x003b, B:25:0x0049, B:28:0x0054, B:31:0x005c, B:39:0x0071, B:41:0x0075, B:42:0x0077, B:45:0x0088, B:52:0x00a6, B:56:0x00bc, B:59:0x00ce, B:61:0x00d7, B:66:0x00f6, B:69:0x00fe, B:71:0x0108, B:73:0x0112, B:75:0x0118, B:85:0x0136, B:87:0x013b, B:77:0x011e, B:79:0x0128, B:81:0x012c, B:44:0x007b), top: B:267:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014b  */
    @Override // X.InterfaceC874540YCj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r24, X.InterfaceC537170KvI r25, com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.C0YDN> r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1103
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.lynx.OpenDetailMethod.LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData, X.0KvI, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void");
    }
}
