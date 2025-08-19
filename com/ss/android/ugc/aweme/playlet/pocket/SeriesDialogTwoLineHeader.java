package com.ss.android.ugc.aweme.playlet.pocket;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesDialogTwoLineHeader {
    public final View LIZ;
    public final Context LIZIZ;
    public final DuxTextView LIZJ;
    public final View LIZLLL;
    public final DuxTextView LJ;
    public final DuxTextView LJFF;
    public final DuxTextView LJI;
    public final RemoteImageView LJII;
    public DuxTextView LJIIIIZZ;
    public final View LJIIIZ;
    public final View LJIIJ;
    public final View LJIIJJI;
    public final View LJIIL;
    public final View LJIILIIL;
    public final View LJIILJJIL;
    public final DuxTextView LJIILL;
    public final DuxTextView LJIILLIIL;
    public final DuxTextView LJIIZILJ;
    public final DuxTextView LJIJ;
    public final SmartImageView LJIJI;
    public final DuxTextView LJIJJ;

    public final String LIZJ() {
        boolean z;
        CharSequence text;
        CharSequence text2;
        CharSequence text3;
        View view = this.LJIIIZ;
        if (view != null && ViewExtensionsKt.isVisibile(view)) {
            z = true;
        } else {
            z = false;
        }
        CharSequence text4 = null;
        if (!z) {
            return null;
        }
        CharSequence[] charSequenceArr = new CharSequence[4];
        DuxTextView duxTextView = this.LJIILL;
        if (duxTextView != null) {
            text = duxTextView.getText();
        } else {
            text = null;
        }
        charSequenceArr[0] = text;
        DuxTextView duxTextView2 = this.LJIILLIIL;
        if (duxTextView2 != null) {
            text2 = duxTextView2.getText();
        } else {
            text2 = null;
        }
        charSequenceArr[1] = text2;
        DuxTextView duxTextView3 = this.LJIIZILJ;
        if (duxTextView3 != null) {
            text3 = duxTextView3.getText();
        } else {
            text3 = null;
        }
        charSequenceArr[2] = text3;
        DuxTextView duxTextView4 = this.LJIJ;
        if (duxTextView4 != null) {
            text4 = duxTextView4.getText();
        }
        charSequenceArr[3] = text4;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) charSequenceArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence != null && charSequence.length() != 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(246), 30, null);
    }

    public SeriesDialogTwoLineHeader(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = itemView.getContext();
        this.LIZJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f3l);
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uah);
        this.LJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f2y);
        this.LJFF = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f3o);
        this.LJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eny);
        this.LJII = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f4f);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c_x_res_0x7f0a19ab), "findViewById(...)");
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz5);
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vc8);
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e6b);
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e6c);
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xb);
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hum);
        this.LJIILL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.q88);
        this.LJIILLIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e5__res_0x7f0a257e);
        this.LJIIZILJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e6a);
        this.LJIJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xc);
        this.LJIJI = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xa);
        this.LJIJJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.huu);
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0335  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.ugc.aweme.SeriesStructV2 r13) {
        /*
            Method dump skipped, instructions count: 1174
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesDialogTwoLineHeader.LIZIZ(com.ss.ugc.aweme.SeriesStructV2):void");
    }

    public final void LIZ(View view, DuxTextView duxTextView, SeriesContentStruct seriesContentStruct) {
        String str;
        String str2 = null;
        if (seriesContentStruct != null && (str = seriesContentStruct.name) != null && str.length() != 0) {
            if (duxTextView != null) {
                if (seriesContentStruct != null) {
                    str2 = seriesContentStruct.name;
                }
                duxTextView.setText(str2);
            }
            if (view != null) {
                view.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(seriesContentStruct, this, 866));
                return;
            }
            return;
        }
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}
