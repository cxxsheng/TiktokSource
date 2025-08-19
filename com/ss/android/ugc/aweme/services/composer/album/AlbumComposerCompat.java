package com.ss.android.ugc.aweme.services.composer.album;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.com.ss.android.ugc.aweme.mediachoose.helper.EditMediaModel;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AlbumComposerCompat extends AlbumComposer {
    public String advEffectStr;
    public String aigcLegalHintContent;
    public AlbumMaxImageSize albumMaxImageSize;
    public AlbumAlgorithmFilter algorithmFilter;
    public String bindChallengeId;
    public String bindMusicId;
    public AlbumCountLimitToast countLimitToast;
    public transient Bundle customBundle;
    public Integer customFlag;
    public String editType;
    public Boolean enableBottomDocker;
    public Boolean enablePermissionTips;
    public Boolean enableStartAnimation;
    public String enterMvDetailMethod;
    public Boolean forceImageModeCanSwitchVideo;
    public Boolean forceLandingImageMode;
    public Float hintTextSizeSp;
    public Boolean ignoreCountLimitForPhoto;
    public ArrayList<TarotProcessorScene> imagePipeline;
    public AlbumImageRatio imageRatio;
    public Boolean isOrder;
    public Boolean isPreSelectReally;
    public AlbumItemIconMode itemIconMode;
    public String materialSource;
    public Long maxDuration;
    public Long minDuration;
    public AlbumSelectSize minSelectSize;
    public Anchor nonCommerceAnchor;
    public Integer originModeChoice;
    public AlbumSelectState outState;
    public String photoSource;
    public PixelRequireMaterial pixelRequireMaterial;
    public String plusIconType;

    @SerializedName("pre_select_media_paths")
    public ArrayList<String> preSelectMediaPaths;
    public AlbumRecommendModel recommendModel;
    public RecordInspireModel recordInspireModel;
    public int requestCode;
    public AlbumSearchTagModel searchTagModel;
    public transient ArrayList<EditMediaModel> selectedModels;
    public ShootPlaylistAnchorConfig shootPlaylistAnchorConfig;
    public Boolean showAlbumSearchBar;
    public Boolean skipCheckLogin;
    public Long slotDuration;
    public String topSubTitleContent;
    public String uploadMethod;
    public ArrayList<TarotProcessorScene> videoPipeline;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<AlbumComposerCompat> CREATOR = new Creator();
    public static final Lazy<List<Field>> FIELDS$delegate = LazyKt__LazyJVMKt.lazy((AlbumComposerCompat$Companion$FIELDS$2) new Function0<List<? extends Field>>() { // from class: com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat$Companion$FIELDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Field> invoke() throws SecurityException {
            ArrayList arrayList = new ArrayList();
            invoke$getAllFields(arrayList, AlbumComposerCompat.class);
            List<? extends Field> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            Iterator<T> it = listDistinct.iterator();
            while (it.hasNext()) {
                ((AccessibleObject) it.next()).setAccessible(true);
            }
            return listDistinct;
        }

        public static final void invoke$getAllFields(List<Field> list, Class<?> cls) {
            if (Intrinsics.areEqual(cls, AlbumComposer.class)) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields);
                return;
            }
            Field[] declaredFields2 = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields2);
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                invoke$getAllFields(list, superclass);
            }
        }
    });

    /* loaded from: classes5.dex */
    public static final class Creator implements Parcelable.Creator<AlbumComposerCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumComposerCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AlbumComposerCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumComposerCompat[] newArray(int i) {
            return new AlbumComposerCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.album.AlbumComposer, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getAdvEffectStr() {
        return this.advEffectStr;
    }

    public final String getAigcLegalHintContent() {
        return this.aigcLegalHintContent;
    }

    public final AlbumMaxImageSize getAlbumMaxImageSize() {
        return this.albumMaxImageSize;
    }

    public final AlbumAlgorithmFilter getAlgorithmFilter() {
        return this.algorithmFilter;
    }

    public final String getBindChallengeId() {
        return this.bindChallengeId;
    }

    public final String getBindMusicId() {
        return this.bindMusicId;
    }

    public final AlbumCountLimitToast getCountLimitToast() {
        return this.countLimitToast;
    }

    public final Bundle getCustomBundle() {
        return this.customBundle;
    }

    public final Integer getCustomFlag() {
        return this.customFlag;
    }

    public final String getEditType() {
        return this.editType;
    }

    public final Boolean getEnableBottomDocker() {
        return this.enableBottomDocker;
    }

    public final Boolean getEnablePermissionTips() {
        return this.enablePermissionTips;
    }

    public final Boolean getEnableStartAnimation() {
        return this.enableStartAnimation;
    }

    public final String getEnterMvDetailMethod() {
        return this.enterMvDetailMethod;
    }

    public final Boolean getForceImageModeCanSwitchVideo() {
        return this.forceImageModeCanSwitchVideo;
    }

    public final Boolean getForceLandingImageMode() {
        return this.forceLandingImageMode;
    }

    public final Float getHintTextSizeSp() {
        return this.hintTextSizeSp;
    }

    public final Boolean getIgnoreCountLimitForPhoto() {
        return this.ignoreCountLimitForPhoto;
    }

    public final ArrayList<TarotProcessorScene> getImagePipeline() {
        return this.imagePipeline;
    }

    public final AlbumImageRatio getImageRatio() {
        return this.imageRatio;
    }

    public final AlbumItemIconMode getItemIconMode() {
        return this.itemIconMode;
    }

    public final String getMaterialSource() {
        return this.materialSource;
    }

    public final Long getMaxDuration() {
        return this.maxDuration;
    }

    public final Long getMinDuration() {
        return this.minDuration;
    }

    public final AlbumSelectSize getMinSelectSize() {
        return this.minSelectSize;
    }

    public final Anchor getNonCommerceAnchor() {
        return this.nonCommerceAnchor;
    }

    public final Integer getOriginModeChoice() {
        return this.originModeChoice;
    }

    public final AlbumSelectState getOutState() {
        return this.outState;
    }

    public final String getPhotoSource() {
        return this.photoSource;
    }

    public final PixelRequireMaterial getPixelRequireMaterial() {
        return this.pixelRequireMaterial;
    }

    public final String getPlusIconType() {
        return this.plusIconType;
    }

    public final ArrayList<String> getPreSelectMediaPaths() {
        return this.preSelectMediaPaths;
    }

    public final AlbumRecommendModel getRecommendModel() {
        return this.recommendModel;
    }

    public final RecordInspireModel getRecordInspireModel() {
        return this.recordInspireModel;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final AlbumSearchTagModel getSearchTagModel() {
        return this.searchTagModel;
    }

    public final ArrayList<EditMediaModel> getSelectedModels() {
        return this.selectedModels;
    }

    public final ShootPlaylistAnchorConfig getShootPlaylistAnchorConfig() {
        return this.shootPlaylistAnchorConfig;
    }

    public final Boolean getShowAlbumSearchBar() {
        return this.showAlbumSearchBar;
    }

    public final Boolean getSkipCheckLogin() {
        return this.skipCheckLogin;
    }

    public final Long getSlotDuration() {
        return this.slotDuration;
    }

    public final String getTopSubTitleContent() {
        return this.topSubTitleContent;
    }

    public final String getUploadMethod() {
        return this.uploadMethod;
    }

    public final ArrayList<TarotProcessorScene> getVideoPipeline() {
        return this.videoPipeline;
    }

    public final Boolean isOrder() {
        return this.isOrder;
    }

    public final Boolean isPreSelectReally() {
        return this.isPreSelectReally;
    }

    public static final class Companion {
        public final List<Field> getFIELDS() {
            return AlbumComposerCompat.FIELDS$delegate.getValue();
        }
    }

    public AlbumComposerCompat() {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.requestCode = -1;
    }

    public final void setAdvEffectStr(String str) {
        this.advEffectStr = str;
    }

    public final void setAigcLegalHintContent(String str) {
        this.aigcLegalHintContent = str;
    }

    public final void setAlbumMaxImageSize(AlbumMaxImageSize albumMaxImageSize) {
        this.albumMaxImageSize = albumMaxImageSize;
    }

    public final void setAlgorithmFilter(AlbumAlgorithmFilter albumAlgorithmFilter) {
        this.algorithmFilter = albumAlgorithmFilter;
    }

    public final void setBindChallengeId(String str) {
        this.bindChallengeId = str;
    }

    public final void setBindMusicId(String str) {
        this.bindMusicId = str;
    }

    public final void setCountLimitToast(AlbumCountLimitToast albumCountLimitToast) {
        this.countLimitToast = albumCountLimitToast;
    }

    public final void setCustomBundle(Bundle bundle) {
        this.customBundle = bundle;
    }

    public final void setCustomFlag(Integer num) {
        this.customFlag = num;
    }

    public final void setEditType(String str) {
        this.editType = str;
    }

    public final void setEnableBottomDocker(Boolean bool) {
        this.enableBottomDocker = bool;
    }

    public final void setEnablePermissionTips(Boolean bool) {
        this.enablePermissionTips = bool;
    }

    public final void setEnableStartAnimation(Boolean bool) {
        this.enableStartAnimation = bool;
    }

    public final void setEnterMvDetailMethod(String str) {
        this.enterMvDetailMethod = str;
    }

    public final void setForceImageModeCanSwitchVideo(Boolean bool) {
        this.forceImageModeCanSwitchVideo = bool;
    }

    public final void setForceLandingImageMode(Boolean bool) {
        this.forceLandingImageMode = bool;
    }

    public final void setHintTextSizeSp(Float f) {
        this.hintTextSizeSp = f;
    }

    public final void setIgnoreCountLimitForPhoto(Boolean bool) {
        this.ignoreCountLimitForPhoto = bool;
    }

    public final void setImagePipeline(ArrayList<TarotProcessorScene> arrayList) {
        this.imagePipeline = arrayList;
    }

    public final void setImageRatio(AlbumImageRatio albumImageRatio) {
        this.imageRatio = albumImageRatio;
    }

    public final void setItemIconMode(AlbumItemIconMode albumItemIconMode) {
        this.itemIconMode = albumItemIconMode;
    }

    public final void setMaterialSource(String str) {
        this.materialSource = str;
    }

    public final void setMaxDuration(Long l) {
        this.maxDuration = l;
    }

    public final void setMinDuration(Long l) {
        this.minDuration = l;
    }

    public final void setMinSelectSize(AlbumSelectSize albumSelectSize) {
        this.minSelectSize = albumSelectSize;
    }

    public final void setNonCommerceAnchor(Anchor anchor) {
        this.nonCommerceAnchor = anchor;
    }

    public final void setOrder(Boolean bool) {
        this.isOrder = bool;
    }

    public final void setOriginModeChoice(Integer num) {
        this.originModeChoice = num;
    }

    public final void setOutState(AlbumSelectState albumSelectState) {
        this.outState = albumSelectState;
    }

    public final void setPhotoSource(String str) {
        this.photoSource = str;
    }

    public final void setPixelRequireMaterial(PixelRequireMaterial pixelRequireMaterial) {
        this.pixelRequireMaterial = pixelRequireMaterial;
    }

    public final void setPlusIconType(String str) {
        this.plusIconType = str;
    }

    public final void setPreSelectMediaPaths(ArrayList<String> arrayList) {
        this.preSelectMediaPaths = arrayList;
    }

    public final void setPreSelectReally(Boolean bool) {
        this.isPreSelectReally = bool;
    }

    public final void setRecommendModel(AlbumRecommendModel albumRecommendModel) {
        this.recommendModel = albumRecommendModel;
    }

    public final void setRecordInspireModel(RecordInspireModel recordInspireModel) {
        this.recordInspireModel = recordInspireModel;
    }

    public final void setRequestCode(int i) {
        this.requestCode = i;
    }

    public final void setSearchTagModel(AlbumSearchTagModel albumSearchTagModel) {
        this.searchTagModel = albumSearchTagModel;
    }

    public final void setSelectedModels(ArrayList<EditMediaModel> arrayList) {
        this.selectedModels = arrayList;
    }

    public final void setShootPlaylistAnchorConfig(ShootPlaylistAnchorConfig shootPlaylistAnchorConfig) {
        this.shootPlaylistAnchorConfig = shootPlaylistAnchorConfig;
    }

    public final void setShowAlbumSearchBar(Boolean bool) {
        this.showAlbumSearchBar = bool;
    }

    public final void setSkipCheckLogin(Boolean bool) {
        this.skipCheckLogin = bool;
    }

    public final void setSlotDuration(Long l) {
        this.slotDuration = l;
    }

    public final void setTopSubTitleContent(String str) {
        this.topSubTitleContent = str;
    }

    public final void setUploadMethod(String str) {
        this.uploadMethod = str;
    }

    public final void setVideoPipeline(ArrayList<TarotProcessorScene> arrayList) {
        this.videoPipeline = arrayList;
    }

    public final void copyFrom(AlbumComposer albumComposer) {
        if (albumComposer == null) {
            return;
        }
        for (Field field : Companion.getFIELDS()) {
            try {
                field.set(this, field.get(albumComposer));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.al.AlbumComposerCompat", "copyFrom", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
