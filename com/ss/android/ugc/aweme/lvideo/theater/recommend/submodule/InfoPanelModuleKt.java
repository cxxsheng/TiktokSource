package com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class InfoPanelModuleKt {
    public static final void LIZ(int i, SpannableStringBuilder spannableStringBuilder) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        spannableStringBuilder.append("丨");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
    }

    public static final void LIZIZ(RecommendVideoVH recommendVideoVH, boolean z) {
        Drawable drawable;
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(recommendVideoVH, "<this>");
        recommendVideoVH.f11164m = z;
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(recommendVideoVH.itemView, R.id.luj), R.id.d5k);
        if (duxButton != null) {
            duxButton.endLoading();
            if (z) {
                drawable = ContextCompat.getDrawable(duxButton.getContext(), R.drawable.__res_0x7f082f0d);
            } else {
                drawable = ContextCompat.getDrawable(duxButton.getContext(), R.drawable.__res_0x7f082f14);
            }
            duxButton.setIcon(drawable);
            if (z) {
                str = "已收藏";
            } else {
                str = "收藏";
            }
            duxButton.setText(str);
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.__res_0x7f060111);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxButton.getContext(), R.color.ConstTextInverse);
            }
            duxButton.setIconTint(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        }
    }

    public static final Job LIZJ(RecommendVideoVH recommendVideoVH, LifecycleCoroutineScope lifecycleScope, TheaterPageVM viewModel, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(recommendVideoVH, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        return lifecycleScope.launchWhenResumed(new InfoPanelModuleKt$parserPanelColor$1(viewModel, urlModel, recommendVideoVH, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH r15, boolean r16, com.ss.ugc.aweme.AlbumInfoStruct r17, com.ss.android.ugc.aweme.feed.model.Aweme r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt.LIZLLL(com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH, boolean, com.ss.ugc.aweme.AlbumInfoStruct, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }
}
