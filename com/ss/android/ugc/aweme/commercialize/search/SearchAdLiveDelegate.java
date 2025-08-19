package com.ss.android.ugc.aweme.commercialize.search;

import X.C1020003s3;
import X.C19818112Zc;
import X.C21400218iD;
import X.C21403318ii;
import X.C21403418ij;
import X.C875460YFx;
import X.C879230YUk;
import X.InterfaceC1362205Er;
import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.AdSearchOutflowStyleInfo;
import com.ss.android.ugc.aweme.commercialize.model.LiveProductCard;
import com.ss.android.ugc.aweme.commercialize.search.view.LiveMultiProductCardView;
import com.ss.android.ugc.aweme.commercialize.search.view.LiveProductCardView;
import com.ss.android.ugc.aweme.commercialize.search.view.LiveTalentCardView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.LabelInfo;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.SpliceLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdLiveDelegate implements InterfaceC1362205Er {
    public View LIZ;
    public Aweme LIZIZ;
    public LiveProductCardView LIZJ;
    public LiveMultiProductCardView LIZLLL;
    public LiveTalentCardView LJ;
    public ImageView LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public LiveProductCard LJIIJ;
    public View.OnClickListener LJIIL;
    public int LJIIJJI = -1;
    public final Function2<LiveProductCard, Integer, Unit> LJIILIIL = new ALambdaS958S0100000_21(this, 4);

    @Override // X.InterfaceC1362205Er
    public final LiveProductCard LJ() {
        return this.LJIIJ;
    }

    public final AwemeRawAd LJIIIZ() {
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            return AwemeRawAdExtensions.LIZIZ(aweme);
        }
        return null;
    }

    @Override // X.InterfaceC1362205Er
    public final void LIZIZ() {
        this.LJIIIIZZ = false;
        if (this.LJI != 0) {
            this.LJII += System.currentTimeMillis() - this.LJI;
            this.LJI = 0L;
        }
    }

    public final String LJIIIIZZ() {
        User author;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            return author.getUid();
        }
        return null;
    }

    public final long LJIIJ() {
        if (this.LJIIIIZZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJII += jCurrentTimeMillis - this.LJI;
            this.LJI = jCurrentTimeMillis;
        }
        return this.LJII;
    }

    public final String LJIIJJI() {
        Long lValueOf;
        User author;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            lValueOf = Long.valueOf(author.roomId);
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public final void LJIIL() {
        LiveTalentCardView liveTalentCardView = this.LJ;
        if (liveTalentCardView != null) {
            liveTalentCardView.setVisibility(8);
        }
        LiveMultiProductCardView liveMultiProductCardView = this.LIZLLL;
        if (liveMultiProductCardView != null) {
            liveMultiProductCardView.setVisibility(8);
        }
        LiveProductCardView liveProductCardView = this.LIZJ;
        if (liveProductCardView != null) {
            liveProductCardView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1362205Er
    public final void LJI() {
        this.LJIIIIZZ = true;
        if (this.LJI == 0) {
            this.LJI = System.currentTimeMillis();
        }
        if (!this.LJIIIZ) {
            this.LJIIIZ = true;
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LJIIIZ(), "play", null);
            c19818112ZcLJ.LIZJ(LJIIIIZZ(), "anchor_id");
            c19818112ZcLJ.LIZJ(LJIIJJI(), "room_id");
            c19818112ZcLJ.LJIIIZ();
            AwemeRawAd awemeRawAdLJIIIZ = LJIIIZ();
            if (awemeRawAdLJIIIZ != null) {
                C875460YFx.LIZIZ(awemeRawAdLJIIIZ);
            }
        }
    }

    @Override // X.InterfaceC1362205Er
    public final void LJII() {
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LJIIIZ(), "otherclick", null);
        c19818112ZcLJ.LIZLLL("name", "refer");
        c19818112ZcLJ.LIZJ(LJIIIIZZ(), "anchor_id");
        c19818112ZcLJ.LIZJ(LJIIJJI(), "room_id");
        c19818112ZcLJ.LIZLLL(Long.valueOf(LJIIJ()), "duration");
        c19818112ZcLJ.LJIIIZ();
        C19818112Zc c19818112ZcLJ2 = C21400218iD.LIZIZ().LJ("result_ad", LJIIIZ(), "click_source", null);
        c19818112ZcLJ2.LIZJ(LJIIIIZZ(), "anchor_id");
        c19818112ZcLJ2.LIZJ(LJIIJJI(), "room_id");
        c19818112ZcLJ2.LIZLLL(Long.valueOf(LJIIJ()), "duration");
        c19818112ZcLJ2.LJIIIZ();
    }

    @Override // X.InterfaceC1362205Er
    public final void onViewDetachedFromWindow() {
        this.LJIIIIZZ = false;
        this.LJI = 0L;
        if (this.LJIIIZ) {
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LJIIIZ(), "break", null);
            c19818112ZcLJ.LIZJ(LJIIIIZZ(), "anchor_id");
            c19818112ZcLJ.LIZJ(LJIIJJI(), "room_id");
            c19818112ZcLJ.LIZLLL(Long.valueOf(LJIIJ()), "duration");
            c19818112ZcLJ.LJIIIZ();
        }
        this.LJII = 0L;
    }

    @Override // X.InterfaceC1362205Er
    public final void onViewAttachedToWindow() {
        Object context;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        String creativeIdStr;
        Integer numValueOf;
        Integer numValueOf2;
        AdSearchOutflowStyleInfo adSearchOutflowStyleInfo;
        List<LiveProductCard> liveProductCards;
        int size = 0;
        this.LJIIIZ = false;
        View view = this.LIZ;
        String str = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            Map<String, C21403318ii> map = C21403418ij.LIZ;
            AwemeRawAd awemeRawAdLJIIIZ = LJIIIZ();
            if (awemeRawAdLJIIIZ != null) {
                creativeIdStr = awemeRawAdLJIIIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) map).get(creativeIdStr);
            AwemeRawAd awemeRawAdLJIIIZ2 = LJIIIZ();
            if (awemeRawAdLJIIIZ2 != null && (adSearchOutflowStyleInfo = awemeRawAdLJIIIZ2.getAdSearchOutflowStyleInfo()) != null && (liveProductCards = adSearchOutflowStyleInfo.getLiveProductCards()) != null) {
                size = liveProductCards.size();
            }
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LJIIIZ(), "show", null);
            c19818112ZcLJ.LIZJ(LJIIIIZZ(), "anchor_id");
            c19818112ZcLJ.LIZJ(LJIIJJI(), "room_id");
            if (c21403318ii != null) {
                numValueOf = Integer.valueOf(c21403318ii.LIZ);
            } else {
                numValueOf = null;
            }
            c19818112ZcLJ.LIZJ(numValueOf, "ad_rit");
            if (c21403318ii != null) {
                numValueOf2 = Integer.valueOf(c21403318ii.LIZIZ);
            } else {
                numValueOf2 = null;
            }
            c19818112ZcLJ.LIZJ(numValueOf2, "pricing_type");
            if (c21403318ii != null) {
                str = c21403318ii.LIZLLL;
            }
            c19818112ZcLJ.LIZJ(str, Scene.SCENE_SERVICE);
            if (size > 0) {
                c19818112ZcLJ.LIZJ(Integer.valueOf(size), "count");
            }
            c19818112ZcLJ.LJIIIZ();
            AwemeRawAd awemeRawAdLJIIIZ3 = LJIIIZ();
            if (awemeRawAdLJIIIZ3 != null) {
                C875460YFx.LIZJ(awemeRawAdLJIIIZ3);
            }
        }
    }

    @Override // X.InterfaceC1362205Er
    public final void LIZLLL(ACListenerS16S0200000_2 onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.LJIIL = onClickListener;
        LiveProductCardView liveProductCardView = this.LIZJ;
        if (liveProductCardView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveProductCardView, onClickListener);
        }
        LiveTalentCardView liveTalentCardView = this.LJ;
        if (liveTalentCardView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveTalentCardView, onClickListener);
        }
        LiveMultiProductCardView liveMultiProductCardView = this.LIZLLL;
        if (liveMultiProductCardView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveMultiProductCardView, this.LJIIL);
        }
    }

    @Override // X.InterfaceC1362205Er
    public final void LIZ(String refer) {
        String creativeIdStr;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(refer, "refer");
        String str = null;
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LJIIIZ(), "live_click_source", null);
        c19818112ZcLJ.LIZJ(LJIIIIZZ(), "anchor_id");
        c19818112ZcLJ.LIZJ(LJIIJJI(), "room_id");
        c19818112ZcLJ.LIZLLL(Long.valueOf(LJIIJ()), "duration");
        c19818112ZcLJ.LJIIIZ();
        Map<String, C21403318ii> map = C21403418ij.LIZ;
        AwemeRawAd awemeRawAdLJIIIZ = LJIIIZ();
        if (awemeRawAdLJIIIZ != null) {
            creativeIdStr = awemeRawAdLJIIIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) map).get(creativeIdStr);
        C19818112Zc c19818112ZcLJ2 = C21400218iD.LIZIZ().LJ("result_ad", LJIIIZ(), "click", null);
        c19818112ZcLJ2.LIZLLL(refer, "refer");
        c19818112ZcLJ2.LIZJ(LJIIIIZZ(), "anchor_id");
        c19818112ZcLJ2.LIZJ(LJIIJJI(), "room_id");
        if (c21403318ii != null) {
            numValueOf = Integer.valueOf(c21403318ii.LIZ);
        } else {
            numValueOf = null;
        }
        c19818112ZcLJ2.LIZJ(numValueOf, "ad_rit");
        if (c21403318ii != null) {
            numValueOf2 = Integer.valueOf(c21403318ii.LIZIZ);
        } else {
            numValueOf2 = null;
        }
        c19818112ZcLJ2.LIZJ(numValueOf2, "pricing_type");
        if (c21403318ii != null) {
            str = c21403318ii.LIZLLL;
        }
        c19818112ZcLJ2.LIZJ(str, Scene.SCENE_SERVICE);
        int i = this.LJIIJJI;
        if (i >= 0) {
            c19818112ZcLJ2.LIZJ(Integer.valueOf(i), "index");
        }
        c19818112ZcLJ2.LIZLLL(Long.valueOf(LJIIJ()), "duration");
        c19818112ZcLJ2.LJIIIZ();
        AwemeRawAd awemeRawAdLJIIIZ2 = LJIIIZ();
        if (awemeRawAdLJIIIZ2 != null) {
            C875460YFx.LIZ(awemeRawAdLJIIIZ2);
        }
    }

    @Override // X.InterfaceC1362205Er
    public final void LIZJ(View itemView, Aweme aweme) {
        LabelInfo labelInfo;
        SpliceLabel spliceLabel;
        long labelType;
        LabelInfo labelInfo2;
        LabelInfo labelInfo3;
        SpliceLabel spliceLabel2;
        LabelInfo labelInfo4;
        LiveImageModel wholeLabel;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = itemView;
        this.LIZIZ = aweme;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_o_res_0x7f0a6602);
        final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o0b);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o0l);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o0m);
        if (!C879230YUk.LJIIL(aweme)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        NewLiveRoomStruct newRoomStruct = aweme.getNewRoomStruct();
        String text = null;
        if (newRoomStruct != null && (labelInfo4 = newRoomStruct.dynamicLabel) != null && (wholeLabel = labelInfo4.getWholeLabel()) != null && smartImageView != null) {
            smartImageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(wholeLabel.urlList));
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.05jv
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    if (imageInfo != null) {
                        SmartImageView smartImageView2 = smartImageView;
                        ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
                        float width = imageInfo.getWidth() / imageInfo.getHeight();
                        if (layoutParams2 != null) {
                            layoutParams2.width = (int) (layoutParams2.height * width);
                        }
                        layoutParams2.height = DimensUtilKt.LIZIZ(20);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
                    }
                }
            });
        }
        NewLiveRoomStruct newRoomStruct2 = aweme.getNewRoomStruct();
        if (newRoomStruct2 != null && (labelInfo = newRoomStruct2.assistLabel) != null && (spliceLabel = labelInfo.getSpliceLabel()) != null && !C1020003s3.LIZIZ(spliceLabel.getText())) {
            NewLiveRoomStruct newRoomStruct3 = aweme.getNewRoomStruct();
            if (newRoomStruct3 != null && (labelInfo3 = newRoomStruct3.assistLabel) != null && (spliceLabel2 = labelInfo3.getSpliceLabel()) != null) {
                text = spliceLabel2.getText();
            }
            if (!C1020003s3.LIZIZ(text)) {
                NewLiveRoomStruct newRoomStruct4 = aweme.getNewRoomStruct();
                if (newRoomStruct4 != null && (labelInfo2 = newRoomStruct4.assistLabel) != null) {
                    labelType = labelInfo2.getLabelType();
                } else {
                    labelType = 0;
                }
                LabelInfo.Companion.getClass();
                if (labelType != LabelInfo.TYPE_FRIEND && labelType != LabelInfo.TYPE_FOLLOWING && labelType != LabelInfo.TYPE_FRIEND_LOOK) {
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    if (textView != null) {
                        textView.setText(text);
                        return;
                    }
                    return;
                }
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (textView2 == null) {
                    return;
                }
                textView2.setVisibility(0);
                textView2.setText(text);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02f8  */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
    @Override // X.InterfaceC1362205Er
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.view.View r15, com.ss.android.ugc.aweme.feed.model.Aweme r16) {
        /*
            Method dump skipped, instructions count: 1103
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveDelegate.LJFF(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
