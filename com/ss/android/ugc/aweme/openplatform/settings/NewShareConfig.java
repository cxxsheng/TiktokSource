package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes5.dex */
public final class NewShareConfig {

    @SerializedName("file_provider_check_permission_list")
    public final List<String> fileProviderCheckPermissionList;

    @SerializedName("open")
    public final int open;

    @SerializedName("quick_flash_location_open")
    public final int quickFlashLocationOpen;

    @SerializedName("sticker")
    public final StickerConfig stickerConfig;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final TitleConfig titleConfig;

    public final List<String> getFileProviderCheckPermissionList() {
        return this.fileProviderCheckPermissionList;
    }

    public final int getOpen() {
        return this.open;
    }

    public final int getQuickFlashLocationOpen() {
        return this.quickFlashLocationOpen;
    }

    public final StickerConfig getStickerConfig() {
        return this.stickerConfig;
    }

    public final TitleConfig getTitleConfig() {
        return this.titleConfig;
    }

    public NewShareConfig() {
        this(1, new StickerConfig(1, 1, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("1231970", "945714", "949088", "949086", "949087", "949085", "943416", "934324", "934322", "934326", "945708", "945710", "945712"), 1, 20, 0), new TitleConfig(1, 1000, 1, 1), new ArrayList(), 0);
    }

    public NewShareConfig(int i, StickerConfig stickerConfig, TitleConfig titleConfig, List<String> list, int i2) {
        this.open = i;
        this.stickerConfig = stickerConfig;
        this.titleConfig = titleConfig;
        this.fileProviderCheckPermissionList = list;
        this.quickFlashLocationOpen = i2;
    }
}
