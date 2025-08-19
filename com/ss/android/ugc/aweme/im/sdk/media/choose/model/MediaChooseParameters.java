package com.ss.android.ugc.aweme.im.sdk.media.choose.model;

import X.C560790LsI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGifLimitSetting;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaChooseParameters implements Serializable {
    public static final C560790LsI Companion = new Object() { // from class: X.0LsI
    };
    public static final MediaChooseParameters DEFAULT;
    public final int chooseType;
    public boolean editEntranceOnBottomBar;
    public Map<String, String> extraParams;
    public String fromConversationId;
    public ImConversationParam imConversationParam;
    public boolean sendRaw;
    public long startClickTime;
    public boolean supportAlbumAddExchange;
    public boolean supportOnceView;
    public boolean supportMultiSelect = true;
    public ArrayList<MediaModel> selectedList = new ArrayList<>();
    public int scene = 3;
    public int maxSelectCnt = UserPublishActiveness.INVALID_VALUE;
    public boolean supportVideo = true;
    public boolean supportEdit = true;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.chooseType)};
    }

    public final MediaChooseParameters copy(int i) {
        return new MediaChooseParameters(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaChooseParameters) {
            return CheckNpe.checkEqual(((MediaChooseParameters) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MediaChooseParameters:%s", LIZ());
    }

    public final int getChooseType() {
        return this.chooseType;
    }

    public final boolean getEditEntranceOnBottomBar() {
        return this.editEntranceOnBottomBar;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final String getFromConversationId() {
        return this.fromConversationId;
    }

    public final ImConversationParam getImConversationParam() {
        return this.imConversationParam;
    }

    public final int getMaxSelectCnt() {
        return this.maxSelectCnt;
    }

    public final int getScene() {
        return this.scene;
    }

    public final ArrayList<MediaModel> getSelectedList() {
        return this.selectedList;
    }

    public final boolean getSendRaw() {
        return this.sendRaw;
    }

    public final long getStartClickTime() {
        return this.startClickTime;
    }

    public final boolean getSupportAlbumAddExchange() {
        return this.supportAlbumAddExchange;
    }

    public final boolean getSupportEdit() {
        return this.supportEdit;
    }

    public final boolean getSupportMultiSelect() {
        return this.supportMultiSelect;
    }

    public final boolean getSupportOnceView() {
        return this.supportOnceView;
    }

    public final boolean getSupportVideo() {
        return this.supportVideo;
    }

    public static final MediaChooseParameters getDEFAULT() {
        Companion.getClass();
        return DEFAULT;
    }

    public final boolean isSupportVideo() {
        return containsType(16);
    }

    public final boolean supportGif() {
        return containsType(256);
    }

    public final boolean isImDefaultScene() {
        if (this.scene == 3) {
            return true;
        }
        return false;
    }

    public final boolean isSupportImageOrGif() {
        return containsType(1) | supportGif();
    }

    public final boolean isImageOnly() {
        if (containsType(1) && !containsType(256)) {
            return true;
        }
        return false;
    }

    public final boolean isImageOrGif() {
        if (containsType(1) && supportGif() && !containsType(16)) {
            return true;
        }
        return false;
    }

    public final boolean isImageVideoGifMix() {
        if (containsType(1) && containsType(16) && containsType(256)) {
            return true;
        }
        return false;
    }

    public final boolean isImageVideoMix() {
        if (containsType(1) && containsType(16) && !containsType(256)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0LsI] */
    static {
        MediaChooseParameters mediaChooseParameters;
        if (ImGifLimitSetting.LIZ().LIZ()) {
            mediaChooseParameters = new MediaChooseParameters(273);
        } else {
            mediaChooseParameters = new MediaChooseParameters(17);
        }
        DEFAULT = mediaChooseParameters;
    }

    public final void setEditEntranceOnBottomBar(boolean z) {
        this.editEntranceOnBottomBar = z;
    }

    public final void setExtraParams(Map<String, String> map) {
        this.extraParams = map;
    }

    public final void setFromConversationId(String str) {
        this.fromConversationId = str;
    }

    public final void setImConversationParam(ImConversationParam imConversationParam) {
        this.imConversationParam = imConversationParam;
    }

    public final void setMaxSelectCnt(int i) {
        this.maxSelectCnt = i;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setSendRaw(boolean z) {
        this.sendRaw = z;
    }

    public final void setStartClickTime(long j) {
        this.startClickTime = j;
    }

    public final void setSupportAlbumAddExchange(boolean z) {
        this.supportAlbumAddExchange = z;
    }

    public final void setSupportEdit(boolean z) {
        this.supportEdit = z;
    }

    public final void setSupportMultiSelect(boolean z) {
        this.supportMultiSelect = z;
    }

    public final void setSupportOnceView(boolean z) {
        this.supportOnceView = z;
    }

    public final void setSupportVideo(boolean z) {
        this.supportVideo = z;
    }

    public final void setSelectedList(ArrayList<MediaModel> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.selectedList = arrayList;
    }

    public final boolean containsType(int i) {
        if ((i & this.chooseType) != 0) {
            return true;
        }
        return false;
    }

    public MediaChooseParameters(int i) {
        this.chooseType = i;
    }

    public final String getExtraParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> map = this.extraParams;
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    public final void addExtraParam(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map linkedHashMap = this.extraParams;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            this.extraParams = linkedHashMap;
        }
        linkedHashMap.put(key, value);
    }
}
