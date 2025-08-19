package com.ss.android.ugc.aweme.feed.ui.shareim.bean;

import X.C1083260eBd;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoShareToDailyIMContact extends IMContact {
    public final OptionAction optionAction;
    public final C1083260eBd v2;

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public UrlModel getDisplayAvatar() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getDisplayName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getNickName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getSecUid() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String getUserName() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IMContact
    public String toUidString() {
        return null;
    }

    public final OptionAction getOptionAction() {
        return this.optionAction;
    }

    public final C1083260eBd getV2() {
        return this.v2;
    }

    public VideoShareToDailyIMContact(C1083260eBd v2, OptionAction optionAction) {
        Intrinsics.checkNotNullParameter(v2, "v2");
        Intrinsics.checkNotNullParameter(optionAction, "optionAction");
        this.v2 = v2;
        this.optionAction = optionAction;
    }
}
