package com.bytedance.android.shopping.api.video;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class AVScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AVScene[] $VALUES;
    public static final AVScene CONTENT_BUYER_SHOW;
    public static final AVScene CONTENT_COMMENT_GALLERY;
    public static final AVScene CONTENT_COMMENT_ITEM;
    public static final AVScene CONTENT_DEFAULT;
    public static final AVScene CONTENT_LIVE_REPLAY;
    public static final AVScene CONTENT_PD_LIVE_REPLAY_WINDOW;
    public static final AVScene CONTENT_PD_MORE_VIDEO_WINDOW;
    public static final AVScene CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW;
    public static final AVScene CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW_OPT;
    public static final AVScene CONTENT_PRODUCT_DETAIL_GALLERY;
    public static final AVScene CONTENT_PRODUCT_DETAIL_HEADER;
    public static final AVScene CONTENT_PRODUCT_DETAIL_MEDIA_BOX;
    public static final Companion Companion;
    public static final AVScene MALL;
    public static final AVScene MALL_HEVC;
    public static final AVScene MALL_PRODUCT_INFLOW_LIVE_REPLAY;
    public static final AVScene PDP_HEADER_KOL;
    public static final AVScene PDP_HEADER_KOL_OPT;
    public static final AVScene SHOP_DEFAULT;
    public static final AVScene SHOP_HEADER;
    public static final AVScene WINDOW_INNER_FLOW;
    public static final AVScene WINDOW_RESERVED;
    public String subTag;
    public String tag;

    public static EnumEntries<AVScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSubTag() {
        return this.subTag;
    }

    public final String getTag() {
        return this.tag;
    }

    public static AVScene[] values() {
        return (AVScene[]) $VALUES.clone();
    }

    static {
        AVScene aVScene = new AVScene("CONTENT_DEFAULT", 0, "ecom_content", "default");
        CONTENT_DEFAULT = aVScene;
        AVScene aVScene2 = new AVScene("CONTENT_COMMENT_ITEM", 1, "ecom_content", "comment_item");
        CONTENT_COMMENT_ITEM = aVScene2;
        AVScene aVScene3 = new AVScene("CONTENT_COMMENT_GALLERY", 2, "ecom_content", "comment_gallery");
        CONTENT_COMMENT_GALLERY = aVScene3;
        AVScene aVScene4 = new AVScene("CONTENT_PRODUCT_DETAIL_HEADER", 3, "ecom_content", "product_detail_header");
        CONTENT_PRODUCT_DETAIL_HEADER = aVScene4;
        AVScene aVScene5 = new AVScene("CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW", 4, "ecom_content", "product_detail_float_window");
        CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW = aVScene5;
        AVScene aVScene6 = new AVScene("CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW_OPT", 5, "ecom_content", "product_detail_float_window_opt");
        CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW_OPT = aVScene6;
        AVScene aVScene7 = new AVScene("CONTENT_PD_LIVE_REPLAY_WINDOW", 6, "ecom_content", "product_detail_replay_float");
        CONTENT_PD_LIVE_REPLAY_WINDOW = aVScene7;
        AVScene aVScene8 = new AVScene("CONTENT_PD_MORE_VIDEO_WINDOW", 7, "ecom_content", "product_detail_more_video");
        CONTENT_PD_MORE_VIDEO_WINDOW = aVScene8;
        AVScene aVScene9 = new AVScene("CONTENT_PRODUCT_DETAIL_GALLERY", 8, "ecom_content", "product_detail_gallery");
        CONTENT_PRODUCT_DETAIL_GALLERY = aVScene9;
        AVScene aVScene10 = new AVScene("CONTENT_PRODUCT_DETAIL_MEDIA_BOX", 9, "ecom_content", "product_detail_media_box");
        CONTENT_PRODUCT_DETAIL_MEDIA_BOX = aVScene10;
        AVScene aVScene11 = new AVScene("CONTENT_BUYER_SHOW", 10, "ecom_content", "buyer_show");
        CONTENT_BUYER_SHOW = aVScene11;
        AVScene aVScene12 = new AVScene("CONTENT_LIVE_REPLAY", 11, "ecom_content", "live_replay");
        CONTENT_LIVE_REPLAY = aVScene12;
        AVScene aVScene13 = new AVScene("SHOP_DEFAULT", 12, "shop", "default");
        SHOP_DEFAULT = aVScene13;
        AVScene aVScene14 = new AVScene("WINDOW_RESERVED", 13, "window", "reserved");
        WINDOW_RESERVED = aVScene14;
        AVScene aVScene15 = new AVScene("WINDOW_INNER_FLOW", 14, "window", "inner_flow");
        WINDOW_INNER_FLOW = aVScene15;
        AVScene aVScene16 = new AVScene("SHOP_HEADER", 15, "shop", "header");
        SHOP_HEADER = aVScene16;
        AVScene aVScene17 = new AVScene("MALL_PRODUCT_INFLOW_LIVE_REPLAY", 16, "mall", "mall_product_inflow_live_replay");
        MALL_PRODUCT_INFLOW_LIVE_REPLAY = aVScene17;
        AVScene aVScene18 = new AVScene("PDP_HEADER_KOL", 17, "ecom_content", "product_detail_header_kol");
        PDP_HEADER_KOL = aVScene18;
        AVScene aVScene19 = new AVScene("PDP_HEADER_KOL_OPT", 18, "ecom_content", "product_detail_header_kol_opt");
        PDP_HEADER_KOL_OPT = aVScene19;
        AVScene aVScene20 = new AVScene("MALL", 19, "mall", "mall_native");
        MALL = aVScene20;
        AVScene aVScene21 = new AVScene("MALL_HEVC", 20, "mall", "mall_native_hevc");
        MALL_HEVC = aVScene21;
        AVScene[] aVSceneArr = {aVScene, aVScene2, aVScene3, aVScene4, aVScene5, aVScene6, aVScene7, aVScene8, aVScene9, aVScene10, aVScene11, aVScene12, aVScene13, aVScene14, aVScene15, aVScene16, aVScene17, aVScene18, aVScene19, aVScene20, aVScene21};
        $VALUES = aVSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aVSceneArr);
        Companion = new Companion();
    }

    public final void setSubTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTag = str;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public static AVScene valueOf(String str) {
        return (AVScene) Enum.valueOf(AVScene.class, str);
    }

    public static final class Companion {
        public final String avSceneConvert2String(AVScene avScene) {
            Intrinsics.checkNotNullParameter(avScene, "avScene");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(avScene.getTag());
            sb.append('#');
            sb.append(avScene.getSubTag());
            return StringBuilderCache.release(sb);
        }
    }

    public AVScene(String str, int i, String str2, String str3) {
        this.tag = str2;
        this.subTag = str3;
    }
}
