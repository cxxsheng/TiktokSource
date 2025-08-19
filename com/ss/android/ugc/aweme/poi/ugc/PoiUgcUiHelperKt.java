package com.ss.android.ugc.aweme.poi.ugc;

import X.C0HHR;
import X.C0T9N;
import X.C0W7D;
import X.C1002310c54;
import X.C1IWJ;
import X.C2226408h9;
import X.C2250708l4;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTagType;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateTagBreakMode;
import com.ss.android.ugc.aweme.poi.model.feed.RateTagClickEventType;
import com.ss.android.ugc.aweme.poi.model.feed.TagClickEvent;
import com.ss.android.ugc.aweme.poi.model.feed.TagUiParams;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public final class PoiUgcUiHelperKt {
    public static final List<RateTag> LIZIZ() {
        RateCommonTagType rateCommonTagType = RateCommonTagType.TEXT;
        int value = rateCommonTagType.getValue();
        Integer.valueOf(0);
        TagUiParams tagUiParams = new TagUiParams(12, 400, null, null, null, null, null, null, "", "#57FFFFFF", RateTagBreakMode.BREAK_MODE_END.getMode(), 0, null);
        Integer.valueOf(0);
        RateCommonTag rateCommonTag = new RateCommonTag(value, null, "评分", new TagUiParams(12, 400, null, null, null, null, null, null, "", "#57161823", RateTagBreakMode.BREAK_MODE_END.getMode(), 0, tagUiParams), null, null, null);
        int value2 = rateCommonTagType.getValue();
        Integer.valueOf(0);
        int value3 = rateCommonTagType.getValue();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 0, 2, 2});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 0, 2, 2});
        Integer.valueOf(0);
        TagUiParams tagUiParams2 = new TagUiParams(12, 400, null, listListOf2, null, null, null, null, "", "#57FFFFFF", RateTagBreakMode.BREAK_MODE_END.getMode(), 0, null);
        Integer.valueOf(0);
        RateCommonTag rateCommonTag2 = new RateCommonTag(value3, null, Constants.COLON_SEPARATOR, new TagUiParams(12, 400, null, listListOf, null, null, null, null, "", "#57161823", RateTagBreakMode.BREAK_MODE_END.getMode(), 0, tagUiParams2), null, null, null);
        int value4 = rateCommonTagType.getValue();
        List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 0, 2, 2});
        Integer.valueOf(0);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new RateTag[]{new RateTag(rateCommonTag, new RateCommonTag(value2, null, "评分", new TagUiParams(12, 400, null, null, null, null, null, null, "", "#80FFFFFF", RateTagBreakMode.BREAK_MODE_END.getMode(), 0, null), null, null, null), null, null, null, null), new RateTag(rateCommonTag2, new RateCommonTag(value4, null, Constants.COLON_SEPARATOR, new TagUiParams(12, 400, null, listListOf3, null, null, null, null, "", "#80FFFFFF", RateTagBreakMode.BREAK_MODE_END.getMode(), 0, null), null, null, null), null, null, null, null)});
    }

    public static final boolean LJFF(C2226408h9 c2226408h9) {
        if (c2226408h9 != null && c2226408h9.LIZJ != null && c2226408h9.LIZLLL != null) {
            return true;
        }
        return false;
    }

    public static final void LJ(View root, PoiRepeatTextureBgView textureBg, C2226408h9 c2226408h9) {
        String strLIZ;
        String strLIZ2;
        int iLIZ;
        C1IWJ c1iwj;
        C1IWJ c1iwj2;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(textureBg, "textureBg");
        C2250708l4 c2250708l4 = null;
        if (c2226408h9 != null && (c1iwj2 = c2226408h9.LIZJ) != null) {
            strLIZ = c1iwj2.LIZ();
        } else {
            strLIZ = null;
        }
        if (TextUtils.isEmpty(strLIZ)) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(root.getContext(), R.color.__res_0x7f060226);
        } else {
            if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
                strLIZ2 = c1iwj.LIZ();
            } else {
                strLIZ2 = null;
            }
            iLIZ = C0W7D.LIZ(strLIZ2);
        }
        root.setBackgroundColor(iLIZ);
        if (c2226408h9 != null) {
            c2250708l4 = c2226408h9.LJFF;
        }
        textureBg.setManager(c2250708l4);
    }

    public static final RemoteImageView LIZ(Context context, final RateCommonTag commonTag, Map<String, String> params) {
        float dp;
        int dp2;
        int dp3;
        int dp4;
        List<Integer> margin;
        List<Integer> margin2;
        List<Integer> margin3;
        List<Integer> margin4;
        float fIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commonTag, "commonTag");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            RemoteImageView remoteImageView = new RemoteImageView(context);
            UrlModel imageUrl = commonTag.getImageUrl();
            if (imageUrl != null) {
                remoteImageView.setClickable(true);
                if (LargeFontModeService.LIZ() != null) {
                    ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                    if (imageUrl.getHeight().intValue() > 0) {
                        fIntValue = imageUrl.getHeight().intValue();
                    } else {
                        fIntValue = 16.0f;
                    }
                    dp = iLargeFontModeServiceLIZ.getSpecialPxSize(fIntValue);
                } else {
                    dp = DimensUtilKt.getDp(16);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) ((imageUrl.getWidth().intValue() / imageUrl.getHeight().intValue()) * dp), (int) dp);
                TagUiParams uiParams = commonTag.getUiParams();
                int dp5 = 0;
                if (uiParams != null && (margin4 = uiParams.getMargin()) != null) {
                    dp2 = DimensUtilKt.getDp(Integer.valueOf(margin4.get(0).intValue()));
                } else {
                    dp2 = 0;
                }
                TagUiParams uiParams2 = commonTag.getUiParams();
                if (uiParams2 != null && (margin3 = uiParams2.getMargin()) != null) {
                    dp3 = DimensUtilKt.getDp(Integer.valueOf(margin3.get(1).intValue()));
                } else {
                    dp3 = 0;
                }
                TagUiParams uiParams3 = commonTag.getUiParams();
                if (uiParams3 != null && (margin2 = uiParams3.getMargin()) != null) {
                    dp4 = DimensUtilKt.getDp(Integer.valueOf(margin2.get(2).intValue()));
                } else {
                    dp4 = 0;
                }
                TagUiParams uiParams4 = commonTag.getUiParams();
                if (uiParams4 != null && (margin = uiParams4.getMargin()) != null) {
                    dp5 = DimensUtilKt.getDp(Integer.valueOf(margin.get(3).intValue()));
                }
                layoutParams.setMargins(dp2, dp3, dp4, dp5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                C0HHR.LJ(remoteImageView, new C0T9N() { // from class: X.0lzo
                    @Override // X.C0T9N
                    public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        info.setContentDescription(commonTag.getText());
                    }
                });
                FrescoHelper.LJIIJJI(imageUrl, remoteImageView);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS18S0200000_4(commonTag, params, 296));
            return remoteImageView;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.poi25", "gimrattag", "java/lang/Exception", ProfileManager.VERSION);
            return new RemoteImageView(context);
        }
    }

    public static final void LIZLLL(Context context, TagClickEvent clickEvent, Map<String, String> params) {
        Object objCreateFailure;
        HashMap map;
        Object objCreateFailure2;
        String str = "";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        Intrinsics.checkNotNullParameter(params, "params");
        int eventType = clickEvent.getEventType();
        if (eventType == RateTagClickEventType.TOAST.getValue()) {
            DmtToast.makeNeutralToast(context, clickEvent.getToastContent()).show();
        } else if (eventType == RateTagClickEventType.ROUTER.getValue()) {
            try {
                String str2 = params.get("ugc_mob_params");
                if (str2 != null) {
                    String string = Uri.parse(clickEvent.getJumpUrl()).buildUpon().appendQueryParameter("ugc_mob_params", str2).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    SmartRouter.buildRoute(context, string).open();
                } else {
                    SmartRouter.buildRoute(context, clickEvent.getJumpUrl()).open();
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.poi25", "hcle", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                SmartRouter.buildRoute(context, clickEvent.getJumpUrl()).open();
            }
            Result.m1865boximpl(objCreateFailure);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        try {
            String mobExtraParams = clickEvent.getMobExtraParams();
            if (mobExtraParams == null) {
                mobExtraParams = "";
            }
            Map<String, Object> map2 = JsonExtKt.toMap(new JSONObject(mobExtraParams));
            if (!(map2 instanceof HashMap) || (map = (HashMap) map2) == null) {
                map = new HashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.poi25", "hcle", "java/lang/Exception", ProfileManager.VERSION);
            map = new HashMap();
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(params);
        String str3 = (String) mutableMap.remove("ugc_mob_params");
        if (str3 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str3);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.opt(next));
                }
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.u.poi25", "hcle", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Result.m1865boximpl(objCreateFailure2);
        }
        map.putAll(mutableMap);
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        String mobEventName = clickEvent.getMobEventName();
        if (mobEventName != null) {
            str = mobEventName;
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e5 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0168 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0180 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a5 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b5 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c9 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d4 A[Catch: Exception -> 0x01e9, TryCatch #0 {Exception -> 0x01e9, blocks: (B:3:0x0013, B:5:0x0032, B:7:0x003f, B:9:0x0045, B:10:0x0049, B:11:0x0055, B:17:0x0067, B:19:0x006d, B:20:0x0072, B:23:0x007d, B:25:0x0083, B:31:0x0096, B:33:0x009c, B:27:0x0089, B:34:0x00a3, B:40:0x00b0, B:42:0x00b6, B:43:0x00c8, B:45:0x00ce, B:49:0x00e5, B:51:0x00eb, B:57:0x0105, B:59:0x010b, B:60:0x011d, B:72:0x0132, B:74:0x0138, B:75:0x014a, B:78:0x0162, B:80:0x0168, B:81:0x017a, B:83:0x0180, B:84:0x0192, B:86:0x01a5, B:87:0x01ad, B:89:0x01b5, B:91:0x01bb, B:92:0x01bd, B:94:0x01c9, B:95:0x01d4, B:97:0x01dc, B:99:0x01e2, B:100:0x01e5, B:77:0x0150, B:29:0x0090, B:13:0x005c), top: B:105:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.dux.text.DuxTextView LIZJ(android.content.Context r14, com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag r15, java.util.Map<java.lang.String, java.lang.String> r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt.LIZJ(android.content.Context, com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag, java.util.Map, boolean):com.bytedance.dux.text.DuxTextView");
    }
}
