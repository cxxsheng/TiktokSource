package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.gesture;

import X.C09DR;
import X.C2333708yS;
import X.C2334208yX;
import X.C2334308yY;
import X.C23529093s;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.InterfaceC2334408yZ;
import X.InterfaceC2363391HWs;
import X.InterfaceC2363401HWt;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.exp.LVideoPaySetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeDoubleSlideExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.gesture.OLandscapeGesturePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalArea;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class OLandscapeGesturePresenter extends LandscapeFragmentBasePresenter {
    public final Lazy A;
    public final Lazy B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public int H;
    public MotionEvent I;

    /* renamed from: J, reason: collision with root package name */
    public final C2334308yY f11107J;
    public final C2333708yS K;
    public final Lazy L;
    public long u;
    public boolean v;
    public Pair<Boolean, Integer> w;
    public boolean x;
    public LandscapeFeedItem y;
    public final Lazy z;

    public final C23529093s LLLIILIL() {
        return (C23529093s) this.z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.u = 0L;
        this.v = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.08yY] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.08yS] */
    public OLandscapeGesturePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = new Pair<>(Boolean.FALSE, 0);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 421));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 422));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 423));
        this.H = 1;
        this.f11107J = new InterfaceC2363391HWs() { // from class: X.08yY
            @Override // X.InterfaceC2363391HWs
            public final void LIZJ() {
                this.a.LLJZIJLIL().C1.setValue(Boolean.FALSE);
            }

            @Override // X.InterfaceC2363391HWs
            public final void LIZIZ() {
                ViewParent parent;
                View view = this.a.getView();
                if (view != null && (parent = view.getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.a.LLJZIJLIL().C1.setValue(Boolean.TRUE);
                this.a.LLJZIJLIL().v1.setValue(new C2302508tQ(false, 2, false, 30));
            }

            @Override // X.InterfaceC2363391HWs
            public void onTouchEvent(MotionEvent motionEvent) {
                C2334508ya.onTouchEvent(this, motionEvent);
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIZ(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILLL(C09F6 scaleParams) {
                Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
                this.a.LLJZIJLIL().y1.setValue(new Object() { // from class: X.08yb
                });
            }

            @Override // X.InterfaceC2363391HWs
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                if (oLandscapeGesturePresenter.LLJZ().Bl1() && !Intrinsics.areEqual(oLandscapeGesturePresenter.LLJZ().L0.getValue(), Boolean.TRUE)) {
                    oLandscapeGesturePresenter.LLJZ().ql1(-2);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLJ(MotionEvent motionEvent) {
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                if (oLandscapeGesturePresenter.LLJZ().Bl1()) {
                    if (!Intrinsics.areEqual(oLandscapeGesturePresenter.LLJZ().L0.getValue(), Boolean.TRUE)) {
                        oLandscapeGesturePresenter.LLJZ().ql1(-2);
                    }
                } else {
                    if (Intrinsics.areEqual(oLandscapeGesturePresenter.LLJZ().H0.getValue(), Boolean.TRUE)) {
                        return;
                    }
                    oLandscapeGesturePresenter.LLJZIJLIL().V.postValue(motionEvent);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJLJJL(ScrollMode mode) {
                View view;
                ViewParent parent;
                C09C4 value;
                ViewParent parent2;
                Intrinsics.checkNotNullParameter(mode, "mode");
                Lazy lazy = LandscapeDoubleSlideExperiment.LIZ;
                if (!((Boolean) LandscapeDoubleSlideExperiment.LIZ.getValue()).booleanValue() || Intrinsics.areEqual(this.a.LLJZIJLIL().C1.getValue(), Boolean.TRUE) || ((value = this.a.LLJLLL().H.getValue()) != null && value.LIZ)) {
                    if ((mode == ScrollMode.SINGLE_HORIZONTAL || mode == ScrollMode.DOUBLE) && (view = this.a.getView()) != null && (parent = view.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
                View view2 = this.a.getView();
                if (view2 != null && (parent2 = view2.getParent()) != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLIIZ(MotionEvent motionEvent) {
                FragmentActivity activity;
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                if (oLandscapeGesturePresenter.LLJZ().Bl1()) {
                    if (!Intrinsics.areEqual(oLandscapeGesturePresenter.LLJZ().L0.getValue(), Boolean.TRUE)) {
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        Fragment fragment2 = oLandscapeGesturePresenter.getQContext().getFragment();
                        if (fragment2 != null) {
                            activity = fragment2.getActivity();
                        } else {
                            activity = null;
                        }
                        if (!commentServiceLLLL.LLJILLL(activity)) {
                            oLandscapeGesturePresenter.LLJZ().ql1(-2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                oLandscapeGesturePresenter.LLJZIJLIL().T.postValue(0);
            }

            @Override // X.InterfaceC2363391HWs
            public final void onUp(MotionEvent motionEvent) {
                float rawX;
                float rawY;
                Long lValueOf;
                boolean z;
                DPlayerState playerState;
                boolean z2;
                Integer numValueOf;
                int iIntValue;
                int i;
                float fFloatValue;
                C09DR player;
                NextLiveData<C1365970lXc> nextLiveData;
                C1365970lXc value;
                C09DR player2;
                C09DR player3;
                C1689490txQ playInfo;
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                MutableLiveData<Boolean> mutableLiveData = oLandscapeGesturePresenter.LLJZIJLIL().H1;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.setValue(bool);
                float duration = 0.0f;
                if (motionEvent != null) {
                    rawX = motionEvent.getRawX();
                } else {
                    rawX = 0.0f;
                }
                oLandscapeGesturePresenter.C = rawX;
                if (motionEvent != null) {
                    rawY = motionEvent.getRawY();
                } else {
                    rawY = 0.0f;
                }
                oLandscapeGesturePresenter.D = rawY;
                if (oLandscapeGesturePresenter.v) {
                    Float value2 = oLandscapeGesturePresenter.LLJZIJLIL().d.getValue();
                    InterfaceC1684230tow interfaceC1684230tow = oLandscapeGesturePresenter.h;
                    Aweme aweme = null;
                    if (interfaceC1684230tow != null && (player3 = interfaceC1684230tow.getPlayer()) != null && (playInfo = player3.getPlayInfo()) != null) {
                        lValueOf = Long.valueOf(playInfo.getCurrentPosition());
                    } else {
                        lValueOf = null;
                    }
                    if (value2 != null && lValueOf != null && ((long) value2.floatValue()) < lValueOf.longValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC1684230tow interfaceC1684230tow2 = oLandscapeGesturePresenter.h;
                    if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
                        playerState = player2.getPlayerState();
                    } else {
                        playerState = null;
                    }
                    if (playerState == DPlayerState.STATE_PAUSED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LandscapeFeedItem landscapeFeedItem = oLandscapeGesturePresenter.y;
                    if (landscapeFeedItem == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem = null;
                    }
                    Aweme aweme2 = landscapeFeedItem.getAweme();
                    if (aweme2 != null) {
                        LandscapeFeedItem landscapeFeedItem2 = oLandscapeGesturePresenter.y;
                        if (landscapeFeedItem2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                            landscapeFeedItem2 = null;
                        }
                        String str = oLandscapeGesturePresenter.LLJZ().g1;
                        C2337208z1 c2337208z1 = (C2337208z1) oLandscapeGesturePresenter.A.getValue();
                        if (c2337208z1 != null && (nextLiveData = c2337208z1.b) != null && (value = nextLiveData.getValue()) != null) {
                            numValueOf = Integer.valueOf(value.LIZIZ);
                        } else {
                            numValueOf = null;
                        }
                        Integer value3 = oLandscapeGesturePresenter.LLJZ().V0.getValue();
                        if (value3 != null) {
                            iIntValue = value3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        C2302508tQ value4 = oLandscapeGesturePresenter.LLJZIJLIL().v1.getValue();
                        if (value4 != null) {
                            i = value4.LIZ;
                        } else {
                            i = 0;
                        }
                        LandscapeFeedItem landscapeFeedItem3 = oLandscapeGesturePresenter.l;
                        if (landscapeFeedItem3 != null) {
                            aweme = landscapeFeedItem3.getAweme();
                        }
                        Boolean boolValueOf = Boolean.valueOf(C2315108vS.LIZLLL(aweme));
                        Boolean boolValueOf2 = Boolean.valueOf(Intrinsics.areEqual(oLandscapeGesturePresenter.LLJZIJLIL().T1.getValue(), Boolean.TRUE));
                        C2335008yf c2335008yf = new C2335008yf(Float.valueOf(oLandscapeGesturePresenter.E), Float.valueOf(oLandscapeGesturePresenter.F), oLandscapeGesturePresenter.C, oLandscapeGesturePresenter.D, C2297808sf.LIZIZ(oLandscapeGesturePresenter.getQContext().activity()));
                        c2335008yf.LJFF = oLandscapeGesturePresenter.u;
                        if (value2 != null) {
                            fFloatValue = value2.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        c2335008yf.LJI = fFloatValue;
                        InterfaceC1684230tow interfaceC1684230tow3 = oLandscapeGesturePresenter.h;
                        if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                            duration = player.getDuration();
                        }
                        c2335008yf.LJII = duration;
                        C09CE.LJIILJJIL(aweme2, landscapeFeedItem2, str, z, z2, "slide_screen", numValueOf, iIntValue, i, boolValueOf, boolValueOf2, null, c2335008yf);
                    }
                    oLandscapeGesturePresenter.LLJZIJLIL().i.postValue(bool);
                    MutableLiveData<Boolean> mutableLiveData2 = oLandscapeGesturePresenter.LLJZ().W;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(bool);
                    }
                    oLandscapeGesturePresenter.v = false;
                }
                if (oLandscapeGesturePresenter.w.getFirst().booleanValue()) {
                    if (oLandscapeGesturePresenter.getView().getWidth() > 0) {
                        if (motionEvent != null) {
                            motionEvent.getRawX();
                        }
                        oLandscapeGesturePresenter.getView().getWidth();
                    }
                    oLandscapeGesturePresenter.w = TuplesKt.to(bool, 0);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                long currentPosition;
                C09DR player;
                C1689490txQ playInfo;
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                MutableLiveData<Boolean> mutableLiveData = oLandscapeGesturePresenter.LLJZIJLIL().H1;
                Boolean bool = Boolean.TRUE;
                mutableLiveData.setValue(bool);
                InterfaceC1684230tow interfaceC1684230tow = oLandscapeGesturePresenter.h;
                if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
                    currentPosition = playInfo.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                oLandscapeGesturePresenter.u = currentPosition;
                oLandscapeGesturePresenter.LLJZIJLIL().V0.postValue(bool);
                if (motionEvent != null) {
                    motionEvent.getRawX();
                    motionEvent.getRawY();
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                if (!oLandscapeGesturePresenter.w.getFirst().booleanValue()) {
                    C2307808uH.LIZIZ(oLandscapeGesturePresenter.getView());
                    oLandscapeGesturePresenter.w = TuplesKt.to(Boolean.TRUE, 2);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                if (!oLandscapeGesturePresenter.w.getFirst().booleanValue()) {
                    C2307808uH.LIZIZ(oLandscapeGesturePresenter.getView());
                    oLandscapeGesturePresenter.w = TuplesKt.to(Boolean.TRUE, 3);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                DPlayerState playerState;
                DPlayerState playerState2;
                Fragment fragment2;
                Video video;
                InterfaceC2316108vc interfaceC2316108vcLIZ;
                InterfaceC2336808yx interfaceC2336808yx;
                DPlayerState playerState3;
                String aid;
                C09DR player;
                C09DR player2;
                DPlayerState playerState4;
                String aid2;
                C09DR player3;
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                InterfaceC1684230tow interfaceC1684230tow = oLandscapeGesturePresenter.h;
                if (interfaceC1684230tow != null && motionEvent != null && motionEvent2 != null) {
                    C09DR player4 = interfaceC1684230tow.getPlayer();
                    LandscapeFeedItem landscapeFeedItem = null;
                    if (player4 != null) {
                        playerState = player4.getPlayerState();
                    } else {
                        playerState = null;
                    }
                    DPlayerState dPlayerState = DPlayerState.STATE_PLAYING;
                    if (playerState != dPlayerState) {
                        InterfaceC1684230tow interfaceC1684230tow2 = oLandscapeGesturePresenter.h;
                        if (interfaceC1684230tow2 != null && (player3 = interfaceC1684230tow2.getPlayer()) != null) {
                            playerState4 = player3.getPlayerState();
                        } else {
                            playerState4 = null;
                        }
                        if (playerState4 != DPlayerState.STATE_PAUSED) {
                            ICastService companion = ICastService.LIZ.getInstance();
                            LandscapeFeedItem landscapeFeedItem2 = oLandscapeGesturePresenter.y;
                            if (landscapeFeedItem2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                                landscapeFeedItem2 = null;
                            }
                            Aweme aweme = landscapeFeedItem2.getAweme();
                            if (aweme != null) {
                                aid2 = aweme.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (!companion.LJIIL(aid2)) {
                                return;
                            }
                        }
                    }
                    InterfaceC1684230tow interfaceC1684230tow3 = oLandscapeGesturePresenter.h;
                    if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null) {
                        playerState2 = player2.getPlayerState();
                    } else {
                        playerState2 = null;
                    }
                    if (playerState2 != dPlayerState) {
                        InterfaceC1684230tow interfaceC1684230tow4 = oLandscapeGesturePresenter.h;
                        if (interfaceC1684230tow4 != null && (player = interfaceC1684230tow4.getPlayer()) != null) {
                            playerState3 = player.getPlayerState();
                        } else {
                            playerState3 = null;
                        }
                        if (playerState3 != DPlayerState.STATE_PAUSED) {
                            ICastService companion2 = ICastService.LIZ.getInstance();
                            LandscapeFeedItem landscapeFeedItem3 = oLandscapeGesturePresenter.y;
                            if (landscapeFeedItem3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                                landscapeFeedItem3 = null;
                            }
                            Aweme aweme2 = landscapeFeedItem3.getAweme();
                            if (aweme2 != null) {
                                aid = aweme2.getAid();
                            } else {
                                aid = null;
                            }
                            if (!companion2.LJIIL(aid)) {
                                return;
                            }
                        }
                    }
                    if (oLandscapeGesturePresenter.getQContext().getFragment() == null || (fragment2 = oLandscapeGesturePresenter.getQContext().getFragment()) == null || fragment2.getActivity() == null) {
                        return;
                    }
                    LandscapeFeedItem landscapeFeedItem4 = oLandscapeGesturePresenter.y;
                    if (landscapeFeedItem4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    } else {
                        landscapeFeedItem = landscapeFeedItem4;
                    }
                    Aweme aweme3 = landscapeFeedItem.getAweme();
                    if (aweme3 == null || (video = aweme3.getVideo()) == null) {
                        return;
                    }
                    if (LVideoPaySetting.LIZ() && (interfaceC2336808yx = (InterfaceC2336808yx) oLandscapeGesturePresenter.B.getValue()) != null && interfaceC2336808yx.Gv0()) {
                        return;
                    }
                    oLandscapeGesturePresenter.E = motionEvent.getX();
                    oLandscapeGesturePresenter.F = motionEvent.getY();
                    InterfaceC1684230tow interfaceC1684230tow5 = oLandscapeGesturePresenter.h;
                    if (interfaceC1684230tow5 != null && (interfaceC2316108vcLIZ = interfaceC1684230tow5.LIZ()) != null) {
                        interfaceC2316108vcLIZ.LJFF();
                    }
                    oLandscapeGesturePresenter.v = true;
                    float x = (motionEvent2.getX() - motionEvent.getX()) / ((C2298008sh) oLandscapeGesturePresenter.L.getValue()).LIZ;
                    float duration = video.getDuration();
                    float f2 = oLandscapeGesturePresenter.u + (x * duration);
                    if (f2 <= duration) {
                        duration = f2;
                    }
                    if (duration < 0.0f) {
                        duration = 0.0f;
                    }
                    Boolean value = oLandscapeGesturePresenter.LLJZIJLIL().i.getValue();
                    if (value == null || !value.booleanValue()) {
                        MutableLiveData<Boolean> mutableLiveData = oLandscapeGesturePresenter.LLJZIJLIL().i;
                        Boolean bool = Boolean.TRUE;
                        mutableLiveData.postValue(bool);
                        MutableLiveData<Boolean> mutableLiveData2 = oLandscapeGesturePresenter.LLJZ().W;
                        if (mutableLiveData2 != null) {
                            mutableLiveData2.postValue(bool);
                        }
                    }
                    oLandscapeGesturePresenter.LLJZIJLIL().d.postValue(Float.valueOf(duration));
                    oLandscapeGesturePresenter.LLJZIJLIL().V0.postValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                this.a.LLJZIJLIL().x1.setValue(TuplesKt.to(Float.valueOf(f), Float.valueOf(f2)));
            }
        };
        this.K = new InterfaceC2363401HWt() { // from class: X.08yS
            @Override // X.InterfaceC2363401HWt
            public final boolean LIZIZ() {
                boolean zAreEqual;
                MutableLiveData<Boolean> mutableLiveData;
                C23529093s c23529093sLLLIILIL = this.LIZ.LLLIILIL();
                if (c23529093sLLLIILIL != null && (mutableLiveData = c23529093sLLLIILIL.f1310t) != null) {
                    zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    return true;
                }
                if (this.LIZ.LLLFFI().d) {
                    this.LIZ.LLLFFI().d = false;
                    return true;
                }
                if (Intrinsics.areEqual(this.LIZ.LLJZIJLIL().x2.getValue(), Boolean.TRUE)) {
                    int i = C2305108tq.LIZ;
                    LandscapeFeedItem landscapeFeedItem = this.LIZ.y;
                    if (landscapeFeedItem == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                        landscapeFeedItem = null;
                    }
                    if (C2305108tq.LIZ(landscapeFeedItem.getAweme())) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LIZLLL() {
                String aid;
                Aweme aweme;
                MutableLiveData<Boolean> mutableLiveData;
                Boolean value = this.LIZ.LLJZIJLIL().I.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    return true;
                }
                C23529093s c23529093sLLLIILIL = this.LIZ.LLLIILIL();
                if (c23529093sLLLIILIL != null && (mutableLiveData = c23529093sLLLIILIL.f1310t) != null && Intrinsics.areEqual(mutableLiveData.getValue(), bool)) {
                    return true;
                }
                ICastService companion = ICastService.LIZ.getInstance();
                LandscapeFeedItem landscapeFeedItemLLFZ = this.LIZ.LLFZ();
                if (landscapeFeedItemLLFZ != null && (aweme = landscapeFeedItemLLFZ.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (companion.LJIIL(aid) || this.LIZ.LLJZ().Bl1()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LJFF() {
                String aid;
                int iIntValue;
                Aweme aweme;
                MutableLiveData<Boolean> mutableLiveData;
                if (this.LIZ.w.getFirst().booleanValue() || this.LIZ.LLLFFI().c) {
                    return true;
                }
                C23529093s c23529093sLLLIILIL = this.LIZ.LLLIILIL();
                if ((c23529093sLLLIILIL != null && (mutableLiveData = c23529093sLLLIILIL.f1310t) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) || this.LIZ.LLJZ().Bl1()) {
                    return true;
                }
                Boolean value = this.LIZ.LLJZ().q4.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    return true;
                }
                ICastService companion = ICastService.LIZ.getInstance();
                LandscapeFeedItem landscapeFeedItemLLFZ = this.LIZ.LLFZ();
                LandscapeFeedItem landscapeFeedItem = null;
                if (landscapeFeedItemLLFZ != null && (aweme = landscapeFeedItemLLFZ.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (companion.LJIIL(aid)) {
                    return true;
                }
                if (Intrinsics.areEqual(this.LIZ.LLJZIJLIL().x2.getValue(), bool)) {
                    int i = C2305108tq.LIZ;
                    LandscapeFeedItem landscapeFeedItem2 = this.LIZ.y;
                    if (landscapeFeedItem2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    } else {
                        landscapeFeedItem = landscapeFeedItem2;
                    }
                    if (C2305108tq.LIZ(landscapeFeedItem.getAweme())) {
                        return true;
                    }
                }
                OLandscapeGesturePresenter oLandscapeGesturePresenter = this.LIZ;
                Pair<Float, Integer> value2 = oLandscapeGesturePresenter.LLJLLL().d.getValue();
                if (value2 != null) {
                    iIntValue = value2.getSecond().intValue();
                } else {
                    iIntValue = 0;
                }
                oLandscapeGesturePresenter.G = iIntValue;
                this.LIZ.H = 1;
                return false;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LJIIIIZZ(C09F6 scaleParams) {
                Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
                if (this.LIZ.LLJZ().Bl1()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LJII(MotionEvent motionEvent) {
                MutableLiveData<Boolean> mutableLiveData;
                QArchLiveData<C23528093r> qArchLiveData;
                if (motionEvent == null) {
                    return false;
                }
                if (this.LIZ.LLLFFI().c) {
                    C2307808uH.LIZIZ(this.LIZ.getView());
                    this.LIZ.LLLFFI().c = false;
                    return true;
                }
                if (this.LIZ.LLLFFI().d) {
                    this.LIZ.LLLFFI().d = false;
                    return true;
                }
                C23529093s c23529093sLLLIILIL = this.LIZ.LLLIILIL();
                if (c23529093sLLLIILIL == null || (mutableLiveData = c23529093sLLLIILIL.f1310t) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    return false;
                }
                C23529093s c23529093sLLLIILIL2 = this.LIZ.LLLIILIL();
                if (c23529093sLLLIILIL2 != null && (qArchLiveData = c23529093sLLLIILIL2.r) != null) {
                    qArchLiveData.setValue(new C23528093r(0L, (OPhysicalArea) null, 6));
                }
                return true;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LIZ(MotionEvent e1, MotionEvent e2) {
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                C23529093s c23529093sLLLIILIL = this.LIZ.LLLIILIL();
                if (c23529093sLLLIILIL == null || (mutableLiveData = c23529093sLLLIILIL.f1310t) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LIZJ(MotionEvent motionEvent, TouchSide touchSide) {
                ViewParent parent;
                C23529093s c23529093sLLLIILIL;
                ViewParent parent2;
                MutableLiveData<Boolean> mutableLiveData;
                View view;
                ViewParent parent3;
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
                if (motionEvent != null && motionEvent.getPointerCount() > 1 && (view = this.LIZ.getView()) != null && (parent3 = view.getParent()) != null) {
                    parent3.requestDisallowInterceptTouchEvent(true);
                }
                if (touchSide != TouchSide.DEFAULT) {
                    if (this.LIZ.LLLFFI().c || ((c23529093sLLLIILIL = this.LIZ.LLLIILIL()) != null && (mutableLiveData = c23529093sLLLIILIL.f1310t) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE))) {
                        OLandscapeGesturePresenter oLandscapeGesturePresenter = this.LIZ;
                        oLandscapeGesturePresenter.x = false;
                        View view2 = oLandscapeGesturePresenter.getView();
                        if (view2 != null && (parent = view2.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        this.LIZ.LLLFFI().a = 0;
                    } else {
                        OLandscapeGesturePresenter oLandscapeGesturePresenter2 = this.LIZ;
                        oLandscapeGesturePresenter2.x = true;
                        View view3 = oLandscapeGesturePresenter2.getView();
                        if (view3 != null && (parent2 = view3.getParent()) != null) {
                            parent2.requestDisallowInterceptTouchEvent(false);
                        }
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LJ(MotionEvent e1, MotionEvent e2) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (Intrinsics.areEqual(this.LIZ.LLJZIJLIL().v.getValue(), Boolean.TRUE)) {
                    return true;
                }
                ICastService companion = ICastService.LIZ.getInstance();
                LandscapeFeedItem landscapeFeedItemLLFZ = this.LIZ.LLFZ();
                if (landscapeFeedItemLLFZ != null && (aweme = landscapeFeedItemLLFZ.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (companion.LJIIL(aid) || this.LIZ.LLJZ().Bl1()) {
                    return true;
                }
                return this.LIZ.x;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LJI(MotionEvent e1, MotionEvent e2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                Boolean value = this.LIZ.LLJZIJLIL().I.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    return true;
                }
                C09C4 value2 = this.LIZ.LLJLLL().H.getValue();
                if ((value2 == null || !value2.LIZ) && !Intrinsics.areEqual(this.LIZ.LLJZIJLIL().C1.getValue(), bool)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC2363401HWt
            public final boolean LJIIIZ(MotionEvent e1, MotionEvent e2) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (Intrinsics.areEqual(this.LIZ.LLJZIJLIL().v.getValue(), Boolean.TRUE)) {
                    return true;
                }
                ICastService companion = ICastService.LIZ.getInstance();
                LandscapeFeedItem landscapeFeedItemLLFZ = this.LIZ.LLFZ();
                if (landscapeFeedItemLLFZ != null && (aweme = landscapeFeedItemLLFZ.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (companion.LJIIL(aid) || this.LIZ.LLJZ().Bl1()) {
                    return true;
                }
                return this.LIZ.x;
            }
        };
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 424));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C09DR player;
        MutableLiveData<Boolean> mutableLiveData;
        QArchLiveData<Float> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        InterfaceC2334408yZ gesture;
        InterfaceC2334408yZ gesture2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.y = (LandscapeFeedItem) qModel;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (gesture2 = interfaceC1684230tow.getGesture()) != null) {
            gesture2.LL(this.f11107J);
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (gesture = interfaceC1684230tow2.getGesture()) != null) {
            gesture.LLILZ(this.K);
        }
        C23529093s c23529093sLLLIILIL = LLLIILIL();
        if (c23529093sLLLIILIL != null && (qArchLiveData2 = c23529093sLLLIILIL.o) != null) {
            qArchLiveData2.observe(getQContext().lifecycleOwner(), new C2334208yX(new ALambdaS888S0100000_4(this, 518)));
        }
        C23529093s c23529093sLLLIILIL2 = LLLIILIL();
        if (c23529093sLLLIILIL2 != null && (qArchLiveData = c23529093sLLLIILIL2.p) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C2334208yX(new ALambdaS888S0100000_4(this, 519)));
        }
        C23529093s c23529093sLLLIILIL3 = LLLIILIL();
        if (c23529093sLLLIILIL3 != null && (mutableLiveData = c23529093sLLLIILIL3.f1310t) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C2334208yX(new ALambdaS888S0100000_4(this, 520)));
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.h;
        if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
            player.LJLZ(new InterfaceC1689750txq() { // from class: X.0Y0W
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

                @Override // X.InterfaceC1689750txq
                public final void onPlayCompleted() {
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

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPrepared() {
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreparing() {
                }

                @Override // X.InterfaceC1689750txq
                public final void onRenderFirstFrame() {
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

                @Override // X.InterfaceC1689750txq
                public final void onResume() {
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
                    C23529093s c23529093sLLLIILIL4;
                    QArchLiveData<Boolean> qArchLiveData3;
                    C23529093s c23529093sLLLIILIL5;
                    QArchLiveData<Boolean> qArchLiveData4;
                    OLandscapeGesturePresenter oLandscapeGesturePresenter = this.a;
                    if (oLandscapeGesturePresenter.b && (c23529093sLLLIILIL4 = oLandscapeGesturePresenter.LLLIILIL()) != null && (qArchLiveData3 = c23529093sLLLIILIL4.n) != null && Intrinsics.areEqual(qArchLiveData3.getValue(), Boolean.TRUE)) {
                        LandscapeActivityVM landscapeActivityVMLLJZ = this.a.LLJZ();
                        LandscapeFeedItem landscapeFeedItem = this.a.y;
                        if (landscapeFeedItem == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                            landscapeFeedItem = null;
                        }
                        if (landscapeActivityVMLLJZ.Fl1(landscapeFeedItem) && (c23529093sLLLIILIL5 = this.a.LLLIILIL()) != null && (qArchLiveData4 = c23529093sLLLIILIL5.n) != null) {
                            qArchLiveData4.setValue(Boolean.FALSE);
                        }
                    }
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }
            });
        }
    }
}
