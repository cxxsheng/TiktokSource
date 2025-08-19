package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below;

import X.C09AM;
import X.C09B0;
import X.C09CE;
import X.C09CG;
import X.C09DT;
import X.C1672480tVz;
import X.C2302508tQ;
import X.C2335308yi;
import X.InterfaceC2335508yk;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeChapterSeekBarPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes45.dex */
public final class LandscapeChapterSeekBarPresenter extends LandscapeFragmentBasePresenter {
    public ChapterOuterSeekBar u;
    public final Lazy v;
    public final Lazy w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public final void LLLIILIL() {
        C2302508tQ value;
        Aweme aweme;
        String authorUid;
        int i;
        Aweme aweme2;
        List<ChapterInfo> moreChapterList;
        Aweme aweme3;
        if (!Intrinsics.areEqual(LLJZIJLIL().P1.getValue(), Boolean.TRUE) || !this.b) {
            return;
        }
        C2302508tQ value2 = LLJZIJLIL().v1.getValue();
        if ((value2 != null && value2.LIZ == 1) || ((value = LLJZIJLIL().v1.getValue()) != null && value.LIZ == 2)) {
            String str = LLJZ().g1;
            LandscapeFeedItem landscapeFeedItem = this.l;
            Integer numLIZ = null;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            LandscapeFeedItem landscapeFeedItem2 = this.l;
            if (landscapeFeedItem2 != null && (aweme3 = landscapeFeedItem2.getAweme()) != null) {
                authorUid = aweme3.getAuthorUid();
            } else {
                authorUid = null;
            }
            LandscapeFeedItem landscapeFeedItem3 = this.l;
            if (landscapeFeedItem3 != null && (aweme2 = landscapeFeedItem3.getAweme()) != null && (moreChapterList = aweme2.getMoreChapterList()) != null) {
                numLIZ = C09CG.LIZ(moreChapterList);
            }
            Pair[] pairArr = new Pair[1];
            C2302508tQ value3 = LLJZIJLIL().v1.getValue();
            if (value3 != null) {
                i = value3.LIZ;
            } else {
                i = 0;
            }
            pairArr[0] = TuplesKt.to("screen_mode_status", C09CE.LJFF(i));
            C09CG.LIZIZ(str, aweme, authorUid, numLIZ, true, true, false, MapsKt__MapsKt.hashMapOf(pairArr), 64);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        if (z) {
            LLLIILIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeChapterSeekBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 385));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 384));
    }

    public final void LLLIL(boolean z) {
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(0.0f);
            viewPropertyAnimatorAlpha.setDuration(300L);
            viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.08yj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.getView());
                }
            }).start();
        } else {
            getView().animate().cancel();
            getView().setAlpha(0.0f);
            ViewExtensionsKt.makeGone(getView());
        }
        LLJZIJLIL().T1.setValue(Boolean.FALSE);
    }

    public final void LLLILZ(boolean z) {
        ViewExtensionsKt.LJIIIIZZ(getView());
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setDuration(300L);
            viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator()).start();
        } else {
            getView().animate().cancel();
            getView().setAlpha(1.0f);
        }
        LLJZIJLIL().T1.setValue(Boolean.TRUE);
    }

    @Subscribe
    public final void onChapterSeekBarEvent(C09AM event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid)) {
            return;
        }
        if (event.LIZIZ) {
            LLLILZ(false);
            LLJZIJLIL().P1.setValue(Boolean.TRUE);
            LLLIILIL();
        } else {
            LLLIL(false);
            LLJZIJLIL().P1.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C09B0<Pair<Float, Float>> c09b0;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        ChapterOuterSeekBar chapterOuterSeekBar = (ChapterOuterSeekBar) getQuery().find(R.id.p52).viewNullable();
        this.u = chapterOuterSeekBar;
        Aweme aweme2 = null;
        if (chapterOuterSeekBar != null) {
            LandscapeFeedItem landscapeFeedItem = this.l;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            chapterOuterSeekBar.LJ(aweme);
        }
        C09DT c09dt = (C09DT) this.w.getValue();
        if (c09dt != null && (c09b0 = c09dt.d) != null) {
            c09b0.observe(getQContext().lifecycleOwner(), new C2335308yi(new ALambdaS888S0100000_4(this, 405)), true);
        }
        int i = C1672480tVz.LIZ;
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        if (landscapeFeedItem2 != null) {
            aweme2 = landscapeFeedItem2.getAweme();
        }
        if (C1672480tVz.LIZIZ(aweme2)) {
            LLJZIJLIL().P1.setValue(Boolean.TRUE);
        } else {
            LLJZIJLIL().P1.setValue(Boolean.FALSE);
        }
        ChapterOuterSeekBar chapterOuterSeekBar2 = this.u;
        if (chapterOuterSeekBar2 != null) {
            chapterOuterSeekBar2.setClickListener(new InterfaceC2335508yk() { // from class: X.08yd
                @Override // X.InterfaceC2335508yk
                public final void LIZ(float f, boolean z) {
                    DPlayerState playerState;
                    boolean z2;
                    Aweme aweme3;
                    int iIntValue;
                    NextLiveData<C1365970lXc> nextLiveData;
                    C1365970lXc value;
                    C09DR player;
                    C09DR player2;
                    InterfaceC1684230tow interfaceC1684230tow = this.LIZ.h;
                    if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
                        player2.seek(f);
                    }
                    InterfaceC1684230tow interfaceC1684230tow2 = this.LIZ.h;
                    Integer numValueOf = null;
                    if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                        playerState = player.getPlayerState();
                    } else {
                        playerState = null;
                    }
                    int i2 = 0;
                    if (playerState == DPlayerState.STATE_PAUSED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LandscapeFeedItem landscapeFeedItem3 = this.LIZ.l;
                    if (landscapeFeedItem3 != null && (aweme3 = landscapeFeedItem3.getAweme()) != null) {
                        LandscapeChapterSeekBarPresenter landscapeChapterSeekBarPresenter = this.LIZ;
                        LandscapeFeedItem landscapeFeedItem4 = landscapeChapterSeekBarPresenter.l;
                        String str = landscapeChapterSeekBarPresenter.LLJZ().g1;
                        C2337208z1 c2337208z1 = (C2337208z1) landscapeChapterSeekBarPresenter.v.getValue();
                        if (c2337208z1 != null && (nextLiveData = c2337208z1.b) != null && (value = nextLiveData.getValue()) != null) {
                            numValueOf = Integer.valueOf(value.LIZIZ);
                        }
                        Integer value2 = landscapeChapterSeekBarPresenter.LLJZ().V0.getValue();
                        if (value2 != null) {
                            iIntValue = value2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        C2302508tQ value3 = landscapeChapterSeekBarPresenter.LLJZIJLIL().v1.getValue();
                        if (value3 != null) {
                            i2 = value3.LIZ;
                        }
                        Boolean bool = Boolean.TRUE;
                        C09CE.LJIILJJIL(aweme3, landscapeFeedItem4, str, z, z2, "", numValueOf, iIntValue, i2, bool, bool, null, null);
                    }
                }
            });
        }
        LLJZIJLIL().e.observe(getQContext().lifecycleOwner(), new C2335308yi(new ALambdaS888S0100000_4(this, 406)));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C2335308yi(new ALambdaS888S0100000_4(this, 407)));
        EventBusWrapper.register(this);
    }
}
