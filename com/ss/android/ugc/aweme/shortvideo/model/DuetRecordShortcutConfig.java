package com.ss.android.ugc.aweme.shortvideo.model;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DuetRecordShortcutConfig {
    public String activityExtraJsonContent;
    public String activityMobJsonContent;
    public Integer activityVideoType;
    public String challengeId;
    public String commentVideoConfig;
    public String commerceDataJson;
    public Activity context;
    public String creationId;
    public String duetEntranceAwemeId;
    public Aweme duetFromAweme;
    public String duetFromAwemeId;
    public String duetGroupId;
    public String duetOriginalGroupId;
    public Integer duetVideoDuration;
    public Boolean enableMicOnStart;
    public String enterFrom;
    public String enterMethod;
    public Boolean isDuetSing;
    public Integer originDuetPhotosCurPos;
    public String originDuetResourceUri;
    public String shootWay;
    public String stickerId;
    public SwitchMain switchMain;

    public static final class Builder {
        public DuetRecordShortcutConfig config;

        public final DuetRecordShortcutConfig build() {
            return this.config;
        }

        public Builder() {
            this.config = new DuetRecordShortcutConfig();
        }

        public final Builder activityExtraJsonContent(String str) {
            this.config.LJJ(str);
            return this;
        }

        public final Builder activityMobContent(String str) {
            this.config.LJJI(str);
            return this;
        }

        public final Builder challengeId(String str) {
            this.config.LJJII(str);
            return this;
        }

        public final Builder commentVideoConfig(String str) {
            this.config.LJJIII(str);
            return this;
        }

        public final Builder commerceModel(String str) {
            this.config.LJJIIJ(str);
            return this;
        }

        public final Builder context(Activity activity) {
            this.config.LJJIIJZLJL(activity);
            return this;
        }

        public final Builder creationId(String str) {
            this.config.LJJIIZ(str);
            return this;
        }

        public final Builder duetEntranceAwemeId(String str) {
            this.config.LJJIIZI(str);
            return this;
        }

        public final Builder duetFromAweme(Aweme aweme) {
            this.config.LJJIJ(aweme);
            return this;
        }

        public final Builder duetFromAwemeId(String str) {
            this.config.LJJIJIIJI(str);
            return this;
        }

        public final Builder duetGroupId(String str) {
            this.config.LJJIJIIJIL(str);
            return this;
        }

        public final Builder duetOriginalGroupId(String str) {
            this.config.LJJIJIL(str);
            return this;
        }

        public final Builder duetVideoDuration(Integer num) {
            this.config.LJJIJLIJ(num);
            return this;
        }

        public final Builder enableMicOnStart(Boolean bool) {
            this.config.LJJIL(bool);
            return this;
        }

        public final Builder enterFrom(String str) {
            this.config.LJJIZ(str);
            return this;
        }

        public final Builder enterMethod(String str) {
            this.config.LJJJ(str);
            return this;
        }

        public final Builder isDuetSing(Boolean bool) {
            this.config.LJJIJL(bool);
            return this;
        }

        public final Builder originDuetPhotosCurPos(Integer num) {
            this.config.LJJJI(num);
            return this;
        }

        public final Builder originDuetResourceUri(String str) {
            this.config.LJJJIL(str);
            return this;
        }

        public final Builder shootWay(String str) {
            this.config.LJJJJ(str);
            return this;
        }

        public final Builder stickerId(String str) {
            this.config.LJJJJI(str);
            return this;
        }

        public final Builder switchMain(SwitchMain switchMain) {
            this.config.LJJJJIZL(switchMain);
            return this;
        }

        public final Builder activityVideoType(int i) {
            this.config.LJJIFFI(Integer.valueOf(i));
            return this;
        }

        public Builder(DuetRecordShortcutConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.config = config;
        }
    }

    public final String LIZ() {
        return this.activityExtraJsonContent;
    }

    public final String LIZIZ() {
        return this.activityMobJsonContent;
    }

    public final Integer LIZJ() {
        return this.activityVideoType;
    }

    public final String LIZLLL() {
        return this.challengeId;
    }

    public final String LJ() {
        return this.commentVideoConfig;
    }

    public final String LJFF() {
        return this.commerceDataJson;
    }

    public final Activity LJI() {
        return this.context;
    }

    public final String LJII() {
        return this.creationId;
    }

    public final String LJIIIIZZ() {
        return this.duetEntranceAwemeId;
    }

    public final Aweme LJIIIZ() {
        return this.duetFromAweme;
    }

    public final String LJIIJ() {
        return this.duetFromAwemeId;
    }

    public final String LJIIJJI() {
        return this.duetGroupId;
    }

    public final String LJIIL() {
        return this.duetOriginalGroupId;
    }

    public final Integer LJIILIIL() {
        return this.duetVideoDuration;
    }

    public final Boolean LJIILJJIL() {
        return this.enableMicOnStart;
    }

    public final String LJIILL() {
        return this.enterFrom;
    }

    public final String LJIILLIIL() {
        return this.enterMethod;
    }

    public final Integer LJIIZILJ() {
        return this.originDuetPhotosCurPos;
    }

    public final String LJIJ() {
        return this.originDuetResourceUri;
    }

    public final String LJIJI() {
        return this.shootWay;
    }

    public final String LJIJJ() {
        return this.stickerId;
    }

    public final SwitchMain LJIJJLI() {
        return this.switchMain;
    }

    public final Boolean LJIL() {
        return this.isDuetSing;
    }

    public final void LJJ(String str) {
        this.activityExtraJsonContent = str;
    }

    public final void LJJI(String str) {
        this.activityMobJsonContent = str;
    }

    public final void LJJIFFI(Integer num) {
        this.activityVideoType = num;
    }

    public final void LJJII(String str) {
        this.challengeId = str;
    }

    public final void LJJIII(String str) {
        this.commentVideoConfig = str;
    }

    public final void LJJIIJ(String str) {
        this.commerceDataJson = str;
    }

    public final void LJJIIJZLJL(Activity activity) {
        this.context = activity;
    }

    public final void LJJIIZ(String str) {
        this.creationId = str;
    }

    public final void LJJIIZI(String str) {
        this.duetEntranceAwemeId = str;
    }

    public final void LJJIJ(Aweme aweme) {
        this.duetFromAweme = aweme;
    }

    public final void LJJIJIIJI(String str) {
        this.duetFromAwemeId = str;
    }

    public final void LJJIJIIJIL(String str) {
        this.duetGroupId = str;
    }

    public final void LJJIJIL(String str) {
        this.duetOriginalGroupId = str;
    }

    public final void LJJIJL(Boolean bool) {
        this.isDuetSing = bool;
    }

    public final void LJJIJLIJ(Integer num) {
        this.duetVideoDuration = num;
    }

    public final void LJJIL(Boolean bool) {
        this.enableMicOnStart = bool;
    }

    public final void LJJIZ(String str) {
        this.enterFrom = str;
    }

    public final void LJJJ(String str) {
        this.enterMethod = str;
    }

    public final void LJJJI(Integer num) {
        this.originDuetPhotosCurPos = num;
    }

    public final void LJJJIL(String str) {
        this.originDuetResourceUri = str;
    }

    public final void LJJJJ(String str) {
        this.shootWay = str;
    }

    public final void LJJJJI(String str) {
        this.stickerId = str;
    }

    public final void LJJJJIZL(SwitchMain switchMain) {
        this.switchMain = switchMain;
    }
}
