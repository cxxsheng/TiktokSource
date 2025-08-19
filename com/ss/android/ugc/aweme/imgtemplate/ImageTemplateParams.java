package com.ss.android.ugc.aweme.imgtemplate;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageTemplateParams implements Serializable {
    public final boolean defaultIsShow;
    public final ExtraData extraData;
    public ImageEditBean imageEditBean;
    public String imgTemplateId;
    public String mediaId;
    public String originImgPath;
    public int originalHeight;
    public int originalWidth;
    public final String outputDir;
    public String prevEditDataPath;
    public final ImageTemplateScene scene;

    public final boolean getDefaultIsShow() {
        return this.defaultIsShow;
    }

    public final ExtraData getExtraData() {
        return this.extraData;
    }

    public final ImageEditBean getImageEditBean() {
        return this.imageEditBean;
    }

    public final String getImgTemplateId() {
        return this.imgTemplateId;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getOriginImgPath() {
        return this.originImgPath;
    }

    public final int getOriginalHeight() {
        return this.originalHeight;
    }

    public final int getOriginalWidth() {
        return this.originalWidth;
    }

    public final String getOutputDir() {
        return this.outputDir;
    }

    public final String getPrevEditDataPath() {
        return this.prevEditDataPath;
    }

    public final ImageTemplateScene getScene() {
        return this.scene;
    }

    public final boolean isValid() {
        if (!TextUtils.isEmpty(this.originImgPath)) {
            String str = this.imgTemplateId;
            if (str == null || !TextUtils.isEmpty(str)) {
                String str2 = this.mediaId;
                if (str2 == null || !TextUtils.isEmpty(str2)) {
                    String str3 = this.prevEditDataPath;
                    if ((str3 == null || !TextUtils.isEmpty(str3)) && !TextUtils.isEmpty(this.outputDir)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void setImageEditBean(ImageEditBean imageEditBean) {
        this.imageEditBean = imageEditBean;
    }

    public final void setImgTemplateId(String str) {
        this.imgTemplateId = str;
    }

    public final void setMediaId(String str) {
        this.mediaId = str;
    }

    public final void setOriginalHeight(int i) {
        this.originalHeight = i;
    }

    public final void setOriginalWidth(int i) {
        this.originalWidth = i;
    }

    public final void setPrevEditDataPath(String str) {
        this.prevEditDataPath = str;
    }

    public final void setOriginImgPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originImgPath = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageTemplateParams(String originImgPath, String str, String outputDir, ExtraData extraData, ImageTemplateScene scene) {
        this(originImgPath, str, null, null, outputDir, extraData, scene, true, null);
        Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageTemplateParams(String originImgPath, String outputDir, ExtraData extraData, ImageTemplateScene scene, boolean z, ImageEditBean imageEditBean) {
        this(originImgPath, null, null, null, outputDir, extraData, scene, z, imageEditBean);
        Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    public ImageTemplateParams(String originImgPath, String str, String str2, String str3, String outputDir, ExtraData extraData, ImageTemplateScene scene, boolean z, ImageEditBean imageEditBean) {
        Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.originImgPath = originImgPath;
        this.imgTemplateId = str;
        this.mediaId = str2;
        this.prevEditDataPath = str3;
        this.outputDir = outputDir;
        this.extraData = extraData;
        this.scene = scene;
        this.defaultIsShow = z;
        this.imageEditBean = imageEditBean;
        this.originalWidth = -1;
        this.originalHeight = -1;
    }
}
