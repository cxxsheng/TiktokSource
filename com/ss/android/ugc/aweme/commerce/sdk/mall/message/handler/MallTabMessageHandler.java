package com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler;

import X.AbstractC1022410cbU;
import X.C028B;
import X.C0NA8;
import X.C0NDR;
import X.C1022180cb7;
import X.C1022190cb8;
import X.C1D5G;
import X.C1FB3;
import X.C2306731FAu;
import X.C2306751FAw;
import X.C2306761FAx;
import X.C594950NFa;
import X.InterfaceC1005100c9Z;
import X.InterfaceC2306631FAk;
import X.InterfaceC2306641FAl;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.BubbleCarryInfo;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.CompensationSource;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.RequestSource;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleFailType;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler.MallTabMessageHandler;
import com.ss.android.ugc.aweme.commerce.service.mallmessage.model.MallMessageInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes47.dex */
public final class MallTabMessageHandler implements C1FB3 {
    public static final MallTabMessageHandler LIZ = new MallTabMessageHandler();
    public static C594950NFa LIZIZ;
    public static BubbleCarryInfo LIZJ;
    public static BubbleCarryInfo LIZLLL;
    public static boolean LJ;

    public static void LIZIZ() {
        LIZIZ = null;
        C0NDR.LIZ = null;
        LIZJ = null;
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Bh1("homepage_mall");
        }
    }

    public static boolean LJIIIIZZ() {
        String str;
        C594950NFa c594950NFa = LIZIZ;
        if (c594950NFa != null && !c594950NFa.LIZLLL && (str = c594950NFa.LIZ) != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZJ() {
        ALog.i("mall_message", "MallTabMessageHandler consumeBubbleByRouter");
        BubbleCarryInfo bubbleCarryInfo = LIZJ;
        if (bubbleCarryInfo != null && bubbleCarryInfo.getSkipUrl().length() > 0) {
            SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), LJFF(bubbleCarryInfo).toString()).open();
            bubbleCarryInfo.setConsumed(true);
            return;
        }
        LIZIZ();
    }

    public static Uri LIZLLL() {
        ALog.i("mall_message", "MallTabMessageHandler consumeBubbleByUri");
        BubbleCarryInfo bubbleCarryInfo = LIZJ;
        if (bubbleCarryInfo != null && bubbleCarryInfo.getSkipUrl().length() > 0) {
            Uri uriLJFF = LJFF(bubbleCarryInfo);
            bubbleCarryInfo.setConsumed(true);
            return uriLJFF;
        }
        LIZIZ();
        return null;
    }

    public static Uri LJ() {
        ALog.i("mall_message", "MallTabMessageHandler consumeDotByUri");
        C594950NFa c594950NFa = LIZIZ;
        if (c594950NFa != null && c594950NFa.LIZ.length() > 0) {
            Uri uriLJI = LJI(c594950NFa, LIZJ);
            c594950NFa.LIZLLL = true;
            return uriLJI;
        }
        LIZIZ();
        return null;
    }

    public static String LJII() {
        String enterWithToast;
        String toastText;
        String strIsToastShowing;
        if (LIZJ == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        BubbleCarryInfo bubbleCarryInfo = LIZJ;
        String str = "0";
        if (bubbleCarryInfo == null || (enterWithToast = bubbleCarryInfo.getEnterWithToast()) == null) {
            enterWithToast = "0";
        }
        jsonObject.addProperty("current_toast_type", enterWithToast);
        BubbleCarryInfo bubbleCarryInfo2 = LIZJ;
        if (bubbleCarryInfo2 == null || (toastText = bubbleCarryInfo2.getToastText()) == null) {
            toastText = "";
        }
        jsonObject.addProperty("current_toast_text", toastText);
        BubbleCarryInfo bubbleCarryInfo3 = LIZJ;
        if (bubbleCarryInfo3 != null && (strIsToastShowing = bubbleCarryInfo3.isToastShowing()) != null) {
            str = strIsToastShowing;
        }
        jsonObject.addProperty("is_toast_showing", str);
        return GsonProtectorUtils.toJson(new Gson(), (JsonElement) jsonObject);
    }

    public static Uri LJFF(BubbleCarryInfo bubbleCarryInfo) {
        boolean z;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("enter_with_toast", bubbleCarryInfo.getEnterWithToast()), new Pair("toast_msg_sub_type", bubbleCarryInfo.getMsgSubType()), new Pair("is_toast_showing", bubbleCarryInfo.isToastShowing()), new Pair("toast_msg_text", bubbleCarryInfo.getToastText()), new Pair("toast_msg_img", bubbleCarryInfo.getToastImg()));
        String enterMethod = bubbleCarryInfo.getEnterMethod();
        if (enterMethod != null && enterMethod.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            mapMutableMapOf.put("enter_method", bubbleCarryInfo.getEnterMethod());
        }
        String enterFrom = bubbleCarryInfo.getEnterFrom();
        if (enterFrom != null && enterFrom.length() != 0) {
            mapMutableMapOf.put("enter_from", bubbleCarryInfo.getEnterFrom());
        }
        Gson gson = new Gson();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_with_toast", bubbleCarryInfo.getEnterWithToast());
        linkedHashMap.put("is_toast_showing", bubbleCarryInfo.isToastShowing());
        String toastText = bubbleCarryInfo.getToastText();
        String str = "";
        if (toastText == null) {
            toastText = "";
        }
        linkedHashMap.put("toast_text", toastText);
        String enterMethod2 = bubbleCarryInfo.getEnterMethod();
        if (enterMethod2 != null) {
            str = enterMethod2;
        }
        linkedHashMap.put("enter_method", str);
        linkedHashMap.put("duration_gap", Long.valueOf(System.currentTimeMillis() - bubbleCarryInfo.getShowTimestamp()));
        mapMutableMapOf.put("xtab_toast_info", GsonProtectorUtils.toJson(gson, linkedHashMap));
        Uri uri = Uri.parse(bubbleCarryInfo.getSkipUrl());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return C028B.LIZLLL(uri, mapMutableMapOf);
    }

    public static Uri LJI(C594950NFa c594950NFa, BubbleCarryInfo bubbleCarryInfo) {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bubbleCarryInfo != null) {
            linkedHashMap.put("enter_with_toast", bubbleCarryInfo.getEnterWithToast());
            linkedHashMap.put("toast_msg_sub_type", bubbleCarryInfo.getMsgSubType());
            linkedHashMap.put("is_toast_showing", bubbleCarryInfo.isToastShowing());
            String toastText = bubbleCarryInfo.getToastText();
            String str = "";
            if (toastText == null) {
                toastText = "";
            }
            linkedHashMap.put("toast_msg_text", toastText);
            String toastImg = bubbleCarryInfo.getToastImg();
            if (toastImg == null) {
                toastImg = "";
            }
            linkedHashMap.put("toast_msg_img", toastImg);
            String enterMethod = bubbleCarryInfo.getEnterMethod();
            if (enterMethod != null && enterMethod.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String enterMethod2 = bubbleCarryInfo.getEnterMethod();
                if (enterMethod2 == null) {
                    enterMethod2 = "";
                }
                linkedHashMap.put("enter_method", enterMethod2);
            }
            String enterFrom = bubbleCarryInfo.getEnterFrom();
            if (enterFrom != null && enterFrom.length() != 0) {
                String enterFrom2 = bubbleCarryInfo.getEnterFrom();
                if (enterFrom2 == null) {
                    enterFrom2 = "";
                }
                linkedHashMap.put("enter_from", enterFrom2);
            }
            Gson gson = new Gson();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("enter_with_toast", bubbleCarryInfo.getEnterWithToast());
            linkedHashMap2.put("is_toast_showing", bubbleCarryInfo.isToastShowing());
            String toastText2 = bubbleCarryInfo.getToastText();
            if (toastText2 == null) {
                toastText2 = "";
            }
            linkedHashMap2.put("toast_text", toastText2);
            String enterMethod3 = bubbleCarryInfo.getEnterMethod();
            if (enterMethod3 != null) {
                str = enterMethod3;
            }
            linkedHashMap2.put("enter_method", str);
            linkedHashMap2.put("duration_gap", Long.valueOf(System.currentTimeMillis() - bubbleCarryInfo.getShowTimestamp()));
            linkedHashMap.put("xtab_toast_info", GsonProtectorUtils.toJson(gson, linkedHashMap2));
        }
        Uri uri = Uri.parse(c594950NFa.LIZ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return C028B.LIZLLL(uri, linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0c9Z, X.1FAt] */
    @Override // X.C1FB3
    public final void LIZ(MallMessageInfo mallMessageInfo, MallBubbleMessage originalMessage) {
        final AbstractC1022410cbU c1022180cb7;
        MallBubbleFailType mallBubbleFailType;
        List<String> urlList;
        String str;
        Intrinsics.checkNotNullParameter(originalMessage, "originalMessage");
        if (mallMessageInfo != null) {
            final MallBubbleMessage bubbleMsg = mallMessageInfo.getBubbleMsg();
            final MallMessageInfo.MallRedTag redTag = mallMessageInfo.getRedTag();
            if (bubbleMsg == null) {
                if (redTag != null) {
                    Integer tagType = redTag.getTagType();
                    if (tagType != null && tagType.intValue() == 0) {
                        if (originalMessage.getMsgSubType() == 4 || originalMessage.getMsgSubType() == 7) {
                            Integer numLIZIZ = C0NA8.LIZIZ();
                            if (numLIZIZ == null || numLIZIZ.intValue() != 3) {
                                MallTabAbility.LIZIZ(2);
                            }
                            LIZIZ = null;
                            C0NDR.LIZ = null;
                            return;
                        }
                        return;
                    }
                    if (tagType == null) {
                        return;
                    }
                    if (tagType.intValue() == 1) {
                        LJIIIZ(redTag, originalMessage, "");
                        return;
                    } else {
                        if (tagType.intValue() != 2) {
                            return;
                        }
                        LJIIJ(redTag, originalMessage, "");
                        return;
                    }
                }
                return;
            }
            if (redTag == null) {
                return;
            }
            final RequestSource requestSource = RequestSource.MESSAGE_SPLIT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("messageUpdate, data=");
            sb.append(bubbleMsg.getLogMessage());
            ALog.i("mall_message", StringBuilderCache.release(sb));
            CompensationSource compensationSource = CompensationSource.NOT_COMPENSATION;
            C2306731FAu.LIZLLL(bubbleMsg, requestSource, compensationSource);
            MallBubbleMessage.Icon icon = bubbleMsg.getIcon();
            if (icon != null && (urlList = icon.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
                c1022180cb7 = new C1022190cb8("homepage_mall", bubbleMsg.getShowSeconds(), null, str, null, bubbleMsg.getText(), 20);
                c1022180cb7.LIZ(bubbleMsg.getBubbleComponentId());
                c1022180cb7.LIZLLL = false;
            } else {
                c1022180cb7 = new C1022180cb7("homepage_mall", bubbleMsg.getText(), 5);
                c1022180cb7.LIZ(bubbleMsg.getBubbleComponentId());
                c1022180cb7.LIZJ = bubbleMsg.getShowSeconds();
                c1022180cb7.LIZLLL = false;
            }
            boolean zLJ = C0NA8.LJ();
            MallBubbleManager.LIZ.getClass();
            boolean z = MallBubbleManager.LJI;
            if (!zLJ) {
                if (!z) {
                    final ?? r2 = new InterfaceC1005100c9Z() { // from class: X.1FAt
                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                            MallBubbleMessage mallBubbleMessage = bubbleMsg;
                            BubbleCarryInfo bubbleCarryInfo = MallTabMessageHandler.LIZJ;
                            if (bubbleCarryInfo != null) {
                                bubbleCarryInfo.setEnterMethod("click_ecom_tab_toast");
                            }
                            MallTabMessageHandler.LIZJ();
                            C1FB9 c1fb9 = new C1FB9();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(mallBubbleMessage.getMsgType());
                            sb2.append('_');
                            sb2.append(mallBubbleMessage.getMsgSubType());
                            c1fb9.LJFF = StringBuilderCache.release(sb2);
                            c1fb9.LJI = mallBubbleMessage.getText();
                            c1fb9.LJIIIIZZ = mallBubbleMessage.getBubbleComponentId();
                            c1fb9.LJI();
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                            BubbleCarryInfo bubbleCarryInfo;
                            MallBubbleMessage mallBubbleMessage = bubbleMsg;
                            MallMessageInfo.MallRedTag mallRedTag = redTag;
                            MallTabMessageHandler.LJ = false;
                            Integer intOrNull = null;
                            if (!C0NA8.LJ() && (bubbleCarryInfo = MallTabMessageHandler.LIZJ) != null) {
                                bubbleCarryInfo.setToastShowing("0");
                                bubbleCarryInfo.setEnterFrom(null);
                                bubbleCarryInfo.setEnterMethod(null);
                            }
                            String text = mallRedTag.getText();
                            if (text != null) {
                                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(text);
                            }
                            Integer tagType2 = mallRedTag.getTagType();
                            if (tagType2 != null && tagType2.intValue() == 2 && intOrNull != null && intOrNull.intValue() > 0) {
                                MallTabMessageHandler.LJIIJ(mallRedTag, mallBubbleMessage, "bubble_dismiss");
                            } else {
                                if (C0NA8.LJ()) {
                                    return;
                                }
                                MallTabMessageHandler.LJIIIZ(mallRedTag, mallBubbleMessage, "bubble_dismiss");
                            }
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            String str2;
                            List<String> urlList2;
                            MallBubbleMessage mallBubbleMessage = bubbleMsg;
                            MallBubbleManager.LIZ.getClass();
                            String enterFrom = null;
                            MallBubbleManager.LIZJ = null;
                            boolean z2 = true;
                            MallTabMessageHandler.LJ = true;
                            if (mallBubbleMessage.getSkipUrl().length() <= 0) {
                                z2 = false;
                            }
                            if (z2) {
                                Integer msgShowType = mallBubbleMessage.getMsgShowType();
                                String skipUrl = mallBubbleMessage.getSkipUrl();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(mallBubbleMessage.getMsgType());
                                sb2.append('_');
                                sb2.append(mallBubbleMessage.getMsgSubType());
                                String strRelease = StringBuilderCache.release(sb2);
                                String strValueOf = String.valueOf(mallBubbleMessage.getMsgSubType());
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("ecom_tab_toast_message_");
                                sb3.append(mallBubbleMessage.getMsgType());
                                sb3.append('_');
                                sb3.append(mallBubbleMessage.getMsgSubType());
                                String strRelease2 = StringBuilderCache.release(sb3);
                                String text = mallBubbleMessage.getText();
                                MallBubbleMessage.Icon icon2 = mallBubbleMessage.getIcon();
                                if (icon2 != null && (urlList2 = icon2.getUrlList()) != null) {
                                    str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0);
                                } else {
                                    str2 = null;
                                }
                                BubbleCarryInfo bubbleCarryInfo = new BubbleCarryInfo(msgShowType, strRelease2, null, skipUrl, false, "", strRelease, strValueOf, str2, text, jCurrentTimeMillis, ProfileManager.VERSION, false, 0L);
                                MallTabMessageHandler.LIZJ = bubbleCarryInfo;
                                MallTabMessageHandler.LIZLLL = bubbleCarryInfo;
                            }
                            C1BT3 c1bt3 = C1BT2.LIZ;
                            BubbleCarryInfo bubbleCarryInfo2 = MallTabMessageHandler.LIZJ;
                            if (bubbleCarryInfo2 != null) {
                                enterFrom = bubbleCarryInfo2.getEnterFrom();
                            }
                            C1BT2.LIZ.LJII(enterFrom);
                            C1FBA c1fba = new C1FBA();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(mallBubbleMessage.getMsgType());
                            sb4.append('_');
                            sb4.append(mallBubbleMessage.getMsgSubType());
                            c1fba.LJFF = StringBuilderCache.release(sb4);
                            c1fba.LJI = mallBubbleMessage.getText();
                            c1fba.LJIIIIZZ = mallBubbleMessage.getBubbleComponentId();
                            c1fba.LJI();
                            C2282241EEp c2282241EEp = new C2282241EEp();
                            c2282241EEp.LJ = String.valueOf(mallBubbleMessage.getMsgType());
                            c2282241EEp.LJFF = String.valueOf(mallBubbleMessage.getMsgSubType());
                            c2282241EEp.LJI = Boolean.TRUE;
                            c2282241EEp.LJI();
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failMessage) {
                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                            MallBubbleMessage mallBubbleMessage = bubbleMsg;
                            MallTabMessageHandler.LJ = false;
                            C2282241EEp c2282241EEp = new C2282241EEp();
                            c2282241EEp.LJ = String.valueOf(mallBubbleMessage.getMsgType());
                            c2282241EEp.LJFF = String.valueOf(mallBubbleMessage.getMsgSubType());
                            c2282241EEp.LJI = Boolean.FALSE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MainFrame_");
                            sb2.append(failMessage);
                            c2282241EEp.LJII = StringBuilderCache.release(sb2);
                            c2282241EEp.LJI();
                        }
                    };
                    MallTabAbility.LIZLLL(new C2306761FAx(bubbleMsg, c1022180cb7, r2, compensationSource, new InterfaceC2306641FAl() { // from class: X.1FAz
                        @Override // X.InterfaceC2306641FAl
                        public final void LIZ() {
                            MallBubbleMessage mallBubbleMessage = bubbleMsg;
                            RequestSource requestSource2 = requestSource;
                            CompensationSource compensationSource2 = CompensationSource.MAIN_FRAMEWORK;
                            C2306731FAu.LIZLLL(mallBubbleMessage, requestSource2, compensationSource2);
                            if (!C0NA8.LJ()) {
                                MallTabAbility.LIZLLL(new C2306761FAx(bubbleMsg, c1022180cb7, r2, compensationSource2, null, requestSource, 208));
                                return;
                            }
                            C2306731FAu.LIZJ(bubbleMsg, requestSource.getSource(), compensationSource2, MallBubbleFailType.MALL_VISIBLE.getMessage());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MallTabMessageHandler onCompensate showBubble fail bubbleId=");
                            sb2.append(bubbleMsg.hashCode());
                            sb2.append(", reason=mallTabSelected");
                            ALog.i("mall_message", StringBuilderCache.release(sb2));
                        }
                    }, requestSource, 192));
                    return;
                }
            } else {
                if (!z) {
                    if (zLJ) {
                        mallBubbleFailType = MallBubbleFailType.MALL_VISIBLE;
                    } else {
                        mallBubbleFailType = MallBubbleFailType.UNKNOWN;
                    }
                }
                C2306731FAu.LIZJ(bubbleMsg, requestSource.getSource(), compensationSource, mallBubbleFailType.getMessage());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MallTabMessageHandler showBubble fail bubbleId=");
                sb2.append(bubbleMsg.hashCode());
                sb2.append(", reason=");
                sb2.append(mallBubbleFailType.getMessage());
                ALog.i("mall_message", StringBuilderCache.release(sb2));
            }
            mallBubbleFailType = MallBubbleFailType.LOWER_PRIORITY;
            C2306731FAu.LIZJ(bubbleMsg, requestSource.getSource(), compensationSource, mallBubbleFailType.getMessage());
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("MallTabMessageHandler showBubble fail bubbleId=");
            sb22.append(bubbleMsg.hashCode());
            sb22.append(", reason=");
            sb22.append(mallBubbleFailType.getMessage());
            ALog.i("mall_message", StringBuilderCache.release(sb22));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(final MallMessageInfo.MallRedTag mallRedTag, MallBubbleMessage mallBubbleMessage, String str) {
        Integer numLIZIZ = C0NA8.LIZIZ();
        if ((numLIZIZ == null || numLIZIZ.intValue() != 3) && !C0NA8.LJ()) {
            final ALambdaS522S0200000_50 aLambdaS522S0200000_50 = new ALambdaS522S0200000_50(mallRedTag, mallBubbleMessage, 26);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = str;
            if (mallBubbleMessage.getMsgSubType() != 5 && mallBubbleMessage.getMsgSubType() != 6) {
                if (mallBubbleMessage.getMsgSubType() == 3) {
                    objectRef.element = "message_red_tag";
                }
            } else {
                objectRef.element = "order_red_tag";
            }
            MallTabAbility.LIZJ(new C2306751FAw(null, null, mallRedTag.getRedDotComponentId(), null, (String) objectRef.element, aLambdaS522S0200000_50, new InterfaceC2306631FAk() { // from class: X.1FAq
                @Override // X.InterfaceC2306631FAk
                public final void LIZ() {
                    Integer numLIZIZ2 = C0NA8.LIZIZ();
                    if ((numLIZIZ2 == null || numLIZIZ2.intValue() != 3) && !C0NA8.LJ()) {
                        MallTabAbility.LIZJ(new C2306751FAw(null, null, mallRedTag.getRedDotComponentId(), null, objectRef.element, aLambdaS522S0200000_50, null, CompensationSource.MAIN_FRAMEWORK, null, 1864));
                    }
                }
            }, null, null, 1928));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJ(final MallMessageInfo.MallRedTag mallRedTag, MallBubbleMessage mallBubbleMessage, String str) {
        Integer intOrNull;
        Integer numLIZIZ = C0NA8.LIZIZ();
        if (numLIZIZ == null || numLIZIZ.intValue() != 3) {
            final ALambdaS522S0200000_50 aLambdaS522S0200000_50 = new ALambdaS522S0200000_50(mallRedTag, mallBubbleMessage, 27);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = str;
            if (mallBubbleMessage.getMsgSubType() != 5 && mallBubbleMessage.getMsgSubType() != 6) {
                if (mallBubbleMessage.getMsgSubType() == 3) {
                    objectRef.element = "message_red_tag";
                }
            } else {
                objectRef.element = "order_red_tag";
            }
            InterfaceC2306631FAk interfaceC2306631FAk = new InterfaceC2306631FAk() { // from class: X.1FAp
                @Override // X.InterfaceC2306631FAk
                public final void LIZ() {
                    Integer intOrNull2;
                    String redDotComponentId;
                    String text;
                    Integer numLIZIZ2 = C0NA8.LIZIZ();
                    if ((numLIZIZ2 == null || numLIZIZ2.intValue() != 3) && !C0NA8.LJ()) {
                        MallMessageInfo.MallRedTag mallRedTag2 = mallRedTag;
                        if (mallRedTag2 != null && (text = mallRedTag2.getText()) != null) {
                            intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(text);
                        } else {
                            intOrNull2 = null;
                        }
                        MallMessageInfo.MallRedTag mallRedTag3 = mallRedTag;
                        if (mallRedTag3 == null || (redDotComponentId = mallRedTag3.getRedDotComponentId()) == null) {
                            redDotComponentId = "";
                        }
                        MallTabAbility.LIZJ(new C2306751FAw(intOrNull2, null, redDotComponentId, null, objectRef.element, aLambdaS522S0200000_50, null, CompensationSource.MAIN_FRAMEWORK, null, 1864));
                    }
                }
            };
            String text = mallRedTag.getText();
            if (text != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(text);
            } else {
                intOrNull = null;
            }
            String redDotComponentId = mallRedTag.getRedDotComponentId();
            if (redDotComponentId == null) {
                redDotComponentId = "";
            }
            MallTabAbility.LIZJ(new C2306751FAw(intOrNull, null, redDotComponentId, null, (String) objectRef.element, aLambdaS522S0200000_50, interfaceC2306631FAk, null, null, 1928));
        }
    }
}
