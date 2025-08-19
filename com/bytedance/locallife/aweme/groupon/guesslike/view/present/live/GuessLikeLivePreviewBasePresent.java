package com.bytedance.locallife.aweme.groupon.guesslike.view.present.live;

import X.AbstractC997640bxX;
import X.C1227770hwi;
import X.C547560LSt;
import X.C991430bnW;
import X.C992170boi;
import X.C996080bv1;
import X.C996410bvY;
import X.C997690bxc;
import X.InterfaceC985750beM;
import X.InterfaceC991150bn4;
import Y.AObjectS161S0100000_23;
import android.util.Range;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.CardPlayStrategy;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeRoomPlayInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class GuessLikeLivePreviewBasePresent extends AbstractC997640bxX implements InterfaceC991150bn4 {
    public FrameLayout e;
    public C997690bxc f;
    public boolean g;
    public final Lazy h;

    @Override // X.InterfaceC991150bn4
    public final boolean LJIL() {
        return true;
    }

    public void V() {
    }

    public abstract void W();

    public abstract ILivePlayerClient X();

    public void stop() {
    }

    @Override // X.InterfaceC991150bn4
    public final int LJ() {
        C996410bvY c996410bvY = this.b;
        if (c996410bvY != null) {
            return c996410bvY.b;
        }
        return 0;
    }

    @Override // X.InterfaceC991150bn4
    public final String getUniqueId() {
        String idStr;
        Room roomU = U();
        if (roomU == null || (idStr = roomU.getIdStr()) == null) {
            return "";
        }
        return idStr;
    }

    @Override // X.AbstractC997640bxX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        this.a.d.LJFF(this);
    }

    public final Room U() {
        GuessLikeBizData bizData;
        GuessLikeRoomPlayInfo roomPlay;
        IRoom liveRawdata;
        GuessLikeCardData guessLikeCardData = this.d;
        if (guessLikeCardData != null && (bizData = guessLikeCardData.getBizData()) != null && (roomPlay = bizData.getRoomPlay()) != null && (liveRawdata = roomPlay.getLiveRawdata()) != null) {
            return AwemeUtilsKt.toRoom(liveRawdata);
        }
        return null;
    }

    @Override // X.InterfaceC991150bn4
    public final int priority() {
        GuessLikeControlInfo controlInfo;
        GuessLikeCardData guessLikeCardData = this.d;
        if (guessLikeCardData != null && (controlInfo = guessLikeCardData.getControlInfo()) != null) {
            return controlInfo.getPlayPriority();
        }
        return 1000;
    }

    @Override // X.InterfaceC991150bn4
    public final boolean LJIIL() {
        GuessLikeCardData guessLikeCardData;
        GuessLikeControlInfo controlInfo;
        C996410bvY c996410bvY;
        C992170boi c992170boi;
        CardPlayStrategy cardPlayStrategy = this.a.d.LJI;
        Intrinsics.checkNotNullParameter(cardPlayStrategy, "<this>");
        if ((cardPlayStrategy != CardPlayStrategy.ALL && cardPlayStrategy != CardPlayStrategy.ONLY_LIVE) || (guessLikeCardData = this.d) == null || (controlInfo = guessLikeCardData.getControlInfo()) == null || !controlInfo.getAutoPlay() || U() == null || ((c996410bvY = this.b) != null && (c992170boi = c996410bvY.a) != null && c992170boi.LJIIJJI)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC997640bxX, X.InterfaceC997660bxZ
    public final void onViewDetachedFromWindow() {
        Long lValueOf;
        C992170boi c992170boi;
        C992170boi c992170boi2;
        this.a.d.LJFF(this);
        Room roomU = U();
        String strLJJIFFI = null;
        if (roomU != null && (lValueOf = Long.valueOf(roomU.getRoomId())) != null) {
            C991430bnW c991430bnW = this.a;
            C996410bvY c996410bvY = this.b;
            if (c996410bvY != null) {
                c992170boi = c996410bvY.a;
            } else {
                c992170boi = null;
            }
            Map<String, String> mapLIZJ = c991430bnW.LIZJ(c992170boi);
            InterfaceC985750beM interfaceC985750beM = this.a.h;
            if (interfaceC985750beM != null) {
                C996410bvY c996410bvY2 = this.b;
                if (c996410bvY2 != null && (c992170boi2 = c996410bvY2.a) != null) {
                    strLJJIFFI = c992170boi2.LJJIFFI();
                }
                interfaceC985750beM.pC(lValueOf.longValue(), strLJJIFFI, mapLIZJ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeLivePreviewBasePresent(C991430bnW context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(NitaOptAB.OPEN_ALL));
    }

    @Override // X.AbstractC997640bxX
    public final void T(C996410bvY model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f = (C997690bxc) new ViewModelProvider(this.a.a).get(C997690bxc.class);
    }

    @Override // X.AbstractC997640bxX
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pr2);
    }

    @Override // X.InterfaceC991150bn4
    public final Range<Float> LJIJJLI(Range<Float> curRange) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(curRange, "curRange");
        float height = r2[1] / getView().getHeight();
        int i = C1227770hwi.LIZIZ(this.e, getView())[1];
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            numValueOf = Integer.valueOf(frameLayout.getHeight());
        } else {
            numValueOf = null;
        }
        float fLIZIZ = (i + C547560LSt.LIZIZ(0, numValueOf)) / getView().getHeight();
        if (curRange.contains((Range<Float>) Float.valueOf(fLIZIZ))) {
            return new Range<>(Float.valueOf(height + ((fLIZIZ - height) * 0.7f)), Float.valueOf(fLIZIZ));
        }
        return new Range<>(Float.valueOf(height), Float.valueOf(height + ((fLIZIZ - height) * 0.3f)));
    }

    public void play(boolean z) {
        LifecycleOwner lifecycleOwner;
        IRoomEventHub eventHub;
        Map<String, String> mapLJJIIZ;
        C992170boi c992170boi;
        C992170boi c992170boi2;
        this.g = false;
        ILivePlayerClient iLivePlayerClientX = X();
        if (iLivePlayerClientX != null && (lifecycleOwner = iLivePlayerClientX.getLifecycleOwner()) != null && (eventHub = iLivePlayerClientX.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS161S0100000_23(this, 7));
            eventHub.getPlayResume().observe(lifecycleOwner, new AObjectS161S0100000_23(this, 8));
            eventHub.getStopped().observe(lifecycleOwner, new AObjectS161S0100000_23(this, 9));
            eventHub.getLiveEnd().observe(lifecycleOwner, new AObjectS161S0100000_23(this, 10));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS161S0100000_23(this, 11));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObjectS161S0100000_23(this, 12));
            C996080bv1 c996080bv1 = new C996080bv1("life_feed_preview_start_monitor");
            C996410bvY c996410bvY = this.b;
            Map<String, String> mapLJJIJ = null;
            if (c996410bvY != null && (c992170boi2 = c996410bvY.a) != null) {
                mapLJJIIZ = c992170boi2.LJJIIZ();
            } else {
                mapLJJIIZ = null;
            }
            c996080bv1.LJIIIIZZ = mapLJJIIZ;
            C996410bvY c996410bvY2 = this.b;
            if (c996410bvY2 != null && (c992170boi = c996410bvY2.a) != null) {
                mapLJJIJ = c992170boi.LJJIJ();
            }
            c996080bv1.LJII = mapLJJIJ;
            c996080bv1.report();
        }
    }
}
