package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0T4D;
import X.InterfaceC747030TBy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public final /* synthetic */ class VideoSyncSettingItem$clickSyncSetting$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public VideoSyncSettingItem$clickSyncSetting$1(Object obj) {
        super(0, obj, VideoSyncSettingItem.class, "getBlockSettingChangeAction", "getBlockSettingChangeAction()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        DraftAndPublishApi draftAndPublishApi;
        InterfaceC747030TBy interfaceC747030TBy;
        VideoSyncSettingItem videoSyncSettingItem = (VideoSyncSettingItem) this.receiver;
        videoSyncSettingItem.getClass();
        boolean z = true;
        if (!C0T4D.LIZ() ? !((draftAndPublishApi = (DraftAndPublishApi) videoSyncSettingItem.LJIIL.getValue()) == null || !draftAndPublishApi.isPublishing()) : !((interfaceC747030TBy = (InterfaceC747030TBy) videoSyncSettingItem.LJIILIIL.getValue()) == null || !interfaceC747030TBy.isPublishing())) {
            CreativeStyleToastFactory.LJ(videoSyncSettingItem.LIZIZ.getActivity(), R.string.__res_0x7f117254, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
