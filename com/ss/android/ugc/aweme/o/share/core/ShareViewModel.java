package com.ss.android.ugc.aweme.o.share.core;

import X.C0XN0;
import X.C1341520kuB;
import X.C1341530kuC;
import X.C1345840l19;
import X.C1HGI;
import X.InterfaceC1319850kLE;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import com.ss.android.ugc.aweme.o.share.util.ShareEventDispatcher;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class ShareViewModel extends C0XN0 {
    public String a;
    public InterfaceC1319850kLE b;
    public WeakReference<QContext> c;
    public final MutableLiveData<C1345840l19> d;
    public final ShareEventDispatcher e;
    public C1341530kuC f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareViewModel(ViewModelProvider.Factory factory) {
        super(factory);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = "unknown";
        this.d = new MutableLiveData<>();
        this.e = new ShareEventDispatcher();
        this.f = C1341520kuB.LIZIZ(LoggerType.SHARE);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMFakeWriteAwemeShareCountEvent iMFakeWriteAwemeShareCountEvent) {
        Long shareCount;
        AwemeStatistics statistics;
        String strLIZIZ;
        Aweme aweme;
        Aweme aweme2;
        String aid = null;
        if (iMFakeWriteAwemeShareCountEvent != null && iMFakeWriteAwemeShareCountEvent.getAid() != null && (shareCount = iMFakeWriteAwemeShareCountEvent.getShareCount()) != null) {
            long jLongValue = shareCount.longValue();
            InterfaceC1319850kLE interfaceC1319850kLE = this.b;
            if (interfaceC1319850kLE != null && (aweme2 = interfaceC1319850kLE.getAweme()) != null) {
                statistics = aweme2.getStatistics();
            } else {
                statistics = null;
            }
            long addCount = jLongValue + iMFakeWriteAwemeShareCountEvent.getAddCount();
            if (statistics != null) {
                String aid2 = iMFakeWriteAwemeShareCountEvent.getAid();
                InterfaceC1319850kLE interfaceC1319850kLE2 = this.b;
                if (interfaceC1319850kLE2 != null && (aweme = interfaceC1319850kLE2.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (TextUtils.equals(aid2, aid)) {
                    statistics.setShareCount(addCount);
                    MutableLiveData<C1345840l19> mutableLiveData = this.d;
                    if (addCount > 0) {
                        strLIZIZ = C1HGI.LIZIZ(addCount);
                    } else {
                        strLIZIZ = "分享";
                    }
                    Intrinsics.checkNotNull(strLIZIZ);
                    mutableLiveData.postValue(new C1345840l19(strLIZIZ, addCount));
                }
            }
        }
    }
}
