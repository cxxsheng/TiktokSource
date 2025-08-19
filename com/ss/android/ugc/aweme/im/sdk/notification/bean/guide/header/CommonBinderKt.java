package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header;

import X.C15FB;
import X.C19278910Ns;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.DraweeView;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.SimplePairImageView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.CommonBinderKt;
import com.ss.android.ugc.aweme.im.service.SubIconDrawableType;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommonBinderKt {
    public static final Function1<C19278910Ns, Unit> LIZ = AFLambdaS396S0000000_38.get$arr$(267);
    public static final Function1<C19278910Ns, Unit> LIZIZ = AFLambdaS396S0000000_38.get$arr$(265);
    public static final Function1<C19278910Ns, Unit> LIZJ = AFLambdaS396S0000000_38.get$arr$(266);

    public static final AbsPushGuideHeaderBinder LIZ(String type, final PushGuideDialogFragmentHeaderView contentView, final C15FB headerContext) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(headerContext, "headerContext");
        int iHashCode = type.hashCode();
        if (iHashCode != -2097467759) {
            if (iHashCode != -1367724422) {
                if (iHashCode == 96673 && type.equals("all")) {
                    return new AbsPushGuideHeaderBinder(contentView, headerContext) { // from class: X.15I7
                        @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder
                        public final void LJFF(int i) {
                            SimplePairImageView simplePairImageViewLIZJ = LIZJ();
                            if (simplePairImageViewLIZJ != null) {
                                simplePairImageViewLIZJ.LIZ(CommonBinderKt.LIZIZ);
                            }
                            PushGuideHeaderContentModel pushGuideHeaderContentModelLJIIIIZZ = this.LIZIZ.LJIIIIZZ("all");
                            DmtTextView dmtTextViewLJ = LJ();
                            if (dmtTextViewLJ != null) {
                                String title = pushGuideHeaderContentModelLJIIIIZZ.getTitle();
                                if (title.length() == 0) {
                                    title = this.LIZ.getContext().getString(R.string.__res_0x7f1146dc);
                                    Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                                }
                                dmtTextViewLJ.setText(title);
                            }
                            DmtTextView dmtTextViewLIZLLL = LIZLLL();
                            if (dmtTextViewLIZLLL != null) {
                                String content = pushGuideHeaderContentModelLJIIIIZZ.getContent();
                                if (content.length() == 0) {
                                    content = this.LIZ.getContext().getString(R.string.__res_0x7f1146d9);
                                    Intrinsics.checkNotNullExpressionValue(content, "getString(...)");
                                }
                                dmtTextViewLIZLLL.setText(content);
                            }
                            SmartImageView smartImageViewLIZIZ = LIZIZ();
                            if (smartImageViewLIZIZ != null) {
                                C0MYV.LIZ(R.drawable.__res_0x7f082b33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), smartImageViewLIZIZ);
                                smartImageViewLIZIZ.setBackgroundResource(R.drawable.im_notice_guide_circle_btn_bg);
                                int iLJIIIIZZ = DuxUnitExtensionKt.LJIIIIZZ(8);
                                smartImageViewLIZIZ.setPadding(iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ);
                            }
                            SmartImageView smartImageView = (SmartImageView) this.LIZLLL.getValue();
                            if (smartImageView != null) {
                                C0MYV.LIZ(R.drawable.__res_0x7f082df1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), smartImageView);
                                smartImageView.setBackgroundResource(R.drawable.im_notice_guide_circle_btn_bg);
                                int iLJIIIIZZ2 = DuxUnitExtensionKt.LJIIIIZZ(8);
                                smartImageView.setPadding(iLJIIIIZZ2, iLJIIIIZZ2, iLJIIIIZZ2, iLJIIIIZZ2);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(contentView, headerContext);
                            Intrinsics.checkNotNullParameter(contentView, "contentView");
                            Intrinsics.checkNotNullParameter(headerContext, "context");
                        }
                    };
                }
            } else if (type.equals("cancel")) {
                return new SelectCancelBinder(contentView, headerContext);
            }
        } else if (type.equals("only_friend")) {
            return new AbsPushGuideHeaderBinder(contentView, headerContext) { // from class: X.15IA
                @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder
                public final void LJFF(int i) {
                    Drawable drawable;
                    PushGuideHeaderContentModel pushGuideHeaderContentModelLJIIIIZZ = this.LIZIZ.LJIIIIZZ("only_friend");
                    DmtTextView dmtTextViewLJ = LJ();
                    if (dmtTextViewLJ != null) {
                        dmtTextViewLJ.setText(pushGuideHeaderContentModelLJIIIIZZ.getTitle());
                    }
                    DmtTextView dmtTextViewLIZLLL = LIZLLL();
                    if (dmtTextViewLIZLLL != null) {
                        dmtTextViewLIZLLL.setText(pushGuideHeaderContentModelLJIIIIZZ.getContent());
                    }
                    Drawable drawableLIZIZ = null;
                    if (pushGuideHeaderContentModelLJIIIIZZ.getPriority() == 2) {
                        SimplePairImageView simplePairImageViewLIZJ = LIZJ();
                        if (simplePairImageViewLIZJ != null) {
                            simplePairImageViewLIZJ.LIZ(CommonBinderKt.LIZJ);
                        }
                        SmartImageView smartImageViewLIZIZ = LIZIZ();
                        if (smartImageViewLIZIZ != null) {
                            C0MYV.LIZ(R.drawable.__res_0x7f082df1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), smartImageViewLIZIZ);
                            smartImageViewLIZIZ.setBackgroundResource(R.drawable.im_notice_guide_circle_btn_bg);
                            int iLJIIIIZZ = DuxUnitExtensionKt.LJIIIIZZ(10);
                            smartImageViewLIZIZ.setPadding(iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ);
                        }
                    } else {
                        SimplePairImageView simplePairImageViewLIZJ2 = LIZJ();
                        if (simplePairImageViewLIZJ2 != null) {
                            simplePairImageViewLIZJ2.LIZ(CommonBinderKt.LIZ);
                            SmartImageView smartImageViewLIZIZ2 = LIZIZ();
                            if (smartImageViewLIZIZ2 != null) {
                                smartImageViewLIZIZ2.setPadding(0, 0, 0, 0);
                            }
                            View view = (View) this.LIZLLL.getValue();
                            if (view != null) {
                                view.setPadding(0, 0, 0, 0);
                            }
                            SmartImageView smartImageViewLIZIZ3 = LIZIZ();
                            if (smartImageViewLIZIZ3 != null) {
                                smartImageViewLIZIZ3.setBackground(null);
                            }
                            if (pushGuideHeaderContentModelLJIIIIZZ.getPriority() == 0) {
                                Drawable drawable2 = ContextCompat.getDrawable(simplePairImageViewLIZJ2.getContext(), R.drawable.im_notice_guide_sub_icon_red_bg);
                                SmartImageView smartImageView = simplePairImageViewLIZJ2.c;
                                if (smartImageView != null) {
                                    smartImageView.setBackground(drawable2);
                                }
                                SmartImageView smartImageView2 = simplePairImageViewLIZJ2.c;
                                if (smartImageView2 != null) {
                                    int iLJIIIIZZ2 = DuxUnitExtensionKt.LJIIIIZZ(3);
                                    smartImageView2.setPadding(iLJIIIIZZ2, iLJIIIIZZ2, iLJIIIIZZ2, iLJIIIIZZ2);
                                }
                            } else {
                                SmartImageView smartImageView3 = simplePairImageViewLIZJ2.c;
                                if (smartImageView3 != null) {
                                    smartImageView3.setBackground(null);
                                }
                            }
                        }
                    }
                    SmartImageView smartImageViewLIZIZ4 = LIZIZ();
                    if (smartImageViewLIZIZ4 != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) pushGuideHeaderContentModelLJIIIIZZ.getAvatarUrl());
                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LIZLLL(C10K4.LIZ(100));
                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJIJI = R.drawable.__res_0x7f082893;
                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(smartImageViewLIZIZ4);
                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
                    }
                    DraweeView draweeView = (DraweeView) this.LIZLLL.getValue();
                    if (draweeView != null) {
                        Integer subIconDrawableType = pushGuideHeaderContentModelLJIIIIZZ.getSubIconDrawableType();
                        if (subIconDrawableType != null) {
                            int iIntValue = subIconDrawableType.intValue();
                            if (iIntValue == SubIconDrawableType.AtMe.getValue()) {
                                drawableLIZIZ = ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_awemenotice_ic_notice_at);
                            } else if (iIntValue == SubIconDrawableType.Comment.getValue()) {
                                drawableLIZIZ = ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_awemenotice_ic_notice_comment);
                            } else if (iIntValue == SubIconDrawableType.Digg.getValue()) {
                                drawableLIZIZ = ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_awemenotice_ic_notice_like);
                            } else if (iIntValue == SubIconDrawableType.DirectMsg.getValue() && (drawable = ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.__res_0x7f082aac)) != null) {
                                drawable.setBounds(new Rect(DuxUnitExtensionKt.LJIIIIZZ(3), DuxUnitExtensionKt.LJIIIIZZ(3), DuxUnitExtensionKt.LJIIIIZZ(3), DuxUnitExtensionKt.LJIIIIZZ(3)));
                                drawableLIZIZ = C0MYV.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.white), drawable);
                            }
                        }
                        draweeView.setImageDrawable(drawableLIZIZ);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contentView, headerContext);
                    Intrinsics.checkNotNullParameter(contentView, "contentView");
                    Intrinsics.checkNotNullParameter(headerContext, "context");
                }
            };
        }
        return new AbsPushGuideHeaderBinder(contentView, headerContext) { // from class: X.15I8
            @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder
            public final void LJFF(int i) {
                DmtTextView dmtTextViewLJ = LJ();
                if (dmtTextViewLJ != null) {
                    dmtTextViewLJ.setText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1146dd));
                }
                DmtTextView dmtTextViewLIZLLL = LIZLLL();
                if (dmtTextViewLIZLLL != null) {
                    dmtTextViewLIZLLL.setText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1146d8));
                }
                SimplePairImageView simplePairImageViewLIZJ = LIZJ();
                if (simplePairImageViewLIZJ != null) {
                    simplePairImageViewLIZJ.LIZ(CommonBinderKt.LIZJ);
                }
                SmartImageView smartImageViewLIZIZ = LIZIZ();
                if (smartImageViewLIZIZ != null) {
                    C0MYV.LIZ(R.drawable.__res_0x7f082b27, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"), smartImageViewLIZIZ);
                    smartImageViewLIZIZ.setBackgroundResource(R.drawable.im_notice_guide_circle_btn_bg);
                    int iLJIIIIZZ = DuxUnitExtensionKt.LJIIIIZZ(10);
                    smartImageViewLIZIZ.setPadding(iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ, iLJIIIIZZ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contentView, headerContext);
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                Intrinsics.checkNotNullParameter(headerContext, "context");
            }
        };
    }
}
