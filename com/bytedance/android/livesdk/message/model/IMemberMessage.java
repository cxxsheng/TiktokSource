package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.Map;

/* loaded from: classes27.dex */
public interface IMemberMessage extends IBaseLiveMessage, IPublicScreenMessage {

    public interface IEffectConfigBean {
        long getAlignment();

        long getAlignmentOffset();

        long getAnimAssetId();

        IImageModel getAnimatedBadge();

        int getAvatarPos();

        long getCenterAnimAssetId();

        long getCenterMP4AnimAssetId();

        String getDressId();

        IImageModel getDynamicImage();

        Map<String, String> getExtra();

        IImageModel getIcon();

        long getRemotePriority();

        int getStayTime();

        IText getText();

        IImageModel getTextIcon();

        IImageModel getTextIconOverlay();

        Map<String, ? extends ITextPiece> getTextValueOverrides();

        int getType();

        long getValidTime();

        boolean hasSweepLight();

        void setAlignment(long j);

        void setAlignmentOffset(long j);

        void setAnimAssetId(long j);

        void setAvatarPos(int i);

        void setCenterAnimAssetId(long j);

        void setCenterMP4AnimAssetId(long j);

        void setDynamicImage(IImageModel iImageModel);

        void setIcon(IImageModel iImageModel);

        void setTextIcon(IImageModel iImageModel);

        void setTextIconOverlay(IImageModel iImageModel);

        void setType(int i);
    }

    long getAction();

    String getActionContent();

    long getAnchorEnterTipType();

    IImageModel getBackground();

    Map<String, String> getBuriedPoint();

    IEffectConfigBean getEffectConfig();

    int getEnterType();

    IText getMemberText();

    IBaseUser getOperator();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    long getTimestamp();

    String getTopDescription();

    long getTopUserNo();

    IBaseUser getUser();

    long getUserEnterTipType();
}
