package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.C09D1;
import X.InterfaceC1049590dJK;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class RichEditorConfig implements Serializable {
    public transient List<InterfaceC1049590dJK> a;
    public boolean atEnable;
    public boolean audioEnable;
    public final boolean canHideAll;
    public boolean emojiEnable;
    public final boolean enableAlbumCamera;
    public boolean gifEnable;
    public boolean imageEnable;
    public boolean imageLivePhotoEnable;
    public boolean multiEnable;
    public boolean previewEnable;
    public boolean shootEnable;

    @Deprecated(message = "图评预览内流在前端拉起的情况下无法获取player以此配置做屏蔽")
    public static /* synthetic */ void getPreviewEnable$annotations() {
    }

    public final C09D1 getExtRichFunc() {
        return null;
    }

    public final void setExtRichFunc(C09D1 c09d1) {
    }

    public final boolean getAtEnable() {
        return this.atEnable;
    }

    public final boolean getAudioEnable() {
        return this.audioEnable;
    }

    public final boolean getCanHideAll() {
        return this.canHideAll;
    }

    public final List<InterfaceC1049590dJK> getCustomMultiItems() {
        return this.a;
    }

    public final boolean getEmojiEnable() {
        return this.emojiEnable;
    }

    public final boolean getEnableAlbumCamera() {
        return this.enableAlbumCamera;
    }

    public final boolean getGifEnable() {
        return this.gifEnable;
    }

    public final boolean getImageEnable() {
        return this.imageEnable;
    }

    public final boolean getImageLivePhotoEnable() {
        return this.imageLivePhotoEnable;
    }

    public final boolean getMultiEnable() {
        return this.multiEnable;
    }

    public final boolean getPreviewEnable() {
        return this.previewEnable;
    }

    public final boolean getShootEnable() {
        return this.shootEnable;
    }

    public RichEditorConfig() {
        this(false, false, false, true, false, true, true, true, true, true, null, new ArrayList(), false);
    }

    public final void setAtEnable(boolean z) {
        this.atEnable = z;
    }

    public final void setAudioEnable(boolean z) {
        this.audioEnable = z;
    }

    public final void setEmojiEnable(boolean z) {
        this.emojiEnable = z;
    }

    public final void setGifEnable(boolean z) {
        this.gifEnable = z;
    }

    public final void setImageEnable(boolean z) {
        this.imageEnable = z;
    }

    public final void setImageLivePhotoEnable(boolean z) {
        this.imageLivePhotoEnable = z;
    }

    public final void setMultiEnable(boolean z) {
        this.multiEnable = z;
    }

    public final void setPreviewEnable(boolean z) {
        this.previewEnable = z;
    }

    public final void setShootEnable(boolean z) {
        this.shootEnable = z;
    }

    public final void setCustomMultiItems(List<InterfaceC1049590dJK> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }

    public RichEditorConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, C09D1 c09d1, List<InterfaceC1049590dJK> customMultiItems, boolean z11) {
        Intrinsics.checkNotNullParameter(customMultiItems, "customMultiItems");
        this.multiEnable = z;
        this.audioEnable = z2;
        this.shootEnable = z3;
        this.imageEnable = z4;
        this.imageLivePhotoEnable = z5;
        this.atEnable = z6;
        this.emojiEnable = z7;
        this.gifEnable = z8;
        this.enableAlbumCamera = z9;
        this.previewEnable = z10;
        this.a = customMultiItems;
        this.canHideAll = z11;
    }
}
