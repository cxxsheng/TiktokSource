package com.ss.android.ugc.aweme.innerpush.banner.widget;

import X.C0XNL;
import X.C2249061Cth;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.innerpush.banner.widget.model.GeneralPushExtraContent;
import com.ss.android.ugc.aweme.innerpush.banner.widget.model.GeneralPushTailType;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils;
import com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class GeneralInnerPushWidgetNB extends BaseBannerViewNormative {
    public static final Companion Companion = new Companion();
    public InnerPushContent curInAppPushMessage;
    public GeneralPushExtraContent extraContent;
    public final Function0<Unit> mRootViewClickListener;
    public final Lazy openForcedByDeepLinkList$delegate;

    public static final class Companion {
    }

    public boolean com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidgetNB__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.mRootViewClickListener;
    }

    public final List<String> getOpenForcedByDeepLinkList() {
        return (List) this.openForcedByDeepLinkList$delegate.getValue();
    }

    private final void bindAvatarIcon() {
        Integer avatarIconType;
        String extImageUrl;
        String extImageUrl2;
        GeneralPushExtraContent generalPushExtraContent = this.extraContent;
        if (generalPushExtraContent != null && (avatarIconType = generalPushExtraContent.getAvatarIconType()) != null) {
            if (avatarIconType.intValue() == 0) {
                GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
                if (generalPushExtraContent2 != null) {
                    extImageUrl = generalPushExtraContent2.getExtImageUrl();
                } else {
                    extImageUrl = null;
                }
                if (!TextUtils.isEmpty(extImageUrl)) {
                    GeneralPushExtraContent generalPushExtraContent3 = this.extraContent;
                    if (generalPushExtraContent3 == null || (extImageUrl2 = generalPushExtraContent3.getExtImageUrl()) == null) {
                        extImageUrl2 = "";
                    }
                    BaseBannerViewNormative.setAvatarIconImgRes$default(this, extImageUrl2, 0, 2, (Object) null);
                    return;
                }
                return;
            }
            if (avatarIconType.intValue() != 1) {
                return;
            }
            setAvatarSmallIconPaintGreen(true);
        }
    }

    private final void bindAvatar() {
        String avatarUrl;
        String strM926getAvatarStyle;
        String avatarUrl2;
        AvatarResType avatarResType;
        String avatarRightUrl;
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        String avatarRightUrl2 = null;
        if (innerPushContent != null) {
            avatarUrl = innerPushContent.getAvatarUrl();
        } else {
            avatarUrl = null;
        }
        if (!TextUtils.isEmpty(avatarUrl)) {
            GeneralPushExtraContent generalPushExtraContent = this.extraContent;
            if (generalPushExtraContent == null || (strM926getAvatarStyle = generalPushExtraContent.m926getAvatarStyle()) == null) {
                strM926getAvatarStyle = "circle";
            }
            setAvatarStyle(strM926getAvatarStyle);
            InnerPushContent innerPushContent2 = this.curInAppPushMessage;
            if (innerPushContent2 != null) {
                avatarUrl2 = innerPushContent2.getAvatarUrl();
            } else {
                avatarUrl2 = null;
            }
            GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
            if (generalPushExtraContent2 == null || (avatarResType = generalPushExtraContent2.getAvatarResType()) == null) {
                avatarResType = AvatarResType.STATIC;
            }
            BaseBannerViewNormative.setAvatarLeftImgRes$default(this, avatarUrl2, avatarResType, (String) null, 4, (Object) null);
            GeneralPushExtraContent generalPushExtraContent3 = this.extraContent;
            if (generalPushExtraContent3 != null) {
                avatarRightUrl = generalPushExtraContent3.getAvatarRightUrl();
            } else {
                avatarRightUrl = null;
            }
            if (!TextUtils.isEmpty(avatarRightUrl)) {
                setAvatarStyle("double");
                GeneralPushExtraContent generalPushExtraContent4 = this.extraContent;
                if (generalPushExtraContent4 != null) {
                    avatarRightUrl2 = generalPushExtraContent4.getAvatarRightUrl();
                }
                setAvatarRightImgRes(avatarRightUrl2);
            }
        }
    }

    private final void bindSecondLine() {
        String secondIconNum;
        String secondIconUrl;
        int iIndexOf;
        String extContent;
        Integer[] extLine2Order;
        CharSequence description;
        Integer[] extLine2Order2;
        Integer[] extLine2Order3;
        GeneralPushExtraContent generalPushExtraContent = this.extraContent;
        CharSequence charSequence = "";
        if (generalPushExtraContent == null || (secondIconNum = generalPushExtraContent.getSecondIconNum()) == null) {
            secondIconNum = "";
        }
        GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
        if (generalPushExtraContent2 != null) {
            secondIconUrl = generalPushExtraContent2.getSecondIconUrl();
        } else {
            secondIconUrl = null;
        }
        GeneralPushExtraContent generalPushExtraContent3 = this.extraContent;
        if (generalPushExtraContent3 != null && (extLine2Order3 = generalPushExtraContent3.getExtLine2Order()) != null) {
            iIndexOf = ArraysKt___ArraysKt.indexOf((int[]) extLine2Order3, 0);
        } else {
            iIndexOf = 0;
        }
        setDescriptionChatIcon(secondIconNum, secondIconUrl, iIndexOf);
        GeneralPushExtraContent generalPushExtraContent4 = this.extraContent;
        if (generalPushExtraContent4 == null || (extContent = generalPushExtraContent4.getExtContent()) == null) {
            extContent = "";
        }
        GeneralPushExtraContent generalPushExtraContent5 = this.extraContent;
        int iIndexOf2 = 1;
        if (generalPushExtraContent5 != null && (extLine2Order2 = generalPushExtraContent5.getExtLine2Order()) != null) {
            iIndexOf2 = ArraysKt___ArraysKt.indexOf((int[]) extLine2Order2, 1);
        }
        setDescriptionFirst(extContent, iIndexOf2);
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        if (innerPushContent != null && (description = innerPushContent.getDescription()) != null) {
            charSequence = description;
        }
        GeneralPushExtraContent generalPushExtraContent6 = this.extraContent;
        int iIndexOf3 = 2;
        if (generalPushExtraContent6 != null && (extLine2Order = generalPushExtraContent6.getExtLine2Order()) != null) {
            iIndexOf3 = ArraysKt___ArraysKt.indexOf((int[]) extLine2Order, 2);
        }
        setDescriptionMain(charSequence, false, iIndexOf3);
    }

    public final void openAction1Schema() {
        String tailAction1Schema;
        Integer tailAction1ForceDeepLink;
        boolean z = false;
        BaseBannerView.dismiss$default(this, false, false, null, 7, null);
        GeneralPushExtraContent generalPushExtraContent = this.extraContent;
        if (generalPushExtraContent != null && (tailAction1ForceDeepLink = generalPushExtraContent.getTailAction1ForceDeepLink()) != null && tailAction1ForceDeepLink.intValue() == 1) {
            z = true;
        }
        String tailAction1Schema2 = null;
        if (z) {
            GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
            if (generalPushExtraContent2 != null) {
                tailAction1Schema2 = generalPushExtraContent2.getTailAction1Schema();
            }
            openByDeepLink(tailAction1Schema2);
            return;
        }
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        GeneralPushExtraContent generalPushExtraContent3 = this.extraContent;
        if (generalPushExtraContent3 != null) {
            tailAction1Schema = generalPushExtraContent3.getTailAction1Schema();
        } else {
            tailAction1Schema = null;
        }
        if (c2249061Cth.LJIIJJI(null, tailAction1Schema)) {
            return;
        }
        GeneralPushExtraContent generalPushExtraContent4 = this.extraContent;
        if (generalPushExtraContent4 != null) {
            tailAction1Schema2 = generalPushExtraContent4.getTailAction1Schema();
        }
        openByDeepLink(tailAction1Schema2);
    }

    public final void openAction2Schema() {
        String tailAction2Schema;
        Integer tailAction2ForceDeepLink;
        boolean z = false;
        BaseBannerView.dismiss$default(this, false, false, null, 7, null);
        GeneralPushExtraContent generalPushExtraContent = this.extraContent;
        if (generalPushExtraContent != null && (tailAction2ForceDeepLink = generalPushExtraContent.getTailAction2ForceDeepLink()) != null && tailAction2ForceDeepLink.intValue() == 1) {
            z = true;
        }
        String tailAction2Schema2 = null;
        if (z) {
            GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
            if (generalPushExtraContent2 != null) {
                tailAction2Schema2 = generalPushExtraContent2.getTailAction2Schema();
            }
            openByDeepLink(tailAction2Schema2);
            return;
        }
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        GeneralPushExtraContent generalPushExtraContent3 = this.extraContent;
        if (generalPushExtraContent3 != null) {
            tailAction2Schema = generalPushExtraContent3.getTailAction2Schema();
        } else {
            tailAction2Schema = null;
        }
        if (c2249061Cth.LJIIJJI(null, tailAction2Schema)) {
            return;
        }
        GeneralPushExtraContent generalPushExtraContent4 = this.extraContent;
        if (generalPushExtraContent4 != null) {
            tailAction2Schema2 = generalPushExtraContent4.getTailAction2Schema();
        }
        openByDeepLink(tailAction2Schema2);
    }

    private final void bindFirstLine() {
        GeneralPushExtraContent generalPushExtraContent;
        String extTitle;
        String firstIconNum;
        String firstIconUrl;
        int iIndexOf;
        String extTag;
        String strBuildExtTagTextColor;
        String strBuildExtTagBgColor;
        Integer[] extLine1Order;
        String extTitle2;
        Integer[] extLine1Order2;
        Integer[] extLine1Order3;
        Integer[] extLine1Order4;
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        String title = null;
        String str = "";
        if ((innerPushContent == null || (extTitle = innerPushContent.getTitle()) == null) && ((generalPushExtraContent = this.extraContent) == null || (extTitle = generalPushExtraContent.getExtTitle()) == null)) {
            extTitle = "";
        }
        GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
        int iIndexOf2 = 0;
        if (generalPushExtraContent2 != null && (extLine1Order4 = generalPushExtraContent2.getExtLine1Order()) != null) {
            iIndexOf2 = ArraysKt___ArraysKt.indexOf((int[]) extLine1Order4, 0);
        }
        setTitleMain(extTitle, iIndexOf2);
        GeneralPushExtraContent generalPushExtraContent3 = this.extraContent;
        if (generalPushExtraContent3 == null || (firstIconNum = generalPushExtraContent3.getFirstIconNum()) == null) {
            firstIconNum = "";
        }
        GeneralPushExtraContent generalPushExtraContent4 = this.extraContent;
        if (generalPushExtraContent4 != null) {
            firstIconUrl = generalPushExtraContent4.getFirstIconUrl();
        } else {
            firstIconUrl = null;
        }
        GeneralPushExtraContent generalPushExtraContent5 = this.extraContent;
        if (generalPushExtraContent5 != null && (extLine1Order3 = generalPushExtraContent5.getExtLine1Order()) != null) {
            iIndexOf = ArraysKt___ArraysKt.indexOf((int[]) extLine1Order3, 1);
        } else {
            iIndexOf = 1;
        }
        BaseBannerViewNormative.setTitleChatIcon$default(this, firstIconNum, firstIconUrl, iIndexOf, null, null, 24, null);
        GeneralPushExtraContent generalPushExtraContent6 = this.extraContent;
        if (generalPushExtraContent6 == null || (extTag = generalPushExtraContent6.getExtTag()) == null) {
            extTag = "";
        }
        GeneralPushExtraContent generalPushExtraContent7 = this.extraContent;
        int iIndexOf3 = 2;
        if (generalPushExtraContent7 != null && (extLine1Order2 = generalPushExtraContent7.getExtLine1Order()) != null) {
            iIndexOf3 = ArraysKt___ArraysKt.indexOf((int[]) extLine1Order2, 2);
        }
        GeneralPushExtraContent generalPushExtraContent8 = this.extraContent;
        if (generalPushExtraContent8 == null || (strBuildExtTagTextColor = generalPushExtraContent8.buildExtTagTextColor()) == null) {
            strBuildExtTagTextColor = "";
        }
        GeneralPushExtraContent generalPushExtraContent9 = this.extraContent;
        if (generalPushExtraContent9 == null || (strBuildExtTagBgColor = generalPushExtraContent9.buildExtTagBgColor()) == null) {
            strBuildExtTagBgColor = "";
        }
        setTitleNameTagWithColor(extTag, iIndexOf3, strBuildExtTagTextColor, strBuildExtTagBgColor);
        InnerPushContent innerPushContent2 = this.curInAppPushMessage;
        if (innerPushContent2 != null) {
            title = innerPushContent2.getTitle();
        }
        if (!TextUtils.isEmpty(title)) {
            GeneralPushExtraContent generalPushExtraContent10 = this.extraContent;
            if (generalPushExtraContent10 != null && (extTitle2 = generalPushExtraContent10.getExtTitle()) != null) {
                str = extTitle2;
            }
            GeneralPushExtraContent generalPushExtraContent11 = this.extraContent;
            int iIndexOf4 = 3;
            if (generalPushExtraContent11 != null && (extLine1Order = generalPushExtraContent11.getExtLine1Order()) != null) {
                iIndexOf4 = ArraysKt___ArraysKt.indexOf((int[]) extLine1Order, 3);
            }
            setTitleSecond(str, iIndexOf4);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public NormativeBannerMobParams providerMobParams() {
        InnerPushMessage message;
        String mobMapStr;
        if (this.curInAppPushMessage == null) {
            NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
            normativeBannerMobParams.setUseNewMobRule(false);
            return normativeBannerMobParams;
        }
        InnerPushMessage message2 = null;
        NormativeBannerMobParams normativeBannerMobParams2 = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        BannerPlatformExp bannerPlatformExp = BannerPlatformExp.INSTANCE;
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        String mobMapStr2 = null;
        if (innerPushContent != null) {
            message = innerPushContent.getMessage();
        } else {
            message = null;
        }
        normativeBannerMobParams2.setUseNewMobRule(bannerPlatformExp.accessedPlatform(message));
        InnerPushContent innerPushContent2 = this.curInAppPushMessage;
        if (innerPushContent2 != null) {
            message2 = innerPushContent2.getMessage();
        }
        normativeBannerMobParams2.setInnerPushMessage(message2);
        normativeBannerMobParams2.getGeneralParams().putAll(InnerPushBizMobUtils.INSTANCE.getGeneralPushExtraParams(this.curInAppPushMessage));
        GeneralPushExtraContent generalPushExtraContent = this.extraContent;
        if (generalPushExtraContent == null || (mobMapStr = generalPushExtraContent.getMobMapStr()) == null || mobMapStr.length() <= 0) {
            return normativeBannerMobParams2;
        }
        try {
            GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
            if (generalPushExtraContent2 != null) {
                mobMapStr2 = generalPushExtraContent2.getMobMapStr();
            }
            Intrinsics.checkNotNull(mobMapStr2);
            HashMap map = (HashMap) GsonUtil.fromJson(mobMapStr2, (Class) new HashMap().getClass());
            Map<String, String> generalParams = normativeBannerMobParams2.getGeneralParams();
            Intrinsics.checkNotNull(map);
            generalParams.putAll(map);
            return normativeBannerMobParams2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.w.gen14", "pro8mp", "java/lang/Throwable", ProfileManager.VERSION);
            return normativeBannerMobParams2;
        }
    }

    private final void bindTail() {
        Integer tailType;
        GeneralPushExtraContent generalPushExtraContent;
        String strBuildTailCircleBgColor;
        boolean z;
        Integer extButtonEmphasize;
        String extButtonText;
        String tailTextImg;
        int tailTextImgPosi;
        Integer extButtonEmphasize2;
        String extButtonText2;
        GeneralPushExtraContent generalPushExtraContent2 = this.extraContent;
        String tailRightImgUrl = null;
        if (generalPushExtraContent2 != null) {
            tailType = generalPushExtraContent2.getTailType();
        } else {
            tailType = null;
        }
        int value = GeneralPushTailType.NONE.getValue();
        if (tailType == null || tailType.intValue() != value) {
            int value2 = GeneralPushTailType.ARROW.getValue();
            boolean z2 = true;
            if (tailType != null && tailType.intValue() == value2) {
                setTailArrow(true);
                GeneralPushExtraContent generalPushExtraContent3 = this.extraContent;
                if (generalPushExtraContent3 != null && generalPushExtraContent3.getTailAction1Schema() != null) {
                    setTailArrowClickListener(new ALambdaS1030S0100000_48(this, 20));
                    return;
                }
                return;
            }
            int value3 = GeneralPushTailType.TEXT.getValue();
            String str = "";
            if (tailType != null && tailType.intValue() == value3) {
                GeneralPushExtraContent generalPushExtraContent4 = this.extraContent;
                if (generalPushExtraContent4 != null && (tailTextImg = generalPushExtraContent4.getTailTextImg()) != null && StringExtKt.isNotNullOrEmpty(tailTextImg)) {
                    GeneralPushExtraContent generalPushExtraContent5 = this.extraContent;
                    if (generalPushExtraContent5 != null && (extButtonText2 = generalPushExtraContent5.getExtButtonText()) != null) {
                        str = extButtonText2;
                    }
                    GeneralPushExtraContent generalPushExtraContent6 = this.extraContent;
                    if (generalPushExtraContent6 != null) {
                        tailRightImgUrl = generalPushExtraContent6.getTailTextImg();
                    }
                    GeneralPushExtraContent generalPushExtraContent7 = this.extraContent;
                    if (generalPushExtraContent7 != null) {
                        tailTextImgPosi = generalPushExtraContent7.getTailTextImgPosi();
                    } else {
                        tailTextImgPosi = 0;
                    }
                    GeneralPushExtraContent generalPushExtraContent8 = this.extraContent;
                    if (generalPushExtraContent8 == null || (extButtonEmphasize2 = generalPushExtraContent8.getExtButtonEmphasize()) == null || extButtonEmphasize2.intValue() != 1) {
                        z2 = false;
                    }
                    setTailText(str, tailRightImgUrl, tailTextImgPosi, z2);
                } else {
                    GeneralPushExtraContent generalPushExtraContent9 = this.extraContent;
                    if (generalPushExtraContent9 != null && (extButtonText = generalPushExtraContent9.getExtButtonText()) != null) {
                        str = extButtonText;
                    }
                    GeneralPushExtraContent generalPushExtraContent10 = this.extraContent;
                    if (generalPushExtraContent10 != null && (extButtonEmphasize = generalPushExtraContent10.getExtButtonEmphasize()) != null && extButtonEmphasize.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    BaseBannerViewNormative.setTailText$default(this, str, false, z, 2, null);
                }
                GeneralPushExtraContent generalPushExtraContent11 = this.extraContent;
                if (generalPushExtraContent11 == null || generalPushExtraContent11.getTailAction1Schema() == null) {
                    return;
                }
                setTailTextClickListener(new ALambdaS1030S0100000_48(this, 21));
                return;
            }
            int value4 = GeneralPushTailType.ICON.getValue();
            if (tailType != null && tailType.intValue() == value4) {
                GeneralPushExtraContent generalPushExtraContent12 = this.extraContent;
                if (generalPushExtraContent12 == null) {
                    return;
                }
                setTailLeftImgRes(generalPushExtraContent12.getTailLeftImgUrl());
                GeneralPushExtraContent generalPushExtraContent13 = this.extraContent;
                if (generalPushExtraContent13 != null && generalPushExtraContent13.getTailAction1Schema() != null) {
                    setTailLeftImgClickListener(new ALambdaS1030S0100000_48(this, 22));
                }
                GeneralPushExtraContent generalPushExtraContent14 = this.extraContent;
                if (generalPushExtraContent14 == null || generalPushExtraContent14.getTailRightImgUrl() == null) {
                    return;
                }
                GeneralPushExtraContent generalPushExtraContent15 = this.extraContent;
                if (generalPushExtraContent15 != null) {
                    tailRightImgUrl = generalPushExtraContent15.getTailRightImgUrl();
                }
                setTailRightImgRes(tailRightImgUrl);
                GeneralPushExtraContent generalPushExtraContent16 = this.extraContent;
                if (generalPushExtraContent16 == null || generalPushExtraContent16.getTailAction2Schema() == null) {
                    return;
                }
                setTailRightImgClickListener(new ALambdaS879S0100000_48(this, 327));
                return;
            }
            int value5 = GeneralPushTailType.COVER.getValue();
            if (tailType != null && tailType.intValue() == value5) {
                GeneralPushExtraContent generalPushExtraContent17 = this.extraContent;
                if (generalPushExtraContent17 == null) {
                    return;
                }
                setTailCoverImgRes(generalPushExtraContent17.getExtCoverImg());
                GeneralPushExtraContent generalPushExtraContent18 = this.extraContent;
                if (generalPushExtraContent18 == null || generalPushExtraContent18.getTailAction1Schema() == null) {
                    return;
                }
                setTailCoverImgClickListener(new ALambdaS1030S0100000_48(this, 23));
                return;
            }
            int value6 = GeneralPushTailType.CIRCLE.getValue();
            if (tailType == null || tailType.intValue() != value6 || (generalPushExtraContent = this.extraContent) == null) {
                return;
            }
            String tailCircleImg = generalPushExtraContent.getTailCircleImg();
            GeneralPushExtraContent generalPushExtraContent19 = this.extraContent;
            if (generalPushExtraContent19 != null && (strBuildTailCircleBgColor = generalPushExtraContent19.buildTailCircleBgColor()) != null) {
                str = strBuildTailCircleBgColor;
            }
            BaseBannerViewNormative.setTailCircleLayerImgRes$default(this, tailCircleImg, 0, str, 2, null);
            GeneralPushExtraContent generalPushExtraContent20 = this.extraContent;
            if (generalPushExtraContent20 == null || generalPushExtraContent20.getTailAction1Schema() == null) {
                return;
            }
            setTailCircleLayerImgClickListener(new ALambdaS1030S0100000_48(this, 24));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralInnerPushWidgetNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.openForcedByDeepLinkList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(733));
        this.mRootViewClickListener = new ALambdaS879S0100000_48(this, 326);
    }

    private final GeneralPushExtraContent getExtContentFromExtStr(String str) {
        try {
            return (GeneralPushExtraContent) GsonUtil.fromJson(str, GeneralPushExtraContent.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.w.gen14", "gext1con2fext1str2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public void bindBannerContent(BannerInfo content) {
        GeneralPushExtraContent extContentFromExtStr;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof InnerPushContent)) {
            return;
        }
        InnerPushContent innerPushContent = (InnerPushContent) content;
        this.curInAppPushMessage = innerPushContent;
        if (TextUtils.isEmpty(innerPushContent.getExtraStr())) {
            extContentFromExtStr = null;
        } else {
            extContentFromExtStr = getExtContentFromExtStr(innerPushContent.getExtraStr());
        }
        this.extraContent = extContentFromExtStr;
        bindAvatar();
        bindAvatarIcon();
        bindFirstLine();
        bindSecondLine();
        bindTail();
    }

    public final void openByDeepLink(String str) {
        if (str != null) {
            try {
                Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.setData(Uri.parse(str));
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DeepLinkServiceImpl.LIZ().deeplink(currentActivity, intent, DeepLinkEnv$FromScene.INNER_PUSH);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.w.gen14", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
                InnerPushContent innerPushContent = this.curInAppPushMessage;
                if (innerPushContent != null) {
                    ExceptionMonitor.INSTANCE.report("openByDeepLink", innerPushContent.getBusinessType(), th, innerPushContent.toString());
                } else {
                    InnerPushLog2.e(InnerPushModuleTag.ERROR, "openByDeepLink error", null, th);
                }
            }
        }
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GeneralInnerPushWidgetNB generalInnerPushWidgetNB, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(generalInnerPushWidgetNB.com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidgetNB__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, generalInnerPushWidgetNB);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.w.gen14", "com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
