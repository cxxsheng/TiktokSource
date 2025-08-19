package com.ss.android.ugc.aweme.avatarpreview;

import X.C0ZPO;
import X.C0ZTR;
import X.C0ZTS;
import X.C1EWD;
import X.C280530AsK;
import X.C916150Zq6;
import X.InterfaceC19498211Ab;
import X.InterfaceC916180Zq9;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.ViewParent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamCutPosition;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState;
import com.ss.android.ugc.aweme.live.avatarPreview.FacePositionApi;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveAvatarPreviewManager implements InterfaceC19498211Ab {
    public static final /* synthetic */ int LJFF = 0;
    public final Context LIZ;
    public C0ZTR LIZIZ;
    public final FacePositionApi LIZJ;
    public String LIZLLL;
    public Disposable LJ;

    @Override // X.InterfaceC19498211Ab
    public final C0ZTR LIZIZ() {
        C0ZTR c0ztr = new C0ZTR(this.LIZ);
        this.LIZIZ = c0ztr;
        return c0ztr;
    }

    @Override // X.InterfaceC19498211Ab
    public final void stopPlay() {
        C0ZTR c0ztr = this.LIZIZ;
        if (c0ztr != null) {
            C1EWD.LIZJ(4, "AvatarPreviewView", "stopPlay, send PAUSE");
            LivePlayerView livePlayerView = c0ztr.i;
            if (livePlayerView != null) {
                livePlayerView.stop();
            }
            InterfaceC916180Zq9 interfaceC916180Zq9 = c0ztr.k;
            if (interfaceC916180Zq9 != null) {
                interfaceC916180Zq9.LJIL(AvatarPreviewState.PAUSE);
            }
        }
    }

    @Override // X.InterfaceC19498211Ab
    public final void unbind() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
        C0ZTR c0ztr = this.LIZIZ;
        if (c0ztr != null) {
            c0ztr.LJFF();
        }
        this.LIZLLL = null;
    }

    public LiveAvatarPreviewManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        this.LIZJ = (FacePositionApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(FacePositionApi.class);
    }

    @Override // X.InterfaceC19498211Ab
    public final void LIZJ(User user, boolean z) {
        ViewParent parent;
        C0ZTR c0ztr;
        C0ZTR c0ztr2 = this.LIZIZ;
        String uid = null;
        if (c0ztr2 != null) {
            parent = c0ztr2.getParent();
        } else {
            parent = null;
        }
        if (parent == null) {
            C1EWD.LIZJ(4, "LiveAvatarPreviewManager", "startPLay_error: avatarStreamView not attached");
            return;
        }
        if (user != null) {
            uid = user.getUid();
            if (user != null && (user.isBlock || user.isBlocked())) {
                C1EWD.LIZJ(4, "LiveAvatarPreviewManager", "startPLay_error: user is block or blocked");
                return;
            }
        }
        if (z) {
            if (uid != null && Intrinsics.areEqual(uid, this.LIZLLL) && (c0ztr = this.LIZIZ) != null) {
                c0ztr.LJ();
                return;
            }
            return;
        }
        C0ZTR c0ztr3 = this.LIZIZ;
        if (c0ztr3 == null) {
            return;
        }
        c0ztr3.LJ();
    }

    @Override // X.InterfaceC19498211Ab
    public final void LIZ(Room room, C916150Zq6 previewConfig, InterfaceC916180Zq9 interfaceC916180Zq9) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(previewConfig, "previewConfig");
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        this.LIZLLL = ownerUserIdString;
        if (room == null) {
            C1EWD.LIZJ(4, "LiveAvatarPreviewManager", "null room, can't play");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start bind; needRequestApi=");
        sb.append(previewConfig.LIZIZ);
        sb.append(", resolution=");
        sb.append(previewConfig.LIZJ);
        sb.append(", shareToOther=");
        sb.append(previewConfig.LIZLLL);
        sb.append(", shareFromOther=");
        sb.append(previewConfig.LJ);
        C1EWD.LIZJ(4, "LiveAvatarPreviewManager", StringBuilderCache.release(sb));
        if (previewConfig.LIZIZ) {
            if (!C280530AsK.LIZIZ(this.LIZLLL)) {
                C1EWD.LIZJ(4, "LiveAvatarPreviewManager", "invalid anchorId, can't request");
                return;
            }
            FacePositionApi facePositionApi = this.LIZJ;
            long roomId = room.getRoomId();
            String ownerUserIdString2 = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
            this.LJ = facePositionApi.facePosition(roomId, ownerUserIdString2, room.getStreamId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS100S0400000_22(room, previewConfig, this, interfaceC916180Zq9, 12), 129), new AConsumerS109S0100000_22((Function1) AFLambdaS358S0000000_6.get$arr$(264), 129));
            return;
        }
        StreamCutPosition streamCutPosition = previewConfig.LIZ;
        if (streamCutPosition == null) {
            streamCutPosition = new StreamCutPosition();
        }
        double x2 = streamCutPosition.getX2() - streamCutPosition.getX1();
        double y2 = streamCutPosition.getY2() - streamCutPosition.getY1();
        if (x2 > 0.0d && y2 > 0.0d) {
            C0ZTS c0zts = new C0ZTS(new C0ZPO((float) streamCutPosition.getX1(), (float) streamCutPosition.getY1(), (float) x2, (float) y2), previewConfig.LIZJ, false, previewConfig.LIZLLL, previewConfig.LJ);
            C0ZTR c0ztr = this.LIZIZ;
            if (c0ztr != null) {
                c0ztr.LIZ(room, c0zts, interfaceC916180Zq9);
            }
        } else {
            C0ZTS c0zts2 = new C0ZTS(null, previewConfig.LIZJ, true, previewConfig.LIZLLL, previewConfig.LJ);
            C0ZTR c0ztr2 = this.LIZIZ;
            if (c0ztr2 != null) {
                c0ztr2.LIZ(room, c0zts2, interfaceC916180Zq9);
            }
        }
        if (interfaceC916180Zq9 != null) {
            interfaceC916180Zq9.onDataReady();
        }
    }
}
