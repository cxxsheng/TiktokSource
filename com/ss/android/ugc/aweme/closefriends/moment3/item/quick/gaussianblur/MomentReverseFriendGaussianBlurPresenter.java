package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur;

import X.C10835045m;
import X.C1401330mSe;
import X.C1401350mSg;
import X.C1401360mSh;
import X.C1401370mSi;
import X.C1401650mTA;
import X.C1402430mUQ;
import X.C19294910Tw;
import X.C508160Jpb;
import X.C556160Lkp;
import X.InterfaceC1390605Pp;
import X.InterfaceC1390705Pq;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS76S0200000_20;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurView;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedFrameLayout;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentReverseFriendGaussianBlurPresenter extends MomentSyncPresenter {
    public MomentRoundedFrameLayout n;
    public GaussianBlurView o;
    public C1401370mSi p;
    public Boolean q;
    public final Lazy r;
    public final Lazy s;

    public MomentReverseFriendGaussianBlurPresenter() {
        super(0);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 180));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 181));
    }

    public final void Z() {
        String authorUid;
        C1401370mSi c1401370mSi;
        MutableLiveData<C1401350mSg> mutableLiveData;
        MutableLiveData<C1401350mSg> mutableLiveData2;
        C1401350mSg value;
        C1402430mUQ c1402430mUQ;
        Aweme aweme;
        MutableLiveData<C1401350mSg> mutableLiveData3;
        String enterFrom;
        User author;
        User author2;
        UrlModel urlModel;
        String str;
        DuxTextView duxTextView;
        String str2;
        DmtTextView dmtTextView;
        FeedParam feedParamLJJ;
        C1402430mUQ c1402430mUQ2 = this.a.LJFF;
        if (c1402430mUQ2 == null) {
            c1402430mUQ2 = new C1402430mUQ();
            c1402430mUQ2.LIZ = this.l;
        }
        String strLIZIZ = c1402430mUQ2.LIZIZ();
        final GaussianBlurView gaussianBlurView = this.o;
        String authorUid2 = null;
        if (gaussianBlurView != null) {
            VideoItemParams videoItemParams = this.d;
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                enterFrom = feedParamLJJ.getEnterFrom();
            } else {
                enterFrom = null;
            }
            final C1401360mSh c1401360mSh = new C1401360mSh(enterFrom, strLIZIZ, c1402430mUQ2.LIZ, (InterfaceC1390605Pp) this.r.getValue(), (InterfaceC1390705Pq) this.s.getValue(), new ALambdaS502S0200000_29(c1402430mUQ2, this, 21), 7730);
            gaussianBlurView.a = c1401360mSh;
            if (Intrinsics.areEqual(c1401360mSh.LJIIJ, "reverse_close_friends")) {
                DuxTextView duxTextView2 = gaussianBlurView.l;
                if (duxTextView2 != null) {
                    duxTextView2.setVisibility(8);
                }
                SmartAvatarImageView smartAvatarImageView = gaussianBlurView.e;
                if (smartAvatarImageView != null) {
                    smartAvatarImageView.setVisibility(0);
                }
                DmtTextView dmtTextView2 = gaussianBlurView.i;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(0);
                }
                FrameLayout frameLayout = gaussianBlurView.j;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                DmtTextView dmtTextView3 = gaussianBlurView.f8911m;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(0);
                }
                DmtTextView dmtTextView4 = gaussianBlurView.g;
                if (dmtTextView4 != null) {
                    dmtTextView4.setShadowLayer(DimensUtilKt.LIZIZ(2), 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0c000000"));
                }
                DmtTextView dmtTextView5 = gaussianBlurView.h;
                if (dmtTextView5 != null) {
                    dmtTextView5.setShadowLayer(DimensUtilKt.LIZIZ(2), 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0c000000"));
                }
            }
            C1401360mSh c1401360mSh2 = gaussianBlurView.a;
            if (c1401360mSh2 != null && (str2 = c1401360mSh2.LJ) != null && (dmtTextView = gaussianBlurView.h) != null) {
                dmtTextView.setText(str2);
            }
            C1401360mSh c1401360mSh3 = gaussianBlurView.a;
            if (c1401360mSh3 != null && (str = c1401360mSh3.LJIIL) != null && (duxTextView = gaussianBlurView.l) != null) {
                duxTextView.setText(str);
            }
            Aweme aweme2 = c1401360mSh.LIZLLL;
            if (aweme2 != null && (author2 = aweme2.getAuthor()) != null && (urlModel = author2.avatar300x300) != null) {
                FrescoHelper.LIZJ(gaussianBlurView.e, urlModel);
                SmartAvatarImageView smartAvatarImageView2 = gaussianBlurView.e;
                if (smartAvatarImageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView2, new ACListenerS16S0200000_2(smartAvatarImageView2, gaussianBlurView, 354));
                }
            }
            String str3 = c1401360mSh.LIZJ;
            if (str3 != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str3);
                lightenImageRequestBuilderLoad.callerId("GaussianBlurView");
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f081d98);
                lightenImageRequestBuilderLoad.actualImageScaleType(c1401360mSh.LIZIZ);
                lightenImageRequestBuilderLoad.into(gaussianBlurView.c);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0mSo
                    public long LIZIZ;
                    public boolean LIZJ;
                    public String LIZLLL = "";

                    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                        InterfaceC1214770hbk interfaceC1214770hbkLIZ;
                        this.LIZIZ = System.nanoTime();
                        this.LIZLLL = C2319041FjH.LIZIZ.LJI(c1401360mSh.LIZLLL);
                        boolean zLJIIIIZZ = false;
                        if (uri != null && (interfaceC1214770hbkLIZ = Lighten.LIZ()) != null) {
                            zLJIIIIZZ = interfaceC1214770hbkLIZ.LJIIIIZZ(uri);
                        }
                        this.LIZJ = zLJIIIIZZ;
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) throws Resources.NotFoundException {
                        Resources resources;
                        if (view != null && (resources = view.getResources()) != null) {
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060ceb);
                            SmartImageView maskBgView = gaussianBlurView.getMaskBgView();
                            if (maskBgView != null) {
                                maskBgView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            }
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        C0O64.LIZIZ(c1401360mSh.LIZ, this.LIZIZ, uri, this.LIZJ, this.LIZLLL);
                    }
                });
            }
            Aweme aweme3 = c1401360mSh.LIZLLL;
            if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                DmtTextView dmtTextView6 = gaussianBlurView.g;
                if (dmtTextView6 != null) {
                    dmtTextView6.setText(UserNameUtils.LIZIZ(author, ""));
                }
                C556160Lkp.LIZ.LJIIIZ(new AObjectS76S0200000_20(author, gaussianBlurView, 3));
                View view = gaussianBlurView.f;
                if (view != null) {
                    view.requestLayout();
                }
                DmtTextView dmtTextView7 = gaussianBlurView.g;
                if (dmtTextView7 != null) {
                    dmtTextView7.requestLayout();
                }
                DmtTextView dmtTextView8 = gaussianBlurView.i;
                if (dmtTextView8 != null) {
                    BrandService brandService = BrandService.INSTANCE;
                    String string = gaussianBlurView.getContext().getString(R.string.__res_0x7f112d17, C19294910Tw.LIZJ(author, true, true));
                    brandService.getClass();
                    dmtTextView8.setText(brandService.getString(string, BrandService.LIZIZ));
                }
                DmtTextView dmtTextView9 = gaussianBlurView.f8911m;
                if (dmtTextView9 != null) {
                    dmtTextView9.setText(gaussianBlurView.getContext().getString(R.string.__res_0x7f112d15));
                }
                DmtTextView dmtTextView10 = gaussianBlurView.g;
                if (dmtTextView10 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView10, new ACListenerS16S0200000_2(dmtTextView10, gaussianBlurView, 355));
                }
            }
        }
        String str4 = GaussianBlurManager.LIZ;
        if (GaussianBlurManager.LIZLLL(this.a.LJI)) {
            C1402430mUQ c1402430mUQ3 = this.a.LJFF;
            if (c1402430mUQ3 != null) {
                C1401370mSi c1401370mSi2 = this.p;
                if (c1401370mSi2 != null && (mutableLiveData3 = c1401370mSi2.b) != null) {
                    mutableLiveData3.setValue(new C1401350mSg(1, c1402430mUQ3));
                }
                a0(true, true);
                return;
            }
            return;
        }
        C1402430mUQ c1402430mUQ4 = this.a.LJFF;
        Aweme aweme4 = this.l;
        if (aweme4 != null) {
            authorUid = aweme4.getAuthorUid();
        } else {
            authorUid = null;
        }
        C1401370mSi c1401370mSi3 = this.p;
        if (c1401370mSi3 != null && (mutableLiveData2 = c1401370mSi3.b) != null && (value = mutableLiveData2.getValue()) != null && (c1402430mUQ = value.LIZ) != null && (aweme = c1402430mUQ.LIZ) != null) {
            authorUid2 = aweme.getAuthorUid();
        }
        if (Intrinsics.areEqual(authorUid, authorUid2) && (c1401370mSi = this.p) != null && (mutableLiveData = c1401370mSi.b) != null) {
            mutableLiveData.setValue(new C1401350mSg(0, c1402430mUQ4));
        }
        a0(false, true);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Z();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void T(VideoItemParams videoItemParams) {
        Fragment fragment;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.T(videoItemParams);
        if (!hasBind() && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            this.p = C1401330mSe.LIZ(activity);
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aweme.putOtherParams("MOMENT_SUPPORT_RECALL_CHECK", Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (MomentRoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b1y);
        GaussianBlurView gaussianBlurView = (GaussianBlurView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.azy);
        float fLJ = MomentUtilsInnerKt.LJ();
        GaussianBlurView gaussianBlurView2 = this.o;
        if (gaussianBlurView2 != null) {
            int i = (int) fLJ;
            gaussianBlurView2.b = i;
            gaussianBlurView2.setClipToOutline(true);
            gaussianBlurView2.setOutlineProvider(new C10835045m(gaussianBlurView2.b, gaussianBlurView2.getMeasuredWidth(), gaussianBlurView2.getMeasuredHeight()));
            SmartImageView smartImageView = gaussianBlurView2.c;
            if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(i));
            }
        }
        MomentRoundedFrameLayout momentRoundedFrameLayout = this.n;
        if (momentRoundedFrameLayout != null) {
            momentRoundedFrameLayout.setRadius((int) fLJ);
        }
        this.o = gaussianBlurView;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        MutableLiveData<C1401350mSg> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401370mSi c1401370mSi = this.p;
        if (c1401370mSi != null && (mutableLiveData2 = c1401370mSi.a) != null) {
            mutableLiveData2.observe(fragment, new C508160Jpb(new ALambdaS913S0100000_29(this, 205)));
        }
        C1401370mSi c1401370mSi2 = this.p;
        if (c1401370mSi2 != null && (mutableLiveData = c1401370mSi2.b) != null) {
            mutableLiveData.observe(fragment, new C508160Jpb(new ALambdaS913S0100000_29(this, 206)));
        }
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null) {
            qArchLiveData.observe(fragment, new C508160Jpb(new ALambdaS913S0100000_29(this, 207)));
        }
    }

    public final void a0(boolean z, boolean z2) {
        if (Intrinsics.areEqual(this.q, Boolean.valueOf(z))) {
            return;
        }
        this.q = Boolean.valueOf(z);
        if (z) {
            MomentRoundedFrameLayout momentRoundedFrameLayout = this.n;
            if (momentRoundedFrameLayout != null) {
                momentRoundedFrameLayout.setVisibility(0);
            }
            if (!z2) {
                GaussianBlurView gaussianBlurView = this.o;
                if (gaussianBlurView != null) {
                    gaussianBlurView.LIZ(R.string.__res_0x7f112d16, R.color.TextReverse, R.drawable.__res_0x7f081d6d, R.string.__res_0x7f112d9f);
                    ViewGroup viewGroup = gaussianBlurView.d;
                    if (viewGroup != null) {
                        viewGroup.setAlpha(1.0f);
                    }
                    ViewGroup viewGroup2 = gaussianBlurView.d;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                }
                MomentRoundedFrameLayout momentRoundedFrameLayout2 = this.n;
                if (momentRoundedFrameLayout2 != null) {
                    momentRoundedFrameLayout2.setAlpha(1.0f);
                    return;
                }
                return;
            }
            return;
        }
        MomentRoundedFrameLayout momentRoundedFrameLayout3 = this.n;
        if (momentRoundedFrameLayout3 != null) {
            momentRoundedFrameLayout3.setAlpha(0.0f);
        }
        MomentRoundedFrameLayout momentRoundedFrameLayout4 = this.n;
        if (momentRoundedFrameLayout4 == null) {
            return;
        }
        momentRoundedFrameLayout4.setVisibility(8);
    }
}
