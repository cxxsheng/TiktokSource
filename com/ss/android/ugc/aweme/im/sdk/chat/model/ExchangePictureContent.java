package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0IF4;
import X.C1744560vOF;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExchangePictureContent extends StoryPictureContent {
    public static final Companion Companion = new Companion();

    public Object clone() {
        return super.clone();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent copyWithoutRef() {
        ExchangePictureContent exchangePictureContent = new ExchangePictureContent();
        exchangePictureContent.setMd5(this.md5);
        exchangePictureContent.setFromGallery(this.fromGallery);
        exchangePictureContent.setCheckTexts(this.checkTexts);
        exchangePictureContent.setPicturePath(this.picturePath);
        exchangePictureContent.setHeight(this.height);
        exchangePictureContent.setWidth(this.width);
        exchangePictureContent.setCheckPics(this.checkPics);
        exchangePictureContent.setCompressPath(this.compressPath);
        exchangePictureContent.setClientKey(this.clientKey);
        exchangePictureContent.setMassMsg(this.massMsg);
        exchangePictureContent.setEncodeTime(this.encodeTime);
        exchangePictureContent.setItemId(this.itemId);
        exchangePictureContent.setOnceView(isOnceView());
        exchangePictureContent.isChangeView = this.isChangeView;
        exchangePictureContent.setPackageName(this.packageName);
        exchangePictureContent.setSendRaw(this.sendRaw);
        exchangePictureContent.setAigc(this.isAigc);
        exchangePictureContent.setSourceIcon(this.sourceIcon);
        exchangePictureContent.setSourceTitle(this.sourceTitle);
        exchangePictureContent.setUrl(this.url);
        exchangePictureContent.setType(this.type);
        exchangePictureContent.setSystem(this.extContent);
        exchangePictureContent.setCreatedAt(this.createdAt);
        exchangePictureContent.isCard = this.isCard;
        exchangePictureContent.rootId = this.rootId;
        exchangePictureContent.prevId = this.prevId;
        if (C1744560vOF.LIZ()) {
            exchangePictureContent.isLongPic = this.isLongPic;
        }
        return exchangePictureContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message != null && message.getMsgType() == 111) {
            this.isChangeView = true;
        }
        super.fillContent(message);
        return this;
    }

    public static final class Companion {
        public final StoryPictureContent fromSharePackage(SharePackage sharePackage) {
            String uri;
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            if (!(serializable instanceof UrlModel) || (urlModel = (UrlModel) serializable) == null || (uri = urlModel.getUri()) == null) {
                uri = "";
            }
            StoryPictureContent storyPictureContent = new StoryPictureContent();
            storyPictureContent.setMd5(C0IF4.LIZIZ(uri));
            storyPictureContent.setFromGallery(0);
            storyPictureContent.setPicturePath(uri);
            storyPictureContent.setMassMsg(0);
            storyPictureContent.isChangeView = true;
            storyPictureContent.setCreateType(0);
            storyPictureContent.type = 11100;
            return storyPictureContent;
        }
    }
}
