package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0T4D;
import X.InterfaceC747030TBy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public final /* synthetic */ class PermissionSettingItem$onCreate$7 extends FunctionReferenceImpl implements Function0<Boolean> {
    public PermissionSettingItem$onCreate$7(Object obj) {
        super(0, obj, PermissionSettingItem.class, "getBlockSettingChangeAction", "getBlockSettingChangeAction()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        DraftAndPublishApi draftAndPublishApi;
        InterfaceC747030TBy interfaceC747030TBy;
        PermissionSettingItem permissionSettingItem = (PermissionSettingItem) this.receiver;
        permissionSettingItem.getClass();
        boolean z = true;
        if (!C0T4D.LIZ() ? !((draftAndPublishApi = (DraftAndPublishApi) permissionSettingItem.LJIILIIL.getValue()) == null || !draftAndPublishApi.isPublishing()) : !((interfaceC747030TBy = (InterfaceC747030TBy) permissionSettingItem.LJIILJJIL.getValue()) == null || !interfaceC747030TBy.isPublishing())) {
            CreativeStyleToastFactory.LJ(permissionSettingItem.LIZIZ.getActivity(), R.string.__res_0x7f117254, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
