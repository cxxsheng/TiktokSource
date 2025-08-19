package com.ss.android.ugc.aweme.innerpush.tools;

import O.O;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerColorRes;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.innerpush.banner.widget.PaddingGradientDrawable;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NormativeBannerHelper {
    public static final NormativeBannerHelper INSTANCE = new NormativeBannerHelper();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void logInnerPushEvent(String actionType, NormativeBannerMobParams normativeBannerMobParams) {
        Map<String, String> slideUpParams;
        Map<String, String> showParams;
        Map<String, String> closeParams;
        InnerPushTemplateInfo templateInfo;
        Long templateId;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (normativeBannerMobParams == null) {
            return;
        }
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> generalParams = normativeBannerMobParams.getGeneralParams();
        if (generalParams != null) {
            linkedHashMap.putAll(generalParams);
        }
        switch (actionType.hashCode()) {
            case -1272607767:
                if (actionType.equals("slide_up") && (slideUpParams = normativeBannerMobParams.getSlideUpParams()) != null) {
                    linkedHashMap.putAll(slideUpParams);
                    break;
                }
                break;
            case 3529469:
                if (actionType.equals("show") && (showParams = normativeBannerMobParams.getShowParams()) != null) {
                    linkedHashMap.putAll(showParams);
                    break;
                }
                break;
            case 94756344:
                if (actionType.equals("close") && (closeParams = normativeBannerMobParams.getCloseParams()) != null) {
                    linkedHashMap.putAll(closeParams);
                    break;
                }
                break;
            case 264013544:
                if (actionType.equals("click_detail")) {
                    Map<String, String> clickParams = normativeBannerMobParams.getClickParams();
                    if (clickParams != null) {
                        linkedHashMap.putAll(clickParams);
                    }
                    Map<String, String> clickDetailParams = normativeBannerMobParams.getClickDetailParams();
                    if (clickDetailParams != null) {
                        linkedHashMap.putAll(clickDetailParams);
                        break;
                    }
                }
                break;
            case 592433658:
                if (actionType.equals("click_others")) {
                    Map<String, String> clickParams2 = normativeBannerMobParams.getClickParams();
                    if (clickParams2 != null) {
                        linkedHashMap.putAll(clickParams2);
                    }
                    Map<String, String> clickOthersParams = normativeBannerMobParams.getClickOthersParams();
                    if (clickOthersParams != null) {
                        linkedHashMap.putAll(clickOthersParams);
                        break;
                    }
                }
                break;
        }
        InnerPushMessage innerPushMessage = normativeBannerMobParams.getInnerPushMessage();
        if (innerPushMessage != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null) {
            if (!normativeBannerMobParams.getUseNewMobRule()) {
                return;
            }
            String str = "";
            if (!TextUtils.isEmpty(templateInfo.getGroupTag())) {
                String groupTag = templateInfo.getGroupTag();
                if (groupTag == null) {
                    groupTag = "";
                }
                linkedHashMap.put("group_tag", groupTag);
            }
            if (!TextUtils.isEmpty(templateInfo.getTypeTag())) {
                String typeTag = templateInfo.getTypeTag();
                if (typeTag != null) {
                    str = typeTag;
                }
                linkedHashMap.put("type_tag", str);
            }
            InnerPushMessage innerPushMessage2 = normativeBannerMobParams.getInnerPushMessage();
            Long templateId2 = null;
            if (innerPushMessage2 != null && innerPushMessage2.getTemplateId() != null) {
                InnerPushMessage innerPushMessage3 = normativeBannerMobParams.getInnerPushMessage();
                if (innerPushMessage3 != null) {
                    templateId = innerPushMessage3.getTemplateId();
                } else {
                    templateId = null;
                }
                Intrinsics.checkNotNull(templateId);
                if (templateId.longValue() > 0) {
                    InnerPushMessage innerPushMessage4 = normativeBannerMobParams.getInnerPushMessage();
                    if (innerPushMessage4 != null) {
                        templateId2 = innerPushMessage4.getTemplateId();
                    }
                    linkedHashMap.put("template_id", String.valueOf(templateId2));
                }
            }
        }
        if ((Intrinsics.areEqual(actionType, "click_others") || Intrinsics.areEqual(actionType, "click_detail")) && (!normativeBannerMobParams.getUseNewMobRule())) {
            actionType = "click";
        }
        innerPushMobParams.setActionType(actionType);
        innerPushMobParams.setBannerRequestId(normativeBannerMobParams.getBannerCenterRequestId());
        linkedHashMap.remove("action_type");
        innerPushMobParams.setExtra(linkedHashMap);
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(innerPushMobParams, normativeBannerMobParams.getInnerPushMessage());
    }

    private final int getColorIntFromBannerColorRes(BannerColorRes bannerColorRes, BannerColorRes bannerColorRes2, String str) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.t.NormativeBannerHelper", "getColorIntFromBannerColorRes", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.INNER_PUSH, O.C("getColorIntFromBannerColorRes error ", str), th);
        }
        if (bannerColorRes.getColorResId() > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), bannerColorRes.getColorResId());
        }
        if (bannerColorRes.getColorString().length() > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bannerColorRes.getColorString());
        }
        if (bannerColorRes2 != null) {
            if (bannerColorRes2.getColorResId() > 0) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), bannerColorRes2.getColorResId());
            }
            if (bannerColorRes2.getColorString().length() > 0) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bannerColorRes2.getColorString());
            }
        }
        return 0;
    }

    public final void setTextColor(DuxTextView textView, BannerColorRes colorRes, String from, BannerColorRes bannerColorRes) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(colorRes, "colorRes");
        Intrinsics.checkNotNullParameter(from, "from");
        textView.setTextColor(getColorIntFromBannerColorRes(colorRes, bannerColorRes, from));
    }

    public final void setViewBgColor(View view, BannerColorRes colorRes, String from, BannerColorRes bannerColorRes, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(colorRes, "colorRes");
        Intrinsics.checkNotNullParameter(from, "from");
        int colorIntFromBannerColorRes = getColorIntFromBannerColorRes(colorRes, bannerColorRes, from);
        try {
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(colorIntFromBannerColorRes);
                if (f > 0.0f) {
                    ((GradientDrawable) background).setCornerRadius(f);
                    return;
                }
                return;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(colorIntFromBannerColorRes);
            if (f > 0.0f) {
                gradientDrawable.setCornerRadius(f);
            }
            view.setBackground(gradientDrawable);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.t.NormativeBannerHelper", "setViewBgColor", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.INNER_PUSH, O.C("setViewBgColor error ", from), th);
        }
    }

    public final void setViewBgColor(View view, BannerColorRes colorRes, String from, int i, float f, int i2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(colorRes, "colorRes");
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            if (!colorRes.isAvailable()) {
                view.setBackground(null);
                return;
            }
            int colorIntFromBannerColorRes = getColorIntFromBannerColorRes(colorRes, null, from);
            PaddingGradientDrawable paddingGradientDrawable = new PaddingGradientDrawable();
            paddingGradientDrawable.setShape(i);
            paddingGradientDrawable.setColor(colorIntFromBannerColorRes);
            if (f > 0.0f) {
                paddingGradientDrawable.setCornerRadius(f);
            }
            if (i2 > 0) {
                paddingGradientDrawable.setPaddingCompat(i2, i2, i2, i2);
            }
            view.setBackground(paddingGradientDrawable);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.t.NormativeBannerHelper", "setViewBgColor", "java/lang/Throwable", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addViewBgColor error ");
            sb.append(from);
            IMLog2.LIZLLL(iMModuleTag, StringBuilderCache.release(sb), th);
        }
    }
}
