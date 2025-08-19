package com.ss.android.ugc.aweme.search.dynamic.business.config;

import X.C1211300hW9;
import X.C2380391I0c;
import X.C885150YhC;
import X.C886140Yin;
import X.C891890Ys4;
import X.C891930Ys8;
import X.C893060Ytx;
import X.C893070Yty;
import X.C893280YuJ;
import X.C893310YuM;
import X.C893360YuR;
import X.C893390YuU;
import X.C893470Yuc;
import X.C893570Yum;
import X.C893660Yuv;
import X.InterfaceC889500YoD;
import X.InterfaceC893620Yur;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchPoiLynxAsyncRender;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class TabDynamicDocumentFactory {
    public static final TabDynamicDocumentFactory LIZ = new TabDynamicDocumentFactory();

    public static MixDynamicCardFactory LIZLLL(final DynamicDocument dynamicDocument) {
        if (C1211300hW9.LIZLLL() && SearchAutoMultiColumnExperiment.LIZ()) {
            return new C893310YuM(dynamicDocument);
        }
        if (C1211300hW9.LIZIZ() && FoldP0BugFixAB.LIZ()) {
            return new MixDynamicCardFactory(dynamicDocument) { // from class: X.0YuL
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(dynamicDocument);
                    Intrinsics.checkNotNullParameter(dynamicDocument, "document");
                }

                @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory
                public final AnnieXLynxModel LJFF(C893960YvP data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    int iPx2dip = UIUtils.px2dip(this.LIZ.a, C14HI.LIZIZ(r1, null, null));
                    AnnieXLynxModel annieXLynxModelLJFF = super.LJFF(data);
                    if (annieXLynxModelLJFF == null) {
                        return null;
                    }
                    TemplateData globalProps = annieXLynxModelLJFF.getGlobalProps();
                    if (globalProps != null) {
                        globalProps.put("screenWidth", Integer.valueOf(iPx2dip));
                        globalProps.put("contentWidth", Integer.valueOf(iPx2dip));
                    } else {
                        globalProps = null;
                    }
                    return AnnieXLynxModel.copy$default(annieXLynxModelLJFF, null, null, null, globalProps, null, null, null, null, null, false, false, null, null, false, null, 32759, null);
                }
            };
        }
        return new MixDynamicCardFactory(dynamicDocument);
    }

    public static void LJI(Set list) {
        Intrinsics.checkNotNullParameter(list, "list");
        list.add("JsHandleAbility");
        list.add("CardStatusChangeAbility");
        if (C885150YhC.LIZ) {
            list.add("CardDiscardAbility");
        }
        if (C893360YuR.LIZ()) {
            list.add("TemplateBundleAbility");
        }
        list.add("AsyncPendingAbility");
    }

    public static void LJII(Set list) {
        Intrinsics.checkNotNullParameter(list, "list");
        list.add("MixSupportAbility");
        list.add("MixAutoPlayAbility");
        list.add("recommendWords");
        list.add("VsProgrammeAbility");
        list.add("FeedbackEntranceAbility");
        list.add("PatchAbility");
        list.add("VideoCommentShareCollectAbility");
        list.add("SearchSseDataAbility");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0347, code lost:
    
        if (r7.equals("ecommerce") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0389, code lost:
    
        if (r7.equals("ecom_content") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0402, code lost:
    
        if (r7.equals("aweme_lifeservice_live") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0436, code lost:
    
        r11 = r37.LIZIZ;
        com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService.LIZ.getClass();
        r4 = X.C0YDX.LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0441, code lost:
    
        if (r4 == null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0443, code lost:
    
        r14 = r4.LJIIJJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0449, code lost:
    
        if ((r14 instanceof X.InterfaceC893620Yur) != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x044b, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x044c, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r14);
        r7 = r37.LJFF;
        r6 = r37.LIZLLL;
        r4 = X.C893660Yuv.LIZ(r11, com.lynx.tasm.ThreadStrategyForRendering.PART_ON_LAYOUT);
        r4.LJIIIIZZ = true;
        r4.LJIILIIL = true;
        com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ.getClass();
        r8 = X.C895310Yxa.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0466, code lost:
    
        if (r8 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0468, code lost:
    
        r15 = r8.LJJLIIIJJI(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x046c, code lost:
    
        r4.LJJIII = r15;
        r9 = new X.C893390YuU(null, r11, null, kotlin.jvm.internal.AFLambdaS379S0000000_21.get$arr$(88), r14, null, null, r4, false, r6, null, r7, null, false, null, null, false, null, 2094437);
        LJI(r9.LJFF);
        r4 = new com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument(r37.LJ, r9);
        LJ(r4, r37.LIZLLL);
        r6 = X.C0YDX.LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x04ae, code lost:
    
        if (r6 == null) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x04b0, code lost:
    
        r5 = r6.LJJIIZI(r37.LJ, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x04b8, code lost:
    
        if ((r5 instanceof com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider) == false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x04ba, code lost:
    
        if (r5 == null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x04bc, code lost:
    
        r4.g = r5;
        r4.j = true;
        r1 = r4.c.LJFF;
        r1.add("JsHandleAbility");
        r1.add("EcomAutoPlayAbility");
        r1.add("longPressPanel");
        r1.add("drFallbackStatus");
        r1.add("EcomSearchBannerAnim");
        r1.add("EcomPitayaAbility");
        r1.add("DiggPresenterAbility");
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x04e3, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x04e4, code lost:
    
        r5 = new com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider(r37.LJ, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04ec, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x04ef, code lost:
    
        r37.LJII = new X.C891900Ys5();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0502, code lost:
    
        if (((java.lang.Boolean) com.ss.android.ugc.aweme.search.dynamic.business.poi.PoiLynxLayoutProviderSwitch.LIZ.getValue()).booleanValue() == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x050a, code lost:
    
        if (X.C1168140gOX.LJJIFFI(r37.LJ) == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x050c, code lost:
    
        r4 = LIZJ(r37, new X.C893250YuG());
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0515, code lost:
    
        r0 = r37.LJ;
        r4.g = new X.C893170Yu8(r0, r4);
        r4.h = new X.C893350YuQ(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0525, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0526, code lost:
    
        r4 = LIZJ(r37, new X.C893290YuK());
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0536, code lost:
    
        if (X.C1168140gOX.LJJIFFI(r37.LJ) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0538, code lost:
    
        r4 = LIZJ(r37, new X.C893250YuG());
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0541, code lost:
    
        r4.h = new X.C893350YuQ(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0548, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0549, code lost:
    
        r4 = LIZJ(r37, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0147, code lost:
    
        if (r7.equals("ecom_instant") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0151, code lost:
    
        if (r7.equals("general_abstract") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0240, code lost:
    
        if (r7.equals("general_abstract_graphic") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x024a, code lost:
    
        if (r7.equals("ecom_photo") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0285, code lost:
    
        if (r7.equals("ecommerce_live") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x028f, code lost:
    
        if (r7.equals("ecommerce_shop") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0299, code lost:
    
        if (r7.equals("ecommerce_new") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x02a3, code lost:
    
        if (r7.equals("poi") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02fd, code lost:
    
        if (r7.equals("general_abstract_text") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0305, code lost:
    
        if (com.ss.android.ugc.aweme.search.abtest.experiment.GeneralAbstractUpgrade.LIZ() == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0307, code lost:
    
        r5 = new X.C893370YuS();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x030c, code lost:
    
        r4 = LIZJ(r37, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0314, code lost:
    
        if (com.ss.android.ugc.aweme.search.abtest.experiment.GeneralAbstractUpgrade.LIZ() == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0316, code lost:
    
        r0 = r37.LJ;
        r4.g = new X.C893330YuO(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x031f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0326, code lost:
    
        if (r7.equals("ecom_photo_single") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x033d, code lost:
    
        if (r7.equals("ecommerce_on_sale") == false) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument LIZ(final X.C893280YuJ r37) {
        /*
            Method dump skipped, instructions count: 1472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory.LIZ(X.0YuJ):com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument");
    }

    public static void LJ(DynamicDocument doc, Fragment fragment) {
        Intrinsics.checkNotNullParameter(doc, "doc");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        doc.h = new C893470Yuc(doc);
    }

    public static DynamicDocument LIZJ(C893280YuJ c893280YuJ, InterfaceC893620Yur interfaceC893620Yur) {
        InterfaceC893620Yur genericDynamicDataProvider = interfaceC893620Yur;
        if (genericDynamicDataProvider == null) {
            genericDynamicDataProvider = new GenericDynamicDataProvider();
        }
        String str = c893280YuJ.LIZIZ;
        String str2 = c893280YuJ.LIZ;
        InterfaceC889500YoD interfaceC889500YoD = c893280YuJ.LJFF;
        Fragment fragment = c893280YuJ.LIZLLL;
        boolean z = c893280YuJ.LJI;
        C891890Ys4 c891890Ys4 = c893280YuJ.LJII;
        if (c891890Ys4 == null) {
            c891890Ys4 = new C891890Ys4();
        }
        C893570Yum c893570YumLIZ = C893660Yuv.LIZ(str, ThreadStrategyForRendering.PART_ON_LAYOUT);
        boolean z2 = true;
        c893570YumLIZ.LJIIIIZZ = true;
        c893570YumLIZ.LJIILIIL = true;
        if (!Intrinsics.areEqual(str, "poi") || !((SearchPoiLynxAsyncRender.Config) SearchPoiLynxAsyncRender.LIZIZ.getValue()).getEnable()) {
            z2 = false;
        }
        c893570YumLIZ.LJ = z2;
        C893390YuU c893390YuU = new C893390YuU(str2, str, c893280YuJ.LIZJ, AFLambdaS379S0000000_21.get$arr$(93), genericDynamicDataProvider, null, null, c893570YumLIZ, false, fragment, null, interfaceC889500YoD, null, false, c891890Ys4, null, z, c893280YuJ.LJIIJ, 1406304);
        LJI(c893390YuU.LJFF);
        DynamicDocument dynamicDocument = new DynamicDocument(c893280YuJ.LJ, c893390YuU);
        LJ(dynamicDocument, c893280YuJ.LIZLLL);
        dynamicDocument.g = new GenericCardLayoutProvider(c893280YuJ.LJ, dynamicDocument);
        return dynamicDocument;
    }

    public static void LJFF(DynamicDocument dynamicDocument, C893280YuJ c893280YuJ, boolean z) {
        dynamicDocument.g = new MixCardLayoutProvider(c893280YuJ.LJ, dynamicDocument, z);
        if (C886140Yin.LIZ) {
            dynamicDocument.LIZIZ(ViewModelProviders.of(c893280YuJ.LIZLLL).get(C2380391I0c.class), "traceCollector");
        }
    }

    public static DynamicDocument LIZIZ(TabDynamicDocumentFactory tabDynamicDocumentFactory, C893280YuJ c893280YuJ, String str, boolean z, int i) {
        ThreadStrategyForRendering threadStrategyForRendering;
        InterfaceC893620Yur c893070Yty;
        boolean z2 = z;
        String str2 = str;
        if ((i & 2) != 0) {
            str2 = "general";
        }
        if ((i & 4) != 0) {
            threadStrategyForRendering = ThreadStrategyForRendering.PART_ON_LAYOUT;
        } else {
            threadStrategyForRendering = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        tabDynamicDocumentFactory.getClass();
        if (Intrinsics.areEqual(str2, "deconstruct")) {
            c893070Yty = new C893070Yty();
        } else {
            c893070Yty = new C893060Ytx() { // from class: X.0Ytw
                @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
                public final Map<String, Object> LIZIZ(Context context, C893960YvP dynamicData) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                    Map<String, Object> mapLIZIZ = super.LIZIZ(context, dynamicData);
                    DynamicCardData dynamicCardDataLIZ = C889660YoT.LIZ(dynamicData);
                    if (dynamicCardDataLIZ != null && dynamicCardDataLIZ.isFromAI()) {
                        mapLIZIZ.put("container", "ai_search");
                    }
                    return mapLIZIZ;
                }

                @Override // X.C893060Ytx, com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider
                public final Object LJII(C893960YvP dynamicData, DynamicCardData dynamicCardData) {
                    Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                    DynamicCardData dynamicCardDataLIZ = C889660YoT.LIZ(dynamicData);
                    if (dynamicCardDataLIZ != null && dynamicCardDataLIZ.isFromAI()) {
                        Object objLIZIZ = C889670YoU.LIZIZ(dynamicData, "logData");
                        if (objLIZIZ == null) {
                            return super.LJII(dynamicData, dynamicCardData);
                        }
                        return objLIZIZ;
                    }
                    return super.LJII(dynamicData, dynamicCardData);
                }

                @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
                public final Map<String, Object> LIZJ(DynamicCardContext cardContext, C893960YvP dynamicData) throws JSONException {
                    boolean z3;
                    LogPbBean logPbBean;
                    String str3;
                    Map<String, ? extends Object> map;
                    JSONObject jSONObject;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                    Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                    DynamicCardData dynamicCardDataLIZ = C889660YoT.LIZ(dynamicData);
                    if (dynamicCardDataLIZ != null && dynamicCardDataLIZ.isFromAI()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String json = null;
                    if (z3) {
                        Map<String, ? extends Object> map2 = dynamicData.LJ;
                        if (map2 == null || (map = MapsKt__MapsKt.toMutableMap(map2)) == null) {
                            map = new HashMap<>();
                        }
                        Object obj = map.get("logData");
                        if (!(obj instanceof JSONObject) || (jSONObject = (JSONObject) obj) == null) {
                            jSONObject = new JSONObject();
                        }
                        ItemMobParam itemMobParam = (ItemMobParam) C889670YoU.LIZIZ(dynamicData, "itemMobParam");
                        Pair[] pairArr = new Pair[5];
                        if (itemMobParam != null) {
                            str4 = itemMobParam.LJII;
                        } else {
                            str4 = null;
                        }
                        pairArr[0] = TuplesKt.to("enter_from", str4);
                        if (itemMobParam != null) {
                            str5 = itemMobParam.LJFF;
                        } else {
                            str5 = null;
                        }
                        pairArr[1] = TuplesKt.to("search_keyword", str5);
                        if (itemMobParam != null) {
                            str6 = itemMobParam.LJJLIIIJJI;
                        } else {
                            str6 = null;
                        }
                        pairArr[2] = TuplesKt.to("enter_from_second", str6);
                        pairArr[3] = TuplesKt.to("page_name", "ai_chat");
                        pairArr[4] = TuplesKt.to("search_position", "ai_chat");
                        for (Map.Entry entry : MapsKt__MapsKt.mapOf(pairArr).entrySet()) {
                            if (jSONObject.opt((String) entry.getKey()) == null && (str7 = (String) entry.getValue()) != null && (!StringsKt__StringsKt.isBlank(str7))) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                        map.put("logData", jSONObject);
                        dynamicData.LJ = map;
                    }
                    Map<String, Object> mapLIZJ = super.LIZJ(cardContext, dynamicData);
                    DynamicCardData dynamicCardDataLIZ2 = C889660YoT.LIZ(dynamicData);
                    if (dynamicCardDataLIZ2 != null && dynamicCardDataLIZ2.isFromAI()) {
                        Object obj2 = ((LinkedHashMap) mapLIZJ).get("logPb");
                        if (!(obj2 instanceof String) || (str3 = (String) obj2) == null || StringsKt__StringsKt.isBlank(str3)) {
                            DynamicCardData dynamicCardDataLIZ3 = C889660YoT.LIZ(dynamicData);
                            if (dynamicCardDataLIZ3 != null && (logPbBean = dynamicCardDataLIZ3.getLogPbBean()) != null) {
                                json = GsonProtectorUtils.toJson(C898070Z4w.LIZ, logPbBean);
                            }
                            mapLIZJ.put("logPb", json);
                        }
                    }
                    return mapLIZJ;
                }
            };
        }
        String str3 = c893280YuJ.LIZ;
        String str4 = c893280YuJ.LIZJ;
        InterfaceC889500YoD interfaceC889500YoD = c893280YuJ.LJFF;
        Fragment fragment = c893280YuJ.LIZLLL;
        C891930Ys8 c891930Ys8 = new C891930Ys8();
        boolean z3 = c893280YuJ.LJIIIIZZ;
        boolean z4 = c893280YuJ.LJIIIZ;
        C893570Yum c893570YumLIZ = C893660Yuv.LIZ(str2, threadStrategyForRendering);
        c893570YumLIZ.LJIIIIZZ = true;
        c893570YumLIZ.LJIILIIL = true;
        if (C1211300hW9.LIZIZ() && FoldP0BugFixAB.LIZ()) {
            c893570YumLIZ.LJIJI = true;
        }
        C893390YuU c893390YuU = new C893390YuU(str3, str2, str4, AFLambdaS379S0000000_21.get$arr$(89), c893070Yty, null, null, c893570YumLIZ, z4, fragment, null, interfaceC889500YoD, null, z3, c891930Ys8, null, false, null, 2045024);
        LJI(c893390YuU.LJFF);
        LJII(c893390YuU.LJFF);
        Set<String> list = c893390YuU.LJFF;
        Intrinsics.checkNotNullParameter(list, "list");
        list.add("AiSupportAbility");
        list.add("AiStreamMessageAbility");
        list.add("AiShareAbility");
        list.add("AiPerfMonitorAbility");
        DynamicDocument dynamicDocument = new DynamicDocument(c893280YuJ.LJ, c893390YuU);
        LJ(dynamicDocument, c893280YuJ.LIZLLL);
        LJFF(dynamicDocument, c893280YuJ, z2);
        return dynamicDocument;
    }
}
