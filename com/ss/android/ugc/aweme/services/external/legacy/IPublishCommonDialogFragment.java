package com.ss.android.ugc.aweme.services.external.legacy;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;

/* loaded from: classes48.dex */
public interface IPublishCommonDialogFragment {
    void addPublishModel(PublishModel publishModel);

    void attachPublishComponent(BaseComponent<ViewModel> baseComponent);

    PublishCallback getPublishCallback();

    void hide();

    void show(FragmentManager fragmentManager, String str, int i, IPublishCommonDialogCallback iPublishCommonDialogCallback);
}
