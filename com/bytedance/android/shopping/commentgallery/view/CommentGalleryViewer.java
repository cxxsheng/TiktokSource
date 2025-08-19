package com.bytedance.android.shopping.commentgallery.view;

import X.C0DMV;
import X.C0DU7;
import X.C0DXL;
import X.C0DXP;
import X.C15SJ;
import X.C15U6;
import X.C15U7;
import X.C15UD;
import X.C15UE;
import X.C15UF;
import X.C15UM;
import X.C20568515Ts;
import X.C20569215Tz;
import X.C343520DRz;
import X.C346740Dbp;
import X.InterfaceC346760Dbr;
import X.InterfaceC346790Dbu;
import X.InterfaceC346820Dbx;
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
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import com.bytedance.android.shopping.utils.CommentPagePreFetchPic;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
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
public final class CommentGalleryViewer extends GalleryViewer {
    public final C20569215Tz commentGalleryIndicator;
    public final CommentViewModel commentViewModel;
    public Function0<Unit> enterMultipicModeCb;
    public HashSet<Integer> galleryViewerShowPosition;
    public Function0<Unit> notifyCommentLikeListener;
    public int originPosition;

    @Override // com.bytedance.android.shopping.gallery2.GalleryViewer, com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final C20569215Tz getCommentGalleryIndicator() {
        return this.commentGalleryIndicator;
    }

    public final CommentViewModel getCommentViewModel() {
        return this.commentViewModel;
    }

    public final void loadMore() {
        this.commentViewModel.LJIILJJIL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C346740Dbp c346740Dbp;
        int i;
        InterfaceC346760Dbr interfaceC346760Dbr;
        C343520DRz galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346740Dbp) && (c346740Dbp = (C346740Dbp) galleyAdapter) != null && (i = c346740Dbp.k) >= 0) {
            TransitionListener transitionListener = c346740Dbp.g.get(i);
            if ((transitionListener instanceof InterfaceC346760Dbr) && (interfaceC346760Dbr = (InterfaceC346760Dbr) transitionListener) != null) {
                interfaceC346760Dbr.E();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C346740Dbp c346740Dbp;
        int i;
        InterfaceC346760Dbr interfaceC346760Dbr;
        C343520DRz galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346740Dbp) && (c346740Dbp = (C346740Dbp) galleyAdapter) != null && (i = c346740Dbp.k) >= 0) {
            TransitionListener transitionListener = c346740Dbp.g.get(i);
            if ((transitionListener instanceof InterfaceC346760Dbr) && (interfaceC346760Dbr = (InterfaceC346760Dbr) transitionListener) != null) {
                interfaceC346760Dbr.w();
            }
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        int i;
        String str;
        C15SJ value;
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
            MutableLiveData<C15SJ> mutableLiveData = this.commentViewModel.z.LJI;
            if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null && (list = value.LIZ) != null) {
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
            if (this.commentViewModel.LJIIL()) {
                str = "pic";
            } else {
                str = "list";
            }
            Context context = getContext();
            c15um.getClass();
            C15UM.LJIJ(i, i6, i3, commentNodeVO, str, context);
        }
        boolean z = getGalleyAdapter() instanceof C346740Dbp;
    }

    public final void setEnterMultipicModeCb(Function0<Unit> enterMultipicModeCB) {
        Intrinsics.checkNotNullParameter(enterMultipicModeCB, "enterMultipicModeCB");
        this.enterMultipicModeCb = enterMultipicModeCB;
    }

    public final void setNotifyCommentLikeListener(Function0<Unit> notifyCommentLikeListener) {
        Intrinsics.checkNotNullParameter(notifyCommentLikeListener, "notifyCommentLikeListener");
        this.notifyCommentLikeListener = notifyCommentLikeListener;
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
        C0DXL.LIZ(new C0DXP(commentNodeVO.getId(), j, likes), new ALambdaS515S0200000_42(this, commentNodeVO, 9));
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.PhotoViewerDialog
    public void onPageSelected(int i) {
        C346740Dbp c346740Dbp;
        InterfaceC346820Dbx interfaceC346820Dbx;
        super.onPageSelected(i);
        this.galleryViewerShowPosition.add(Integer.valueOf(i));
        C343520DRz galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346740Dbp) && (c346740Dbp = (C346740Dbp) galleyAdapter) != null) {
            c346740Dbp.k = i;
            TransitionListener transitionListener = (TransitionViewHolder) c346740Dbp.g.get(i);
            if (transitionListener == null) {
                c346740Dbp.h = i;
            } else {
                if (!(transitionListener instanceof InterfaceC346820Dbx) || (interfaceC346820Dbx = (InterfaceC346820Dbx) transitionListener) == null) {
                    return;
                }
                interfaceC346820Dbx.onPageSelected(i);
            }
        }
    }

    public final List<C15U6> updateData(List<CommentNodeVO> comments) {
        String str;
        ECCommentVideo eCCommentVideo;
        ECCommentVideo eCCommentVideo2;
        Intrinsics.checkNotNullParameter(comments, "comments");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.commentViewModel.LJIIL()) {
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
                    C15UE c15ueTransferToCommentVideoModel = transferToCommentVideoModel(mainUrl, backupUrl, videoId, posterUrl, numValueOf, numValueOf2, null, i2, i3, str, commentNodeVO, eCCommentVideo2);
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
                    C15UE c15ueTransferToCommentImageModel = transferToCommentImageModel(Integer.valueOf(promotionProductCommentPhotoDTO.getWidth()), Integer.valueOf(promotionProductCommentPhotoDTO.getHeight()), promotionProductCommentPhotoDTO.getUrl(), i2, i5, str, commentNodeVO);
                    arrayList.add(c15ueTransferToCommentImageModel);
                    arrayList2.add(new C15U6(c15ueTransferToCommentImageModel, false, commentNodeVO));
                    i5 = i6;
                }
            }
            List<PromotionProductCommentAppendDTO> appendComment = commentNodeVO.getAppendComment();
            if (appendComment != null) {
                for (PromotionProductCommentAppendDTO promotionProductCommentAppendDTO : appendComment) {
                    List<PromotionVideoInfo> videos = promotionProductCommentAppendDTO.getVideos();
                    if (videos != null) {
                        int i7 = 0;
                        for (Object obj4 : videos) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            PromotionVideoInfo promotionVideoInfo2 = (PromotionVideoInfo) obj4;
                            String mainUrl2 = promotionVideoInfo2.getMainUrl();
                            String backupUrl2 = promotionVideoInfo2.getBackupUrl();
                            String videoId2 = promotionVideoInfo2.getVideoId();
                            String posterUrl2 = promotionVideoInfo2.getPosterUrl();
                            Integer numValueOf3 = Integer.valueOf((int) promotionVideoInfo2.getWidth());
                            Integer numValueOf4 = Integer.valueOf((int) promotionVideoInfo2.getHeight());
                            List<ECCommentVideo> videoInfoV22 = commentNodeVO.getVideoInfoV2();
                            if (videoInfoV22 != null) {
                                eCCommentVideo = (ECCommentVideo) CollectionsKt___CollectionsKt.getOrNull(videoInfoV22, i7);
                            } else {
                                eCCommentVideo = null;
                            }
                            C15UE c15ueTransferToCommentVideoModel2 = transferToCommentVideoModel(mainUrl2, backupUrl2, videoId2, posterUrl2, numValueOf3, numValueOf4, null, i2, i7, str, commentNodeVO, eCCommentVideo);
                            arrayList.add(c15ueTransferToCommentVideoModel2);
                            arrayList2.add(new C15U6(c15ueTransferToCommentVideoModel2, true, commentNodeVO));
                            i7 = i8;
                        }
                    }
                    List<PromotionProductCommentPhotoDTO> photos = promotionProductCommentAppendDTO.getPhotos();
                    if (photos != null) {
                        int i9 = 0;
                        for (Object obj5 : photos) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTO2 = (PromotionProductCommentPhotoDTO) obj5;
                            C15UE c15ueTransferToCommentImageModel2 = transferToCommentImageModel(Integer.valueOf(promotionProductCommentPhotoDTO2.getWidth()), Integer.valueOf(promotionProductCommentPhotoDTO2.getHeight()), promotionProductCommentPhotoDTO2.getUrl(), i2, i9, str, commentNodeVO);
                            arrayList.add(c15ueTransferToCommentImageModel2);
                            arrayList2.add(new C15U6(c15ueTransferToCommentImageModel2, true, commentNodeVO));
                            i9 = i10;
                        }
                    }
                }
            }
            i = i2;
        }
        this.commentGalleryIndicator.B6(arrayList2);
        getGalleyAdapter().b = arrayList;
        getGalleyAdapter().notifyDataSetChanged();
        return arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentGalleryViewer(Context context, LifecycleOwner lifecycleOwner, CommentViewModel commentViewModel) {
        C346740Dbp c346740Dbp;
        super(context, new C346740Dbp());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(commentViewModel, "commentViewModel");
        this.commentViewModel = commentViewModel;
        this.galleryViewerShowPosition = new HashSet<>();
        C20569215Tz c20569215Tz = new C20569215Tz(context, null, 0);
        this.commentGalleryIndicator = c20569215Tz;
        addIndicatorView(c20569215Tz);
        removeIndicatorView(getIndexIndicator());
        c20569215Tz.setLoadMoreListener(new ALambdaS873S0100000_42(this, 48));
        c20569215Tz.setBackListener(new ALambdaS873S0100000_42(this, 49));
        c20569215Tz.setSwitchModeListener(new ALambdaS567S0200000_42(this, context, 6));
        c20569215Tz.setDiggCommentListener(new ALambdaS926S0100000_42(this, 58));
        MutableLiveData<C15SJ> mutableLiveData = commentViewModel.z.LJI;
        if (mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, new AObjectS179S0100000_42(this, 47));
        }
        if (!commentViewModel.LJJIIJZLJL()) {
            c20569215Tz.Xp();
        }
        C343520DRz galleyAdapter = getGalleyAdapter();
        if ((galleyAdapter instanceof C346740Dbp) && (c346740Dbp = (C346740Dbp) galleyAdapter) != null) {
            c346740Dbp.i = new InterfaceC346790Dbu() { // from class: X.15UC
                @Override // X.InterfaceC346790Dbu
                public final void startTrackingTouch() {
                    this.LIZ.getCommentGalleryIndicator().setVisibility(4);
                }

                @Override // X.InterfaceC346790Dbu
                public final void stopTrackingTouch() {
                    this.LIZ.getCommentGalleryIndicator().setVisibility(0);
                }
            };
        }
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
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(view, "view");
        int iCalculateGalleryPosition = calculateGalleryPosition(updateData(comments), commentId, i, z);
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
