package com.ss.android.ugc.aweme.music.service;

import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;

/* loaded from: classes23.dex */
public interface IFetchMusicDetailAndDownloadCallback {
    void onFailed(Exception exc);

    void onMusicModelInvalid(MusicBuzModel musicBuzModel);

    void onSuccess(String str, MusicBuzModel musicBuzModel);
}
