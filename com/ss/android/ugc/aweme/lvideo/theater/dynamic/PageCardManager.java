package com.ss.android.ugc.aweme.lvideo.theater.dynamic;

import X.C09G7;
import X.C09L5;
import X.C1444660naX;
import X.C2323521FqV;
import X.C2323531FqW;
import X.C2383509Fm;
import X.C2388209Hh;
import X.C410370FwG;
import X.InterfaceC2383809Fp;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterSettingExp;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.CardDescription;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.CardType;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.LvTheaterSettingData;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.SingleCardUI;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.TopicCardAppointStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class PageCardManager {
    public static final Map<Integer, Integer> LIZ;

    static {
        CardType cardType = CardType.TITLE;
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(cardType.getVALUE()), Integer.valueOf(cardType.getVALUE())));
    }

    public static int LIZLLL(ArrayList feedData) {
        Intrinsics.checkNotNullParameter(feedData, "feedData");
        if (!C410370FwG.LIZ(feedData)) {
            return ((C09L5) CollectionsKt___CollectionsKt.last((List) feedData)).LJJIFFI;
        }
        return -1;
    }

    public static boolean LJ(int i) {
        if (i != CardType.LV_THEATER_RECOMMEND_LONG_VIDEO.getVALUE() && i != CardType.LV_THEATER_RECOMMEND_SERIES.getVALUE() && i != CardType.LV_THEATER_RECOMMEND_RESERVATION.getVALUE()) {
            return false;
        }
        return true;
    }

    public static List LJFF(String target, List list) {
        int iMax;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        int iIndexOf = list.indexOf(target);
        int size = 0;
        if (iIndexOf == -1) {
            iMax = 0;
        } else {
            iMax = Math.max(0, iIndexOf - 10);
        }
        int iMin = Math.min(list.size(), iMax + 20);
        if (iMin >= 0) {
            if (iMin > list.size()) {
                size = list.size();
            } else {
                size = iMin;
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) list.subList(iMax, size));
    }

    public static void LIZJ(int i, C09L5 c09l5) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        float fFloatValue8;
        List<SingleCardUI> cardUI = LvTheaterSettingExp.LIZ().getCardUI();
        Object obj = null;
        if (cardUI != null) {
            Iterator<T> it = cardUI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((SingleCardUI) next).getRenderType() == i) {
                    obj = next;
                    break;
                }
            }
            SingleCardUI singleCardUI = (SingleCardUI) obj;
            if (singleCardUI != null) {
                Float width = singleCardUI.getWidth();
                float fFloatValue9 = 0.0f;
                if (width != null) {
                    fFloatValue = width.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                c09l5.LJI = fFloatValue;
                Float height = singleCardUI.getHeight();
                if (height != null) {
                    fFloatValue2 = height.floatValue();
                } else {
                    fFloatValue2 = 0.0f;
                }
                c09l5.LJII = fFloatValue2;
                Float widthPercent = singleCardUI.getWidthPercent();
                if (widthPercent != null) {
                    fFloatValue3 = widthPercent.floatValue();
                } else {
                    fFloatValue3 = 0.0f;
                }
                c09l5.LJIIIIZZ = fFloatValue3;
                Float widthHeightRatio = singleCardUI.getWidthHeightRatio();
                if (widthHeightRatio != null) {
                    fFloatValue4 = widthHeightRatio.floatValue();
                } else {
                    fFloatValue4 = 0.0f;
                }
                c09l5.LJIIIZ = fFloatValue4;
                Float margin = singleCardUI.getMargin();
                if (margin != null) {
                    fFloatValue5 = margin.floatValue();
                } else {
                    fFloatValue5 = 0.0f;
                }
                c09l5.LJIIJ = fFloatValue5;
                Float marginLeft = singleCardUI.getMarginLeft();
                if (marginLeft != null) {
                    fFloatValue6 = marginLeft.floatValue();
                } else {
                    fFloatValue6 = 0.0f;
                }
                c09l5.LJIIJJI = fFloatValue6;
                Float marginTop = singleCardUI.getMarginTop();
                if (marginTop != null) {
                    fFloatValue7 = marginTop.floatValue();
                } else {
                    fFloatValue7 = 0.0f;
                }
                c09l5.LJIIL = fFloatValue7;
                Float marginRight = singleCardUI.getMarginRight();
                if (marginRight != null) {
                    fFloatValue8 = marginRight.floatValue();
                } else {
                    fFloatValue8 = 0.0f;
                }
                c09l5.LJIILIIL = fFloatValue8;
                Float marginBottom = singleCardUI.getMarginBottom();
                if (marginBottom != null) {
                    fFloatValue9 = marginBottom.floatValue();
                }
                c09l5.LJIILJJIL = fFloatValue9;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(org.json.JSONObject r13, java.util.ArrayList r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.dynamic.PageCardManager.LIZIZ(org.json.JSONObject, java.util.ArrayList):java.util.List");
    }

    public static void LIZ(JSONObject jSONObject, CardDescription description, List pageCards, int i, int i2) {
        Integer numValueOf;
        Integer numValueOf2;
        Aweme aweme;
        LynxInfo lynxInfo;
        TopicCardAppointStruct topicCardAppointStruct;
        EntFeedItemType entFeedItemType;
        InterfaceC2383809Fp c2383509Fm;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(pageCards, "pageCards");
        C2388209Hh c2388209Hh = C2388209Hh.LIZ;
        String cardDescriptionTypeKeyName = description.getCardDescriptionTypeKeyName();
        if (cardDescriptionTypeKeyName == null) {
            cardDescriptionTypeKeyName = "null";
        }
        c2388209Hh.getClass();
        int iLIZLLL = C2388209Hh.LIZLLL(jSONObject, cardDescriptionTypeKeyName);
        InterfaceC2383809Fp interfaceC2383809Fp = null;
        if (description.isArray()) {
            Map<Integer, Integer> cardTypes = description.getCardTypes();
            if (cardTypes != null) {
                numValueOf = cardTypes.get(Integer.valueOf(iLIZLLL));
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = Integer.valueOf(description.getCardType());
        }
        if (iLIZLLL >= 0 && numValueOf != null) {
            LIZ.put(Integer.valueOf(iLIZLLL), numValueOf);
            C09L5 c09l5 = new C09L5();
            c09l5.LIZ = numValueOf.intValue();
            c09l5.LIZIZ = iLIZLLL;
            c09l5.LIZJ = jSONObject;
            c09l5.LJIILL = description.getArrayTitle();
            LvTheaterSettingData lvTheaterSettingData = LvTheaterSettingExp.LIZ;
            int iLIZJ = LvTheaterSettingExp.LIZJ();
            if (description.isArray()) {
                numValueOf2 = description.getSpanSize();
            } else {
                numValueOf2 = Integer.valueOf(iLIZJ);
            }
            if (numValueOf2 != null) {
                iLIZJ = numValueOf2.intValue();
            }
            c09l5.LJIL = iLIZJ;
            c09l5.LJJ = LvTheaterSettingExp.LIZJ();
            c09l5.LJJIFFI = i;
            c09l5.LJJI = i2;
            Float horizontalSpace = description.getHorizontalSpace();
            if (horizontalSpace == null) {
                horizontalSpace = Float.valueOf(0.0f);
            }
            c09l5.LJIILLIIL = horizontalSpace;
            Float verticalSpace = description.getVerticalSpace();
            if (verticalSpace == null) {
                verticalSpace = Float.valueOf(0.0f);
            }
            c09l5.LJIIZILJ = verticalSpace;
            Float leftSpace = description.getLeftSpace();
            if (leftSpace == null) {
                leftSpace = Float.valueOf(0.0f);
            }
            c09l5.LJIJ = leftSpace;
            Float rightSpace = description.getRightSpace();
            if (rightSpace == null) {
                rightSpace = Float.valueOf(0.0f);
            }
            c09l5.LJIJI = rightSpace;
            Float topSpace = description.getTopSpace();
            if (topSpace == null) {
                topSpace = Float.valueOf(0.0f);
            }
            c09l5.LJIJJ = topSpace;
            Float bottomSpace = description.getBottomSpace();
            if (bottomSpace == null) {
                bottomSpace = Float.valueOf(0.0f);
            }
            c09l5.LJIJJLI = bottomSpace;
            if (LJ(c09l5.LIZ)) {
                JSONObject jSONObject2 = c09l5.LIZJ;
                if (jSONObject2 != null) {
                    try {
                        try {
                            aweme = (Aweme) C1444660naX.LIZIZ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "aweme_info")), Aweme.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "convertToEntFeedItemInfo", "java/lang/Exception", ProfileManager.VERSION);
                            aweme = null;
                        }
                        try {
                            lynxInfo = (LynxInfo) C1444660naX.LIZIZ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "lynx_info")), LynxInfo.class);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "convertToEntFeedItemInfo", "java/lang/Exception", ProfileManager.VERSION);
                            lynxInfo = null;
                        }
                        try {
                            topicCardAppointStruct = (TopicCardAppointStruct) C1444660naX.LIZIZ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "appoint_info")), TopicCardAppointStruct.class);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "convertToEntFeedItemInfo", "java/lang/Exception", ProfileManager.VERSION);
                            topicCardAppointStruct = null;
                        }
                        int i3 = JSONObjectProtectorUtils.getInt(jSONObject2, "type");
                        int i4 = JSONObjectProtectorUtils.getInt(jSONObject2, "render_type");
                        C09G7 c09g7 = EntFeedItemType.Companion;
                        Integer numValueOf3 = Integer.valueOf(i3);
                        c09g7.getClass();
                        if (numValueOf3 == null || (entFeedItemType = EntFeedItemType.map.get(numValueOf3)) == null) {
                            entFeedItemType = EntFeedItemType.UNKNOWN;
                        }
                        if (aweme != null || lynxInfo != null || topicCardAppointStruct != null) {
                            if (i4 != CardType.LV_THEATER_RECOMMEND_LONG_VIDEO.getVALUE() && i4 != CardType.LV_THEATER_RECOMMEND_SERIES.getVALUE()) {
                                if (i4 == CardType.LV_THEATER_RECOMMEND_RESERVATION.getVALUE()) {
                                    c2383509Fm = new C2383509Fm(entFeedItemType, aweme, topicCardAppointStruct, null, 8);
                                } else if (i4 == CardType.FE_ANNIEX_CARD.getVALUE()) {
                                    c2383509Fm = new C2323531FqW(lynxInfo);
                                } else if (i4 == CardType.FE_HUNTER_CARD.getVALUE()) {
                                    c2383509Fm = new C2323521FqV(lynxInfo);
                                }
                            } else {
                                c2383509Fm = new C2383509Fm(entFeedItemType, aweme, null, null, 12);
                            }
                            interfaceC2383809Fp = c2383509Fm;
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "convertToEntFeedItemInfo", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                c09l5.LIZLLL = interfaceC2383809Fp;
            }
            if (c09l5.LIZ == CardType.FE_ANNIEX_CARD.getVALUE() || c09l5.LIZ == CardType.FE_HUNTER_CARD.getVALUE()) {
                if (C410370FwG.LIZ(description.getSubParamName())) {
                    c09l5.LJ = FormatExtensionKtKt.toJSONString(jSONObject);
                } else {
                    C2388209Hh c2388209Hh2 = C2388209Hh.LIZ;
                    List<Map<Integer, List<Map<String, String>>>> subParamName = description.getSubParamName();
                    c2388209Hh2.getClass();
                    c09l5.LJ = C2388209Hh.LJIIIZ(iLIZLLL, subParamName, jSONObject);
                }
                if (!C410370FwG.LIZ(description.getSchemaParamName())) {
                    C2388209Hh c2388209Hh3 = C2388209Hh.LIZ;
                    List<Map<Integer, List<Map<String, String>>>> schemaParamName = description.getSchemaParamName();
                    c2388209Hh3.getClass();
                    c09l5.LJFF = C2388209Hh.LJIIIZ(iLIZLLL, schemaParamName, jSONObject);
                }
            }
            LIZJ(iLIZLLL, c09l5);
            ((ArrayList) pageCards).add(c09l5);
        }
    }
}
