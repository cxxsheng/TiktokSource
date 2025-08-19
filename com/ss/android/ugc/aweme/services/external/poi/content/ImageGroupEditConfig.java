package com.ss.android.ugc.aweme.services.external.poi.content;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ImageGroupEditConfig {
    public static final Companion Companion = new Companion();
    public List<String> allowList;
    public List<String> contributeImageList;
    public BaseShortVideoContext editModel;
    public int initialProgressIndex;
    public Boolean isAutoPlay;
    public MusicModel musicModel;
    public boolean showMusic;
    public List<String> sourceImagePath;
    public boolean withMusic;

    public static final class Builder {
        public List<String> allowList;
        public List<String> contributeImageList;
        public BaseShortVideoContext editModel;
        public int initialProgressIndex;
        public Boolean isAutoPlay;
        public MusicModel musicModel;
        public boolean showMusic;
        public List<String> sourceImagePath = CollectionsKt__CollectionsKt.emptyList();
        public boolean withMusic;

        public final List<String> getAllowList() {
            return this.allowList;
        }

        public final List<String> getContributeImageList() {
            return this.contributeImageList;
        }

        public final BaseShortVideoContext getEditModel() {
            return this.editModel;
        }

        public final int getInitialProgressIndex() {
            return this.initialProgressIndex;
        }

        public final MusicModel getMusicModel() {
            return this.musicModel;
        }

        public final boolean getShowMusic() {
            return this.showMusic;
        }

        public final List<String> getSourceImagePath() {
            return this.sourceImagePath;
        }

        public final boolean getWithMusic() {
            return this.withMusic;
        }

        public final Boolean isAutoPlay() {
            return this.isAutoPlay;
        }

        public final ImageGroupEditConfig build() {
            return new ImageGroupEditConfig(this);
        }

        public final void setAllowList(List<String> list) {
            this.allowList = list;
        }

        public final void setAutoPlay(Boolean bool) {
            this.isAutoPlay = bool;
        }

        public final void setContributeImageList(List<String> list) {
            this.contributeImageList = list;
        }

        public final void setEditModel(BaseShortVideoContext baseShortVideoContext) {
            this.editModel = baseShortVideoContext;
        }

        public final void setInitialProgressIndex(int i) {
            this.initialProgressIndex = i;
        }

        public final void setMusicModel(MusicModel musicModel) {
            this.musicModel = musicModel;
        }

        public final void setShowMusic(boolean z) {
            this.showMusic = z;
        }

        public final void setWithMusic(boolean z) {
            this.withMusic = z;
        }

        public final void setSourceImagePath(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.sourceImagePath = list;
        }
    }

    public final List<String> getAllowList() {
        return this.allowList;
    }

    public final List<String> getContributeImageList() {
        return this.contributeImageList;
    }

    public final BaseShortVideoContext getEditModel() {
        return this.editModel;
    }

    public final int getInitialProgressIndex() {
        return this.initialProgressIndex;
    }

    public final MusicModel getMusicModel() {
        return this.musicModel;
    }

    public final boolean getShowMusic() {
        return this.showMusic;
    }

    public final List<String> getSourceImagePath() {
        return this.sourceImagePath;
    }

    public final boolean getWithMusic() {
        return this.withMusic;
    }

    public final Boolean isAutoPlay() {
        return this.isAutoPlay;
    }

    public final void setAutoPlay(Boolean bool) {
        this.isAutoPlay = bool;
    }

    public static final class Companion {
        public final ImageGroupEditConfig build(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    public ImageGroupEditConfig(Builder builder) {
        this.sourceImagePath = CollectionsKt__CollectionsKt.emptyList();
        this.initialProgressIndex = builder.getInitialProgressIndex();
        this.sourceImagePath = builder.getSourceImagePath();
        this.withMusic = builder.getWithMusic();
        this.showMusic = builder.getShowMusic();
        this.musicModel = builder.getMusicModel();
        this.editModel = builder.getEditModel();
        this.allowList = builder.getAllowList();
        this.contributeImageList = builder.getContributeImageList();
        this.isAutoPlay = builder.isAutoPlay();
    }
}
