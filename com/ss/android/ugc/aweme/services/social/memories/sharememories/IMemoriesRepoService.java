package com.ss.android.ugc.aweme.services.social.memories.sharememories;

/* loaded from: classes5.dex */
public interface IMemoriesRepoService {

    public interface ITopOnlineFlashback {
        String getPreIconTypeShow();

        void storeIconTypeShow(String str);
    }

    ITopOnlineFlashback topOnlineFlashback();
}
