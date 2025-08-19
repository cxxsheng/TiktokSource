package com.bytedance.android.shopping.commentv3.view;

import X.C0DMV;
import X.C0DRH;
import X.C0DS0;
import X.C0DXL;
import X.C0DXP;
import X.C15RP;
import X.C15RT;
import X.C15S3;
import X.C15U0;
import X.C15U6;
import X.C15U7;
import X.C15UD;
import X.C15UE;
import X.C15UF;
import X.C15UM;
import X.C20562315Ri;
import X.C20568515Ts;
import X.C346750Dbq;
import X.C359090Dvk;
import X.InterfaceC346760Dbr;
import X.InterfaceC346790Dbu;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.Direction;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.data.CommentDataCenter;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.gallery2.newgallery.NewGalleryViewer;
import com.bytedance.android.shopping.utils.CommentPagePreFetchPic;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentGalleryDialog extends NewGalleryViewer {
    public final C15U0 commentGalleryIndicator;
    public Function0<Unit> enterMultipicModeCb;
    public HashSet<Integer> galleryViewerShowPosition;
    public int originPosition;
    public final C15RP viewModel;

    @Override // com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog
    public boolean enableBigPicOpt() {
        return true;
    }

    @Override // com.bytedance.android.shopping.gallery2.newgallery.NewGalleryViewer, com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final void loadMore() {
        this.viewModel.LIZLLL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C346750Dbq c346750Dbq;
        int i;
        InterfaceC346760Dbr interfaceC346760Dbr;
        if (!isShowing()) {
            return;
        }
        C0DS0 galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346750Dbq) && (c346750Dbq = (C346750Dbq) galleyAdapter) != null && (i = c346750Dbq.j) >= 0) {
            TransitionListener transitionListener = c346750Dbq.g.get(i);
            if ((transitionListener instanceof InterfaceC346760Dbr) && (interfaceC346760Dbr = (InterfaceC346760Dbr) transitionListener) != null) {
                interfaceC346760Dbr.E();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C346750Dbq c346750Dbq;
        int i;
        InterfaceC346760Dbr interfaceC346760Dbr;
        if (!isShowing()) {
            return;
        }
        C0DS0 galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346750Dbq) && (c346750Dbq = (C346750Dbq) galleyAdapter) != null && (i = c346750Dbq.j) >= 0) {
            TransitionListener transitionListener = c346750Dbq.g.get(i);
            if ((transitionListener instanceof InterfaceC346760Dbr) && (interfaceC346760Dbr = (InterfaceC346760Dbr) transitionListener) != null) {
                interfaceC346760Dbr.w();
            }
        }
    }

    @Override // com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Iterable arrayList;
        int i;
        String str;
        String str2;
        int size;
        Object next;
        super.dismiss();
        int size2 = 0;
        CommentPagePreFetchPic.LIZJ = false;
        Iterator<Integer> it = this.galleryViewerShowPosition.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            int iAbs = Math.abs(it.next().intValue() - this.originPosition) + 1;
            if (iAbs > i2) {
                i2 = iAbs;
            }
        }
        C15U6 curCommentGalleryModel = this.commentGalleryIndicator.getCurCommentGalleryModel();
        if (curCommentGalleryModel != null) {
            C15RT value = this.viewModel.LJFF.LJIIL.getValue();
            if (value == null || (arrayList = value.LIZ) == null) {
                arrayList = new ArrayList();
            }
            int i3 = 0;
            int i4 = 0;
            for (Object obj : arrayList) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((CommentNodeVO) obj).getId() == curCommentGalleryModel.LIZJ.getId()) {
                    i4 = i3;
                }
                i3 = i5;
            }
            C15UM c15um = C15UM.LIZ;
            if (curCommentGalleryModel.LIZ.getType() == 8) {
                i = 1;
            } else {
                i = 2;
            }
            int i6 = i4 + 1;
            CommentNodeVO commentNodeVO = curCommentGalleryModel.LIZJ;
            String str3 = "pic";
            if (this.viewModel.LIZJ()) {
                str = "pic";
            } else {
                str = "list";
            }
            Context context = getContext();
            c15um.getClass();
            C15UM.LJIJ(i, i6, i2, commentNodeVO, str, context);
            C20562315Ri c20562315Ri = this.viewModel.LIZIZ;
            String event = EventName.CLICK.getEvent();
            String type = EntranceType.LIST_IMAGE_PREVIEW_EXIT.getType();
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("comment_id", Long.valueOf(curCommentGalleryModel.LIZJ.getId()));
            if (curCommentGalleryModel.LIZ.getType() == 8) {
                str2 = UGCMonitor.TYPE_VIDEO;
            } else {
                str2 = "picture";
            }
            pairArr[1] = TuplesKt.to("content_type", str2);
            pairArr[2] = TuplesKt.to("comment_rank", Integer.valueOf(i6));
            if (!this.viewModel.LIZJ()) {
                str3 = "list";
            }
            pairArr[3] = TuplesKt.to("comment_switch_type", str3);
            pairArr[4] = TuplesKt.to("show_num", Integer.valueOf(i2));
            List<PromotionVideoInfo> videoInfo = curCommentGalleryModel.LIZJ.getVideoInfo();
            if (videoInfo != null) {
                size = videoInfo.size();
            } else {
                size = 0;
            }
            pairArr[5] = TuplesKt.to("video_num", Integer.valueOf(size));
            List<PromotionProductCommentPhotoDTO> imagesInfos = curCommentGalleryModel.LIZJ.getImagesInfos();
            if (imagesInfos != null) {
                size2 = imagesInfos.size();
            }
            pairArr[6] = TuplesKt.to("picture_num", Integer.valueOf(size2));
            pairArr[7] = TuplesKt.to("content_rank", Integer.valueOf(i6));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            List<C359090Dvk> tagsInfo = curCommentGalleryModel.LIZJ.getTagsInfo();
            if (tagsInfo != null) {
                Iterator<T> it2 = tagsInfo.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((C359090Dvk) next).LIZ, "2")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C359090Dvk c359090Dvk = (C359090Dvk) next;
                if (c359090Dvk != null) {
                    mapMutableMapOf.put("user_comment_level", String.valueOf(c359090Dvk.LIZIZ));
                }
            }
            C15S3.LIZ(c20562315Ri, event, type, mapMutableMapOf, null, null, ReportExperiment.MASK_REPORT);
        }
    }

    @Override // com.bytedance.android.shopping.gallery2.newgallery.NewGalleryViewer, com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog
    public void onPageUnSelected(int i) {
        super.onPageUnSelected(i);
    }

    public final void setEnterMultipicModeCb(Function0<Unit> enterMultipicModeCB) {
        Intrinsics.checkNotNullParameter(enterMultipicModeCB, "enterMultipicModeCB");
        this.enterMultipicModeCb = enterMultipicModeCB;
    }

    @Override // com.bytedance.android.shopping.gallery2.newgallery.NewGalleryViewer, com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog
    public void onPageSelected(int i) {
        C346750Dbq c346750Dbq;
        super.onPageSelected(i);
        this.galleryViewerShowPosition.add(Integer.valueOf(i));
        C0DS0 galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346750Dbq) && (c346750Dbq = (C346750Dbq) galleyAdapter) != null) {
            c346750Dbq.onPageSelected(i);
        }
    }

    public final void diggComment(CommentNodeVO commentNodeVO) {
        long j;
        if (commentNodeVO == null) {
            return;
        }
        boolean liked = commentNodeVO.getLiked();
        long likes = commentNodeVO.getLikes();
        if (liked) {
            j = 2;
        } else {
            j = 1;
        }
        C0DXL.LIZ(new C0DXP(commentNodeVO.getId(), j, likes), new ALambdaS515S0200000_42(this, commentNodeVO, 13));
    }

    public final List<C15U6> updateData(List<CommentNodeVO> comments, FetchFrom from) {
        String str;
        ECCommentVideo eCCommentVideo;
        ECCommentVideo eCCommentVideo2;
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(from, "from");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CommentGalleryDialog commentGalleryDialog = this;
        if (commentGalleryDialog.viewModel.LIZJ()) {
            str = "pic";
        } else {
            str = "list";
        }
        int i = 0;
        for (Object obj : comments) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CommentNodeVO commentNodeVO = (CommentNodeVO) obj;
            List<PromotionVideoInfo> videoInfo = commentNodeVO.getVideoInfo();
            String str2 = null;
            if (videoInfo != null) {
                int i3 = 0;
                for (Object obj2 : videoInfo) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    PromotionVideoInfo promotionVideoInfo = (PromotionVideoInfo) obj2;
                    String mainUrl = promotionVideoInfo.getMainUrl();
                    String backupUrl = promotionVideoInfo.getBackupUrl();
                    String videoId = promotionVideoInfo.getVideoId();
                    String posterUrl = promotionVideoInfo.getPosterUrl();
                    Integer numValueOf = Integer.valueOf((int) promotionVideoInfo.getWidth());
                    Integer numValueOf2 = Integer.valueOf((int) promotionVideoInfo.getHeight());
                    List<ECCommentVideo> videoInfoV2 = commentNodeVO.getVideoInfoV2();
                    if (videoInfoV2 != null) {
                        eCCommentVideo2 = (ECCommentVideo) CollectionsKt___CollectionsKt.getOrNull(videoInfoV2, i3);
                    } else {
                        eCCommentVideo2 = null;
                    }
                    C15UE c15ueTransferToCommentVideoModel = commentGalleryDialog.transferToCommentVideoModel(mainUrl, backupUrl, videoId, posterUrl, numValueOf, numValueOf2, null, i2, i3, str, commentNodeVO, eCCommentVideo2);
                    arrayList.add(c15ueTransferToCommentVideoModel);
                    arrayList2.add(new C15U6(c15ueTransferToCommentVideoModel, false, commentNodeVO));
                    i3 = i4;
                }
            }
            List<PromotionProductCommentPhotoDTO> imagesInfos = commentNodeVO.getImagesInfos();
            if (imagesInfos != null) {
                int i5 = 0;
                for (Object obj3 : imagesInfos) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTO = (PromotionProductCommentPhotoDTO) obj3;
                    C15UE c15ueTransferToCommentImageModel = commentGalleryDialog.transferToCommentImageModel(Integer.valueOf(promotionProductCommentPhotoDTO.getWidth()), Integer.valueOf(promotionProductCommentPhotoDTO.getHeight()), promotionProductCommentPhotoDTO.getUrl(), promotionProductCommentPhotoDTO.getThumbnail(), i2, i5, str, commentNodeVO);
                    arrayList.add(c15ueTransferToCommentImageModel);
                    arrayList2.add(new C15U6(c15ueTransferToCommentImageModel, false, commentNodeVO));
                    i5 = i6;
                }
            }
            List<PromotionProductCommentAppendDTO> appendComment = commentNodeVO.getAppendComment();
            if (appendComment != null) {
                for (PromotionProductCommentAppendDTO promotionProductCommentAppendDTO : appendComment) {
                    boolean z = true;
                    if (promotionProductCommentAppendDTO.getVideosV2() != null) {
                        List<ECCommentVideo> videosV2 = promotionProductCommentAppendDTO.getVideosV2();
                        if (videosV2 != null) {
                            int i7 = 0;
                            for (Object obj4 : videosV2) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                ECCommentVideo eCCommentVideo3 = (ECCommentVideo) obj4;
                                CommentNodeVO commentNodeVO2 = commentNodeVO;
                                commentGalleryDialog = commentGalleryDialog;
                                String str3 = str2;
                                String str4 = str2;
                                String str5 = str2;
                                String str6 = str2;
                                str2 = str2;
                                i2 = i2;
                                str = str;
                                C15UE c15ueTransferToCommentVideoModel2 = commentGalleryDialog.transferToCommentVideoModel(str3, str4, str5, str6, Integer.valueOf(eCCommentVideo3.getWidth()), Integer.valueOf(eCCommentVideo3.getHeight()), str2, i2, i7, str, commentNodeVO2, eCCommentVideo3);
                                arrayList.add(c15ueTransferToCommentVideoModel2);
                                arrayList2.add(new C15U6(c15ueTransferToCommentVideoModel2, true, commentNodeVO2));
                                z = true;
                                commentNodeVO = commentNodeVO2;
                                i7 = i8;
                            }
                        }
                    } else {
                        List<PromotionVideoInfo> videos = promotionProductCommentAppendDTO.getVideos();
                        if (videos != null) {
                            int i9 = 0;
                            for (Object obj5 : videos) {
                                int i10 = i9 + 1;
                                if (i9 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                PromotionVideoInfo promotionVideoInfo2 = (PromotionVideoInfo) obj5;
                                String mainUrl2 = promotionVideoInfo2.getMainUrl();
                                String backupUrl2 = promotionVideoInfo2.getBackupUrl();
                                String videoId2 = promotionVideoInfo2.getVideoId();
                                String posterUrl2 = promotionVideoInfo2.getPosterUrl();
                                Integer numValueOf3 = Integer.valueOf((int) promotionVideoInfo2.getWidth());
                                Integer numValueOf4 = Integer.valueOf((int) promotionVideoInfo2.getHeight());
                                List<ECCommentVideo> videosV22 = promotionProductCommentAppendDTO.getVideosV2();
                                if (videosV22 != null) {
                                    eCCommentVideo = (ECCommentVideo) CollectionsKt___CollectionsKt.getOrNull(videosV22, i9);
                                } else {
                                    eCCommentVideo = str2;
                                }
                                CommentNodeVO commentNodeVO3 = commentNodeVO;
                                C15UE c15ueTransferToCommentVideoModel3 = commentGalleryDialog.transferToCommentVideoModel(mainUrl2, backupUrl2, videoId2, posterUrl2, numValueOf3, numValueOf4, str2, i2, i9, str, commentNodeVO3, eCCommentVideo);
                                arrayList.add(c15ueTransferToCommentVideoModel3);
                                z = true;
                                arrayList2.add(new C15U6(c15ueTransferToCommentVideoModel3, true, commentNodeVO3));
                                commentNodeVO = commentNodeVO3;
                                i9 = i10;
                            }
                        }
                    }
                    List<PromotionProductCommentPhotoDTO> photos = promotionProductCommentAppendDTO.getPhotos();
                    if (photos != null) {
                        int i11 = 0;
                        for (Object obj6 : photos) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTO2 = (PromotionProductCommentPhotoDTO) obj6;
                            C15UE c15ueTransferToCommentImageModel2 = commentGalleryDialog.transferToCommentImageModel(Integer.valueOf(promotionProductCommentPhotoDTO2.getWidth()), Integer.valueOf(promotionProductCommentPhotoDTO2.getHeight()), promotionProductCommentPhotoDTO2.getUrl(), promotionProductCommentPhotoDTO2.getThumbnail(), i2, i11, str, commentNodeVO);
                            arrayList.add(c15ueTransferToCommentImageModel2);
                            arrayList2.add(new C15U6(c15ueTransferToCommentImageModel2, z, commentNodeVO));
                            i11 = i12;
                        }
                    }
                }
            }
            i = i2;
        }
        commentGalleryDialog.commentGalleryIndicator.B6(arrayList2);
        if (from != FetchFrom.LIKE_CLICKED) {
            commentGalleryDialog.getGalleyAdapter().b = arrayList;
            commentGalleryDialog.getGalleyAdapter().notifyDataSetChanged();
        }
        return arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentGalleryDialog(Context context, LifecycleOwner lifecycleOwner, C15RP viewModel) {
        C346750Dbq c346750Dbq;
        super(context, new C346750Dbq(true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        C15U0 c15u0 = new C15U0(context, null, 0);
        this.commentGalleryIndicator = c15u0;
        this.galleryViewerShowPosition = new HashSet<>();
        addIndicatorView(c15u0);
        removeIndicatorView(getIndexIndicator());
        c15u0.setLoadMoreListener(new ALambdaS873S0100000_42(this, 62));
        c15u0.setBackListener(new ALambdaS873S0100000_42(this, 63));
        c15u0.setSwitchModeListener(new ALambdaS567S0200000_42(this, context, 9));
        c15u0.setDiggCommentListener(new ALambdaS926S0100000_42(this, 83));
        AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 54);
        viewModel.getClass();
        CommentDataCenter commentDataCenter = viewModel.LJFF;
        commentDataCenter.getClass();
        commentDataCenter.LJIIL.observe(lifecycleOwner, aObjectS179S0100000_42);
        List<?> listLIZJ = viewModel.LJFF.LIZJ();
        if (listLIZJ != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if ((next instanceof Map) && Intrinsics.areEqual(((Map) next).get("name"), "图/视频")) {
                    if (next == null) {
                        break;
                    }
                }
            }
            this.commentGalleryIndicator.Xp();
        } else {
            this.commentGalleryIndicator.Xp();
        }
        C0DS0 galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346750Dbq) && (c346750Dbq = (C346750Dbq) galleyAdapter) != null) {
            c346750Dbq.i = new InterfaceC346790Dbu() { // from class: X.15UB
                @Override // X.InterfaceC346790Dbu
                public final void startTrackingTouch() {
                    this.LIZ.commentGalleryIndicator.DQ();
                }

                @Override // X.InterfaceC346790Dbu
                public final void stopTrackingTouch() {
                    this.LIZ.commentGalleryIndicator.k6();
                }
            };
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        getOnScrollListeners().add(new C0DRH() { // from class: X.15S4
            @Override // X.C0DRH
            public final void LIZ(Direction direction) {
                Intrinsics.checkNotNullParameter(direction, "direction");
                C15S3.LIZ(this.LIZ.viewModel.LIZIZ, EventName.STATE.getEvent(), EntranceType.LIST_IMAGE_PREVIEW_SCROLL.getType(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scroll_direction", direction.getValue())), null, null, ReportExperiment.MASK_REPORT);
            }
        });
        this.commentGalleryIndicator.setExpandBtnClickListener(new ALambdaS873S0100000_42(this, 64));
    }

    private final int calculateGalleryPosition(List<C15U6> list, String str, int i, boolean z) {
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C15U6 c15u6 = (C15U6) obj;
            if (Intrinsics.areEqual(String.valueOf(c15u6.LIZJ.getId()), str) && c15u6.LIZIZ == z) {
                return i2 + i;
            }
            i2 = i3;
        }
        return 0;
    }

    public final void showToPosition(List<CommentNodeVO> comments, String commentId, int i, boolean z, View view) {
        GalleryMediaModel galleryMediaModel;
        String thumbnail;
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(view, "view");
        List<C15U6> listUpdateData = updateData(comments, FetchFrom.INIT);
        int iCalculateGalleryPosition = calculateGalleryPosition(listUpdateData, commentId, i, z);
        this.originPosition = iCalculateGalleryPosition;
        final C15U6 c15u6 = (C15U6) CollectionsKt___CollectionsKt.getOrNull(listUpdateData, iCalculateGalleryPosition);
        if (c15u6 != null && (galleryMediaModel = c15u6.LIZ) != null && (thumbnail = galleryMediaModel.getThumbnail()) != null && thumbnail.length() != 0 && ECFrescoHelper.isDownloaded(Uri.parse(thumbnail))) {
            ECUrlModel eCUrlModel = new ECUrlModel();
            ArrayList arrayList = new ArrayList();
            arrayList.add(thumbnail);
            eCUrlModel.setUrlList(arrayList);
            ECFrescoHelper.loadBitmapSynchronized(eCUrlModel, -1, -1, new ECFrescoHelper.ConsumerC() { // from class: X.15U4
                @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                public final void accept(Object obj) {
                    Bitmap bitmap = (Bitmap) obj;
                    if (bitmap != null) {
                        c15u6.LIZ.setPlaceHolderDrawable(new BitmapDrawable(this.getContext().getResources(), bitmap));
                    }
                }
            });
        }
        showAnimated(this.originPosition, view);
        C15UM c15um = C15UM.LIZ;
        Context context = getContext();
        c15um.getClass();
        C0DMV.LIZIZ(new C15UD(), context, null);
        C15S3.LIZ(this.viewModel.LIZIZ, EventName.SHOW.getEvent(), EntranceType.LIST_IMAGE_PREVIEW.getType(), new LinkedHashMap(), null, null, ReportExperiment.MASK_REPORT);
    }

    private final C15UE transferToCommentImageModel(Integer num, Integer num2, String str, String str2, int i, int i2, String str3, CommentNodeVO commentNodeVO) {
        C15UF c15uf = new C15UF();
        c15uf.LIZIZ = 7;
        c15uf.setWidth(num);
        c15uf.setHeight(num2);
        c15uf.setUrl(str);
        c15uf.setThumbnail(str2);
        c15uf.LIZ = C20568515Ts.LIZ(commentNodeVO, 2, i2, i, str3, commentNodeVO);
        return c15uf;
    }

    private final C15UE transferToCommentVideoModel(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, int i, int i2, String str6, CommentNodeVO commentNodeVO, ECCommentVideo eCCommentVideo) {
        C15U7 c15u7 = new C15U7();
        c15u7.LIZIZ = 8;
        c15u7.setUrl(str);
        c15u7.setBackupUrl(str2);
        c15u7.setVid(str3);
        c15u7.setCoverUrl(str4);
        c15u7.setWidth(num);
        c15u7.setHeight(num2);
        c15u7.setContentDescription(str5);
        c15u7.LIZ = C20568515Ts.LIZ(commentNodeVO, 1, i2, i, str6, commentNodeVO);
        c15u7.LIZJ = eCCommentVideo;
        return c15u7;
    }
}
