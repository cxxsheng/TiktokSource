package com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder;

import X.C0R3T;
import X.C0S1E;
import X.C0S1H;
import X.C1FH7;
import X.InterfaceC1098280eZr;
import X.InterfaceC730870Sew;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerNewViewV2;
import com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView;
import com.ss.android.ugc.aweme.comment.sticker.view.VideoReplyStickerView;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.vote.VoteEditText;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.vote.VotingStickerView;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.livenotice.RealLiveNoticeStickerView;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.VideoDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewViewModel;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.utils.DraftVideoPlayerController;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VESize;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.ALambdaS38S0100100_9;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class VideoDraftPreviewHolder extends AbsPreviewViewHolder implements ByteXGenericLifecycleObserver {
    public long A;
    public final C1FH7 B;
    public final DraftPreviewViewModel o;
    public SurfaceView p;
    public SimpleDraweeView q;
    public ImageView r;
    public VotingStickerView s;

    /* renamed from: t, reason: collision with root package name */
    public RealLiveNoticeStickerView f13105t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public DraftVideoPlayerController y;
    public long z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            recyclerItem();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            pauseVideo();
        }
    }

    public final CommentStickerNewViewV2 r2() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentStickerNewViewV2) value;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void pauseVideo() {
        View view;
        if (this.b && (view = this.itemView) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1FH6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0S1E c0s1eLIZ;
                    VEVideoEditor vEVideoEditor;
                    DraftVideoPlayerController draftVideoPlayerController = this.a.y;
                    if (draftVideoPlayerController != null && (c0s1eLIZ = draftVideoPlayerController.LIZ()) != null && (vEVideoEditor = c0s1eLIZ.LJJIIZI) != null) {
                        vEVideoEditor.LJJ().pause();
                    }
                    VideoDraftPreviewHolder videoDraftPreviewHolder = this.a;
                    videoDraftPreviewHolder.b = false;
                    videoDraftPreviewHolder.i2(videoDraftPreviewHolder.e);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void recyclerItem() {
        C0S1E c0s1eLIZ;
        C0S1E c0s1eLIZ2;
        VEVideoEditor vEVideoEditor;
        stopVideo();
        DraftVideoPlayerController draftVideoPlayerController = this.y;
        if (draftVideoPlayerController != null && (c0s1eLIZ2 = draftVideoPlayerController.LIZ()) != null && (vEVideoEditor = c0s1eLIZ2.LJJIIZI) != null) {
            vEVideoEditor.LJJ().LLILL(this.B);
        }
        this.g = false;
        DraftVideoPlayerController draftVideoPlayerController2 = this.y;
        if (draftVideoPlayerController2 != null && (c0s1eLIZ = draftVideoPlayerController2.LIZ()) != null) {
            c0s1eLIZ.LJ();
        }
        this.c = false;
    }

    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    public final void stopVideo() {
        C0S1E c0s1eLIZ;
        VEVideoEditor vEVideoEditor;
        if (this.b) {
            i2(this.e);
            DraftVideoPlayerController draftVideoPlayerController = this.y;
            if (draftVideoPlayerController != null && (c0s1eLIZ = draftVideoPlayerController.LIZ()) != null && (vEVideoEditor = c0s1eLIZ.LJJIIZI) != null) {
                vEVideoEditor.LJJ().stop();
            }
            this.b = false;
            SimpleDraweeView simpleDraweeView = this.q;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    public final void k2() {
        C0S1E c0s1eLIZ;
        VEVideoEditor vEVideoEditor;
        C0S1E c0s1eLIZ2;
        VEVideoEditor vEVideoEditor2;
        C0S1E c0s1eLIZ3;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        MultiEditVideoRecordData multiEditVideoRecordData;
        C0S1E c0s1eLIZ4;
        VEVideoEditor vEVideoEditor3;
        if (this.f && !TextUtils.isEmpty(this.h)) {
            CreativeStyleToastFactory.LIZJ(this.itemView.getContext(), this.h);
        }
        if (this.c && this.f && !this.b) {
            AwemeDraft awemeDraft = this.d;
            if (awemeDraft != null) {
                DraftPreviewViewModel draftPreviewViewModel = this.o;
                draftPreviewViewModel.getClass();
                draftPreviewViewModel.e.setValue(awemeDraft);
            }
            ImageView imageView = this.r;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (!this.g) {
                this.z = System.currentTimeMillis();
                DraftVideoPlayerController draftVideoPlayerController = new DraftVideoPlayerController();
                this.y = draftVideoPlayerController;
                if (this.e != null) {
                    Object context = this.itemView.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    VideoPublishEditModel videoPublishEditModel = this.e;
                    Intrinsics.checkNotNull(videoPublishEditModel);
                    draftVideoPlayerController.LIZIZ((LifecycleOwner) context, videoPublishEditModel);
                }
                DraftVideoPlayerController draftVideoPlayerController2 = this.y;
                if (draftVideoPlayerController2 != null && (c0s1eLIZ4 = draftVideoPlayerController2.LIZ()) != null && (vEVideoEditor3 = c0s1eLIZ4.LJJIIZI) != null) {
                    vEVideoEditor3.LJIJI = new InterfaceC730870Sew() { // from class: X.0Gfu
                        @Override // X.InterfaceC730870Sew
                        public final void LJIILLIIL() {
                            VideoDraftPreviewHolder videoDraftPreviewHolder = this.LIZ;
                            long j = videoDraftPreviewHolder.z;
                            VideoPublishEditModel videoPublishEditModel2 = videoDraftPreviewHolder.e;
                            videoDraftPreviewHolder.getClass();
                            if (j > 0) {
                                CreativeMonitorExperiment.LJII("draft_feed_first_frame", new ALambdaS38S0100100_9(j, videoPublishEditModel2, 7));
                            }
                            VideoDraftPreviewHolder videoDraftPreviewHolder2 = this.LIZ;
                            long j2 = videoDraftPreviewHolder2.A;
                            VideoPublishEditModel videoPublishEditModel3 = videoDraftPreviewHolder2.e;
                            videoDraftPreviewHolder2.getClass();
                            if (j2 > 0) {
                                CreativeMonitorExperiment.LJII("draft_feed_load_total", new ALambdaS38S0100100_9(j2, videoPublishEditModel3, 6));
                            }
                        }
                    };
                }
                VideoPublishEditModel videoPublishEditModel2 = this.e;
                if (videoPublishEditModel2 != null && (multiEditVideoStatusRecordData = videoPublishEditModel2.multiEditVideoRecordData) != null && (multiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData) != null) {
                    multiEditVideoRecordData.needRemoveDraftPathCompare = true;
                }
                this.b = false;
                DraftVideoPlayerController draftVideoPlayerController3 = this.y;
                if (draftVideoPlayerController3 != null) {
                    Intrinsics.checkNotNull(videoPublishEditModel2);
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    draftVideoPlayerController3.LIZJ(context2, videoPublishEditModel2);
                }
                SurfaceView surfaceView = this.p;
                if (surfaceView != null) {
                    surfaceView.setVisibility(8);
                }
                DraftVideoPlayerController draftVideoPlayerController4 = this.y;
                if (draftVideoPlayerController4 != null && (c0s1eLIZ3 = draftVideoPlayerController4.LIZ()) != null) {
                    Context context3 = this.itemView.getContext();
                    Object context4 = this.itemView.getContext();
                    Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    c0s1eLIZ3.LIZLLL(context3, (LifecycleOwner) context4, this.p, false, true, null);
                }
                DraftVideoPlayerController draftVideoPlayerController5 = this.y;
                if (draftVideoPlayerController5 != null && (c0s1eLIZ2 = draftVideoPlayerController5.LIZ()) != null && (vEVideoEditor2 = c0s1eLIZ2.LJJIIZI) != null) {
                    vEVideoEditor2.LJJ().LJJLIIIJ(this.B);
                }
                DraftVideoPlayerController draftVideoPlayerController6 = this.y;
                if (draftVideoPlayerController6 != null && (c0s1eLIZ = draftVideoPlayerController6.LIZ()) != null && (vEVideoEditor = c0s1eLIZ.LJJIIZI) != null) {
                    vEVideoEditor.LJJ().LJIIL(true);
                }
                SurfaceView surfaceView2 = this.p;
                if (surfaceView2 != null) {
                    surfaceView2.setVisibility(0);
                }
                View view = this.itemView;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1FH9
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r3v7, types: [com.ss.android.ugc.aweme.comment.sticker.view.VideoReplyStickerView] */
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            final List<InteractStickerStruct> listLJIIJJI;
                            VideoPublishEditModel videoPublishEditModel3;
                            CommentVideoModel commentVideoModel;
                            final CommentStickerView commentStickerViewR2;
                            CommentVideoModel commentVideoModel2;
                            CommentVideoModel commentVideoModel3;
                            CommentVideoModel commentVideoModel4;
                            final List<InteractStickerStruct> listLJIIJJI2;
                            final CommentStickerNewViewV2 commentStickerNewViewV2R2;
                            CommentVideoModel commentVideoModel5;
                            CommentVideoModel commentVideoModel6;
                            final List<InteractStickerStruct> listLJIIJJI3;
                            MainBusinessContext mainBusinessContext;
                            VotingStickerView votingStickerView;
                            VoteEditText voteEditText;
                            Context context5;
                            int i;
                            final VideoDraftPreviewHolder videoDraftPreviewHolder = this.a;
                            VotingStickerView votingStickerView2 = videoDraftPreviewHolder.s;
                            if (votingStickerView2 != null) {
                                votingStickerView2.setVisibility(8);
                                final VideoPublishEditModel videoPublishEditModel4 = videoDraftPreviewHolder.e;
                                if (videoPublishEditModel4 != null && videoPublishEditModel4.getMainBusinessContext() != null && videoDraftPreviewHolder.p != null) {
                                    VideoPublishEditModel videoPublishEditModel5 = videoDraftPreviewHolder.e;
                                    if (videoPublishEditModel5 != null) {
                                        mainBusinessContext = videoPublishEditModel5.getMainBusinessContext();
                                    } else {
                                        mainBusinessContext = null;
                                    }
                                    final List<InteractStickerStruct> listLJIIJJI4 = C0TMS.LJIIJJI(mainBusinessContext, 1, InteractTrackPage.TRACK_PAGE_EDIT);
                                    if (listLJIIJJI4 != null && (!listLJIIJJI4.isEmpty()) && listLJIIJJI4.get(0).getVoteStruct() != null) {
                                        VoteStruct voteStruct = listLJIIJJI4.get(0).getVoteStruct();
                                        if (voteStruct != null && (votingStickerView = videoDraftPreviewHolder.s) != null) {
                                            ((TextView) votingStickerView.LIZ(R.id.hyr)).setText(voteStruct.getQuestion());
                                            votingStickerView.e = (int) voteStruct.voteType;
                                            int size = ((ArrayList) votingStickerView.d).size();
                                            int size2 = voteStruct.getOptions().size() - size;
                                            if (size2 > 0) {
                                                int i2 = 0;
                                                do {
                                                    LinearLayout linearLayout = votingStickerView.c;
                                                    if (linearLayout == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("container");
                                                        linearLayout = null;
                                                    }
                                                    int iIndexOfChild = linearLayout.indexOfChild(((C842190Wu6) CollectionsKt___CollectionsKt.last((List) votingStickerView.d)).LIZ);
                                                    LinearLayout linearLayout2 = votingStickerView.c;
                                                    if (linearLayout2 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("container");
                                                        linearLayout2 = null;
                                                    }
                                                    Context context6 = votingStickerView.getContext();
                                                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                                                    String string = votingStickerView.getContext().getString(R.string.__res_0x7f11b7fd);
                                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(size + i2 + 1)}, 1));
                                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                                    linearLayout2.addView(votingStickerView.LIZIZ(context6, str).LIZ, iIndexOfChild + 1);
                                                    i2++;
                                                } while (i2 < size2);
                                            } else if (size2 < 0) {
                                                while (true) {
                                                    int i3 = size2 + 1;
                                                    if (size2 >= 0) {
                                                        break;
                                                    }
                                                    ViewExtensionsKt.LJIIIZ(((C842190Wu6) CollectionsKt___CollectionsKt.last((List) votingStickerView.d)).LIZ);
                                                    CollectionsKt__MutableCollectionsKt.removeLast(votingStickerView.d);
                                                    size2 = i3;
                                                }
                                            }
                                            Iterator it = ((ArrayList) votingStickerView.d).iterator();
                                            int i4 = 0;
                                            while (it.hasNext()) {
                                                Object next = it.next();
                                                int i5 = i4 + 1;
                                                if (i4 < 0) {
                                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                }
                                                C842190Wu6 c842190Wu6 = (C842190Wu6) next;
                                                if (i4 == 0) {
                                                    context5 = votingStickerView.getContext();
                                                    i = R.string.__res_0x7f11b801;
                                                } else {
                                                    context5 = votingStickerView.getContext();
                                                    i = R.string.__res_0x7f11b802;
                                                }
                                                String string2 = context5.getString(i);
                                                Intrinsics.checkNotNull(string2);
                                                c842190Wu6.LIZIZ.setHint(string2);
                                                c842190Wu6.LIZIZ.setFilters(new InputFilter[0]);
                                                i4 = i5;
                                            }
                                            votingStickerView.LIZJ();
                                            List<OptionsBean> options = voteStruct.getOptions();
                                            Intrinsics.checkNotNullExpressionValue(options, "getOptions(...)");
                                            int i6 = 0;
                                            for (Object obj : options) {
                                                int i7 = i6 + 1;
                                                if (i6 < 0) {
                                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                }
                                                OptionsBean optionsBean = (OptionsBean) obj;
                                                C842190Wu6 c842190Wu62 = (C842190Wu6) CollectionsKt___CollectionsKt.getOrNull(votingStickerView.d, i6);
                                                if (c842190Wu62 != null && (voteEditText = c842190Wu62.LIZIZ) != null) {
                                                    voteEditText.setText(optionsBean.getPostOption());
                                                }
                                                i6 = i7;
                                            }
                                            Iterator it2 = ((ArrayList) votingStickerView.d).iterator();
                                            while (it2.hasNext()) {
                                                C759160TjT.LIZ(((C842190Wu6) it2.next()).LIZJ);
                                            }
                                        }
                                        VotingStickerView votingStickerView3 = videoDraftPreviewHolder.s;
                                        if (votingStickerView3 != null) {
                                            votingStickerView3.setTouchEnable(false);
                                        }
                                        VotingStickerView votingStickerView4 = videoDraftPreviewHolder.s;
                                        if (votingStickerView4 != null) {
                                            votingStickerView4.LIZ(R.id.hyr).setVisibility(8);
                                            votingStickerView4.LIZ(R.id.ohq).setVisibility(8);
                                            String realInput = ((VoteEditText) votingStickerView4.LIZ(R.id.hyr)).getRealInput();
                                            if (realInput != null && !StringsKt__StringsKt.isBlank(realInput)) {
                                                votingStickerView4.LIZ(R.id.hyr).setVisibility(0);
                                                votingStickerView4.LIZ(R.id.ohq).setVisibility(0);
                                            }
                                            Iterator it3 = ((ArrayList) votingStickerView4.d).iterator();
                                            while (it3.hasNext()) {
                                                C759160TjT.LIZ(((C842190Wu6) it3.next()).LIZJ);
                                            }
                                            Editable text = ((C842190Wu6) ((ArrayList) votingStickerView4.d).get(0)).LIZIZ.getText();
                                            if (text == null || text.length() == 0) {
                                                ((C842190Wu6) ((ArrayList) votingStickerView4.d).get(0)).LIZIZ.setText(R.string.__res_0x7f11b801);
                                            }
                                            Editable text2 = ((C842190Wu6) ((ArrayList) votingStickerView4.d).get(1)).LIZIZ.getText();
                                            if (text2 == null || text2.length() == 0) {
                                                ((C842190Wu6) ((ArrayList) votingStickerView4.d).get(1)).LIZIZ.setText(R.string.__res_0x7f11b802);
                                            }
                                        }
                                        VotingStickerView votingStickerView5 = videoDraftPreviewHolder.s;
                                        if (votingStickerView5 != null) {
                                            votingStickerView5.setEditEnable(false);
                                        }
                                        VotingStickerView votingStickerView6 = videoDraftPreviewHolder.s;
                                        if (votingStickerView6 != null) {
                                            TimonTransmit.android_view_View_post(votingStickerView6, new Runnable() { // from class: X.1FHA
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    ViewGroup.LayoutParams layoutParams;
                                                    int i8;
                                                    C0S1E c0s1eLIZ5;
                                                    C0S1H c0s1h;
                                                    VESize vESizeLJJ;
                                                    float width;
                                                    int i9;
                                                    C0S1E c0s1eLIZ6;
                                                    C0S1H c0s1h2;
                                                    VESize vESizeLJJ2;
                                                    NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(listLJIIJJI4.get(0));
                                                    Point pointT2 = videoDraftPreviewHolder.t2(new PointF(normalTrackTimeStampLJ.getX(), normalTrackTimeStampLJ.getY()));
                                                    SurfaceView surfaceView3 = videoDraftPreviewHolder.p;
                                                    if (surfaceView3 != null) {
                                                        layoutParams = surfaceView3.getLayoutParams();
                                                    } else {
                                                        layoutParams = null;
                                                    }
                                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                                    VotingStickerView votingStickerView7 = videoDraftPreviewHolder.s;
                                                    if (votingStickerView7 != null) {
                                                        float f = pointT2.x + layoutParams2.leftMargin;
                                                        Intrinsics.checkNotNull(votingStickerView7);
                                                        votingStickerView7.setX(f - (votingStickerView7.getWidth() / 2.0f));
                                                    }
                                                    VideoPublishEditModel videoPublishEditModel6 = videoDraftPreviewHolder.e;
                                                    if (videoPublishEditModel6 != null && videoPublishEditModel6.notUseCanvasSize()) {
                                                        if (videoPublishEditModel4.mVideoCanvasWidth > 0) {
                                                            Intrinsics.checkNotNull(videoDraftPreviewHolder.p);
                                                            VideoPublishEditModel videoPublishEditModel7 = videoPublishEditModel4;
                                                            width = ((r0.getWidth() * 1.0f) / videoPublishEditModel7.mVideoCanvasWidth) * videoPublishEditModel7.mVideoCanvasHeight;
                                                        } else {
                                                            width = 0.0f;
                                                        }
                                                        float y = width * normalTrackTimeStampLJ.getY();
                                                        DraftVideoPlayerController draftVideoPlayerController7 = videoDraftPreviewHolder.y;
                                                        if (draftVideoPlayerController7 != null && (c0s1eLIZ6 = draftVideoPlayerController7.LIZ()) != null && (c0s1h2 = c0s1eLIZ6.LJIJJ) != null && (vESizeLJJ2 = c0s1h2.LJJ()) != null) {
                                                            i9 = vESizeLJJ2.height;
                                                        } else {
                                                            i9 = 0;
                                                        }
                                                        Intrinsics.checkNotNull(videoDraftPreviewHolder.p);
                                                        float height = (r0.getHeight() - i9) / 2.0f;
                                                        VotingStickerView votingStickerView8 = videoDraftPreviewHolder.s;
                                                        if (votingStickerView8 != null) {
                                                            Intrinsics.checkNotNull(votingStickerView8);
                                                            votingStickerView8.setY(((y + layoutParams2.topMargin) + height) - (votingStickerView8.getHeight() / 2.0f));
                                                        }
                                                    } else {
                                                        DraftVideoPlayerController draftVideoPlayerController8 = videoDraftPreviewHolder.y;
                                                        if (draftVideoPlayerController8 != null && (c0s1eLIZ5 = draftVideoPlayerController8.LIZ()) != null && (c0s1h = c0s1eLIZ5.LJIJJ) != null && (vESizeLJJ = c0s1h.LJJ()) != null) {
                                                            i8 = vESizeLJJ.height;
                                                        } else {
                                                            i8 = 0;
                                                        }
                                                        Intrinsics.checkNotNull(videoDraftPreviewHolder.p);
                                                        float height2 = (r0.getHeight() - i8) / 2.0f;
                                                        VotingStickerView votingStickerView9 = videoDraftPreviewHolder.s;
                                                        if (votingStickerView9 != null) {
                                                            Intrinsics.checkNotNull(votingStickerView9);
                                                            votingStickerView9.setY(((pointT2.y + layoutParams2.topMargin) + height2) - (votingStickerView9.getHeight() / 2.0f));
                                                        }
                                                    }
                                                    VotingStickerView votingStickerView10 = videoDraftPreviewHolder.s;
                                                    if (votingStickerView10 != null) {
                                                        votingStickerView10.setRotation(normalTrackTimeStampLJ.getRotation());
                                                    }
                                                    float f2 = videoDraftPreviewHolder.t2(new PointF(normalTrackTimeStampLJ.getWidth(), normalTrackTimeStampLJ.getHeight())).x;
                                                    float fFloatValue = normalTrackTimeStampLJ.getScale().floatValue();
                                                    Intrinsics.checkNotNull(videoDraftPreviewHolder.s);
                                                    float width2 = f2 / (fFloatValue * r0.getWidth());
                                                    if (normalTrackTimeStampLJ.getScale().floatValue() * width2 < 2.14748365E9f) {
                                                        VotingStickerView votingStickerView11 = videoDraftPreviewHolder.s;
                                                        if (votingStickerView11 != null) {
                                                            votingStickerView11.setScaleX(normalTrackTimeStampLJ.getScale().floatValue() * width2);
                                                        }
                                                        VotingStickerView votingStickerView12 = videoDraftPreviewHolder.s;
                                                        if (votingStickerView12 != null) {
                                                            votingStickerView12.setScaleY(normalTrackTimeStampLJ.getScale().floatValue() * width2);
                                                        }
                                                    }
                                                    VotingStickerView votingStickerView13 = videoDraftPreviewHolder.s;
                                                    if (votingStickerView13 != null) {
                                                        votingStickerView13.setVisibility(0);
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                            final VideoDraftPreviewHolder videoDraftPreviewHolder2 = this.a;
                            RealLiveNoticeStickerView realLiveNoticeStickerView = videoDraftPreviewHolder2.f13105t;
                            if (realLiveNoticeStickerView != null) {
                                realLiveNoticeStickerView.setVisibility(8);
                                VideoPublishEditModel videoPublishEditModel6 = videoDraftPreviewHolder2.e;
                                if (videoPublishEditModel6 != null && videoPublishEditModel6.getMainBusinessContext() != null && videoDraftPreviewHolder2.p != null && (listLJIIJJI3 = C0TMS.LJIIJJI(videoPublishEditModel6.getMainBusinessContext(), 11, InteractTrackPage.TRACK_PAGE_EDIT)) != null && (!listLJIIJJI3.isEmpty()) && listLJIIJJI3.get(0).getLiveNoticeStruct() != null) {
                                    RealLiveNoticeStickerView realLiveNoticeStickerView2 = videoDraftPreviewHolder2.f13105t;
                                    if (realLiveNoticeStickerView2 != null) {
                                        realLiveNoticeStickerView2.LIZ(listLJIIJJI3.get(0).getLiveNoticeStruct());
                                    }
                                    RealLiveNoticeStickerView realLiveNoticeStickerView3 = videoDraftPreviewHolder2.f13105t;
                                    if (realLiveNoticeStickerView3 != null) {
                                        TimonTransmit.android_view_View_post(realLiveNoticeStickerView3, new Runnable() { // from class: X.1FHB
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ViewGroup.LayoutParams layoutParams;
                                                int i8;
                                                C0S1E c0s1eLIZ5;
                                                C0S1H c0s1h;
                                                VESize vESizeLJJ;
                                                NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(listLJIIJJI3.get(0));
                                                Point pointT2 = videoDraftPreviewHolder2.t2(new PointF(normalTrackTimeStampLJ.getX(), normalTrackTimeStampLJ.getY()));
                                                SurfaceView surfaceView3 = videoDraftPreviewHolder2.p;
                                                if (surfaceView3 != null) {
                                                    layoutParams = surfaceView3.getLayoutParams();
                                                } else {
                                                    layoutParams = null;
                                                }
                                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                                DraftVideoPlayerController draftVideoPlayerController7 = videoDraftPreviewHolder2.y;
                                                if (draftVideoPlayerController7 != null && (c0s1eLIZ5 = draftVideoPlayerController7.LIZ()) != null && (c0s1h = c0s1eLIZ5.LJIJJ) != null && (vESizeLJJ = c0s1h.LJJ()) != null) {
                                                    i8 = vESizeLJJ.height;
                                                } else {
                                                    i8 = 0;
                                                }
                                                Intrinsics.checkNotNull(videoDraftPreviewHolder2.p);
                                                float height = (r0.getHeight() - i8) / 2.0f;
                                                RealLiveNoticeStickerView realLiveNoticeStickerView4 = videoDraftPreviewHolder2.f13105t;
                                                if (realLiveNoticeStickerView4 != null) {
                                                    int i9 = pointT2.x + layoutParams2.leftMargin;
                                                    Intrinsics.checkNotNull(realLiveNoticeStickerView4);
                                                    realLiveNoticeStickerView4.setX(i9 - (realLiveNoticeStickerView4.getWidth() / 2));
                                                }
                                                RealLiveNoticeStickerView realLiveNoticeStickerView5 = videoDraftPreviewHolder2.f13105t;
                                                if (realLiveNoticeStickerView5 != null) {
                                                    Intrinsics.checkNotNull(realLiveNoticeStickerView5);
                                                    realLiveNoticeStickerView5.setY(((pointT2.y + layoutParams2.topMargin) + height) - (realLiveNoticeStickerView5.getHeight() / 2));
                                                }
                                                RealLiveNoticeStickerView realLiveNoticeStickerView6 = videoDraftPreviewHolder2.f13105t;
                                                if (realLiveNoticeStickerView6 != null) {
                                                    realLiveNoticeStickerView6.setRotation(normalTrackTimeStampLJ.getRotation());
                                                }
                                                float f = videoDraftPreviewHolder2.t2(new PointF(normalTrackTimeStampLJ.getWidth(), normalTrackTimeStampLJ.getHeight())).x;
                                                float fFloatValue = normalTrackTimeStampLJ.getScale().floatValue();
                                                Intrinsics.checkNotNull(videoDraftPreviewHolder2.f13105t);
                                                float width = f / (fFloatValue * r0.getWidth());
                                                if (normalTrackTimeStampLJ.getScale().floatValue() * width < 2.14748365E9f) {
                                                    RealLiveNoticeStickerView realLiveNoticeStickerView7 = videoDraftPreviewHolder2.f13105t;
                                                    if (realLiveNoticeStickerView7 != null) {
                                                        realLiveNoticeStickerView7.setScaleX(normalTrackTimeStampLJ.getScale().floatValue() * width);
                                                    }
                                                    RealLiveNoticeStickerView realLiveNoticeStickerView8 = videoDraftPreviewHolder2.f13105t;
                                                    if (realLiveNoticeStickerView8 != null) {
                                                        realLiveNoticeStickerView8.setScaleY(normalTrackTimeStampLJ.getScale().floatValue() * width);
                                                    }
                                                }
                                                RealLiveNoticeStickerView realLiveNoticeStickerView9 = videoDraftPreviewHolder2.f13105t;
                                                if (realLiveNoticeStickerView9 != null) {
                                                    realLiveNoticeStickerView9.setVisibility(0);
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                            final VideoDraftPreviewHolder videoDraftPreviewHolder3 = this.a;
                            Object value = videoDraftPreviewHolder3.u.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            ((View) value).setVisibility(8);
                            videoDraftPreviewHolder3.r2().setVisibility(8);
                            VideoPublishEditModel videoPublishEditModel7 = videoDraftPreviewHolder3.e;
                            if (videoPublishEditModel7 != null && videoPublishEditModel7.getMainBusinessContext() != null && videoDraftPreviewHolder3.p != null && (listLJIIJJI2 = C0TMS.LJIIJJI(videoPublishEditModel7.getMainBusinessContext(), 5, InteractTrackPage.TRACK_PAGE_EDIT)) != null && (!listLJIIJJI2.isEmpty()) && listLJIIJJI2.get(0).replyToAweme != null) {
                                VideoPublishEditModel videoPublishEditModel8 = videoDraftPreviewHolder3.e;
                                if (videoPublishEditModel8 != null && (commentVideoModel6 = videoPublishEditModel8.commentVideoModel) != null && commentVideoModel6.getType() == 1) {
                                    Object value2 = videoDraftPreviewHolder3.u.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                    commentStickerNewViewV2R2 = (VideoReplyStickerView) value2;
                                } else {
                                    commentStickerNewViewV2R2 = videoDraftPreviewHolder3.r2();
                                }
                                VideoPublishEditModel videoPublishEditModel9 = videoDraftPreviewHolder3.e;
                                if (videoPublishEditModel9 != null) {
                                    commentVideoModel5 = videoPublishEditModel9.commentVideoModel;
                                } else {
                                    commentVideoModel5 = null;
                                }
                                commentStickerNewViewV2R2.LIZLLL(commentVideoModel5, null);
                                TimonTransmit.android_view_View_post(commentStickerNewViewV2R2, new Runnable() { // from class: X.1FHD
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ViewGroup.LayoutParams layoutParams;
                                        int i8;
                                        C0S1E c0s1eLIZ5;
                                        C0S1H c0s1h;
                                        VESize vESizeLJJ;
                                        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(listLJIIJJI2.get(0));
                                        Point pointT2 = videoDraftPreviewHolder3.t2(new PointF(normalTrackTimeStampLJ.getX(), normalTrackTimeStampLJ.getY()));
                                        SurfaceView surfaceView3 = videoDraftPreviewHolder3.p;
                                        if (surfaceView3 != null) {
                                            layoutParams = surfaceView3.getLayoutParams();
                                        } else {
                                            layoutParams = null;
                                        }
                                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                        DraftVideoPlayerController draftVideoPlayerController7 = videoDraftPreviewHolder3.y;
                                        if (draftVideoPlayerController7 != null && (c0s1eLIZ5 = draftVideoPlayerController7.LIZ()) != null && (c0s1h = c0s1eLIZ5.LJIJJ) != null && (vESizeLJJ = c0s1h.LJJ()) != null) {
                                            i8 = vESizeLJJ.height;
                                        } else {
                                            i8 = 0;
                                        }
                                        Intrinsics.checkNotNull(videoDraftPreviewHolder3.p);
                                        ((View) commentStickerNewViewV2R2).setX((pointT2.x + layoutParams2.leftMargin) - (((View) r4).getWidth() / 2));
                                        Object obj2 = commentStickerNewViewV2R2;
                                        ((View) obj2).setY(((pointT2.y + layoutParams2.topMargin) + ((r0.getHeight() - i8) / 2.0f)) - (((View) obj2).getHeight() / 2));
                                        ((View) commentStickerNewViewV2R2).setRotation(normalTrackTimeStampLJ.getRotation());
                                        if (normalTrackTimeStampLJ.getScale().floatValue() < 2.14748365E9f) {
                                            View view2 = (View) commentStickerNewViewV2R2;
                                            Float scale = normalTrackTimeStampLJ.getScale();
                                            Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                                            view2.setScaleX(scale.floatValue());
                                            View view3 = (View) commentStickerNewViewV2R2;
                                            Float scale2 = normalTrackTimeStampLJ.getScale();
                                            Intrinsics.checkNotNullExpressionValue(scale2, "getScale(...)");
                                            view3.setScaleY(scale2.floatValue());
                                        }
                                        ((View) commentStickerNewViewV2R2).setVisibility(0);
                                    }
                                });
                            }
                            final VideoDraftPreviewHolder videoDraftPreviewHolder4 = this.a;
                            Object value3 = videoDraftPreviewHolder4.v.getValue();
                            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                            ((View) value3).setVisibility(8);
                            videoDraftPreviewHolder4.r2().setVisibility(8);
                            Object value4 = videoDraftPreviewHolder4.x.getValue();
                            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                            ((View) value4).setVisibility(8);
                            VideoPublishEditModel videoPublishEditModel10 = videoDraftPreviewHolder4.e;
                            if (videoPublishEditModel10 != null && videoPublishEditModel10.getMainBusinessContext() != null && videoDraftPreviewHolder4.p != null && (listLJIIJJI = C0TMS.LJIIJJI(videoPublishEditModel10.getMainBusinessContext(), 6, InteractTrackPage.TRACK_PAGE_EDIT)) != null && (!listLJIIJJI.isEmpty()) && listLJIIJJI.get(0).replyToComment != null && (videoPublishEditModel3 = videoDraftPreviewHolder4.e) != null && videoPublishEditModel3.commentVideoModel != null) {
                                if (videoPublishEditModel3 != null && (commentVideoModel4 = videoPublishEditModel3.commentVideoModel) != null && commentVideoModel4.getType() == 2) {
                                    Object value5 = videoDraftPreviewHolder4.v.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                    commentStickerViewR2 = (CommentStickerView) value5;
                                } else {
                                    VideoPublishEditModel videoPublishEditModel11 = videoDraftPreviewHolder4.e;
                                    if (videoPublishEditModel11 != null && (commentVideoModel2 = videoPublishEditModel11.commentVideoModel) != null && commentVideoModel2.getType() == 3) {
                                        commentStickerViewR2 = videoDraftPreviewHolder4.r2();
                                    } else {
                                        VideoPublishEditModel videoPublishEditModel12 = videoDraftPreviewHolder4.e;
                                        if (videoPublishEditModel12 == null || (commentVideoModel = videoPublishEditModel12.commentVideoModel) == null || commentVideoModel.getType() != 0) {
                                            return;
                                        }
                                        Object value6 = videoDraftPreviewHolder4.x.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                        commentStickerViewR2 = (CommentStickerView) value6;
                                    }
                                }
                                if (commentStickerViewR2 != null) {
                                    VideoPublishEditModel videoPublishEditModel13 = videoDraftPreviewHolder4.e;
                                    if (videoPublishEditModel13 != null) {
                                        commentVideoModel3 = videoPublishEditModel13.commentVideoModel;
                                    } else {
                                        commentVideoModel3 = null;
                                    }
                                    commentStickerViewR2.LIZLLL(commentVideoModel3, null);
                                    TimonTransmit.android_view_View_post(commentStickerViewR2, new Runnable() { // from class: X.1FHC
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ViewGroup.LayoutParams layoutParams;
                                            int i8;
                                            C0S1E c0s1eLIZ5;
                                            C0S1H c0s1h;
                                            VESize vESizeLJJ;
                                            NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(listLJIIJJI.get(0));
                                            Point pointT2 = videoDraftPreviewHolder4.t2(new PointF(normalTrackTimeStampLJ.getX(), normalTrackTimeStampLJ.getY()));
                                            SurfaceView surfaceView3 = videoDraftPreviewHolder4.p;
                                            if (surfaceView3 != null) {
                                                layoutParams = surfaceView3.getLayoutParams();
                                            } else {
                                                layoutParams = null;
                                            }
                                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                            DraftVideoPlayerController draftVideoPlayerController7 = videoDraftPreviewHolder4.y;
                                            if (draftVideoPlayerController7 != null && (c0s1eLIZ5 = draftVideoPlayerController7.LIZ()) != null && (c0s1h = c0s1eLIZ5.LJIJJ) != null && (vESizeLJJ = c0s1h.LJJ()) != null) {
                                                i8 = vESizeLJJ.height;
                                            } else {
                                                i8 = 0;
                                            }
                                            Intrinsics.checkNotNull(videoDraftPreviewHolder4.p);
                                            commentStickerViewR2.setX((pointT2.x + layoutParams2.leftMargin) - (r2.getWidth() / 2));
                                            CommentStickerView commentStickerView = commentStickerViewR2;
                                            commentStickerView.setY(((pointT2.y + layoutParams2.topMargin) + ((r0.getHeight() - i8) / 2.0f)) - (commentStickerView.getHeight() / 2));
                                            commentStickerViewR2.setRotation(normalTrackTimeStampLJ.getRotation());
                                            if (normalTrackTimeStampLJ.getScale().floatValue() < 2.14748365E9f) {
                                                CommentStickerView commentStickerView2 = commentStickerViewR2;
                                                Float scale = normalTrackTimeStampLJ.getScale();
                                                Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                                                commentStickerView2.setScaleX(scale.floatValue());
                                                CommentStickerView commentStickerView3 = commentStickerViewR2;
                                                Float scale2 = normalTrackTimeStampLJ.getScale();
                                                Intrinsics.checkNotNullExpressionValue(scale2, "getScale(...)");
                                                commentStickerView3.setScaleY(scale2.floatValue());
                                            }
                                            commentStickerViewR2.setVisibility(0);
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
                this.g = true;
            }
            View view2 = this.itemView;
            if (view2 != null) {
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.1FH5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf;
                        int iIntValue;
                        C0S1E c0s1eLIZ5;
                        VEVideoEditor vEVideoEditor4;
                        C0S1E c0s1eLIZ6;
                        VEVideoEditor vEVideoEditor5;
                        DraftVideoPlayerController draftVideoPlayerController7 = this.a.y;
                        Integer numValueOf2 = null;
                        if (draftVideoPlayerController7 != null && (c0s1eLIZ6 = draftVideoPlayerController7.LIZ()) != null && (vEVideoEditor5 = c0s1eLIZ6.LJJIIZI) != null) {
                            numValueOf = Integer.valueOf(vEVideoEditor5.LJJ().prepare());
                        } else {
                            numValueOf = null;
                        }
                        DraftVideoPlayerController draftVideoPlayerController8 = this.a.y;
                        if (draftVideoPlayerController8 != null && (c0s1eLIZ5 = draftVideoPlayerController8.LIZ()) != null && (vEVideoEditor4 = c0s1eLIZ5.LJJIIZI) != null) {
                            numValueOf2 = Integer.valueOf(vEVideoEditor4.LJJ().play());
                        }
                        VideoDraftPreviewHolder videoDraftPreviewHolder = this.a;
                        int iIntValue2 = 0;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        }
                        videoDraftPreviewHolder.getClass();
                        if (iIntValue != 0) {
                            CreativeMonitorExperiment.LJII("draft_feed_error", new ALambdaS24S0001000_9(iIntValue, 10));
                        } else if (iIntValue2 != 0) {
                            CreativeMonitorExperiment.LJII("draft_feed_error", new ALambdaS24S0001000_9(iIntValue, 11));
                        }
                        VideoDraftPreviewHolder videoDraftPreviewHolder2 = this.a;
                        videoDraftPreviewHolder2.b = true;
                        AbsPreviewViewHolder.j2(videoDraftPreviewHolder2.e);
                        VideoDraftPreviewHolder videoDraftPreviewHolder3 = this.a;
                        videoDraftPreviewHolder3.getClass();
                        videoDraftPreviewHolder3.j = System.currentTimeMillis();
                    }
                });
            }
        }
    }

    public final Point t2(PointF pointF) {
        int i;
        C0S1E c0s1eLIZ;
        C0S1H c0s1h;
        VESize vESizeLJJ;
        C0S1E c0s1eLIZ2;
        C0S1H c0s1h2;
        VESize vESizeLJJ2;
        Point point = new Point();
        DraftVideoPlayerController draftVideoPlayerController = this.y;
        int i2 = 0;
        if (draftVideoPlayerController != null && (c0s1eLIZ2 = draftVideoPlayerController.LIZ()) != null && (c0s1h2 = c0s1eLIZ2.LJIJJ) != null && (vESizeLJJ2 = c0s1h2.LJJ()) != null) {
            i = vESizeLJJ2.width;
        } else {
            i = 0;
        }
        DraftVideoPlayerController draftVideoPlayerController2 = this.y;
        if (draftVideoPlayerController2 != null && (c0s1eLIZ = draftVideoPlayerController2.LIZ()) != null && (c0s1h = c0s1eLIZ.LJIJJ) != null && (vESizeLJJ = c0s1h.LJJ()) != null) {
            i2 = vESizeLJJ.height;
        }
        point.set((int) (i * pointF.x), (int) (i2 * pointF.y));
        return point;
    }

    public final void s2(boolean z, boolean z2) {
        if (z) {
            this.c = true;
            this.o.al1(true);
            if (z2) {
                m2();
                return;
            }
            return;
        }
        this.c = false;
        this.o.al1(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00de  */
    @Override // com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2(com.ss.android.ugc.aweme.draft.model.AwemeDraft r7, final com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.VideoDraftPreviewHolder.o2(com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1FH7] */
    public VideoDraftPreviewHolder(C0R3T parentAdapter, View itemView, DraftPreviewViewModel viewModel) {
        SimpleDraweeView simpleDraweeView;
        LineProgressBar lineProgressBar;
        SurfaceView surfaceView;
        ImageView imageView;
        VotingStickerView votingStickerView;
        SurfaceHolder holder;
        super(parentAdapter, itemView);
        Intrinsics.checkNotNullParameter(parentAdapter, "parentAdapter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.o = viewModel;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(itemView, 336));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(itemView, 333));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(itemView, 334));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(itemView, 335));
        new VideoEditorConfigure();
        View view = this.itemView;
        if (view != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4nb_res_0x7f0ac6c2);
        } else {
            simpleDraweeView = null;
        }
        this.q = simpleDraweeView;
        View view2 = this.itemView;
        if (view2 != null) {
            lineProgressBar = (LineProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u2k);
        } else {
            lineProgressBar = null;
        }
        this.i = lineProgressBar;
        View view3 = this.itemView;
        if (view3 != null) {
            surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zld);
        } else {
            surfaceView = null;
        }
        this.p = surfaceView;
        View view4 = this.itemView;
        if (view4 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.maw);
        } else {
            imageView = null;
        }
        this.r = imageView;
        SurfaceView surfaceView2 = this.p;
        if (surfaceView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(surfaceView2, new ACListenerS43S0100000_6(this, 603));
        }
        SurfaceView surfaceView3 = this.p;
        if (surfaceView3 != null && (holder = surfaceView3.getHolder()) != null) {
            holder.setFormat(0);
        }
        Object context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) context).getLifecycle().addObserver(this);
        View view5 = this.itemView;
        if (view5 != null) {
            votingStickerView = (VotingStickerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ulz);
        } else {
            votingStickerView = null;
        }
        this.s = votingStickerView;
        View view6 = this.itemView;
        this.f13105t = view6 != null ? (RealLiveNoticeStickerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.uht) : null;
        this.B = new InterfaceC1098280eZr() { // from class: X.1FH7
            @Override // X.InterfaceC1098280eZr
            public final void LIZIZ(int i) {
                SimpleDraweeView simpleDraweeView2;
                if (i > 0) {
                    VideoDraftPreviewHolder videoDraftPreviewHolder = this.LIZ;
                    if (videoDraftPreviewHolder.b && (simpleDraweeView2 = videoDraftPreviewHolder.q) != null) {
                        simpleDraweeView2.setVisibility(8);
                    }
                }
            }
        };
    }
}
