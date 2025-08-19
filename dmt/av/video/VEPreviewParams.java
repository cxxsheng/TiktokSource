package dmt.av.video;

import X.C0S1W;
import X.C0SD0;
import X.C1390140mAb;
import X.InterfaceC714950RuM;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.vesdk.VECherEffectParam;
import com.ss.android.vesdk.VEEditorModel;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import dmt.av.video.VEPreviewParams;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class VEPreviewParams implements InterfaceC714950RuM, Parcelable, Serializable {
    public static final Parcelable.Creator<VEPreviewParams> CREATOR = new Parcelable.Creator<VEPreviewParams>() { // from class: X.0S1T
        @Override // android.os.Parcelable.Creator
        public final VEPreviewParams[] newArray(int i) {
            return new VEPreviewParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEPreviewParams createFromParcel(Parcel parcel) {
            return new VEPreviewParams(parcel);
        }
    };
    public long audioAecDelayTime;
    public CanvasVideoData canvasVideoPreviewData;
    public boolean cutSameDynamicSlot;
    public String editPageBeautyInfo;
    public List<EditVideoSegment> editVideoSegments;
    public boolean[] enableArray;
    public boolean interceptAutoPlay;
    public boolean isMusicSyncMode;
    public boolean loadImageOptimizeByUserConfig;
    public boolean loadMixImageOptimizeByUserConfig;
    public String[] mAudioPaths;
    public C0S1W mAutoEnhanceParams;
    public int mCanvasHeight;
    public int mCanvasWidth;
    public boolean mClipSupportCut;
    public double mDbRange;
    public long mEditorHandler;
    public VEEditorModel mEditorModel;
    public boolean mEnableAutoStart;
    public boolean mEnableMusicSync;
    public int mFps;
    public boolean mIsCutSameType;
    public boolean mIsFastImport;
    public boolean mIsFromCut;
    public boolean mIsFromDraft;
    public boolean mIsVideoImageMixFastImport;
    public boolean mIsVideoRecordToEditFrameOptimized;
    public KtvRecordParam mKtvRecordParam;
    public LivePhotoDraftModel mLivePhotoModel;
    public MultiSegmentPropExtra mMultiSegmentPropInfo;
    public int mMusicInPoint;
    public int mMusicOutPoint;
    public String mMusicPath;
    public float mMusicVolume;
    public MvCreateVideoData mMvCreateVideoData;
    public int mPageType;
    public int mPreviewHeight;
    public int mPreviewWidth;
    public MultiEditVideoStatusRecordData mRecordData;
    public int[] mRotateArray;
    public int mSceneIn;
    public int mSceneOut;
    public float[] mSpeedArray;
    public StaticImageVideoContext mStaticImageVideoContext;
    public VETimelineParams mTimelineParams;
    public boolean mUseStaticAsLivePhotoHolder;
    public boolean mUseVEPublic;
    public int[] mVTrimIn;
    public int[] mVTrimOut;
    public AudioEffectParam mVeAudioEffectParam;
    public VECherEffectParam mVeCherEffectParam;
    public int mVideoEditorType;
    public String[] mVideoPaths;
    public float mVolume;
    public String mWorkspace;
    public boolean needVEUserConfig;
    public String nleDraftPath;
    public String nleJson;
    public String recordStickerIds;
    public List<SVMediaItem> selectedTemplateMediaItemList;
    public String selectedTemplateStr;
    public String selectedTemplateTextItemListStr;
    public SingleImageCoverBitmapData singleImageCoverBitmapData;
    public int smartVideoType;
    public Map<String, String> svExtra;
    public List<IAudioEffectParam> veAudioEffectParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // X.InterfaceC714950RuM
    public boolean getNeedTemplateExtra() {
        return false;
    }

    @Override // X.InterfaceC714950RuM
    public String[] getAudioPaths() {
        return this.mAudioPaths;
    }

    @Override // X.InterfaceC714950RuM
    public int getCanvasHeight() {
        return this.mCanvasHeight;
    }

    @Override // X.InterfaceC714950RuM
    public int getCanvasWidth() {
        return this.mCanvasWidth;
    }

    public boolean getClipSupportCut() {
        return this.mClipSupportCut;
    }

    @Override // X.InterfaceC714950RuM
    public double getDbRange() {
        return this.mDbRange;
    }

    public List<EditVideoSegment> getEditVideoSegments() {
        return this.editVideoSegments;
    }

    @Override // X.InterfaceC714950RuM
    public long getEditorHandler() {
        return this.mEditorHandler;
    }

    @Override // X.InterfaceC714950RuM
    public boolean getEnableAutoStart() {
        return this.mEnableAutoStart;
    }

    public boolean getEnableMusicSync() {
        return this.mEnableMusicSync;
    }

    @Override // X.InterfaceC714950RuM
    public int getFps() {
        return this.mFps;
    }

    @Override // X.InterfaceC714950RuM
    public boolean getInterceptAutoPlay() {
        return this.interceptAutoPlay;
    }

    public KtvRecordParam getKtvRecordParam() {
        return this.mKtvRecordParam;
    }

    @Override // X.InterfaceC714950RuM
    public boolean getLoadImageOptimizeByVEUserConfig() {
        return this.loadImageOptimizeByUserConfig;
    }

    @Override // X.InterfaceC714950RuM
    public boolean getLoadMixImageOptimizeByVEUserConfig() {
        return this.loadMixImageOptimizeByUserConfig;
    }

    @Override // X.InterfaceC714950RuM
    public MultiSegmentPropExtra getMultiSegmentPropInfo() {
        return this.mMultiSegmentPropInfo;
    }

    public int getMusicInPoint() {
        return this.mMusicInPoint;
    }

    public int getMusicOutPoint() {
        return this.mMusicOutPoint;
    }

    public String getMusicPath() {
        return this.mMusicPath;
    }

    public float getMusicVolume() {
        return this.mMusicVolume;
    }

    public MvCreateVideoData getMvCreateVideoData() {
        return this.mMvCreateVideoData;
    }

    @Override // X.InterfaceC714950RuM
    public boolean getNeedVEUserConfig() {
        return this.needVEUserConfig;
    }

    public int getPageType() {
        return this.mPageType;
    }

    @Override // X.InterfaceC714950RuM
    public int getPreviewHeight() {
        return this.mPreviewHeight;
    }

    @Override // X.InterfaceC714950RuM
    public int getPreviewWidth() {
        return this.mPreviewWidth;
    }

    public MultiEditVideoStatusRecordData getRecordData() {
        return this.mRecordData;
    }

    public String getRecordStickers() {
        return this.recordStickerIds;
    }

    @Override // X.InterfaceC714950RuM
    public int[] getRotateArray() {
        return this.mRotateArray;
    }

    public int getSceneIn() {
        return this.mSceneIn;
    }

    public int getSceneOut() {
        return this.mSceneOut;
    }

    @Override // X.InterfaceC714950RuM
    public float[] getSpeedArray() {
        return this.mSpeedArray;
    }

    public StaticImageVideoContext getStaticImageVideoContext() {
        return this.mStaticImageVideoContext;
    }

    @Override // X.InterfaceC714950RuM
    public boolean getUseVEPublic() {
        return this.mUseVEPublic;
    }

    @Override // X.InterfaceC714950RuM
    public int[] getVTrimIn() {
        return this.mVTrimIn;
    }

    @Override // X.InterfaceC714950RuM
    public int[] getVTrimOut() {
        return this.mVTrimOut;
    }

    @Override // X.InterfaceC714950RuM
    public IAudioEffectParam getVeAudioEffectParam() {
        return this.mVeAudioEffectParam;
    }

    public VECherEffectParam getVeCherEffectParam() {
        return this.mVeCherEffectParam;
    }

    @Override // X.InterfaceC714950RuM
    public String[] getVideoPaths() {
        return this.mVideoPaths;
    }

    public float getVolume() {
        return this.mVolume;
    }

    @Override // X.InterfaceC714950RuM
    public String getWorkspace() {
        return this.mWorkspace;
    }

    public int getmVideoEditorType() {
        return this.mVideoEditorType;
    }

    public boolean isCutSameType() {
        return this.mIsCutSameType;
    }

    public boolean isFastImport() {
        return this.mIsFastImport;
    }

    public boolean isFromCut() {
        return this.mIsFromCut;
    }

    public boolean isFromDraft() {
        return this.mIsFromDraft;
    }

    public boolean isVideoImageMixFastImport() {
        return this.mIsVideoImageMixFastImport;
    }

    public boolean isVideoRecordToEditFrameOptimized() {
        return this.mIsVideoRecordToEditFrameOptimized;
    }

    @Override // X.InterfaceC714950RuM
    public boolean isCanvasVEEditorType() {
        if (this.canvasVideoPreviewData != null) {
            return true;
        }
        return false;
    }

    public boolean isNewMusic() {
        if (this.mMusicPath != null) {
            return true;
        }
        return false;
    }

    public VEPreviewParams() {
        this.mFps = -1;
        this.mEnableAutoStart = true;
        this.nleJson = "";
        this.mVolume = 1.0f;
    }

    public C0S1W getAutoEnhanceParams() {
        if (this.mAutoEnhanceParams == null) {
            String str = C1390140mAb.LIZ;
            this.mAutoEnhanceParams = new C0S1W(C0SD0.LIZJ(), C0SD0.LIZIZ(), C0SD0.LIZ());
        }
        return this.mAutoEnhanceParams;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEPreviewParams{mVideoPaths=");
        sb.append(Arrays.toString(this.mVideoPaths));
        sb.append(", mAudioPaths=");
        sb.append(Arrays.toString(this.mAudioPaths));
        sb.append(", mSpeedArray=");
        sb.append(Arrays.toString(this.mSpeedArray));
        sb.append(", mRotateArray=");
        sb.append(Arrays.toString(this.mRotateArray));
        sb.append(", mWorkspace='");
        sb.append(this.mWorkspace);
        sb.append('\'');
        sb.append(", mVolume=");
        sb.append(this.mVolume);
        sb.append(", mMusicVolume=");
        sb.append(this.mMusicVolume);
        sb.append(", mFps=");
        sb.append(this.mFps);
        sb.append(", mVTrimIn=");
        sb.append(Arrays.toString(this.mVTrimIn));
        sb.append(", mVTrimOut=");
        sb.append(Arrays.toString(this.mVTrimOut));
        sb.append(", mSceneIn=");
        sb.append(this.mSceneIn);
        sb.append(", mSceneOut=");
        sb.append(this.mSceneOut);
        sb.append(", mVideoEditorType=");
        sb.append(this.mVideoEditorType);
        sb.append(", mMvCreateVideoData=");
        sb.append(this.mMvCreateVideoData);
        sb.append(", mVeCherEffectParam=");
        sb.append(this.mVeCherEffectParam);
        sb.append(", veAudioEffectParams=");
        sb.append(this.veAudioEffectParams);
        sb.append(", mVeAudioEffectParam=");
        sb.append(this.mVeAudioEffectParam);
        sb.append(", mRecordData=");
        sb.append(this.mRecordData);
        sb.append(", editVideoSegments=");
        sb.append(this.editVideoSegments);
        sb.append(", mCanvasWidth=");
        sb.append(this.mCanvasWidth);
        sb.append(", mCanvasHeight=");
        sb.append(this.mCanvasHeight);
        sb.append(", mPreviewWidth=");
        sb.append(this.mPreviewWidth);
        sb.append(", mPreviewHeight=");
        sb.append(this.mPreviewHeight);
        sb.append(", mMusicPath='");
        sb.append(this.mMusicPath);
        sb.append('\'');
        sb.append(", mMusicInPoint=");
        sb.append(this.mMusicInPoint);
        sb.append(", mMusicOutPoint=");
        sb.append(this.mMusicOutPoint);
        sb.append(", mPageType=");
        sb.append(this.mPageType);
        sb.append(", mIsFastImport=");
        sb.append(this.mIsFastImport);
        sb.append(", mIsVideoImageMixFastImport=");
        sb.append(this.mIsVideoImageMixFastImport);
        sb.append(", mIsCutSameType=");
        sb.append(this.mIsCutSameType);
        sb.append(", mIsFromDraft=");
        sb.append(this.mIsFromDraft);
        sb.append(", mIsFromCut=");
        sb.append(this.mIsFromCut);
        sb.append(", mClipSupportCut=");
        sb.append(this.mClipSupportCut);
        sb.append(", mEnableMusicSync=");
        sb.append(this.mEnableMusicSync);
        sb.append(", mEnableAutoStart=");
        sb.append(this.mEnableAutoStart);
        sb.append(", mEditorHandler=");
        sb.append(this.mEditorHandler);
        sb.append(", mEditorModel=");
        sb.append(this.mEditorModel);
        sb.append(", mTimelineParams=");
        sb.append(this.mTimelineParams);
        sb.append(", mAutoEnhanceParams=");
        sb.append(this.mAutoEnhanceParams);
        sb.append(", mIsVideoRecordToEditFrameOptimized=");
        sb.append(this.mIsVideoRecordToEditFrameOptimized);
        sb.append(", mStaticImageVideoContext=");
        sb.append(this.mStaticImageVideoContext);
        sb.append(", audioAecDelayTime=");
        sb.append(this.audioAecDelayTime);
        sb.append(", canvasVideoPreviewData=");
        sb.append(this.canvasVideoPreviewData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAutoEnhanceParams(C0S1W c0s1w) {
        this.mAutoEnhanceParams = c0s1w;
    }

    public void setCanvasHeight(int i) {
        this.mCanvasHeight = i;
    }

    public void setCanvasWidth(int i) {
        this.mCanvasWidth = i;
    }

    public void setClipSupportCut(boolean z) {
        this.mClipSupportCut = z;
    }

    public void setEditVideoSegments(List<EditVideoSegment> list) {
        this.editVideoSegments = list;
    }

    public void setEditorHandler(long j) {
        this.mEditorHandler = j;
    }

    public void setEnableAutoStart(boolean z) {
        this.mEnableAutoStart = z;
    }

    public void setEnableMusicSync(boolean z) {
        this.mEnableMusicSync = z;
    }

    public void setFromCut(boolean z) {
        this.mIsFromCut = z;
    }

    public void setInterceptAutoPlay(boolean z) {
        this.interceptAutoPlay = z;
    }

    public void setKtvRecordParam(KtvRecordParam ktvRecordParam) {
        this.mKtvRecordParam = ktvRecordParam;
    }

    public void setLoadImageOptimizeByVEUserConfig(boolean z) {
        this.loadImageOptimizeByUserConfig = z;
    }

    @Override // X.InterfaceC714950RuM
    public void setLoadMixImageOptimizeByVEUserConfig(boolean z) {
        this.loadMixImageOptimizeByUserConfig = z;
    }

    public void setMultiSegmentPropInfo(MultiSegmentPropExtra multiSegmentPropExtra) {
        this.mMultiSegmentPropInfo = multiSegmentPropExtra;
    }

    public void setNeedVEUserConfig(boolean z) {
        this.needVEUserConfig = z;
    }

    public void setRecordStickers(String str) {
        this.recordStickerIds = str;
    }

    public void setUseVEPublic(boolean z) {
        this.mUseVEPublic = z;
    }

    public void setVeAudioEffectParam(IAudioEffectParam iAudioEffectParam) {
        this.mVeAudioEffectParam = (AudioEffectParam) iAudioEffectParam;
    }

    public VEPreviewParams(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.mFps = -1;
        this.mEnableAutoStart = true;
        this.nleJson = "";
        this.mVideoPaths = parcel.createStringArray();
        this.mAudioPaths = parcel.createStringArray();
        this.mWorkspace = parcel.readString();
        this.mVolume = parcel.readFloat();
        this.mMusicVolume = parcel.readFloat();
        this.mDbRange = parcel.readDouble();
        this.mFps = parcel.readInt();
        this.mVTrimIn = parcel.createIntArray();
        this.mVTrimOut = parcel.createIntArray();
        this.mSceneIn = parcel.readInt();
        this.mSceneOut = parcel.readInt();
        this.mVideoEditorType = parcel.readInt();
        this.mMvCreateVideoData = (MvCreateVideoData) parcel.readSerializable();
        this.mSpeedArray = parcel.createFloatArray();
        this.mRotateArray = parcel.createIntArray();
        this.mVeCherEffectParam = (VECherEffectParam) parcel.readParcelable(VECherEffectParam.class.getClassLoader());
        this.mCanvasWidth = parcel.readInt();
        this.mCanvasHeight = parcel.readInt();
        this.mMusicPath = parcel.readString();
        this.mMusicInPoint = parcel.readInt();
        this.mMusicOutPoint = parcel.readInt();
        this.mPageType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mIsFromDraft = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mUseVEPublic = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.mIsCutSameType = z3;
        this.mRecordData = (MultiEditVideoStatusRecordData) parcel.readParcelable(MultiEditVideoStatusRecordData.class.getClassLoader());
        this.editVideoSegments = parcel.createTypedArrayList(EditVideoSegment.CREATOR);
        this.mPreviewWidth = parcel.readInt();
        this.mPreviewHeight = parcel.readInt();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.mIsFastImport = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.mIsVideoImageMixFastImport = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.mIsVideoRecordToEditFrameOptimized = z6;
        this.mStaticImageVideoContext = (StaticImageVideoContext) parcel.readSerializable();
        this.audioAecDelayTime = parcel.readLong();
        this.canvasVideoPreviewData = (CanvasVideoData) parcel.readSerializable();
        this.editPageBeautyInfo = parcel.readString();
        this.mMultiSegmentPropInfo = (MultiSegmentPropExtra) parcel.readParcelable(MultiSegmentPropExtra.class.getClassLoader());
        this.recordStickerIds = parcel.readString();
        this.nleJson = parcel.readString();
        this.mLivePhotoModel = (LivePhotoDraftModel) parcel.readParcelable(LivePhotoDraftModel.class.getClassLoader());
        this.mUseStaticAsLivePhotoHolder = parcel.readBoolean();
        this.interceptAutoPlay = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringArray(this.mVideoPaths);
        parcel.writeStringArray(this.mAudioPaths);
        parcel.writeString(this.mWorkspace);
        parcel.writeFloat(this.mVolume);
        parcel.writeFloat(this.mMusicVolume);
        parcel.writeDouble(this.mDbRange);
        parcel.writeInt(this.mFps);
        parcel.writeIntArray(this.mVTrimIn);
        parcel.writeIntArray(this.mVTrimOut);
        parcel.writeInt(this.mSceneIn);
        parcel.writeInt(this.mSceneOut);
        parcel.writeInt(this.mVideoEditorType);
        parcel.writeSerializable(this.mMvCreateVideoData);
        parcel.writeFloatArray(this.mSpeedArray);
        parcel.writeIntArray(this.mRotateArray);
        parcel.writeParcelable(this.mVeCherEffectParam, i);
        parcel.writeInt(this.mCanvasWidth);
        parcel.writeInt(this.mCanvasHeight);
        parcel.writeString(this.mMusicPath);
        parcel.writeInt(this.mMusicInPoint);
        parcel.writeInt(this.mMusicOutPoint);
        parcel.writeInt(this.mPageType);
        parcel.writeByte(this.mIsFromDraft ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mUseVEPublic ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mRecordData, i);
        parcel.writeTypedList(this.editVideoSegments);
        parcel.writeInt(this.mPreviewWidth);
        parcel.writeInt(this.mPreviewHeight);
        parcel.writeByte(this.mIsFastImport ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsVideoImageMixFastImport ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsCutSameType ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsVideoRecordToEditFrameOptimized ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.mStaticImageVideoContext);
        parcel.writeLong(this.audioAecDelayTime);
        parcel.writeSerializable(this.canvasVideoPreviewData);
        parcel.writeString(this.editPageBeautyInfo);
        parcel.writeParcelable(this.mMultiSegmentPropInfo, i);
        parcel.writeString(this.recordStickerIds);
        parcel.writeString(this.nleJson);
        parcel.writeParcelable(this.mLivePhotoModel, i);
        parcel.writeBoolean(this.mUseStaticAsLivePhotoHolder);
        parcel.writeByte(this.interceptAutoPlay ? (byte) 1 : (byte) 0);
    }
}
