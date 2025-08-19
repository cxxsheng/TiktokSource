package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1712290uYC;
import X.C1740710vI2;
import X.C1838840xqJ;
import X.C1865690yXc;
import X.C817760Vvn;
import X.InterfaceC559180Lph;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class RefContent extends BaseContent implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("belonging_album_id")
    public String belongingAlbumId;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public String commentContent;

    @SerializedName("comment_id")
    public String commentId;

    @SerializedName("comment_content_type")
    public Integer commentType;

    @SerializedName("cover_url")
    public IMUrlModel coverUrl;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("cover_height")
    public float height;

    @SerializedName("itemId")
    public String itemId;

    @SerializedName("media_id")
    public String mediaId;

    @SerializedName("poi_track_params")
    public ShareAwemeContent.PoiTrackParams poiTrackParams;

    @SerializedName("ref_message_id")
    public long refMegId;

    @SerializedName("ref_uid")
    public String refUid;

    @SerializedName("richTextInfos")
    public ArrayList<RichTextInfo> richTextInfos;

    @SerializedName("scene_type")
    public int sceneType;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("text")
    public String text;

    @SerializedName("content_title")
    public String title;

    @SerializedName("uid")
    public String user;

    @SerializedName("cover_width")
    public float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBelongingAlbumId() {
        return this.belongingAlbumId;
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

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final float getHeight() {
        return this.height;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final ShareAwemeContent.PoiTrackParams getPoiTrackParams() {
        return this.poiTrackParams;
    }

    public final long getRefMegId() {
        return this.refMegId;
    }

    public final String getRefUid() {
        return this.refUid;
    }

    public final ArrayList<RichTextInfo> getRichTextInfos() {
        return this.richTextInfos;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getText() {
        return this.text;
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

    public RefContent() {
        this.extra = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        String str = this.text;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (ContentParseSetting.LIZJ().LJIIIIZZ() + ContentParseSetting.LIZ());
    }

    public final boolean isMentionCommentContent() {
        if (this.sceneType == 12) {
            return true;
        }
        return false;
    }

    public final boolean isMentionRefContent() {
        if (this.sceneType == 4) {
            return true;
        }
        return false;
    }

    public final boolean isReplyInputContent() {
        if (this.sceneType == 6) {
            return true;
        }
        return false;
    }

    public final boolean isShareRefContent() {
        if (this.sceneType == 5) {
            return true;
        }
        return false;
    }

    public final boolean isSharedAlbumRefPhotoContent() {
        if (this.type == 8308) {
            return true;
        }
        return false;
    }

    public final boolean isSharedAlbumRefVideoContent() {
        if (this.type == 8309) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        return !TextUtils.isEmpty(this.text);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("text");
        sharePackageLIZ.getExtras().putString("share_text", this.title);
        return sharePackageLIZ;
    }

    public final boolean isNotes() {
        Integer intOrNull;
        String str;
        Map<String, String> map = this.extra;
        if (map != null && (str = map.get("cf_item_type")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        return PlatformAbility.LIZIZ.getMoment().LJJJJLL(intOrNull);
    }

    public final TextContent transform2TextContent() {
        TextContent textContent = new TextContent();
        textContent.setText(this.text);
        textContent.setRichTextInfos(this.richTextInfos);
        textContent.type = 700;
        textContent.prevId = this.prevId;
        textContent.rootId = this.rootId;
        return textContent;
    }

    public static final class CREATOR implements Parcelable.Creator<RefContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RefContent[] newArray(int i) {
            return new RefContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RefContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RefContent(parcel);
        }
    }

    public final void setBelongingAlbumId(String str) {
        this.belongingAlbumId = str;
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

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setMediaId(String str) {
        this.mediaId = str;
    }

    public final void setPoiTrackParams(ShareAwemeContent.PoiTrackParams poiTrackParams) {
        this.poiTrackParams = poiTrackParams;
    }

    public final void setRefMegId(long j) {
        this.refMegId = j;
    }

    public final void setRefUid(String str) {
        this.refUid = str;
    }

    public final void setRichTextInfos(ArrayList<RichTextInfo> arrayList) {
        this.richTextInfos = arrayList;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setText(String str) {
        this.text = str;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefContent(Parcel parcel) {
        Integer num;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.extra = new LinkedHashMap();
        this.user = parcel.readString();
        this.secUid = parcel.readString();
        this.refUid = parcel.readString();
        this.coverUrl = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.sceneType = parcel.readInt();
        this.text = parcel.readString();
        this.title = parcel.readString();
        if (parcel.readInt() == 1) {
            if (this.richTextInfos == null) {
                this.richTextInfos = new ArrayList<>();
            }
            ArrayList<RichTextInfo> arrayList = this.richTextInfos;
            Intrinsics.checkNotNull(arrayList);
            parcel.readTypedList(arrayList, RichTextInfo.CREATOR);
        }
        this.itemId = parcel.readString();
        this.width = parcel.readFloat();
        this.height = parcel.readFloat();
        this.poiTrackParams = (ShareAwemeContent.PoiTrackParams) parcel.readParcelable(ShareAwemeContent.PoiTrackParams.class.getClassLoader());
        this.commentId = parcel.readString();
        this.commentContent = parcel.readString();
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        if (value instanceof Integer) {
            num = (Integer) value;
        } else {
            num = null;
        }
        this.commentType = num;
        this.refMegId = parcel.readLong();
        this.mediaId = parcel.readString();
        this.belongingAlbumId = parcel.readString();
        if (this.extra == null) {
            this.extra = new LinkedHashMap();
        }
        Map<String, String> map = this.extra;
        Intrinsics.checkNotNull(map);
        parcel.readMap(map, Map.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeBaseToParcel(dest, i);
        dest.writeString(this.user);
        dest.writeString(this.secUid);
        dest.writeString(this.refUid);
        dest.writeParcelable(this.coverUrl, i);
        dest.writeInt(this.sceneType);
        dest.writeString(this.text);
        dest.writeString(this.title);
        if (this.richTextInfos == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeTypedList(this.richTextInfos);
        }
        dest.writeString(this.itemId);
        dest.writeFloat(this.width);
        dest.writeFloat(this.height);
        dest.writeParcelable(this.poiTrackParams, i);
        dest.writeString(this.commentId);
        dest.writeString(this.commentContent);
        dest.writeValue(this.commentType);
        dest.writeLong(this.refMegId);
        dest.writeString(this.mediaId);
        dest.writeString(this.belongingAlbumId);
        dest.writeMap(this.extra);
    }

    public static final class Companion {
        public static final Companion INSTANCE = new Companion();

        @JvmStatic
        public static final RefContent obtain(StoryPictureContent storyPIctureContent, String str, int i, ArrayList<RichTextInfo> arrayList) {
            Intrinsics.checkNotNullParameter(storyPIctureContent, "storyPIctureContent");
            RefContent refContent = new RefContent();
            refContent.type = 8300;
            refContent.setCoverUrl(new IMUrlModel(storyPIctureContent.url));
            refContent.setText(str);
            refContent.setRichTextInfos(arrayList);
            refContent.setSceneType(i);
            return refContent;
        }

        @JvmStatic
        public static final RefContent obtain(ShareAwemeContent shareAwemeContent, String str, int i, ArrayList<RichTextInfo> arrayList) {
            Intrinsics.checkNotNullParameter(shareAwemeContent, "shareAwemeContent");
            RefContent refContent = new RefContent();
            refContent.type = 8300;
            refContent.setText(str);
            refContent.setTitle(shareAwemeContent.title);
            refContent.setCoverUrl(shareAwemeContent.coverUrl);
            refContent.setUser(shareAwemeContent.user);
            refContent.setSceneType(i);
            refContent.setWidth(shareAwemeContent.width);
            refContent.setHeight(shareAwemeContent.height);
            refContent.setItemId(shareAwemeContent.itemId);
            refContent.setRichTextInfos(arrayList);
            refContent.setSecUid(shareAwemeContent.secUid);
            if (shareAwemeContent.getPoiTrackParams() != null) {
                refContent.setPoiTrackParams(shareAwemeContent.getPoiTrackParams());
            }
            return refContent;
        }

        @JvmStatic
        public static final RefContent copy(RefContent content, String str, int i, ArrayList<RichTextInfo> arrayList) {
            Map<String, String> mutableMap;
            Intrinsics.checkNotNullParameter(content, "content");
            RefContent refContent = new RefContent();
            refContent.type = content.type;
            refContent.setTitle(content.getTitle());
            refContent.setCoverUrl(content.getCoverUrl());
            refContent.setUser(content.getUser());
            refContent.setWidth(content.getWidth());
            refContent.setHeight(content.getHeight());
            refContent.setItemId(content.getItemId());
            refContent.setExtra(content.getExtra());
            refContent.setText(str);
            refContent.setSceneType(i);
            refContent.setRichTextInfos(arrayList);
            refContent.setCommentContent(content.getCommentContent());
            refContent.setCommentId(content.getCommentId());
            refContent.setCommentType(content.getCommentType());
            Map<String, String> extra = content.getExtra();
            if (extra != null) {
                mutableMap = MapsKt__MapsKt.toMutableMap(extra);
            } else {
                mutableMap = null;
            }
            refContent.setExtra(mutableMap);
            refContent.setPoiTrackParams(content.getPoiTrackParams());
            refContent.setRefUid(content.getRefUid());
            refContent.setRefMegId(content.getRefMegId());
            refContent.setSecUid(content.getSecUid());
            refContent.setUser(content.getUser());
            return refContent;
        }

        public final UrlModel getRefContentCover(Aweme aweme, Map<String, String> extra, ImageUrlStruct imageUrlStruct, UrlModel urlModel, int i) {
            List<String> list;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(extra, "extra");
            if (aweme.nowPostType == 1 && imageUrlStruct != null && imageUrlStruct.uri != null && (list = imageUrlStruct.urlList) != null && !list.isEmpty()) {
                UrlModel urlModel2 = new UrlModel();
                urlModel2.setUrlList(imageUrlStruct.urlList);
                urlModel2.setUri(imageUrlStruct.uri);
                urlModel2.setHeight(Integer.valueOf(imageUrlStruct.height));
                urlModel2.setWidth(Integer.valueOf(imageUrlStruct.width));
                return urlModel2;
            }
            return urlModel;
        }

        @JvmStatic
        public static final RefContent obtain(Aweme aweme, String str, int i, ArrayList<RichTextInfo> arrayList, int i2) {
            UrlModel cover;
            ImageUrlStruct imageUrlStruct;
            String uid;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            RefContent refContent = new RefContent();
            AhaUtil.Companion.getClass();
            int iLIZ = C1865690yXc.LIZ(168.0f);
            refContent.type = i2;
            refContent.setText(str);
            refContent.setTitle(aweme.getDesc());
            Video video = aweme.getVideo();
            String secUid = null;
            if (video != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            NowPostInfo nowPostInfo = aweme.nowPostInfo;
            if (nowPostInfo != null) {
                imageUrlStruct = nowPostInfo.imageCompositeEnlargeFront;
            } else {
                imageUrlStruct = null;
            }
            Map<String, String> extra = refContent.getExtra();
            if (extra == null) {
                extra = new LinkedHashMap<>();
                refContent.setExtra(extra);
            }
            UrlModel refContentCover = INSTANCE.getRefContentCover(aweme, extra, imageUrlStruct, cover, iLIZ);
            if (aweme.nowPostType == 1) {
                if (refContent.getExtra() == null) {
                    refContent.setExtra(new LinkedHashMap());
                }
                Map<String, String> extra2 = refContent.getExtra();
                if (extra2 != null) {
                    extra2.put("now_post_type", String.valueOf(aweme.nowPostType));
                }
            }
            if (PlatformAbility.LIZIZ.getMoment().LJJJJLL(Integer.valueOf(aweme.cfItemType))) {
                if (refContent.getExtra() == null) {
                    refContent.setExtra(new LinkedHashMap());
                }
                Map<String, String> extra3 = refContent.getExtra();
                if (extra3 != null) {
                    extra3.put("cf_item_type", String.valueOf(aweme.cfItemType));
                }
            }
            refContent.setCoverUrl(new IMUrlModel(refContentCover));
            User author = aweme.getAuthor();
            if (author == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            refContent.setUser(uid);
            refContent.setSceneType(i);
            if (refContentCover != null) {
                refContent.setWidth(refContentCover.getWidth().intValue());
                refContent.setHeight(refContentCover.getHeight().intValue());
            }
            refContent.setItemId(aweme.getAid());
            refContent.setRichTextInfos(arrayList);
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                secUid = author2.getSecUid();
            }
            refContent.setSecUid(secUid);
            return refContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String str2;
        String msgHint;
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (C1712290uYC.LIZ(this, Long.valueOf(this.createdAt)) && z) {
            String msgHint2 = contextLIZJ.getString(R.string.__res_0x7f114483);
            this.msgHint = msgHint2;
            Intrinsics.checkNotNullExpressionValue(msgHint2, "msgHint");
            return msgHint2;
        }
        if (getType() == 702) {
            if (z) {
                msgHint = contextLIZJ.getString(R.string.__res_0x7f1112d7);
            } else {
                msgHint = contextLIZJ.getString(R.string.__res_0x7f1112dd);
            }
            this.msgHint = msgHint;
            Intrinsics.checkNotNullExpressionValue(msgHint, "msgHint");
            return msgHint;
        }
        if (isMentionRefContent()) {
            if (z) {
                str2 = "你";
            } else {
                str2 = "对方";
            }
            this.text = getMsgHint();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("在评论中提到了");
            sb.append(str2);
            sb.append((char) 65306);
            sb.append(getMsgHint());
            return StringBuilderCache.release(sb);
        }
        String conversationId = null;
        if (isSharedAlbumRefVideoContent()) {
            InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
            if (message != null) {
                conversationId = message.getConversationId();
            }
            if (interfaceC559180LphLIZ.LJII(conversationId)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C817760Vvn.LJFF(R.string.__res_0x7f1140c6));
                sb2.append((char) 65306);
                sb2.append(this.text);
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C817760Vvn.LJFF(R.string.__res_0x7f114aa5));
            sb3.append((char) 65306);
            sb3.append(this.text);
            return StringBuilderCache.release(sb3);
        }
        if (isSharedAlbumRefPhotoContent()) {
            InterfaceC559180Lph interfaceC559180LphLIZ2 = C1838840xqJ.LIZIZ.LIZ();
            if (message != null) {
                conversationId = message.getConversationId();
            }
            if (interfaceC559180LphLIZ2.LJII(conversationId)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(C817760Vvn.LJFF(R.string.__res_0x7f1140c5));
                sb4.append((char) 65306);
                sb4.append(this.text);
                return StringBuilderCache.release(sb4);
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(C817760Vvn.LJFF(R.string.__res_0x7f114aa4));
            sb5.append((char) 65306);
            sb5.append(this.text);
            return StringBuilderCache.release(sb5);
        }
        String strWrapMsgHint = super.wrapMsgHint(z, z2, str, i, message);
        Intrinsics.checkNotNullExpressionValue(strWrapMsgHint, "wrapMsgHint(...)");
        return strWrapMsgHint;
    }
}
