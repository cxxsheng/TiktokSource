package com.ss.android.ugc.aweme.profile.adapter;

import X.C0VSS;
import X.C1258404pP;
import X.C2227308hI;
import X.C552001yl;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class UnLoginViewMoreGuideCoverHolder extends RecyclerView.ViewHolder {
    public final boolean a;
    public final FixRatioRoundFrameLayout b;
    public final DuxTextView c;
    public final SmartImageView d;
    public final View e;
    public final DuxButton f;
    public Integer g;

    public final void i2() {
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("login_title", "登录看更多最新作品");
        c0vss.LIZ.putBoolean("show_half_page", true);
        AccountProxyService.showLogin(this.itemView.getContext(), "others_homepage", "click_post_more_guide", c0vss.LIZ);
    }

    public final void h2(ProfileUnLoginPostGuide profileUnLoginPostGuide) {
        String extra;
        String extra2;
        if (this.a) {
            this.b.setFixRadius(PostTabHolderHelper.LJI());
            FixRatioRoundFrameLayout fixRatioRoundFrameLayout = this.b;
            if (fixRatioRoundFrameLayout != null) {
                fixRatioRoundFrameLayout.LIZ(PostTabHolderHelper.LJIIJJI(), (PostTabHolderHelper.LJIIJJI() * 3) / 4);
            }
            this.c.setText(R.string.__res_0x7f117119);
        }
        UrlModel coverUrlModel = null;
        if (profileUnLoginPostGuide != null) {
            extra = profileUnLoginPostGuide.getExtra();
        } else {
            extra = null;
        }
        if (extra != null && (extra2 = profileUnLoginPostGuide.getExtra()) != null && extra2.length() != 0) {
            try {
                Map mapLIZ = C552001yl.LIZ(new JSONObject(extra2));
                if (mapLIZ != null) {
                    Object obj = mapLIZ.get("guide_login_tip_text_biserial");
                    Object obj2 = mapLIZ.get("guide_login_tip_text_triserial");
                    if (this.a) {
                        if ((obj instanceof String) && StringExtKt.isNotNullOrEmpty((String) obj)) {
                            this.c.setText((CharSequence) obj);
                        }
                    } else if ((obj2 instanceof String) && StringExtKt.isNotNullOrEmpty((String) obj2)) {
                        this.c.setText((CharSequence) obj2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ProfileExtraJsonUtil", "getExtraParamsMap", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                PandaLog.LIZIZ("ProfileTagMobUtil", "getExtraMobParamsMap error: " + e);
            }
        }
        DuxTextView duxTextView = this.c;
        ProfileLargeFontModeUtil.LIZ.getClass();
        duxTextView.setTextSize(1, ProfileLargeFontModeUtil.LJIIIZ(15, 1, 1));
        this.f.setTextSize(1, ProfileLargeFontModeUtil.LJIIIZ(13, 1, 1));
        ViewExtensionFunctionsKt.setBold(this.f, true, false);
        ViewExtensionFunctionsKt.setBold(this.c, true, false);
        if (profileUnLoginPostGuide != null) {
            coverUrlModel = profileUnLoginPostGuide.getCoverUrlModel();
        }
        if (coverUrlModel == null) {
            this.e.setVisibility(0);
            this.d.setVisibility(8);
            return;
        }
        this.e.setVisibility(8);
        this.d.setVisibility(0);
        UrlModel coverUrlModel2 = profileUnLoginPostGuide.getCoverUrlModel();
        if (coverUrlModel2 == null) {
            return;
        }
        Integer num = this.g;
        int iHashCode = coverUrlModel2.hashCode();
        if (num != null && num.intValue() == iHashCode) {
            return;
        }
        this.g = Integer.valueOf(coverUrlModel2.hashCode());
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(coverUrlModel2));
        lightenImageRequestBuilderLoad.with(this.itemView.getContext());
        lightenImageRequestBuilderLoad.into(this.d);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0ccY
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Lighten load onFailed, throwable: ");
                sb.append(th);
                PandaLog.LIZLLL("UnLoginViewMoreGuideCoverHolder", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Lighten load onComplete, imageOrigin: ");
                if (imageInfo != null) {
                    numValueOf = Integer.valueOf(imageInfo.LIZJ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                PandaLog.LIZLLL("UnLoginViewMoreGuideCoverHolder", StringBuilderCache.release(sb));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnLoginViewMoreGuideCoverHolder(View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (FixRatioRoundFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3j6_res_0x7f0abff4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fty);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ci9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxButton duxButton = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = duxButton;
        C1258404pP.LIZJ(itemView, new ALambdaS922S0100000_38(this, 640));
        C1258404pP.LIZJ(duxButton, new ALambdaS922S0100000_38(this, 641));
    }
}
