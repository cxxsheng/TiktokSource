package com.ss.android.ugc.aweme.imgtemplate;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class ImageTemplateActivityResult implements Serializable {

    public static final class ChangeTemplate extends ImageTemplateActivityResult {
        public final String editDataPath;
        public final String imageTemplateId;
        public final String mediaId;
        public final String originImgPath;
        public final String outputImgPath;

        public final String getEditDataPath() {
            return this.editDataPath;
        }

        public final String getImageTemplateId() {
            return this.imageTemplateId;
        }

        public final String getMediaId() {
            return this.mediaId;
        }

        public final String getOriginImgPath() {
            return this.originImgPath;
        }

        public final String getOutputImgPath() {
            return this.outputImgPath;
        }

        public ChangeTemplate(String imageTemplateId, String mediaId, String originImgPath, String outputImgPath, String editDataPath) {
            Intrinsics.checkNotNullParameter(imageTemplateId, "imageTemplateId");
            Intrinsics.checkNotNullParameter(mediaId, "mediaId");
            Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
            Intrinsics.checkNotNullParameter(outputImgPath, "outputImgPath");
            Intrinsics.checkNotNullParameter(editDataPath, "editDataPath");
            this.imageTemplateId = imageTemplateId;
            this.mediaId = mediaId;
            this.originImgPath = originImgPath;
            this.outputImgPath = outputImgPath;
            this.editDataPath = editDataPath;
        }
    }

    public static final class ClearTemplate extends ImageTemplateActivityResult {
        public final String originImgPath;

        public final String getOriginImgPath() {
            return this.originImgPath;
        }

        public ClearTemplate(String originImgPath) {
            Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
            this.originImgPath = originImgPath;
        }
    }
}
