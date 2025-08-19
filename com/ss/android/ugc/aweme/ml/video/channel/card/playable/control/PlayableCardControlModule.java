package com.ss.android.ugc.aweme.ml.video.channel.card.playable.control;

import X.C0M4N;
import X.C1BG0;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardShowDanmaku;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.compilation.PlayableCardCompilationPlayStatePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.compilation.PlayableCardCompilationTotalEpisodePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku.DanmakuControlPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.DanmakuShowThresholdSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterEntranceInChannel;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public class PlayableCardControlModule extends QUIModule {
    public final C0M4N a;

    public int LJIIZILJ() {
        return R.layout.__res_0x7f0d25dd;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new DanmakuControlPresenter());
        qGroupPresenter2.add(new MLVideoChannelBaseQPresenter() { // from class: X.0tsy
            @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                LVideoBriefStruct lVideoBriefStruct;
                String desc;
                Boolean boolValueOf;
                Aweme aweme;
                DanmakuControlStruct danmakuControlStruct;
                Aweme aweme2;
                DanmakuControlStruct danmakuControlStruct2;
                Aweme aweme3;
                DanmakuControlStruct danmakuControlStruct3;
                Aweme aweme4;
                Aweme aweme5;
                super.onBind(qModel);
                MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
                Long lValueOf = null;
                if (mLChannelPlayableCardModel != null && (aweme5 = mLChannelPlayableCardModel.a) != null) {
                    lVideoBriefStruct = aweme5.lvideoBrief;
                } else {
                    lVideoBriefStruct = null;
                }
                if (lVideoBriefStruct == null && !C2384211IEu.LIZIZ.LJII() && MLChannelCardShowDanmaku.LIZ()) {
                    View viewViewNullable = getQuery().find(R.id.kzz).viewNullable();
                    if (viewViewNullable != null) {
                        C1BG0.LIZIZ(viewViewNullable);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bindDanmakuCnt ");
                    MLChannelPlayableCardModel mLChannelPlayableCardModel2 = this.f;
                    if (mLChannelPlayableCardModel2 != null && (aweme4 = mLChannelPlayableCardModel2.a) != null) {
                        desc = aweme4.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    sb.append("  ");
                    MLChannelPlayableCardModel mLChannelPlayableCardModel3 = this.f;
                    if (mLChannelPlayableCardModel3 != null && (aweme3 = mLChannelPlayableCardModel3.a) != null && (danmakuControlStruct3 = aweme3.danmakuControl) != null) {
                        boolValueOf = Boolean.valueOf(danmakuControlStruct3.enableDanmaku);
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append("  ");
                    MLChannelPlayableCardModel mLChannelPlayableCardModel4 = this.f;
                    if (mLChannelPlayableCardModel4 != null && (aweme2 = mLChannelPlayableCardModel4.a) != null && (danmakuControlStruct2 = aweme2.danmakuControl) != null) {
                        lValueOf = Long.valueOf(danmakuControlStruct2.danmakuCnt);
                    }
                    sb.append(lValueOf);
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                    MLChannelPlayableCardModel mLChannelPlayableCardModel5 = this.f;
                    if (mLChannelPlayableCardModel5 != null && (aweme = mLChannelPlayableCardModel5.a) != null && (danmakuControlStruct = aweme.danmakuControl) != null) {
                        Aweme awemeU = U();
                        if (awemeU != null && C1699130uCy.LJ(awemeU) && CompilationDistributionStyleExperiment.LIZ()) {
                            getQuery().find(R.id.pf__res_0x7f0a670f).gone();
                            return;
                        }
                        if (danmakuControlStruct.enableDanmaku && danmakuControlStruct.danmakuCnt >= DanmakuShowThresholdSetting.LIZ()) {
                            getQuery().find(R.id._13d_res_0x7f0ab660).text(C1HGI.LIZIZ(danmakuControlStruct.danmakuCnt));
                            getQuery().find(R.id.pf__res_0x7f0a670f).visible();
                            C21331418Td.LIZIZ("bindDanmakuCnt show");
                        } else {
                            getQuery().find(R.id.pf__res_0x7f0a670f).gone();
                            C21331418Td.LIZIZ("bindDanmakuCnt gone");
                        }
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    getQuery().find(R.id.pf__res_0x7f0a670f).gone();
                    return;
                }
                getQuery().find(R.id.pf__res_0x7f0a670f).gone();
            }
        });
        qGroupPresenter2.add(new LandscapeSwitchPresenter(this.a));
        qGroupPresenter2.add(new MuteSwitchPresenter(this.a));
        qGroupPresenter2.add(new MLVideoChannelBaseQPresenter() { // from class: X.0YXG
            @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                MLChannelPlayableCardModel mLChannelPlayableCardModel;
                Aweme aweme;
                super.onBind(qModel);
                if (!C2384211IEu.LIZIZ.LJIJI() && (qModel instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) qModel) != null && (aweme = mLChannelPlayableCardModel.a) != null) {
                    if (aweme.lvideoBrief == null) {
                        if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
                            getQuery().find(R.id._3jp_res_0x7f0abfe1).gone();
                            return;
                        }
                        Integer num = aweme.duration;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            Query queryFind = getQuery().find(R.id._3jp_res_0x7f0abfe1);
                            queryFind.text(C0QY6.LIZ(iIntValue));
                            queryFind.visible();
                            return;
                        }
                        getQuery().find(R.id._3jp_res_0x7f0abfe1).gone();
                        return;
                    }
                    TextView textView = (TextView) getQuery().find(R.id._3jp_res_0x7f0abfe1).viewNullable();
                    if (textView == null) {
                        return;
                    }
                    AnonymousClass0976.LIZIZ(aweme, textView);
                    ViewExtensionsKt.LJIIIIZZ(textView);
                }
            }
        });
        qGroupPresenter2.add(new MLVideoChannelBaseQPresenter() { // from class: X.0Y4Y
            @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                Aweme aweme;
                LVideoBriefStruct lVideoBriefStruct;
                AlbumInfoStruct albumInfoStruct;
                String str;
                super.onBind(qModel);
                getQuery().find(R.id.tv_score).gone();
                MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
                if (mLChannelPlayableCardModel != null && (aweme = mLChannelPlayableCardModel.a) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.score) != null && str.length() != 0 && Float.parseFloat(str) >= 8.0f) {
                    Query queryFind = getQuery().find(R.id.tv_score);
                    queryFind.text(str);
                    queryFind.visible();
                    return;
                }
                getQuery().find(R.id.tv_score).gone();
            }
        });
        if (WatchLaterEntranceInChannel.LIZ()) {
            qGroupPresenter2.add(new MLVideoChannelBaseQPresenter() { // from class: X.0YPn
                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onUnBind() {
                    super.onUnBind();
                    if (EventBusWrapper.isRegistered(this)) {
                        EventBusWrapper.unregister(this);
                    }
                }

                public final void Y() {
                    long diggCount;
                    Aweme aweme;
                    AwemeStatistics statistics;
                    MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
                    if (mLChannelPlayableCardModel != null && (aweme = mLChannelPlayableCardModel.a) != null && (statistics = aweme.getStatistics()) != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    getQuery().find(R.id.oa__res_0x7f0a5ff4).text(C1HGI.LIZIZ(diggCount));
                }

                @Subscribe
                public final void onVideoEvent(C21629419e5 event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.LIZ == 13) {
                        Y();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
                @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r4) {
                    /*
                        r3 = this;
                        super.onBind(r4)
                        boolean r0 = com.ss.android.ugc.aweme.utils.EventBusWrapper.isRegistered(r3)
                        if (r0 != 0) goto Lc
                        com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r3)
                    Lc:
                        com.ss.android.ugc.aweme.kiwi.util.Query r1 = r3.getQuery()
                        r0 = 2131386135(0x7f0a5f17, float:1.839272E38)
                        com.ss.android.ugc.aweme.kiwi.util.Query r2 = r1.find(r0)
                        com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel r1 = r3.f
                        if (r1 == 0) goto L3e
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.a
                        if (r0 == 0) goto L29
                        com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
                        if (r0 == 0) goto L27
                        r2.gone()
                        return
                    L27:
                        if (r1 == 0) goto L3e
                    L29:
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.a
                        if (r0 == 0) goto L3e
                        boolean r1 = X.C1699130uCy.LJ(r0)
                        r0 = 1
                        if (r1 != r0) goto L3e
                        boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment.LIZ()
                        if (r0 == 0) goto L3e
                        r2.gone()
                        return
                    L3e:
                        r2.visible()
                        com.ss.android.ugc.aweme.kiwi.util.Query r1 = r3.getQuery()
                        r0 = 2131386356(0x7f0a5ff4, float:1.8393168E38)
                        com.ss.android.ugc.aweme.kiwi.util.Query r2 = r1.find(r0)
                        com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()
                        android.content.Context r1 = r0.context()
                        r0 = 2131099796(0x7f060094, float:1.7811955E38)
                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                        r2.textColor(r0)
                        com.ss.android.ugc.aweme.kiwi.util.Query r1 = r3.getQuery()
                        r0 = 2131387030(0x7f0a6296, float:1.8394535E38)
                        com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
                        android.view.View r2 = r0.viewNullable()
                        android.widget.ImageView r2 = (android.widget.ImageView) r2
                        if (r2 == 0) goto L87
                        com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()
                        android.content.Context r1 = r0.context()
                        r0 = 2131100291(0x7f060283, float:1.781296E38)
                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                        android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
                        r2.setImageTintList(r0)
                    L87:
                        r3.Y()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C877960YPn.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
                }
            });
        }
        qGroupPresenter2.add(new ControlAreaMotionEventPresenter());
        if (CompilationDistributionStyleExperiment.LIZ()) {
            qGroupPresenter2.add(new PlayableCardCompilationPlayStatePresenter(this.a));
            qGroupPresenter2.add(new PlayableCardCompilationTotalEpisodePresenter());
        }
        return qGroupPresenter2;
    }

    public PlayableCardControlModule(C0M4N c0m4n) {
        super(R.id.sm_);
        this.a = c0m4n;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIIZILJ(), viewGroup, false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 80);
        layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j9a), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m76), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_5), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kzz), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ory)}).iterator();
        while (it.hasNext()) {
            C1BG0.LIZIZ((View) it.next());
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
