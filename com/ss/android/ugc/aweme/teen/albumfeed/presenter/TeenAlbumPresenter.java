package com.ss.android.ugc.aweme.teen.albumfeed.presenter;

import X.C1305840jyd;
import X.C1305920jyl;
import X.C1306220jzF;
import X.C1306550jzm;
import X.InterfaceC1308480k2t;
import Y.AActionS589S0100000_28;
import Y.AConsumerS115S0100000_28;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumApi;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumRecentEvent;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS52S0210000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumPresenter {
    public final Lazy LIZ;
    public Disposable LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final C1306220jzF LIZ() {
        return (C1306220jzF) this.LIZ.getValue();
    }

    public TeenAlbumPresenter(TeenAlbumFeedFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28((TeenAmeBaseFragment) fragment, 658));
    }

    public final void LIZLLL(TeenAlbumInfo teenAlbumInfo) {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LJ(new C1306550jzm(teenAlbumInfo, TeenAlbumApi.LIZ(teenAlbumInfo), 0));
    }

    public final void LIZIZ(TeenAlbumInfo teenAlbumInfo) {
        if (this.LIZIZ != null) {
            return;
        }
        Boolean value = LIZ().g.getValue();
        if (value != null && value.booleanValue()) {
            LJ(new C1306550jzm(teenAlbumInfo, this.LIZJ, 1));
        } else {
            LIZ().f.setValue(-1);
        }
    }

    public final void LIZJ(TeenAlbumInfo teenAlbumInfo) {
        if (this.LIZIZ != null) {
            return;
        }
        Boolean value = LIZ().h.getValue();
        if (value != null && value.booleanValue()) {
            LJ(new C1306550jzm(teenAlbumInfo, this.LIZLLL, 2));
        } else {
            LIZ().e.setValue(-1);
        }
    }

    public final void LJ(C1306550jzm c1306550jzm) {
        String title;
        boolean z;
        if (TextUtils.isEmpty(c1306550jzm.LIZ())) {
            return;
        }
        int i = c1306550jzm.LIZJ;
        if (i == 0) {
            i = 2;
        }
        TeenAlbumInfo value = LIZ().u.getValue();
        if (value != null) {
            title = value.getTitle();
        } else {
            title = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(title, "");
        Lazy lazy = TeenAlbumApi.LIZ;
        String strLIZ = c1306550jzm.LIZ();
        int i2 = c1306550jzm.LIZIZ;
        int i3 = c1306550jzm.LIZLLL;
        if (c1306550jzm.LIZJ == 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = TeenAlbumApi.LIZIZ(i2, i, i3, strLIZ, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS589S0100000_28(this, 3)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS52S0210000_28(zAreEqual, this, c1306550jzm, 3), 98), new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(this, c1306550jzm, 77), 98));
    }

    public final void LJI(int i, int i2, Integer num) {
        if (num != null && (num.intValue() == 4 || num.intValue() == 3022005)) {
            i2 = -1;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    LIZ().e.setValue(Integer.valueOf(i2));
                    return;
                }
                return;
            }
            LIZ().f.setValue(Integer.valueOf(i2));
            return;
        }
        LIZ().d.setValue(Integer.valueOf(i2));
    }

    public final void LJFF(TeenAlbumInfo teenAlbumInfo, C1305840jyd c1305840jyd, TeenAlbumActivityVM teenAlbumActivityVM) {
        int iIntValue;
        String albumId;
        int iLIZ;
        long curPosition;
        boolean z;
        TeenAlbumStatus teenAlbumStatusCopy;
        InterfaceC1308480k2t interfaceC1308480k2t;
        List<Aweme> value = LIZ().a.getValue();
        Integer value2 = LIZ().l.getValue();
        if (value2 != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = -1;
        }
        if (teenAlbumInfo != null && value != null && iIntValue >= 0 && iIntValue < value.size() && (albumId = teenAlbumInfo.getAlbumId()) != null && albumId.length() != 0) {
            Aweme aweme = value.get(iIntValue);
            TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
            if (teenAlbumInfo2 != null) {
                iLIZ = C1305920jyl.LIZ(teenAlbumInfo2);
            } else {
                iLIZ = 0;
            }
            if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
                curPosition = interfaceC1308480k2t.getCurPosition();
            } else {
                curPosition = 0;
            }
            long j = curPosition / 1000;
            if (teenAlbumActivityVM != null) {
                z = teenAlbumActivityVM.h;
                if (z) {
                    iLIZ = 0;
                    j = 0;
                }
            } else {
                z = false;
            }
            TeenAlbumStatus status = teenAlbumInfo.getStatus();
            String pageToken = null;
            if (status != null) {
                teenAlbumStatusCopy = status.copy(status.currentEpisode, Integer.valueOf(iLIZ), status.totalEpisode, Long.valueOf(j), status.playTimes);
            } else {
                teenAlbumStatusCopy = null;
            }
            TeenAlbumInfo teenAlbumInfo3 = aweme.teenAlbumInfo;
            if (teenAlbumInfo3 != null) {
                pageToken = teenAlbumInfo3.getPageToken();
            }
            TeenAlbumInfo teenAlbumInfoCopy = teenAlbumInfo.copy(teenAlbumInfo.albumId, teenAlbumInfo.title, teenAlbumInfo.coverUrlModel, teenAlbumInfo.autoGenCover, teenAlbumInfo.dynamicCover, teenAlbumStatusCopy, teenAlbumInfo.orientation, teenAlbumInfo.icon, teenAlbumInfo.source, teenAlbumInfo.collectStatus, teenAlbumInfo.ipExtraInfo, teenAlbumInfo.fakeAlbumType, teenAlbumInfo.clipCover, pageToken);
            EventBusWrapper.post(new TeenAlbumRecentEvent(teenAlbumInfoCopy));
            Lazy lazy = TeenAlbumApi.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            int fakeAlbumType = teenAlbumInfo.getFakeAlbumType();
            Intrinsics.checkNotNullParameter(albumId, "albumId");
            ((TeenAlbumApi.ITeenAlbumApi) TeenAlbumApi.LIZ.getValue()).updateAlbumPlayRecord(albumId, aid, iLIZ, j, z, fakeAlbumType).subscribeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(teenAlbumInfoCopy, 384), 98), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(558), 98));
        }
    }
}
