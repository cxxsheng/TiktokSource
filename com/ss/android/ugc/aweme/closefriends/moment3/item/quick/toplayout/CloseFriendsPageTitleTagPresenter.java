package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout;

import X.C1401650mTA;
import X.C1402540mUb;
import X.C1FAX;
import X.InterfaceC1400690mRc;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentCloseFriendsScopeTagSettings;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentFriendsScopeTagSettings;
import com.ss.android.ugc.aweme.closefriends.feed.ui.tag.CloseFriendsTopTagContainerPresenter;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsPageTitleTagPresenter extends MomentSyncPresenter {
    public C1FAX n;
    public View o;

    public CloseFriendsPageTitleTagPresenter() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        IMomentPost iMomentPostLIZLLL;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C1FAX c1fax = this.n;
        if (c1fax != null) {
            InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
            if (interfaceC1400690mRc != null) {
                iMomentPostLIZLLL = C1402540mUb.LIZLLL(interfaceC1400690mRc);
            } else {
                iMomentPostLIZLLL = null;
            }
            c1fax.LIZ(iMomentPostLIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null) {
            c1401650mTA.f.observe(fragment, new AObjectS166S0100000_29(this, 79));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.1FAX] */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        C1FAX c1fax;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.riw);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 184);
            c1fax = new CloseFriendsTopTagContainerPresenter<IMomentPost>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aLambdaS860S0100000_29) { // from class: X.1FAX
                public final Function0<C1025120cfr> LIZJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "tagContainer");
                    Intrinsics.checkNotNullParameter(aLambdaS860S0100000_29, "feedItemFragmentGetter");
                    this.LIZJ = aLambdaS860S0100000_29;
                }

                @Override // com.ss.android.ugc.aweme.closefriends.feed.ui.tag.CloseFriendsTopTagContainerPresenter
                public final C1FAW<IMomentPost> LIZJ(CloseFriendsTopTagContainerPresenter.Companion.MomentTagType tagType, final View tagView) {
                    Intrinsics.checkNotNullParameter(tagType, "tagType");
                    Intrinsics.checkNotNullParameter(tagView, "tagView");
                    int i = C2306551FAc.LIZ[tagType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    return new C1FAW<IMomentPost>(tagView) { // from class: X.1FAZ
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(tagView);
                                            Intrinsics.checkNotNullParameter(tagView, "tagView");
                                        }

                                        @Override // X.C1FAW
                                        public final void LIZ(IMomentPost iMomentPost) {
                                            String strLJFF;
                                            boolean z;
                                            IMomentPost iMomentPost2;
                                            boolean z2;
                                            IMomentPost iMomentPost3 = iMomentPost;
                                            if (iMomentPost3 == null) {
                                                LIZJ(8);
                                                return;
                                            }
                                            DuxTextView duxTextView = this.LIZJ;
                                            if (duxTextView != null) {
                                                long jLJIJJLI = iMomentPost3.LJIJJLI();
                                                if (jLJIJJLI < 0) {
                                                    jLJIJJLI = System.currentTimeMillis();
                                                }
                                                Context context = duxTextView.getContext();
                                                if (iMomentPost3 instanceof InterfaceC2306571FAe) {
                                                    if (iMomentPost3.LJIILJJIL()) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (!(iMomentPost3 instanceof InterfaceC1401630mT8)) {
                                                        iMomentPost2 = null;
                                                    } else {
                                                        iMomentPost2 = iMomentPost3;
                                                    }
                                                    InterfaceC1401630mT8 interfaceC1401630mT8 = (InterfaceC1401630mT8) iMomentPost2;
                                                    if (interfaceC1401630mT8 != null && interfaceC1401630mT8.LJIILL()) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    Intrinsics.checkNotNull(iMomentPost3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentShout");
                                                    strLJFF = MomentUtilsInnerKt.LIZJ(context, jLJIJJLI, z, z2, ((InterfaceC2306571FAe) iMomentPost3).LJIIJ());
                                                } else {
                                                    strLJFF = MomentUtilsInnerKt.LJFF(jLJIJJLI, context);
                                                }
                                                duxTextView.setText(strLJFF);
                                            }
                                            LIZJ(0);
                                        }
                                    };
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            return new C1FAW<IMomentPost>(tagView) { // from class: X.1FAa
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(tagView);
                                    Intrinsics.checkNotNullParameter(tagView, "tagView");
                                    DuxTextView duxTextView = this.LIZJ;
                                    if (duxTextView != null) {
                                        String stringValue = SettingsManager.getInstance().getStringValue("moment_tag_text_from_album", "来自相册");
                                        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                                        duxTextView.setText(stringValue);
                                    }
                                }

                                @Override // X.C1FAW
                                public final void LIZ(IMomentPost iMomentPost) {
                                    IMomentPost iMomentPost2 = iMomentPost;
                                    if (iMomentPost2 == null) {
                                        LIZJ(8);
                                        return;
                                    }
                                    if (iMomentPost2.LJIL() == IMomentPost.UPLOAD_SOURCE.FROM_ALBUM) {
                                        DuxTextView duxTextView = this.LIZJ;
                                        if (duxTextView != null) {
                                            String stringValue = SettingsManager.getInstance().getStringValue("moment_tag_text_from_album", "来自相册");
                                            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                                            duxTextView.setText(stringValue);
                                        }
                                        if (iMomentPost2 instanceof InterfaceC1401570mT2) {
                                            LIZJ(8);
                                            return;
                                        } else {
                                            LIZJ(0);
                                            return;
                                        }
                                    }
                                    LIZJ(8);
                                }
                            };
                        }
                        return new C1FAW<IMomentPost>(tagView) { // from class: X.1FAb
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(tagView);
                                Intrinsics.checkNotNullParameter(tagView, "tagView");
                            }

                            @Override // X.C1FAW
                            /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
                            public final void LIZ(IMomentPost iMomentPost) {
                                if (iMomentPost == null) {
                                    LIZJ(8);
                                    return;
                                }
                                Lazy lazy = MomentCloseFriendsScopeTagSettings.LIZ;
                                if (!((Boolean) MomentCloseFriendsScopeTagSettings.LIZ.getValue()).booleanValue() && iMomentPost.LJIIL() == IMomentPublishState.SCOPE.MOMENT_CLOSE_FRIEND) {
                                    LIZJ(8);
                                    return;
                                }
                                Lazy lazy2 = MomentFriendsScopeTagSettings.LIZ;
                                if (!((Boolean) MomentFriendsScopeTagSettings.LIZ.getValue()).booleanValue() && C2306581FAf.LIZ(iMomentPost.LJIIL())) {
                                    LIZJ(8);
                                    return;
                                }
                                if (StringExtKt.isNotNullOrEmpty(iMomentPost.LIZIZ())) {
                                    String strLIZIZ = iMomentPost.LIZIZ();
                                    DuxTextView duxTextView = this.LIZJ;
                                    if (duxTextView != null) {
                                        duxTextView.setText(strLIZIZ);
                                    }
                                    LIZJ(0);
                                    return;
                                }
                                LIZJ(8);
                            }
                        };
                    }
                    return new C1FAW<IMomentPost>(tagView) { // from class: X.1FAY
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(tagView);
                            Intrinsics.checkNotNullParameter(tagView, "tagView");
                        }

                        @Override // X.C1FAW
                        public final void LIZ(IMomentPost iMomentPost) {
                            int i2 = 8;
                            if (iMomentPost == null) {
                                LIZJ(8);
                                return;
                            }
                            if (iMomentPost instanceof InterfaceC2306571FAe) {
                                DuxTextView duxTextView = this.LIZJ;
                                if (duxTextView != null) {
                                    duxTextView.setText("喊话");
                                }
                                LIZJ(0);
                            } else if (iMomentPost instanceof InterfaceC1401570mT2) {
                                DuxTextView duxTextView2 = this.LIZJ;
                                if (duxTextView2 != null) {
                                    duxTextView2.setText(duxTextView2.getContext().getResources().getString(R.string.__res_0x7f112d60));
                                }
                                DuxImageView duxImageView = this.LIZIZ;
                                if (duxImageView != null) {
                                    duxImageView.setImageResource(R.drawable.__res_0x7f081e49);
                                }
                                LIZJ(0);
                            } else {
                                LIZJ(8);
                            }
                            DuxImageView duxImageView2 = this.LIZIZ;
                            if (duxImageView2 == null) {
                                return;
                            }
                            if (iMomentPost instanceof InterfaceC1401570mT2) {
                                i2 = 0;
                            }
                            duxImageView2.setVisibility(i2);
                        }
                    };
                }
            };
        } else {
            c1fax = null;
        }
        this.n = c1fax;
    }
}
