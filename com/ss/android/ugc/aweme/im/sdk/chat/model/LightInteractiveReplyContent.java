package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1737140vCH;
import X.C1748690vUu;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMLightInteractionMsgQuoteDescSetting;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class LightInteractiveReplyContent extends BaseContent implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public String commentContent;

    @SerializedName("comment_id")
    public String commentId;

    @SerializedName("comment_content_type")
    public Integer commentType;

    @SerializedName("cover_url")
    public IMUrlModel coverUrl;

    @SerializedName("cover_height")
    public float height;

    @SerializedName("itemId")
    public String itemId;

    @SerializedName("push_internal_object_title")
    public String pushInternal;

    @SerializedName("push_internal_object_title_v2")
    public String pushInternalObjectTitleV2;

    @SerializedName("ref_type")
    public Integer refType;

    @SerializedName("scene_type")
    public int sceneType;

    @SerializedName("subject_title")
    public String subjectTitle;

    @SerializedName("subject_title_v2")
    public String subjectTitleV2;

    @SerializedName("content_title")
    public String title;

    @SerializedName("uid")
    public String user;

    @SerializedName("cover_width")
    public float width;

    @SerializedName("without_panel")
    public Integer withoutPanel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getCommentContent() {
        return this.commentContent;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final Integer getCommentType() {
        return this.commentType;
    }

    public final IMUrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final float getHeight() {
        return this.height;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getPushInternal() {
        return this.pushInternal;
    }

    public final Integer getRefType() {
        return this.refType;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final String getSubjectTitle() {
        return this.subjectTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUser() {
        return this.user;
    }

    public final float getWidth() {
        return this.width;
    }

    public final Integer getWithoutPanel() {
        return this.withoutPanel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (ContentParseSetting.LIZJ().LJI() + ContentParseSetting.LIZ());
    }

    public LightInteractiveReplyContent() {
        this.pushInternal = "";
        this.subjectTitle = "";
        this.pushInternalObjectTitleV2 = "";
        this.subjectTitleV2 = "";
        this.withoutPanel = 0;
    }

    public final boolean isCloseFriend() {
        Integer num = this.refType;
        if (num == null || num.intValue() != 5) {
            Integer num2 = this.refType;
            if (num2 != null && num2.intValue() == 6) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean isCommentReply() {
        int i = this.type;
        if (i == 11401 || (i == 11402 && this.sceneType == 1)) {
            return true;
        }
        return false;
    }

    public final boolean isPic() {
        Integer num = this.refType;
        if (num == null || num.intValue() != 7) {
            Integer num2 = this.refType;
            if (num2 == null || num2.intValue() != 5) {
                Integer num3 = this.refType;
                if (num3 != null && num3.intValue() == 3) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static final class CREATOR implements Parcelable.Creator<LightInteractiveReplyContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LightInteractiveReplyContent[] newArray(int i) {
            return new LightInteractiveReplyContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LightInteractiveReplyContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LightInteractiveReplyContent(parcel);
        }
    }

    public final void setCommentContent(String str) {
        this.commentContent = str;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setCommentType(Integer num) {
        this.commentType = num;
    }

    public final void setCoverUrl(IMUrlModel iMUrlModel) {
        this.coverUrl = iMUrlModel;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setPushInternal(String str) {
        this.pushInternal = str;
    }

    public final void setRefType(Integer num) {
        this.refType = num;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }

    public final void setSubjectTitle(String str) {
        this.subjectTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUser(String str) {
        this.user = str;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final void setWithoutPanel(Integer num) {
        this.withoutPanel = num;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = new IMUrlModel(urlModel);
    }

    public static final class Companion {
        public static final Companion INSTANCE = new Companion();

        public final String getLightInteractiveReplyRecommendText(LightInteractiveReplyContent lightInteractiveReplyContent) {
            Intrinsics.checkNotNullParameter(lightInteractiveReplyContent, "<this>");
            return lightInteractiveReplyContent.getSceneDes(11403);
        }

        public final boolean isLightInteractiveReplyRecommend(LightInteractiveReplyContent lightInteractiveReplyContent) {
            Intrinsics.checkNotNullParameter(lightInteractiveReplyContent, "<this>");
            if (lightInteractiveReplyContent.type == 11403) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public static final LightInteractiveReplyContent obtain(LightInteractiveReplyParams lightInteractiveReplyParams, BaseInteractionMessageConf config) {
            Aweme aweme;
            float fIntValue;
            UrlModel cover;
            Integer width;
            UrlModel cover2;
            Integer height;
            float width2;
            ImageInfo imageInfo;
            ImageInfo imageInfo2;
            ImageInfo imageInfo3;
            int i;
            ImageUrlStruct imageUrlStruct;
            List<String> list;
            int iValueOf;
            int iValueOf2;
            float f;
            int i2;
            Integer commentType;
            Intrinsics.checkNotNullParameter(config, "config");
            UrlModel cover3 = null;
            String str = null;
            labelThumb = null;
            UrlModel labelThumb = null;
            if (lightInteractiveReplyParams == null || (aweme = lightInteractiveReplyParams.getAweme()) == null) {
                return null;
            }
            LightInteractiveReplyContent lightInteractiveReplyContent = new LightInteractiveReplyContent();
            lightInteractiveReplyContent.setItemId(aweme.getAid());
            lightInteractiveReplyContent.setUser(aweme.getAuthorUid());
            lightInteractiveReplyContent.setTitle(aweme.getDesc());
            lightInteractiveReplyContent.setSceneType(lightInteractiveReplyParams.getFromType());
            lightInteractiveReplyContent.setWithoutPanel(Integer.valueOf(lightInteractiveReplyParams.getWithoutPanel()));
            Comment comment = lightInteractiveReplyParams.getComment();
            if (comment != null) {
                lightInteractiveReplyContent.setCommentContent(comment.getText());
                lightInteractiveReplyContent.setCommentId(comment.getCid());
                if (comment.getAliasAweme() != null) {
                    i2 = 4;
                } else if (comment.getEmoji() != null) {
                    i2 = 3;
                } else if (C1748690vUu.LIZIZ(comment.getImageList())) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                lightInteractiveReplyContent.setCommentType(i2);
                String commentContent = lightInteractiveReplyContent.getCommentContent();
                if ((commentContent == null || commentContent.length() == 0) && (commentType = lightInteractiveReplyContent.getCommentType()) != null && commentType.intValue() == 1) {
                    lightInteractiveReplyContent.setCommentId(null);
                }
            }
            float fIntValue2 = 0.0f;
            if (C1737140vCH.LIZ(aweme)) {
                List<ImageUrlStruct> list2 = aweme.images;
                if (list2 != null) {
                    imageUrlStruct = list2.get(0);
                } else {
                    imageUrlStruct = null;
                }
                IMUrlModel iMUrlModel = new IMUrlModel((UrlModel) null);
                if (imageUrlStruct != null) {
                    list = imageUrlStruct.urlList;
                } else {
                    list = null;
                }
                iMUrlModel.setUrlList(list);
                if (imageUrlStruct != null) {
                    str = imageUrlStruct.uri;
                }
                iMUrlModel.setUri(str);
                if (imageUrlStruct != null) {
                    iValueOf = Integer.valueOf(imageUrlStruct.height);
                } else {
                    iValueOf = 0;
                }
                iMUrlModel.setHeight(iValueOf);
                if (imageUrlStruct != null) {
                    iValueOf2 = Integer.valueOf(imageUrlStruct.width);
                } else {
                    iValueOf2 = 0;
                }
                iMUrlModel.setWidth(iValueOf2);
                lightInteractiveReplyContent.setCoverUrl(iMUrlModel);
                if (imageUrlStruct != null) {
                    f = imageUrlStruct.width;
                } else {
                    f = 0.0f;
                }
                lightInteractiveReplyContent.setWidth(f);
                if (imageUrlStruct != null) {
                    fIntValue2 = imageUrlStruct.height;
                }
                lightInteractiveReplyContent.setHeight(fIntValue2);
            } else if (aweme.isImage()) {
                List<ImageInfo> imageInfos = aweme.getImageInfos();
                if (imageInfos != null && (imageInfo3 = imageInfos.get(0)) != null) {
                    labelThumb = imageInfo3.getLabelThumb();
                }
                lightInteractiveReplyContent.setCoverUrl(labelThumb);
                List<ImageInfo> imageInfos2 = aweme.getImageInfos();
                if (imageInfos2 != null && (imageInfo2 = imageInfos2.get(0)) != null) {
                    width2 = imageInfo2.getWidth();
                } else {
                    width2 = 0.0f;
                }
                lightInteractiveReplyContent.setWidth(width2);
                List<ImageInfo> imageInfos3 = aweme.getImageInfos();
                if (imageInfos3 != null && (imageInfo = imageInfos3.get(0)) != null) {
                    fIntValue2 = imageInfo.getHeight();
                }
                lightInteractiveReplyContent.setHeight(fIntValue2);
            } else {
                Video video = aweme.getVideo();
                if (video != null) {
                    cover3 = video.getCover();
                }
                lightInteractiveReplyContent.setCoverUrl(cover3);
                Video video2 = aweme.getVideo();
                if (video2 != null && (cover2 = video2.getCover()) != null && (height = cover2.getHeight()) != null) {
                    fIntValue = height.intValue();
                } else {
                    fIntValue = 0.0f;
                }
                lightInteractiveReplyContent.setHeight(fIntValue);
                Video video3 = aweme.getVideo();
                if (video3 != null && (cover = video3.getCover()) != null && (width = cover.getWidth()) != null) {
                    fIntValue2 = width.intValue();
                }
                lightInteractiveReplyContent.setWidth(fIntValue2);
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getMoment().LJ(aweme)) {
                i = 5;
            } else if (platformAbility.getMoment().LJIILLIIL(aweme)) {
                i = 6;
            } else if (aweme.getAwemeType() == 68) {
                i = 7;
            } else {
                i = 2;
            }
            lightInteractiveReplyContent.setRefType(i);
            int i3 = 11400;
            switch (lightInteractiveReplyParams.getShareType()) {
                case 1:
                    i3 = 11401;
                    break;
                case 2:
                    i3 = 11402;
                    break;
                case 3:
                    i3 = 11404;
                    break;
                case 4:
                    i3 = 11403;
                    break;
                case 5:
                    i3 = 11405;
                    break;
                case 6:
                    i3 = 11406;
                    break;
            }
            lightInteractiveReplyContent.type = i3;
            String strLJIILJJIL = config.LJIILJJIL();
            if (strLJIILJJIL != null) {
                lightInteractiveReplyContent.setSubjectTitle(StringsKt__StringsJVMKt.replace$default(strLJIILJJIL, "{1}", lightInteractiveReplyContent.getSceneDes(lightInteractiveReplyContent.type), false, 4, (Object) null));
            }
            String strLIZJ = config.LIZJ();
            if (strLIZJ != null) {
                lightInteractiveReplyContent.setPushInternal(StringsKt__StringsJVMKt.replace$default(strLIZJ, "{1}", lightInteractiveReplyContent.getSceneDes(lightInteractiveReplyContent.type), false, 4, (Object) null));
            }
            if (INSTANCE.isLightInteractiveReplyRecommend(lightInteractiveReplyContent)) {
                String strLJIILJJIL2 = config.LJIILJJIL();
                if (strLJIILJJIL2 != null) {
                    lightInteractiveReplyContent.subjectTitleV2 = strLJIILJJIL2;
                }
                String strLIZJ2 = config.LIZJ();
                if (strLIZJ2 != null) {
                    lightInteractiveReplyContent.pushInternalObjectTitleV2 = strLIZJ2;
                }
            }
            return lightInteractiveReplyContent;
        }

        @JvmStatic
        public static final RefContent generateRefContent(LightInteractiveReplyContent lightReplyContent, String str, int i, ArrayList<RichTextInfo> arrayList) {
            Intrinsics.checkNotNullParameter(lightReplyContent, "lightReplyContent");
            RefContent refContent = new RefContent();
            refContent.type = 8300;
            refContent.setText(str);
            refContent.setTitle(lightReplyContent.getTitle());
            refContent.setCoverUrl(lightReplyContent.getCoverUrl());
            refContent.setUser(lightReplyContent.getUser());
            refContent.setSceneType(i);
            refContent.setWidth(lightReplyContent.getWidth());
            refContent.setHeight(lightReplyContent.getHeight());
            refContent.setItemId(lightReplyContent.getItemId());
            refContent.setRichTextInfos(arrayList);
            return refContent;
        }
    }

    public final String getSceneDes(int i) {
        Map<String, String> map = IMLightInteractionMsgQuoteDescSetting.LIZ;
        String str = (String) ((Map) IMLightInteractionMsgQuoteDescSetting.LIZIZ.getValue()).get(String.valueOf(i));
        if (str == null) {
            return "点赞";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightInteractiveReplyContent(Parcel parcel) {
        Integer num;
        Integer num2;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.pushInternal = "";
        this.subjectTitle = "";
        this.pushInternalObjectTitleV2 = "";
        this.subjectTitleV2 = "";
        this.withoutPanel = 0;
        this.user = parcel.readString();
        this.coverUrl = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.width = parcel.readFloat();
        this.height = parcel.readFloat();
        this.itemId = parcel.readString();
        this.sceneType = parcel.readInt();
        this.commentId = parcel.readString();
        this.commentContent = parcel.readString();
        Class cls = Integer.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        if (value instanceof Integer) {
            num = (Integer) value;
        } else {
            num = null;
        }
        this.commentType = num;
        Object value2 = parcel.readValue(cls.getClassLoader());
        if (value2 instanceof Integer) {
            num2 = (Integer) value2;
        } else {
            num2 = null;
        }
        this.refType = num2;
        this.pushInternal = parcel.readString();
        this.pushInternalObjectTitleV2 = parcel.readString();
        this.subjectTitle = parcel.readString();
        this.subjectTitleV2 = parcel.readString();
        this.title = parcel.readString();
        Object value3 = parcel.readValue(cls.getClassLoader());
        this.withoutPanel = value3 instanceof Integer ? (Integer) value3 : null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeBaseToParcel(dest, i);
        dest.writeString(this.user);
        dest.writeParcelable(this.coverUrl, i);
        dest.writeFloat(this.width);
        dest.writeFloat(this.height);
        dest.writeString(this.itemId);
        dest.writeInt(this.sceneType);
        dest.writeString(this.commentId);
        dest.writeString(this.commentContent);
        dest.writeValue(this.commentType);
        dest.writeValue(this.refType);
        dest.writeString(getPushInternal());
        dest.writeString(this.pushInternalObjectTitleV2);
        dest.writeString(getSubjectTitle());
        dest.writeString(this.subjectTitleV2);
        dest.writeString(this.title);
        dest.writeValue(this.withoutPanel);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String subjectTitle;
        if (z) {
            subjectTitle = getPushInternal();
            if (subjectTitle == null) {
                return "";
            }
        } else {
            subjectTitle = getSubjectTitle();
            if (subjectTitle == null) {
                return "";
            }
        }
        return subjectTitle;
    }
}
