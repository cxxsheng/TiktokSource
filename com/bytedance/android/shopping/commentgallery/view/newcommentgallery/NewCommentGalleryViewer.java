package com.bytedance.android.shopping.commentgallery.view.newcommentgallery;

import X.C0DMV;
import X.C0DS0;
import X.C0DU7;
import X.C0DXL;
import X.C0DXP;
import X.C15SJ;
import X.C15U0;
import X.C15U5;
import X.C15U6;
import X.C15U7;
import X.C15UD;
import X.C15UE;
import X.C15UF;
import X.C15UM;
import X.C20568515Ts;
import X.C20569215Tz;
import X.C346750Dbq;
import X.InterfaceC20565515So;
import X.InterfaceC346760Dbr;
import X.InterfaceC346790Dbu;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.gallery2.newgallery.NewGalleryViewer;
import com.bytedance.android.shopping.utils.CommentPagePreFetchPic;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class NewCommentGalleryViewer extends NewGalleryViewer {
    public final C15U5 commentGalleryIndicator;
    public final boolean enableBigPicOpt;
    public Function0<Unit> enterMultipicModeCb;
    public HashSet<Integer> galleryViewerShowPosition;
    public Function0<Unit> notifyCommentLikeListener;
    public int originPosition;
    public final InterfaceC20565515So viewModel;

    @Override // com.bytedance.android.shopping.gallery2.newgallery.NewGalleryViewer, com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog
    public boolean enableBigPicOpt() {
        return this.enableBigPicOpt;
    }

    public final C15U5 getCommentGalleryIndicator() {
        return this.commentGalleryIndicator;
    }

    public final InterfaceC20565515So getViewModel() {
        return this.viewModel;
    }

    public final void loadMore() {
        this.viewModel.LJIILJJIL();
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse.CommentPagePhotoViewerDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        int i;
        String str;
        C15SJ c15sj;
        List<C0DU7> list;
        super.dismiss();
        int i2 = 0;
        CommentPagePreFetchPic.LIZJ = false;
        Iterator<Integer> it = this.galleryViewerShowPosition.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            int iAbs = Math.abs(it.next().intValue() - this.originPosition) + 1;
            if (iAbs > i3) {
                i3 = iAbs;
            }
        }
        C15U6 curCommentGalleryModel = this.commentGalleryIndicator.getCurCommentGalleryModel();
        if (curCommentGalleryModel != null) {
            MutableLiveData adapterData = this.viewModel.getAdapterData();
            if (adapterData != null && (c15sj = (C15SJ) adapterData.getValue()) != null && (list = c15sj.LIZ) != null) {
                int i4 = 0;
                for (Object obj : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C0DU7 c0du7 = (C0DU7) obj;
                    if ((c0du7 instanceof CommentNodeVO) && ((CommentNodeVO) c0du7).getId() == curCommentGalleryModel.LIZJ.getId()) {
                        i2 = i4;
                    }
                    i4 = i5;
                }
            }
            C15UM c15um = C15UM.LIZ;
            if (curCommentGalleryModel.LIZ.getType() == 8) {
                i = 1;
            } else {
                i = 2;
            }
            int i6 = i2 + 1;
            CommentNodeVO commentNodeVO = curCommentGalleryModel.LIZJ;
            if (this.viewModel.LJIIL()) {
                str = "pic";
            } else {
                str = "list";
            }
            Context context = getContext();
            c15um.getClass();
            C15UM.LJIJ(i, i6, i3, commentNodeVO, str, context);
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

    public final void setNotifyCommentLikeListener(Function0<Unit> notifyCommentLikeListener) {
        Intrinsics.checkNotNullParameter(notifyCommentLikeListener, "notifyCommentLikeListener");
        this.notifyCommentLikeListener = notifyCommentLikeListener;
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
        if (!liked) {
            j = 1;
        } else {
            j = 2;
        }
        C0DXL.LIZ(new C0DXP(commentNodeVO.getId(), j, likes), new ALambdaS515S0200000_42(this, commentNodeVO, 10));
    }

    public final List<C15U6> updateData(List<CommentNodeVO> comments, CommentRefreshFrom refreshFrom) {
        String str;
        boolean z;
        ECCommentVideo eCCommentVideo;
        ECCommentVideo eCCommentVideo2;
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(refreshFrom, "refreshFrom");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        NewCommentGalleryViewer newCommentGalleryViewer = this;
        if (newCommentGalleryViewer.viewModel.LJIIL()) {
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
                    C15UE c15ueTransferToCommentVideoModel = newCommentGalleryViewer.transferToCommentVideoModel(mainUrl, backupUrl, videoId, posterUrl, numValueOf, numValueOf2, null, i2, i3, str, commentNodeVO, eCCommentVideo2);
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
                    C15UE c15ueTransferToCommentImageModel = newCommentGalleryViewer.transferToCommentImageModel(Integer.valueOf(promotionProductCommentPhotoDTO.getWidth()), Integer.valueOf(promotionProductCommentPhotoDTO.getHeight()), promotionProductCommentPhotoDTO.getUrl(), i2, i5, str, commentNodeVO);
                    arrayList.add(c15ueTransferToCommentImageModel);
                    arrayList2.add(new C15U6(c15ueTransferToCommentImageModel, false, commentNodeVO));
                    i5 = i6;
                }
            }
            List<PromotionProductCommentAppendDTO> appendComment = commentNodeVO.getAppendComment();
            if (appendComment != null) {
                for (PromotionProductCommentAppendDTO promotionProductCommentAppendDTO : appendComment) {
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
                                newCommentGalleryViewer = newCommentGalleryViewer;
                                String str3 = str2;
                                String str4 = str2;
                                String str5 = str2;
                                String str6 = str2;
                                str2 = str2;
                                i2 = i2;
                                str = str;
                                C15UE c15ueTransferToCommentVideoModel2 = newCommentGalleryViewer.transferToCommentVideoModel(str3, str4, str5, str6, Integer.valueOf(eCCommentVideo3.getWidth()), Integer.valueOf(eCCommentVideo3.getHeight()), str2, i2, i7, str, commentNodeVO2, eCCommentVideo3);
                                arrayList.add(c15ueTransferToCommentVideoModel2);
                                arrayList2.add(new C15U6(c15ueTransferToCommentVideoModel2, true, commentNodeVO2));
                                commentNodeVO = commentNodeVO2;
                                i7 = i8;
                            }
                        }
                        z = true;
                    } else {
                        z = true;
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
                                C15UE c15ueTransferToCommentVideoModel3 = newCommentGalleryViewer.transferToCommentVideoModel(mainUrl2, backupUrl2, videoId2, posterUrl2, numValueOf3, numValueOf4, str2, i2, i9, str, commentNodeVO, eCCommentVideo);
                                arrayList.add(c15ueTransferToCommentVideoModel3);
                                arrayList2.add(new C15U6(c15ueTransferToCommentVideoModel3, true, commentNodeVO));
                                z = true;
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
                            C15UE c15ueTransferToCommentImageModel2 = newCommentGalleryViewer.transferToCommentImageModel(Integer.valueOf(promotionProductCommentPhotoDTO2.getWidth()), Integer.valueOf(promotionProductCommentPhotoDTO2.getHeight()), promotionProductCommentPhotoDTO2.getUrl(), i2, i11, str, commentNodeVO);
                            arrayList.add(c15ueTransferToCommentImageModel2);
                            arrayList2.add(new C15U6(c15ueTransferToCommentImageModel2, z, commentNodeVO));
                            i11 = i12;
                        }
                    }
                }
            }
            i = i2;
        }
        newCommentGalleryViewer.commentGalleryIndicator.B6(arrayList2);
        if (refreshFrom != CommentRefreshFrom.LIKE_STATUS_CHANGED) {
            newCommentGalleryViewer.getGalleyAdapter().b = arrayList;
            newCommentGalleryViewer.getGalleyAdapter().notifyDataSetChanged();
        }
        return arrayList2;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCommentGalleryViewer(Context context, LifecycleOwner lifecycleOwner, InterfaceC20565515So viewModel, boolean z) {
        C15U5 c20569215Tz;
        C346750Dbq c346750Dbq;
        super(context, new C346750Dbq(z));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.enableBigPicOpt = z;
        this.galleryViewerShowPosition = new HashSet<>();
        if (z) {
            c20569215Tz = new C15U0(context, null, 0);
        } else {
            c20569215Tz = new C20569215Tz(context, null, 0);
        }
        this.commentGalleryIndicator = c20569215Tz;
        addIndicatorView(c20569215Tz);
        removeIndicatorView(getIndexIndicator());
        c20569215Tz.setLoadMoreListener(new ALambdaS873S0100000_42(this, 50));
        c20569215Tz.setBackListener(new ALambdaS873S0100000_42(this, 51));
        c20569215Tz.setSwitchModeListener(new ALambdaS567S0200000_42(this, context, 7));
        c20569215Tz.setDiggCommentListener(new ALambdaS926S0100000_42(this, 59));
        MutableLiveData adapterData = viewModel.getAdapterData();
        if (adapterData != null) {
            adapterData.observe(lifecycleOwner, new AObjectS179S0100000_42(this, 48));
        }
        if (!viewModel.LJJIIJZLJL()) {
            c20569215Tz.Xp();
        }
        C0DS0 galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346750Dbq) && (c346750Dbq = (C346750Dbq) galleyAdapter) != null) {
            c346750Dbq.i = new InterfaceC346790Dbu() { // from class: X.15UA
                @Override // X.InterfaceC346790Dbu
                public final void startTrackingTouch() {
                    this.LIZ.getCommentGalleryIndicator().DQ();
                }

                @Override // X.InterfaceC346790Dbu
                public final void stopTrackingTouch() {
                    this.LIZ.getCommentGalleryIndicator().k6();
                }
            };
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public final void showToPosition(List<CommentNodeVO> comments, String commentId, int i, boolean z, View view) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(view, "view");
        int iCalculateGalleryPosition = calculateGalleryPosition(updateData(comments, CommentRefreshFrom.FROM_INIT), commentId, i, z);
        this.originPosition = iCalculateGalleryPosition;
        showAnimated(iCalculateGalleryPosition, view);
        C15UM c15um = C15UM.LIZ;
        Context context = getContext();
        c15um.getClass();
        C0DMV.LIZIZ(new C15UD(), context, null);
    }

    private final C15UE transferToCommentImageModel(Integer num, Integer num2, String str, int i, int i2, String str2, CommentNodeVO commentNodeVO) {
        C15UF c15uf = new C15UF();
        c15uf.LIZIZ = 7;
        c15uf.setWidth(num);
        c15uf.setHeight(num2);
        c15uf.setUrl(str);
        c15uf.LIZ = C20568515Ts.LIZ(commentNodeVO, 2, i2, i, str2, commentNodeVO);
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
