package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.api.show.ShowChatResponse.LandscapeAreaCommon")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LandscapeAreaCommonApi extends FlexModelBase<ILandscapeAreaCommonApi> implements ILandscapeAreaCommonApi {

    @SerializedName("color_value")
    public List<String> colorList;

    @SerializedName("comment_type_tags")
    public List<Integer> commentTypeTag;

    @SerializedName("show_font_color")
    public boolean showFontColor;

    @SerializedName("show_head")
    public boolean showHead;

    @SerializedName("show_nickname")
    public boolean showNickName;

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi
    public List<String> getColorList() {
        return this.colorList;
    }

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi, com.bytedance.android.live.base.model.message.ILandscapeAreaCommon
    public boolean getShowFontColor() {
        return this.showFontColor;
    }

    public boolean isShowFontColor() {
        return this.showFontColor;
    }

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi, com.bytedance.android.live.base.model.message.ILandscapeAreaCommon
    public boolean isShowHead() {
        return this.showHead;
    }

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommon
    public boolean isShowNickName() {
        return this.showNickName;
    }

    public LandscapeAreaCommonApi() {
        super(ILandscapeAreaCommonApi.class);
    }

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi, com.bytedance.android.live.base.model.message.ILandscapeAreaCommon
    public boolean isStarMessage() {
        List<Integer> list = this.commentTypeTag;
        if (list != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().intValue() == 1) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public LandscapeAreaCommonApi toCommon() {
        LandscapeAreaCommonApi landscapeAreaCommonApi = new LandscapeAreaCommonApi();
        landscapeAreaCommonApi.showHead = this.showHead;
        landscapeAreaCommonApi.showNickName = this.showNickName;
        landscapeAreaCommonApi.showFontColor = this.showFontColor;
        landscapeAreaCommonApi.colorList = this.colorList;
        landscapeAreaCommonApi.commentTypeTag = this.commentTypeTag;
        return landscapeAreaCommonApi;
    }

    public void setShowFontColor(boolean z) {
        this.showFontColor = z;
    }

    public void setShowHead(boolean z) {
        this.showHead = z;
    }

    public void setShowNickName(boolean z) {
        this.showNickName = z;
    }
}
