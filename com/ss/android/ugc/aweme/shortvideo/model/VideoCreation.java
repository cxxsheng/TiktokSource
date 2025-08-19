package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class VideoCreation extends BaseResponse {
    public String mBlurCoverImageUri;
    public String mCoverCropImageUri;
    public String mCoverTextImageUri;
    public String mCoverUri;
    public UploadUrlBean mCurrentUrl;
    public String mXiguaCoverImageUri;

    @SerializedName("material_id")
    public String materialId;
    public int position;
    public PublishSlidesModel slidesModel;

    @SerializedName("upload_url")
    public String uploadUrl;

    @SerializedName("url_list")
    public List<UploadUrlBean> uploadUrllistBean;
    public int videoHeight;
    public int videoWidth;
    public String xiguaItemId;
    public Boolean isSkipUpload = Boolean.FALSE;
    public List<PublishImageModel> imageGroupModel = new ArrayList();

    public final String LJJLIIIJLJLI() {
        return this.mBlurCoverImageUri;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.mCoverCropImageUri;
    }

    public final String LJJLIIJ() {
        return this.mCoverTextImageUri;
    }

    public final String LJJLJ() {
        return this.mCoverUri;
    }

    public final int LJJLL() {
        return this.videoHeight;
    }

    public final int LJJZ() {
        return this.videoWidth;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final boolean LJJLJLI() {
        return this.isSkipUpload.booleanValue();
    }

    public final void LJJZZI(String str) {
        this.mCoverUri = str;
    }

    public final void LJJZZIII(String str) {
        this.materialId = str;
    }

    public final void LJLI(Boolean bool) {
        this.isSkipUpload = bool;
    }

    public final void LJLIIL(int i) {
        this.videoHeight = i;
    }

    public final void LJLIL(int i) {
        this.videoWidth = i;
    }
}
