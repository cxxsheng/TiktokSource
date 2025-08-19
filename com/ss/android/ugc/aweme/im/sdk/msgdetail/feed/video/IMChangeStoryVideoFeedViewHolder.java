package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video;

import X.C0FEA;
import X.C0FF8;
import X.C0KO3;
import X.C0MZI;
import X.C1707880uR5;
import X.C1776510wDm;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.request.Postprocessor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class IMChangeStoryVideoFeedViewHolder extends IMStoryVideoFeedViewHolder {
    public DmtTextView C1;
    public Message C2;
    public final IMChangeStoryVideoFeedViewHolder$groupPFPBatchInfoChangeListener$1 G2;
    public LinearLayout H1;
    public boolean H2;
    public boolean L1;
    public boolean P1;
    public LinearLayout T1;
    public LinearLayout V0;
    public AvatarImageView V1;
    public DmtTextView b1;
    public DuxTextView b2;
    public DmtTextView g1;
    public DuxTextView g2;
    public AvatarImageView p1;
    public DuxTextView p2;
    public View u1;
    public DuxTextView u2;
    public final int v1;
    public EllipsizeLayout v2;
    public LinearLayout x1;
    public DuxTextView x2;
    public DmtTextView y1;
    public DuxTextView y2;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJ(float f, float f2) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final int LJI() {
        return R.layout.__res_0x7f0d17df;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJJJI() {
        if (this.L1) {
            super.LJJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIJJ() {
        if (this.L1 || this.P1) {
            super.LJIJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJIL() {
        if (this.L1 || this.P1) {
            super.LJIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final int LJJJJIZL() {
        if (this.H2) {
            return this.v1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void onDestroy() {
        super.onDestroy();
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.G2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void unBind() {
        super.unBind();
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        GroupPFPHelper.LJIJI(this.G2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final boolean LIZIZ() {
        if (!IMExcMediaShareExp.LIZ()) {
            return false;
        }
        if (!this.P1 && !this.L1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final Postprocessor LJJIIZI() {
        if (!this.L1 && !this.P1) {
            return new C1776510wDm(Bitmap.Config.RGB_565);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        this.V0 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.zot);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0lh_res_0x7f0aad35);
        String string = null;
        if (dmtTextView != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            dmtTextView.setText(platformAbility.getBrand().getString(R.string.__res_0x7f113c40, platformAbility.getBrand().getDefaultMapForMoment()));
        } else {
            dmtTextView = null;
        }
        this.b1 = dmtTextView;
        this.g1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0li_res_0x7f0aad36);
        this.x1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.kah);
        this.C1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0lf_res_0x7f0aad33);
        this.y1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.dat);
        this.p1 = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.iv_avatar);
        this.H1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.da0);
        this.u1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.e7s);
        DmtTextView dmtTextView2 = this.C1;
        if (dmtTextView2 != null) {
            Context context = dmtTextView2.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f113c5a);
            }
            dmtTextView2.setText(string);
        }
        this.T1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_9);
        this.V1 = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_6);
        this.b2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45cf);
        this.g2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j__);
        this.p2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_7);
        this.u2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_8);
        this.v2 = (EllipsizeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d1);
        this.x2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j___res_0x7f0a45d2);
        this.y2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.j_a_res_0x7f0a45d3);
    }

    public final void LJJJJJ(Message message) {
        LinearLayout linearLayout = this.x1;
        if (linearLayout != null) {
            C1707880uR5.LIZLLL(linearLayout);
        }
        LinearLayout linearLayout2 = this.H1;
        if (linearLayout2 != null) {
            C1707880uR5.LIZLLL(linearLayout2);
        }
        LinearLayout linearLayout3 = this.V0;
        if (linearLayout3 != null) {
            C1707880uR5.LIZLLL(linearLayout3);
        }
        if (message.isSelf()) {
            LinearLayout linearLayout4 = this.T1;
            if (linearLayout4 != null) {
                C1707880uR5.LIZLLL(linearLayout4);
            }
            EllipsizeLayout ellipsizeLayout = this.v2;
            if (ellipsizeLayout != null) {
                C1707880uR5.LJFF(ellipsizeLayout);
            }
            DuxTextView duxTextView = this.x2;
            if (duxTextView != null) {
                duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f11463d));
            }
            DuxTextView duxTextView2 = this.x2;
            if (duxTextView2 != null) {
                C1707880uR5.LJFF(duxTextView2);
            }
            DuxTextView duxTextView3 = this.y2;
            if (duxTextView3 != null) {
                C1707880uR5.LIZLLL(duxTextView3);
                return;
            }
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = message.getSecSender();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "changestoryiamge-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS507S0200000_34(this, message, 117));
        if (!this.L1) {
            EllipsizeLayout ellipsizeLayout2 = this.v2;
            if (ellipsizeLayout2 != null) {
                C1707880uR5.LIZLLL(ellipsizeLayout2);
            }
            LinearLayout linearLayout5 = this.T1;
            if (linearLayout5 != null) {
                C1707880uR5.LJFF(linearLayout5);
            }
            DmtTextView dmtTextView = this.b1;
            if (dmtTextView != null) {
                C1707880uR5.LIZLLL(dmtTextView);
            }
            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
            int iLJI = GroupPFPHelper.LJI(message);
            if (iLJI >= 2) {
                DuxTextView duxTextView4 = this.b2;
                if (duxTextView4 != null) {
                    C1707880uR5.LJFF(duxTextView4);
                }
                DuxTextView duxTextView5 = this.b2;
                if (duxTextView5 == null) {
                    return;
                }
                duxTextView5.setText(C0FEA.LIZIZ(R.string.__res_0x7f114629, Integer.valueOf(iLJI)));
                return;
            }
            DuxTextView duxTextView6 = this.b2;
            if (duxTextView6 == null) {
                return;
            }
            C1707880uR5.LIZLLL(duxTextView6);
            return;
        }
        EllipsizeLayout ellipsizeLayout3 = this.v2;
        if (ellipsizeLayout3 != null) {
            C1707880uR5.LJFF(ellipsizeLayout3);
        }
        LinearLayout linearLayout6 = this.T1;
        if (linearLayout6 != null) {
            C1707880uR5.LIZLLL(linearLayout6);
        }
        DuxTextView duxTextView7 = this.b2;
        if (duxTextView7 == null) {
            return;
        }
        C1707880uR5.LIZLLL(duxTextView7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoFeedViewHolder$groupPFPBatchInfoChangeListener$1] */
    public IMChangeStoryVideoFeedViewHolder(final View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.v1 = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07064a);
        this.G2 = new C0KO3() { // from class: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoFeedViewHolder$groupPFPBatchInfoChangeListener$1
            @Override // X.C0KO3
            public final void LIZ(final long j) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyGroupPFPInfoChange 轮次信息更新 IMChangeStoryVideoFeedViewHolder batchId = ");
                sb.append(j);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                View view2 = view;
                final IMChangeStoryVideoFeedViewHolder iMChangeStoryVideoFeedViewHolder = this;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoFeedViewHolder$groupPFPBatchInfoChangeListener$1$onBatchInfoChange$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Message message = iMChangeStoryVideoFeedViewHolder.C2;
                        if (message != null) {
                            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                            if (GroupPFPHelper.LIZLLL(message) == j) {
                                GroupPFPHelper.LIZIZ(message, new ALambdaS588S0200000_12(message, iMChangeStoryVideoFeedViewHolder, 15));
                            }
                        }
                    }
                });
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder, com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.im.core.model.Message r8, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r9) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoFeedViewHolder.LIZ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder
    public final void LJJIJLIJ(float f, float f2, int i, int i2) {
        ExchangeMediaContent exchangeMediaContent;
        int i3;
        if (i > 0 && i2 > 0) {
            int i4 = C0MZI.LIZ;
            int i5 = C0MZI.LIZ;
            int i6 = C0MZI.LIZIZ;
            if (i5 <= 0) {
                return;
            }
            BaseContent baseContent = this.e;
            if (baseContent instanceof ExchangeMediaContent) {
                exchangeMediaContent = (ExchangeMediaContent) baseContent;
            } else {
                exchangeMediaContent = null;
            }
            Pair pairLIZIZ = C0MZI.LIZIZ(exchangeMediaContent);
            boolean zLIZLLL = C0MZI.LIZLLL(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), C0MZI.LIZJ);
            this.H2 = zLIZLLL;
            LJJJJI();
            if (zLIZLLL) {
                float f3 = C0MZI.LIZLLL;
                RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(f3);
                roundingParamsFromCornersRadius.setCornersRadius(f3);
                roundingParamsFromCornersRadius.setRoundingMethod(RoundingParams.RoundingMethod.OVERLAY_COLOR);
                roundingParamsFromCornersRadius.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f0603d9));
                GenericDraweeHierarchy hierarchy = LJJIJ().getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
                C0MZI.LJFF(LJJIIJ(), ((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), i6);
            } else {
                float f4 = i2 / i;
                ViewGroup.LayoutParams layoutParams = LJJIIJ().getLayoutParams();
                if (f4 > i5 / i6) {
                    layoutParams.width = (int) (i5 / f4);
                    layoutParams.height = i5;
                } else {
                    layoutParams.width = i6;
                    layoutParams.height = (int) (i6 * f4);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJIIJ(), layoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = LJJIIJ().getLayoutParams();
            int i7 = 0;
            if (layoutParams2 != null) {
                i3 = layoutParams2.width;
            } else {
                i3 = 0;
            }
            ViewGroup.LayoutParams layoutParams3 = LJJIIJ().getLayoutParams();
            if (layoutParams3 != null) {
                i7 = layoutParams3.height;
            }
            float f5 = i3 * 1.0f;
            float f6 = f5 / i;
            float f7 = i7 * 1.0f;
            float f8 = f7 / i2;
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f6, f8);
            float f9 = 2;
            Matrix matrix = new Matrix();
            matrix.setScale(fCoerceAtLeast / f6, fCoerceAtLeast / f8, f5 / f9, f7 / f9);
            LJJIJIIJIL().setTransform(matrix);
        }
    }
}
