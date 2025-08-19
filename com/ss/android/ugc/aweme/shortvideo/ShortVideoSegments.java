package com.ss.android.ugc.aweme.shortvideo;

import X.C0R6P;
import X.C676810QZw;
import X.C699860RQn;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.model.SimpleEffect;
import com.ss.android.ugc.aweme.shortvideo.ui.EmbaddedWindowInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideoTimeInfo;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ShortVideoSegments extends ArrayList<TimeSpeedModelExtension> {
    public transient int a;
    public transient int b;
    public BeautyMetadata beautyMetadata;
    public transient Bundle c;
    public transient int cameraId;
    public String cameraLensInfo;
    public float effectIntensity;
    public boolean isTextTypeSticker;
    public boolean isUploadTypeSticker;
    public boolean isUseMirrorMode;
    public transient List<AVChallenge> mCurrentChallenges;
    public transient RecordingSpeed mCurrentSpeed;
    public transient FaceStickerBean mCurrentSticker;
    public String segmentBeginTime;
    public int uploadTypeStickerSelectMediaSize;

    public ShortVideoSegments get() {
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
            }
            return this;
        }
        return this;
    }

    public void removeLast() {
        remove(size() - 1);
    }

    public ShortVideoSegments() {
        this.cameraId = -1;
        this.a = -1;
        this.b = -1;
        this.effectIntensity = -1.0f;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                super.clear();
            }
        } else {
            super.clear();
        }
    }

    public ShortVideoSegments(Collection<? extends TimeSpeedModelExtension> collection) {
        super(collection);
        this.cameraId = -1;
        this.a = -1;
        this.b = -1;
        this.effectIntensity = -1.0f;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends TimeSpeedModelExtension> collection) {
        boolean zAddAll;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                zAddAll = super.addAll(collection);
            }
            return zAddAll;
        }
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public TimeSpeedModelExtension remove(int i) {
        TimeSpeedModelExtension timeSpeedModelExtension;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                timeSpeedModelExtension = (TimeSpeedModelExtension) super.remove(i);
            }
            return timeSpeedModelExtension;
        }
        return (TimeSpeedModelExtension) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                zRemoveAll = super.removeAll(collection);
            }
            return zRemoveAll;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(TimeSpeedModelExtension timeSpeedModelExtension) {
        boolean zAdd;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                zAdd = super.add((ShortVideoSegments) timeSpeedModelExtension);
            }
            return zAdd;
        }
        return super.add((ShortVideoSegments) timeSpeedModelExtension);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        boolean zRemove;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                zRemove = super.remove(obj);
            }
            return zRemove;
        }
        return super.remove(obj);
    }

    public long end(long j, Bundle bundle) {
        return end(j, null, null, null, null, null, null, null, bundle);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i, TimeSpeedModelExtension timeSpeedModelExtension) {
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                super.add(i, (int) timeSpeedModelExtension);
            }
        } else {
            super.add(i, (int) timeSpeedModelExtension);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i, int i2) {
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                super.removeRange(i, i2);
            }
        } else {
            super.removeRange(i, i2);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends TimeSpeedModelExtension> collection) {
        boolean zAddAll;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJFF()) {
            synchronized (this) {
                zAddAll = super.addAll(i, collection);
            }
            return zAddAll;
        }
        return super.addAll(i, collection);
    }

    public void begin(RecordingSpeed recordingSpeed, Bundle bundle, Bundle bundle2) {
        this.mCurrentSpeed = recordingSpeed;
        this.mCurrentSticker = (FaceStickerBean) bundle.getParcelable("currentSticker");
        this.isUploadTypeSticker = bundle.getBoolean("is_uploadtype_sticker");
        this.uploadTypeStickerSelectMediaSize = bundle.getInt("upload_type_sticker_media_size");
        this.isTextTypeSticker = bundle.getBoolean("is_texttype_sticker");
        this.mCurrentChallenges = bundle.getParcelableArrayList("currentChallenge");
        this.cameraId = bundle.getInt("cameraId", -1);
        this.beautyMetadata = (BeautyMetadata) bundle.getSerializable("beautyMetadata");
        this.cameraLensInfo = bundle.getString("cameraLensInfo");
        this.segmentBeginTime = String.valueOf(SystemClock.elapsedRealtime());
        boolean z = false;
        if (bundle.getInt("is_use_mirror_mode", 0) == 1) {
            z = true;
        }
        this.isUseMirrorMode = z;
        this.a = bundle.getInt("tabOrder", -1);
        this.b = bundle.getInt("imprPosition", -1);
        this.effectIntensity = bundle.getFloat("effect_intensity", -1.0f);
        this.c = bundle2;
    }

    public long end(long j, EmbaddedWindowInfo embaddedWindowInfo, List<String> list, List<String> list2, RecordStickerCoreInfo recordStickerCoreInfo, SavePhotoStickerInfo savePhotoStickerInfo, BackgroundVideo backgroundVideo, String str, Bundle bundle) {
        boolean z;
        int iLJ;
        BackgroundVideoTimeInfo backgroundVideoTimeInfo;
        String strValueOf;
        String templatePropId;
        String customizedPropId;
        String customizedPropIconPath;
        String customizedPropPath;
        String diyType;
        String customizedBuzExtra;
        StickerInfo stickerInfo;
        boolean z2;
        SimpleEffect simpleEffect;
        List<String> musicIds;
        boolean z3;
        boolean z4;
        if (this.mCurrentSpeed == null) {
            CukaieManifest.LJFF().d("ShortVideoSegments:currentSpeed is null,mark sure that the begin method had been called before");
            return -1L;
        }
        if (recordStickerCoreInfo != null) {
            this.isTextTypeSticker = recordStickerCoreInfo.LIZLLL;
            this.isUploadTypeSticker = recordStickerCoreInfo.LIZJ;
            this.mCurrentSticker = recordStickerCoreInfo.LIZ;
            this.mCurrentChallenges = recordStickerCoreInfo.LIZIZ;
        }
        FaceStickerBean faceStickerBean = this.mCurrentSticker;
        if (faceStickerBean != null && faceStickerBean != FaceStickerBean.NONE) {
            z = false;
        } else {
            z = true;
        }
        if (!C676810QZw.LIZ(this.mCurrentChallenges)) {
            if (!z) {
                Iterator<AVChallenge> it = this.mCurrentChallenges.iterator();
                while (it.hasNext()) {
                    it.next().setWithStickerOnEditPage(C699860RQn.LJ(0, this.mCurrentSticker.getExtra(), "with_sticker_on_edit_page"));
                }
                iLJ = C699860RQn.LJ(0, this.mCurrentSticker.getExtra(), "edit_page_button_style");
            }
            iLJ = 0;
        } else if (z) {
            iLJ = 0;
        } else {
            iLJ = C699860RQn.LJ(0, this.mCurrentSticker.getExtra(), "edit_page_button_style");
        }
        Bundle bundle2 = this.c;
        if (bundle2 != null && bundle != null) {
            bundle.putAll(bundle2);
        }
        double dValue = this.mCurrentSpeed.value();
        if (backgroundVideo != null) {
            Iterator<TimeSpeedModelExtension> it2 = iterator();
            long jCalculateRealTime = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(backgroundVideo, it2.next().getBackgroundVideo())) {
                    jCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(r2.getDuration(), r2.getSpeed());
                }
            }
            backgroundVideoTimeInfo = new BackgroundVideoTimeInfo(jCalculateRealTime, TimeSpeedModelExtension.calculateRealTime(j, dValue) + jCalculateRealTime);
        } else {
            backgroundVideoTimeInfo = null;
        }
        int i = (int) j;
        double dValue2 = this.mCurrentSpeed.value();
        if (z) {
            strValueOf = null;
            templatePropId = null;
            customizedPropId = null;
            customizedPropIconPath = null;
            customizedPropPath = null;
            diyType = null;
            customizedBuzExtra = null;
        } else {
            strValueOf = String.valueOf(this.mCurrentSticker.getStickerId());
            templatePropId = this.mCurrentSticker.getTemplatePropId();
            customizedPropId = this.mCurrentSticker.getCustomizedPropId();
            customizedPropIconPath = this.mCurrentSticker.getCustomizedPropIconPath();
            customizedPropPath = this.mCurrentSticker.getCustomizedPropPath();
            diyType = this.mCurrentSticker.getDiyType();
            customizedBuzExtra = this.mCurrentSticker.getCustomizedBuzExtra();
        }
        if (this.mCurrentSticker == null) {
            stickerInfo = null;
        } else {
            stickerInfo = new StickerInfo(this.mCurrentSticker.getPropSource(), this.mCurrentSticker.getGradeKey(), this.mCurrentSticker.getRecId(), this.mCurrentSticker.isMobileEffect(), this.mCurrentSticker.isStackableEffect(), Integer.valueOf(this.mCurrentSticker.getSource()), this.mCurrentSticker.isEffectPassedModeration());
            stickerInfo.setEffectIntensity(String.valueOf(this.effectIntensity));
            stickerInfo.setMParentStickerId(this.mCurrentSticker.getParentId());
            if (this.a != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append("");
                stickerInfo.setTabOrder(StringBuilderCache.release(sb));
            }
            if (this.b != -1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.b);
                sb2.append("");
                stickerInfo.setImprPosition(StringBuilderCache.release(sb2));
            }
            stickerInfo.setTextTypeSticker(this.isTextTypeSticker);
            stickerInfo.setMusicBeatSticker(C699860RQn.LJIJI(this.mCurrentSticker));
            stickerInfo.setWelfareActivityId(C699860RQn.LJII(this.mCurrentSticker.getExtra(), "welfare_activity_id"));
            stickerInfo.setGameTypeSticker(C699860RQn.LJIIJ(this.mCurrentSticker));
            if (bundle != null) {
                stickerInfo.setSelectedEffectIds(bundle.getString("stackable_item_list", ""));
                stickerInfo.setAutoUseProp(Boolean.valueOf(bundle.getBoolean("is_auto_use_prop", false)));
                stickerInfo.setMentionUserInfo(bundle.getString("current_sticker_mention", ""));
                stickerInfo.setPropTabId(bundle.getString("prop_tab_id", GeckoXAdapter.INVALID_BUCKET_ID));
                stickerInfo.setMentionUserInfoList(bundle.getStringArrayList("current_sticker_mention_list"));
                stickerInfo.setPropSearchParams(bundle.getString("prop_search_params", ""));
                stickerInfo.setPropProvider(bundle.getString("provider", ""));
                stickerInfo.setPropZipSize(bundle.getString("zip_size", "0"));
                stickerInfo.setEffectUGCDataPath(bundle.getString("effect_ugc_data_path", ""));
            }
            FaceStickerBean faceStickerBean2 = this.mCurrentSticker;
            if (faceStickerBean2 != null) {
                stickerInfo.setTabType(faceStickerBean2.getTabType());
            } else {
                stickerInfo.setTabType("");
            }
            if (this.mCurrentSticker.getSource() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            stickerInfo.setOriginalSticker(z2);
            stickerInfo.setAudioGraphOutput(C0R6P.LIZIZ(this.mCurrentSticker.getSdkExtra()));
            stickerInfo.setBizExtra(this.mCurrentSticker.getBizExtra());
        }
        if (z) {
            simpleEffect = null;
        } else {
            FaceStickerBean faceStickerBean3 = this.mCurrentSticker;
            simpleEffect = new SimpleEffect(faceStickerBean3.getIconUrl(), faceStickerBean3.getName(), faceStickerBean3.getExtra(), faceStickerBean3.getDesignerId(), faceStickerBean3.getTypes(), faceStickerBean3.getResourceID(), faceStickerBean3.getEffectPublishTime());
        }
        List<AVChallenge> list3 = this.mCurrentChallenges;
        if (z) {
            musicIds = null;
        } else {
            musicIds = this.mCurrentSticker.getMusicIds();
        }
        int i2 = this.cameraId;
        if (!z && this.mCurrentSticker.isBusi()) {
            z3 = true;
        } else {
            z3 = false;
        }
        FaceStickerBean faceStickerBean4 = this.mCurrentSticker;
        if (faceStickerBean4 != null && ((faceStickerBean4.getTags() != null && (faceStickerBean4.getTags().contains("instrument") || faceStickerBean4.getTypes().contains("Instrument"))) || ((faceStickerBean4.getTags() != null && faceStickerBean4.getTags().contains("audio_effect")) || C699860RQn.LJIIJ(faceStickerBean4)))) {
            z4 = false;
        } else {
            z4 = true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(System.currentTimeMillis());
        sb3.append("");
        add(new TimeSpeedModelExtension(i, dValue2, strValueOf, templatePropId, customizedPropId, customizedPropIconPath, customizedPropPath, diyType, customizedBuzExtra, stickerInfo, simpleEffect, list3, musicIds, embaddedWindowInfo, list, list2, i2, z3, iLJ, z4, backgroundVideo, backgroundVideoTimeInfo, StringBuilderCache.release(sb3), this.beautyMetadata, this.cameraLensInfo, savePhotoStickerInfo, this.segmentBeginTime, this.isUploadTypeSticker, this.uploadTypeStickerSelectMediaSize, str, this.isUseMirrorMode, bundle));
        return TimeSpeedModelExtension.calculateRealTime(j, this.mCurrentSpeed.value());
    }
}
