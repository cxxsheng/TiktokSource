package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesThemeVideoServerInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("material_id_list")
    public List<String> assetIDs;

    @SerializedName("id")
    public String id;

    @SerializedName("music_id")
    public String musicID;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("tag_id")
    public String tagID;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public static final class Companion {
    }

    public final List<String> getAssetIDs() {
        return this.assetIDs;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMusicID() {
        return this.musicID;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTagID() {
        return this.tagID;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode;
        List<String> list = this.assetIDs;
        int iHashCode2 = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            iHashCode = 0;
            while (it.hasNext()) {
                iHashCode = (iHashCode * 31) + ((String) it.next()).hashCode();
            }
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.id;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setAssetIDs(List<String> list) {
        this.assetIDs = list;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMusicID(String str) {
        this.musicID = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTagID(String str) {
        this.tagID = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean assetsEquals(java.util.List<java.lang.String> r8) {
        /*
            r7 = this;
            java.util.List<java.lang.String> r2 = r7.assetIDs
            r6 = 1
            r5 = 0
            if (r8 == 0) goto Lc
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L16
        Lc:
            if (r2 == 0) goto L55
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L55
            if (r8 == 0) goto L54
        L16:
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L54
            if (r2 == 0) goto L53
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L53
            int r1 = r2.size()
            int r0 = r8.size()
            if (r1 == r0) goto L2f
            return r5
        L2f:
            java.util.Iterator r4 = r2.iterator()
            r3 = 0
        L34:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r2 = r4.next()
            int r1 = r3 + 1
            if (r3 >= 0) goto L45
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L45:
            java.lang.Object r0 = r8.get(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L50
            return r5
        L50:
            r3 = r1
            goto L34
        L52:
            return r6
        L53:
            return r5
        L54:
            return r5
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo.assetsEquals(java.util.List):boolean");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MemoriesThemeVideoServerInfo)) {
            return false;
        }
        MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo = (MemoriesThemeVideoServerInfo) obj;
        if (!stringEquals(this.id, memoriesThemeVideoServerInfo.id) || !stringEquals(this.title, memoriesThemeVideoServerInfo.title) || !stringEquals(this.subTitle, memoriesThemeVideoServerInfo.subTitle) || !assetsEquals(memoriesThemeVideoServerInfo.assetIDs) || !stringEquals(this.tagID, memoriesThemeVideoServerInfo.tagID) || !stringEquals(this.musicID, memoriesThemeVideoServerInfo.musicID)) {
            return false;
        }
        return true;
    }

    private final boolean stringEquals(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }
}
