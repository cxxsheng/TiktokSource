package com.ss.android.ugc.aweme.shortvideo.editmodel;

import X.C750630TPu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.DuetModel;

/* loaded from: classes11.dex */
public final class EditDuetModel extends DuetModel {
    public static final C750630TPu Companion = new Object() { // from class: X.0TPu
    };
    public User duetAuthor;
    public String duetHashTag;
    public User reactionAuthor;
    public boolean successEnableAEC;
    public float suggestHumanVolume;
    public float suggestVideoVolume;
    public TuningData tuningData;

    public final User getDuetAuthor() {
        return this.duetAuthor;
    }

    public final String getDuetHashTag() {
        return this.duetHashTag;
    }

    public final User getReactionAuthor() {
        return this.reactionAuthor;
    }

    public final boolean getSuccessEnableAEC() {
        return this.successEnableAEC;
    }

    public final float getSuggestHumanVolume() {
        return this.suggestHumanVolume;
    }

    public final float getSuggestVideoVolume() {
        return this.suggestVideoVolume;
    }

    public final TuningData getTuningData() {
        return this.tuningData;
    }

    public final boolean duetFilesExist() {
        if (FileUtils.LIZJ(getDuetAudioPath()) && FileUtils.LIZJ(getDuetVideoPath())) {
            return true;
        }
        return false;
    }

    public final boolean isDuet() {
        boolean z;
        String duetItemId = getDuetItemId();
        if (duetItemId != null && duetItemId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean isImageDuet() {
        Integer materialMediaType;
        Integer materialMediaType2 = getMaterialMediaType();
        if ((materialMediaType2 != null && materialMediaType2.intValue() == 1) || ((materialMediaType = getMaterialMediaType()) != null && materialMediaType.intValue() == 2)) {
            return true;
        }
        return false;
    }

    public EditDuetModel() {
        super(null, "", null, null, "", "", null, 0, 0, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.suggestHumanVolume = 1.0f;
        this.suggestVideoVolume = 1.0f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final String getDuetLayoutLogMode() {
        String duetLayoutMode;
        if (getDuetLayoutMode() != null && (duetLayoutMode = getDuetLayoutMode()) != null) {
            switch (duetLayoutMode.hashCode()) {
                case -1984141450:
                    if (duetLayoutMode.equals("vertical")) {
                        return "4";
                    }
                    break;
                case 346401221:
                    if (duetLayoutMode.equals("picture_in_picture")) {
                        return "3";
                    }
                    break;
                case 1387629604:
                    if (duetLayoutMode.equals("horizontal")) {
                        return ProfileManager.VERSION;
                    }
                    break;
                case 1415681320:
                    if (duetLayoutMode.equals("green_screen")) {
                        return "2";
                    }
                    break;
            }
        }
        return null;
    }

    public final void setDuetAuthor(User user) {
        this.duetAuthor = user;
    }

    public final void setDuetHashTag(String str) {
        this.duetHashTag = str;
    }

    public final void setReactionAuthor(User user) {
        this.reactionAuthor = user;
    }

    public final void setSuccessEnableAEC(boolean z) {
        this.successEnableAEC = z;
    }

    public final void setSuggestHumanVolume(float f) {
        this.suggestHumanVolume = f;
    }

    public final void setSuggestVideoVolume(float f) {
        this.suggestVideoVolume = f;
    }

    public final void setTuningData(TuningData tuningData) {
        this.tuningData = tuningData;
    }
}
