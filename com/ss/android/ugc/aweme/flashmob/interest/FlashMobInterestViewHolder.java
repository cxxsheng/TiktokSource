package com.ss.android.ugc.aweme.flashmob.interest;

import X.C1338210koq;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobInterestViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final SmartImageView b;
    public final DuxTextView c;
    public final SmartImageView d;
    public final DuxTextView e;
    public final LinearLayout f;
    public final DuxTextView g;
    public final SmartImageView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobInterestViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0p5_res_0x7f0aaded);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3y8_res_0x7f0ac254);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3y__res_0x7f0ac256);
        this.h = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3y9_res_0x7f0ac255);
    }

    public static void h2(FlashMobDetailCommonData flashMobDetailCommonData, C1338210koq c1338210koq, boolean z) {
        String authorUid;
        Integer awemeType;
        String relationTag;
        String text;
        Long creatorUid;
        String id;
        boolean zIsFromPublishCard;
        String videoId = CurPlayVideoRecord.INSTANCE.getVideoId();
        String strLJFF = null;
        if (flashMobDetailCommonData != null) {
            authorUid = flashMobDetailCommonData.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (flashMobDetailCommonData != null) {
            awemeType = flashMobDetailCommonData.getAwemeType();
            relationTag = flashMobDetailCommonData.getRelationTag();
            text = flashMobDetailCommonData.getText();
            creatorUid = flashMobDetailCommonData.getCreatorUid();
            id = flashMobDetailCommonData.getId();
            zIsFromPublishCard = flashMobDetailCommonData.isFromPublishCard();
        } else {
            awemeType = null;
            relationTag = null;
            text = null;
            creatorUid = null;
            id = null;
            zIsFromPublishCard = false;
        }
        if (c1338210koq != null) {
            strLJFF = c1338210koq.LJFF();
        }
        FlashMobMobHelper.LIZ("flash_detail_sucai_card_click", videoId, authorUid, "flash_mob_detail", awemeType, relationTag, text, creatorUid, id, zIsFromPublishCard, strLJFF, new ALambdaS17S0010000_6(z, 9));
    }
}
