package com.ss.android.ugc.aweme.emoji.store;

import X.AbstractActivityC1297010jkO;
import X.C1741020vIX;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1866720yZH;
import Y.ACallableS14S1000000_34;
import Y.ACallableS421S0100000_34;
import Y.AConsumerS121S0100000_34;
import Y.AContinuationS314S0200000_34;
import Y.AContinuationS663S0100000_12;
import Y.AOSubscribeS777S0100000_34;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.ImFixNoVipEmojiSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceHandleResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StoreManager {
    public static final StoreManager$provider$1 LIZ = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.store.StoreManager$provider$1
        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
        public final int triggerType() {
            return 1;
        }
    };

    public static ResourcesListAggregationResponse LIZJ(int i) {
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(LIZ).second;
        EmojiShopApi emojiShopApi = EmojiApiUtil.LIZIZ;
        Intrinsics.checkNotNull(str);
        return emojiShopApi.getResourcesList(str, "STORE_RECOMMEND", 0, 0, 0, 0, 0, i, 50, 0, 0, true, 0, 0, false, true, false).get();
    }

    public static ResourcesListAggregationResponse LIZLLL(String scenes) {
        boolean z;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(LIZ).second;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAccount().getCurUser().elfEmojiStatus == 1 && Intrinsics.areEqual(scenes, "STORE")) {
            z = true;
        } else {
            z = false;
        }
        int i = platformAbility.getAccount().getCurUser().elfEmojiStatus;
        if (i == 0 && Intrinsics.areEqual(scenes, "STORE")) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchWithScenes userelfemojiStatus = ");
            sb.append(i);
            sb.append(" scenes = ");
            sb.append(scenes);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "get_user_elfemoji_status");
            platformAbility.getMobEvent().onEventV3("event_elf_emoji", c1849320y7D.builder());
        }
        EmojiShopApi emojiShopApi = EmojiApiUtil.LIZIZ;
        Intrinsics.checkNotNull(str);
        return emojiShopApi.getResourcesList(str, scenes, 0, 0, 0, 0, 0, 0, 0, 0, 0, true, 0, CameraPositionSearchWaitTime.DEFAULT, false, true, z).get();
    }

    public static void LJ(String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null && !TextUtils.isEmpty(str)) {
            Task.call(new ACallableS14S1000000_34(str, 0), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS663S0100000_12(callback, 4), Task.UI_THREAD_EXECUTOR);
        } else {
            callback.invoke(null);
        }
    }

    public static void LJFF(Resources resources, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (resources == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            Task.call(new ACallableS421S0100000_34(resources, 14), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS314S0200000_34(resources, callback, 4), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static ResourcesListAggregationResponse LIZIZ(String scenes, int i, BDNetworkTagContextProviderAdapter provider, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        Intrinsics.checkNotNullParameter(provider, "provider");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        int i3 = platformAbility.getAccount().getCurUser().elfEmojiStatus;
        if (i3 == 0) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchAll userelfemojiStatus = ");
            sb.append(i3);
            sb.append(" scenes = ");
            sb.append(scenes);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "get_user_elfemoji_status");
            platformAbility.getMobEvent().onEventV3("event_elf_emoji", c1849320y7D.builder());
        }
        if (((Number) ImFixNoVipEmojiSetting.LIZ.getValue()).intValue() == 1) {
            EmojiShopApi emojiShopApi = EmojiApiUtil.LIZIZ;
            Intrinsics.checkNotNull(str);
            return emojiShopApi.getResourcesList(str, scenes, 0, 0, 88, 0, i, 0, 0, 0, 0, true, 0, i2, AIEmojiSetting.LIZ().LJFF(), true, z).get();
        }
        EmojiShopApi emojiShopApi2 = EmojiApiUtil.LIZIZ;
        Intrinsics.checkNotNull(str);
        return emojiShopApi2.getResourcesList(str, scenes, 0, 0, 88, 0, i, 0, 0, 0, 0, true, 0, i2, AIEmojiSetting.LIZ().LJFF(), false, z).get();
    }

    public static void LIZ(final Function1 callback, final AbstractActivityC1297010jkO context, final Resources resources, final String from, final boolean z, final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (resources == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            Observable.create(new AOSubscribeS777S0100000_34(resources, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new Function1<ResourceHandleResponse, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.store.StoreManager$addResources$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ResourceHandleResponse resourceHandleResponse) {
                    String secUid;
                    String str;
                    ResourceHandleResponse resourceHandleResponse2 = resourceHandleResponse;
                    if (resourceHandleResponse2 != null && resourceHandleResponse2.status_code == 0) {
                        if (resourceHandleResponse2.getReachLimit()) {
                            C1745020vOz.LJII(context, R.string.__res_0x7f112b01, 0, 12);
                            callback.invoke(Boolean.FALSE);
                        } else {
                            if (resources.getStickerType() != 19) {
                                String from2 = from;
                                long id = resources.getId();
                                Author author = resources.getAuthor();
                                if (author != null) {
                                    secUid = author.getSecUid();
                                } else {
                                    secUid = null;
                                }
                                boolean z2 = z;
                                int i2 = i;
                                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                                Intrinsics.checkNotNullParameter(from2, "from");
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
                                C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
                                c1849320y7DLJI.LJJIFFI("enter_from", from2);
                                c1849320y7DLJI.LJIJJLI(id, "emoji_set_id");
                                c1849320y7DLJI.LJJIFFI("emoji_author_id", secUid);
                                if (z2) {
                                    str = "chat";
                                } else {
                                    str = UGCMonitor.EVENT_COMMENT;
                                }
                                c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str);
                                c1849320y7DLJI.LJIL(i2, "rank");
                                mobEvent.onEventV3("add_emoji_from_store", c1849320y7DLJI.builder());
                            }
                            resources.setAdd(true);
                            C1741020vIX.LIZ.LIZ(resources);
                            callback.invoke(Boolean.TRUE);
                        }
                    } else {
                        callback.invoke(Boolean.FALSE);
                    }
                    return Unit.INSTANCE;
                }
            }, 15), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(312), 15));
        }
    }
}
