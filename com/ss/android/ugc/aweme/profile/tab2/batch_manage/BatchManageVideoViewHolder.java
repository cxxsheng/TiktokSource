package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C098S;
import X.C0QY6;
import X.C0W3D;
import X.C10JA;
import X.C10JG;
import X.C10K4;
import X.C12ZW;
import X.C1695730u7U;
import X.C1892700zFB;
import X.C1902270zUc;
import X.C191600hj;
import X.C1DXP;
import X.C2227308hI;
import X.InterfaceC1460705gw;
import X.InterfaceC1477705jg;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Pair;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.share.RadiusConstraintLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class BatchManageVideoViewHolder extends C1DXP implements C10JG {
    public final ConstraintLayout C1;
    public boolean H1;
    public final FrameLayout L0;
    public final Lazy L1;
    public final DuxCheckBox P0;
    public InterfaceC1460705gw V0;
    public final DmtTextView b1;
    public final DmtTextView g1;
    public final DmtTextView p1;
    public final View u1;
    public final FixRatioRoundFrameLayout v1;
    public final DuxAvatar x1;
    public final DuxTextView y1;

    public final C1892700zFB I2() {
        return (C1892700zFB) this.L1.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1DXP
    public final void q2() {
        Boolean boolValueOf;
        UrlModel urlModel;
        int iIntValue;
        Size size;
        UrlModel urlModel2;
        UrlModel urlModelLJIILJJIL;
        GenericDraweeHierarchy hierarchy;
        if (!this.H1) {
            super.q2();
            return;
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            smartImageView.setImageResource(R.color.__res_0x7f061728);
        }
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        Video video = ((Aweme) this.a).getVideo();
        if (video == null) {
            return;
        }
        Size size2 = null;
        size2 = null;
        size = null;
        size = null;
        UrlModel urlModel3 = null;
        size = null;
        Size size3 = null;
        if (video.getResetCover() != null) {
            Pair<Integer, UrlModel> pairLIZLLL = C1902270zUc.LIZLLL(video);
            Object first = pairLIZLLL.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            iIntValue = ((Number) first).intValue();
            UrlModel urlModel4 = (UrlModel) pairLIZLLL.second;
            if (urlModel4 != null) {
                Integer width = urlModel4.getWidth();
                Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                int iIntValue2 = width.intValue();
                Integer height = urlModel4.getHeight();
                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                size2 = new Size(iIntValue2, height.intValue());
            }
            m2((UrlModel) pairLIZLLL.second, FunctoolsKt.LIZIZ(this), I2());
        } else {
            Aweme aweme = (Aweme) this.a;
            if (aweme != null) {
                boolValueOf = Boolean.valueOf(aweme.isCopyRightLongVideo());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                Aweme aweme2 = (Aweme) this.a;
                if (aweme2 != null) {
                    urlModelLJIILJJIL = C1695730u7U.LJIILJJIL(aweme2);
                    if (urlModelLJIILJJIL != null) {
                        Integer width2 = urlModelLJIILJJIL.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                        int iIntValue3 = width2.intValue();
                        Integer height2 = urlModelLJIILJJIL.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                        size3 = new Size(iIntValue3, height2.intValue());
                    }
                } else {
                    urlModelLJIILJJIL = null;
                }
                m2(urlModelLJIILJJIL, FunctoolsKt.LIZIZ(this), I2());
            } else {
                Aweme aweme3 = (Aweme) this.a;
                if (aweme3 != null) {
                    urlModel = aweme3.mediumAiCoverSmall;
                } else {
                    urlModel = null;
                }
                if (J2(urlModel)) {
                    Aweme aweme4 = (Aweme) this.a;
                    if (aweme4 != null && (urlModel2 = aweme4.mediumAiCoverSmall) != null) {
                        Integer width3 = urlModel2.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width3, "getWidth(...)");
                        int iIntValue4 = width3.intValue();
                        Integer height3 = urlModel2.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height3, "getHeight(...)");
                        size = new Size(iIntValue4, height3.intValue());
                    } else {
                        size = null;
                    }
                    Aweme aweme5 = (Aweme) this.a;
                    if (aweme5 != null) {
                        urlModel3 = aweme5.mediumAiCoverSmall;
                    }
                    m2(urlModel3, FunctoolsKt.LIZIZ(this), I2());
                    iIntValue = 7;
                    size2 = size;
                } else if (J2(video.yCoverHor)) {
                    UrlModel urlModel5 = video.yCoverHor;
                    if (urlModel5 != null) {
                        Integer width4 = urlModel5.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width4, "getWidth(...)");
                        int iIntValue5 = width4.intValue();
                        Integer height4 = urlModel5.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height4, "getHeight(...)");
                        size3 = new Size(iIntValue5, height4.intValue());
                    }
                    m2(video.yCover, FunctoolsKt.LIZIZ(this), I2());
                } else if (J2(video.yCover)) {
                    UrlModel urlModel6 = video.yCover;
                    if (urlModel6 != null) {
                        Integer width5 = urlModel6.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width5, "getWidth(...)");
                        int iIntValue6 = width5.intValue();
                        Integer height5 = urlModel6.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height5, "getHeight(...)");
                        size3 = new Size(iIntValue6, height5.intValue());
                    }
                    m2(video.yCover, FunctoolsKt.LIZIZ(this), I2());
                } else {
                    Pair<Integer, UrlModel> pairLIZJ = C1902270zUc.LIZJ(video);
                    Object first2 = pairLIZJ.first;
                    Intrinsics.checkNotNullExpressionValue(first2, "first");
                    iIntValue = ((Number) first2).intValue();
                    UrlModel urlModel7 = (UrlModel) pairLIZJ.second;
                    if (urlModel7 != null) {
                        Integer width6 = urlModel7.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width6, "getWidth(...)");
                        int iIntValue7 = width6.intValue();
                        Integer height6 = urlModel7.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height6, "getHeight(...)");
                        size2 = new Size(iIntValue7, height6.intValue());
                    }
                    m2((UrlModel) pairLIZJ.second, FunctoolsKt.LIZIZ(this), I2());
                }
            }
            size = size3;
            iIntValue = 7;
            size2 = size;
        }
        Lazy lazy = PostTabHolderHelper.LIZ;
        FixRatioRoundFrameLayout fixRatioRoundFrameLayout = this.v1;
        Aweme aweme6 = (Aweme) this.a;
        SmartImageView mCoverView = this.b;
        Intrinsics.checkNotNullExpressionValue(mCoverView, "mCoverView");
        PostTabHolderHelper.LJIJI(fixRatioRoundFrameLayout, aweme6, mCoverView, iIntValue, PostLayoutType.waterfall, size2);
    }

    @Override // X.C10JG
    public final void s0(C10JA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.V0 = listener;
    }

    public final boolean J2(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchManageVideoViewHolder(View view, String eventLabel, InterfaceC1477705jg interfaceC1477705jg) {
        super(view, eventLabel, interfaceC1477705jg);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i0y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.L0 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.P0 = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c88);
        this.b1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
        this.g1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3jp_res_0x7f0abfe1);
        this.p1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        this.u1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b9a);
        this.v1 = (FixRatioRoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4__res_0x7f0a90bb);
        this.x1 = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ygo);
        this.y1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3k7_res_0x7f0ac01e);
        this.C1 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dti);
        this.L1 = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 607));
    }

    public void H2(int i, int i2, final Aweme aweme, String str, boolean z) {
        CharSequence contentDescription;
        List<ImageInfo> imageInfos;
        ImageInfo imageInfo;
        String nickname;
        RadiusConstraintLayout radiusConstraintLayout;
        int iIntValue;
        p2(aweme, i, true, str, true, i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fcj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3gk_res_0x7f0abf60);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2jn_res_0x7f0ab98f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4oo_res_0x7f0ac6f7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.phr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yxv);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lkw);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.i_m_res_0x7f0a3f43);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
        imageView2.setVisibility(8);
        imageView.setVisibility(8);
        if (aweme != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.L0, new ACListenerS40S0100000_2(this, 3529));
            DuxCheckBox duxCheckBox = this.P0;
            if (duxCheckBox != null) {
                duxCheckBox.setOnCheckedChangeListener(null);
                duxCheckBox.setEnabled(false);
                duxCheckBox.setClickable(false);
                duxCheckBox.setChecked(z);
                duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.05gx
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z2) {
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        InterfaceC1460705gw interfaceC1460705gw = this.LIZ.V0;
                        if (interfaceC1460705gw != null) {
                            String aid = aweme.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            interfaceC1460705gw.LIZIZ(aid, z2);
                        }
                    }
                });
                if (ProfileCollectLargeFontModeExp.LIZ() && i2 == 16) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    IndicatorExternalsKt.LIZ(duxCheckBox, ProfileLargeFontModeUtil.LJIIZILJ(20));
                    PandaViewUtils.LJIILIIL(duxCheckBox, ProfileLargeFontModeUtil.LJIIZILJ(20));
                }
            }
        }
        String str2 = "";
        String str3 = "已选中";
        if (Build.VERSION.SDK_INT >= 30) {
            LongPressLayout longPressLayout = this.H0;
            if (longPressLayout != null) {
                DuxCheckBox duxCheckBox2 = this.P0;
                if (duxCheckBox2 == null || !duxCheckBox2.isChecked()) {
                    str3 = "未选中";
                }
                longPressLayout.setStateDescription(str3);
            }
        } else {
            DuxCheckBox duxCheckBox3 = this.P0;
            if (duxCheckBox3 == null || !duxCheckBox3.isChecked()) {
                str3 = "未选中";
            }
            LongPressLayout longPressLayout2 = this.H0;
            if (longPressLayout2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append(", ");
                LongPressLayout longPressLayout3 = this.H0;
                if (longPressLayout3 == null || (contentDescription = longPressLayout3.getContentDescription()) == null) {
                    contentDescription = "";
                }
                sb.append((Object) contentDescription);
                longPressLayout2.setContentDescription(StringBuilderCache.release(sb));
            }
        }
        if (aweme != null) {
            View view = this.u1;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            DmtTextView dmtTextView = this.b1;
            if (dmtTextView != null) {
                ViewExtensionsKt.makeGone(dmtTextView);
            }
            DmtTextView dmtTextView2 = this.p1;
            if (dmtTextView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
            }
            DmtTextView dmtTextView3 = this.p1;
            if (dmtTextView3 != null) {
                dmtTextView3.setPadding(dmtTextView3.getPaddingLeft(), dmtTextView3.getPaddingTop(), dmtTextView3.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            Lazy lazy = PostTabHolderHelper.LIZ;
            PostTabHolderHelper.LJIILL(aweme, this.p1);
            Integer num = aweme.duration;
            if (num != null && (iIntValue = num.intValue()) > 0 && this.g1 != null && !aweme.isStory()) {
                DmtTextView dmtTextView4 = this.g1;
                Intrinsics.checkNotNull(dmtTextView4);
                dmtTextView4.setText(C0QY6.LIZ(iIntValue));
                DmtTextView dmtTextView5 = this.g1;
                if (dmtTextView5 != null) {
                    ViewExtensionsKt.LJIIIIZZ(dmtTextView5);
                }
            } else {
                DmtTextView dmtTextView6 = this.g1;
                if (dmtTextView6 != null) {
                    ViewExtensionsKt.makeGone(dmtTextView6);
                }
            }
            View view2 = this.n;
            if ((view2 instanceof RadiusConstraintLayout) && (radiusConstraintLayout = (RadiusConstraintLayout) view2) != null) {
                radiusConstraintLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ConstraintLayout constraintLayout = this.C1;
            if (constraintLayout != null) {
                ViewExtensionsKt.LJIIIIZZ(constraintLayout);
            }
            DuxAvatar duxAvatar = this.x1;
            if (duxAvatar != null) {
                duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_16);
                AppCompatImageView backgroundImageView = duxAvatar.getBackgroundImageView();
                if (backgroundImageView != null) {
                    backgroundImageView.setVisibility(8);
                }
                duxAvatar.setAvatarInset(0);
                duxAvatar.getContentImageView().setBorderWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                DuxCircleImageView contentImageView = duxAvatar.getContentImageView();
                Context context = duxAvatar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                contentImageView.setBorderColor(C12ZW.LIZIZ(R.color.__res_0x7f0600f2, context));
            }
            UrlModel urlModelLIZIZ = C0W3D.LIZIZ(aweme.getAuthor());
            Bitmap.Config config = Bitmap.Config.RGB_565;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZIZ));
            lightenImageRequestBuilderLoad.callerId(FunctoolsKt.LIZIZ(this));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
            lightenImageRequestBuilderLoad.bitmapConfig(config);
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.10Ji
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    DuxAvatar duxAvatar2;
                    if (bitmap != null && (duxAvatar2 = this.a.x1) != null) {
                        duxAvatar2.setAvatar(bitmap);
                    }
                }
            });
            DuxTextView duxTextView = this.y1;
            if (duxTextView != null) {
                User author = aweme.getAuthor();
                if (author != null && (nickname = author.getNickname()) != null) {
                    str2 = nickname;
                }
                duxTextView.setText(str2);
            }
            if (C191600hj.LIZ && aweme.getAwemeType() == 2 && (imageInfos = aweme.getImageInfos()) != null && (!imageInfos.isEmpty()) && (imageInfo = imageInfos.get(0)) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(imageInfo.getLabelThumb()));
                lightenImageRequestBuilderLoad2.LIZLLL(j2());
                lightenImageRequestBuilderLoad2.into(this.b);
                lightenImageRequestBuilderLoad2.resize(this.b.getWidth(), this.b.getHeight());
                lightenImageRequestBuilderLoad2.callerId("AwemeViewHolder");
                lightenImageRequestBuilderLoad2.display();
            }
        }
        F2(aweme);
    }
}
