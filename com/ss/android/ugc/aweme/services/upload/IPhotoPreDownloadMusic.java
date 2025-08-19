package com.ss.android.ugc.aweme.services.upload;

import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.tools.utils.FileUtils;

/* loaded from: classes9.dex */
public interface IPhotoPreDownloadMusic {
    void firstMusicDownloadSuccess(MusicModel musicModel, String str);

    PhotoPreDownloadMusicData getPreDownloadMusicData();

    public static final class PhotoPreDownloadMusicData {
        public String musicFile;
        public MusicModel musicModel;

        public final String getMusicFile() {
            return this.musicFile;
        }

        public final MusicModel getMusicModel() {
            return this.musicModel;
        }

        public PhotoPreDownloadMusicData() {
            this(null, null);
        }

        public final boolean isDataValid() {
            String str;
            if (this.musicModel != null && (str = this.musicFile) != null && FileUtils.LIZJ(str)) {
                return true;
            }
            return false;
        }

        public final void setMusicFile(String str) {
            this.musicFile = str;
        }

        public final void setMusicModel(MusicModel musicModel) {
            this.musicModel = musicModel;
        }

        public PhotoPreDownloadMusicData(MusicModel musicModel, String str) {
            this.musicModel = musicModel;
            this.musicFile = str;
        }
    }
}
