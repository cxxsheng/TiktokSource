package com.ss.android.ugc.aweme.ml.video.channel.card.holder;

import X.C09CD;
import X.C09DR;
import X.C09HB;
import X.C0M4N;
import X.C0YXE;
import X.C13U1;
import X.C1684950tq6;
import X.C1685160tqR;
import X.C1685610trA;
import X.C1686390tsQ;
import X.C1686400tsR;
import X.C1686450tsW;
import X.C1686490tsa;
import X.C1686520tsd;
import X.C1686540tsf;
import X.C1686600tsl;
import X.C1686620tsn;
import X.C1686710tsw;
import X.C1687210ttk;
import X.C1688600tvz;
import X.C1689490txQ;
import X.C1690690tzM;
import X.C1699130uCy;
import X.C1B52;
import X.C1B7M;
import X.C1B93;
import X.C1B9A;
import X.C1HGI;
import X.C20055213Sh;
import X.C20106213ez;
import X.C21331418Td;
import X.C2200971AyK;
import X.C569300MEj;
import X.C872460Y4j;
import X.C945360abD;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1685250tqa;
import X.InterfaceC1686590tsk;
import X.InterfaceC1689720txn;
import X.InterfaceC1689750txq;
import X.InterfaceC20176913qO;
import X.InterfaceC942300aWH;
import Y.AObjectS170S0100000_33;
import Y.ATListenerS639S0100000_33;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.DanmakuShowThresholdSetting;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.MLChannelGestureContainer;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.MLChannelGestureDispatcher;
import com.ss.android.ugc.aweme.ml.video.channel.ui.gesture.strategy.PlayableCardDisallowStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.experiment.MLChannelVideoPreRenderExperiments;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class PlayableVideoCardHolder extends C2ItemViewHolder implements C1B93 {
    public final C1686490tsa A;
    public final C1686400tsR B;
    public final C1686540tsf C;
    public final Fragment h;
    public final C0M4N i;
    public final InterfaceC1686590tsk j;
    public final QUIManager k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11329m;
    public boolean n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final AObjectS170S0100000_33 r;
    public final AObjectS170S0100000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS170S0100000_33 f11330t;
    public final AObjectS170S0100000_33 u;
    public final AObjectS170S0100000_33 v;
    public final Lazy w;
    public final DVideoContainerModule x;
    public int y;
    public long z;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        return C945360abD.LIZ(this);
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        if (getAdapterPosition() == 0) {
            return true;
        }
        return false;
    }

    public final C1686390tsQ o2() {
        return (C1686390tsQ) this.q.getValue();
    }

    public final C0YXE p2() {
        return (C0YXE) this.o.getValue();
    }

    public final C1685160tqR q2() {
        return (C1685160tqR) this.p.getValue();
    }

    public final Point r2() {
        return (Point) this.l.getValue();
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        Aweme aweme;
        String aid;
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(getMCurrentData());
        if (mLChannelPlayableCardModelLIZ != null && (aweme = mLChannelPlayableCardModelLIZ.a) != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return "";
    }

    public final void l2() {
        MLChannelGestureContainer mLChannelGestureContainer;
        int height;
        View view = this.itemView;
        if ((view instanceof MLChannelGestureContainer) && (mLChannelGestureContainer = (MLChannelGestureContainer) view) != null) {
            MLChannelGestureDispatcher mLChannelGestureDispatcher = new MLChannelGestureDispatcher();
            ((List) mLChannelGestureDispatcher.LIZ.getValue()).add(new InterfaceC1685250tqa() { // from class: X.0tsi
                @Override // X.InterfaceC1685250tqa
                public final void LIZ() {
                    this.LIZ.s2();
                }

                @Override // X.InterfaceC1685250tqa
                public final void LIZJ() {
                    this.LIZ.u2();
                }

                @Override // X.InterfaceC1685250tqa
                public final void LIZLLL() {
                    this.LIZ.m2();
                }

                @Override // X.InterfaceC1685250tqa
                public final void LIZIZ(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    this.LIZ.t2(ev);
                }
            });
            mLChannelGestureContainer.setDispatcher(mLChannelGestureDispatcher);
            View view2 = this.itemView;
            if (view2 != null && view2.getHeight() != 0) {
                View view3 = this.k.getRootModule().getView();
                if (view3 != null) {
                    height = view3.getHeight();
                } else {
                    height = 0;
                }
                mLChannelGestureContainer.LJIILIIL((height + UtilityKotlinExtentionsKt.getDp(30)) / this.itemView.getHeight(), new PlayableCardDisallowStrategy(this.k));
            }
        }
    }

    public final void m2() {
        ViewParent parent;
        QArchLiveData<Boolean> qArchLiveData;
        Aweme aweme;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData2;
        MLChannelPlayableCardModel value;
        C0M4N c0m4n = this.i;
        if (c0m4n != null) {
            c0m4n.Ej0(new C1686620tsn(false), false);
        }
        if (this.f11329m) {
            C0M4N c0m4n2 = this.i;
            if (c0m4n2 != null) {
                View view = this.itemView;
                QUIManager qUIManager = this.k;
                C0YXE c0yxeP2 = p2();
                if (c0yxeP2 != null && (qArchLiveData2 = c0yxeP2.d) != null && (value = qArchLiveData2.getValue()) != null) {
                    aweme = value.a;
                } else {
                    aweme = null;
                }
                c0m4n2.wM(new C1685610trA(view, qUIManager, false, aweme));
            }
            this.f11329m = false;
            C0YXE c0yxeP22 = p2();
            if (c0yxeP22 != null && (qArchLiveData = c0yxeP22.e) != null) {
                qArchLiveData.setValue(Boolean.FALSE);
            }
            View view2 = this.itemView;
            if (view2 != null && (parent = view2.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }
    }

    public final void v2() {
        Aweme aweme;
        String strLJZI;
        MutableLiveData<Boolean> mutableLiveData;
        C09DR player;
        C1689490txQ playInfo;
        C09DR player2;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
        if (interfaceC1684230towLIZIZ != null && (player2 = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player2.pause();
        }
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(getMCurrentData());
        if (mLChannelPlayableCardModelLIZ != null) {
            aweme = mLChannelPlayableCardModelLIZ.a;
        } else {
            aweme = null;
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.k);
        if (interfaceC1684230towLIZIZ2 != null && (player = interfaceC1684230towLIZIZ2.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
            strLJZI = playInfo.LJZI();
        } else {
            strLJZI = null;
        }
        C1686520tsd.LIZ(aweme, strLJZI, System.currentTimeMillis() - this.z, null);
        this.z = 0L;
        C0YXE c0yxeP2 = p2();
        if (c0yxeP2 != null && (mutableLiveData = c0yxeP2.b) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() throws JSONException {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Unit> qArchLiveData2;
        QArchLiveData<MotionEvent> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        QArchLiveData<Unit> qArchLiveData5;
        Aweme aweme;
        C09DR player;
        C09DR player2;
        C09DR player3;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        if (MLChannelVideoPreRenderExperiments.LIZ()) {
            InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
            if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
                interfaceC1684120tolLIZJ.LJJIJIIJI(this.A);
            }
            InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.k);
            if (interfaceC1684230towLIZIZ2 != null && (player3 = interfaceC1684230towLIZIZ2.getPlayer()) != null) {
                player3.LLJI(this.C);
            }
            this.y = -1;
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ3 = C872460Y4j.LIZIZ(this.k);
        if (interfaceC1684230towLIZIZ3 != null && (player2 = interfaceC1684230towLIZIZ3.getPlayer()) != null) {
            player2.LLJIJIL(this.B);
        }
        this.k.unbind(this.x.getClass());
        ((C1687210ttk) this.w.getValue()).unBind();
        if (this.z != 0) {
            MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(getMCurrentData());
            String strLJZI = null;
            if (mLChannelPlayableCardModelLIZ != null) {
                aweme = mLChannelPlayableCardModelLIZ.a;
            } else {
                aweme = null;
            }
            InterfaceC1684230tow interfaceC1684230towLIZIZ4 = C872460Y4j.LIZIZ(this.k);
            if (interfaceC1684230towLIZIZ4 != null && (player = interfaceC1684230towLIZIZ4.getPlayer()) != null) {
                strLJZI = player.LJZI();
            }
            C1686520tsd.LIZLLL(strLJZI, aweme, 0);
            this.z = 0L;
        }
        C1685160tqR c1685160tqRQ2 = q2();
        if (c1685160tqRQ2 != null && (qArchLiveData5 = c1685160tqRQ2.a) != null) {
            qArchLiveData5.removeObserver(this.r);
        }
        C1685160tqR c1685160tqRQ22 = q2();
        if (c1685160tqRQ22 != null && (qArchLiveData4 = c1685160tqRQ22.b) != null) {
            qArchLiveData4.removeObserver(this.s);
        }
        C1685160tqR c1685160tqRQ23 = q2();
        if (c1685160tqRQ23 != null && (qArchLiveData3 = c1685160tqRQ23.c) != null) {
            qArchLiveData3.removeObserver(this.f11330t);
        }
        C1686390tsQ c1686390tsQO2 = o2();
        if (c1686390tsQO2 != null && (qArchLiveData2 = c1686390tsQO2.b) != null) {
            qArchLiveData2.removeObserver(this.u);
        }
        C1686390tsQ c1686390tsQO22 = o2();
        if (c1686390tsQO22 != null && (qArchLiveData = c1686390tsQO22.i) != null) {
            qArchLiveData.removeObserver(this.v);
        }
    }

    public final void s2() {
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        MLChannelPlayableCardModel value;
        ViewParent parent;
        C0YXE c0yxeP2;
        MutableLiveData<Boolean> mutableLiveData;
        DPlayerState playerState;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData3;
        MLChannelPlayableCardModel value2;
        C09DR player;
        C0YXE c0yxeP22 = p2();
        Aweme aweme = null;
        if (c0yxeP22 == null || (qArchLiveData = c0yxeP22.d) == null || (value = qArchLiveData.getValue()) == null || value.d) {
            return;
        }
        C0M4N c0m4n = this.i;
        if (c0m4n != null) {
            c0m4n.Ej0(new C1686620tsn(true), false);
        }
        if (C569300MEj.LIZ(r2()) && (c0yxeP2 = p2()) != null && (mutableLiveData = c0yxeP2.b) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
            if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                playerState = player.getPlayerState();
            } else {
                playerState = null;
            }
            if (playerState != DPlayerState.STATE_PLAYING) {
                return;
            }
            C0M4N c0m4n2 = this.i;
            if (c0m4n2 != null) {
                View view = this.itemView;
                QUIManager qUIManager = this.k;
                C0YXE c0yxeP23 = p2();
                if (c0yxeP23 != null && (qArchLiveData3 = c0yxeP23.d) != null && (value2 = qArchLiveData3.getValue()) != null) {
                    aweme = value2.a;
                }
                c0m4n2.wM(new C1685610trA(view, qUIManager, true, aweme));
            }
            this.f11329m = true;
            C0YXE c0yxeP24 = p2();
            if (c0yxeP24 != null && (qArchLiveData2 = c0yxeP24.e) != null) {
                qArchLiveData2.setValue(Boolean.TRUE);
            }
        } else {
            Rect rect = new Rect();
            View view2 = this.h.getView();
            if (view2 != null) {
                view2.getGlobalVisibleRect(rect);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playableVideoCardHolder onLongClick: aid = ");
            sb.append(value.a.getAid());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            C0M4N c0m4n3 = this.i;
            if (c0m4n3 != null) {
                Aweme aweme2 = value.a;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                c0m4n3.Ej0(new C2200971AyK(aweme2, itemView, getAdapterPosition(), r2(), rect, this.h, null, 0, 192), false);
            }
        }
        View view3 = this.itemView;
        if (view3 != null && (parent = view3.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public final void u2() {
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        MLChannelPlayableCardModel value;
        String str;
        QArchLiveData<Boolean> qArchLiveData2;
        MutableLiveData<Boolean> mutableLiveData;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData3;
        MLChannelPlayableCardModel value2;
        Aweme aweme;
        ChanFeedVideoStruct chanFeedVideoStruct;
        PageMonitor.LJJJZ = 3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n9y);
        C0YXE c0yxeP2 = p2();
        if (c0yxeP2 != null && (qArchLiveData = c0yxeP2.d) != null && (value = qArchLiveData.getValue()) != null) {
            C0M4N c0m4n = this.i;
            if (c0m4n != null) {
                Aweme aweme2 = value.a;
                Integer numValueOf = Integer.valueOf(getAdapterPosition());
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c0m4n.Ej0(new C1688600tvz(aweme2, numValueOf, context, null, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false, C872460Y4j.LIZIZ(this.k), 80), false);
            }
            C0YXE c0yxeP22 = p2();
            if (c0yxeP22 != null && (qArchLiveData3 = c0yxeP22.d) != null && (value2 = qArchLiveData3.getValue()) != null && (aweme = value2.a) != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                str = chanFeedVideoStruct.source;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "placer_revisit_video") && MLChannelPlacerRevisitVideoExp.LIZ()) {
                MLChannelKevaHelper.LJ(0);
                MLChannelKevaHelper.LJFF(System.currentTimeMillis());
            }
            C0YXE c0yxeP23 = p2();
            if (c0yxeP23 == null || (mutableLiveData = c0yxeP23.b) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                C1686390tsQ c1686390tsQO2 = o2();
                if (c1686390tsQO2 != null && (qArchLiveData2 = c1686390tsQO2.c) != null && Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.TRUE)) {
                    return;
                }
                if (LLLLLZ()) {
                    this.j.LIZ();
                }
                View view = this.h.getView();
                if (view == null) {
                    return;
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                this.itemView.getGlobalVisibleRect(rect);
                view.getGlobalVisibleRect(rect2);
                this.j.LIZIZ((int) (((rect.bottom + rect.top) * 0.5f) - ((rect2.bottom + rect2.top) * 0.5f)));
            }
        }
    }

    public void w2() {
        QArchLiveData<Integer> qArchLiveData;
        Aweme aweme;
        C09DR player;
        MutableLiveData<Boolean> mutableLiveData;
        l2();
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(getMCurrentData());
        if (mLChannelPlayableCardModelLIZ != null) {
            Boolean bool = mLChannelPlayableCardModelLIZ.f;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                return;
            }
            final C20106213ez c20106213ezLIZIZ = InterfaceC1685040tqF.LIZIZ.LIZIZ(mLChannelPlayableCardModelLIZ.a, new ALambdaS917S0100000_33(mLChannelPlayableCardModelLIZ, 426));
            C2Model mCurrentData = getMCurrentData();
            if (mCurrentData instanceof InterfaceC942300aWH) {
                Lazy lazy = ItemImgDisplayManager.LIZ;
                ItemImgDisplayManager.LJIIIIZZ(((InterfaceC942300aWH) mCurrentData).getAweme());
            }
            if (C872460Y4j.LIZIZ(this.k) == null) {
                TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0tsY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Aweme aweme2;
                        C09DR player2;
                        this.a.z = System.currentTimeMillis();
                        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ2 = C1686450tsW.LIZ(this.a.getMCurrentData());
                        if (mLChannelPlayableCardModelLIZ2 != null) {
                            aweme2 = mLChannelPlayableCardModelLIZ2.a;
                        } else {
                            aweme2 = null;
                        }
                        C1686520tsd.LIZIZ(aweme2, null, c20106213ezLIZIZ.getId());
                        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.a.k);
                        if (interfaceC1684230towLIZIZ != null && (player2 = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                            player2.LJJLJ(c20106213ezLIZIZ);
                        }
                    }
                });
            } else {
                InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
                if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                    player.LJJLJ(c20106213ezLIZIZ);
                }
                this.z = System.currentTimeMillis();
                MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ2 = C1686450tsW.LIZ(getMCurrentData());
                if (mLChannelPlayableCardModelLIZ2 != null) {
                    aweme = mLChannelPlayableCardModelLIZ2.a;
                } else {
                    aweme = null;
                }
                C1686520tsd.LIZIZ(aweme, null, c20106213ezLIZIZ.LIZJ);
            }
            C0YXE c0yxeP2 = p2();
            if (c0yxeP2 != null && (mutableLiveData = c0yxeP2.b) != null) {
                mutableLiveData.setValue(bool2);
            }
        }
        C1686390tsQ c1686390tsQO2 = o2();
        if (c1686390tsQO2 != null && (qArchLiveData = c1686390tsQO2.a) != null) {
            qArchLiveData.setValue(0);
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardLostFocus: ");
        sb.append(contextState.LIZIZ);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(getMCurrentData());
        if (mLChannelPlayableCardModelLIZ != null && mLChannelPlayableCardModelLIZ.a != null) {
            v2();
        }
    }

    public void t2(MotionEvent event) {
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        MLChannelPlayableCardModel value;
        C1685160tqR c1685160tqRQ2;
        Intrinsics.checkNotNullParameter(event, "event");
        C0YXE c0yxeP2 = p2();
        if (c0yxeP2 == null || (qArchLiveData = c0yxeP2.d) == null || (value = qArchLiveData.getValue()) == null || value.d) {
            return;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if ((actionMasked != 1 && actionMasked != 3 && actionMasked != 4) || (c1685160tqRQ2 = q2()) == null) {
                return;
            }
            c1685160tqRQ2.Yk1(false);
            return;
        }
        r2().x = (int) event.getRawX();
        r2().y = (int) event.getRawY();
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
        InterfaceC1684230tow interfaceC1684230towLIZIZ;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        DPlayerState playerState;
        C2Model mCurrentData;
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ;
        C09DR player;
        VideoUrlModel playAddr;
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ2;
        Aweme aweme;
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ3;
        Aweme aweme2;
        Video video;
        C09DR player2;
        if (MLChannelVideoPreRenderExperiments.LIZ() && (interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k)) != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null && interfaceC1684120tolLIZJ.isTextureAvailable()) {
            InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.k);
            String aid = null;
            if (interfaceC1684230towLIZIZ2 != null && (player2 = interfaceC1684230towLIZIZ2.getPlayer()) != null) {
                playerState = player2.getPlayerState();
            } else {
                playerState = null;
            }
            if (playerState == DPlayerState.STATE_IDLE && (mCurrentData = getMCurrentData()) != null && (mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(mCurrentData)) != null) {
                C1690690tzM.LIZJ().getClass();
                if (DPlayerFeedUtilsKt.LJI().getPlayState().LJ(mLChannelPlayableCardModelLIZ.a.getAid()) != 102) {
                    if (i != 1) {
                        C2Model mCurrentData2 = getMCurrentData();
                        if (mCurrentData2 != null && (mLChannelPlayableCardModelLIZ3 = C1686450tsW.LIZ(mCurrentData2)) != null && (aweme2 = mLChannelPlayableCardModelLIZ3.a) != null && (video = aweme2.getVideo()) != null) {
                            playAddr = video.getPlayAddr();
                        } else {
                            playAddr = null;
                        }
                        SimVideoUrlModel simVideoUrlModelLJIIJJI = C20055213Sh.LJIIJJI(playAddr);
                        if (simVideoUrlModelLJIIJJI != null) {
                            C2Model mCurrentData3 = getMCurrentData();
                            if (mCurrentData3 != null && (mLChannelPlayableCardModelLIZ2 = C1686450tsW.LIZ(mCurrentData3)) != null && (aweme = mLChannelPlayableCardModelLIZ2.a) != null) {
                                aid = aweme.getAid();
                            }
                            simVideoUrlModelLJIIJJI.setSourceId(aid);
                        }
                        int iLJJJJZI = C13U1.LIZ().LJJJJZI(simVideoUrlModelLJIIJJI);
                        PlayerHelper.LIZ.getClass();
                        if (iLJJJJZI < PlayerHelper.LIZ() && !C13U1.LIZ().LJJIIZI(simVideoUrlModelLJIIJJI)) {
                            return;
                        }
                    }
                    this.y = i;
                    InterfaceC1684230tow interfaceC1684230towLIZIZ3 = C872460Y4j.LIZIZ(this.k);
                    if (interfaceC1684230towLIZIZ3 != null && (player = interfaceC1684230towLIZIZ3.getPlayer()) != null) {
                        player.LJJJJZI(InterfaceC1685040tqF.LIZIZ.LIZIZ(mLChannelPlayableCardModelLIZ.a, new ALambdaS917S0100000_33(mLChannelPlayableCardModelLIZ, 426)));
                    }
                }
            }
        }
    }

    public final void j2(MLChannelPlayableCardModel data) {
        boolean z;
        DanmakuControlStruct danmakuControlStruct;
        String string;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Unit> qArchLiveData2;
        QArchLiveData<MotionEvent> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        QArchLiveData<Unit> qArchLiveData5;
        C09DR player;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C09DR player2;
        QArchLiveData<Integer> qArchLiveData6;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData7;
        C09DR player3;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayableVideoCardHolder bind ");
        sb.append(data.a.getDesc());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        ((C1687210ttk) this.w.getValue()).LIZ(data);
        this.k.bind(this.x.getClass(), data);
        l2();
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
        if (interfaceC1684230towLIZIZ != null && (player3 = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player3.LJLZ(this.B);
        }
        C0YXE c0yxeP2 = p2();
        if (c0yxeP2 != null && (qArchLiveData7 = c0yxeP2.d) != null) {
            qArchLiveData7.setValue(data);
        }
        int adapterPosition = getAdapterPosition();
        C0YXE c0yxeP22 = p2();
        if (c0yxeP22 != null && (qArchLiveData6 = c0yxeP22.i) != null) {
            qArchLiveData6.setValue(Integer.valueOf(adapterPosition));
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.k);
        if (interfaceC1684230towLIZIZ2 != null && (player2 = interfaceC1684230towLIZIZ2.getPlayer()) != null) {
            player2.LJJLIIIJLLLLLLLZ(new C09CD(data.a, adapterPosition, new ALambdaS864S0100000_33(this, 606), new ALambdaS864S0100000_33(this, 607)));
        }
        if (MLChannelVideoPreRenderExperiments.LIZ()) {
            InterfaceC1684230tow interfaceC1684230towLIZIZ3 = C872460Y4j.LIZIZ(this.k);
            if (interfaceC1684230towLIZIZ3 != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ3.LIZJ()) != null) {
                interfaceC1684120tolLIZJ.LLIIJI(this.A);
            }
            InterfaceC1684230tow interfaceC1684230towLIZIZ4 = C872460Y4j.LIZIZ(this.k);
            if (interfaceC1684230towLIZIZ4 != null && (player = interfaceC1684230towLIZIZ4.getPlayer()) != null) {
                player.LJJJZ(this.C);
            }
        }
        if (!MLChannelGestureOpt.LIZ()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new ATListenerS639S0100000_33(this, 9));
        }
        C1685160tqR c1685160tqRQ2 = q2();
        if (c1685160tqRQ2 != null && (qArchLiveData5 = c1685160tqRQ2.a) != null) {
            qArchLiveData5.observeForever(this.r);
        }
        C1685160tqR c1685160tqRQ22 = q2();
        if (c1685160tqRQ22 != null && (qArchLiveData4 = c1685160tqRQ22.b) != null) {
            qArchLiveData4.observeForever(this.s);
        }
        C1685160tqR c1685160tqRQ23 = q2();
        if (c1685160tqRQ23 != null && (qArchLiveData3 = c1685160tqRQ23.c) != null) {
            qArchLiveData3.observeForever(this.f11330t);
        }
        C1686390tsQ c1686390tsQO2 = o2();
        if (c1686390tsQO2 != null && (qArchLiveData2 = c1686390tsQO2.b) != null) {
            qArchLiveData2.observeForever(this.u);
        }
        C1686390tsQ c1686390tsQO22 = o2();
        if (c1686390tsQO22 != null && (qArchLiveData = c1686390tsQO22.i) != null) {
            qArchLiveData.observeForever(this.v);
        }
        Aweme aweme = data.a;
        if (aweme.lvideoBrief != null) {
            z = true;
        } else {
            z = false;
        }
        if ((!C1699130uCy.LJ(aweme) || !CompilationDistributionStyleExperiment.LIZ()) && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku && danmakuControlStruct.danmakuCnt >= DanmakuShowThresholdSetting.LIZ()) {
            string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f115dbd, C1HGI.LIZIZ(danmakuControlStruct.danmakuCnt));
        } else {
            string = "";
        }
        String string2 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f115daa, CardUIUtilsKt.LIZIZ(aweme));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (!z) {
            View view = this.itemView;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(CardUIUtilsKt.LIZ(aweme));
            sb2.append(' ');
            sb2.append(string2);
            sb2.append(' ');
            sb2.append(string);
            sb2.append(' ');
            sb2.append(CardUIUtilsKt.LJIIIIZZ(aweme));
            view.setContentDescription(StringBuilderCache.release(sb2));
        }
    }

    public void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        C21331418Td.LIZIZ("onCardGainFocus: start, ");
        C1686390tsQ c1686390tsQO2 = o2();
        if (c1686390tsQO2 == null || (qArchLiveData2 = c1686390tsQO2.c) == null || !Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.TRUE)) {
            C1686390tsQ c1686390tsQO22 = o2();
            if (c1686390tsQO22 != null && (qArchLiveData = c1686390tsQO22.i) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                return;
            }
            w2();
        }
    }

    public void k2(MLChannelPlayableCardModel data, C2FeedPayloads payloads) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: oldData = ");
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(getMCurrentData());
        if (mLChannelPlayableCardModelLIZ != null && (aweme = mLChannelPlayableCardModelLIZ.a) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" newData = ");
        sb.append(data.a.getAid());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        this.b = data;
        payloads.LIZ(C1686710tsw.LIZ, new ALambdaS506S0200000_33(this, data, 57));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        String str;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        MLChannelPlayableCardModel value;
        Aweme aweme;
        ChanFeedVideoStruct chanFeedVideoStruct;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        if (!this.n && MLChannelPlacerRevisitVideoExp.LIZ()) {
            this.n = true;
            C0YXE c0yxeP2 = p2();
            if (c0yxeP2 != null && (qArchLiveData = c0yxeP2.d) != null && (value = qArchLiveData.getValue()) != null && (aweme = value.a) != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                str = chanFeedVideoStruct.source;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "placer_revisit_video")) {
                MLChannelKevaHelper.LJ(MLChannelKevaHelper.LIZIZ() + 1);
                MLChannelKevaHelper.LJFF(System.currentTimeMillis());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0tsa] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0tsR] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0tsf] */
    public PlayableVideoCardHolder(View itemView, IC2DisplayListener mDisplayListener, Fragment fragment, C0M4N c0m4n, InterfaceC1686590tsk focusScroller) {
        QStateViewModel qStateViewModel;
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(focusScroller, "focusScroller");
        this.h = fragment;
        this.i = c0m4n;
        this.j = focusScroller;
        QUIManager qUIManager = new QUIManager();
        this.k = qUIManager;
        this.l = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.o = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 609));
        this.p = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 610));
        this.q = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 608));
        this.r = new AObjectS170S0100000_33(this, 300);
        this.s = new AObjectS170S0100000_33(this, 298);
        this.f11330t = new AObjectS170S0100000_33(this, 299);
        this.u = new AObjectS170S0100000_33(this, 301);
        this.v = new AObjectS170S0100000_33(this, 297);
        this.w = FeedDescExternalKt.LIZLLL(new ALambdaS558S0200000_33(itemView, this, 62));
        DVideoContainerModule dVideoContainerModuleLIZ = C1684950tq6.LIZ(c0m4n, itemView);
        this.x = dVideoContainerModuleLIZ;
        this.y = -1;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dVideoContainerModuleLIZ, context, fragment);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n9y)).addView(dVideoContainerModuleLIZ.getView());
        if ((c0m4n instanceof C1B52) && (qStateViewModel = (QStateViewModel) c0m4n) != null) {
            C1B7M.LIZ(qStateViewModel, Reflection.getOrCreateKotlinClass(C1686600tsl.class), Dispatchers.getMain(), new ALambdaS917S0100000_33(this, 425));
        }
        this.A = new InterfaceC20176913qO() { // from class: X.0tsa
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                C09DR player;
                Surface surface;
                InterfaceC1684120tol interfaceC1684120tolLIZJ;
                InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.a.k);
                if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                    InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.a.k);
                    if (interfaceC1684230towLIZIZ2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ2.LIZJ()) != null) {
                        surface = interfaceC1684120tolLIZJ.getSurface();
                    } else {
                        surface = null;
                    }
                    player.setSurface(surface);
                }
                this.a.LLLIZZ(6);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        this.B = new InterfaceC1689750txq() { // from class: X.0tsR
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
                QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
                MLChannelPlayableCardModel value;
                Aweme aweme;
                C0M4N c0m4n2;
                C0YXE c0yxeP2 = this.a.p2();
                if (c0yxeP2 != null && (qArchLiveData = c0yxeP2.d) != null && (value = qArchLiveData.getValue()) != null && (aweme = value.a) != null && (c0m4n2 = this.a.i) != null) {
                    c0m4n2.Ej0(new C1686410tsS(aweme), false);
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
                QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
                MLChannelPlayableCardModel value;
                Aweme aweme;
                C0M4N c0m4n2;
                C0YXE c0yxeP2 = this.a.p2();
                if (c0yxeP2 != null && (qArchLiveData = c0yxeP2.d) != null && (value = qArchLiveData.getValue()) != null && (aweme = value.a) != null && (c0m4n2 = this.a.i) != null) {
                    c0m4n2.Ej0(new C1686420tsT(aweme), false);
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
                QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
                MLChannelPlayableCardModel value;
                Aweme aweme;
                C0M4N c0m4n2;
                Aweme aweme2;
                QArchLiveData<MLChannelPlayableCardModel> qArchLiveData2;
                MLChannelPlayableCardModel value2;
                PlayableVideoCardHolder playableVideoCardHolder = this.a;
                C0M4N c0m4n3 = playableVideoCardHolder.i;
                if (c0m4n3 != null) {
                    C0YXE c0yxeP2 = playableVideoCardHolder.p2();
                    if (c0yxeP2 != null && (qArchLiveData2 = c0yxeP2.d) != null && (value2 = qArchLiveData2.getValue()) != null) {
                        aweme2 = value2.a;
                    } else {
                        aweme2 = null;
                    }
                    c0m4n3.Ej0(new C1686380tsP(aweme2), false);
                }
                if (!MLChannelGestureOpt.LIZ()) {
                    this.a.m2();
                }
                C0YXE c0yxeP22 = this.a.p2();
                if (c0yxeP22 != null && (qArchLiveData = c0yxeP22.d) != null && (value = qArchLiveData.getValue()) != null && (aweme = value.a) != null && (c0m4n2 = this.a.i) != null) {
                    c0m4n2.Ej0(new C1686440tsV(aweme), false);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x00bc A[DONT_GENERATE] */
            @Override // X.InterfaceC1689750txq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onRenderFirstFrame() {
                /*
                    Method dump skipped, instructions count: 333
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1686400tsR.onRenderFirstFrame():void");
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                this.a.getClass();
                C21331418Td.LIZIZ("prepare");
            }
        };
        this.C = new InterfaceC1689720txn() { // from class: X.0tsf
            @Override // X.InterfaceC1689720txn
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC1689720txn
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1689720txn
            public final boolean LJFF() {
                return true;
            }

            @Override // X.InterfaceC1689720txn
            public final boolean LJIJJ() {
                return true;
            }

            @Override // X.InterfaceC1689720txn
            public final boolean LJJIII() {
                return true;
            }

            @Override // X.InterfaceC1689720txn
            public final boolean LJJIIJZLJL() {
                return true;
            }

            @Override // X.InterfaceC1689720txn
            public final void LJJIIZ() {
            }

            @Override // X.InterfaceC1689720txn
            public final void LJJIJIIJIL(HashMap map) {
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC1689720txn
            public final void LJJIJIL(HashMap map) {
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC1689720txn
            public final void LJJIIZI(String str, HashMap map) {
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC1689720txn
            public final void LJJIJ(String str, HashMap map) {
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC1689720txn
            public final void LJJIJL(String str, HashMap map, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC1689720txn
            public final void LJJIJIIJI(String str, HashMap map, boolean z) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(map, "map");
                MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(this.a.getMCurrentData());
                if (mLChannelPlayableCardModelLIZ != null && (aweme = mLChannelPlayableCardModelLIZ.a) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid)) {
                    map.put("had_prepare", Integer.valueOf(this.a.y));
                    map.put("play_order", Integer.valueOf(this.a.getAdapterPosition()));
                }
            }
        };
    }
}
