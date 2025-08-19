package com.ss.android.ugc.aweme.profile.util;

import X.C1BKR;
import X.C1DXR;
import X.C1DY7;
import X.C21629519e6;
import X.InterfaceC1992507kW;
import X.InterfaceC2262901Dav;
import Y.AComparatorS797S0100000_13;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.Size;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.adapter.AmeDecorationStaggeredV2;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class PostTabHolderHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(610));

    @JvmStatic
    public static final Drawable LIZJ() {
        return C1BKR.LIZIZ.LIZ().LIZ();
    }

    public static final float LJI() {
        return ((Number) LIZ.getValue()).floatValue();
    }

    public static final int LJIIJJI() {
        Lazy<Integer> lazy = AmeDecorationStaggeredV2.b;
        return (UIUtils.getScreenWidth(ApplicationUtil.INSTANCE.getApplication()) - ((C1DY7.LIZ() + AmeDecorationStaggeredV2.c.getValue().intValue()) * 2)) / 2;
    }

    public static void LJIILLIIL(FixedRatioFrameLayout fixedRatioFrameLayout) {
        fixedRatioFrameLayout.LIZ(LJIIJJI(), (LJIIJJI() * 3) / 4);
    }

    @JvmStatic
    public static final Drawable LJ(Aweme aweme) {
        if (aweme == null) {
            return ContextCompat.getDrawable(ApplicationUtil.INSTANCE.getApplication(), R.drawable.__res_0x7f0850bb);
        }
        if (aweme.getUserDigg() == 1) {
            Lazy lazy = PandaViewUtils.LIZ;
            return PandaViewUtils.LJ(R.drawable.__res_0x7f082cfc, ResUtilKt.getColor(R.color.__res_0x7f06001c), AppContextManager.INSTANCE.getApplicationContext());
        }
        return ContextCompat.getDrawable(ApplicationUtil.INSTANCE.getApplication(), R.drawable.__res_0x7f0850bb);
    }

    @JvmStatic
    public static final Drawable LJFF(boolean z) {
        if (z) {
            return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f0850bd);
        }
        if (TiktokSkinHelper.isNightMode()) {
            return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f0850bd);
        }
        return ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f0850be);
    }

    public static String LJIIIZ(Aweme aweme) {
        String strReplace$default;
        String strReplace$default2;
        if (aweme == null) {
            return "";
        }
        String str = aweme.simpleDesc;
        if (str == null || (strReplace$default2 = StringsKt__StringsJVMKt.replace$default(str, "\n", "", false, 4, (Object) null)) == null || StringsKt__StringsKt.isBlank(strReplace$default2)) {
            String desc = aweme.getDesc();
            if (desc == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(desc, "\n", "", false, 4, (Object) null)) == null) {
                return "";
            }
            return strReplace$default;
        }
        return strReplace$default2;
    }

    @JvmStatic
    public static final Drawable LJIIJ(boolean z) {
        if (z) {
            return C1BKR.LIZIZ.LIZ().LIZIZ();
        }
        if (TiktokSkinHelper.isNightMode()) {
            return C1BKR.LIZIZ.LIZ().LIZIZ();
        }
        return C1BKR.LIZIZ.LIZ().LIZJ();
    }

    public static String LJIIIIZZ(TextView textView) {
        if (textView == null || textView.getVisibility() != 0) {
            return "";
        }
        Layout layout = textView.getLayout();
        if (layout == null) {
            return textView.getText().toString();
        }
        String string = layout.getText().toString();
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, "…", 0, false, 6, (Object) null);
        if (iLastIndexOf$default + 3 != textView.getText().length() && iLastIndexOf$default != -1) {
            String strSubstring = string.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return string;
    }

    public static void LJIILJJIL(DmtTextView dmtTextView, Aweme aweme) {
        if (dmtTextView == null) {
            return;
        }
        String strLJIIIZ = LJIIIZ(aweme);
        ViewExtentionKt.LIZIZ(dmtTextView, !StringsKt__StringsKt.isBlank(strLJIIIZ));
        dmtTextView.setText(strLJIIIZ);
    }

    @JvmStatic
    public static final Drawable LIZLLL(Aweme aweme, boolean z) {
        if (aweme == null) {
            return ContextCompat.getDrawable(ApplicationUtil.INSTANCE.getApplication(), R.drawable.__res_0x7f0850bb);
        }
        if (aweme.getUserDigg() == 1) {
            return LIZJ();
        }
        return LJIIJ(z);
    }

    public static float LJIIL(Integer num, Integer num2) {
        if (num != null && num2 != null) {
            if (num.intValue() > num2.intValue()) {
                return 0.75f;
            }
            if (num.intValue() < num2.intValue()) {
                return 1.3333334f;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public static void LJIIZILJ(FixedRatioFrameLayout fixedRatioFrameLayout, ImageInfo imageInfo) {
        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
        if (fixedRatioFrameLayout != null) {
            fixedRatioFrameLayout.LIZ(LJIIJJI(), (int) (LJIIJJI() * LJIIL(Integer.valueOf(imageInfo.getWidth()), Integer.valueOf(imageInfo.getHeight()))));
        }
    }

    @JvmStatic
    public static final void LJIJ(DmtTextView dmtTextView, int i) {
        if (dmtTextView != null) {
            dmtTextView.setPadding(dmtTextView.getPaddingLeft(), dmtTextView.getPaddingTop(), dmtTextView.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public static void LJIILL(Aweme aweme, AppCompatTextView appCompatTextView) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        List<TextExtraStruct> listAsReversed;
        int length;
        if (aweme != null && appCompatTextView != null) {
            String desc = aweme.getDesc();
            List<TextExtraStruct> textExtra = aweme.getTextExtra();
            if (textExtra != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : textExtra) {
                    TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                    if (textExtraStruct.getHashTagName() != null || textExtraStruct.hashtagname != null || textExtraStruct.getUserId() != null) {
                        arrayList.add(obj);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS797S0100000_13(AFLambdaS414S0000000_1.get$arr$(104), 6));
                if (listSortedWith != null && (listAsReversed = CollectionsKt__ReversedViewsKt.asReversed(listSortedWith)) != null) {
                    for (TextExtraStruct textExtraStruct2 : listAsReversed) {
                        if (textExtraStruct2.getStart() >= 0 && textExtraStruct2.getStart() < textExtraStruct2.getEnd()) {
                            int end = textExtraStruct2.getEnd();
                            if (desc != null) {
                                length = desc.length();
                            } else {
                                length = 0;
                            }
                            if (end <= length) {
                                if (desc != null) {
                                    desc = StringsKt__StringsKt.removeRange((CharSequence) desc, textExtraStruct2.getStart(), textExtraStruct2.getEnd()).toString();
                                } else {
                                    desc = null;
                                }
                            }
                        }
                    }
                }
            }
            if (desc != null && (strReplace$default3 = StringsKt__StringsJVMKt.replace$default(desc, " ", "", false, 4, (Object) null)) != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default3, "\n", "", false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            String str = "";
            if (strReplace$default == null) {
                strReplace$default = "";
            }
            if (strReplace$default.length() == 0) {
                String str2 = aweme.simpleDesc;
                if (str2 == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "\n", "", false, 4, (Object) null)) == null || StringsKt__StringsKt.isBlank(strReplace$default)) {
                    String desc2 = aweme.getDesc();
                    if (desc2 != null && (strReplace$default2 = StringsKt__StringsJVMKt.replace$default(desc2, "\n", "", false, 4, (Object) null)) != null) {
                        str = strReplace$default2;
                    }
                    strReplace$default = str;
                }
                if (strReplace$default.length() == 0) {
                    strReplace$default = "快来看看我的视频吧~";
                }
            }
            appCompatTextView.setText(strReplace$default);
        }
    }

    @Deprecated(message = "新双列卡片比例使用getWaterFallRatio")
    public static float LJII(Integer num, Integer num2, boolean z) {
        if (num != null && num2 != null) {
            if (z) {
                if (num.intValue() <= num2.intValue()) {
                    if (num.intValue() < num2.intValue()) {
                        return 1.3333334f;
                    }
                    return 1.0f;
                }
                return 0.75f;
            }
            if (num.intValue() <= num2.intValue()) {
                return 1.3333334f;
            }
            return 0.75f;
        }
        return 1.0f;
    }

    public static void LJIILIIL(String eventType, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (i != 0) {
            if (i == 1) {
                LikeVideoEvent likeVideoEvent = new LikeVideoEvent();
                likeVideoEvent.LIZJ = eventType;
                likeVideoEvent.LJJJJIZL(aweme);
                likeVideoEvent.LJJLIIIJ = "click_cover_like";
                likeVideoEvent.post();
                return;
            }
            return;
        }
        LikeVideoEvent likeVideoEvent2 = new LikeVideoEvent("like_cancel");
        likeVideoEvent2.LIZJ = eventType;
        likeVideoEvent2.LJJJJIZL(aweme);
        likeVideoEvent2.LJ("is_fullscreen", "0", InterfaceC1992507kW.LIZ);
        likeVideoEvent2.post();
    }

    public static void LIZIZ(Aweme aweme, Function0 digg, Function0 unDigg) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(digg, "digg");
        Intrinsics.checkNotNullParameter(unDigg, "unDigg");
        ApplicationUtil applicationUtil = ApplicationUtil.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(applicationUtil.getApplication())) {
            DmtToast.makeNeutralToast(applicationUtil.getApplication(), R.string.network_unavailable).show();
            return;
        }
        if (aweme.isCanPlay() && !aweme.isDelete()) {
            if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                DmtToast.makeNeutralToast(applicationUtil.getApplication(), R.string.__res_0x7f116c94).show();
                return;
            } else if (aweme.getUserDigg() == 1) {
                unDigg.invoke();
                return;
            } else {
                digg.invoke();
                return;
            }
        }
        DmtToast.makeNeutralToast(applicationUtil.getApplication(), R.string.__res_0x7f117010).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final void LIZ(ShowVideoMetricsEvent event, InterfaceC2262901Dav recyclerViewPresenter, ProfileAwemeHolder holder) {
        boolean z;
        float width;
        Video video;
        Size size;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(recyclerViewPresenter, "recyclerViewPresenter");
        Intrinsics.checkNotNullParameter(holder, "holder");
        PostLayoutType postLayoutTypeLJ = recyclerViewPresenter.LJ();
        if (postLayoutTypeLJ == PostLayoutType.waterfall) {
            event.LJJIIJ = "dual";
            event.LJJJJZ = LJIIIIZZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_desc));
            event.LJJJJZI = LJIIIZ(holder.e);
        } else if (postLayoutTypeLJ == PostLayoutType.single) {
            event.LJJIIJ = "list";
            event.LJJJJZ = LJIIIIZZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._14m_res_0x7f0ab691));
            event.LJJJJZI = LJIIIZ(holder.e);
        } else {
            event.LJJIIJ = "triplex";
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            C1DXR c1dxr = (C1DXR) holder.h2(C1DXR.class);
            if (c1dxr != null && (size = c1dxr.LJIIJJI) != null && size.getWidth() > size.getHeight()) {
                z = true;
            } else {
                z = false;
            }
            event.LIZLLL("is_horizon", String.valueOf(Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE) ? 1 : 0));
            Aweme aweme = holder.e;
            if (aweme != null && (video = aweme.getVideo()) != null && video.getHeight() > 0) {
                width = video.getWidth() / video.getHeight();
            } else {
                width = 0.0f;
            }
            event.LIZLLL("video_whratio", String.valueOf(width));
            event.LIZLLL("type", "sub_page");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Float] */
    public static void LJIJI(FixRatioRoundFrameLayout fixRatioRoundFrameLayout, Aweme aweme, SmartImageView coverView, int i, PostLayoutType postLayoutType, Size size) {
        Video video;
        float fLJIIL;
        Integer width;
        Integer width2;
        float fLJIIL2;
        Integer width3;
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        if (postLayoutType == PostLayoutType.single) {
            if (fixRatioRoundFrameLayout != null) {
                fixRatioRoundFrameLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                ProfileLargeFontModeUtil.LIZ.getClass();
                if (ProfileLargeFontModeUtil.LJIL()) {
                    int iLJIILL = ProfileLargeFontModeUtil.LJIILL(96);
                    Lazy lazy = PandaViewUtils.LIZ;
                    PandaViewUtils.LJIILLIIL(-1, iLJIILL, fixRatioRoundFrameLayout);
                    return;
                }
                return;
            }
            return;
        }
        if (fixRatioRoundFrameLayout == null || aweme == null || (video = aweme.getVideo()) == null) {
            return;
        }
        if (i != 1) {
            Integer height = null;
            if (i != 7) {
                if (i != 12) {
                    if (i != 13) {
                        Integer numValueOf = Integer.valueOf(video.getWidth());
                        Integer numValueOf2 = Integer.valueOf(video.getHeight());
                        C21629519e6.LJJJIL(aweme);
                        fLJIIL = LJIIL(numValueOf, numValueOf2);
                    } else {
                        UrlModel urlModel = video.universalCoverUltimate;
                        if (urlModel != null) {
                            width3 = urlModel.getWidth();
                        } else {
                            width3 = null;
                        }
                        UrlModel urlModel2 = video.universalCoverUltimate;
                        if (urlModel2 != null) {
                            height = urlModel2.getHeight();
                        }
                        C21629519e6.LJJJIL(aweme);
                        fLJIIL = LJIIL(width3, height);
                    }
                } else {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        if (size != null) {
                            Integer numValueOf3 = Integer.valueOf(size.getWidth());
                            Integer numValueOf4 = Integer.valueOf(size.getHeight());
                            C21629519e6.LJJJIL(aweme);
                            fLJIIL2 = LJIIL(numValueOf3, numValueOf4);
                        } else {
                            UrlModel cover = video.getCover();
                            if (cover != null) {
                                width2 = cover.getWidth();
                            } else {
                                width2 = null;
                            }
                            UrlModel cover2 = video.getCover();
                            if (cover2 != null) {
                                height = cover2.getHeight();
                            }
                            C21629519e6.LJJJIL(aweme);
                            fLJIIL2 = LJIIL(width2, height);
                        }
                        callResult.value = Float.valueOf(fLJIIL2);
                    }
                    fLJIIL = ((Number) callScope.getCallResult().value).floatValue();
                }
            } else if (size != null) {
                Integer numValueOf5 = Integer.valueOf(size.getWidth());
                Integer numValueOf6 = Integer.valueOf(size.getHeight());
                C21629519e6.LJJJIL(aweme);
                fLJIIL = LJIIL(numValueOf5, numValueOf6);
            } else {
                UrlModel cover3 = video.getCover();
                if (cover3 != null) {
                    width = cover3.getWidth();
                } else {
                    width = null;
                }
                UrlModel cover4 = video.getCover();
                if (cover4 != null) {
                    height = cover4.getHeight();
                }
                C21629519e6.LJJJIL(aweme);
                fLJIIL = LJIIL(width, height);
            }
        } else {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope2.getCallResult().value).booleanValue()) {
                fLJIIL = 1.3333334f;
            } else {
                Integer numValueOf7 = Integer.valueOf(video.getWidth());
                Integer numValueOf8 = Integer.valueOf(video.getHeight());
                C21629519e6.LJJJIL(aweme);
                fLJIIL = LJIIL(numValueOf7, numValueOf8);
            }
        }
        int iLJIIJJI = (int) (LJIIJJI() * fLJIIL);
        Lazy lazy2 = PandaViewUtils.LIZ;
        PandaViewUtils.LJIILLIIL(-1, iLJIIJJI, coverView);
        fixRatioRoundFrameLayout.LIZ(LJIIJJI(), iLJIIJJI);
    }
}
