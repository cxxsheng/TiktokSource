package com.ss.android.ugc.aweme.share.improve.strategy;

import X.AbstractC1082920eB5;
import X.AbstractC20673315oG;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareForbiddenChannel extends ForwardChannel {
    public final AbstractC1082920eB5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareForbiddenChannel(GrDownloadForbiddenChannel channel, AbstractC1082920eB5 commonModel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        this.b = commonModel;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        SocialIMViewModel socialIMViewModel = (SocialIMViewModel) this.b.LIZJ(SocialIMViewModel.class, null);
        if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.a) != null && (value = mutableLiveData.getValue()) != null && value.booleanValue()) {
            DmtToast.makeNeutralToast(context, "选择好友时不支持转发").show();
            return false;
        }
        return this.a.LJI(context, content);
    }
}
