package com.ss.android.ugc.aweme.teen.albumfeed.ui.view;

import X.C1304650jwi;
import X.C1306420jzZ;
import X.C1311970k8W;
import Y.AObjectS165S0100000_28;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.EpisodeChoosePanelViewModel;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.adapter.TeenLandscapePanelEpisodeChooserAdapter;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.utils.TeenAlbumCollectHelper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LandscapeEpisodeChoosePanelHelper {
    public final TeenAlbumFeedFragment LIZ;
    public final TeenAlbumInfo LIZIZ;
    public Disposable LIZJ;
    public final ViewGroup LIZLLL;
    public final TeenLandscapePanelEpisodeChooserAdapter LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public long LJII;
    public RecyclerView LJIIIIZZ;
    public TeenAlbumCollectHelper LJIIIZ;
    public DmtTabLayout LJIIJ;
    public DmtStatusView LJIIJJI;
    public final int LJIIL;
    public Function1<? super Integer, Unit> LJIILIIL;
    public boolean LJIILJJIL;
    public Integer LJIILL;
    public final AObjectS165S0100000_28 LJIILLIIL;
    public final AObjectS165S0100000_28 LJIIZILJ;
    public final AObjectS165S0100000_28 LJIJ;
    public final AObjectS165S0100000_28 LJIJI;

    public final EpisodeChoosePanelViewModel LIZJ() {
        return (EpisodeChoosePanelViewModel) this.LJI.getValue();
    }

    public final Aweme LIZIZ() {
        int iIntValue;
        C1304650jwi c1304650jwi = (C1304650jwi) this.LJFF.getValue();
        List<Aweme> value = c1304650jwi.a.getValue();
        if (value != null) {
            Integer value2 = c1304650jwi.l.getValue();
            if (value2 != null) {
                iIntValue = value2.intValue();
            } else {
                iIntValue = 0;
            }
            return value.get(iIntValue);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r7 = this;
            java.lang.Integer r0 = r7.LJIILL
            if (r0 == 0) goto L46
            int r0 = r0.intValue()
            int r0 = r0 * 30
            r6 = 1
            int r2 = r0 + 1
            com.ss.android.ugc.aweme.teen.albumfeed.presenter.EpisodeChoosePanelViewModel r5 = r7.LIZJ()
            int r0 = r5.k
            if (r0 == 0) goto L46
            if (r2 > r0) goto L46
            if (r2 < r6) goto L46
            int r1 = r2 + (-1)
            r5.f12892m = r1
            int r0 = r1 + 15
            r4 = 0
            boolean r0 = r5.Zk1(r1, r0, r4)
            if (r0 != 0) goto L46
            com.ss.android.ugc.aweme.teen.TeenAlbumInfo r3 = r5.a
            if (r3 == 0) goto L47
            int r2 = r2 + (-7)
            if (r2 > r6) goto L2f
            r2 = 1
        L2f:
            int r0 = r5.k
            int r0 = r0 - r2
            int r1 = r0 + 1
            r0 = 15
            if (r1 >= r0) goto L3a
            int r0 = r0 - r1
            int r2 = r2 - r0
        L3a:
            if (r2 <= r6) goto L47
            int r1 = r2 + (-1)
        L3e:
            X.0jzm r0 = new X.0jzm
            r0.<init>(r3, r1, r4)
            r5.bl1(r0)
        L46:
            return
        L47:
            r1 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.albumfeed.ui.view.LandscapeEpisodeChoosePanelHelper.LIZLLL():void");
    }

    public final void LIZ() {
        TeenAlbumCollectHelper teenAlbumCollectHelper = this.LJIIIZ;
        if (teenAlbumCollectHelper != null) {
            DuxPopover duxPopover = teenAlbumCollectHelper.LJII;
            if (duxPopover != null) {
                duxPopover.LJFF();
            }
            teenAlbumCollectHelper.LJII = null;
        }
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LJI("album_landscape_panel_show");
        final FrameLayout frameLayout = (FrameLayout) this.LIZ._$_findCachedViewById(R.id.ahr);
        frameLayout.setAnimation(AnimationUtils.loadAnimation(this.LIZ.getContext(), R.anim.__res_0x7f0102eb));
        frameLayout.getAnimation().setAnimationListener(new Animation.AnimationListener() { // from class: X.0jzt
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                frameLayout.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LIZ._$_findCachedViewById(R.id.v_1), this.LIZLLL);
            }
        });
        this.LIZ.onEpisodePanelClose();
        frameLayout.startAnimation(frameLayout.getAnimation());
        C1306420jzZ.LIZJ(1, Long.valueOf(SystemClock.elapsedRealtime() - this.LJII));
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        EpisodeChoosePanelViewModel episodeChoosePanelViewModelLIZJ = LIZJ();
        episodeChoosePanelViewModelLIZJ.d.removeObserver(this.LJIILLIIL);
        episodeChoosePanelViewModelLIZJ.f.removeObserver(this.LJIIZILJ);
        episodeChoosePanelViewModelLIZJ.e.removeObserver(this.LJIJ);
        episodeChoosePanelViewModelLIZJ.c.removeObserver(this.LJIJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.albumfeed.ui.view.LandscapeEpisodeChoosePanelHelper.LJ():void");
    }

    public LandscapeEpisodeChoosePanelHelper(TeenAlbumFeedFragment ownerFragment, TeenAlbumInfo albumInfo) throws Throwable {
        Integer totalEpisode;
        Intrinsics.checkNotNullParameter(ownerFragment, "ownerFragment");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        this.LIZ = ownerFragment;
        this.LIZIZ = albumInfo;
        int iIntValue = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ownerFragment.getContext()), R.layout.__res_0x7f0d362a, null, false);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup ? (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate : null;
        this.LJ = new TeenLandscapePanelEpisodeChooserAdapter(ownerFragment);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 681));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 682));
        this.LJII = SystemClock.elapsedRealtime();
        TeenAlbumStatus status = albumInfo.getStatus();
        if (status != null && (totalEpisode = status.getTotalEpisode()) != null) {
            iIntValue = totalEpisode.intValue();
        }
        this.LJIIL = iIntValue;
        this.LJIILLIIL = new AObjectS165S0100000_28(this, NitaOptAB.OPEN_ALL);
        this.LJIIZILJ = new AObjectS165S0100000_28(this, 124);
        this.LJIJ = new AObjectS165S0100000_28(this, 125);
        this.LJIJI = new AObjectS165S0100000_28(this, 126);
    }
}
