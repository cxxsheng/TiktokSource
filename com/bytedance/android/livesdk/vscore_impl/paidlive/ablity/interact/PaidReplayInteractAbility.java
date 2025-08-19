package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact;

import X.AbstractC1711206gF;
import X.C1708206fl;
import X.C1756906nc;
import X.C18404072p;
import X.C1894407Nj;
import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS85S1200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class PaidReplayInteractAbility extends PaidRoomInteractAbility {
    public final String e;
    public final CompositeDisposable f;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public String LIZJ() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    public Map<String, String> r21() {
        return LJIILLIIL(null);
    }

    public final IMainEpisode LJIILL() {
        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        if (episodeInvoke != null) {
            return (IMainEpisode) episodeInvoke.castToOrNull(IMainEpisode.class);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    public final void aP0() {
        Observable<List<EpisodeGroup>> playList;
        Disposable disposableSubscribe;
        ArrayList arrayList = new ArrayList();
        IReplayExternalVideoService iReplayExternalVideoServiceLJIIIZ = C1756906nc.LJIIIZ();
        if (iReplayExternalVideoServiceLJIIIZ != null && (playList = iReplayExternalVideoServiceLJIIIZ.getPlayList(getDataCenter())) != null && (disposableSubscribe = playList.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3((List) arrayList, (List<Long>) this, (PaidReplayInteractAbility) 126), 598), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 916), 598))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final void LJIIIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(msg);
        ALogger.i(strLIZJ, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final void LJIIJJI(String str) {
        if (!TextUtils.isEmpty(str)) {
            ToastUtil.centerToast(str);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11adbc);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final void LJIILIIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            ToastUtil.centerToast(str);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11adbd);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidReplayInteractAbility(IPaidSceneScope attachScene) {
        super(attachScene);
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayInteractAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append(']');
        this.e = StringBuilderCache.release(sb);
        this.f = new CompositeDisposable();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    public Boolean hg(PaidInteractEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int i = C1894407Nj.LIZ[entry.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.hg(entry);
                }
                return LIZ(null, false, false, false, false, false);
            }
            return LIZ(null, false, false, false, false, false);
        }
        return LIZ(null, true, false, false, true, true);
    }

    public final Map<String, String> LJIILLIIL(Episode episode) {
        IMainEpisode iMainEpisode;
        String string;
        Long lValueOf;
        Long lValueOf2;
        Boolean boolValueOf;
        String strValueOf;
        IMainEpisode iMainEpisode2;
        ReplayPaidInfo replayPaidInfo;
        ReplayPaidInfo replayPaidInfo2;
        ReplayPaidInfo replayPaidInfo3;
        TicketData ticketData;
        if (episode == null) {
            episode = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        }
        Integer numValueOf = null;
        if (episode != null) {
            iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        } else {
            iMainEpisode = null;
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("from_content_type", "live_replay");
        String strLIZ = "";
        if (episode == null || (string = Long.valueOf(episode.getId()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("from_content_id", string);
        if (episode != null) {
            strLIZ = C1708206fl.LIZ(episode);
        }
        pairArr[2] = TuplesKt.to("from_author_id", strLIZ);
        pairArr[3] = TuplesKt.to("is_creator_anchor", ProfileManager.VERSION);
        pairArr[4] = TuplesKt.to("action_type", "click");
        if (iMainEpisode != null && (replayPaidInfo3 = iMainEpisode.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo3.getTicketData()) != null) {
            lValueOf = Long.valueOf(ticketData.ticketId);
        } else {
            lValueOf = null;
        }
        pairArr[5] = TuplesKt.to("select_ticket_id", String.valueOf(lValueOf));
        if (iMainEpisode != null && (replayPaidInfo2 = iMainEpisode.getReplayPaidInfo()) != null) {
            lValueOf2 = Long.valueOf(replayPaidInfo2.getFreeDuration());
        } else {
            lValueOf2 = null;
        }
        pairArr[6] = TuplesKt.to("try_duration", String.valueOf(lValueOf2));
        if (iMainEpisode != null) {
            boolValueOf = Boolean.valueOf(iMainEpisode.isPrivilegeCameraReplay());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            strValueOf = "6";
        } else {
            if (episode != null && (iMainEpisode2 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode2.getReplayPaidInfo()) != null) {
                numValueOf = Integer.valueOf(replayPaidInfo.getPaidType());
            }
            strValueOf = String.valueOf(numValueOf);
        }
        pairArr[7] = TuplesKt.to("paid_live_type", strValueOf);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (iMainEpisode != null && iMainEpisode.isPrivilegeCameraReplay()) {
            return mapMutableMapOf;
        }
        mapMutableMapOf.put("ticket_ids", this.a.getSceneContext().Zk1().getValue());
        return mapMutableMapOf;
    }

    public final void LJIIZILJ(String str, Map map) {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (!((C18404072p) ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class)).LJIILLIIL()) {
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayOrientationControlUIState.class);
            FragmentActivity activityContext = this.a.getPaidScopeDataProvider().getActivityContext();
            Boolean bool = Boolean.FALSE;
            DataCenter dataCenter = getDataCenter();
            ALambdaS85S1200000_3 aLambdaS85S1200000_3 = new ALambdaS85S1200000_3(this, (PaidReplayInteractAbility) map, (Map<String, String>) str, (String) 3);
            abstractC1711206gFLIZ.getClass();
            ReplayOrientationControlUIState.LJIILLIIL(activityContext, bool, dataCenter, aLambdaS85S1200000_3);
            return;
        }
        rk0(map, str, true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void rk0(java.util.Map<java.lang.String, java.lang.String> r13, java.lang.String r14, boolean r15, com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r16) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidReplayInteractAbility.rk0(java.util.Map, java.lang.String, boolean, com.bytedance.android.livesdkapi.depend.model.live.episode.Episode):void");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final Boolean LIZ(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (!this.a.getSceneContext().il1().getValue().LIZIZ().isActive()) {
            return null;
        }
        if (!this.a.getSceneContext().il1().getValue().LIZIZ().hasBuyTicket()) {
            if (LJII() && !z2) {
                if (z5) {
                    LJIIZILJ("paidlive_tryend_interact_block", MapsKt__MapsKt.emptyMap());
                }
                if (z4) {
                    LJIIJJI(str);
                }
                return Boolean.FALSE;
            }
            if (!z) {
                if (z5) {
                    LJIIZILJ("paidlive_try_interact_block", MapsKt__MapsKt.emptyMap());
                }
                if (z4) {
                    LJIIJJI(str);
                }
                return Boolean.FALSE;
            }
        } else if (!this.a.getSceneContext().il1().getValue().LIZIZ().hasFullRight() && !z3) {
            if (z5) {
                LJIIZILJ("paidlive_tryend_interact_block", MapsKt__MapsKt.emptyMap());
            }
            if (z4) {
                LJIILIIL(str);
            }
            return Boolean.FALSE;
        }
        return null;
    }
}
