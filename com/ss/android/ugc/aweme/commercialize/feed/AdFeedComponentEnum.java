package com.ss.android.ugc.aweme.commercialize.feed;

import X.C146D;
import X.C780130UcC;
import X.C929330aBM;
import X.C962660b37;
import X.InterfaceC891803Tt;
import X.InterfaceC929340aBN;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.ad.feed.exp.OrderCenterEntranceExp;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.ab.AdVideoSpeedOpt;
import com.ss.android.ugc.aweme.commercialize.ab.NativeButtonMigrationSettings;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentShouldLoadService;
import com.ss.android.ugc.aweme.feed.model.AlphaVideoPlayable;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.feed.model.NativeButtonTags;
import com.ss.android.ugc.aweme.feed.model.TransitionEggInfo;
import com.ss.android.ugc.aweme.feed.model.TransitionEggMore;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public abstract class AdFeedComponentEnum implements InterfaceC929340aBN {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdFeedComponentEnum[] $VALUES;
    public final Lazy cache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(164));
    public static final AdFeedComponentEnum FeedAdAppCompliance = new AdFeedComponentEnum("FeedAdAppCompliance", 0) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FeedAdAppCompliance
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJ(provider);
        }
    };
    public static final AdFeedComponentEnum MultiMaterial = new AdFeedComponentEnum("MultiMaterial", 1) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.MultiMaterial
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJFF(provider);
        }
    };
    public static final AdFeedComponentEnum MiniAppCard = new AdFeedComponentEnum("MiniAppCard", 2) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.MiniAppCard
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIZ(provider);
        }
    };
    public static final AdFeedComponentEnum FeedBottomLightFeedBackBarNative = new AdFeedComponentEnum("FeedBottomLightFeedBackBarNative", 3) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FeedBottomLightFeedBackBarNative
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJ(provider);
        }
    };
    public static final AdFeedComponentEnum FeedBottomLightFeedBackBarSheo = new AdFeedComponentEnum("FeedBottomLightFeedBackBarSheo", 4) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FeedBottomLightFeedBackBarSheo
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIJ(provider);
        }
    };
    public static final AdFeedComponentEnum FeedBottomLightFeedBackBar = new AdFeedComponentEnum("FeedBottomLightFeedBackBar", 5) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FeedBottomLightFeedBackBar
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIIL(provider);
        }
    };
    public static final AdFeedComponentEnum CLOUD_GAME = new AdFeedComponentEnum("CLOUD_GAME", 6) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.CLOUD_GAME
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIILLIIL(provider);
        }
    };
    public static final AdFeedComponentEnum MixCard = new AdFeedComponentEnum("MixCard", 7) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.MixCard
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIIIIZZ(provider);
        }
    };
    public static final AdFeedComponentEnum RewardControlComponent = new AdFeedComponentEnum("RewardControlComponent", 8) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.RewardControlComponent
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJJIZL(provider);
        }
    };
    public static final AdFeedComponentEnum ATM_SDK_COMPONENT = new AdFeedComponentEnum("ATM_SDK_COMPONENT", 9) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.ATM_SDK_COMPONENT
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum MannorVideoComponent = new AdFeedComponentEnum("MannorVideoComponent", 10) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.MannorVideoComponent
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJI(provider);
        }
    };
    public static final AdFeedComponentEnum FeedTopAdAppComplianceV1 = new AdFeedComponentEnum("FeedTopAdAppComplianceV1", 11) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FeedTopAdAppComplianceV1
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIJJLI(provider);
        }
    };
    public static final AdFeedComponentEnum FeedTopAdAppComplianceV2 = new AdFeedComponentEnum("FeedTopAdAppComplianceV2", 12) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FeedTopAdAppComplianceV2
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJII(provider);
        }
    };
    public static final AdFeedComponentEnum HYBRID_INTERACTION = new AdFeedComponentEnum("HYBRID_INTERACTION", 13) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.HYBRID_INTERACTION
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIFFI(provider);
        }
    };
    public static final AdFeedComponentEnum BONUS_TAG = new AdFeedComponentEnum("BONUS_TAG", 14) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.BONUS_TAG
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LIZ(provider);
        }
    };
    public static final AdFeedComponentEnum AdPhotoCommonControlCenter = new AdFeedComponentEnum("AdPhotoCommonControlCenter", 15) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AdPhotoCommonControlCenter
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            List<ImageUrlStruct> list;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            if (aweme == null || !aweme.isAd() || !aweme.isMultiImage() || (list = aweme.images) == null || list.size() <= 0) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum AdPhotoHardAdControlCenter = new AdFeedComponentEnum("AdPhotoHardAdControlCenter", 16) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AdPhotoHardAdControlCenter
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIJ(provider);
        }
    };
    public static final AdFeedComponentEnum CNYPendant = new AdFeedComponentEnum("CNYPendant", 17) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.CNYPendant
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIJI(provider);
        }
    };
    public static final AdFeedComponentEnum EffectTurnaroundV2 = new AdFeedComponentEnum("EffectTurnaroundV2", 18) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.EffectTurnaroundV2
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum FullScreenCard = new AdFeedComponentEnum("FullScreenCard", 19) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FullScreenCard
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIJIIJIL(provider);
        }
    };
    public static final AdFeedComponentEnum CNYTurnaround = new AdFeedComponentEnum("CNYTurnaround", 20) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.CNYTurnaround
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJI(provider);
        }
    };
    public static final AdFeedComponentEnum SummerCharge = new AdFeedComponentEnum("SummerCharge", 21) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.SummerCharge
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIIZ(provider);
        }
    };
    public static final AdFeedComponentEnum SummerChargeTurnaround = new AdFeedComponentEnum("SummerChargeTurnaround", 22) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.SummerChargeTurnaround
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum ANCHOR_LIGHT_WEB_PAGE = new AdFeedComponentEnum("ANCHOR_LIGHT_WEB_PAGE", 23) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.ANCHOR_LIGHT_WEB_PAGE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().shouldLoadAnchorLightWebPageComponent(provider);
        }
    };
    public static final AdFeedComponentEnum FeedTwistComponent = new AdFeedComponentEnum("FeedTwistComponent", 24) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FeedTwistComponent
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJJ(provider);
        }
    };
    public static final AdFeedComponentEnum FEED_MASK = new AdFeedComponentEnum("FEED_MASK", 25) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FEED_MASK
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJII(provider);
        }
    };
    public static final AdFeedComponentEnum NATIVE_BUTTON = new AdFeedComponentEnum("NATIVE_BUTTON", 26) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.NATIVE_BUTTON
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            if (AdFeedComponentEnum.NATIVE_NEW_BUTTON.shouldLoadFromDataProvider(provider) || !AdComponentShouldLoadService.LJJJJZI().LJJJJLL(provider) || NativeButtonMigrationSettings.LIZ(provider.getAweme())) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum NATIVE_BUTTON_V2 = new AdFeedComponentEnum("NATIVE_BUTTON_V2", 27) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.NATIVE_BUTTON_V2
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            if (AdFeedComponentEnum.NATIVE_NEW_BUTTON.shouldLoadFromDataProvider(provider) || !AdComponentShouldLoadService.LJJJJZI().LJJJJZ(provider) || !NativeButtonMigrationSettings.LIZ(provider.getAweme())) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum MANNOR_NATIVE_BUTTON = new AdFeedComponentEnum("MANNOR_NATIVE_BUTTON", 28) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.MANNOR_NATIVE_BUTTON
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIJIL(provider);
        }
    };
    public static final AdFeedComponentEnum LIGHT_WEB_PAGE = new AdFeedComponentEnum("LIGHT_WEB_PAGE", 29) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.LIGHT_WEB_PAGE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJJLI(provider);
        }
    };
    public static final AdFeedComponentEnum ADS4ADSBUTTON = new AdFeedComponentEnum("ADS4ADSBUTTON", 30) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.ADS4ADSBUTTON
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIILL(provider);
        }
    };
    public static final AdFeedComponentEnum DUAL_BUTTON = new AdFeedComponentEnum("DUAL_BUTTON", 31) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.DUAL_BUTTON
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIIZILJ(provider);
        }
    };
    public static final AdFeedComponentEnum NATIVE_NEW_BUTTON = new AdFeedComponentEnum("NATIVE_NEW_BUTTON", 32) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.NATIVE_NEW_BUTTON
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7, types: [X.03Tt, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            AwemeRawAd awemeRawAdLIZIZ;
            StyleTemplate styleTemplate;
            Map<String, ComponentData> componentDataMap;
            ComponentData componentData;
            TemplateData templateData;
            TemplateData templateData2;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            TemplateData templateData3 = null;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (componentData = componentDataMap.get("1282")) != null) {
                if (componentData.getDataModel() != null) {
                    ?? dataModel = componentData.getDataModel();
                    if (dataModel instanceof TemplateData) {
                        templateData3 = dataModel;
                    }
                    templateData2 = templateData3;
                } else {
                    try {
                        ?? r1 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.191z
                        }.getType());
                        Result.m1866constructorimpl(r1);
                        templateData = r1;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.adf11", "sholofdpro8", "java/lang/Throwable", ProfileManager.VERSION);
                        ?? CreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(CreateFailure);
                        templateData = CreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(templateData)) {
                        templateData3 = templateData;
                    }
                    templateData2 = templateData3;
                    componentData.setDataModel(templateData2);
                }
                templateData3 = templateData2;
            }
            if (templateData3 == null || !templateData3.getMigrateNative()) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum LYNX_BUTTON = new AdFeedComponentEnum("LYNX_BUTTON", 33) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.LYNX_BUTTON
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            AwemeRawAd awemeRawAdLIZIZ;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            if ((aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getShouldMigrateNative(), Boolean.TRUE)) || !AdComponentShouldLoadService.LJJJJZI().LJIIJJI(provider) || AdFeedComponentEnum.NATIVE_NEW_BUTTON.shouldLoadFromDataProvider(provider)) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum SEARCH_LYNX_BUTTON = new AdFeedComponentEnum("SEARCH_LYNX_BUTTON", 34) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.SEARCH_LYNX_BUTTON
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIJJ(provider);
        }
    };
    public static final AdFeedComponentEnum SEARCH_COMMON_LOGIC = new AdFeedComponentEnum("SEARCH_COMMON_LOGIC", 35) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.SEARCH_COMMON_LOGIC
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJ(provider);
        }
    };
    public static final AdFeedComponentEnum INDICATION_LINK = new AdFeedComponentEnum("INDICATION_LINK", 36) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.INDICATION_LINK
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            AwemeRawAd awemeRawAdLIZIZ;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getIndicatorData() != null) {
                return true;
            }
            return false;
        }
    };
    public static final AdFeedComponentEnum AD_NEW_BUTTON = new AdFeedComponentEnum("AD_NEW_BUTTON", 37) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_NEW_BUTTON
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIJLIJ(provider);
        }
    };
    public static final AdFeedComponentEnum AD_V1_CARD = new AdFeedComponentEnum("AD_V1_CARD", 38) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_V1_CARD
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJJJ(provider);
        }
    };
    public static final AdFeedComponentEnum AD_TAG = new AdFeedComponentEnum("AD_TAG", 39) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_TAG
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIJIIJI(provider);
        }
    };
    public static final AdFeedComponentEnum POP_UP_WEB_PAGE = new AdFeedComponentEnum("POP_UP_WEB_PAGE", 40) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.POP_UP_WEB_PAGE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum FEED_PENDANT = new AdFeedComponentEnum("FEED_PENDANT", 41) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FEED_PENDANT
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIL(provider);
        }
    };
    public static final AdFeedComponentEnum ACTIVITY_BOTTOM_BAR = new AdFeedComponentEnum("ACTIVITY_BOTTOM_BAR", 42) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.ACTIVITY_BOTTOM_BAR
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIIJ(provider);
        }
    };
    public static final AdFeedComponentEnum FEED_BOTTOM_SEARCH_BAR = new AdFeedComponentEnum("FEED_BOTTOM_SEARCH_BAR", 43) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FEED_BOTTOM_SEARCH_BAR
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LIZJ(provider);
        }
    };
    public static final AdFeedComponentEnum AD_PLAY_FUN = new AdFeedComponentEnum("AD_PLAY_FUN", 44) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_PLAY_FUN
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIIJZLJL(provider);
        }
    };
    public static final AdFeedComponentEnum VIBRATOR_AD = new AdFeedComponentEnum("VIBRATOR_AD", 45) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.VIBRATOR_AD
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJIL(provider);
        }
    };
    public static final AdFeedComponentEnum ADX_EXPLAIN_BANNER = new AdFeedComponentEnum("ADX_EXPLAIN_BANNER", 46) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.ADX_EXPLAIN_BANNER
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIIZI(provider);
        }
    };
    public static final AdFeedComponentEnum AD_LYNX_PREFETCH = new AdFeedComponentEnum("AD_LYNX_PREFETCH", 47) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_LYNX_PREFETCH
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LIZIZ(provider);
        }
    };
    public static final AdFeedComponentEnum FEED_EGG = new AdFeedComponentEnum("FEED_EGG", 48) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FEED_EGG
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIILJJIL(provider);
        }
    };
    public static final AdFeedComponentEnum FEED_3D_VIDEO = new AdFeedComponentEnum("FEED_3D_VIDEO", 49) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FEED_3D_VIDEO
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIIIZ(provider);
        }
    };
    public static final AdFeedComponentEnum PHONE_NUMBER_HALF_PAGE = new AdFeedComponentEnum("PHONE_NUMBER_HALF_PAGE", 50) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.PHONE_NUMBER_HALF_PAGE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJIII(provider);
        }
    };
    public static final AdFeedComponentEnum FEED_CONVERT_FEEDBACK_SHEET = new AdFeedComponentEnum("FEED_CONVERT_FEEDBACK_SHEET", 51) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FEED_CONVERT_FEEDBACK_SHEET
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(provider.getAweme());
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getConvertPopupInfo() != null) {
                return true;
            }
            return false;
        }
    };
    public static final AdFeedComponentEnum TOPVIEW_COMMON_EVENT = new AdFeedComponentEnum("TOPVIEW_COMMON_EVENT", 52) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.TOPVIEW_COMMON_EVENT
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIIJ(provider);
        }
    };
    public static final AdFeedComponentEnum GOLD_BOOSTER = new AdFeedComponentEnum("GOLD_BOOSTER", 53) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.GOLD_BOOSTER
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum LOKI_EGG = new AdFeedComponentEnum("LOKI_EGG", 54) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.LOKI_EGG
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Aweme aweme;
            AwemeRawAd awemeRawAdLIZIZ;
            FeedAdPreloadData feedAdPreloadData;
            TransitionEggInfo transitionEggInfo;
            UrlModel imageUrl;
            List<String> urlList;
            Intrinsics.checkNotNullParameter(provider, "provider");
            if (!CommonFeedComponentEnum.LokiComponent.shouldLoadFromDataProvider(provider) || (aweme = provider.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) == null || (transitionEggInfo = feedAdPreloadData.getTransitionEggInfo()) == null || (imageUrl = transitionEggInfo.getImageUrl()) == null || (urlList = imageUrl.getUrlList()) == null || urlList.size() <= 0) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum COMPONENT_TRACE = new AdFeedComponentEnum("COMPONENT_TRACE", 55) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.COMPONENT_TRACE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum AD_PTY_FEED = new AdFeedComponentEnum("AD_PTY_FEED", 56) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_PTY_FEED
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum AD_VIDEO_ZOOM = new AdFeedComponentEnum("AD_VIDEO_ZOOM", 57) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_VIDEO_ZOOM
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum LOKI_EGG_MORE = new AdFeedComponentEnum("LOKI_EGG_MORE", 58) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.LOKI_EGG_MORE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Aweme aweme;
            AwemeRawAd awemeRawAdLIZIZ;
            FeedAdPreloadData feedAdPreloadData;
            List<TransitionEggMore> transitionEggMore;
            Intrinsics.checkNotNullParameter(provider, "provider");
            if (!CommonFeedComponentEnum.LokiComponent.shouldLoadFromDataProvider(provider) || (aweme = provider.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) == null || (transitionEggMore = feedAdPreloadData.getTransitionEggMore()) == null || transitionEggMore.size() <= 0) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum LOKI_3D_VIDEO = new AdFeedComponentEnum("LOKI_3D_VIDEO", 59) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.LOKI_3D_VIDEO
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Aweme aweme;
            AwemeRawAd awemeRawAdLIZIZ;
            FeedAdPreloadData feedAdPreloadData;
            List<AlphaVideoPlayable> alphaVideoResource;
            Intrinsics.checkNotNullParameter(provider, "provider");
            if (!CommonFeedComponentEnum.LokiComponent.shouldLoadFromDataProvider(provider) || (aweme = provider.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) == null || (alphaVideoResource = feedAdPreloadData.getAlphaVideoResource()) == null || alphaVideoResource.size() <= 0) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum AD_LAND_PAGE_PRELOAD = new AdFeedComponentEnum("AD_LAND_PAGE_PRELOAD", 60) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_LAND_PAGE_PRELOAD
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJI(provider);
        }
    };
    public static final AdFeedComponentEnum AIGC = new AdFeedComponentEnum("AIGC", 61) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AIGC
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIL(provider);
        }
    };
    public static final AdFeedComponentEnum SIMILAR_AD_FEED = new AdFeedComponentEnum("SIMILAR_AD_FEED", 62) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.SIMILAR_AD_FEED
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum AUTOMATIC_TAG = new AdFeedComponentEnum("AUTOMATIC_TAG", 63) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AUTOMATIC_TAG
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return true;
        }
    };
    public static final AdFeedComponentEnum AD_COMMENT_ENTRANCE = new AdFeedComponentEnum("AD_COMMENT_ENTRANCE", 64) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_COMMENT_ENTRANCE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            AdConvertCommentModel adConvertCommentModel;
            Intrinsics.checkNotNullParameter(provider, "provider");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(provider.getAweme());
            if (awemeRawAdLIZIZ != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null) {
                return adConvertCommentModel.getCommentTabOpt();
            }
            return false;
        }
    };
    public static final AdFeedComponentEnum GOODS_DETAIL_PRELOAD = new AdFeedComponentEnum("GOODS_DETAIL_PRELOAD", 65) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.GOODS_DETAIL_PRELOAD
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJJJJJL(provider);
        }
    };
    public static final AdFeedComponentEnum AD_VIDEO_SPEED = new AdFeedComponentEnum("AD_VIDEO_SPEED", 66) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_VIDEO_SPEED
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return ((C780130UcC) AdVideoSpeedOpt.LIZIZ.getValue()).LIZIZ();
        }
    };
    public static final AdFeedComponentEnum BOOST = new AdFeedComponentEnum("BOOST", 67) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.BOOST
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Boolean boolValueOf;
            AwemeRawAd awemeRawAdLIZIZ;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ.isHardAd());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                if (C962660b37.LIZ().LIZ() > 0) {
                    return true;
                }
                return false;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && C962660b37.LIZ().LIZLLL() > 0) {
                return true;
            }
            return false;
        }
    };
    public static final AdFeedComponentEnum AD_FEED_PLAYER_BG = new AdFeedComponentEnum("AD_FEED_PLAYER_BG", 68) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_FEED_PLAYER_BG
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            AwemeRawAd awemeRawAdLIZIZ;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getBackgroundBoardInfo() != null) {
                return true;
            }
            return false;
        }
    };
    public static final AdFeedComponentEnum AD_FEED_GESTURE = new AdFeedComponentEnum("AD_FEED_GESTURE", 69) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_FEED_GESTURE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            AdComponentShouldLoadService.LJJJJZI().LJJJJL(provider);
            return false;
        }
    };
    public static final AdFeedComponentEnum AD_FEED_ORDER_CENTER_GUIDE = new AdFeedComponentEnum("AD_FEED_ORDER_CENTER_GUIDE", 70) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_FEED_ORDER_CENTER_GUIDE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Lazy lazy = OrderCenterEntranceExp.LIZ;
            if (((Number) OrderCenterEntranceExp.LIZ.getValue()).intValue() != 1 || !StringsKt__StringsJVMKt.equals$default(provider.getEventType(), "homepage_hot", false, 2, null)) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum AD_DYNAMIC_COLOR = new AdFeedComponentEnum("AD_DYNAMIC_COLOR", 71) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_DYNAMIC_COLOR
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };
    public static final AdFeedComponentEnum AD_BUTTON_MESSAGE_TAG = new AdFeedComponentEnum("AD_BUTTON_MESSAGE_TAG", 72) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_BUTTON_MESSAGE_TAG
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            boolean z;
            AwemeRawAd awemeRawAdLIZIZ;
            List<NativeButtonTags> buttonTags;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (buttonTags = awemeRawAdLIZIZ.getButtonTags()) != null && !buttonTags.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            return !z;
        }
    };
    public static final AdFeedComponentEnum FEED_TOP_COMPLIANCE = new AdFeedComponentEnum("FEED_TOP_COMPLIANCE", 73) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.FEED_TOP_COMPLIANCE
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LJIILIIL(provider);
        }
    };
    public static final AdFeedComponentEnum AD_BRIGHTNESS_CONTROL = new AdFeedComponentEnum("AD_BRIGHTNESS_CONTROL", 74) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_BRIGHTNESS_CONTROL
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Aweme aweme = provider.getAweme();
            if (aweme == null || !aweme.isAd()) {
                return false;
            }
            return true;
        }
    };
    public static final AdFeedComponentEnum AD_LAND_PAGE_PRERENDER = new AdFeedComponentEnum("AD_LAND_PAGE_PRERENDER", 75) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_LAND_PAGE_PRERENDER
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return AdComponentShouldLoadService.LJJJJZI().LIZLLL(provider);
        }
    };
    public static final AdFeedComponentEnum AD_LOW_POWER = new AdFeedComponentEnum("AD_LOW_POWER", 76) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_LOW_POWER
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC944310aZW
        public boolean shouldRecordTrace() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return FeedAdComponentPowerDowngradeOpt.LIZ();
        }
    };
    public static final AdFeedComponentEnum AD_ROUTER_MONITOR = new AdFeedComponentEnum("AD_ROUTER_MONITOR", 77) { // from class: com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AD_ROUTER_MONITOR
        @Override // com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum, X.InterfaceC929340aBN
        public boolean shouldLoadFromDataProvider(C146D provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            return true;
        }
    };

    public static final /* synthetic */ AdFeedComponentEnum[] $values() {
        return new AdFeedComponentEnum[]{FeedAdAppCompliance, MultiMaterial, MiniAppCard, FeedBottomLightFeedBackBarNative, FeedBottomLightFeedBackBarSheo, FeedBottomLightFeedBackBar, CLOUD_GAME, MixCard, RewardControlComponent, ATM_SDK_COMPONENT, MannorVideoComponent, FeedTopAdAppComplianceV1, FeedTopAdAppComplianceV2, HYBRID_INTERACTION, BONUS_TAG, AdPhotoCommonControlCenter, AdPhotoHardAdControlCenter, CNYPendant, EffectTurnaroundV2, FullScreenCard, CNYTurnaround, SummerCharge, SummerChargeTurnaround, ANCHOR_LIGHT_WEB_PAGE, FeedTwistComponent, FEED_MASK, NATIVE_BUTTON, NATIVE_BUTTON_V2, MANNOR_NATIVE_BUTTON, LIGHT_WEB_PAGE, ADS4ADSBUTTON, DUAL_BUTTON, NATIVE_NEW_BUTTON, LYNX_BUTTON, SEARCH_LYNX_BUTTON, SEARCH_COMMON_LOGIC, INDICATION_LINK, AD_NEW_BUTTON, AD_V1_CARD, AD_TAG, POP_UP_WEB_PAGE, FEED_PENDANT, ACTIVITY_BOTTOM_BAR, FEED_BOTTOM_SEARCH_BAR, AD_PLAY_FUN, VIBRATOR_AD, ADX_EXPLAIN_BANNER, AD_LYNX_PREFETCH, FEED_EGG, FEED_3D_VIDEO, PHONE_NUMBER_HALF_PAGE, FEED_CONVERT_FEEDBACK_SHEET, TOPVIEW_COMMON_EVENT, GOLD_BOOSTER, LOKI_EGG, COMPONENT_TRACE, AD_PTY_FEED, AD_VIDEO_ZOOM, LOKI_EGG_MORE, LOKI_3D_VIDEO, AD_LAND_PAGE_PRELOAD, AIGC, SIMILAR_AD_FEED, AUTOMATIC_TAG, AD_COMMENT_ENTRANCE, GOODS_DETAIL_PRELOAD, AD_VIDEO_SPEED, BOOST, AD_FEED_PLAYER_BG, AD_FEED_GESTURE, AD_FEED_ORDER_CENTER_GUIDE, AD_DYNAMIC_COLOR, AD_BUTTON_MESSAGE_TAG, FEED_TOP_COMPLIANCE, AD_BRIGHTNESS_CONTROL, AD_LAND_PAGE_PRERENDER, AD_LOW_POWER, AD_ROUTER_MONITOR};
    }

    public static EnumEntries<AdFeedComponentEnum> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC929340aBN
    public abstract /* synthetic */ boolean shouldLoadFromDataProvider(C146D c146d);

    @Override // X.InterfaceC929340aBN
    public LruCache<Aweme, Boolean> getShouldLoadStatusCache() {
        return getCache();
    }

    @Override // X.InterfaceC944310aZW
    public boolean shouldRecordTrace() {
        return C929330aBM.LIZIZ(this);
    }

    private final LruCache<Aweme, Boolean> getCache() {
        return (LruCache) this.cache$delegate.getValue();
    }

    public static AdFeedComponentEnum[] values() {
        return (AdFeedComponentEnum[]) $VALUES.clone();
    }

    static {
        AdFeedComponentEnum[] adFeedComponentEnumArr$values = $values();
        $VALUES = adFeedComponentEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adFeedComponentEnumArr$values);
    }

    public static AdFeedComponentEnum valueOf(String str) {
        return (AdFeedComponentEnum) Enum.valueOf(AdFeedComponentEnum.class, str);
    }

    @Override // X.InterfaceC944310aZW
    public final boolean shouldLoad(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return C929330aBM.LIZ(this, provider);
    }

    public AdFeedComponentEnum(String str, int i) {
    }
}
