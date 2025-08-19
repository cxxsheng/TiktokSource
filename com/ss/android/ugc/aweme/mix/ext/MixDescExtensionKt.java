package com.ss.android.ugc.aweme.mix.ext;

import X.C1667410tNo;
import X.C1699130uCy;
import X.C16EO;
import X.C2209308eO;
import X.C2219308g0;
import X.C357001Kb;
import X.C555070Lj4;
import Y.AComparatorS797S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import java.util.List;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class MixDescExtensionKt {
    public static final boolean LIZLLL(Aweme aweme) {
        int iIntValue;
        if (aweme == null) {
            return false;
        }
        if (C1667410tNo.LJI(aweme)) {
            return true;
        }
        if (!C357001Kb.LIZ || !C1699130uCy.LJIIIIZZ(aweme) || C1699130uCy.LJIILL(aweme) || C1699130uCy.LJIILLIIL(aweme) || C1699130uCy.LJIJI(aweme)) {
            return false;
        }
        boolean zLJJJJJL = C16EO.LJJJJJL(aweme);
        if (aweme.isProhibited() && zLJJJJJL) {
            return false;
        }
        AwemeStatus status = aweme.getStatus();
        if (status != null && status.isInReviewing()) {
            return false;
        }
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null) {
            Integer numValueOf = Integer.valueOf(starAtlasInfo.getReviewStatus());
            numValueOf.intValue();
            if (zLJJJJJL && 1 <= (iIntValue = numValueOf.intValue()) && iIntValue < 5) {
                return false;
            }
        }
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo == null || mixInfo.statis == null) {
            return false;
        }
        return true;
    }

    public static final String LIZJ(Aweme aweme) {
        String strReplace$default;
        String strReplace$default2;
        List listSortedWith;
        List<TextExtraStruct> listAsReversed;
        int length;
        if (aweme != null && aweme.getDesc() != null) {
            String desc = aweme.getDesc();
            List<TextExtraStruct> textExtra = aweme.getTextExtra();
            if (textExtra != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(textExtra, new AComparatorS797S0100000_13(AFLambdaS414S0000000_1.get$arr$(76), 5))) != null && (listAsReversed = CollectionsKt__ReversedViewsKt.asReversed(listSortedWith)) != null) {
                for (TextExtraStruct textExtraStruct : listAsReversed) {
                    if (textExtraStruct.getStart() >= 0 && textExtraStruct.getStart() < textExtraStruct.getEnd()) {
                        int end = textExtraStruct.getEnd();
                        if (desc != null) {
                            length = desc.length();
                        } else {
                            length = 0;
                        }
                        if (end <= length) {
                            if (desc != null) {
                                desc = StringsKt__StringsKt.removeRange((CharSequence) desc, textExtraStruct.getStart(), textExtraStruct.getEnd()).toString();
                            } else {
                                desc = null;
                            }
                        }
                    }
                }
            }
            if (desc != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(desc, " ", "", false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default, "\n", "", false, 4, (Object) null)) != null) {
                return strReplace$default2;
            }
        }
        return "";
    }

    public static final boolean LIZ(Aweme aweme, TextView textView, boolean z) {
        Context applicationContext;
        Object objValueOf;
        MixStatisStruct mixStatisStruct;
        int iLIZ;
        CharSequence charSequenceTrim;
        int iLIZ2;
        TeenAlbumStatus status;
        boolean z2 = false;
        if (aweme == null || textView == null) {
            return false;
        }
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Object objValueOf2 = null;
        if (!LIZLLL(aweme)) {
            return false;
        }
        if (textView.isAttachedToWindow()) {
            applicationContext = textView.getContext();
        } else {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        Resources resources = applicationContext.getResources();
        String desc = aweme.getDesc();
        if (desc == null || desc.length() == 0) {
            aweme.setDesc(" ");
        }
        if (C1667410tNo.LJI(aweme)) {
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null) {
                objValueOf2 = status.getCurrentEpisode();
            }
            objValueOf = String.valueOf(objValueOf2);
        } else {
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                objValueOf2 = Long.valueOf(mixStatisStruct.currentEpisode);
            }
            objValueOf = String.valueOf(objValueOf2);
        }
        String string = resources.getString(R.string.__res_0x7f115d55, objValueOf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        if (z) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary);
        } else {
            iLIZ = C555070Lj4.LIZ(R.color.__res_0x7f060095);
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iLIZ), 0, string.length(), 33);
        CharSequence text2 = textView.getText();
        if (text2 != null && (charSequenceTrim = StringsKt__StringsKt.trim(text2)) != null && charSequenceTrim.length() != 0) {
            spannableStringBuilder.append((CharSequence) " | ");
            float textSize = textView.getTextSize();
            if (z) {
                iLIZ2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198);
            } else {
                iLIZ2 = C555070Lj4.LIZ(R.color.__res_0x7f060097);
            }
            spannableStringBuilder.setSpan(new C2209308eO(textSize, iLIZ2), string.length() + 1, string.length() + 2, 33);
        }
        spannableStringBuilder.append(text);
        try {
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
            z2 = true;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.ext2.mix13", "amixnum1fodes1int1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return z2;
        }
    }

    public static final SpannableStringBuilder LIZIZ(Aweme aweme, Context context, CharSequence charSequence, boolean z, int i, int i2) {
        Resources resources;
        boolean z2;
        Long lValueOf;
        Bitmap bitmapDecodeResource;
        int i3;
        int iLIZ;
        MixStatisStruct mixStatisStruct;
        String str = null;
        if (aweme == null || charSequence == null || !LIZLLL(aweme)) {
            return null;
        }
        if (context == null || (resources = context.getResources()) == null) {
            resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
        }
        String desc = aweme.getDesc();
        if (desc != null && desc.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            aweme.setDesc(" ");
        }
        Object[] objArr = new Object[1];
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            lValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        objArr[0] = String.valueOf(lValueOf);
        String string = resources.getString(R.string.__res_0x7f115d55, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = resources.getString(R.string.__res_0x7f115d91);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("  ");
        sb.append(string2);
        sb.append(' ');
        MixStruct mixInfo2 = aweme.getMixInfo();
        if (mixInfo2 != null) {
            str = mixInfo2.mixName;
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(" | ");
        sb2.append(string);
        String strRelease2 = StringBuilderCache.release(sb2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
        if (z) {
            bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f0848aa);
        } else {
            bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f0848ac);
        }
        float f = i;
        spannableStringBuilder.setSpan(new C2219308g0(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDecodeResource, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), true)), 0, 1, 33);
        if (z) {
            i3 = R.drawable.__res_0x7f0848bb;
        } else {
            i3 = R.drawable.__res_0x7f0848ba;
        }
        spannableStringBuilder.setSpan(new C2219308g0(context, i3), string2.length() + 2, string2.length() + 3, 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, strRelease.length(), 33);
        float fSp2px = UnitUtils.sp2px(i * 0.7d);
        if (z) {
            iLIZ = C555070Lj4.LIZ(R.color.__res_0x7f060198);
        } else {
            iLIZ = C555070Lj4.LIZ(R.color.__res_0x7f060097);
        }
        spannableStringBuilder.setSpan(new C2209308eO(fSp2px, iLIZ), strRelease.length() + 1, strRelease.length() + 2, 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), strRelease.length() + 2, strRelease2.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), 0, strRelease2.length(), 33);
        CharSequence charSequenceTrim = StringsKt__StringsKt.trim(charSequence);
        if (charSequenceTrim != null && charSequenceTrim.length() != 0) {
            spannableStringBuilder.append((CharSequence) " ");
        }
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }
}
