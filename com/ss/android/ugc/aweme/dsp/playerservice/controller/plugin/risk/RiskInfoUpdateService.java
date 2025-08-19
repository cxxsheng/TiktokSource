package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk;

import X.C1920200zxX;
import X.C19883912kE;
import X.C2194231AnS;
import X.C2194241AnT;
import X.C2194251AnU;
import X.C2194281AnX;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195511ApW;
import X.C2195581Apd;
import X.C2195731Aps;
import X.C559401zx;
import X.InterfaceC2194161AnL;
import X.InterfaceC2194271AnW;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195421ApN;
import X.InterfaceC2199061AvF;
import Y.AConsumerS131S0100000_44;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.DataSourceExtraType;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.DataSourceItemType;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.CommonRepo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS125S1200000_44;
import kotlin.jvm.internal.ALambdaS72S1300000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class RiskInfoUpdateService extends C2195731Aps implements InterfaceC2195421ApN, InterfaceC2199061AvF {
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(229));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(398));

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public final CopyOnWriteArraySet<String> LJJJLZIJ() {
        return (CopyOnWriteArraySet) this.c.getValue();
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ(this);
        }
        this.a.dispose();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.InterfaceC2195421ApN
    public final void LJJIIJZLJL(InterfaceC2194271AnW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((C2195511ApW) this.b.getValue()).LIZ(listener);
    }

    @Override // X.InterfaceC2195421ApN
    public final void LJJIJIL(InterfaceC2194271AnW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((C2195511ApW) this.b.getValue()).LIZ.remove(listener);
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJI(this);
        }
    }

    public static DataSourceItemType LJJJLL(C2194581Ao1 c2194581Ao1) {
        C2194521Anv c2194521Anv;
        Intrinsics.checkNotNullParameter(c2194581Ao1, "<this>");
        int i = C2194281AnX.LIZ[c2194581Ao1.getMediaType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                String str = null;
                if ((c2194581Ao1 instanceof MDLunaDataSource) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
                    str = c2194521Anv.LIZLLL;
                }
                if (!Intrinsics.areEqual(str, NetMediaType.TRACK.getServerValue()) && !Intrinsics.areEqual(str, NetMediaType.UGC_CLIP.getServerValue())) {
                    if (!Intrinsics.areEqual(str, NetMediaType.UGC_VIDEO.getServerValue()) && !Intrinsics.areEqual(str, NetMediaType.MV.getServerValue())) {
                        return DataSourceItemType.OBJECT_MUSIC;
                    }
                    return DataSourceItemType.OBJECT_VIDEO;
                }
                return DataSourceItemType.OBJECT_TRACK;
            }
            return DataSourceItemType.OBJECT_AWEME;
        }
        return DataSourceItemType.OBJECT_PICTURE;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        DspPlaylist dspPlaylist;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState == PlaybackState.PLAYBACK_STATE_START || currentState == PlaybackState.PLAYBACK_STATE_PLAYING) {
            InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
            if (interfaceC2194751AoI != null) {
                interfaceC2195061AonLJIILIIL = interfaceC2194751AoI.LJIILIIL();
            } else {
                interfaceC2195061AonLJIILIIL = null;
            }
            if ((interfaceC2195061AonLJIILIIL instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL) != null) {
                List<C2194581Ao1> listLIZIZ = dspPlaylist.LIZIZ();
                Integer numValueOf = Integer.valueOf(dspPlaylist.getCurrentIndex());
                int iIntValue = numValueOf.intValue();
                if (iIntValue >= 0 && iIntValue < listLIZIZ.size()) {
                    int iIntValue2 = numValueOf.intValue();
                    C2194251AnU c2194251AnU = (C2194251AnU) SettingsManager.getInstance().getValueSafely("music_risk_info_config", C2194251AnU.class, null);
                    if (c2194251AnU == null) {
                        c2194251AnU = C2194241AnT.LIZ;
                    }
                    int iLIZIZ = c2194251AnU.LIZIZ() + iIntValue2 + 1;
                    while (iIntValue2 < iLIZIZ && iIntValue2 < listLIZIZ.size()) {
                        LJJJZ(dspPlaylist, listLIZIZ.get(iIntValue2));
                        iIntValue2++;
                    }
                }
            }
        }
    }

    public static String LJJJLIIL(int i, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(itemId);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public void LJJJZ(DspPlaylist playlist, C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(playlist, "playlist");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        C1920200zxX riskInfo = dataSource.getRiskInfo();
        if (riskInfo != null && !C2194231AnS.LIZIZ(riskInfo)) {
            return;
        }
        String itemId = dataSource.getId();
        int type = LJJJLL(dataSource).getType();
        ALambdaS72S1300000_46 aLambdaS72S1300000_46 = new ALambdaS72S1300000_46(dataSource, playlist, itemId, this, 3);
        ALambdaS96S1000000_46 aLambdaS96S1000000_46 = new ALambdaS96S1000000_46(itemId, 9);
        String strLJJJLIIL = LJJJLIIL(type, itemId);
        if (!LJJJLZIJ().contains(strLJJJLIIL)) {
            LJJJLZIJ().add(strLJJJLIIL);
            Lazy lazy = CommonRepo.LIZ;
            List typeList = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(DataSourceExtraType.RISK.getType()));
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Intrinsics.checkNotNullParameter(typeList, "typeList");
            this.a.add(C19883912kE.LIZ.fetchMusicExtra(itemId, type, C559401zx.LIZIZ(typeList)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS72S1300000_46((Function1) aLambdaS72S1300000_46, (Function1<? super C1920200zxX, Unit>) aLambdaS96S1000000_46, (Function1<? super Throwable, Unit>) this, (RiskInfoUpdateService) strLJJJLIIL, (String) 2), 36), new AConsumerS131S0100000_44((Function1) new ALambdaS125S1200000_44((Function1) aLambdaS96S1000000_46, (Function1<? super Throwable, Unit>) this, (RiskInfoUpdateService) strLJJJLIIL, (String) 3), 36)));
        }
    }
}
