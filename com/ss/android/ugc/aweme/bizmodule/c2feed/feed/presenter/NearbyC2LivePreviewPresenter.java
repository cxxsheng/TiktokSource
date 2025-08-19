package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC992160boh;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C0ZT5;
import X.C0ZT9;
import X.C1227770hwi;
import X.C547560LSt;
import X.C787530Uo8;
import X.C794060Uyf;
import X.C903750ZQs;
import X.C928020a9F;
import X.C979750bUg;
import X.C986890bgC;
import X.C988120biB;
import X.C992110boc;
import X.C997120bwh;
import X.C997530bxM;
import X.InterfaceC997150bwk;
import X.InterfaceC997190bwo;
import Y.AObjectS157S0100000_19;
import Y.AObjectS161S0100000_23;
import android.util.Range;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.CardPlayStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NativeLivePreviewAutoPlaySetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLiveOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2LivePreviewPresenter extends AbstractC992160boh implements InterfaceC997150bwk {
    public volatile boolean n;
    public boolean o;
    public Boolean p;
    public FrameLayout q;
    public LivePlatformPlayer r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8717t;
    public C787530Uo8 u;
    public LambdaSubscriber v;

    @Override // X.InterfaceC990540bm5
    public final boolean LJIL() {
        return true;
    }

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC997150bwk
    public final void tryStop() {
        LJJIIZ();
    }

    @Override // X.InterfaceC990540bm5
    public final int LJ() {
        C988120biB c988120biB = this.e;
        if (c988120biB != null) {
            return c988120biB.d;
        }
        return 0;
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        super.LJIJ();
        LivePlatformPlayer livePlatformPlayer = this.r;
        if (livePlatformPlayer != null) {
            livePlatformPlayer.LJIIJ();
        }
        this.o = false;
        this.n = false;
    }

    public final Aweme LJJI() {
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getAweme();
        }
        return null;
    }

    public final NearbyPageType LJJIFFI() {
        return this.c.q0().LIZ.getPageType();
    }

    public final Room LJJII() {
        Aweme awemeLJJI = LJJI();
        if (awemeLJJI != null) {
            return AwemeUtilsKt.LIZ(awemeLJJI);
        }
        return null;
    }

    @Override // X.InterfaceC997150bwk
    public final Aweme getCurrentAweme() {
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getAweme();
        }
        return null;
    }

    @Override // X.InterfaceC990540bm5
    public final String getUniqueId() {
        String idStr;
        Room roomLJJII = LJJII();
        if (roomLJJII == null || (idStr = roomLJJII.getIdStr()) == null) {
            return "";
        }
        return idStr;
    }

    @Override // X.InterfaceC990540bm5
    public final void stop() {
        LJJIIJ("stop preview");
        LJJIIZI();
        LJJIIZ();
    }

    public final void LJJIIZI() {
        LambdaSubscriber lambdaSubscriber;
        LambdaSubscriber lambdaSubscriber2 = this.v;
        if (lambdaSubscriber2 != null && !lambdaSubscriber2.isDisposed() && (lambdaSubscriber = this.v) != null) {
            lambdaSubscriber.dispose();
        }
    }

    @Override // X.InterfaceC990540bm5
    public final boolean isPlaying() {
        ILivePlayerClient iLivePlayerClient;
        LivePlatformPlayer livePlatformPlayer = this.r;
        if (livePlatformPlayer == null || (iLivePlayerClient = livePlatformPlayer.LJJIIZI) == null) {
            return false;
        }
        if (!iLivePlayerClient.isPlaying() && (!NearbyC2FeedLiveOptExp.LIZ() || !this.n)) {
            return false;
        }
        return true;
    }

    public final void LJJIII() {
        LivePlatformPlayer livePlatformPlayerLIZIZ;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        if (!LJJ()) {
            return;
        }
        FrameLayout frameLayout = this.q;
        if (frameLayout != null && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
            iLiveOuterServiceLLLLLLIL.LJJJI();
            livePlatformPlayerLIZIZ = C928020a9F.LIZ.LIZIZ(frameLayout, C979750bUg.LJIIJ(LJJIFFI()), "double_cover", 1);
        } else {
            livePlatformPlayerLIZIZ = null;
        }
        this.r = livePlatformPlayerLIZIZ;
        if (livePlatformPlayerLIZIZ != null) {
            livePlatformPlayerLIZIZ.LJJIFFI = new C0ZT5(true, 5);
        }
    }

    public final void LJJIIJZLJL() {
        if (this.s) {
            return;
        }
        INearbyC2PlayStateListener iNearbyC2PlayStateListener = this.c.q0().LIZLLL;
        if (iNearbyC2PlayStateListener != null) {
            iNearbyC2PlayStateListener.LIZLLL(this);
        }
        LivePlatformPlayer livePlatformPlayer = this.r;
        if (livePlatformPlayer != null) {
            livePlatformPlayer.LIZ(false);
        }
        this.s = true;
        LJJIIZI();
    }

    public final void LJJIIZ() {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        C787530Uo8 c787530Uo8 = this.u;
        if (c787530Uo8 != null && (mutableLiveData = c787530Uo8.h) != null) {
            Room roomLJJII = LJJII();
            if (roomLJJII != null) {
                string = Long.valueOf(roomLJJII.getRoomId()).toString();
            } else {
                string = null;
            }
            mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
        }
        LivePlatformPlayer livePlatformPlayer = this.r;
        if (livePlatformPlayer != null) {
            livePlatformPlayer.LIZ(false);
        }
        this.n = false;
    }

    @Override // X.InterfaceC990540bm5
    public final int priority() {
        Boolean boolValueOf;
        if (C986890bgC.LIZIZ(this.f)) {
            return 997;
        }
        if (C997120bwh.LIZIZ(LJJI())) {
            return 999;
        }
        Aweme awemeLJJI = LJJI();
        if (awemeLJJI != null) {
            boolValueOf = Boolean.valueOf(awemeLJJI.isLive());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && C997120bwh.LIZJ(awemeLJJI)) {
            return 998;
        }
        return 1000;
    }

    @Override // X.InterfaceC990540bm5
    public final boolean LJIIL() {
        Room roomLJJII;
        Aweme awemeLJJI;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && nearbyC2CardData.isCache()) {
            return false;
        }
        CardPlayStrategy cardPlayStrategy = C997530bxM.LIZ;
        Intrinsics.checkNotNullParameter(cardPlayStrategy, "<this>");
        if ((cardPlayStrategy == CardPlayStrategy.ALL || cardPlayStrategy == CardPlayStrategy.ONLY_LIVE || this.c.getPageType() != NearbyPageType.TAB_GROUP_BUY) && (roomLJJII = LJJII()) != null && roomLJJII.getCompoundStreamData() != null && LJJ() && (awemeLJJI = LJJI()) != null) {
            NearbyVideoAttribute nearbyVideoAttribute = awemeLJJI.nearbyVideoAttribute;
            if (nearbyVideoAttribute == null || nearbyVideoAttribute.enableFeedDualPlay) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJ() {
        NativeLivePreviewAutoPlaySetting.LIZ.getClass();
        if (((Boolean) NativeLivePreviewAutoPlaySetting.LIZIZ.getValue()).booleanValue()) {
            Boolean bool = this.p;
            if (bool != null) {
                Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
                return bool.booleanValue();
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null) {
                return false;
            }
            Object liveSettingValue = liveService.getLiveSettingValue("live_crad_fresh_enable_preview", Boolean.TRUE);
            Boolean bool2 = (Boolean) liveSettingValue;
            this.p = bool2;
            Intrinsics.checkNotNullExpressionValue(liveSettingValue, "also(...)");
            return bool2.booleanValue();
        }
        return ((Boolean) this.f8717t.getValue()).booleanValue();
    }

    public final void LJIJJ() {
        String idStr;
        Aweme awemeLJJI;
        Room roomLIZ;
        User owner;
        ImageModel avatarLarge;
        Room roomLIZ2;
        NativeLivePreviewAutoPlaySetting.LIZ.getClass();
        if (((Boolean) NativeLivePreviewAutoPlaySetting.LIZIZ.getValue()).booleanValue() && LJJ() && this.r == null) {
            LJJIII();
        }
        LivePlatformPlayer livePlatformPlayer = this.r;
        if (livePlatformPlayer != null) {
            Room roomLJJII = LJJII();
            C0ZP5 c0zp5 = C0ZP4.LIZ;
            C0ZP5 c0zp5LIZ = C0ZP6.LIZ("nearby_feed_preview");
            Room roomLJJII2 = LJJII();
            if (roomLJJII2 == null || (idStr = roomLJJII2.getIdStr()) == null) {
                idStr = "";
            }
            C903750ZQs c903750ZQs = new C903750ZQs(c0zp5LIZ, idStr, null, false, false, false, null, false, 2044);
            UrlModel urlModel = new UrlModel();
            Aweme awemeLJJI2 = LJJI();
            if ((awemeLJJI2 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(awemeLJJI2)) != null && (avatarLarge = roomLIZ2.getCover()) != null) || ((awemeLJJI = LJJI()) != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLJJI)) != null && (owner = roomLIZ.getOwner()) != null && (avatarLarge = owner.getAvatarLarge()) != null)) {
                urlModel.setUri(avatarLarge.mUri);
                urlModel.setUrlList(avatarLarge.mUrls);
            }
            livePlatformPlayer.LIZJ(roomLJJII, c903750ZQs, new C0ZT9(urlModel), null, !C986890bgC.LIZIZ(this.f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2LivePreviewPresenter(InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
        this.f8717t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(193));
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LJJIIJ("bind presenter");
        if (!NearbyC2FeedLiveOptExp.LIZ()) {
            LJIJJ();
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pr2);
        if (!NearbyC2FeedLiveOptExp.LIZ()) {
            LJJIII();
        }
    }

    public final void LJJIIJ(String str) {
        Long lValueOf;
        User owner;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", ");
        sb.append(hashCode());
        sb.append(", roomId:");
        Room roomLJJII = LJJII();
        String nickName = null;
        if (roomLJJII != null) {
            lValueOf = Long.valueOf(roomLJJII.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", nickname:");
        Room roomLJJII2 = LJJII();
        if (roomLJJII2 != null && (owner = roomLJJII2.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        CrashlyticsWrapper.log(4, "NearbyC2LiveViewHolder", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC990540bm5
    public final void play(boolean z) {
        ILivePlayerClient iLivePlayerClient;
        LifecycleOwner lifecycleOwner;
        LivePlatformPlayer livePlatformPlayer;
        ILivePlayerClient iLivePlayerClient2;
        IRoomEventHub eventHub;
        LJJIIJ("start preview");
        if (NearbyC2FeedLiveOptExp.LIZ() && !this.o) {
            LJIJJ();
            this.o = true;
        }
        if (C986890bgC.LIZIZ(this.f)) {
            LivePlatformPlayer livePlatformPlayer2 = this.r;
            if (livePlatformPlayer2 != null) {
                livePlatformPlayer2.LIZIZ(false);
            }
        } else {
            LivePlatformPlayer livePlatformPlayer3 = this.r;
            if (livePlatformPlayer3 != null) {
                livePlatformPlayer3.LIZIZ(true);
            }
        }
        LivePlatformPlayer livePlatformPlayer4 = this.r;
        if (livePlatformPlayer4 != null) {
            livePlatformPlayer4.LIZLLL();
        }
        this.s = false;
        this.n = true;
        LivePlatformPlayer livePlatformPlayer5 = this.r;
        if (livePlatformPlayer5 != null && (iLivePlayerClient = livePlatformPlayer5.LJJIIZI) != null && (lifecycleOwner = iLivePlayerClient.getLifecycleOwner()) != null && (livePlatformPlayer = this.r) != null && (iLivePlayerClient2 = livePlatformPlayer.LJJIIZI) != null && (eventHub = iLivePlayerClient2.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS161S0100000_23(this, 24));
            MutableLiveData<Boolean> playResume = eventHub.getPlayResume();
            if (playResume != null) {
                playResume.observe(lifecycleOwner, new AObjectS157S0100000_19(this, 31));
            }
            MutableLiveData<Boolean> stopped = eventHub.getStopped();
            if (stopped != null) {
                stopped.observe(lifecycleOwner, new AObjectS157S0100000_19(this, 32));
            }
            eventHub.getLiveEnd().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 33));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 34));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 35));
        }
    }

    @Override // X.InterfaceC990540bm5
    public final Range<Float> LJIJJLI(Range<Float> curRange) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(curRange, "curRange");
        float height = r1[1] / LJIIJ().getHeight();
        int i = C1227770hwi.LIZIZ(this.q, LJIIJ())[1];
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            numValueOf = Integer.valueOf(frameLayout.getHeight());
        } else {
            numValueOf = null;
        }
        float fLIZIZ = (i + C547560LSt.LIZIZ(0, numValueOf)) / LJIIJ().getHeight();
        Float f = C992110boc.LIZ;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (curRange.contains((Range<Float>) Float.valueOf(fLIZIZ))) {
                return new Range<>(Float.valueOf(height + ((fLIZIZ - height) * (1 - fFloatValue))), Float.valueOf(fLIZIZ));
            }
            return new Range<>(Float.valueOf(height), Float.valueOf(height + (fFloatValue * (fLIZIZ - height))));
        }
        if (C986890bgC.LIZIZ(this.f)) {
            if (curRange.contains((Range<Float>) Float.valueOf(1.0f))) {
                Range<Float> range = new Range<>(Float.valueOf(0.5f), Float.valueOf(1.0f));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("needPlayRange : ");
                sb.append(range);
                sb.append(" ; position: ");
                sb.append(LJ());
                LJJIIJ(StringBuilderCache.release(sb));
                return range;
            }
            Range<Float> range2 = new Range<>(Float.valueOf(0.0f), Float.valueOf(0.5f));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("needPlayRange : ");
            sb2.append(range2);
            sb2.append(" ; position: ");
            sb2.append(LJ());
            LJJIIJ(StringBuilderCache.release(sb2));
            return range2;
        }
        Range<Float> range3 = new Range<>(Float.valueOf(height), Float.valueOf(fLIZIZ));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("needPlayRange : ");
        sb3.append(range3);
        sb3.append(" ; position: ");
        sb3.append(LJ());
        LJJIIJ(StringBuilderCache.release(sb3));
        return range3;
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        this.u = C794060Uyf.LIZ(fragment);
    }
}
