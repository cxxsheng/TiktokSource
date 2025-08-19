package com.ss.android.ugc.aweme.commerce.sdk.events;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ShopAnchorUpdateExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EcAnchorTrackExt extends C032S {
    public static volatile EcAnchorTrackExt LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("video_play");

    public static EcAnchorTrackExt LJ() {
        if (LIZIZ == null) {
            synchronized (EcAnchorTrackExt.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EcAnchorTrackExt();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShopAnchorType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShopAnchorType[] $VALUES;
        public static final ShopAnchorType HOUR_ANCHOR;
        public static final ShopAnchorType SHOP_ANCHOR;
        public static final ShopAnchorType SHOP_WINDOW_ANCHOR;
        public static final ShopAnchorType SHOW_ANCHOR;
        public final int type;

        public static EnumEntries<ShopAnchorType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static ShopAnchorType[] values() {
            return (ShopAnchorType[]) $VALUES.clone();
        }

        static {
            ShopAnchorType shopAnchorType = new ShopAnchorType("SHOP_ANCHOR", 0, 3);
            SHOP_ANCHOR = shopAnchorType;
            ShopAnchorType shopAnchorType2 = new ShopAnchorType("HOUR_ANCHOR", 1, 13057);
            HOUR_ANCHOR = shopAnchorType2;
            ShopAnchorType shopAnchorType3 = new ShopAnchorType("SHOP_WINDOW_ANCHOR", 2, 13031);
            SHOP_WINDOW_ANCHOR = shopAnchorType3;
            ShopAnchorType shopAnchorType4 = new ShopAnchorType("SHOW_ANCHOR", 3, 20002);
            SHOW_ANCHOR = shopAnchorType4;
            ShopAnchorType[] shopAnchorTypeArr = {shopAnchorType, shopAnchorType2, shopAnchorType3, shopAnchorType4};
            $VALUES = shopAnchorTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shopAnchorTypeArr);
        }

        public static ShopAnchorType valueOf(String str) {
            return (ShopAnchorType) Enum.valueOf(ShopAnchorType.class, str);
        }

        public ShopAnchorType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        AnchorInfo anchorInfo;
        Integer type;
        String str2;
        Integer type2;
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (((Boolean) ShopAnchorUpdateExperiment.LIZ.getValue()).booleanValue() && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
            int iIntValue = type.intValue();
            ShopAnchorType[] shopAnchorTypeArrValues = ShopAnchorType.values();
            int length = shopAnchorTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (shopAnchorTypeArrValues[i].getType() == iIntValue) {
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    if (anchorInfo2 != null && (type2 = anchorInfo2.getType()) != null && (string = type2.toString()) != null) {
                        C1068800doJ.LIZ(params, "shop_anchor_type", string, InterfaceC1992507kW.LIZ);
                    }
                    if (aweme.commonAnchor != null) {
                        str2 = "2";
                    } else if (aweme.getAnchorInfo() != null) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    C1068800doJ.LIZ(params, "shop_anchor_from", str2, InterfaceC1992507kW.LIZ);
                } else {
                    i++;
                }
            }
        }
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        if (iLegouBizServiceLJJIJLIJ != null) {
            iLegouBizServiceLJJIJLIJ.LIZLLL(aweme, eventName);
        }
    }
}
