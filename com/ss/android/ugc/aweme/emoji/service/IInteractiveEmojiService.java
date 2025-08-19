package com.ss.android.ugc.aweme.emoji.service;

import X.InterfaceC1740140vH7;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;

/* loaded from: classes29.dex */
public interface IInteractiveEmojiService {
    void addInteractiveObserver(InterfaceC1740140vH7 interfaceC1740140vH7);

    List<Emoji> getInteractiveEmojiShowData();

    Resources getInteractiveResource();

    void tryDownloadInteractiveResource();
}
