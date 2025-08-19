package com.ss.android.ugc.aweme.profile.tab2.vh.components;

import X.AbstractC19264310Ic;
import X.C098S;
import X.C0W3D;
import X.C10HS;
import X.C10K4;
import X.C12ZW;
import X.C19264210Ib;
import X.C1DXD;
import X.C1DXT;
import X.C1HGI;
import X.C2227308hI;
import X.InterfaceC961310b0w;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.jato.views.CharacterUtils;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class WaterFallUserInfoComponent extends AbstractC19264310Ic {
    public DuxAvatar LJII;
    public DuxTextView LJIIIIZZ;
    public DuxTextView LJIIIZ;
    public final Function2<View, Aweme, Unit> LJIIJ = new ALambdaS975S0100000_38(this, 23);

    public final void LJJI() {
        String authorUid;
        Aweme aweme;
        boolean z;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        Boolean boolValueOf = null;
        if (c1dxtLIZ != null && (aweme = c1dxtLIZ.LJIJ) != null) {
            authorUid = aweme.getAuthorUid();
            if (authorUid != null) {
                if (authorUid.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
        } else {
            authorUid = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(LJIIIZ(), "aweme://user/profile");
            smartRouteBuildRoute.withParam("uid", authorUid);
            smartRouteBuildRoute.open();
        }
    }

    public final CharSequence LJJ(long j) {
        String strLIZ = C1HGI.LIZ(j);
        int i = 0;
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) {
            Intrinsics.checkNotNull(strLIZ);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLIZ);
        if (strLIZ != null) {
            int i2 = 0;
            while (i < strLIZ.length()) {
                int i3 = i2 + 1;
                if (CharacterUtils.isChinese(strLIZ.charAt(i))) {
                    spannableStringBuilder.setSpan(new TypefaceSpan("default"), i2, i3, 18);
                    spannableStringBuilder.setSpan(new StyleSpan(1), i2, i3, 18);
                }
                i++;
                i2 = i3;
            }
        }
        return spannableStringBuilder;
    }

    public final void LJJIFFI(boolean z) {
        Drawable drawableLJ;
        long diggCount;
        long j;
        Aweme aweme;
        AwemeStatistics statistics;
        if (z) {
            Lazy lazy = PostTabHolderHelper.LIZ;
            Lazy lazy2 = PandaViewUtils.LIZ;
            drawableLJ = PandaViewUtils.LJ(R.drawable.__res_0x7f082cfc, ResUtilKt.getColor(R.color.__res_0x7f06001c), AppContextManager.INSTANCE.getApplicationContext());
        } else {
            Lazy lazy3 = PostTabHolderHelper.LIZ;
            Lazy lazy4 = PandaViewUtils.LIZ;
            drawableLJ = PandaViewUtils.LJ(R.drawable.__res_0x7f082d01, ResUtilKt.getColor(R.color.TextSecondary), AppContextManager.INSTANCE.getApplicationContext());
        }
        DuxTextView duxTextView = this.LJIIIZ;
        if (duxTextView != null) {
            duxTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableLJ, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
        if (c19264210Ib != null && (aweme = c19264210Ib.LIZ) != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        if (z) {
            j = 1;
        } else {
            j = -1;
        }
        String string = LJJ(diggCount + j).toString();
        if (string == null) {
            string = "";
        }
        DuxTextView duxTextView2 = this.LJIIIZ;
        if (duxTextView2 != null) {
            duxTextView2.setText(string);
        }
        DuxTextView duxTextView3 = this.LJIIIZ;
        if (duxTextView3 != null) {
            duxTextView3.setContentDescription(LJIIIZ().getString(R.string.__res_0x7f116e5c, string));
        }
        LJIIIZ().getString(R.string.__res_0x7f116e5c, string);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Drawable drawableLJ;
        long diggCount;
        String nickname;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            DuxAvatar duxAvatar = this.LJII;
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAvatar, new ACListenerS16S0200000_2(duxAvatar, this, 905));
            }
            UrlModel urlModelLIZIZ = C0W3D.LIZIZ(aweme.getAuthor());
            Bitmap.Config config = Bitmap.Config.RGB_565;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZIZ));
            lightenImageRequestBuilderLoad.callerId(FunctoolsKt.LIZIZ(this));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
            lightenImageRequestBuilderLoad.bitmapConfig(config);
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.10IW
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    DuxAvatar duxAvatar2;
                    if (bitmap != null && (duxAvatar2 = this.a.LJII) != null) {
                        duxAvatar2.setAvatar(bitmap);
                    }
                }
            });
            DuxTextView duxTextView = this.LJIIIIZZ;
            String str = "";
            if (duxTextView != null) {
                User author = aweme.getAuthor();
                if (author == null || (nickname = author.getNickname()) == null) {
                    nickname = "";
                }
                duxTextView.setText(nickname);
            }
            DuxTextView duxTextView2 = this.LJIIIIZZ;
            if (duxTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, this, 906));
            }
            Lazy lazy = PostTabHolderHelper.LIZ;
            if (aweme.getUserDigg() == 1) {
                Lazy lazy2 = PandaViewUtils.LIZ;
                drawableLJ = PandaViewUtils.LJ(R.drawable.__res_0x7f082cfc, ResUtilKt.getColor(R.color.__res_0x7f06001c), AppContextManager.INSTANCE.getApplicationContext());
            } else {
                Lazy lazy3 = PandaViewUtils.LIZ;
                drawableLJ = PandaViewUtils.LJ(R.drawable.__res_0x7f082d01, ResUtilKt.getColor(R.color.TextSecondary), AppContextManager.INSTANCE.getApplicationContext());
            }
            DuxTextView duxTextView3 = this.LJIIIZ;
            if (duxTextView3 != null) {
                duxTextView3.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableLJ, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            String string = LJJ(diggCount).toString();
            if (string != null) {
                str = string;
            }
            DuxTextView duxTextView4 = this.LJIIIZ;
            if (duxTextView4 != null) {
                duxTextView4.setText(str);
            }
            DuxTextView duxTextView5 = this.LJIIIZ;
            if (duxTextView5 != null) {
                duxTextView5.setContentDescription(LJIIIZ().getString(R.string.__res_0x7f116e5c, str));
            }
            LJIIIZ().getString(R.string.__res_0x7f116e5c, str);
            DuxTextView duxTextView6 = this.LJIIIZ;
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            if (c1dxtLIZ != null && c1dxtLIZ.LJJIFFI() && duxTextView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS16S0200000_2(this, aweme, 904));
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dti);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2wp_res_0x7f0abb9e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jp_res_0x7f0abfe1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        this.LJII = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ygo);
        this.LJIIIIZZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3k7_res_0x7f0ac01e);
        this.LJIIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nud);
    }
}
