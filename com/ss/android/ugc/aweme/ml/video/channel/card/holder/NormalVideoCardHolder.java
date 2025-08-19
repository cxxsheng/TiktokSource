package com.ss.android.ugc.aweme.ml.video.channel.card.holder;

import X.AnonymousClass0976;
import X.C0M4N;
import X.C14II;
import X.C1BG0;
import X.C1HGI;
import X.C21629419e5;
import X.C2226908hE;
import X.C2227308hI;
import X.C2330708xy;
import Y.ACListenerS14S0300000_13;
import Y.ACListenerS16S0200000_2;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardShowDanmaku;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.DanmakuShowThresholdSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MoreIconAB;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterEntranceInChannel;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public class NormalVideoCardHolder extends AbsDoubleColumnHolder {
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public Aweme s;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final SmartImageView getCoverView() {
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView = (MLCoverLoadWithColorImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5b);
        if (mLCoverLoadWithColorImageView != null) {
            return mLCoverLoadWithColorImageView.getRealImageView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public void i2() {
        super.i2();
        Object value = this.p.getValue();
        value.getClass();
        EventBusWrapper.unregister(value);
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13) {
            ((TextView) this.r.getValue()).setText(CardUIUtilsKt.LIZIZ(this.s));
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final C2226908hE q2(Aweme item) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(item, "item");
        ChanFeedVideoStruct chanFeedVideoStruct = item.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            urlModel = chanFeedVideoStruct.smallCardUrl;
        } else {
            urlModel = null;
        }
        C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
        Intrinsics.checkNotNullExpressionValue(c2226908hELIZ, "convert(...)");
        return c2226908hELIZ;
    }

    public static String A2(Aweme aweme) {
        Video video;
        int duration;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            video.getDuration();
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                duration = video2.getDuration();
            } else {
                duration = 0;
            }
            String strLIZJ = AnonymousClass0976.LIZJ(duration);
            if (strLIZJ != null) {
                return strLIZJ;
            }
        }
        return AnonymousClass0976.LIZJ(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m2(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            r8 = this;
            r7 = 0
            r6 = 1
            if (r9 == 0) goto L7a
            com.ss.ugc.aweme.DanmakuControlStruct r0 = r9.danmakuControl
            if (r0 == 0) goto L7a
            long r3 = r0.danmakuCnt
            int r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.DanmakuShowThresholdSetting.LIZ()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L7a
            android.content.Context r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = X.C1HGI.LIZIZ(r3)
            r1[r7] = r0
            r0 = 2131844541(0x7f115dbd, float:1.9322478E38)
            java.lang.String r5 = r2.getString(r0, r1)
        L26:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LJIIIZ(r9)
            r4.append(r0)
            r3 = 32
            r4.append(r3)
            android.content.Context r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZIZ(r9)
            r1[r7] = r0
            r0 = 2131844522(0x7f115daa, float:1.932244E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r4.append(r0)
            r4.append(r3)
            r4.append(r5)
            r4.append(r3)
            java.lang.String r0 = A2(r9)
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LJIIIIZZ(r9)
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            android.content.Context r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r7] = r0
            r0 = 2131844512(0x7f115da0, float:1.9322419E38)
            java.lang.String r0 = r2.getString(r0, r1)
            return r0
        L7a:
            java.lang.String r5 = ""
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder.m2(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public void z2(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (textView != null) {
            textView.setText(CardUIUtilsKt.LJIIIZ(aweme));
        }
        if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZJ()) {
            if (textView != null) {
                textView.setLines(2);
            }
        } else {
            if (textView == null) {
                return;
            }
            textView.setMaxLines(2);
        }
    }

    public void x2(View itemView, Aweme aweme) {
        Unit unit;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c59);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pf__res_0x7f0a670f);
        if (!MLChannelCardShowDanmaku.LIZ()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
        if (danmakuControlStruct != null) {
            long j = danmakuControlStruct.danmakuCnt;
            if (j >= DanmakuShowThresholdSetting.LIZ()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                if (textView != null) {
                    textView.setText(C1HGI.LIZIZ(j));
                    unit = Unit.INSTANCE;
                }
            } else {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public void r2(MLChannelStaticCardModel model, View itemView, int i) {
        TextView textView;
        Aweme aweme;
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Aweme aweme2 = model.a;
        if (aweme2 == null) {
            return;
        }
        this.s = aweme2;
        k2(getCoverView(), model);
        x2(itemView, aweme2);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6b);
        if (textView2 != null) {
            textView2.setText(A2(aweme2));
        }
        z2(aweme2, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5_));
        AbsDoubleColumnHolder.v2(itemView, aweme2, new ALambdaS245S0300000_22(itemView, this, aweme2, 38));
        l2(itemView, model);
        if (WatchLaterEntranceInChannel.LIZ()) {
            if (!EventBusWrapper.isRegistered(this)) {
                EventBusWrapper.register(this);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c48);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c49);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ((TextView) this.r.getValue()).setText(CardUIUtilsKt.LIZIZ(this.s));
            ((TextView) this.r.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
            ((ImageView) this.q.getValue()).setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060283)));
        } else {
            ((C14II) this.p.getValue()).LIZ(model);
        }
        if (WatchLaterEntranceInChannel.LIZ() && !model.c && (aweme = model.a) != null) {
            DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rje);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c3__res_0x7f0a1845);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.endToStart = R.id.rje;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
            }
            Intrinsics.checkNotNull(duxImageView);
            ViewExtensionsKt.LJIIIIZZ(duxImageView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS14S0300000_13(duxImageView, this, aweme, 16));
            if (MoreIconAB.LIZ()) {
                duxImageView.setImageResource(R.drawable.__res_0x7f0848ec);
                UIUtils.expandClickRegion(duxImageView, 0, UtilityKotlinExtentionsKt.getDpInt(3), UtilityKotlinExtentionsKt.getDpInt(8), UtilityKotlinExtentionsKt.getDpInt(3));
            } else {
                duxImageView.setImageResource(R.drawable.__res_0x7f0848d9);
                UIUtils.expandClickRegion(duxImageView, UtilityKotlinExtentionsKt.getDpInt(2), UtilityKotlinExtentionsKt.getDpInt(3), UtilityKotlinExtentionsKt.getDpInt(6), UtilityKotlinExtentionsKt.getDpInt(3));
            }
        }
        if (LocalTest.get().isMLChannelDebugOpen() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5__res_0x7f0a1893)) != null) {
            String json = GsonUtil.toJson(model.a.chanFeedExtra);
            if (json == null) {
                json = "testtest";
            }
            IMLChannelDebugService mLChannelDebugService = LocalTest.get().getMLChannelDebugService();
            if (mLChannelDebugService != null && mLChannelDebugService.showBitrateInfo()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(json);
                sb.append(C2330708xy.LIZ(model.a));
                json = StringBuilderCache.release(sb);
            }
            if (json.length() > 0) {
                textView.setText(json);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(itemView, aweme2, 805));
                ViewExtensionsKt.LJIIIIZZ(textView);
            } else {
                ViewExtensionsKt.makeGone(textView);
            }
        }
        if (C1BG0.LIZ()) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5a), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kzz), this.q.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rje), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ory)}).iterator();
            while (it.hasNext()) {
                C1BG0.LIZIZ((View) it.next());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalVideoCardHolder(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, fragment, c0m4n, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.p = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(itemView, 604));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(itemView, 605));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 593));
    }
}
