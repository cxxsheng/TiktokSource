package com.ss.android.ugc.aweme.ml.video.channel.card.playable.cover;

import X.C09DR;
import X.C0Y56;
import X.C0YXE;
import X.C1B6F;
import X.C2227308hI;
import X.C869430Xww;
import X.C870910XzK;
import X.C942350aWM;
import X.InterfaceC1683600tnv;
import X.InterfaceC1684060tof;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PlayableCoverViewPresenter extends OBasePlayerPresenter {
    public final boolean b;
    public final boolean c;
    public InterfaceC1684060tof f;
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS852S0100000_21(this, 793));
    public final Lazy e = FeedDescExternalKt.LIZLLL(new ALambdaS852S0100000_21(this, 794));
    public final Lazy g = FeedDescExternalKt.LIZLLL(new ALambdaS852S0100000_21(this, 792));

    public final void T() {
        getQuery().visible();
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView;
        SmartImageView realImageView;
        this.a = null;
        View view = getView();
        if ((view instanceof MLCoverLoadWithColorImageView) && (mLCoverLoadWithColorImageView = (MLCoverLoadWithColorImageView) view) != null && (realImageView = mLCoverLoadWithColorImageView.getRealImageView()) != null) {
            realImageView.setImageDrawable(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0Y56 c0y56;
        InterfaceC1684060tof playModel;
        SmartImageView realImageView;
        UrlModel urlModelLJII;
        Drawable drawableLIZLLL;
        Aweme aweme;
        String str;
        String aid;
        String aid2;
        String str2;
        Drawable drawableLJ;
        Aweme aweme2;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C09DR player;
        QArchLiveData<Integer> qArchLiveData;
        InterfaceC1683600tnv interfaceC1683600tnv;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str3;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        InterfaceC1683600tnv interfaceC1683600tnv2;
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView;
        super.onBind(qModel);
        Integer value = null;
        if ((qModel instanceof C0Y56) && (c0y56 = (C0Y56) qModel) != null && (playModel = c0y56.getPlayModel()) != null) {
            this.f = playModel;
            View view = getView();
            if ((view instanceof MLCoverLoadWithColorImageView) && (mLCoverLoadWithColorImageView = (MLCoverLoadWithColorImageView) view) != null) {
                realImageView = mLCoverLoadWithColorImageView.getRealImageView();
            } else {
                realImageView = null;
            }
            InterfaceC1684060tof interfaceC1684060tof = this.f;
            if (interfaceC1684060tof != null && (urlModelLJII = interfaceC1684060tof.LJII()) != null) {
                InterfaceC1684060tof interfaceC1684060tof2 = this.f;
                if (interfaceC1684060tof2 != null) {
                    drawableLIZLLL = interfaceC1684060tof2.LIZLLL();
                } else {
                    drawableLIZLLL = null;
                }
                if (this.b) {
                    getQuery().gone();
                } else {
                    T();
                }
                InterfaceC1684060tof interfaceC1684060tof3 = this.f;
                if ((interfaceC1684060tof3 instanceof InterfaceC1683600tnv) && (interfaceC1683600tnv2 = (InterfaceC1683600tnv) interfaceC1684060tof3) != null) {
                    aweme = interfaceC1683600tnv2.getAweme();
                } else {
                    aweme = null;
                }
                Pair[] pairArr = new Pair[4];
                String str4 = "";
                if (aweme == null || (lVideoBriefStruct2 = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct2.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("album_id", str);
                if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (str3 = episodeInfoStructNew.episodeId) != null) {
                    str4 = str3;
                }
                pairArr[1] = TuplesKt.to("episode_id", str4);
                pairArr[2] = TuplesKt.to("enter_method", "playable");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, "pad_ml_watch_history_data")) {
                    str2 = "mediumvideo_history_watch_page";
                } else {
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid2, "pad_ml_recommend_user_data")) {
                        str2 = "mediumvideo_recommend_user_page";
                    } else if (!C942350aWM.LJI(aweme) && !C942350aWM.LJFF(aweme) && !C942350aWM.LIZLLL(aweme)) {
                        str2 = "large_card";
                    } else {
                        str2 = "live_large_card";
                    }
                }
                pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                InterfaceC1684060tof interfaceC1684060tof4 = this.f;
                if (interfaceC1684060tof4 != null) {
                    drawableLJ = interfaceC1684060tof4.LJ();
                } else {
                    drawableLJ = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJII));
                lightenImageRequestBuilderLoad.into(realImageView);
                lightenImageRequestBuilderLoad.with(getQContext().context());
                lightenImageRequestBuilderLoad.LJIIZILJ = drawableLIZLLL;
                lightenImageRequestBuilderLoad.LJIJJ = drawableLJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("oplayer_");
                sb.append(DPlayerScene.ML_VIDEO_CHANNEL);
                lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
                View viewRootView = getQContext().getUiManager().rootView();
                InterfaceC1684060tof interfaceC1684060tof5 = this.f;
                if ((interfaceC1684060tof5 instanceof InterfaceC1683600tnv) && (interfaceC1683600tnv = (InterfaceC1683600tnv) interfaceC1684060tof5) != null) {
                    aweme2 = interfaceC1683600tnv.getAweme();
                } else {
                    aweme2 = null;
                }
                C0YXE c0yxe = (C0YXE) this.g.getValue();
                if (c0yxe != null && (qArchLiveData = c0yxe.i) != null) {
                    value = qArchLiveData.getValue();
                }
                C1B6F.LIZ(lightenImageRequestBuilderLoad, realImageView, viewRootView, mapMapOf, aweme2, null, AFLambdaS319S0000000_21.get$arr$(390), null, null, null, value);
                if (this.c) {
                    InterfaceC1684230tow interfaceC1684230tow = this.a;
                    if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                        player.LJLZ((C869430Xww) this.d.getValue());
                    }
                    InterfaceC1684230tow interfaceC1684230tow2 = this.a;
                    if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null) {
                        interfaceC1684120tolLIZJ.LLIIJI((C870910XzK) this.e.getValue());
                    }
                }
            }
        }
    }

    public PlayableCoverViewPresenter(boolean z, boolean z2) {
        this.b = z;
        this.c = z2;
    }
}
