package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C1693080u3D;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C23573095k;
import X.InterfaceC2336808yx;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.ab.RelatedPaymentNewUIExp;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.PayInfo;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class OTryoutEndPagePresenter extends LandscapeFragmentBasePresenter {
    public static final float y = C23573095k.LIZ(24.0f);
    public static final float z = C23573095k.LIZ(56.0f);
    public boolean u;
    public LandscapeFeedItem v;
    public long w;
    public final Lazy x;

    static {
        C23573095k.LIZ(58.0f);
        C23573095k.LIZ(84.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTryoutEndPagePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 371));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        String str;
        String string;
        String string2;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        PayInfo payInfo;
        String str2;
        boolean z2;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct3;
        EpisodeInfoStructNew episodeInfoStructNew2;
        PayInfo payInfo2;
        LVideoBriefStruct lVideoBriefStruct4;
        AlbumInfoStruct albumInfoStruct2;
        LVideoBriefStruct lVideoBriefStruct5;
        EpisodeInfoStructNew episodeInfoStructNew3;
        PayInfo payInfo3;
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().gone();
        Aweme aweme5 = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.v = landscapeFeedItem;
            if (LLJZ().b2) {
                return;
            }
            Lazy lazy = RelatedPaymentNewUIExp.LIZ;
            LandscapeFeedItem landscapeFeedItem2 = this.v;
            if (landscapeFeedItem2 != null) {
                aweme = landscapeFeedItem2.getAweme();
            } else {
                aweme = null;
            }
            if (!RelatedPaymentNewUIExp.LIZ(aweme)) {
                return;
            }
            LandscapeFeedItem landscapeFeedItem3 = this.v;
            if (landscapeFeedItem3 != null) {
                aweme2 = landscapeFeedItem3.getAweme();
            } else {
                aweme2 = null;
            }
            if (!C1693090u3E.LJIIJ(aweme2)) {
                LandscapeFeedItem landscapeFeedItem4 = this.v;
                if (landscapeFeedItem4 != null) {
                    aweme3 = landscapeFeedItem4.getAweme();
                } else {
                    aweme3 = null;
                }
                if (C1693080u3D.LIZLLL(aweme3)) {
                    View view2 = getQuery().find(R.id._04__res_0x7f0ab064).view();
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                    View view3 = getQuery().find(R.id.vuq).view();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                    layoutParams4.bottomMargin = (int) y;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams4);
                    View view4 = getQuery().find(R.id.s5x).view();
                    ViewGroup.LayoutParams layoutParams5 = view4.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                    layoutParams6.bottomMargin = (int) z;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams6);
                    getQuery().find(R.id._04__res_0x7f0ab065).clickListener(new ACListenerS40S0100000_2(this, 3076));
                    LandscapeFeedItem landscapeFeedItem5 = this.v;
                    if (landscapeFeedItem5 != null) {
                        aweme4 = landscapeFeedItem5.getAweme();
                    } else {
                        aweme4 = null;
                    }
                    Query queryFind = getQuery().find(R.id.vuq);
                    AhaUtil.Companion.getClass();
                    Json json = Json.INSTANCE;
                    if (aweme4 != null && (lVideoBriefStruct5 = aweme4.lvideoBrief) != null && (episodeInfoStructNew3 = lVideoBriefStruct5.episodeInfo) != null && (payInfo3 = episodeInfoStructNew3.payInfo) != null) {
                        str = payInfo3.textExtra;
                    } else {
                        str = null;
                    }
                    JSONObject jSONObjectString2JSONObject = json.string2JSONObject(str);
                    String str3 = "";
                    if (jSONObjectString2JSONObject == null || (string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "trial_end_tip")) == null) {
                        string = "";
                    }
                    boolean z3 = false;
                    if (string.length() <= 0) {
                        if (aweme4 != null && (lVideoBriefStruct4 = aweme4.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null && albumInfoStruct2.seqsCount > 1) {
                            string = getQContext().context().getString(R.string.__res_0x7f115599);
                            Intrinsics.checkNotNull(string);
                        } else {
                            string = getQContext().context().getString(R.string.__res_0x7f11559a);
                            Intrinsics.checkNotNull(string);
                        }
                    }
                    queryFind.text(string);
                    LandscapeFeedItem landscapeFeedItem6 = this.v;
                    if (landscapeFeedItem6 != null) {
                        aweme5 = landscapeFeedItem6.getAweme();
                    }
                    Query queryFind2 = getQuery().find(R.id.s5x);
                    if (aweme5 == null || (lVideoBriefStruct3 = aweme5.lvideoBrief) == null || (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) == null || (payInfo2 = episodeInfoStructNew2.payInfo) == null || (string2 = payInfo2.bottomText) == null) {
                        string2 = "";
                    }
                    if (string2.length() <= 0) {
                        if (C1695730u7U.LIZ(aweme5) == 0.0f) {
                            string2 = getQContext().context().getString(R.string.__res_0x7f11556e);
                            Intrinsics.checkNotNull(string2);
                        } else {
                            if (aweme5 != null && (lVideoBriefStruct2 = aweme5.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null && albumInfoStruct.seqsCount > 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                Context context = getQContext().context();
                                String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(C1695730u7U.LIZ(aweme5))}, 1));
                                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                string2 = context.getString(R.string.__res_0x7f11556d, str4);
                                Intrinsics.checkNotNull(string2);
                            } else {
                                Context context2 = getQContext().context();
                                String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(C1695730u7U.LIZ(aweme5))}, 1));
                                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                                string2 = context2.getString(R.string.__res_0x7f11556c, str5);
                                Intrinsics.checkNotNull(string2);
                            }
                        }
                    }
                    queryFind2.text(string2);
                    if (aweme5 != null && (lVideoBriefStruct = aweme5.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (payInfo = episodeInfoStructNew.payInfo) != null && (str2 = payInfo.labelText) != null) {
                        str3 = str2;
                    }
                    if (str3.length() > 0) {
                        z3 = true;
                    }
                    if (z3) {
                        Query queryFind3 = getQuery().find(R.id.s6i);
                        queryFind3.text(str3);
                        queryFind3.visible();
                    } else {
                        getQuery().find(R.id.s6i).gone();
                    }
                    getQuery().find(R.id.s5x).clickListener(new ACListenerS18S0200000_4(this, aweme5, 220));
                    getQuery().find(R.id.vz__res_0x7f0a8ff1).clickListener(new ACListenerS40S0100000_2(this, 3077));
                    InterfaceC2336808yx interfaceC2336808yx = (InterfaceC2336808yx) this.x.getValue();
                    if (interfaceC2336808yx != null) {
                        interfaceC2336808yx.Lb1(new AObjectS144S0100000_4(this, 104));
                    }
                }
            }
        }
    }
}
