package com.ss.android.ugc.aweme.commercialize.feed;

import X.C146D;
import X.C20123713ho;
import X.C929330aBM;
import X.InterfaceC929340aBN;
import android.util.LruCache;
import com.ss.android.ugc.aweme.commercialize.ab.AdQuickSlideExpII;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentShouldLoadService;
import com.ss.android.ugc.aweme.commercialize.service.AdFeedVideoShrinkImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public abstract class CommonFeedComponentEnum implements InterfaceC929340aBN {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommonFeedComponentEnum[] $VALUES;
    public static final CommonFeedComponentEnum AdFpsTracerComponent;
    public static final CommonFeedComponentEnum CNYFIREWORKSEGG;
    public static final CommonFeedComponentEnum CNYLikeEgg;
    public static final CommonFeedComponentEnum CnyFireWorksEggNew;
    public static final CommonFeedComponentEnum CommonExtendLifecycleComponent;
    public static final CommonFeedComponentEnum CommonPTYTaskComponent;
    public static final CommonFeedComponentEnum DisplayScheduler;
    public static final CommonFeedComponentEnum FeedRewardControlComponent;
    public static final CommonFeedComponentEnum FeedUIControlCenter;
    public static final CommonFeedComponentEnum LokiComponent;
    public static final CommonFeedComponentEnum NORMALLIKEEGG;
    public static final CommonFeedComponentEnum PERFECT_3D_VIDEO;
    public final Lazy cache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(165));

    public static EnumEntries<CommonFeedComponentEnum> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC929340aBN
    public abstract /* synthetic */ boolean shouldLoadFromDataProvider(C146D c146d);

    @Override // X.InterfaceC944310aZW
    public boolean shouldRecordTrace() {
        return C929330aBM.LIZIZ(this);
    }

    public static CommonFeedComponentEnum[] values() {
        return (CommonFeedComponentEnum[]) $VALUES.clone();
    }

    @Override // X.InterfaceC929340aBN
    public LruCache<Aweme, Boolean> getShouldLoadStatusCache() {
        return (LruCache) this.cache$delegate.getValue();
    }

    static {
        CommonFeedComponentEnum commonFeedComponentEnum = new CommonFeedComponentEnum("FeedUIControlCenter", 0) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.FeedUIControlCenter
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return true;
            }
        };
        FeedUIControlCenter = commonFeedComponentEnum;
        CommonFeedComponentEnum commonFeedComponentEnum2 = new CommonFeedComponentEnum("LokiComponent", 1) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.LokiComponent
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC944310aZW
            public boolean shouldRecordTrace() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return AdComponentShouldLoadService.LJJJJZI().LJJIJL(provider);
            }
        };
        LokiComponent = commonFeedComponentEnum2;
        CommonFeedComponentEnum commonFeedComponentEnum3 = new CommonFeedComponentEnum("PERFECT_3D_VIDEO", 2) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.PERFECT_3D_VIDEO
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                List<CommerceConfigData> commerceConfigDataList;
                Intrinsics.checkNotNullParameter(provider, "provider");
                Aweme aweme = provider.getAweme();
                if (aweme != null && !aweme.isAd()) {
                    C20123713ho c20123713ho = C20123713ho.LIZ;
                    Aweme aweme2 = provider.getAweme();
                    c20123713ho.getClass();
                    C20123713ho.LIZ(aweme2, false, provider);
                }
                Aweme aweme3 = provider.getAweme();
                if (aweme3 != null) {
                    commerceConfigDataList = aweme3.getCommerceConfigDataList();
                } else {
                    commerceConfigDataList = null;
                }
                boolean zLIZIZ = AdFeedVideoShrinkImpl.LIZJ().LIZIZ(provider.getAweme());
                if (commerceConfigDataList != null) {
                    Iterator<T> it = commerceConfigDataList.iterator();
                    while (it.hasNext()) {
                        if (((CommerceConfigData) it.next()).getType() == 20) {
                            return zLIZIZ;
                        }
                    }
                }
                return false;
            }
        };
        PERFECT_3D_VIDEO = commonFeedComponentEnum3;
        CommonFeedComponentEnum commonFeedComponentEnum4 = new CommonFeedComponentEnum("AdFpsTracerComponent", 3) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.AdFpsTracerComponent
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return true;
            }
        };
        AdFpsTracerComponent = commonFeedComponentEnum4;
        CommonFeedComponentEnum commonFeedComponentEnum5 = new CommonFeedComponentEnum("CNYLikeEgg", 4) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.CNYLikeEgg
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                List<CommerceConfigData> commerceConfigDataList;
                Intrinsics.checkNotNullParameter(provider, "provider");
                Aweme aweme = provider.getAweme();
                if (aweme != null) {
                    commerceConfigDataList = aweme.getCommerceConfigDataList();
                } else {
                    commerceConfigDataList = null;
                }
                if (commerceConfigDataList != null) {
                    for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                        if (commerceConfigData.getType() == 1) {
                            ItemLikeEggData itemLikeEggData = commerceConfigData.getItemLikeEggData();
                            if (itemLikeEggData != null && itemLikeEggData.subType == 2) {
                                return true;
                            }
                            ItemLikeEggData itemLikeEggData2 = commerceConfigData.getItemLikeEggData();
                            if (itemLikeEggData2 != null && itemLikeEggData2.subType == 3) {
                                return true;
                            }
                        }
                        if (commerceConfigData.getType() == 22 || commerceConfigData.getType() == 25) {
                            return true;
                        }
                    }
                }
                return false;
            }
        };
        CNYLikeEgg = commonFeedComponentEnum5;
        CommonFeedComponentEnum commonFeedComponentEnum6 = new CommonFeedComponentEnum("CNYFIREWORKSEGG", 5) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.CNYFIREWORKSEGG
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return true;
            }
        };
        CNYFIREWORKSEGG = commonFeedComponentEnum6;
        CommonFeedComponentEnum commonFeedComponentEnum7 = new CommonFeedComponentEnum("NORMALLIKEEGG", 6) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.NORMALLIKEEGG
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return true;
            }
        };
        NORMALLIKEEGG = commonFeedComponentEnum7;
        CommonFeedComponentEnum commonFeedComponentEnum8 = new CommonFeedComponentEnum("CnyFireWorksEggNew", 7) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.CnyFireWorksEggNew
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return true;
            }
        };
        CnyFireWorksEggNew = commonFeedComponentEnum8;
        CommonFeedComponentEnum commonFeedComponentEnum9 = new CommonFeedComponentEnum("DisplayScheduler", 8) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.DisplayScheduler
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                Aweme aweme = provider.getAweme();
                if ((aweme != null && aweme.isAd()) || CommonFeedComponentEnum.LokiComponent.shouldLoadFromDataProvider(provider) || CommonFeedComponentEnum.PERFECT_3D_VIDEO.shouldLoadFromDataProvider(provider) || CommonFeedComponentEnum.CNYLikeEgg.shouldLoadFromDataProvider(provider)) {
                    return true;
                }
                return false;
            }
        };
        DisplayScheduler = commonFeedComponentEnum9;
        CommonFeedComponentEnum commonFeedComponentEnum10 = new CommonFeedComponentEnum("CommonPTYTaskComponent", 9) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.CommonPTYTaskComponent
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return AdQuickSlideExpII.LIZ();
            }
        };
        CommonPTYTaskComponent = commonFeedComponentEnum10;
        CommonFeedComponentEnum commonFeedComponentEnum11 = new CommonFeedComponentEnum("FeedRewardControlComponent", 10) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.FeedRewardControlComponent
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return AdComponentShouldLoadService.LJJJJZI().LJJJJI(provider);
            }
        };
        FeedRewardControlComponent = commonFeedComponentEnum11;
        CommonFeedComponentEnum commonFeedComponentEnum12 = new CommonFeedComponentEnum("CommonExtendLifecycleComponent", 11) { // from class: com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.CommonExtendLifecycleComponent
            @Override // com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum, X.InterfaceC929340aBN
            public boolean shouldLoadFromDataProvider(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return true;
            }
        };
        CommonExtendLifecycleComponent = commonFeedComponentEnum12;
        CommonFeedComponentEnum[] commonFeedComponentEnumArr = {commonFeedComponentEnum, commonFeedComponentEnum2, commonFeedComponentEnum3, commonFeedComponentEnum4, commonFeedComponentEnum5, commonFeedComponentEnum6, commonFeedComponentEnum7, commonFeedComponentEnum8, commonFeedComponentEnum9, commonFeedComponentEnum10, commonFeedComponentEnum11, commonFeedComponentEnum12};
        $VALUES = commonFeedComponentEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commonFeedComponentEnumArr);
    }

    public static CommonFeedComponentEnum valueOf(String str) {
        return (CommonFeedComponentEnum) Enum.valueOf(CommonFeedComponentEnum.class, str);
    }

    @Override // X.InterfaceC944310aZW
    public final boolean shouldLoad(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return C929330aBM.LIZ(this, provider);
    }

    public CommonFeedComponentEnum(String str, int i) {
    }
}
