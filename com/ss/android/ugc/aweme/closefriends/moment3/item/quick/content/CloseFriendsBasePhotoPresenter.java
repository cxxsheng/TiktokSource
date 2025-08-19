package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.C1400980mS5;
import X.C1403690mWS;
import X.InterfaceC1400690mRc;
import X.InterfaceC1400700mRd;
import X.InterfaceC1400820mRp;
import X.InterfaceC1400870mRu;
import Y.AObserverS259S0100000_29;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentPageEnableSameUriCheckSettings;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public abstract class CloseFriendsBasePhotoPresenter extends MomentSyncPresenter {
    public MomentRoundedImageView n;
    public String o;

    public Pair<Integer, Integer> a0() {
        return null;
    }

    public abstract void c0(int i);

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
    }

    public CloseFriendsBasePhotoPresenter() {
        super(0);
    }

    public float Z() {
        return MomentUtilsInnerKt.LJ();
    }

    public void f0() {
        ViewParent parent;
        MomentRoundedImageView momentRoundedImageView = this.n;
        View view = null;
        if (momentRoundedImageView != null) {
            parent = momentRoundedImageView.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view = (View) parent;
        }
        MomentResizeUtil.LIZLLL(view, this.a.LJI);
    }

    public void d0(Throwable th) {
        String string;
        Uri imageUri;
        MomentRoundedImageView momentRoundedImageView = this.n;
        if (momentRoundedImageView != null && (imageUri = momentRoundedImageView.getImageUri()) != null) {
            string = imageUri.toString();
        } else {
            string = null;
        }
        this.o = string;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        MomentRoundedImageView momentRoundedImageView = (MomentRoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dx__res_0x7f0a1da6);
        if (momentRoundedImageView != null) {
            float fZ = Z();
            momentRoundedImageView.setRadius(fZ);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f06009d));
            gradientDrawable.setCornerRadius(fZ);
            momentRoundedImageView.setPlaceholderImage(gradientDrawable);
        } else {
            momentRoundedImageView = null;
        }
        this.n = momentRoundedImageView;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void observeVM(Fragment fragment) {
        QLiveData<Integer> doAdaptation;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.k) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 45));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.i;
        if (feedItemFragmentVM2 != null && (doAdaptation = feedItemFragmentVM2.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS259S0100000_29(this, 46));
        }
    }

    public boolean b0(Uri highResUri) {
        String lastPathSegment;
        MomentRoundedImageView momentRoundedImageView;
        Uri imageUri;
        Uri imageUri2;
        String string;
        Uri imageUri3;
        String lastPathSegment2;
        Uri imageUri4;
        Uri imageUri5;
        Intrinsics.checkNotNullParameter(highResUri, "highResUri");
        Lazy lazy = MomentPageEnableSameUriCheckSettings.LIZ;
        String string2 = null;
        if (((Boolean) MomentPageEnableSameUriCheckSettings.LIZ.getValue()).booleanValue()) {
            if (highResUri.getLastPathSegment() != null) {
                MomentRoundedImageView momentRoundedImageView2 = this.n;
                if (momentRoundedImageView2 != null && (imageUri5 = momentRoundedImageView2.getImageUri()) != null) {
                    lastPathSegment2 = imageUri5.getLastPathSegment();
                } else {
                    lastPathSegment2 = null;
                }
                if (Intrinsics.areEqual(lastPathSegment2, highResUri.getLastPathSegment()) && Intrinsics.areEqual(this.j, "close_friends_moment")) {
                    String str = this.o;
                    MomentRoundedImageView momentRoundedImageView3 = this.n;
                    if (momentRoundedImageView3 != null && (imageUri4 = momentRoundedImageView3.getImageUri()) != null) {
                        string2 = imageUri4.toString();
                    }
                    if (!Intrinsics.areEqual(str, string2)) {
                        return true;
                    }
                }
            }
        } else if (highResUri.getLastPathSegment() != null) {
            MomentRoundedImageView momentRoundedImageView4 = this.n;
            if (momentRoundedImageView4 != null && (imageUri3 = momentRoundedImageView4.getImageUri()) != null) {
                lastPathSegment = imageUri3.getLastPathSegment();
            } else {
                lastPathSegment = null;
            }
            if (Intrinsics.areEqual(lastPathSegment, highResUri.getLastPathSegment()) && ((momentRoundedImageView = this.n) == null || (imageUri2 = momentRoundedImageView.getImageUri()) == null || (string = imageUri2.toString()) == null || !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "PackSourceEnum_CF_FEED", false, 2, (Object) null))) {
                String string3 = highResUri.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) string3, (CharSequence) "PackSourceEnum_CF_FEED", false, 2, (Object) null) && Intrinsics.areEqual(this.j, "close_friends_moment")) {
                    String str2 = this.o;
                    MomentRoundedImageView momentRoundedImageView5 = this.n;
                    if (momentRoundedImageView5 != null && (imageUri = momentRoundedImageView5.getImageUri()) != null) {
                        string2 = imageUri.toString();
                    }
                    if (!Intrinsics.areEqual(str2, string2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public void bind(VideoItemParams videoItemParams) {
        InterfaceC1400700mRd interfaceC1400700mRd;
        Uri EMPTY;
        Uri EMPTY2;
        boolean z;
        int iLJIJ;
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        Integer numValueOf = Integer.valueOf(videoItemParams.LJIJ());
        if (numValueOf != null && numValueOf.intValue() == 0) {
            C1403690mWS.LJII = interfaceC1400690mRc;
        }
        MomentRoundedImageView momentRoundedImageView = this.n;
        if (momentRoundedImageView != null) {
            momentRoundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        f0();
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        InterfaceC1400690mRc interfaceC1400690mRc3 = null;
        if (interfaceC1400690mRc2 != null) {
            if (!(interfaceC1400690mRc2 instanceof InterfaceC1400700mRd)) {
                interfaceC1400690mRc2 = null;
            }
            interfaceC1400700mRd = (InterfaceC1400700mRd) interfaceC1400690mRc2;
        } else {
            interfaceC1400700mRd = null;
        }
        if (interfaceC1400700mRd == null || (EMPTY = interfaceC1400700mRd.LJ(IMomentPost.SCENE.HIGH_RES)) == null) {
            EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        }
        if (interfaceC1400700mRd == null || (EMPTY2 = interfaceC1400700mRd.LJ(IMomentPost.SCENE.LOW_RES)) == null) {
            EMPTY2 = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
        }
        if (!b0(EMPTY)) {
            InterfaceC1400690mRc interfaceC1400690mRc4 = this.a.LJI;
            if (interfaceC1400690mRc4 != null && (interfaceC1400690mRc4 instanceof InterfaceC1400820mRp)) {
                interfaceC1400690mRc3 = interfaceC1400690mRc4;
            }
            if (interfaceC1400690mRc3 != null) {
                z = true;
            } else {
                z = false;
            }
            MomentRoundedImageView momentRoundedImageView2 = this.n;
            VideoItemParams videoItemParams2 = this.h;
            if (videoItemParams2 != null) {
                iLJIJ = videoItemParams2.LJIJ();
            } else {
                iLJIJ = -1;
            }
            String str2 = this.j;
            IMomentPost iMomentPost = this.a.LJII;
            if (iMomentPost != null && (iMomentPost instanceof InterfaceC1400870mRu)) {
                str = "dual_back";
            } else {
                str = "";
            }
            C1400980mS5.LIZJ(momentRoundedImageView2, EMPTY2, EMPTY, iLJIJ, false, "MomentOut", str2, str, new CloseFriendsBasePhotoPresenter$loadImage$1(this), new CloseFriendsBasePhotoPresenter$loadImage$2(this), a0(), Boolean.valueOf(z), new ALambdaS860S0100000_29(this, 176));
        }
    }

    public void e0(Drawable drawable, ImageInfo imageInfo) {
        Integer numValueOf;
        Integer numValueOf2;
        int iLJIJ;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onImageLoadSuccess: ");
        if (imageInfo != null) {
            numValueOf = Integer.valueOf(imageInfo.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  ");
        if (imageInfo != null) {
            numValueOf2 = Integer.valueOf(imageInfo.getHeight());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        VideoItemParams videoItemParams = this.h;
        if (videoItemParams != null) {
            iLJIJ = videoItemParams.LJIJ();
        } else {
            iLJIJ = -1;
        }
        MomentUtilsInnerKt.LJIIJJI(iLJIJ, this.a.LJFF, drawable, imageInfo, new CloseFriendsBasePhotoPresenter$onImageLoadSuccess$1(this));
        this.o = null;
    }
}
