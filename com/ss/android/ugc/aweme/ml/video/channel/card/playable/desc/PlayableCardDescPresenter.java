package com.ss.android.ugc.aweme.ml.video.channel.card.playable.desc;

import X.AnonymousClass0976;
import X.C1687960tux;
import X.C1687970tuy;
import X.C1699130uCy;
import X.C1BG0;
import X.C1HGI;
import X.C2227308hI;
import X.C2384211IEu;
import X.InterfaceC1687220ttl;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class PlayableCardDescPresenter implements InterfaceC1687220ttl {
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.InterfaceC1687220ttl
    public final void unBind() {
    }

    public final SmartImageView LIZIZ() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final TextView LIZJ() {
        return (TextView) this.e.getValue();
    }

    public final TextView LIZLLL() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final DuxTextView LJ() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final LinearLayout LJFF() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final void LJI() {
        if (PageLayoutSetting.LIZ()) {
            TextView textViewLIZJ = LIZJ();
            if (textViewLIZJ != null) {
                textViewLIZJ.setMaxLines(2);
            }
            Object value = this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            float f = 16;
            ((View) value).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        TextView textViewLIZJ2 = LIZJ();
        if (textViewLIZJ2 == null) {
            return;
        }
        textViewLIZJ2.setMaxLines(1);
    }

    public PlayableCardDescPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 627));
        this.c = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 630));
        this.d = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 633));
        this.e = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 628));
        this.f = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 629));
        this.g = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 631));
        this.h = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 625));
        this.i = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 626));
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 632));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1687220ttl
    public final void LIZ(C2Model c2Model) {
        Aweme aweme;
        int i;
        LVideoBriefStruct lVideoBriefStruct;
        boolean z;
        String str;
        ImagePiplinePriority imagePiplinePriority;
        User author;
        ViewGroup viewGroup;
        MixStatisStruct mixStatisStruct;
        ViewGroup viewGroup2;
        String str2;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        String str3;
        LVideoBriefStruct lVideoBriefStruct3;
        AlbumInfoStruct albumInfoStruct2;
        MLChannelPlayableCardModel mLChannelPlayableCardModel;
        EventBusWrapper.register(this);
        UrlModel avatarThumb = null;
        if ((c2Model instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) != null) {
            aweme = mLChannelPlayableCardModel.a;
        } else {
            aweme = null;
        }
        LJI();
        float f = 20;
        UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), LIZIZ());
        TextView textViewLIZLLL = LIZLLL();
        Context context = LIZLLL().getContext();
        C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
        if (c2384211IEu.LJIJI()) {
            i = R.color.__res_0x7f061bea;
        } else {
            i = R.color.__res_0x7f060198;
        }
        textViewLIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        LIZLLL().setBackground(null);
        if (aweme != null) {
            lVideoBriefStruct = aweme.lvideoBrief;
        } else {
            lVideoBriefStruct = null;
        }
        if (lVideoBriefStruct != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextView textViewLIZJ = LIZJ();
            if (textViewLIZJ != null) {
                textViewLIZJ.setMaxLines(1);
            }
            TextView textViewLIZJ2 = LIZJ();
            if (textViewLIZJ2 != null) {
                if (aweme != null && (lVideoBriefStruct3 = aweme.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct3.albumInfo) != null) {
                    str3 = albumInfoStruct2.title;
                } else {
                    str3 = null;
                }
                textViewLIZJ2.setText(str3);
            }
            TextView textView = (TextView) this.f.getValue();
            if (textView != null) {
                if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
                    str2 = albumInfoStruct.subTitle;
                } else {
                    str2 = null;
                }
                textView.setText(str2);
            }
            View view = (View) this.f.getValue();
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
        } else {
            LJI();
            View view2 = (View) this.f.getValue();
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
            if (aweme != null && C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
                TextView textViewLIZJ3 = LIZJ();
                if (textViewLIZJ3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("合集·");
                    MixStruct mixInfo = aweme.getMixInfo();
                    if (mixInfo != null) {
                        str = mixInfo.mixName;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    textViewLIZJ3.setText(StringBuilderCache.release(sb));
                }
                Object value = this.i.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ViewExtensionsKt.LJIIIIZZ((View) value);
            } else {
                TextView textViewLIZJ4 = LIZJ();
                if (textViewLIZJ4 != null) {
                    String strLJIIIZ = CardUIUtilsKt.LJIIIZ(aweme);
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "";
                    }
                    textViewLIZJ4.setText(strLJIIIZ);
                }
                Object value2 = this.i.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ViewExtensionsKt.makeGone((View) value2);
            }
        }
        boolean zLIZ = C1687970tuy.LIZ(aweme);
        if (zLIZ && !c2384211IEu.LJIIIZ()) {
            ViewExtensionsKt.LJIIIIZZ(LJFF());
            Object value3 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ViewExtensionsKt.makeGone((View) value3);
            LinearLayout linearLayoutLJFF = LJFF();
            Context context2 = linearLayoutLJFF.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1687960tux c1687960tux = new C1687960tux(context2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayoutLJFF);
            linearLayoutLJFF.addView(c1687960tux);
            AnonymousClass0976.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), c1687960tux);
            c1687960tux.LIZ(aweme, null);
        } else {
            ViewExtensionsKt.makeGone(LJFF());
            Object value4 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ViewExtensionsKt.LJIIIIZZ((View) value4);
            if (z) {
                ViewExtensionsKt.makeGone(LIZIZ());
                AnonymousClass0976.LIZ(aweme, LIZLLL());
            } else {
                ViewExtensionsKt.LJIIIIZZ(LIZIZ());
                if (((Number) CardUIOpt.LIZ.getValue()).intValue() == 0 && !c2384211IEu.LJIIIZ()) {
                    ViewExtensionsKt.LJIIIIZZ(LIZIZ());
                    if (aweme != null && (author = aweme.getAuthor()) != null) {
                        avatarThumb = author.getAvatarThumb();
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                    if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                        imagePiplinePriority = ImagePiplinePriority.HIGH;
                    } else {
                        imagePiplinePriority = ImagePiplinePriority.MEDIUM;
                    }
                    lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
                    lightenImageRequestBuilderLoad.callerId("ml_video_channel");
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    lightenImageRequestBuilderLoad.LJIILIIL = iRoundToInt;
                    lightenImageRequestBuilderLoad.LJIILJJIL = iRoundToInt2;
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    builderNewBuilder.roundAsCircle(true);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZIZ().getContext(), R.color.__res_0x7f0600f2);
                    float fApplyDimension = TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    builderNewBuilder.LIZIZ = fApplyDimension;
                    lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                    lightenImageRequestBuilderLoad.placeholder(R.drawable.ic_img_signin_defaultavatar);
                    lightenImageRequestBuilderLoad.into(LIZIZ());
                    lightenImageRequestBuilderLoad.display();
                } else {
                    ViewExtensionsKt.makeGone(LIZIZ());
                }
                LIZLLL().setText(CardUIUtilsKt.LJIIIIZZ(aweme));
            }
        }
        if (aweme != null) {
            if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
                if (zLIZ) {
                    ViewExtensionsKt.LJIIIIZZ(LJ());
                    ViewParent parent = LJ().getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, LJ());
                    }
                    if (LJ().getParent() == null) {
                        LJFF().addView(LJ());
                    }
                } else if (z) {
                    ViewExtensionsKt.makeGone(LJ());
                } else {
                    ViewExtensionsKt.LJIIIIZZ(LJ());
                    ViewParent parent2 = LJ().getParent();
                    if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, LJ());
                    }
                    if (LJ().getParent() == null) {
                        Object value5 = this.c.getValue();
                        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                        ((ViewGroup) value5).addView(LJ());
                    }
                }
                MixStruct mixInfo2 = aweme.getMixInfo();
                if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null) {
                    LJ().setText(LJ().getContext().getString(R.string.__res_0x7f115d69, C1HGI.LIZIZ(Long.valueOf(mixStatisStruct.playVV).longValue())));
                }
            } else {
                ViewExtensionsKt.makeGone(LJ());
            }
        }
        if (C1BG0.LIZ()) {
            Object value6 = this.i.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            Object value7 = this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LIZIZ(), value6, value7}).iterator();
            while (it.hasNext()) {
                C1BG0.LIZIZ((View) it.next());
            }
        }
    }
}
