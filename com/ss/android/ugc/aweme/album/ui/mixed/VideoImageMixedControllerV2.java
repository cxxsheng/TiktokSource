package com.ss.android.ugc.aweme.album.ui.mixed;

import X.C019A;
import X.C04AB;
import X.C0QNG;
import X.C0QO0;
import X.C0QO7;
import X.C0QQO;
import X.C0QRP;
import X.C0QZ8;
import X.C1880650yvk;
import X.C429380Glp;
import X.C507560Jod;
import X.C526060KdN;
import X.C674370QQm;
import X.C676230QXq;
import X.C739390Ssg;
import X.InterfaceC528970Ki4;
import X.InterfaceC672920QKx;
import X.InterfaceC673550QNi;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.FirstFrameState;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.services.moments.IMomentsService;
import com.ss.android.ugc.aweme.setting.CreateEnableLimitMaxImagesCount;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS129S0110000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS60S0010000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class VideoImageMixedControllerV2 implements InterfaceC672920QKx {
    public final boolean LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final FrameLayout LIZLLL;
    public final HashMap<String, VEUtils.VEVideoFileInfo> LJ;
    public Function0<? extends View> LJFF;
    public VideoImageMixedViewV2 LJI;
    public VideoImageMixedBaseAdapter LJII;
    public final ArrayList<MyMediaModel> LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public C0QO0 LJIIJJI;
    public InterfaceC673550QNi LJIIL;
    public int LJIILIIL;
    public ArrayList<CutSameVideoImageExtraData> LJIILJJIL;
    public AVMediaChooseBaseFragment LJIILL;
    public AVMediaChooseBaseFragment LJIILLIIL;
    public AVMediaChooseBaseFragment LJIIZILJ;
    public AVMediaChooseBaseFragment LJIJ;
    public AVMediaChooseBaseFragment LJIJI;
    public Function0<? extends C0QRP> LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public List<String> LJJIFFI;
    public int LJJII;
    public ChooseMediaViewModel LJJIII;
    public AvAlbumModel LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public final Lazy LJJIIZI;
    public MediaCheckHelper LJJIJ;
    public Drawable LJJIJIIJI;
    public Drawable LJJIJIIJIL;
    public int LJJIJIL;
    public Drawable LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;

    @Override // X.InterfaceC672920QKx
    public final void LJIIIIZZ(ViewStub viewStub, Function0<Boolean> function0, Function0<Unit> function02, Function2<? super View, ? super Intent, Unit> function2, Function0<Unit> function03) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC672920QKx
    public final DuxCheckBox LJIILL() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJI(ECCommentModel eCCommentModel) {
    }

    public int LJJII() {
        return -1;
    }

    @Override // X.InterfaceC672920QKx
    public final CheckBox getCheckBoxOrigin() {
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final View LJI() {
        return this.LJI;
    }

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIL() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC672920QKx
    public final InterfaceC673550QNi LJIILJJIL() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIZILJ() {
        return LJJIIJZLJL();
    }

    @Override // X.InterfaceC672920QKx
    public final VideoImageMixedBaseAdapter LJIJ() {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
        if (videoImageMixedBaseAdapter == null) {
            return null;
        }
        return videoImageMixedBaseAdapter;
    }

    @Override // X.InterfaceC672920QKx
    public final View LIZLLL() {
        VideoImageMixedViewV2 videoImageMixedViewV2 = this.LJI;
        if (videoImageMixedViewV2 != null) {
            return videoImageMixedViewV2.getSmartVideoBtn();
        }
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final CutSameVideoImageExtraData LJII() {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
        if (videoImageMixedBaseAdapter == null) {
            return null;
        }
        return videoImageMixedBaseAdapter.LLLLLLL();
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIILLIIL() {
        VideoImageMixedViewV2 videoImageMixedViewV2 = this.LJI;
        if (videoImageMixedViewV2 != null) {
            return videoImageMixedViewV2.getNoteBtn();
        }
        return null;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIL() {
        VideoImageMixedViewV2 videoImageMixedViewV2;
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
        if (videoImageMixedBaseAdapter != null && (videoImageMixedViewV2 = this.LJI) != null) {
            videoImageMixedViewV2.LIZ(videoImageMixedBaseAdapter.LLLLLLJ());
        }
    }

    public final boolean LJJIIZI() {
        if (this.LJIILIIL == 5) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC672920QKx
    public final View getSureTextView() {
        VideoImageMixedViewV2 videoImageMixedViewV2 = this.LJI;
        if (videoImageMixedViewV2 != null) {
            return videoImageMixedViewV2.getSureTextViewContainer();
        }
        return null;
    }

    public final List<MyMediaModel> LJJIIJZLJL() {
        if (LJJIIZI()) {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
            if (videoImageMixedBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter = null;
            }
            return videoImageMixedBaseAdapter.LLLLLLLLL();
        }
        return this.LJIIIIZZ;
    }

    public final void LJJIJIIJIL() {
        VideoImageMixedViewV2 videoImageMixedViewV2;
        LJJIJLIJ();
        LJJIJL();
        LJJIJIL();
        if (this.LJIIIIZZ.size() != 0 && (videoImageMixedViewV2 = this.LJI) != null) {
            videoImageMixedViewV2.LIZJ(true);
        }
    }

    public final void LJJIL() {
        Iterator<MyMediaModel> it = this.LJIIIIZZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 1;
        while (it.hasNext()) {
            it.next().b = i;
            i++;
        }
    }

    @Override // X.InterfaceC672920QKx
    public final View LJ() {
        VideoImageMixedViewV2 videoImageMixedViewV2;
        RecyclerView mediaSelectRecyclerView;
        if (LJJIIZI() && (videoImageMixedViewV2 = this.LJI) != null && this.LJII != null && (mediaSelectRecyclerView = videoImageMixedViewV2.getMediaSelectRecyclerView()) != null) {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
            if (videoImageMixedBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter = null;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = mediaSelectRecyclerView.findViewHolderForAdapterPosition(videoImageMixedBaseAdapter.LLLLLLJ());
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                return viewHolderFindViewHolderForAdapterPosition.itemView;
            }
        }
        return null;
    }

    public final void LJJIJL() {
        ShortVideoContext shortVideoContext;
        if (this.LJIILIIL == 14) {
            LJJIJIIJI(this, AFLambdaS314S0000000_16.get$arr$(134), new ALambdaS847S0100000_16(this, 232));
            return;
        }
        ArrayList<MyMediaModel> arrayList = this.LJIIIIZZ;
        AvAlbumModel avAlbumModel = this.LJJIIJ;
        Integer numValueOf = null;
        if (avAlbumModel != null) {
            shortVideoContext = avAlbumModel.b;
            numValueOf = Integer.valueOf(avAlbumModel.a);
        } else {
            shortVideoContext = null;
        }
        boolean zLIZ = C0QNG.LIZ(arrayList, shortVideoContext, numValueOf);
        LJJIJIIJI(this, new ALambdaS129S0110000_16(zLIZ, this, 1), new ALambdaS60S0010000_16(zLIZ, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedViewV2 r0 = r6.LJI
            if (r0 != 0) goto L5
            return
        L5:
            androidx.recyclerview.widget.RecyclerView r5 = r0.getMediaSelectRecyclerView()
            int r4 = r5.getChildCount()
            r3 = 0
        Le:
            if (r3 >= r4) goto L35
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r3)
            if (r0 == 0) goto L30
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r5.getChildViewHolder(r0)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter$VideoImageMixedBaseViewHolder r2 = (com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder) r2
            if (r2 == 0) goto L30
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r2.n
            if (r0 == 0) goto L33
            boolean r1 = r0.isLivePhotoType()
            r0 = 1
            if (r1 != r0) goto L33
        L2d:
            r2.k2(r0)
        L30:
            int r3 = r3 + 1
            goto Le
        L33:
            r0 = 0
            goto L2d
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2.LJJIZ():void");
    }

    public final void LJJIJIL() {
        ShortVideoContext shortVideoContext;
        Integer numValueOf;
        VideoImageMixedViewV2 videoImageMixedViewV2;
        float f;
        ArrayList<MyMediaModel> arrayList = this.LJIIIIZZ;
        AvAlbumModel avAlbumModel = this.LJJIIJ;
        DmtTextView dmtTextView = null;
        if (avAlbumModel != null) {
            shortVideoContext = avAlbumModel.b;
            numValueOf = Integer.valueOf(avAlbumModel.a);
        } else {
            shortVideoContext = null;
            numValueOf = null;
        }
        boolean zLIZ = C0QNG.LIZ(arrayList, shortVideoContext, numValueOf);
        boolean z = false;
        if (zLIZ) {
            VideoImageMixedViewV2 videoImageMixedViewV22 = this.LJI;
            if (videoImageMixedViewV22 != null && !videoImageMixedViewV22.LIZIZ()) {
                AvAlbumMobUtilsKt.LJII(this.LJJIIJ, false);
                VideoImageMixedViewV2 videoImageMixedViewV23 = this.LJI;
                if (videoImageMixedViewV23 != null) {
                    DmtTextView dmtTextView2 = videoImageMixedViewV23.j;
                    if (dmtTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
                        dmtTextView2 = null;
                    }
                    dmtTextView2.setVisibility(0);
                }
            }
            VideoImageMixedViewV2 videoImageMixedViewV24 = this.LJI;
            if (videoImageMixedViewV24 != null && videoImageMixedViewV24.LIZIZ()) {
                if (CreateEnableLimitMaxImagesCount.INSTANCE.open() && this.LJIIIIZZ.size() > CreateEnableLimitMaxImagesCount.getValue()) {
                    z = true;
                }
                VideoImageMixedViewV2 videoImageMixedViewV25 = this.LJI;
                if (videoImageMixedViewV25 != null) {
                    DmtTextView dmtTextView3 = videoImageMixedViewV25.j;
                    if (dmtTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
                    } else {
                        dmtTextView = dmtTextView3;
                    }
                    if (z) {
                        f = 0.5f;
                    } else {
                        f = 1.0f;
                    }
                    dmtTextView.setAlpha(f);
                    return;
                }
                return;
            }
            return;
        }
        VideoImageMixedViewV2 videoImageMixedViewV26 = this.LJI;
        if (videoImageMixedViewV26 == null || !videoImageMixedViewV26.LIZIZ() || (videoImageMixedViewV2 = this.LJI) == null) {
            return;
        }
        DmtTextView dmtTextView4 = videoImageMixedViewV2.j;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            dmtTextView4 = null;
        }
        dmtTextView4.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2.LJJIJLIJ():void");
    }

    @Override // X.InterfaceC672920QKx
    public final void LJFF(int i) {
        VideoImageMixedViewV2 videoImageMixedViewV2 = this.LJI;
        if (videoImageMixedViewV2 != null) {
            videoImageMixedViewV2.LIZ(i);
        }
    }

    @Override // X.InterfaceC672920QKx
    public final void setVisibility(int i) {
        VideoImageMixedViewV2 videoImageMixedViewV2 = this.LJI;
        if (videoImageMixedViewV2 != null) {
            videoImageMixedViewV2.setVisibility(i);
        }
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZIZ(MyMediaModel myMediaModel) {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        return videoImageMixedBaseAdapter.LLLLLJIL(myMediaModel);
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZJ(MyMediaModel myMediaModel) {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        return videoImageMixedBaseAdapter.LLLLLILLIL(myMediaModel);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJJ(boolean z) {
        this.LJJIIZ = z;
        C0QQO.LJ = "long_press";
        LJJIIZ(z);
        LJJJIL(z);
    }

    public int LJJIII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060367);
    }

    public int LJJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060364);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIIZ(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        InterfaceC673550QNi interfaceC673550QNi = this.LJIIL;
        if (interfaceC673550QNi != null) {
            interfaceC673550QNi.LJ(CollectionsKt__CollectionsKt.arrayListOf(media));
        }
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIJJLI(int i) {
        RecyclerView mediaSelectRecyclerView;
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        VideoImageMixedViewV2 videoImageMixedViewV2 = this.LJI;
        if (videoImageMixedViewV2 != null && (mediaSelectRecyclerView = videoImageMixedViewV2.getMediaSelectRecyclerView()) != null && (layoutManager = mediaSelectRecyclerView.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.zd_);
        }
        return null;
    }

    public CharSequence LJJIFFI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f1162e1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LJJIJ(boolean z) {
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJIILL;
        if (aVMediaChooseBaseFragment != null) {
            aVMediaChooseBaseFragment.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJIILLIIL;
        if (aVMediaChooseBaseFragment2 != null) {
            aVMediaChooseBaseFragment2.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJIIZILJ;
        if (aVMediaChooseBaseFragment3 != null) {
            aVMediaChooseBaseFragment3.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LJIJ;
        if (aVMediaChooseBaseFragment4 != null) {
            aVMediaChooseBaseFragment4.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment5 = this.LJIJI;
        if (aVMediaChooseBaseFragment5 != null) {
            aVMediaChooseBaseFragment5.vV(z);
        }
        C0QRP c0qrpInvoke = this.LJIJJ.invoke();
        if (c0qrpInvoke != null) {
            c0qrpInvoke.FX(z);
        }
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJI(VideoImageMixedConfig videoImageMixedConfig) {
        int i;
        AvAlbumModel avAlbumModel;
        AvAlbumModel avAlbumModel2 = videoImageMixedConfig.LJIIJ;
        if (avAlbumModel2 != null) {
            this.LJJIIJ = avAlbumModel2;
            this.LJIILIIL = avAlbumModel2.a;
            this.LJIJJLI = avAlbumModel2.L;
            int i2 = avAlbumModel2.N;
            this.LJIL = i2;
            this.LJJ = avAlbumModel2.V;
            this.LJJI = RangesKt___RangesKt.coerceAtLeast(avAlbumModel2.P, i2);
        }
        this.LJIIJJI = videoImageMixedConfig.LIZ;
        this.LJIIL = videoImageMixedConfig.LIZIZ;
        this.LJIILL = videoImageMixedConfig.LIZJ;
        this.LJIILLIIL = videoImageMixedConfig.LIZLLL;
        this.LJIIZILJ = videoImageMixedConfig.LJ;
        this.LJIJ = videoImageMixedConfig.LJFF;
        this.LJIJI = videoImageMixedConfig.LJI;
        this.LJJIFFI = videoImageMixedConfig.LJII;
        this.LJIILJJIL = videoImageMixedConfig.LJIIIIZZ;
        if (this.LJIILIIL == 5 && (avAlbumModel = this.LJJIIJ) != null) {
            i = avAlbumModel.M;
            this.LJJII = i;
            this.LJJIII = videoImageMixedConfig.LJIIIZ;
            this.LJJIJ = videoImageMixedConfig.LJIIJJI;
            this.LJIJJ = videoImageMixedConfig.LJIIL;
        }
        C429380Glp.LIZ.getClass();
        i = 35;
        this.LJJII = i;
        this.LJJIII = videoImageMixedConfig.LJIIIZ;
        this.LJJIJ = videoImageMixedConfig.LJIIJJI;
        this.LJIJJ = videoImageMixedConfig.LJIIL;
    }

    public final void LJJJIL(boolean z) {
        TextView textView = this.LIZJ;
        if (textView != null) {
            textView.setTextColor(this.LJJIJIL);
        }
        TextView textView2 = this.LIZJ;
        String string = null;
        if (textView2 != null) {
            Drawable drawable = this.LJJIJL;
            if (drawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unCheckedDrawable");
                drawable = null;
            }
            textView2.setBackground(drawable);
        }
        if (z) {
            TextView textView3 = this.LIZJ;
            if (textView3 != null) {
                Context context = textView3.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11077f);
                }
                textView3.setText(string);
                return;
            }
            return;
        }
        TextView textView4 = this.LIZJ;
        if (textView4 == null) {
            return;
        }
        Context context2 = textView4.getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f110779);
        }
        textView4.setText(string);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJJI(final MyMediaModel myMediaModel) throws Resources.NotFoundException {
        Context context;
        Context context2;
        Resources resources;
        if (myMediaModel != null) {
            Context context3 = null;
            string = null;
            string = null;
            String string = null;
            if (myMediaModel.isVideoType() && myMediaModel.getDuration() < 1000) {
                View viewLIZLLL = LIZLLL();
                if (viewLIZLLL != null) {
                    context = viewLIZLLL.getContext();
                } else {
                    context = null;
                }
                View viewLIZLLL2 = LIZLLL();
                if (viewLIZLLL2 != null && (context2 = viewLIZLLL2.getContext()) != null && (resources = context2.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f11b560, 1L);
                }
                CreativeStyleToastFactory.LIZJ(context, string);
                return;
            }
            if (myMediaModel.isVideoType() && myMediaModel.getDuration() > 600000) {
                View viewLIZLLL3 = LIZLLL();
                if (viewLIZLLL3 != null) {
                    context3 = viewLIZLLL3.getContext();
                }
                CreativeStyleToastFactory.LIZJ(context3, C739390Ssg.LIZJ(R.string.__res_0x7f112232));
                return;
            }
            MediaCheckHelper mediaCheckHelper = this.LJJIJ;
            if (mediaCheckHelper != null) {
                InterfaceC528970Ki4 interfaceC528970Ki4 = new InterfaceC528970Ki4() { // from class: X.0QNj
                    @Override // X.InterfaceC528970Ki4
                    public final void onFailure() {
                    }

                    @Override // X.InterfaceC528970Ki4
                    public final void LIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                        InterfaceC673550QNi interfaceC673550QNi = this.LJIIL;
                        if (interfaceC673550QNi != null) {
                            interfaceC673550QNi.LIZ("single", CollectionsKt__CollectionsKt.arrayListOf(myMediaModel));
                        }
                    }
                };
                if (myMediaModel.isVideoType()) {
                    mediaCheckHelper.LJFF(myMediaModel, interfaceC528970Ki4, null, null, null, true, true);
                    return;
                } else {
                    mediaCheckHelper.LIZJ(myMediaModel, interfaceC528970Ki4, true);
                    return;
                }
            }
            InterfaceC673550QNi interfaceC673550QNi = this.LJIIL;
            if (interfaceC673550QNi == null) {
                return;
            }
            interfaceC673550QNi.LIZ("single", CollectionsKt__CollectionsKt.arrayListOf(myMediaModel));
        }
    }

    public final void LJJIIZ(boolean z) {
        String str;
        VideoImageMixedViewV2 videoImageMixedViewV2;
        LinearLayout sureTextViewContainer;
        LJJIJ(z);
        if (z && this.LJIILIIL != 14) {
            VideoImageMixedViewV2 videoImageMixedViewV22 = this.LJI;
            if (videoImageMixedViewV22 != null && (sureTextViewContainer = videoImageMixedViewV22.getSureTextViewContainer()) != null) {
                sureTextViewContainer.setVisibility(0);
            }
        } else {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
            if (videoImageMixedBaseAdapter != null) {
                if ((true ^ ((ArrayList) videoImageMixedBaseAdapter.LLLLLLLLL()).isEmpty()) && (videoImageMixedViewV2 = this.LJI) != null) {
                    videoImageMixedViewV2.LIZJ(false);
                }
                this.LJIIIIZZ.clear();
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter2 = this.LJII;
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter3 = null;
                if (videoImageMixedBaseAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                    videoImageMixedBaseAdapter2 = null;
                }
                videoImageMixedBaseAdapter2.e.clear();
                videoImageMixedBaseAdapter2.notifyDataSetChanged();
                InfiniComposer.Companion.clearFirstFrameUltraBitmap("video_image_mixed_controller_2");
                AvAlbumModel avAlbumModel = this.LJJIIJ;
                if (avAlbumModel != null && (str = avAlbumModel.i) != null) {
                    if (EnableTarotV2.LIZ()) {
                        TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(str);
                        if (tarotV2LIZLLL != null) {
                            tarotV2LIZLLL.LJFF();
                        }
                    } else {
                        Tarot tarotLIZLLL = C676230QXq.LIZLLL(str);
                        if (tarotLIZLLL != null) {
                            tarotLIZLLL.LJFF();
                        }
                    }
                }
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter4 = this.LJII;
                if (videoImageMixedBaseAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                } else {
                    videoImageMixedBaseAdapter3 = videoImageMixedBaseAdapter4;
                }
                videoImageMixedBaseAdapter3.notifyDataSetChanged();
            }
        }
        LJJIJLIJ();
        LJJIJL();
        LJJIJIL();
        ChooseMediaViewModel chooseMediaViewModel = this.LJJIII;
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.cl1(z);
        }
        if (C0QQO.LJI(this.LJIILIIL)) {
            C0QO7.LIZ.storeBoolean("switch_multi_select_state", z);
        }
        C0QO7.LIZ.storeBoolean("switch_multi_select_state_real_time", z);
    }

    public final int LJJJI(MyMediaModel myMediaModel) {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter;
        String str;
        if (myMediaModel == null || (videoImageMixedBaseAdapter = this.LJII) == null) {
            return -1;
        }
        videoImageMixedBaseAdapter.LLLLLL(myMediaModel);
        if (this.LJIIIIZZ.contains(myMediaModel)) {
            if (myMediaModel.f != null) {
                r1.g--;
            } else {
                myMediaModel.g--;
            }
        }
        this.LJIIIIZZ.remove(myMediaModel);
        ChooseMediaViewModel chooseMediaViewModel = this.LJJIII;
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.tl1(myMediaModel);
        }
        LJJIL();
        LJJIJIIJIL();
        AvAlbumModel avAlbumModel = this.LJJIIJ;
        if (avAlbumModel != null && (str = avAlbumModel.i) != null) {
            if (EnableTarotV2.LIZ()) {
                TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(str);
                if (tarotV2LIZLLL != null) {
                    Uri uri = Uri.parse(myMediaModel.getFileLocalUriPath());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    tarotV2LIZLLL.LJI(uri);
                }
            } else {
                Tarot tarotLIZLLL = C676230QXq.LIZLLL(str);
                if (tarotLIZLLL != null) {
                    Uri uri2 = Uri.parse(myMediaModel.getFileLocalUriPath());
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                    tarotLIZLLL.LJI(uri2);
                }
            }
        }
        if (C0QQO.LJII(this.LJIILIIL, this.LIZ)) {
            ((IMomentsService) this.LJJIIZI.getValue()).initOneKeySDK();
            C674370QQm.LIZIZ(myMediaModel.getFileLocalUriPath());
        }
        int size = (this.LJJII - this.LJIIIIZZ.size()) - this.LJJIFFI.size();
        if (size < 0) {
            return 0;
        }
        return size;
    }

    @Override // X.InterfaceC672920QKx
    public final void LIZ(int i, int i2) {
        LJJJ(i, i2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00eb  */
    @Override // X.InterfaceC672920QKx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILIIL(com.ss.android.ugc.aweme.album.model.MyMediaModel r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2.LJIILIIL(com.ss.android.ugc.aweme.album.model.MyMediaModel, boolean):int");
    }

    public static void LJJIJIIJI(VideoImageMixedControllerV2 videoImageMixedControllerV2, Function0 function0, Function0 function02) {
        int i;
        VideoImageMixedViewV2 videoImageMixedViewV2;
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(videoImageMixedControllerV2, 229);
        videoImageMixedControllerV2.getClass();
        final ALambdaS847S0100000_16 aLambdaS847S0100000_162 = new ALambdaS847S0100000_16(videoImageMixedControllerV2, 231);
        final ALambdaS847S0100000_16 aLambdaS847S0100000_163 = new ALambdaS847S0100000_16(videoImageMixedControllerV2, 230);
        boolean zLJII = C0QQO.LJII(videoImageMixedControllerV2.LJIILIIL, videoImageMixedControllerV2.LIZ);
        final boolean z = true;
        if (zLJII) {
            boolean zBooleanValue = ((Boolean) aLambdaS847S0100000_16.invoke()).booleanValue();
            if (videoImageMixedControllerV2.LJIILIIL == 14 && (videoImageMixedViewV2 = videoImageMixedControllerV2.LJI) != null) {
                videoImageMixedViewV2.setSmartVideoBtnEnable(zBooleanValue);
            }
            ChooseMediaViewModel chooseMediaViewModel = videoImageMixedControllerV2.LJJIII;
            if (chooseMediaViewModel != null) {
                chooseMediaViewModel.Dl1(((Boolean) function0.invoke()).booleanValue(), zBooleanValue, zLJII, ((Boolean) function02.invoke()).booleanValue());
            }
            VideoImageMixedViewV2 videoImageMixedViewV22 = videoImageMixedControllerV2.LJI;
            String str = null;
            if (videoImageMixedViewV22 != null) {
                boolean zBooleanValue2 = ((Boolean) function0.invoke()).booleanValue();
                LinearLayout linearLayout = videoImageMixedViewV22.h;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartVideoBtn");
                    linearLayout = null;
                }
                if (zBooleanValue2) {
                    i = 0;
                } else {
                    i = 8;
                }
                linearLayout.setVisibility(i);
            }
            if (zBooleanValue && !videoImageMixedControllerV2.LJJIL && !((Boolean) function02.invoke()).booleanValue()) {
                AvAlbumModel avAlbumModel = videoImageMixedControllerV2.LJJIIJ;
                if (avAlbumModel != null) {
                    str = avAlbumModel.E;
                }
                CreativeMonitorExperiment.LJII("ai_upload_icon_show", new ALambdaS67S1000000_16(str, 3));
            }
            videoImageMixedControllerV2.LJJIL = zBooleanValue;
        }
        if (!((Boolean) function0.invoke()).booleanValue() && !((Boolean) function02.invoke()).booleanValue()) {
            z = false;
        }
        final VideoImageMixedViewV2 videoImageMixedViewV23 = videoImageMixedControllerV2.LJI;
        if (videoImageMixedViewV23 != null) {
            TimonTransmit.android_view_View_post(videoImageMixedViewV23, new Runnable() { // from class: X.0BgE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPropertyAnimator duration;
                    TimeInterpolator c1774020w9l;
                    ViewPropertyAnimator listener;
                    float f;
                    final boolean z2 = z;
                    final Function0<Unit> function03 = aLambdaS847S0100000_162;
                    final View view = videoImageMixedViewV23;
                    final Function0<Unit> function04 = aLambdaS847S0100000_163;
                    AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0BgD
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (z2) {
                                Function0<Unit> function05 = function03;
                                if (function05 != null) {
                                    function05.invoke();
                                }
                            } else {
                                view.setVisibility(8);
                            }
                            C298490BgC.LIZ = false;
                            C298490BgC.LIZIZ = null;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C298490BgC.LIZ = true;
                            if (!z2) {
                                Function0<Unit> function05 = function04;
                                if (function05 != null) {
                                    function05.invoke();
                                    return;
                                }
                                return;
                            }
                            view.setVisibility(0);
                        }
                    };
                    if (C298490BgC.LIZ) {
                        ViewPropertyAnimator viewPropertyAnimator = C298490BgC.LIZIZ;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.cancel();
                        }
                        C298490BgC.LIZIZ = null;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = videoImageMixedViewV23.animate();
                    C298490BgC.LIZIZ = viewPropertyAnimatorAnimate;
                    if (viewPropertyAnimatorAnimate != null && (duration = viewPropertyAnimatorAnimate.setDuration(100L)) != null) {
                        if (z) {
                            c1774020w9l = new C1774010w9k();
                        } else {
                            c1774020w9l = new C1774020w9l();
                        }
                        ViewPropertyAnimator interpolator = duration.setInterpolator(c1774020w9l);
                        if (interpolator != null && (listener = interpolator.setListener(animatorListenerAdapter)) != null) {
                            float fDip2Px = 0.0f;
                            if (z) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            ViewPropertyAnimator viewPropertyAnimatorAlpha = listener.alpha(f);
                            if (viewPropertyAnimatorAlpha != null) {
                                if (!z) {
                                    fDip2Px = UIUtils.dip2Px(videoImageMixedViewV23.getContext(), 8.0f) + videoImageMixedViewV23.getHeight();
                                }
                                ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorAlpha.translationY(fDip2Px);
                                if (viewPropertyAnimatorTranslationY != null) {
                                    viewPropertyAnimatorTranslationY.start();
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    public final void LJJJ(int i, int i2, boolean z) {
        boolean z2;
        String str;
        boolean z3 = true;
        if (i >= 0 && i < this.LJIIIIZZ.size()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 < 0 || i2 >= this.LJIIIIZZ.size()) {
            z3 = false;
        }
        if (z2 && z3) {
            MyMediaModel myMediaModelRemove = this.LJIIIIZZ.remove(i);
            Intrinsics.checkNotNullExpressionValue(myMediaModelRemove, "removeAt(...)");
            MyMediaModel myMediaModel = myMediaModelRemove;
            this.LJIIIIZZ.add(i2, myMediaModel);
            LJJIL();
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJIILL;
            if (aVMediaChooseBaseFragment != null) {
                aVMediaChooseBaseFragment.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJIIZILJ;
            if (aVMediaChooseBaseFragment2 != null) {
                aVMediaChooseBaseFragment2.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJIJ;
            if (aVMediaChooseBaseFragment3 != null) {
                aVMediaChooseBaseFragment3.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LJIJI;
            if (aVMediaChooseBaseFragment4 != null) {
                aVMediaChooseBaseFragment4.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment5 = this.LJIILLIIL;
            if (aVMediaChooseBaseFragment5 != null) {
                aVMediaChooseBaseFragment5.IV();
            }
            C0QRP c0qrpInvoke = this.LJIJJ.invoke();
            if (c0qrpInvoke != null) {
                c0qrpInvoke.NA0();
            }
            C0QO0 c0qo0 = this.LJIIJJI;
            if (c0qo0 != null) {
                c0qo0.LIZ(i, i2);
            }
            AvAlbumModel avAlbumModel = this.LJJIIJ;
            if (avAlbumModel != null && (str = avAlbumModel.i) != null) {
                if (EnableTarotV2.LIZ()) {
                    TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(str);
                    if (tarotV2LIZLLL != null) {
                        ((C1880650yvk) tarotV2LIZLLL.LJIIIIZZ.getValue()).LJFF(i, i2);
                    }
                } else {
                    Tarot tarotLIZLLL = C676230QXq.LIZLLL(str);
                    if (tarotLIZLLL != null) {
                        ((C1880650yvk) tarotLIZLLL.LJII.getValue()).LJFF(i, i2);
                    }
                }
            }
            CreativeMonitorExperiment.LJII("edit_clips_order", new ALambdaS26S0010000_16(myMediaModel.isVideoType(), 9));
        }
        if (z) {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJII;
            if (videoImageMixedBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter = null;
            }
            videoImageMixedBaseAdapter.LLLLLZIL(i, i2);
        }
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJ(Context context, LifecycleOwner lifecycleOwner, Function0 contentViewProvider) {
        AvAlbumModel avAlbumModel;
        Integer numValueOf;
        ChooseMediaViewModel chooseMediaViewModel;
        MutableLiveData<C526060KdN> mutableLiveData;
        MutableLiveData<FirstFrameState> mutableLiveData2;
        boolean z;
        ShortVideoContext shortVideoContext;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentViewProvider, "contentViewProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        int iLJJIIJ = LJJIIJ(context);
        int iLJJIII = LJJIII(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
        this.LJJIJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060365);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060365);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618c2);
        C0QQO.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, (int) C04AB.LIZ(context, 18.0f));
        this.LJJIJL = C0QQO.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, (int) C04AB.LIZ(context, 18.0f));
        AvAlbumModel avAlbumModel2 = this.LJJIIJ;
        Drawable drawableLIZ = null;
        if (((avAlbumModel2 != null && (shortVideoContext = avAlbumModel2.b) != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (feature = pageAlbum.getFeature()) != null && (numValueOf = feature.getNextButtonBackground()) != null) || ((avAlbumModel = this.LJJIIJ) != null && (numValueOf = Integer.valueOf(avAlbumModel.k5)) != null)) && numValueOf.intValue() != -1) {
            drawableLIZ = ContextCompat.getDrawable(context, numValueOf.intValue());
        }
        if (drawableLIZ == null) {
            drawableLIZ = C0QQO.LIZ(iLJJIIJ, (int) C04AB.LIZ(context, 8.0f));
        }
        this.LJJIJIIJI = drawableLIZ;
        this.LJJIJIIJIL = C0QQO.LIZ(iLJJIII, (int) C04AB.LIZ(context, 8.0f));
        boolean z2 = true;
        if (C0QQO.LJI(this.LJIILIIL)) {
            Keva keva = C0QO7.LIZ;
            if (keva.getBoolean("has_change_switch_multi_select_state", false)) {
                this.LJJIIZ = keva.getBoolean("switch_multi_select_state", false);
            } else {
                int i = this.LJIILIIL;
                if (C019A.LIZ() == 1 && C0QQO.LIZIZ(i)) {
                    this.LJJIIZ = true;
                } else {
                    int i2 = this.LJIILIIL;
                    if (C019A.LIZ() == 0 && C0QQO.LIZIZ(i2)) {
                        this.LJJIIZ = false;
                    }
                }
            }
        }
        if (C0QQO.LJIIIIZZ(this.LJIILIIL)) {
            this.LJJIIZ = true;
        } else if (C0QQO.LJIIIZ(this.LJIILIIL)) {
            this.LJJIIZ = false;
        } else if (C0QQO.LJIIJ(this.LJIILIIL)) {
            this.LJJIIZ = true;
        }
        LJJIJ(this.LJJIIZ);
        this.LJFF = contentViewProvider;
        ChooseMediaViewModel chooseMediaViewModel2 = this.LJJIII;
        if (chooseMediaViewModel2 != null && (mutableLiveData2 = chooseMediaViewModel2.q) != null) {
            Activity activity = (Activity) context;
            if ((activity instanceof SCreationPreventionActivity) && ((SCreationPreventionActivity) activity).Y3()) {
                z = true;
            } else {
                z = false;
            }
            Lazy lazy = SCreationConfig.LIZ;
            if (!SCreationConfig.LIZ() || !z) {
                z2 = false;
            }
            SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
            if (singleCreativeCallScope.getEnable()) {
                singleCreativeCallScope.getCallResult().setValue(lifecycleOwner);
            }
            if (!singleCreativeCallScope.getEnable()) {
                singleCreativeCallScope.getCallResult().setValue(context);
            }
            Object value = singleCreativeCallScope.getCallResult().getValue();
            if (value != null) {
                mutableLiveData2.observe((LifecycleOwner) value, new C507560Jod(new ALambdaS239S0300000_16(this, (VideoImageMixedControllerV2) context, (Context) contentViewProvider, (Function0<? extends View>) 17)));
            } else {
                "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
                throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
            }
        }
        ChooseMediaViewModel chooseMediaViewModel3 = this.LJJIII;
        if (chooseMediaViewModel3 != null && (mutableLiveData = chooseMediaViewModel3.n) != null) {
            mutableLiveData.observe(lifecycleOwner, new C507560Jod(new ALambdaS900S0100000_16(this, 177)));
        }
        if (AlbumChangeLivePhotoState.LIZ() && (chooseMediaViewModel = this.LJJIII) != null) {
            chooseMediaViewModel.Zk1(lifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2$init$4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getChangeLivePhotoState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 178));
        }
    }

    public VideoImageMixedControllerV2(boolean z, View view, TextView textView, FrameLayout frameLayout, HashMap<String, VEUtils.VEVideoFileInfo> selectMediaVideoFileInfo) {
        Intrinsics.checkNotNullParameter(selectMediaVideoFileInfo, "selectMediaVideoFileInfo");
        this.LIZ = z;
        this.LIZIZ = view;
        this.LIZJ = textView;
        this.LIZLLL = frameLayout;
        this.LJ = selectMediaVideoFileInfo;
        this.LJIIIIZZ = new ArrayList<>();
        this.LJIILIIL = -1;
        this.LJIJJ = AFLambdaS314S0000000_16.get$arr$(132);
        this.LJIJJLI = 1;
        this.LJIL = -1;
        this.LJJ = -1;
        this.LJJI = -1;
        this.LJJIFFI = new ArrayList();
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(133));
    }
}
