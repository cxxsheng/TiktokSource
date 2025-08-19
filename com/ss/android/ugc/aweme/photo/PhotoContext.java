package com.ss.android.ugc.aweme.photo;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class PhotoContext implements Serializable {
    public int allowRecommend;
    public String cameraLensInfo;
    public List<AVChallenge> challenges;
    public String creationId;
    public DefaultSelectStickerPoi defaultSelectStickerPoi;
    public EditReportModel editReportModel;
    public List<User> excludeUserList;
    public String globalData;
    public float mBigEyesRate;
    public String mCamera;
    public String mFilterEnterMethod;
    public int mFilterId;
    public int mFilterIndex;
    public String mFilterName;
    public float mFilterRate = 0.8f;
    public boolean mFromOtherPlatform;
    public int mHeight;
    public int mIsPrivate;
    public int mPhotoFrom;
    public String mPhotoLocalPath;
    public POIModel mPoiModel;
    public String mPropSource;
    public String mShootWay;
    public float mSmoothSkinRate;
    public int mState;
    public String mStickers;
    public String mSyncPlatforms;
    public String mTmpPath;
    public int mWidth;
    public String mainBusinessData;
    public String md5;
    public MicroAppModel microAppModel;
    public String poiData;
    public Map<String, String> poiServerMobParam;
    public String shopDraftId;
    public SocialData socialData;
    public String techData;
    public String ugData;

    public String getCameraLensInfo() {
        return this.cameraLensInfo;
    }

    public POIModel getPoiModel() {
        return this.mPoiModel;
    }

    public SocialData getSocialData() {
        if (this.socialData == null) {
            this.socialData = new SocialData();
        }
        return this.socialData;
    }

    public int getCoordinateCount() {
        if (TextUtils.isEmpty(this.poiData)) {
            return 0;
        }
        return this.poiData.split(";").length;
    }

    public EditReportModel getEditReportModel() {
        if (this.editReportModel == null) {
            EditReportModel editReportModel = new EditReportModel();
            this.editReportModel = editReportModel;
            editReportModel.setContentType(UGCMonitor.TYPE_VIDEO);
            this.editReportModel.setContentSource("shoot");
        }
        return this.editReportModel;
    }

    public Uri getPhotoUri() {
        if (!TextUtils.isEmpty(this.mPhotoLocalPath)) {
            return Uri.fromFile(new File(this.mPhotoLocalPath));
        }
        return null;
    }

    public boolean isPoiOrderRate() {
        if (getPoiModel() == null) {
            return false;
        }
        return !TextUtils.isEmpty(getPoiModel().getPoiRatingId());
    }

    public void updatePhotoPath() {
        File file = new File(this.mPhotoLocalPath);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        this.mPhotoLocalPath = this.mTmpPath;
        this.mTmpPath = null;
    }

    public void setCameraLensInfo(String str) {
        this.cameraLensInfo = str;
    }

    public void setEditReportModel(EditReportModel editReportModel) {
        this.editReportModel = editReportModel;
    }

    public void setPoiModel(POIModel pOIModel) {
        this.mPoiModel = pOIModel;
    }

    public void setSocialData(SocialData socialData) {
        this.socialData = socialData;
    }

    public String getTmpPhotoPath(Context context) {
        genTmpPath(context);
        return this.mTmpPath;
    }

    public PhotoContext(int i) {
        this.mPhotoFrom = i;
    }

    private void genTmpPath(Context context) {
        if (TextUtils.isEmpty(this.mTmpPath)) {
            this.mTmpPath = genTmpPhotoPath(context);
        }
    }

    public Uri getTmpPhotoUri(Context context) {
        genTmpPath(context);
        return Uri.fromFile(new File(this.mTmpPath));
    }

    public void delTmpPhoto(Context context) {
        genTmpPath(context);
        File file = new File(this.mTmpPath);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String genTmpPhotoPath(Context context) {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tmp-photo-");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absolutePath);
        sb2.append(File.separator);
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public static PhotoContext fromCapture(String str, int i, int i2, String str2) {
        Preconditions.checkNotNull(str);
        PhotoContext photoContext = new PhotoContext(1);
        photoContext.creationId = str2;
        photoContext.mPhotoLocalPath = str;
        photoContext.mWidth = i;
        photoContext.mHeight = i2;
        return photoContext;
    }

    public static PhotoContext fromUpload(String str, int i, int i2, String str2) {
        Preconditions.checkNotNull(str);
        PhotoContext photoContext = new PhotoContext(0);
        photoContext.creationId = str2;
        photoContext.mPhotoLocalPath = str;
        photoContext.mWidth = i;
        photoContext.mHeight = i2;
        return photoContext;
    }
}
