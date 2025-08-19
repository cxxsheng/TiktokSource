package com.bytedance.android.livesdk.livecommerce.promotion.card;

import X.C0OP6;
import X.InterfaceC623520OQx;
import X.InterfaceC624230OTq;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes7.dex */
public interface ILivePromotionCardContainerHandler {
    void LIZ(String str);

    void LIZIZ(C0OP6 c0op6);

    Object LIZJ();

    Pair<Integer, Integer> LIZLLL();

    InterfaceC623520OQx LJ(BtmModel btmModel);

    Object LJFF();

    Map<String, Object> LJI(ContainerPriority containerPriority);

    void LJII(ECUIPromotion eCUIPromotion);

    InterfaceC624230OTq LJIIIIZZ();

    boolean LJIIIZ(View view, C0OP6 c0op6);

    Map<String, String> LJIIJ();

    boolean getDecision(Decision decision);

    void getPromotionById(String str, int i, boolean z);

    @Deprecated(message = "临时兼容，二期改为动态可配")
    <T> T getSceneStyle(Scene scene, KClass<T> kClass, Context context);

    void promotionCardCloseClick();

    IPromotionSimpleSku simpleSkuAbility();

    IPromotionCardTickManager tickManager();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ContainerPriority {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContainerPriority[] $VALUES;
        public static final ContainerPriority AddressInfo;
        public static final ContainerPriority LigoInitDataMap;

        public static EnumEntries<ContainerPriority> getEntries() {
            return $ENTRIES;
        }

        public static ContainerPriority[] values() {
            return (ContainerPriority[]) $VALUES.clone();
        }

        static {
            ContainerPriority containerPriority = new ContainerPriority("LigoInitDataMap", 0);
            LigoInitDataMap = containerPriority;
            ContainerPriority containerPriority2 = new ContainerPriority("AddressInfo", 1);
            AddressInfo = containerPriority2;
            ContainerPriority[] containerPriorityArr = {containerPriority, containerPriority2};
            $VALUES = containerPriorityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(containerPriorityArr);
        }

        public static ContainerPriority valueOf(String str) {
            return (ContainerPriority) Enum.valueOf(ContainerPriority.class, str);
        }

        public ContainerPriority(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene AddCartBtnBgDisabled;
        public static final Scene AddCartBtnBgEnabled;
        public static final Scene AddCartBtnLargeSize;
        public static final Scene AddCartIconDisabled;
        public static final Scene AddCartIconEnabled;
        public static final Scene BuyBtnBgDisabled;
        public static final Scene BuyBtnBgEnabled;
        public static final Scene BuyBtnTextColor;
        public static final Scene BuyBtnWidthSelfAdapt;
        public static final Scene ExplainBarWaveIcon;
        public static final Scene ExplainPromotionBackground;
        public static final Scene InstantRetailShopStepperAddDisabledImageUrl;
        public static final Scene InstantRetailShopStepperAddEnabledImageUrl;
        public static final Scene InstantRetailShopStepperSubImageUrl;
        public static final Scene InstantRetailShopStepperTextColor;
        public static final Scene InstantRetailShopStepperTextSize;
        public static final Scene SimilarBtnBgEnabled;
        public static final Scene SimilarBtnTextColorEnabled;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("ExplainPromotionBackground", 0);
            ExplainPromotionBackground = scene;
            Scene scene2 = new Scene("ExplainBarWaveIcon", 1);
            ExplainBarWaveIcon = scene2;
            Scene scene3 = new Scene("InstantRetailShopStepperTextColor", 2);
            InstantRetailShopStepperTextColor = scene3;
            Scene scene4 = new Scene("InstantRetailShopStepperTextSize", 3);
            InstantRetailShopStepperTextSize = scene4;
            Scene scene5 = new Scene("InstantRetailShopStepperAddEnabledImageUrl", 4);
            InstantRetailShopStepperAddEnabledImageUrl = scene5;
            Scene scene6 = new Scene("InstantRetailShopStepperAddDisabledImageUrl", 5);
            InstantRetailShopStepperAddDisabledImageUrl = scene6;
            Scene scene7 = new Scene("InstantRetailShopStepperSubImageUrl", 6);
            InstantRetailShopStepperSubImageUrl = scene7;
            Scene scene8 = new Scene("AddCartIconEnabled", 7);
            AddCartIconEnabled = scene8;
            Scene scene9 = new Scene("AddCartIconDisabled", 8);
            AddCartIconDisabled = scene9;
            Scene scene10 = new Scene("AddCartBtnBgEnabled", 9);
            AddCartBtnBgEnabled = scene10;
            Scene scene11 = new Scene("AddCartBtnBgDisabled", 10);
            AddCartBtnBgDisabled = scene11;
            Scene scene12 = new Scene("AddCartBtnLargeSize", 11);
            AddCartBtnLargeSize = scene12;
            Scene scene13 = new Scene("BuyBtnBgEnabled", 12);
            BuyBtnBgEnabled = scene13;
            Scene scene14 = new Scene("BuyBtnBgDisabled", 13);
            BuyBtnBgDisabled = scene14;
            Scene scene15 = new Scene("BuyBtnTextColor", 14);
            BuyBtnTextColor = scene15;
            Scene scene16 = new Scene("BuyBtnWidthSelfAdapt", 15);
            BuyBtnWidthSelfAdapt = scene16;
            Scene scene17 = new Scene("SimilarBtnBgEnabled", 16);
            SimilarBtnBgEnabled = scene17;
            Scene scene18 = new Scene("SimilarBtnTextColorEnabled", 17);
            SimilarBtnTextColorEnabled = scene18;
            Scene[] sceneArr = {scene, scene2, scene3, scene4, scene5, scene6, scene7, scene8, scene9, scene10, scene11, scene12, scene13, scene14, scene15, scene16, scene17, scene18};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i) {
        }
    }

    public static final class DefaultImpls {
        public static void LIZ(View cartView, C0OP6 promotion) {
            Intrinsics.checkNotNullParameter(cartView, "cartView");
            Intrinsics.checkNotNullParameter(promotion, "promotion");
        }

        public static void LIZIZ(String productId) {
            Intrinsics.checkNotNullParameter(productId, "productId");
        }

        public static boolean getDecision(ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler, Decision key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return false;
        }

        public static void getPromotionById(ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler, String promotionId, int i, boolean z) {
            Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        }

        @Deprecated(message = "临时兼容，二期改为动态可配")
        public static <T> T getSceneStyle(ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler, Scene scene, KClass<T> type, Context context) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(type, "type");
            return null;
        }

        public static void promotionCardCloseClick(ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler) {
        }

        public static IPromotionCardTickManager tickManager(ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler) {
            return null;
        }

        public static IPromotionSimpleSku simpleSkuAbility(ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler) {
            return DefaultPromotionSimpleSku.INSTANCE;
        }

        public static /* synthetic */ Object getSceneStyle$default(ILivePromotionCardContainerHandler iLivePromotionCardContainerHandler, Scene scene, KClass kClass, Context context, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    context = null;
                }
                return iLivePromotionCardContainerHandler.getSceneStyle(scene, kClass, context);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSceneStyle");
        }
    }
}
