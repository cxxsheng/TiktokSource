package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C1GEZ;
import X.InterfaceC1626680sK7;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ProtoMessage("webcast.im.PrizeNoticeMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PrizeNoticeMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IPrizeNoticeMessage>, IPrizeNoticeMessage, Comparable<PrizeNoticeMessage> {

    @SerializedName("asset_id")
    public long assetId;

    @IgnoreProtoFieldCheck
    public String assetPath;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("image_info")
    public ImageInfo imageInfo;

    @SerializedName("landscape_bg_img")
    public ImageModel landscapeBgImg;

    @SerializedName("landscape_content")
    public String landscapeContent;

    @SerializedName("play_priority")
    public long playPriority;

    @SerializedName("scene_context_id")
    public int sceneContextId;
    public final transient FlexModelDelegate<IPrizeNoticeMessage> delegate = new FlexModelDelegate<>(IPrizeNoticeMessage.class, this);

    @IgnoreProtoFieldCheck
    public InterfaceC1626680sK7 videoCallback = null;

    @IgnoreProtoFieldCheck
    public List<C1GEZ> maskSrcList = null;

    @IgnoreProtoFieldCheck
    public Boolean isTopEffectSamePlayer = Boolean.TRUE;

    @IgnoreProtoFieldCheck
    public Function1<List<String>, Unit> elementClickListener = null;
    public CompositeDisposable playDisposable = null;

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public long getAssetId() {
        return this.assetId;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IPrizeNoticeMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public Map<String, String> getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public IPrizeNoticeMessage.IImageInfo getImageInfo() {
        return this.imageInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public IImageModel getLandscapeBgImg() {
        return this.landscapeBgImg;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public String getLandscapeContent() {
        return this.landscapeContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public long getPlayPriority() {
        return this.playPriority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public int getSceneContextId() {
        return this.sceneContextId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public InterfaceC1626680sK7 getVideoCallback() {
        return this.videoCallback;
    }

    @ProtoMessage("webcast.im.ImageInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ImageInfo extends FlexModelBase<IPrizeNoticeMessage.IImageInfo> implements IPrizeNoticeMessage.IImageInfo {

        @SerializedName("duration")
        public long duration;

        @SerializedName("height")
        public long height;

        @SerializedName("img")
        public ImageModel img;

        @SerializedName("need_circle")
        public boolean needCircle;

        @SerializedName("start")
        public long start;

        @SerializedName("width")
        public long width;

        @SerializedName("x")
        public long x;

        @SerializedName("y")
        public long y;

        public ImageInfo() {
            super(IPrizeNoticeMessage.IImageInfo.class);
        }

        public float getHeightScale() {
            return this.height / 10000.0f;
        }

        public float getWidthScale() {
            return this.width / 10000.0f;
        }

        public float getXScale() {
            return this.x / 10000.0f;
        }

        public float getYScale() {
            return this.y / 10000.0f;
        }
    }

    public PrizeNoticeMessage() {
        this.type = MessageType.PRIZE_NOTICE_MESSAGE;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public void setAssetId(long j) {
        this.assetId = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IPrizeNoticeMessage
    public void setVideoCallback(InterfaceC1626680sK7 interfaceC1626680sK7) {
        this.videoCallback = interfaceC1626680sK7;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPrizeNoticeMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPrizeNoticeMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // java.lang.Comparable
    public int compareTo(PrizeNoticeMessage prizeNoticeMessage) {
        long j = this.playPriority;
        long j2 = prizeNoticeMessage.playPriority;
        if (j == j2) {
            j = prizeNoticeMessage.timestamp;
            j2 = this.timestamp;
        }
        return (int) (j - j2);
    }
}
