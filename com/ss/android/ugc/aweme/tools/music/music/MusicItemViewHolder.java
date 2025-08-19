package com.ss.android.ugc.aweme.tools.music.music;

import X.C08NF;
import X.C1369740ldh;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class MusicItemViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public final C08NF a;
    public final EffectResourceStickerView b;
    public final View c;
    public final SimpleDraweeView d;
    public final Lazy e;
    public final StyleTextView f;

    public final void i2(boolean z) {
        if (((Boolean) this.e.getValue()).booleanValue()) {
            if (z) {
                View view = this.c;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            View view2 = this.c;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
            return;
        }
        if (z) {
            SimpleDraweeView simpleDraweeView = this.d;
            if (simpleDraweeView == null) {
                return;
            }
            simpleDraweeView.setVisibility(0);
            return;
        }
        SimpleDraweeView simpleDraweeView2 = this.d;
        if (simpleDraweeView2 == null) {
            return;
        }
        simpleDraweeView2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicItemViewHolder(View itemView, C08NF c08nf) throws Resources.NotFoundException {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c08nf;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(724));
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(context);
        builder.setCircle(false);
        builder.setEnableText(true);
        builder.setEnableDotView(false);
        builder.setRoundRadius((int) UIUtils.dip2Px(5.0f));
        builder.setImageWidth((int) UIUtils.dip2Px(115.0f));
        builder.setImageHeight((int) UIUtils.dip2Px(115.0f));
        builder.setPlaceHolderRes(R.drawable.__res_0x7f0840d4);
        builder.setBorderColorRes(R.color.__res_0x7f061c03);
        builder.setTextSelectedColor(R.color.__res_0x7f061c03);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        C1369740ldh.LJFF(effectResourceStickerViewBuild);
        effectResourceStickerViewBuild.LJIIZILJ(false);
        effectResourceStickerViewBuild.LJIJ(false);
        this.b = effectResourceStickerViewBuild;
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.by)).addView(effectResourceStickerViewBuild);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nu0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bgo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p__res_0x7f0aba9d);
        new AlphaAnimation(0.0f, 1.0f).setDuration(1000L);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS18S0200000_4(this, itemView, 347));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(com.ss.android.ugc.aweme.shortvideo.model.MusicModel r7, boolean r8, boolean r9, com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic r10) {
        /*
            r6 = this;
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r1 = r6.b
            r4 = 0
            if (r1 == 0) goto Le
            if (r7 == 0) goto Lbd
            java.lang.String r0 = r7.getName()
        Lb:
            r1.setText(r0)
        Le:
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r1 = r6.b
            if (r1 == 0) goto L1b
            if (r7 == 0) goto Lba
            java.lang.String r0 = r7.getPicPremium()
        L18:
            X.C1369740ldh.LIZJ(r1, r0)
        L1b:
            boolean r0 = r6 instanceof X.C1369760ldj
            r3 = 1
            r0 = r0 ^ 1
            r2 = 0
            if (r0 == 0) goto L5d
            if (r7 == 0) goto Lb7
            java.lang.Integer r0 = r7.getShootDuration()
            if (r0 == 0) goto Lae
            int r0 = r0.intValue()
            if (r0 <= 0) goto Lac
            if (r7 == 0) goto Lb7
            java.lang.Integer r0 = r7.getShootDuration()
        L37:
            com.ss.android.ugc.tools.view.style.StyleTextView r5 = r6.f
            if (r5 == 0) goto L56
            if (r0 == 0) goto Laa
            int r0 = r0.intValue()
        L41:
            java.lang.String r1 = X.C0QY6.LIZ(r0)
            java.lang.String r0 = "formatDuration(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r1.substring(r3)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r5.setText(r1)
        L56:
            com.ss.android.ugc.tools.view.style.StyleTextView r0 = r6.f
            if (r0 == 0) goto L5d
            r0.setVisibility(r2)
        L5d:
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r0 = r6.b
            if (r0 == 0) goto L64
            X.C1369740ldh.LJI(r0, r8)
        L64:
            if (r7 == 0) goto La6
            if (r10 == 0) goto L6c
            java.lang.String r4 = r10.getId()
        L6c:
            long r0 = r7.getId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto La2
            r6.i2(r3)
        L7d:
            if (r9 == 0) goto L91
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r1 = r6.b
            if (r1 == 0) goto L89
            r0 = 1059648963(0x3f28f5c3, float:0.66)
            X.C1369740ldh.LIZ(r1, r0)
        L89:
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r0 = r6.b
            if (r0 == 0) goto L90
            r0.LJIJ(r3)
        L90:
            return
        L91:
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r1 = r6.b
            if (r1 == 0) goto L9a
            r0 = 1065353216(0x3f800000, float:1.0)
            X.C1369740ldh.LIZ(r1, r0)
        L9a:
            com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView r0 = r6.b
            if (r0 == 0) goto L90
            r0.LJIJ(r2)
            return
        La2:
            r6.i2(r2)
            goto L7d
        La6:
            r6.i2(r2)
            goto L7d
        Laa:
            r0 = 0
            goto L41
        Lac:
            if (r7 == 0) goto Lb7
        Lae:
            int r0 = r7.getDuration()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L37
        Lb7:
            r0 = r4
            goto L37
        Lba:
            r0 = r4
            goto L18
        Lbd:
            r0 = r4
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.music.music.MusicItemViewHolder.h2(com.ss.android.ugc.aweme.shortvideo.model.MusicModel, boolean, boolean, com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic):void");
    }
}
